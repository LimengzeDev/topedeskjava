package com.sensorsdata.analytics.android.sdk.visual.util;

import android.os.Handler;
import android.os.HandlerThread;

public class Dispatcher {
   private static String TAG;
   private Handler mHandler;

   private Dispatcher() {
      HandlerThread var1 = new HandlerThread(TAG);
      var1.start();
      this.mHandler = new Handler(var1.getLooper());
   }

   // $FF: synthetic method
   Dispatcher(Object var1) {
      this();
   }

   public static Dispatcher getInstance() {
      return Dispatcher.DispatchHolder.INSTANCE;
   }

   public void post(Runnable var1) {
      this.postDelayed(var1, 0L);
   }

   public void postDelayed(Runnable var1, long var2) {
      this.removeCallbacksAndMessages();
      this.mHandler.postDelayed(var1, var2);
   }

   public void removeCallbacksAndMessages() {
      this.mHandler.removeCallbacksAndMessages((Object)null);
   }

   private static class DispatchHolder {
      private static final Dispatcher INSTANCE = new Dispatcher();
   }
}
