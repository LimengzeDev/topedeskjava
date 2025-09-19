package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface JavaType extends ListBasedJavaAnnotationOwner {
   public static final class DefaultImpls {
      public static JavaAnnotation findAnnotation(JavaType var0, FqName var1) {
         Intrinsics.checkNotNullParameter(var1, "fqName");
         return ListBasedJavaAnnotationOwner.DefaultImpls.findAnnotation((ListBasedJavaAnnotationOwner)var0, var1);
      }
   }
}
