package com.sensorsdata.analytics.android.sdk;

import java.util.concurrent.LinkedBlockingQueue;

public class TrackTaskManager {
   private static TrackTaskManager trackTaskManager;
   private boolean mDataCollectEnable = true;
   private final LinkedBlockingQueue<Runnable> mTrackEventTasks = new LinkedBlockingQueue();
   private final LinkedBlockingQueue<Runnable> mTrackEventTasksCache = new LinkedBlockingQueue();

   private TrackTaskManager() {
   }

   public static TrackTaskManager getInstance() {
      Class var0 = TrackTaskManager.class;
      synchronized(var0){}

      Throwable var10000;
      label143: {
         boolean var10001;
         TrackTaskManager var18;
         label136: {
            Exception var1;
            try {
               try {
                  if (trackTaskManager == null) {
                     var18 = new TrackTaskManager();
                     trackTaskManager = var18;
                  }
                  break label136;
               } catch (Exception var16) {
                  var1 = var16;
               }
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label143;
            }

            try {
               SALog.printStackTrace(var1);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label143;
            }
         }

         label126:
         try {
            var18 = trackTaskManager;
            return var18;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      Throwable var19 = var10000;
      throw var19;
   }

   void addTrackEventTask(Runnable var1) {
      try {
         if (this.mDataCollectEnable) {
            this.mTrackEventTasks.put(var1);
         } else {
            this.mTrackEventTasksCache.put(var1);
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
      }

   }

   boolean isEmpty() {
      return this.mTrackEventTasks.isEmpty();
   }

   Runnable pollTrackEventTask() {
      try {
         if (this.mDataCollectEnable) {
            return (Runnable)this.mTrackEventTasks.poll();
         } else {
            Runnable var1 = (Runnable)this.mTrackEventTasksCache.poll();
            return var1;
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
         return null;
      }
   }

   void setDataCollectEnable(boolean var1) {
      this.mDataCollectEnable = var1;
      InterruptedException var10000;
      boolean var10001;
      if (var1) {
         try {
            LinkedBlockingQueue var2 = this.mTrackEventTasksCache;
            Runnable var3 = new Runnable(this) {
               final TrackTaskManager this$0;

               {
                  this.this$0 = var1;
               }

               public void run() {
               }
            };
            var2.put(var3);
            return;
         } catch (InterruptedException var4) {
            var10000 = var4;
            var10001 = false;
         }
      } else {
         try {
            LinkedBlockingQueue var8 = this.mTrackEventTasks;
            Runnable var7 = new Runnable(this) {
               final TrackTaskManager this$0;

               {
                  this.this$0 = var1;
               }

               public void run() {
               }
            };
            var8.put(var7);
            return;
         } catch (InterruptedException var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      InterruptedException var6 = var10000;
      SALog.printStackTrace(var6);
   }

   Runnable takeTrackEventTask() {
      try {
         if (this.mDataCollectEnable) {
            return (Runnable)this.mTrackEventTasks.take();
         } else {
            Runnable var1 = (Runnable)this.mTrackEventTasksCache.take();
            return var1;
         }
      } catch (Exception var2) {
         SALog.printStackTrace(var2);
         return null;
      }
   }

   void transformTaskQueue(Runnable var1) {
      try {
         if (this.mTrackEventTasks.size() < 50) {
            this.mTrackEventTasks.put(var1);
         }
      } catch (InterruptedException var2) {
         SALog.printStackTrace(var2);
      }

   }
}
