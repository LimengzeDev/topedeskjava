package com.liulishuo.filedownloader.download;

import com.liulishuo.filedownloader.IThreadPoolMonitor;
import com.liulishuo.filedownloader.connection.FileDownloadConnection;
import com.liulishuo.filedownloader.database.FileDownloadDatabase;
import com.liulishuo.filedownloader.exception.FileDownloadGiveUpRetryException;
import com.liulishuo.filedownloader.exception.FileDownloadHttpException;
import com.liulishuo.filedownloader.exception.FileDownloadNetworkPolicyException;
import com.liulishuo.filedownloader.exception.FileDownloadOutOfSpaceException;
import com.liulishuo.filedownloader.exception.FileDownloadSecurityException;
import com.liulishuo.filedownloader.model.ConnectionModel;
import com.liulishuo.filedownloader.model.FileDownloadHeader;
import com.liulishuo.filedownloader.model.FileDownloadModel;
import com.liulishuo.filedownloader.stream.FileDownloadOutputStream;
import com.liulishuo.filedownloader.util.FileDownloadExecutors;
import com.liulishuo.filedownloader.util.FileDownloadHelper;
import com.liulishuo.filedownloader.util.FileDownloadLog;
import com.liulishuo.filedownloader.util.FileDownloadProperties;
import com.liulishuo.filedownloader.util.FileDownloadUtils;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.Future;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.atomic.AtomicBoolean;

public class DownloadLaunchRunnable implements Runnable, ProcessCallback {
   private static final ThreadPoolExecutor DOWNLOAD_EXECUTOR = FileDownloadExecutors.newFixedThreadPool("ConnectionBlock");
   private static final int HTTP_REQUESTED_RANGE_NOT_SATISFIABLE = 416;
   private static final int TOTAL_VALUE_IN_CHUNKED_RESOURCE = -1;
   private boolean acceptPartial;
   private final AtomicBoolean alive;
   private final FileDownloadDatabase database;
   private final int defaultConnectionCount;
   private final ArrayList<DownloadRunnable> downloadRunnableList;
   private volatile boolean error;
   private volatile Exception errorException;
   private boolean isChunked;
   private final boolean isForceReDownload;
   private boolean isNeedForceDiscardRange;
   private boolean isResumeAvailableOnDB;
   private boolean isSingleConnection;
   private boolean isTriedFixRangeNotSatisfiable;
   private final boolean isWifiRequired;
   private long lastCallbackBytes;
   private long lastCallbackTimestamp;
   private long lastUpdateBytes;
   private long lastUpdateTimestamp;
   private final FileDownloadModel model;
   private volatile boolean paused;
   private String redirectedUrl;
   private DownloadRunnable singleDownloadRunnable;
   private final DownloadStatusCallback statusCallback;
   private final boolean supportSeek;
   private final IThreadPoolMonitor threadPoolMonitor;
   private final FileDownloadHeader userRequestHeader;
   int validRetryTimes;

   private DownloadLaunchRunnable(DownloadStatusCallback var1, FileDownloadModel var2, FileDownloadHeader var3, IThreadPoolMonitor var4, int var5, int var6, boolean var7, boolean var8, int var9) {
      this.defaultConnectionCount = 5;
      this.isNeedForceDiscardRange = false;
      this.downloadRunnableList = new ArrayList(5);
      this.lastCallbackBytes = 0L;
      this.lastCallbackTimestamp = 0L;
      this.lastUpdateBytes = 0L;
      this.lastUpdateTimestamp = 0L;
      this.alive = new AtomicBoolean(true);
      this.paused = false;
      this.isTriedFixRangeNotSatisfiable = false;
      this.model = var2;
      this.userRequestHeader = var3;
      this.isForceReDownload = var7;
      this.isWifiRequired = var8;
      this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
      this.supportSeek = CustomComponentHolder.getImpl().isSupportSeek();
      this.threadPoolMonitor = var4;
      this.validRetryTimes = var9;
      this.statusCallback = var1;
   }

