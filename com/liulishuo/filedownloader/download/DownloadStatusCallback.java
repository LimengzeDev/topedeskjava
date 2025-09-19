package com.liulishuo.filedownloader.download;

import android.database.sqlite.SQLiteFullException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.os.SystemClock;
import android.os.Build.VERSION;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.message.MessageSnapshotFlow;
import com.liulishuo.filedownloader.message.MessageSnapshotTaker;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.services.FileDownloadBroadcastHandler;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.locks.LockSupport;

public class DownloadStatusCallback implements Handler.Callback {
   private static final String ALREADY_DEAD_MESSAGE = "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.";
   private static final int CALLBACK_SAFE_MIN_INTERVAL_BYTES = 1;
   private static final int CALLBACK_SAFE_MIN_INTERVAL_MILLIS = 5;
   private static final int NO_ANY_PROGRESS_CALLBACK = -1;
   private final AtomicLong callbackIncreaseBuffer = new AtomicLong();
   private long callbackMinIntervalBytes;
   private final int callbackProgressMaxCount;
   private final int callbackProgressMinInterval;
   private final FileDownloadDatabase database;
   private Handler handler;
   private HandlerThread handlerThread;
   private volatile boolean handlingMessage = false;
   private final AtomicBoolean isFirstCallback = new AtomicBoolean(true);
   private volatile long lastCallbackTimestamp = 0L;
   private final int maxRetryTimes;
   private final FileDownloadModel model;
   private final AtomicBoolean needCallbackProgressToUser = new AtomicBoolean(false);
   private final AtomicBoolean needSetProcess = new AtomicBoolean(false);
   private volatile Thread parkThread;
   private final ProcessParams processParams;

   DownloadStatusCallback(FileDownloadModel var1, int var2, int var3, int var4) {
      this.model = var1;
      this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
      int var5 = var3;
      if (var3 < 5) {
         var5 = 5;
      }

      this.callbackProgressMinInterval = var5;
      this.callbackProgressMaxCount = var4;
      this.processParams = new ProcessParams();
      this.maxRetryTimes = var2;
   }

   private static long calculateCallbackMinIntervalBytes(long var0, long var2) {
      if (var2 <= 0L) {
         return -1L;
      } else {
         long var4 = 1L;
         if (var0 == -1L) {
            return 1L;
         } else {
            var0 /= var2;
            if (var0 <= 0L) {
               var0 = var4;
            }

            return var0;
         }
      }
   }

   private Exception exFiltrate(Exception var1) {
      String var7 = this.model.getTempFilePath();
      Object var6;
      if (!this.model.isChunked()) {
         var6 = var1;
         if (!FileDownloadProperties.getImpl().fileNonPreAllocation) {
            return (Exception)var6;
         }
      }

      var6 = var1;
      if (var1 instanceof IOException) {
         var6 = var1;
         if ((new File(var7)).exists()) {
            long var4 = FileDownloadUtils.getFreeSpaceBytes(var7);
            var6 = var1;
            if (var4 <= 4096L) {
               File var8 = new File(var7);
               long var2;
               if (!var8.exists()) {
                  FileDownloadLog.e(this, var1, "Exception with: free space isn't enough, and the target file not exist.");
                  var2 = 0L;
               } else {
                  var2 = var8.length();
               }

               if (VERSION.SDK_INT >= 9) {
                  var6 = new FileDownloadOutOfSpaceException(var4, 4096L, var2, var1);
               } else {
                  var6 = new FileDownloadOutOfSpaceException(var4, 4096L, var2);
               }
            }
         }
      }

      return (Exception)var6;
   }

   private void handleCompleted() throws IOException {
      this.renameTempFile();
      this.model.setStatus((byte)-3);
      this.database.updateCompleted(this.model.getId(), this.model.getTotal());
      this.database.removeConnections(this.model.getId());
      this.onStatusChanged((byte)-3);
      if (FileDownloadProperties.getImpl().broadcastCompleted) {
         FileDownloadBroadcastHandler.sendCompletedBroadcast(this.model);
      }

   }

   private void handleError(Exception var1) {
      Exception var2 = this.exFiltrate(var1);
      Object var4;
      if (var2 instanceof SQLiteFullException) {
         this.handleSQLiteFullException((SQLiteFullException)var2);
         var4 = var2;
      } else {
         label14: {
            try {
               this.model.setStatus((byte)-1);
               this.model.setErrMsg(var1.toString());
               this.database.updateError(this.model.getId(), var2, this.model.getSoFar());
            } catch (SQLiteFullException var3) {
               var4 = var3;
               SQLiteFullException var5 = (SQLiteFullException)var3;
               this.handleSQLiteFullException(var3);
               break label14;
            }

            var4 = var2;
         }
      }

      this.processParams.setException((Exception)var4);
      this.onStatusChanged((byte)-1);
   }

