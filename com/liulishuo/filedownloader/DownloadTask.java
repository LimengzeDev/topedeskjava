package com.liulishuo.filedownloader;

import android.text.TextUtils;
import android.util.SparseArray;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadStatus;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.util.ArrayList;

public class DownloadTask implements BaseDownloadTask, BaseDownloadTask.IRunningTask, DownloadTaskHunter.ICaptureTask {
   public static final int DEFAULT_CALLBACK_PROGRESS_MIN_INTERVAL_MILLIS = 10;
   private final Object headerCreateLock = new Object();
   volatile int mAttachKey = 0;
   private int mAutoRetryTimes = 0;
   private int mCallbackProgressMinIntervalMillis = 10;
   private int mCallbackProgressTimes = 100;
   private String mFilename;
   private ArrayList<BaseDownloadTask.FinishListener> mFinishListenerList;
   private FileDownloadHeader mHeader;
   private final ITaskHunter mHunter;
   private int mId;
   private boolean mIsForceReDownload = false;
   private boolean mIsInQueueTask = false;
   private volatile boolean mIsMarkedAdded2List = false;
   private boolean mIsWifiRequired = false;
   private SparseArray<Object> mKeyedTags;
   private FileDownloadListener mListener;
   private final ITaskHunter.IMessageHandler mMessageHandler;
   private String mPath;
   private boolean mPathAsDirectory;
   private final Object mPauseLock;
   private boolean mSyncCallback = false;
   private Object mTag;
   private final String mUrl;

   DownloadTask(String var1) {
      this.mUrl = var1;
      Object var2 = new Object();
      this.mPauseLock = var2;
      DownloadTaskHunter var3 = new DownloadTaskHunter(this, var2);
      this.mHunter = var3;
      this.mMessageHandler = var3;
   }

