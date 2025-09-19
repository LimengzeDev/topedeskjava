package com.liulishuo.filedownloader.services;

import android.util.SparseArray;
import com.liulishuo.filedownloader.download.DownloadLaunchRunnable;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.ThreadPoolExecutor;

class FileDownloadThreadPool {
   private int mIgnoreCheckTimes = 0;
   private int mMaxThreadCount;
   private ThreadPoolExecutor mThreadPool;
   private SparseArray<DownloadLaunchRunnable> runnablePool = new SparseArray();
   private final String threadPrefix = "Network";

   FileDownloadThreadPool(int var1) {
      this.mThreadPool = FileDownloadExecutors.newDefaultThreadPool(var1, "Network");
      this.mMaxThreadCount = var1;
   }

   private void filterOutNoExist() {
      synchronized(this){}

      Throwable var10000;
      label224: {
         int var2;
         SparseArray var5;
         boolean var10001;
         try {
            var5 = new SparseArray();
            var2 = this.runnablePool.size();
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            break label224;
         }

         for(int var1 = 0; var1 < var2; ++var1) {
            int var3;
            DownloadLaunchRunnable var4;
            try {
               var3 = this.runnablePool.keyAt(var1);
               var4 = (DownloadLaunchRunnable)this.runnablePool.get(var3);
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label224;
            }

            if (var4 != null) {
               try {
                  if (var4.isAlive()) {
                     var5.put(var3, var4);
                  }
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label224;
               }
            }
         }

         label204:
         try {
            this.runnablePool = var5;
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label204;
         }
      }

      Throwable var26 = var10000;
      throw var26;
   }

   public void cancel(int var1) {
      this.filterOutNoExist();
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label186: {
         DownloadLaunchRunnable var3;
         try {
            var3 = (DownloadLaunchRunnable)this.runnablePool.get(var1);
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label186;
         }

         if (var3 != null) {
            try {
               var3.pause();
               boolean var2 = this.mThreadPool.remove(var3);
               if (FileDownloadLog.NEED_LOG) {
                  FileDownloadLog.d(this, "successful cancel %d %B", var1, var2);
               }
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label186;
            }
         }

         label175:
         try {
            this.runnablePool.remove(var1);
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label175;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public int exactSize() {
      synchronized(this){}

      int var1;
      try {
         this.filterOutNoExist();
         var1 = this.runnablePool.size();
      } finally {
         ;
      }

      return var1;
   }

   public void execute(DownloadLaunchRunnable param1) {
      // $FF: Couldn't be decompiled
   }

   public int findRunningTaskIdBySameTempPath(String var1, int var2) {
      synchronized(this){}
      if (var1 == null) {
         return 0;
      } else {
         Throwable var10000;
         label192: {
            boolean var10001;
            int var4;
            try {
               var4 = this.runnablePool.size();
            } catch (Throwable var17) {
               var10000 = var17;
               var10001 = false;
               break label192;
            }

            int var3 = 0;

            while(true) {
               if (var3 >= var4) {
                  return 0;
               }

               DownloadLaunchRunnable var5;
               try {
                  var5 = (DownloadLaunchRunnable)this.runnablePool.valueAt(var3);
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break;
               }

               if (var5 != null) {
                  try {
                     if (var5.isAlive() && var5.getId() != var2 && var1.equals(var5.getTempFilePath())) {
                        var2 = var5.getId();
                        return var2;
                     }
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break;
                  }
               }

               ++var3;
            }
         }

         Throwable var18 = var10000;
         throw var18;
      }
   }

   public List<Integer> getAllExactRunningDownloadIds() {
      synchronized(this){}

      Throwable var10000;
      label90: {
         boolean var10001;
         ArrayList var3;
         try {
            this.filterOutNoExist();
            var3 = new ArrayList();
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label90;
         }

         int var1 = 0;

         while(true) {
            try {
               if (var1 >= this.runnablePool.size()) {
                  return var3;
               }

               SparseArray var10 = this.runnablePool;
               var3.add(((DownloadLaunchRunnable)var10.get(var10.keyAt(var1))).getId());
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break;
            }

            ++var1;
         }
      }

      Throwable var2 = var10000;
      throw var2;
   }

   public boolean isInThreadPool(int var1) {
      synchronized(this){}

      boolean var2;
      label91: {
         Throwable var10000;
         label96: {
            boolean var10001;
            DownloadLaunchRunnable var3;
            try {
               var3 = (DownloadLaunchRunnable)this.runnablePool.get(var1);
            } catch (Throwable var9) {
               var10000 = var9;
               var10001 = false;
               break label96;
            }

            if (var3 == null) {
               break label91;
            }

            try {
               var2 = var3.isAlive();
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label96;
            }

            if (var2) {
               var2 = true;
               return var2;
            }
            break label91;
         }

         Throwable var10 = var10000;
         throw var10;
      }

      var2 = false;
      return var2;
   }

   public boolean setMaxNetworkThreadCount(int var1) {
      synchronized(this){}

      try {
         if (this.exactSize() > 0) {
            FileDownloadLog.w(this, "Can't change the max network thread count, because the  network thread pool isn't in IDLE, please try again after all running tasks are completed or invoking FileDownloader#pauseAll directly.");
            return false;
         }

         var1 = FileDownloadProperties.getValidNetworkThreadCount(var1);
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "change the max network thread count, from %d to %d", this.mMaxThreadCount, var1);
         }

         List var2 = this.mThreadPool.shutdownNow();
         this.mThreadPool = FileDownloadExecutors.newDefaultThreadPool(var1, "Network");
         if (var2.size() > 0) {
            FileDownloadLog.w(this, "recreate the network thread pool and discard %d tasks", var2.size());
         }

         this.mMaxThreadCount = var1;
      } finally {
         ;
      }

      return true;
   }
}
