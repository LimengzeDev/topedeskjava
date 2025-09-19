package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.jvm.internal.Intrinsics;

public abstract class DeprecationInfo implements Comparable<DeprecationInfo> {
   public int compareTo(DeprecationInfo var1) {
      Intrinsics.checkNotNullParameter(var1, "other");
      int var3 = this.getDeprecationLevel().compareTo((Enum)var1.getDeprecationLevel());
      int var2 = var3;
      if (var3 == 0) {
         var2 = var3;
         if (!this.getPropagatesToOverrides()) {
            var2 = var3;
            if (var1.getPropagatesToOverrides()) {
               var2 = 1;
            }
         }
      }

      return var2;
   }

   public abstract DeprecationLevelValue getDeprecationLevel();

   public abstract boolean getPropagatesToOverrides();
}
