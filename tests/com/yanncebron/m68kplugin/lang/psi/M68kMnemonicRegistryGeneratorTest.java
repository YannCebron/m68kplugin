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

package com.yanncebron.m68kplugin.lang.psi;

import com.intellij.openapi.util.text.StringUtil;
import com.intellij.psi.tree.IElementType;
import com.intellij.util.containers.ContainerUtil;
import junit.framework.TestCase;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.*;

/**
 * Generates {@link M68kMnemonicRegistry} data from <a href="http://sun.hasenbraten.de/vasm/">vasm</a> input file
 * plus runtime information from {@link M68kMnemonicRegistryRuntimeParser}.
 * <p>
 * To generate new data:
 * <ol>
 *   <li>Specify path to vasm {@code cpus/m68k/opcodes.h} file in {@link #VASM_OPCODES_H_PATH}</li>
 *   <li>Adjust {@link M68kMnemonicRegistryRuntimeParser#RUNTIME_DATA_PATH}</li>
 *   <li>Set environment variable {@code M68kMnemonicRegistryGeneratorTest} in run configuration to enable the test</li>
 *   <li>Run {@link #testGenerateMnemonicRegistryData()} and copy generated source output, add missing runtime entries</li>
 *   <li>Verify MnemonicGeneratedParserDataTest passes, dump</li>
 * </ol>
 * Last check: vasm 2.0f.
 */
@SuppressWarnings("SpellCheckingInspection")
public class M68kMnemonicRegistryGeneratorTest extends TestCase {

  private static final boolean LOG_UNKNOWN_MNEMONICS = false;
  private static final boolean SKIP_UNSUPPORTED_CPUS = true;

  private static final boolean LOG_MNEMONIC_CLEANUP = false;

  private static final boolean LOG_NO_RUNTIME_INFO = true;

  /**
   * Generate 680x0-only variants for _known_ operands.
   */
  private static final boolean SKIP_UNKNOWN_OPERANDS = false;

  private static final Set<M68kCpu> SUPPORTED_CPUS = EnumSet.of(M68kCpu.M_68000, M68kCpu.M_68010, M68kCpu.CPU32, M68kCpu.M_68020);

  private static final String VASM_OPCODES_H_PATH = "/Users/yann/idea-ultimate/vasm/cpus/m68k/opcodes.h";

