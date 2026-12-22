---
name: add-mnemonic-or-directive
description: Add a new M68k instruction mnemonic or assembler directive. TRIGGER when the user asks to add, implement, or support a new M68k instruction (mnemonic) or assembler directive. DO NOT TRIGGER for unrelated changes.
params:
  - name: name
    description: The name of the mnemonic or directive to add.
---

# Adding a new M68k mnemonic or directive

## Shared requirements

### Verify and record source facts once

Before you consult domain-specific sources, follow `.junie/AGENTS.md` to locate configured local sources.
Before you open vasm source files, read `.junie/vasm-knowledgebase.md`.
Verify vasm facts against the actual source files.

At scope analysis, record each verified fact and its source location once.
Record the exact syntax, supported CPUs, and operand constraints.
Also record relevant size, register, privilege, or behavior details.
For mnemonics, record the relevant vasm opcode entries and fields.
Present the source evidence in Step 1.
Use the same record to guide implementation and documentation.

Check each changed artifact against the recorded facts.
Do not repeat a source lookup when the record answers the question.
Reopen a source if the record lacks a required fact.
Also reopen it if sources disagree or implementation conflicts with the record.
If authoritative sources disagree, stop and ask the user to choose.

When you verify behavior with the vasm executable, follow `.junie/AGENTS.md`.
Record case-specific results and lessons in `.junie/vasm-verification-learnings.md`.
Keep reusable source-navigation information in `.junie/vasm-knowledgebase.md`.
Update it only when that information is incorrect or incomplete.

### Documentation headings and content

Use only section headings, content categories, and presentation patterns that already appear in files in the matching documentation directory. Do not add new types of content, such as extra explanations, examples, caveats, or cross-references, unless comparable existing files use them. Include new instruction facts only in the established format and at the same level of detail as comparable files. Do not add headings such as `Syntax` when existing files do not use them; place required information under the closest existing section.

### Batch edits and generation

Finish all source edits for each generator before you run it.
If you change `src/grammar/_M68kLexer.flex`, run `./gradlew generateLexer` once, after all lexer edits.
If you change `src/grammar/m68k.bnf`, regenerate the parser once through the IDE.
Follow `.junie/AGENTS.md` to remove duplicate PSI files.
Do not generate the parser with Gradle.

For mnemonics, finish the registry inputs before you run its generator test.
Regenerate the parser after all BNF edits and before you generate parsing data.
Run each generation step once.
If a later edit invalidates an output, rerun only its generator and dependent checks.

### Fresh test evidence

Run test tasks sequentially. Do not start another Gradle test invocation for the same module until the first one exits, because both invocations write to the same test-result and report directories.

For each run, clear that module's previous test outputs and run the requested task in the same Gradle invocation. For example, prefix `:test` with `:cleanTest`, and prefix `:amiga:test` with `:amiga:cleanTest`; retain any `--tests` filter and add `--rerun-tasks` if the test task is still skipped or up-to-date.

Record the exact command, exit status, and console output. Accept a result only when the requested test task executed, the command exited successfully, and fresh XML reports contain the expected test class and cases with no failures. For a filtered run, confirm that at least one test ran and that no stale report is being used to satisfy the check. For generated test data, inspect the current invocation's `<system-out>` or designated output artifact. If the console output, task outcome, and reports disagree—or the expected report or cases are missing—treat the result as inconclusive and rerun sequentially after cleaning the module's test outputs. Never resolve a mismatch by choosing whichever result looks correct, and do not use old reports or timestamps as evidence.

### Final verification and closeout

After implementation, verify each changed layer with a relevant focused test.
Run all required focused tests and module suites for final closeout against the current working tree. Do not count results from earlier invocations as final evidence.
Run tests for the full relevant classes, not only new or changed methods.
Then run every module's full test suite.
Use the module-specific commands in `.junie/AGENTS.md`.
Use current test runs as evidence, not existing reports.
If a test fails, fix the cause and rerun the affected focused tests.
Then rerun every module's full test suite.
Report success only when every module suite passes.

