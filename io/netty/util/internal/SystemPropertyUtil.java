package io.netty.util.internal;

import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.security.AccessController;
import java.security.PrivilegedAction;
import java.util.Objects;

public final class SystemPropertyUtil {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(SystemPropertyUtil.class);

   private SystemPropertyUtil() {
   }

   public static boolean contains(String var0) {
      boolean var1;
      if (get(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static String get(String var0) {
      return get(var0, (String)null);
   }

   public static String get(String var0, String var1) {
      Objects.requireNonNull(var0, "key");
      if (!var0.isEmpty()) {
         Object var2 = null;

         String var5;
         label45: {
            try {
               if (System.getSecurityManager() == null) {
                  var5 = System.getProperty(var0);
                  break label45;
               }

               PrivilegedAction var3 = new PrivilegedAction<String>(var0) {
                  final String val$key;

                  {
                     this.val$key = var1;
                  }

                  public String run() {
                     return System.getProperty(this.val$key);
                  }
               };
               var5 = (String)AccessController.doPrivileged(var3);
            } catch (SecurityException var4) {
               logger.warn("Unable to retrieve a system property '{}'; default values will be used.", var0, var4);
               var0 = (String)var2;
               return var0 == null ? var1 : var0;
            }

            var0 = var5;
            return var0 == null ? var1 : var0;
         }

         var0 = var5;
         return var0 == null ? var1 : var0;
      } else {
         throw new IllegalArgumentException("key must not be empty.");
      }
   }

   public static boolean getBoolean(String var0, boolean var1) {
      String var2 = get(var0);
      if (var2 == null) {
         return var1;
      } else {
         var2 = var2.trim().toLowerCase();
         if (var2.isEmpty()) {
            return var1;
         } else if (!"true".equals(var2) && !"yes".equals(var2) && !"1".equals(var2)) {
            if (!"false".equals(var2) && !"no".equals(var2) && !"0".equals(var2)) {
               logger.warn("Unable to parse the boolean system property '{}':{} - using the default value: {}", var0, var2, var1);
               return var1;
            } else {
               return false;
            }
         } else {
            return true;
         }
      }
   }

   public static int getInt(String var0, int var1) {
      String var3 = get(var0);
      if (var3 == null) {
         return var1;
      } else {
         String var4 = var3.trim();

         try {
            int var2 = Integer.parseInt(var4);
            return var2;
         } catch (Exception var5) {
            logger.warn("Unable to parse the integer system property '{}':{} - using the default value: {}", var0, var4, var1);
            return var1;
         }
      }
   }

   public static long getLong(String var0, long var1) {
      String var5 = get(var0);
      if (var5 == null) {
         return var1;
      } else {
         var5 = var5.trim();

         try {
            long var3 = Long.parseLong(var5);
            return var3;
         } catch (Exception var7) {
            logger.warn("Unable to parse the long integer system property '{}':{} - using the default value: {}", var0, var5, var1);
            return var1;
         }
      }
   }
}
