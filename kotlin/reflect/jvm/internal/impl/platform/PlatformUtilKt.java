package kotlin.reflect.jvm.internal.impl.platform;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

public final class PlatformUtilKt {
   public static final String getPresentableDescription(TargetPlatform var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return CollectionsKt.joinToString$default((Iterable)var0.getComponentPlatforms(), (CharSequence)"/", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null);
   }
}
