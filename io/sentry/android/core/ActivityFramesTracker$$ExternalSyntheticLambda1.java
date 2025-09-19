package io.sentry.android.core;

import android.app.Activity;

// $FF: synthetic class
public final class ActivityFramesTracker$$ExternalSyntheticLambda1 implements Runnable {
   public final ActivityFramesTracker f$0;
   public final Activity f$1;

   // $FF: synthetic method
   public ActivityFramesTracker$$ExternalSyntheticLambda1(ActivityFramesTracker var1, Activity var2) {
      this.f$0 = var1;
      this.f$1 = var2;
   }

   public final void run() {
      this.f$0.lambda$addActivity$0$io-sentry-android-core-ActivityFramesTracker(this.f$1);
   }
}
