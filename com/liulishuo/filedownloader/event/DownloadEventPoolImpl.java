package com.liulishuo.filedownloader.event;

import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.concurrent.Executor;

public class DownloadEventPoolImpl implements IDownloadEventPool {
   private final HashMap<String, LinkedList<IDownloadListener>> listenersMap = new HashMap();
   private final Executor threadPool = FileDownloadExecutors.newDefaultThreadPool(10, "EventPool");

   private void trigger(LinkedList<IDownloadListener> var1, IDownloadEvent var2) {
      Object[] var6 = var1.toArray();
      int var4 = var6.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Object var5 = var6[var3];
         if (var5 != null && ((IDownloadListener)var5).callback(var2)) {
            break;
         }
      }

      if (var2.callback != null) {
         var2.callback.run();
      }

   }

   public boolean addListener(String param1, IDownloadListener param2) {
      // $FF: Couldn't be decompiled
   }

   public void asyncPublishInNewThread(IDownloadEvent var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(this, "asyncPublishInNewThread %s", var1.getId());
      }

      if (var1 != null) {
         this.threadPool.execute(new Runnable(this, var1) {
            final DownloadEventPoolImpl this$0;
            final IDownloadEvent val$event;

            {
               this.this$0 = var1;
               this.val$event = var2;
            }

            public void run() {
               this.this$0.publish(this.val$event);
            }
         });
      } else {
         throw new IllegalArgumentException("event must not be null!");
      }
   }

   public boolean publish(IDownloadEvent var1) {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(this, "publish %s", var1.getId());
      }

      if (var1 == null) {
         throw new IllegalArgumentException("event must not be null!");
      } else {
         Throwable var10000;
         boolean var10001;
         label338: {
            String var4 = var1.getId();
            LinkedList var3 = (LinkedList)this.listenersMap.get(var4);
            LinkedList var2 = var3;
            if (var3 == null) {
               String var36 = var4.intern();
               synchronized(var36){}

               try {
                  var2 = (LinkedList)this.listenersMap.get(var4);
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label338;
               }

               if (var2 == null) {
                  try {
                     if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(this, "No listener for this event %s", var4);
                     }
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break label338;
                  }

                  try {
                     return false;
                  } catch (Throwable var31) {
                     var10000 = var31;
                     var10001 = false;
                     break label338;
                  }
               }

               try {
                  ;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label338;
               }
            }

            this.trigger(var2, var1);
            return true;
         }

         while(true) {
            Throwable var35 = var10000;

            try {
               throw var35;
            } catch (Throwable var30) {
               var10000 = var30;
               var10001 = false;
               continue;
            }
         }
      }
   }

   public boolean removeListener(String param1, IDownloadListener param2) {
      // $FF: Couldn't be decompiled
   }
}
