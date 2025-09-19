package com.google.zxing.client.result;

import com.google.zxing.BarcodeFormat;
import com.google.zxing.Result;
import java.util.HashMap;

public final class ExpandedProductResultParser extends ResultParser {
   private static String findAIvalue(int var0, String var1) {
      if (var1.charAt(var0) != '(') {
         return null;
      } else {
         var1 = var1.substring(var0 + 1);
         StringBuilder var3 = new StringBuilder();

         for(var0 = 0; var0 < var1.length(); ++var0) {
            char var2 = var1.charAt(var0);
            if (var2 == ')') {
               return var3.toString();
            }

            if (var2 < '0' || var2 > '9') {
               return null;
            }

            var3.append(var2);
         }

         return var3.toString();
      }
   }

   private static String findValue(int var0, String var1) {
      StringBuilder var3 = new StringBuilder();
      var1 = var1.substring(var0);

      for(var0 = 0; var0 < var1.length(); ++var0) {
         char var2 = var1.charAt(var0);
         if (var2 == '(') {
            if (findAIvalue(var0, var1) != null) {
               break;
            }

            var3.append('(');
         } else {
            var3.append(var2);
         }
      }

      return var3.toString();
   }

   public ExpandedProductParsedResult parse(Result var1) {
      if (var1.getBarcodeFormat() != BarcodeFormat.RSS_EXPANDED) {
         return null;
      } else {
         String var21 = getMassagedText(var1);
         HashMap var20 = new HashMap();
         String var19 = null;
         String var18 = null;
         String var9 = var18;
         String var10 = var18;
         String var13 = var18;
         String var6 = var18;
         String var5 = var18;
         String var14 = var18;
         int var2 = 0;
         String var15 = var18;
         String var17 = var18;
         String var11 = var18;
         String var12 = var18;
         String var16 = var18;

         while(true) {
            while(var2 < var21.length()) {
               String var7 = findAIvalue(var2, var21);
               if (var7 == null) {
                  return null;
               }

               int var3;
               String var22;
               byte var23;
               label180: {
                  var3 = var7.length();
                  byte var4 = 2;
                  var2 += var3 + 2;
                  var22 = findValue(var2, var21);
                  var3 = var2 + var22.length();
                  var7.hashCode();
                  switch (var7) {
                     case "00":
                        var23 = 0;
                        break label180;
                     case "01":
                        var23 = 1;
                        break label180;
                     case "10":
                        var23 = var4;
                     case "11":
                        var23 = 3;
                        break label180;
                     case "13":
                        var23 = 4;
                        break label180;
                     case "15":
                        var23 = 5;
                        break label180;
                     case "17":
                        var23 = 6;
                        break label180;
                     case "3100":
                        var23 = 7;
                        break label180;
                     case "3101":
                        var23 = 8;
                        break label180;
                     case "3102":
                        var23 = 9;
                        break label180;
                     case "3103":
                        var23 = 10;
                        break label180;
                     case "3104":
                        var23 = 11;
                        break label180;
                     case "3105":
                        var23 = 12;
                        break label180;
                     case "3106":
                        var23 = 13;
                        break label180;
                     case "3107":
                        var23 = 14;
                        break label180;
                     case "3108":
                        var23 = 15;
                        break label180;
                     case "3109":
                        var23 = 16;
                        break label180;
                     case "3200":
                        var23 = 17;
                        break label180;
                     case "3201":
                        var23 = 18;
                        break label180;
                     case "3202":
                        var23 = 19;
                        break label180;
                     case "3203":
                        var23 = 20;
                        break label180;
                     case "3204":
                        var23 = 21;
                        break label180;
                     case "3205":
                        var23 = 22;
                        break label180;
                     case "3206":
                        var23 = 23;
                        break label180;
                     case "3207":
                        var23 = 24;
                        break label180;
                     case "3208":
                        var23 = 25;
                        break label180;
                     case "3209":
                        var23 = 26;
                        break label180;
                     case "3920":
                        var23 = 27;
                        break label180;
                     case "3921":
                        var23 = 28;
                        break label180;
                     case "3922":
                        var23 = 29;
                        break label180;
                     case "3923":
                        var23 = 30;
                        break label180;
                     case "3930":
                        var23 = 31;
                        break label180;
                     case "3931":
                        var23 = 32;
                        break label180;
                     case "3932":
                        var23 = 33;
                        break label180;
                     case "3933":
                        var23 = 34;
                        break label180;
                  }

                  var23 = -1;
               }

               String var8;
               label187: {
                  switch (var23) {
                     case 0:
                        var7 = var13;
                        var8 = var15;
                        var18 = var22;
                        break label187;
                     case 1:
                        var19 = var22;
                        var8 = var15;
                        var7 = var13;
                        break label187;
                     case 2:
                        var16 = var22;
                        var8 = var15;
                        var7 = var13;
                        break label187;
                     case 3:
                        var12 = var22;
                        var8 = var15;
                        var7 = var13;
                        break label187;
                     case 4:
                        var11 = var22;
                        var8 = var15;
                        var7 = var13;
                        break label187;
                     case 5:
                        var9 = var22;
                        var8 = var15;
                        var7 = var13;
                        break label187;
                     case 6:
                        var10 = var22;
                        var8 = var15;
                        var7 = var13;
                        break label187;
                     case 7:
                     case 8:
                     case 9:
                     case 10:
                     case 11:
                     case 12:
                     case 13:
                     case 14:
                     case 15:
                     case 16:
                        var7 = var7.substring(3);
                        var8 = "KG";
                        break;
                     case 17:
                     case 18:
                     case 19:
                     case 20:
                     case 21:
                     case 22:
                     case 23:
                     case 24:
                     case 25:
                     case 26:
                        var7 = var7.substring(3);
                        var8 = "LB";
                        break;
                     case 27:
                     case 28:
                     case 29:
                     case 30:
                        var5 = var7.substring(3);
                        var8 = var15;
                        var7 = var13;
                        var6 = var22;
                        break label187;
                     case 31:
                     case 32:
                     case 33:
                     case 34:
                        if (var22.length() < 4) {
                           return null;
                        }

                        var6 = var22.substring(3);
                        var14 = var22.substring(0, 3);
                        var5 = var7.substring(3);
                        var2 = var3;
                        continue;
                     default:
                        var20.put(var7, var22);
                        var8 = var15;
                        var7 = var13;
                        break label187;
                  }

                  var17 = var22;
               }

               var2 = var3;
               var15 = var8;
               var13 = var7;
            }

            return new ExpandedProductParsedResult(var21, var19, var18, var16, var12, var11, var9, var10, var17, var15, var13, var6, var5, var14, var20);
         }
      }
   }
}
