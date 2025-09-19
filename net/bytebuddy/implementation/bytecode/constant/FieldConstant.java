package net.bytebuddy.implementation.bytecode.constant;

import java.lang.reflect.Field;
import net.bytebuddy.description.field.FieldDescription;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.implementation.Implementation;
import net.bytebuddy.implementation.bytecode.StackManipulation;
import net.bytebuddy.implementation.bytecode.member.FieldAccess;
import net.bytebuddy.implementation.bytecode.member.MethodInvocation;
import net.bytebuddy.jar.asm.MethodVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public class FieldConstant extends StackManipulation.AbstractBase {
   private final FieldDescription.InDefinedShape fieldDescription;

   public FieldConstant(FieldDescription.InDefinedShape var1) {
      this.fieldDescription = var1;
   }

   public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
      try {
         StackManipulation var5 = ClassConstant.of(this.fieldDescription.getDeclaringType());
         TextConstant var3 = new TextConstant(this.fieldDescription.getInternalName());
         MethodDescription.ForLoadedMethod var6 = new MethodDescription.ForLoadedMethod(Class.class.getMethod("getDeclaredField", String.class));
         StackManipulation.Compound var4 = new StackManipulation.Compound(new StackManipulation[]{var5, var3, MethodInvocation.invoke((MethodDescription.InDefinedShape)var6)});
         StackManipulation.Size var8 = var4.apply(var1, var2);
         return var8;
      } catch (NoSuchMethodException var7) {
         throw new IllegalStateException("Cannot locate Class::getDeclaredField", var7);
      }
   }

   public StackManipulation cached() {
      return new Cached(this);
   }

   public boolean equals(@MaybeNull Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         FieldConstant var2 = (FieldConstant)var1;
         return this.fieldDescription.equals(var2.fieldDescription);
      } else {
         return false;
      }
   }

   public int hashCode() {
      return this.fieldDescription.hashCode();
   }

   protected static class Cached implements StackManipulation {
      private final StackManipulation fieldConstant;

      public Cached(StackManipulation var1) {
         this.fieldConstant = var1;
      }

      public StackManipulation.Size apply(MethodVisitor var1, Implementation.Context var2) {
         return FieldAccess.forField(var2.cache(this.fieldConstant, TypeDescription.ForLoadedType.of(Field.class))).read().apply(var1, var2);
      }

      public boolean equals(@MaybeNull Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            Cached var2 = (Cached)var1;
            return this.fieldConstant.equals(var2.fieldConstant);
         } else {
            return false;
         }
      }

      public int hashCode() {
         return this.fieldConstant.hashCode();
      }

      public boolean isValid() {
         return this.fieldConstant.isValid();
      }
   }
}
