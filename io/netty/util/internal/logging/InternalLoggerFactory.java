package io.netty.util.internal.logging;

import java.util.Objects;

public abstract class InternalLoggerFactory {
   private static volatile InternalLoggerFactory defaultFactory;

   public static InternalLoggerFactory getDefaultFactory() {
      if (defaultFactory == null) {
         defaultFactory = newDefaultFactory(InternalLoggerFactory.class.getName());
      }

      return defaultFactory;
   }

   public static InternalLogger getInstance(Class<?> var0) {
      return getInstance(var0.getName());
   }

   public static InternalLogger getInstance(String var0) {
      return getDefaultFactory().newInstance(var0);
   }

   private static InternalLoggerFactory newDefaultFactory(String var0) {
      boolean var7 = false;

      InternalLoggerFactory var10;
      try {
         var7 = true;
         Slf4JLoggerFactory var1 = new Slf4JLoggerFactory(true);
         var1.newInstance(var0).debug("Using SLF4J as the default logging framework");
         var7 = false;
      } finally {
         if (var7) {
            boolean var4 = false;

            try {
               var4 = true;
               var10 = Log4JLoggerFactory.INSTANCE;
               var10.newInstance(var0).debug("Using Log4J as the default logging framework");
               var4 = false;
            } finally {
               if (var4) {
                  var10 = JdkLoggerFactory.INSTANCE;
                  var10.newInstance(var0).debug("Using java.util.logging as the default logging framework");
                  return var10;
               }
            }

            return var10;
         }
      }

      return var10;
   }

   public static void setDefaultFactory(InternalLoggerFactory var0) {
      Objects.requireNonNull(var0, "defaultFactory");
      defaultFactory = var0;
   }

   protected abstract InternalLogger newInstance(String var1);
}
