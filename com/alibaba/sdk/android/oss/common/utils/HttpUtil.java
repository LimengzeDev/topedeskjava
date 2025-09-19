package com.alibaba.sdk.android.oss.common.utils;

import java.net.URLEncoder;
import java.util.Iterator;
import java.util.Map;

public class HttpUtil {
   public static String paramToQueryString(Map<String, String> var0, String var1) {
      if (var0 != null && !var0.isEmpty()) {
         StringBuilder var3 = new StringBuilder();
         boolean var2 = true;

         for(Iterator var6 = var0.entrySet().iterator(); var6.hasNext(); var2 = false) {
            Map.Entry var5 = (Map.Entry)var6.next();
            String var4 = (String)var5.getKey();
            String var7 = (String)var5.getValue();
            if (!var2) {
               var3.append("&");
            }

            var3.append(urlEncode(var4, var1));
            if (var7 != null) {
               var3.append("=");
               var3.append(urlEncode(var7, var1));
            }
         }

         return var3.toString();
      } else {
         return null;
      }
   }

   public static String urlEncode(String var0, String var1) {
      if (var0 == null) {
         return "";
      } else {
         try {
            var0 = URLEncoder.encode(var0, var1).replace("+", "%20").replace("*", "%2A").replace("%7E", "~").replace("%2F", "/");
            return var0;
         } catch (Exception var2) {
            throw new IllegalArgumentException("failed to encode url!", var2);
         }
      }
   }
}
