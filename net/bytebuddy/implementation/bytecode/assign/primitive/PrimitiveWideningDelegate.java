package net.bytebuddy.implementation.bytecode.assign.primitive;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum PrimitiveWideningDelegate {
   private static final PrimitiveWideningDelegate[] $VALUES;
   BOOLEAN,
   BYTE,
   CHARACTER,
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG,
   SHORT;

   private final StackManipulation toBooleanStackManipulation;
   private final StackManipulation toByteStackManipulation;
   private final StackManipulation toCharacterStackManipulation;
   private final StackManipulation toDoubleStackManipulation;
   private final StackManipulation toFloatStackManipulation;
   private final StackManipulation toIntegerStackManipulation;
   private final StackManipulation toLongStackManipulation;
   private final StackManipulation toShortStackManipulation;

   static {
      PrimitiveWideningDelegate var7 = new PrimitiveWideningDelegate("BOOLEAN", 0, StackManipulation.Trivial.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE);
      BOOLEAN = var7;
      PrimitiveWideningDelegate var0 = new PrimitiveWideningDelegate("BYTE", 1, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, StackManipulation.Trivial.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()));
      BYTE = var0;
      PrimitiveWideningDelegate var6 = new PrimitiveWideningDelegate("SHORT", 2, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), new WideningStackManipulation(135, StackSize.SINGLE.toIncreasingSize()));
      SHORT = var6;
      PrimitiveWideningDelegate var5 = new PrimitiveWideningDelegate("CHARACTER", 3, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, StackManipulation.Trivial.INSTANCE, new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), new WideningStackManipulation(135, StackSize.SINGLE.toIncreasingSize()));
      CHARACTER = var5;
      PrimitiveWideningDelegate var4 = new PrimitiveWideningDelegate("INTEGER", 4, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, new WideningStackManipulation(133, StackSize.SINGLE.toIncreasingSize()), new WideningStackManipulation(134, StackSize.ZERO.toIncreasingSize()), new WideningStackManipulation(135, StackSize.SINGLE.toIncreasingSize()));
      INTEGER = var4;
      PrimitiveWideningDelegate var2 = new PrimitiveWideningDelegate("LONG", 5, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, new WideningStackManipulation(137, StackSize.SINGLE.toDecreasingSize()), new WideningStackManipulation(138, StackSize.ZERO.toIncreasingSize()));
      LONG = var2;
      PrimitiveWideningDelegate var1 = new PrimitiveWideningDelegate("FLOAT", 6, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE, new WideningStackManipulation(141, StackSize.SINGLE.toIncreasingSize()));
      FLOAT = var1;
      PrimitiveWideningDelegate var3 = new PrimitiveWideningDelegate("DOUBLE", 7, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Illegal.INSTANCE, StackManipulation.Trivial.INSTANCE);
      DOUBLE = var3;
      $VALUES = new PrimitiveWideningDelegate[]{var7, var0, var6, var5, var4, var2, var1, var3};
   }

   private PrimitiveWideningDelegate(StackManipulation var3, StackManipulation var4, StackManipulation var5, StackManipulation var6, StackManipulation var7, StackManipulation var8, StackManipulation var9, StackManipulation var10) {
      this.toBooleanStackManipulation = var3;
      this.toByteStackManipulation = var4;
      this.toShortStackManipulation = var5;
      this.toCharacterStackManipulation = var6;
      this.toIntegerStackManipulation = var7;
      this.toLongStackManipulation = var8;
      this.toFloatStackManipulation = var9;
      this.toDoubleStackManipulation = var10;
   }

   public static PrimitiveWideningDelegate forPrimitive(TypeDefinition var0) {
      if (var0.represents(Boolean.TYPE)) {
         return BOOLEAN;
      } else if (var0.represents(Byte.TYPE)) {
         return BYTE;
      } else if (var0.represents(Short.TYPE)) {
         return SHORT;
      } else if (var0.represents(Character.TYPE)) {
         return CHARACTER;
      } else if (var0.represents(Integer.TYPE)) {
         return INTEGER;
      } else if (var0.represents(Long.TYPE)) {
         return LONG;
      } else if (var0.represents(Float.TYPE)) {
         return FLOAT;
      } else if (var0.represents(Double.TYPE)) {
         return DOUBLE;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Not a primitive, non-void type: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public StackManipulation widenTo(TypeDefinition var1) {
      if (var1.represents(Boolean.TYPE)) {
         return this.toBooleanStackManipulation;
      } else if (var1.represents(Byte.TYPE)) {
         return this.toByteStackManipulation;
      } else if (var1.represents(Short.TYPE)) {
         return this.toShortStackManipulation;
      } else if (var1.represents(Character.TYPE)) {
         return this.toCharacterStackManipulation;
      } else if (var1.represents(Integer.TYPE)) {
         return this.toIntegerStackManipulation;
      } else if (var1.represents(Long.TYPE)) {
         return this.toLongStackManipulation;
      } else if (var1.represents(Float.TYPE)) {
         return this.toFloatStackManipulation;
      } else if (var1.represents(Double.TYPE)) {
         return this.toDoubleStackManipulation;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Not a primitive non-void type: ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class WideningStackManipulation extends StackManipulation.AbstractBase {
      private final int conversionOpcode;
      private final StackManipulation.Size size;

      protected WideningStackManipulation(int var1, StackManipulation.Size var2) {
         this.conversionOpcode = var1;
         this.size = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitInsn(this.conversionOpcode);
         return this.size;
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            int var2 = this.conversionOpcode;
            WideningStackManipulation var3 = (WideningStackManipulation)var1;
            if (var2 != var3.conversionOpcode) {
               return false;
            } else {
               return this.size.equals(var3.size);
            }
         }
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.conversionOpcode) * 31 + this.size.hashCode();
      }
   }
}
