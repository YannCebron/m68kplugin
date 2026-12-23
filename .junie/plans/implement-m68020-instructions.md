# Requirements

### Status

**Group 1 — Complete:**
- [x] `extb`
- [x] `rtm`
- [x] `trapcc`
- [x] `trapcs`
- [x] `traphi`
- [x] `traphs`
- [x] `trapls`
- [x] `traplo`
- [x] `trapeq`
- [x] `trapne`
- [x] `trapvc`
- [x] `trapvs`
- [x] `trappl`
- [x] `trapmi`
- [x] `trapge`
- [x] `traplt`
- [x] `trapgt`
- [x] `traple`
- [x] `trapt`
- [x] `trapf`

**Group 2 — Complete (existing operand syntax):**

**Group 2a — Complete (two operands):**
- [x] `divsl`
- [x] `divul`
- [x] `callm`
- [x] `chk2`
- [x] `cmp2`

**Group 2b — Complete (three operands; the registry supports up to four operands):**
- [x] `pack`
- [x] `unpk`
- [x] `cas`

**Group 3 — Complete (three operands; paired register/address syntax):**
- [x] `cas2`

**Group 4 — Not started (bit-field syntax):**
- [ ] `bfchg`
- [ ] `bfclr`
- [ ] `bftst`
- [ ] `bfset`
- [ ] `bfexts`
- [ ] `bfextu`
- [ ] `bfffo`
- [ ] `bfins`

### Overview

Implement parser support for the remaining MC68020-family instructions and aliases. The vasm table also lists MC68000 and CPU32 forms for some mnemonics. The parser recognizes syntax but does not check the selected CPU. Add a token, a reachable BNF rule, and parser tests for each new mnemonic. This work prevents false-positive "Cannot resolve macro" errors for these instructions.

### Instruction Forms and Work Groups (from vasm sources)

The forms below come from the local vasm opcode table. It also lists aliases and forms for other CPUs.
Apollo-only forms are outside this MC68020 task. Vasm lists `BS` and `VXBF` forms for `bfchg`, `bfclr`, and `bfset`; `VXBF` for `bftst`; `BS` for `bfins`; and `NI` for `cas`.

