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

import com.intellij.psi.stubs.*;
import com.yanncebron.m68kplugin.lang.M68kFile;
import com.yanncebron.m68kplugin.lang.M68kFileElementType;
import org.jetbrains.annotations.NotNull;

final class M68kFileStubSerializer implements ObjectStubSerializer<PsiFileStub<M68kFile>, Stub> {

  @Override
  public @NotNull String getExternalId() {
    return M68kFileElementType.EXTERNAL_ID;
  }

  @Override
  public void serialize(@NotNull PsiFileStub<M68kFile> stub, @NotNull StubOutputStream dataStream) {
  }

  @Override
  public @NotNull PsiFileStub<M68kFile> deserialize(@NotNull StubInputStream dataStream, @NotNull Stub parentStub) {
    return new PsiFileStubImpl<>(null);
  }

  @Override
  public void indexStub(@NotNull PsiFileStub<M68kFile> stub, @NotNull IndexSink sink) {
  }
}
