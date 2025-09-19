package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.event.DownloadServiceConnectChangedEvent;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public class LostServiceConnectedHandler extends FileDownloadConnectListener implements ILostServiceConnectedHandler {
   private final ArrayList<BaseDownloadTask.IRunningTask> mWaitingList = new ArrayList();

   public void connected() {
      IQueuesHandler var3 = FileDownloader.getImpl().getQueuesHandler();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "The downloader service is connected.");
      }

      ArrayList var2 = this.mWaitingList;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label362: {
         ArrayList var4;
         Iterator var6;
         try {
            List var5 = (List)this.mWaitingList.clone();
            this.mWaitingList.clear();
            var4 = new ArrayList(var3.serialQueueSize());
            var6 = var5.iterator();
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label362;
         }

         label354:
         while(true) {
            BaseDownloadTask.IRunningTask var38;
            while(true) {
               try {
                  if (!var6.hasNext()) {
                     break label354;
                  }

                  var38 = (BaseDownloadTask.IRunningTask)var6.next();
                  int var1 = var38.getAttachKey();
                  if (!var3.contain(var1)) {
                     break;
                  }

                  var38.getOrigin().asInQueueTask().enqueue();
                  if (!var4.contains(var1)) {
                     var4.add(var1);
                  }
               } catch (Throwable var36) {
                  var10000 = var36;
                  var10001 = false;
                  break label362;
               }
            }

            try {
               var38.startTaskByRescue();
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label362;
            }
         }

         label336:
         try {
            var3.unFreezeSerialQueues(var4);
            return;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label336;
         }
      }

      while(true) {
         Throwable var37 = var10000;

         try {
            throw var37;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            continue;
         }
      }
   }

   public void disconnected() {
      if (this.getConnectStatus() == DownloadServiceConnectChangedEvent.ConnectStatus.lost) {
         IQueuesHandler var2 = FileDownloader.getImpl().getQueuesHandler();
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "lost the connection to the file download service, and current active task size is %d", FileDownloadList.getImpl().size());
         }

         if (FileDownloadList.getImpl().size() > 0) {
            ArrayList var1 = this.mWaitingList;
            synchronized(var1){}

            label311: {
               Throwable var10000;
               boolean var10001;
               label312: {
                  Iterator var3;
                  try {
                     FileDownloadList.getImpl().divertAndIgnoreDuplicate(this.mWaitingList);
                     var3 = this.mWaitingList.iterator();
                  } catch (Throwable var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label312;
                  }

                  while(true) {
                     try {
                        if (!var3.hasNext()) {
                           break;
                        }

                        ((BaseDownloadTask.IRunningTask)var3.next()).free();
                     } catch (Throwable var28) {
                        var10000 = var28;
                        var10001 = false;
                        break label312;
                     }
                  }

                  label291:
                  try {
                     var2.freezeAllSerialQueues();
                     break label311;
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label291;
                  }
               }

               while(true) {
                  Throwable var29 = var10000;

                  try {
                     throw var29;
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     continue;
                  }
               }
            }

            try {
               FileDownloader.getImpl().bindService();
            } catch (IllegalStateException var24) {
               FileDownloadLog.w(this, "restart service failed, you may need to restart downloading manually when the app comes back to foreground");
            }
         }
      } else if (FileDownloadList.getImpl().size() > 0) {
         FileDownloadLog.w(this, "file download service has be unbound but the size of active tasks are not empty %d ", FileDownloadList.getImpl().size());
      }

   }

   public boolean dispatchTaskStart(BaseDownloadTask.IRunningTask var1) {
      Throwable var10000;
      boolean var10001;
      label331: {
         label334: {
            if (!FileDownloader.getImpl().isServiceConnected()) {
               ArrayList var2 = this.mWaitingList;
               synchronized(var2){}

               try {
                  if (!FileDownloader.getImpl().isServiceConnected()) {
                     if (FileDownloadLog.NEED_LOG) {
                        FileDownloadLog.d(this, "Waiting for connecting with the downloader service... %d", var1.getOrigin().getId());
                     }
                     break label334;
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label331;
               }

               try {
                  ;
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label331;
               }
            }

            this.taskWorkFine(var1);
            return false;
         }

         try {
            FileDownloadServiceProxy.getImpl().bindStartByContext(FileDownloadHelper.getAppContext());
            if (!this.mWaitingList.contains(var1)) {
               var1.free();
               this.mWaitingList.add(var1);
            }
         } catch (Throwable var30) {
            var10000 = var30;
            var10001 = false;
            break label331;
         }

         label310:
         try {
            return true;
         } catch (Throwable var29) {
            var10000 = var29;
            var10001 = false;
            break label310;
         }
      }

      while(true) {
         Throwable var33 = var10000;

         try {
            throw var33;
         } catch (Throwable var28) {
            var10000 = var28;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isInWaitingList(BaseDownloadTask.IRunningTask var1) {
      boolean var2;
      if (!this.mWaitingList.isEmpty() && this.mWaitingList.contains(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void taskWorkFine(BaseDownloadTask.IRunningTask param1) {
      // $FF: Couldn't be decompiled
   }
}
