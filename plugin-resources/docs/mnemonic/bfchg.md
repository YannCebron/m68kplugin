# BFCHG - Test a bit field and change

## Operation
TEST (\<bit field\> OF [destination]) → \<bit field\> OF [destination]

## Description
The instruction tests the bit field in the destination and changes each bit to its complement. The field offset and width can each be an immediate value or a data register. The destination can be a data register or a control alterable effective address. See [BFCLR](bfclr.md), [BFSET](bfset.md), [BFINS](bfins.md), [BFTST](bftst.md), [BFEXTS](bfexts.md), [BFEXTU](bfextu.md), and [BFFFO](bfffo.md) for other bit-field forms. For the single-bit form, see [BCHG](bchg.md).