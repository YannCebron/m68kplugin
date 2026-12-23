# BFFFO - Find first one in bit field

## Operation
\<bit offset\> OF [source] Bit Scan → Dn

## Description
The instruction searches the bit field for its most significant bit set to one. It stores that bit's offset in the destination data register. If no bit is set, the register receives the field offset plus the field width. The field offset and width can each be an immediate value or a data register. The source can be a data register or a control effective address. See [BFCHG](bfchg.md), [BFCLR](bfclr.md), [BFSET](bfset.md), [BFINS](bfins.md), [BFTST](bftst.md), [BFEXTS](bfexts.md), and [BFEXTU](bfextu.md) for other bit-field forms.