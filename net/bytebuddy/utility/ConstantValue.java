package net.bytebuddy.utility;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.enumeration.EnumerationDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.constant.ClassConstant;
import net.bytebuddy.implementation.bytecode.constant.IntegerConstant;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface ConstantValue {
   TypeDescription getTypeDescription();

   StackManipulation toStackManipulation();

   @HashCodeAndEqualsPlugin.Enhance
   public static class Simple implements ConstantValue {
      private final StackManipulation stackManipulation;
      private final TypeDescription typeDescription;

      protected Simple(StackManipulation var1, TypeDescription var2) {
         this.stackManipulation = var1;
         this.typeDescription = var2;
      }

      public static ConstantValue wrap(Object var0) {
         ConstantValue var1 = wrapOrNull(var0);
         if (var1 != null) {
            return var1;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Not a constant value: ");
            var2.append(var0);
            throw new IllegalArgumentException(var2.toString());
         }
      }

      @MaybeNull
      public static ConstantValue wrapOrNull(Object var0) {
         if (var0 instanceof ConstantValue) {
            return (ConstantValue)var0;
         } else if (var0 instanceof TypeDescription) {
            TypeDescription var4 = (TypeDescription)var0;
            if (var4.isPrimitive()) {
               var0 = new Simple(ClassConstant.of(var4), TypeDescription.ForLoadedType.of(Class.class));
            } else {
               var0 = JavaConstant.Simple.of(var4);
            }

            return (ConstantValue)var0;
         } else if (var0 instanceof EnumerationDescription) {
            EnumerationDescription var3 = (EnumerationDescription)var0;
            return new Simple(FieldAccess.forEnumeration(var3), var3.getEnumerationType());
         } else if (var0 instanceof Boolean) {
            return new Simple(IntegerConstant.forValue((Boolean)var0), TypeDescription.ForLoadedType.of(Boolean.TYPE));
         } else if (var0 instanceof Byte) {
            return new Simple(IntegerConstant.forValue((Byte)var0), TypeDescription.ForLoadedType.of(Byte.TYPE));
         } else if (var0 instanceof Short) {
            return new Simple(IntegerConstant.forValue((Short)var0), TypeDescription.ForLoadedType.of(Short.TYPE));
         } else if (var0 instanceof Character) {
            return new Simple(IntegerConstant.forValue((Character)var0), TypeDescription.ForLoadedType.of(Character.TYPE));
         } else if (var0 instanceof Class) {
            Class var2 = (Class)var0;
            if (var2.isPrimitive()) {
               var0 = new Simple(ClassConstant.of(TypeDescription.ForLoadedType.of(var2)), TypeDescription.ForLoadedType.of(Class.class));
            } else {
               var0 = JavaConstant.Simple.of(TypeDescription.ForLoadedType.of(var2));
            }

            return (ConstantValue)var0;
         } else if (var0 instanceof Enum) {
            Enum var1 = (Enum)var0;
            return new Simple(FieldAccess.forEnumeration(new EnumerationDescription.ForLoadedEnumeration(var1)), TypeDescription.ForLoadedType.of(var1.getDeclaringClass()));
         } else {
            return JavaConstant.Simple.ofLoadedOrNull(var0);
         }
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 == null) {
            return false;
         } else if (this.getClass() != var1.getClass()) {
            return false;
         } else {
            StackManipulation var2 = this.stackManipulation;
            Simple var3 = (Simple)var1;
            if (!var2.equals(var3.stackManipulation)) {
               return false;
            } else {
               return this.typeDescription.equals(var3.typeDescription);
            }
         }
      }

      public TypeDescription getTypeDescription() {
         return this.typeDescription;
      }

      public int hashCode() {
         return (this.getClass().hashCode() * 31 + this.stackManipulation.hashCode()) * 31 + this.typeDescription.hashCode();
      }

      public StackManipulation toStackManipulation() {
         return this.stackManipulation;
      }
   }
}
