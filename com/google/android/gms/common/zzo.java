package com.google.android.gms.common;

import java.util.concurrent.Callable;

final class zzo extends zzm {
   private final Callable<String> zzaf;

   private zzo(Callable<String> var1) {
      super(false, (String)null, (Throwable)null);
      this.zzaf = var1;
   }

   // $FF: synthetic method
   zzo(Callable var1, zzn var2) {
      this(var1);
   }

   final String getErrorMessage() {
      try {
         String var1 = (String)this.zzaf.call();
         return var1;
      } catch (Exception var2) {
         throw new RuntimeException(var2);
      }
   }
}
