package net.bytebuddy.implementation.bytecode.constant;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum IntegerConstant implements StackManipulation {
   private static final IntegerConstant[] $VALUES;
   FIVE,
   FOUR,
   MINUS_ONE,
   ONE;

   private static final StackManipulation.Size SIZE;
   THREE,
   TWO,
   ZERO;

   private final int opcode;

   static {
      IntegerConstant var6 = new IntegerConstant("MINUS_ONE", 0, 2);
      MINUS_ONE = var6;
      IntegerConstant var2 = new IntegerConstant("ZERO", 1, 3);
      ZERO = var2;
      IntegerConstant var0 = new IntegerConstant("ONE", 2, 4);
      ONE = var0;
      IntegerConstant var3 = new IntegerConstant("TWO", 3, 5);
      TWO = var3;
      IntegerConstant var5 = new IntegerConstant("THREE", 4, 6);
      THREE = var5;
      IntegerConstant var4 = new IntegerConstant("FOUR", 5, 7);
      FOUR = var4;
      IntegerConstant var1 = new IntegerConstant("FIVE", 6, 8);
      FIVE = var1;
      $VALUES = new IntegerConstant[]{var6, var2, var0, var3, var5, var4, var1};
      SIZE = StackSize.SINGLE.toIncreasingSize();
   }

   private IntegerConstant(int var3) {
      this.opcode = var3;
   }

   public static StackManipulation forValue(int var0) {
      switch (var0) {
         case -1:
            return MINUS_ONE;
         case 0:
            return ZERO;
         case 1:
            return ONE;
         case 2:
            return TWO;
         case 3:
            return THREE;
         case 4:
            return FOUR;
         case 5:
            return FIVE;
         default:
            if (var0 >= -128 && var0 <= 127) {
               return new SingleBytePush((byte)var0);
            } else {
               return (StackManipulation)(var0 >= -32768 && var0 <= 32767 ? new TwoBytePush((short)var0) : new ConstantPool(var0));
            }
      }
   }

   public static StackManipulation forValue(boolean var0) {
      IntegerConstant var1;
      if (var0) {
         var1 = ONE;
      } else {
         var1 = ZERO;
      }

      return var1;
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
      private final int value;

      protected ConstantPool(int var1) {
         this.value = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitLdcInsn(this.value);
         return IntegerConstant.SIZE;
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
         return this.getClass().hashCode() * 31 + this.value;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class SingleBytePush extends StackManipulation.AbstractBase {
      private final byte value;

      protected SingleBytePush(byte var1) {
         this.value = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitIntInsn(16, this.value);
         return IntegerConstant.SIZE;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.value == ((SingleBytePush)var1).value;
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.value;
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class TwoBytePush extends StackManipulation.AbstractBase {
      private final short value;

      protected TwoBytePush(short var1) {
         this.value = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitIntInsn(17, this.value);
         return IntegerConstant.SIZE;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.value == ((TwoBytePush)var1).value;
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.value;
      }
   }
}
