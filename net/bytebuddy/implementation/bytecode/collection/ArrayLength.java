package net.bytebuddy.implementation.bytecode.collection;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum ArrayLength implements StackManipulation {
   private static final ArrayLength[] $VALUES;
   INSTANCE;

   static {
      ArrayLength var0 = new ArrayLength("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new ArrayLength[]{var0};
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(190);
      return StackManipulation.Size.ZERO;
   }

   public boolean isValid() {
      return true;
   }
}
