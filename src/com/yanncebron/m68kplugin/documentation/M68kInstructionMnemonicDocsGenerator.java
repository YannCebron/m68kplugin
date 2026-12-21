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

package com.yanncebron.m68kplugin.documentation;

import com.intellij.lang.documentation.DocumentationMarkup;
import com.intellij.openapi.util.text.StringUtil;
import com.intellij.openapi.util.text.Strings;
import com.intellij.psi.tree.IElementType;
import com.intellij.util.containers.ContainerUtil;
import com.yanncebron.m68kplugin.M68kBundle;
import com.yanncebron.m68kplugin.lang.psi.*;

import java.util.*;
import java.util.function.Predicate;

class M68kInstructionMnemonicDocsGenerator {

  private final Collection<M68kMnemonic> allMnemonics;
  private final M68kMnemonic instructionMnemonic;
  private final IElementType mnemonicElementType;

  private StringBuilder sb;

  M68kInstructionMnemonicDocsGenerator(M68kMnemonic mnemonic, boolean highlightMatching) {
    allMnemonics = mnemonic.hasSpecialRegisterOperands() ? Set.of(mnemonic) :
      ContainerUtil.filter(M68kMnemonicRegistry.getInstance().findAll(mnemonic.elementType()), m68kMnemonic -> !m68kMnemonic.hasSpecialRegisterOperands());
    assert !allMnemonics.isEmpty() : mnemonic;
    mnemonicElementType = mnemonic.elementType();
    instructionMnemonic = highlightMatching && allMnemonics.size() > 1 ? mnemonic : null;
  }

  M68kInstructionMnemonicDocsGenerator(IElementType elementType) {
    allMnemonics = M68kMnemonicRegistry.getInstance().findAll(elementType);
    assert !allMnemonics.isEmpty() : elementType;

    mnemonicElementType = elementType;
    instructionMnemonic = null;
  }

