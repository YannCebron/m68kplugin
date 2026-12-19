# DIVSL, DIVUL - Signed long divide, unsigned long divide

## Operation
`32/32 → 32r – 32q`

## Description

`DIVSL` divides the signed 32-bit value in `Dq` by a signed 32-bit source operand. The source uses data alterable addressing modes.

`DIVUL` divides the unsigned 32-bit value in `Dq` by an unsigned 32-bit source operand. The source uses data addressing modes.

Both instructions store the 32-bit remainder in `Dr` and the 32-bit quotient in `Dq`. If `Dr` and `Dq` are the same register, the instruction returns only the quotient.

The deprecated single-register form `Dn` is an alias for `Dn:Dn`.
