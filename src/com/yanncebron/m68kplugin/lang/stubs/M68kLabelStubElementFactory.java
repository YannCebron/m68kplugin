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

package com.yanncebron.m68kplugin.lang.stubs;

import com.intellij.lang.LighterAST;
import com.intellij.lang.LighterASTNode;
import com.intellij.psi.PsiElement;
import com.intellij.psi.impl.source.tree.LightTreeUtil;
import com.intellij.psi.stubs.LightStubElementFactory;
import com.intellij.psi.stubs.StubElement;
import com.intellij.psi.tree.IElementType;
import com.intellij.psi.tree.TokenSet;
import com.yanncebron.m68kplugin.lang.M68kFileElementType;
import com.yanncebron.m68kplugin.lang.psi.M68kLabel;
import com.yanncebron.m68kplugin.lang.psi.M68kLabelBase;
import com.yanncebron.m68kplugin.lang.psi.M68kTokenGroups;
import com.yanncebron.m68kplugin.lang.psi.M68kTokenTypes;
import com.yanncebron.m68kplugin.lang.psi.M68kTypes;
import com.yanncebron.m68kplugin.lang.psi.impl.M68kLabelImpl;
import com.yanncebron.m68kplugin.lang.stubs.impl.M68kLabelStubImpl;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

final class M68kLabelStubElementFactory implements LightStubElementFactory<M68kLabelStub, M68kLabel> {

  static final M68kLabelStubElementFactory INSTANCE = new M68kLabelStubElementFactory();

  private static final TokenSet IGNORED_VALUE_TOKENS = TokenSet.orSet(
    TokenSet.WHITE_SPACE,
    M68kTokenGroups.DATA_SIZES
  );

  private M68kLabelStubElementFactory() {
  }

  @Override
  public @NotNull M68kLabelStub createStub(@NotNull LighterAST tree,
                                           @NotNull LighterASTNode node,
                                           @NotNull StubElement<?> parentStub) {
    final LighterASTNode idNode = LightTreeUtil.requiredChildOfType(tree, node, M68kTokenTypes.ID);
    final LighterASTNode parent = tree.getParent(node);
    assert parent != null;

    M68kLabelBase.LabelKind kind;
    String value = null;

    final IElementType tokenType = parent.getTokenType();
    if (tokenType == M68kFileElementType.INSTANCE) {
      kind = M68kLabelBase.LabelKind.GLOBAL;
    } else if (tokenType == M68kTypes.EQU_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.EQU;
      value = parseValue(tree, parent, M68kTokenTypes.EQU);
    } else if (tokenType == M68kTypes.EQUALS_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.EQUALS;
      value = parseValue(tree, parent, M68kTokenTypes.EQ_DIRECTIVE);
    } else if (tokenType == M68kTypes.MACRO_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.MACRO;
    } else if (tokenType == M68kTypes.SET_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.SET;
      value = parseValue(tree, parent, M68kTokenTypes.SET);
    } else if (tokenType == M68kTypes.EQUR_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.EQUR;
      value = parseValue(tree, parent, M68kTokenTypes.EQUR);
    } else if (tokenType == M68kTypes.REG_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.REG;
      value = parseValue(tree, parent, M68kTokenTypes.REG);
    } else if (tokenType == M68kTypes.FO_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.FO;
      value = parseValue(tree, parent, M68kTokenTypes.FO);
    } else if (tokenType == M68kTypes.SO_DIRECTIVE) {
      kind = M68kLabelBase.LabelKind.SO;
      value = parseValue(tree, parent, M68kTokenTypes.SO);
    } else {
      throw new IllegalArgumentException("unknown parent token type: " + tokenType);
    }

    return new M68kLabelStubImpl(parentStub, M68kTypes.LABEL,
      LightTreeUtil.toFilteredString(tree, idNode, null), kind, value);
  }

  @Override
  public @NotNull M68kLabelStub createStub(@NotNull M68kLabel psi,
                                           @Nullable StubElement<? extends PsiElement> parentStub) {
    return new M68kLabelStubImpl(parentStub, M68kTypes.LABEL,
      psi.getName(), psi.getLabelKind(), psi.getValue());
  }

  @Override
  public @NotNull M68kLabel createPsi(@NotNull M68kLabelStub stub) {
    return new M68kLabelImpl(stub, M68kTypes.LABEL);
  }

  @Nullable
  private String parseValue(@NotNull LighterAST tree,
                            @NotNull LighterASTNode node,
                            IElementType valueDelimiterTokenType) {
    boolean expectingInit = false;
    for (LighterASTNode child : tree.getChildren(node)) {
      final IElementType type = child.getTokenType();
      if (type == valueDelimiterTokenType) {
        expectingInit = true;
      } else if (expectingInit && !IGNORED_VALUE_TOKENS.contains(type)) {
        return LightTreeUtil.toFilteredString(tree, child, null);
      }
    }
    return null;
  }
}
