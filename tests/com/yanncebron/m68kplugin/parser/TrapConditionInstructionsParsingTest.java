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

@TestDataPath("$PROJECT_ROOT/testData/parser/miscInstructions")
public class TrapConditionInstructionsParsingTest extends M68kParsingTestCase {

  public TrapConditionInstructionsParsingTest() {
    super("miscInstructions");
  }

  public void testTrapConditionInstructions() throws Exception {
    doCodeTest(" trapcc\n" +
      " trapcs\n" +
      " trapeq\n" +
      " trapf\n" +
      " trapge\n" +
      " trapgt\n" +
      " traphi\n" +
      " traphs\n" +
      " traple\n" +
      " traplo\n" +
      " trapls\n" +
      " traplt\n" +
      " trapmi\n" +
      " trapne\n" +
      " trappl\n" +
      " trapt\n" +
      " trapvc\n" +
      " trapvs\n" +
      " trapcc.w #$1234\n" +
      " trapcc.l #$12345678");
  }

  public void testTrapConditionInstructionsWrongUnsizedImmediate() throws Exception {
    doCodeTest(" trapcc #$1234");
  }

  public void testTrapConditionInstructionsWrongOperandSize() throws Exception {
    doCodeTest(" trapcc.b #$12");
  }

}