  /**
   * @param predicate to filter specific mnemonic variants
   * @see M68kMnemonicPredicates
   */
  String generateHtmlDoc(Predicate<M68kMnemonic> predicate) {
    sb = new StringBuilder();

    List<M68kMnemonic> filteredMnemonics = allMnemonics.stream().filter(predicate).toList();
    assert !filteredMnemonics.isEmpty() : predicate + " for " + allMnemonics;

    boolean allCpusSame = filteredMnemonics.stream().map(M68kMnemonic::cpus).distinct().count() == 1;

    M68kMnemonic firstMnemonic = ContainerUtil.getFirstItem(filteredMnemonics);
    sb.append(DocumentationMarkup.SECTIONS_START);

    if (allCpusSame) {
      appendCpuSection(firstMnemonic);
    }

    if (M68kMnemonicPredicates.privilegedAny().test(firstMnemonic)) {
      appendPrivilegedSection(firstMnemonic);
    }

    M68kMnemonic.ControlFlow controlFlow = firstMnemonic.controlFlow();
    if (controlFlow == M68kMnemonic.ControlFlow.TRAP || controlFlow == M68kMnemonic.ControlFlow.TRAP_RETURN) {
      appendControlFlowSection(firstMnemonic);
    }

    appendConditionalCodesSection(M68kBundle.message("documentation.section.condition.codes"),
      firstMnemonic.affected(), false);
    appendConditionalCodesSection(M68kBundle.message("documentation.section.condition.codes.tested"),
      firstMnemonic.tested(), true);

    sb.append(DocumentationMarkup.SECTIONS_END);
    appendBreak();

    Set<M68kAddressMode> addressModesToDisplay = EnumSet.noneOf(M68kAddressMode.class);
    for (M68kMnemonic mnemonic : filteredMnemonics) {
      for (M68kOperand operand : getOperands(mnemonic)) {
        if (operand == M68kOperand.NONE) continue;
        Set<M68kAddressMode> addressModes = operand.getAddressModes();
        if (addressModes.size() > 1) {
          addressModesToDisplay.addAll(addressModes);
        }
      }
    }

    for (Iterator<M68kMnemonic> iterator = filteredMnemonics.iterator(); iterator.hasNext(); ) {
      M68kMnemonic mnemonic = iterator.next();
      String style = instructionMnemonic == mnemonic ? "underline" : "";
      if (mnemonic.deprecated()) {
        style += " line-through";
      }
      if (!style.isEmpty()) {
        sb.append("<h4 style=\"text-decoration: ").append(style).append(";\">");
      } else {
        sb.append("<h4>");
      }

      String dataSizeText;
      if (mnemonic.dataSizes() == M68kDataSize.GROUP_UNSIZED) {
        dataSizeText = M68kDataSize.UNSIZED.getText();
      } else {
        String textWithoutDots = StringUtil.join(mnemonic.dataSizes(), M68kDataSize::getTextWithoutDot, "");
        if (mnemonic.dataSizes().size() == 1) {
          dataSizeText = "." + textWithoutDots;
        } else {
          dataSizeText = ".[" + textWithoutDots + "]";
        }
      }
      int dataSizeTextLength = dataSizeText.length();
      dataSizeText = StringUtil.escapeXmlEntities(dataSizeText); // "<unsized>"
      dataSizeText = dataSizeText.replace(".", M68kDocumentationUtil.NON_BREAK_PERIOD);

      sb.append("<code>");
      String mnemonicText = mnemonicElementType.toString();
      sb.append(StringUtil.toUpperCase(mnemonicText)).append(dataSizeText);

      List<M68kOperand> operands = getOperands(mnemonic);
      boolean hasOperands = operands.stream().anyMatch(operand -> operand != M68kOperand.NONE);
      if (hasOperands) {
        sb.append(StringUtil.repeat("&nbsp;", Math.max(1, 17 - mnemonicText.length() - dataSizeTextLength)));
        boolean firstOperand = true;
        for (M68kOperand operand : operands) {
          if (operand == M68kOperand.NONE) continue;
          appendOperand(operand, firstOperand ? "" : ",");
          firstOperand = false;
        }
      }

      sb.append("</code></h4>");

      if (!allCpusSame) {
        sb.append(DocumentationMarkup.SECTIONS_START);
        appendCpuSection(mnemonic);
        sb.append(DocumentationMarkup.SECTIONS_END);
      }

      boolean hasAddressModesTable = operands.stream()
        .anyMatch(operand -> operand != M68kOperand.NONE && operand.getAddressModes().size() > 1);
      if (!hasAddressModesTable) {
        if (iterator.hasNext()) {
          appendBreak();
        }
        continue;
      }

      sb.append("<table style=\"width: 100%;\"><tr>");
      sb.append("<th></th>");
      for (M68kAddressMode value : M68kAddressMode.values()) {
        if (!addressModesToDisplay.contains(value)) continue;

        sb.append("<th style=\"text-align:center;\">");
        // prevent 'abs.w' from breaking after 'period' on resize. yes, CSS simply won't work here
        sb.append(value.getNotation().replace(".", M68kDocumentationUtil.NON_BREAK_PERIOD));
        sb.append("</th>");
      }
      sb.append("</tr>");

      for (int i = 0; i < operands.size(); i++) {
        M68kOperand operand = operands.get(i);
        if (operand == M68kOperand.NONE) continue;
        appendAddressModes(M68kBundle.message("documentation.operand." + (i + 1)),
          addressModesToDisplay, operand.getAddressModes());
      }
      sb.append("</table>");

      appendBreak();
    }

    return sb.toString();
  }

  private static List<M68kOperand> getOperands(M68kMnemonic mnemonic) {
    return List.of(mnemonic.firstOperand(), mnemonic.secondOperand(), mnemonic.thirdOperand(), mnemonic.fourthOperand());
  }


