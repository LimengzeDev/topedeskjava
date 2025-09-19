package net.bytebuddy.implementation.bytecode.assign.primitive;

import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.jar.asm.MethodVisitor;

public enum PrimitiveBoxingDelegate {
   private static final PrimitiveBoxingDelegate[] $VALUES;
   BOOLEAN,
   BYTE,
   CHARACTER,
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG,
   SHORT;

   private final String boxingMethodDescriptor;
   private final String boxingMethodName;
   private final StackManipulation.Size size;
   private final TypeDescription wrapperType;

   static {
      PrimitiveBoxingDelegate var7 = new PrimitiveBoxingDelegate("BOOLEAN", 0, Boolean.class, StackSize.ZERO, "valueOf", "(Z)Ljava/lang/Boolean;");
      BOOLEAN = var7;
      PrimitiveBoxingDelegate var0 = new PrimitiveBoxingDelegate("BYTE", 1, Byte.class, StackSize.ZERO, "valueOf", "(B)Ljava/lang/Byte;");
      BYTE = var0;
      PrimitiveBoxingDelegate var1 = new PrimitiveBoxingDelegate("SHORT", 2, Short.class, StackSize.ZERO, "valueOf", "(S)Ljava/lang/Short;");
      SHORT = var1;
      PrimitiveBoxingDelegate var6 = new PrimitiveBoxingDelegate("CHARACTER", 3, Character.class, StackSize.ZERO, "valueOf", "(C)Ljava/lang/Character;");
      CHARACTER = var6;
      PrimitiveBoxingDelegate var5 = new PrimitiveBoxingDelegate("INTEGER", 4, Integer.class, StackSize.ZERO, "valueOf", "(I)Ljava/lang/Integer;");
      INTEGER = var5;
      PrimitiveBoxingDelegate var4 = new PrimitiveBoxingDelegate("LONG", 5, Long.class, StackSize.SINGLE, "valueOf", "(J)Ljava/lang/Long;");
      LONG = var4;
      PrimitiveBoxingDelegate var2 = new PrimitiveBoxingDelegate("FLOAT", 6, Float.class, StackSize.ZERO, "valueOf", "(F)Ljava/lang/Float;");
      FLOAT = var2;
      PrimitiveBoxingDelegate var3 = new PrimitiveBoxingDelegate("DOUBLE", 7, Double.class, StackSize.SINGLE, "valueOf", "(D)Ljava/lang/Double;");
      DOUBLE = var3;
      $VALUES = new PrimitiveBoxingDelegate[]{var7, var0, var1, var6, var5, var4, var2, var3};
   }

   private PrimitiveBoxingDelegate(Class var3, StackSize var4, String var5, String var6) {
      this.wrapperType = TypeDescription.ForLoadedType.of(var3);
      this.size = var4.toDecreasingSize();
      this.boxingMethodName = var5;
      this.boxingMethodDescriptor = var6;
   }

   public static PrimitiveBoxingDelegate forPrimitive(TypeDefinition var0) {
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
         var1.append("Not a non-void, primitive type: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public StackManipulation assignBoxedTo(TypeDescription.Generic var1, Assigner var2, Assigner.Typing var3) {
      return new BoxingStackManipulation(this, var2.assign(this.wrapperType.asGenericType(), var1, var3));
   }

   private class BoxingStackManipulation implements StackManipulation {
      private final StackManipulation stackManipulation;
      final PrimitiveBoxingDelegate this$0;

      public BoxingStackManipulation(PrimitiveBoxingDelegate var1, StackManipulation var2) {
         this.this$0 = var1;
         this.stackManipulation = var2;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         var1.visitMethodInsn(184, this.this$0.wrapperType.getInternalName(), this.this$0.boxingMethodName, this.this$0.boxingMethodDescriptor, false);
         return this.this$0.size.aggregate(this.stackManipulation.apply(var1, var2));
      }

      public boolean isValid() {
         return this.stackManipulation.isValid();
      }
   }
}
