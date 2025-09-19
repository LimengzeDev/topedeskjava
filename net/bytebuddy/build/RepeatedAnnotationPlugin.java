package net.bytebuddy.build;

import java.lang.annotation.Annotation;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import net.bytebuddy.description.method.MethodDescription;
import net.bytebuddy.description.method.MethodList;
import net.bytebuddy.description.type.TypeDescription;
import net.bytebuddy.dynamic.ClassFileLocator;
import net.bytebuddy.dynamic.DynamicType;
import net.bytebuddy.implementation.attribute.AnnotationValueFilter;
import net.bytebuddy.implementation.attribute.TypeAttributeAppender;
import net.bytebuddy.jar.asm.AnnotationVisitor;
import net.bytebuddy.jar.asm.ClassVisitor;
import net.bytebuddy.jar.asm.Type;
import net.bytebuddy.matcher.ElementMatchers;
import net.bytebuddy.utility.nullability.MaybeNull;

@HashCodeAndEqualsPlugin.Enhance
public class RepeatedAnnotationPlugin extends Plugin.ForElementMatcher {
   private static final MethodDescription.InDefinedShape VALUE = (MethodDescription.InDefinedShape)((MethodList)TypeDescription.ForLoadedType.of(Enhance.class).getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly();

   public RepeatedAnnotationPlugin() {
      super(ElementMatchers.isAnnotatedWith(Enhance.class));
   }

   public DynamicType.Builder<?> apply(DynamicType.Builder<?> var1, TypeDescription var2, ClassFileLocator var3) {
      TypeDescription var5 = (TypeDescription)var2.getDeclaredAnnotations().ofType(Enhance.class).getValue(VALUE).resolve(TypeDescription.class);
      StringBuilder var4;
      if (var5.isAnnotation()) {
         if (var5.getDeclaredMethods().size() == 1 && ((MethodList)var5.getDeclaredMethods().filter(ElementMatchers.named("value"))).size() == 1 && ((MethodDescription.InDefinedShape)((MethodList)var5.getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly()).getReturnType().isArray() && ((MethodDescription.InDefinedShape)((MethodList)var5.getDeclaredMethods().filter(ElementMatchers.named("value"))).getOnly()).getReturnType().getComponentType().asErasure().equals(var2)) {
            return var1.attribute(new RepeatedAnnotationAppender(var5));
         } else {
            var4 = new StringBuilder();
            var4.append("Expected ");
            var4.append(var5);
            var4.append(" to declare exactly one property named value of an array type");
            throw new IllegalStateException(var4.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append("Expected ");
         var4.append(var5);
         var4.append(" to be an annotation type");
         throw new IllegalStateException(var4.toString());
      }
   }

   public void close() {
   }

   public boolean equals(@MaybeNull Object var1) {
      if (!super.equals(var1)) {
         return false;
      } else if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() == var1.getClass();
      }
   }

   public int hashCode() {
      return super.hashCode();
   }

   @Documented
   @Retention(RetentionPolicy.RUNTIME)
   @java.lang.annotation.Target({ElementType.ANNOTATION_TYPE})
   public @interface Enhance {
      Class<? extends Annotation> value();
   }

   @HashCodeAndEqualsPlugin.Enhance
   protected static class RepeatedAnnotationAppender implements TypeAttributeAppender {
      private final TypeDescription target;

      protected RepeatedAnnotationAppender(TypeDescription var1) {
         this.target = var1;
      }

      public void apply(ClassVisitor var1, TypeDescription var2, AnnotationValueFilter var3) {
         AnnotationVisitor var4 = var1.visitAnnotation("Ljava/lang/annotation/Repeatable;", true);
         if (var4 != null) {
            var4.visit("value", Type.getType(this.target.getDescriptor()));
            var4.visitEnd();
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
            return this.target.equals(((RepeatedAnnotationAppender)var1).target);
         }
      }

      public int hashCode() {
         return this.getClass().hashCode() * 31 + this.target.hashCode();
      }
   }
}
