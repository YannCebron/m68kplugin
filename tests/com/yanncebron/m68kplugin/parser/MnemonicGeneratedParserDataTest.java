/*
 * Copyright 2026 The Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at
 *
 * http://www.apache.org/licenses/LICENSE-2.0
 *
 * Unless required by applicable law or agreed to in writing, software
 * distributed under the License is distributed on an "AS IS" BASIS,
 * WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
 * See the License for the specific language governing permissions and
 * limitations under the License.
 */

package com.yanncebron.m68kplugin.parser;

import com.intellij.openapi.util.text.StringUtil;
import com.intellij.psi.tree.IElementType;
import com.intellij.psi.util.PsiTreeUtil;
import com.intellij.util.SmartList;
import com.intellij.util.containers.ContainerUtil;
import com.yanncebron.m68kplugin.lang.psi.*;
import com.yanncebron.m68kplugin.lang.psi.directive.M68kMacroCallDirective;
import org.jetbrains.annotations.NotNull;

import java.util.*;

import static java.util.Map.entry;

/**
 * Set environment variable {@code MnemonicGeneratedParserDataTest} in the run configuration to enable console output.
 */
public class MnemonicGeneratedParserDataTest extends M68kParsingTestCase {

  private static final boolean DUMP = System.getenv(MnemonicGeneratedParserDataTest.class.getSimpleName()) != null;

  // do not generate exact same variants from previously tested mnemonic(s)
  private static final boolean SKIP_DUPLICATE_VARIANTS = true;

  private static final String INDENT = "         ";
  private int labelCounter = 0;
  private int total = 0;
  private final List<String> failedVariants = new SmartList<>();

  public MnemonicGeneratedParserDataTest() {
    super("DUMMY_NOT_USED");
  }

  @Override
  protected void setUp() throws Exception {
    super.setUp();

    labelCounter = 0;
    total = 0;
    failedVariants.clear();
  }

  @Override
  protected void tearDown() throws Exception {
    try {
      super.tearDown();
    } finally {
      dump("\n* " + failedVariants.size() + "/" + total);
    }
  }

  private static void dump(String text) {
    if (DUMP) System.out.println(text);
  }

