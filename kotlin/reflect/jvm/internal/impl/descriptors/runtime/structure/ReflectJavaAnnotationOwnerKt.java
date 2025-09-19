package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.annotation.Annotation;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;

public final class ReflectJavaAnnotationOwnerKt {
   public static final ReflectJavaAnnotation findAnnotation(Annotation[] var0, FqName var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");
      int var3 = var0.length;
      int var2 = 0;

      Object var4;
      Annotation var6;
      while(true) {
         var4 = null;
         if (var2 >= var3) {
            var6 = null;
            break;
         }

         Annotation var5 = var0[var2];
         if (Intrinsics.areEqual(ReflectClassUtilKt.getClassId(JvmClassMappingKt.getJavaClass(JvmClassMappingKt.getAnnotationClass(var5))).asSingleFqName(), var1)) {
            var6 = var5;
            break;
         }

         ++var2;
      }

      ReflectJavaAnnotation var7 = (ReflectJavaAnnotation)var4;
      if (var6 != null) {
         var7 = new ReflectJavaAnnotation(var6);
      }

      return var7;
   }

   public static final List<ReflectJavaAnnotation> getAnnotations(Annotation[] var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Collection var3 = (Collection)(new ArrayList(var0.length));
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         var3.add(new ReflectJavaAnnotation(var0[var1]));
      }

      return (List)var3;
   }
}
