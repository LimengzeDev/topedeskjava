package com.bumptech.glide.request.target;

import android.graphics.drawable.Drawable;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.transition.Transition;

public final class PreloadTarget<Z> extends CustomTarget<Z> {
   private static final Handler HANDLER = new Handler(Looper.getMainLooper(), new Handler.Callback() {
      public boolean handleMessage(Message var1) {
         if (var1.what == 1) {
            ((PreloadTarget)var1.obj).clear();
            return true;
         } else {
            return false;
         }
      }
   });
   private static final int MESSAGE_CLEAR = 1;
   private final RequestManager requestManager;

   private PreloadTarget(RequestManager var1, int var2, int var3) {
      super(var2, var3);
      this.requestManager = var1;
   }

   public static <Z> PreloadTarget<Z> obtain(RequestManager var0, int var1, int var2) {
      return new PreloadTarget(var0, var1, var2);
   }

   void clear() {
      this.requestManager.clear((Target)this);
   }

   public void onLoadCleared(Drawable var1) {
   }

   public void onResourceReady(Z var1, Transition<? super Z> var2) {
      Request var3 = this.getRequest();
      if (var3 != null && var3.isComplete()) {
         HANDLER.obtainMessage(1, this).sendToTarget();
      }

   }
}
