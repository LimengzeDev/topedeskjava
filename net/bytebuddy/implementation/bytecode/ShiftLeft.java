package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum ShiftLeft implements StackManipulation {
   private static final ShiftLeft[] $VALUES;
   INTEGER,
   LONG;

   private final int opcode;
   private final StackSize stackSize;

   static {
      ShiftLeft var1 = new ShiftLeft("INTEGER", 0, 120, StackSize.SINGLE);
      INTEGER = var1;
      ShiftLeft var0 = new ShiftLeft("LONG", 1, 121, StackSize.DOUBLE);
      LONG = var0;
      $VALUES = new ShiftLeft[]{var1, var0};
   }

   private ShiftLeft(int var3, StackSize var4) {
      this.opcode = var3;
      this.stackSize = var4;
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(this.opcode);
      return this.stackSize.toDecreasingSize();
   }

   public boolean isValid() {
      return true;
   }
}