Check every changed artifact against the facts recorded at scope analysis.
Before you finish, review `docs/known_issues.md` and `docs/plan.md`.
Update these files if needed, as required by `.junie/AGENTS.md`.
Add a short note to `CHANGELOG.md` under `## Unreleased`.

Generate a concise commit message.
Add a brief scope line only when useful.
Include the co-author trailer required by `.junie/AGENTS.md`.
Ask the user to verify all changes in a test IDE instance before committing.
Wait for confirmation.

## Check first: no modified related files

Check for uncommitted modified files. The files relevant to this task are described in the steps below. If modified files exist, stop and ask the user to commit or discard them first.

## Check first: operand count

The mnemonic registry supports only instructions with up to two operands. If the new instruction has more, stop and ask the user to confirm. Supporting more operands requires changes to `M68kMnemonic`, `M68kMnemonicRegistry`, `M68kMnemonicRegistryRuntimeParser`, `M68kMnemonicRegistryGeneratorTest`, and all related tests.

## Check first: supported CPU

If the new mnemonic requires a CPU not yet present in `M68kCpu`, stop and ask the user to confirm. Adding a new CPU group requires changes to `M68kCpu`, `M68kMnemonicsBrowserPane`, `M68kDocsGeneratorUtil`, and all related classes. If confirmed, add the new CPU group following the existing pattern, then continue.

## Check first: changes to M68kDataSize

If the work appears to require modifying `api/psi-api/src/main/java/com/yanncebron/m68kplugin/lang/psi/M68kDataSize.java`, stop before editing and ask the user for explicit confirmation. Do not modify the file unless the user confirms.

## Adding a new instruction mnemonic

### Step 1: Verify the scope of work

Present the mnemonic's syntax and registry entries so the user can confirm the scope.

**Mnemonic syntax:** Consult the M68000 PRM (`m68000-prm`). Quote each syntax line verbatim with its page number. For each form, report the supported CPUs, privilege level, condition-code effects, and operand constraints, quoting the PRM where it states them. If the cited entry does not specify a detail, say so; do not infer it or imply that the PRM states it.

**Registry entries:** Look up the mnemonic in the vasm sources (`vasm`) at `cpus/m68k/opcodes.h`. Show the raw lines relevant to the requested form and CPUs supported by the project. Identify any vasm entries for CPUs the project does not support for this mnemonic; do not silently omit them. The data-size and operand fields inform the candidate BNF size prefix and operand pattern; confirm the instruction's documented forms against the PRM.

**Related existing instructions:** Search the BNF for similar instructions to find project implementation patterns, such as reusable size and operand rules. Use the BNF only to guide the implementation; it does not establish instruction semantics or override the PRM and vasm sources. Investigate any mismatch between sources before proceeding.

Check how many types are missing using the following steps. Each missing entry requires multi-layer changes. If many are missing, inform the user about the scale. Suggest concrete mnemonics from the vasm sources that share the same missing types and are supported on the same or lower CPU version. Do not suggest mnemonics for unsupported CPUs. Present a numbered list. If none share missing types, explain why. Ask the user to select an alternative or confirm proceeding.

**Halt and confirm:** After presenting the scope analysis, stop and ask the user to either confirm continuing or select an alternative.

### Step 2: Declare the token type and add to the INSTRUCTIONS token group

In `src/com/yanncebron/m68kplugin/lang/psi/M68kTokenTypes.java`, add a token type following the existing pattern — uppercase mnemonic name, lowercase debug name, placed alphabetically.

In `src/com/yanncebron/m68kplugin/lang/psi/M68kTokenGroups.java`, add the new token type to the `INSTRUCTIONS` TokenSet. The `BCC_INSTRUCTIONS`, `DBCC_INSTRUCTIONS`, `SCC_INSTRUCTIONS`, and `CPU32_INSTRUCTIONS` groups are complete — do not add to them.