  /**
   * Generate all _invalid_ address mode variants and make sure they result in a parser error or not found mnemonic.
   * This avoids "too lenient" parser (BNF).
   */
  public void testParserDoesNotAllowInvalidAddressModes() {
    int matchedByMnemonicCount = 0;
    int skippedValidCount = 0;

    for (IElementType instructionType : M68kTokenGroups.INSTRUCTIONS.getTypes()) {
//    for (IElementType instructionType : TokenSet.create(M68kTokenTypes.ABCD).getTypes()) {

      Collection<M68kMnemonic> allMnemonics = M68kMnemonicRegistry.getInstance().findAll(instructionType);
      assertFalse("no mnemonics for " + instructionType, allMnemonics.isEmpty());

      boolean hasFirstOperand = ContainerUtil.exists(allMnemonics, M68kMnemonic::hasFirstOperand);
      if (!hasFirstOperand) {
        continue;
      }
      boolean hasSecondOperand = ContainerUtil.exists(allMnemonics, M68kMnemonic::hasSecondOperand);

      boolean hasDataSize = ContainerUtil.exists(allMnemonics, m68kMnemonic -> !m68kMnemonic.dataSizes().contains(M68kDataSize.UNSIZED));

      Set<String> generatedVariants = new HashSet<>();
      for (M68kDataSize dataSize : M68kDataSize.values()) {
        if (!hasDataSize && dataSize != M68kDataSize.UNSIZED) continue; // UNSIZED mnemonic with size becomes macro call

        String dataSizeText = dataSize == M68kDataSize.UNSIZED ? "" : dataSize.getText();

        for (M68kAddressMode firstAddressMode : M68kAddressMode.values()) {
          // enough to test against first notation variant
          String firstText = ADDRESS_MODE_TEXT.get(firstAddressMode).getFirst();
          if (hasBitFieldSpecifier(instructionType, 0)) {
            firstText += "{0:1}";
          }
          String variant = "  " + instructionType + dataSizeText + " " + firstText;

          for (M68kAddressMode secondAddressMode : M68kAddressMode.values()) {
            if (hasSecondOperand) {
              String secondText = ADDRESS_MODE_TEXT.get(secondAddressMode).getFirst();
              if (hasBitFieldSpecifier(instructionType, 1)) {
                secondText += "{0:1}";
              }
              variant = "  " + instructionType + dataSizeText + " " + firstText + "," + secondText;
            } else if (!generatedVariants.add(variant)) {
              continue; // skip duplicates from unnecessary loop (hasSecondOperand=false)
            }
            boolean foundValid = false;
            for (M68kMnemonic known : allMnemonics) {
              if (known.dataSizes().contains(dataSize) ||
                (dataSize == M68kDataSize.UNSIZED && !requiresExplicitDataSize(known))) {
                if (known.firstOperand().getAddressModes().contains(firstAddressMode) &&
                  (!known.hasSecondOperand() || known.secondOperand().getAddressModes().contains(secondAddressMode))) {
                  foundValid = true;
                  break;
                }
              }
            }
            if (foundValid) {
              skippedValidCount++;
              continue;
            }

            total++;
            myFile = createPsiFile("a", variant);
            M68kPsiElement m68kPsiElement = M68kPsiTreeUtil.getContainingInstructionOrDirective(myFile.findElementAt(3));
            ensureNoMacroCallElements();
            M68kInstruction m68kInstruction = assertInstanceOf(m68kPsiElement, M68kInstruction.class);

            if (PsiTreeUtil.hasErrorElements(myFile)) {
              if (DUMP) {
                String variantOutput = getVariantOutput(variant, firstAddressMode, hasSecondOperand, secondAddressMode);
                dump(variantOutput + "failed expectedly");
              }
            } else {
              String variantOutput = getVariantOutput(variant, firstAddressMode, hasSecondOperand, secondAddressMode);
              // check that adm's match if no parser error (IMMEDIATE vs QUICK_IMMEDIATE, LABEL vs ABSOLUTE etc.)
              try {
                M68kMnemonic foundMnemonic = M68kMnemonicRegistry.getInstance().find(m68kInstruction);
                if (foundMnemonic != null) {
                  matchedByMnemonicCount++;
                  if (DUMP) dump(variantOutput + "no parser error, but found matching mnemonic: " + foundMnemonic);
                  continue;
                }
              } catch (AssertionError expected) {
                // no matching mnemonic currently yields assertion
              }

              failedVariants.add(variantOutput);
              dump(variantOutput + "SHOULD HAVE FAILED");
            }

          }
        }
      }
    }

    assertEquals(210787, total);
    assertEquals(7092, skippedValidCount);
    assertEquals(1544, matchedByMnemonicCount);
    assertEmpty(failedVariants);
  }

  private static @NotNull String getVariantOutput(String variant, M68kAddressMode firstAddressMode, boolean hasSecondOperand, M68kAddressMode secondAddressMode) {
    int pad = Math.max(1, 30 - variant.length());
    return variant + " ".repeat(pad) + " ; " + firstAddressMode + (hasSecondOperand ? "," + secondAddressMode : "") + " ";
  }

  private static boolean hasBitFieldSpecifier(IElementType instructionType, int operandIndex) {
    if (instructionType == M68kTokenTypes.BFINS) return operandIndex == 1;
    return operandIndex == 0 && (instructionType == M68kTokenTypes.BFCHG ||
      instructionType == M68kTokenTypes.BFCLR ||
      instructionType == M68kTokenTypes.BFEXTS ||
      instructionType == M68kTokenTypes.BFEXTU ||
      instructionType == M68kTokenTypes.BFFFO ||
      instructionType == M68kTokenTypes.BFSET ||
      instructionType == M68kTokenTypes.BFTST);
  }

