package com.getkeepsafe.relinker;

import android.os.Build;
import android.os.Build.VERSION;

final class SystemLibraryLoader implements ReLinker.LibraryLoader {
   public void loadLibrary(String var1) {
      System.loadLibrary(var1);
   }

   public void loadPath(String var1) {
      System.load(var1);
   }

   public String mapLibraryName(String var1) {
      return var1.startsWith("lib") && var1.endsWith(".so") ? var1 : System.mapLibraryName(var1);
   }

   public String[] supportedAbis() {
      if (VERSION.SDK_INT >= 21 && Build.SUPPORTED_ABIS.length > 0) {
         return Build.SUPPORTED_ABIS;
      } else {
         return !TextUtils.isEmpty(Build.CPU_ABI2) ? new String[]{Build.CPU_ABI, Build.CPU_ABI2} : new String[]{Build.CPU_ABI};
      }
   }

   public String unmapLibraryName(String var1) {
      return var1.substring(3, var1.length() - 3);
   }
}
