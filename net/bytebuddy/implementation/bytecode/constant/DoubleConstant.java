package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum DoubleConstant implements StackManipulation {
   private static final DoubleConstant[] $VALUES;
   ONE;

   private static final StackManipulation.Size SIZE;
   ZERO;

   private final int opcode;

   static {
      DoubleConstant var0 = new DoubleConstant("ZERO", 0, 14);
      ZERO = var0;
      DoubleConstant var1 = new DoubleConstant("ONE", 1, 15);
      ONE = var1;
      $VALUES = new DoubleConstant[]{var0, var1};
      SIZE = StackSize.DOUBLE.toIncreasingSize();
   }

   private DoubleConstant(int var3) {
      this.opcode = var3;
   }

   public static StackManipulation forValue(double var0) {
      if (var0 == 0.0) {
         return ZERO;
      } else {
         return (StackManipulation)(var0 == 1.0 ? ONE : new ConstantPool(var0));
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
      private final double value;

      protected ConstantPool(double var1) {
         this.value = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitLdcInsn(this.value);
         return DoubleConstant.SIZE;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return Double.compare(this.value, ((ConstantPool)var1).value) == 0;
         }
      }

      public int hashCode() {
         int var1 = this.getClass().hashCode();
         long var2 = Double.doubleToLongBits(this.value);
         return var1 * 31 + (int)(var2 ^ var2 >>> 32);
      }
   }
}
