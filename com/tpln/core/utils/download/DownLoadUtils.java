package com.tpln.core.utils.download;

import android.content.Context;
import android.os.CountDownTimer;
import android.text.TextUtils;
import com.liulishuo.filedownloader.BaseDownloadTask;
import com.liulishuo.filedownloader.FileDownloadLargeFileListener;
import com.liulishuo.filedownloader.FileDownloadListener;
import com.liulishuo.filedownloader.FileDownloader;
import com.tpln.core.R.string;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.ResourceUtils;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0013\u001a\u00020\u0014H\u0002J$\u0010\u0015\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\bJ.\u0010\u001a\u001a\u00020\u00142\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\b\b\u0002\u0010\u0019\u001a\u00020\b2\b\b\u0002\u0010\u001b\u001a\u00020\u000eJ\u0006\u0010\u001c\u001a\u00020\u0014J\u0006\u0010\u001d\u001a\u00020\u0014J\u0010\u0010\u001e\u001a\u00020\u00142\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010J\"\u0010\u001f\u001a\u00020\u00142\b\u0010 \u001a\u0004\u0018\u00010\f2\u0006\u0010!\u001a\u00020\u000e2\u0006\u0010\"\u001a\u00020\u000eH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006#"},
   d2 = {"Lcom/tpln/core/utils/download/DownLoadUtils;", "", "()V", "fileDownloadLargeFileListener", "Lcom/liulishuo/filedownloader/FileDownloadLargeFileListener;", "fileDownloader", "Lcom/liulishuo/filedownloader/FileDownloader;", "isFirst", "", "lastProgress", "", "mTask", "Lcom/liulishuo/filedownloader/BaseDownloadTask;", "mTotalBytes", "", "onDownLoadListener", "Lcom/tpln/core/utils/download/OnDownLoadListener;", "timer", "Landroid/os/CountDownTimer;", "cancelTimer", "", "downLoadFile", "url", "", "path", "isShowTips", "downLoadFileSpeedObserve", "timeoutMillis", "pause", "pauseAll", "setOnDownLoadListener", "startTimer", "task", "totalBytes", "millisInFuture", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DownLoadUtils {
   private FileDownloadLargeFileListener fileDownloadLargeFileListener;
   private final FileDownloader fileDownloader;
   private boolean isFirst;
   private int lastProgress;
   private BaseDownloadTask mTask;
   private long mTotalBytes;
   private OnDownLoadListener onDownLoadListener;
   private CountDownTimer timer;

   public DownLoadUtils() {
      FileDownloader var1 = FileDownloader.getImpl();
      Intrinsics.checkNotNullExpressionValue(var1, "getImpl()");
      this.fileDownloader = var1;
      this.isFirst = true;
      FileDownloader.setup((Context)AppManagerKt.getApplication());
   }

   private final void cancelTimer() {
      this.mTask = null;
      this.isFirst = true;
      CountDownTimer var1 = this.timer;
      if (var1 != null) {
         var1.cancel();
      }

      this.timer = null;
   }

   // $FF: synthetic method
   public static void downLoadFile$default(DownLoadUtils var0, String var1, String var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = true;
      }

      var0.downLoadFile(var1, var2, var3);
   }

   // $FF: synthetic method
   public static void downLoadFileSpeedObserve$default(DownLoadUtils var0, String var1, String var2, boolean var3, long var4, int var6, Object var7) {
      if ((var6 & 4) != 0) {
         var3 = true;
      }

      if ((var6 & 8) != 0) {
         var4 = 30000L;
      }

      var0.downLoadFileSpeedObserve(var1, var2, var3, var4);
   }

   private final void startTimer(BaseDownloadTask var1, long var2, long var4) {
      int var6;
      if (var1 != null) {
         var6 = (int)((double)var1.getSoFarBytes() / (double)var2 * (double)100);
      } else {
         var6 = 0;
      }

      this.lastProgress = var6;
      this.timer = (new CountDownTimer(var4, this, var2) {
         final long $totalBytes;
         final DownLoadUtils this$0;

         {
            this.this$0 = var3;
            this.$totalBytes = var4;
         }

         public void onFinish() {
            DownLoadUtils var5 = this.this$0;
            BaseDownloadTask var4 = var5.mTask;
            int var1;
            if (var4 != null) {
               long var2 = this.$totalBytes;
               var1 = (int)((double)var4.getSoFarBytes() / (double)var2 * (double)100);
            } else {
               var1 = 0;
            }

            var5.lastProgress = var1;
            this.start();
         }

         public void onTick(long var1) {
            if (var1 <= 1000L) {
               BaseDownloadTask var4 = this.this$0.mTask;
               int var3;
               if (var4 != null) {
                  var1 = this.$totalBytes;
                  var3 = (int)((double)var4.getSoFarBytes() / (double)var1 * (double)100);
               } else {
                  var3 = 0;
               }

               if (var3 == this.this$0.lastProgress) {
                  OnDownLoadListener var5 = this.this$0.onDownLoadListener;
                  if (var5 != null) {
                     var5.error((Throwable)(new Exception(ResourceUtils.getString(string.download_timeout))));
                  }

                  this.this$0.pause();
                  this.this$0.cancelTimer();
               }
            }

         }
      }).start();
   }

   public final void downLoadFile(String var1, String var2, boolean var3) {
      if (TextUtils.isEmpty((CharSequence)var1)) {
         OnDownLoadListener var5 = this.onDownLoadListener;
         if (var5 != null) {
            var5.error((Throwable)(new Exception("download url is null")));
         }

      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("下载地址 == ");
         var4.append(var1);
         L.e(var4.toString());
         this.fileDownloadLargeFileListener = (FileDownloadLargeFileListener)(new FileDownloadLargeFileListener(this, var3) {
            final boolean $isShowTips;
            final DownLoadUtils this$0;

            {
               this.this$0 = var1;
               this.$isShowTips = var2;
            }

            protected void blockComplete(BaseDownloadTask var1) {
               Intrinsics.checkNotNullParameter(var1, "task");
            }

            protected void completed(BaseDownloadTask var1) {
               Intrinsics.checkNotNullParameter(var1, "task");
               OnDownLoadListener var2 = this.this$0.onDownLoadListener;
               if (var2 != null) {
                  var2.completed();
               }

            }

            protected void error(BaseDownloadTask var1, Throwable var2) {
               Intrinsics.checkNotNullParameter(var1, "task");
               Intrinsics.checkNotNullParameter(var2, "e");
               OnDownLoadListener var3 = this.this$0.onDownLoadListener;
               if (var3 != null) {
                  var3.error(var2);
               }

            }

            protected void paused(BaseDownloadTask var1, long var2, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
               OnDownLoadListener var6 = this.this$0.onDownLoadListener;
               if (var6 != null) {
                  var6.onPause();
               }

            }

            protected void pending(BaseDownloadTask var1, long var2, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
            }

            protected void progress(BaseDownloadTask var1, long var2, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
               OnDownLoadListener var6 = this.this$0.onDownLoadListener;
               if (var6 != null) {
                  var6.progress((int)((double)var2 / (double)var4 * (double)100));
               }

            }

            protected void retry(BaseDownloadTask var1, Throwable var2, int var3, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
               Intrinsics.checkNotNullParameter(var2, "ex");
               super.retry(var1, var2, var3, var4);
               if (this.$isShowTips) {
                  UIExtsKt.globalToast$default(string.download_retry, 0, 2, (Object)null);
               }

            }

            protected void warn(BaseDownloadTask var1) {
               Intrinsics.checkNotNullParameter(var1, "task");
            }
         });
         this.fileDownloader.create(var1).setPath(var2).setAutoRetryTimes(5).setListener((FileDownloadListener)this.fileDownloadLargeFileListener).start();
      }
   }

   public final void downLoadFileSpeedObserve(String var1, String var2, boolean var3, long var4) {
      if (TextUtils.isEmpty((CharSequence)var1)) {
         OnDownLoadListener var7 = this.onDownLoadListener;
         if (var7 != null) {
            var7.error((Throwable)(new Exception("download url is null")));
         }

      } else {
         if (this.isFirst) {
            this.isFirst = false;
            this.startTimer(this.mTask, this.mTotalBytes, var4);
         }

         StringBuilder var6 = new StringBuilder();
         var6.append("下载地址 == ");
         var6.append(var1);
         L.e(var6.toString());
         this.fileDownloadLargeFileListener = (FileDownloadLargeFileListener)(new FileDownloadLargeFileListener(this, var3) {
            final boolean $isShowTips;
            final DownLoadUtils this$0;

            {
               this.this$0 = var1;
               this.$isShowTips = var2;
            }

            protected void blockComplete(BaseDownloadTask var1) {
               Intrinsics.checkNotNullParameter(var1, "task");
            }

            protected void completed(BaseDownloadTask var1) {
               Intrinsics.checkNotNullParameter(var1, "task");
               this.this$0.cancelTimer();
               OnDownLoadListener var2 = this.this$0.onDownLoadListener;
               if (var2 != null) {
                  var2.completed();
               }

            }

            protected void error(BaseDownloadTask var1, Throwable var2) {
               Intrinsics.checkNotNullParameter(var1, "task");
               Intrinsics.checkNotNullParameter(var2, "e");
               this.this$0.cancelTimer();
               OnDownLoadListener var3 = this.this$0.onDownLoadListener;
               if (var3 != null) {
                  var3.error(var2);
               }

            }

            protected void paused(BaseDownloadTask var1, long var2, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
               this.this$0.cancelTimer();
               OnDownLoadListener var6 = this.this$0.onDownLoadListener;
               if (var6 != null) {
                  var6.onPause();
               }

            }

            protected void pending(BaseDownloadTask var1, long var2, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
            }

            protected void progress(BaseDownloadTask var1, long var2, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
               OnDownLoadListener var6 = this.this$0.onDownLoadListener;
               if (var6 != null) {
                  DownLoadUtils var7 = this.this$0;
                  var6.progress((int)((double)var2 / (double)var4 * (double)100));
                  var7.mTask = var1;
                  var7.mTotalBytes = var4;
               }

            }

            protected void retry(BaseDownloadTask var1, Throwable var2, int var3, long var4) {
               Intrinsics.checkNotNullParameter(var1, "task");
               Intrinsics.checkNotNullParameter(var2, "ex");
               super.retry(var1, var2, var3, var4);
               if (this.$isShowTips) {
                  UIExtsKt.globalToast$default(string.download_retry, 0, 2, (Object)null);
               }

            }

            protected void warn(BaseDownloadTask var1) {
               Intrinsics.checkNotNullParameter(var1, "task");
            }
         });
         this.fileDownloader.create(var1).setPath(var2).setAutoRetryTimes(5).setListener((FileDownloadListener)this.fileDownloadLargeFileListener).start();
      }
   }

   public final void pause() {
      FileDownloadLargeFileListener var1 = this.fileDownloadLargeFileListener;
      if (var1 != null) {
         this.fileDownloader.pause((FileDownloadListener)var1);
         this.cancelTimer();
      }

   }

   public final void pauseAll() {
      this.fileDownloader.pauseAll();
      this.cancelTimer();
   }

   public final void setOnDownLoadListener(OnDownLoadListener var1) {
      this.onDownLoadListener = var1;
   }
}
