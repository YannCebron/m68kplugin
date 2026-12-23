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

import com.intellij.psi.PsiFile;
import com.intellij.psi.tree.IElementType;
import com.intellij.testFramework.LightPlatformTestCase;
import com.intellij.util.containers.ContainerUtil;
import com.intellij.util.containers.MultiMap;
import com.yanncebron.m68kplugin.parser.MnemonicGeneratedParserDataTest;

import java.util.Collection;
import java.util.Map;
import java.util.Set;

/**
 * See also {@link MnemonicGeneratedParserDataTest} checking that each variant returns entry via {@link M68kMnemonicRegistry#find}.
 */
@SuppressWarnings("deprecation")
public class M68kMnemonicRegistryTest extends LightPlatformTestCase {

  private final M68kMnemonicRegistry instance = M68kMnemonicRegistry.getInstance();

  public void testAllInstructionsHaveMnemonicsAndCheckMnemonicFlags() {
    int totalDeprecated = 0;

    long totalNone = 0;
    long totalPrivileged = 0;
    long totalPrivileged68010Above = 0;

    int totalSpecialRegisterOperands = 0;

    long totalControlFlowTrap = 0;
    long totalControlFlowTrapReturn = 0;
    long totalControlFlowBranch = 0;
    long totalControlFlowJump = 0;
    long totalControlFlowReturn = 0;

    for (IElementType instructionsType : M68kTokenGroups.INSTRUCTIONS.getTypes()) {
      final Collection<M68kMnemonic> all = instance.findAll(instructionsType);
      assertFalse("no mnemonics for '" + instructionsType + "'", all.isEmpty());

      for (M68kMnemonic m68kMnemonic : all) {
        if (m68kMnemonic.hasSecondOperand()) {
          assertTrue(m68kMnemonic + " has secondOperand, but no firstOperand", m68kMnemonic.hasFirstOperand());
        }
      }

      totalDeprecated += ContainerUtil.count(all, M68kMnemonic::deprecated);

      totalNone += all.stream().filter(M68kMnemonicPredicates.privilegedAny().negate()).count();
      totalPrivileged += all.stream().filter(M68kMnemonicPredicates.privileged()).count();
      totalPrivileged68010Above += all.stream().filter(M68kMnemonicPredicates.privileged68010Above()).count();

      totalSpecialRegisterOperands += ContainerUtil.count(all, M68kMnemonic::hasSpecialRegisterOperands);

      totalControlFlowTrap += all.stream().filter(mnemonic -> mnemonic.controlFlow() == M68kMnemonic.ControlFlow.TRAP).count();
      totalControlFlowTrapReturn += all.stream().filter(mnemonic -> mnemonic.controlFlow() == M68kMnemonic.ControlFlow.TRAP_RETURN).count();
      totalControlFlowBranch += all.stream().filter(mnemonic -> mnemonic.controlFlow() == M68kMnemonic.ControlFlow.BRANCH).count();
      totalControlFlowJump += all.stream().filter(mnemonic -> mnemonic.controlFlow() == M68kMnemonic.ControlFlow.JUMP).count();
      totalControlFlowReturn += all.stream().filter(mnemonic -> mnemonic.controlFlow() == M68kMnemonic.ControlFlow.RETURN).count();

      // "unique" mnemonic requires a set of same attribute values (safety net for manual runtime data)
      MultiMap<String, M68kMnemonic> byName = MultiMap.create();
      for (M68kMnemonic m68kMnemonic : all) {
        byName.putValue(m68kMnemonic.getExternalName(), m68kMnemonic);
      }
      for (Map.Entry<String, Collection<M68kMnemonic>> entry : byName.entrySet()) {
        Collection<M68kMnemonic> values = entry.getValue();
        M68kMnemonic first = ContainerUtil.getFirstItem(values);

        M68kMnemonic.PrivilegedType privilegedType = first.privilegedType();
        M68kMnemonic.ControlFlow controlFlow = first.controlFlow();
        M68kMnemonic.ConditionCodes affected = first.affected();
        M68kMnemonic.ConditionCodes tested = first.tested();

        for (M68kMnemonic value : values) {
          assertEquals("Privileged mismatch: " + value, privilegedType, value.privilegedType());
          assertEquals("ControlFlow mismatch: " + value, controlFlow, value.controlFlow());
          assertEquals("Affected CC mismatch: " + value, affected, value.affected());
          assertEquals("Tested CC mismatch: " + value, tested, value.tested());
        }
      }
    }

    assertEquals(4, totalDeprecated);

    assertEquals(295, totalNone);
    assertEquals(17, totalPrivileged);
    assertEquals(1, totalPrivileged68010Above);
    assertEquals(313, totalNone + totalPrivileged + totalPrivileged68010Above);

    assertEquals(18, totalSpecialRegisterOperands);

    assertEquals(70, totalControlFlowTrap);
    assertEquals(1, totalControlFlowTrapReturn);
    assertEquals(55, totalControlFlowBranch);
    assertEquals(3, totalControlFlowJump);
    assertEquals(4, totalControlFlowReturn);
  }

