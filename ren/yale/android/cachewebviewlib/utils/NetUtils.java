package ren.yale.android.cachewebviewlib.utils;

import android.content.Context;
import android.net.ConnectivityManager;
import android.net.NetworkInfo;
import android.text.TextUtils;
import java.net.URL;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public class NetUtils {
   public static String getOriginUrl(String var0) {
      boolean var2 = TextUtils.isEmpty(var0);
      String var3 = "";
      if (var2) {
         return "";
      } else {
         int var1;
         boolean var10001;
         StringBuilder var4;
         try {
            URL var5 = new URL(var0);
            var1 = var5.getPort();
            var4 = new StringBuilder();
            var4.append(var5.getProtocol());
            var4.append("://");
            var4.append(var5.getHost());
         } catch (Exception var8) {
            var10001 = false;
            return var0;
         }

         if (var1 != -1) {
            try {
               StringBuilder var9 = new StringBuilder();
               var9.append(":");
               var9.append(var1);
               var3 = var9.toString();
            } catch (Exception var7) {
               var10001 = false;
               return var0;
            }
         }

         try {
            var4.append(var3);
            var3 = var4.toString();
         } catch (Exception var6) {
            var10001 = false;
            return var0;
         }

         var0 = var3;
         return var0;
      }
   }

   public static boolean isConnected(Context var0) {
      NetworkInfo var2 = ((ConnectivityManager)var0.getApplicationContext().getSystemService("connectivity")).getActiveNetworkInfo();
      boolean var1;
      if (var2 != null && var2.isConnected()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static Map<String, String> multimapToSingle(Map<String, List<String>> var0) {
      StringBuilder var2 = new StringBuilder();
      HashMap var1 = new HashMap();

      Map.Entry var3;
      for(Iterator var5 = var0.entrySet().iterator(); var5.hasNext(); var1.put(var3.getKey(), var2.toString())) {
         var3 = (Map.Entry)var5.next();
         List var4 = (List)var3.getValue();
         var2.delete(0, var2.length());
         if (var4 != null && var4.size() > 0) {
            Iterator var6 = var4.iterator();

            while(var6.hasNext()) {
               var2.append((String)var6.next());
               var2.append(";");
            }
         }

         if (var2.length() > 0) {
            var2.deleteCharAt(var2.length() - 1);
         }
      }

      return var1;
   }
}
