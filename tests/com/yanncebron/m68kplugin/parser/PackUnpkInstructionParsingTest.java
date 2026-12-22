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

@TestDataPath("$PROJECT_ROOT/testData/parser/packUnpk")
public class PackUnpkInstructionParsingTest extends M68kParsingTestCase {

  public PackUnpkInstructionParsingTest() {
    super("packUnpk");
  }

  public void testDataRegisterForms() throws Exception {
    doCodeTest(" pack d0,d1,#0\n" +
               " unpk d2,d3,#$3030");
  }

  public void testPredecrementForms() throws Exception {
    doCodeTest(" pack -(a0),-(a1),#0\n" +
               " unpk -(a2),-(a3),#$3030");
  }

  public void testWrongOperandForms() throws Exception {
    doCodeTest(" pack a0,a1,#0\n" +
               " unpk (a0),(a1),#0\n" +
               " pack d0,-(a1),#0\n" +
               " unpk -(a0),d1,#0");
  }

  public void testMissingOrNonImmediateAdjustment() throws Exception {
    doCodeTest(" pack d0,d1\n" +
               " unpk -(a0),-(a1),1");
  }
}