  public void testGenerateMnemonicRegistryData() throws IOException {
    if (System.getenv(getClass().getSimpleName()) == null) return;

    final List<String> lines = Files.readAllLines(Paths.get(VASM_OPCODES_H_PATH));
    assertEquals("line count opcodes.h", 2863, lines.size());

    Set<String> unknownMnemonics = new HashSet<>();
    List<M68kMnemonic> parsedMnemonics = new ArrayList<>();

    Map<M68kMnemonic, String> missingRuntimeInfo = new HashMap<>();

    for (String line : lines) {
      final String trim = line.trim();
      final String[] mnemonicParts = trim.split("\"");
      if (mnemonicParts.length != 3) continue;

      String mnemonic = mnemonicParts[1];
      if (mnemonic.isEmpty() || " no-op".equals(mnemonic)) continue;

      IElementType elementType = findElementType(mnemonic);
      if (elementType == null) {
        if (LOG_UNKNOWN_MNEMONICS && unknownMnemonics.add(mnemonic)) {
          System.out.println("unknown mnemonic '" + mnemonic + "': " + trim);
        }
        continue;
      }

      final List<String> split = StringUtil.split(trim, "{");
      assertEquals(split.size() + " parts: cannot parse '" + trim + "'", 4, split.size());

      // Operands ----------------------------
      M68kMnemonicRegistryGeneratorParser.Operands operands = M68kMnemonicRegistryGeneratorParser.mapOperands(split.get(1));
      int unknownOperandIndex = operands.unknownOperandIndex();

      List<String> lastSplit = StringUtil.split(split.get(3), ",");

      // DataSize
      String dataSizeBlockText = StringUtil.substringAfter(lastSplit.get(2), "|");
      assertNotNull(trim, dataSizeBlockText);
      final String dataSizeText = StringUtil.substringBefore(dataSizeBlockText, "|");
      assertNotNull(trim, dataSizeText);
      Set<M68kDataSize> dataSizes = M68kMnemonicRegistryGeneratorParser.mapDataSizes(dataSizeText);

      // CPU
      String cpuText = StringUtil.substringBefore(lastSplit.get(3), "}");
      assertNotNull(cpuText);
      final Set<M68kCpu> m68kCpus = M68kMnemonicRegistryGeneratorParser.mapCpuSet(cpuText);
      if (m68kCpus == null || m68kCpus.isEmpty()) {
        if (!SKIP_UNSUPPORTED_CPUS && elementType != null)
          System.out.println("skip entry for unknown CPU '" + cpuText + "': " + trim);
        continue;
      }
      boolean deprecated = cpuText.contains("malias");

      if (isSupportedCpu(m68kCpus)) {
        if (unknownOperandIndex >= 0) {
          if (SKIP_UNKNOWN_OPERANDS) {
            System.out.println("skipping unknown operand " + (unknownOperandIndex + 1) + ": " + trim);
            continue;
          }
          fail("unknown operand " + (unknownOperandIndex + 1) + ": " + trim);
        }
      }

      if (unknownOperandIndex >= 0) {
        continue;
      }

      M68kMnemonicRegistryRuntimeParser.M68MnemonicRuntimeInfo m68MnemonicRuntimeInfo =
        M68kMnemonicRegistryRuntimeParser.find(elementType, operands, dataSizes, m68kCpus);

      M68kMnemonic m68kMnemonic = new M68kMnemonic(elementType,
        dataSizes,
        operands.first(),
        operands.second(),
        operands.third(),
        operands.fourth(),
        m68kCpus,
        deprecated, m68MnemonicRuntimeInfo.privilegedType(),
        m68MnemonicRuntimeInfo.controlFlow(),
        m68MnemonicRuntimeInfo.affected(), m68MnemonicRuntimeInfo.tested());

      parsedMnemonics.add(m68kMnemonic);

      // store text for missing entry in M68kMnemonicRegistryRuntimeParser data
      if (LOG_NO_RUNTIME_INFO && m68MnemonicRuntimeInfo == M68kMnemonicRegistryRuntimeParser.NO_ENTRY) {
        String mnemonicText = StringUtil.wrapWithDoubleQuote(mnemonic) + "," + StringUtil.repeat(" ", Math.max(1, 9 - mnemonic.length()));

        String operandStripText = StringUtil.substringBefore(split.get(1), "}");
        assertNotNull(split.get(1), operandStripText);
        String operandText = "{" + operandStripText + "}," + StringUtil.repeat(" ", Math.max(1, 9 - operandStripText.length()));

        String filterDataSizeText = dataSizeText.startsWith("CF") ? dataSizeText.substring(2) : dataSizeText;
        String formatDataSizeText = filterDataSizeText + "," + StringUtil.repeat(" ", Math.max(1, 7 - filterDataSizeText.length()));

        String filterCpuText = M68kMnemonicRegistryGeneratorParser.filterCpuText(cpuText);
        String formatCpuText = filterCpuText + "," + StringUtil.repeat(" ", Math.max(1, 15 - filterCpuText.length()));

        String runTimeInfoText = mnemonicText + operandText + formatDataSizeText + formatCpuText +
          "\nNONE,       NOTHING";
        missingRuntimeInfo.put(m68kMnemonic, runTimeInfoText);
      }
    }

    M68kMnemonicRegistryRuntimeParser.assertAllUsed();

    assertEquals("total parsed mnemonic count", 390, parsedMnemonics.size());

    List<M68kMnemonic> normalizedMnemonics = splitLongBranchVariants(parsedMnemonics);
    assertEquals("total normalized mnemonic count", 408, normalizedMnemonics.size());

    List<M68kMnemonic> cleanupMnemonics = cleanupMnemonics(normalizedMnemonics);
    assertEquals("total cleanup mnemonic count", 368, cleanupMnemonics.size());

    dumpCode(cleanupMnemonics, missingRuntimeInfo);
  }

  private static List<M68kMnemonic> splitLongBranchVariants(List<M68kMnemonic> parsedMnemonics) {
    // vasm's SBWL/m68000up branch entries include `.l`, but MC68000/010 cannot encode that form.
    List<M68kMnemonic> result = new ArrayList<>(parsedMnemonics.size() + 18);

    for (M68kMnemonic mnemonic : parsedMnemonics) {
      if (!isCombinedBranchVariantFor68000(mnemonic)) {
        result.add(mnemonic);
        continue;
      }

      result.add(withDataSizesAndCpus(mnemonic, M68kDataSize.GROUP_SBW, M68kCpu.GROUP_68000_UP));
      result.add(withDataSizesAndCpus(mnemonic, M68kDataSize.GROUP_L, M68kCpu.GROUP_68020_UP_WITH_CPU32));
    }

    return result;
  }

