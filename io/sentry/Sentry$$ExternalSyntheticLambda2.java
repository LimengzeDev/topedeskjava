package io.sentry;

import java.io.File;

// $FF: synthetic class
public final class Sentry$$ExternalSyntheticLambda2 implements Runnable {
   public final File[] f$0;

   // $FF: synthetic method
   public Sentry$$ExternalSyntheticLambda2(File[] var1) {
      this.f$0 = var1;
   }

   public final void run() {
      Sentry.lambda$initConfigurations$2(this.f$0);
   }
}