   private DownloadLaunchRunnable(FileDownloadModel var1, FileDownloadHeader var2, IThreadPoolMonitor var3, int var4, int var5, boolean var6, boolean var7, int var8) {
      this.defaultConnectionCount = 5;
      this.isNeedForceDiscardRange = false;
      this.downloadRunnableList = new ArrayList(5);
      this.lastCallbackBytes = 0L;
      this.lastCallbackTimestamp = 0L;
      this.lastUpdateBytes = 0L;
      this.lastUpdateTimestamp = 0L;
      this.alive = new AtomicBoolean(true);
      this.paused = false;
      this.isTriedFixRangeNotSatisfiable = false;
      this.model = var1;
      this.userRequestHeader = var2;
      this.isForceReDownload = var6;
      this.isWifiRequired = var7;
      this.database = CustomComponentHolder.getImpl().getDatabaseInstance();
      this.supportSeek = CustomComponentHolder.getImpl().isSupportSeek();
      this.threadPoolMonitor = var3;
      this.validRetryTimes = var8;
      this.statusCallback = new DownloadStatusCallback(var1, var8, var4, var5);
   }

   // $FF: synthetic method
   DownloadLaunchRunnable(FileDownloadModel var1, FileDownloadHeader var2, IThreadPoolMonitor var3, int var4, int var5, boolean var6, boolean var7, int var8, Object var9) {
      this(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private int calcConnectionCount(long var1) {
      if (this.isMultiConnectionAvailable()) {
         return this.isResumeAvailableOnDB ? this.model.getConnectionCount() : CustomComponentHolder.getImpl().determineConnectionCount(this.model.getId(), this.model.getUrl(), this.model.getPath(), var1);
      } else {
         return 1;
      }
   }

   private void checkupAfterGetFilename() throws RetryDirectly, DiscardSafely {
      int var1 = this.model.getId();
      if (this.model.isPathAsDirectory()) {
         String var3 = this.model.getTargetFilePath();
         int var2 = FileDownloadUtils.generateId(this.model.getUrl(), var3);
         if (FileDownloadHelper.inspectAndInflowDownloaded(var1, var3, this.isForceReDownload, false)) {
            this.database.remove(var1);
            this.database.removeConnections(var1);
            throw new DiscardSafely(this);
         }

         FileDownloadModel var5 = this.database.find(var2);
         if (var5 != null) {
            if (FileDownloadHelper.inspectAndInflowDownloading(var1, var5, this.threadPoolMonitor, false)) {
               this.database.remove(var1);
               this.database.removeConnections(var1);
               throw new DiscardSafely(this);
            }

            List var4 = this.database.findConnectionModel(var2);
            this.database.remove(var2);
            this.database.removeConnections(var2);
            FileDownloadUtils.deleteTargetFile(this.model.getTargetFilePath());
            if (FileDownloadUtils.isBreakpointAvailable(var2, var5)) {
               this.model.setSoFar(var5.getSoFar());
               this.model.setTotal(var5.getTotal());
               this.model.setETag(var5.getETag());
               this.model.setConnectionCount(var5.getConnectionCount());
               this.database.update(this.model);
               if (var4 != null) {
                  Iterator var6 = var4.iterator();

                  while(var6.hasNext()) {
                     ConnectionModel var7 = (ConnectionModel)var6.next();
                     var7.setId(var1);
                     this.database.insertConnectionModel(var7);
                  }
               }

               throw new RetryDirectly(this);
            }
         }

         if (FileDownloadHelper.inspectAndInflowConflictPath(var1, this.model.getSoFar(), this.model.getTempFilePath(), var3, this.threadPoolMonitor)) {
            this.database.remove(var1);
            this.database.removeConnections(var1);
            throw new DiscardSafely(this);
         }
      }

   }

   private void checkupBeforeConnect() throws FileDownloadGiveUpRetryException {
      if (this.isWifiRequired && !FileDownloadUtils.checkPermission("android.permission.ACCESS_NETWORK_STATE")) {
         throw new FileDownloadGiveUpRetryException(FileDownloadUtils.formatString("Task[%d] can't start the download runnable, because this task require wifi, but user application nor current process has %s, so we can't check whether the network type connection.", this.model.getId(), "android.permission.ACCESS_NETWORK_STATE"));
      } else if (this.isWifiRequired && FileDownloadUtils.isNetworkNotOnWifiType()) {
         throw new FileDownloadNetworkPolicyException();
      }
   }

   static DownloadLaunchRunnable createForTest(DownloadStatusCallback var0, FileDownloadModel var1, FileDownloadHeader var2, IThreadPoolMonitor var3, int var4, int var5, boolean var6, boolean var7, int var8) {
      return new DownloadLaunchRunnable(var0, var1, var2, var3, var4, var5, var6, var7, var8);
   }

   private int determineConnectionCount() {
      return 5;
   }

   private void fetchWithMultipleConnection(List<ConnectionModel> var1, long var2) throws InterruptedException {
      int var4 = this.model.getId();
      String var11 = this.model.getETag();
      String var10 = this.redirectedUrl;
      if (var10 == null) {
         var10 = this.model.getUrl();
      }

      String var12 = this.model.getTempFilePath();
      if (FileDownloadLog.NEED_LOG) {
         FileDownloadLog.d(this, "fetch data with multiple connection(count: [%d]) for task[%d] totalLength[%d]", var1.size(), var4, var2);
      }

      boolean var9 = this.isResumeAvailableOnDB;
      Iterator var14 = var1.iterator();
      long var5 = 0L;

      DownloadRunnable var19;
      while(var14.hasNext()) {
         ConnectionModel var13 = (ConnectionModel)var14.next();
         long var7;
         if (var13.getEndOffset() == -1L) {
            var7 = var2 - var13.getCurrentOffset();
         } else {
            var7 = var13.getEndOffset() - var13.getCurrentOffset() + 1L;
         }

         var5 += var13.getCurrentOffset() - var13.getStartOffset();
         if (var7 == 0L) {
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "pass connection[%d-%d], because it has been completed", var13.getId(), var13.getIndex());
            }
         } else {
            DownloadRunnable.Builder var17 = new DownloadRunnable.Builder();
            ConnectionProfile var15 = ConnectionProfile.ConnectionProfileBuild.buildConnectionProfile(var13.getStartOffset(), var13.getCurrentOffset(), var13.getEndOffset(), var7);
            DownloadRunnable.Builder var16 = var17.setId(var4).setConnectionIndex(var13.getIndex()).setCallback(this).setUrl(var10);
            String var18;
            if (var9) {
               var18 = var11;
            } else {
               var18 = null;
            }

            var19 = var16.setEtag(var18).setHeader(this.userRequestHeader).setWifiRequired(this.isWifiRequired).setConnectionModel(var15).setPath(var12).build();
            if (FileDownloadLog.NEED_LOG) {
               FileDownloadLog.d(this, "enable multiple connection: %s", var13);
            }

            if (var19 == null) {
               throw new IllegalArgumentException("the download runnable must not be null!");
            }

            this.downloadRunnableList.add(var19);
         }
      }

      if (var5 != this.model.getSoFar()) {
         FileDownloadLog.w(this, "correct the sofar[%d] from connection table[%d]", this.model.getSoFar(), var5);
         this.model.setSoFar(var5);
      }

      ArrayList var21 = new ArrayList(this.downloadRunnableList.size());
      Iterator var22 = this.downloadRunnableList.iterator();

      while(var22.hasNext()) {
         var19 = (DownloadRunnable)var22.next();
         if (this.paused) {
            var19.pause();
         } else {
            var21.add(Executors.callable(var19));
         }
      }

      if (this.paused) {
         this.model.setStatus((byte)-2);
      } else {
         var1 = DOWNLOAD_EXECUTOR.invokeAll(var21);
         if (FileDownloadLog.NEED_LOG) {
            Iterator var20 = var1.iterator();

            while(var20.hasNext()) {
               Future var23 = (Future)var20.next();
               FileDownloadLog.d(this, "finish sub-task for [%d] %B %B", var4, var23.isDone(), var23.isCancelled());
            }
         }

      }
   }

