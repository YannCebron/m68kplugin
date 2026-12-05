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

package com.yanncebron.m68kplugin.internal

import com.intellij.analysis.AnalysisScope
import com.intellij.analysis.BaseAnalysisAction
import com.intellij.codeInsight.CodeInsightBundle
import com.intellij.codeInsight.highlighting.HighlightErrorFilter
import com.intellij.openapi.application.readAction
import com.intellij.openapi.fileEditor.FileEditorManager
import com.intellij.openapi.fileEditor.UniqueVFilePathBuilder
import com.intellij.openapi.project.Project
import com.intellij.openapi.util.text.NaturalComparator
import com.intellij.openapi.util.text.StringUtil
import com.intellij.openapi.vfs.VirtualFile
import com.intellij.platform.ide.progress.runWithModalProgressBlocking
import com.intellij.platform.util.progress.reportProgressScope
import com.intellij.psi.PsiErrorElement
import com.intellij.psi.PsiManager
import com.intellij.psi.PsiPolyVariantReference
import com.intellij.psi.impl.include.FileIncludeManager
import com.intellij.psi.search.FileTypeIndex
import com.intellij.psi.search.GlobalSearchScope
import com.intellij.psi.util.PsiTreeUtil
import com.intellij.testFramework.LightVirtualFile
import com.yanncebron.m68kplugin.M68kBundle
import com.yanncebron.m68kplugin.lang.M68kFileImpl
import com.yanncebron.m68kplugin.lang.M68kFileType
import com.yanncebron.m68kplugin.lang.psi.*
import com.yanncebron.m68kplugin.lang.psi.conditional.M68kConditionalAssemblyDirective
import com.yanncebron.m68kplugin.lang.psi.directive.M68kDirective
import com.yanncebron.m68kplugin.lang.psi.directive.M68kMacroCallDirective
import com.yanncebron.m68kplugin.lang.psi.expression.M68kLabelRefExpression

