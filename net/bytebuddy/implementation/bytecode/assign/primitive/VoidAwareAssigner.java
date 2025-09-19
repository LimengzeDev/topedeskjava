package net.bytebuddy.implementation.bytecode.assign.primitive;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.bytecode.Removal;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.assign.Assigner;
import net.bytebuddy.implementation.bytecode.constant.DefaultValue;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class VoidAwareAssigner implements Assigner {
   private final Assigner chained;

   public VoidAwareAssigner(Assigner var1) {
      this.chained = var1;
   }

   public StackManipulation assign(TypeDescription.Generic var1, TypeDescription.Generic var2, Assigner.Typing var3) {
      if (var1.represents(Void.TYPE) && var2.represents(Void.TYPE)) {
         return StackManipulation.Trivial.INSTANCE;
      } else if (var1.represents(Void.TYPE)) {
         Object var4;
         if (var3.isDynamic()) {
            var4 = DefaultValue.of(var2);
         } else {
            var4 = StackManipulation.Illegal.INSTANCE;
         }

         return (StackManipulation)var4;
      } else {
         return var2.represents(Void.TYPE) ? Removal.of(var1) : this.chained.assign(var1, var2, var3);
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
         return this.chained.equals(((VoidAwareAssigner)var1).chained);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.chained.hashCode();
   }
}
