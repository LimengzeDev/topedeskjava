package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Addition implements StackManipulation {
   private static final Addition[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG;

   private final int opcode;
   private final StackSize stackSize;

   static {
      Addition var3 = new Addition("INTEGER", 0, 96, StackSize.SINGLE);
      INTEGER = var3;
      Addition var2 = new Addition("LONG", 1, 97, StackSize.DOUBLE);
      LONG = var2;
      Addition var0 = new Addition("FLOAT", 2, 98, StackSize.SINGLE);
      FLOAT = var0;
      Addition var1 = new Addition("DOUBLE", 3, 99, StackSize.DOUBLE);
      DOUBLE = var1;
      $VALUES = new Addition[]{var3, var2, var0, var1};
   }

   private Addition(int var3, StackSize var4) {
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
