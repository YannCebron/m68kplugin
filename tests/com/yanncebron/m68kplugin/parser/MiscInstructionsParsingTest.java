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
public class MiscInstructionsParsingTest extends M68kParsingTestCase {

  public MiscInstructionsParsingTest() {
    super("miscInstructions");
  }

  public void testNopInstruction() throws Exception {
    doCodeTest(" nop");
  }

  public void testIllegalInstruction() throws Exception {
    doCodeTest(" illegal");
  }

  public void testResetInstruction() throws Exception {
    doCodeTest(" reset");
  }

  public void testStopInstruction() throws Exception {
    doCodeTest(" stop #1");
  }

  public void testTrapInstruction() throws Exception {
    doCodeTest(" trap #1");
  }

  public void testTrapInstructionMissingVector() throws Exception {
    doCodeTest(" trap ");
  }

  public void testTrapvInstruction() throws Exception {
    doCodeTest(" trapv");
  }

  public void testBkptInstruction() throws Exception {
    doCodeTest(" bkpt #2");
  }

  public void testLinkInstruction() throws Exception {
    doCodeTest(" link a0,#1");
  }

  public void testLinkInstructionDataSizeWord() throws Exception {
    doCodeTest(" link.w a0,#1");
  }

  public void testLinkInstructionDataSizeLong() throws Exception {
    doCodeTest(" link.l a0,#1");
  }

  public void testLinkInstructionMissingSource() throws Exception {
    doCodeTest(" link ");
  }

  public void testLinkInstructionMissingDestination() throws Exception {
    doCodeTest(" link a0,");
  }

  public void testUnlkInstruction() throws Exception {
    doCodeTest(" unlk a0");
  }

  public void testUnlkInstructionMissingSource() throws Exception {
    doCodeTest(" unlk ");
  }

  public void testLeaInstructionPcd() throws Exception {
    doCodeTest(" lea id(pc),a0");
  }

  public void testLeaInstructionExpression() throws Exception {
    doCodeTest(" lea $4000+42,a0");
  }

  public void testLeaInstructionDataSizeAbs() throws Exception {
    doCodeTest(" lea.l src,a0");
  }

  public void testLeaInstructionAixDataSize() throws Exception {
    doCodeTest(" lea 8(a0,d1.w),a0");
  }

  public void testLeaInstructionMissingSource() throws Exception {
    doCodeTest(" lea ");
  }

  public void testLeaInstructionMissingDestination() throws Exception {
    doCodeTest(" lea src,");
  }

  public void testPeaInstructionAri() throws Exception {
    doCodeTest(" pea (a0)");
  }

  public void testPeaInstructionDataSizeAbs() throws Exception {
    doCodeTest(" pea.l 50000");
  }

  public void testPeaInstructionMissingSource() throws Exception {
    doCodeTest(" pea ");
  }

  public void testClrInstructionAbs() throws Exception {
    doCodeTest(" clr label");
  }

  public void testClrInstructionDataSizeAbs() throws Exception {
    doCodeTest(" clr.l label");
  }

  public void testClrInstructionMissingDestination() throws Exception {
    doCodeTest(" clr ");
  }

  public void testTstInstructionArd() throws Exception {
    doCodeTest(" tst a0");
  }

  public void testTstInstructionAri() throws Exception {
    doCodeTest(" tst (a0)");
  }

  public void testTstInstructionDrd() throws Exception {
    doCodeTest(" tst d0");
  }

  public void testTstInstructionDataSizeAbs() throws Exception {
    doCodeTest(" tst.l label");
  }

  public void testTasInstructionDrd() throws Exception {
    doCodeTest(" tas d0");
  }

  public void testTasInstructionDataSizeAri() throws Exception {
    doCodeTest(" tas (a0)");
  }

  public void testExtInstruction() throws Exception {
    doCodeTest(" ext d0");
  }

  public void testExtInstructionDataSize() throws Exception {
    doCodeTest(" ext.w d0");
  }

  public void testExtbInstruction() throws Exception {
    doCodeTest(" extb d0");
  }

  public void testExtbInstructionDataSizeLong() throws Exception {
    doCodeTest(" extb.l d0");
  }

  public void testRtmDataRegister() throws Exception {
    doCodeTest(" rtm d0");
  }

  public void testRtmAddressRegister() throws Exception {
    doCodeTest(" rtm a0");
  }

  public void testRtmMissingRegister() throws Exception {
    doCodeTest(" rtm ");
  }

  public void testRtmWrongOperand() throws Exception {
    doCodeTest(" rtm (a0)");
  }

  public void testExgInstruction() throws Exception {
    doCodeTest(" exg d0,a0");
  }

  public void testExgInstructionDataSize() throws Exception {
    doCodeTest(" exg.l d0,a0");
  }

  public void testNegInstructionDrd() throws Exception {
    doCodeTest(" neg d0");
  }

  public void testNegInstructionDataSizeAbs() throws Exception {
    doCodeTest(" neg.b $400");
  }

  public void testNegxInstructionDrd() throws Exception {
    doCodeTest(" negx d0");
  }

  public void testNegxInstructionDataSizeAdi() throws Exception {
    doCodeTest(" negx.b 42(a1)");
  }

  public void testSwapInstruction() throws Exception {
    doCodeTest(" swap d0");
  }

  public void testSwapInstructionDataSize() throws Exception {
    doCodeTest(" swap.w d0");
  }

  public void testChkInstructionApi() throws Exception {
    doCodeTest(" chk (a0)+,d0");
  }

  public void testChkInstructionDataSizeWordAri() throws Exception {
    doCodeTest(" chk.w (a0),d0");
  }

  public void testChkInstructionDataSizeLongImm() throws Exception {
    doCodeTest(" chk.l #77,d0");
  }

  public void testChkInstructionWrongArd() throws Exception {
    doCodeTest(" chk a0,d0");
  }

}
