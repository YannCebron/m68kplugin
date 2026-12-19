# TRAPcc - Trap on condition cc

## Operation
IF cc THEN TRAP

## Description
If the condition is true, the processor takes a `TRAPcc` exception with vector number 7. Otherwise, execution continues with the next instruction.

Use each mnemonic without an operand, or use `.W #<data>` or `.L #<data>`. The immediate data follows the operation word and is available to the trap handler.

| Mnemonic | Description                      | Logic             |
|----------|----------------------------------|-------------------|
| `TRAPCC` | trap on carry clear              | C̅                |
| `TRAPCS` | trap on carry set                | C                 |
| `TRAPEQ` | trap on equal                    | Z                 |
| `TRAPF`  | trap if false                    | 0                 |
| `TRAPGE` | trap on greater than or equal    | N.V + N̅.V̅       |
| `TRAPGT` | trap on greater than             | N.V.Z̅ + N̅.V̅.Z̅ |
| `TRAPHI` | trap on higher than              | C̅.Z̅             |
| `TRAPLE` | trap on less than or equal       | Z + N.V̅ + N̅.V   |
| `TRAPLS` | trap on lower than or same       | C+Z               |
| `TRAPLT` | trap on less than                | N.V̅ + N̅.V       |
| `TRAPMI` | trap on minus (i.e., negative)   | N                 |
| `TRAPNE` | trap on not equal                | Z̅                |
| `TRAPPL` | trap on plus (i.e., positive)    | N̅                |
| `TRAPT`  | trap if true                     | 1                 |
| `TRAPVC` | trap on overflow clear           | V̅                |
| `TRAPVS` | trap on overflow set             | V                 |

The condition aliases are:

| Mnemonic | Alias    | Description                   |
|----------|----------|-------------------------------|
| `TRAPHS` | `TRAPCC` | trap on higher than or same   |
| `TRAPLO` | `TRAPCS` | trap on lower than            |

[`TRAP`](trap.md) does not test a condition code. [`TRAPV`](trapv.md) tests the overflow condition.