internal class M68kProjectStatisticsAction : BaseAnalysisAction(
    M68kBundle.messagePointer("action.M68kProjectStatisticsAction.text"),
    CodeInsightBundle.messagePointer("action.analysis.noun")
) {

    override fun analyze(project: Project, scope: AnalysisScope) {
        val statistics = Statistics()
        val startTime = System.currentTimeMillis()
        runWithModalProgressBlocking(
            project,
            M68kBundle.message("action.M68kProjectStatisticsAction.progress.title")
        ) {
            val (searchScope, files) = readAction {
                val searchScope = scope.toSearchScope() as GlobalSearchScope
                searchScope to FileTypeIndex.getFiles(M68kFileType.INSTANCE, searchScope)
            }
            if (files.isEmpty()) {
                return@runWithModalProgressBlocking
            }

            val fileIncludeManager = FileIncludeManager.getManager(project)
            val highlightErrorFilters = HighlightErrorFilter.EP_NAME.getExtensions(project)

            reportProgressScope(files.size) { reporter ->
                for (virtualFile in files) {
                    reporter.itemStep(virtualFile.path) {
                        readAction {
                            analyzeFile(
                                project,
                                virtualFile,
                                searchScope,
                                fileIncludeManager,
                                highlightErrorFilters,
                                statistics
                            )
                        }
                    }
                }
            }
        }

        statistics.fileInfos.sortWith(NaturalComparator.INSTANCE)
        val markdown = buildString {
            append(scope.displayName)
                .append("\n\n")
                .append("Files: ").append(statistics.fileInfos.size)
                .append(" (").append(StringUtil.formatDuration(System.currentTimeMillis() - startTime)).append(")")
                .append("\n\n")
                .append("Total Errors: ")
                .append(getErrorCountText(statistics.totalErrors, statistics.totalElements))
                .append("\n\n")
                .append("Total Resolve Errors: ")
                .append(getErrorCountText(statistics.totalResolveErrors, statistics.totalResolve))
                .append(" (").append(StringUtil.formatDuration(statistics.totalResolveTime)).append(")")
                .append("\n\n")

            append("| File | Errors | Label | Macro | include (recursive) [incbin] |\n")
            append("|:-----|-------:|------:|------:|:---------|\n")
            append(statistics.fileInfos.joinToString("\n"))

            appendClasses(statistics.labels, "Labels")
            appendClasses(statistics.instructions, "Instructions")
            appendClasses(statistics.directives, "Directives")
            appendClasses(statistics.withoutDataSize, "Instructions|Directives w/o specified DataSize")
            appendClasses(statistics.conditional, "Conditional Assembly Directives")
        }

        val file = LightVirtualFile("M68k Project Statistics.md", markdown)
        FileEditorManager.getInstance(project).openFile(file, true)
    }

    private fun analyzeFile(
        project: Project,
        virtualFile: VirtualFile,
        searchScope: GlobalSearchScope,
        fileIncludeManager: FileIncludeManager,
        highlightErrorFilters: List<HighlightErrorFilter>,
        statistics: Statistics
    ) {
        val psiFile = PsiManager.getInstance(project).findFile(virtualFile) as? M68kFileImpl ?: return

        val errors = psiFile.findChildrenByClass(PsiErrorElement::class.java)
        val filteredErrorCount = errors.count { error ->
            highlightErrorFilters.all { filter -> filter.shouldHighlightErrorElement(error) }
        }
        statistics.totalErrors += filteredErrorCount

        val directInclude = fileIncludeManager.getIncludedFiles(virtualFile, true)
        val recursiveInclude = fileIncludeManager.getIncludedFiles(virtualFile, true, true)
        val incbinInclude = fileIncludeManager.getIncludedFiles(virtualFile, false)

        val references = countReferences(psiFile)
        statistics.totalResolveTime += references.elapsedTime
        statistics.totalResolve += references.labelCount + references.macroCount
        statistics.totalResolveErrors += references.unresolvedLabelCount + references.unresolvedMacroCount

        val instructions = psiFile.findChildrenByClass(M68kInstruction::class.java)
        for (instruction in instructions) {
            try {
                M68kMnemonicRegistry.getInstance().find(instruction)
            } catch (_: Throwable) {
                println(
                    "${virtualFile.presentableUrl}: no M68kMnemonic, could be syntax/parser issue " +
                            "'${instruction.text}' @${instruction.textOffset}"
                )
            }
        }

        countByClass(statistics.instructions, instructions)
        countByClass(statistics.withoutDataSize, instructions, NO_DATA_SIZE_CONDITION)

        val labels = psiFile.findChildrenByClass(M68kLabelBase::class.java)
        countByClass(statistics.labels, labels)

        val directives = psiFile.findChildrenByClass(M68kDirective::class.java)
        countByClass(statistics.directives, directives)
        countByClass(statistics.withoutDataSize, directives, NO_DATA_SIZE_CONDITION)

        val conditional = psiFile.findChildrenByClass(M68kConditionalAssemblyDirective::class.java)
        countByClass(statistics.conditional, conditional)

        val elements = instructions.size + labels.size + directives.size + conditional.size
        statistics.totalElements += elements

        val info = buildString {
            append("| `")
            append(UniqueVFilePathBuilder.getInstance().getUniqueVirtualFilePath(project, virtualFile, searchScope))
            append("` | ").append(getErrorCountText(filteredErrorCount, elements))
            append(" | ").append(getErrorCountText(references.unresolvedLabelCount, references.labelCount))
            append(" | ").append(getErrorCountText(references.unresolvedMacroCount, references.macroCount))
            append(" | ").append(directInclude.size)
                .append(" (").append(recursiveInclude.size - 1).append(") [")
                .append(incbinInclude.size).append("]|")
        }
        statistics.fileInfos.add(info)
    }

    private fun countReferences(psiFile: M68kFileImpl): ReferenceStatistics {
        var labelCount = 0
        var unresolvedLabelCount = 0
        var macroCount = 0
        var unresolvedMacroCount = 0
        val startTime = System.currentTimeMillis()

        for (element in psiFile.findChildrenByClass(M68kPsiElement::class.java)) {
            if (element is M68kMacroCallDirective) {
                val reference = checkNotNull(element.reference as? PsiPolyVariantReference)
                if (reference.multiResolve(false).isEmpty()) unresolvedMacroCount++
                macroCount++
            }

            for (child in PsiTreeUtil.getChildrenOfTypeAsList(element, M68kPsiElement::class.java)) {
                if (child !is M68kLabelRefExpression) continue

                try {
                    val reference = child.reference as? PsiPolyVariantReference ?: continue
                    if (reference.multiResolve(false).isEmpty()) unresolvedLabelCount++
                    labelCount++
                } catch (_: AssertionError) {
                }
            }
        }

        return ReferenceStatistics(
            labelCount,
            unresolvedLabelCount,
            macroCount,
            unresolvedMacroCount,
            System.currentTimeMillis() - startTime
        )
    }

    private fun StringBuilder.appendClasses(counts: Map<Class<out M68kPsiElement>, Int>, title: String) {
        val total = counts.values.sum()
        append("\n\n# ").append(title).append(" (").append(total).append(")\n\n")
        append("| Class | Count |\n")
        append("|:--|--:|\n")
        for ((type, count) in counts) {
            val className = type.simpleName.substring(4, type.simpleName.length - 4)
            append("| `").append(className).append("` | ").append(count).append(" |\n")
        }
    }

    private fun countByClass(
        map: MutableMap<Class<out M68kPsiElement>, Int>,
        elements: Array<out M68kPsiElement>,
        filterCondition: (M68kPsiElement) -> Boolean = { true }
    ) {
        for (element in elements) {
            if (!filterCondition(element)) continue
            map[element.javaClass] = (map[element.javaClass] ?: 0) + 1
        }
    }

    private fun getErrorCountText(errorCount: Int, total: Int): String =
        if (errorCount == 0) {
            if (total == 0) "-" else total.toString()
        } else {
            "**$errorCount/$total**"
        }

    private fun createMap(): MutableMap<Class<out M68kPsiElement>, Int> =
        sortedMapOf(compareBy<Class<out M68kPsiElement>> { it.simpleName })

    private inner class Statistics {
        val instructions = createMap()
        val withoutDataSize = createMap()
        val labels = createMap()
        val directives = createMap()
        val conditional = createMap()
        val fileInfos = mutableListOf<String>()

        var totalElements = 0
        var totalErrors = 0
        var totalResolve = 0
        var totalResolveErrors = 0
        var totalResolveTime = 0L
    }

    private data class ReferenceStatistics(
        val labelCount: Int,
        val unresolvedLabelCount: Int,
        val macroCount: Int,
        val unresolvedMacroCount: Int,
        val elapsedTime: Long
    )

}

private val NO_DATA_SIZE_CONDITION: (M68kPsiElement) -> Boolean = { element ->
    element is M68kDataSized && element.dataSize == null
}