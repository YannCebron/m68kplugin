# CMP2 - Compare register against bounds

## Operation
IF [Rn] < [LB] OR [Rn] > [UB] THEN SET CONDITION CODES

## Description
Compares `Rn` with the lower and upper bounds stored at the effective address. The lower bound is stored first; the upper bound follows it. 

Unlike [CHK2](chk2.md), this instruction sets condition codes instead of taking an exception. X is not affected; N and V are undefined. Z is set if `Rn` equals either bound; C is set if `Rn` is out of bounds. For byte or word operations, a data register's low-order part is checked. For an address register, both bounds are sign-extended and compared with the full 32-bit register.