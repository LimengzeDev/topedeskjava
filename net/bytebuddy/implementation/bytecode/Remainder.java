package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Remainder implements StackManipulation {
   private static final Remainder[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG;

   private final int opcode;
   private final StackSize stackSize;

   static {
      Remainder var2 = new Remainder("INTEGER", 0, 112, StackSize.SINGLE);
      INTEGER = var2;
      Remainder var0 = new Remainder("LONG", 1, 113, StackSize.DOUBLE);
      LONG = var0;
      Remainder var3 = new Remainder("FLOAT", 2, 114, StackSize.SINGLE);
      FLOAT = var3;
      Remainder var1 = new Remainder("DOUBLE", 3, 115, StackSize.DOUBLE);
      DOUBLE = var1;
      $VALUES = new Remainder[]{var2, var0, var3, var1};
   }

   private Remainder(int var3, StackSize var4) {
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
