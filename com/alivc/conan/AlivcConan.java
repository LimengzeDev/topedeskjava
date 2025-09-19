package com.alivc.conan;

import android.content.Context;

public class AlivcConan {
   public static final String BUILD_ID = "1.0.4_13515923-SNAPSHOT";

   static {
      label19:
      try {
         System.loadLibrary("gxx_personality");
         System.loadLibrary("alivc_conan");
      } finally {
         break label19;
      }

   }

   public static String getSDKVersion() {
      return "conan_v1.0.4";
   }

   public static void initSDKContext(Context var0) {
      a.setSDKContext(var0);
   }
}
