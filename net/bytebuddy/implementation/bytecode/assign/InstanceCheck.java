package net.bytebuddy.implementation.bytecode.assign;

import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class InstanceCheck extends StackManipulation.AbstractBase {
   private final TypeDescription typeDescription;

   protected InstanceCheck(TypeDescription var1) {
      this.typeDescription = var1;
   }

   public static StackManipulation of(TypeDescription var0) {
      if (!var0.isPrimitive()) {
         return new InstanceCheck(var0);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Cannot check an instance against a primitive type: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      var1.visitTypeInsn(193, this.typeDescription.getInternalName());
      return StackManipulation.Size.ZERO;
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else if (this.getClass() != var1.getClass()) {
         return false;
      } else {
         return this.typeDescription.equals(((InstanceCheck)var1).typeDescription);
      }
   }

   public int hashCode() {
      return this.getClass().hashCode() * 31 + this.typeDescription.hashCode();
   }
}
