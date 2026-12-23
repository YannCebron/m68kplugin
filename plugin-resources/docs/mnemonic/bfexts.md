# BFEXTS - Extract bit field signed

## Operation
\<bit field\> OF [source] → Dn

## Description
The instruction extracts the bit field, sign-extends it to 32 bits, and loads it into the destination data register. The field offset and width can each be an immediate value or a data register. The source can be a data register or a control effective address. See [BFCHG](bfchg.md), [BFCLR](bfclr.md), [BFSET](bfset.md), [BFINS](bfins.md), [BFTST](bftst.md), [BFEXTU](bfextu.md), and [BFFFO](bfffo.md) for other bit-field forms.