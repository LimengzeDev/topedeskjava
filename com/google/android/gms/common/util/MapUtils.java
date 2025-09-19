package com.google.android.gms.common.util;

import java.util.HashMap;
import java.util.Iterator;

public class MapUtils {
   public static void writeStringMapToJson(StringBuilder var0, HashMap<String, String> var1) {
      var0.append("{");
      Iterator var5 = var1.keySet().iterator();
      boolean var2 = true;

      while(var5.hasNext()) {
         String var4 = (String)var5.next();
         if (!var2) {
            var0.append(",");
         } else {
            var2 = false;
         }

         String var3 = (String)var1.get(var4);
         var0.append("\"");
         var0.append(var4);
         var0.append("\":");
         if (var3 == null) {
            var0.append("null");
         } else {
            var0.append("\"");
            var0.append(var3);
            var0.append("\"");
         }
      }

      var0.append("}");
   }
}
