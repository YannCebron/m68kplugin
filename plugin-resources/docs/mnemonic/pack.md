# PACK - Pack BCD

## Operation
Source (Unpacked BCD) + Adjustment → Destination (Packed BCD)

## Description
Adjust and pack the lower four bits of each of two bytes into one byte. For data registers, add the immediate adjustment word to the source register before packing. For predecrement operands, concatenate the source bytes and add the adjustment word. Use either two data registers or two predecrement address registers. [UNPK](unpk.md) expands packed BCD digits into unpacked bytes. For BCD arithmetic, see [ABCD](abcd.md) and [SBCD](sbcd.md).