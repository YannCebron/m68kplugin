/*
 * Copyright 2026 The Authors
 *
 * Licensed under the Apache License, Version 2.0 (the "License");
 * you may not use this file except in compliance with the License.
 * You may obtain a copy of the License at:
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

@TestDataPath("$PROJECT_ROOT/testData/parser/cas")
public class CasInstructionParsingTest extends M68kParsingTestCase {

  public CasInstructionParsingTest() {
    super("cas");
  }

  public void testCasInstructionValidForms() throws Exception {
    doCodeTest(" cas d0,d1,(a0)\n" +
               " cas.b d2,d3,(a1)+\n" +
               " cas.w d4,d5,-(a2)\n" +
               " cas.l d6,d7,2(a3)\n" +
               " cas.w d0,d1,4(a4,d0.w)\n" +
               " cas.l d2,d3,label\n" +
               " cas.w d4,d5,$4000.w\n" +
               " cas.l d6,d7,$12345678.l");
  }

  public void testCasInstructionMissingOperands() throws Exception {
    doCodeTest(" cas.b ,d1,(a0)\n" +
               " cas.w d0,,(a0)\n" +
               " cas.l d0,d1,");
  }

  public void testCasInstructionWrongRegisters() throws Exception {
    doCodeTest(" cas.b a0,d1,(a0)\n" +
               " cas.w d0,a1,(a0)");
  }

  public void testCasInstructionWrongMemoryOperand() throws Exception {
    doCodeTest(" cas.b d0,d1,#1\n" +
               " cas.w d0,d1,d2\n" +
               " cas.l d0,d1,label(pc)");
  }
}