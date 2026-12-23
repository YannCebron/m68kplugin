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

@TestDataPath("$PROJECT_ROOT/testData/parser/bitFieldInstructions")
public class BitFieldInstructionsParsingTest extends M68kParsingTestCase {

  public BitFieldInstructionsParsingTest() {
    super("bitFieldInstructions");
  }

  public void testBfchgInstructionImmediateFields() throws Exception {
    doCodeTest(" bfchg d0{0:8}");
  }

  public void testBfchgInstructionRegisterFields() throws Exception {
    doCodeTest(" bfchg (a0){d1:d2}");
  }

  public void testBfchgInstructionMissingField() throws Exception {
    doCodeTest(" bfchg d0");
  }

  public void testBfchgInstructionMissingOperands() throws Exception {
    doCodeTest(" bfchg");
  }

  public void testBfchgInstructionMissingWidth() throws Exception {
    doCodeTest(" bfchg d0{0:}");
  }

  public void testBfchgInstructionWrongDestinationAddressingMode() throws Exception {
    doCodeTest(" bfchg (a0)+{0:8}");
  }

  public void testBfclrInstructionImmediateFields() throws Exception {
    doCodeTest(" bfclr d0{0:8}");
  }

  public void testBfsetInstructionRegisterFields() throws Exception {
    doCodeTest(" bfset (a0){d1:d2}");
  }

  public void testBfinsInstruction() throws Exception {
    doCodeTest(" bfins d1,(a0){d2:8}");
  }

  public void testBftstInstructionPcRelativeAddressing() throws Exception {
    doCodeTest(" bftst 4(pc){0:8}");
  }

  public void testBfextsInstruction() throws Exception {
    doCodeTest(" bfexts (a0){0:8},d1");
  }

  public void testBfextuInstructionRegisterFields() throws Exception {
    doCodeTest(" bfextu 4(pc){d1:d2},d0");
  }

  public void testBfffoInstruction() throws Exception {
    doCodeTest(" bfffo d0{0:8},d1");
  }

  public void testBfclrInstructionWrongDestinationAddressingMode() throws Exception {
    doCodeTest(" bfclr (a0)+{0:8}");
  }

  public void testBfextuInstructionWrongSourceAddressingMode() throws Exception {
    doCodeTest(" bfextu (a0)+{0:8},d0");
  }

  public void testBfinsInstructionMissingDestination() throws Exception {
    doCodeTest(" bfins d1,");
  }
}