package io.netty.util;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.SystemPropertyUtil;
import java.util.Locale;

public final class NettyRuntime {
   private static final AvailableProcessorsHolder holder = new AvailableProcessorsHolder();

   private NettyRuntime() {
   }

   public static int availableProcessors() {
      return holder.availableProcessors();
   }

   public static void setAvailableProcessors(int var0) {
      holder.setAvailableProcessors(var0);
   }

   static class AvailableProcessorsHolder {
      private int availableProcessors;

      int availableProcessors() {
         synchronized(this){}

         int var1;
         try {
            if (this.availableProcessors == 0) {
               this.setAvailableProcessors(SystemPropertyUtil.getInt("io.netty.availableProcessors", Runtime.getRuntime().availableProcessors()));
            }

            var1 = this.availableProcessors;
         } finally {
            ;
         }

         return var1;
      }

      void setAvailableProcessors(int var1) {
         synchronized(this){}

         try {
            ObjectUtil.checkPositive(var1, "availableProcessors");
            if (this.availableProcessors != 0) {
               String var3 = String.format(Locale.ROOT, "availableProcessors is already set to [%d], rejecting [%d]", this.availableProcessors, var1);
               IllegalStateException var2 = new IllegalStateException(var3);
               throw var2;
            }

            this.availableProcessors = var1;
         } finally {
            ;
         }

      }
   }
}
