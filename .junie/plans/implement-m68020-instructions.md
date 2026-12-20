# Requirements

### Status

**Group 1 — Fixed:**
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

**Group 2 — Partially fixed (existing operand syntax):**

**Group 2a — Two operands (fits the current registry model):**
- [x] `divsl`
- [x] `divul`
- [x] `callm`
- [ ] `chk2`
- [ ] `cmp2`

**Group 2b — One operand (fits the current registry model):**
- [ ] `jra`
- [ ] `jbsr`

**Group 2c — Three operands (not supported by the current registry model):**
- [ ] `pack`
- [ ] `unpk`
- [ ] `cas`

**Group 3 — Not started (three operands; paired register/address syntax):**
- [ ] `cas2`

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
Vasm also lists ColdFire forms for `jra` and `jbsr`. `M68kCpu` has no ColdFire model; this plan does not add CPU metadata.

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
| `cas` | Compare swap | `D_,D_,AM` (MC68020+); byte, word, or long | Group 2c |
| `cas2` | Compare swap 2 | `DD,DD,CS` (MC68020+); word or long; paired register and address syntax | Group 3 |
| `chk2` | Check 2 | `CT,R_` (MC68020+ and CPU32); byte, word, or long | Group 2a |
| `cmp2` | Compare 2 | `CT,R_` (MC68020+ and CPU32); byte, word, or long | Group 2a |
| `divsl` | Divide signed long | `divsl.l operand_data, Dr:Dq` (deprecated `Dn` alias) | Group 2a |
| `divul` | Divide unsigned long | `divul.l operand_data, Dr:Dq` (deprecated `Dn` alias) | Group 2a |
| `extb` | Extend byte | `extb Dn` | Group 1 |
| `pack` | Pack | `D_,D_,QI` or `PA,PA,QI` (MC68020+); `#adjustment` | Group 2c |
| `unpk` | Unpack | `D_,D_,QI` or `PA,PA,QI` (MC68020+); `#adjustment` | Group 2c |
| `callm` | Call monitor | `QI,CT` (MC68020 only); `#data` count and control EA | Group 2a |
| `rtm` | Return from trap monitor | `rtm Rn` (any register) | Group 1 |
| `jra` | Branch alias | `BR` long branch (MC68020+/CPU32/ColdFire) or `CT` control EA (MC68000+/ColdFire) | Group 2b |
| `jbsr` | Branch alias | `BR` long branch (MC68020+/CPU32/ColdFire) or `CT` control EA (MC68000+/ColdFire) | Group 2b |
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
Vasm opcode rows are in `cpus/m68k/opcodes.h:189-204`, `265-271`, `316`, `1504-1508`, `1847-1848`, and `2850-2851`.
Operand-mode flags are in `cpus/m68k/operands.h:245-261`; CPU models are in `cpus/m68k/cpu_models.h:9`, `22-36`, and `107-130`.
Project CPU models are in `M68kCpu.java:30-45` and CPU groups are in `M68kCpu.java:72-83`.
Vasm's `68020up` model excludes Apollo (`cpu_models.h:9`), but `M68kCpu.GROUP_68020_UP` includes `AC_68080` (`M68kCpu.java:80`). Resolve this mapping before adding registry CPU metadata.

### Work Groups (By Parser Dependency and Operand Count)

**Group 1 — Fixed:** `extb`, `rtm`, and the 18 `trap*` instructions.

**Group 2 — Existing parser syntax:** These rules use existing register, immediate, and effective-address productions.

- **Group 2a — Two operands:** `divsl`, `divul`, `callm`, `chk2`, and `cmp2`. The current mnemonic registry supports up to two operands; parser rules for the unchecked instructions are still required.
- **Group 2b — One operand:** `jra` and `jbsr`. These also fit the current registry model.
- **Group 2c — Three operands:** `pack`, `unpk`, and `cas`. Their parser operands use existing productions, but registry support needs a separate three-operand model.

**Group 3 — Three operands and paired operand syntax:** `cas2`.
The parser rule needs a pair form `(Rn1):(Rn2)`. Existing parentheses, colon, and register rules can build it. Registry support also needs a three-operand model.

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

No new `M68kDataSize`, `M68kAddressMode`, or CPU enum entry is needed for parser-only support.
The paired `cas2` form and bit-field suffix are BNF syntax, not new global addressing modes.
Add MC68020 forms to the existing `m68020_instructions` choice. Keep the closed `cpu32_instructions` choice unchanged.
Add `jra` and `jbsr` to `jump_instructions`, which is reachable from `m68000_instructions` because both have MC68000 control-EA aliases.

### Registry Scope Boundary

This plan adds parser support only. A parsed instruction does not become a macro-call PSI element, so this scope can remove the stated unresolved-macro false positive.
`M68kMnemonic` stores two operands (`src/com/yanncebron/m68kplugin/lang/psi/M68kMnemonic.java:35-44`).
The vasm test parser maps at most two operand codes (`tests/com/yanncebron/m68kplugin/lang/psi/M68kMnemonicRegistryGeneratorParser.java:106-112`).
The registry model supports up to two operands. Registry support for `pack`, `unpk`, `cas`, or `cas2` needs a separate three-operand model and generator change.
Registry support for bit-field instructions also needs `BD` and `BS` operand mappings.
Do not add registry work unless the scope expands beyond parser support.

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
- `adm_sr`, `adm_ccr`, `adm_usp`, `adm_dfc`, `adm_sfc`, `adm_vbr` — special registers

