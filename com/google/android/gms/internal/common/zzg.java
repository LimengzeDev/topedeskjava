package com.google.android.gms.internal.common;

import android.content.Context;
import android.os.Build.VERSION;

public final class zzg {
   private static volatile boolean zziy = zzam() ^ true;

   public static Context getDeviceProtectedStorageContext(Context var0) {
      return var0.isDeviceProtectedStorage() ? var0 : var0.createDeviceProtectedStorageContext();
   }

   public static boolean zzam() {
      return VERSION.SDK_INT >= 24;
   }
}