  /**
   * Generate all possible _valid_ unique variants for all registered {@link M68kMnemonic} and verify:
   * <ul>
   * <li>parsing yields no errors</li>
   * <li>mnemonic is recognized (not a macro call)</li>
   * <li>every variant returns entry via {@link M68kMnemonicRegistry#find}</li>
   * <li>privileged instructions implement {@link M68kPrivilegedInstruction}</li>
   * </ul>
   * <p>
   * Copy output to {@code testData/sanity/AllInstructionsParsing.s}.
   */
  public void testGenerateAndParseAllInstructions() {
    for (IElementType instructionsType : M68kTokenGroups.INSTRUCTIONS.getTypes()) {
      doParserTest(instructionsType);
    }

    dump("* Instructions count: " + M68kTokenGroups.INSTRUCTIONS.getTypes().length);

    assertEquals(6322, total);
    assertEmpty(failedVariants);
  }

  private void doParserTest(IElementType instructionsType) {
    dump("\n");
    dump(StringUtil.repeat("*", 80));

    final Map<M68kMnemonic, List<String>> variantsMap = createVariants(instructionsType);
    for (Map.Entry<M68kMnemonic, List<String>> variants : variantsMap.entrySet()) {
      dump("\n* " + variants.getKey());

      for (String variant : variants.getValue()) {
        total++;

        myFile = createPsiFile("a", variant);
        try {
          ensureNoErrorElements();
          ensureNoMacroCallElements();
          ensureMatchingEntryInRegistryAndCorrectPrivilegedPSI();

          dump(variant);
        } catch (AssertionError e) {
          final String failedVariantText = variant + " ; FAILED: " + StringUtil.convertLineSeparators(e.getMessage(), " ");
          failedVariants.add(failedVariantText);
          dump(failedVariantText);
        }
      }
    }

  }

  private void ensureMatchingEntryInRegistryAndCorrectPrivilegedPSI() {
    final M68kPsiElement instruction = M68kPsiTreeUtil.getContainingInstructionOrDirective(myFile.findElementAt(INDENT.length() + 2));
    final M68kInstruction m68kInstruction = assertInstanceOf(instruction, M68kInstruction.class);

    final M68kMnemonic m68kMnemonic = M68kMnemonicRegistry.getInstance().find(m68kInstruction);
    assertNotNull(myFile.getText(), m68kMnemonic);


    boolean psiIsPrivileged = m68kInstruction instanceof M68kPrivilegedInstruction;
    if (M68kMnemonicPredicates.privilegedAny().test(m68kMnemonic)) {
      assertTrue("PSI missing extending M68kPrivilegedInstruction", psiIsPrivileged);
    } else {
      Collection<M68kMnemonic> allMnemonics = M68kMnemonicRegistry.getInstance().findAll(instruction.getNode().getFirstChildNode().getElementType());
      boolean atLeastOnePrivilegedMnemonic = ContainerUtil.exists(allMnemonics, M68kMnemonicPredicates.privilegedAny()::test);
      if (atLeastOnePrivilegedMnemonic) {
        assertTrue("PSI missing extending M68kPrivilegedInstruction", psiIsPrivileged);
      } else {
        assertFalse("PSI must not extend M68kPrivilegedInstruction", psiIsPrivileged);
      }
    }
  }

  private void ensureNoMacroCallElements() {
    if (PsiTreeUtil.findChildOfType(myFile, M68kMacroCallDirective.class) != null) {
      fail("unexpected macrocall, re-gen lexer?! '" + myFile.getText() + "'");
    }
  }

