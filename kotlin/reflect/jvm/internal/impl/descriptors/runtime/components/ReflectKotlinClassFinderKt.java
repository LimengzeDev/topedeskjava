package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.text.StringsKt;

public final class ReflectKotlinClassFinderKt {
   // $FF: synthetic method
   public static final String access$toRuntimeFqName(ClassId var0) {
      return toRuntimeFqName(var0);
   }

   private static final String toRuntimeFqName(ClassId var0) {
      String var1 = var0.getRelativeClassName().asString();
      Intrinsics.checkNotNullExpressionValue(var1, "relativeClassName.asString()");
      var1 = StringsKt.replace$default(var1, '.', '$', false, 4, (Object)null);
      String var3;
      if (var0.getPackageFqName().isRoot()) {
         var3 = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0.getPackageFqName());
         var2.append('.');
         var2.append(var1);
         var3 = var2.toString();
      }

      return var3;
   }
}
