package kotlin.reflect.jvm.internal.impl.storage;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

public final class StorageKt {
   public static final <T> T getValue(NotNullLazyValue<? extends T> var0, Object var1, KProperty<?> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "p");
      return var0.invoke();
   }

   public static final <T> T getValue(NullableLazyValue<? extends T> var0, Object var1, KProperty<?> var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var2, "p");
      return var0.invoke();
   }
}
