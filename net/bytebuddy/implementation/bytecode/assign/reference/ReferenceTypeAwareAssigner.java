package net.bytebuddy.implementation.bytecode.assign.reference;

import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.assign.TypeCasting;

public enum ReferenceTypeAwareAssigner implements Assigner {
   private static final ReferenceTypeAwareAssigner[] $VALUES;
   INSTANCE;

   static {
      ReferenceTypeAwareAssigner var0 = new ReferenceTypeAwareAssigner("INSTANCE", 0);
      INSTANCE = var0;
      $VALUES = new ReferenceTypeAwareAssigner[]{var0};
   }

   public StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Assigner.Typing var3) {
      if (!var1.isPrimitive() && !var2.isPrimitive()) {
         if (var1.asErasure().isAssignableTo(var2.asErasure())) {
            return StackManipulation.Trivial.INSTANCE;
         } else {
            return (StackManipulation)(var3.isDynamic() ? TypeCasting.to(var2) : StackManipulation.Illegal.INSTANCE);
         }
      } else {
         Object var4;
         if (var1.equals(var2)) {
            var4 = StackManipulation.Trivial.INSTANCE;
         } else {
            var4 = StackManipulation.Illegal.INSTANCE;
         }

         return (StackManipulation)var4;
      }
   }
}
