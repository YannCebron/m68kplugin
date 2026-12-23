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

@TestDataPath("$PROJECT_ROOT/testData/parser/cas2")
public class Cas2InstructionParsingTest extends M68kParsingTestCase {

  public Cas2InstructionParsingTest() {
    super("cas2");
  }

  public void testCas2InstructionValidUnsized() throws Exception {
    doCodeTest(" cas2 d0:d1,d2:d3,(a0):(a1)");
  }

  public void testCas2InstructionValidWordSize() throws Exception {
    doCodeTest(" cas2.w d4:d5,d6:d7,(d0):(a3)");
  }

  public void testCas2InstructionValidLongSize() throws Exception {
    doCodeTest(" cas2.l d0:d1,d2:d3,(a0):(d1)");
  }

  public void testCas2InstructionMissingComparePair() throws Exception {
    doCodeTest(" cas2.w ,d2:d3,(a0):(a1)");
  }

  public void testCas2InstructionMissingUpdatePair() throws Exception {
    doCodeTest(" cas2.w d0:d1,,(a0):(a1)");
  }

  public void testCas2InstructionMissingAddressPair() throws Exception {
    doCodeTest(" cas2.w d0:d1,d2:d3,");
  }

  public void testCas2InstructionWrongComparePairSyntax() throws Exception {
    doCodeTest(" cas2.w d0,d1,(a0):(a1)");
  }

  public void testCas2InstructionWrongUpdatePairSyntax() throws Exception {
    doCodeTest(" cas2.w d0:d1,d2,(a0):(a1)");
  }

  public void testCas2InstructionWrongAddressPairSyntax() throws Exception {
    doCodeTest(" cas2.w d0:d1,d2:d3,a0:a1");
  }

  public void testCas2InstructionWrongDataSize() throws Exception {
    doCodeTest(" cas2.b d0:d1,d2:d3,(a0):(a1)");
  }
}