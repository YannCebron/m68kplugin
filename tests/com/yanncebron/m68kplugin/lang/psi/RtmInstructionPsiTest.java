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

package com.yanncebron.m68kplugin.lang.psi;

public class RtmInstructionPsiTest extends M68kPsiTestCase<M68kRtmInstruction> {

  public RtmInstructionPsiTest() {
    super(M68kRtmInstruction.class);
  }

  public void testDataRegister() {
    final M68kRtmInstruction instruction = parse("rtm d0");
    final M68kAdmRrd operand = instruction.getAdmRrd();

    assertNotNull(operand);
    assertNotNull(operand.getAdmDrd());
  }

  public void testAddressRegister() {
    final M68kRtmInstruction instruction = parse("rtm a0");
    final M68kAdmRrd operand = instruction.getAdmRrd();

    assertNotNull(operand);
    assertNotNull(operand.getAdmArd());
  }

}