  private void appendCpuSection(M68kMnemonic mnemonic) {
    sb.append(DocumentationMarkup.SECTION_HEADER_START);
    sb.append(M68kBundle.message("documentation.section.cpu"));
    sb.append(DocumentationMarkup.SECTION_SEPARATOR);
    M68kDocsGeneratorUtil.appendCpus(sb, mnemonic.cpus());
    sb.append(DocumentationMarkup.SECTION_END);
  }

  private void appendPrivilegedSection(M68kMnemonic mnemonic) {
    sb.append(DocumentationMarkup.SECTION_HEADER_START);
    sb.append(M68kBundle.message("documentation.section.privileged"));
    sb.append(DocumentationMarkup.SECTION_SEPARATOR);
    String message;
    if (M68kMnemonicPredicates.privileged68010Above().test(mnemonic)) {
      message = M68kBundle.message("cpu.group.GROUP_68010_UP");
    } else {
      message = M68kBundle.message("cpu.group.GROUP_68000_UP");
    }
    sb.append(message);
    sb.append(DocumentationMarkup.SECTION_END);
  }

  private void appendControlFlowSection(M68kMnemonic mnemonic) {
    sb.append(DocumentationMarkup.SECTION_HEADER_START);
    sb.append(M68kBundle.message("documentation.section.control.flow"));
    sb.append(DocumentationMarkup.SECTION_SEPARATOR);
    sb.append(mnemonic.controlFlow());
    sb.append(DocumentationMarkup.SECTION_END);
  }

  private void appendConditionalCodesSection(String sectionName,
                                             M68kMnemonic.ConditionCodes value,
                                             boolean skipIfNoneAffected) {
    if (skipIfNoneAffected && value == M68kMnemonic.ConditionCodes.NONE_AFFECTED) {
      return;
    }

    sb.append(DocumentationMarkup.SECTION_HEADER_START);
    sb.append(sectionName);
    sb.append(DocumentationMarkup.SECTION_SEPARATOR);

    if (value == M68kMnemonic.ConditionCodes.NONE_AFFECTED) {
      sb.append(M68kBundle.message("documentation.conditions.codes.not.affected"));
    } else {
      sb.append("<table><tr>");
      for (int i = 0; i < 5; i++) {
        sb.append("<th>");
        sb.append(M68kBundle.message("documentation.condition.codes.label." + i));
        sb.append("</th>");
      }
      sb.append("</tr>");

      sb.append("<tr>");
      for (Character tableText : value.getDisplayIds()) {
        sb.append("<td>");
        sb.append("&nbsp;");
        sb.append(tableText);
        sb.append("</td>");
      }
      sb.append("</tr></table>");

      int i = 0;
      for (String explanationText : value.getDisplayTexts()) {
        sb.append(M68kBundle.message("documentation.condition.codes.label." + i));
        sb.append("&nbsp;&ndash;&nbsp;");
        sb.append(explanationText);
        sb.append("<br/>");
        i++;
      }
    }

    sb.append(DocumentationMarkup.SECTION_END);
  }

  private void appendBreak() {
    sb.append("<br>");
  }

  private void appendOperand(M68kOperand m68kOperand, String prefix) {
    sb.append(prefix);
    sb.append(Strings.escapeXmlEntities(m68kOperand.getNotation()));
  }

  private void appendAddressModes(String label,
                                  Set<M68kAddressMode> addressModesToDisplay,
                                  Set<M68kAddressMode> addressModes) {
    if (addressModes.size() <= 1) return;

    sb.append("<tr>");
    DocumentationMarkup.SECTION_HEADER_CELL.attr("width", "15%").appendTo(sb);
    sb.append(label);
    sb.append("</td>");

    for (M68kAddressMode value : M68kAddressMode.values()) {
      if (!addressModesToDisplay.contains(value)) continue;

      sb.append("<td style=\"text-align:center;\">");
      if (addressModes.contains(value)) {
        sb.append(M68kDocumentationUtil.CHECK_MARK);
      }
      sb.append("</td>");
    }
    sb.append("</tr>");
  }

}
