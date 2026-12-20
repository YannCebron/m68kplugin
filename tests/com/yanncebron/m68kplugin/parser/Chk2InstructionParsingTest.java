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

import com.intellij.testFramework.TestDataPath;

@TestDataPath("$PROJECT_ROOT/testData/parser/chk2")
public class Chk2InstructionParsingTest extends M68kParsingTestCase {

  public Chk2InstructionParsingTest() {
    super("chk2");
  }

  public void testChk2InstructionAddressRegisterIndirect() throws Exception {
    doCodeTest(" chk2 (a0),d0");
  }

  public void testChk2InstructionDataSizeByte() throws Exception {
    doCodeTest(" chk2.b 2(a0),d0");
  }

  public void testChk2InstructionDataSizeWordAddressRegister() throws Exception {
    doCodeTest(" chk2.w label(pc),a1");
  }

  public void testChk2InstructionDataSizeLongPcIndexed() throws Exception {
    doCodeTest(" chk2.l 42(pc,d1.w),d2");
  }

  public void testChk2InstructionAbsoluteAddress() throws Exception {
    doCodeTest(" chk2 label,a0");
  }

  public void testChk2InstructionMissingControlOperand() throws Exception {
    doCodeTest(" chk2.w ,d0");
  }

  public void testChk2InstructionMissingRegisterOperand() throws Exception {
    doCodeTest(" chk2.w (a0),");
  }

  public void testChk2InstructionWrongDirectRegisterControlOperand() throws Exception {
    doCodeTest(" chk2.w d1,d0");
  }

  public void testChk2InstructionWrongImmediateRegisterOperand() throws Exception {
    doCodeTest(" chk2.w (a0),#1");
  }
}