Include `M68kTokenTest` in focused validation. Verify that the token has one group and a unique debug name.

### Step 3: Add the lexer token

In `src/grammar/_M68kLexer.flex`, add a rule in the `<IN_INSTRUCTION>` state matching the mnemonic keyword. Choose its next state from the rule's syntax and follow a similar existing rule:

- `AFTER_INSTRUCTION` — if the BNF instruction rule extends `data_sized`; match the optional `{DATA_SIZE}?` suffix and call `pushbackDataSizeIfPresent()`
- `IN_OPERAND` — if the instruction takes one or more operands, has no optional data size, and is not a string directive
- `STRING_DIRECTIVE` — if the directive's first operand is a string
- `AFTER_OPERAND` — if the instruction or directive takes no operands

Examples with optional data size: `move`, `add`, `tst`. Examples without optional data size: `nop`, `rts`, `jsr`. Place the new rule alphabetically.

### Step 4: Check for missing types

Verify that all required types are present. Follow these sub-steps in order — later steps depend on earlier ones.

1. **Check `M68kAddressMode` enum.** If a required addressing mode is missing (e.g., 68020+ 32-bit displacements, 68040+ cache control register modes), add a placeholder entry. Include the M68000 PRM reference number in the Javadoc comment (e.g., `/** Ref 2.2.1 */`). The entry needs a `notation` string synced with the BNF `name` attribute, and a PSI class reference. **Add a TODO comment** noting that `M68kAddressMode` does not yet encode supported CPUs. Then add a test in `M68kMnemonicRegistryTest` verifying the new addressing mode matches the expected PSI class.

2. **Check `M68kOperand` enum.** If a required operand is missing, add a placeholder entry. Include the corresponding vasm code in the Javadoc comment (e.g., `/** vasm: {@code XX} */`). A new operand may require new `M68kAddressMode` values — verify sub-step 1 is complete. Then add a test in `M68kMnemonicRegistryTest` verifying the new operand matches the expected addressing modes.

3. **Check `M68kDataSize` enum.** If the instruction uses a data size not yet present, add a new entry to `M68kDataSize` following the existing pattern (e.g., `BYTE(".b")`). Add a corresponding `GROUP_*` constant if needed. Check the generator's `DATA_SIZE_MAP` for a matching shorthand; if missing, add it. Then add a corresponding `data_size_*` BNF rule. If the new data size requires a new lexer token (e.g., `DOT_X`), add the token type to `M68kTokenTypes.java` and a lexer rule in `_M68kLexer.flex`.

4. **Check operand map.** If the operand code from vasm is not yet mapped, add the vasm code to enum mapping in the generator's `OPERAND_MAP`.

5. **Check `M68kRegister` enum.** If a required register is missing (e.g., 68040+ cache control registers), add a placeholder entry. Include the `M68kTokenTypes` constant and the CPU group set (e.g., `M68kCpu.GROUP_68040_UP`). Add a lexer token rule in `_M68kLexer.flex` and the required token type to `M68kTokenTypes.java` if missing. Then add a test in `M68kRegisterTest` verifying the new register can be found by token type and is supported on the correct CPU.

6. **Check BNF `operand_*` rules.** Each `operand_*` rule is shared by multiple instructions. If the instruction's addressing mode constraints differ from any existing operand rule, create a new `operand_*` rule instead of extending an existing one. Follow the existing pattern with `{ name = "..." }` attribute. Ask the user to confirm.

7. **Check BNF `adm_*` rules.** If a new addressing mode or register requires an addressing mode rule not yet in the BNF, add a new `adm_*` rule following the existing pattern. Every `adm_*` rule requires `implements` (PSI interface), `mixin` (implementation class), and `name` (synced with `M68kAddressMode` notation) attributes. Ask the user to confirm.

