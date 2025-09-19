package kotlin.reflect.jvm.internal.impl.load.kotlin;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;

public final class KotlinClassFinderKt {
   public static final KotlinJvmBinaryClass findKotlinClass(KotlinClassFinder var0, JavaClass var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "javaClass");
      KotlinClassFinder.Result var2 = var0.findKotlinClassOrContent(var1);
      KotlinJvmBinaryClass var3;
      if (var2 != null) {
         var3 = var2.toKotlinJvmBinaryClass();
      } else {
         var3 = null;
      }

      return var3;
   }

   public static final KotlinJvmBinaryClass findKotlinClass(KotlinClassFinder var0, ClassId var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "classId");
      KotlinClassFinder.Result var2 = var0.findKotlinClassOrContent(var1);
      KotlinJvmBinaryClass var3;
      if (var2 != null) {
         var3 = var2.toKotlinJvmBinaryClass();
      } else {
         var3 = null;
      }

      return var3;
   }
}
