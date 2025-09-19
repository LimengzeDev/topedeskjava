package com.bumptech.glide.util.pool;

import java.util.concurrent.atomic.AtomicInteger;

public final class GlideTrace {
   private static final AtomicInteger COOKIE_CREATOR;
   private static final int MAX_LENGTH = 127;
   private static final boolean TRACING_ENABLED = false;

   private GlideTrace() {
   }

   public static void beginSection(String var0) {
   }

   public static int beginSectionAsync(String var0) {
      return -1;
   }

   public static void beginSectionFormat(String var0, Object var1) {
   }

   public static void beginSectionFormat(String var0, Object var1, Object var2) {
   }

   public static void beginSectionFormat(String var0, Object var1, Object var2, Object var3) {
   }

   public static void endSection() {
   }

   public static void endSectionAsync(String var0, int var1) {
   }

   private static String truncateTag(String var0) {
      String var1 = var0;
      if (var0.length() > 127) {
         var1 = var0.substring(0, 126);
      }

      return var1;
   }
}