| Instruction | Category | Verified vasm operand forms | Work group |
|-------------|----------|-----------------------------|------------|
| `bfchg` | Bit field | `BD` (MC68020+); bit field on data or alterable control EA | Group 4 |
| `bfclr` | Bit field | `BD` (MC68020+); bit field on data or alterable control EA | Group 4 |
| `bftst` | Bit field | `BS` (MC68020+); bit field on data or control EA | Group 4 |
| `bfset` | Bit field | `BD` (MC68020+); bit field on data or alterable control EA | Group 4 |
| `bfexts` | Bit field | `BS,D_` (MC68020+); source bit field and destination Dn | Group 4 |
| `bfextu` | Bit field | `BS,D_` (MC68020+); source bit field and destination Dn | Group 4 |
| `bfffo` | Bit field | `BS,D_` (MC68020+); source bit field and destination Dn | Group 4 |
| `bfins` | Bit field | `D_,BD` (MC68020+); source Dn and alterable bit-field destination | Group 4 |
| `cas` | Compare swap | `D_,D_,AM` (MC68020+); byte, word, or long | Group 2b |
| `cas2` | Compare swap 2 | `DD,DD,CS` (MC68020+); word or long; paired register and address syntax | Group 3 |
| `chk2` | Check 2 | `CT,R_` (MC68020+ and CPU32); byte, word, or long | Group 2a |
| `cmp2` | Compare 2 | `CT,R_` (MC68020+ and CPU32); byte, word, or long | Group 2a |
| `divsl` | Divide signed long | `divsl.l operand_data, Dr:Dq` (deprecated `Dn` alias) | Group 2a |
| `divul` | Divide unsigned long | `divul.l operand_data, Dr:Dq` (deprecated `Dn` alias) | Group 2a |
| `extb` | Extend byte | `extb Dn` | Group 1 |
| `pack` | Pack | `D_,D_,QI` or `PA,PA,QI` (MC68020+); `#adjustment` | Group 2b |
| `unpk` | Unpack | `D_,D_,QI` or `PA,PA,QI` (MC68020+); `#adjustment` | Group 2b |
| `callm` | Call monitor | `QI,CT` (MC68020 only); `#data` count and control EA | Group 2a |
| `rtm` | Return from trap monitor | `rtm Rn` (any register) | Group 1 |
| `trapcc` | Trap carry clear | `trapcc` or `trapcc.w #data` or `trapcc.l #data` | Group 1 |
| `trapcs` | Trap carry set | `trapcs` or `trapcs.w #data` or `trapcs.l #data` | Group 1 |
| `traphi` | Trap high | `traphi` or `traphi.w #data` or `traphi.l #data` | Group 1 |
| `traphs` | Trap high same | `traphs` or `traphs.w #data` or `traphs.l #data` | Group 1 |
| `trapls` | Trap low same | `trapls` or `trapls.w #data` or `trapls.l #data` | Group 1 |
| `traplo` | Trap low | `traplo` or `traplo.w #data` or `traplo.l #data` | Group 1 |
| `trapeq` | Trap equal | `trapeq` or `trapeq.w #data` or `trapeq.l #data` | Group 1 |
| `trapne` | Trap not equal | `trapne` or `trapne.w #data` or `trapne.l #data` | Group 1 |
| `trapvc` | Trap overflow clear | `trapvc` or `trapvc.w #data` or `trapvc.l #data` | Group 1 |
| `trapvs` | Trap overflow set | `trapvs` or `trapvs.w #data` or `trapvs.l #data` | Group 1 |
| `trappl` | Trap plus | `trappl` or `trappl.w #data` or `trappl.l #data` | Group 1 |
| `trapmi` | Trap minus | `trapmi` or `trapmi.w #data` or `trapmi.l #data` | Group 1 |
| `trapge` | Trap greater equal | `trapge` or `trapge.w #data` or `trapge.l #data` | Group 1 |
| `traplt` | Trap less than | `traplt` or `traplt.w #data` or `traplt.l #data` | Group 1 |
| `trapgt` | Trap greater than | `trapgt` or `trapgt.w #data` or `trapgt.l #data` | Group 1 |
| `traple` | Trap less equal | `traple` or `traple.w #data` or `traple.l #data` | Group 1 |
| `trapt` | Trap true | `trapt` or `trapt.w #data` or `trapt.l #data` | Group 1 |
| `trapf` | Trap false | `trapf` or `trapf.w #data` or `trapf.l #data` | Group 1 |

Source checks: PRM pages 4-33–4-52, 4-64–4-72, 4-82–4-83, 4-156–4-157, and 4-195–4-196.
Vasm opcode rows are in `cpus/m68k/opcodes.h:189-204`, `265-271`, `316`, `1847-1848`, and `2850-2851`.
Operand-mode flags are in `cpus/m68k/operands.h:245-261`; CPU models are in `cpus/m68k/cpu_models.h:9`, `22-36`, and `107-130`.
Project CPU models are in `M68kCpu.java:30-45` and CPU groups are in `M68kCpu.java:72-83`.
Vasm's `68020up` model excludes Apollo (`cpu_models.h:9`), but `M68kCpu.GROUP_68020_UP` includes `AC_68080` (`M68kCpu.java:80`). The separate Apollo `NI` row supports the tested memory forms in CAS's `AM` subset; vasm 2.0f assembled these forms with `-m68080`.

### Work Groups (By Parser Dependency and Operand Count)

**Group 1 — Complete:** `extb`, `rtm`, and the 18 `trap*` instructions.

**Group 2 — Complete, existing parser syntax:** These rules use existing register, immediate, and effective-address productions.

- **Group 2a — Complete, two operands:** `divsl`, `divul`, `callm`, `chk2`, and `cmp2`.
- **Group 2b — Complete, three operands:** `pack`, `unpk`, and `cas`. Their parser operands use existing productions; the registry can store up to four operands.

**Group 3 — Complete: three operands and paired operand syntax:** `cas2`.
The parser uses `adm_double_register_indirect` for `(Rn1):(Rn2)`. This rule uses `adm_rrd` for each register and is represented by the dedicated `DOUBLE_REGISTER_INDIRECT` address mode. Registry support reuses the existing `DD` mapping and adds the `CS` mapping.

**Group 4 — Bit-field suffix syntax:** `bfchg`, `bfclr`, `bftst`, `bfset`, `bfexts`, `bfextu`, `bfffo`, and `bfins`.
These instructions use one or two operands. This group needs curly-brace tokens and distinct source and alterable bit-field operands; registry support needs `BD` and `BS` operand mappings.

