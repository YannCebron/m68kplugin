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
import com.intellij.testFramework.UsefulTestCase;
import com.intellij.util.containers.ContainerUtil;
import org.jetbrains.annotations.Nullable;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

/**
 * Provides additional runtime information from {@code M68kMnemonicRegistryRuntimeData.txt}.
 */
final class M68kMnemonicRegistryRuntimeParser {

  private static final String RUNTIME_DATA_PATH = "/Users/yann/idea-ultimate/m68kplugin/tests/com/yanncebron/m68kplugin/lang/psi/M68kMnemonicRegistryRuntimeData.txt";

  private static List<M68kMnemonicRuntimeData> allRuntimeData = null;

  record M68MnemonicRuntimeInfo(M68kMnemonic.PrivilegedType privilegedType,
                                M68kMnemonic.ControlFlow controlFlow,
                                M68kMnemonic.ConditionCodes affected, M68kMnemonic.ConditionCodes tested) {
  }

  /**
   * No runtime info available.
   */
  static final M68MnemonicRuntimeInfo NO_ENTRY = new M68MnemonicRuntimeInfo(
    M68kMnemonic.PrivilegedType.NONE, M68kMnemonic.ControlFlow.NOTHING,
    M68kMnemonic.ConditionCodes.NONE_AFFECTED, M68kMnemonic.ConditionCodes.NONE_AFFECTED
  );

  static M68MnemonicRuntimeInfo find(IElementType elementType, M68kMnemonicRegistryGeneratorParser.Operands operands,
                                    Set<M68kDataSize> dataSizes, Set<M68kCpu> m68kCpus) {
    List<M68kMnemonicRuntimeData> runtimeData = getAllRuntimeData();
    M68kMnemonicRuntimeData m68kMnemonicRuntimeData = ContainerUtil.find(runtimeData, it ->
      it.elementType == elementType &&
        it.firstOperand == operands.first() &&
        it.secondOperand == operands.second() &&
        it.thirdOperand == operands.third() &&
        it.fourthOperand == operands.fourth() &&
        it.dataSizes.equals(dataSizes) &&
        it.cpus.equals(m68kCpus));

    if (m68kMnemonicRuntimeData == null) {
      return NO_ENTRY;
    }

    runtimeData.remove(m68kMnemonicRuntimeData);

    return new M68MnemonicRuntimeInfo(m68kMnemonicRuntimeData.privilegedType, m68kMnemonicRuntimeData.controlFlow,
      m68kMnemonicRuntimeData.affected, m68kMnemonicRuntimeData.tested);
  }

  static void assertAllUsed() {
    UsefulTestCase.assertEmpty(allRuntimeData);
  }

  private static List<M68kMnemonicRuntimeData> getAllRuntimeData() {
    if (allRuntimeData == null) {
      allRuntimeData = readRuntimeData();
    }
    return allRuntimeData;
  }

  private static List<M68kMnemonicRuntimeData> readRuntimeData() {
    List<M68kMnemonicRuntimeData> data = new ArrayList<>();

    List<String> lines;
    try {
      lines = Files.readAllLines(Paths.get(RUNTIME_DATA_PATH));
    } catch (IOException e) {
      throw new RuntimeException(e);
    }

    Iterator<String> it = lines.iterator();
    while (it.hasNext()) {
      String line = it.next();
      if (!line.startsWith("\"")) continue;

      List<String> split = StringUtil.split(line, ", ");

      String mnemonic = StringUtil.unquoteString(split.get(0).strip());
      IElementType elementType = findElementType(mnemonic);
      M68kMnemonicRegistryGeneratorParser.Operands operands = M68kMnemonicRegistryGeneratorParser.mapOperands(split.get(1).strip());
      Set<M68kDataSize> dataSizes = M68kMnemonicRegistryGeneratorParser.mapDataSizes(split.get(2).strip());
      Set<M68kCpu> m68kCpus = M68kMnemonicRegistryGeneratorParser.mapCpuSet(split.get(3).strip());

      line = it.next();
      split = StringUtil.split(line, ", ");

      M68kMnemonic.PrivilegedType privilegedType;
      M68kMnemonic.ControlFlow controlFlow;
      M68kMnemonic.ConditionCodes affected = M68kMnemonic.ConditionCodes.NONE_AFFECTED;
      M68kMnemonic.ConditionCodes tested = M68kMnemonic.ConditionCodes.NONE_AFFECTED;
      try {
        String privilegedText = split.get(0).strip();
        privilegedType = "-".equals(privilegedText) ? M68kMnemonic.PrivilegedType.NONE : M68kMnemonic.PrivilegedType.valueOf(privilegedText);
        String controlFlowText = split.get(1).strip();
        controlFlow = "-".equals(controlFlowText) ? M68kMnemonic.ControlFlow.NOTHING : M68kMnemonic.ControlFlow.valueOf(controlFlowText);

        if (split.size() > 2) {
          String affectedValue = split.get(2).strip();
          if (!affectedValue.isEmpty()) {
            affected = M68kMnemonic.ConditionCodes.parseAffected(affectedValue);
          }
        }

        if (split.size() > 3) {
          String testedValue = split.get(3).strip();
          if (!testedValue.isEmpty()) {
            tested = M68kMnemonic.ConditionCodes.parseTested(testedValue);
          }
        }
      } catch (IllegalArgumentException e) {
        throw new IllegalArgumentException("error for '" + mnemonic + "' -> '" + line + "': " + e.getMessage());
      }

      data.add(
        new M68kMnemonicRuntimeData(elementType, operands.first(), operands.second(),
          operands.third(), operands.fourth(), dataSizes, m68kCpus,
          privilegedType, controlFlow, affected, tested));
    }

    assert data.size() == 294 : data.size();
    return data;
  }

  private static @Nullable IElementType findElementType(String mnemonic) {
    return ContainerUtil.find(M68kTokenGroups.INSTRUCTIONS.getTypes(),
      iElementType -> iElementType.toString().equals(mnemonic));
  }


  record M68kMnemonicRuntimeData(IElementType elementType,
                                 M68kOperand firstOperand, M68kOperand secondOperand,
                                 M68kOperand thirdOperand, M68kOperand fourthOperand,
                                 Set<M68kDataSize> dataSizes, Set<M68kCpu> cpus,
                                 M68kMnemonic.PrivilegedType privilegedType,
                                 M68kMnemonic.ControlFlow controlFlow,
                                 M68kMnemonic.ConditionCodes affected, M68kMnemonic.ConditionCodes tested) {
  }
}
