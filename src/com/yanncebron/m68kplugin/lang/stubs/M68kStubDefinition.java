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

import com.intellij.lang.*;
import com.intellij.openapi.project.Project;
import com.intellij.psi.StubBuilder;
import com.intellij.psi.stubs.LightLanguageStubDefinition;
import com.intellij.psi.stubs.LightStubBuilder;
import com.intellij.util.diff.FlyweightCapableTreeStructure;
import com.yanncebron.m68kplugin.lang.M68kFileElementType;
import com.yanncebron.m68kplugin.lang.M68kLanguage;
import org.jetbrains.annotations.NotNull;

final class M68kStubDefinition implements LightLanguageStubDefinition {

  @Override
  public int getStubVersion() {
    return M68kFileElementType.STUB_VERSION;
  }

  @Override
  public @NotNull StubBuilder getBuilder() {
    return new LightStubBuilder();
  }

  @Override
  public @NotNull FlyweightCapableTreeStructure<LighterASTNode> parseContentsLight(@NotNull ASTNode chameleon) {
    Project project = chameleon.getPsi().getProject();
    ParserDefinition parserDefinition = LanguageParserDefinitions.INSTANCE.forLanguage(M68kLanguage.INSTANCE);
    PsiBuilder builder = PsiBuilderFactory.getInstance().createBuilder(
      project,
      chameleon,
      parserDefinition.createLexer(project),
      M68kLanguage.INSTANCE,
      chameleon.getChars()
    );
    ((LightPsiParser) parserDefinition.createParser(project)).parseLight(M68kFileElementType.INSTANCE, builder);
    return builder.getLightTree();
  }
}
