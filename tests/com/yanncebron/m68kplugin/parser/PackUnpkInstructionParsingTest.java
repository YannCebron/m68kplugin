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

  public void testPackDataRegisters() throws Exception {
    doCodeTest(" pack d0,d1,#0");
  }

  public void testUnpkDataRegisters() throws Exception {
    doCodeTest(" unpk d2,d3,#$3030");
  }

  public void testPackPredecrement() throws Exception {
    doCodeTest(" pack -(a0),-(a1),#0");
  }

  public void testUnpkPredecrement() throws Exception {
    doCodeTest(" unpk -(a2),-(a3),#$3030");
  }

  public void testPackWrongFirstOperand() throws Exception {
    doCodeTest(" pack a0,a1,#0");
  }

  public void testUnpkWrongFirstOperand() throws Exception {
    doCodeTest(" unpk (a0),(a1),#0");
  }

  public void testPackWrongMixedOperands() throws Exception {
    doCodeTest(" pack d0,-(a1),#0");
  }

  public void testUnpkWrongMixedOperands() throws Exception {
    doCodeTest(" unpk -(a0),d1,#0");
  }

  public void testPackMissingAdjustment() throws Exception {
    doCodeTest(" pack d0,d1");
  }

  public void testUnpkWrongNonImmediateAdjustment() throws Exception {
    doCodeTest(" unpk -(a0),-(a1),1");
  }
}