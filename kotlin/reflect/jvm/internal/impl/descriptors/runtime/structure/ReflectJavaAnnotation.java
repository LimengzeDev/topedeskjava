package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaAnnotation extends ReflectJavaElement implements JavaAnnotation {
   private final Annotation annotation;

   public ReflectJavaAnnotation(Annotation var1) {
      Intrinsics.checkNotNullParameter(var1, "annotation");
      super();
      this.annotation = var1;
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ReflectJavaAnnotation && this.annotation == ((ReflectJavaAnnotation)var1).annotation) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final Annotation getAnnotation() {
      return this.annotation;
   }

   public Collection<JavaAnnotationArgument> getArguments() {
      Method[] var3 = JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)).getDeclaredMethods();
      Intrinsics.checkNotNullExpressionValue(var3, "annotation.annotationClass.java.declaredMethods");
      Object[] var5 = (Object[])var3;
      Collection var6 = (Collection)(new ArrayList(var5.length));
      int var2 = var5.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         Method var8 = (Method)var5[var1];
         ReflectJavaAnnotationArgument.Factory var7 = ReflectJavaAnnotationArgument.Factory;
         Object var4 = var8.invoke(this.annotation);
         Intrinsics.checkNotNullExpressionValue(var4, "method.invoke(annotation)");
         var6.add(var7.create(var4, Name.identifier(var8.getName())));
      }

      return (Collection)((List)var6);
   }

   public ClassId getClassId() {
      return ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)));
   }

   public int hashCode() {
      return System.identityHashCode(this.annotation);
   }

   public boolean isFreshlySupportedTypeUseAnnotation() {
      return JavaAnnotation.DefaultImpls.isFreshlySupportedTypeUseAnnotation(this);
   }

   public boolean isIdeExternalAnnotation() {
      return JavaAnnotation.DefaultImpls.isIdeExternalAnnotation(this);
   }

   public ReflectJavaClass resolve() {
      return new ReflectJavaClass(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(this.annotation)));
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(": ");
      var1.append(this.annotation);
      return var1.toString();
   }
}
