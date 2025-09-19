package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.io.ByteArrayOutputStream;
import java.io.UnsupportedEncodingException;
import java.net.URI;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class VCardResultParser extends ResultParser {
   private static final Pattern BEGIN_VCARD = Pattern.compile("BEGIN:VCARD", 2);
   private static final Pattern COMMA = Pattern.compile(",");
   private static final Pattern CR_LF_SPACE_TAB = Pattern.compile("\r\n[ \t]");
   private static final Pattern EQUALS = Pattern.compile("=");
   private static final Pattern NEWLINE_ESCAPE = Pattern.compile("\\\\[nN]");
   private static final Pattern SEMICOLON = Pattern.compile(";");
   private static final Pattern SEMICOLON_OR_COMMA = Pattern.compile("[;,]");
   private static final Pattern UNESCAPED_SEMICOLONS = Pattern.compile("(?<!\\\\);+");
   private static final Pattern VCARD_ESCAPES = Pattern.compile("\\\\([,;\\\\])");
   private static final Pattern VCARD_LIKE_DATE = Pattern.compile("\\d{4}-?\\d{2}-?\\d{2}");

   private static String decodeQuotedPrintable(CharSequence var0, String var1) {
      int var6 = var0.length();
      StringBuilder var10 = new StringBuilder(var6);
      ByteArrayOutputStream var9 = new ByteArrayOutputStream();

      int var5;
      for(int var4 = 0; var4 < var6; var4 = var5 + 1) {
         char var2 = var0.charAt(var4);
         var5 = var4;
         if (var2 != '\n') {
            var5 = var4;
            if (var2 != '\r') {
               if (var2 != '=') {
                  maybeAppendFragment(var9, var1, var10);
                  var10.append(var2);
                  var5 = var4;
               } else {
                  var5 = var4;
                  if (var4 < var6 - 2) {
                     char var3 = var0.charAt(var4 + 1);
                     var5 = var4;
                     if (var3 != '\r') {
                        var5 = var4;
                        if (var3 != '\n') {
                           var4 += 2;
                           var2 = var0.charAt(var4);
                           int var8 = parseHexDigit(var3);
                           int var7 = parseHexDigit(var2);
                           var5 = var4;
                           if (var8 >= 0) {
                              var5 = var4;
                              if (var7 >= 0) {
                                 var9.write((var8 << 4) + var7);
                                 var5 = var4;
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      maybeAppendFragment(var9, var1, var10);
      return var10.toString();
   }

   private static void formatNames(Iterable<List<String>> var0) {
      if (var0 != null) {
         Iterator var7 = var0.iterator();

         while(var7.hasNext()) {
            List var5 = (List)var7.next();
            String var6 = (String)var5.get(0);
            String[] var4 = new String[5];
            int var1 = 0;

            int var2;
            int var3;
            for(var2 = 0; var1 < 4; var2 = var3 + 1) {
               var3 = var6.indexOf(59, var2);
               if (var3 < 0) {
                  break;
               }

               var4[var1] = var6.substring(var2, var3);
               ++var1;
            }

            var4[var1] = var6.substring(var2);
            StringBuilder var8 = new StringBuilder(100);
            maybeAppendComponent(var4, 3, var8);
            maybeAppendComponent(var4, 1, var8);
            maybeAppendComponent(var4, 2, var8);
            maybeAppendComponent(var4, 0, var8);
            maybeAppendComponent(var4, 4, var8);
            var5.set(0, var8.toString().trim());
         }
      }

   }

   private static boolean isLikeVCardDate(CharSequence var0) {
      return var0 == null || VCARD_LIKE_DATE.matcher(var0).matches();
   }

   static List<String> matchSingleVCardPrefixedField(CharSequence var0, String var1, boolean var2, boolean var3) {
      List var4 = matchVCardPrefixedField(var0, var1, var2, var3);
      return var4 != null && !var4.isEmpty() ? (List)var4.get(0) : null;
   }

   static List<List<String>> matchVCardPrefixedField(CharSequence var0, String var1, boolean var2, boolean var3) {
      int var7 = var1.length();
      int var4 = 0;
      ArrayList var10 = null;

      while(var4 < var7) {
         StringBuilder var11 = new StringBuilder("(?:^|\n)");
         var11.append(var0);
         var11.append("(?:;([^:]*))?:");
         Matcher var23 = Pattern.compile(var11.toString(), 2).matcher(var1);
         int var5 = var4;
         if (var4 > 0) {
            var5 = var4 - 1;
         }

         if (!var23.find(var5)) {
            break;
         }

         int var8 = var23.end(0);
         String var24 = var23.group(1);
         int var6;
         String var12;
         ArrayList var14;
         String var15;
         String var16;
         boolean var21;
         if (var24 != null) {
            String[] var17 = SEMICOLON.split(var24);
            int var9 = var17.length;
            var6 = 0;
            ArrayList var13 = null;
            boolean var20 = false;
            var12 = null;
            var24 = null;

            while(true) {
               var14 = var13;
               var21 = var20;
               var16 = var12;
               var15 = var24;
               if (var6 >= var9) {
                  break;
               }

               var15 = var17[var6];
               var14 = var13;
               if (var13 == null) {
                  var14 = new ArrayList(1);
               }

               var14.add(var15);
               String[] var26 = EQUALS.split(var15, 2);
               var21 = var20;
               var15 = var12;
               var16 = var24;
               if (var26.length > 1) {
                  String var18 = var26[0];
                  String var27 = var26[1];
                  if ("ENCODING".equalsIgnoreCase(var18) && "QUOTED-PRINTABLE".equalsIgnoreCase(var27)) {
                     var21 = true;
                     var15 = var12;
                     var16 = var24;
                  } else if ("CHARSET".equalsIgnoreCase(var18)) {
                     var21 = var20;
                     var15 = var27;
                     var16 = var24;
                  } else {
                     var21 = var20;
                     var15 = var12;
                     var16 = var24;
                     if ("VALUE".equalsIgnoreCase(var18)) {
                        var16 = var27;
                        var15 = var12;
                        var21 = var20;
                     }
                  }
               }

               ++var6;
               var13 = var14;
               var20 = var21;
               var12 = var15;
               var24 = var16;
            }
         } else {
            var14 = null;
            var21 = false;
            var16 = null;
            var15 = null;
         }

         var4 = var8;

         while(true) {
            var6 = var1.indexOf(10, var4);
            if (var6 < 0) {
               break;
            }

            if (var6 < var1.length() - 1) {
               var4 = var6 + 1;
               if (var1.charAt(var4) == ' ' || var1.charAt(var4) == '\t') {
                  var4 = var6 + 2;
                  continue;
               }
            }

            if (!var21 || (var6 <= 0 || var1.charAt(var6 - 1) != '=') && (var6 < 2 || var1.charAt(var6 - 2) != '=')) {
               break;
            }

            var4 = var6 + 1;
         }

         if (var6 < 0) {
            var4 = var7;
         } else {
            var4 = var6;
            ArrayList var25 = var10;
            if (var6 > var8) {
               var25 = var10;
               if (var10 == null) {
                  var25 = new ArrayList(1);
               }

               var4 = var6;
               if (var6 > 0) {
                  var4 = var6;
                  if (var1.charAt(var6 - 1) == '\r') {
                     var4 = var6 - 1;
                  }
               }

               var12 = var1.substring(var8, var4);
               String var22 = var12;
               if (var2) {
                  var22 = var12.trim();
               }

               if (var21) {
                  var12 = decodeQuotedPrintable(var22, var16);
                  var22 = var12;
                  if (var3) {
                     var22 = UNESCAPED_SEMICOLONS.matcher(var12).replaceAll("\n").trim();
                  }
               } else {
                  var12 = var22;
                  if (var3) {
                     var12 = UNESCAPED_SEMICOLONS.matcher(var22).replaceAll("\n").trim();
                  }

                  var22 = CR_LF_SPACE_TAB.matcher(var12).replaceAll("");
                  var22 = NEWLINE_ESCAPE.matcher(var22).replaceAll("\n");
                  var22 = VCARD_ESCAPES.matcher(var22).replaceAll("$1");
               }

               var12 = var22;
               if ("uri".equals(var15)) {
                  try {
                     var12 = URI.create(var22).getSchemeSpecificPart();
                  } catch (IllegalArgumentException var19) {
                     var12 = var22;
                  }
               }

               if (var14 == null) {
                  var10 = new ArrayList(1);
                  var10.add(var12);
                  var25.add(var10);
               } else {
                  var14.add(0, var12);
                  var25.add(var14);
               }
            }

            ++var4;
            var10 = var25;
         }
      }

      return var10;
   }

   private static void maybeAppendComponent(String[] var0, int var1, StringBuilder var2) {
      if (var0[var1] != null && !var0[var1].isEmpty()) {
         if (var2.length() > 0) {
            var2.append(' ');
         }

         var2.append(var0[var1]);
      }

   }

   private static void maybeAppendFragment(ByteArrayOutputStream var0, String var1, StringBuilder var2) {
      if (var0.size() > 0) {
         byte[] var4 = var0.toByteArray();
         if (var1 == null) {
            var1 = new String(var4, StandardCharsets.UTF_8);
         } else {
            label23: {
               String var3;
               try {
                  var3 = new String(var4, var1);
               } catch (UnsupportedEncodingException var5) {
                  var1 = new String(var4, StandardCharsets.UTF_8);
                  break label23;
               }

               var1 = var3;
            }
         }

         var0.reset();
         var2.append(var1);
      }

   }

   private static String toPrimaryValue(List<String> var0) {
      return var0 != null && !var0.isEmpty() ? (String)var0.get(0) : null;
   }

   private static String[] toPrimaryValues(Collection<List<String>> var0) {
      if (var0 != null && !var0.isEmpty()) {
         ArrayList var1 = new ArrayList(var0.size());
         Iterator var3 = var0.iterator();

         while(var3.hasNext()) {
            String var2 = (String)((List)var3.next()).get(0);
            if (var2 != null && !var2.isEmpty()) {
               var1.add(var2);
            }
         }

         return (String[])var1.toArray(EMPTY_STR_ARRAY);
      } else {
         return null;
      }
   }

   private static String[] toTypes(Collection<List<String>> var0) {
      if (var0 != null && !var0.isEmpty()) {
         ArrayList var3 = new ArrayList(var0.size());
         Iterator var4 = var0.iterator();

         while(true) {
            List var5;
            String var6;
            do {
               do {
                  if (!var4.hasNext()) {
                     return (String[])var3.toArray(EMPTY_STR_ARRAY);
                  }

                  var5 = (List)var4.next();
                  var6 = (String)var5.get(0);
               } while(var6 == null);
            } while(var6.isEmpty());

            int var1 = 1;

            while(true) {
               if (var1 >= var5.size()) {
                  var6 = null;
                  break;
               }

               var6 = (String)var5.get(var1);
               int var2 = var6.indexOf(61);
               if (var2 < 0) {
                  break;
               }

               if ("TYPE".equalsIgnoreCase(var6.substring(0, var2))) {
                  var6 = var6.substring(var2 + 1);
                  break;
               }

               ++var1;
            }

            var3.add(var6);
         }
      } else {
         return null;
      }
   }

   public AddressBookParsedResult parse(Result var1) {
      String var10 = getMassagedText(var1);
      Matcher var14 = BEGIN_VCARD.matcher(var10);
      if (var14.find() && var14.start() == 0) {
         List var15 = matchVCardPrefixedField("FN", var10, true, false);
         List var2 = var15;
         if (var15 == null) {
            var2 = matchVCardPrefixedField("N", var10, true, false);
            formatNames(var2);
         }

         var15 = matchSingleVCardPrefixedField("NICKNAME", var10, true, false);
         String[] var3;
         if (var15 == null) {
            var3 = null;
         } else {
            var3 = COMMA.split((CharSequence)var15.get(0));
         }

         List var5 = matchVCardPrefixedField("TEL", var10, true, false);
         List var8 = matchVCardPrefixedField("EMAIL", var10, true, false);
         List var7 = matchSingleVCardPrefixedField("NOTE", var10, false, false);
         List var9 = matchVCardPrefixedField("ADR", var10, true, true);
         List var6 = matchSingleVCardPrefixedField("ORG", var10, true, true);
         List var4 = matchSingleVCardPrefixedField("BDAY", var10, true, false);
         if (var4 != null && !isLikeVCardDate((CharSequence)var4.get(0))) {
            var4 = null;
         }

         List var13 = matchSingleVCardPrefixedField("TITLE", var10, true, false);
         List var11 = matchVCardPrefixedField("URL", var10, true, false);
         List var12 = matchSingleVCardPrefixedField("IMPP", var10, true, false);
         var15 = matchSingleVCardPrefixedField("GEO", var10, true, false);
         String[] var16;
         if (var15 == null) {
            var16 = null;
         } else {
            var16 = SEMICOLON_OR_COMMA.split((CharSequence)var15.get(0));
         }

         if (var16 != null && var16.length != 2) {
            var16 = null;
         }

         return new AddressBookParsedResult(toPrimaryValues(var2), var3, (String)null, toPrimaryValues(var5), toTypes(var5), toPrimaryValues(var8), toTypes(var8), toPrimaryValue(var12), toPrimaryValue(var7), toPrimaryValues(var9), toTypes(var9), toPrimaryValue(var6), toPrimaryValue(var4), toPrimaryValue(var13), toPrimaryValues(var11), var16);
      } else {
         return null;
      }
   }
}
