# CALLM - Call Module

## Operation
Save Current Module State on Stack; Load New Module State from Destination

## Description
The effective address points to a module descriptor. The instruction creates a module frame on the stack and saves the current module state in that frame. The immediate argument count gives the number of bytes to pass to the called module. It is an 8-bit value from `0` to `255`. The instruction then loads module state from the descriptor. [`RTM`](rtm.md) restores the saved module state.