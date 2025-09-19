package com.google.android.gms.common.api.internal;

final class zat implements Runnable {
   private final zas zaeq;

   zat(zas var1) {
      this.zaeq = var1;
   }

   public final void run() {
      zas.zaa(this.zaeq).lock();

      try {
         zas.zab(this.zaeq);
      } finally {
         zas.zaa(this.zaeq).unlock();
      }

   }
}
