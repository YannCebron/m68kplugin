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

@TestDataPath("$PROJECT_ROOT/testData/parser/callm")
public class CallmInstructionParsingTest extends M68kParsingTestCase {

  public CallmInstructionParsingTest() {
    super("callm");
  }

  public void testCallmInstructionAddressRegisterIndirect() throws Exception {
    doCodeTest(" callm #0,(a0)");
  }

  public void testCallmInstructionPcRelative() throws Exception {
    doCodeTest(" callm #255,label(pc)");
  }

  public void testCallmInstructionMissingArgumentCount() throws Exception {
    doCodeTest(" callm ,(a0)");
  }

  public void testCallmInstructionMissingControlAddress() throws Exception {
    doCodeTest(" callm #1,");
  }

  public void testCallmInstructionWrongAddressRegister() throws Exception {
    doCodeTest(" callm #1,a0");
  }
}