  private static boolean isCombinedBranchVariantFor68000(M68kMnemonic mnemonic) {
    return mnemonic.firstOperand() == M68kOperand.BRANCH_DESTINATION &&
      mnemonic.controlFlow() == M68kMnemonic.ControlFlow.BRANCH &&
      mnemonic.dataSizes().equals(M68kDataSize.GROUP_SBWL) &&
      mnemonic.cpus().equals(M68kCpu.GROUP_68000_UP);
  }

  private static M68kMnemonic withDataSizesAndCpus(M68kMnemonic mnemonic, Set<M68kDataSize> dataSizes, Set<M68kCpu> cpus) {
    return new M68kMnemonic(
      mnemonic.elementType(), dataSizes, mnemonic.firstOperand(), mnemonic.secondOperand(),
      mnemonic.thirdOperand(), mnemonic.fourthOperand(), cpus,
      mnemonic.deprecated(), mnemonic.privilegedType(), mnemonic.controlFlow(), mnemonic.affected(), mnemonic.tested());
  }

  private static List<M68kMnemonic> cleanupMnemonics(List<M68kMnemonic> parsedMnemonics) {
    if (LOG_MNEMONIC_CLEANUP) printDivider();

    List<M68kMnemonic> cleanupMnemonics = new ArrayList<>();

    // skip duplicate entries for bset,bclr,bchg with ALTERABLE_MEMORY_CF vs. ALTERABLE_MEMORY
    // both have the exact same of address modes ATM, so it's a full duplicate
    for (M68kMnemonic m68kMnemonic : parsedMnemonics) {
      boolean skip = false;
      for (M68kMnemonic existing : parsedMnemonics) {
        if (matchingMnemonic(existing, m68kMnemonic) &&
          existing.firstOperand() == m68kMnemonic.firstOperand() &&
          m68kMnemonic.secondOperand() == M68kOperand.ALTERABLE_MEMORY_CF && existing.secondOperand() == M68kOperand.ALTERABLE_MEMORY &&
          existing.thirdOperand() == m68kMnemonic.thirdOperand() && existing.fourthOperand() == m68kMnemonic.fourthOperand()) {
          if (LOG_MNEMONIC_CLEANUP) {
            System.out.println("skip ALTERABLE_MEMORY(CF) duplication:");
            System.out.println("  entry:    " + m68kMnemonic);
            System.out.println("  existing: " + existing);
            System.out.println();
          }
          skip = true;
          break;
        }
      }
      if (!skip) cleanupMnemonics.add(m68kMnemonic);
    }
    assertEquals("skip ALTERABLE_MEMORY(CF) duplication difference count", 3, parsedMnemonics.size() - cleanupMnemonics.size());


    // cleanup duplicates for addressing modes (due to separate entries for CF), e.g., "IM,_D" vs. "IM,AD"
    List<M68kMnemonic> toRemove = new ArrayList<>();
    for (M68kMnemonic m68kMnemonic : cleanupMnemonics) {
      boolean skip = false;
      for (M68kMnemonic existing : cleanupMnemonics) {
        if (matchingMnemonic(existing, m68kMnemonic) &&
          operandAddressModesOverlap(m68kMnemonic, existing)) {
          if (LOG_MNEMONIC_CLEANUP) {
            System.out.println("  entry:    " + m68kMnemonic);
            System.out.println("  existing: " + existing);
            System.out.println();
          }
          skip = true;
          break;
        }
      }
      if (skip) toRemove.add(m68kMnemonic);
    }
    assertEquals("operand address modes overlap count", 37, toRemove.size());
    cleanupMnemonics.removeAll(toRemove);


    // SANITY CHECK: there must be no _CF operands leftover
    Set<M68kOperand> CF_OPERANDS = EnumSet.of(M68kOperand.ALTERABLE_DATA_CF, M68kOperand.ALTERABLE_MEMORY_CF);
    for (M68kMnemonic cleanupMnemonic : cleanupMnemonics) {
      assertFalse("must not use _CF operand: " + cleanupMnemonic,
        List.of(cleanupMnemonic.firstOperand(), cleanupMnemonic.secondOperand(), cleanupMnemonic.thirdOperand(), cleanupMnemonic.fourthOperand())
          .stream().anyMatch(CF_OPERANDS::contains));
    }

    // SANITY CHECK: no leftover overlap in address modes
    for (M68kMnemonic first : cleanupMnemonics) {
      for (M68kMnemonic second : cleanupMnemonics) {
        assertFalse("must not have overlap address modes: \n" + first + "\n" + second,
          matchingMnemonic(first, second) && operandAddressModesOverlap(first, second));
      }
    }

    return cleanupMnemonics;
  }

