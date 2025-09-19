package io.sentry.android.core.internal.gestures;

import android.content.Context;
import android.view.MotionEvent;
import android.view.Window;
import androidx.core.view.GestureDetectorCompat;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.SpanStatus;

public final class SentryWindowCallback extends WindowCallbackAdapter {
   private final Window.Callback delegate;
   private final GestureDetectorCompat gestureDetector;
   private final SentryGestureListener gestureListener;
   private final MotionEventObtainer motionEventObtainer;
   private final SentryOptions options;

   public SentryWindowCallback(Window.Callback var1, Context var2, SentryGestureListener var3, SentryOptions var4) {
      this(var1, new GestureDetectorCompat(var2, var3), var3, var4, new MotionEventObtainer() {
         // $FF: synthetic method
         public MotionEvent obtain(MotionEvent var1) {
            return SentryWindowCallback$MotionEventObtainer$-CC.$default$obtain(this, var1);
         }
      });
   }

   SentryWindowCallback(Window.Callback var1, GestureDetectorCompat var2, SentryGestureListener var3, SentryOptions var4, MotionEventObtainer var5) {
      super(var1);
      this.delegate = var1;
      this.gestureListener = var3;
      this.options = var4;
      this.gestureDetector = var2;
      this.motionEventObtainer = var5;
   }

   private void handleTouchEvent(MotionEvent var1) {
      this.gestureDetector.onTouchEvent(var1);
      if (var1.getActionMasked() == 1) {
         this.gestureListener.onUp(var1);
      }

   }

   public boolean dispatchTouchEvent(MotionEvent var1) {
      if (var1 != null) {
         MotionEvent var2 = this.motionEventObtainer.obtain(var1);

         try {
            this.handleTouchEvent(var2);
         } catch (Throwable var9) {
            Throwable var3 = var9;

            label58:
            try {
               if (this.options != null) {
                  this.options.getLogger().log(SentryLevel.ERROR, "Error dispatching touch event", var3);
               }
               break label58;
            } finally {
               var2.recycle();
            }
         }
      }

      return super.dispatchTouchEvent(var1);
   }

   public Window.Callback getDelegate() {
      return this.delegate;
   }

   public void stopTracking() {
      this.gestureListener.stopTracing(SpanStatus.CANCELLED);
   }

   interface MotionEventObtainer {
      MotionEvent obtain(MotionEvent var1);
   }
}
