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

package com.yanncebron.m68kplugin.lang.stubs;

import com.intellij.openapi.application.ApplicationManager;
import com.intellij.openapi.util.text.StringUtilRt;
import com.intellij.psi.stubs.IndexSink;
import com.intellij.psi.stubs.ObjectStubSerializer;
import com.intellij.psi.stubs.StubElement;
import com.intellij.psi.stubs.StubInputStream;
import com.intellij.psi.stubs.StubOutputStream;
import com.yanncebron.m68kplugin.lang.M68kFileElementType;
import com.yanncebron.m68kplugin.lang.psi.M68kLabelBase;
import com.yanncebron.m68kplugin.lang.psi.M68kTypes;
import com.yanncebron.m68kplugin.lang.stubs.impl.M68kLabelStubImpl;
import com.yanncebron.m68kplugin.lang.stubs.index.M68kStubIndexKeys;
import org.jetbrains.annotations.NonNls;
import org.jetbrains.annotations.NotNull;

import java.io.IOException;

final class M68kLabelStubSerializer implements ObjectStubSerializer<M68kLabelStub, StubElement<?>> {

  static final M68kLabelStubSerializer INSTANCE = new M68kLabelStubSerializer();

  @NonNls
  private static final String EXTERNAL_ID = M68kFileElementType.STUB_EXTERNAL_ID_PREFIX + "LABEL";

  private M68kLabelStubSerializer() {
  }

  @Override
  public @NotNull String getExternalId() {
    return EXTERNAL_ID;
  }

  @Override
  public void serialize(@NotNull M68kLabelStub stub, @NotNull StubOutputStream dataStream) throws IOException {
    dataStream.writeName(stub.getName());
    final M68kLabelBase.LabelKind labelKind = stub.getLabelKind();
    dataStream.writeByte(labelKind.ordinal());
    if (labelKind.hasValue()) {
      dataStream.writeUTFFast(StringUtilRt.notNullize(stub.getValue()));
    }
  }

  @Override
  public @NotNull M68kLabelStub deserialize(@NotNull StubInputStream dataStream, StubElement<?> parentStub) throws IOException {
    final String name = dataStream.readNameString();

    final short ordinal = dataStream.readByte();
    M68kLabelBase.LabelKind kind = M68kLabelBase.LabelKind.values()[ordinal];

    String value = kind.hasValue() ? dataStream.readUTFFast() : null;
    return new M68kLabelStubImpl(parentStub, M68kTypes.LABEL, name, kind, value);
  }

  @Override
  public void indexStub(@NotNull M68kLabelStub stub, @NotNull IndexSink sink) {
    final String name = stub.getName();
    if (name != null) {
      // todo do not put broken parsing results into index
      if (name.startsWith(".")) {
        if (!ApplicationManager.getApplication().isUnitTestMode()) {
          System.out.println("skipping wrong label '" + name + "'");
        }
        return;
      }
      sink.occurrence(M68kStubIndexKeys.LABEL, name);

      if (stub.getLabelKind() == M68kLabelBase.LabelKind.MACRO) {
        sink.occurrence(M68kStubIndexKeys.MACRO, name);
      }
    }
  }
}
