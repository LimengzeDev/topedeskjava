package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationAsAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.Name;

public final class ReflectJavaAnnotationAsAnnotationArgument extends ReflectJavaAnnotationArgument implements JavaAnnotationAsAnnotationArgument {
   private final Annotation annotation;

   public ReflectJavaAnnotationAsAnnotationArgument(Name var1, Annotation var2) {
      Intrinsics.checkNotNullParameter(var2, "annotation");
      super(var1, (DefaultConstructorMarker)null);
      this.annotation = var2;
   }

   public JavaAnnotation getAnnotation() {
      return (JavaAnnotation)(new ReflectJavaAnnotation(this.annotation));
   }
}