  private Map<M68kMnemonic, List<String>> createVariants(IElementType type) {
    final Collection<M68kMnemonic> allMnemonics = M68kMnemonicRegistry.getInstance().findAll(type);
    assertFalse(type.toString(), allMnemonics.isEmpty());

    Map<M68kMnemonic, List<String>> result = new LinkedHashMap<>();
    Set<OperandVariant> seenOperandVariants = new HashSet<>();
    Set<String> generatedVariants = new HashSet<>();
    String labelName = null;
    boolean labelDefinitionEmitted = false;
    for (M68kMnemonic mnemonic : allMnemonics) {
      List<M68kOperand> operands = getOperands(mnemonic);
      boolean hasLocalLabelOperand = operands.stream().anyMatch(MnemonicGeneratedParserDataTest::requiresLocalLabel);
      boolean hasSameOperandVariant = !seenOperandVariants.add(new OperandVariant(
        mnemonic.firstOperand(), mnemonic.secondOperand(), mnemonic.thirdOperand(), mnemonic.fourthOperand()));
      String labelDefinition = null;
      if (hasLocalLabelOperand && labelName == null) {
        labelName = "label" + String.format("%02d", labelCounter++);
      }
      if (hasLocalLabelOperand) {
        labelDefinition = labelDefinitionEmitted ? "label" + String.format("%02d", labelCounter++) : labelName;
        labelDefinitionEmitted = true;
      }
      String mnemonicText = mnemonic.elementType().toString();
      List<String> variants = new SmartList<>();

      List<List<String>> operandTextOptions = new ArrayList<>(4);
      for (M68kOperand operand : operands) {
        operandTextOptions.add(requiresLocalLabel(operand) ? List.of(Objects.requireNonNull(labelName)) : OPERAND_TEXTS.get(operand));
      }
      List<List<String>> operandTextCombinations = new ArrayList<>();
      addOperandTextCombinations(operandTextOptions, 0, new ArrayList<>(), operandTextCombinations);
      for (List<String> operandTexts : operandTextCombinations) {
        if (mnemonic.dataSizes().iterator().next() != M68kDataSize.UNSIZED && !hasSameOperandVariant && !requiresExplicitDataSize(mnemonic)) {
          addVariant(variants, INDENT, mnemonicText, operandTexts, "  ");
        }
        for (M68kDataSize dataSize : mnemonic.dataSizes()) {
          String dataSizeText = dataSize == M68kDataSize.UNSIZED ? "" : dataSize.getText();
          addVariant(variants, INDENT, mnemonicText, operandTexts, dataSizeText);
        }
      }

      if (SKIP_DUPLICATE_VARIANTS) {
        // Remove variants that were already generated by previous mnemonics of the same type
        variants.removeIf(generatedVariants::contains);
        generatedVariants.addAll(variants);
      }

      if (labelDefinition != null && !variants.isEmpty()) {
        variants.set(0, labelDefinition + ": " + variants.getFirst().substring(INDENT.length()));
      }

      result.put(mnemonic, variants);
    }

    return result;
  }

  private static boolean requiresLocalLabel(M68kOperand operand) {
    return operand.getAddressModes().contains(M68kAddressMode.LABEL);
  }

  private static List<M68kOperand> getOperands(M68kMnemonic mnemonic) {
    return List.of(mnemonic.firstOperand(), mnemonic.secondOperand(), mnemonic.thirdOperand(), mnemonic.fourthOperand());
  }

  private static void addOperandTextCombinations(List<List<String>> operandTextOptions,
                                                 int operandIndex,
                                                 List<String> current,
                                                 List<List<String>> result) {
    if (operandIndex == operandTextOptions.size()) {
      result.add(new ArrayList<>(current));
      return;
    }

    for (String operandText : operandTextOptions.get(operandIndex)) {
      current.add(operandText);
      addOperandTextCombinations(operandTextOptions, operandIndex + 1, current, result);
      current.removeLast();
    }
  }

  private record OperandVariant(M68kOperand firstOperand, M68kOperand secondOperand,
                                M68kOperand thirdOperand, M68kOperand fourthOperand) {
  }

  private static boolean requiresExplicitDataSize(M68kMnemonic mnemonic) {
    return M68kTokenGroups.TRAPCC_INSTRUCTIONS.contains(mnemonic.elementType()) &&
      mnemonic.firstOperand() == M68kOperand.IMMEDIATE;
  }

  private static void addVariant(List<String> generated, String labelOrIndent, String mnemonicText,
                                 List<String> operandTexts, String dataSizeText) {
    StringBuilder fullText = new StringBuilder(labelOrIndent).append(mnemonicText).append(dataSizeText);
    boolean firstOperand = true;
    int operandIndex = 0;
    for (String operandText : operandTexts) {
      if (operandText == null) continue;
      if (firstOperand) {
        fullText.append(StringUtil.repeatSymbol(' ', 10 - mnemonicText.length()));
      } else {
        fullText.append(',');
      }
      fullText.append(operandText);
      if (hasBitFieldSpecifier(mnemonicText, operandIndex)) {
        fullText.append("{0:1}");
      }
      firstOperand = false;
      operandIndex++;
    }

    generated.add(fullText.toString());
  }