  public void testBranchLongSizeRequires68020OrCpu32() {
    for (IElementType instructionType : M68kTokenGroups.BCC_INSTRUCTIONS.getTypes()) {
      assertBranchVariants(instructionType);
    }
    assertBranchVariants(M68kTokenTypes.BRA);
    assertBranchVariants(M68kTokenTypes.BSR);
  }

  private void assertBranchVariants(IElementType instructionType) {
    Collection<M68kMnemonic> branches = instance.findAll(instructionType);
    M68kMnemonic shortVariant = ContainerUtil.find(branches, mnemonic -> mnemonic.dataSizes().equals(M68kDataSize.GROUP_SBW));
    M68kMnemonic longVariant = ContainerUtil.find(branches, mnemonic -> mnemonic.dataSizes().equals(M68kDataSize.GROUP_L));

    assertEquals(instructionType.toString(), 2, branches.size());
    assertNotNull(instructionType.toString(), shortVariant);
    assertNotNull(instructionType.toString(), longVariant);
    assertEquals(M68kCpu.GROUP_68000_UP, shortVariant.cpus());
    assertEquals(M68kCpu.GROUP_68020_UP_WITH_CPU32, longVariant.cpus());
  }

  public void testFindAllIsEmptyForUnknownElementType() {
    assertEmpty(instance.findAll(M68kTokenTypes.ADDWATCH));
  }

  public void testFindBkptError() {
    doTestFind("bkpt ^", null);
  }

  public void testFindBkptNoMatchNoOperands() {
    doTestFind("bkpt", null);
  }

  public void testFindBkptNoMatchWrongOperand() {
    doTestFind("bkpt something", null);
  }

