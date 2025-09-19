package com.bumptech.glide.manager;

import android.app.Activity;
import android.view.View;
import android.view.ViewTreeObserver;
import com.bumptech.glide.load.resource.bitmap.HardwareConfigState;
import com.bumptech.glide.util.Util;
import java.util.Collections;
import java.util.Set;
import java.util.WeakHashMap;

final class FirstFrameWaiter implements FrameWaiter {
   volatile boolean isFirstFrameSet;
   final Set<Activity> pendingActivities = Collections.newSetFromMap(new WeakHashMap());

   static void removeListener(View var0, ViewTreeObserver.OnDrawListener var1) {
      var0.getViewTreeObserver().removeOnDrawListener(var1);
   }

   public void registerSelf(Activity var1) {
      if (!this.isFirstFrameSet) {
         if (this.pendingActivities.add(var1)) {
            View var2 = var1.getWindow().getDecorView();
            var2.getViewTreeObserver().addOnDrawListener(new ViewTreeObserver.OnDrawListener(this, var2) {
               final FirstFrameWaiter this$0;
               final View val$view;

               {
                  this.this$0 = var1;
                  this.val$view = var2;
               }

               public void onDraw() {
                  Util.postOnUiThread(new Runnable(this, this) {
                     final <undefinedtype> this$1;
                     final ViewTreeObserver.OnDrawListener val$listener;

                     {
                        this.this$1 = var1;
                        this.val$listener = var2;
                     }

                     public void run() {
                        HardwareConfigState.getInstance().unblockHardwareBitmaps();
                        this.this$1.this$0.isFirstFrameSet = true;
                        FirstFrameWaiter.removeListener(this.this$1.val$view, this.val$listener);
                        this.this$1.this$0.pendingActivities.clear();
                     }
                  });
               }
            });
         }
      }
   }
}