**Circular dependency note:** Sub-step 1 requires PSI class references, but PSI classes are generated by Grammar-Kit from the BNF `adm_*` rules in sub-step 7. Use a placeholder class reference in sub-step 1. After completing sub-step 7 and regenerating the parser, update the `M68kAddressMode` entries with the correct generated PSI class references.

### Step 5: Add the parser grammar rule

In `src/grammar/m68k.bnf`, define the instruction rule.

**Rule name:** Use `{{name}}_instruction`. The BNF header automatically applies `name = "instruction"`, `implements = "M68kInstruction"`, and `pin = 1` to all rules matching `*_instruction`. Do not specify these attributes.

**Derive the rule from registry data:** Use the exact verbatim information from the registry entries presented in Step 1. The operand codes (e.g., `{D_}`, `{BS,D_}`) determine the operand types. The data size field (e.g., `L` means `data_size_long?`, `BWL` means `data_size_all?`) determines the data size prefix. Do not guess — the registry data is the single source of truth.

**Verify with related instructions:** After deriving the rule, search the BNF for similar instructions (e.g., `ext` for `extb`) to verify the pattern matches. If the pattern differs, recheck the registry data.

**Special interfaces:** If the registry data specifies a special status, check the existing instruction rules for the corresponding `implements` attribute pattern and apply it.

**Choose the BNF group from verified CPU support:** Before editing the grammar, inspect the top-level `instructions` choice and the relevant `*_instructions` groups. Use the supported CPUs verified in Step 1, not nearby rules or syntax similarity, to select the group.

- If Step 1 confirms that the MC68000 supports the instruction, add its rule to the matching subgroup under `m68000_instructions`.
- If the instruction requires a newer CPU, add its rule to the group for its minimum supported CPU and architecture. Do not place it under `m68000_instructions`.
- If no matching CPU-specific group exists, add a group for that CPU and include it in the top-level `instructions` choice. Follow the existing group pattern.
- Treat groups marked complete, including `cpu32_instructions`, as closed. If the task requires a change to one, stop and ask the user first.
- Before parser regeneration, verify that the new rule is reachable through the intended group from the top-level `instructions` choice. Check that the group matches the minimum CPU and architecture verified in Step 1.

If the CPU scope or group placement is unclear, stop and ask the user before changing the BNF.

**Choosing operand types:** The BNF defines `operand_*` rules that group addressing modes by instruction constraints. Each has a `{ name = "..." }` attribute mapping to an `M68kOperand` enum value. Some instructions use `adm_*` rules directly. Choose the type matching the instruction's constraints.

**Fake base rules:** The BNF uses regex-based `extends()` annotations to automatically apply `fake` base rules. Search the BNF for existing `extends()` annotations. If no pattern matches but the instruction needs `data_sized`, manually add `extends` in the instruction's attributes block.

**Methods block for duplicate operand types:** If an instruction has two operands of the same type (e.g., `adm_rrd COMMA adm_rrd`), add a `methods` block to distinguish them. See `exg_instruction` as a template.

### Step 6: Regenerate the mnemonic registry

The generator produces the `M68kMnemonicRegistry` constructor — do not edit it manually.

1. **Add runtime data placeholders.** Add entries in `tests/com/yanncebron/m68kplugin/lang/psi/M68kMnemonicRegistryRuntimeData.txt`. Add one entry per operand combination. The file's header documents the format. Line 1 values map to vasm `opcodes.h`. Line 2 you must fill in manually; use `-` for unknown values.

2. Update the hardcoded expected counts in the registry generator test.

3. Run the focused registry generator test via Gradle, using the current test identifier and module command guidance in `.junie/AGENTS.md`. Confirm from this invocation's output that the test ran and passed; do not treat an existing test report as evidence of the current run.

