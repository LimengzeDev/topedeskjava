package com.sensorsdata.analytics.android.sdk.network;

import android.text.TextUtils;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URL;

class HttpUtils {
   private static final int HTTP_307 = 307;

   static String getLocation(HttpURLConnection var0, String var1) throws MalformedURLException {
      if (var0 != null && !TextUtils.isEmpty(var1)) {
         String var3 = var0.getHeaderField("Location");
         String var2 = var3;
         if (TextUtils.isEmpty(var3)) {
            var2 = var0.getHeaderField("location");
         }

         if (TextUtils.isEmpty(var2)) {
            return null;
         } else {
            String var4 = var2;
            if (!var2.startsWith("http://")) {
               var4 = var2;
               if (!var2.startsWith("https://")) {
                  URL var6 = new URL(var1);
                  StringBuilder var5 = new StringBuilder();
                  var5.append(var6.getProtocol());
                  var5.append("://");
                  var5.append(var6.getHost());
                  var5.append(var2);
                  var4 = var5.toString();
               }
            }

            return var4;
         }
      } else {
         return null;
      }
   }

   static String getRetString(InputStream param0) {
      // $FF: Couldn't be decompiled
   }

   static boolean needRedirects(int var0) {
      boolean var1;
      if (var0 != 301 && var0 != 302 && var0 != 307) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
