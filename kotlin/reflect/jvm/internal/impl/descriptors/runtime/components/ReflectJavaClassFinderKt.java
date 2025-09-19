package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import kotlin.jvm.internal.Intrinsics;

public final class ReflectJavaClassFinderKt {
   public static final Class<?> tryLoadClass(ClassLoader var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "fqName");

      Class var3;
      try {
         var3 = Class.forName(var1, false, var0);
      } catch (ClassNotFoundException var2) {
         var3 = null;
         Class var4 = (Class)null;
      }

      return var3;
   }
}
