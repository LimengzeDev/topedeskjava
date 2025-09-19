package com.google.android.gms.internal.base;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;

final class zao implements zal {
   private zao() {
   }

   // $FF: synthetic method
   zao(zan var1) {
      this();
   }

   public final ExecutorService zaa(int var1, ThreadFactory var2, int var3) {
      return Executors.newFixedThreadPool(2, var2);
   }
}
