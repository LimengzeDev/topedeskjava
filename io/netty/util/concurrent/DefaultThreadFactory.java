package io.netty.util.concurrent;

import io.netty.util.internal.StringUtil;
import java.util.Locale;
import java.util.Objects;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class DefaultThreadFactory implements ThreadFactory {
   private static final AtomicInteger poolId = new AtomicInteger();
   private final boolean daemon;
   private final AtomicInteger nextId;
   private final String prefix;
   private final int priority;
   protected final ThreadGroup threadGroup;

   public DefaultThreadFactory(Class<?> var1) {
      this((Class)var1, false, 5);
   }

   public DefaultThreadFactory(Class<?> var1, int var2) {
      this(var1, false, var2);
   }

   public DefaultThreadFactory(Class<?> var1, boolean var2) {
      this((Class)var1, var2, 5);
   }

   public DefaultThreadFactory(Class<?> var1, boolean var2, int var3) {
      this(toPoolName(var1), var2, var3);
   }

   public DefaultThreadFactory(String var1) {
      this((String)var1, false, 5);
   }

   public DefaultThreadFactory(String var1, int var2) {
      this(var1, false, var2);
   }

   public DefaultThreadFactory(String var1, boolean var2) {
      this((String)var1, var2, 5);
   }

   public DefaultThreadFactory(String var1, boolean var2, int var3) {
      ThreadGroup var4;
      if (System.getSecurityManager() == null) {
         var4 = Thread.currentThread().getThreadGroup();
      } else {
         var4 = System.getSecurityManager().getThreadGroup();
      }

      this(var1, var2, var3, var4);
   }

   public DefaultThreadFactory(String var1, boolean var2, int var3, ThreadGroup var4) {
      this.nextId = new AtomicInteger();
      Objects.requireNonNull(var1, "poolName");
      if (var3 >= 1 && var3 <= 10) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var1);
         var5.append('-');
         var5.append(poolId.incrementAndGet());
         var5.append('-');
         this.prefix = var5.toString();
         this.daemon = var2;
         this.priority = var3;
         this.threadGroup = var4;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("priority: ");
         var6.append(var3);
         var6.append(" (expected: Thread.MIN_PRIORITY <= priority <= Thread.MAX_PRIORITY)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   public static String toPoolName(Class<?> var0) {
      Objects.requireNonNull(var0, "poolType");
      String var2 = StringUtil.simpleClassName(var0);
      int var1 = var2.length();
      if (var1 != 0) {
         if (var1 != 1) {
            String var3 = var2;
            if (Character.isUpperCase(var2.charAt(0))) {
               var3 = var2;
               if (Character.isLowerCase(var2.charAt(1))) {
                  StringBuilder var4 = new StringBuilder();
                  var4.append(Character.toLowerCase(var2.charAt(0)));
                  var4.append(var2.substring(1));
                  var3 = var4.toString();
               }
            }

            return var3;
         } else {
            return var2.toLowerCase(Locale.US);
         }
      } else {
         return "unknown";
      }
   }

   public Thread newThread(Runnable var1) {
      var1 = FastThreadLocalRunnable.wrap(var1);
      StringBuilder var6 = new StringBuilder();
      var6.append(this.prefix);
      var6.append(this.nextId.incrementAndGet());
      Thread var11 = this.newThread(var1, var6.toString());

      boolean var10001;
      boolean var4;
      boolean var5;
      try {
         var5 = var11.isDaemon();
         var4 = this.daemon;
      } catch (Exception var10) {
         var10001 = false;
         return var11;
      }

      if (var5 != var4) {
         try {
            var11.setDaemon(var4);
         } catch (Exception var9) {
            var10001 = false;
            return var11;
         }
      }

      int var2;
      int var3;
      try {
         var2 = var11.getPriority();
         var3 = this.priority;
      } catch (Exception var8) {
         var10001 = false;
         return var11;
      }

      if (var2 != var3) {
         try {
            var11.setPriority(var3);
         } catch (Exception var7) {
            var10001 = false;
         }
      }

      return var11;
   }

   protected Thread newThread(Runnable var1, String var2) {
      return new FastThreadLocalThread(this.threadGroup, var1, var2);
   }
}
