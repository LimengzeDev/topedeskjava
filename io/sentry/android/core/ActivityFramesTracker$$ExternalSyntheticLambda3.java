package io.sentry.android.core;

// $FF: synthetic class
public final class ActivityFramesTracker$$ExternalSyntheticLambda3 implements Runnable {
   public final ActivityFramesTracker f$0;
   public final Runnable f$1;
   public final String f$2;

   // $FF: synthetic method
   public ActivityFramesTracker$$ExternalSyntheticLambda3(ActivityFramesTracker var1, Runnable var2, String var3) {
      this.f$0 = var1;
      this.f$1 = var2;
      this.f$2 = var3;
   }

   public final void run() {
      this.f$0.lambda$runSafelyOnUiThread$3$io-sentry-android-core-ActivityFramesTracker(this.f$1, this.f$2);
   }
}
