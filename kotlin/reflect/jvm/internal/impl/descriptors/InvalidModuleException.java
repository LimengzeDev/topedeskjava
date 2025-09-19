package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;

public final class InvalidModuleException extends IllegalStateException {
   public InvalidModuleException(String var1) {
      Intrinsics.checkNotNullParameter(var1, "message");
      super(var1);
   }
}
