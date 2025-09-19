package com.google.zxing.client.result;

import com.google.zxing.Result;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Pattern;

public abstract class ResultParser {
   private static final Pattern AMPERSAND = Pattern.compile("&");
   private static final String BYTE_ORDER_MARK = "\ufeff";
   private static final Pattern DIGITS = Pattern.compile("\\d+");
   static final String[] EMPTY_STR_ARRAY = new String[0];
   private static final Pattern EQUALS = Pattern.compile("=");
   private static final ResultParser[] PARSERS = new ResultParser[]{new BookmarkDoCoMoResultParser(), new AddressBookDoCoMoResultParser(), new EmailDoCoMoResultParser(), new AddressBookAUResultParser(), new VCardResultParser(), new BizcardResultParser(), new VEventResultParser(), new EmailAddressResultParser(), new SMTPResultParser(), new TelResultParser(), new SMSMMSResultParser(), new SMSTOMMSTOResultParser(), new GeoResultParser(), new WifiResultParser(), new URLTOResultParser(), new URIResultParser(), new ISBNResultParser(), new ProductResultParser(), new ExpandedProductResultParser(), new VINResultParser()};

   private static void appendKeyValue(CharSequence var0, Map<String, String> var1) {
      String[] var2 = EQUALS.split(var0, 2);
      if (var2.length == 2) {
         String var4 = var2[0];
         String var5 = var2[1];

         try {
            var1.put(var4, urlDecode(var5));
         } catch (IllegalArgumentException var3) {
         }
      }

   }

   private static int countPrecedingBackslashes(CharSequence var0, int var1) {
      --var1;

      int var2;
      for(var2 = 0; var1 >= 0 && var0.charAt(var1) == '\\'; --var1) {
         ++var2;
      }

      return var2;
   }

   protected static String getMassagedText(Result var0) {
      String var1 = var0.getText();
      String var2 = var1;
      if (var1.startsWith("\ufeff")) {
         var2 = var1.substring(1);
      }

      return var2;
   }

   protected static boolean isStringOfDigits(CharSequence var0, int var1) {
      return var0 != null && var1 > 0 && var1 == var0.length() && DIGITS.matcher(var0).matches();
   }

   protected static boolean isSubstringOfDigits(CharSequence var0, int var1, int var2) {
      if (var0 != null && var2 > 0) {
         var2 += var1;
         if (var0.length() >= var2 && DIGITS.matcher(var0.subSequence(var1, var2)).matches()) {
            return true;
         }
      }

      return false;
   }

   static String[] matchPrefixedField(String var0, String var1, char var2, boolean var3) {
      int var7 = var1.length();
      ArrayList var8 = null;
      int var4 = 0;

      label52:
      while(var4 < var7) {
         var4 = var1.indexOf(var0, var4);
         if (var4 < 0) {
            break;
         }

         int var6 = var4 + var0.length();
         boolean var5 = true;
         var4 = var6;

         while(true) {
            while(true) {
               if (!var5) {
                  continue label52;
               }

               var4 = var1.indexOf(var2, var4);
               if (var4 < 0) {
                  var4 = var1.length();
               } else {
                  if (countPrecedingBackslashes(var1, var4) % 2 != 0) {
                     ++var4;
                     continue;
                  }

                  ArrayList var9 = var8;
                  if (var8 == null) {
                     var9 = new ArrayList(3);
                  }

                  String var10 = unescapeBackslash(var1.substring(var6, var4));
                  String var11 = var10;
                  if (var3) {
                     var11 = var10.trim();
                  }

                  if (!var11.isEmpty()) {
                     var9.add(var11);
                  }

                  ++var4;
                  var8 = var9;
               }

               var5 = false;
            }
         }
      }

      return var8 != null && !var8.isEmpty() ? (String[])var8.toArray(EMPTY_STR_ARRAY) : null;
   }

   static String matchSinglePrefixedField(String var0, String var1, char var2, boolean var3) {
      String[] var4 = matchPrefixedField(var0, var1, var2, var3);
      return var4 == null ? null : var4[0];
   }

   protected static void maybeAppend(String var0, StringBuilder var1) {
      if (var0 != null) {
         var1.append('\n');
         var1.append(var0);
      }

   }

   protected static void maybeAppend(String[] var0, StringBuilder var1) {
      if (var0 != null) {
         int var3 = var0.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            String var4 = var0[var2];
            var1.append('\n');
            var1.append(var4);
         }
      }

   }

   protected static String[] maybeWrap(String var0) {
      return var0 == null ? null : new String[]{var0};
   }

   protected static int parseHexDigit(char var0) {
      if (var0 >= '0' && var0 <= '9') {
         return var0 - 48;
      } else {
         byte var1 = 97;
         if (var0 < 'a' || var0 > 'f') {
            var1 = 65;
            if (var0 < 'A' || var0 > 'F') {
               return -1;
            }
         }

         return var0 - var1 + 10;
      }
   }

   static Map<String, String> parseNameValuePairs(String var0) {
      int var1 = var0.indexOf(63);
      if (var1 < 0) {
         return null;
      } else {
         HashMap var3 = new HashMap(3);
         String[] var4 = AMPERSAND.split(var0.substring(var1 + 1));
         int var2 = var4.length;

         for(var1 = 0; var1 < var2; ++var1) {
            appendKeyValue(var4[var1], var3);
         }

         return var3;
      }
   }

   public static ParsedResult parseResult(Result var0) {
      ResultParser[] var4 = PARSERS;
      int var2 = var4.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         ParsedResult var3 = var4[var1].parse(var0);
         if (var3 != null) {
            return var3;
         }
      }

      return new TextParsedResult(var0.getText(), (String)null);
   }

   protected static String unescapeBackslash(String var0) {
      int var3 = var0.indexOf(92);
      if (var3 < 0) {
         return var0;
      } else {
         int var4 = var0.length();
         StringBuilder var5 = new StringBuilder(var4 - 1);
         var5.append(var0.toCharArray(), 0, var3);

         for(boolean var2 = false; var3 < var4; ++var3) {
            char var1 = var0.charAt(var3);
            if (!var2 && var1 == '\\') {
               var2 = true;
            } else {
               var5.append(var1);
               var2 = false;
            }
         }

         return var5.toString();
      }
   }

   static String urlDecode(String var0) {
      try {
         var0 = URLDecoder.decode(var0, "UTF-8");
         return var0;
      } catch (UnsupportedEncodingException var1) {
         throw new IllegalStateException(var1);
      }
   }

   public abstract ParsedResult parse(Result var1);
}
