package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum FloatConstant implements StackManipulation {
   private static final FloatConstant[] $VALUES;
   ONE;

   private static final StackManipulation.Size SIZE;
   TWO,
   ZERO;

   private final int opcode;

   static {
      FloatConstant var1 = new FloatConstant("ZERO", 0, 11);
      ZERO = var1;
      FloatConstant var0 = new FloatConstant("ONE", 1, 12);
      ONE = var0;
      FloatConstant var2 = new FloatConstant("TWO", 2, 13);
      TWO = var2;
      $VALUES = new FloatConstant[]{var1, var0, var2};
      SIZE = StackSize.SINGLE.toIncreasingSize();
   }

   private FloatConstant(int var3) {
      this.opcode = var3;
   }

   public static StackManipulation forValue(float var0) {
      if (var0 == 0.0F) {
         return ZERO;
      } else if (var0 == 1.0F) {
         return ONE;
      } else {
         return (StackManipulation)(var0 == 2.0F ? TWO : new ConstantPool(var0));
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitInsn(this.opcode);
      return SIZE;
   }

   public boolean isValid() {
      return true;
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ConstantPool extends StackManipulation.AbstractBase {
      private final float value;

      protected ConstantPool(float var1) {
         this.value = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitLdcInsn(this.value);
         return FloatConstant.SIZE;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return Float.compare(this.value, ((ConstantPool)var1).value) == 0;
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + Float.floatToIntBits(this.value);
      }
   }
}
