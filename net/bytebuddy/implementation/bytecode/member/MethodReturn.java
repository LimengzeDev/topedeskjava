package net.bytebuddy.implementation.bytecode.member;

import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum MethodReturn implements StackManipulation {
   private static final MethodReturn[] $VALUES;
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG,
   REFERENCE,
   VOID;

   private final int returnOpcode;
   private final StackManipulation.Size size;

   static {
      MethodReturn var0 = new MethodReturn("INTEGER", 0, 172, StackSize.SINGLE);
      INTEGER = var0;
      MethodReturn var1 = new MethodReturn("DOUBLE", 1, 175, StackSize.DOUBLE);
      DOUBLE = var1;
      MethodReturn var5 = new MethodReturn("FLOAT", 2, 174, StackSize.SINGLE);
      FLOAT = var5;
      MethodReturn var3 = new MethodReturn("LONG", 3, 173, StackSize.DOUBLE);
      LONG = var3;
      MethodReturn var2 = new MethodReturn("VOID", 4, 177, StackSize.ZERO);
      VOID = var2;
      MethodReturn var4 = new MethodReturn("REFERENCE", 5, 176, StackSize.SINGLE);
      REFERENCE = var4;
      $VALUES = new MethodReturn[]{var0, var1, var5, var3, var2, var4};
   }

   private MethodReturn(int var3, StackSize var4) {
      this.returnOpcode = var3;
      this.size = var4.toDecreasingSize();
   }

   public static StackManipulation of(TypeDefinition var0) {
      if (var0.isPrimitive()) {
         if (var0.represents(Long.TYPE)) {
            return LONG;
         } else if (var0.represents(Double.TYPE)) {
            return DOUBLE;
         } else if (var0.represents(Float.TYPE)) {
            return FLOAT;
         } else {
            return var0.represents(Void.TYPE) ? VOID : INTEGER;
         }
      } else {
         return REFERENCE;
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(this.returnOpcode);
      return this.size;
   }

   public boolean isValid() {
      return true;
   }
}
