# CAS - Compare and Swap

## Operation
[Destination] - [Compare Operand] → cc<br/>
If Z: [Update Operand] → [Destination]<br/>
Else: [Destination] → [Compare Operand]<br/>

## Description
CAS compares the value at the effective address with `Dc`. If the values match, it writes `Du` to memory. 
Otherwise, it writes the memory value to `Dc`. CAS uses a locked or read-modify-write sequence to synchronize processors. 

Unlike [CMP](cmp.md), CAS can update memory after a successful comparison. For two memory operands, see [CAS2](cas2.md).