package net.bytebuddy.implementation.bytecode.assign.primitive;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class PrimitiveTypeAwareAssigner implements Assigner {
   private final Assigner referenceTypeAwareAssigner;

   public PrimitiveTypeAwareAssigner(Assigner var1) {
      this.referenceTypeAwareAssigner = var1;
   }

   public StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Assigner.Typing var3) {
      if (var1.isPrimitive() && var2.isPrimitive()) {
         return PrimitiveWideningDelegate.forPrimitive(var1).widenTo(var2);
      } else if (var1.isPrimitive()) {
         return PrimitiveBoxingDelegate.forPrimitive(var1).assignBoxedTo(var2, this.referenceTypeAwareAssigner, var3);
      } else {
         return var2.isPrimitive() ? PrimitiveUnboxingDelegate.forReferenceType(var1).assignUnboxedTo(var2, this.referenceTypeAwareAssigner, var3) : this.referenceTypeAwareAssigner.assign(var1, var2, var3);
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
         return this.referenceTypeAwareAssigner.equals(((PrimitiveTypeAwareAssigner)var1).referenceTypeAwareAssigner);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.referenceTypeAwareAssigner.hashCode();
   }
}
