package com.alibaba.sdk.android.logger.b;

import com.alibaba.sdk.android.logger.LogLevel;

public class b {
   private static final LogLevel a;
   private boolean b = true;
   private LogLevel c;

   static {
      a = LogLevel.WARN;
   }

   public b() {
      this.c = a;
   }

   public void a(LogLevel var1) {
      this.c = var1;
   }

   public void a(boolean var1) {
      this.b = var1;
   }

   public boolean b(LogLevel var1) {
      boolean var2;
      if (this.b && var1.ordinal() >= this.c.ordinal()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