   private void checkAndCreateHeader() {
      if (this.mHeader == null) {
         Object var1 = this.headerCreateLock;
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (this.mHeader == null) {
                  FileDownloadHeader var2 = new FileDownloadHeader();
                  this.mHeader = var2;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }
   }

   private int startTaskUnchecked() {
      if (this.isUsing()) {
         if (this.isRunning()) {
            throw new IllegalStateException(FileDownloadUtils.formatString("This task is running %d, if you want to start the same task, please create a new one by FileDownloader.create", this.getId()));
         } else {
            StringBuilder var1 = new StringBuilder();
            var1.append("This task is dirty to restart, If you want to reuse this task, please invoke #reuse method manually and retry to restart again.");
            var1.append(this.mHunter.toString());
            throw new IllegalStateException(var1.toString());
         }
      } else {
         if (!this.isAttached()) {
            this.setAttachKeyDefault();
         }

         this.mHunter.intoLaunchPool();
         return this.getId();
      }
   }

   public BaseDownloadTask addFinishListener(BaseDownloadTask.FinishListener var1) {
      if (this.mFinishListenerList == null) {
         this.mFinishListenerList = new ArrayList();
      }

      if (!this.mFinishListenerList.contains(var1)) {
         this.mFinishListenerList.add(var1);
      }

      return this;
   }

   public BaseDownloadTask addHeader(String var1) {
      this.checkAndCreateHeader();
      this.mHeader.add(var1);
      return this;
   }

   public BaseDownloadTask addHeader(String var1, String var2) {
      this.checkAndCreateHeader();
      this.mHeader.add(var1, var2);
      return this;
   }

   public BaseDownloadTask.InQueueTask asInQueueTask() {
      return new InQueueTaskImpl(this);
   }

   public boolean cancel() {
      return this.pause();
   }

   public void free() {
      this.mHunter.free();
      if (FileDownloadList.getImpl().isNotContains(this)) {
         this.mIsMarkedAdded2List = false;
      }

   }

   public int getAttachKey() {
      return this.mAttachKey;
   }

   public int getAutoRetryTimes() {
      return this.mAutoRetryTimes;
   }

   public int getCallbackProgressMinInterval() {
      return this.mCallbackProgressMinIntervalMillis;
   }

   public int getCallbackProgressTimes() {
      return this.mCallbackProgressTimes;
   }

   public int getDownloadId() {
      return this.getId();
   }

   public Throwable getErrorCause() {
      return this.mHunter.getErrorCause();
   }

   public String getEtag() {
      return this.mHunter.getEtag();
   }

   public Throwable getEx() {
      return this.getErrorCause();
   }

   public String getFilename() {
      return this.mFilename;
   }

   public ArrayList<BaseDownloadTask.FinishListener> getFinishListenerList() {
      return this.mFinishListenerList;
   }

   public FileDownloadHeader getHeader() {
      return this.mHeader;
   }

   public int getId() {
      int var1 = this.mId;
      if (var1 != 0) {
         return var1;
      } else if (!TextUtils.isEmpty(this.mPath) && !TextUtils.isEmpty(this.mUrl)) {
         var1 = FileDownloadUtils.generateId(this.mUrl, this.mPath, this.mPathAsDirectory);
         this.mId = var1;
         return var1;
      } else {
         return 0;
      }
   }

   public long getLargeFileSoFarBytes() {
      return this.mHunter.getSofarBytes();
   }

   public long getLargeFileTotalBytes() {
      return this.mHunter.getTotalBytes();
   }

   public FileDownloadListener getListener() {
      return this.mListener;
   }

   public ITaskHunter.IMessageHandler getMessageHandler() {
      return this.mMessageHandler;
   }

   public BaseDownloadTask getOrigin() {
      return this;
   }

   public String getPath() {
      return this.mPath;
   }

   public Object getPauseLock() {
      return this.mPauseLock;
   }

   public int getRetryingTimes() {
      return this.mHunter.getRetryingTimes();
   }

   public BaseDownloadTask.IRunningTask getRunningTask() {
      return this;
   }

   public int getSmallFileSoFarBytes() {
      return this.mHunter.getSofarBytes() > 2147483647L ? Integer.MAX_VALUE : (int)this.mHunter.getSofarBytes();
   }

   public int getSmallFileTotalBytes() {
      return this.mHunter.getTotalBytes() > 2147483647L ? Integer.MAX_VALUE : (int)this.mHunter.getTotalBytes();
   }

   public int getSoFarBytes() {
      return this.getSmallFileSoFarBytes();
   }

   public int getSpeed() {
      return this.mHunter.getSpeed();
   }

   public byte getStatus() {
      return this.mHunter.getStatus();
   }

   public Object getTag() {
      return this.mTag;
   }

   public Object getTag(int var1) {
      SparseArray var2 = this.mKeyedTags;
      Object var3;
      if (var2 == null) {
         var3 = null;
      } else {
         var3 = var2.get(var1);
      }

      return var3;
   }

   public String getTargetFilePath() {
      return FileDownloadUtils.getTargetFilePath(this.getPath(), this.isPathAsDirectory(), this.getFilename());
   }

   public int getTotalBytes() {
      return this.getSmallFileTotalBytes();
   }

   public String getUrl() {
      return this.mUrl;
   }

   public boolean is(int var1) {
      boolean var2;
      if (this.getId() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean is(FileDownloadListener var1) {
      boolean var2;
      if (this.getListener() == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isAttached() {
      boolean var1;
      if (this.mAttachKey != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isContainFinishListener() {
      ArrayList var2 = this.mFinishListenerList;
      boolean var1;
      if (var2 != null && var2.size() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isContinue() {
      return this.isResuming();
   }

   public boolean isForceReDownload() {
      return this.mIsForceReDownload;
   }

   public boolean isLargeFile() {
      return this.mHunter.isLargeFile();
   }

   public boolean isMarkedAdded2List() {
      return this.mIsMarkedAdded2List;
   }

   public boolean isOver() {
      return FileDownloadStatus.isOver(this.getStatus());
   }

   public boolean isPathAsDirectory() {
      return this.mPathAsDirectory;
   }

   public boolean isResuming() {
      return this.mHunter.isResuming();
   }

   public boolean isReusedOldFile() {
      return this.mHunter.isReusedOldFile();
   }

   public boolean isRunning() {
      return FileDownloader.getImpl().getLostConnectedHandler().isInWaitingList(this) ? true : FileDownloadStatus.isIng(this.getStatus());
   }

   public boolean isSyncCallback() {
      return this.mSyncCallback;
   }

   public boolean isUsing() {
      boolean var1;
      if (this.mHunter.getStatus() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isWifiRequired() {
      return this.mIsWifiRequired;
   }

   public void markAdded2List() {
      this.mIsMarkedAdded2List = true;
   }

   public boolean pause() {
      // $FF: Couldn't be decompiled
   }

   public int ready() {
      return this.asInQueueTask().enqueue();
   }

   public BaseDownloadTask removeAllHeaders(String var1) {
      Throwable var10000;
      boolean var10001;
      label152: {
         if (this.mHeader == null) {
            Object var2 = this.headerCreateLock;
            synchronized(var2){}

            try {
               if (this.mHeader == null) {
                  return this;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label152;
            }

            try {
               ;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label152;
            }
         }

         this.mHeader.removeAll(var1);
         return this;
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean removeFinishListener(BaseDownloadTask.FinishListener var1) {
      ArrayList var3 = this.mFinishListenerList;
      boolean var2;
      if (var3 != null && var3.remove(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean reuse() {
      if (this.isRunning()) {
         FileDownloadLog.w(this, "This task[%d] is running, if you want start the same task, please create a new one by FileDownloader#create", this.getId());
         return false;
      } else {
         this.mAttachKey = 0;
         this.mIsInQueueTask = false;
         this.mIsMarkedAdded2List = false;
         this.mHunter.reset();
         return true;
      }
   }

   public void setAttachKeyByQueue(int var1) {
      this.mAttachKey = var1;
   }

   public void setAttachKeyDefault() {
      int var1;
      if (this.getListener() != null) {
         var1 = this.getListener().hashCode();
      } else {
         var1 = this.hashCode();
      }

      this.mAttachKey = var1;
   }

   public BaseDownloadTask setAutoRetryTimes(int var1) {
      this.mAutoRetryTimes = var1;
      return this;
   }

   public BaseDownloadTask setCallbackProgressIgnored() {
      return this.setCallbackProgressTimes(-1);
   }

   public BaseDownloadTask setCallbackProgressMinInterval(int var1) {
      this.mCallbackProgressMinIntervalMillis = var1;
      return this;
   }

   public BaseDownloadTask setCallbackProgressTimes(int var1) {
      this.mCallbackProgressTimes = var1;
      return this;
   }

   public void setFileName(String var1) {
      this.mFilename = var1;
   }

   public BaseDownloadTask setFinishListener(BaseDownloadTask.FinishListener var1) {
      this.addFinishListener(var1);
      return this;
   }

   public BaseDownloadTask setForceReDownload(boolean var1) {
      this.mIsForceReDownload = var1;
      return this;
   }

   public BaseDownloadTask setListener(FileDownloadListener var1) {
      this.mListener = var1;
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "setListener %s", var1);
      }

      return this;
   }

   public BaseDownloadTask setMinIntervalUpdateSpeed(int var1) {
      this.mHunter.setMinIntervalUpdateSpeed(var1);
      return this;
   }

   public BaseDownloadTask setPath(String var1) {
      return this.setPath(var1, false);
   }

   public BaseDownloadTask setPath(String var1, boolean var2) {
      this.mPath = var1;
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "setPath %s", var1);
      }

      this.mPathAsDirectory = var2;
      if (var2) {
         this.mFilename = null;
      } else {
         this.mFilename = (new File(var1)).getName();
      }

      return this;
   }

   public BaseDownloadTask setSyncCallback(boolean var1) {
      this.mSyncCallback = var1;
      return this;
   }

   public BaseDownloadTask setTag(int var1, Object var2) {
      if (this.mKeyedTags == null) {
         this.mKeyedTags = new SparseArray(2);
      }

      this.mKeyedTags.put(var1, var2);
      return this;
   }

   public BaseDownloadTask setTag(Object var1) {
      this.mTag = var1;
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "setTag %s", var1);
      }

      return this;
   }

   public BaseDownloadTask setWifiRequired(boolean var1) {
      this.mIsWifiRequired = var1;
      return this;
   }

   public int start() {
      if (!this.mIsInQueueTask) {
         return this.startTaskUnchecked();
      } else {
         throw new IllegalStateException("If you start the task manually, it means this task doesn't belong to a queue, so you must not invoke BaseDownloadTask#ready() or InQueueTask#enqueue() before you start() this method. For detail: If this task doesn't belong to a queue, what is just an isolated task, you just need to invoke BaseDownloadTask#start() to start this task, that's all. In other words, If this task doesn't belong to a queue, you must not invoke BaseDownloadTask#ready() method or InQueueTask#enqueue() method before invoke BaseDownloadTask#start(), If you do that and if there is the same listener object to start a queue in another thread, this task may be assembled by the queue, in that case, when you invoke BaseDownloadTask#start() manually to start this task or this task is started by the queue, there is an exception buried in there, because this task object is started two times without declare BaseDownloadTask#reuse() : 1. you invoke BaseDownloadTask#start() manually;  2. the queue start this task automatically.");
      }
   }

   public void startTaskByQueue() {
      this.startTaskUnchecked();
   }

   public void startTaskByRescue() {
      this.startTaskUnchecked();
   }

   public String toString() {
      return FileDownloadUtils.formatString("%d@%s", this.getId(), super.toString());
   }

   private static final class InQueueTaskImpl implements BaseDownloadTask.InQueueTask {
      private final DownloadTask mTask;

      private InQueueTaskImpl(DownloadTask var1) {
         this.mTask = var1;
         var1.mIsInQueueTask = true;
      }

      // $FF: synthetic method
      InQueueTaskImpl(DownloadTask var1, Object var2) {
         this(var1);
      }

      public int enqueue() {
         int var1 = this.mTask.getId();
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "add the task[%d] to the queue", var1);
         }

         FileDownloadList.getImpl().addUnchecked(this.mTask);
         return var1;
      }
   }
}
