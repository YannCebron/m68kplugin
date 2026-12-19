# EXTB - Sign-extend a byte to a longword

## Operation
[destination] ← sign-extended[destination]

## Description
Extend a byte in a data register to a longword by replicating the sign bit to the left. The `EXTB` form copies bit 7 of the designated register to bits 31–8. Use [EXT](ext.md) for byte-to-word or word-to-longword sign extension.