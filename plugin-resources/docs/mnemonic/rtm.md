# RTM - Return from Module

## Operation
Reload Saved Module State from Stack

## Description
A previously saved module state is reloaded from the top of the stack. [`CALLM`](callm.md) saves this state. The caller's stack pointer is incremented by the argument count in the module state. `Rn` can be a data or address register. If `Rn` is `A7` (`SP`), the updated value reflects the stack operations and the saved module data pointer is lost. Unlike [`RTS`](rts.md) and [`RTR`](rtr.md), `RTM` restores a saved module state.