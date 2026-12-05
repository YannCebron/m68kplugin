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

import com.intellij.lang.FileASTNode;
import com.intellij.psi.StubBuilder;
import com.intellij.psi.impl.DebugUtil;
import com.intellij.psi.stubs.*;
import com.intellij.testFramework.LightPlatformTestCase;
import com.yanncebron.m68kplugin.lang.M68kFile;
import com.yanncebron.m68kplugin.lang.M68kFileElementType;
import com.yanncebron.m68kplugin.lang.M68kLanguage;
import com.yanncebron.m68kplugin.lang.psi.M68kTypes;

@SuppressWarnings("deprecation")
public class M68kStubBuilderTest extends LightPlatformTestCase {

  public void testStubDescriptorRegistered() {
    LanguageStubDescriptor descriptor = StubElementRegistryService.getInstance().getStubDescriptor(M68kLanguage.INSTANCE);
    assertNotNull(descriptor);
    assertSame(M68kFileElementType.INSTANCE, descriptor.getFileElementType());
    assertInstanceOf(descriptor.getStubDefinition(), M68kStubDefinition.class);
    assertEquals("M68k.FILE", descriptor.getFileElementSerializer().getExternalId());
  }

  public void testLabelFactoryAndSerializerRegistered() {
    StubElementRegistryService registry = StubElementRegistryService.getInstance();
    assertSame(M68kLabelStubElementFactory.INSTANCE, registry.getStubFactory(M68kTypes.LABEL));
    assertSame(M68kLabelStubElementFactory.INSTANCE, registry.getLightStubFactory(M68kTypes.LABEL));
    ObjectStubSerializer<?, Stub> labelStubSerializer = registry.getStubSerializer(M68kTypes.LABEL);
    assertNotNull(labelStubSerializer);
    assertEquals(M68kLabelStubSerializer.INSTANCE.getExternalId(), labelStubSerializer.getExternalId());
  }

  public void testLabel() {
    doTest("label",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', GLOBAL, 'null']
        """);
  }

  public void testLabelWithColon() {
    doTest("label:",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', GLOBAL, 'null']
        """);
  }

  public void testLabelAfterWhitespaceWithColon() {
    doTest("  label:",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', GLOBAL, 'null']
        """);
  }

  public void testLabelWithBackslashAt() {
    doTest("label\\@",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label\\@', GLOBAL, 'null']
        """);
  }

  public void testLabelWithBackslashAtBegin() {
    doTest("\\@label",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['\\@label', GLOBAL, 'null']
        """);
  }

  public void testLabelWithDot() {
    doTest("label.suffix",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label.suffix', GLOBAL, 'null']
        """);
  }

  public void testLabelWithMacro() {
    doTest("label macro",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', MACRO, 'null']
        """);
  }

  public void testLabelWithMacroAfter() {
    doTest(" macro label",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', MACRO, 'null']
        """);
  }

  public void testLabelWithEqu() {
    doTest("label equ 42 comment",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', EQU, '42']
        """);
  }

  public void testLabelWithEquNoValue() {
    doTest("labelEquNoValue equ ",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['labelEquNoValue', EQU, '']
        """);
  }

  public void testLabelWithEquals() {
    doTest("label = 42*something",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', EQUALS, '42*something']
        """);
  }

  public void testLabelWithSet() {
    doTest("label set 42",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', SET, '42']
        """);
  }

  public void testLabelWithEqur() {
    doTest("label equr d7",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', EQUR, 'd7']
        """);
  }

  public void testLabelWithReg() {
    doTest("label reg d0-d7/a0",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', REG, 'd0-d7/a0']
        """);
  }

  public void testLabelWithFoDataSize() {
    doTest("label fo.w 42",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', FO, '42']
        """);
  }

  public void testLabelWithFo() {
    doTest("label fo 42",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', FO, '42']
        """);
  }

  public void testLabelWithSoDataSize() {
    doTest("label so.w 42",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', SO, '42']
        """);
  }

  public void testLabelWithSo() {
    doTest("label so 42",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label', SO, '42']
        """);
  }

  public void testLocalLabelNotStubbed() {
    doTest(".localLabel",
      "PsiFileStubImpl\n");
  }

  public void testMultipleLabels() {
    doTest("label1 equ 1\nlabel2 equ 2",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['label1', EQU, '1']
          LABEL:M68kLabelStubImpl['label2', EQU, '2']
        """);
  }

  public void testLabelWithInstruction() {
    doTest("myLabel: move.l d0, d1",
      """
        PsiFileStubImpl
          LABEL:M68kLabelStubImpl['myLabel', GLOBAL, 'null']
        """);
  }

  private void doTest(String source, String expected) {
    M68kFile file = (M68kFile) createLightFile("test.s", source);
    FileASTNode fileNode = file.getNode();
    assertNotNull(fileNode);
    assertFalse(fileNode.isParsed());

    LanguageStubDescriptor descriptor = StubElementRegistryService.getInstance().getStubDescriptor(M68kLanguage.INSTANCE);
    assertNotNull(descriptor);
    StubBuilder stubBuilder = descriptor.getStubDefinition().getBuilder();
    StubElement<?> lightTree = stubBuilder.buildStubTree(file);
    assertFalse(fileNode.isParsed());

    file.getNode().getChildren(null); // force switch to AST
    StubElement<?> astBasedTree = stubBuilder.buildStubTree(file);
    assertTrue(fileNode.isParsed());

    assertEquals("light tree differs", expected, DebugUtil.stubTreeToString(lightTree));
    assertEquals("AST-based tree differs", expected, DebugUtil.stubTreeToString(astBasedTree));
  }
}