### Shared Parser Changes

Every new mnemonic needs a token declaration, a lexer rule, a reachable BNF rule, and parser tests.
Add instruction tokens to `M68kTokenGroups.INSTRUCTIONS` and `plugin-resources/dictionaries/m68k.dic`.
Check instruction groups and unique debug names with `M68kTokenTest`.
Add `L_BRACE` and `R_BRACE` to `M68kTokenTest.IGNORE_TYPES`; they are punctuation tokens, not instruction tokens.
Add one note to `CHANGELOG.md` under `## Unreleased`.

Run `./gradlew generateLexer` after all lexer edits.
Regenerate the parser through the IDE after all BNF edits. Do not use Gradle for parser generation.
Remove generated PSI duplicates as specified in `.junie/AGENTS.md`.

CAS uses existing `M68kDataSize`, `M68kAddressMode`, `M68kOperand`, and `M68kCpu` entries.
CAS2 adds the dedicated `DOUBLE_REGISTER_INDIRECT` address mode for its paired-register syntax. The bit-field suffix is BNF syntax and does not add a separate address mode.
Add MC68020 forms to the existing `m68020_instructions` choice. Keep the closed `cpu32_instructions` choice unchanged.

### Registry Scope

This change adds parser and registry support for `cas`, `pack`, and `unpk`. Parsed instructions are not macro-call PSI elements, so this change removes the related unresolved-macro false positive.
`M68kMnemonic`, its registry lookup, and the registry generator support up to four operands (`src/com/yanncebron/m68kplugin/lang/psi/M68kMnemonic.java`; `M68kMnemonicRegistry.java`; `M68kMnemonicRegistryGeneratorParser.java`).
CAS uses existing `D_`, `AM`, and `BWL` mappings. Its Apollo memory forms were verified with vasm 2.0f.
`pack` and `unpk` use the existing `D_`, `PA`, and `QI` operand mappings. They use the existing `UNS` data-size mapping. `cas2` reuses `DD` and uses the new `CS` mapping. The registry uses the existing 68020-up group, which includes AC68080; vasm has no separate Apollo CAS2 row. Bit-field instructions need `BD` and `BS` mappings.

### Goals

- Eliminate false-positive errors for all listed instructions
- Follow existing patterns in the lexer, BNF, and test data
- Each instruction must parse without syntax errors
- Keep CPU variants distinct in the verified syntax notes; parsing does not check the selected CPU

### Out of Scope

- Instruction encoding/decoding
- Semantic evaluation of bit field offsets/widths
- CPU model detection based on instructions
- Runtime behavior simulation

# Technical Design

### Current Implementation

The plugin uses:
- **Lexer** (`src/grammar/_M68kLexer.flex`): JFlex lexer with states (`YYINITIAL`, `IN_INSTRUCTION`, `IN_OPERAND`, `STRING_DIRECTIVE`, `AFTER_OPERAND`). Mnemonic rules in `IN_INSTRUCTION` select the next state based on their syntax.
- **Parser** (`src/grammar/m68k.bnf`): Grammar-Kit BNF. The top-level `instructions` rule includes `m68020_instructions`. Each instruction gets an `*_instruction` rule. The BNF header auto-applies `M68kInstruction` to these rules.
- **Token types** (`src/com/yanncebron/m68kplugin/lang/psi/M68kTokenTypes.java`): declares token types for each keyword.
- **Token groups** (`src/com/yanncebron/m68kplugin/lang/psi/M68kTokenGroups.java`): lists instruction tokens in `INSTRUCTIONS`.
- **Tests** (`testData/parser/`): text-based parser tree snapshots, organized by category (e.g., `bitInstructions/`, `mulDivInstructions/`, `miscInstructions/`).

**Existing operand types** (`m68k.bnf` lines 354–370):
- `operand_all` — all addressing modes
- `operand_data` — data register or memory (no address direct)
- `operand_memory` — memory modes only
- `operand_alterable` — alterable data (no PC-relative, no index)
- `operand_alterable_memory` — alterable memory modes
- `operand_control` — control operands (address indirect, PC-based, absolute)
- `operand_ctrl_register` — special registers (DFC, SFC, VBR only)

