package net.bytebuddy.implementation.bytecode;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum Throw implements StackManipulation {
   private static final Throw[] $VALUES;
   INSTANCE;

   static {
      Throw var0 = new Throw("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new Throw[]{var0};
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(191);
      return StackSize.SINGLE.toDecreasingSize();
   }

   public boolean isValid() {
      return true;
   }
}
