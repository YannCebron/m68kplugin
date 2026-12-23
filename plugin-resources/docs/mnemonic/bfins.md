# BFINS - Insert a bit field

## Operation
Dn → \<bit field\> OF [destination]

## Description
The instruction inserts low-order bits from the data register into the bit field. It sets the condition codes from the inserted value. The field offset and width can each be an immediate value or a data register. The destination can be a data register or a control alterable effective address. See [BFCHG](bfchg.md), [BFCLR](bfclr.md), [BFSET](bfset.md), [BFTST](bftst.md), [BFEXTS](bfexts.md), [BFEXTU](bfextu.md), and [BFFFO](bfffo.md) for other bit-field forms.