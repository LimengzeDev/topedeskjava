package kotlin.reflect.jvm.internal.impl.utils;

import kotlin.jvm.internal.Intrinsics;

public final class ExceptionUtilsKt {
   public static final boolean isProcessCanceledException(Throwable var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Class var2 = var0.getClass();

      while(!Intrinsics.areEqual(var2.getCanonicalName(), "com.intellij.openapi.progress.ProcessCanceledException")) {
         Class var1 = var2.getSuperclass();
         var2 = var1;
         if (var1 == null) {
            return false;
         }
      }

      return true;
   }

   public static final RuntimeException rethrow(Throwable var0) {
      Intrinsics.checkNotNullParameter(var0, "e");
      throw var0;
   }
}
