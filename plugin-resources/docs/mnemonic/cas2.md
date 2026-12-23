# CAS2 - Compare and Swap with Operand

## Operation
[Destination 1] - [Compare 1] → cc;<br/>
If Z, [Destination 2] - [Compare 2] → cc;<br/>
If Z, [Update 1] → [Destination 1]; [Update 2] → [Destination 2]<br/>
Else [Destination 1] → [Compare 1]; [Destination 2] → [Compare 2]

## Description
CAS2 compares two memory operands with `Dc1` and `Dc2`. If both comparisons match, it writes `Du1` and `Du2` to the memory operands. If either comparison fails, it writes both memory values to `Dc1` and `Dc2`. The memory accesses use locked or read-modify-write sequences.

If `Dc1` and `Dc2` name the same register and a comparison fails, memory operand 1 is stored in that register. If the memory operands overlap, the results of any memory update are undefined. On MC68040, a failed comparison also writes destination 1 back to memory to complete the locked access.

For one memory operand, see [CAS](cas.md).