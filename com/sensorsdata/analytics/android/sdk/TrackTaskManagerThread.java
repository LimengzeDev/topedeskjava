package com.sensorsdata.analytics.android.sdk;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class TrackTaskManagerThread implements Runnable {
   private static final int POOL_SIZE = 1;
   private boolean isStop = false;
   private ExecutorService mPool;
   private TrackTaskManager mTrackTaskManager;

   TrackTaskManagerThread() {
      try {
         this.mTrackTaskManager = TrackTaskManager.getInstance();
         this.mPool = Executors.newFixedThreadPool(1);
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   boolean isStopped() {
      return this.isStop;
   }

   public void run() {
      while(true) {
         Exception var10000;
         label38: {
            Runnable var1;
            boolean var10001;
            try {
               if (!this.isStop) {
                  var1 = this.mTrackTaskManager.takeTrackEventTask();
                  this.mPool.execute(var1);
                  continue;
               }
            } catch (Exception var4) {
               var10000 = var4;
               var10001 = false;
               break label38;
            }

            while(true) {
               try {
                  var1 = this.mTrackTaskManager.pollTrackEventTask();
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break;
               }

               if (var1 == null) {
                  try {
                     this.mPool.shutdown();
                     return;
                  } catch (Exception var2) {
                     var10000 = var2;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  this.mPool.execute(var1);
               } catch (Exception var5) {
                  var10000 = var5;
                  var10001 = false;
                  break;
               }
            }
         }

         Exception var6 = var10000;
         SALog.printStackTrace(var6);
         return;
      }
   }

   void stop() {
      this.isStop = true;
      if (this.mTrackTaskManager.isEmpty()) {
         this.mTrackTaskManager.addTrackEventTask(new Runnable(this) {
            final TrackTaskManagerThread this$0;

            {
               this.this$0 = var1;
            }

            public void run() {
            }
         });
      }

   }
}
