package com.liulishuo.filedownloader;

import com.liulishuo.filedownloader.message.MessageSnapshot;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.security.InvalidParameterException;
import java.util.ArrayList;

public class DownloadTaskHunter implements ITaskHunter, ITaskHunter.IStarter, ITaskHunter.IMessageHandler, BaseDownloadTask.LifeCycleCallback {
   private String mEtag;
   private boolean mIsLargeFile;
   private boolean mIsResuming;
   private boolean mIsReusedOldFile = false;
   private IFileDownloadMessenger mMessenger;
   private final Object mPauseLock;
   private int mRetryingTimes;
   private long mSoFarBytes;
   private final IDownloadSpeed.Lookup mSpeedLookup;
   private final IDownloadSpeed.Monitor mSpeedMonitor;
   private volatile byte mStatus = 0;
   private final ICaptureTask mTask;
   private Throwable mThrowable = null;
   private long mTotalBytes;

   DownloadTaskHunter(ICaptureTask var1, Object var2) {
      this.mPauseLock = var2;
      this.mTask = var1;
      DownloadSpeedMonitor var3 = new DownloadSpeedMonitor();
      this.mSpeedMonitor = var3;
      this.mSpeedLookup = var3;
      this.mMessenger = new FileDownloadMessenger(var1.getRunningTask(), this);
   }

   private int getId() {
      return this.mTask.getRunningTask().getOrigin().getId();
   }

