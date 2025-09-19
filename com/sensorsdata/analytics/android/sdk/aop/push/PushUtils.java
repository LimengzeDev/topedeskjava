package com.sensorsdata.analytics.android.sdk.aop.push;

public class PushUtils {
   public static String getJPushSDKName(byte var0) {
      String var1;
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 != 3) {
               if (var0 != 4) {
                  if (var0 != 5) {
                     var1 = null;
                  } else {
                     var1 = "vivo";
                  }
               } else {
                  var1 = "OPPO";
               }
            } else {
               var1 = "Meizu";
            }
         } else {
            var1 = "HUAWEI";
         }
      } else {
         var1 = "Xiaomi";
      }

      return var1;
   }
}
