# Guidelines

## Regenerating the Parser

After modifying `src/grammar/m68k.bnf`, the parser must be regenerated via the IDE.

**Steps:**

1. Regenerate the parser by invoking the "Generate Parser Code" IDE action on `src/grammar/m68k.bnf` via the `execute_tool` tool.
2. If the automatic generation fails, ask the user to invoke the action manually. Do not attempt to generate the parser via Gradle.
3. Remove any PSI duplicates in `gen/` that also exist in `api/psi-api/`. First, use `glob_search` to find all `.java` files in `api/psi-api/src/main/java/` (pattern: `api/psi-api/src/main/java/**/*.java`). Then, for each file found, compute the matching path in `gen/` by replacing the `api/psi-api/src/main/java/` prefix with `gen/`. If the file exists in `gen/`, delete it by running `rm <path-to-file>` via the `bash` tool. Run one `rm` command per file. Do not use loops or complex shell scripts.

## Code style rule

Any change to the lexer file, BNF grammar, Java code, tests, or documentation must follow the same naming conventions, style, and semantics as existing code. Copy the pattern from similar files and rules already in the project.

When modifying a file with a copyright header, you must update the year to the current year. Check the copyright header before saving any changes to a source file.

## Regenerating the Lexer

After modifying `src/grammar/_M68kLexer.flex`, regenerate via Gradle: `./gradlew generateLexer`.

## Running Tests

The project has multiple Gradle modules. Running `./gradlew test` without specifying a module will search all modules and fail if the test class is not found in the default module.

### Main Module Tests

Tests in `tests/` belong to the main module. Always prefix with `:test`:

```bash
./gradlew :test --tests "com.yanncebron.m68kplugin.lang.psi.M68kMnemonicRegistryGeneratorTest"
```

### Amiga Platform Tests

Tests in `platforms/amiga/src/test/` belong to the `amiga` module. Use `:amiga:test`:

```bash
./gradlew :amiga:test --tests "com.yanncebron.m68kplugin.amiga.hardware.M68kAmigaHardwareRegisterGeneratorTest"
```

### Running All Tests

To run all tests in a specific module, omit the `--tests` filter:

```bash
./gradlew :test
./gradlew :amiga:test
```

## Using IntelliJ Platform Sources

When looking for IntelliJ Platform or library source code, always prefer the sources attached to the project's dependencies over web searches or external repositories.

The IntelliJ Platform Gradle plugin provides the SDK with attached sources as a project dependency. Use IDE features like **Go to Declaration** and **Find Usages** to navigate Platform APIs, PSI structures, run configurations, test frameworks, and other IDE internals.

For high-level API overview and how-to guides, use the **JetBrains Plugin Documentation** at https://plugins.jetbrains.com/docs/intellij/welcome.html.

**Rules:**

1. **Use IDE navigation first** — when you need to understand a Platform class, interface, or method, use the IDE's Go to Declaration feature to open the source directly from the dependency.
2. **Use IDE events for context** — if the user references recently opened or edited files from Platform libraries, check IDE activity to locate those files.
3. **Use Plugin Documentation for overviews** — when you need high-level API concepts or how-to guides, consult the JetBrains Plugin Documentation first.
4. **Fallback to web search** — only use web search for Platform documentation when the attached sources and Plugin Documentation do not contain the needed information.
5. **Cross-reference with attached sources** — if web search returns Platform documentation, verify the information against the attached dependency sources before applying it.

## Retrieving Relevant Facts

Every decision must be based on exact, fact-checked evidence from authoritative sources. Never rely on web searches, guesses, or facts deduced only from this project's source code. If unsure, ask the user to confirm manually.

This rule applies to everything, including but not limited to executed skills. When any task requires domain-specific knowledge, consult the authoritative sources listed below or ask the user for the definitive reference. Skills must ensure their steps follow this rule.

### Authoritative Sources

The authoritative sources for this project are:

1. **M68000 Family Programmer's Reference Manual** (NXP) — identifier: `m68000-prm`
   - Online: https://www.nxp.com/docs/en/reference-manual/M68000PRM.pdf
   - Referenced in source code via comments like `_Ref x.y.z_` (e.g., `_Ref 5.3.2_`)

2. **vasm Sources** (the vasm assembler) — identifier: `vasm`
   - Online: https://sun.hasenbraten.de/vasm/
   - The source directory contains both code and documentation files. Consult the local documentation before using online resources.
   - **Before navigating to vasm source files, read `.junie/vasm-knowledgebase.md`** to find the relevant directories, functions, or opcode definitions. The knowledge base covers: directory structure, opcode definitions, operand types, special registers, CPU models, CPU support flags, directive flags, directives, key functions, and navigation tips.
   - **IMPORTANT:** The knowledge base may contain inaccurate or incomplete information. Always verify facts against the actual vasm source files before making changes.

3. **vasm Executable** (the vasm assembler binary) — identifier: `vasm-executable`
   - Store the `mot` executable path and its cached version in `authoritative-sources.properties`.
   - Before using vasm, compare `vasm-executable.version.checked-date` in `authoritative-sources.properties` with today's local date. If the property is missing or is not today's date, check the version before using vasm.
   - Run the executable with no arguments from a temporary working directory outside the project, with stdin redirected from `/dev/null`. After a successful check, store the version under `vasm-executable.version` and today's local date in `YYYY-MM-DD` format under `vasm-executable.version.checked-date`. Do not update either property if the check fails.
   - If the date matches today, use the stored version and do not run another version check that day.
   - Use vasm to fact-check behavior by assembling test code and comparing the output with expected behavior. Never run vasm from the project directory.

