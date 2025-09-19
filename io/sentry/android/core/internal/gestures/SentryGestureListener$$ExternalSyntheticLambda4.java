package io.sentry.android.core.internal.gestures;

import android.view.View;

// $FF: synthetic class
public final class SentryGestureListener$$ExternalSyntheticLambda4 implements ViewTargetSelector {
   public static final SentryGestureListener$$ExternalSyntheticLambda4 INSTANCE = new SentryGestureListener$$ExternalSyntheticLambda4();

   // $FF: synthetic method
   private SentryGestureListener$$ExternalSyntheticLambda4() {
   }

   public final boolean select(View var1) {
      return SentryGestureListener.lambda$onSingleTapUp$0(var1);
   }

   // $FF: synthetic method
   public boolean skipChildren() {
      return ViewTargetSelector$-CC.$default$skipChildren(this);
   }
}
