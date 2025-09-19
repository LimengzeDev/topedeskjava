package io.netty.util.internal;

import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.PrintStream;
import java.util.Iterator;
import java.util.List;

public final class ThrowableUtil {
   private ThrowableUtil() {
   }

   public static void addSuppressed(Throwable var0, Throwable var1) {
      if (haveSuppressed()) {
         var0.addSuppressed(var1);
      }
   }

   public static void addSuppressed(Throwable var0, List<Throwable> var1) {
      Iterator var2 = var1.iterator();

      while(var2.hasNext()) {
         addSuppressed(var0, (Throwable)var2.next());
      }

   }

   public static void addSuppressedAndClear(Throwable var0, List<Throwable> var1) {
      addSuppressed(var0, var1);
      var1.clear();
   }

   public static boolean haveSuppressed() {
      boolean var0;
      if (PlatformDependent.javaVersion() >= 7) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static String stackTraceToString(Throwable var0) {
      ByteArrayOutputStream var1 = new ByteArrayOutputStream();
      PrintStream var2 = new PrintStream(var1);
      var0.printStackTrace(var2);
      var2.flush();

      String var8;
      try {
         var8 = new String(var1.toByteArray());
      } finally {
         try {
            var1.close();
         } catch (IOException var6) {
         }

      }

      return var8;
   }

   public static <T extends Throwable> T unknownStackTrace(T var0, Class<?> var1, String var2) {
      var0.setStackTrace(new StackTraceElement[]{new StackTraceElement(var1.getName(), var2, (String)null, -1)});
      return var0;
   }
}
