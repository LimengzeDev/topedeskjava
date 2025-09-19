package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Subtraction implements StackManipulation {
   private static final Subtraction[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG;

   private final int opcode;
   private final StackSize stackSize;

   static {
      Subtraction var1 = new Subtraction("INTEGER", 0, 100, StackSize.SINGLE);
      INTEGER = var1;
      Subtraction var2 = new Subtraction("LONG", 1, 101, StackSize.DOUBLE);
      LONG = var2;
      Subtraction var3 = new Subtraction("FLOAT", 2, 102, StackSize.SINGLE);
      FLOAT = var3;
      Subtraction var0 = new Subtraction("DOUBLE", 3, 103, StackSize.DOUBLE);
      DOUBLE = var0;
      $VALUES = new Subtraction[]{var1, var2, var3, var0};
   }

   private Subtraction(int var3, StackSize var4) {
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
