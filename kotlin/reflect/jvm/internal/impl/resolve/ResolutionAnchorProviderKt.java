package kotlin.reflect.jvm.internal.impl.resolve;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleCapability;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;

public final class ResolutionAnchorProviderKt {
   private static final ModuleCapability<ResolutionAnchorProvider> RESOLUTION_ANCHOR_PROVIDER_CAPABILITY = new ModuleCapability("ResolutionAnchorProvider");

   public static final ModuleDescriptor getResolutionAnchorIfAny(ModuleDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      ResolutionAnchorProvider var1 = (ResolutionAnchorProvider)var0.getCapability(RESOLUTION_ANCHOR_PROVIDER_CAPABILITY);
      if (var1 != null) {
         var0 = var1.getResolutionAnchor(var0);
      } else {
         var0 = null;
      }

      return var0;
   }
}
