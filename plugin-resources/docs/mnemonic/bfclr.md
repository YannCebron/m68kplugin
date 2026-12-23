# BFCLR - Test a bit field and clear

## Operation
0 → \<bit field\> OF [destination]

## Description
The instruction sets the condition codes from the bit field, then clears it. The field offset and width can each be an immediate value or a data register. The destination can be a data register or a control alterable effective address. See [BFCHG](bfchg.md), [BFSET](bfset.md), [BFINS](bfins.md), [BFTST](bftst.md), [BFEXTS](bfexts.md), [BFEXTU](bfextu.md), and [BFFFO](bfffo.md) for other bit-field forms.