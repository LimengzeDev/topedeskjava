package org.mockito.internal.util;

import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringUtil {
   private static final Pattern CAPS = Pattern.compile("([A-Z\\d][^A-Z\\d]*)");

   private StringUtil() {
   }

   private static String decamelizeClassName(String var0) {
      Matcher var1 = CAPS.matcher(var0);
      StringBuilder var2 = new StringBuilder();

      while(var1.find()) {
         if (var2.length() == 0) {
            var2.append(var1.group());
         } else {
            var2.append(" ");
            var2.append(var1.group().toLowerCase());
         }
      }

      return var2.toString();
   }

   public static String decamelizeMatcherName(String var0) {
      if (var0.length() == 0) {
         return "<custom argument matcher>";
      } else {
         String var1 = decamelizeClassName(var0);
         if (var1.length() == 0) {
            StringBuilder var3 = new StringBuilder();
            var3.append("<");
            var3.append(var0);
            var3.append(">");
            return var3.toString();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("<");
            var2.append(var1);
            var2.append(">");
            return var2.toString();
         }
      }
   }

   public static String join(String var0, String var1, Collection<?> var2) {
      if (var2.isEmpty()) {
         return "";
      } else {
         StringBuilder var4 = new StringBuilder(var0);
         Iterator var5 = var2.iterator();

         while(var5.hasNext()) {
            Object var3 = var5.next();
            var4.append(var1);
            var4.append(var3);
            var4.append("\n");
         }

         return var4.substring(0, var4.length() - 1);
      }
   }

   public static String join(String var0, Collection<?> var1) {
      return join(var0, "", var1);
   }

   public static String join(Object... var0) {
      return join("\n", Arrays.asList(var0));
   }

   public static String removeFirstLine(String var0) {
      return var0.replaceFirst(".*?\n", "");
   }
}