   private void handlePreAllocate(long var1, String var3) throws IOException, IllegalAccessException {
      FileDownloadOutputStream var12 = null;
      FileDownloadOutputStream var10 = null;
      if (var1 != -1L) {
         label1060: {
            Throwable var10000;
            label1057: {
               FileDownloadOutputStream var11;
               boolean var10001;
               try {
                  var11 = FileDownloadUtils.createOutputStream(this.model.getTempFilePath());
               } catch (Throwable var122) {
                  var10000 = var122;
                  var10001 = false;
                  break label1057;
               }

               var10 = var11;

               File var125;
               try {
                  var125 = new File;
               } catch (Throwable var121) {
                  var10000 = var121;
                  var10001 = false;
                  break label1057;
               }

               var10 = var11;

               try {
                  var125.<init>(var3);
               } catch (Throwable var120) {
                  var10000 = var120;
                  var10001 = false;
                  break label1057;
               }

               var10 = var11;

               long var6;
               try {
                  var6 = var125.length();
               } catch (Throwable var119) {
                  var10000 = var119;
                  var10001 = false;
                  break label1057;
               }

               long var4 = var1 - var6;
               var10 = var11;

               long var8;
               try {
                  var8 = FileDownloadUtils.getFreeSpaceBytes(var3);
               } catch (Throwable var118) {
                  var10000 = var118;
                  var10001 = false;
                  break label1057;
               }

               if (var8 >= var4) {
                  label1058: {
                     var10 = var11;
                     var12 = var11;

                     try {
                        if (FileDownloadProperties.getImpl().fileNonPreAllocation) {
                           break label1060;
                        }
                     } catch (Throwable var117) {
                        var10000 = var117;
                        var10001 = false;
                        break label1058;
                     }

                     var10 = var11;

                     try {
                        var11.setLength(var1);
                     } catch (Throwable var116) {
                        var10000 = var116;
                        var10001 = false;
                        break label1058;
                     }

                     var12 = var11;
                     break label1060;
                  }
               } else {
                  label1059: {
                     var10 = var11;

                     FileDownloadOutOfSpaceException var123;
                     try {
                        var123 = new FileDownloadOutOfSpaceException;
                     } catch (Throwable var115) {
                        var10000 = var115;
                        var10001 = false;
                        break label1059;
                     }

                     var10 = var11;

                     try {
                        var123.<init>(var8, var4, var6);
                     } catch (Throwable var114) {
                        var10000 = var114;
                        var10001 = false;
                        break label1059;
                     }

                     var10 = var11;

                     label1010:
                     try {
                        throw var123;
                     } catch (Throwable var113) {
                        var10000 = var113;
                        var10001 = false;
                        break label1010;
                     }
                  }
               }
            }

            Throwable var124 = var10000;
            if (var10 != null) {
               var10.close();
            }

            throw var124;
         }
      }

      if (var12 != null) {
         var12.close();
      }

   }

