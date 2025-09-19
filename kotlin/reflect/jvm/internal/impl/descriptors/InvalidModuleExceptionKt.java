package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

public final class InvalidModuleExceptionKt {
   private static final ModuleCapability<InvalidModuleNotifier> INVALID_MODULE_NOTIFIER_CAPABILITY = new ModuleCapability("InvalidModuleNotifier");

   public static final void moduleInvalidated(ModuleDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      InvalidModuleNotifier var1 = (InvalidModuleNotifier)var0.getCapability(INVALID_MODULE_NOTIFIER_CAPABILITY);
      Unit var2;
      if (var1 != null) {
         var1.notifyModuleInvalidated(var0);
         var2 = Unit.INSTANCE;
      } else {
         var2 = null;
      }

      if (var2 == null) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Accessing invalid module descriptor ");
         var3.append(var0);
         throw new InvalidModuleException(var3.toString());
      }
   }
}