  private static boolean matchingMnemonic(M68kMnemonic existing, M68kMnemonic m68kMnemonic) {
    return existing.elementType() == m68kMnemonic.elementType() &&
      existing.dataSizes().equals(m68kMnemonic.dataSizes()) &&
      existing.cpus().equals(m68kMnemonic.cpus()) &&
      existing.hasFirstOperand() == m68kMnemonic.hasFirstOperand() &&
      existing.hasSecondOperand() == m68kMnemonic.hasSecondOperand() &&
      existing.hasThirdOperand() == m68kMnemonic.hasThirdOperand() &&
      existing.hasFourthOperand() == m68kMnemonic.hasFourthOperand();
  }

  private static boolean operandAddressModesOverlap(M68kMnemonic firstMnemonic, M68kMnemonic secondMnemonic) {
    if (firstMnemonic == secondMnemonic) return false;

    boolean hasOperands = false;
    for (int i = 0; i < 4; i++) {
      M68kOperand firstOperand = getOperand(firstMnemonic, i);
      M68kOperand secondOperand = getOperand(secondMnemonic, i);
      if (firstOperand == M68kOperand.NONE && secondOperand == M68kOperand.NONE) continue;
      hasOperands = true;
      if (firstOperand != secondOperand && !addressModesOverlap(firstOperand, secondOperand, "OVERLAP at operand " + (i + 1))) {
        return false;
      }
    }

    return hasOperands;
  }

  private static M68kOperand getOperand(M68kMnemonic mnemonic, int index) {
    return switch (index) {
      case 0 -> mnemonic.firstOperand();
      case 1 -> mnemonic.secondOperand();
      case 2 -> mnemonic.thirdOperand();
      case 3 -> mnemonic.fourthOperand();
      default -> throw new IllegalArgumentException("invalid operand index: " + index);
    };
  }

  private static boolean addressModesOverlap(M68kOperand first, M68kOperand second, String reason) {
    if (first == M68kOperand.NONE || second == M68kOperand.NONE) return false;

    boolean overlap = second.getAddressModes().containsAll(first.getAddressModes());
    if (overlap && LOG_MNEMONIC_CLEANUP) System.out.println(reason);
    return overlap;
  }

  private static @Nullable IElementType findElementType(String mnemonic) {
    return ContainerUtil.find(M68kTokenGroups.INSTRUCTIONS.getTypes(),
      iElementType -> iElementType.toString().equals(mnemonic));
  }

  private static boolean isSupportedCpu(Set<M68kCpu> cpus) {
    return ContainerUtil.intersects(cpus, SUPPORTED_CPUS);
  }

  private static void printDivider() {
    System.out.println();
    System.out.println(StringUtil.repeat("-", 120));
  }

  private void dumpCode(List<M68kMnemonic> mnemonics, Map<M68kMnemonic, String> missingRuntimeInfo) {
    int supportedMnemonics = ContainerUtil.filter(mnemonics, m68kMnemonic -> isSupportedCpu(m68kMnemonic.cpus())).size();
    assertEquals("supported mnemonic count", 308, supportedMnemonics);

    if (LOG_NO_RUNTIME_INFO) {
      printDivider();

      IElementType lastElementType = null;
      for (M68kMnemonic mnemonic : mnemonics) {
        Set<M68kCpu> cpus = mnemonic.cpus();
        if (SKIP_UNSUPPORTED_CPUS && !isSupportedCpu(cpus)) continue;

        String missingInfoText = missingRuntimeInfo.get(mnemonic);
        if (missingInfoText != null) {
          IElementType elementType = mnemonic.elementType();
          if (elementType != lastElementType) {
            System.out.println();
          }

          System.out.println(missingInfoText);
          lastElementType = elementType;
        }
      }
    }

    printDivider();

    System.out.println("    MultiMap<IElementType, M68kMnemonic> mnemonics = MultiMap.createLinked();\n");
    System.out.println("// Total mnemonics: " + supportedMnemonics);

    IElementType lastElementType = null;
    for (M68kMnemonic mnemonic : mnemonics) {
      Set<M68kCpu> cpus = mnemonic.cpus();
      if (SKIP_UNSUPPORTED_CPUS && !isSupportedCpu(cpus)) continue;

      String mnemonicText = StringUtil.toUpperCase(mnemonic.elementType().toString());
      if (lastElementType != mnemonic.elementType()) {
        System.out.println("\n// " + mnemonicText + " " + StringUtil.repeatSymbol('-', 80 - 4 - mnemonicText.length()));
      }

      String tokenText = "M68kTokenTypes." + mnemonicText;
      String dataSizeText = getDataSizeText(mnemonic);
      String cpuText = getCpuText(cpus);

      System.out.println();
      System.out.print("create(mnemonics, " + tokenText + ")");
      if (dataSizeText != null) {
        System.out.println(".dataSizes(" + dataSizeText + ")");
      } else {
        System.out.println();
      }
      System.out.print(getOperandBuilderCalls(mnemonic));
      System.out.println();
      if (cpuText != null) {
        System.out.println(".cpus(" + cpuText + ")");
      }
      if (mnemonic.deprecated()) {
        System.out.println(".deprecated()");
      }
      if (M68kMnemonicPredicates.privilegedAny().test(mnemonic)) {
        System.out.println(".privileged(M68kMnemonic.PrivilegedType." + mnemonic.privilegedType().name() + ")");
      }
      if (mnemonic.controlFlow() != M68kMnemonic.ControlFlow.NOTHING) {
        System.out.println(".controlFlow(M68kMnemonic.ControlFlow." + mnemonic.controlFlow().name() + ")");
      }
      if (mnemonic.affected() != M68kMnemonic.ConditionCodes.NONE_AFFECTED) {
        System.out.println(".affected(\"" + mnemonic.affected().toString() + "\")");
      }
      if (mnemonic.tested() != M68kMnemonic.ConditionCodes.NONE_AFFECTED) {
        System.out.println(".tested(\"" + mnemonic.tested().toString() + "\")");
      }
      System.out.println(".build();");

      lastElementType = mnemonic.elementType();
    }

    System.out.println();
    System.out.println("    registry = freezeMnemonics(mnemonics);");
    System.out.println();
  }

