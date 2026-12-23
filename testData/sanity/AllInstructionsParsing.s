

********************************************************************************

* M68kMnemonic{abcd, DATA_REGISTER, DATA_REGISTER, [BYTE], MC68000 Family, CUAU*, ?-?--}
         abcd        d0,d0
         abcd.b      d0,d0

* M68kMnemonic{abcd, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, [BYTE], MC68000 Family, CUAU*, ?-?--}
         abcd        -(a0),-(a0)
         abcd.b      -(a0),-(a0)


********************************************************************************

* M68kMnemonic{add, ADDRESS_REGISTER, DATA_REGISTER, [WORD, LONGWORD], MC68000 Family, C****}
         add         a0,d0
         add.w       a0,d0
         add.l       a0,d0

* M68kMnemonic{add, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         add         d0,(a0)
         add.b       d0,(a0)
         add.w       d0,(a0)
         add.l       d0,(a0)
         add         d0,(a0)+
         add.b       d0,(a0)+
         add.w       d0,(a0)+
         add.l       d0,(a0)+
         add         d0,-(a0)
         add.b       d0,-(a0)
         add.w       d0,-(a0)
         add.l       d0,-(a0)
         add         d0,42(a0)
         add.b       d0,42(a0)
         add.w       d0,42(a0)
         add.l       d0,42(a0)
         add         d0,(-42,a0)
         add.b       d0,(-42,a0)
         add.w       d0,(-42,a0)
         add.l       d0,(-42,a0)
         add         d0,12(a0,d0)
         add.b       d0,12(a0,d0)
         add.w       d0,12(a0,d0)
         add.l       d0,12(a0,d0)
         add         d0,(12,a0,a0)
         add.b       d0,(12,a0,a0)
         add.w       d0,(12,a0,a0)
         add.l       d0,(12,a0,a0)
         add         d0,$4000
         add.b       d0,$4000
         add.w       d0,$4000
         add.l       d0,$4000
         add         d0,$4000.W
         add.b       d0,$4000.W
         add.w       d0,$4000.W
         add.l       d0,$4000.W
         add         d0,$4000.L
         add.b       d0,$4000.L
         add.w       d0,$4000.L
         add.l       d0,$4000.L

* M68kMnemonic{add, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         add         #42.L,d0
         add.b       #42.L,d0
         add.w       #42.L,d0
         add.l       #42.L,d0
         add         #42.L,(a0)
         add.b       #42.L,(a0)
         add.w       #42.L,(a0)
         add.l       #42.L,(a0)
         add         #42.L,(a0)+
         add.b       #42.L,(a0)+
         add.w       #42.L,(a0)+
         add.l       #42.L,(a0)+
         add         #42.L,-(a0)
         add.b       #42.L,-(a0)
         add.w       #42.L,-(a0)
         add.l       #42.L,-(a0)
         add         #42.L,42(a0)
         add.b       #42.L,42(a0)
         add.w       #42.L,42(a0)
         add.l       #42.L,42(a0)
         add         #42.L,(-42,a0)
         add.b       #42.L,(-42,a0)
         add.w       #42.L,(-42,a0)
         add.l       #42.L,(-42,a0)
         add         #42.L,12(a0,d0)
         add.b       #42.L,12(a0,d0)
         add.w       #42.L,12(a0,d0)
         add.l       #42.L,12(a0,d0)
         add         #42.L,(12,a0,a0)
         add.b       #42.L,(12,a0,a0)
         add.w       #42.L,(12,a0,a0)
         add.l       #42.L,(12,a0,a0)
         add         #42.L,$4000
         add.b       #42.L,$4000
         add.w       #42.L,$4000
         add.l       #42.L,$4000
         add         #42.L,$4000.W
         add.b       #42.L,$4000.W
         add.w       #42.L,$4000.W
         add.l       #42.L,$4000.W
         add         #42.L,$4000.L
         add.b       #42.L,$4000.L
         add.w       #42.L,$4000.L
         add.l       #42.L,$4000.L

* M68kMnemonic{add, DATA, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         add         d0,d0
         add.b       d0,d0
         add.w       d0,d0
         add.l       d0,d0
         add         (a0),d0
         add.b       (a0),d0
         add.w       (a0),d0
         add.l       (a0),d0
         add         (a0)+,d0
         add.b       (a0)+,d0
         add.w       (a0)+,d0
         add.l       (a0)+,d0
         add         -(a0),d0
         add.b       -(a0),d0
         add.w       -(a0),d0
         add.l       -(a0),d0
         add         42(a0),d0
         add.b       42(a0),d0
         add.w       42(a0),d0
         add.l       42(a0),d0
         add         (-42,a0),d0
         add.b       (-42,a0),d0
         add.w       (-42,a0),d0
         add.l       (-42,a0),d0
         add         12(a0,d0),d0
         add.b       12(a0,d0),d0
         add.w       12(a0,d0),d0
         add.l       12(a0,d0),d0
         add         (12,a0,a0),d0
         add.b       (12,a0,a0),d0
         add.w       (12,a0,a0),d0
         add.l       (12,a0,a0),d0
         add         $4000,d0
         add.b       $4000,d0
         add.w       $4000,d0
         add.l       $4000,d0
         add         $4000.W,d0
         add.b       $4000.W,d0
         add.w       $4000.W,d0
         add.l       $4000.W,d0
         add         $4000.L,d0
         add.b       $4000.L,d0
         add.w       $4000.L,d0
         add.l       $4000.L,d0
         add         (PC),d0
         add.b       (PC),d0
         add.w       (PC),d0
         add.l       (PC),d0
         add         66(PC),d0
         add.b       66(PC),d0
         add.w       66(PC),d0
         add.l       66(PC),d0
         add         (-66,PC),d0
         add.b       (-66,PC),d0
         add.w       (-66,PC),d0
         add.l       (-66,PC),d0
         add         66(PC,d0),d0
         add.b       66(PC,d0),d0
         add.w       66(PC,d0),d0
         add.l       66(PC,d0),d0
         add         (66,PC,a0),d0
         add.b       (66,PC,a0),d0
         add.w       (66,PC,a0),d0
         add.l       (66,PC,a0),d0

* M68kMnemonic{add, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family, C****}
         add         d0,a0
         add.w       d0,a0
         add.l       d0,a0
         add         a0,a0
         add.w       a0,a0
         add.l       a0,a0
         add         (a0),a0
         add.w       (a0),a0
         add.l       (a0),a0
         add         (a0)+,a0
         add.w       (a0)+,a0
         add.l       (a0)+,a0
         add         -(a0),a0
         add.w       -(a0),a0
         add.l       -(a0),a0
         add         42(a0),a0
         add.w       42(a0),a0
         add.l       42(a0),a0
         add         (-42,a0),a0
         add.w       (-42,a0),a0
         add.l       (-42,a0),a0
         add         12(a0,d0),a0
         add.w       12(a0,d0),a0
         add.l       12(a0,d0),a0
         add         (12,a0,a0),a0
         add.w       (12,a0,a0),a0
         add.l       (12,a0,a0),a0
         add         $4000,a0
         add.w       $4000,a0
         add.l       $4000,a0
         add         $4000.W,a0
         add.w       $4000.W,a0
         add.l       $4000.W,a0
         add         $4000.L,a0
         add.w       $4000.L,a0
         add.l       $4000.L,a0
         add         (PC),a0
         add.w       (PC),a0
         add.l       (PC),a0
         add         66(PC),a0
         add.w       66(PC),a0
         add.l       66(PC),a0
         add         (-66,PC),a0
         add.w       (-66,PC),a0
         add.l       (-66,PC),a0
         add         66(PC,d0),a0
         add.w       66(PC,d0),a0
         add.l       66(PC,d0),a0
         add         (66,PC,a0),a0
         add.w       (66,PC,a0),a0
         add.l       (66,PC,a0),a0
         add         #42.L,a0
         add.w       #42.L,a0
         add.l       #42.L,a0


********************************************************************************

* M68kMnemonic{adda, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family}
         adda        d0,a0
         adda.w      d0,a0
         adda.l      d0,a0
         adda        a0,a0
         adda.w      a0,a0
         adda.l      a0,a0
         adda        (a0),a0
         adda.w      (a0),a0
         adda.l      (a0),a0
         adda        (a0)+,a0
         adda.w      (a0)+,a0
         adda.l      (a0)+,a0
         adda        -(a0),a0
         adda.w      -(a0),a0
         adda.l      -(a0),a0
         adda        42(a0),a0
         adda.w      42(a0),a0
         adda.l      42(a0),a0
         adda        (-42,a0),a0
         adda.w      (-42,a0),a0
         adda.l      (-42,a0),a0
         adda        12(a0,d0),a0
         adda.w      12(a0,d0),a0
         adda.l      12(a0,d0),a0
         adda        (12,a0,a0),a0
         adda.w      (12,a0,a0),a0
         adda.l      (12,a0,a0),a0
         adda        $4000,a0
         adda.w      $4000,a0
         adda.l      $4000,a0
         adda        $4000.W,a0
         adda.w      $4000.W,a0
         adda.l      $4000.W,a0
         adda        $4000.L,a0
         adda.w      $4000.L,a0
         adda.l      $4000.L,a0
         adda        (PC),a0
         adda.w      (PC),a0
         adda.l      (PC),a0
         adda        66(PC),a0
         adda.w      66(PC),a0
         adda.l      66(PC),a0
         adda        (-66,PC),a0
         adda.w      (-66,PC),a0
         adda.l      (-66,PC),a0
         adda        66(PC,d0),a0
         adda.w      66(PC,d0),a0
         adda.l      66(PC,d0),a0
         adda        (66,PC,a0),a0
         adda.w      (66,PC,a0),a0
         adda.l      (66,PC,a0),a0
         adda        #42.L,a0
         adda.w      #42.L,a0
         adda.l      #42.L,a0


********************************************************************************

* M68kMnemonic{addi, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         addi        #42.L,d0
         addi.b      #42.L,d0
         addi.w      #42.L,d0
         addi.l      #42.L,d0
         addi        #42.L,(a0)
         addi.b      #42.L,(a0)
         addi.w      #42.L,(a0)
         addi.l      #42.L,(a0)
         addi        #42.L,(a0)+
         addi.b      #42.L,(a0)+
         addi.w      #42.L,(a0)+
         addi.l      #42.L,(a0)+
         addi        #42.L,-(a0)
         addi.b      #42.L,-(a0)
         addi.w      #42.L,-(a0)
         addi.l      #42.L,-(a0)
         addi        #42.L,42(a0)
         addi.b      #42.L,42(a0)
         addi.w      #42.L,42(a0)
         addi.l      #42.L,42(a0)
         addi        #42.L,(-42,a0)
         addi.b      #42.L,(-42,a0)
         addi.w      #42.L,(-42,a0)
         addi.l      #42.L,(-42,a0)
         addi        #42.L,12(a0,d0)
         addi.b      #42.L,12(a0,d0)
         addi.w      #42.L,12(a0,d0)
         addi.l      #42.L,12(a0,d0)
         addi        #42.L,(12,a0,a0)
         addi.b      #42.L,(12,a0,a0)
         addi.w      #42.L,(12,a0,a0)
         addi.l      #42.L,(12,a0,a0)
         addi        #42.L,$4000
         addi.b      #42.L,$4000
         addi.w      #42.L,$4000
         addi.l      #42.L,$4000
         addi        #42.L,$4000.W
         addi.b      #42.L,$4000.W
         addi.w      #42.L,$4000.W
         addi.l      #42.L,$4000.W
         addi        #42.L,$4000.L
         addi.b      #42.L,$4000.L
         addi.w      #42.L,$4000.L
         addi.l      #42.L,$4000.L


********************************************************************************

* M68kMnemonic{addq, QUICK_IMMEDIATE, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family, C****}
         addq        #1,a0
         addq.w      #1,a0
         addq.l      #1,a0

* M68kMnemonic{addq, QUICK_IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         addq        #1,d0
         addq.b      #1,d0
         addq.w      #1,d0
         addq.l      #1,d0
         addq        #1,(a0)
         addq.b      #1,(a0)
         addq.w      #1,(a0)
         addq.l      #1,(a0)
         addq        #1,(a0)+
         addq.b      #1,(a0)+
         addq.w      #1,(a0)+
         addq.l      #1,(a0)+
         addq        #1,-(a0)
         addq.b      #1,-(a0)
         addq.w      #1,-(a0)
         addq.l      #1,-(a0)
         addq        #1,42(a0)
         addq.b      #1,42(a0)
         addq.w      #1,42(a0)
         addq.l      #1,42(a0)
         addq        #1,(-42,a0)
         addq.b      #1,(-42,a0)
         addq.w      #1,(-42,a0)
         addq.l      #1,(-42,a0)
         addq        #1,12(a0,d0)
         addq.b      #1,12(a0,d0)
         addq.w      #1,12(a0,d0)
         addq.l      #1,12(a0,d0)
         addq        #1,(12,a0,a0)
         addq.b      #1,(12,a0,a0)
         addq.w      #1,(12,a0,a0)
         addq.l      #1,(12,a0,a0)
         addq        #1,$4000
         addq.b      #1,$4000
         addq.w      #1,$4000
         addq.l      #1,$4000
         addq        #1,$4000.W
         addq.b      #1,$4000.W
         addq.w      #1,$4000.W
         addq.l      #1,$4000.W
         addq        #1,$4000.L
         addq.b      #1,$4000.L
         addq.w      #1,$4000.L
         addq.l      #1,$4000.L


********************************************************************************

* M68kMnemonic{addx, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, C*A**, ?-?--}
         addx        d0,d0
         addx.b      d0,d0
         addx.w      d0,d0
         addx.l      d0,d0

* M68kMnemonic{addx, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, [BYTE, WORD, LONGWORD], MC68000 Family, C*A**, ?-?--}
         addx        -(a0),-(a0)
         addx.b      -(a0),-(a0)
         addx.w      -(a0),-(a0)
         addx.l      -(a0),-(a0)


********************************************************************************

* M68kMnemonic{and, IMMEDIATE, CCR_REGISTER, [BYTE], MC68000 Family, AAAAA, ?????}
         and         #42.L,CCR
         and.b       #42.L,CCR

* M68kMnemonic{and, IMMEDIATE, SR_REGISTER, [WORD], MC68000 Family, PRIVILEGED, TRAP, AAAAA, ?????}
         and         #42.L,SR
         and.w       #42.L,SR

* M68kMnemonic{and, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         and         d0,(a0)
         and.b       d0,(a0)
         and.w       d0,(a0)
         and.l       d0,(a0)
         and         d0,(a0)+
         and.b       d0,(a0)+
         and.w       d0,(a0)+
         and.l       d0,(a0)+
         and         d0,-(a0)
         and.b       d0,-(a0)
         and.w       d0,-(a0)
         and.l       d0,-(a0)
         and         d0,42(a0)
         and.b       d0,42(a0)
         and.w       d0,42(a0)
         and.l       d0,42(a0)
         and         d0,(-42,a0)
         and.b       d0,(-42,a0)
         and.w       d0,(-42,a0)
         and.l       d0,(-42,a0)
         and         d0,12(a0,d0)
         and.b       d0,12(a0,d0)
         and.w       d0,12(a0,d0)
         and.l       d0,12(a0,d0)
         and         d0,(12,a0,a0)
         and.b       d0,(12,a0,a0)
         and.w       d0,(12,a0,a0)
         and.l       d0,(12,a0,a0)
         and         d0,$4000
         and.b       d0,$4000
         and.w       d0,$4000
         and.l       d0,$4000
         and         d0,$4000.W
         and.b       d0,$4000.W
         and.w       d0,$4000.W
         and.l       d0,$4000.W
         and         d0,$4000.L
         and.b       d0,$4000.L
         and.w       d0,$4000.L
         and.l       d0,$4000.L

* M68kMnemonic{and, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         and         #42.L,d0
         and.b       #42.L,d0
         and.w       #42.L,d0
         and.l       #42.L,d0
         and         #42.L,(a0)
         and.b       #42.L,(a0)
         and.w       #42.L,(a0)
         and.l       #42.L,(a0)
         and         #42.L,(a0)+
         and.b       #42.L,(a0)+
         and.w       #42.L,(a0)+
         and.l       #42.L,(a0)+
         and         #42.L,-(a0)
         and.b       #42.L,-(a0)
         and.w       #42.L,-(a0)
         and.l       #42.L,-(a0)
         and         #42.L,42(a0)
         and.b       #42.L,42(a0)
         and.w       #42.L,42(a0)
         and.l       #42.L,42(a0)
         and         #42.L,(-42,a0)
         and.b       #42.L,(-42,a0)
         and.w       #42.L,(-42,a0)
         and.l       #42.L,(-42,a0)
         and         #42.L,12(a0,d0)
         and.b       #42.L,12(a0,d0)
         and.w       #42.L,12(a0,d0)
         and.l       #42.L,12(a0,d0)
         and         #42.L,(12,a0,a0)
         and.b       #42.L,(12,a0,a0)
         and.w       #42.L,(12,a0,a0)
         and.l       #42.L,(12,a0,a0)
         and         #42.L,$4000
         and.b       #42.L,$4000
         and.w       #42.L,$4000
         and.l       #42.L,$4000
         and         #42.L,$4000.W
         and.b       #42.L,$4000.W
         and.w       #42.L,$4000.W
         and.l       #42.L,$4000.W
         and         #42.L,$4000.L
         and.b       #42.L,$4000.L
         and.w       #42.L,$4000.L
         and.l       #42.L,$4000.L

* M68kMnemonic{and, DATA, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         and         d0,d0
         and.b       d0,d0
         and.w       d0,d0
         and.l       d0,d0
         and         (a0),d0
         and.b       (a0),d0
         and.w       (a0),d0
         and.l       (a0),d0
         and         (a0)+,d0
         and.b       (a0)+,d0
         and.w       (a0)+,d0
         and.l       (a0)+,d0
         and         -(a0),d0
         and.b       -(a0),d0
         and.w       -(a0),d0
         and.l       -(a0),d0
         and         42(a0),d0
         and.b       42(a0),d0
         and.w       42(a0),d0
         and.l       42(a0),d0
         and         (-42,a0),d0
         and.b       (-42,a0),d0
         and.w       (-42,a0),d0
         and.l       (-42,a0),d0
         and         12(a0,d0),d0
         and.b       12(a0,d0),d0
         and.w       12(a0,d0),d0
         and.l       12(a0,d0),d0
         and         (12,a0,a0),d0
         and.b       (12,a0,a0),d0
         and.w       (12,a0,a0),d0
         and.l       (12,a0,a0),d0
         and         $4000,d0
         and.b       $4000,d0
         and.w       $4000,d0
         and.l       $4000,d0
         and         $4000.W,d0
         and.b       $4000.W,d0
         and.w       $4000.W,d0
         and.l       $4000.W,d0
         and         $4000.L,d0
         and.b       $4000.L,d0
         and.w       $4000.L,d0
         and.l       $4000.L,d0
         and         (PC),d0
         and.b       (PC),d0
         and.w       (PC),d0
         and.l       (PC),d0
         and         66(PC),d0
         and.b       66(PC),d0
         and.w       66(PC),d0
         and.l       66(PC),d0
         and         (-66,PC),d0
         and.b       (-66,PC),d0
         and.w       (-66,PC),d0
         and.l       (-66,PC),d0
         and         66(PC,d0),d0
         and.b       66(PC,d0),d0
         and.w       66(PC,d0),d0
         and.l       66(PC,d0),d0
         and         (66,PC,a0),d0
         and.b       (66,PC,a0),d0
         and.w       (66,PC,a0),d0
         and.l       (66,PC,a0),d0


********************************************************************************

* M68kMnemonic{andi, IMMEDIATE, CCR_REGISTER, [BYTE], MC68000 Family, AAAAA, ?????}
         andi        #42.L,CCR
         andi.b      #42.L,CCR

* M68kMnemonic{andi, IMMEDIATE, SR_REGISTER, [WORD], MC68000 Family, PRIVILEGED, TRAP, AAAAA, ?????}
         andi        #42.L,SR
         andi.w      #42.L,SR

* M68kMnemonic{andi, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         andi        #42.L,d0
         andi.b      #42.L,d0
         andi.w      #42.L,d0
         andi.l      #42.L,d0
         andi        #42.L,(a0)
         andi.b      #42.L,(a0)
         andi.w      #42.L,(a0)
         andi.l      #42.L,(a0)
         andi        #42.L,(a0)+
         andi.b      #42.L,(a0)+
         andi.w      #42.L,(a0)+
         andi.l      #42.L,(a0)+
         andi        #42.L,-(a0)
         andi.b      #42.L,-(a0)
         andi.w      #42.L,-(a0)
         andi.l      #42.L,-(a0)
         andi        #42.L,42(a0)
         andi.b      #42.L,42(a0)
         andi.w      #42.L,42(a0)
         andi.l      #42.L,42(a0)
         andi        #42.L,(-42,a0)
         andi.b      #42.L,(-42,a0)
         andi.w      #42.L,(-42,a0)
         andi.l      #42.L,(-42,a0)
         andi        #42.L,12(a0,d0)
         andi.b      #42.L,12(a0,d0)
         andi.w      #42.L,12(a0,d0)
         andi.l      #42.L,12(a0,d0)
         andi        #42.L,(12,a0,a0)
         andi.b      #42.L,(12,a0,a0)
         andi.w      #42.L,(12,a0,a0)
         andi.l      #42.L,(12,a0,a0)
         andi        #42.L,$4000
         andi.b      #42.L,$4000
         andi.w      #42.L,$4000
         andi.l      #42.L,$4000
         andi        #42.L,$4000.W
         andi.b      #42.L,$4000.W
         andi.w      #42.L,$4000.W
         andi.l      #42.L,$4000.W
         andi        #42.L,$4000.L
         andi.b      #42.L,$4000.L
         andi.w      #42.L,$4000.L
         andi.l      #42.L,$4000.L


********************************************************************************

* M68kMnemonic{asl, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, *****}
         asl         d0
         asl.b       d0
         asl.w       d0
         asl.l       d0

* M68kMnemonic{asl, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, *****}
         asl         d0,d0
         asl.b       d0,d0
         asl.w       d0,d0
         asl.l       d0,d0

* M68kMnemonic{asl, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, *****}
         asl         #1,d0
         asl.b       #1,d0
         asl.w       #1,d0
         asl.l       #1,d0

* M68kMnemonic{asl, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, *****}
         asl         (a0)
         asl.w       (a0)
         asl         (a0)+
         asl.w       (a0)+
         asl         -(a0)
         asl.w       -(a0)
         asl         42(a0)
         asl.w       42(a0)
         asl         (-42,a0)
         asl.w       (-42,a0)
         asl         12(a0,d0)
         asl.w       12(a0,d0)
         asl         (12,a0,a0)
         asl.w       (12,a0,a0)
         asl         $4000
         asl.w       $4000
         asl         $4000.W
         asl.w       $4000.W
         asl         $4000.L
         asl.w       $4000.L


********************************************************************************

* M68kMnemonic{asr, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         asr         d0
         asr.b       d0
         asr.w       d0
         asr.l       d0

* M68kMnemonic{asr, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         asr         d0,d0
         asr.b       d0,d0
         asr.w       d0,d0
         asr.l       d0,d0

* M68kMnemonic{asr, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         asr         #1,d0
         asr.b       #1,d0
         asr.w       #1,d0
         asr.l       #1,d0

* M68kMnemonic{asr, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, ***0*}
         asr         (a0)
         asr.w       (a0)
         asr         (a0)+
         asr.w       (a0)+
         asr         -(a0)
         asr.w       -(a0)
         asr         42(a0)
         asr.w       42(a0)
         asr         (-42,a0)
         asr.w       (-42,a0)
         asr         12(a0,d0)
         asr.w       12(a0,d0)
         asr         (12,a0,a0)
         asr.w       (12,a0,a0)
         asr         $4000
         asr.w       $4000
         asr         $4000.W
         asr.w       $4000.W
         asr         $4000.L
         asr.w       $4000.L


********************************************************************************

* M68kMnemonic{bcc, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, ----?}
label00: bcc         label00
         bcc.s       label00
         bcc.b       label00
         bcc.w       label00

* M68kMnemonic{bcc, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, ----?}
label01: bcc.l       label00


********************************************************************************

* M68kMnemonic{bchg, DATA_REGISTER, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         bchg        d0,d0
         bchg.l      d0,d0

* M68kMnemonic{bchg, QUICK_IMMEDIATE, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         bchg        #1,d0
         bchg.l      #1,d0

* M68kMnemonic{bchg, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE], MC68000 Family, --*--}
         bchg        d0,(a0)
         bchg.b      d0,(a0)
         bchg        d0,(a0)+
         bchg.b      d0,(a0)+
         bchg        d0,-(a0)
         bchg.b      d0,-(a0)
         bchg        d0,42(a0)
         bchg.b      d0,42(a0)
         bchg        d0,(-42,a0)
         bchg.b      d0,(-42,a0)
         bchg        d0,12(a0,d0)
         bchg.b      d0,12(a0,d0)
         bchg        d0,(12,a0,a0)
         bchg.b      d0,(12,a0,a0)
         bchg        d0,$4000
         bchg.b      d0,$4000
         bchg        d0,$4000.W
         bchg.b      d0,$4000.W
         bchg        d0,$4000.L
         bchg.b      d0,$4000.L

* M68kMnemonic{bchg, QUICK_IMMEDIATE, ALTERABLE_MEMORY, [BYTE], MC68000 Family, --*--}
         bchg        #1,(a0)
         bchg.b      #1,(a0)
         bchg        #1,(a0)+
         bchg.b      #1,(a0)+
         bchg        #1,-(a0)
         bchg.b      #1,-(a0)
         bchg        #1,42(a0)
         bchg.b      #1,42(a0)
         bchg        #1,(-42,a0)
         bchg.b      #1,(-42,a0)
         bchg        #1,12(a0,d0)
         bchg.b      #1,12(a0,d0)
         bchg        #1,(12,a0,a0)
         bchg.b      #1,(12,a0,a0)
         bchg        #1,$4000
         bchg.b      #1,$4000
         bchg        #1,$4000.W
         bchg.b      #1,$4000.W
         bchg        #1,$4000.L
         bchg.b      #1,$4000.L


********************************************************************************

* M68kMnemonic{bclr, DATA_REGISTER, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         bclr        d0,d0
         bclr.l      d0,d0

* M68kMnemonic{bclr, QUICK_IMMEDIATE, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         bclr        #1,d0
         bclr.l      #1,d0

* M68kMnemonic{bclr, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE], MC68000 Family, --*--}
         bclr        d0,(a0)
         bclr.b      d0,(a0)
         bclr        d0,(a0)+
         bclr.b      d0,(a0)+
         bclr        d0,-(a0)
         bclr.b      d0,-(a0)
         bclr        d0,42(a0)
         bclr.b      d0,42(a0)
         bclr        d0,(-42,a0)
         bclr.b      d0,(-42,a0)
         bclr        d0,12(a0,d0)
         bclr.b      d0,12(a0,d0)
         bclr        d0,(12,a0,a0)
         bclr.b      d0,(12,a0,a0)
         bclr        d0,$4000
         bclr.b      d0,$4000
         bclr        d0,$4000.W
         bclr.b      d0,$4000.W
         bclr        d0,$4000.L
         bclr.b      d0,$4000.L

* M68kMnemonic{bclr, QUICK_IMMEDIATE, ALTERABLE_MEMORY, [BYTE], MC68000 Family, --*--}
         bclr        #1,(a0)
         bclr.b      #1,(a0)
         bclr        #1,(a0)+
         bclr.b      #1,(a0)+
         bclr        #1,-(a0)
         bclr.b      #1,-(a0)
         bclr        #1,42(a0)
         bclr.b      #1,42(a0)
         bclr        #1,(-42,a0)
         bclr.b      #1,(-42,a0)
         bclr        #1,12(a0,d0)
         bclr.b      #1,12(a0,d0)
         bclr        #1,(12,a0,a0)
         bclr.b      #1,(12,a0,a0)
         bclr        #1,$4000
         bclr.b      #1,$4000
         bclr        #1,$4000.W
         bclr.b      #1,$4000.W
         bclr        #1,$4000.L
         bclr.b      #1,$4000.L


********************************************************************************

* M68kMnemonic{bcs, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, ----?}
label02: bcs         label02
         bcs.s       label02
         bcs.b       label02
         bcs.w       label02

* M68kMnemonic{bcs, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, ----?}
label03: bcs.l       label02


********************************************************************************

* M68kMnemonic{beq, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, --?--}
label04: beq         label04
         beq.s       label04
         beq.b       label04
         beq.w       label04

* M68kMnemonic{beq, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, --?--}
label05: beq.l       label04


********************************************************************************

* M68kMnemonic{bfchg, BIT_FIELD_ALTERABLE, NONE, [UNSIZED], MC68020+, -**00}
         bfchg     d0{0:1}
         bfchg     (a0){0:1}
         bfchg     42(a0){0:1}
         bfchg     (-42,a0){0:1}
         bfchg     12(a0,d0){0:1}
         bfchg     (12,a0,a0){0:1}
         bfchg     $4000{0:1}
         bfchg     $4000.W{0:1}
         bfchg     $4000.L{0:1}


********************************************************************************

* M68kMnemonic{bfclr, BIT_FIELD_ALTERABLE, NONE, [UNSIZED], MC68020+, -**00}
         bfclr     d0{0:1}
         bfclr     (a0){0:1}
         bfclr     42(a0){0:1}
         bfclr     (-42,a0){0:1}
         bfclr     12(a0,d0){0:1}
         bfclr     (12,a0,a0){0:1}
         bfclr     $4000{0:1}
         bfclr     $4000.W{0:1}
         bfclr     $4000.L{0:1}


********************************************************************************

* M68kMnemonic{bfexts, BIT_FIELD_SOURCE, DATA_REGISTER, [UNSIZED], MC68020+, -**00}
         bfexts    d0{0:1},d0
         bfexts    (a0){0:1},d0
         bfexts    42(a0){0:1},d0
         bfexts    (-42,a0){0:1},d0
         bfexts    12(a0,d0){0:1},d0
         bfexts    (12,a0,a0){0:1},d0
         bfexts    $4000{0:1},d0
         bfexts    $4000.W{0:1},d0
         bfexts    $4000.L{0:1},d0
         bfexts    (PC){0:1},d0
         bfexts    66(PC){0:1},d0
         bfexts    (-66,PC){0:1},d0
         bfexts    66(PC,d0){0:1},d0
         bfexts    (66,PC,a0){0:1},d0


********************************************************************************

* M68kMnemonic{bfextu, BIT_FIELD_SOURCE, DATA_REGISTER, [UNSIZED], MC68020+, -**00}
         bfextu    d0{0:1},d0
         bfextu    (a0){0:1},d0
         bfextu    42(a0){0:1},d0
         bfextu    (-42,a0){0:1},d0
         bfextu    12(a0,d0){0:1},d0
         bfextu    (12,a0,a0){0:1},d0
         bfextu    $4000{0:1},d0
         bfextu    $4000.W{0:1},d0
         bfextu    $4000.L{0:1},d0
         bfextu    (PC){0:1},d0
         bfextu    66(PC){0:1},d0
         bfextu    (-66,PC){0:1},d0
         bfextu    66(PC,d0){0:1},d0
         bfextu    (66,PC,a0){0:1},d0


********************************************************************************

* M68kMnemonic{bfffo, BIT_FIELD_SOURCE, DATA_REGISTER, [UNSIZED], MC68020+, -**00}
         bfffo     d0{0:1},d0
         bfffo     (a0){0:1},d0
         bfffo     42(a0){0:1},d0
         bfffo     (-42,a0){0:1},d0
         bfffo     12(a0,d0){0:1},d0
         bfffo     (12,a0,a0){0:1},d0
         bfffo     $4000{0:1},d0
         bfffo     $4000.W{0:1},d0
         bfffo     $4000.L{0:1},d0
         bfffo     (PC){0:1},d0
         bfffo     66(PC){0:1},d0
         bfffo     (-66,PC){0:1},d0
         bfffo     66(PC,d0){0:1},d0
         bfffo     (66,PC,a0){0:1},d0


********************************************************************************

* M68kMnemonic{bfins, DATA_REGISTER, BIT_FIELD_ALTERABLE, [UNSIZED], MC68020+, -**00}
         bfins     d0,d0{0:1}
         bfins     d0,(a0){0:1}
         bfins     d0,42(a0){0:1}
         bfins     d0,(-42,a0){0:1}
         bfins     d0,12(a0,d0){0:1}
         bfins     d0,(12,a0,a0){0:1}
         bfins     d0,$4000{0:1}
         bfins     d0,$4000.W{0:1}
         bfins     d0,$4000.L{0:1}


********************************************************************************

* M68kMnemonic{bfset, BIT_FIELD_ALTERABLE, NONE, [UNSIZED], MC68020+, -**00}
         bfset     d0{0:1}
         bfset     (a0){0:1}
         bfset     42(a0){0:1}
         bfset     (-42,a0){0:1}
         bfset     12(a0,d0){0:1}
         bfset     (12,a0,a0){0:1}
         bfset     $4000{0:1}
         bfset     $4000.W{0:1}
         bfset     $4000.L{0:1}


********************************************************************************

* M68kMnemonic{bftst, BIT_FIELD_SOURCE, NONE, [UNSIZED], MC68020+, -**00}
         bftst     d0{0:1}
         bftst     (a0){0:1}
         bftst     42(a0){0:1}
         bftst     (-42,a0){0:1}
         bftst     12(a0,d0){0:1}
         bftst     (12,a0,a0){0:1}
         bftst     $4000{0:1}
         bftst     $4000.W{0:1}
         bftst     $4000.L{0:1}
         bftst     (PC){0:1}
         bftst     66(PC){0:1}
         bftst     (-66,PC){0:1}
         bftst     66(PC,d0){0:1}
         bftst     (66,PC,a0){0:1}


********************************************************************************

* M68kMnemonic{bge, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, -?-?-}
label06: bge         label06
         bge.s       label06
         bge.b       label06
         bge.w       label06

* M68kMnemonic{bge, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, -?-?-}
label07: bge.l       label06


********************************************************************************

* M68kMnemonic{bgnd, NONE, NONE, [UNSIZED], [CPU32]}
         bgnd


********************************************************************************

* M68kMnemonic{bgt, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, -???-}
label08: bgt         label08
         bgt.s       label08
         bgt.b       label08
         bgt.w       label08

* M68kMnemonic{bgt, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, -???-}
label09: bgt.l       label08


********************************************************************************

* M68kMnemonic{bhi, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, --?-?}
label10: bhi         label10
         bhi.s       label10
         bhi.b       label10
         bhi.w       label10

* M68kMnemonic{bhi, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, --?-?}
label11: bhi.l       label10


********************************************************************************

* M68kMnemonic{bhs, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, ----?}
label12: bhs         label12
         bhs.s       label12
         bhs.b       label12
         bhs.w       label12

* M68kMnemonic{bhs, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, ----?}
label13: bhs.l       label12


********************************************************************************

* M68kMnemonic{bkpt, QUICK_IMMEDIATE, NONE, [UNSIZED], MC68010+, TRAP}
         bkpt      #1


********************************************************************************

* M68kMnemonic{ble, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, -???-}
label14: ble         label14
         ble.s       label14
         ble.b       label14
         ble.w       label14

* M68kMnemonic{ble, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, -???-}
label15: ble.l       label14


********************************************************************************

* M68kMnemonic{blo, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, ----?}
label16: blo         label16
         blo.s       label16
         blo.b       label16
         blo.w       label16

* M68kMnemonic{blo, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, ----?}
label17: blo.l       label16


********************************************************************************

* M68kMnemonic{bls, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, --?-?}
label18: bls         label18
         bls.s       label18
         bls.b       label18
         bls.w       label18

* M68kMnemonic{bls, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, --?-?}
label19: bls.l       label18


********************************************************************************

* M68kMnemonic{blt, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, -?-?-}
label20: blt         label20
         blt.s       label20
         blt.b       label20
         blt.w       label20

* M68kMnemonic{blt, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, -?-?-}
label21: blt.l       label20


********************************************************************************

* M68kMnemonic{bmi, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, -?---}
label22: bmi         label22
         bmi.s       label22
         bmi.b       label22
         bmi.w       label22

* M68kMnemonic{bmi, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, -?---}
label23: bmi.l       label22


********************************************************************************

* M68kMnemonic{bne, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, --?--}
label24: bne         label24
         bne.s       label24
         bne.b       label24
         bne.w       label24

* M68kMnemonic{bne, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, --?--}
label25: bne.l       label24


********************************************************************************

* M68kMnemonic{bpl, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, -?---}
label26: bpl         label26
         bpl.s       label26
         bpl.b       label26
         bpl.w       label26

* M68kMnemonic{bpl, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, -?---}
label27: bpl.l       label26


********************************************************************************

* M68kMnemonic{bra, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH}
label28: bra         label28
         bra.s       label28
         bra.b       label28
         bra.w       label28

* M68kMnemonic{bra, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH}
label29: bra.l       label28


********************************************************************************

* M68kMnemonic{bset, DATA_REGISTER, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         bset        d0,d0
         bset.l      d0,d0

* M68kMnemonic{bset, QUICK_IMMEDIATE, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         bset        #1,d0
         bset.l      #1,d0

* M68kMnemonic{bset, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE], MC68000 Family, --*--}
         bset        d0,(a0)
         bset.b      d0,(a0)
         bset        d0,(a0)+
         bset.b      d0,(a0)+
         bset        d0,-(a0)
         bset.b      d0,-(a0)
         bset        d0,42(a0)
         bset.b      d0,42(a0)
         bset        d0,(-42,a0)
         bset.b      d0,(-42,a0)
         bset        d0,12(a0,d0)
         bset.b      d0,12(a0,d0)
         bset        d0,(12,a0,a0)
         bset.b      d0,(12,a0,a0)
         bset        d0,$4000
         bset.b      d0,$4000
         bset        d0,$4000.W
         bset.b      d0,$4000.W
         bset        d0,$4000.L
         bset.b      d0,$4000.L

* M68kMnemonic{bset, QUICK_IMMEDIATE, ALTERABLE_MEMORY, [BYTE], MC68000 Family, --*--}
         bset        #1,(a0)
         bset.b      #1,(a0)
         bset        #1,(a0)+
         bset.b      #1,(a0)+
         bset        #1,-(a0)
         bset.b      #1,-(a0)
         bset        #1,42(a0)
         bset.b      #1,42(a0)
         bset        #1,(-42,a0)
         bset.b      #1,(-42,a0)
         bset        #1,12(a0,d0)
         bset.b      #1,12(a0,d0)
         bset        #1,(12,a0,a0)
         bset.b      #1,(12,a0,a0)
         bset        #1,$4000
         bset.b      #1,$4000
         bset        #1,$4000.W
         bset.b      #1,$4000.W
         bset        #1,$4000.L
         bset.b      #1,$4000.L


********************************************************************************

* M68kMnemonic{bsr, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH}
label30: bsr         label30
         bsr.s       label30
         bsr.b       label30
         bsr.w       label30

* M68kMnemonic{bsr, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH}
label31: bsr.l       label30


********************************************************************************

* M68kMnemonic{btst, DATA_REGISTER, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         btst        d0,d0
         btst.l      d0,d0

* M68kMnemonic{btst, QUICK_IMMEDIATE, DATA_REGISTER, [LONGWORD], MC68000 Family, --*--}
         btst        #1,d0
         btst.l      #1,d0

* M68kMnemonic{btst, QUICK_IMMEDIATE, MEMORY_WITHOUT_IMMEDIATE, [BYTE], MC68000 Family, --*--}
         btst        #1,(a0)
         btst.b      #1,(a0)
         btst        #1,(a0)+
         btst.b      #1,(a0)+
         btst        #1,-(a0)
         btst.b      #1,-(a0)
         btst        #1,42(a0)
         btst.b      #1,42(a0)
         btst        #1,(-42,a0)
         btst.b      #1,(-42,a0)
         btst        #1,12(a0,d0)
         btst.b      #1,12(a0,d0)
         btst        #1,(12,a0,a0)
         btst.b      #1,(12,a0,a0)
         btst        #1,$4000
         btst.b      #1,$4000
         btst        #1,$4000.W
         btst.b      #1,$4000.W
         btst        #1,$4000.L
         btst.b      #1,$4000.L
         btst        #1,(PC)
         btst.b      #1,(PC)
         btst        #1,66(PC)
         btst.b      #1,66(PC)
         btst        #1,(-66,PC)
         btst.b      #1,(-66,PC)
         btst        #1,66(PC,d0)
         btst.b      #1,66(PC,d0)
         btst        #1,(66,PC,a0)
         btst.b      #1,(66,PC,a0)

* M68kMnemonic{btst, DATA_REGISTER, MEMORY, [BYTE], MC68000 Family, --*--}
         btst        d0,(a0)
         btst.b      d0,(a0)
         btst        d0,(a0)+
         btst.b      d0,(a0)+
         btst        d0,-(a0)
         btst.b      d0,-(a0)
         btst        d0,42(a0)
         btst.b      d0,42(a0)
         btst        d0,(-42,a0)
         btst.b      d0,(-42,a0)
         btst        d0,12(a0,d0)
         btst.b      d0,12(a0,d0)
         btst        d0,(12,a0,a0)
         btst.b      d0,(12,a0,a0)
         btst        d0,$4000
         btst.b      d0,$4000
         btst        d0,$4000.W
         btst.b      d0,$4000.W
         btst        d0,$4000.L
         btst.b      d0,$4000.L
         btst        d0,(PC)
         btst.b      d0,(PC)
         btst        d0,66(PC)
         btst.b      d0,66(PC)
         btst        d0,(-66,PC)
         btst.b      d0,(-66,PC)
         btst        d0,66(PC,d0)
         btst.b      d0,66(PC,d0)
         btst        d0,(66,PC,a0)
         btst.b      d0,(66,PC,a0)
         btst        d0,#42.L
         btst.b      d0,#42.L


********************************************************************************

* M68kMnemonic{bvc, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, ---?-}
label32: bvc         label32
         bvc.s       label32
         bvc.b       label32
         bvc.w       label32

* M68kMnemonic{bvc, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, ---?-}
label33: bvc.l       label32


********************************************************************************

* M68kMnemonic{bvs, BRANCH_DESTINATION, NONE, [SINGLE, BYTE, WORD], MC68000 Family, BRANCH, ---?-}
label34: bvs         label34
         bvs.s       label34
         bvs.b       label34
         bvs.w       label34

* M68kMnemonic{bvs, BRANCH_DESTINATION, NONE, [LONGWORD], MC68020+/CPU32, BRANCH, ---?-}
label35: bvs.l       label34


********************************************************************************

* M68kMnemonic{callm, QUICK_IMMEDIATE, CONTROL, [UNSIZED], [M_68020], JUMP}
         callm     #1,(a0)
         callm     #1,42(a0)
         callm     #1,(-42,a0)
         callm     #1,12(a0,d0)
         callm     #1,(12,a0,a0)
         callm     #1,$4000
         callm     #1,$4000.W
         callm     #1,$4000.L
         callm     #1,(PC)
         callm     #1,66(PC)
         callm     #1,(-66,PC)
         callm     #1,66(PC,d0)
         callm     #1,(66,PC,a0)


********************************************************************************

* M68kMnemonic{cas, DATA_REGISTER, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE, WORD, LONGWORD], MC68020+, -****}
         cas         d0,d0,(a0)
         cas.b       d0,d0,(a0)
         cas.w       d0,d0,(a0)
         cas.l       d0,d0,(a0)
         cas         d0,d0,(a0)+
         cas.b       d0,d0,(a0)+
         cas.w       d0,d0,(a0)+
         cas.l       d0,d0,(a0)+
         cas         d0,d0,-(a0)
         cas.b       d0,d0,-(a0)
         cas.w       d0,d0,-(a0)
         cas.l       d0,d0,-(a0)
         cas         d0,d0,42(a0)
         cas.b       d0,d0,42(a0)
         cas.w       d0,d0,42(a0)
         cas.l       d0,d0,42(a0)
         cas         d0,d0,(-42,a0)
         cas.b       d0,d0,(-42,a0)
         cas.w       d0,d0,(-42,a0)
         cas.l       d0,d0,(-42,a0)
         cas         d0,d0,12(a0,d0)
         cas.b       d0,d0,12(a0,d0)
         cas.w       d0,d0,12(a0,d0)
         cas.l       d0,d0,12(a0,d0)
         cas         d0,d0,(12,a0,a0)
         cas.b       d0,d0,(12,a0,a0)
         cas.w       d0,d0,(12,a0,a0)
         cas.l       d0,d0,(12,a0,a0)
         cas         d0,d0,$4000
         cas.b       d0,d0,$4000
         cas.w       d0,d0,$4000
         cas.l       d0,d0,$4000
         cas         d0,d0,$4000.W
         cas.b       d0,d0,$4000.W
         cas.w       d0,d0,$4000.W
         cas.l       d0,d0,$4000.W
         cas         d0,d0,$4000.L
         cas.b       d0,d0,$4000.L
         cas.w       d0,d0,$4000.L
         cas.l       d0,d0,$4000.L


********************************************************************************

* M68kMnemonic{cas2, DOUBLE_DATA_REGISTER, DOUBLE_DATA_REGISTER, CAS2_ADDRESS_PAIR, [WORD, LONGWORD], MC68020+, -****}
         cas2        d0:d1,d0:d1,(a0):(a1)
         cas2.w      d0:d1,d0:d1,(a0):(a1)
         cas2.l      d0:d1,d0:d1,(a0):(a1)
         cas2        d0:d1,d0:d1,(d0):(d1)
         cas2.w      d0:d1,d0:d1,(d0):(d1)
         cas2.l      d0:d1,d0:d1,(d0):(d1)
         cas2        d0:d1,d0:d1,(a0):(d1)
         cas2.w      d0:d1,d0:d1,(a0):(d1)
         cas2.l      d0:d1,d0:d1,(a0):(d1)
         cas2        d0:d1,d0:d1,(d0):(a1)
         cas2.w      d0:d1,d0:d1,(d0):(a1)
         cas2.l      d0:d1,d0:d1,(d0):(a1)


********************************************************************************

* M68kMnemonic{chk, DATA, DATA_REGISTER, [WORD], MC68000 Family, TRAP, -*UUU}
         chk         d0,d0
         chk.w       d0,d0
         chk         (a0),d0
         chk.w       (a0),d0
         chk         (a0)+,d0
         chk.w       (a0)+,d0
         chk         -(a0),d0
         chk.w       -(a0),d0
         chk         42(a0),d0
         chk.w       42(a0),d0
         chk         (-42,a0),d0
         chk.w       (-42,a0),d0
         chk         12(a0,d0),d0
         chk.w       12(a0,d0),d0
         chk         (12,a0,a0),d0
         chk.w       (12,a0,a0),d0
         chk         $4000,d0
         chk.w       $4000,d0
         chk         $4000.W,d0
         chk.w       $4000.W,d0
         chk         $4000.L,d0
         chk.w       $4000.L,d0
         chk         (PC),d0
         chk.w       (PC),d0
         chk         66(PC),d0
         chk.w       66(PC),d0
         chk         (-66,PC),d0
         chk.w       (-66,PC),d0
         chk         66(PC,d0),d0
         chk.w       66(PC,d0),d0
         chk         (66,PC,a0),d0
         chk.w       (66,PC,a0),d0
         chk         #42.L,d0
         chk.w       #42.L,d0

* M68kMnemonic{chk, DATA, DATA_REGISTER, [LONGWORD], MC68020+, TRAP, -*UUU}
         chk.l       d0,d0
         chk.l       (a0),d0
         chk.l       (a0)+,d0
         chk.l       -(a0),d0
         chk.l       42(a0),d0
         chk.l       (-42,a0),d0
         chk.l       12(a0,d0),d0
         chk.l       (12,a0,a0),d0
         chk.l       $4000,d0
         chk.l       $4000.W,d0
         chk.l       $4000.L,d0
         chk.l       (PC),d0
         chk.l       66(PC),d0
         chk.l       (-66,PC),d0
         chk.l       66(PC,d0),d0
         chk.l       (66,PC,a0),d0
         chk.l       #42.L,d0


********************************************************************************

* M68kMnemonic{chk2, CONTROL, DATA_OR_ADDRESS_REGISTER, [BYTE, WORD, LONGWORD], MC68020+/CPU32, TRAP, -U*U*}
         chk2        (a0),d0
         chk2.b      (a0),d0
         chk2.w      (a0),d0
         chk2.l      (a0),d0
         chk2        (a0),a0
         chk2.b      (a0),a0
         chk2.w      (a0),a0
         chk2.l      (a0),a0
         chk2        42(a0),d0
         chk2.b      42(a0),d0
         chk2.w      42(a0),d0
         chk2.l      42(a0),d0
         chk2        42(a0),a0
         chk2.b      42(a0),a0
         chk2.w      42(a0),a0
         chk2.l      42(a0),a0
         chk2        (-42,a0),d0
         chk2.b      (-42,a0),d0
         chk2.w      (-42,a0),d0
         chk2.l      (-42,a0),d0
         chk2        (-42,a0),a0
         chk2.b      (-42,a0),a0
         chk2.w      (-42,a0),a0
         chk2.l      (-42,a0),a0
         chk2        12(a0,d0),d0
         chk2.b      12(a0,d0),d0
         chk2.w      12(a0,d0),d0
         chk2.l      12(a0,d0),d0
         chk2        12(a0,d0),a0
         chk2.b      12(a0,d0),a0
         chk2.w      12(a0,d0),a0
         chk2.l      12(a0,d0),a0
         chk2        (12,a0,a0),d0
         chk2.b      (12,a0,a0),d0
         chk2.w      (12,a0,a0),d0
         chk2.l      (12,a0,a0),d0
         chk2        (12,a0,a0),a0
         chk2.b      (12,a0,a0),a0
         chk2.w      (12,a0,a0),a0
         chk2.l      (12,a0,a0),a0
         chk2        $4000,d0
         chk2.b      $4000,d0
         chk2.w      $4000,d0
         chk2.l      $4000,d0
         chk2        $4000,a0
         chk2.b      $4000,a0
         chk2.w      $4000,a0
         chk2.l      $4000,a0
         chk2        $4000.W,d0
         chk2.b      $4000.W,d0
         chk2.w      $4000.W,d0
         chk2.l      $4000.W,d0
         chk2        $4000.W,a0
         chk2.b      $4000.W,a0
         chk2.w      $4000.W,a0
         chk2.l      $4000.W,a0
         chk2        $4000.L,d0
         chk2.b      $4000.L,d0
         chk2.w      $4000.L,d0
         chk2.l      $4000.L,d0
         chk2        $4000.L,a0
         chk2.b      $4000.L,a0
         chk2.w      $4000.L,a0
         chk2.l      $4000.L,a0
         chk2        (PC),d0
         chk2.b      (PC),d0
         chk2.w      (PC),d0
         chk2.l      (PC),d0
         chk2        (PC),a0
         chk2.b      (PC),a0
         chk2.w      (PC),a0
         chk2.l      (PC),a0
         chk2        66(PC),d0
         chk2.b      66(PC),d0
         chk2.w      66(PC),d0
         chk2.l      66(PC),d0
         chk2        66(PC),a0
         chk2.b      66(PC),a0
         chk2.w      66(PC),a0
         chk2.l      66(PC),a0
         chk2        (-66,PC),d0
         chk2.b      (-66,PC),d0
         chk2.w      (-66,PC),d0
         chk2.l      (-66,PC),d0
         chk2        (-66,PC),a0
         chk2.b      (-66,PC),a0
         chk2.w      (-66,PC),a0
         chk2.l      (-66,PC),a0
         chk2        66(PC,d0),d0
         chk2.b      66(PC,d0),d0
         chk2.w      66(PC,d0),d0
         chk2.l      66(PC,d0),d0
         chk2        66(PC,d0),a0
         chk2.b      66(PC,d0),a0
         chk2.w      66(PC,d0),a0
         chk2.l      66(PC,d0),a0
         chk2        (66,PC,a0),d0
         chk2.b      (66,PC,a0),d0
         chk2.w      (66,PC,a0),d0
         chk2.l      (66,PC,a0),d0
         chk2        (66,PC,a0),a0
         chk2.b      (66,PC,a0),a0
         chk2.w      (66,PC,a0),a0
         chk2.l      (66,PC,a0),a0


********************************************************************************

* M68kMnemonic{clr, ALTERABLE_DATA, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, -0100}
         clr         d0
         clr.b       d0
         clr.w       d0
         clr.l       d0
         clr         (a0)
         clr.b       (a0)
         clr.w       (a0)
         clr.l       (a0)
         clr         (a0)+
         clr.b       (a0)+
         clr.w       (a0)+
         clr.l       (a0)+
         clr         -(a0)
         clr.b       -(a0)
         clr.w       -(a0)
         clr.l       -(a0)
         clr         42(a0)
         clr.b       42(a0)
         clr.w       42(a0)
         clr.l       42(a0)
         clr         (-42,a0)
         clr.b       (-42,a0)
         clr.w       (-42,a0)
         clr.l       (-42,a0)
         clr         12(a0,d0)
         clr.b       12(a0,d0)
         clr.w       12(a0,d0)
         clr.l       12(a0,d0)
         clr         (12,a0,a0)
         clr.b       (12,a0,a0)
         clr.w       (12,a0,a0)
         clr.l       (12,a0,a0)
         clr         $4000
         clr.b       $4000
         clr.w       $4000
         clr.l       $4000
         clr         $4000.W
         clr.b       $4000.W
         clr.w       $4000.W
         clr.l       $4000.W
         clr         $4000.L
         clr.b       $4000.L
         clr.w       $4000.L
         clr.l       $4000.L


********************************************************************************

* M68kMnemonic{cmp, ADDRESS_REGISTER, DATA_REGISTER, [WORD, LONGWORD], MC68000 Family, -****}
         cmp         a0,d0
         cmp.w       a0,d0
         cmp.l       a0,d0

* M68kMnemonic{cmp, ADDRESS_REGISTER_INDIRECT_POST_INCREMENT, ADDRESS_REGISTER_INDIRECT_POST_INCREMENT, [BYTE, WORD, LONGWORD], MC68000 Family, -****}
         cmp         (a0)+,(a0)+
         cmp.b       (a0)+,(a0)+
         cmp.w       (a0)+,(a0)+
         cmp.l       (a0)+,(a0)+

* M68kMnemonic{cmp, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -****}
         cmp         #42.L,d0
         cmp.b       #42.L,d0
         cmp.w       #42.L,d0
         cmp.l       #42.L,d0
         cmp         #42.L,(a0)
         cmp.b       #42.L,(a0)
         cmp.w       #42.L,(a0)
         cmp.l       #42.L,(a0)
         cmp         #42.L,(a0)+
         cmp.b       #42.L,(a0)+
         cmp.w       #42.L,(a0)+
         cmp.l       #42.L,(a0)+
         cmp         #42.L,-(a0)
         cmp.b       #42.L,-(a0)
         cmp.w       #42.L,-(a0)
         cmp.l       #42.L,-(a0)
         cmp         #42.L,42(a0)
         cmp.b       #42.L,42(a0)
         cmp.w       #42.L,42(a0)
         cmp.l       #42.L,42(a0)
         cmp         #42.L,(-42,a0)
         cmp.b       #42.L,(-42,a0)
         cmp.w       #42.L,(-42,a0)
         cmp.l       #42.L,(-42,a0)
         cmp         #42.L,12(a0,d0)
         cmp.b       #42.L,12(a0,d0)
         cmp.w       #42.L,12(a0,d0)
         cmp.l       #42.L,12(a0,d0)
         cmp         #42.L,(12,a0,a0)
         cmp.b       #42.L,(12,a0,a0)
         cmp.w       #42.L,(12,a0,a0)
         cmp.l       #42.L,(12,a0,a0)
         cmp         #42.L,$4000
         cmp.b       #42.L,$4000
         cmp.w       #42.L,$4000
         cmp.l       #42.L,$4000
         cmp         #42.L,$4000.W
         cmp.b       #42.L,$4000.W
         cmp.w       #42.L,$4000.W
         cmp.l       #42.L,$4000.W
         cmp         #42.L,$4000.L
         cmp.b       #42.L,$4000.L
         cmp.w       #42.L,$4000.L
         cmp.l       #42.L,$4000.L

* M68kMnemonic{cmp, IMMEDIATE, DATA_WITHOUT_IMMEDIATE, [BYTE, WORD, LONGWORD], MC68020+/CPU32, -****}
         cmp         #42.L,(PC)
         cmp.b       #42.L,(PC)
         cmp.w       #42.L,(PC)
         cmp.l       #42.L,(PC)
         cmp         #42.L,66(PC)
         cmp.b       #42.L,66(PC)
         cmp.w       #42.L,66(PC)
         cmp.l       #42.L,66(PC)
         cmp         #42.L,(-66,PC)
         cmp.b       #42.L,(-66,PC)
         cmp.w       #42.L,(-66,PC)
         cmp.l       #42.L,(-66,PC)
         cmp         #42.L,66(PC,d0)
         cmp.b       #42.L,66(PC,d0)
         cmp.w       #42.L,66(PC,d0)
         cmp.l       #42.L,66(PC,d0)
         cmp         #42.L,(66,PC,a0)
         cmp.b       #42.L,(66,PC,a0)
         cmp.w       #42.L,(66,PC,a0)
         cmp.l       #42.L,(66,PC,a0)

* M68kMnemonic{cmp, DATA, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, -****}
         cmp         d0,d0
         cmp.b       d0,d0
         cmp.w       d0,d0
         cmp.l       d0,d0
         cmp         (a0),d0
         cmp.b       (a0),d0
         cmp.w       (a0),d0
         cmp.l       (a0),d0
         cmp         (a0)+,d0
         cmp.b       (a0)+,d0
         cmp.w       (a0)+,d0
         cmp.l       (a0)+,d0
         cmp         -(a0),d0
         cmp.b       -(a0),d0
         cmp.w       -(a0),d0
         cmp.l       -(a0),d0
         cmp         42(a0),d0
         cmp.b       42(a0),d0
         cmp.w       42(a0),d0
         cmp.l       42(a0),d0
         cmp         (-42,a0),d0
         cmp.b       (-42,a0),d0
         cmp.w       (-42,a0),d0
         cmp.l       (-42,a0),d0
         cmp         12(a0,d0),d0
         cmp.b       12(a0,d0),d0
         cmp.w       12(a0,d0),d0
         cmp.l       12(a0,d0),d0
         cmp         (12,a0,a0),d0
         cmp.b       (12,a0,a0),d0
         cmp.w       (12,a0,a0),d0
         cmp.l       (12,a0,a0),d0
         cmp         $4000,d0
         cmp.b       $4000,d0
         cmp.w       $4000,d0
         cmp.l       $4000,d0
         cmp         $4000.W,d0
         cmp.b       $4000.W,d0
         cmp.w       $4000.W,d0
         cmp.l       $4000.W,d0
         cmp         $4000.L,d0
         cmp.b       $4000.L,d0
         cmp.w       $4000.L,d0
         cmp.l       $4000.L,d0
         cmp         (PC),d0
         cmp.b       (PC),d0
         cmp.w       (PC),d0
         cmp.l       (PC),d0
         cmp         66(PC),d0
         cmp.b       66(PC),d0
         cmp.w       66(PC),d0
         cmp.l       66(PC),d0
         cmp         (-66,PC),d0
         cmp.b       (-66,PC),d0
         cmp.w       (-66,PC),d0
         cmp.l       (-66,PC),d0
         cmp         66(PC,d0),d0
         cmp.b       66(PC,d0),d0
         cmp.w       66(PC,d0),d0
         cmp.l       66(PC,d0),d0
         cmp         (66,PC,a0),d0
         cmp.b       (66,PC,a0),d0
         cmp.w       (66,PC,a0),d0
         cmp.l       (66,PC,a0),d0

* M68kMnemonic{cmp, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family, -****}
         cmp         d0,a0
         cmp.w       d0,a0
         cmp.l       d0,a0
         cmp         a0,a0
         cmp.w       a0,a0
         cmp.l       a0,a0
         cmp         (a0),a0
         cmp.w       (a0),a0
         cmp.l       (a0),a0
         cmp         (a0)+,a0
         cmp.w       (a0)+,a0
         cmp.l       (a0)+,a0
         cmp         -(a0),a0
         cmp.w       -(a0),a0
         cmp.l       -(a0),a0
         cmp         42(a0),a0
         cmp.w       42(a0),a0
         cmp.l       42(a0),a0
         cmp         (-42,a0),a0
         cmp.w       (-42,a0),a0
         cmp.l       (-42,a0),a0
         cmp         12(a0,d0),a0
         cmp.w       12(a0,d0),a0
         cmp.l       12(a0,d0),a0
         cmp         (12,a0,a0),a0
         cmp.w       (12,a0,a0),a0
         cmp.l       (12,a0,a0),a0
         cmp         $4000,a0
         cmp.w       $4000,a0
         cmp.l       $4000,a0
         cmp         $4000.W,a0
         cmp.w       $4000.W,a0
         cmp.l       $4000.W,a0
         cmp         $4000.L,a0
         cmp.w       $4000.L,a0
         cmp.l       $4000.L,a0
         cmp         (PC),a0
         cmp.w       (PC),a0
         cmp.l       (PC),a0
         cmp         66(PC),a0
         cmp.w       66(PC),a0
         cmp.l       66(PC),a0
         cmp         (-66,PC),a0
         cmp.w       (-66,PC),a0
         cmp.l       (-66,PC),a0
         cmp         66(PC,d0),a0
         cmp.w       66(PC,d0),a0
         cmp.l       66(PC,d0),a0
         cmp         (66,PC,a0),a0
         cmp.w       (66,PC,a0),a0
         cmp.l       (66,PC,a0),a0
         cmp         #42.L,a0
         cmp.w       #42.L,a0
         cmp.l       #42.L,a0


********************************************************************************

* M68kMnemonic{cmp2, CONTROL, DATA_OR_ADDRESS_REGISTER, [BYTE, WORD, LONGWORD], MC68020+/CPU32, -U*U*}
         cmp2        (a0),d0
         cmp2.b      (a0),d0
         cmp2.w      (a0),d0
         cmp2.l      (a0),d0
         cmp2        (a0),a0
         cmp2.b      (a0),a0
         cmp2.w      (a0),a0
         cmp2.l      (a0),a0
         cmp2        42(a0),d0
         cmp2.b      42(a0),d0
         cmp2.w      42(a0),d0
         cmp2.l      42(a0),d0
         cmp2        42(a0),a0
         cmp2.b      42(a0),a0
         cmp2.w      42(a0),a0
         cmp2.l      42(a0),a0
         cmp2        (-42,a0),d0
         cmp2.b      (-42,a0),d0
         cmp2.w      (-42,a0),d0
         cmp2.l      (-42,a0),d0
         cmp2        (-42,a0),a0
         cmp2.b      (-42,a0),a0
         cmp2.w      (-42,a0),a0
         cmp2.l      (-42,a0),a0
         cmp2        12(a0,d0),d0
         cmp2.b      12(a0,d0),d0
         cmp2.w      12(a0,d0),d0
         cmp2.l      12(a0,d0),d0
         cmp2        12(a0,d0),a0
         cmp2.b      12(a0,d0),a0
         cmp2.w      12(a0,d0),a0
         cmp2.l      12(a0,d0),a0
         cmp2        (12,a0,a0),d0
         cmp2.b      (12,a0,a0),d0
         cmp2.w      (12,a0,a0),d0
         cmp2.l      (12,a0,a0),d0
         cmp2        (12,a0,a0),a0
         cmp2.b      (12,a0,a0),a0
         cmp2.w      (12,a0,a0),a0
         cmp2.l      (12,a0,a0),a0
         cmp2        $4000,d0
         cmp2.b      $4000,d0
         cmp2.w      $4000,d0
         cmp2.l      $4000,d0
         cmp2        $4000,a0
         cmp2.b      $4000,a0
         cmp2.w      $4000,a0
         cmp2.l      $4000,a0
         cmp2        $4000.W,d0
         cmp2.b      $4000.W,d0
         cmp2.w      $4000.W,d0
         cmp2.l      $4000.W,d0
         cmp2        $4000.W,a0
         cmp2.b      $4000.W,a0
         cmp2.w      $4000.W,a0
         cmp2.l      $4000.W,a0
         cmp2        $4000.L,d0
         cmp2.b      $4000.L,d0
         cmp2.w      $4000.L,d0
         cmp2.l      $4000.L,d0
         cmp2        $4000.L,a0
         cmp2.b      $4000.L,a0
         cmp2.w      $4000.L,a0
         cmp2.l      $4000.L,a0
         cmp2        (PC),d0
         cmp2.b      (PC),d0
         cmp2.w      (PC),d0
         cmp2.l      (PC),d0
         cmp2        (PC),a0
         cmp2.b      (PC),a0
         cmp2.w      (PC),a0
         cmp2.l      (PC),a0
         cmp2        66(PC),d0
         cmp2.b      66(PC),d0
         cmp2.w      66(PC),d0
         cmp2.l      66(PC),d0
         cmp2        66(PC),a0
         cmp2.b      66(PC),a0
         cmp2.w      66(PC),a0
         cmp2.l      66(PC),a0
         cmp2        (-66,PC),d0
         cmp2.b      (-66,PC),d0
         cmp2.w      (-66,PC),d0
         cmp2.l      (-66,PC),d0
         cmp2        (-66,PC),a0
         cmp2.b      (-66,PC),a0
         cmp2.w      (-66,PC),a0
         cmp2.l      (-66,PC),a0
         cmp2        66(PC,d0),d0
         cmp2.b      66(PC,d0),d0
         cmp2.w      66(PC,d0),d0
         cmp2.l      66(PC,d0),d0
         cmp2        66(PC,d0),a0
         cmp2.b      66(PC,d0),a0
         cmp2.w      66(PC,d0),a0
         cmp2.l      66(PC,d0),a0
         cmp2        (66,PC,a0),d0
         cmp2.b      (66,PC,a0),d0
         cmp2.w      (66,PC,a0),d0
         cmp2.l      (66,PC,a0),d0
         cmp2        (66,PC,a0),a0
         cmp2.b      (66,PC,a0),a0
         cmp2.w      (66,PC,a0),a0
         cmp2.l      (66,PC,a0),a0


********************************************************************************

* M68kMnemonic{cmpa, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family, -****}
         cmpa        d0,a0
         cmpa.w      d0,a0
         cmpa.l      d0,a0
         cmpa        a0,a0
         cmpa.w      a0,a0
         cmpa.l      a0,a0
         cmpa        (a0),a0
         cmpa.w      (a0),a0
         cmpa.l      (a0),a0
         cmpa        (a0)+,a0
         cmpa.w      (a0)+,a0
         cmpa.l      (a0)+,a0
         cmpa        -(a0),a0
         cmpa.w      -(a0),a0
         cmpa.l      -(a0),a0
         cmpa        42(a0),a0
         cmpa.w      42(a0),a0
         cmpa.l      42(a0),a0
         cmpa        (-42,a0),a0
         cmpa.w      (-42,a0),a0
         cmpa.l      (-42,a0),a0
         cmpa        12(a0,d0),a0
         cmpa.w      12(a0,d0),a0
         cmpa.l      12(a0,d0),a0
         cmpa        (12,a0,a0),a0
         cmpa.w      (12,a0,a0),a0
         cmpa.l      (12,a0,a0),a0
         cmpa        $4000,a0
         cmpa.w      $4000,a0
         cmpa.l      $4000,a0
         cmpa        $4000.W,a0
         cmpa.w      $4000.W,a0
         cmpa.l      $4000.W,a0
         cmpa        $4000.L,a0
         cmpa.w      $4000.L,a0
         cmpa.l      $4000.L,a0
         cmpa        (PC),a0
         cmpa.w      (PC),a0
         cmpa.l      (PC),a0
         cmpa        66(PC),a0
         cmpa.w      66(PC),a0
         cmpa.l      66(PC),a0
         cmpa        (-66,PC),a0
         cmpa.w      (-66,PC),a0
         cmpa.l      (-66,PC),a0
         cmpa        66(PC,d0),a0
         cmpa.w      66(PC,d0),a0
         cmpa.l      66(PC,d0),a0
         cmpa        (66,PC,a0),a0
         cmpa.w      (66,PC,a0),a0
         cmpa.l      (66,PC,a0),a0
         cmpa        #42.L,a0
         cmpa.w      #42.L,a0
         cmpa.l      #42.L,a0


********************************************************************************

* M68kMnemonic{cmpi, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -****}
         cmpi        #42.L,d0
         cmpi.b      #42.L,d0
         cmpi.w      #42.L,d0
         cmpi.l      #42.L,d0
         cmpi        #42.L,(a0)
         cmpi.b      #42.L,(a0)
         cmpi.w      #42.L,(a0)
         cmpi.l      #42.L,(a0)
         cmpi        #42.L,(a0)+
         cmpi.b      #42.L,(a0)+
         cmpi.w      #42.L,(a0)+
         cmpi.l      #42.L,(a0)+
         cmpi        #42.L,-(a0)
         cmpi.b      #42.L,-(a0)
         cmpi.w      #42.L,-(a0)
         cmpi.l      #42.L,-(a0)
         cmpi        #42.L,42(a0)
         cmpi.b      #42.L,42(a0)
         cmpi.w      #42.L,42(a0)
         cmpi.l      #42.L,42(a0)
         cmpi        #42.L,(-42,a0)
         cmpi.b      #42.L,(-42,a0)
         cmpi.w      #42.L,(-42,a0)
         cmpi.l      #42.L,(-42,a0)
         cmpi        #42.L,12(a0,d0)
         cmpi.b      #42.L,12(a0,d0)
         cmpi.w      #42.L,12(a0,d0)
         cmpi.l      #42.L,12(a0,d0)
         cmpi        #42.L,(12,a0,a0)
         cmpi.b      #42.L,(12,a0,a0)
         cmpi.w      #42.L,(12,a0,a0)
         cmpi.l      #42.L,(12,a0,a0)
         cmpi        #42.L,$4000
         cmpi.b      #42.L,$4000
         cmpi.w      #42.L,$4000
         cmpi.l      #42.L,$4000
         cmpi        #42.L,$4000.W
         cmpi.b      #42.L,$4000.W
         cmpi.w      #42.L,$4000.W
         cmpi.l      #42.L,$4000.W
         cmpi        #42.L,$4000.L
         cmpi.b      #42.L,$4000.L
         cmpi.w      #42.L,$4000.L
         cmpi.l      #42.L,$4000.L

* M68kMnemonic{cmpi, IMMEDIATE, DATA_WITHOUT_IMMEDIATE, [BYTE, WORD, LONGWORD], MC68020+/CPU32, -****}
         cmpi        #42.L,(PC)
         cmpi.b      #42.L,(PC)
         cmpi.w      #42.L,(PC)
         cmpi.l      #42.L,(PC)
         cmpi        #42.L,66(PC)
         cmpi.b      #42.L,66(PC)
         cmpi.w      #42.L,66(PC)
         cmpi.l      #42.L,66(PC)
         cmpi        #42.L,(-66,PC)
         cmpi.b      #42.L,(-66,PC)
         cmpi.w      #42.L,(-66,PC)
         cmpi.l      #42.L,(-66,PC)
         cmpi        #42.L,66(PC,d0)
         cmpi.b      #42.L,66(PC,d0)
         cmpi.w      #42.L,66(PC,d0)
         cmpi.l      #42.L,66(PC,d0)
         cmpi        #42.L,(66,PC,a0)
         cmpi.b      #42.L,(66,PC,a0)
         cmpi.w      #42.L,(66,PC,a0)
         cmpi.l      #42.L,(66,PC,a0)


********************************************************************************

* M68kMnemonic{cmpm, ADDRESS_REGISTER_INDIRECT_POST_INCREMENT, ADDRESS_REGISTER_INDIRECT_POST_INCREMENT, [BYTE, WORD, LONGWORD], MC68000 Family, -****}
         cmpm        (a0)+,(a0)+
         cmpm.b      (a0)+,(a0)+
         cmpm.w      (a0)+,(a0)+
         cmpm.l      (a0)+,(a0)+


********************************************************************************

* M68kMnemonic{dbcc, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, ----?}
label36: dbcc        d0,label36
         dbcc.w      d0,label36


********************************************************************************

* M68kMnemonic{dbcs, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, ----?}
label37: dbcs        d0,label37
         dbcs.w      d0,label37


********************************************************************************

* M68kMnemonic{dbeq, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, --?--}
label38: dbeq        d0,label38
         dbeq.w      d0,label38


********************************************************************************

* M68kMnemonic{dbf, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -----}
label39: dbf         d0,label39
         dbf.w       d0,label39


********************************************************************************

* M68kMnemonic{dbge, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -?-?-}
label40: dbge        d0,label40
         dbge.w      d0,label40


********************************************************************************

* M68kMnemonic{dbgt, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -???-}
label41: dbgt        d0,label41
         dbgt.w      d0,label41


********************************************************************************

* M68kMnemonic{dbhi, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, --?-?}
label42: dbhi        d0,label42
         dbhi.w      d0,label42


********************************************************************************

* M68kMnemonic{dbhs, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, ----?}
label43: dbhs        d0,label43
         dbhs.w      d0,label43


********************************************************************************

* M68kMnemonic{dble, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -???-}
label44: dble        d0,label44
         dble.w      d0,label44


********************************************************************************

* M68kMnemonic{dblo, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, ----?}
label45: dblo        d0,label45
         dblo.w      d0,label45


********************************************************************************

* M68kMnemonic{dbls, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, --?-?}
label46: dbls        d0,label46
         dbls.w      d0,label46


********************************************************************************

* M68kMnemonic{dblt, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -?-?-}
label47: dblt        d0,label47
         dblt.w      d0,label47


********************************************************************************

* M68kMnemonic{dbmi, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -?---}
label48: dbmi        d0,label48
         dbmi.w      d0,label48


********************************************************************************

* M68kMnemonic{dbne, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, --?--}
label49: dbne        d0,label49
         dbne.w      d0,label49


********************************************************************************

* M68kMnemonic{dbpl, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -?---}
label50: dbpl        d0,label50
         dbpl.w      d0,label50


********************************************************************************

* M68kMnemonic{dbra, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -----}
label51: dbra        d0,label51
         dbra.w      d0,label51


********************************************************************************

* M68kMnemonic{dbt, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, -----}
label52: dbt         d0,label52
         dbt.w       d0,label52


********************************************************************************

* M68kMnemonic{dbvc, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, ---?-}
label53: dbvc        d0,label53
         dbvc.w      d0,label53


********************************************************************************

* M68kMnemonic{dbvs, DATA_REGISTER, DBCC_BRANCH_DESTINATION, [WORD], MC68000 Family, BRANCH, ---?-}
label54: dbvs        d0,label54
         dbvs.w      d0,label54


********************************************************************************

* M68kMnemonic{divs, DATA, DATA_REGISTER, [WORD], MC68000 Family, TRAP, -***0}
         divs        d0,d0
         divs.w      d0,d0
         divs        (a0),d0
         divs.w      (a0),d0
         divs        (a0)+,d0
         divs.w      (a0)+,d0
         divs        -(a0),d0
         divs.w      -(a0),d0
         divs        42(a0),d0
         divs.w      42(a0),d0
         divs        (-42,a0),d0
         divs.w      (-42,a0),d0
         divs        12(a0,d0),d0
         divs.w      12(a0,d0),d0
         divs        (12,a0,a0),d0
         divs.w      (12,a0,a0),d0
         divs        $4000,d0
         divs.w      $4000,d0
         divs        $4000.W,d0
         divs.w      $4000.W,d0
         divs        $4000.L,d0
         divs.w      $4000.L,d0
         divs        (PC),d0
         divs.w      (PC),d0
         divs        66(PC),d0
         divs.w      66(PC),d0
         divs        (-66,PC),d0
         divs.w      (-66,PC),d0
         divs        66(PC,d0),d0
         divs.w      66(PC,d0),d0
         divs        (66,PC,a0),d0
         divs.w      (66,PC,a0),d0
         divs        #42.L,d0
         divs.w      #42.L,d0

* M68kMnemonic{divs, DATA, DATA_REGISTER, [LONGWORD], MC68020+/CPU32, TRAP, -***0}
         divs.l      d0,d0
         divs.l      (a0),d0
         divs.l      (a0)+,d0
         divs.l      -(a0),d0
         divs.l      42(a0),d0
         divs.l      (-42,a0),d0
         divs.l      12(a0,d0),d0
         divs.l      (12,a0,a0),d0
         divs.l      $4000,d0
         divs.l      $4000.W,d0
         divs.l      $4000.L,d0
         divs.l      (PC),d0
         divs.l      66(PC),d0
         divs.l      (-66,PC),d0
         divs.l      66(PC,d0),d0
         divs.l      (66,PC,a0),d0
         divs.l      #42.L,d0

* M68kMnemonic{divs, DATA, DOUBLE_DATA_REGISTER, [LONGWORD], MC68020+/CPU32, TRAP, -***0}
         divs        d0,d0:d1
         divs.l      d0,d0:d1
         divs        (a0),d0:d1
         divs.l      (a0),d0:d1
         divs        (a0)+,d0:d1
         divs.l      (a0)+,d0:d1
         divs        -(a0),d0:d1
         divs.l      -(a0),d0:d1
         divs        42(a0),d0:d1
         divs.l      42(a0),d0:d1
         divs        (-42,a0),d0:d1
         divs.l      (-42,a0),d0:d1
         divs        12(a0,d0),d0:d1
         divs.l      12(a0,d0),d0:d1
         divs        (12,a0,a0),d0:d1
         divs.l      (12,a0,a0),d0:d1
         divs        $4000,d0:d1
         divs.l      $4000,d0:d1
         divs        $4000.W,d0:d1
         divs.l      $4000.W,d0:d1
         divs        $4000.L,d0:d1
         divs.l      $4000.L,d0:d1
         divs        (PC),d0:d1
         divs.l      (PC),d0:d1
         divs        66(PC),d0:d1
         divs.l      66(PC),d0:d1
         divs        (-66,PC),d0:d1
         divs.l      (-66,PC),d0:d1
         divs        66(PC,d0),d0:d1
         divs.l      66(PC,d0),d0:d1
         divs        (66,PC,a0),d0:d1
         divs.l      (66,PC,a0),d0:d1
         divs        #42.L,d0:d1
         divs.l      #42.L,d0:d1


********************************************************************************

* M68kMnemonic{divsl, DATA, DOUBLE_DATA_REGISTER, [LONGWORD], MC68020+/CPU32, TRAP, -***0}
         divsl       d0,d0:d1
         divsl.l     d0,d0:d1
         divsl       (a0),d0:d1
         divsl.l     (a0),d0:d1
         divsl       (a0)+,d0:d1
         divsl.l     (a0)+,d0:d1
         divsl       -(a0),d0:d1
         divsl.l     -(a0),d0:d1
         divsl       42(a0),d0:d1
         divsl.l     42(a0),d0:d1
         divsl       (-42,a0),d0:d1
         divsl.l     (-42,a0),d0:d1
         divsl       12(a0,d0),d0:d1
         divsl.l     12(a0,d0),d0:d1
         divsl       (12,a0,a0),d0:d1
         divsl.l     (12,a0,a0),d0:d1
         divsl       $4000,d0:d1
         divsl.l     $4000,d0:d1
         divsl       $4000.W,d0:d1
         divsl.l     $4000.W,d0:d1
         divsl       $4000.L,d0:d1
         divsl.l     $4000.L,d0:d1
         divsl       (PC),d0:d1
         divsl.l     (PC),d0:d1
         divsl       66(PC),d0:d1
         divsl.l     66(PC),d0:d1
         divsl       (-66,PC),d0:d1
         divsl.l     (-66,PC),d0:d1
         divsl       66(PC,d0),d0:d1
         divsl.l     66(PC,d0),d0:d1
         divsl       (66,PC,a0),d0:d1
         divsl.l     (66,PC,a0),d0:d1
         divsl       #42.L,d0:d1
         divsl.l     #42.L,d0:d1

* M68kMnemonic{divsl, DATA, DATA_REGISTER, [LONGWORD], MC68020+/CPU32, DEPRECATED, TRAP, -***0}
         divsl       d0,d0
         divsl.l     d0,d0
         divsl       (a0),d0
         divsl.l     (a0),d0
         divsl       (a0)+,d0
         divsl.l     (a0)+,d0
         divsl       -(a0),d0
         divsl.l     -(a0),d0
         divsl       42(a0),d0
         divsl.l     42(a0),d0
         divsl       (-42,a0),d0
         divsl.l     (-42,a0),d0
         divsl       12(a0,d0),d0
         divsl.l     12(a0,d0),d0
         divsl       (12,a0,a0),d0
         divsl.l     (12,a0,a0),d0
         divsl       $4000,d0
         divsl.l     $4000,d0
         divsl       $4000.W,d0
         divsl.l     $4000.W,d0
         divsl       $4000.L,d0
         divsl.l     $4000.L,d0
         divsl       (PC),d0
         divsl.l     (PC),d0
         divsl       66(PC),d0
         divsl.l     66(PC),d0
         divsl       (-66,PC),d0
         divsl.l     (-66,PC),d0
         divsl       66(PC,d0),d0
         divsl.l     66(PC,d0),d0
         divsl       (66,PC,a0),d0
         divsl.l     (66,PC,a0),d0
         divsl       #42.L,d0
         divsl.l     #42.L,d0


********************************************************************************

* M68kMnemonic{divu, DATA, DATA_REGISTER, [WORD], MC68000 Family, TRAP, -***0}
         divu        d0,d0
         divu.w      d0,d0
         divu        (a0),d0
         divu.w      (a0),d0
         divu        (a0)+,d0
         divu.w      (a0)+,d0
         divu        -(a0),d0
         divu.w      -(a0),d0
         divu        42(a0),d0
         divu.w      42(a0),d0
         divu        (-42,a0),d0
         divu.w      (-42,a0),d0
         divu        12(a0,d0),d0
         divu.w      12(a0,d0),d0
         divu        (12,a0,a0),d0
         divu.w      (12,a0,a0),d0
         divu        $4000,d0
         divu.w      $4000,d0
         divu        $4000.W,d0
         divu.w      $4000.W,d0
         divu        $4000.L,d0
         divu.w      $4000.L,d0
         divu        (PC),d0
         divu.w      (PC),d0
         divu        66(PC),d0
         divu.w      66(PC),d0
         divu        (-66,PC),d0
         divu.w      (-66,PC),d0
         divu        66(PC,d0),d0
         divu.w      66(PC,d0),d0
         divu        (66,PC,a0),d0
         divu.w      (66,PC,a0),d0
         divu        #42.L,d0
         divu.w      #42.L,d0

* M68kMnemonic{divu, DATA, DATA_REGISTER, [LONGWORD], MC68020+/CPU32, TRAP, -***0}
         divu.l      d0,d0
         divu.l      (a0),d0
         divu.l      (a0)+,d0
         divu.l      -(a0),d0
         divu.l      42(a0),d0
         divu.l      (-42,a0),d0
         divu.l      12(a0,d0),d0
         divu.l      (12,a0,a0),d0
         divu.l      $4000,d0
         divu.l      $4000.W,d0
         divu.l      $4000.L,d0
         divu.l      (PC),d0
         divu.l      66(PC),d0
         divu.l      (-66,PC),d0
         divu.l      66(PC,d0),d0
         divu.l      (66,PC,a0),d0
         divu.l      #42.L,d0

* M68kMnemonic{divu, DATA, DOUBLE_DATA_REGISTER, [LONGWORD], MC68020+/CPU32, TRAP, -***0}
         divu        d0,d0:d1
         divu.l      d0,d0:d1
         divu        (a0),d0:d1
         divu.l      (a0),d0:d1
         divu        (a0)+,d0:d1
         divu.l      (a0)+,d0:d1
         divu        -(a0),d0:d1
         divu.l      -(a0),d0:d1
         divu        42(a0),d0:d1
         divu.l      42(a0),d0:d1
         divu        (-42,a0),d0:d1
         divu.l      (-42,a0),d0:d1
         divu        12(a0,d0),d0:d1
         divu.l      12(a0,d0),d0:d1
         divu        (12,a0,a0),d0:d1
         divu.l      (12,a0,a0),d0:d1
         divu        $4000,d0:d1
         divu.l      $4000,d0:d1
         divu        $4000.W,d0:d1
         divu.l      $4000.W,d0:d1
         divu        $4000.L,d0:d1
         divu.l      $4000.L,d0:d1
         divu        (PC),d0:d1
         divu.l      (PC),d0:d1
         divu        66(PC),d0:d1
         divu.l      66(PC),d0:d1
         divu        (-66,PC),d0:d1
         divu.l      (-66,PC),d0:d1
         divu        66(PC,d0),d0:d1
         divu.l      66(PC,d0),d0:d1
         divu        (66,PC,a0),d0:d1
         divu.l      (66,PC,a0),d0:d1
         divu        #42.L,d0:d1
         divu.l      #42.L,d0:d1


********************************************************************************

* M68kMnemonic{divul, DATA, DOUBLE_DATA_REGISTER, [LONGWORD], MC68020+/CPU32, TRAP, -***0}
         divul       d0,d0:d1
         divul.l     d0,d0:d1
         divul       (a0),d0:d1
         divul.l     (a0),d0:d1
         divul       (a0)+,d0:d1
         divul.l     (a0)+,d0:d1
         divul       -(a0),d0:d1
         divul.l     -(a0),d0:d1
         divul       42(a0),d0:d1
         divul.l     42(a0),d0:d1
         divul       (-42,a0),d0:d1
         divul.l     (-42,a0),d0:d1
         divul       12(a0,d0),d0:d1
         divul.l     12(a0,d0),d0:d1
         divul       (12,a0,a0),d0:d1
         divul.l     (12,a0,a0),d0:d1
         divul       $4000,d0:d1
         divul.l     $4000,d0:d1
         divul       $4000.W,d0:d1
         divul.l     $4000.W,d0:d1
         divul       $4000.L,d0:d1
         divul.l     $4000.L,d0:d1
         divul       (PC),d0:d1
         divul.l     (PC),d0:d1
         divul       66(PC),d0:d1
         divul.l     66(PC),d0:d1
         divul       (-66,PC),d0:d1
         divul.l     (-66,PC),d0:d1
         divul       66(PC,d0),d0:d1
         divul.l     66(PC,d0),d0:d1
         divul       (66,PC,a0),d0:d1
         divul.l     (66,PC,a0),d0:d1
         divul       #42.L,d0:d1
         divul.l     #42.L,d0:d1

* M68kMnemonic{divul, DATA, DATA_REGISTER, [LONGWORD], MC68020+/CPU32, DEPRECATED, TRAP, -***0}
         divul       d0,d0
         divul.l     d0,d0
         divul       (a0),d0
         divul.l     (a0),d0
         divul       (a0)+,d0
         divul.l     (a0)+,d0
         divul       -(a0),d0
         divul.l     -(a0),d0
         divul       42(a0),d0
         divul.l     42(a0),d0
         divul       (-42,a0),d0
         divul.l     (-42,a0),d0
         divul       12(a0,d0),d0
         divul.l     12(a0,d0),d0
         divul       (12,a0,a0),d0
         divul.l     (12,a0,a0),d0
         divul       $4000,d0
         divul.l     $4000,d0
         divul       $4000.W,d0
         divul.l     $4000.W,d0
         divul       $4000.L,d0
         divul.l     $4000.L,d0
         divul       (PC),d0
         divul.l     (PC),d0
         divul       66(PC),d0
         divul.l     66(PC),d0
         divul       (-66,PC),d0
         divul.l     (-66,PC),d0
         divul       66(PC,d0),d0
         divul.l     66(PC,d0),d0
         divul       (66,PC,a0),d0
         divul.l     (66,PC,a0),d0
         divul       #42.L,d0
         divul.l     #42.L,d0


********************************************************************************

* M68kMnemonic{eor, IMMEDIATE, CCR_REGISTER, [BYTE], MC68000 Family, *****, ?????}
         eor         #42.L,CCR
         eor.b       #42.L,CCR

* M68kMnemonic{eor, IMMEDIATE, SR_REGISTER, [WORD], MC68000 Family, PRIVILEGED, TRAP, *****, ?????}
         eor         #42.L,SR
         eor.w       #42.L,SR

* M68kMnemonic{eor, DATA_REGISTER, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         eor         d0,d0
         eor.b       d0,d0
         eor.w       d0,d0
         eor.l       d0,d0
         eor         d0,(a0)
         eor.b       d0,(a0)
         eor.w       d0,(a0)
         eor.l       d0,(a0)
         eor         d0,(a0)+
         eor.b       d0,(a0)+
         eor.w       d0,(a0)+
         eor.l       d0,(a0)+
         eor         d0,-(a0)
         eor.b       d0,-(a0)
         eor.w       d0,-(a0)
         eor.l       d0,-(a0)
         eor         d0,42(a0)
         eor.b       d0,42(a0)
         eor.w       d0,42(a0)
         eor.l       d0,42(a0)
         eor         d0,(-42,a0)
         eor.b       d0,(-42,a0)
         eor.w       d0,(-42,a0)
         eor.l       d0,(-42,a0)
         eor         d0,12(a0,d0)
         eor.b       d0,12(a0,d0)
         eor.w       d0,12(a0,d0)
         eor.l       d0,12(a0,d0)
         eor         d0,(12,a0,a0)
         eor.b       d0,(12,a0,a0)
         eor.w       d0,(12,a0,a0)
         eor.l       d0,(12,a0,a0)
         eor         d0,$4000
         eor.b       d0,$4000
         eor.w       d0,$4000
         eor.l       d0,$4000
         eor         d0,$4000.W
         eor.b       d0,$4000.W
         eor.w       d0,$4000.W
         eor.l       d0,$4000.W
         eor         d0,$4000.L
         eor.b       d0,$4000.L
         eor.w       d0,$4000.L
         eor.l       d0,$4000.L

* M68kMnemonic{eor, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         eor         #42.L,d0
         eor.b       #42.L,d0
         eor.w       #42.L,d0
         eor.l       #42.L,d0
         eor         #42.L,(a0)
         eor.b       #42.L,(a0)
         eor.w       #42.L,(a0)
         eor.l       #42.L,(a0)
         eor         #42.L,(a0)+
         eor.b       #42.L,(a0)+
         eor.w       #42.L,(a0)+
         eor.l       #42.L,(a0)+
         eor         #42.L,-(a0)
         eor.b       #42.L,-(a0)
         eor.w       #42.L,-(a0)
         eor.l       #42.L,-(a0)
         eor         #42.L,42(a0)
         eor.b       #42.L,42(a0)
         eor.w       #42.L,42(a0)
         eor.l       #42.L,42(a0)
         eor         #42.L,(-42,a0)
         eor.b       #42.L,(-42,a0)
         eor.w       #42.L,(-42,a0)
         eor.l       #42.L,(-42,a0)
         eor         #42.L,12(a0,d0)
         eor.b       #42.L,12(a0,d0)
         eor.w       #42.L,12(a0,d0)
         eor.l       #42.L,12(a0,d0)
         eor         #42.L,(12,a0,a0)
         eor.b       #42.L,(12,a0,a0)
         eor.w       #42.L,(12,a0,a0)
         eor.l       #42.L,(12,a0,a0)
         eor         #42.L,$4000
         eor.b       #42.L,$4000
         eor.w       #42.L,$4000
         eor.l       #42.L,$4000
         eor         #42.L,$4000.W
         eor.b       #42.L,$4000.W
         eor.w       #42.L,$4000.W
         eor.l       #42.L,$4000.W
         eor         #42.L,$4000.L
         eor.b       #42.L,$4000.L
         eor.w       #42.L,$4000.L
         eor.l       #42.L,$4000.L


********************************************************************************

* M68kMnemonic{eori, IMMEDIATE, CCR_REGISTER, [BYTE], MC68000 Family, *****, ?????}
         eori        #42.L,CCR
         eori.b      #42.L,CCR

* M68kMnemonic{eori, IMMEDIATE, SR_REGISTER, [WORD], MC68000 Family, PRIVILEGED, TRAP, *****, ?????}
         eori        #42.L,SR
         eori.w      #42.L,SR

* M68kMnemonic{eori, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         eori        #42.L,d0
         eori.b      #42.L,d0
         eori.w      #42.L,d0
         eori.l      #42.L,d0
         eori        #42.L,(a0)
         eori.b      #42.L,(a0)
         eori.w      #42.L,(a0)
         eori.l      #42.L,(a0)
         eori        #42.L,(a0)+
         eori.b      #42.L,(a0)+
         eori.w      #42.L,(a0)+
         eori.l      #42.L,(a0)+
         eori        #42.L,-(a0)
         eori.b      #42.L,-(a0)
         eori.w      #42.L,-(a0)
         eori.l      #42.L,-(a0)
         eori        #42.L,42(a0)
         eori.b      #42.L,42(a0)
         eori.w      #42.L,42(a0)
         eori.l      #42.L,42(a0)
         eori        #42.L,(-42,a0)
         eori.b      #42.L,(-42,a0)
         eori.w      #42.L,(-42,a0)
         eori.l      #42.L,(-42,a0)
         eori        #42.L,12(a0,d0)
         eori.b      #42.L,12(a0,d0)
         eori.w      #42.L,12(a0,d0)
         eori.l      #42.L,12(a0,d0)
         eori        #42.L,(12,a0,a0)
         eori.b      #42.L,(12,a0,a0)
         eori.w      #42.L,(12,a0,a0)
         eori.l      #42.L,(12,a0,a0)
         eori        #42.L,$4000
         eori.b      #42.L,$4000
         eori.w      #42.L,$4000
         eori.l      #42.L,$4000
         eori        #42.L,$4000.W
         eori.b      #42.L,$4000.W
         eori.w      #42.L,$4000.W
         eori.l      #42.L,$4000.W
         eori        #42.L,$4000.L
         eori.b      #42.L,$4000.L
         eori.w      #42.L,$4000.L
         eori.l      #42.L,$4000.L


********************************************************************************

* M68kMnemonic{exg, DATA_REGISTER, DATA_REGISTER, [LONGWORD], MC68000 Family}
         exg         d0,d0
         exg.l       d0,d0

* M68kMnemonic{exg, ADDRESS_REGISTER, ADDRESS_REGISTER, [LONGWORD], MC68000 Family}
         exg         a0,a0
         exg.l       a0,a0

* M68kMnemonic{exg, DATA_REGISTER, ADDRESS_REGISTER, [LONGWORD], MC68000 Family}
         exg         d0,a0
         exg.l       d0,a0

* M68kMnemonic{exg, ADDRESS_REGISTER, DATA_REGISTER, [LONGWORD], MC68000 Family}
         exg         a0,d0
         exg.l       a0,d0


********************************************************************************

* M68kMnemonic{ext, DATA_REGISTER, NONE, [WORD, LONGWORD], MC68000 Family, -**00}
         ext         d0
         ext.w       d0
         ext.l       d0


********************************************************************************

* M68kMnemonic{extb, DATA_REGISTER, NONE, [LONGWORD], MC68020+/CPU32, -**00}
         extb        d0
         extb.l      d0


********************************************************************************

* M68kMnemonic{illegal, NONE, NONE, [UNSIZED], MC68000 Family, TRAP}
         illegal


********************************************************************************

* M68kMnemonic{jmp, CONTROL, NONE, [UNSIZED], MC68000 Family, JUMP}
         jmp       (a0)
         jmp       42(a0)
         jmp       (-42,a0)
         jmp       12(a0,d0)
         jmp       (12,a0,a0)
         jmp       $4000
         jmp       $4000.W
         jmp       $4000.L
         jmp       (PC)
         jmp       66(PC)
         jmp       (-66,PC)
         jmp       66(PC,d0)
         jmp       (66,PC,a0)


********************************************************************************

* M68kMnemonic{jsr, CONTROL, NONE, [UNSIZED], MC68000 Family, JUMP}
         jsr       (a0)
         jsr       42(a0)
         jsr       (-42,a0)
         jsr       12(a0,d0)
         jsr       (12,a0,a0)
         jsr       $4000
         jsr       $4000.W
         jsr       $4000.L
         jsr       (PC)
         jsr       66(PC)
         jsr       (-66,PC)
         jsr       66(PC,d0)
         jsr       (66,PC,a0)


********************************************************************************

* M68kMnemonic{lea, CONTROL, ADDRESS_REGISTER, [LONGWORD], MC68000 Family}
         lea         (a0),a0
         lea.l       (a0),a0
         lea         42(a0),a0
         lea.l       42(a0),a0
         lea         (-42,a0),a0
         lea.l       (-42,a0),a0
         lea         12(a0,d0),a0
         lea.l       12(a0,d0),a0
         lea         (12,a0,a0),a0
         lea.l       (12,a0,a0),a0
         lea         $4000,a0
         lea.l       $4000,a0
         lea         $4000.W,a0
         lea.l       $4000.W,a0
         lea         $4000.L,a0
         lea.l       $4000.L,a0
         lea         (PC),a0
         lea.l       (PC),a0
         lea         66(PC),a0
         lea.l       66(PC),a0
         lea         (-66,PC),a0
         lea.l       (-66,PC),a0
         lea         66(PC,d0),a0
         lea.l       66(PC,d0),a0
         lea         (66,PC,a0),a0
         lea.l       (66,PC,a0),a0


********************************************************************************

* M68kMnemonic{link, ADDRESS_REGISTER, IMMEDIATE, [WORD], MC68000 Family}
         link        a0,#42.L
         link.w      a0,#42.L

* M68kMnemonic{link, ADDRESS_REGISTER, IMMEDIATE, [LONGWORD], MC68020+/CPU32}
         link.l      a0,#42.L


********************************************************************************

* M68kMnemonic{lpstop, IMMEDIATE, NONE, [WORD], [CPU32], PRIVILEGED, TRAP, IIIII}
         lpstop      #42.L
         lpstop.w    #42.L


********************************************************************************

* M68kMnemonic{lsl, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         lsl         d0
         lsl.b       d0
         lsl.w       d0
         lsl.l       d0

* M68kMnemonic{lsl, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         lsl         d0,d0
         lsl.b       d0,d0
         lsl.w       d0,d0
         lsl.l       d0,d0

* M68kMnemonic{lsl, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         lsl         #1,d0
         lsl.b       #1,d0
         lsl.w       #1,d0
         lsl.l       #1,d0

* M68kMnemonic{lsl, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, ***0*}
         lsl         (a0)
         lsl.w       (a0)
         lsl         (a0)+
         lsl.w       (a0)+
         lsl         -(a0)
         lsl.w       -(a0)
         lsl         42(a0)
         lsl.w       42(a0)
         lsl         (-42,a0)
         lsl.w       (-42,a0)
         lsl         12(a0,d0)
         lsl.w       12(a0,d0)
         lsl         (12,a0,a0)
         lsl.w       (12,a0,a0)
         lsl         $4000
         lsl.w       $4000
         lsl         $4000.W
         lsl.w       $4000.W
         lsl         $4000.L
         lsl.w       $4000.L


********************************************************************************

* M68kMnemonic{lsr, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         lsr         d0
         lsr.b       d0
         lsr.w       d0
         lsr.l       d0

* M68kMnemonic{lsr, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         lsr         d0,d0
         lsr.b       d0,d0
         lsr.w       d0,d0
         lsr.l       d0,d0

* M68kMnemonic{lsr, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*}
         lsr         #1,d0
         lsr.b       #1,d0
         lsr.w       #1,d0
         lsr.l       #1,d0

* M68kMnemonic{lsr, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, ***0*}
         lsr         (a0)
         lsr.w       (a0)
         lsr         (a0)+
         lsr.w       (a0)+
         lsr         -(a0)
         lsr.w       -(a0)
         lsr         42(a0)
         lsr.w       42(a0)
         lsr         (-42,a0)
         lsr.w       (-42,a0)
         lsr         12(a0,d0)
         lsr.w       12(a0,d0)
         lsr         (12,a0,a0)
         lsr.w       (12,a0,a0)
         lsr         $4000
         lsr.w       $4000
         lsr         $4000.W
         lsr.w       $4000.W
         lsr         $4000.L
         lsr.w       $4000.L


********************************************************************************

* M68kMnemonic{move, USP_REGISTER, ADDRESS_REGISTER, [LONGWORD], MC68000 Family, PRIVILEGED, TRAP}
         move        USP,a0
         move.l      USP,a0

* M68kMnemonic{move, ADDRESS_REGISTER, USP_REGISTER, [LONGWORD], MC68000 Family, PRIVILEGED, TRAP}
         move        a0,USP
         move.l      a0,USP

* M68kMnemonic{move, CCR_REGISTER, ALTERABLE_DATA, [WORD], MC68010+, ?????}
         move        CCR,d0
         move.w      CCR,d0
         move        CCR,(a0)
         move.w      CCR,(a0)
         move        CCR,(a0)+
         move.w      CCR,(a0)+
         move        CCR,-(a0)
         move.w      CCR,-(a0)
         move        CCR,42(a0)
         move.w      CCR,42(a0)
         move        CCR,(-42,a0)
         move.w      CCR,(-42,a0)
         move        CCR,12(a0,d0)
         move.w      CCR,12(a0,d0)
         move        CCR,(12,a0,a0)
         move.w      CCR,(12,a0,a0)
         move        CCR,$4000
         move.w      CCR,$4000
         move        CCR,$4000.W
         move.w      CCR,$4000.W
         move        CCR,$4000.L
         move.w      CCR,$4000.L

* M68kMnemonic{move, SR_REGISTER, ALTERABLE_DATA, [WORD], MC68000 Family, PRIVILEGED_68010_ABOVE, TRAP, ?????}
         move        SR,d0
         move.w      SR,d0
         move        SR,(a0)
         move.w      SR,(a0)
         move        SR,(a0)+
         move.w      SR,(a0)+
         move        SR,-(a0)
         move.w      SR,-(a0)
         move        SR,42(a0)
         move.w      SR,42(a0)
         move        SR,(-42,a0)
         move.w      SR,(-42,a0)
         move        SR,12(a0,d0)
         move.w      SR,12(a0,d0)
         move        SR,(12,a0,a0)
         move.w      SR,(12,a0,a0)
         move        SR,$4000
         move.w      SR,$4000
         move        SR,$4000.W
         move.w      SR,$4000.W
         move        SR,$4000.L
         move.w      SR,$4000.L

* M68kMnemonic{move, ADDRESS_REGISTER, ALTERABLE, [WORD, LONGWORD], MC68000 Family, -**00}
         move        a0,d0
         move.w      a0,d0
         move.l      a0,d0
         move        a0,a0
         move.w      a0,a0
         move.l      a0,a0
         move        a0,(a0)
         move.w      a0,(a0)
         move.l      a0,(a0)
         move        a0,(a0)+
         move.w      a0,(a0)+
         move.l      a0,(a0)+
         move        a0,-(a0)
         move.w      a0,-(a0)
         move.l      a0,-(a0)
         move        a0,42(a0)
         move.w      a0,42(a0)
         move.l      a0,42(a0)
         move        a0,(-42,a0)
         move.w      a0,(-42,a0)
         move.l      a0,(-42,a0)
         move        a0,12(a0,d0)
         move.w      a0,12(a0,d0)
         move.l      a0,12(a0,d0)
         move        a0,(12,a0,a0)
         move.w      a0,(12,a0,a0)
         move.l      a0,(12,a0,a0)
         move        a0,$4000
         move.w      a0,$4000
         move.l      a0,$4000
         move        a0,$4000.W
         move.w      a0,$4000.W
         move.l      a0,$4000.W
         move        a0,$4000.L
         move.w      a0,$4000.L
         move.l      a0,$4000.L

* M68kMnemonic{move, DATA, CCR_REGISTER, [WORD], MC68000 Family, *****}
         move        d0,CCR
         move.w      d0,CCR
         move        (a0),CCR
         move.w      (a0),CCR
         move        (a0)+,CCR
         move.w      (a0)+,CCR
         move        -(a0),CCR
         move.w      -(a0),CCR
         move        42(a0),CCR
         move.w      42(a0),CCR
         move        (-42,a0),CCR
         move.w      (-42,a0),CCR
         move        12(a0,d0),CCR
         move.w      12(a0,d0),CCR
         move        (12,a0,a0),CCR
         move.w      (12,a0,a0),CCR
         move        $4000,CCR
         move.w      $4000,CCR
         move        $4000.W,CCR
         move.w      $4000.W,CCR
         move        $4000.L,CCR
         move.w      $4000.L,CCR
         move        (PC),CCR
         move.w      (PC),CCR
         move        66(PC),CCR
         move.w      66(PC),CCR
         move        (-66,PC),CCR
         move.w      (-66,PC),CCR
         move        66(PC,d0),CCR
         move.w      66(PC,d0),CCR
         move        (66,PC,a0),CCR
         move.w      (66,PC,a0),CCR
         move        #42.L,CCR
         move.w      #42.L,CCR

* M68kMnemonic{move, DATA, SR_REGISTER, [WORD], MC68000 Family, PRIVILEGED, TRAP, *****}
         move        d0,SR
         move.w      d0,SR
         move        (a0),SR
         move.w      (a0),SR
         move        (a0)+,SR
         move.w      (a0)+,SR
         move        -(a0),SR
         move.w      -(a0),SR
         move        42(a0),SR
         move.w      42(a0),SR
         move        (-42,a0),SR
         move.w      (-42,a0),SR
         move        12(a0,d0),SR
         move.w      12(a0,d0),SR
         move        (12,a0,a0),SR
         move.w      (12,a0,a0),SR
         move        $4000,SR
         move.w      $4000,SR
         move        $4000.W,SR
         move.w      $4000.W,SR
         move        $4000.L,SR
         move.w      $4000.L,SR
         move        (PC),SR
         move.w      (PC),SR
         move        66(PC),SR
         move.w      66(PC),SR
         move        (-66,PC),SR
         move.w      (-66,PC),SR
         move        66(PC,d0),SR
         move.w      66(PC,d0),SR
         move        (66,PC,a0),SR
         move.w      (66,PC,a0),SR
         move        #42.L,SR
         move.w      #42.L,SR

* M68kMnemonic{move, DATA, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         move        d0,d0
         move.b      d0,d0
         move.w      d0,d0
         move.l      d0,d0
         move        d0,(a0)
         move.b      d0,(a0)
         move.w      d0,(a0)
         move.l      d0,(a0)
         move        d0,(a0)+
         move.b      d0,(a0)+
         move.w      d0,(a0)+
         move.l      d0,(a0)+
         move        d0,-(a0)
         move.b      d0,-(a0)
         move.w      d0,-(a0)
         move.l      d0,-(a0)
         move        d0,42(a0)
         move.b      d0,42(a0)
         move.w      d0,42(a0)
         move.l      d0,42(a0)
         move        d0,(-42,a0)
         move.b      d0,(-42,a0)
         move.w      d0,(-42,a0)
         move.l      d0,(-42,a0)
         move        d0,12(a0,d0)
         move.b      d0,12(a0,d0)
         move.w      d0,12(a0,d0)
         move.l      d0,12(a0,d0)
         move        d0,(12,a0,a0)
         move.b      d0,(12,a0,a0)
         move.w      d0,(12,a0,a0)
         move.l      d0,(12,a0,a0)
         move        d0,$4000
         move.b      d0,$4000
         move.w      d0,$4000
         move.l      d0,$4000
         move        d0,$4000.W
         move.b      d0,$4000.W
         move.w      d0,$4000.W
         move.l      d0,$4000.W
         move        d0,$4000.L
         move.b      d0,$4000.L
         move.w      d0,$4000.L
         move.l      d0,$4000.L
         move        (a0),d0
         move.b      (a0),d0
         move.w      (a0),d0
         move.l      (a0),d0
         move        (a0),(a0)
         move.b      (a0),(a0)
         move.w      (a0),(a0)
         move.l      (a0),(a0)
         move        (a0),(a0)+
         move.b      (a0),(a0)+
         move.w      (a0),(a0)+
         move.l      (a0),(a0)+
         move        (a0),-(a0)
         move.b      (a0),-(a0)
         move.w      (a0),-(a0)
         move.l      (a0),-(a0)
         move        (a0),42(a0)
         move.b      (a0),42(a0)
         move.w      (a0),42(a0)
         move.l      (a0),42(a0)
         move        (a0),(-42,a0)
         move.b      (a0),(-42,a0)
         move.w      (a0),(-42,a0)
         move.l      (a0),(-42,a0)
         move        (a0),12(a0,d0)
         move.b      (a0),12(a0,d0)
         move.w      (a0),12(a0,d0)
         move.l      (a0),12(a0,d0)
         move        (a0),(12,a0,a0)
         move.b      (a0),(12,a0,a0)
         move.w      (a0),(12,a0,a0)
         move.l      (a0),(12,a0,a0)
         move        (a0),$4000
         move.b      (a0),$4000
         move.w      (a0),$4000
         move.l      (a0),$4000
         move        (a0),$4000.W
         move.b      (a0),$4000.W
         move.w      (a0),$4000.W
         move.l      (a0),$4000.W
         move        (a0),$4000.L
         move.b      (a0),$4000.L
         move.w      (a0),$4000.L
         move.l      (a0),$4000.L
         move        (a0)+,d0
         move.b      (a0)+,d0
         move.w      (a0)+,d0
         move.l      (a0)+,d0
         move        (a0)+,(a0)
         move.b      (a0)+,(a0)
         move.w      (a0)+,(a0)
         move.l      (a0)+,(a0)
         move        (a0)+,(a0)+
         move.b      (a0)+,(a0)+
         move.w      (a0)+,(a0)+
         move.l      (a0)+,(a0)+
         move        (a0)+,-(a0)
         move.b      (a0)+,-(a0)
         move.w      (a0)+,-(a0)
         move.l      (a0)+,-(a0)
         move        (a0)+,42(a0)
         move.b      (a0)+,42(a0)
         move.w      (a0)+,42(a0)
         move.l      (a0)+,42(a0)
         move        (a0)+,(-42,a0)
         move.b      (a0)+,(-42,a0)
         move.w      (a0)+,(-42,a0)
         move.l      (a0)+,(-42,a0)
         move        (a0)+,12(a0,d0)
         move.b      (a0)+,12(a0,d0)
         move.w      (a0)+,12(a0,d0)
         move.l      (a0)+,12(a0,d0)
         move        (a0)+,(12,a0,a0)
         move.b      (a0)+,(12,a0,a0)
         move.w      (a0)+,(12,a0,a0)
         move.l      (a0)+,(12,a0,a0)
         move        (a0)+,$4000
         move.b      (a0)+,$4000
         move.w      (a0)+,$4000
         move.l      (a0)+,$4000
         move        (a0)+,$4000.W
         move.b      (a0)+,$4000.W
         move.w      (a0)+,$4000.W
         move.l      (a0)+,$4000.W
         move        (a0)+,$4000.L
         move.b      (a0)+,$4000.L
         move.w      (a0)+,$4000.L
         move.l      (a0)+,$4000.L
         move        -(a0),d0
         move.b      -(a0),d0
         move.w      -(a0),d0
         move.l      -(a0),d0
         move        -(a0),(a0)
         move.b      -(a0),(a0)
         move.w      -(a0),(a0)
         move.l      -(a0),(a0)
         move        -(a0),(a0)+
         move.b      -(a0),(a0)+
         move.w      -(a0),(a0)+
         move.l      -(a0),(a0)+
         move        -(a0),-(a0)
         move.b      -(a0),-(a0)
         move.w      -(a0),-(a0)
         move.l      -(a0),-(a0)
         move        -(a0),42(a0)
         move.b      -(a0),42(a0)
         move.w      -(a0),42(a0)
         move.l      -(a0),42(a0)
         move        -(a0),(-42,a0)
         move.b      -(a0),(-42,a0)
         move.w      -(a0),(-42,a0)
         move.l      -(a0),(-42,a0)
         move        -(a0),12(a0,d0)
         move.b      -(a0),12(a0,d0)
         move.w      -(a0),12(a0,d0)
         move.l      -(a0),12(a0,d0)
         move        -(a0),(12,a0,a0)
         move.b      -(a0),(12,a0,a0)
         move.w      -(a0),(12,a0,a0)
         move.l      -(a0),(12,a0,a0)
         move        -(a0),$4000
         move.b      -(a0),$4000
         move.w      -(a0),$4000
         move.l      -(a0),$4000
         move        -(a0),$4000.W
         move.b      -(a0),$4000.W
         move.w      -(a0),$4000.W
         move.l      -(a0),$4000.W
         move        -(a0),$4000.L
         move.b      -(a0),$4000.L
         move.w      -(a0),$4000.L
         move.l      -(a0),$4000.L
         move        42(a0),d0
         move.b      42(a0),d0
         move.w      42(a0),d0
         move.l      42(a0),d0
         move        42(a0),(a0)
         move.b      42(a0),(a0)
         move.w      42(a0),(a0)
         move.l      42(a0),(a0)
         move        42(a0),(a0)+
         move.b      42(a0),(a0)+
         move.w      42(a0),(a0)+
         move.l      42(a0),(a0)+
         move        42(a0),-(a0)
         move.b      42(a0),-(a0)
         move.w      42(a0),-(a0)
         move.l      42(a0),-(a0)
         move        42(a0),42(a0)
         move.b      42(a0),42(a0)
         move.w      42(a0),42(a0)
         move.l      42(a0),42(a0)
         move        42(a0),(-42,a0)
         move.b      42(a0),(-42,a0)
         move.w      42(a0),(-42,a0)
         move.l      42(a0),(-42,a0)
         move        42(a0),12(a0,d0)
         move.b      42(a0),12(a0,d0)
         move.w      42(a0),12(a0,d0)
         move.l      42(a0),12(a0,d0)
         move        42(a0),(12,a0,a0)
         move.b      42(a0),(12,a0,a0)
         move.w      42(a0),(12,a0,a0)
         move.l      42(a0),(12,a0,a0)
         move        42(a0),$4000
         move.b      42(a0),$4000
         move.w      42(a0),$4000
         move.l      42(a0),$4000
         move        42(a0),$4000.W
         move.b      42(a0),$4000.W
         move.w      42(a0),$4000.W
         move.l      42(a0),$4000.W
         move        42(a0),$4000.L
         move.b      42(a0),$4000.L
         move.w      42(a0),$4000.L
         move.l      42(a0),$4000.L
         move        (-42,a0),d0
         move.b      (-42,a0),d0
         move.w      (-42,a0),d0
         move.l      (-42,a0),d0
         move        (-42,a0),(a0)
         move.b      (-42,a0),(a0)
         move.w      (-42,a0),(a0)
         move.l      (-42,a0),(a0)
         move        (-42,a0),(a0)+
         move.b      (-42,a0),(a0)+
         move.w      (-42,a0),(a0)+
         move.l      (-42,a0),(a0)+
         move        (-42,a0),-(a0)
         move.b      (-42,a0),-(a0)
         move.w      (-42,a0),-(a0)
         move.l      (-42,a0),-(a0)
         move        (-42,a0),42(a0)
         move.b      (-42,a0),42(a0)
         move.w      (-42,a0),42(a0)
         move.l      (-42,a0),42(a0)
         move        (-42,a0),(-42,a0)
         move.b      (-42,a0),(-42,a0)
         move.w      (-42,a0),(-42,a0)
         move.l      (-42,a0),(-42,a0)
         move        (-42,a0),12(a0,d0)
         move.b      (-42,a0),12(a0,d0)
         move.w      (-42,a0),12(a0,d0)
         move.l      (-42,a0),12(a0,d0)
         move        (-42,a0),(12,a0,a0)
         move.b      (-42,a0),(12,a0,a0)
         move.w      (-42,a0),(12,a0,a0)
         move.l      (-42,a0),(12,a0,a0)
         move        (-42,a0),$4000
         move.b      (-42,a0),$4000
         move.w      (-42,a0),$4000
         move.l      (-42,a0),$4000
         move        (-42,a0),$4000.W
         move.b      (-42,a0),$4000.W
         move.w      (-42,a0),$4000.W
         move.l      (-42,a0),$4000.W
         move        (-42,a0),$4000.L
         move.b      (-42,a0),$4000.L
         move.w      (-42,a0),$4000.L
         move.l      (-42,a0),$4000.L
         move        12(a0,d0),d0
         move.b      12(a0,d0),d0
         move.w      12(a0,d0),d0
         move.l      12(a0,d0),d0
         move        12(a0,d0),(a0)
         move.b      12(a0,d0),(a0)
         move.w      12(a0,d0),(a0)
         move.l      12(a0,d0),(a0)
         move        12(a0,d0),(a0)+
         move.b      12(a0,d0),(a0)+
         move.w      12(a0,d0),(a0)+
         move.l      12(a0,d0),(a0)+
         move        12(a0,d0),-(a0)
         move.b      12(a0,d0),-(a0)
         move.w      12(a0,d0),-(a0)
         move.l      12(a0,d0),-(a0)
         move        12(a0,d0),42(a0)
         move.b      12(a0,d0),42(a0)
         move.w      12(a0,d0),42(a0)
         move.l      12(a0,d0),42(a0)
         move        12(a0,d0),(-42,a0)
         move.b      12(a0,d0),(-42,a0)
         move.w      12(a0,d0),(-42,a0)
         move.l      12(a0,d0),(-42,a0)
         move        12(a0,d0),12(a0,d0)
         move.b      12(a0,d0),12(a0,d0)
         move.w      12(a0,d0),12(a0,d0)
         move.l      12(a0,d0),12(a0,d0)
         move        12(a0,d0),(12,a0,a0)
         move.b      12(a0,d0),(12,a0,a0)
         move.w      12(a0,d0),(12,a0,a0)
         move.l      12(a0,d0),(12,a0,a0)
         move        12(a0,d0),$4000
         move.b      12(a0,d0),$4000
         move.w      12(a0,d0),$4000
         move.l      12(a0,d0),$4000
         move        12(a0,d0),$4000.W
         move.b      12(a0,d0),$4000.W
         move.w      12(a0,d0),$4000.W
         move.l      12(a0,d0),$4000.W
         move        12(a0,d0),$4000.L
         move.b      12(a0,d0),$4000.L
         move.w      12(a0,d0),$4000.L
         move.l      12(a0,d0),$4000.L
         move        (12,a0,a0),d0
         move.b      (12,a0,a0),d0
         move.w      (12,a0,a0),d0
         move.l      (12,a0,a0),d0
         move        (12,a0,a0),(a0)
         move.b      (12,a0,a0),(a0)
         move.w      (12,a0,a0),(a0)
         move.l      (12,a0,a0),(a0)
         move        (12,a0,a0),(a0)+
         move.b      (12,a0,a0),(a0)+
         move.w      (12,a0,a0),(a0)+
         move.l      (12,a0,a0),(a0)+
         move        (12,a0,a0),-(a0)
         move.b      (12,a0,a0),-(a0)
         move.w      (12,a0,a0),-(a0)
         move.l      (12,a0,a0),-(a0)
         move        (12,a0,a0),42(a0)
         move.b      (12,a0,a0),42(a0)
         move.w      (12,a0,a0),42(a0)
         move.l      (12,a0,a0),42(a0)
         move        (12,a0,a0),(-42,a0)
         move.b      (12,a0,a0),(-42,a0)
         move.w      (12,a0,a0),(-42,a0)
         move.l      (12,a0,a0),(-42,a0)
         move        (12,a0,a0),12(a0,d0)
         move.b      (12,a0,a0),12(a0,d0)
         move.w      (12,a0,a0),12(a0,d0)
         move.l      (12,a0,a0),12(a0,d0)
         move        (12,a0,a0),(12,a0,a0)
         move.b      (12,a0,a0),(12,a0,a0)
         move.w      (12,a0,a0),(12,a0,a0)
         move.l      (12,a0,a0),(12,a0,a0)
         move        (12,a0,a0),$4000
         move.b      (12,a0,a0),$4000
         move.w      (12,a0,a0),$4000
         move.l      (12,a0,a0),$4000
         move        (12,a0,a0),$4000.W
         move.b      (12,a0,a0),$4000.W
         move.w      (12,a0,a0),$4000.W
         move.l      (12,a0,a0),$4000.W
         move        (12,a0,a0),$4000.L
         move.b      (12,a0,a0),$4000.L
         move.w      (12,a0,a0),$4000.L
         move.l      (12,a0,a0),$4000.L
         move        $4000,d0
         move.b      $4000,d0
         move.w      $4000,d0
         move.l      $4000,d0
         move        $4000,(a0)
         move.b      $4000,(a0)
         move.w      $4000,(a0)
         move.l      $4000,(a0)
         move        $4000,(a0)+
         move.b      $4000,(a0)+
         move.w      $4000,(a0)+
         move.l      $4000,(a0)+
         move        $4000,-(a0)
         move.b      $4000,-(a0)
         move.w      $4000,-(a0)
         move.l      $4000,-(a0)
         move        $4000,42(a0)
         move.b      $4000,42(a0)
         move.w      $4000,42(a0)
         move.l      $4000,42(a0)
         move        $4000,(-42,a0)
         move.b      $4000,(-42,a0)
         move.w      $4000,(-42,a0)
         move.l      $4000,(-42,a0)
         move        $4000,12(a0,d0)
         move.b      $4000,12(a0,d0)
         move.w      $4000,12(a0,d0)
         move.l      $4000,12(a0,d0)
         move        $4000,(12,a0,a0)
         move.b      $4000,(12,a0,a0)
         move.w      $4000,(12,a0,a0)
         move.l      $4000,(12,a0,a0)
         move        $4000,$4000
         move.b      $4000,$4000
         move.w      $4000,$4000
         move.l      $4000,$4000
         move        $4000,$4000.W
         move.b      $4000,$4000.W
         move.w      $4000,$4000.W
         move.l      $4000,$4000.W
         move        $4000,$4000.L
         move.b      $4000,$4000.L
         move.w      $4000,$4000.L
         move.l      $4000,$4000.L
         move        $4000.W,d0
         move.b      $4000.W,d0
         move.w      $4000.W,d0
         move.l      $4000.W,d0
         move        $4000.W,(a0)
         move.b      $4000.W,(a0)
         move.w      $4000.W,(a0)
         move.l      $4000.W,(a0)
         move        $4000.W,(a0)+
         move.b      $4000.W,(a0)+
         move.w      $4000.W,(a0)+
         move.l      $4000.W,(a0)+
         move        $4000.W,-(a0)
         move.b      $4000.W,-(a0)
         move.w      $4000.W,-(a0)
         move.l      $4000.W,-(a0)
         move        $4000.W,42(a0)
         move.b      $4000.W,42(a0)
         move.w      $4000.W,42(a0)
         move.l      $4000.W,42(a0)
         move        $4000.W,(-42,a0)
         move.b      $4000.W,(-42,a0)
         move.w      $4000.W,(-42,a0)
         move.l      $4000.W,(-42,a0)
         move        $4000.W,12(a0,d0)
         move.b      $4000.W,12(a0,d0)
         move.w      $4000.W,12(a0,d0)
         move.l      $4000.W,12(a0,d0)
         move        $4000.W,(12,a0,a0)
         move.b      $4000.W,(12,a0,a0)
         move.w      $4000.W,(12,a0,a0)
         move.l      $4000.W,(12,a0,a0)
         move        $4000.W,$4000
         move.b      $4000.W,$4000
         move.w      $4000.W,$4000
         move.l      $4000.W,$4000
         move        $4000.W,$4000.W
         move.b      $4000.W,$4000.W
         move.w      $4000.W,$4000.W
         move.l      $4000.W,$4000.W
         move        $4000.W,$4000.L
         move.b      $4000.W,$4000.L
         move.w      $4000.W,$4000.L
         move.l      $4000.W,$4000.L
         move        $4000.L,d0
         move.b      $4000.L,d0
         move.w      $4000.L,d0
         move.l      $4000.L,d0
         move        $4000.L,(a0)
         move.b      $4000.L,(a0)
         move.w      $4000.L,(a0)
         move.l      $4000.L,(a0)
         move        $4000.L,(a0)+
         move.b      $4000.L,(a0)+
         move.w      $4000.L,(a0)+
         move.l      $4000.L,(a0)+
         move        $4000.L,-(a0)
         move.b      $4000.L,-(a0)
         move.w      $4000.L,-(a0)
         move.l      $4000.L,-(a0)
         move        $4000.L,42(a0)
         move.b      $4000.L,42(a0)
         move.w      $4000.L,42(a0)
         move.l      $4000.L,42(a0)
         move        $4000.L,(-42,a0)
         move.b      $4000.L,(-42,a0)
         move.w      $4000.L,(-42,a0)
         move.l      $4000.L,(-42,a0)
         move        $4000.L,12(a0,d0)
         move.b      $4000.L,12(a0,d0)
         move.w      $4000.L,12(a0,d0)
         move.l      $4000.L,12(a0,d0)
         move        $4000.L,(12,a0,a0)
         move.b      $4000.L,(12,a0,a0)
         move.w      $4000.L,(12,a0,a0)
         move.l      $4000.L,(12,a0,a0)
         move        $4000.L,$4000
         move.b      $4000.L,$4000
         move.w      $4000.L,$4000
         move.l      $4000.L,$4000
         move        $4000.L,$4000.W
         move.b      $4000.L,$4000.W
         move.w      $4000.L,$4000.W
         move.l      $4000.L,$4000.W
         move        $4000.L,$4000.L
         move.b      $4000.L,$4000.L
         move.w      $4000.L,$4000.L
         move.l      $4000.L,$4000.L
         move        (PC),d0
         move.b      (PC),d0
         move.w      (PC),d0
         move.l      (PC),d0
         move        (PC),(a0)
         move.b      (PC),(a0)
         move.w      (PC),(a0)
         move.l      (PC),(a0)
         move        (PC),(a0)+
         move.b      (PC),(a0)+
         move.w      (PC),(a0)+
         move.l      (PC),(a0)+
         move        (PC),-(a0)
         move.b      (PC),-(a0)
         move.w      (PC),-(a0)
         move.l      (PC),-(a0)
         move        (PC),42(a0)
         move.b      (PC),42(a0)
         move.w      (PC),42(a0)
         move.l      (PC),42(a0)
         move        (PC),(-42,a0)
         move.b      (PC),(-42,a0)
         move.w      (PC),(-42,a0)
         move.l      (PC),(-42,a0)
         move        (PC),12(a0,d0)
         move.b      (PC),12(a0,d0)
         move.w      (PC),12(a0,d0)
         move.l      (PC),12(a0,d0)
         move        (PC),(12,a0,a0)
         move.b      (PC),(12,a0,a0)
         move.w      (PC),(12,a0,a0)
         move.l      (PC),(12,a0,a0)
         move        (PC),$4000
         move.b      (PC),$4000
         move.w      (PC),$4000
         move.l      (PC),$4000
         move        (PC),$4000.W
         move.b      (PC),$4000.W
         move.w      (PC),$4000.W
         move.l      (PC),$4000.W
         move        (PC),$4000.L
         move.b      (PC),$4000.L
         move.w      (PC),$4000.L
         move.l      (PC),$4000.L
         move        66(PC),d0
         move.b      66(PC),d0
         move.w      66(PC),d0
         move.l      66(PC),d0
         move        66(PC),(a0)
         move.b      66(PC),(a0)
         move.w      66(PC),(a0)
         move.l      66(PC),(a0)
         move        66(PC),(a0)+
         move.b      66(PC),(a0)+
         move.w      66(PC),(a0)+
         move.l      66(PC),(a0)+
         move        66(PC),-(a0)
         move.b      66(PC),-(a0)
         move.w      66(PC),-(a0)
         move.l      66(PC),-(a0)
         move        66(PC),42(a0)
         move.b      66(PC),42(a0)
         move.w      66(PC),42(a0)
         move.l      66(PC),42(a0)
         move        66(PC),(-42,a0)
         move.b      66(PC),(-42,a0)
         move.w      66(PC),(-42,a0)
         move.l      66(PC),(-42,a0)
         move        66(PC),12(a0,d0)
         move.b      66(PC),12(a0,d0)
         move.w      66(PC),12(a0,d0)
         move.l      66(PC),12(a0,d0)
         move        66(PC),(12,a0,a0)
         move.b      66(PC),(12,a0,a0)
         move.w      66(PC),(12,a0,a0)
         move.l      66(PC),(12,a0,a0)
         move        66(PC),$4000
         move.b      66(PC),$4000
         move.w      66(PC),$4000
         move.l      66(PC),$4000
         move        66(PC),$4000.W
         move.b      66(PC),$4000.W
         move.w      66(PC),$4000.W
         move.l      66(PC),$4000.W
         move        66(PC),$4000.L
         move.b      66(PC),$4000.L
         move.w      66(PC),$4000.L
         move.l      66(PC),$4000.L
         move        (-66,PC),d0
         move.b      (-66,PC),d0
         move.w      (-66,PC),d0
         move.l      (-66,PC),d0
         move        (-66,PC),(a0)
         move.b      (-66,PC),(a0)
         move.w      (-66,PC),(a0)
         move.l      (-66,PC),(a0)
         move        (-66,PC),(a0)+
         move.b      (-66,PC),(a0)+
         move.w      (-66,PC),(a0)+
         move.l      (-66,PC),(a0)+
         move        (-66,PC),-(a0)
         move.b      (-66,PC),-(a0)
         move.w      (-66,PC),-(a0)
         move.l      (-66,PC),-(a0)
         move        (-66,PC),42(a0)
         move.b      (-66,PC),42(a0)
         move.w      (-66,PC),42(a0)
         move.l      (-66,PC),42(a0)
         move        (-66,PC),(-42,a0)
         move.b      (-66,PC),(-42,a0)
         move.w      (-66,PC),(-42,a0)
         move.l      (-66,PC),(-42,a0)
         move        (-66,PC),12(a0,d0)
         move.b      (-66,PC),12(a0,d0)
         move.w      (-66,PC),12(a0,d0)
         move.l      (-66,PC),12(a0,d0)
         move        (-66,PC),(12,a0,a0)
         move.b      (-66,PC),(12,a0,a0)
         move.w      (-66,PC),(12,a0,a0)
         move.l      (-66,PC),(12,a0,a0)
         move        (-66,PC),$4000
         move.b      (-66,PC),$4000
         move.w      (-66,PC),$4000
         move.l      (-66,PC),$4000
         move        (-66,PC),$4000.W
         move.b      (-66,PC),$4000.W
         move.w      (-66,PC),$4000.W
         move.l      (-66,PC),$4000.W
         move        (-66,PC),$4000.L
         move.b      (-66,PC),$4000.L
         move.w      (-66,PC),$4000.L
         move.l      (-66,PC),$4000.L
         move        66(PC,d0),d0
         move.b      66(PC,d0),d0
         move.w      66(PC,d0),d0
         move.l      66(PC,d0),d0
         move        66(PC,d0),(a0)
         move.b      66(PC,d0),(a0)
         move.w      66(PC,d0),(a0)
         move.l      66(PC,d0),(a0)
         move        66(PC,d0),(a0)+
         move.b      66(PC,d0),(a0)+
         move.w      66(PC,d0),(a0)+
         move.l      66(PC,d0),(a0)+
         move        66(PC,d0),-(a0)
         move.b      66(PC,d0),-(a0)
         move.w      66(PC,d0),-(a0)
         move.l      66(PC,d0),-(a0)
         move        66(PC,d0),42(a0)
         move.b      66(PC,d0),42(a0)
         move.w      66(PC,d0),42(a0)
         move.l      66(PC,d0),42(a0)
         move        66(PC,d0),(-42,a0)
         move.b      66(PC,d0),(-42,a0)
         move.w      66(PC,d0),(-42,a0)
         move.l      66(PC,d0),(-42,a0)
         move        66(PC,d0),12(a0,d0)
         move.b      66(PC,d0),12(a0,d0)
         move.w      66(PC,d0),12(a0,d0)
         move.l      66(PC,d0),12(a0,d0)
         move        66(PC,d0),(12,a0,a0)
         move.b      66(PC,d0),(12,a0,a0)
         move.w      66(PC,d0),(12,a0,a0)
         move.l      66(PC,d0),(12,a0,a0)
         move        66(PC,d0),$4000
         move.b      66(PC,d0),$4000
         move.w      66(PC,d0),$4000
         move.l      66(PC,d0),$4000
         move        66(PC,d0),$4000.W
         move.b      66(PC,d0),$4000.W
         move.w      66(PC,d0),$4000.W
         move.l      66(PC,d0),$4000.W
         move        66(PC,d0),$4000.L
         move.b      66(PC,d0),$4000.L
         move.w      66(PC,d0),$4000.L
         move.l      66(PC,d0),$4000.L
         move        (66,PC,a0),d0
         move.b      (66,PC,a0),d0
         move.w      (66,PC,a0),d0
         move.l      (66,PC,a0),d0
         move        (66,PC,a0),(a0)
         move.b      (66,PC,a0),(a0)
         move.w      (66,PC,a0),(a0)
         move.l      (66,PC,a0),(a0)
         move        (66,PC,a0),(a0)+
         move.b      (66,PC,a0),(a0)+
         move.w      (66,PC,a0),(a0)+
         move.l      (66,PC,a0),(a0)+
         move        (66,PC,a0),-(a0)
         move.b      (66,PC,a0),-(a0)
         move.w      (66,PC,a0),-(a0)
         move.l      (66,PC,a0),-(a0)
         move        (66,PC,a0),42(a0)
         move.b      (66,PC,a0),42(a0)
         move.w      (66,PC,a0),42(a0)
         move.l      (66,PC,a0),42(a0)
         move        (66,PC,a0),(-42,a0)
         move.b      (66,PC,a0),(-42,a0)
         move.w      (66,PC,a0),(-42,a0)
         move.l      (66,PC,a0),(-42,a0)
         move        (66,PC,a0),12(a0,d0)
         move.b      (66,PC,a0),12(a0,d0)
         move.w      (66,PC,a0),12(a0,d0)
         move.l      (66,PC,a0),12(a0,d0)
         move        (66,PC,a0),(12,a0,a0)
         move.b      (66,PC,a0),(12,a0,a0)
         move.w      (66,PC,a0),(12,a0,a0)
         move.l      (66,PC,a0),(12,a0,a0)
         move        (66,PC,a0),$4000
         move.b      (66,PC,a0),$4000
         move.w      (66,PC,a0),$4000
         move.l      (66,PC,a0),$4000
         move        (66,PC,a0),$4000.W
         move.b      (66,PC,a0),$4000.W
         move.w      (66,PC,a0),$4000.W
         move.l      (66,PC,a0),$4000.W
         move        (66,PC,a0),$4000.L
         move.b      (66,PC,a0),$4000.L
         move.w      (66,PC,a0),$4000.L
         move.l      (66,PC,a0),$4000.L
         move        #42.L,d0
         move.b      #42.L,d0
         move.w      #42.L,d0
         move.l      #42.L,d0
         move        #42.L,(a0)
         move.b      #42.L,(a0)
         move.w      #42.L,(a0)
         move.l      #42.L,(a0)
         move        #42.L,(a0)+
         move.b      #42.L,(a0)+
         move.w      #42.L,(a0)+
         move.l      #42.L,(a0)+
         move        #42.L,-(a0)
         move.b      #42.L,-(a0)
         move.w      #42.L,-(a0)
         move.l      #42.L,-(a0)
         move        #42.L,42(a0)
         move.b      #42.L,42(a0)
         move.w      #42.L,42(a0)
         move.l      #42.L,42(a0)
         move        #42.L,(-42,a0)
         move.b      #42.L,(-42,a0)
         move.w      #42.L,(-42,a0)
         move.l      #42.L,(-42,a0)
         move        #42.L,12(a0,d0)
         move.b      #42.L,12(a0,d0)
         move.w      #42.L,12(a0,d0)
         move.l      #42.L,12(a0,d0)
         move        #42.L,(12,a0,a0)
         move.b      #42.L,(12,a0,a0)
         move.w      #42.L,(12,a0,a0)
         move.l      #42.L,(12,a0,a0)
         move        #42.L,$4000
         move.b      #42.L,$4000
         move.w      #42.L,$4000
         move.l      #42.L,$4000
         move        #42.L,$4000.W
         move.b      #42.L,$4000.W
         move.w      #42.L,$4000.W
         move.l      #42.L,$4000.W
         move        #42.L,$4000.L
         move.b      #42.L,$4000.L
         move.w      #42.L,$4000.L
         move.l      #42.L,$4000.L

* M68kMnemonic{move, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family, -**00}
         move        d0,a0
         move.w      d0,a0
         move.l      d0,a0
         move        (a0),a0
         move.w      (a0),a0
         move.l      (a0),a0
         move        (a0)+,a0
         move.w      (a0)+,a0
         move.l      (a0)+,a0
         move        -(a0),a0
         move.w      -(a0),a0
         move.l      -(a0),a0
         move        42(a0),a0
         move.w      42(a0),a0
         move.l      42(a0),a0
         move        (-42,a0),a0
         move.w      (-42,a0),a0
         move.l      (-42,a0),a0
         move        12(a0,d0),a0
         move.w      12(a0,d0),a0
         move.l      12(a0,d0),a0
         move        (12,a0,a0),a0
         move.w      (12,a0,a0),a0
         move.l      (12,a0,a0),a0
         move        $4000,a0
         move.w      $4000,a0
         move.l      $4000,a0
         move        $4000.W,a0
         move.w      $4000.W,a0
         move.l      $4000.W,a0
         move        $4000.L,a0
         move.w      $4000.L,a0
         move.l      $4000.L,a0
         move        (PC),a0
         move.w      (PC),a0
         move.l      (PC),a0
         move        66(PC),a0
         move.w      66(PC),a0
         move.l      66(PC),a0
         move        (-66,PC),a0
         move.w      (-66,PC),a0
         move.l      (-66,PC),a0
         move        66(PC,d0),a0
         move.w      66(PC,d0),a0
         move.l      66(PC,d0),a0
         move        (66,PC,a0),a0
         move.w      (66,PC,a0),a0
         move.l      (66,PC,a0),a0
         move        #42.L,a0
         move.w      #42.L,a0
         move.l      #42.L,a0


********************************************************************************

* M68kMnemonic{movea, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family}
         movea       d0,a0
         movea.w     d0,a0
         movea.l     d0,a0
         movea       a0,a0
         movea.w     a0,a0
         movea.l     a0,a0
         movea       (a0),a0
         movea.w     (a0),a0
         movea.l     (a0),a0
         movea       (a0)+,a0
         movea.w     (a0)+,a0
         movea.l     (a0)+,a0
         movea       -(a0),a0
         movea.w     -(a0),a0
         movea.l     -(a0),a0
         movea       42(a0),a0
         movea.w     42(a0),a0
         movea.l     42(a0),a0
         movea       (-42,a0),a0
         movea.w     (-42,a0),a0
         movea.l     (-42,a0),a0
         movea       12(a0,d0),a0
         movea.w     12(a0,d0),a0
         movea.l     12(a0,d0),a0
         movea       (12,a0,a0),a0
         movea.w     (12,a0,a0),a0
         movea.l     (12,a0,a0),a0
         movea       $4000,a0
         movea.w     $4000,a0
         movea.l     $4000,a0
         movea       $4000.W,a0
         movea.w     $4000.W,a0
         movea.l     $4000.W,a0
         movea       $4000.L,a0
         movea.w     $4000.L,a0
         movea.l     $4000.L,a0
         movea       (PC),a0
         movea.w     (PC),a0
         movea.l     (PC),a0
         movea       66(PC),a0
         movea.w     66(PC),a0
         movea.l     66(PC),a0
         movea       (-66,PC),a0
         movea.w     (-66,PC),a0
         movea.l     (-66,PC),a0
         movea       66(PC,d0),a0
         movea.w     66(PC,d0),a0
         movea.l     66(PC,d0),a0
         movea       (66,PC,a0),a0
         movea.w     (66,PC,a0),a0
         movea.l     (66,PC,a0),a0
         movea       #42.L,a0
         movea.w     #42.L,a0
         movea.l     #42.L,a0

* M68kMnemonic{movea, ADDRESS_REGISTER, ALTERABLE, [WORD, LONGWORD], MC68000 Family, DEPRECATED}
         movea       a0,d0
         movea.w     a0,d0
         movea.l     a0,d0
         movea       a0,(a0)
         movea.w     a0,(a0)
         movea.l     a0,(a0)
         movea       a0,(a0)+
         movea.w     a0,(a0)+
         movea.l     a0,(a0)+
         movea       a0,-(a0)
         movea.w     a0,-(a0)
         movea.l     a0,-(a0)
         movea       a0,42(a0)
         movea.w     a0,42(a0)
         movea.l     a0,42(a0)
         movea       a0,(-42,a0)
         movea.w     a0,(-42,a0)
         movea.l     a0,(-42,a0)
         movea       a0,12(a0,d0)
         movea.w     a0,12(a0,d0)
         movea.l     a0,12(a0,d0)
         movea       a0,(12,a0,a0)
         movea.w     a0,(12,a0,a0)
         movea.l     a0,(12,a0,a0)
         movea       a0,$4000
         movea.w     a0,$4000
         movea.l     a0,$4000
         movea       a0,$4000.W
         movea.w     a0,$4000.W
         movea.l     a0,$4000.W
         movea       a0,$4000.L
         movea.w     a0,$4000.L
         movea.l     a0,$4000.L

* M68kMnemonic{movea, DATA, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, DEPRECATED}
         movea       d0,d0
         movea.b     d0,d0
         movea.w     d0,d0
         movea.l     d0,d0
         movea       d0,(a0)
         movea.b     d0,(a0)
         movea.w     d0,(a0)
         movea.l     d0,(a0)
         movea       d0,(a0)+
         movea.b     d0,(a0)+
         movea.w     d0,(a0)+
         movea.l     d0,(a0)+
         movea       d0,-(a0)
         movea.b     d0,-(a0)
         movea.w     d0,-(a0)
         movea.l     d0,-(a0)
         movea       d0,42(a0)
         movea.b     d0,42(a0)
         movea.w     d0,42(a0)
         movea.l     d0,42(a0)
         movea       d0,(-42,a0)
         movea.b     d0,(-42,a0)
         movea.w     d0,(-42,a0)
         movea.l     d0,(-42,a0)
         movea       d0,12(a0,d0)
         movea.b     d0,12(a0,d0)
         movea.w     d0,12(a0,d0)
         movea.l     d0,12(a0,d0)
         movea       d0,(12,a0,a0)
         movea.b     d0,(12,a0,a0)
         movea.w     d0,(12,a0,a0)
         movea.l     d0,(12,a0,a0)
         movea       d0,$4000
         movea.b     d0,$4000
         movea.w     d0,$4000
         movea.l     d0,$4000
         movea       d0,$4000.W
         movea.b     d0,$4000.W
         movea.w     d0,$4000.W
         movea.l     d0,$4000.W
         movea       d0,$4000.L
         movea.b     d0,$4000.L
         movea.w     d0,$4000.L
         movea.l     d0,$4000.L
         movea       (a0),d0
         movea.b     (a0),d0
         movea.w     (a0),d0
         movea.l     (a0),d0
         movea       (a0),(a0)
         movea.b     (a0),(a0)
         movea.w     (a0),(a0)
         movea.l     (a0),(a0)
         movea       (a0),(a0)+
         movea.b     (a0),(a0)+
         movea.w     (a0),(a0)+
         movea.l     (a0),(a0)+
         movea       (a0),-(a0)
         movea.b     (a0),-(a0)
         movea.w     (a0),-(a0)
         movea.l     (a0),-(a0)
         movea       (a0),42(a0)
         movea.b     (a0),42(a0)
         movea.w     (a0),42(a0)
         movea.l     (a0),42(a0)
         movea       (a0),(-42,a0)
         movea.b     (a0),(-42,a0)
         movea.w     (a0),(-42,a0)
         movea.l     (a0),(-42,a0)
         movea       (a0),12(a0,d0)
         movea.b     (a0),12(a0,d0)
         movea.w     (a0),12(a0,d0)
         movea.l     (a0),12(a0,d0)
         movea       (a0),(12,a0,a0)
         movea.b     (a0),(12,a0,a0)
         movea.w     (a0),(12,a0,a0)
         movea.l     (a0),(12,a0,a0)
         movea       (a0),$4000
         movea.b     (a0),$4000
         movea.w     (a0),$4000
         movea.l     (a0),$4000
         movea       (a0),$4000.W
         movea.b     (a0),$4000.W
         movea.w     (a0),$4000.W
         movea.l     (a0),$4000.W
         movea       (a0),$4000.L
         movea.b     (a0),$4000.L
         movea.w     (a0),$4000.L
         movea.l     (a0),$4000.L
         movea       (a0)+,d0
         movea.b     (a0)+,d0
         movea.w     (a0)+,d0
         movea.l     (a0)+,d0
         movea       (a0)+,(a0)
         movea.b     (a0)+,(a0)
         movea.w     (a0)+,(a0)
         movea.l     (a0)+,(a0)
         movea       (a0)+,(a0)+
         movea.b     (a0)+,(a0)+
         movea.w     (a0)+,(a0)+
         movea.l     (a0)+,(a0)+
         movea       (a0)+,-(a0)
         movea.b     (a0)+,-(a0)
         movea.w     (a0)+,-(a0)
         movea.l     (a0)+,-(a0)
         movea       (a0)+,42(a0)
         movea.b     (a0)+,42(a0)
         movea.w     (a0)+,42(a0)
         movea.l     (a0)+,42(a0)
         movea       (a0)+,(-42,a0)
         movea.b     (a0)+,(-42,a0)
         movea.w     (a0)+,(-42,a0)
         movea.l     (a0)+,(-42,a0)
         movea       (a0)+,12(a0,d0)
         movea.b     (a0)+,12(a0,d0)
         movea.w     (a0)+,12(a0,d0)
         movea.l     (a0)+,12(a0,d0)
         movea       (a0)+,(12,a0,a0)
         movea.b     (a0)+,(12,a0,a0)
         movea.w     (a0)+,(12,a0,a0)
         movea.l     (a0)+,(12,a0,a0)
         movea       (a0)+,$4000
         movea.b     (a0)+,$4000
         movea.w     (a0)+,$4000
         movea.l     (a0)+,$4000
         movea       (a0)+,$4000.W
         movea.b     (a0)+,$4000.W
         movea.w     (a0)+,$4000.W
         movea.l     (a0)+,$4000.W
         movea       (a0)+,$4000.L
         movea.b     (a0)+,$4000.L
         movea.w     (a0)+,$4000.L
         movea.l     (a0)+,$4000.L
         movea       -(a0),d0
         movea.b     -(a0),d0
         movea.w     -(a0),d0
         movea.l     -(a0),d0
         movea       -(a0),(a0)
         movea.b     -(a0),(a0)
         movea.w     -(a0),(a0)
         movea.l     -(a0),(a0)
         movea       -(a0),(a0)+
         movea.b     -(a0),(a0)+
         movea.w     -(a0),(a0)+
         movea.l     -(a0),(a0)+
         movea       -(a0),-(a0)
         movea.b     -(a0),-(a0)
         movea.w     -(a0),-(a0)
         movea.l     -(a0),-(a0)
         movea       -(a0),42(a0)
         movea.b     -(a0),42(a0)
         movea.w     -(a0),42(a0)
         movea.l     -(a0),42(a0)
         movea       -(a0),(-42,a0)
         movea.b     -(a0),(-42,a0)
         movea.w     -(a0),(-42,a0)
         movea.l     -(a0),(-42,a0)
         movea       -(a0),12(a0,d0)
         movea.b     -(a0),12(a0,d0)
         movea.w     -(a0),12(a0,d0)
         movea.l     -(a0),12(a0,d0)
         movea       -(a0),(12,a0,a0)
         movea.b     -(a0),(12,a0,a0)
         movea.w     -(a0),(12,a0,a0)
         movea.l     -(a0),(12,a0,a0)
         movea       -(a0),$4000
         movea.b     -(a0),$4000
         movea.w     -(a0),$4000
         movea.l     -(a0),$4000
         movea       -(a0),$4000.W
         movea.b     -(a0),$4000.W
         movea.w     -(a0),$4000.W
         movea.l     -(a0),$4000.W
         movea       -(a0),$4000.L
         movea.b     -(a0),$4000.L
         movea.w     -(a0),$4000.L
         movea.l     -(a0),$4000.L
         movea       42(a0),d0
         movea.b     42(a0),d0
         movea.w     42(a0),d0
         movea.l     42(a0),d0
         movea       42(a0),(a0)
         movea.b     42(a0),(a0)
         movea.w     42(a0),(a0)
         movea.l     42(a0),(a0)
         movea       42(a0),(a0)+
         movea.b     42(a0),(a0)+
         movea.w     42(a0),(a0)+
         movea.l     42(a0),(a0)+
         movea       42(a0),-(a0)
         movea.b     42(a0),-(a0)
         movea.w     42(a0),-(a0)
         movea.l     42(a0),-(a0)
         movea       42(a0),42(a0)
         movea.b     42(a0),42(a0)
         movea.w     42(a0),42(a0)
         movea.l     42(a0),42(a0)
         movea       42(a0),(-42,a0)
         movea.b     42(a0),(-42,a0)
         movea.w     42(a0),(-42,a0)
         movea.l     42(a0),(-42,a0)
         movea       42(a0),12(a0,d0)
         movea.b     42(a0),12(a0,d0)
         movea.w     42(a0),12(a0,d0)
         movea.l     42(a0),12(a0,d0)
         movea       42(a0),(12,a0,a0)
         movea.b     42(a0),(12,a0,a0)
         movea.w     42(a0),(12,a0,a0)
         movea.l     42(a0),(12,a0,a0)
         movea       42(a0),$4000
         movea.b     42(a0),$4000
         movea.w     42(a0),$4000
         movea.l     42(a0),$4000
         movea       42(a0),$4000.W
         movea.b     42(a0),$4000.W
         movea.w     42(a0),$4000.W
         movea.l     42(a0),$4000.W
         movea       42(a0),$4000.L
         movea.b     42(a0),$4000.L
         movea.w     42(a0),$4000.L
         movea.l     42(a0),$4000.L
         movea       (-42,a0),d0
         movea.b     (-42,a0),d0
         movea.w     (-42,a0),d0
         movea.l     (-42,a0),d0
         movea       (-42,a0),(a0)
         movea.b     (-42,a0),(a0)
         movea.w     (-42,a0),(a0)
         movea.l     (-42,a0),(a0)
         movea       (-42,a0),(a0)+
         movea.b     (-42,a0),(a0)+
         movea.w     (-42,a0),(a0)+
         movea.l     (-42,a0),(a0)+
         movea       (-42,a0),-(a0)
         movea.b     (-42,a0),-(a0)
         movea.w     (-42,a0),-(a0)
         movea.l     (-42,a0),-(a0)
         movea       (-42,a0),42(a0)
         movea.b     (-42,a0),42(a0)
         movea.w     (-42,a0),42(a0)
         movea.l     (-42,a0),42(a0)
         movea       (-42,a0),(-42,a0)
         movea.b     (-42,a0),(-42,a0)
         movea.w     (-42,a0),(-42,a0)
         movea.l     (-42,a0),(-42,a0)
         movea       (-42,a0),12(a0,d0)
         movea.b     (-42,a0),12(a0,d0)
         movea.w     (-42,a0),12(a0,d0)
         movea.l     (-42,a0),12(a0,d0)
         movea       (-42,a0),(12,a0,a0)
         movea.b     (-42,a0),(12,a0,a0)
         movea.w     (-42,a0),(12,a0,a0)
         movea.l     (-42,a0),(12,a0,a0)
         movea       (-42,a0),$4000
         movea.b     (-42,a0),$4000
         movea.w     (-42,a0),$4000
         movea.l     (-42,a0),$4000
         movea       (-42,a0),$4000.W
         movea.b     (-42,a0),$4000.W
         movea.w     (-42,a0),$4000.W
         movea.l     (-42,a0),$4000.W
         movea       (-42,a0),$4000.L
         movea.b     (-42,a0),$4000.L
         movea.w     (-42,a0),$4000.L
         movea.l     (-42,a0),$4000.L
         movea       12(a0,d0),d0
         movea.b     12(a0,d0),d0
         movea.w     12(a0,d0),d0
         movea.l     12(a0,d0),d0
         movea       12(a0,d0),(a0)
         movea.b     12(a0,d0),(a0)
         movea.w     12(a0,d0),(a0)
         movea.l     12(a0,d0),(a0)
         movea       12(a0,d0),(a0)+
         movea.b     12(a0,d0),(a0)+
         movea.w     12(a0,d0),(a0)+
         movea.l     12(a0,d0),(a0)+
         movea       12(a0,d0),-(a0)
         movea.b     12(a0,d0),-(a0)
         movea.w     12(a0,d0),-(a0)
         movea.l     12(a0,d0),-(a0)
         movea       12(a0,d0),42(a0)
         movea.b     12(a0,d0),42(a0)
         movea.w     12(a0,d0),42(a0)
         movea.l     12(a0,d0),42(a0)
         movea       12(a0,d0),(-42,a0)
         movea.b     12(a0,d0),(-42,a0)
         movea.w     12(a0,d0),(-42,a0)
         movea.l     12(a0,d0),(-42,a0)
         movea       12(a0,d0),12(a0,d0)
         movea.b     12(a0,d0),12(a0,d0)
         movea.w     12(a0,d0),12(a0,d0)
         movea.l     12(a0,d0),12(a0,d0)
         movea       12(a0,d0),(12,a0,a0)
         movea.b     12(a0,d0),(12,a0,a0)
         movea.w     12(a0,d0),(12,a0,a0)
         movea.l     12(a0,d0),(12,a0,a0)
         movea       12(a0,d0),$4000
         movea.b     12(a0,d0),$4000
         movea.w     12(a0,d0),$4000
         movea.l     12(a0,d0),$4000
         movea       12(a0,d0),$4000.W
         movea.b     12(a0,d0),$4000.W
         movea.w     12(a0,d0),$4000.W
         movea.l     12(a0,d0),$4000.W
         movea       12(a0,d0),$4000.L
         movea.b     12(a0,d0),$4000.L
         movea.w     12(a0,d0),$4000.L
         movea.l     12(a0,d0),$4000.L
         movea       (12,a0,a0),d0
         movea.b     (12,a0,a0),d0
         movea.w     (12,a0,a0),d0
         movea.l     (12,a0,a0),d0
         movea       (12,a0,a0),(a0)
         movea.b     (12,a0,a0),(a0)
         movea.w     (12,a0,a0),(a0)
         movea.l     (12,a0,a0),(a0)
         movea       (12,a0,a0),(a0)+
         movea.b     (12,a0,a0),(a0)+
         movea.w     (12,a0,a0),(a0)+
         movea.l     (12,a0,a0),(a0)+
         movea       (12,a0,a0),-(a0)
         movea.b     (12,a0,a0),-(a0)
         movea.w     (12,a0,a0),-(a0)
         movea.l     (12,a0,a0),-(a0)
         movea       (12,a0,a0),42(a0)
         movea.b     (12,a0,a0),42(a0)
         movea.w     (12,a0,a0),42(a0)
         movea.l     (12,a0,a0),42(a0)
         movea       (12,a0,a0),(-42,a0)
         movea.b     (12,a0,a0),(-42,a0)
         movea.w     (12,a0,a0),(-42,a0)
         movea.l     (12,a0,a0),(-42,a0)
         movea       (12,a0,a0),12(a0,d0)
         movea.b     (12,a0,a0),12(a0,d0)
         movea.w     (12,a0,a0),12(a0,d0)
         movea.l     (12,a0,a0),12(a0,d0)
         movea       (12,a0,a0),(12,a0,a0)
         movea.b     (12,a0,a0),(12,a0,a0)
         movea.w     (12,a0,a0),(12,a0,a0)
         movea.l     (12,a0,a0),(12,a0,a0)
         movea       (12,a0,a0),$4000
         movea.b     (12,a0,a0),$4000
         movea.w     (12,a0,a0),$4000
         movea.l     (12,a0,a0),$4000
         movea       (12,a0,a0),$4000.W
         movea.b     (12,a0,a0),$4000.W
         movea.w     (12,a0,a0),$4000.W
         movea.l     (12,a0,a0),$4000.W
         movea       (12,a0,a0),$4000.L
         movea.b     (12,a0,a0),$4000.L
         movea.w     (12,a0,a0),$4000.L
         movea.l     (12,a0,a0),$4000.L
         movea       $4000,d0
         movea.b     $4000,d0
         movea.w     $4000,d0
         movea.l     $4000,d0
         movea       $4000,(a0)
         movea.b     $4000,(a0)
         movea.w     $4000,(a0)
         movea.l     $4000,(a0)
         movea       $4000,(a0)+
         movea.b     $4000,(a0)+
         movea.w     $4000,(a0)+
         movea.l     $4000,(a0)+
         movea       $4000,-(a0)
         movea.b     $4000,-(a0)
         movea.w     $4000,-(a0)
         movea.l     $4000,-(a0)
         movea       $4000,42(a0)
         movea.b     $4000,42(a0)
         movea.w     $4000,42(a0)
         movea.l     $4000,42(a0)
         movea       $4000,(-42,a0)
         movea.b     $4000,(-42,a0)
         movea.w     $4000,(-42,a0)
         movea.l     $4000,(-42,a0)
         movea       $4000,12(a0,d0)
         movea.b     $4000,12(a0,d0)
         movea.w     $4000,12(a0,d0)
         movea.l     $4000,12(a0,d0)
         movea       $4000,(12,a0,a0)
         movea.b     $4000,(12,a0,a0)
         movea.w     $4000,(12,a0,a0)
         movea.l     $4000,(12,a0,a0)
         movea       $4000,$4000
         movea.b     $4000,$4000
         movea.w     $4000,$4000
         movea.l     $4000,$4000
         movea       $4000,$4000.W
         movea.b     $4000,$4000.W
         movea.w     $4000,$4000.W
         movea.l     $4000,$4000.W
         movea       $4000,$4000.L
         movea.b     $4000,$4000.L
         movea.w     $4000,$4000.L
         movea.l     $4000,$4000.L
         movea       $4000.W,d0
         movea.b     $4000.W,d0
         movea.w     $4000.W,d0
         movea.l     $4000.W,d0
         movea       $4000.W,(a0)
         movea.b     $4000.W,(a0)
         movea.w     $4000.W,(a0)
         movea.l     $4000.W,(a0)
         movea       $4000.W,(a0)+
         movea.b     $4000.W,(a0)+
         movea.w     $4000.W,(a0)+
         movea.l     $4000.W,(a0)+
         movea       $4000.W,-(a0)
         movea.b     $4000.W,-(a0)
         movea.w     $4000.W,-(a0)
         movea.l     $4000.W,-(a0)
         movea       $4000.W,42(a0)
         movea.b     $4000.W,42(a0)
         movea.w     $4000.W,42(a0)
         movea.l     $4000.W,42(a0)
         movea       $4000.W,(-42,a0)
         movea.b     $4000.W,(-42,a0)
         movea.w     $4000.W,(-42,a0)
         movea.l     $4000.W,(-42,a0)
         movea       $4000.W,12(a0,d0)
         movea.b     $4000.W,12(a0,d0)
         movea.w     $4000.W,12(a0,d0)
         movea.l     $4000.W,12(a0,d0)
         movea       $4000.W,(12,a0,a0)
         movea.b     $4000.W,(12,a0,a0)
         movea.w     $4000.W,(12,a0,a0)
         movea.l     $4000.W,(12,a0,a0)
         movea       $4000.W,$4000
         movea.b     $4000.W,$4000
         movea.w     $4000.W,$4000
         movea.l     $4000.W,$4000
         movea       $4000.W,$4000.W
         movea.b     $4000.W,$4000.W
         movea.w     $4000.W,$4000.W
         movea.l     $4000.W,$4000.W
         movea       $4000.W,$4000.L
         movea.b     $4000.W,$4000.L
         movea.w     $4000.W,$4000.L
         movea.l     $4000.W,$4000.L
         movea       $4000.L,d0
         movea.b     $4000.L,d0
         movea.w     $4000.L,d0
         movea.l     $4000.L,d0
         movea       $4000.L,(a0)
         movea.b     $4000.L,(a0)
         movea.w     $4000.L,(a0)
         movea.l     $4000.L,(a0)
         movea       $4000.L,(a0)+
         movea.b     $4000.L,(a0)+
         movea.w     $4000.L,(a0)+
         movea.l     $4000.L,(a0)+
         movea       $4000.L,-(a0)
         movea.b     $4000.L,-(a0)
         movea.w     $4000.L,-(a0)
         movea.l     $4000.L,-(a0)
         movea       $4000.L,42(a0)
         movea.b     $4000.L,42(a0)
         movea.w     $4000.L,42(a0)
         movea.l     $4000.L,42(a0)
         movea       $4000.L,(-42,a0)
         movea.b     $4000.L,(-42,a0)
         movea.w     $4000.L,(-42,a0)
         movea.l     $4000.L,(-42,a0)
         movea       $4000.L,12(a0,d0)
         movea.b     $4000.L,12(a0,d0)
         movea.w     $4000.L,12(a0,d0)
         movea.l     $4000.L,12(a0,d0)
         movea       $4000.L,(12,a0,a0)
         movea.b     $4000.L,(12,a0,a0)
         movea.w     $4000.L,(12,a0,a0)
         movea.l     $4000.L,(12,a0,a0)
         movea       $4000.L,$4000
         movea.b     $4000.L,$4000
         movea.w     $4000.L,$4000
         movea.l     $4000.L,$4000
         movea       $4000.L,$4000.W
         movea.b     $4000.L,$4000.W
         movea.w     $4000.L,$4000.W
         movea.l     $4000.L,$4000.W
         movea       $4000.L,$4000.L
         movea.b     $4000.L,$4000.L
         movea.w     $4000.L,$4000.L
         movea.l     $4000.L,$4000.L
         movea       (PC),d0
         movea.b     (PC),d0
         movea.w     (PC),d0
         movea.l     (PC),d0
         movea       (PC),(a0)
         movea.b     (PC),(a0)
         movea.w     (PC),(a0)
         movea.l     (PC),(a0)
         movea       (PC),(a0)+
         movea.b     (PC),(a0)+
         movea.w     (PC),(a0)+
         movea.l     (PC),(a0)+
         movea       (PC),-(a0)
         movea.b     (PC),-(a0)
         movea.w     (PC),-(a0)
         movea.l     (PC),-(a0)
         movea       (PC),42(a0)
         movea.b     (PC),42(a0)
         movea.w     (PC),42(a0)
         movea.l     (PC),42(a0)
         movea       (PC),(-42,a0)
         movea.b     (PC),(-42,a0)
         movea.w     (PC),(-42,a0)
         movea.l     (PC),(-42,a0)
         movea       (PC),12(a0,d0)
         movea.b     (PC),12(a0,d0)
         movea.w     (PC),12(a0,d0)
         movea.l     (PC),12(a0,d0)
         movea       (PC),(12,a0,a0)
         movea.b     (PC),(12,a0,a0)
         movea.w     (PC),(12,a0,a0)
         movea.l     (PC),(12,a0,a0)
         movea       (PC),$4000
         movea.b     (PC),$4000
         movea.w     (PC),$4000
         movea.l     (PC),$4000
         movea       (PC),$4000.W
         movea.b     (PC),$4000.W
         movea.w     (PC),$4000.W
         movea.l     (PC),$4000.W
         movea       (PC),$4000.L
         movea.b     (PC),$4000.L
         movea.w     (PC),$4000.L
         movea.l     (PC),$4000.L
         movea       66(PC),d0
         movea.b     66(PC),d0
         movea.w     66(PC),d0
         movea.l     66(PC),d0
         movea       66(PC),(a0)
         movea.b     66(PC),(a0)
         movea.w     66(PC),(a0)
         movea.l     66(PC),(a0)
         movea       66(PC),(a0)+
         movea.b     66(PC),(a0)+
         movea.w     66(PC),(a0)+
         movea.l     66(PC),(a0)+
         movea       66(PC),-(a0)
         movea.b     66(PC),-(a0)
         movea.w     66(PC),-(a0)
         movea.l     66(PC),-(a0)
         movea       66(PC),42(a0)
         movea.b     66(PC),42(a0)
         movea.w     66(PC),42(a0)
         movea.l     66(PC),42(a0)
         movea       66(PC),(-42,a0)
         movea.b     66(PC),(-42,a0)
         movea.w     66(PC),(-42,a0)
         movea.l     66(PC),(-42,a0)
         movea       66(PC),12(a0,d0)
         movea.b     66(PC),12(a0,d0)
         movea.w     66(PC),12(a0,d0)
         movea.l     66(PC),12(a0,d0)
         movea       66(PC),(12,a0,a0)
         movea.b     66(PC),(12,a0,a0)
         movea.w     66(PC),(12,a0,a0)
         movea.l     66(PC),(12,a0,a0)
         movea       66(PC),$4000
         movea.b     66(PC),$4000
         movea.w     66(PC),$4000
         movea.l     66(PC),$4000
         movea       66(PC),$4000.W
         movea.b     66(PC),$4000.W
         movea.w     66(PC),$4000.W
         movea.l     66(PC),$4000.W
         movea       66(PC),$4000.L
         movea.b     66(PC),$4000.L
         movea.w     66(PC),$4000.L
         movea.l     66(PC),$4000.L
         movea       (-66,PC),d0
         movea.b     (-66,PC),d0
         movea.w     (-66,PC),d0
         movea.l     (-66,PC),d0
         movea       (-66,PC),(a0)
         movea.b     (-66,PC),(a0)
         movea.w     (-66,PC),(a0)
         movea.l     (-66,PC),(a0)
         movea       (-66,PC),(a0)+
         movea.b     (-66,PC),(a0)+
         movea.w     (-66,PC),(a0)+
         movea.l     (-66,PC),(a0)+
         movea       (-66,PC),-(a0)
         movea.b     (-66,PC),-(a0)
         movea.w     (-66,PC),-(a0)
         movea.l     (-66,PC),-(a0)
         movea       (-66,PC),42(a0)
         movea.b     (-66,PC),42(a0)
         movea.w     (-66,PC),42(a0)
         movea.l     (-66,PC),42(a0)
         movea       (-66,PC),(-42,a0)
         movea.b     (-66,PC),(-42,a0)
         movea.w     (-66,PC),(-42,a0)
         movea.l     (-66,PC),(-42,a0)
         movea       (-66,PC),12(a0,d0)
         movea.b     (-66,PC),12(a0,d0)
         movea.w     (-66,PC),12(a0,d0)
         movea.l     (-66,PC),12(a0,d0)
         movea       (-66,PC),(12,a0,a0)
         movea.b     (-66,PC),(12,a0,a0)
         movea.w     (-66,PC),(12,a0,a0)
         movea.l     (-66,PC),(12,a0,a0)
         movea       (-66,PC),$4000
         movea.b     (-66,PC),$4000
         movea.w     (-66,PC),$4000
         movea.l     (-66,PC),$4000
         movea       (-66,PC),$4000.W
         movea.b     (-66,PC),$4000.W
         movea.w     (-66,PC),$4000.W
         movea.l     (-66,PC),$4000.W
         movea       (-66,PC),$4000.L
         movea.b     (-66,PC),$4000.L
         movea.w     (-66,PC),$4000.L
         movea.l     (-66,PC),$4000.L
         movea       66(PC,d0),d0
         movea.b     66(PC,d0),d0
         movea.w     66(PC,d0),d0
         movea.l     66(PC,d0),d0
         movea       66(PC,d0),(a0)
         movea.b     66(PC,d0),(a0)
         movea.w     66(PC,d0),(a0)
         movea.l     66(PC,d0),(a0)
         movea       66(PC,d0),(a0)+
         movea.b     66(PC,d0),(a0)+
         movea.w     66(PC,d0),(a0)+
         movea.l     66(PC,d0),(a0)+
         movea       66(PC,d0),-(a0)
         movea.b     66(PC,d0),-(a0)
         movea.w     66(PC,d0),-(a0)
         movea.l     66(PC,d0),-(a0)
         movea       66(PC,d0),42(a0)
         movea.b     66(PC,d0),42(a0)
         movea.w     66(PC,d0),42(a0)
         movea.l     66(PC,d0),42(a0)
         movea       66(PC,d0),(-42,a0)
         movea.b     66(PC,d0),(-42,a0)
         movea.w     66(PC,d0),(-42,a0)
         movea.l     66(PC,d0),(-42,a0)
         movea       66(PC,d0),12(a0,d0)
         movea.b     66(PC,d0),12(a0,d0)
         movea.w     66(PC,d0),12(a0,d0)
         movea.l     66(PC,d0),12(a0,d0)
         movea       66(PC,d0),(12,a0,a0)
         movea.b     66(PC,d0),(12,a0,a0)
         movea.w     66(PC,d0),(12,a0,a0)
         movea.l     66(PC,d0),(12,a0,a0)
         movea       66(PC,d0),$4000
         movea.b     66(PC,d0),$4000
         movea.w     66(PC,d0),$4000
         movea.l     66(PC,d0),$4000
         movea       66(PC,d0),$4000.W
         movea.b     66(PC,d0),$4000.W
         movea.w     66(PC,d0),$4000.W
         movea.l     66(PC,d0),$4000.W
         movea       66(PC,d0),$4000.L
         movea.b     66(PC,d0),$4000.L
         movea.w     66(PC,d0),$4000.L
         movea.l     66(PC,d0),$4000.L
         movea       (66,PC,a0),d0
         movea.b     (66,PC,a0),d0
         movea.w     (66,PC,a0),d0
         movea.l     (66,PC,a0),d0
         movea       (66,PC,a0),(a0)
         movea.b     (66,PC,a0),(a0)
         movea.w     (66,PC,a0),(a0)
         movea.l     (66,PC,a0),(a0)
         movea       (66,PC,a0),(a0)+
         movea.b     (66,PC,a0),(a0)+
         movea.w     (66,PC,a0),(a0)+
         movea.l     (66,PC,a0),(a0)+
         movea       (66,PC,a0),-(a0)
         movea.b     (66,PC,a0),-(a0)
         movea.w     (66,PC,a0),-(a0)
         movea.l     (66,PC,a0),-(a0)
         movea       (66,PC,a0),42(a0)
         movea.b     (66,PC,a0),42(a0)
         movea.w     (66,PC,a0),42(a0)
         movea.l     (66,PC,a0),42(a0)
         movea       (66,PC,a0),(-42,a0)
         movea.b     (66,PC,a0),(-42,a0)
         movea.w     (66,PC,a0),(-42,a0)
         movea.l     (66,PC,a0),(-42,a0)
         movea       (66,PC,a0),12(a0,d0)
         movea.b     (66,PC,a0),12(a0,d0)
         movea.w     (66,PC,a0),12(a0,d0)
         movea.l     (66,PC,a0),12(a0,d0)
         movea       (66,PC,a0),(12,a0,a0)
         movea.b     (66,PC,a0),(12,a0,a0)
         movea.w     (66,PC,a0),(12,a0,a0)
         movea.l     (66,PC,a0),(12,a0,a0)
         movea       (66,PC,a0),$4000
         movea.b     (66,PC,a0),$4000
         movea.w     (66,PC,a0),$4000
         movea.l     (66,PC,a0),$4000
         movea       (66,PC,a0),$4000.W
         movea.b     (66,PC,a0),$4000.W
         movea.w     (66,PC,a0),$4000.W
         movea.l     (66,PC,a0),$4000.W
         movea       (66,PC,a0),$4000.L
         movea.b     (66,PC,a0),$4000.L
         movea.w     (66,PC,a0),$4000.L
         movea.l     (66,PC,a0),$4000.L
         movea       #42.L,d0
         movea.b     #42.L,d0
         movea.w     #42.L,d0
         movea.l     #42.L,d0
         movea       #42.L,(a0)
         movea.b     #42.L,(a0)
         movea.w     #42.L,(a0)
         movea.l     #42.L,(a0)
         movea       #42.L,(a0)+
         movea.b     #42.L,(a0)+
         movea.w     #42.L,(a0)+
         movea.l     #42.L,(a0)+
         movea       #42.L,-(a0)
         movea.b     #42.L,-(a0)
         movea.w     #42.L,-(a0)
         movea.l     #42.L,-(a0)
         movea       #42.L,42(a0)
         movea.b     #42.L,42(a0)
         movea.w     #42.L,42(a0)
         movea.l     #42.L,42(a0)
         movea       #42.L,(-42,a0)
         movea.b     #42.L,(-42,a0)
         movea.w     #42.L,(-42,a0)
         movea.l     #42.L,(-42,a0)
         movea       #42.L,12(a0,d0)
         movea.b     #42.L,12(a0,d0)
         movea.w     #42.L,12(a0,d0)
         movea.l     #42.L,12(a0,d0)
         movea       #42.L,(12,a0,a0)
         movea.b     #42.L,(12,a0,a0)
         movea.w     #42.L,(12,a0,a0)
         movea.l     #42.L,(12,a0,a0)
         movea       #42.L,$4000
         movea.b     #42.L,$4000
         movea.w     #42.L,$4000
         movea.l     #42.L,$4000
         movea       #42.L,$4000.W
         movea.b     #42.L,$4000.W
         movea.w     #42.L,$4000.W
         movea.l     #42.L,$4000.W
         movea       #42.L,$4000.L
         movea.b     #42.L,$4000.L
         movea.w     #42.L,$4000.L
         movea.l     #42.L,$4000.L


********************************************************************************

* M68kMnemonic{movec, DATA_OR_ADDRESS_REGISTER, CTRL_REGISTER, [LONGWORD], MC68010+, PRIVILEGED, TRAP}
         movec       d0,DFC
         movec.l     d0,DFC
         movec       d0,SFC
         movec.l     d0,SFC
         movec       d0,VBR
         movec.l     d0,VBR
         movec       a0,DFC
         movec.l     a0,DFC
         movec       a0,SFC
         movec.l     a0,SFC
         movec       a0,VBR
         movec.l     a0,VBR

* M68kMnemonic{movec, CTRL_REGISTER, DATA_OR_ADDRESS_REGISTER, [LONGWORD], MC68010+, PRIVILEGED, TRAP}
         movec       DFC,d0
         movec.l     DFC,d0
         movec       DFC,a0
         movec.l     DFC,a0
         movec       SFC,d0
         movec.l     SFC,d0
         movec       SFC,a0
         movec.l     SFC,a0
         movec       VBR,d0
         movec.l     VBR,d0
         movec       VBR,a0
         movec.l     VBR,a0


********************************************************************************

* M68kMnemonic{movem, DATA_OR_ADDRESS_REGISTER_LIST, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, [WORD, LONGWORD], MC68000 Family}
         movem       d0/a0-a2,-(a0)
         movem.w     d0/a0-a2,-(a0)
         movem.l     d0/a0-a2,-(a0)
         movem       #3,-(a0)
         movem.w     #3,-(a0)
         movem.l     #3,-(a0)

* M68kMnemonic{movem, IMMEDIATE_REGISTER_LIST_VALUE, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, [WORD, LONGWORD], MC68000 Family}
         movem       #42.L,-(a0)
         movem.w     #42.L,-(a0)
         movem.l     #42.L,-(a0)

* M68kMnemonic{movem, DATA_OR_ADDRESS_REGISTER_LIST, ALTERABLE_CONTROL, [WORD, LONGWORD], MC68000 Family}
         movem       d0/a0-a2,(a0)
         movem.w     d0/a0-a2,(a0)
         movem.l     d0/a0-a2,(a0)
         movem       d0/a0-a2,42(a0)
         movem.w     d0/a0-a2,42(a0)
         movem.l     d0/a0-a2,42(a0)
         movem       d0/a0-a2,(-42,a0)
         movem.w     d0/a0-a2,(-42,a0)
         movem.l     d0/a0-a2,(-42,a0)
         movem       d0/a0-a2,12(a0,d0)
         movem.w     d0/a0-a2,12(a0,d0)
         movem.l     d0/a0-a2,12(a0,d0)
         movem       d0/a0-a2,(12,a0,a0)
         movem.w     d0/a0-a2,(12,a0,a0)
         movem.l     d0/a0-a2,(12,a0,a0)
         movem       d0/a0-a2,$4000
         movem.w     d0/a0-a2,$4000
         movem.l     d0/a0-a2,$4000
         movem       d0/a0-a2,$4000.W
         movem.w     d0/a0-a2,$4000.W
         movem.l     d0/a0-a2,$4000.W
         movem       d0/a0-a2,$4000.L
         movem.w     d0/a0-a2,$4000.L
         movem.l     d0/a0-a2,$4000.L
         movem       #3,(a0)
         movem.w     #3,(a0)
         movem.l     #3,(a0)
         movem       #3,42(a0)
         movem.w     #3,42(a0)
         movem.l     #3,42(a0)
         movem       #3,(-42,a0)
         movem.w     #3,(-42,a0)
         movem.l     #3,(-42,a0)
         movem       #3,12(a0,d0)
         movem.w     #3,12(a0,d0)
         movem.l     #3,12(a0,d0)
         movem       #3,(12,a0,a0)
         movem.w     #3,(12,a0,a0)
         movem.l     #3,(12,a0,a0)
         movem       #3,$4000
         movem.w     #3,$4000
         movem.l     #3,$4000
         movem       #3,$4000.W
         movem.w     #3,$4000.W
         movem.l     #3,$4000.W
         movem       #3,$4000.L
         movem.w     #3,$4000.L
         movem.l     #3,$4000.L

* M68kMnemonic{movem, IMMEDIATE_REGISTER_LIST_VALUE, ALTERABLE_CONTROL, [WORD, LONGWORD], MC68000 Family}
         movem       #42.L,(a0)
         movem.w     #42.L,(a0)
         movem.l     #42.L,(a0)
         movem       #42.L,42(a0)
         movem.w     #42.L,42(a0)
         movem.l     #42.L,42(a0)
         movem       #42.L,(-42,a0)
         movem.w     #42.L,(-42,a0)
         movem.l     #42.L,(-42,a0)
         movem       #42.L,12(a0,d0)
         movem.w     #42.L,12(a0,d0)
         movem.l     #42.L,12(a0,d0)
         movem       #42.L,(12,a0,a0)
         movem.w     #42.L,(12,a0,a0)
         movem.l     #42.L,(12,a0,a0)
         movem       #42.L,$4000
         movem.w     #42.L,$4000
         movem.l     #42.L,$4000
         movem       #42.L,$4000.W
         movem.w     #42.L,$4000.W
         movem.l     #42.L,$4000.W
         movem       #42.L,$4000.L
         movem.w     #42.L,$4000.L
         movem.l     #42.L,$4000.L

* M68kMnemonic{movem, RESTORE_OPERANDS, DATA_OR_ADDRESS_REGISTER_LIST, [WORD, LONGWORD], MC68000 Family}
         movem       (a0),d0/a0-a2
         movem.w     (a0),d0/a0-a2
         movem.l     (a0),d0/a0-a2
         movem       (a0),#3
         movem.w     (a0),#3
         movem.l     (a0),#3
         movem       (a0)+,d0/a0-a2
         movem.w     (a0)+,d0/a0-a2
         movem.l     (a0)+,d0/a0-a2
         movem       (a0)+,#3
         movem.w     (a0)+,#3
         movem.l     (a0)+,#3
         movem       42(a0),d0/a0-a2
         movem.w     42(a0),d0/a0-a2
         movem.l     42(a0),d0/a0-a2
         movem       42(a0),#3
         movem.w     42(a0),#3
         movem.l     42(a0),#3
         movem       (-42,a0),d0/a0-a2
         movem.w     (-42,a0),d0/a0-a2
         movem.l     (-42,a0),d0/a0-a2
         movem       (-42,a0),#3
         movem.w     (-42,a0),#3
         movem.l     (-42,a0),#3
         movem       12(a0,d0),d0/a0-a2
         movem.w     12(a0,d0),d0/a0-a2
         movem.l     12(a0,d0),d0/a0-a2
         movem       12(a0,d0),#3
         movem.w     12(a0,d0),#3
         movem.l     12(a0,d0),#3
         movem       (12,a0,a0),d0/a0-a2
         movem.w     (12,a0,a0),d0/a0-a2
         movem.l     (12,a0,a0),d0/a0-a2
         movem       (12,a0,a0),#3
         movem.w     (12,a0,a0),#3
         movem.l     (12,a0,a0),#3
         movem       $4000,d0/a0-a2
         movem.w     $4000,d0/a0-a2
         movem.l     $4000,d0/a0-a2
         movem       $4000,#3
         movem.w     $4000,#3
         movem.l     $4000,#3
         movem       $4000.W,d0/a0-a2
         movem.w     $4000.W,d0/a0-a2
         movem.l     $4000.W,d0/a0-a2
         movem       $4000.W,#3
         movem.w     $4000.W,#3
         movem.l     $4000.W,#3
         movem       $4000.L,d0/a0-a2
         movem.w     $4000.L,d0/a0-a2
         movem.l     $4000.L,d0/a0-a2
         movem       $4000.L,#3
         movem.w     $4000.L,#3
         movem.l     $4000.L,#3
         movem       (PC),d0/a0-a2
         movem.w     (PC),d0/a0-a2
         movem.l     (PC),d0/a0-a2
         movem       (PC),#3
         movem.w     (PC),#3
         movem.l     (PC),#3
         movem       66(PC),d0/a0-a2
         movem.w     66(PC),d0/a0-a2
         movem.l     66(PC),d0/a0-a2
         movem       66(PC),#3
         movem.w     66(PC),#3
         movem.l     66(PC),#3
         movem       (-66,PC),d0/a0-a2
         movem.w     (-66,PC),d0/a0-a2
         movem.l     (-66,PC),d0/a0-a2
         movem       (-66,PC),#3
         movem.w     (-66,PC),#3
         movem.l     (-66,PC),#3
         movem       66(PC,d0),d0/a0-a2
         movem.w     66(PC,d0),d0/a0-a2
         movem.l     66(PC,d0),d0/a0-a2
         movem       66(PC,d0),#3
         movem.w     66(PC,d0),#3
         movem.l     66(PC,d0),#3
         movem       (66,PC,a0),d0/a0-a2
         movem.w     (66,PC,a0),d0/a0-a2
         movem.l     (66,PC,a0),d0/a0-a2
         movem       (66,PC,a0),#3
         movem.w     (66,PC,a0),#3
         movem.l     (66,PC,a0),#3

* M68kMnemonic{movem, RESTORE_OPERANDS, IMMEDIATE_REGISTER_LIST_VALUE, [WORD, LONGWORD], MC68000 Family}
         movem       (a0),#42.L
         movem.w     (a0),#42.L
         movem.l     (a0),#42.L
         movem       (a0)+,#42.L
         movem.w     (a0)+,#42.L
         movem.l     (a0)+,#42.L
         movem       42(a0),#42.L
         movem.w     42(a0),#42.L
         movem.l     42(a0),#42.L
         movem       (-42,a0),#42.L
         movem.w     (-42,a0),#42.L
         movem.l     (-42,a0),#42.L
         movem       12(a0,d0),#42.L
         movem.w     12(a0,d0),#42.L
         movem.l     12(a0,d0),#42.L
         movem       (12,a0,a0),#42.L
         movem.w     (12,a0,a0),#42.L
         movem.l     (12,a0,a0),#42.L
         movem       $4000,#42.L
         movem.w     $4000,#42.L
         movem.l     $4000,#42.L
         movem       $4000.W,#42.L
         movem.w     $4000.W,#42.L
         movem.l     $4000.W,#42.L
         movem       $4000.L,#42.L
         movem.w     $4000.L,#42.L
         movem.l     $4000.L,#42.L
         movem       (PC),#42.L
         movem.w     (PC),#42.L
         movem.l     (PC),#42.L
         movem       66(PC),#42.L
         movem.w     66(PC),#42.L
         movem.l     66(PC),#42.L
         movem       (-66,PC),#42.L
         movem.w     (-66,PC),#42.L
         movem.l     (-66,PC),#42.L
         movem       66(PC,d0),#42.L
         movem.w     66(PC,d0),#42.L
         movem.l     66(PC,d0),#42.L
         movem       (66,PC,a0),#42.L
         movem.w     (66,PC,a0),#42.L
         movem.l     (66,PC,a0),#42.L


********************************************************************************

* M68kMnemonic{movep, ADDRESS_REGISTER_DISPLACEMENT, DATA_REGISTER, [WORD, LONGWORD], MC68000 Family}
         movep       42(a0),d0
         movep.w     42(a0),d0
         movep.l     42(a0),d0
         movep       (-42,a0),d0
         movep.w     (-42,a0),d0
         movep.l     (-42,a0),d0

* M68kMnemonic{movep, DATA_REGISTER, ADDRESS_REGISTER_DISPLACEMENT, [WORD, LONGWORD], MC68000 Family}
         movep       d0,42(a0)
         movep.w     d0,42(a0)
         movep.l     d0,42(a0)
         movep       d0,(-42,a0)
         movep.w     d0,(-42,a0)
         movep.l     d0,(-42,a0)


********************************************************************************

* M68kMnemonic{moveq, QUICK_IMMEDIATE, DATA_REGISTER, [LONGWORD], MC68000 Family, -**00}
         moveq       #1,d0
         moveq.l     #1,d0


********************************************************************************

* M68kMnemonic{moves, DATA_OR_ADDRESS_REGISTER, ALTERABLE_MEMORY, [BYTE, WORD, LONGWORD], MC68010+, PRIVILEGED, TRAP}
         moves       d0,(a0)
         moves.b     d0,(a0)
         moves.w     d0,(a0)
         moves.l     d0,(a0)
         moves       d0,(a0)+
         moves.b     d0,(a0)+
         moves.w     d0,(a0)+
         moves.l     d0,(a0)+
         moves       d0,-(a0)
         moves.b     d0,-(a0)
         moves.w     d0,-(a0)
         moves.l     d0,-(a0)
         moves       d0,42(a0)
         moves.b     d0,42(a0)
         moves.w     d0,42(a0)
         moves.l     d0,42(a0)
         moves       d0,(-42,a0)
         moves.b     d0,(-42,a0)
         moves.w     d0,(-42,a0)
         moves.l     d0,(-42,a0)
         moves       d0,12(a0,d0)
         moves.b     d0,12(a0,d0)
         moves.w     d0,12(a0,d0)
         moves.l     d0,12(a0,d0)
         moves       d0,(12,a0,a0)
         moves.b     d0,(12,a0,a0)
         moves.w     d0,(12,a0,a0)
         moves.l     d0,(12,a0,a0)
         moves       d0,$4000
         moves.b     d0,$4000
         moves.w     d0,$4000
         moves.l     d0,$4000
         moves       d0,$4000.W
         moves.b     d0,$4000.W
         moves.w     d0,$4000.W
         moves.l     d0,$4000.W
         moves       d0,$4000.L
         moves.b     d0,$4000.L
         moves.w     d0,$4000.L
         moves.l     d0,$4000.L
         moves       a0,(a0)
         moves.b     a0,(a0)
         moves.w     a0,(a0)
         moves.l     a0,(a0)
         moves       a0,(a0)+
         moves.b     a0,(a0)+
         moves.w     a0,(a0)+
         moves.l     a0,(a0)+
         moves       a0,-(a0)
         moves.b     a0,-(a0)
         moves.w     a0,-(a0)
         moves.l     a0,-(a0)
         moves       a0,42(a0)
         moves.b     a0,42(a0)
         moves.w     a0,42(a0)
         moves.l     a0,42(a0)
         moves       a0,(-42,a0)
         moves.b     a0,(-42,a0)
         moves.w     a0,(-42,a0)
         moves.l     a0,(-42,a0)
         moves       a0,12(a0,d0)
         moves.b     a0,12(a0,d0)
         moves.w     a0,12(a0,d0)
         moves.l     a0,12(a0,d0)
         moves       a0,(12,a0,a0)
         moves.b     a0,(12,a0,a0)
         moves.w     a0,(12,a0,a0)
         moves.l     a0,(12,a0,a0)
         moves       a0,$4000
         moves.b     a0,$4000
         moves.w     a0,$4000
         moves.l     a0,$4000
         moves       a0,$4000.W
         moves.b     a0,$4000.W
         moves.w     a0,$4000.W
         moves.l     a0,$4000.W
         moves       a0,$4000.L
         moves.b     a0,$4000.L
         moves.w     a0,$4000.L
         moves.l     a0,$4000.L

* M68kMnemonic{moves, ALTERABLE_MEMORY, DATA_OR_ADDRESS_REGISTER, [BYTE, WORD, LONGWORD], MC68010+, PRIVILEGED, TRAP}
         moves       (a0),d0
         moves.b     (a0),d0
         moves.w     (a0),d0
         moves.l     (a0),d0
         moves       (a0),a0
         moves.b     (a0),a0
         moves.w     (a0),a0
         moves.l     (a0),a0
         moves       (a0)+,d0
         moves.b     (a0)+,d0
         moves.w     (a0)+,d0
         moves.l     (a0)+,d0
         moves       (a0)+,a0
         moves.b     (a0)+,a0
         moves.w     (a0)+,a0
         moves.l     (a0)+,a0
         moves       -(a0),d0
         moves.b     -(a0),d0
         moves.w     -(a0),d0
         moves.l     -(a0),d0
         moves       -(a0),a0
         moves.b     -(a0),a0
         moves.w     -(a0),a0
         moves.l     -(a0),a0
         moves       42(a0),d0
         moves.b     42(a0),d0
         moves.w     42(a0),d0
         moves.l     42(a0),d0
         moves       42(a0),a0
         moves.b     42(a0),a0
         moves.w     42(a0),a0
         moves.l     42(a0),a0
         moves       (-42,a0),d0
         moves.b     (-42,a0),d0
         moves.w     (-42,a0),d0
         moves.l     (-42,a0),d0
         moves       (-42,a0),a0
         moves.b     (-42,a0),a0
         moves.w     (-42,a0),a0
         moves.l     (-42,a0),a0
         moves       12(a0,d0),d0
         moves.b     12(a0,d0),d0
         moves.w     12(a0,d0),d0
         moves.l     12(a0,d0),d0
         moves       12(a0,d0),a0
         moves.b     12(a0,d0),a0
         moves.w     12(a0,d0),a0
         moves.l     12(a0,d0),a0
         moves       (12,a0,a0),d0
         moves.b     (12,a0,a0),d0
         moves.w     (12,a0,a0),d0
         moves.l     (12,a0,a0),d0
         moves       (12,a0,a0),a0
         moves.b     (12,a0,a0),a0
         moves.w     (12,a0,a0),a0
         moves.l     (12,a0,a0),a0
         moves       $4000,d0
         moves.b     $4000,d0
         moves.w     $4000,d0
         moves.l     $4000,d0
         moves       $4000,a0
         moves.b     $4000,a0
         moves.w     $4000,a0
         moves.l     $4000,a0
         moves       $4000.W,d0
         moves.b     $4000.W,d0
         moves.w     $4000.W,d0
         moves.l     $4000.W,d0
         moves       $4000.W,a0
         moves.b     $4000.W,a0
         moves.w     $4000.W,a0
         moves.l     $4000.W,a0
         moves       $4000.L,d0
         moves.b     $4000.L,d0
         moves.w     $4000.L,d0
         moves.l     $4000.L,d0
         moves       $4000.L,a0
         moves.b     $4000.L,a0
         moves.w     $4000.L,a0
         moves.l     $4000.L,a0


********************************************************************************

* M68kMnemonic{muls, DATA, DATA_REGISTER, [WORD], MC68000 Family, -**00}
         muls        d0,d0
         muls.w      d0,d0
         muls        (a0),d0
         muls.w      (a0),d0
         muls        (a0)+,d0
         muls.w      (a0)+,d0
         muls        -(a0),d0
         muls.w      -(a0),d0
         muls        42(a0),d0
         muls.w      42(a0),d0
         muls        (-42,a0),d0
         muls.w      (-42,a0),d0
         muls        12(a0,d0),d0
         muls.w      12(a0,d0),d0
         muls        (12,a0,a0),d0
         muls.w      (12,a0,a0),d0
         muls        $4000,d0
         muls.w      $4000,d0
         muls        $4000.W,d0
         muls.w      $4000.W,d0
         muls        $4000.L,d0
         muls.w      $4000.L,d0
         muls        (PC),d0
         muls.w      (PC),d0
         muls        66(PC),d0
         muls.w      66(PC),d0
         muls        (-66,PC),d0
         muls.w      (-66,PC),d0
         muls        66(PC,d0),d0
         muls.w      66(PC,d0),d0
         muls        (66,PC,a0),d0
         muls.w      (66,PC,a0),d0
         muls        #42.L,d0
         muls.w      #42.L,d0

* M68kMnemonic{muls, DATA, DATA_REGISTER, [LONGWORD], MC68020+/CPU32, -**00}
         muls.l      d0,d0
         muls.l      (a0),d0
         muls.l      (a0)+,d0
         muls.l      -(a0),d0
         muls.l      42(a0),d0
         muls.l      (-42,a0),d0
         muls.l      12(a0,d0),d0
         muls.l      (12,a0,a0),d0
         muls.l      $4000,d0
         muls.l      $4000.W,d0
         muls.l      $4000.L,d0
         muls.l      (PC),d0
         muls.l      66(PC),d0
         muls.l      (-66,PC),d0
         muls.l      66(PC,d0),d0
         muls.l      (66,PC,a0),d0
         muls.l      #42.L,d0

* M68kMnemonic{muls, DATA, DOUBLE_DATA_REGISTER, [LONGWORD], MC68020+/CPU32, -**00}
         muls        d0,d0:d1
         muls.l      d0,d0:d1
         muls        (a0),d0:d1
         muls.l      (a0),d0:d1
         muls        (a0)+,d0:d1
         muls.l      (a0)+,d0:d1
         muls        -(a0),d0:d1
         muls.l      -(a0),d0:d1
         muls        42(a0),d0:d1
         muls.l      42(a0),d0:d1
         muls        (-42,a0),d0:d1
         muls.l      (-42,a0),d0:d1
         muls        12(a0,d0),d0:d1
         muls.l      12(a0,d0),d0:d1
         muls        (12,a0,a0),d0:d1
         muls.l      (12,a0,a0),d0:d1
         muls        $4000,d0:d1
         muls.l      $4000,d0:d1
         muls        $4000.W,d0:d1
         muls.l      $4000.W,d0:d1
         muls        $4000.L,d0:d1
         muls.l      $4000.L,d0:d1
         muls        (PC),d0:d1
         muls.l      (PC),d0:d1
         muls        66(PC),d0:d1
         muls.l      66(PC),d0:d1
         muls        (-66,PC),d0:d1
         muls.l      (-66,PC),d0:d1
         muls        66(PC,d0),d0:d1
         muls.l      66(PC,d0),d0:d1
         muls        (66,PC,a0),d0:d1
         muls.l      (66,PC,a0),d0:d1
         muls        #42.L,d0:d1
         muls.l      #42.L,d0:d1


********************************************************************************

* M68kMnemonic{mulu, DATA, DATA_REGISTER, [WORD], MC68000 Family, -**00}
         mulu        d0,d0
         mulu.w      d0,d0
         mulu        (a0),d0
         mulu.w      (a0),d0
         mulu        (a0)+,d0
         mulu.w      (a0)+,d0
         mulu        -(a0),d0
         mulu.w      -(a0),d0
         mulu        42(a0),d0
         mulu.w      42(a0),d0
         mulu        (-42,a0),d0
         mulu.w      (-42,a0),d0
         mulu        12(a0,d0),d0
         mulu.w      12(a0,d0),d0
         mulu        (12,a0,a0),d0
         mulu.w      (12,a0,a0),d0
         mulu        $4000,d0
         mulu.w      $4000,d0
         mulu        $4000.W,d0
         mulu.w      $4000.W,d0
         mulu        $4000.L,d0
         mulu.w      $4000.L,d0
         mulu        (PC),d0
         mulu.w      (PC),d0
         mulu        66(PC),d0
         mulu.w      66(PC),d0
         mulu        (-66,PC),d0
         mulu.w      (-66,PC),d0
         mulu        66(PC,d0),d0
         mulu.w      66(PC,d0),d0
         mulu        (66,PC,a0),d0
         mulu.w      (66,PC,a0),d0
         mulu        #42.L,d0
         mulu.w      #42.L,d0

* M68kMnemonic{mulu, DATA, DATA_REGISTER, [LONGWORD], MC68020+/CPU32, -**00}
         mulu.l      d0,d0
         mulu.l      (a0),d0
         mulu.l      (a0)+,d0
         mulu.l      -(a0),d0
         mulu.l      42(a0),d0
         mulu.l      (-42,a0),d0
         mulu.l      12(a0,d0),d0
         mulu.l      (12,a0,a0),d0
         mulu.l      $4000,d0
         mulu.l      $4000.W,d0
         mulu.l      $4000.L,d0
         mulu.l      (PC),d0
         mulu.l      66(PC),d0
         mulu.l      (-66,PC),d0
         mulu.l      66(PC,d0),d0
         mulu.l      (66,PC,a0),d0
         mulu.l      #42.L,d0

* M68kMnemonic{mulu, DATA, DOUBLE_DATA_REGISTER, [LONGWORD], MC68020+/CPU32, -**00}
         mulu        d0,d0:d1
         mulu.l      d0,d0:d1
         mulu        (a0),d0:d1
         mulu.l      (a0),d0:d1
         mulu        (a0)+,d0:d1
         mulu.l      (a0)+,d0:d1
         mulu        -(a0),d0:d1
         mulu.l      -(a0),d0:d1
         mulu        42(a0),d0:d1
         mulu.l      42(a0),d0:d1
         mulu        (-42,a0),d0:d1
         mulu.l      (-42,a0),d0:d1
         mulu        12(a0,d0),d0:d1
         mulu.l      12(a0,d0),d0:d1
         mulu        (12,a0,a0),d0:d1
         mulu.l      (12,a0,a0),d0:d1
         mulu        $4000,d0:d1
         mulu.l      $4000,d0:d1
         mulu        $4000.W,d0:d1
         mulu.l      $4000.W,d0:d1
         mulu        $4000.L,d0:d1
         mulu.l      $4000.L,d0:d1
         mulu        (PC),d0:d1
         mulu.l      (PC),d0:d1
         mulu        66(PC),d0:d1
         mulu.l      66(PC),d0:d1
         mulu        (-66,PC),d0:d1
         mulu.l      (-66,PC),d0:d1
         mulu        66(PC,d0),d0:d1
         mulu.l      66(PC,d0),d0:d1
         mulu        (66,PC,a0),d0:d1
         mulu.l      (66,PC,a0),d0:d1
         mulu        #42.L,d0:d1
         mulu.l      #42.L,d0:d1


********************************************************************************

* M68kMnemonic{nbcd, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, CUAU*, ?-?--}
         nbcd        d0
         nbcd.b      d0
         nbcd        (a0)
         nbcd.b      (a0)
         nbcd        (a0)+
         nbcd.b      (a0)+
         nbcd        -(a0)
         nbcd.b      -(a0)
         nbcd        42(a0)
         nbcd.b      42(a0)
         nbcd        (-42,a0)
         nbcd.b      (-42,a0)
         nbcd        12(a0,d0)
         nbcd.b      12(a0,d0)
         nbcd        (12,a0,a0)
         nbcd.b      (12,a0,a0)
         nbcd        $4000
         nbcd.b      $4000
         nbcd        $4000.W
         nbcd.b      $4000.W
         nbcd        $4000.L
         nbcd.b      $4000.L


********************************************************************************

* M68kMnemonic{neg, ALTERABLE_DATA, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         neg         d0
         neg.b       d0
         neg.w       d0
         neg.l       d0
         neg         (a0)
         neg.b       (a0)
         neg.w       (a0)
         neg.l       (a0)
         neg         (a0)+
         neg.b       (a0)+
         neg.w       (a0)+
         neg.l       (a0)+
         neg         -(a0)
         neg.b       -(a0)
         neg.w       -(a0)
         neg.l       -(a0)
         neg         42(a0)
         neg.b       42(a0)
         neg.w       42(a0)
         neg.l       42(a0)
         neg         (-42,a0)
         neg.b       (-42,a0)
         neg.w       (-42,a0)
         neg.l       (-42,a0)
         neg         12(a0,d0)
         neg.b       12(a0,d0)
         neg.w       12(a0,d0)
         neg.l       12(a0,d0)
         neg         (12,a0,a0)
         neg.b       (12,a0,a0)
         neg.w       (12,a0,a0)
         neg.l       (12,a0,a0)
         neg         $4000
         neg.b       $4000
         neg.w       $4000
         neg.l       $4000
         neg         $4000.W
         neg.b       $4000.W
         neg.w       $4000.W
         neg.l       $4000.W
         neg         $4000.L
         neg.b       $4000.L
         neg.w       $4000.L
         neg.l       $4000.L


********************************************************************************

* M68kMnemonic{negx, ALTERABLE_DATA, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, C*A**, ?-?--}
         negx        d0
         negx.b      d0
         negx.w      d0
         negx.l      d0
         negx        (a0)
         negx.b      (a0)
         negx.w      (a0)
         negx.l      (a0)
         negx        (a0)+
         negx.b      (a0)+
         negx.w      (a0)+
         negx.l      (a0)+
         negx        -(a0)
         negx.b      -(a0)
         negx.w      -(a0)
         negx.l      -(a0)
         negx        42(a0)
         negx.b      42(a0)
         negx.w      42(a0)
         negx.l      42(a0)
         negx        (-42,a0)
         negx.b      (-42,a0)
         negx.w      (-42,a0)
         negx.l      (-42,a0)
         negx        12(a0,d0)
         negx.b      12(a0,d0)
         negx.w      12(a0,d0)
         negx.l      12(a0,d0)
         negx        (12,a0,a0)
         negx.b      (12,a0,a0)
         negx.w      (12,a0,a0)
         negx.l      (12,a0,a0)
         negx        $4000
         negx.b      $4000
         negx.w      $4000
         negx.l      $4000
         negx        $4000.W
         negx.b      $4000.W
         negx.w      $4000.W
         negx.l      $4000.W
         negx        $4000.L
         negx.b      $4000.L
         negx.w      $4000.L
         negx.l      $4000.L


********************************************************************************

* M68kMnemonic{nop, NONE, NONE, [UNSIZED], MC68000 Family}
         nop


********************************************************************************

* M68kMnemonic{not, ALTERABLE_DATA, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         not         d0
         not.b       d0
         not.w       d0
         not.l       d0
         not         (a0)
         not.b       (a0)
         not.w       (a0)
         not.l       (a0)
         not         (a0)+
         not.b       (a0)+
         not.w       (a0)+
         not.l       (a0)+
         not         -(a0)
         not.b       -(a0)
         not.w       -(a0)
         not.l       -(a0)
         not         42(a0)
         not.b       42(a0)
         not.w       42(a0)
         not.l       42(a0)
         not         (-42,a0)
         not.b       (-42,a0)
         not.w       (-42,a0)
         not.l       (-42,a0)
         not         12(a0,d0)
         not.b       12(a0,d0)
         not.w       12(a0,d0)
         not.l       12(a0,d0)
         not         (12,a0,a0)
         not.b       (12,a0,a0)
         not.w       (12,a0,a0)
         not.l       (12,a0,a0)
         not         $4000
         not.b       $4000
         not.w       $4000
         not.l       $4000
         not         $4000.W
         not.b       $4000.W
         not.w       $4000.W
         not.l       $4000.W
         not         $4000.L
         not.b       $4000.L
         not.w       $4000.L
         not.l       $4000.L


********************************************************************************

* M68kMnemonic{or, IMMEDIATE, CCR_REGISTER, [BYTE], MC68000 Family, *****, ?????}
         or          #42.L,CCR
         or.b        #42.L,CCR

* M68kMnemonic{or, IMMEDIATE, SR_REGISTER, [WORD], MC68000 Family, PRIVILEGED, TRAP, OOOOO, ?????}
         or          #42.L,SR
         or.w        #42.L,SR

* M68kMnemonic{or, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         or          d0,(a0)
         or.b        d0,(a0)
         or.w        d0,(a0)
         or.l        d0,(a0)
         or          d0,(a0)+
         or.b        d0,(a0)+
         or.w        d0,(a0)+
         or.l        d0,(a0)+
         or          d0,-(a0)
         or.b        d0,-(a0)
         or.w        d0,-(a0)
         or.l        d0,-(a0)
         or          d0,42(a0)
         or.b        d0,42(a0)
         or.w        d0,42(a0)
         or.l        d0,42(a0)
         or          d0,(-42,a0)
         or.b        d0,(-42,a0)
         or.w        d0,(-42,a0)
         or.l        d0,(-42,a0)
         or          d0,12(a0,d0)
         or.b        d0,12(a0,d0)
         or.w        d0,12(a0,d0)
         or.l        d0,12(a0,d0)
         or          d0,(12,a0,a0)
         or.b        d0,(12,a0,a0)
         or.w        d0,(12,a0,a0)
         or.l        d0,(12,a0,a0)
         or          d0,$4000
         or.b        d0,$4000
         or.w        d0,$4000
         or.l        d0,$4000
         or          d0,$4000.W
         or.b        d0,$4000.W
         or.w        d0,$4000.W
         or.l        d0,$4000.W
         or          d0,$4000.L
         or.b        d0,$4000.L
         or.w        d0,$4000.L
         or.l        d0,$4000.L

* M68kMnemonic{or, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         or          #42.L,d0
         or.b        #42.L,d0
         or.w        #42.L,d0
         or.l        #42.L,d0
         or          #42.L,(a0)
         or.b        #42.L,(a0)
         or.w        #42.L,(a0)
         or.l        #42.L,(a0)
         or          #42.L,(a0)+
         or.b        #42.L,(a0)+
         or.w        #42.L,(a0)+
         or.l        #42.L,(a0)+
         or          #42.L,-(a0)
         or.b        #42.L,-(a0)
         or.w        #42.L,-(a0)
         or.l        #42.L,-(a0)
         or          #42.L,42(a0)
         or.b        #42.L,42(a0)
         or.w        #42.L,42(a0)
         or.l        #42.L,42(a0)
         or          #42.L,(-42,a0)
         or.b        #42.L,(-42,a0)
         or.w        #42.L,(-42,a0)
         or.l        #42.L,(-42,a0)
         or          #42.L,12(a0,d0)
         or.b        #42.L,12(a0,d0)
         or.w        #42.L,12(a0,d0)
         or.l        #42.L,12(a0,d0)
         or          #42.L,(12,a0,a0)
         or.b        #42.L,(12,a0,a0)
         or.w        #42.L,(12,a0,a0)
         or.l        #42.L,(12,a0,a0)
         or          #42.L,$4000
         or.b        #42.L,$4000
         or.w        #42.L,$4000
         or.l        #42.L,$4000
         or          #42.L,$4000.W
         or.b        #42.L,$4000.W
         or.w        #42.L,$4000.W
         or.l        #42.L,$4000.W
         or          #42.L,$4000.L
         or.b        #42.L,$4000.L
         or.w        #42.L,$4000.L
         or.l        #42.L,$4000.L

* M68kMnemonic{or, DATA, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         or          d0,d0
         or.b        d0,d0
         or.w        d0,d0
         or.l        d0,d0
         or          (a0),d0
         or.b        (a0),d0
         or.w        (a0),d0
         or.l        (a0),d0
         or          (a0)+,d0
         or.b        (a0)+,d0
         or.w        (a0)+,d0
         or.l        (a0)+,d0
         or          -(a0),d0
         or.b        -(a0),d0
         or.w        -(a0),d0
         or.l        -(a0),d0
         or          42(a0),d0
         or.b        42(a0),d0
         or.w        42(a0),d0
         or.l        42(a0),d0
         or          (-42,a0),d0
         or.b        (-42,a0),d0
         or.w        (-42,a0),d0
         or.l        (-42,a0),d0
         or          12(a0,d0),d0
         or.b        12(a0,d0),d0
         or.w        12(a0,d0),d0
         or.l        12(a0,d0),d0
         or          (12,a0,a0),d0
         or.b        (12,a0,a0),d0
         or.w        (12,a0,a0),d0
         or.l        (12,a0,a0),d0
         or          $4000,d0
         or.b        $4000,d0
         or.w        $4000,d0
         or.l        $4000,d0
         or          $4000.W,d0
         or.b        $4000.W,d0
         or.w        $4000.W,d0
         or.l        $4000.W,d0
         or          $4000.L,d0
         or.b        $4000.L,d0
         or.w        $4000.L,d0
         or.l        $4000.L,d0
         or          (PC),d0
         or.b        (PC),d0
         or.w        (PC),d0
         or.l        (PC),d0
         or          66(PC),d0
         or.b        66(PC),d0
         or.w        66(PC),d0
         or.l        66(PC),d0
         or          (-66,PC),d0
         or.b        (-66,PC),d0
         or.w        (-66,PC),d0
         or.l        (-66,PC),d0
         or          66(PC,d0),d0
         or.b        66(PC,d0),d0
         or.w        66(PC,d0),d0
         or.l        66(PC,d0),d0
         or          (66,PC,a0),d0
         or.b        (66,PC,a0),d0
         or.w        (66,PC,a0),d0
         or.l        (66,PC,a0),d0


********************************************************************************

* M68kMnemonic{ori, IMMEDIATE, CCR_REGISTER, [BYTE], MC68000 Family, *****, ?????}
         ori         #42.L,CCR
         ori.b       #42.L,CCR

* M68kMnemonic{ori, IMMEDIATE, SR_REGISTER, [WORD], MC68000 Family, PRIVILEGED, TRAP, OOOOO, ?????}
         ori         #42.L,SR
         ori.w       #42.L,SR

* M68kMnemonic{ori, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         ori         #42.L,d0
         ori.b       #42.L,d0
         ori.w       #42.L,d0
         ori.l       #42.L,d0
         ori         #42.L,(a0)
         ori.b       #42.L,(a0)
         ori.w       #42.L,(a0)
         ori.l       #42.L,(a0)
         ori         #42.L,(a0)+
         ori.b       #42.L,(a0)+
         ori.w       #42.L,(a0)+
         ori.l       #42.L,(a0)+
         ori         #42.L,-(a0)
         ori.b       #42.L,-(a0)
         ori.w       #42.L,-(a0)
         ori.l       #42.L,-(a0)
         ori         #42.L,42(a0)
         ori.b       #42.L,42(a0)
         ori.w       #42.L,42(a0)
         ori.l       #42.L,42(a0)
         ori         #42.L,(-42,a0)
         ori.b       #42.L,(-42,a0)
         ori.w       #42.L,(-42,a0)
         ori.l       #42.L,(-42,a0)
         ori         #42.L,12(a0,d0)
         ori.b       #42.L,12(a0,d0)
         ori.w       #42.L,12(a0,d0)
         ori.l       #42.L,12(a0,d0)
         ori         #42.L,(12,a0,a0)
         ori.b       #42.L,(12,a0,a0)
         ori.w       #42.L,(12,a0,a0)
         ori.l       #42.L,(12,a0,a0)
         ori         #42.L,$4000
         ori.b       #42.L,$4000
         ori.w       #42.L,$4000
         ori.l       #42.L,$4000
         ori         #42.L,$4000.W
         ori.b       #42.L,$4000.W
         ori.w       #42.L,$4000.W
         ori.l       #42.L,$4000.W
         ori         #42.L,$4000.L
         ori.b       #42.L,$4000.L
         ori.w       #42.L,$4000.L
         ori.l       #42.L,$4000.L


********************************************************************************

* M68kMnemonic{pack, DATA_REGISTER, DATA_REGISTER, QUICK_IMMEDIATE, [UNSIZED], MC68020+}
         pack      d0,d0,#1

* M68kMnemonic{pack, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, QUICK_IMMEDIATE, [UNSIZED], MC68020+}
         pack      -(a0),-(a0),#1


********************************************************************************

* M68kMnemonic{pea, CONTROL, NONE, [LONGWORD], MC68000 Family}
         pea         (a0)
         pea.l       (a0)
         pea         42(a0)
         pea.l       42(a0)
         pea         (-42,a0)
         pea.l       (-42,a0)
         pea         12(a0,d0)
         pea.l       12(a0,d0)
         pea         (12,a0,a0)
         pea.l       (12,a0,a0)
         pea         $4000
         pea.l       $4000
         pea         $4000.W
         pea.l       $4000.W
         pea         $4000.L
         pea.l       $4000.L
         pea         (PC)
         pea.l       (PC)
         pea         66(PC)
         pea.l       66(PC)
         pea         (-66,PC)
         pea.l       (-66,PC)
         pea         66(PC,d0)
         pea.l       66(PC,d0)
         pea         (66,PC,a0)
         pea.l       (66,PC,a0)


********************************************************************************

* M68kMnemonic{reset, NONE, NONE, [UNSIZED], MC68000 Family, PRIVILEGED, TRAP}
         reset


********************************************************************************

* M68kMnemonic{rol, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, -**0*}
         rol         d0
         rol.b       d0
         rol.w       d0
         rol.l       d0

* M68kMnemonic{rol, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, -**0*}
         rol         d0,d0
         rol.b       d0,d0
         rol.w       d0,d0
         rol.l       d0,d0

* M68kMnemonic{rol, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, -**0*}
         rol         #1,d0
         rol.b       #1,d0
         rol.w       #1,d0
         rol.l       #1,d0

* M68kMnemonic{rol, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, -**0*}
         rol         (a0)
         rol.w       (a0)
         rol         (a0)+
         rol.w       (a0)+
         rol         -(a0)
         rol.w       -(a0)
         rol         42(a0)
         rol.w       42(a0)
         rol         (-42,a0)
         rol.w       (-42,a0)
         rol         12(a0,d0)
         rol.w       12(a0,d0)
         rol         (12,a0,a0)
         rol.w       (12,a0,a0)
         rol         $4000
         rol.w       $4000
         rol         $4000.W
         rol.w       $4000.W
         rol         $4000.L
         rol.w       $4000.L


********************************************************************************

* M68kMnemonic{ror, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, -**0*}
         ror         d0
         ror.b       d0
         ror.w       d0
         ror.l       d0

* M68kMnemonic{ror, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, -**0*}
         ror         d0,d0
         ror.b       d0,d0
         ror.w       d0,d0
         ror.l       d0,d0

* M68kMnemonic{ror, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, -**0*}
         ror         #1,d0
         ror.b       #1,d0
         ror.w       #1,d0
         ror.l       #1,d0

* M68kMnemonic{ror, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, -**0*}
         ror         (a0)
         ror.w       (a0)
         ror         (a0)+
         ror.w       (a0)+
         ror         -(a0)
         ror.w       -(a0)
         ror         42(a0)
         ror.w       42(a0)
         ror         (-42,a0)
         ror.w       (-42,a0)
         ror         12(a0,d0)
         ror.w       12(a0,d0)
         ror         (12,a0,a0)
         ror.w       (12,a0,a0)
         ror         $4000
         ror.w       $4000
         ror         $4000.W
         ror.w       $4000.W
         ror         $4000.L
         ror.w       $4000.L


********************************************************************************

* M68kMnemonic{roxl, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*, ?----}
         roxl        d0
         roxl.b      d0
         roxl.w      d0
         roxl.l      d0

* M68kMnemonic{roxl, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*, ?----}
         roxl        d0,d0
         roxl.b      d0,d0
         roxl.w      d0,d0
         roxl.l      d0,d0

* M68kMnemonic{roxl, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*, ?----}
         roxl        #1,d0
         roxl.b      #1,d0
         roxl.w      #1,d0
         roxl.l      #1,d0

* M68kMnemonic{roxl, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, ***0*, ?----}
         roxl        (a0)
         roxl.w      (a0)
         roxl        (a0)+
         roxl.w      (a0)+
         roxl        -(a0)
         roxl.w      -(a0)
         roxl        42(a0)
         roxl.w      42(a0)
         roxl        (-42,a0)
         roxl.w      (-42,a0)
         roxl        12(a0,d0)
         roxl.w      12(a0,d0)
         roxl        (12,a0,a0)
         roxl.w      (12,a0,a0)
         roxl        $4000
         roxl.w      $4000
         roxl        $4000.W
         roxl.w      $4000.W
         roxl        $4000.L
         roxl.w      $4000.L


********************************************************************************

* M68kMnemonic{roxr, DATA_REGISTER, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*, ?----}
         roxr        d0
         roxr.b      d0
         roxr.w      d0
         roxr.l      d0

* M68kMnemonic{roxr, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*, ?----}
         roxr        d0,d0
         roxr.b      d0,d0
         roxr.w      d0,d0
         roxr.l      d0,d0

* M68kMnemonic{roxr, QUICK_IMMEDIATE, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, ***0*, ?----}
         roxr        #1,d0
         roxr.b      #1,d0
         roxr.w      #1,d0
         roxr.l      #1,d0

* M68kMnemonic{roxr, ALTERABLE_MEMORY, NONE, [WORD], MC68000 Family, ***0*, ?----}
         roxr        (a0)
         roxr.w      (a0)
         roxr        (a0)+
         roxr.w      (a0)+
         roxr        -(a0)
         roxr.w      -(a0)
         roxr        42(a0)
         roxr.w      42(a0)
         roxr        (-42,a0)
         roxr.w      (-42,a0)
         roxr        12(a0,d0)
         roxr.w      12(a0,d0)
         roxr        (12,a0,a0)
         roxr.w      (12,a0,a0)
         roxr        $4000
         roxr.w      $4000
         roxr        $4000.W
         roxr.w      $4000.W
         roxr        $4000.L
         roxr.w      $4000.L


********************************************************************************

* M68kMnemonic{rtd, QUICK_IMMEDIATE, NONE, [UNSIZED], MC68010+, RETURN}
         rtd       #1


********************************************************************************

* M68kMnemonic{rte, NONE, NONE, [UNSIZED], MC68000 Family, PRIVILEGED, TRAP_RETURN, EEEEE}
         rte


********************************************************************************

* M68kMnemonic{rtm, DATA_OR_ADDRESS_REGISTER, NONE, [UNSIZED], [M_68020], RETURN, EEEEE}
         rtm       d0
         rtm       a0


********************************************************************************

* M68kMnemonic{rtr, NONE, NONE, [UNSIZED], MC68000 Family, RETURN, EEEEE}
         rtr


********************************************************************************

* M68kMnemonic{rts, NONE, NONE, [UNSIZED], MC68000 Family, RETURN}
         rts


********************************************************************************

* M68kMnemonic{sbcd, DATA_REGISTER, DATA_REGISTER, [BYTE], MC68000 Family, CUAU*, ?-?--}
         sbcd        d0,d0
         sbcd.b      d0,d0

* M68kMnemonic{sbcd, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, [BYTE], MC68000 Family, CUAU*, ?-?--}
         sbcd        -(a0),-(a0)
         sbcd.b      -(a0),-(a0)


********************************************************************************

* M68kMnemonic{scc, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, ----?}
         scc         d0
         scc.b       d0
         scc         (a0)
         scc.b       (a0)
         scc         (a0)+
         scc.b       (a0)+
         scc         -(a0)
         scc.b       -(a0)
         scc         42(a0)
         scc.b       42(a0)
         scc         (-42,a0)
         scc.b       (-42,a0)
         scc         12(a0,d0)
         scc.b       12(a0,d0)
         scc         (12,a0,a0)
         scc.b       (12,a0,a0)
         scc         $4000
         scc.b       $4000
         scc         $4000.W
         scc.b       $4000.W
         scc         $4000.L
         scc.b       $4000.L


********************************************************************************

* M68kMnemonic{scs, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, ----?}
         scs         d0
         scs.b       d0
         scs         (a0)
         scs.b       (a0)
         scs         (a0)+
         scs.b       (a0)+
         scs         -(a0)
         scs.b       -(a0)
         scs         42(a0)
         scs.b       42(a0)
         scs         (-42,a0)
         scs.b       (-42,a0)
         scs         12(a0,d0)
         scs.b       12(a0,d0)
         scs         (12,a0,a0)
         scs.b       (12,a0,a0)
         scs         $4000
         scs.b       $4000
         scs         $4000.W
         scs.b       $4000.W
         scs         $4000.L
         scs.b       $4000.L


********************************************************************************

* M68kMnemonic{seq, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, --?--}
         seq         d0
         seq.b       d0
         seq         (a0)
         seq.b       (a0)
         seq         (a0)+
         seq.b       (a0)+
         seq         -(a0)
         seq.b       -(a0)
         seq         42(a0)
         seq.b       42(a0)
         seq         (-42,a0)
         seq.b       (-42,a0)
         seq         12(a0,d0)
         seq.b       12(a0,d0)
         seq         (12,a0,a0)
         seq.b       (12,a0,a0)
         seq         $4000
         seq.b       $4000
         seq         $4000.W
         seq.b       $4000.W
         seq         $4000.L
         seq.b       $4000.L


********************************************************************************

* M68kMnemonic{sf, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -----}
         sf          d0
         sf.b        d0
         sf          (a0)
         sf.b        (a0)
         sf          (a0)+
         sf.b        (a0)+
         sf          -(a0)
         sf.b        -(a0)
         sf          42(a0)
         sf.b        42(a0)
         sf          (-42,a0)
         sf.b        (-42,a0)
         sf          12(a0,d0)
         sf.b        12(a0,d0)
         sf          (12,a0,a0)
         sf.b        (12,a0,a0)
         sf          $4000
         sf.b        $4000
         sf          $4000.W
         sf.b        $4000.W
         sf          $4000.L
         sf.b        $4000.L


********************************************************************************

* M68kMnemonic{sge, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -?-?-}
         sge         d0
         sge.b       d0
         sge         (a0)
         sge.b       (a0)
         sge         (a0)+
         sge.b       (a0)+
         sge         -(a0)
         sge.b       -(a0)
         sge         42(a0)
         sge.b       42(a0)
         sge         (-42,a0)
         sge.b       (-42,a0)
         sge         12(a0,d0)
         sge.b       12(a0,d0)
         sge         (12,a0,a0)
         sge.b       (12,a0,a0)
         sge         $4000
         sge.b       $4000
         sge         $4000.W
         sge.b       $4000.W
         sge         $4000.L
         sge.b       $4000.L


********************************************************************************

* M68kMnemonic{sgt, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -???-}
         sgt         d0
         sgt.b       d0
         sgt         (a0)
         sgt.b       (a0)
         sgt         (a0)+
         sgt.b       (a0)+
         sgt         -(a0)
         sgt.b       -(a0)
         sgt         42(a0)
         sgt.b       42(a0)
         sgt         (-42,a0)
         sgt.b       (-42,a0)
         sgt         12(a0,d0)
         sgt.b       12(a0,d0)
         sgt         (12,a0,a0)
         sgt.b       (12,a0,a0)
         sgt         $4000
         sgt.b       $4000
         sgt         $4000.W
         sgt.b       $4000.W
         sgt         $4000.L
         sgt.b       $4000.L


********************************************************************************

* M68kMnemonic{shi, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, --?-?}
         shi         d0
         shi.b       d0
         shi         (a0)
         shi.b       (a0)
         shi         (a0)+
         shi.b       (a0)+
         shi         -(a0)
         shi.b       -(a0)
         shi         42(a0)
         shi.b       42(a0)
         shi         (-42,a0)
         shi.b       (-42,a0)
         shi         12(a0,d0)
         shi.b       12(a0,d0)
         shi         (12,a0,a0)
         shi.b       (12,a0,a0)
         shi         $4000
         shi.b       $4000
         shi         $4000.W
         shi.b       $4000.W
         shi         $4000.L
         shi.b       $4000.L


********************************************************************************

* M68kMnemonic{shs, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, ----?}
         shs         d0
         shs.b       d0
         shs         (a0)
         shs.b       (a0)
         shs         (a0)+
         shs.b       (a0)+
         shs         -(a0)
         shs.b       -(a0)
         shs         42(a0)
         shs.b       42(a0)
         shs         (-42,a0)
         shs.b       (-42,a0)
         shs         12(a0,d0)
         shs.b       12(a0,d0)
         shs         (12,a0,a0)
         shs.b       (12,a0,a0)
         shs         $4000
         shs.b       $4000
         shs         $4000.W
         shs.b       $4000.W
         shs         $4000.L
         shs.b       $4000.L


********************************************************************************

* M68kMnemonic{sle, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -???-}
         sle         d0
         sle.b       d0
         sle         (a0)
         sle.b       (a0)
         sle         (a0)+
         sle.b       (a0)+
         sle         -(a0)
         sle.b       -(a0)
         sle         42(a0)
         sle.b       42(a0)
         sle         (-42,a0)
         sle.b       (-42,a0)
         sle         12(a0,d0)
         sle.b       12(a0,d0)
         sle         (12,a0,a0)
         sle.b       (12,a0,a0)
         sle         $4000
         sle.b       $4000
         sle         $4000.W
         sle.b       $4000.W
         sle         $4000.L
         sle.b       $4000.L


********************************************************************************

* M68kMnemonic{slo, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, ----?}
         slo         d0
         slo.b       d0
         slo         (a0)
         slo.b       (a0)
         slo         (a0)+
         slo.b       (a0)+
         slo         -(a0)
         slo.b       -(a0)
         slo         42(a0)
         slo.b       42(a0)
         slo         (-42,a0)
         slo.b       (-42,a0)
         slo         12(a0,d0)
         slo.b       12(a0,d0)
         slo         (12,a0,a0)
         slo.b       (12,a0,a0)
         slo         $4000
         slo.b       $4000
         slo         $4000.W
         slo.b       $4000.W
         slo         $4000.L
         slo.b       $4000.L


********************************************************************************

* M68kMnemonic{sls, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, --?-?}
         sls         d0
         sls.b       d0
         sls         (a0)
         sls.b       (a0)
         sls         (a0)+
         sls.b       (a0)+
         sls         -(a0)
         sls.b       -(a0)
         sls         42(a0)
         sls.b       42(a0)
         sls         (-42,a0)
         sls.b       (-42,a0)
         sls         12(a0,d0)
         sls.b       12(a0,d0)
         sls         (12,a0,a0)
         sls.b       (12,a0,a0)
         sls         $4000
         sls.b       $4000
         sls         $4000.W
         sls.b       $4000.W
         sls         $4000.L
         sls.b       $4000.L


********************************************************************************

* M68kMnemonic{slt, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -?-?-}
         slt         d0
         slt.b       d0
         slt         (a0)
         slt.b       (a0)
         slt         (a0)+
         slt.b       (a0)+
         slt         -(a0)
         slt.b       -(a0)
         slt         42(a0)
         slt.b       42(a0)
         slt         (-42,a0)
         slt.b       (-42,a0)
         slt         12(a0,d0)
         slt.b       12(a0,d0)
         slt         (12,a0,a0)
         slt.b       (12,a0,a0)
         slt         $4000
         slt.b       $4000
         slt         $4000.W
         slt.b       $4000.W
         slt         $4000.L
         slt.b       $4000.L


********************************************************************************

* M68kMnemonic{smi, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -?---}
         smi         d0
         smi.b       d0
         smi         (a0)
         smi.b       (a0)
         smi         (a0)+
         smi.b       (a0)+
         smi         -(a0)
         smi.b       -(a0)
         smi         42(a0)
         smi.b       42(a0)
         smi         (-42,a0)
         smi.b       (-42,a0)
         smi         12(a0,d0)
         smi.b       12(a0,d0)
         smi         (12,a0,a0)
         smi.b       (12,a0,a0)
         smi         $4000
         smi.b       $4000
         smi         $4000.W
         smi.b       $4000.W
         smi         $4000.L
         smi.b       $4000.L


********************************************************************************

* M68kMnemonic{sne, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, --?--}
         sne         d0
         sne.b       d0
         sne         (a0)
         sne.b       (a0)
         sne         (a0)+
         sne.b       (a0)+
         sne         -(a0)
         sne.b       -(a0)
         sne         42(a0)
         sne.b       42(a0)
         sne         (-42,a0)
         sne.b       (-42,a0)
         sne         12(a0,d0)
         sne.b       12(a0,d0)
         sne         (12,a0,a0)
         sne.b       (12,a0,a0)
         sne         $4000
         sne.b       $4000
         sne         $4000.W
         sne.b       $4000.W
         sne         $4000.L
         sne.b       $4000.L


********************************************************************************

* M68kMnemonic{spl, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -?---}
         spl         d0
         spl.b       d0
         spl         (a0)
         spl.b       (a0)
         spl         (a0)+
         spl.b       (a0)+
         spl         -(a0)
         spl.b       -(a0)
         spl         42(a0)
         spl.b       42(a0)
         spl         (-42,a0)
         spl.b       (-42,a0)
         spl         12(a0,d0)
         spl.b       12(a0,d0)
         spl         (12,a0,a0)
         spl.b       (12,a0,a0)
         spl         $4000
         spl.b       $4000
         spl         $4000.W
         spl.b       $4000.W
         spl         $4000.L
         spl.b       $4000.L


********************************************************************************

* M68kMnemonic{st, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -----}
         st          d0
         st.b        d0
         st          (a0)
         st.b        (a0)
         st          (a0)+
         st.b        (a0)+
         st          -(a0)
         st.b        -(a0)
         st          42(a0)
         st.b        42(a0)
         st          (-42,a0)
         st.b        (-42,a0)
         st          12(a0,d0)
         st.b        12(a0,d0)
         st          (12,a0,a0)
         st.b        (12,a0,a0)
         st          $4000
         st.b        $4000
         st          $4000.W
         st.b        $4000.W
         st          $4000.L
         st.b        $4000.L


********************************************************************************

* M68kMnemonic{stop, QUICK_IMMEDIATE, NONE, [UNSIZED], MC68000 Family, PRIVILEGED, TRAP, IIIII}
         stop      #1


********************************************************************************

* M68kMnemonic{sub, ADDRESS_REGISTER, DATA_REGISTER, [WORD, LONGWORD], MC68000 Family, C****}
         sub         a0,d0
         sub.w       a0,d0
         sub.l       a0,d0

* M68kMnemonic{sub, DATA_REGISTER, ALTERABLE_MEMORY, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         sub         d0,(a0)
         sub.b       d0,(a0)
         sub.w       d0,(a0)
         sub.l       d0,(a0)
         sub         d0,(a0)+
         sub.b       d0,(a0)+
         sub.w       d0,(a0)+
         sub.l       d0,(a0)+
         sub         d0,-(a0)
         sub.b       d0,-(a0)
         sub.w       d0,-(a0)
         sub.l       d0,-(a0)
         sub         d0,42(a0)
         sub.b       d0,42(a0)
         sub.w       d0,42(a0)
         sub.l       d0,42(a0)
         sub         d0,(-42,a0)
         sub.b       d0,(-42,a0)
         sub.w       d0,(-42,a0)
         sub.l       d0,(-42,a0)
         sub         d0,12(a0,d0)
         sub.b       d0,12(a0,d0)
         sub.w       d0,12(a0,d0)
         sub.l       d0,12(a0,d0)
         sub         d0,(12,a0,a0)
         sub.b       d0,(12,a0,a0)
         sub.w       d0,(12,a0,a0)
         sub.l       d0,(12,a0,a0)
         sub         d0,$4000
         sub.b       d0,$4000
         sub.w       d0,$4000
         sub.l       d0,$4000
         sub         d0,$4000.W
         sub.b       d0,$4000.W
         sub.w       d0,$4000.W
         sub.l       d0,$4000.W
         sub         d0,$4000.L
         sub.b       d0,$4000.L
         sub.w       d0,$4000.L
         sub.l       d0,$4000.L

* M68kMnemonic{sub, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         sub         #42.L,d0
         sub.b       #42.L,d0
         sub.w       #42.L,d0
         sub.l       #42.L,d0
         sub         #42.L,(a0)
         sub.b       #42.L,(a0)
         sub.w       #42.L,(a0)
         sub.l       #42.L,(a0)
         sub         #42.L,(a0)+
         sub.b       #42.L,(a0)+
         sub.w       #42.L,(a0)+
         sub.l       #42.L,(a0)+
         sub         #42.L,-(a0)
         sub.b       #42.L,-(a0)
         sub.w       #42.L,-(a0)
         sub.l       #42.L,-(a0)
         sub         #42.L,42(a0)
         sub.b       #42.L,42(a0)
         sub.w       #42.L,42(a0)
         sub.l       #42.L,42(a0)
         sub         #42.L,(-42,a0)
         sub.b       #42.L,(-42,a0)
         sub.w       #42.L,(-42,a0)
         sub.l       #42.L,(-42,a0)
         sub         #42.L,12(a0,d0)
         sub.b       #42.L,12(a0,d0)
         sub.w       #42.L,12(a0,d0)
         sub.l       #42.L,12(a0,d0)
         sub         #42.L,(12,a0,a0)
         sub.b       #42.L,(12,a0,a0)
         sub.w       #42.L,(12,a0,a0)
         sub.l       #42.L,(12,a0,a0)
         sub         #42.L,$4000
         sub.b       #42.L,$4000
         sub.w       #42.L,$4000
         sub.l       #42.L,$4000
         sub         #42.L,$4000.W
         sub.b       #42.L,$4000.W
         sub.w       #42.L,$4000.W
         sub.l       #42.L,$4000.W
         sub         #42.L,$4000.L
         sub.b       #42.L,$4000.L
         sub.w       #42.L,$4000.L
         sub.l       #42.L,$4000.L

* M68kMnemonic{sub, DATA, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         sub         d0,d0
         sub.b       d0,d0
         sub.w       d0,d0
         sub.l       d0,d0
         sub         (a0),d0
         sub.b       (a0),d0
         sub.w       (a0),d0
         sub.l       (a0),d0
         sub         (a0)+,d0
         sub.b       (a0)+,d0
         sub.w       (a0)+,d0
         sub.l       (a0)+,d0
         sub         -(a0),d0
         sub.b       -(a0),d0
         sub.w       -(a0),d0
         sub.l       -(a0),d0
         sub         42(a0),d0
         sub.b       42(a0),d0
         sub.w       42(a0),d0
         sub.l       42(a0),d0
         sub         (-42,a0),d0
         sub.b       (-42,a0),d0
         sub.w       (-42,a0),d0
         sub.l       (-42,a0),d0
         sub         12(a0,d0),d0
         sub.b       12(a0,d0),d0
         sub.w       12(a0,d0),d0
         sub.l       12(a0,d0),d0
         sub         (12,a0,a0),d0
         sub.b       (12,a0,a0),d0
         sub.w       (12,a0,a0),d0
         sub.l       (12,a0,a0),d0
         sub         $4000,d0
         sub.b       $4000,d0
         sub.w       $4000,d0
         sub.l       $4000,d0
         sub         $4000.W,d0
         sub.b       $4000.W,d0
         sub.w       $4000.W,d0
         sub.l       $4000.W,d0
         sub         $4000.L,d0
         sub.b       $4000.L,d0
         sub.w       $4000.L,d0
         sub.l       $4000.L,d0
         sub         (PC),d0
         sub.b       (PC),d0
         sub.w       (PC),d0
         sub.l       (PC),d0
         sub         66(PC),d0
         sub.b       66(PC),d0
         sub.w       66(PC),d0
         sub.l       66(PC),d0
         sub         (-66,PC),d0
         sub.b       (-66,PC),d0
         sub.w       (-66,PC),d0
         sub.l       (-66,PC),d0
         sub         66(PC,d0),d0
         sub.b       66(PC,d0),d0
         sub.w       66(PC,d0),d0
         sub.l       66(PC,d0),d0
         sub         (66,PC,a0),d0
         sub.b       (66,PC,a0),d0
         sub.w       (66,PC,a0),d0
         sub.l       (66,PC,a0),d0

* M68kMnemonic{sub, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family, C****}
         sub         d0,a0
         sub.w       d0,a0
         sub.l       d0,a0
         sub         a0,a0
         sub.w       a0,a0
         sub.l       a0,a0
         sub         (a0),a0
         sub.w       (a0),a0
         sub.l       (a0),a0
         sub         (a0)+,a0
         sub.w       (a0)+,a0
         sub.l       (a0)+,a0
         sub         -(a0),a0
         sub.w       -(a0),a0
         sub.l       -(a0),a0
         sub         42(a0),a0
         sub.w       42(a0),a0
         sub.l       42(a0),a0
         sub         (-42,a0),a0
         sub.w       (-42,a0),a0
         sub.l       (-42,a0),a0
         sub         12(a0,d0),a0
         sub.w       12(a0,d0),a0
         sub.l       12(a0,d0),a0
         sub         (12,a0,a0),a0
         sub.w       (12,a0,a0),a0
         sub.l       (12,a0,a0),a0
         sub         $4000,a0
         sub.w       $4000,a0
         sub.l       $4000,a0
         sub         $4000.W,a0
         sub.w       $4000.W,a0
         sub.l       $4000.W,a0
         sub         $4000.L,a0
         sub.w       $4000.L,a0
         sub.l       $4000.L,a0
         sub         (PC),a0
         sub.w       (PC),a0
         sub.l       (PC),a0
         sub         66(PC),a0
         sub.w       66(PC),a0
         sub.l       66(PC),a0
         sub         (-66,PC),a0
         sub.w       (-66,PC),a0
         sub.l       (-66,PC),a0
         sub         66(PC,d0),a0
         sub.w       66(PC,d0),a0
         sub.l       66(PC,d0),a0
         sub         (66,PC,a0),a0
         sub.w       (66,PC,a0),a0
         sub.l       (66,PC,a0),a0
         sub         #42.L,a0
         sub.w       #42.L,a0
         sub.l       #42.L,a0


********************************************************************************

* M68kMnemonic{suba, ALL, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family}
         suba        d0,a0
         suba.w      d0,a0
         suba.l      d0,a0
         suba        a0,a0
         suba.w      a0,a0
         suba.l      a0,a0
         suba        (a0),a0
         suba.w      (a0),a0
         suba.l      (a0),a0
         suba        (a0)+,a0
         suba.w      (a0)+,a0
         suba.l      (a0)+,a0
         suba        -(a0),a0
         suba.w      -(a0),a0
         suba.l      -(a0),a0
         suba        42(a0),a0
         suba.w      42(a0),a0
         suba.l      42(a0),a0
         suba        (-42,a0),a0
         suba.w      (-42,a0),a0
         suba.l      (-42,a0),a0
         suba        12(a0,d0),a0
         suba.w      12(a0,d0),a0
         suba.l      12(a0,d0),a0
         suba        (12,a0,a0),a0
         suba.w      (12,a0,a0),a0
         suba.l      (12,a0,a0),a0
         suba        $4000,a0
         suba.w      $4000,a0
         suba.l      $4000,a0
         suba        $4000.W,a0
         suba.w      $4000.W,a0
         suba.l      $4000.W,a0
         suba        $4000.L,a0
         suba.w      $4000.L,a0
         suba.l      $4000.L,a0
         suba        (PC),a0
         suba.w      (PC),a0
         suba.l      (PC),a0
         suba        66(PC),a0
         suba.w      66(PC),a0
         suba.l      66(PC),a0
         suba        (-66,PC),a0
         suba.w      (-66,PC),a0
         suba.l      (-66,PC),a0
         suba        66(PC,d0),a0
         suba.w      66(PC,d0),a0
         suba.l      66(PC,d0),a0
         suba        (66,PC,a0),a0
         suba.w      (66,PC,a0),a0
         suba.l      (66,PC,a0),a0
         suba        #42.L,a0
         suba.w      #42.L,a0
         suba.l      #42.L,a0


********************************************************************************

* M68kMnemonic{subi, IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         subi        #42.L,d0
         subi.b      #42.L,d0
         subi.w      #42.L,d0
         subi.l      #42.L,d0
         subi        #42.L,(a0)
         subi.b      #42.L,(a0)
         subi.w      #42.L,(a0)
         subi.l      #42.L,(a0)
         subi        #42.L,(a0)+
         subi.b      #42.L,(a0)+
         subi.w      #42.L,(a0)+
         subi.l      #42.L,(a0)+
         subi        #42.L,-(a0)
         subi.b      #42.L,-(a0)
         subi.w      #42.L,-(a0)
         subi.l      #42.L,-(a0)
         subi        #42.L,42(a0)
         subi.b      #42.L,42(a0)
         subi.w      #42.L,42(a0)
         subi.l      #42.L,42(a0)
         subi        #42.L,(-42,a0)
         subi.b      #42.L,(-42,a0)
         subi.w      #42.L,(-42,a0)
         subi.l      #42.L,(-42,a0)
         subi        #42.L,12(a0,d0)
         subi.b      #42.L,12(a0,d0)
         subi.w      #42.L,12(a0,d0)
         subi.l      #42.L,12(a0,d0)
         subi        #42.L,(12,a0,a0)
         subi.b      #42.L,(12,a0,a0)
         subi.w      #42.L,(12,a0,a0)
         subi.l      #42.L,(12,a0,a0)
         subi        #42.L,$4000
         subi.b      #42.L,$4000
         subi.w      #42.L,$4000
         subi.l      #42.L,$4000
         subi        #42.L,$4000.W
         subi.b      #42.L,$4000.W
         subi.w      #42.L,$4000.W
         subi.l      #42.L,$4000.W
         subi        #42.L,$4000.L
         subi.b      #42.L,$4000.L
         subi.w      #42.L,$4000.L
         subi.l      #42.L,$4000.L


********************************************************************************

* M68kMnemonic{subq, QUICK_IMMEDIATE, ADDRESS_REGISTER, [WORD, LONGWORD], MC68000 Family, C****}
         subq        #1,a0
         subq.w      #1,a0
         subq.l      #1,a0

* M68kMnemonic{subq, QUICK_IMMEDIATE, ALTERABLE_DATA, [BYTE, WORD, LONGWORD], MC68000 Family, C****}
         subq        #1,d0
         subq.b      #1,d0
         subq.w      #1,d0
         subq.l      #1,d0
         subq        #1,(a0)
         subq.b      #1,(a0)
         subq.w      #1,(a0)
         subq.l      #1,(a0)
         subq        #1,(a0)+
         subq.b      #1,(a0)+
         subq.w      #1,(a0)+
         subq.l      #1,(a0)+
         subq        #1,-(a0)
         subq.b      #1,-(a0)
         subq.w      #1,-(a0)
         subq.l      #1,-(a0)
         subq        #1,42(a0)
         subq.b      #1,42(a0)
         subq.w      #1,42(a0)
         subq.l      #1,42(a0)
         subq        #1,(-42,a0)
         subq.b      #1,(-42,a0)
         subq.w      #1,(-42,a0)
         subq.l      #1,(-42,a0)
         subq        #1,12(a0,d0)
         subq.b      #1,12(a0,d0)
         subq.w      #1,12(a0,d0)
         subq.l      #1,12(a0,d0)
         subq        #1,(12,a0,a0)
         subq.b      #1,(12,a0,a0)
         subq.w      #1,(12,a0,a0)
         subq.l      #1,(12,a0,a0)
         subq        #1,$4000
         subq.b      #1,$4000
         subq.w      #1,$4000
         subq.l      #1,$4000
         subq        #1,$4000.W
         subq.b      #1,$4000.W
         subq.w      #1,$4000.W
         subq.l      #1,$4000.W
         subq        #1,$4000.L
         subq.b      #1,$4000.L
         subq.w      #1,$4000.L
         subq.l      #1,$4000.L


********************************************************************************

* M68kMnemonic{subx, DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], MC68000 Family, C*A**, ?-?--}
         subx        d0,d0
         subx.b      d0,d0
         subx.w      d0,d0
         subx.l      d0,d0

* M68kMnemonic{subx, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, [BYTE, WORD, LONGWORD], MC68000 Family, C*A**, ?-?--}
         subx        -(a0),-(a0)
         subx.b      -(a0),-(a0)
         subx.w      -(a0),-(a0)
         subx.l      -(a0),-(a0)


********************************************************************************

* M68kMnemonic{svc, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, ---?-}
         svc         d0
         svc.b       d0
         svc         (a0)
         svc.b       (a0)
         svc         (a0)+
         svc.b       (a0)+
         svc         -(a0)
         svc.b       -(a0)
         svc         42(a0)
         svc.b       42(a0)
         svc         (-42,a0)
         svc.b       (-42,a0)
         svc         12(a0,d0)
         svc.b       12(a0,d0)
         svc         (12,a0,a0)
         svc.b       (12,a0,a0)
         svc         $4000
         svc.b       $4000
         svc         $4000.W
         svc.b       $4000.W
         svc         $4000.L
         svc.b       $4000.L


********************************************************************************

* M68kMnemonic{svs, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, ---?-}
         svs         d0
         svs.b       d0
         svs         (a0)
         svs.b       (a0)
         svs         (a0)+
         svs.b       (a0)+
         svs         -(a0)
         svs.b       -(a0)
         svs         42(a0)
         svs.b       42(a0)
         svs         (-42,a0)
         svs.b       (-42,a0)
         svs         12(a0,d0)
         svs.b       12(a0,d0)
         svs         (12,a0,a0)
         svs.b       (12,a0,a0)
         svs         $4000
         svs.b       $4000
         svs         $4000.W
         svs.b       $4000.W
         svs         $4000.L
         svs.b       $4000.L


********************************************************************************

* M68kMnemonic{swap, DATA_REGISTER, NONE, [WORD], MC68000 Family, -**00}
         swap        d0
         swap.w      d0


********************************************************************************

* M68kMnemonic{tas, ALTERABLE_DATA, NONE, [BYTE], MC68000 Family, -**00}
         tas         d0
         tas.b       d0
         tas         (a0)
         tas.b       (a0)
         tas         (a0)+
         tas.b       (a0)+
         tas         -(a0)
         tas.b       -(a0)
         tas         42(a0)
         tas.b       42(a0)
         tas         (-42,a0)
         tas.b       (-42,a0)
         tas         12(a0,d0)
         tas.b       12(a0,d0)
         tas         (12,a0,a0)
         tas.b       (12,a0,a0)
         tas         $4000
         tas.b       $4000
         tas         $4000.W
         tas.b       $4000.W
         tas         $4000.L
         tas.b       $4000.L


********************************************************************************

* M68kMnemonic{tbls, DOUBLE_DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tbls        d0:d1,d0
         tbls.b      d0:d1,d0
         tbls.w      d0:d1,d0
         tbls.l      d0:d1,d0

* M68kMnemonic{tbls, CONTROL, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tbls        (a0),d0
         tbls.b      (a0),d0
         tbls.w      (a0),d0
         tbls.l      (a0),d0
         tbls        42(a0),d0
         tbls.b      42(a0),d0
         tbls.w      42(a0),d0
         tbls.l      42(a0),d0
         tbls        (-42,a0),d0
         tbls.b      (-42,a0),d0
         tbls.w      (-42,a0),d0
         tbls.l      (-42,a0),d0
         tbls        12(a0,d0),d0
         tbls.b      12(a0,d0),d0
         tbls.w      12(a0,d0),d0
         tbls.l      12(a0,d0),d0
         tbls        (12,a0,a0),d0
         tbls.b      (12,a0,a0),d0
         tbls.w      (12,a0,a0),d0
         tbls.l      (12,a0,a0),d0
         tbls        $4000,d0
         tbls.b      $4000,d0
         tbls.w      $4000,d0
         tbls.l      $4000,d0
         tbls        $4000.W,d0
         tbls.b      $4000.W,d0
         tbls.w      $4000.W,d0
         tbls.l      $4000.W,d0
         tbls        $4000.L,d0
         tbls.b      $4000.L,d0
         tbls.w      $4000.L,d0
         tbls.l      $4000.L,d0
         tbls        (PC),d0
         tbls.b      (PC),d0
         tbls.w      (PC),d0
         tbls.l      (PC),d0
         tbls        66(PC),d0
         tbls.b      66(PC),d0
         tbls.w      66(PC),d0
         tbls.l      66(PC),d0
         tbls        (-66,PC),d0
         tbls.b      (-66,PC),d0
         tbls.w      (-66,PC),d0
         tbls.l      (-66,PC),d0
         tbls        66(PC,d0),d0
         tbls.b      66(PC,d0),d0
         tbls.w      66(PC,d0),d0
         tbls.l      66(PC,d0),d0
         tbls        (66,PC,a0),d0
         tbls.b      (66,PC,a0),d0
         tbls.w      (66,PC,a0),d0
         tbls.l      (66,PC,a0),d0


********************************************************************************

* M68kMnemonic{tblsn, DOUBLE_DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tblsn       d0:d1,d0
         tblsn.b     d0:d1,d0
         tblsn.w     d0:d1,d0
         tblsn.l     d0:d1,d0

* M68kMnemonic{tblsn, CONTROL, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tblsn       (a0),d0
         tblsn.b     (a0),d0
         tblsn.w     (a0),d0
         tblsn.l     (a0),d0
         tblsn       42(a0),d0
         tblsn.b     42(a0),d0
         tblsn.w     42(a0),d0
         tblsn.l     42(a0),d0
         tblsn       (-42,a0),d0
         tblsn.b     (-42,a0),d0
         tblsn.w     (-42,a0),d0
         tblsn.l     (-42,a0),d0
         tblsn       12(a0,d0),d0
         tblsn.b     12(a0,d0),d0
         tblsn.w     12(a0,d0),d0
         tblsn.l     12(a0,d0),d0
         tblsn       (12,a0,a0),d0
         tblsn.b     (12,a0,a0),d0
         tblsn.w     (12,a0,a0),d0
         tblsn.l     (12,a0,a0),d0
         tblsn       $4000,d0
         tblsn.b     $4000,d0
         tblsn.w     $4000,d0
         tblsn.l     $4000,d0
         tblsn       $4000.W,d0
         tblsn.b     $4000.W,d0
         tblsn.w     $4000.W,d0
         tblsn.l     $4000.W,d0
         tblsn       $4000.L,d0
         tblsn.b     $4000.L,d0
         tblsn.w     $4000.L,d0
         tblsn.l     $4000.L,d0
         tblsn       (PC),d0
         tblsn.b     (PC),d0
         tblsn.w     (PC),d0
         tblsn.l     (PC),d0
         tblsn       66(PC),d0
         tblsn.b     66(PC),d0
         tblsn.w     66(PC),d0
         tblsn.l     66(PC),d0
         tblsn       (-66,PC),d0
         tblsn.b     (-66,PC),d0
         tblsn.w     (-66,PC),d0
         tblsn.l     (-66,PC),d0
         tblsn       66(PC,d0),d0
         tblsn.b     66(PC,d0),d0
         tblsn.w     66(PC,d0),d0
         tblsn.l     66(PC,d0),d0
         tblsn       (66,PC,a0),d0
         tblsn.b     (66,PC,a0),d0
         tblsn.w     (66,PC,a0),d0
         tblsn.l     (66,PC,a0),d0


********************************************************************************

* M68kMnemonic{tblu, DOUBLE_DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tblu        d0:d1,d0
         tblu.b      d0:d1,d0
         tblu.w      d0:d1,d0
         tblu.l      d0:d1,d0

* M68kMnemonic{tblu, CONTROL, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tblu        (a0),d0
         tblu.b      (a0),d0
         tblu.w      (a0),d0
         tblu.l      (a0),d0
         tblu        42(a0),d0
         tblu.b      42(a0),d0
         tblu.w      42(a0),d0
         tblu.l      42(a0),d0
         tblu        (-42,a0),d0
         tblu.b      (-42,a0),d0
         tblu.w      (-42,a0),d0
         tblu.l      (-42,a0),d0
         tblu        12(a0,d0),d0
         tblu.b      12(a0,d0),d0
         tblu.w      12(a0,d0),d0
         tblu.l      12(a0,d0),d0
         tblu        (12,a0,a0),d0
         tblu.b      (12,a0,a0),d0
         tblu.w      (12,a0,a0),d0
         tblu.l      (12,a0,a0),d0
         tblu        $4000,d0
         tblu.b      $4000,d0
         tblu.w      $4000,d0
         tblu.l      $4000,d0
         tblu        $4000.W,d0
         tblu.b      $4000.W,d0
         tblu.w      $4000.W,d0
         tblu.l      $4000.W,d0
         tblu        $4000.L,d0
         tblu.b      $4000.L,d0
         tblu.w      $4000.L,d0
         tblu.l      $4000.L,d0
         tblu        (PC),d0
         tblu.b      (PC),d0
         tblu.w      (PC),d0
         tblu.l      (PC),d0
         tblu        66(PC),d0
         tblu.b      66(PC),d0
         tblu.w      66(PC),d0
         tblu.l      66(PC),d0
         tblu        (-66,PC),d0
         tblu.b      (-66,PC),d0
         tblu.w      (-66,PC),d0
         tblu.l      (-66,PC),d0
         tblu        66(PC,d0),d0
         tblu.b      66(PC,d0),d0
         tblu.w      66(PC,d0),d0
         tblu.l      66(PC,d0),d0
         tblu        (66,PC,a0),d0
         tblu.b      (66,PC,a0),d0
         tblu.w      (66,PC,a0),d0
         tblu.l      (66,PC,a0),d0


********************************************************************************

* M68kMnemonic{tblun, DOUBLE_DATA_REGISTER, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tblun       d0:d1,d0
         tblun.b     d0:d1,d0
         tblun.w     d0:d1,d0
         tblun.l     d0:d1,d0

* M68kMnemonic{tblun, CONTROL, DATA_REGISTER, [BYTE, WORD, LONGWORD], [CPU32], -***0}
         tblun       (a0),d0
         tblun.b     (a0),d0
         tblun.w     (a0),d0
         tblun.l     (a0),d0
         tblun       42(a0),d0
         tblun.b     42(a0),d0
         tblun.w     42(a0),d0
         tblun.l     42(a0),d0
         tblun       (-42,a0),d0
         tblun.b     (-42,a0),d0
         tblun.w     (-42,a0),d0
         tblun.l     (-42,a0),d0
         tblun       12(a0,d0),d0
         tblun.b     12(a0,d0),d0
         tblun.w     12(a0,d0),d0
         tblun.l     12(a0,d0),d0
         tblun       (12,a0,a0),d0
         tblun.b     (12,a0,a0),d0
         tblun.w     (12,a0,a0),d0
         tblun.l     (12,a0,a0),d0
         tblun       $4000,d0
         tblun.b     $4000,d0
         tblun.w     $4000,d0
         tblun.l     $4000,d0
         tblun       $4000.W,d0
         tblun.b     $4000.W,d0
         tblun.w     $4000.W,d0
         tblun.l     $4000.W,d0
         tblun       $4000.L,d0
         tblun.b     $4000.L,d0
         tblun.w     $4000.L,d0
         tblun.l     $4000.L,d0
         tblun       (PC),d0
         tblun.b     (PC),d0
         tblun.w     (PC),d0
         tblun.l     (PC),d0
         tblun       66(PC),d0
         tblun.b     66(PC),d0
         tblun.w     66(PC),d0
         tblun.l     66(PC),d0
         tblun       (-66,PC),d0
         tblun.b     (-66,PC),d0
         tblun.w     (-66,PC),d0
         tblun.l     (-66,PC),d0
         tblun       66(PC,d0),d0
         tblun.b     66(PC,d0),d0
         tblun.w     66(PC,d0),d0
         tblun.l     66(PC,d0),d0
         tblun       (66,PC,a0),d0
         tblun.b     (66,PC,a0),d0
         tblun.w     (66,PC,a0),d0
         tblun.l     (66,PC,a0),d0


********************************************************************************

* M68kMnemonic{trap, QUICK_IMMEDIATE, NONE, [UNSIZED], MC68000 Family, TRAP}
         trap      #1


********************************************************************************

* M68kMnemonic{trapcc, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, ----?}
         trapcc

* M68kMnemonic{trapcc, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, ----?}
         trapcc.w    #42.L
         trapcc.l    #42.L


********************************************************************************

* M68kMnemonic{trapcs, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, ----?}
         trapcs

* M68kMnemonic{trapcs, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, ----?}
         trapcs.w    #42.L
         trapcs.l    #42.L


********************************************************************************

* M68kMnemonic{trapeq, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, --?--}
         trapeq

* M68kMnemonic{trapeq, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, --?--}
         trapeq.w    #42.L
         trapeq.l    #42.L


********************************************************************************

* M68kMnemonic{trapf, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP}
         trapf

* M68kMnemonic{trapf, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP}
         trapf.w     #42.L
         trapf.l     #42.L


********************************************************************************

* M68kMnemonic{trapge, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, -?-?-}
         trapge

* M68kMnemonic{trapge, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, -?-?-}
         trapge.w    #42.L
         trapge.l    #42.L


********************************************************************************

* M68kMnemonic{trapgt, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, -???-}
         trapgt

* M68kMnemonic{trapgt, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, -???-}
         trapgt.w    #42.L
         trapgt.l    #42.L


********************************************************************************

* M68kMnemonic{traphi, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, --?-?}
         traphi

* M68kMnemonic{traphi, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, --?-?}
         traphi.w    #42.L
         traphi.l    #42.L


********************************************************************************

* M68kMnemonic{traphs, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, ----?}
         traphs

* M68kMnemonic{traphs, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, ----?}
         traphs.w    #42.L
         traphs.l    #42.L


********************************************************************************

* M68kMnemonic{traple, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, -???-}
         traple

* M68kMnemonic{traple, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, -???-}
         traple.w    #42.L
         traple.l    #42.L


********************************************************************************

* M68kMnemonic{traplo, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, ----?}
         traplo

* M68kMnemonic{traplo, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, ----?}
         traplo.w    #42.L
         traplo.l    #42.L


********************************************************************************

* M68kMnemonic{trapls, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, --?-?}
         trapls

* M68kMnemonic{trapls, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, --?-?}
         trapls.w    #42.L
         trapls.l    #42.L


********************************************************************************

* M68kMnemonic{traplt, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, -?-?-}
         traplt

* M68kMnemonic{traplt, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, -?-?-}
         traplt.w    #42.L
         traplt.l    #42.L


********************************************************************************

* M68kMnemonic{trapmi, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, -?---}
         trapmi

* M68kMnemonic{trapmi, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, -?---}
         trapmi.w    #42.L
         trapmi.l    #42.L


********************************************************************************

* M68kMnemonic{trapne, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, --?--}
         trapne

* M68kMnemonic{trapne, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, --?--}
         trapne.w    #42.L
         trapne.l    #42.L


********************************************************************************

* M68kMnemonic{trappl, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, -?---}
         trappl

* M68kMnemonic{trappl, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, -?---}
         trappl.w    #42.L
         trappl.l    #42.L


********************************************************************************

* M68kMnemonic{trapt, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP}
         trapt

* M68kMnemonic{trapt, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP}
         trapt.w     #42.L
         trapt.l     #42.L


********************************************************************************

* M68kMnemonic{trapv, NONE, NONE, [UNSIZED], MC68000 Family, TRAP, ---?-}
         trapv


********************************************************************************

* M68kMnemonic{trapvc, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, ---?-}
         trapvc

* M68kMnemonic{trapvc, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, ---?-}
         trapvc.w    #42.L
         trapvc.l    #42.L


********************************************************************************

* M68kMnemonic{trapvs, NONE, NONE, [UNSIZED], MC68020+/CPU32, TRAP, ---?-}
         trapvs

* M68kMnemonic{trapvs, IMMEDIATE, NONE, [WORD, LONGWORD], MC68020+/CPU32, TRAP, ---?-}
         trapvs.w    #42.L
         trapvs.l    #42.L


********************************************************************************

* M68kMnemonic{tst, ADDRESS_REGISTER, NONE, [WORD, LONGWORD], MC68020+/CPU32, -**00}
         tst         a0
         tst.w       a0
         tst.l       a0

* M68kMnemonic{tst, ALTERABLE_DATA, NONE, [BYTE, WORD, LONGWORD], MC68000 Family, -**00}
         tst         d0
         tst.b       d0
         tst.w       d0
         tst.l       d0
         tst         (a0)
         tst.b       (a0)
         tst.w       (a0)
         tst.l       (a0)
         tst         (a0)+
         tst.b       (a0)+
         tst.w       (a0)+
         tst.l       (a0)+
         tst         -(a0)
         tst.b       -(a0)
         tst.w       -(a0)
         tst.l       -(a0)
         tst         42(a0)
         tst.b       42(a0)
         tst.w       42(a0)
         tst.l       42(a0)
         tst         (-42,a0)
         tst.b       (-42,a0)
         tst.w       (-42,a0)
         tst.l       (-42,a0)
         tst         12(a0,d0)
         tst.b       12(a0,d0)
         tst.w       12(a0,d0)
         tst.l       12(a0,d0)
         tst         (12,a0,a0)
         tst.b       (12,a0,a0)
         tst.w       (12,a0,a0)
         tst.l       (12,a0,a0)
         tst         $4000
         tst.b       $4000
         tst.w       $4000
         tst.l       $4000
         tst         $4000.W
         tst.b       $4000.W
         tst.w       $4000.W
         tst.l       $4000.W
         tst         $4000.L
         tst.b       $4000.L
         tst.w       $4000.L
         tst.l       $4000.L

* M68kMnemonic{tst, DATA, NONE, [BYTE, WORD, LONGWORD], MC68020+/CPU32, -**00}
         tst         (PC)
         tst.b       (PC)
         tst.w       (PC)
         tst.l       (PC)
         tst         66(PC)
         tst.b       66(PC)
         tst.w       66(PC)
         tst.l       66(PC)
         tst         (-66,PC)
         tst.b       (-66,PC)
         tst.w       (-66,PC)
         tst.l       (-66,PC)
         tst         66(PC,d0)
         tst.b       66(PC,d0)
         tst.w       66(PC,d0)
         tst.l       66(PC,d0)
         tst         (66,PC,a0)
         tst.b       (66,PC,a0)
         tst.w       (66,PC,a0)
         tst.l       (66,PC,a0)
         tst         #42.L
         tst.b       #42.L
         tst.w       #42.L
         tst.l       #42.L


********************************************************************************

* M68kMnemonic{unlk, ADDRESS_REGISTER, NONE, [UNSIZED], MC68000 Family}
         unlk      a0


********************************************************************************

* M68kMnemonic{unpk, DATA_REGISTER, DATA_REGISTER, QUICK_IMMEDIATE, [UNSIZED], MC68020+}
         unpk      d0,d0,#1

* M68kMnemonic{unpk, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, ADDRESS_REGISTER_INDIRECT_PRE_DECREMENT, QUICK_IMMEDIATE, [UNSIZED], MC68020+}
         unpk      -(a0),-(a0),#1
* Instructions count: 171

* 0/6322
