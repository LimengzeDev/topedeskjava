package com.google.android.gms.common.util;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.File;

public class SharedPreferencesUtils {
   private SharedPreferencesUtils() {
   }

   @Deprecated
   public static void publishWorldReadableSharedPreferences(Context var0, SharedPreferences.Editor var1, String var2) {
      File var4 = new File(var0.getApplicationInfo().dataDir, "shared_prefs");
      File var3 = var4.getParentFile();
      if (var3 != null) {
         var3.setExecutable(true, false);
      }

      var4.setExecutable(true, false);
      var1.commit();
      (new File(var4, String.valueOf(var2).concat(".xml"))).setReadable(true, false);
   }
}
