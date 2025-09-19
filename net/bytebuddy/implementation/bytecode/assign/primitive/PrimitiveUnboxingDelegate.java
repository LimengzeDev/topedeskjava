package net.bytebuddy.implementation.bytecode.assign.primitive;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDefinition;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.StackSize;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public enum PrimitiveUnboxingDelegate implements StackManipulation {
   private static final PrimitiveUnboxingDelegate[] $VALUES;
   BOOLEAN,
   BYTE,
   CHARACTER,
   DOUBLE,
   FLOAT,
   INTEGER,
   LONG,
   SHORT;

   private final TypeDescription primitiveType;
   private final StackManipulation.Size size;
   private final String unboxingMethodDescriptor;
   private final String unboxingMethodName;
   private final TypeDescription wrapperType;

   static {
      PrimitiveUnboxingDelegate var7 = new PrimitiveUnboxingDelegate("BOOLEAN", 0, Boolean.class, Boolean.TYPE, StackSize.ZERO, "booleanValue", "()Z");
      BOOLEAN = var7;
      PrimitiveUnboxingDelegate var0 = new PrimitiveUnboxingDelegate("BYTE", 1, Byte.class, Byte.TYPE, StackSize.ZERO, "byteValue", "()B");
      BYTE = var0;
      PrimitiveUnboxingDelegate var1 = new PrimitiveUnboxingDelegate("SHORT", 2, Short.class, Short.TYPE, StackSize.ZERO, "shortValue", "()S");
      SHORT = var1;
      PrimitiveUnboxingDelegate var3 = new PrimitiveUnboxingDelegate("CHARACTER", 3, Character.class, Character.TYPE, StackSize.ZERO, "charValue", "()C");
      CHARACTER = var3;
      PrimitiveUnboxingDelegate var4 = new PrimitiveUnboxingDelegate("INTEGER", 4, Integer.class, Integer.TYPE, StackSize.ZERO, "intValue", "()I");
      INTEGER = var4;
      PrimitiveUnboxingDelegate var5 = new PrimitiveUnboxingDelegate("LONG", 5, Long.class, Long.TYPE, StackSize.SINGLE, "longValue", "()J");
      LONG = var5;
      PrimitiveUnboxingDelegate var6 = new PrimitiveUnboxingDelegate("FLOAT", 6, Float.class, Float.TYPE, StackSize.ZERO, "floatValue", "()F");
      FLOAT = var6;
      PrimitiveUnboxingDelegate var2 = new PrimitiveUnboxingDelegate("DOUBLE", 7, Double.class, Double.TYPE, StackSize.SINGLE, "doubleValue", "()D");
      DOUBLE = var2;
      $VALUES = new PrimitiveUnboxingDelegate[]{var7, var0, var1, var3, var4, var5, var6, var2};
   }

   private PrimitiveUnboxingDelegate(Class var3, Class var4, StackSize var5, String var6, String var7) {
      this.size = var5.toIncreasingSize();
      this.wrapperType = TypeDescription.ForLoadedType.of(var3);
      this.primitiveType = TypeDescription.ForLoadedType.of(var4);
      this.unboxingMethodName = var6;
      this.unboxingMethodDescriptor = var7;
   }

   public static PrimitiveUnboxingDelegate forPrimitive(TypeDefinition var0) {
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
         var1.append("Expected non-void primitive type instead of ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static UnboxingResponsible forReferenceType(TypeDefinition var0) {
      if (!var0.isPrimitive()) {
         if (var0.represents(Boolean.class)) {
            return PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.BOOLEAN;
         } else if (var0.represents(Byte.class)) {
            return PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.BYTE;
         } else if (var0.represents(Short.class)) {
            return PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.SHORT;
         } else if (var0.represents(Character.class)) {
            return PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.CHARACTER;
         } else if (var0.represents(Integer.class)) {
            return PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.INTEGER;
         } else if (var0.represents(Long.class)) {
            return PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.LONG;
         } else if (var0.represents(Float.class)) {
            return PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.FLOAT;
         } else {
            return (UnboxingResponsible)(var0.represents(Double.class) ? PrimitiveUnboxingDelegate.ExplicitlyTypedUnboxingResponsible.DOUBLE : new ImplicitlyTypedUnboxingResponsible(var0.asGenericType()));
         }
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Expected reference type instead of ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitMethodInsn(182, this.wrapperType.asErasure().getInternalName(), this.unboxingMethodName, this.unboxingMethodDescriptor, false);
      return this.size;
   }

   protected TypeDescription.Generic getWrapperType() {
      return this.wrapperType.asGenericType();
   }

   public boolean isValid() {
      return true;
   }

   protected static enum ExplicitlyTypedUnboxingResponsible implements UnboxingResponsible {
      private static final ExplicitlyTypedUnboxingResponsible[] $VALUES;
      BOOLEAN,
      BYTE,
      CHARACTER,
      DOUBLE,
      FLOAT,
      INTEGER,
      LONG,
      SHORT;

      private final PrimitiveUnboxingDelegate primitiveUnboxingDelegate;

      static {
         ExplicitlyTypedUnboxingResponsible var2 = new ExplicitlyTypedUnboxingResponsible("BOOLEAN", 0, PrimitiveUnboxingDelegate.BOOLEAN);
         BOOLEAN = var2;
         ExplicitlyTypedUnboxingResponsible var5 = new ExplicitlyTypedUnboxingResponsible("BYTE", 1, PrimitiveUnboxingDelegate.BYTE);
         BYTE = var5;
         ExplicitlyTypedUnboxingResponsible var3 = new ExplicitlyTypedUnboxingResponsible("SHORT", 2, PrimitiveUnboxingDelegate.SHORT);
         SHORT = var3;
         ExplicitlyTypedUnboxingResponsible var0 = new ExplicitlyTypedUnboxingResponsible("CHARACTER", 3, PrimitiveUnboxingDelegate.CHARACTER);
         CHARACTER = var0;
         ExplicitlyTypedUnboxingResponsible var6 = new ExplicitlyTypedUnboxingResponsible("INTEGER", 4, PrimitiveUnboxingDelegate.INTEGER);
         INTEGER = var6;
         ExplicitlyTypedUnboxingResponsible var4 = new ExplicitlyTypedUnboxingResponsible("LONG", 5, PrimitiveUnboxingDelegate.LONG);
         LONG = var4;
         ExplicitlyTypedUnboxingResponsible var7 = new ExplicitlyTypedUnboxingResponsible("FLOAT", 6, PrimitiveUnboxingDelegate.FLOAT);
         FLOAT = var7;
         ExplicitlyTypedUnboxingResponsible var1 = new ExplicitlyTypedUnboxingResponsible("DOUBLE", 7, PrimitiveUnboxingDelegate.DOUBLE);
         DOUBLE = var1;
         $VALUES = new ExplicitlyTypedUnboxingResponsible[]{var2, var5, var3, var0, var6, var4, var7, var1};
      }

      private ExplicitlyTypedUnboxingResponsible(PrimitiveUnboxingDelegate var3) {
         this.primitiveUnboxingDelegate = var3;
      }

      public StackManipulation assignUnboxedTo(TypeDescription.Generic var1, Assigner var2, Assigner.Typing var3) {
         PrimitiveUnboxingDelegate var4 = this.primitiveUnboxingDelegate;
         return new StackManipulation.Compound(new StackManipulation[]{var4, PrimitiveWideningDelegate.forPrimitive(var4.primitiveType).widenTo(var1)});
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class ImplicitlyTypedUnboxingResponsible implements UnboxingResponsible {
      private final TypeDescription.Generic originalType;

      protected ImplicitlyTypedUnboxingResponsible(TypeDescription.Generic var1) {
         this.originalType = var1;
      }

      public StackManipulation assignUnboxedTo(TypeDescription.Generic var1, Assigner var2, Assigner.Typing var3) {
         PrimitiveUnboxingDelegate var4 = PrimitiveUnboxingDelegate.forPrimitive(var1);
         return new StackManipulation.Compound(new StackManipulation[]{var2.assign(this.originalType, var4.getWrapperType(), var3), var4});
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            return this.originalType.equals(((ImplicitlyTypedUnboxingResponsible)var1).originalType);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.originalType.hashCode();
      }
   }

   public interface UnboxingResponsible {
      StackManipulation assignUnboxedTo(TypeDescription.Generic var1, Assigner var2, Assigner.Typing var3);
   }
}