   private void prepare() throws IOException {
      BaseDownloadTask var1 = this.mTask.getRunningTask().getOrigin();
      if (var1.getPath() == null) {
         var1.setPath(FileDownloadUtils.getDefaultSaveFilePath(var1.getUrl()));
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "save Path is null to %s", var1.getPath());
         }
      }

      File var3;
      if (var1.isPathAsDirectory()) {
         var3 = new File(var1.getPath());
      } else {
         String var2 = FileDownloadUtils.getParent(var1.getPath());
         if (var2 == null) {
            throw new InvalidParameterException(FileDownloadUtils.formatString("the provided mPath[%s] is invalid, can't find its directory", var1.getPath()));
         }

         var3 = new File(var2);
      }

      if (!var3.exists() && !var3.mkdirs() && !var3.exists()) {
         throw new IOException(FileDownloadUtils.formatString("Create parent directory failed, please make sure you have permission to create file or directory on the path: %s", var3.getAbsolutePath()));
      }
   }

   private void update(MessageSnapshot var1) {
      BaseDownloadTask var8 = this.mTask.getRunningTask().getOrigin();
      byte var2 = var1.getStatus();
      this.mStatus = var2;
      this.mIsLargeFile = var1.isLargeFile();
      if (var2 != -4) {
         if (var2 != -3) {
            if (var2 != -1) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     if (var2 != 3) {
                        if (var2 != 5) {
                           if (var2 == 6) {
                              this.mMessenger.notifyStarted(var1);
                           }
                        } else {
                           this.mSoFarBytes = var1.getLargeSofarBytes();
                           this.mThrowable = var1.getThrowable();
                           this.mRetryingTimes = var1.getRetryingTimes();
                           this.mSpeedMonitor.reset();
                           this.mMessenger.notifyRetry(var1);
                        }
                     } else {
                        this.mSoFarBytes = var1.getLargeSofarBytes();
                        this.mSpeedMonitor.update(var1.getLargeSofarBytes());
                        this.mMessenger.notifyProgress(var1);
                     }
                  } else {
                     this.mTotalBytes = var1.getLargeTotalBytes();
                     this.mIsResuming = var1.isResuming();
                     this.mEtag = var1.getEtag();
                     String var7 = var1.getFileName();
                     if (var7 != null) {
                        if (var8.getFilename() != null) {
                           FileDownloadLog.w(this, "already has mFilename[%s], but assign mFilename[%s] again", var8.getFilename(), var7);
                        }

                        this.mTask.setFileName(var7);
                     }

                     this.mSpeedMonitor.start(this.mSoFarBytes);
                     this.mMessenger.notifyConnected(var1);
                  }
               } else {
                  this.mSoFarBytes = var1.getLargeSofarBytes();
                  this.mTotalBytes = var1.getLargeTotalBytes();
                  this.mMessenger.notifyPending(var1);
               }
            } else {
               this.mThrowable = var1.getThrowable();
               this.mSoFarBytes = var1.getLargeSofarBytes();
               FileDownloadList.getImpl().remove(this.mTask.getRunningTask(), var1);
            }
         } else {
            this.mIsReusedOldFile = var1.isReusedDownloadedFile();
            this.mSoFarBytes = var1.getLargeTotalBytes();
            this.mTotalBytes = var1.getLargeTotalBytes();
            FileDownloadList.getImpl().remove(this.mTask.getRunningTask(), var1);
         }
      } else {
         this.mSpeedMonitor.reset();
         int var4 = FileDownloadList.getImpl().count(var8.getId());
         int var3;
         if (var4 <= 1 && var8.isPathAsDirectory()) {
            var3 = FileDownloadList.getImpl().count(FileDownloadUtils.generateId(var8.getUrl(), var8.getTargetFilePath()));
         } else {
            var3 = 0;
         }

         if (var4 + var3 <= 1) {
            byte var9 = FileDownloadServiceProxy.getImpl().getStatus(var8.getId());
            FileDownloadLog.w(this, "warn, but no mListener to receive, switch to pending %d %d", var8.getId(), Integer.valueOf(var9));
            if (FileDownloadStatus.isIng(var9)) {
               this.mStatus = 1;
               this.mTotalBytes = var1.getLargeTotalBytes();
               long var5 = var1.getLargeSofarBytes();
               this.mSoFarBytes = var5;
               this.mSpeedMonitor.start(var5);
               this.mMessenger.notifyPending(((MessageSnapshot.IWarnMessageSnapshot)var1).turnToPending());
               return;
            }
         }

         FileDownloadList.getImpl().remove(this.mTask.getRunningTask(), var1);
      }

   }

   public boolean equalListener(FileDownloadListener var1) {
      boolean var2;
      if (this.mTask.getRunningTask().getOrigin().getListener() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void free() {
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "free the task %d, when the status is %d", this.getId(), this.mStatus);
      }

      this.mStatus = 0;
   }

   public Throwable getErrorCause() {
      return this.mThrowable;
   }

   public String getEtag() {
      return this.mEtag;
   }

   public IFileDownloadMessenger getMessenger() {
      return this.mMessenger;
   }

   public int getRetryingTimes() {
      return this.mRetryingTimes;
   }

   public long getSofarBytes() {
      return this.mSoFarBytes;
   }

   public int getSpeed() {
      return this.mSpeedLookup.getSpeed();
   }

   public byte getStatus() {
      return this.mStatus;
   }

   public long getTotalBytes() {
      return this.mTotalBytes;
   }

   public void intoLaunchPool() {
      Object var3 = this.mPauseLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label286: {
         try {
            if (this.mStatus != 0) {
               FileDownloadLog.w(this, "High concurrent cause, this task %d will not input to launch pool, because of the status isn't idle : %d", this.getId(), this.mStatus);
               return;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label286;
         }

         try {
            this.mStatus = 10;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label286;
         }

         BaseDownloadTask.IRunningTask var24 = this.mTask.getRunningTask();
         BaseDownloadTask var25 = var24.getOrigin();
         if (FileDownloadMonitor.isValid()) {
            FileDownloadMonitor.getMonitor().onRequestStart(var25);
         }

         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.v(this, "call start Url[%s], Path[%s] Listener[%s], Tag[%s]", var25.getUrl(), var25.getPath(), var25.getListener(), var25.getTag());
         }

         boolean var1;
         label268: {
            try {
               this.prepare();
            } catch (Throwable var21) {
               FileDownloadList.getImpl().add(var24);
               FileDownloadList.getImpl().remove(var24, this.prepareErrorMessage(var21));
               var1 = false;
               break label268;
            }

            var1 = true;
         }

         if (var1) {
            FileDownloadTaskLauncher.getImpl().launch(this);
         }

         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.v(this, "the task[%d] has been into the launch pool.", this.getId());
         }

         return;
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isLargeFile() {
      return this.mIsLargeFile;
   }

   public boolean isResuming() {
      return this.mIsResuming;
   }

   public boolean isReusedOldFile() {
      return this.mIsReusedOldFile;
   }

   public void onBegin() {
      if (FileDownloadMonitor.isValid()) {
         FileDownloadMonitor.getMonitor().onTaskBegin(this.mTask.getRunningTask().getOrigin());
      }

      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.v(this, "filedownloader:lifecycle:start %s by %d ", this.toString(), this.getStatus());
      }

   }

   public void onIng() {
      if (FileDownloadMonitor.isValid() && this.getStatus() == 6) {
         FileDownloadMonitor.getMonitor().onTaskStarted(this.mTask.getRunningTask().getOrigin());
      }

   }

   public void onOver() {
      BaseDownloadTask var4 = this.mTask.getRunningTask().getOrigin();
      if (FileDownloadMonitor.isValid()) {
         FileDownloadMonitor.getMonitor().onTaskOver(var4);
      }

      boolean var3 = FileDownloadLog.NEED_LOG;
      int var1 = 0;
      if (var3) {
         FileDownloadLog.v(this, "filedownloader:lifecycle:over %s by %d ", this.toString(), this.getStatus());
      }

      this.mSpeedMonitor.end(this.mSoFarBytes);
      if (this.mTask.getFinishListenerList() != null) {
         ArrayList var5 = (ArrayList)this.mTask.getFinishListenerList().clone();

         for(int var2 = var5.size(); var1 < var2; ++var1) {
            ((BaseDownloadTask.FinishListener)var5.get(var1)).over(var4);
         }
      }

      FileDownloader.getImpl().getLostConnectedHandler().taskWorkFine(this.mTask.getRunningTask());
   }

   public boolean pause() {
      if (FileDownloadStatus.isOver(this.getStatus())) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "High concurrent cause, Already is over, can't pause again, %d %d", this.getStatus(), this.mTask.getRunningTask().getOrigin().getId());
         }

         return false;
      } else {
         this.mStatus = -2;
         BaseDownloadTask.IRunningTask var1 = this.mTask.getRunningTask();
         BaseDownloadTask var2 = var1.getOrigin();
         FileDownloadTaskLauncher.getImpl().expire((ITaskHunter.IStarter)this);
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.v(this, "the task[%d] has been expired from the launch pool.", this.getId());
         }

         if (!FileDownloader.getImpl().isServiceConnected()) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "request pause the task[%d] to the download service, but the download service isn't connected yet.", var2.getId());
            }
         } else {
            FileDownloadServiceProxy.getImpl().pause(var2.getId());
         }

         FileDownloadList.getImpl().add(var1);
         FileDownloadList.getImpl().remove(var1, MessageSnapshotTaker.catchPause(var2));
         FileDownloader.getImpl().getLostConnectedHandler().taskWorkFine(var1);
         return true;
      }
   }

   public MessageSnapshot prepareErrorMessage(Throwable var1) {
      this.mStatus = -1;
      this.mThrowable = var1;
      return MessageSnapshotTaker.catchException(this.getId(), this.getSofarBytes(), var1);
   }

   public void reset() {
      this.mThrowable = null;
      this.mEtag = null;
      this.mIsResuming = false;
      this.mRetryingTimes = 0;
      this.mIsReusedOldFile = false;
      this.mIsLargeFile = false;
      this.mSoFarBytes = 0L;
      this.mTotalBytes = 0L;
      this.mSpeedMonitor.reset();
      if (FileDownloadStatus.isOver(this.mStatus)) {
         this.mMessenger.discard();
         this.mMessenger = new FileDownloadMessenger(this.mTask.getRunningTask(), this);
      } else {
         this.mMessenger.reAppointment(this.mTask.getRunningTask(), this);
      }

      this.mStatus = 0;
   }

   public void setMinIntervalUpdateSpeed(int var1) {
      this.mSpeedLookup.setMinIntervalUpdateSpeed(var1);
   }

   public void start() {
      // $FF: Couldn't be decompiled
   }

   public boolean updateKeepAhead(MessageSnapshot var1) {
      if (!FileDownloadStatus.isKeepAhead(this.getStatus(), var1.getStatus())) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "can't update mStatus change by keep ahead, %d, but the current mStatus is %d, %d", this.mStatus, this.getStatus(), this.getId());
         }

         return false;
      } else {
         this.update(var1);
         return true;
      }
   }

   public boolean updateKeepFlow(MessageSnapshot var1) {
      byte var3 = this.getStatus();
      byte var2 = var1.getStatus();
      if (-2 == var3 && FileDownloadStatus.isIng(var2)) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "High concurrent cause, callback pending, but has already be paused %d", this.getId());
         }

         return true;
      } else if (!FileDownloadStatus.isKeepFlow(var3, var2)) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "can't update mStatus change by keep flow, %d, but the current mStatus is %d, %d", this.mStatus, this.getStatus(), this.getId());
         }

         return false;
      } else {
         this.update(var1);
         return true;
      }
   }

   public boolean updateMoreLikelyCompleted(MessageSnapshot var1) {
      if (!FileDownloadStatus.isMoreLikelyCompleted(this.mTask.getRunningTask().getOrigin())) {
         return false;
      } else {
         this.update(var1);
         return true;
      }
   }

   public boolean updateSameFilePathTaskRunning(MessageSnapshot var1) {
      if (!this.mTask.getRunningTask().getOrigin().isPathAsDirectory()) {
         return false;
      } else if (var1.getStatus() == -4 && this.getStatus() == 2) {
         this.update(var1);
         return true;
      } else {
         return false;
      }
   }

   interface ICaptureTask {
      ArrayList<BaseDownloadTask.FinishListener> getFinishListenerList();

      FileDownloadHeader getHeader();

      BaseDownloadTask.IRunningTask getRunningTask();

      void setFileName(String var1);
   }
}