  private static boolean hasBitFieldSpecifier(String mnemonicText, int operandIndex) {
    if ("bfins".equals(mnemonicText)) return operandIndex == 1;
    return operandIndex == 0 && ("bfchg".equals(mnemonicText) ||
      "bfclr".equals(mnemonicText) ||
      "bfexts".equals(mnemonicText) ||
      "bfextu".equals(mnemonicText) ||
      "bfffo".equals(mnemonicText) ||
      "bfset".equals(mnemonicText) ||
      "bftst".equals(mnemonicText));
  }

  private static final Map<M68kAddressMode, List<String>> ADDRESS_MODE_TEXT = Map.ofEntries(
    entry(M68kAddressMode.DATA_REGISTER, List.of("d0")),
    entry(M68kAddressMode.DOUBLE_DATA_REGISTER, List.of("d0:d1")),
    entry(M68kAddressMode.DOUBLE_REGISTER_INDIRECT,
      List.of("(a0):(a1)", "(d0):(d1)", "(a0):(d1)", "(d0):(a1)")),
    entry(M68kAddressMode.ADDRESS_REGISTER, List.of("a0")),
    entry(M68kAddressMode.ADDRESS_REGISTER_INDIRECT, List.of("(a0)")),
    entry(M68kAddressMode.ADDRESS_REGISTER_INDIRECT_POST_INCREMENT, List.of("(a0)+")),
    entry(M68kAddressMode.ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, List.of("-(a0)")),
    entry(M68kAddressMode.ADDRESS_REGISTER_DISPLACEMENT, List.of("42(a0)", "(-42,a0)")),
    entry(M68kAddressMode.ADDRESS_REGISTER_INDEX_DISPLACEMENT, List.of("12(a0,d0)", "(12,a0,a0)")),
    entry(M68kAddressMode.ABSOLUTE_SHORT, List.of("$4000", "$4000.W")),
    entry(M68kAddressMode.ABSOLUTE_LONG, List.of("$4000.L")),
    entry(M68kAddressMode.PC_REGISTER_DISPLACEMENT, List.of("(PC)", "66(PC)", "(-66,PC)")),
    entry(M68kAddressMode.PC_REGISTER_INDEX_DISPLACEMENT, List.of("66(PC,d0)", "(66,PC,a0)")),
    entry(M68kAddressMode.LABEL, List.of("label")),
    entry(M68kAddressMode.IMMEDIATE, List.of("#42.L")),
    entry(M68kAddressMode.QUICK_IMMEDIATE, List.of("#1")),
    entry(M68kAddressMode.REGISTER_LIST, List.of("d0/a0-a2", "#3")),
    entry(M68kAddressMode.SPECIAL_REGISTER_SR, List.of("SR")),
    entry(M68kAddressMode.SPECIAL_REGISTER_USP, List.of("USP")),
    entry(M68kAddressMode.SPECIAL_REGISTER_CCR, List.of("CCR")),
    entry(M68kAddressMode.CONTROL_REGISTER_DFC, List.of("DFC")),
    entry(M68kAddressMode.CONTROL_REGISTER_SFC, List.of("SFC")),
    entry(M68kAddressMode.CONTROL_REGISTER_VBR, List.of("VBR"))
  );

  private static final Map<M68kOperand, List<String>> OPERAND_TEXTS;

  static {
    Map<M68kOperand, List<String>> map = new EnumMap<>(M68kOperand.class);
    map.put(M68kOperand.NONE, Collections.singletonList(null));
    for (M68kOperand operand : M68kOperand.values()) {
      if (operand == M68kOperand.NONE) continue;
      List<String> texts = new SmartList<>();
      for (M68kAddressMode addressMode : operand.getAddressModes()) {
        List<String> addressModeTexts = ADDRESS_MODE_TEXT.get(addressMode);
        texts.addAll(addressModeTexts);
      }
      map.put(operand, texts);
    }
    OPERAND_TEXTS = Collections.unmodifiableMap(map);
  }

}
