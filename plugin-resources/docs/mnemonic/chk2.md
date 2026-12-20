# CHK2 - Check register against bounds

## Operation
IF [Rn] < [LB] OR [Rn] > [UB] THEN TRAP

## Description
Compares `Rn` with the lower and upper bounds stored at the effective address. The lower bound is stored first; the upper bound follows it. For byte or word operations, a data register's low-order part is checked. For an address register, both bounds are sign-extended and compared with the full 32-bit register. For a check with a zero lower bound and one upper bound, see [CHK](chk.md).