# RTS - Return from subroutine

## Operation
[PC] ← [M([SP])]; [SP] ← [SP] + 4

## Description
The program counter is pulled from the stack and the previous value of the PC is lost. `RTS` is used to terminate a subroutine. Unlike [`RTM`](rtm.md), `RTS` does not restore a saved module state.
