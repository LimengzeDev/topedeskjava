package com.google.android.gms.tasks;

import java.util.concurrent.Callable;

final class zzv implements Runnable {
   private final Callable val$callable;
   private final zzu zzad;

   zzv(zzu var1, Callable var2) {
      this.zzad = var1;
      this.val$callable = var2;
   }

   public final void run() {
      try {
         this.zzad.setResult(this.val$callable.call());
      } catch (Exception var2) {
         this.zzad.setException(var2);
      }
   }
}
