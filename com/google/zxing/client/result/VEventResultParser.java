package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.util.List;

public final class VEventResultParser extends ResultParser {
   private static String matchSingleVCardPrefixedField(CharSequence var0, String var1, boolean var2) {
      List var3 = VCardResultParser.matchSingleVCardPrefixedField(var0, var1, var2, false);
      return var3 != null && !var3.isEmpty() ? (String)var3.get(0) : null;
   }

   private static String[] matchVCardPrefixedField(CharSequence var0, String var1, boolean var2) {
      List var5 = VCardResultParser.matchVCardPrefixedField(var0, var1, var2, false);
      if (var5 != null && !var5.isEmpty()) {
         int var4 = var5.size();
         String[] var6 = new String[var4];

         for(int var3 = 0; var3 < var4; ++var3) {
            var6[var3] = (String)((List)var5.get(var3)).get(0);
         }

         return var6;
      } else {
         return null;
      }
   }

   private static String stripMailto(String var0) {
      String var1 = var0;
      if (var0 != null) {
         if (!var0.startsWith("mailto:")) {
            var1 = var0;
            if (!var0.startsWith("MAILTO:")) {
               return var1;
            }
         }

         var1 = var0.substring(7);
      }

      return var1;
   }

   public CalendarParsedResult parse(Result var1) {
      String var14 = getMassagedText(var1);
      if (var14.indexOf("BEGIN:VEVENT") < 0) {
         return null;
      } else {
         String var11 = matchSingleVCardPrefixedField("SUMMARY", var14, true);
         String var7 = matchSingleVCardPrefixedField("DTSTART", var14, true);
         if (var7 == null) {
            return null;
         } else {
            String var12 = matchSingleVCardPrefixedField("DTEND", var14, true);
            String var13 = matchSingleVCardPrefixedField("DURATION", var14, true);
            String var10 = matchSingleVCardPrefixedField("LOCATION", var14, true);
            String var9 = stripMailto(matchSingleVCardPrefixedField("ORGANIZER", var14, true));
            String[] var8 = matchVCardPrefixedField("ATTENDEE", var14, true);
            int var6;
            if (var8 != null) {
               for(var6 = 0; var6 < var8.length; ++var6) {
                  var8[var6] = stripMailto(var8[var6]);
               }
            }

            String var17 = matchSingleVCardPrefixedField("DESCRIPTION", var14, true);
            var14 = matchSingleVCardPrefixedField("GEO", var14, true);
            double var4 = Double.NaN;
            double var2;
            boolean var10001;
            if (var14 == null) {
               var2 = Double.NaN;
            } else {
               var6 = var14.indexOf(59);
               if (var6 < 0) {
                  return null;
               }

               try {
                  var4 = Double.parseDouble(var14.substring(0, var6));
                  var2 = Double.parseDouble(var14.substring(var6 + 1));
               } catch (NumberFormatException var16) {
                  var10001 = false;
                  return null;
               }
            }

            try {
               CalendarParsedResult var18 = new CalendarParsedResult(var11, var7, var12, var13, var10, var9, var8, var17, var4, var2);
               return var18;
            } catch (IllegalArgumentException var15) {
               var10001 = false;
               return null;
            }
         }
      }
   }
}