   private void handleTrialConnectResult(Map<String, List<String>> var1, ConnectTask var2, FileDownloadConnection var3) throws IOException, RetryDirectly, IllegalArgumentException, FileDownloadSecurityException {
      int var6 = this.model.getId();
      int var7 = var3.getResponseCode();
      this.acceptPartial = FileDownloadUtils.isAcceptRange(var7, var3);
      boolean var4;
      if (var7 != 200 && var7 != 201 && var7 != 0) {
         var4 = false;
      } else {
         var4 = true;
      }

      boolean var5;
      long var9;
      String var11;
      String var12;
      label108: {
         var9 = FileDownloadUtils.findInstanceLengthForTrial(var3);
         var12 = this.model.getETag();
         var11 = FileDownloadUtils.findEtag(var6, var3);
         if (var7 != 412 && (var12 == null || var12.equals(var11) || !var4 && !this.acceptPartial) && (var7 != 201 || !var2.isRangeNotFromBeginning())) {
            label110: {
               if (var7 == 416) {
                  if (this.acceptPartial && var9 >= 0L) {
                     FileDownloadLog.w(this, "get 416 but the Content-Range is returned, no need to retry");
                  } else {
                     if (this.model.getSoFar() > 0L) {
                        FileDownloadLog.w(this, "get 416, precondition failed and just retry");
                        break label110;
                     }

                     if (!this.isNeedForceDiscardRange) {
                        this.isNeedForceDiscardRange = true;
                        FileDownloadLog.w(this, "get 416, precondition failed and need to retry with discarding range");
                        break label110;
                     }
                  }
               }

               var5 = false;
               break label108;
            }
         }

         var5 = true;
      }

      String var13;
      if (var5) {
         if (this.isResumeAvailableOnDB) {
            FileDownloadLog.w(this, "there is precondition failed on this request[%d] with old etag[%s]、new etag[%s]、response code is %d", var6, var12, var11, var7);
         }

         this.database.removeConnections(this.model.getId());
         FileDownloadUtils.deleteTaskFiles(this.model.getTargetFilePath(), this.model.getTempFilePath());
         this.isResumeAvailableOnDB = false;
         var13 = var11;
         if (var12 != null) {
            var13 = var11;
            if (var12.equals(var11)) {
               FileDownloadLog.w(this, "the old etag[%s] is the same to the new etag[%s], but the response status code is %d not Partial(206), so wo have to start this task from very beginning for task[%d]!", var12, var11, var7, var6);
               var13 = null;
            }
         }

         this.model.setSoFar(0L);
         this.model.setTotal(0L);
         this.model.setETag(var13);
         this.model.resetConnectionCount();
         this.database.updateOldEtagOverdue(var6, this.model.getETag(), this.model.getSoFar(), this.model.getTotal(), this.model.getConnectionCount());
         throw new RetryDirectly(this);
      } else {
         this.redirectedUrl = var2.getFinalRedirectedUrl();
         if (!this.acceptPartial && !var4) {
            throw new FileDownloadHttpException(var7, var1, var3.getResponseHeaderFields());
         } else {
            if (this.model.isPathAsDirectory()) {
               var13 = FileDownloadUtils.findFilename(var3, this.model.getUrl());
            } else {
               var13 = null;
            }

            boolean var8;
            if (var9 == -1L) {
               var8 = true;
            } else {
               var8 = false;
            }

            this.isChunked = var8;
            DownloadStatusCallback var14 = this.statusCallback;
            if (this.isResumeAvailableOnDB && this.acceptPartial) {
               var8 = true;
            } else {
               var8 = false;
            }

            var14.onConnected(var8, var9, var11, var13);
         }
      }
   }