For each source, ask the user for a local copy; if provided, store the path in `authoritative-sources.properties` and inform the user where it is saved.
The `authoritative-sources.properties` file is located in the `.m68kplugin` directory under the user's home folder (e.g., `~/.m68kplugin/` on macOS/Linux, `%USERPROFILE%\.m68kplugin\` on Windows).

### How to Retrieve Facts

When implementing or verifying domain-specific behavior (such as M68k instruction behavior, addressing modes, register usage, condition codes, or assembler directives):

1. **Read `authoritative-sources.properties` in the `.m68kplugin` directory under the user's home folder** — get the local paths for the configured authoritative sources. If a path is missing, ask the user for it, then write it to this file.
2. **Extract PDF sources to text if needed** — if a local source is a PDF and no extracted text directory exists, extract the content to Markdown files stored in `~/.m68kplugin/`. Try available PDF extraction tools such as `pdftotext`, `mutool`, or Python libraries. If no tool is available, open the PDF directly using the `open` tool to read sections on demand. Store extracted text in a directory named after the source identifier (e.g., `~/.m68kplugin/m68000-prm/`). Update `authoritative-sources.properties` to point to the extracted text directory. If automatic extraction is not possible, ask the user to provide the extracted text.
3. **Consult the local authoritative sources** — navigate to the referenced section for the definitive specification. Use the extracted text directory if available; otherwise, open the source directly.
4. **Fact-check with the vasm executable** — if the `vasm-executable` path is configured, first apply the version check rule above. Invoke the vasm executable with test code to verify assembler behavior. Create a temporary directory outside the project for the assembly file and all generated files. Set the vasm process working directory to that temporary directory before invocation, because default output files are written relative to the working directory. Run the executable with the `mot` syntax flag and examine the output (such as generated object files, error messages, or listing files) to confirm expected behavior. Do not use the project directory for input or output files. Remove only files created by that invocation from the temporary directory after recording the results. When reporting fact-check results, include the vasm version stored in `authoritative-sources.properties` under the `vasm-executable.version` key.
5. **Fallback to online resources** — if a local copy is unavailable, use the online URL listed for that source.
6. **Cross-reference with other authoritative sources** — examine how the same concept is implemented or documented elsewhere, especially for edge cases, syntax variations, or tool-specific behavior.
7. **If sources disagree, STOP** — present the contradicting facts to the user and let the user choose which source is correct.
8. **If still unsure, ask the user** — never guess or assume behavior without evidence from these sources.

### Citation Format

When referencing authoritative sources, use **bold** formatting with the source identifier and location.

Examples:

- **m68000-prm: 5.3.2** — references section 5.3.2 of the M68000 PRM.
- **vasm: cpus/m68k/opcodes.h:5678** — references line 5678 in the vasm source file.

Use this format only in chat responses.

### What Must Be Fact-Checked

For M68k-related work, the following must always be verified against authoritative sources:

- Instruction mnemonics and their valid syntax
- Addressing modes and operand combinations
- Register usage and condition code effects
- Assembler directives and their parameters
- Instruction encoding and byte patterns
- CPU mode restrictions (e.g., supervisor-only instructions)
- Behavior differences between M68000, M68010, M68020, M68030, M68040, M68060

## Confirming Skill Results

After any executed skill has finished, present the new findings, updates, improvements, and learnings clearly to the user and wait for confirmation before proceeding. Then ask the user to update the skill with the new findings.

## Reading vasm Knowledge Base

Before navigating to vasm source files or verifying behavior against vasm, read `.junie/vasm-knowledgebase.md` to locate the relevant code quickly.

## Recording vasm Verification Findings

After verifying behavior against vasm, record case-specific results, test outcomes, and lessons in `.junie/vasm-verification-learnings.md`. Keep this file as the source for detailed verification findings. Do not copy the same finding into `.junie/vasm-knowledgebase.md`.

This includes lessons learned from false positives, test design mistakes, exit code misinterpretation, or any other insight about how vasm parses operands or how to correctly test assembler behavior.

Use `.junie/vasm-knowledgebase.md` for reusable source-navigation and reference information. Update it only when that general information is incorrect or incomplete; keep verification evidence and case-specific results in the learnings file. If a verification reveals a reusable general rule, add only that concise rule to the knowledge base and do not duplicate the detailed finding.

## Updating Documentation

After completing a change, check if `docs/known_issues.md` or `docs/plan.md` requires an update.

- If a change resolves a known issue, removes a limitation, or adds support for a previously unsupported feature, update `docs/known_issues.md` by removing or modifying the affected entry.
- If a change implements a planned feature listed in `docs/plan.md`, update `docs/plan.md` by removing or modifying the completed item.
- If a change introduces a new limitation or workaround, add it to `docs/known_issues.md`.

Review both files before submitting the final result to ensure the documentation reflects the current state.

## Git commits

If an agent contributes to the changes or prepares a commit message, add this trailer to the commit message:

```text
Co-authored-by: Junie <junie@jetbrains.com>
```

## Language — ASD-STE100 Simplified Technical English

Apply the rules in [ASD-STE100 Simplified Technical English](ASD-STE100.md) to all output, generated code, generated documentation, and artifacts.