  private static String getOperandBuilderCalls(M68kMnemonic mnemonic) {
    StringBuilder result = new StringBuilder();
    if (mnemonic.hasFirstOperand()) result.append(".first(").append(mnemonic.firstOperand().name()).append(')');
    if (mnemonic.hasSecondOperand()) result.append(".second(").append(mnemonic.secondOperand().name()).append(')');
    if (mnemonic.hasThirdOperand()) result.append(".third(").append(mnemonic.thirdOperand().name()).append(')');
    if (mnemonic.hasFourthOperand()) result.append(".fourth(").append(mnemonic.fourthOperand().name()).append(')');
    return result.toString();
  }

  private static @Nullable String getCpuText(Set<M68kCpu> cpus) {
    if (M68kCpu.GROUP_68000_UP.equals(cpus)) {
      return null;
    }

    if (M68kCpu.GROUP_68010_UP.equals(cpus)) {
      return "GROUP_68010_UP";
    }
    if (M68kCpu.GROUP_68020_UP.equals(cpus)) {
      return "GROUP_68020_UP";
    }

    if (M68kCpu.GROUP_68020_UP_WITH_CPU32.equals(cpus)) {
      return "GROUP_68020_UP_WITH_CPU32";
    }

    if (M68kCpu.GROUP_CPU32.equals(cpus)) {
      return "GROUP_CPU32";
    }

    // do not output non-supported CPUs (e.g., LPSTOP with 'm68060|cpu32|apollo', but only CPU32 is supported)
    List<M68kCpu> supportedCpus = ContainerUtil.filter(cpus, SUPPORTED_CPUS::contains);
    return "EnumSet.of(" + StringUtil.join(supportedCpus, m68kCpu -> "M68kCpu." + m68kCpu.name(), ", ") + ")";
  }


  private static @Nullable String getDataSizeText(M68kMnemonic mnemonic) {
    final Set<M68kDataSize> dataSizes = mnemonic.dataSizes();

    if (M68kDataSize.GROUP_UNSIZED.equals(dataSizes)) {
      return null;
    } else if (M68kDataSize.GROUP_SBWL.equals(dataSizes)) {
      return "GROUP_SBWL";
    } else if (M68kDataSize.GROUP_SBW.equals(dataSizes)) {
      return "GROUP_SBW";
    } else if (M68kDataSize.GROUP_BWL.equals(dataSizes)) {
      return "GROUP_BWL";
    } else if (M68kDataSize.GROUP_WL.equals(dataSizes)) {
      return "GROUP_WL";
    } else if (M68kDataSize.GROUP_S.equals(dataSizes)) {
      return "GROUP_S";
    } else if (M68kDataSize.GROUP_B.equals(dataSizes)) {
      return "GROUP_B";
    } else if (M68kDataSize.GROUP_W.equals(dataSizes)) {
      return "GROUP_W";
    } else if (M68kDataSize.GROUP_L.equals(dataSizes)) {
      return "GROUP_L";
    }
    return "EnumSet.of(" + StringUtil.join(dataSizes, dataSize -> "M68kDataSize." + dataSize.name(), ", ") + ")";
  }

}