   private void handlePaused() {
      this.model.setStatus((byte)-2);
      this.database.updatePause(this.model.getId(), this.model.getSoFar());
      this.onStatusChanged((byte)-2);
   }

   private void handleProgress() {
      if (this.model.getSoFar() == this.model.getTotal()) {
         this.database.updateProgress(this.model.getId(), this.model.getSoFar());
      } else {
         if (this.needSetProcess.compareAndSet(true, false)) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.i(this, "handleProgress update model's status with progress");
            }

            this.model.setStatus((byte)3);
         }

         if (this.needCallbackProgressToUser.compareAndSet(true, false)) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.i(this, "handleProgress notify user progress status");
            }

            this.onStatusChanged((byte)3);
         }

      }
   }

   private void handleRetry(Exception var1, int var2) {
      var1 = this.exFiltrate(var1);
      this.processParams.setException(var1);
      this.processParams.setRetryingTimes(this.maxRetryTimes - var2);
      this.model.setStatus((byte)5);
      this.model.setErrMsg(var1.toString());
      this.database.updateRetry(this.model.getId(), var1);
      this.onStatusChanged((byte)5);
   }

   private void handleSQLiteFullException(SQLiteFullException var1) {
      int var2 = this.model.getId();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "the data of the task[%d] is dirty, because the SQLite full exception[%s], so remove it from the database directly.", var2, var1.toString());
      }

      this.model.setErrMsg(var1.toString());
      this.model.setStatus((byte)-1);
      this.database.remove(var2);
      this.database.removeConnections(var2);
   }

   private void inspectNeedCallbackToUser(long var1) {
      boolean var3;
      label35: {
         if (!this.isFirstCallback.compareAndSet(true, false)) {
            long var4 = this.lastCallbackTimestamp;
            if (this.callbackMinIntervalBytes == -1L || this.callbackIncreaseBuffer.get() < this.callbackMinIntervalBytes || var1 - var4 < (long)this.callbackProgressMinInterval) {
               var3 = false;
               break label35;
            }
         }

         var3 = true;
      }

      if (var3 && this.needCallbackProgressToUser.compareAndSet(false, true)) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.i(this, "inspectNeedCallbackToUser need callback to user");
         }

         this.lastCallbackTimestamp = var1;
         this.callbackIncreaseBuffer.set(0L);
      }

   }

   private boolean interceptBeforeCompleted() {
      if (this.model.isChunked()) {
         FileDownloadModel var1 = this.model;
         var1.setTotal(var1.getSoFar());
      } else if (this.model.getSoFar() != this.model.getTotal()) {
         this.onErrorDirectly(new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("sofar[%d] not equal total[%d]", this.model.getSoFar(), this.model.getTotal())));
         return true;
      }

      return false;
   }

   private void onStatusChanged(byte var1) {
      if (var1 == -2) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "High concurrent cause, Already paused and we don't need to call-back to Task in here, %d", this.model.getId());
         }

      } else {
         MessageSnapshotFlow.getImpl().inflow(MessageSnapshotTaker.take(var1, this.model, this.processParams));
      }
   }

   private void renameTempFile() throws IOException {
      String var6 = this.model.getTempFilePath();
      Object var5 = this.model.getTargetFilePath();
      File var7 = new File(var6);

      boolean var1;
      label307: {
         Throwable var10000;
         label306: {
            long var3;
            boolean var10001;
            IOException var29;
            label311: {
               File var8;
               try {
                  var8 = new File((String)var5);
                  if (var8.exists()) {
                     var3 = var8.length();
                     if (!var8.delete()) {
                        break label311;
                     }

                     FileDownloadLog.w(this, "The target file([%s], [%d]) will be replaced with the new downloaded file[%d]", var5, var3, var7.length());
                  }
               } catch (Throwable var28) {
                  var10000 = var28;
                  var10001 = false;
                  break label306;
               }

               boolean var2;
               try {
                  var2 = var7.renameTo(var8);
               } catch (Throwable var27) {
                  var10000 = var27;
                  var10001 = false;
                  break label306;
               }

               var1 = var2 ^ true;
               if (!var1) {
                  if (var1 && var7.exists() && !var7.delete()) {
                     FileDownloadLog.w(this, "delete the temp file(%s) failed, on completed downloading.", var6);
                  }

                  return;
               }

               try {
                  var29 = new IOException(FileDownloadUtils.formatString("Can't rename the  temp downloaded file(%s) to the target file(%s)", var6, var5));
                  throw var29;
               } finally {
                  break label307;
               }
            }

            label288:
            try {
               var29 = new IOException(FileDownloadUtils.formatString("Can't delete the old file([%s], [%d]), so can't replace it with the new downloaded one.", var5, var3));
               throw var29;
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label288;
            }
         }

         var5 = var10000;
         var1 = true;
      }

      if (var1 && var7.exists() && !var7.delete()) {
         FileDownloadLog.w(this, "delete the temp file(%s) failed, on completed downloading.", var6);
      }

      throw var5;
   }

   private void sendMessage(Message var1) {
      synchronized(this){}

      try {
         if (!this.handlerThread.isAlive()) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", var1.what);
            }

            return;
         }

         try {
            this.handler.sendMessage(var1);
         } catch (IllegalStateException var5) {
            if (this.handlerThread.isAlive()) {
               throw var5;
            }

            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "require callback %d but the host thread of the flow has already dead, what is occurred because of there are several reason can final this flow on different thread.", var1.what);
            }
         }
      } finally {
         ;
      }

   }

   void discardAllMessage() {
      Handler var1 = this.handler;
      if (var1 != null) {
         var1.removeCallbacksAndMessages((Object)null);
         this.handlerThread.quit();
         this.parkThread = Thread.currentThread();

         while(this.handlingMessage) {
            LockSupport.parkNanos(TimeUnit.MILLISECONDS.toNanos(100L));
         }

         this.parkThread = null;
      }

   }

   public boolean handleMessage(Message var1) {
      label98: {
         this.handlingMessage = true;
         int var2 = var1.what;
         Throwable var10000;
         boolean var10001;
         if (var2 != 3) {
            if (var2 != 5) {
               break label98;
            }

            label90:
            try {
               this.handleRetry((Exception)var1.obj, var1.arg1);
               break label98;
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label90;
            }
         } else {
            label93:
            try {
               this.handleProgress();
               break label98;
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label93;
            }
         }

         Throwable var9 = var10000;
         this.handlingMessage = false;
         if (this.parkThread != null) {
            LockSupport.unpark(this.parkThread);
         }

         throw var9;
      }

      this.handlingMessage = false;
      if (this.parkThread != null) {
         LockSupport.unpark(this.parkThread);
      }

      return true;
   }

   public boolean isAlive() {
      HandlerThread var2 = this.handlerThread;
      boolean var1;
      if (var2 != null && var2.isAlive()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void onCompletedDirectly() throws IOException {
      if (!this.interceptBeforeCompleted()) {
         this.handleCompleted();
      }
   }

   void onConnected(boolean var1, long var2, String var4, String var5) throws IllegalArgumentException {
      String var6 = this.model.getETag();
      if (var6 != null && !var6.equals(var4)) {
         throw new IllegalArgumentException(FileDownloadUtils.formatString("callback onConnected must with precondition succeed, but the etag is changes(%s != %s)", var4, var6));
      } else {
         this.processParams.setResuming(var1);
         this.model.setStatus((byte)2);
         this.model.setTotal(var2);
         this.model.setETag(var4);
         this.model.setFilename(var5);
         this.database.updateConnected(this.model.getId(), var2, var4, var5);
         this.onStatusChanged((byte)2);
         this.callbackMinIntervalBytes = calculateCallbackMinIntervalBytes(var2, (long)this.callbackProgressMaxCount);
         this.needSetProcess.compareAndSet(false, true);
      }
   }

   void onErrorDirectly(Exception var1) {
      this.handleError(var1);
   }

   void onMultiConnection() {
      HandlerThread var1 = new HandlerThread("source-status-callback");
      this.handlerThread = var1;
      var1.start();
      this.handler = new Handler(this.handlerThread.getLooper(), this);
   }

   void onPausedDirectly() {
      this.handlePaused();
   }

   public void onPending() {
      this.model.setStatus((byte)1);
      this.database.updatePending(this.model.getId());
      this.onStatusChanged((byte)1);
   }

   void onProgress(long var1) {
      this.callbackIncreaseBuffer.addAndGet(var1);
      this.model.increaseSoFar(var1);
      this.inspectNeedCallbackToUser(SystemClock.elapsedRealtime());
      if (this.handler == null) {
         this.handleProgress();
      } else if (this.needCallbackProgressToUser.get()) {
         this.sendMessage(this.handler.obtainMessage(3));
      }

   }

   void onRetry(Exception var1, int var2) {
      this.callbackIncreaseBuffer.set(0L);
      Handler var3 = this.handler;
      if (var3 == null) {
         this.handleRetry(var1, var2);
      } else {
         this.sendMessage(var3.obtainMessage(5, var2, 0, var1));
      }

   }

   void onStartThread() {
      this.model.setStatus((byte)6);
      this.onStatusChanged((byte)6);
      this.database.onTaskStart(this.model.getId());
   }

   public static class ProcessParams {
      private Exception exception;
      private boolean isResuming;
      private int retryingTimes;

      public Exception getException() {
         return this.exception;
      }

      public int getRetryingTimes() {
         return this.retryingTimes;
      }

      public boolean isResuming() {
         return this.isResuming;
      }

      void setException(Exception var1) {
         this.exception = var1;
      }

      void setResuming(boolean var1) {
         this.isResuming = var1;
      }

      void setRetryingTimes(int var1) {
         this.retryingTimes = var1;
      }
   }
}
