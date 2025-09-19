package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum LongConstant implements StackManipulation {
   private static final LongConstant[] $VALUES;
   ONE;

   private static final StackManipulation.Size SIZE;
   ZERO;

   private final int opcode;

   static {
      LongConstant var1 = new LongConstant("ZERO", 0, 9);
      ZERO = var1;
      LongConstant var0 = new LongConstant("ONE", 1, 10);
      ONE = var0;
      $VALUES = new LongConstant[]{var1, var0};
      SIZE = StackSize.DOUBLE.toIncreasingSize();
   }

   private LongConstant(int var3) {
      this.opcode = var3;
   }

   public static StackManipulation forValue(long var0) {
      if (var0 == 0L) {
         return ZERO;
      } else {
         return (StackManipulation)(var0 == 1L ? ONE : new ConstantPool(var0));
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
      private final long value;

      protected ConstantPool(long var1) {
         this.value = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitLdcInsn(this.value);
         return LongConstant.SIZE;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.value == ((ConstantPool)var1).value;
         }
      }

      public int hashCode() {
         int var1 = this.getClass().hashCode();
         long var2 = this.value;
         return var1 * 31 + (int)(var2 ^ var2 >>> 32);
      }
   }
}
