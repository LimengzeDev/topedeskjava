package kotlin.reflect.jvm.internal.impl.util.capitalizeDecapitalize;

import java.util.Iterator;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

public final class CapitalizeDecapitalizeKt {
   public static final String capitalizeAsciiOnly(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2 = ((CharSequence)var0).length();
      boolean var3 = false;
      boolean var5;
      if (var2 == 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         return var0;
      } else {
         char var1 = var0.charAt(0);
         var5 = var3;
         if ('a' <= var1) {
            var5 = var3;
            if (var1 < '{') {
               var5 = true;
            }
         }

         String var4 = var0;
         if (var5) {
            var1 = Character.toUpperCase(var1);
            var0 = var0.substring(1);
            Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).substring(startIndex)");
            StringBuilder var6 = new StringBuilder();
            var6.append(var1);
            var6.append(var0);
            var4 = var6.toString();
         }

         return var4;
      }
   }

   public static final String decapitalizeAsciiOnly(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var2 = ((CharSequence)var0).length();
      boolean var3 = false;
      boolean var6;
      if (var2 == 0) {
         var6 = true;
      } else {
         var6 = false;
      }

      if (var6) {
         return var0;
      } else {
         char var1 = var0.charAt(0);
         var6 = var3;
         if ('A' <= var1) {
            var6 = var3;
            if (var1 < '[') {
               var6 = true;
            }
         }

         String var4 = var0;
         if (var6) {
            var1 = Character.toLowerCase(var1);
            var4 = var0.substring(1);
            Intrinsics.checkNotNullExpressionValue(var4, "this as java.lang.String).substring(startIndex)");
            StringBuilder var5 = new StringBuilder();
            var5.append(var1);
            var5.append(var4);
            var4 = var5.toString();
         }

         return var4;
      }
   }

   public static final String decapitalizeSmartForCompiler(String var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      CharSequence var5 = (CharSequence)var0;
      boolean var3;
      if (var5.length() == 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var4 = var0;
      if (!var3) {
         if (!isUpperCaseCharAt(var0, 0, var1)) {
            var4 = var0;
         } else {
            StringBuilder var8;
            if (var0.length() != 1 && isUpperCaseCharAt(var0, 1, var1)) {
               Iterator var7 = ((Iterable)StringsKt.getIndices(var5)).iterator();

               Object var10;
               do {
                  if (!var7.hasNext()) {
                     var10 = null;
                     break;
                  }

                  var10 = var7.next();
               } while(!(isUpperCaseCharAt(var0, ((Number)var10).intValue(), var1) ^ true));

               Integer var11 = (Integer)var10;
               if (var11 != null) {
                  int var6 = var11 - 1;
                  var8 = new StringBuilder();
                  String var9 = var0.substring(0, var6);
                  Intrinsics.checkNotNullExpressionValue(var9, "this as java.lang.String…ing(startIndex, endIndex)");
                  var8.append(toLowerCase(var9, var1));
                  var0 = var0.substring(var6);
                  Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).substring(startIndex)");
                  var8.append(var0);
                  return var8.toString();
               }

               return toLowerCase(var0, var1);
            }

            if (var1) {
               var4 = decapitalizeAsciiOnly(var0);
            } else {
               if (var5.length() > 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               var4 = var0;
               if (var3) {
                  char var2 = Character.toLowerCase(var0.charAt(0));
                  var0 = var0.substring(1);
                  Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).substring(startIndex)");
                  var8 = new StringBuilder();
                  var8.append(var2);
                  var8.append(var0);
                  var4 = var8.toString();
               }
            }
         }
      }

      return var4;
   }

   private static final boolean isUpperCaseCharAt(String var0, int var1, boolean var2) {
      char var3 = var0.charAt(var1);
      boolean var4 = false;
      if (var2) {
         var2 = var4;
         if ('A' <= var3) {
            var2 = var4;
            if (var3 < '[') {
               var2 = true;
            }
         }
      } else {
         var2 = Character.isUpperCase(var3);
      }

      return var2;
   }

   private static final String toLowerCase(String var0, boolean var1) {
      if (var1) {
         var0 = toLowerCaseAsciiOnly(var0);
      } else {
         var0 = var0.toLowerCase(Locale.ROOT);
         Intrinsics.checkNotNullExpressionValue(var0, "this as java.lang.String).toLowerCase(Locale.ROOT)");
      }

      return var0;
   }

   public static final String toLowerCaseAsciiOnly(String var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      StringBuilder var6 = new StringBuilder(var0.length());
      int var5 = var0.length();

      for(int var3 = 0; var3 < var5; ++var3) {
         char var2 = var0.charAt(var3);
         boolean var4;
         if ('A' <= var2 && var2 < '[') {
            var4 = true;
         } else {
            var4 = false;
         }

         char var1 = var2;
         if (var4) {
            var1 = Character.toLowerCase(var2);
         }

         var6.append(var1);
      }

      var0 = var6.toString();
      Intrinsics.checkNotNullExpressionValue(var0, "builder.toString()");
      return var0;
   }
}