   private boolean isMultiConnectionAvailable() {
      boolean var1 = this.isResumeAvailableOnDB;
      boolean var2 = false;
      if (var1 && this.model.getConnectionCount() <= 1) {
         return false;
      } else {
         var1 = var2;
         if (this.acceptPartial) {
            var1 = var2;
            if (this.supportSeek) {
               var1 = var2;
               if (!this.isChunked) {
                  var1 = true;
               }
            }
         }

         return var1;
      }
   }

   private void realDownloadWithMultiConnectionFromBeginning(long var1, int var3) throws InterruptedException {
      long var10 = var1 / (long)var3;
      int var5 = this.model.getId();
      ArrayList var13 = new ArrayList();
      long var6 = 0L;

      for(int var4 = 0; var4 < var3; ++var4) {
         long var8;
         if (var4 == var3 - 1) {
            var8 = -1L;
         } else {
            var8 = var6 + var10 - 1L;
         }

         ConnectionModel var12 = new ConnectionModel();
         var12.setId(var5);
         var12.setIndex(var4);
         var12.setStartOffset(var6);
         var12.setCurrentOffset(var6);
         var12.setEndOffset(var8);
         var13.add(var12);
         this.database.insertConnectionModel(var12);
         var6 += var10;
      }

      this.model.setConnectionCount(var3);
      this.database.updateConnectionCount(var5, var3);
      this.fetchWithMultipleConnection(var13, var1);
   }

   private void realDownloadWithMultiConnectionFromResume(int var1, List<ConnectionModel> var2) throws InterruptedException {
      if (var1 > 1 && var2.size() == var1) {
         this.fetchWithMultipleConnection(var2, this.model.getTotal());
      } else {
         throw new IllegalArgumentException();
      }
   }

   private void realDownloadWithSingleConnection(long var1) throws IOException, IllegalAccessException {
      ConnectionProfile var3;
      if (!this.acceptPartial) {
         this.model.setSoFar(0L);
         var3 = ConnectionProfile.ConnectionProfileBuild.buildBeginToEndConnectionProfile(var1);
      } else {
         var3 = ConnectionProfile.ConnectionProfileBuild.buildToEndConnectionProfile(this.model.getSoFar(), this.model.getSoFar(), var1 - this.model.getSoFar());
      }

      this.singleDownloadRunnable = (new DownloadRunnable.Builder()).setId(this.model.getId()).setConnectionIndex(-1).setCallback(this).setUrl(this.model.getUrl()).setEtag(this.model.getETag()).setHeader(this.userRequestHeader).setWifiRequired(this.isWifiRequired).setConnectionModel(var3).setPath(this.model.getTempFilePath()).build();
      this.model.setConnectionCount(1);
      this.database.updateConnectionCount(this.model.getId(), 1);
      if (this.paused) {
         this.model.setStatus((byte)-2);
         this.singleDownloadRunnable.pause();
      } else {
         this.singleDownloadRunnable.run();
      }

   }

