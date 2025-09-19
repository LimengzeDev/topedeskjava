package org.chromium.net;

import java.util.concurrent.Executor;

public abstract class NetworkQualityThroughputListener {
   private final Executor mExecutor;

   public NetworkQualityThroughputListener(Executor var1) {
      if (var1 != null) {
         this.mExecutor = var1;
      } else {
         throw new IllegalStateException("Executor must not be null");
      }
   }

   public Executor getExecutor() {
      return this.mExecutor;
   }

   public abstract void onThroughputObservation(int var1, long var2, int var4);
}
