package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public interface ReflectJavaAnnotationOwner extends JavaAnnotationOwner {
   AnnotatedElement getElement();

   public static final class DefaultImpls {
      public static ReflectJavaAnnotation findAnnotation(ReflectJavaAnnotationOwner var0, FqName var1) {
         Intrinsics.checkNotNullParameter(var1, "fqName");
         AnnotatedElement var2 = var0.getElement();
         ReflectJavaAnnotation var4;
         if (var2 != null) {
            Annotation[] var3 = var2.getDeclaredAnnotations();
            if (var3 != null) {
               var4 = ReflectJavaAnnotationOwnerKt.findAnnotation(var3, var1);
               return var4;
            }
         }

         var4 = null;
         return var4;
      }

      public static List<ReflectJavaAnnotation> getAnnotations(ReflectJavaAnnotationOwner var0) {
         AnnotatedElement var2 = var0.getElement();
         List var4;
         if (var2 != null) {
            Annotation[] var3 = var2.getDeclaredAnnotations();
            if (var3 != null) {
               List var1 = ReflectJavaAnnotationOwnerKt.getAnnotations(var3);
               var4 = var1;
               if (var1 != null) {
                  return var4;
               }
            }
         }

         var4 = CollectionsKt.emptyList();
         return var4;
      }

      public static boolean isDeprecatedInJavaDoc(ReflectJavaAnnotationOwner var0) {
         return false;
      }
   }
}