   private void trialConnect() throws IOException, RetryDirectly, IllegalAccessException, FileDownloadSecurityException {
      Object var3 = null;
      FileDownloadConnection var1 = (FileDownloadConnection)var3;

      FileDownloadConnection var77;
      label700: {
         Throwable var10000;
         label701: {
            ConnectionProfile var2;
            boolean var10001;
            label702: {
               label703: {
                  try {
                     if (this.isNeedForceDiscardRange) {
                        break label703;
                     }
                  } catch (Throwable var76) {
                     var10000 = var76;
                     var10001 = false;
                     break label701;
                  }

                  var1 = (FileDownloadConnection)var3;

                  try {
                     var2 = ConnectionProfile.ConnectionProfileBuild.buildTrialConnectionProfile();
                     break label702;
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     break label701;
                  }
               }

               var1 = (FileDownloadConnection)var3;

               try {
                  var2 = ConnectionProfile.ConnectionProfileBuild.buildTrialConnectionProfileNoRange();
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label701;
               }
            }

            var1 = (FileDownloadConnection)var3;

            ConnectTask.Builder var4;
            try {
               var4 = new ConnectTask.Builder;
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label701;
            }

            var1 = (FileDownloadConnection)var3;

            try {
               var4.<init>();
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label701;
            }

            var1 = (FileDownloadConnection)var3;

            ConnectTask var79;
            try {
               var79 = var4.setDownloadId(this.model.getId()).setUrl(this.model.getUrl()).setEtag(this.model.getETag()).setHeader(this.userRequestHeader).setConnectionProfile(var2).build();
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break label701;
            }

            var1 = (FileDownloadConnection)var3;

            try {
               var77 = var79.connect();
            } catch (Throwable var70) {
               var10000 = var70;
               var10001 = false;
               break label701;
            }

            var1 = var77;

            label666:
            try {
               this.handleTrialConnectResult(var79.getRequestHeader(), var79, var77);
               break label700;
            } catch (Throwable var69) {
               var10000 = var69;
               var10001 = false;
               break label666;
            }
         }

         Throwable var78 = var10000;
         if (var1 != null) {
            var1.ending();
         }

         throw var78;
      }

      if (var77 != null) {
         var77.ending();
      }

   }

   public int getId() {
      return this.model.getId();
   }

   public String getTempFilePath() {
      return this.model.getTempFilePath();
   }

   void inspectTaskModelResumeAvailableOnDB(List<ConnectionModel> var1) {
      int var3 = this.model.getConnectionCount();
      String var8 = this.model.getTempFilePath();
      String var7 = this.model.getTargetFilePath();
      boolean var4 = false;
      boolean var2;
      if (var3 > 1) {
         var2 = true;
      } else {
         var2 = false;
      }

      long var5;
      label42: {
         if (!this.isNeedForceDiscardRange && (!var2 || this.supportSeek) && FileDownloadUtils.isBreakpointAvailable(this.model.getId(), this.model)) {
            if (!this.supportSeek) {
               var5 = (new File(var8)).length();
               break label42;
            }

            if (!var2) {
               var5 = this.model.getSoFar();
               break label42;
            }

            if (var3 == var1.size()) {
               var5 = ConnectionModel.getTotalOffset(var1);
               break label42;
            }
         }

         var5 = 0L;
      }

      this.model.setSoFar(var5);
      if (var5 > 0L) {
         var4 = true;
      }

      this.isResumeAvailableOnDB = var4;
      if (!var4) {
         this.database.removeConnections(this.model.getId());
         FileDownloadUtils.deleteTaskFiles(var7, var8);
      }

   }

