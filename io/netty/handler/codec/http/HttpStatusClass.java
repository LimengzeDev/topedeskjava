package io.netty.handler.codec.http;

import io.netty.util.AsciiString;

public enum HttpStatusClass {
   private static final HttpStatusClass[] $VALUES;
   CLIENT_ERROR,
   INFORMATIONAL,
   REDIRECTION,
   SERVER_ERROR,
   SUCCESS,
   UNKNOWN;

   private final AsciiString defaultReasonPhrase;
   private final int max;
   private final int min;

   static {
      HttpStatusClass var3 = new HttpStatusClass("INFORMATIONAL", 0, 100, 200, "Informational");
      INFORMATIONAL = var3;
      HttpStatusClass var4 = new HttpStatusClass("SUCCESS", 1, 200, 300, "Success");
      SUCCESS = var4;
      HttpStatusClass var1 = new HttpStatusClass("REDIRECTION", 2, 300, 400, "Redirection");
      REDIRECTION = var1;
      HttpStatusClass var0 = new HttpStatusClass("CLIENT_ERROR", 3, 400, 500, "Client Error");
      CLIENT_ERROR = var0;
      HttpStatusClass var2 = new HttpStatusClass("SERVER_ERROR", 4, 500, 600, "Server Error");
      SERVER_ERROR = var2;
      HttpStatusClass var5 = new HttpStatusClass("UNKNOWN", 5, 0, 0, "Unknown Status") {
         public boolean contains(int var1) {
            boolean var2;
            if (var1 >= 100 && var1 < 600) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }
      };
      UNKNOWN = var5;
      $VALUES = new HttpStatusClass[]{var3, var4, var1, var0, var2, var5};
   }

   private HttpStatusClass(int var3, int var4, String var5) {
      this.min = var3;
      this.max = var4;
      this.defaultReasonPhrase = AsciiString.cached(var5);
   }

   // $FF: synthetic method
   HttpStatusClass(int var3, int var4, String var5, Object var6) {
      this(var3, var4, var5);
   }

   private static int digit(char var0) {
      return var0 - 48;
   }

   private static boolean isDigit(char var0) {
      boolean var1;
      if (var0 >= '0' && var0 <= '9') {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static HttpStatusClass valueOf(int var0) {
      HttpStatusClass var1 = INFORMATIONAL;
      if (var1.contains(var0)) {
         return var1;
      } else {
         var1 = SUCCESS;
         if (var1.contains(var0)) {
            return var1;
         } else {
            var1 = REDIRECTION;
            if (var1.contains(var0)) {
               return var1;
            } else {
               var1 = CLIENT_ERROR;
               if (var1.contains(var0)) {
                  return var1;
               } else {
                  var1 = SERVER_ERROR;
                  return var1.contains(var0) ? var1 : UNKNOWN;
               }
            }
         }
      }
   }

   public static HttpStatusClass valueOf(CharSequence var0) {
      if (var0 != null && var0.length() == 3) {
         char var1 = var0.charAt(0);
         HttpStatusClass var2;
         if (isDigit(var1) && isDigit(var0.charAt(1)) && isDigit(var0.charAt(2))) {
            var2 = valueOf(digit(var1) * 100);
         } else {
            var2 = UNKNOWN;
         }

         return var2;
      } else {
         return UNKNOWN;
      }
   }

   public boolean contains(int var1) {
      boolean var2;
      if (var1 >= this.min && var1 < this.max) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   AsciiString defaultReasonPhrase() {
      return this.defaultReasonPhrase;
   }
}
