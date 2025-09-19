package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum NullConstant implements StackManipulation {
   private static final NullConstant[] $VALUES;
   INSTANCE;

   static {
      NullConstant var0 = new NullConstant("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new NullConstant[]{var0};
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(1);
      return new StackManipulation.Size(1, 1);
   }

   public boolean isValid() {
      return true;
   }
}
