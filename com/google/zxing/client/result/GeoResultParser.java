package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class GeoResultParser extends ResultParser {
   private static final Pattern GEO_URL_PATTERN = Pattern.compile("geo:([\\-0-9.]+),([\\-0-9.]+)(?:,([\\-0-9.]+))?(?:\\?(.*))?", 2);

   public GeoParsedResult parse(Result var1) {
      String var14 = getMassagedText(var1);
      Matcher var8 = GEO_URL_PATTERN.matcher(var14);
      if (!var8.matches()) {
         return null;
      } else {
         var14 = var8.group(4);

         boolean var10001;
         double var4;
         try {
            var4 = Double.parseDouble(var8.group(1));
         } catch (NumberFormatException var13) {
            var10001 = false;
            return null;
         }

         if (!(var4 > 90.0) && !(var4 < -90.0)) {
            double var6;
            try {
               var6 = Double.parseDouble(var8.group(2));
            } catch (NumberFormatException var12) {
               var10001 = false;
               return null;
            }

            if (!(var6 > 180.0) && !(var6 < -180.0)) {
               String var9;
               try {
                  var9 = var8.group(3);
               } catch (NumberFormatException var11) {
                  var10001 = false;
                  return null;
               }

               double var2 = 0.0;
               if (var9 != null) {
                  try {
                     var2 = Double.parseDouble(var8.group(3));
                  } catch (NumberFormatException var10) {
                     var10001 = false;
                     return null;
                  }

                  if (var2 < 0.0) {
                     return null;
                  }
               }

               return new GeoParsedResult(var4, var6, var2, var14);
            }
         }

         return null;
      }
   }
}