4. Read the test report produced by the successful current run and extract the generated content from its `<system-out>` element. Confirm the report contains the expected test case and output. If the report is missing, stale, or does not contain the output, do not use it; investigate and rerun the test. Replace only the generated constructor entries in `M68kMnemonicRegistry.java` with this output, preserving the surrounding code.

5. Update the `// Total mnemonics: N` comment in `M68kMnemonicRegistry.java` from the same successful test report. Use the count emitted by the generator; do not keep the old count or estimate it. Verify that the count matches the generated registry entries.

6. Update the hardcoded expected values in the registry tests.

For new mnemonics, do not add a per-mnemonic case to `M68kMnemonicRegistryTest` when the registry entry is straightforward. Add one only when the registry data is complex or non-obvious.

### Step 7: Regenerate the parser

Regenerate the parser after all BNF edits, as specified under Shared requirements. Do this before generating all-instructions parsing data.

### Step 8: Update all-instructions parsing data

This step requires the mnemonic registry and parser to be regenerated.

1. Run the focused all-instructions parsing-data test via Gradle with the `MnemonicGeneratedParserDataTest=1` environment variable set. This enables the test to write generated content to `system-out`. Use the current test identifier and module command guidance in `.junie/AGENTS.md`. Confirm from this invocation's output that the test ran and passed; do not treat an existing test report as evidence of the current run.
2. Read the test report produced by the successful current run and extract the complete generated content from its `<system-out>` element. Treat this output as a full snapshot, not a delta: it must include every instruction variant, including unchanged entries, as well as all metadata and separator lines. Do not select only lines for the added or changed mnemonic. Confirm the report contains the expected test case and complete output. If the report is missing, stale, or does not contain the output, do not use it; investigate and rerun the test. Verify the output contains the new mnemonic variants. If they are missing, regenerate the registry and parser first.
3. Replace the entire content of `testData/sanity/AllInstructionsParsing.s` with the complete verified output. Do not merge it with the existing file or append only added/changed lines. Preserve all output exactly, including `* M68kMnemonic{...}` metadata lines, `*` separator lines (rows of asterisks), and instruction variant lines. The output looks like:

```
****************************************************************

* M68kMnemonic{add, DATA_REGISTER, ADDRESS_REGISTER_INDIRECT, [BYTE], MC68000 Family, CUAU*, ?-?--}
         add.b       d0,$4000
         add.w       d0,$4000
```

All lines starting with `*` are required — they are not comments.
4. Update the hardcoded expected total variant count in `MnemonicGeneratedParserDataTest`.

### Step 9: Add parsing tests

Create or update a test class in `tests/com/yanncebron/m68kplugin/parser/`. Refer to existing test classes like `MoveInstructionParsingTest` as a template, including the `@TestDataPath` annotation and constructor.

Test data files go in `testData/parser/` under a subdirectory matching your test class. Each test uses a `.txt` file containing the code to parse.

**Note:** Follow the leading space convention in `doCodeTest` strings.

After adding or changing parsing tests, run the entire test class via Gradle using the module-specific command in `.junie/AGENTS.md`. Run all methods in the class, not only the new methods. Ensure every test has its expected parse-tree `.txt` file before treating the run as validation. If a test reports `No output text found` and creates a file, inspect the generated parse tree, keep it as the expected output only if it is correct, then rerun the entire class. The parsing tests are not verified until that rerun passes. Repeat this check after any later parser or fixture changes that affect the class.

### Step 10: Verify inspections

Check whether existing inspections cover the new instruction, including any mnemonic-specific filters or assumptions. Run the relevant inspection tests to confirm coverage.

Add every deprecated mnemonic variant to `M68kSyntaxAnnotatorTest.testDeprecatedMnemonic` in `tests/com/yanncebron/m68kplugin/lang/highlighting/M68kSyntaxAnnotatorTest.java`. Verify that the test marks each variant as deprecated.

