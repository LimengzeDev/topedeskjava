package com.liulishuo.filedownloader;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingQueue;

public class FileDownloadMessageStation {
   private static final Executor BLOCK_COMPLETED_POOL = FileDownloadExecutors.newDefaultThreadPool(5, "BlockCompleted");
   public static final int DEFAULT_INTERVAL = 10;
   public static final int DEFAULT_SUB_PACKAGE_SIZE = 5;
   static final int DISPOSE_MESSENGER_LIST = 2;
   static final int HANDOVER_A_MESSENGER = 1;
   static int INTERVAL = 10;
   static int SUB_PACKAGE_SIZE = 5;
   private final ArrayList<IFileDownloadMessenger> disposingList;
   private final Handler handler;
   private final Object queueLock;
   private final LinkedBlockingQueue<IFileDownloadMessenger> waitingQueue;

   private FileDownloadMessageStation() {
      this.queueLock = new Object();
      this.disposingList = new ArrayList();
      this.handler = new Handler(Looper.getMainLooper(), new UIHandlerCallback());
      this.waitingQueue = new LinkedBlockingQueue();
   }

   // $FF: synthetic method
   FileDownloadMessageStation(Object var1) {
      this();
   }

   private void enqueue(IFileDownloadMessenger param1) {
      // $FF: Couldn't be decompiled
   }

   public static FileDownloadMessageStation getImpl() {
      return FileDownloadMessageStation.HolderClass.INSTANCE;
   }

   private void handoverInUIThread(IFileDownloadMessenger var1) {
      Handler var2 = this.handler;
      var2.sendMessage(var2.obtainMessage(1, var1));
   }

   private static boolean interceptBlockCompleteMessage(IFileDownloadMessenger var0) {
      if (var0.isBlockingCompleted()) {
         BLOCK_COMPLETED_POOL.execute(new Runnable(var0) {
            final IFileDownloadMessenger val$messenger;

            {
               this.val$messenger = var1;
            }

            public void run() {
               this.val$messenger.handoverMessage();
            }
         });
         return true;
      } else {
         return false;
      }
   }

   public static boolean isIntervalValid() {
      boolean var0;
      if (INTERVAL > 0) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private void push() {
      Object var5 = this.queueLock;
      synchronized(var5){}

      Throwable var10000;
      boolean var10001;
      label657: {
         try {
            if (!this.disposingList.isEmpty()) {
               return;
            }
         } catch (Throwable var77) {
            var10000 = var77;
            var10001 = false;
            break label657;
         }

         try {
            if (this.waitingQueue.isEmpty()) {
               return;
            }
         } catch (Throwable var78) {
            var10000 = var78;
            var10001 = false;
            break label657;
         }

         boolean var4;
         try {
            var4 = isIntervalValid();
         } catch (Throwable var76) {
            var10000 = var76;
            var10001 = false;
            break label657;
         }

         int var2 = 0;
         int var1 = 0;
         if (!var4) {
            try {
               this.waitingQueue.drainTo(this.disposingList);
            } catch (Throwable var75) {
               var10000 = var75;
               var10001 = false;
               break label657;
            }

            var1 = var2;
         } else {
            int var3;
            try {
               var2 = INTERVAL;
               var3 = Math.min(this.waitingQueue.size(), SUB_PACKAGE_SIZE);
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label657;
            }

            for(; var1 < var3; ++var1) {
               try {
                  this.disposingList.add((IFileDownloadMessenger)this.waitingQueue.remove());
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label657;
               }
            }

            var1 = var2;
         }

         try {
            ;
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            break label657;
         }

         Handler var79 = this.handler;
         var79.sendMessageDelayed(var79.obtainMessage(2, this.disposingList), (long)var1);
         return;
      }

      while(true) {
         Throwable var6 = var10000;

         try {
            throw var6;
         } catch (Throwable var71) {
            var10000 = var71;
            var10001 = false;
            continue;
         }
      }
   }

   void requestEnqueue(IFileDownloadMessenger var1) {
      this.requestEnqueue(var1, false);
   }

   void requestEnqueue(IFileDownloadMessenger var1, boolean var2) {
      if (var1.handoverDirectly()) {
         var1.handoverMessage();
      } else if (!interceptBlockCompleteMessage(var1)) {
         if (!isIntervalValid() && !this.waitingQueue.isEmpty()) {
            label331: {
               Object var3 = this.queueLock;
               synchronized(var3){}

               Throwable var10000;
               boolean var10001;
               label318: {
                  label317: {
                     Iterator var4;
                     try {
                        if (this.waitingQueue.isEmpty()) {
                           break label317;
                        }

                        var4 = this.waitingQueue.iterator();
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label318;
                     }

                     while(true) {
                        try {
                           if (!var4.hasNext()) {
                              break;
                           }

                           this.handoverInUIThread((IFileDownloadMessenger)var4.next());
                        } catch (Throwable var23) {
                           var10000 = var23;
                           var10001 = false;
                           break label318;
                        }
                     }
                  }

                  label306:
                  try {
                     this.waitingQueue.clear();
                     break label331;
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label306;
                  }
               }

               while(true) {
                  Throwable var25 = var10000;

                  try {
                     throw var25;
                  } catch (Throwable var21) {
                     var10000 = var21;
                     var10001 = false;
                     continue;
                  }
               }
            }
         }

         if (isIntervalValid() && !var2) {
            this.enqueue(var1);
         } else {
            this.handoverInUIThread(var1);
         }
      }
   }

   private static final class HolderClass {
      private static final FileDownloadMessageStation INSTANCE = new FileDownloadMessageStation();
   }

   private static class UIHandlerCallback implements Handler.Callback {
      private UIHandlerCallback() {
      }

      // $FF: synthetic method
      UIHandlerCallback(Object var1) {
         this();
      }

      private void dispose(ArrayList<IFileDownloadMessenger> var1) {
         Iterator var2 = var1.iterator();

         while(var2.hasNext()) {
            IFileDownloadMessenger var3 = (IFileDownloadMessenger)var2.next();
            if (!FileDownloadMessageStation.interceptBlockCompleteMessage(var3)) {
               var3.handoverMessage();
            }
         }

         var1.clear();
      }

      public boolean handleMessage(Message var1) {
         if (var1.what == 1) {
            ((IFileDownloadMessenger)var1.obj).handoverMessage();
         } else if (var1.what == 2) {
            this.dispose((ArrayList)var1.obj);
            FileDownloadMessageStation.getImpl().push();
         }

         return true;
      }
   }
}
