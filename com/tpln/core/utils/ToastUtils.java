package com.tpln.core.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.widget.Toast;
import java.util.LinkedList;
import java.util.Queue;

public class ToastUtils {
   private static Toast currentToast;
   private static boolean isShowingToast;
   private static Queue<ToastInfo> toastQueue = new LinkedList();

   public static void cancel() {
      Toast var0 = currentToast;
      if (var0 != null) {
         var0.cancel();
         currentToast = null;
      }

      toastQueue.clear();
   }

   public static void show(Context var0, int var1) {
      show(var0, var0.getString(var1), 0);
   }

   public static void show(Context var0, int var1, int var2) {
      show(var0, var0.getString(var1), var2);
   }

   public static void show(Context var0, String var1) {
      show(var0, var1, 0);
   }

   public static void show(Context var0, String var1, int var2) {
      Class var3 = ToastUtils.class;
      synchronized(var3){}

      try {
         show(var0, var1, 80, var2);
      } finally {
         ;
      }

   }

   public static void show(Context var0, String var1, int var2, int var3) {
      Class var4 = ToastUtils.class;
      synchronized(var4){}
      if (var0 != null && var1 != null) {
         try {
            if (!var1.isEmpty()) {
               var0 = var0.getApplicationContext();
               ToastInfo var5 = new ToastInfo(var0, var1, var2, var3);
               toastQueue.offer(var5);
               if (!isShowingToast) {
                  showNextToast(var0);
               }

               return;
            }
         } finally {
            ;
         }
      }

   }

   public static void showInCenter(Context var0, String var1) {
      show(var0, var1, 17, 0);
   }

   public static void showInLandscape(Context var0, String var1) {
      Class var2 = ToastUtils.class;
      synchronized(var2){}

      try {
         show(var0, var1, 80, 0);
      } finally {
         ;
      }

   }

   private static void showNextToast(Context var0) {
      Class var1 = ToastUtils.class;
      synchronized(var1){}

      try {
         if (!toastQueue.isEmpty()) {
            ToastInfo var2 = (ToastInfo)toastQueue.poll();
            showToast(var2);
            isShowingToast = true;
            Handler var3 = new Handler(Looper.getMainLooper());
            Runnable var4 = new Runnable(var0) {
               final Context val$applicationContext;

               {
                  this.val$applicationContext = var1;
               }

               public void run() {
                  ToastUtils.showNextToast(this.val$applicationContext);
               }
            };
            var3.postDelayed(var4, (long)var2.duration);
            return;
         }

         isShowingToast = false;
      } finally {
         ;
      }

   }

   private static void showToast(ToastInfo var0) {
      Class var3 = ToastUtils.class;
      synchronized(var3){}

      Throwable var10000;
      label205: {
         boolean var10001;
         Toast var4;
         try {
            var4 = currentToast;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label205;
         }

         if (var4 != null) {
            try {
               var4.cancel();
               currentToast = null;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label205;
            }
         }

         byte var1;
         int var2;
         label192: {
            label191: {
               try {
                  var4 = Toast.makeText(var0.context, var0.message, var0.duration);
                  currentToast = var4;
                  var2 = var0.gravity;
                  if (var0.gravity == 80) {
                     break label191;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label205;
               }

               var1 = 0;
               break label192;
            }

            var1 = 50;
         }

         label185:
         try {
            var4.setGravity(var2, 0, var1);
            currentToast.show();
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label185;
         }
      }

      Throwable var25 = var10000;
      throw var25;
   }

   private static class ToastInfo {
      final Context context;
      final int duration;
      final int gravity;
      final String message;

      public ToastInfo(Context var1, String var2, int var3, int var4) {
         this.context = var1;
         this.message = var2;
         this.gravity = var3;
         this.duration = var4;
      }
   }
}
