package org.chromium.net;

import java.util.concurrent.Executor;

public abstract class NetworkQualityRttListener {
   private final Executor mExecutor;

   public NetworkQualityRttListener(Executor var1) {
      if (var1 != null) {
         this.mExecutor = var1;
      } else {
         throw new IllegalStateException("Executor must not be null");
      }
   }

   public Executor getExecutor() {
      return this.mExecutor;
   }

   public abstract void onRttObservation(int var1, long var2, int var4);
}