   public boolean isAlive() {
      boolean var1;
      if (!this.alive.get() && !this.statusCallback.isAlive()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isRetry(Exception var1) {
      boolean var4 = var1 instanceof FileDownloadHttpException;
      boolean var3 = true;
      if (var4) {
         int var2 = ((FileDownloadHttpException)var1).getCode();
         if (this.isSingleConnection && var2 == 416 && !this.isTriedFixRangeNotSatisfiable) {
            FileDownloadUtils.deleteTaskFiles(this.model.getTargetFilePath(), this.model.getTempFilePath());
            this.isTriedFixRangeNotSatisfiable = true;
            return true;
         }
      }

      if (this.validRetryTimes <= 0 || var1 instanceof FileDownloadGiveUpRetryException) {
         var3 = false;
      }

      return var3;
   }

   public void onCompleted(DownloadRunnable param1, long param2, long param4) {
      // $FF: Couldn't be decompiled
   }

   public void onError(Exception var1) {
      this.error = true;
      this.errorException = var1;
      if (this.paused) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "the task[%d] has already been paused, so pass the error callback", this.model.getId());
         }

      } else {
         Iterator var2 = ((ArrayList)this.downloadRunnableList.clone()).iterator();

         while(var2.hasNext()) {
            DownloadRunnable var3 = (DownloadRunnable)var2.next();
            if (var3 != null) {
               var3.discard();
            }
         }

      }
   }

   public void onProgress(long var1) {
      if (!this.paused) {
         this.statusCallback.onProgress(var1);
      }
   }

   public void onRetry(Exception var1) {
      if (this.paused) {
         if (FileDownloadLog.NEED_LOG) {
            FileDownloadLog.d(this, "the task[%d] has already been paused, so pass the retry callback", this.model.getId());
         }

      } else {
         int var2 = this.validRetryTimes;
         int var3 = var2 - 1;
         this.validRetryTimes = var3;
         if (var2 < 0) {
            FileDownloadLog.e(this, "valid retry times is less than 0(%d) for download task(%d)", var3, this.model.getId());
         }

         this.statusCallback.onRetry(var1, this.validRetryTimes);
      }
   }

   public void pause() {
      this.paused = true;
      DownloadRunnable var1 = this.singleDownloadRunnable;
      if (var1 != null) {
         var1.pause();
      }

      Iterator var3 = ((ArrayList)this.downloadRunnableList.clone()).iterator();

      while(var3.hasNext()) {
         DownloadRunnable var2 = (DownloadRunnable)var3.next();
         if (var2 != null) {
            var2.pause();
         }
      }

   }

   public void pending() {
      this.inspectTaskModelResumeAvailableOnDB(this.database.findConnectionModel(this.model.getId()));
      this.statusCallback.onPending();
   }

   public void run() {
      // $FF: Couldn't be decompiled
   }

   public void syncProgressFromCache() {
      this.database.updateProgress(this.model.getId(), this.model.getSoFar());
   }

   public static class Builder {
      private Integer callbackProgressMaxCount;
      private FileDownloadHeader header;
      private Boolean isForceReDownload;
      private Boolean isWifiRequired;
      private Integer maxRetryTimes;
      private Integer minIntervalMillis;
      private FileDownloadModel model;
      private IThreadPoolMonitor threadPoolMonitor;

      public DownloadLaunchRunnable build() {
         if (this.model != null && this.threadPoolMonitor != null && this.minIntervalMillis != null && this.callbackProgressMaxCount != null && this.isForceReDownload != null && this.isWifiRequired != null && this.maxRetryTimes != null) {
            return new DownloadLaunchRunnable(this.model, this.header, this.threadPoolMonitor, this.minIntervalMillis, this.callbackProgressMaxCount, this.isForceReDownload, this.isWifiRequired, this.maxRetryTimes);
         } else {
            throw new IllegalArgumentException();
         }
      }

      public Builder setCallbackProgressMaxCount(Integer var1) {
         this.callbackProgressMaxCount = var1;
         return this;
      }

      public Builder setForceReDownload(Boolean var1) {
         this.isForceReDownload = var1;
         return this;
      }

      public Builder setHeader(FileDownloadHeader var1) {
         this.header = var1;
         return this;
      }

      public Builder setMaxRetryTimes(Integer var1) {
         this.maxRetryTimes = var1;
         return this;
      }

      public Builder setMinIntervalMillis(Integer var1) {
         this.minIntervalMillis = var1;
         return this;
      }

      public Builder setModel(FileDownloadModel var1) {
         this.model = var1;
         return this;
      }

      public Builder setThreadPoolMonitor(IThreadPoolMonitor var1) {
         this.threadPoolMonitor = var1;
         return this;
      }

      public Builder setWifiRequired(Boolean var1) {
         this.isWifiRequired = var1;
         return this;
      }
   }

   class DiscardSafely extends Throwable {
      final DownloadLaunchRunnable this$0;

      DiscardSafely(DownloadLaunchRunnable var1) {
         this.this$0 = var1;
      }
   }

   class RetryDirectly extends Throwable {
      final DownloadLaunchRunnable this$0;

      RetryDirectly(DownloadLaunchRunnable var1) {
         this.this$0 = var1;
      }
   }
}
