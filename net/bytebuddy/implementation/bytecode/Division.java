package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Division implements StackManipulation {
   private static final Division[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG;

   private final int opcode;
   private final StackSize stackSize;

   static {
      Division var0 = new Division("INTEGER", 0, 108, StackSize.SINGLE);
      INTEGER = var0;
      Division var1 = new Division("LONG", 1, 109, StackSize.DOUBLE);
      LONG = var1;
      Division var2 = new Division("FLOAT", 2, 110, StackSize.SINGLE);
      FLOAT = var2;
      Division var3 = new Division("DOUBLE", 3, 111, StackSize.DOUBLE);
      DOUBLE = var3;
      $VALUES = new Division[]{var0, var1, var2, var3};
   }

   private Division(int var3, StackSize var4) {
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
