package com.lzy.okgo.interceptor;

import java.io.IOException;
import java.nio.charset.Charset;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.logging.Logger;
import okhttp3.Connection;
import okhttp3.Interceptor;
import okhttp3.MediaType;
import okhttp3.Request;
import okhttp3.Response;

public class HttpLoggingInterceptor implements Interceptor {
   private static final Charset UTF8 = Charset.forName("UTF-8");
   private java.util.logging.Level colorLevel;
   private Logger logger;
   private volatile Level printLevel;

   public HttpLoggingInterceptor(String var1) {
      this.printLevel = HttpLoggingInterceptor.Level.NONE;
      this.logger = Logger.getLogger(var1);
   }

   private void bodyToString(Request param1) {
      // $FF: Couldn't be decompiled
   }

   private static Charset getCharset(MediaType var0) {
      Charset var2;
      if (var0 != null) {
         var2 = var0.charset(UTF8);
      } else {
         var2 = UTF8;
      }

      Charset var1 = var2;
      if (var2 == null) {
         var1 = UTF8;
      }

      return var1;
   }

   private static boolean isPlaintext(MediaType var0) {
      if (var0 == null) {
         return false;
      } else if (var0.type() != null && var0.type().equals("text")) {
         return true;
      } else {
         String var1 = var0.subtype();
         if (var1 != null) {
            var1 = var1.toLowerCase();
            if (var1.contains("x-www-form-urlencoded") || var1.contains("json") || var1.contains("xml") || var1.contains("html")) {
               return true;
            }
         }

         return false;
      }
   }

   private void log(String var1) {
      this.logger.log(this.colorLevel, var1);
   }

   private void logForRequest(Request param1, Connection param2) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private Response logForResponse(Response param1, long param2) {
      // $FF: Couldn't be decompiled
   }

   public Response intercept(Interceptor.Chain var1) throws IOException {
      Request var4 = var1.request();
      if (this.printLevel == HttpLoggingInterceptor.Level.NONE) {
         return var1.proceed(var4);
      } else {
         this.logForRequest(var4, var1.connection());
         long var2 = System.nanoTime();

         Response var7;
         try {
            var7 = var1.proceed(var4);
         } catch (Exception var5) {
            StringBuilder var6 = new StringBuilder();
            var6.append("<-- HTTP FAILED: ");
            var6.append(var5);
            this.log(var6.toString());
            throw var5;
         }

         return this.logForResponse(var7, TimeUnit.NANOSECONDS.toMillis(System.nanoTime() - var2));
      }
   }

   public void setColorLevel(java.util.logging.Level var1) {
      this.colorLevel = var1;
   }

   public void setPrintLevel(Level var1) {
      Objects.requireNonNull(this.printLevel, "printLevel == null. Use Level.NONE instead.");
      this.printLevel = var1;
   }

   public static enum Level {
      private static final Level[] $VALUES;
      BASIC,
      BODY,
      HEADERS,
      NONE;

      static {
         Level var0 = new Level("NONE", 0);
         NONE = var0;
         Level var3 = new Level("BASIC", 1);
         BASIC = var3;
         Level var1 = new Level("HEADERS", 2);
         HEADERS = var1;
         Level var2 = new Level("BODY", 3);
         BODY = var2;
         $VALUES = new Level[]{var0, var3, var1, var2};
      }
   }
}
