# SBCD - Subtract decimal with extend

## Operation
[destination]<sub>10</sub> ← [destination]<sub>10</sub> - [source]<sub>10</sub> - [X]

## Description
Subtract the source operand from the destination operand together with the X-bit, and store the result in the destination. Subtraction is performed using BCD arithmetic. For packed and unpacked BCD conversion, see [PACK](pack.md) and [UNPK](unpk.md).

## Condition codes
Z: Cleared if result is non-zero. Unchanged otherwise. The Z-bit can be used to test for zero after a chain of multiple precision operations.
