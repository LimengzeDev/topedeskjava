package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Multiplication implements StackManipulation {
   private static final Multiplication[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG;

   private final int opcode;
   private final StackSize stackSize;

   static {
      Multiplication var3 = new Multiplication("INTEGER", 0, 104, StackSize.SINGLE);
      INTEGER = var3;
      Multiplication var1 = new Multiplication("LONG", 1, 105, StackSize.DOUBLE);
      LONG = var1;
      Multiplication var0 = new Multiplication("FLOAT", 2, 106, StackSize.SINGLE);
      FLOAT = var0;
      Multiplication var2 = new Multiplication("DOUBLE", 3, 107, StackSize.DOUBLE);
      DOUBLE = var2;
      $VALUES = new Multiplication[]{var3, var1, var0, var2};
   }

   private Multiplication(int var3, StackSize var4) {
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