**Existing addressing modes** (`m68k.bnf` lines 132–350):
- `adm_drd` — Dn (data register)
- `adm_ard` — An/SP (address register)
- `adm_ari` — (An) (address indirect)
- `adm_api` — (An)+ (postincrement)
- `adm_apd` — -(An) (predecrement)
- `adm_adi` — d16(An) (displacement)
- `adm_aix` — bd(An,Xn) (indexed)
- `adm_pcd` — d16(PC) (PC relative)
- `adm_pci` — bd(PC,Xn) (PC indexed)
- `adm_abs` — absolute address
- `adm_imm` — #immediate
- `adm_quick` — unsized `#expression`; the rule does not check a value range
- `adm_double_register_indirect` — `(Rn1):(Rn2)`; each register position uses `adm_rrd`, which accepts `Dn` or `An`
- `adm_sr`, `adm_ccr`, `adm_usp`, `adm_dfc`, `adm_sfc`, `adm_vbr` — special registers

**Missing parser syntax:**
- Curly brace tokens (`{` / `}`) for bit field syntax
- Bit-field suffix and field-component rules

### Key Decisions

- **CAS, PACK, UNPK, and CAS2 scope**: Parser and registry support is complete for these instructions. Keep bit-field support for its planned step.
- **Use verified groups**: Group work by shared parser changes and operand forms. The registry stores up to four operands.
- **Immediate names**: `adm_quick` accepts only `#expression` in this grammar. It does not check a quick-value range.
- **`callm`**: The PRM defines an 8-bit argument count from 0 to 255 and a control effective address. Vasm lists `QI,CT`.
- **`pack`/`unpk`**: The PRM defines a 16-bit adjustment. Vasm lists `D_,D_,QI` and `PA,PA,QI` forms.
- **`cas`/`cas2`**: `cas` has three operands and byte, word, or long sizes. `cas2` has three paired operands and word or long sizes; it reuses `DD` and uses the new `CS` registry mapping.
- **`chk2`/`cmp2`**: Vasm lists `CT,R_`. `CT` excludes immediate and direct-register modes; `R_` accepts data or address registers.
- **Bit fields**: `BD` allows Dn or alterable control EA. `BS` allows Dn or control EA. Both require a `{offset:width}` specifier.
- **No semantic checks**: The parser does not check field values, immediate ranges, or CPU support.
- **`rtm` uses any register**: Verified from vasm — `rtm Dn` or `rtm An`, NOT a special register.
- **Trap condition codes**: The 18 `trap*` variants accept no operand or an explicitly sized word or long immediate (`data_size_word_long adm_imm`). An immediate without an instruction size suffix is not accepted.

### Proposed Changes

#### Group 1 — Fixed Instructions

**`extb`**: `extb_instruction ::= EXTB data_size_long? adm_drd` — mirrors `ext_instruction`

**`rtm`**: `rtm_instruction ::= RTM adm_rrd` — any data or address register

**Trap condition codes** (18 instructions): All share the same optional suffix:
`private trap_condition_tail ::= (data_size_word_long adm_imm)?`

Each variant accepts no operand, an explicitly sized word immediate (for example, `trapcc.w #data`), or an explicitly sized long immediate (for example, `trapcc.l #data`). An immediate without an instruction size suffix is not accepted.

#### Group 2 — Existing Parser Syntax

**Two operands:**

`divsl`/`divul` are already fixed. `callm` uses `CALLM adm_quick COMMA operand_control`. The PRM allows an argument count from 0 to 255. The parser does not check this range.

`chk2`/`cmp2`: Each rule uses `data_size_all? operand_control COMMA adm_rrd`. The first operand is a control EA, not an immediate or direct register.

**Three operands (registry supports up to four operands):**

**`pack`/`unpk`**: Each instruction accepts `Dn,Dn,#adjustment` or `-(An),-(An),#adjustment`. Use `adm_drd`, `adm_apd`, and the unsized `adm_quick` syntax. Share the operand sequence in a private helper and pin after the register pair so incomplete or invalid adjustments preserve the parsed pair.

**`cas`**: Implemented as `CAS data_size_all? adm_drd COMMA adm_drd COMMA operand_alterable_memory`. The registry records its data-register, data-register, and alterable-memory operands, with byte, word, and long sizes.

#### Group 3 — Three Operands and Paired Operand Syntax

**`cas2` — Complete**: The parser uses `data_size_word_long?`, two `adm_double_drd` operands, and `adm_double_register_indirect` for `(Rn1):(Rn2)`. That pair rule uses `adm_rrd` for both registers and has the dedicated `DOUBLE_REGISTER_INDIRECT` address mode. Vasm uses `DD,DD,CS`; byte size is not supported. The registry reuses `DD` and maps `CS` to that paired-register mode.

