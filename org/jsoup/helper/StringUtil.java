package org.jsoup.helper;

import java.net.MalformedURLException;
import java.net.URL;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public final class StringUtil {
   private static final int MaxCachedBuilderSize = 8192;
   static final String[] padding = new String[]{"", " ", "  ", "   ", "    ", "     ", "      ", "       ", "        ", "         ", "          ", "           ", "            ", "             ", "              ", "               ", "                ", "                 ", "                  ", "                   ", "                    "};
   private static final ThreadLocal<StringBuilder> stringLocal = new ThreadLocal<StringBuilder>() {
      protected StringBuilder initialValue() {
         return new StringBuilder(8192);
      }
   };

   public static void appendNormalisedWhitespace(StringBuilder var0, String var1, boolean var2) {
      int var8 = var1.length();
      int var4 = 0;
      boolean var5 = false;

      boolean var3;
      for(boolean var7 = false; var4 < var8; var7 = var3) {
         int var9 = var1.codePointAt(var4);
         boolean var6;
         if (isActuallyWhitespace(var9)) {
            label22: {
               if (var2) {
                  var6 = var5;
                  var3 = var7;
                  if (!var5) {
                     break label22;
                  }
               }

               if (var7) {
                  var6 = var5;
                  var3 = var7;
               } else {
                  var0.append(' ');
                  var3 = true;
                  var6 = var5;
               }
            }
         } else {
            var6 = var5;
            var3 = var7;
            if (!isInvisibleChar(var9)) {
               var0.appendCodePoint(var9);
               var6 = true;
               var3 = false;
            }
         }

         var4 += Character.charCount(var9);
         var5 = var6;
      }

   }

   public static boolean in(String var0, String... var1) {
      int var3 = var1.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var1[var2].equals(var0)) {
            return true;
         }
      }

      return false;
   }

   public static boolean inSorted(String var0, String[] var1) {
      boolean var2;
      if (Arrays.binarySearch(var1, var0) >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean isActuallyWhitespace(int var0) {
      boolean var1;
      if (var0 != 32 && var0 != 9 && var0 != 10 && var0 != 12 && var0 != 13 && var0 != 160) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isBlank(String var0) {
      if (var0 != null && var0.length() != 0) {
         int var2 = var0.length();

         for(int var1 = 0; var1 < var2; ++var1) {
            if (!isWhitespace(var0.codePointAt(var1))) {
               return false;
            }
         }
      }

      return true;
   }

   public static boolean isInvisibleChar(int var0) {
      boolean var1;
      if (Character.getType(var0) != 16 || var0 != 8203 && var0 != 8204 && var0 != 8205 && var0 != 173) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isNumeric(String var0) {
      if (var0 != null && var0.length() != 0) {
         int var2 = var0.length();

         for(int var1 = 0; var1 < var2; ++var1) {
            if (!Character.isDigit(var0.codePointAt(var1))) {
               return false;
            }
         }

         return true;
      } else {
         return false;
      }
   }

   public static boolean isWhitespace(int var0) {
      boolean var1;
      if (var0 != 32 && var0 != 9 && var0 != 10 && var0 != 12 && var0 != 13) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static String join(Collection var0, String var1) {
      return join(var0.iterator(), var1);
   }

   public static String join(Iterator var0, String var1) {
      if (!var0.hasNext()) {
         return "";
      } else {
         String var3 = var0.next().toString();
         if (!var0.hasNext()) {
            return var3;
         } else {
            StringBuilder var2 = new StringBuilder(64);
            var2.append(var3);

            while(var0.hasNext()) {
               var2.append(var1);
               var2.append(var0.next());
            }

            return var2.toString();
         }
      }
   }

   public static String join(String[] var0, String var1) {
      return join((Collection)Arrays.asList(var0), var1);
   }

   public static String normaliseWhitespace(String var0) {
      StringBuilder var1 = stringBuilder();
      appendNormalisedWhitespace(var1, var0, false);
      return var1.toString();
   }

   public static String padding(int var0) {
      if (var0 < 0) {
         throw new IllegalArgumentException("width must be > 0");
      } else {
         String[] var2 = padding;
         if (var0 < var2.length) {
            return var2[var0];
         } else {
            char[] var3 = new char[var0];

            for(int var1 = 0; var1 < var0; ++var1) {
               var3[var1] = ' ';
            }

            return String.valueOf(var3);
         }
      }
   }

   public static String resolve(String var0, String var1) {
      boolean var10001;
      URL var2;
      try {
         var2 = new URL(var0);
      } catch (MalformedURLException var5) {
         try {
            URL var6 = new URL(var1);
            var0 = var6.toExternalForm();
            return var0;
         } catch (MalformedURLException var3) {
            var10001 = false;
            return "";
         }
      }

      try {
         return resolve(var2, var1).toExternalForm();
      } catch (MalformedURLException var4) {
         var10001 = false;
         return "";
      }
   }

   public static URL resolve(URL var0, String var1) throws MalformedURLException {
      String var3 = var1;
      if (var1.startsWith("?")) {
         StringBuilder var7 = new StringBuilder();
         var7.append(var0.getPath());
         var7.append(var1);
         var3 = var7.toString();
      }

      URL var6 = var0;
      if (var3.indexOf(46) == 0) {
         var6 = var0;
         if (var0.getFile().indexOf(47) != 0) {
            String var4 = var0.getProtocol();
            var1 = var0.getHost();
            int var2 = var0.getPort();
            StringBuilder var5 = new StringBuilder();
            var5.append("/");
            var5.append(var0.getFile());
            var6 = new URL(var4, var1, var2, var5.toString());
         }
      }

      return new URL(var6, var3);
   }

   public static StringBuilder stringBuilder() {
      ThreadLocal var1 = stringLocal;
      StringBuilder var0 = (StringBuilder)var1.get();
      if (var0.length() > 8192) {
         var0 = new StringBuilder(8192);
         var1.set(var0);
      } else {
         var0.delete(0, var0.length());
      }

      return var0;
   }
}
