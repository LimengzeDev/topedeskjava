package kotlin.reflect.jvm.internal.impl.metadata.deserialization;

import kotlin.jvm.internal.Intrinsics;

public final class VersionSpecificBehaviorKt {
   public static final boolean isKotlin1Dot4OrLater(BinaryVersion var0) {
      Intrinsics.checkNotNullParameter(var0, "version");
      int var1 = var0.getMajor();
      boolean var2 = true;
      if (var1 != 1 || var0.getMinor() < 4) {
         var2 = false;
      }

      return var2;
   }

   public static final boolean isVersionRequirementTableWrittenCorrectly(BinaryVersion var0) {
      Intrinsics.checkNotNullParameter(var0, "version");
      return isKotlin1Dot4OrLater(var0);
   }
}