Add a new inspection only if the instruction has a unique constraint that existing inspections cannot validate. Follow the pattern in `src/com/yanncebron/m68kplugin/inspections/`, register it in `plugin.xml`, and add corresponding tests.

### Step 11: Update spell checker dictionary

Add the mnemonic keyword to `plugin-resources/dictionaries/m68k.dic` in alphabetical order. Without this entry, the IDE's spell checker will underline the keyword.

### Step 12: Update CPU group handling

If the new mnemonic requires a CPU group not yet present in `M68kCpu`, check `M68kMnemonicsBrowserPane` and `M68kDocsGeneratorUtil` for references to existing CPU groups. Add the new group following the existing pattern.

### Step 13: Update intention tests

If the new mnemonic uses a new register or addressing mode, add a test to `M68kShowUsedRegistersIntentionTest` verifying the intention correctly identifies the registers used.

### Step 14: Add reference documentation

Create `plugin-resources/docs/mnemonic/{{name}}.md`. Consult the authoritative sources to fill in the content. Follow the format, layout, and style of existing files, **except** for the two sections below which must be omitted.

**Primary source:** The M68000 Programmer's Reference Manual (`m68000-prm`).

**Omit "CPU Support" section.** The registry data encodes CPU support.

**Omit "Condition Codes" section.** The registry data encodes condition code effects, unless the instruction has a special documented behavior.

**Mark missing information.** You must mark any missing or unclear information with `<!-- TODO: verify ... -->`.

**Format the "Operation" section:** Use the symbolic notation and formatting from the closest existing mnemonic page. Keep prose explanations in `Description`. Avoid title-case placeholder phrases; follow the established notation used by existing mnemonic pages.

**Cross-link related docs:** Search `plugin-resources/docs/mnemonic/` for related instructions — similar operation, shared operands, or alternative forms. Add bi-directional cross-links in the `Description` section. Do not add a separate `Related Instructions` section. Use short explanations, e.g., `[MOVE](move.md)` with a note on how they differ.

### Step 15: Suggest related missing mnemonics

Search the authoritative sources for semantically related unsupported mnemonics or plain variants of the one just added. Present a numbered list if any exist.

### Step 16: Final verification and closeout

Follow the Shared final verification and closeout requirements. If the 68000 does not support the instruction, include the minimum CPU in the changelog note.

---

## Adding a new assembler directive

### Step 1: Verify the scope of work

Present the directive's syntax and related information so the user can confirm the scope.

**Directive syntax:** Consult the authoritative sources (`vasm`). Quote the syntax line(s) verbatim, including all variants. Also quote any important information like supported assembler modes, operand constraints, or special behavior. Do not paraphrase — quote the source directly.

**Related existing directives:** Search the BNF for similar directives (e.g., `dc` for `ds`) to verify expected data size and operand patterns. Use only to verify the scope — authoritative sources are the single source of truth.

Check how many types are missing using the following steps. Each missing entry requires multi-layer changes. If many are missing, inform the user about the scale. Suggest concrete directives from the authoritative sources that share the same missing types. Present a numbered list. If none share missing types, explain why. Ask the user to select an alternative or confirm proceeding.

**Halt and confirm:** After presenting the scope analysis, stop and ask the user to either confirm continuing or select an alternative.

### Step 2: Declare the token type and add to the DIRECTIVES token group

In `src/com/yanncebron/m68kplugin/lang/psi/M68kTokenTypes.java`, add a token type following the existing pattern — uppercase directive name, lowercase debug name, placed alphabetically.

In `src/com/yanncebron/m68kplugin/lang/psi/M68kTokenGroups.java`, add the new token type to the `DIRECTIVES` TokenSet.

Include `M68kTokenTest` in focused validation. Verify that the token has one group and a unique debug name.

### Step 3: Add the lexer token

In `src/grammar/_M68kLexer.flex`, add the directive keyword in the `<IN_INSTRUCTION>` state. Follow the same rules as instructions. Refer to existing directives as samples:

- Without operands: `even`, `end`, `text`
- With operands: `org`, `rept`, `section`
- With optional data size: `dc`, `ds`, `fo`
- With string operand: `include`, `echo`, `fail`

Place the new rule alphabetically.

### Step 4: Check for missing data size

If the directive uses a data size not yet present in `M68kDataSize`, add a new entry following the existing pattern (e.g., `BYTE(".b")`). Add a corresponding `GROUP_*` constant if needed. Check the generator's `DATA_SIZE_MAP` for a matching shorthand; if missing, add it. Then add a corresponding `data_size_*` BNF rule. If the new data size requires a new lexer token (e.g., `DOT_X`), add the token type to `M68kTokenTypes.java` and a lexer rule in `_M68kLexer.flex`.

### Step 5: Add the parser grammar rule

In `src/grammar/m68k.bnf`, define the directive rule.

**Rule name:** Use `{{name}}_directive`. The BNF header automatically applies `implements = "M68kDirective"` to all rules matching `*_directive`. Do not specify this attribute.

**Every directive rule must include `pin = 1`** (or `pin = 2` for labeled directives) — this is mandatory for error recovery.

Refer to existing directives as templates: `equ_directive` shows a labeled directive extending `equ_directive_base`, `dc_directive` shows `extends = data_sized`, and `cnop_directive` shows a `methods` block.

Add the new directive rule to the `directives` rule.

### Step 6: Regenerate the parser

Regenerate the parser after all BNF edits, as specified under Shared requirements.

### Step 7: Add parsing tests

In `tests/com/yanncebron/m68kplugin/parser/DirectivesParsingTest.java`, add test methods following the existing pattern.

**Note:** Follow the leading space convention in `doCodeTest` strings.

After adding or changing directive parsing tests, run the entire `DirectivesParsingTest` class via Gradle using the module-specific command in `.junie/AGENTS.md`. Ensure every test has its expected parse-tree output file before treating the run as validation. If a test reports `No output text found` and creates a file, inspect the generated parse tree, keep it as the expected output only if it is correct, then rerun the entire class. The parsing tests are not verified until that rerun passes. Repeat this check after any later parser or fixture changes that affect the class.

### Step 8: Update all-directives parsing data

Open `testData/sanity/DirectivesParsing.s` and add a section containing all valid variants of the new directive. Follow the format of existing entries.

### Step 9: Update spell checker dictionary

Add the directive keyword to `plugin-resources/dictionaries/m68k.dic` in alphabetical order. Without this entry, the IDE's spell checker will underline the keyword.

### Step 10: Update known issues

If the directive was previously listed as unsupported in `docs/known_issues.md`, remove it.

### Step 11: Update brace matcher

If the directive creates a code block paired with another directive (e.g., `basereg`/`endb`), add a `BracePair` entry to `M68kBraceMatcher.java`.

### Step 12: Update existing inspections

If the directive has unique constraints, add a `visit` method to `M68kDirectivesInspection` following the existing pattern. The method name must match the generated PSI class.

### Step 13: Add reference documentation

Create `plugin-resources/docs/directives/{{name}}.md`. Consult the authoritative sources to fill in the content. Follow the format, layout, and style of existing files.

**Primary source:** The vasm sources (`vasm`).

**Mark missing information.** You must mark any missing or unclear information with `<!-- TODO: verify ... -->`.

**Cross-link related docs:** Search `plugin-resources/docs/directives/` for related directives — equivalent forms, paired directives, or dependencies. Add bi-directional cross-links: a link in the new document to the related document, and a reverse link back. Use short explanations, e.g., `[section](section.md)` with a note on the relationship.

### Step 14: Suggest related missing directives

Search the authoritative sources for semantically related unsupported directives or equivalent forms of the one just added. Present a numbered list if any exist.

### Step 15: Final verification and closeout

Follow the Shared final verification and closeout requirements.