  public void testFindBkpt() {
    doTestFind("bkpt #2",
      new M68kMnemonic(M68kTokenTypes.BKPT, M68kDataSize.GROUP_UNSIZED,
        M68kOperand.QUICK_IMMEDIATE, M68kOperand.NONE,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68010_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.TRAP,
        M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testFindAslAlterableMemory() {
    doTestFind("asl $42",
      new M68kMnemonic(M68kTokenTypes.ASL, M68kDataSize.GROUP_W,
        M68kOperand.ALTERABLE_MEMORY, M68kOperand.NONE,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.parseAffected("*****"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testChk() {
    doTestFind("chk d0,d0",
      new M68kMnemonic(M68kTokenTypes.CHK, M68kDataSize.GROUP_W,
        M68kOperand.DATA, M68kOperand.DATA_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.TRAP,
        M68kMnemonic.ConditionCodes.parseAffected("-*UUU"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testChkDataSizeLong() {
    doTestFind("chk.l d0,d0",
      new M68kMnemonic(M68kTokenTypes.CHK, M68kDataSize.GROUP_L,
        M68kOperand.DATA, M68kOperand.DATA_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68020_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.TRAP,
        M68kMnemonic.ConditionCodes.parseAffected("-*UUU"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testRtd() {
    doTestFind("rtd #1",
      new M68kMnemonic(M68kTokenTypes.RTD, M68kDataSize.GROUP_UNSIZED,
        M68kOperand.QUICK_IMMEDIATE, M68kOperand.NONE,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68010_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.RETURN,
        M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testRtm() {
    doTestFind("rtm d0",
      new M68kMnemonic(M68kTokenTypes.RTM, M68kDataSize.GROUP_UNSIZED,
        M68kOperand.DATA_OR_ADDRESS_REGISTER, M68kOperand.NONE,
        M68kOperand.NONE, M68kOperand.NONE,
        Set.of(M68kCpu.M_68020), false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.RETURN,
        M68kMnemonic.ConditionCodes.parseAffected("EEEEE"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testFindAslDnDn() {
    doTestFind("asl d0,d1",
      new M68kMnemonic(M68kTokenTypes.ASL, M68kDataSize.GROUP_BWL,
        M68kOperand.DATA_REGISTER, M68kOperand.DATA_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.parseAffected("*****"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testFindAslQuickDn() {
    doTestFind("asl #1,d1",
      new M68kMnemonic(M68kTokenTypes.ASL, M68kDataSize.GROUP_BWL,
        M68kOperand.QUICK_IMMEDIATE, M68kOperand.DATA_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.parseAffected("*****"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testFindAslDn() {
    doTestFind("asl d1",
      new M68kMnemonic(M68kTokenTypes.ASL, M68kDataSize.GROUP_BWL,
        M68kOperand.DATA_REGISTER, M68kOperand.NONE,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.parseAffected("*****"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testFindImmediateAlterableData() {
    // second match: `<DATA>,Dn`
    doTestFind("cmp.b #42,d0",
      new M68kMnemonic(M68kTokenTypes.CMP, M68kDataSize.GROUP_BWL,
        M68kOperand.IMMEDIATE, M68kOperand.ALTERABLE_DATA,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.parseAffected("-****"), M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testFindMoveaArdAlterable() {
    // do not match deprecated <ADDRESS_REGISTER>,<ALTERABLE>
    doTestFind("movea.w a0,a0",
      new M68kMnemonic(M68kTokenTypes.MOVEA, M68kDataSize.GROUP_WL,
        M68kOperand.ALL, M68kOperand.ADDRESS_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  // matching via M68kAdmWithRrd
  public void testFindExg() {
    doTestFind("exg a0,a1",
      new M68kMnemonic(M68kTokenTypes.EXG, M68kDataSize.GROUP_L,
        M68kOperand.ADDRESS_REGISTER, M68kOperand.ADDRESS_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED));

    doTestFind("exg d0,a1",
      new M68kMnemonic(M68kTokenTypes.EXG, M68kDataSize.GROUP_L,
        M68kOperand.DATA_REGISTER, M68kOperand.ADDRESS_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED));

    doTestFind("exg a1,d0",
      new M68kMnemonic(M68kTokenTypes.EXG, M68kDataSize.GROUP_L,
        M68kOperand.ADDRESS_REGISTER, M68kOperand.DATA_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED));

    doTestFind("exg d0,d1",
      new M68kMnemonic(M68kTokenTypes.EXG, M68kDataSize.GROUP_L,
        M68kOperand.DATA_REGISTER, M68kOperand.DATA_REGISTER,
        M68kOperand.NONE, M68kOperand.NONE,
        M68kCpu.GROUP_68000_UP, false,
        M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
        M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED));
  }

  public void testFindReturnsNullOnParseError() {
    // Incomplete instruction with missing operand — should parse with error elements
    doTestFind("add.b", null);
  }

  private void doTestFind(String instructionText, M68kMnemonic expectedMnemonic) {
    PsiFile psiFile = createLightFile("a.s", " " + instructionText);
    final M68kPsiElement instruction = M68kPsiTreeUtil.getContainingInstructionOrDirective(psiFile.findElementAt(2));
    assertNotNull(instructionText, instruction);
    final M68kInstruction m68kInstruction = assertInstanceOf(instruction, M68kInstruction.class);

    final M68kMnemonic m68kMnemonic = instance.find(m68kInstruction);
    assertEquals(expectedMnemonic, m68kMnemonic);
  }

}