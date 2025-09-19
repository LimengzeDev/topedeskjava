package io.netty.handler.codec.http.websocketx.extensions;

import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.util.AsciiString;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class WebSocketExtensionUtil {
   private static final String EXTENSION_SEPARATOR = ",";
   private static final Pattern PARAMETER = Pattern.compile("^([^=]+)(=[\\\"]?([^\\\"]+)[\\\"]?)?$");
   private static final char PARAMETER_EQUAL = '=';
   private static final String PARAMETER_SEPARATOR = ";";

   private WebSocketExtensionUtil() {
   }

   static String appendExtension(String var0, String var1, Map<String, String> var2) {
      int var3;
      if (var0 != null) {
         var3 = var0.length();
      } else {
         var3 = var1.length() + 1;
      }

      StringBuilder var4 = new StringBuilder(var3);
      if (var0 != null && !var0.trim().isEmpty()) {
         var4.append(var0);
         var4.append(",");
      }

      var4.append(var1);
      Iterator var5 = var2.entrySet().iterator();

      while(var5.hasNext()) {
         Map.Entry var6 = (Map.Entry)var5.next();
         var4.append(";");
         var4.append((String)var6.getKey());
         if (var6.getValue() != null) {
            var4.append('=');
            var4.append((String)var6.getValue());
         }
      }

      return var4.toString();
   }

   public static List<WebSocketExtensionData> extractExtensions(String var0) {
      String[] var7 = var0.split(",");
      if (var7.length <= 0) {
         return Collections.emptyList();
      } else {
         ArrayList var5 = new ArrayList(var7.length);
         int var3 = var7.length;

         for(int var1 = 0; var1 < var3; ++var1) {
            String[] var8 = var7[var1].split(";");
            String var6 = var8[0].trim();
            Object var9;
            if (var8.length > 1) {
               HashMap var4 = new HashMap(var8.length - 1);
               int var2 = 1;

               while(true) {
                  var9 = var4;
                  if (var2 >= var8.length) {
                     break;
                  }

                  var0 = var8[var2].trim();
                  Matcher var10 = PARAMETER.matcher(var0);
                  if (var10.matches() && var10.group(1) != null) {
                     var4.put(var10.group(1), var10.group(3));
                  }

                  ++var2;
               }
            } else {
               var9 = Collections.emptyMap();
            }

            var5.add(new WebSocketExtensionData(var6, (Map)var9));
         }

         return var5;
      }
   }

   static boolean isWebsocketUpgrade(HttpHeaders var0) {
      AsciiString var2 = HttpHeaderNames.CONNECTION;
      AsciiString var3 = HttpHeaderValues.UPGRADE;
      boolean var1 = true;
      if (!var0.containsValue(var2, var3, true) || !var0.contains((CharSequence)HttpHeaderNames.UPGRADE, (CharSequence)HttpHeaderValues.WEBSOCKET, true)) {
         var1 = false;
      }

      return var1;
   }
}
