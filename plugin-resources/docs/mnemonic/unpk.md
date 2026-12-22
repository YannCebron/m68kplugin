# UNPK - Unpack BCD

## Operation
Source (Packed BCD) + Adjustment → Destination (Unpacked BCD)

## Description
Unpack the two BCD digits in the source byte into the low four bits of two destination bytes. Set the high four bits of both bytes to zero. Add the immediate adjustment word to the unpacked value. The instruction accepts either two data registers or two predecrement memory operands. For data-register operands, the high word of the destination register remains unchanged. [PACK](pack.md) packs unpacked BCD digits into one byte. For BCD arithmetic, see [ABCD](abcd.md) and [SBCD](sbcd.md).