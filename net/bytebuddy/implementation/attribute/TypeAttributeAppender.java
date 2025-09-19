package net.bytebuddy.implementation.attribute;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import net.bytebuddy.build.HashCodeAndEqualsPlugin;
import net.bytebuddy.description.annotation.AnnotationDescription;
import net.bytebuddy.description.annotation.AnnotationList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.description.type.TypeList;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.utility.nullability.MaybeNull;

public interface TypeAttributeAppender {
   void apply(ClassVisitor var1, TypeDescription var2, AnnotationValueFilter var3);

   @HashCodeAndEqualsPlugin.Enhance
   public static class Compound implements TypeAttributeAppender {
      private final List<TypeAttributeAppender> typeAttributeAppenders;

      public Compound(List<? extends TypeAttributeAppender> var1) {
         this.typeAttributeAppenders = new ArrayList();
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            TypeAttributeAppender var3 = (TypeAttributeAppender)var2.next();
            if (var3 instanceof Compound) {
               this.typeAttributeAppenders.addAll(((Compound)var3).typeAttributeAppenders);
            } else if (!(var3 instanceof NoOp)) {
               this.typeAttributeAppenders.add(var3);
            }
         }

      }

      public Compound(TypeAttributeAppender... var1) {
         this(Arrays.asList(var1));
      }

      public void apply(ClassVisitor var1, TypeDescription var2, AnnotationValueFilter var3) {
         Iterator var4 = this.typeAttributeAppenders.iterator();

         while(var4.hasNext()) {
            ((TypeAttributeAppender)var4.next()).apply(var1, var2, var3);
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
            return this.typeAttributeAppenders.equals(((Compound)var1).typeAttributeAppenders);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.typeAttributeAppenders.hashCode();
      }
   }

   @HashCodeAndEqualsPlugin.Enhance
   public static class Explicit implements TypeAttributeAppender {
      private final List<? extends AnnotationDescription> annotations;

      public Explicit(List<? extends AnnotationDescription> var1) {
         this.annotations = var1;
      }

      public void apply(ClassVisitor var1, TypeDescription var2, AnnotationValueFilter var3) {
         Object var4 = new AnnotationAppender.Default(new AnnotationAppender.Target.OnType(var1));

         for(Iterator var5 = this.annotations.iterator(); var5.hasNext(); var4 = ((AnnotationAppender)var4).append((AnnotationDescription)var5.next(), var3)) {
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
            return this.annotations.equals(((Explicit)var1).annotations);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.annotations.hashCode();
      }
   }

   public static enum ForInstrumentedType implements TypeAttributeAppender {
      private static final ForInstrumentedType[] $VALUES;
      INSTANCE;

      static {
         ForInstrumentedType var0 = new ForInstrumentedType("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new ForInstrumentedType[]{var0};
      }

      public void apply(ClassVisitor var1, TypeDescription var2, AnnotationValueFilter var3) {
         AnnotationAppender var5 = AnnotationAppender.ForTypeAnnotations.ofTypeVariable(new AnnotationAppender.Default(new AnnotationAppender.Target.OnType(var1)), var3, true, var2.getTypeVariables());
         TypeDescription.Generic var6 = var2.getSuperClass();
         AnnotationAppender var7 = var5;
         if (var6 != null) {
            var7 = (AnnotationAppender)var6.accept(AnnotationAppender.ForTypeAnnotations.ofSuperClass(var5, var3));
         }

         int var4 = 0;

         for(Iterator var9 = var2.getInterfaces().iterator(); var9.hasNext(); ++var4) {
            var7 = (AnnotationAppender)((TypeDescription.Generic)var9.next()).accept(AnnotationAppender.ForTypeAnnotations.ofInterfaceType(var7, var3, var4));
         }

         for(Iterator var8 = var2.getDeclaredAnnotations().iterator(); var8.hasNext(); var7 = var7.append((AnnotationDescription)var8.next(), var3)) {
         }

      }

      @HashCodeAndEqualsPlugin.Enhance
      public static class Differentiating implements TypeAttributeAppender {
         private final int annotationIndex;
         private final int interfaceTypeIndex;
         private final int typeVariableIndex;

         protected Differentiating(int var1, int var2, int var3) {
            this.annotationIndex = var1;
            this.typeVariableIndex = var2;
            this.interfaceTypeIndex = var3;
         }

         public Differentiating(TypeDescription var1) {
            this(var1.getDeclaredAnnotations().size(), var1.getTypeVariables().size(), var1.getInterfaces().size());
         }

         public void apply(ClassVisitor var1, TypeDescription var2, AnnotationValueFilter var3) {
            Object var6 = new AnnotationAppender.Default(new AnnotationAppender.Target.OnType(var1));
            AnnotationAppender.ForTypeAnnotations.ofTypeVariable((AnnotationAppender)var6, var3, true, this.typeVariableIndex, var2.getTypeVariables());
            TypeList.Generic var5 = var2.getInterfaces();
            int var4 = this.interfaceTypeIndex;

            for(Iterator var9 = ((TypeList.Generic)var5.subList(var4, var5.size())).iterator(); var9.hasNext(); ++var4) {
               var6 = (AnnotationAppender)((TypeDescription.Generic)var9.next()).accept(AnnotationAppender.ForTypeAnnotations.ofInterfaceType((AnnotationAppender)var6, var3, var4));
            }

            AnnotationList var7 = var2.getDeclaredAnnotations();

            for(Iterator var8 = ((AnnotationList)var7.subList(this.annotationIndex, var7.size())).iterator(); var8.hasNext(); var6 = ((AnnotationAppender)var6).append((AnnotationDescription)var8.next(), var3)) {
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
               int var2 = this.annotationIndex;
               Differentiating var3 = (Differentiating)var1;
               if (var2 != var3.annotationIndex) {
                  return false;
               } else if (this.typeVariableIndex != var3.typeVariableIndex) {
                  return false;
               } else {
                  return this.interfaceTypeIndex == var3.interfaceTypeIndex;
               }
            }
         }

         public int hashCode() {
            return ((this.getClass().hashCode() * 31 + this.annotationIndex) * 31 + this.typeVariableIndex) * 31 + this.interfaceTypeIndex;
         }
      }
   }

   public static enum NoOp implements TypeAttributeAppender {
      private static final NoOp[] $VALUES;
      INSTANCE;

      static {
         NoOp var0 = new NoOp("INSTANCE", 0);
         INSTANCE = var0;
         $VALUES = new NoOp[]{var0};
      }

      public void apply(ClassVisitor var1, TypeDescription var2, AnnotationValueFilter var3) {
      }
   }
}