**Missing parser syntax:**
- Curly brace tokens (`{` / `}`) for bit field syntax
- Bit-field suffix and field-component rules
- `cas2` paired register and address syntax

### Key Decisions

- **Keep parser scope**: Add syntax to the lexer and BNF. Do not extend mnemonic metadata in this plan.
- **Use verified groups**: Group work by shared parser changes, then split existing-syntax work by operand count to show which instructions fit the current registry model.
- **Immediate names**: `adm_quick` accepts only `#expression` in this grammar. It does not check a quick-value range.
- **`callm`**: The PRM defines an 8-bit argument count from 0 to 255 and a control effective address. Vasm lists `QI,CT`.
- **`pack`/`unpk`**: The PRM defines a 16-bit adjustment. Vasm lists `D_,D_,QI` and `PA,PA,QI` forms.
- **`jra`/`jbsr`**: Vasm lists a long branch form on MC68020+/CPU32 and a control-EA alias form on MC68000+.
- **`cas`/`cas2`**: `cas` has three operands and byte, word, or long sizes. `cas2` has three paired operands and word or long sizes.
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

**Two operands (current registry model):**

`divsl`/`divul` are already fixed. `callm` uses `CALLM adm_quick COMMA operand_control`. The PRM allows an argument count from 0 to 255. The parser does not check this range.

`chk2`/`cmp2`: Each rule uses `data_size_all? operand_control COMMA adm_rrd`. The first operand is a control EA, not an immediate or direct register.

**One operand (current registry model):**

`jra`/`jbsr`: Each accepts a long branch target (`BR`) or a control effective address (`CT`). The first form is MC68020+/CPU32; the alias form is MC68000+.

**Three operands (registry model not yet supported):**

**`pack`/`unpk`**: Each instruction accepts `Dn,Dn,#adjustment` or `-(An),-(An),#adjustment`. Use `adm_drd`, `adm_apd`, and the unsized `adm_quick` syntax.

**`cas`**: `CAS data_size_all? adm_drd COMMA adm_drd COMMA operand_alterable_memory`. This rule accepts byte, word, and long sizes.

#### Group 3 — Three Operands and Paired Operand Syntax

**`cas2`**: The parser uses `data_size_word_long?`, two `adm_double_drd` operands, and a new pair rule for `(Rn1):(Rn2)`. Vasm uses `DD,DD,CS`; byte size is not supported. Registry support needs a three-operand model.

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

###   Step 1: Group 1: Fixed instructions
Complete. No further work is required for `extb`, `rtm`, or the 18 `trap*` instructions.

###   Step 2: Group 2: Existing parser syntax
Partially completed: `divsl` and `divul` have optional `.L`, `Dr:Dq`, and deprecated `Dn` alias forms. `callm` uses an immediate argument count and a control effective address.
Add the remaining seven instructions: `jra`, `jbsr`, `pack`, `unpk`, `cas`, `chk2`, and `cmp2`.

- Add mnemonic tokens to `M68kTokenTypes.java` and `M68kTokenGroups.INSTRUCTIONS`
- Add lexer rules in `_M68kLexer.flex`
- Add BNF rules with the verified sizes and operand forms
- Add `jra` and `jbsr` branch-target and control-EA forms
- Add MC68020 forms to `m68020_instructions`; add `jra` and `jbsr` to `jump_instructions`
- Keep `cpu32_instructions` unchanged; `chk2` and `cmp2` also support MC68020
- Add parser tests for each instruction and operand form
- Add the mnemonic words to `plugin-resources/dictionaries/m68k.dic`

###   Step 3: Group 3: Paired operand syntax
Not started. Add `cas2` with its two colon-separated data-register pairs and its paired `(Rn1):(Rn2)` operand.

- Add the `CAS2` token to `M68kTokenTypes.java` and `M68kTokenGroups.INSTRUCTIONS`
- Add the lexer rule in `_M68kLexer.flex`
- Add a BNF rule for `cas2` with word or long size only
- Add a BNF helper for `(Rn1):(Rn2)` using existing register, parenthesis, and colon rules
- Add parser tests for data-register and address-register pairs
- Add `cas2` to `plugin-resources/dictionaries/m68k.dic`

###   Step 4: Group 4: Bit-field suffix syntax
Not started. Add the required bit-field suffix and all eight instructions (`bfchg`, `bfclr`, `bftst`, `bfset`, `bfexts`, `bfextu`, `bfffo`, `bfins`).

- Add `L_BRACE` and `R_BRACE` tokens to `M68kTokenTypes.java`
- Add lexer rules for `{` and `}` in `_M68kLexer.flex`
- Add the eight mnemonic tokens to `M68kTokenTypes.java` and `M68kTokenGroups.INSTRUCTIONS`
- Add field-component and required bit-field suffix rules
- Add separate BNF operand groups for `BD` and `BS`
- Add the eight instruction rules and parser tests in `testData/parser/bitInstructions/`
- Add the mnemonic words to `plugin-resources/dictionaries/m68k.dic`