#### Group 4 — Bit-Field Suffix Syntax

Add `L_BRACE` and `R_BRACE` tokens. Add a required bit-field suffix after the effective address.
Each field component must accept a numeric expression or a data register. Do not check field ranges in the parser.

```text
bit_field_component ::= expression | adm_drd
bit_field_specifier ::= L_BRACE bit_field_component COLON bit_field_component R_BRACE
operand_bit_field_bd ::= (adm_drd | operand_alterable_control) bit_field_specifier
operand_bit_field_bs ::= (adm_drd | operand_control) bit_field_specifier
```

Use the `BD` operand rule for `bfchg`, `bfclr`, `bfset`, and the destination of `bfins`.
Use the `BS` operand rule for `bftst`, `bfexts`, `bfextu`, and `bfffo`.
The source of `bfins` is `adm_drd`.

`BD` includes Dn and alterable control modes. It excludes predecrement, postincrement, and PC-relative modes.
`BS` includes Dn and control modes, including PC-relative modes. It excludes immediate, predecrement, and postincrement modes.
These are BNF operand groups, not new `M68kAddressMode` enum entries.

The PRM specifies immediate or data-register offsets and widths. The parser can recognize these forms without validating their values.

# Delivery Steps

###   Step 1: Group 1: Completed instructions
Complete. No further work is required for `extb`, `rtm`, or the 18 `trap*` instructions.

###   Step 2: Group 2: Existing parser syntax
Complete. The parser and registry support `pack` and `unpk` with both verified operand forms. `cpu32_instructions` remains unchanged.

- [x] Add `PACK` and `UNPK` tokens to `M68kTokenTypes.java` and `M68kTokenGroups.INSTRUCTIONS`.
- [x] Add lexer rules to `_M68kLexer.flex`.
- [x] Add a shared, pinned BNF tail for `Dn,Dn,#adjustment` and `-(An),-(An),#adjustment`.
- [x] Add both rules to `m68020_instructions` and keep `cpu32_instructions` unchanged.
- [x] Add parser tests for valid forms, wrong operand forms, and missing or non-immediate adjustments.
- [x] Add both mnemonic words to `plugin-resources/dictionaries/m68k.dic`.
- [x] Add registry runtime entries and regenerate `M68kMnemonicRegistry.java`.
- [x] Refresh `testData/sanity/AllInstructionsParsing.s` from the generated output.
- [x] Add reference documentation and changelog entries.

###   Step 3: Group 3: Paired operand syntax
Complete. Added `cas2` with its two colon-separated data-register pairs and its paired `(Rn1):(Rn2)` operand.

- [x] Add the `CAS2` token to `M68kTokenTypes.java` and `M68kTokenGroups.INSTRUCTIONS`
- [x] Add the lexer rule in `_M68kLexer.flex`
- [x] Add a BNF rule for `cas2` with word or long size only
- [x] Add a BNF helper for `(Rn1):(Rn2)` using existing register, parenthesis, and colon rules
- [x] Add parser tests for valid pairs, invalid pairs, missing operands, and unsupported byte size
- [x] Add the `CS` operand mapping and CAS2 runtime registry entry
- [x] Regenerate the parser, registry, and all-instructions parsing snapshot
- [x] Add `cas2` to `plugin-resources/dictionaries/m68k.dic`
- [x] Add the mnemonic reference page and changelog entry

###   Step 4: Group 4: Bit-field suffix syntax
Not started. Add the required bit-field suffix and all eight instructions (`bfchg`, `bfclr`, `bftst`, `bfset`, `bfexts`, `bfextu`, `bfffo`, `bfins`).

- Add `L_BRACE` and `R_BRACE` tokens to `M68kTokenTypes.java`
- Add lexer rules for `{` and `}` in `_M68kLexer.flex`
- Add the eight mnemonic tokens to `M68kTokenTypes.java` and `M68kTokenGroups.INSTRUCTIONS`
- Add field-component and required bit-field suffix rules
- Add separate BNF operand groups for `BD` and `BS`
- Add the eight instruction rules and parser tests in `testData/parser/bitInstructions/`
- Add the mnemonic words to `plugin-resources/dictionaries/m68k.dic`

