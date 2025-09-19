package com.tpln.clauncher.broadcast;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.tpln.clauncher.api.HomePageService;
import com.tpln.clauncher.bean.DownloadApkInfo;
import com.tpln.clauncher.bean.DownloadResourceInfo;
import com.tpln.core.exts.FileExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.network.entity.BaseModel;
import com.tpln.network.entity.BaseModelKt;
import com.tpln.network.entity.Result;
import com.tpln.network.retrofit.RetrofitToolFactory;
import com.tpln.network.retrofit.RetrofitToolFactory.Companion;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.Job.DefaultImpls;
import okhttp3.MediaType;
import okhttp3.RequestBody;

@Metadata(
   d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0014\u0018\u00002\u00020\u0001:\u0001MB\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010#\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u000bJ\u000e\u0010%\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0011J)\u0010&\u001a\u00020\u001a2!\u0010'\u001a\u001d\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a0\u0016J$\u0010(\u001a\u00020\u001a2\b\u0010)\u001a\u0004\u0018\u00010\b2\u0006\u0010*\u001a\u00020\b2\b\b\u0002\u0010+\u001a\u00020,H\u0002J\u0096\u0001\u0010-\u001a\u00020\u001a2\u0006\u0010.\u001a\u00020\b2\u0006\u0010)\u001a\u00020\b2\u0006\u0010/\u001a\u00020\b2\u0006\u00100\u001a\u00020\b2\u0006\u00101\u001a\u00020\b2d\b\u0002\u00102\u001a^\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(.\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b()\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(/\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(0\u0012\u0004\u0012\u00020\u001a\u0018\u000103H\u0002J7\u00104\u001a\u00020\u001a2\u0006\u00105\u001a\u00020\u00112%\b\u0002\u00102\u001a\u001f\u0012\u0013\u0012\u00110\u0011¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(5\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016H\u0002J\u0018\u00106\u001a\u00020\u001a2\u0006\u00107\u001a\u0002082\u0006\u00109\u001a\u00020:H\u0016J\b\u0010;\u001a\u00020\u001aH\u0002J\u000e\u0010<\u001a\u00020\u001a2\u0006\u00100\u001a\u00020\bJ\u000e\u0010=\u001a\u00020\u001a2\u0006\u0010>\u001a\u00020\bJ\u0010\u0010?\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u000bH\u0002J\u0010\u0010@\u001a\u00020\u001a2\u0006\u0010$\u001a\u00020\u0011H\u0002J\u0006\u0010A\u001a\u00020\u001aJ\u000e\u0010B\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006J\u000e\u0010C\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u0006J\u0006\u0010D\u001a\u00020\u001aJ\u0006\u0010E\u001a\u00020\u001aJ\b\u0010F\u001a\u00020\u001aH\u0002J\u0006\u0010G\u001a\u00020\u001aJ\u000e\u0010H\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\bJ\u0006\u0010I\u001a\u00020,J\"\u0010J\u001a\u00020\u001a2\u0006\u0010K\u001a\u00020\b2\u0006\u0010L\u001a\u00020\b2\n\b\u0002\u00105\u001a\u0004\u0018\u00010\u0011R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\t\u001a\u0012\u0012\u0004\u0012\u00020\u000b0\nj\b\u0012\u0004\u0012\u00020\u000b`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u001e\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00110\nj\b\u0012\u0004\u0012\u00020\u0011`\fX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R+\u0010\u0015\u001a\u001f\u0012\u0013\u0012\u00110\b¢\u0006\f\b\u0017\u0012\b\b\u0018\u0012\u0004\b\b(\u0019\u0012\u0004\u0012\u00020\u001a\u0018\u00010\u0016X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u001c\u001a\u00020\u001dX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u0010\u0010\"\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006N"},
   d2 = {"Lcom/tpln/clauncher/broadcast/PowerScreenReceiver;", "Landroid/content/BroadcastReceiver;", "()V", "mCheckMd5AndDeleteFileJob", "Lkotlinx/coroutines/Job;", "mCurrentScreenStates", "Lcom/tpln/clauncher/broadcast/PowerScreenReceiver$ScreenStates;", "mDownloadApkNameSuffix", "", "mDownloadApkQueue", "Ljava/util/HashSet;", "Lcom/tpln/clauncher/bean/DownloadApkInfo;", "Lkotlin/collections/HashSet;", "mDownloadApkQueueScreenStates", "mDownloadApkUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "mDownloadResourceQueue", "Lcom/tpln/clauncher/bean/DownloadResourceInfo;", "mDownloadResourceQueueScreenStates", "mDownloadResourceUtils", "mHeartBeatJob", "mScreenStatesListener", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "screenStates", "", "mUploadHeartBeatJob", "mUploadHeartTime", "", "getMUploadHeartTime", "()J", "setMUploadHeartTime", "(J)V", "mWriteFileJob", "addDownloadApkTask", "item", "addDownloadResourceTask", "addScreenStatesListener", "listener", "checkMd5OrSilentInstall", "md5", "apkFilePath", "onlyCheckMd5", "", "downloadAndInstall", "url", "savePath", "packageName", "path", "completedCallback", "Lkotlin/Function4;", "downloadAndSaveResource", "downloadResourceInfo", "onReceive", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "pauseDownloadTask", "removeAllDownloadApkTaskByPackageName", "removeAllDownloadResourceTaskByDownloadLink", "downloadLink", "removeDownloadApkTask", "removeDownloadResourceTask", "removeScreenStatesListener", "setDownloadApkTaskScreenStates", "setDownloadResourceTaskScreenStates", "startDownloadApk", "startDownloadResource", "startDownloadTask", "unRegister", "uploadHeartBeat", "uploadHeartBeatJobIsActive", "writeFileContent", "fileName", "content", "ScreenStates", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PowerScreenReceiver extends BroadcastReceiver {
   private Job mCheckMd5AndDeleteFileJob;
   private ScreenStates mCurrentScreenStates;
   private String mDownloadApkNameSuffix;
   private final HashSet<DownloadApkInfo> mDownloadApkQueue = new HashSet();
   private ScreenStates mDownloadApkQueueScreenStates;
   private DownLoadUtils mDownloadApkUtils;
   private final HashSet<DownloadResourceInfo> mDownloadResourceQueue;
   private ScreenStates mDownloadResourceQueueScreenStates;
   private DownLoadUtils mDownloadResourceUtils;
   private Job mHeartBeatJob;
   private Function1<? super String, Unit> mScreenStatesListener;
   private Job mUploadHeartBeatJob;
   private long mUploadHeartTime;
   private Job mWriteFileJob;

   public PowerScreenReceiver() {
      this.mDownloadApkQueueScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
      this.mDownloadResourceQueue = new HashSet();
      this.mDownloadResourceQueueScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
      this.mDownloadApkNameSuffix = ".apk";
      this.mCurrentScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_UNKNOWN;
      this.mUploadHeartTime = 300000L;
   }

   // $FF: synthetic method
   public static final void access$removeDownloadResourceTask(PowerScreenReceiver var0, DownloadResourceInfo var1) {
      var0.removeDownloadResourceTask(var1);
   }

   private final void checkMd5OrSilentInstall(String var1, String var2, boolean var3) {
      this.mCheckMd5AndDeleteFileJob = BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var3, var2, (Continuation)null) {
         final String $apkFilePath;
         final String $md5;
         final boolean $onlyCheckMd5;
         int label;

         {
            this.$md5 = var1;
            this.$onlyCheckMd5 = var2;
            this.$apkFilePath = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$md5, this.$onlyCheckMd5, this.$apkFilePath, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               Ref.BooleanRef var4 = new Ref.BooleanRef();
               Ref.ObjectRef var3 = new Ref.ObjectRef();
               String var5 = this.$md5;
               StringBuilder var2 = null;
               String var8;
               if (var5 != null) {
                  String var7 = this.$apkFilePath;
                  if ((new File(var7)).exists()) {
                     var3.element = FileExtsKt.fileGetMD5(new File(var7));
                     String var6 = var5.toUpperCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var6, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                     var8 = (String)var3.element;
                     if (var8 != null) {
                        var8 = var8.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                     } else {
                        var8 = null;
                     }

                     var4.element = Intrinsics.areEqual(var6, var8);
                     StringBuilder var11 = new StringBuilder();
                     var11.append("downloadCompletion apkFilePath:");
                     var11.append(var7);
                     var11.append(",md5=");
                     var8 = var5.toUpperCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                     var11.append(var8);
                     var11.append(", md5temp=");
                     var8 = (String)var3.element;
                     if (var8 != null) {
                        var8 = var8.toUpperCase(Locale.ROOT);
                        Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                     } else {
                        var8 = null;
                     }

                     var11.append(var8);
                     L.d(var11.toString());
                  }
               }

               if (var4.element && !this.$onlyCheckMd5) {
                  StringBuilder var12 = new StringBuilder();
                  var12.append("开始安装 apkFilePath:");
                  var12.append(this.$apkFilePath);
                  L.d(var12.toString());
                  if (MdmUtils.Companion.getINSTANCE().silentInstall(this.$apkFilePath, false)) {
                     var2 = new StringBuilder();
                     var8 = "安装成功 apkFilePath:";
                  } else {
                     var2 = new StringBuilder();
                     var8 = "安装失败 apkFilePath:";
                  }

                  var2.append(var8);
                  var2.append(this.$apkFilePath);
                  L.d(var2.toString());
               } else {
                  StringBuilder var10 = new StringBuilder();
                  var10.append("downloadCompletion apkFilePath:");
                  var10.append(this.$apkFilePath);
                  var10.append(" md5校验失败或者文件不存在 md5=");
                  var8 = this.$md5;
                  if (var8 != null) {
                     var8 = var8.toUpperCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                  } else {
                     var8 = null;
                  }

                  var10.append(var8);
                  var10.append(", md5temp=");
                  String var9 = (String)var3.element;
                  var8 = var2;
                  if (var9 != null) {
                     var8 = var9.toUpperCase(Locale.ROOT);
                     Intrinsics.checkNotNullExpressionValue(var8, "this as java.lang.String).toUpperCase(Locale.ROOT)");
                  }

                  var10.append(var8);
                  L.d(var10.toString());
                  FileExtsKt.deleteFiles(this.$apkFilePath);
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   // $FF: synthetic method
   static void checkMd5OrSilentInstall$default(PowerScreenReceiver var0, String var1, String var2, boolean var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      var0.checkMd5OrSilentInstall(var1, var2, var3);
   }

   private final void downloadAndInstall(String var1, String var2, String var3, String var4, String var5, Function4<? super String, ? super String, ? super String, ? super String, Unit> var6) {
      UtilExtsKt.nullTo(this.mDownloadApkUtils, (Function0)(new Function0<Unit>(this) {
         final PowerScreenReceiver this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            StringBuilder var2 = new StringBuilder();
            var2.append("downLoadUtils ");
            boolean var1;
            if (this.this$0.mDownloadApkUtils == null) {
               var1 = true;
            } else {
               var1 = false;
            }

            var2.append(var1);
            L.d(var2.toString());
            this.this$0.mDownloadApkUtils = new DownLoadUtils();
         }
      }));
      DownLoadUtils var7 = this.mDownloadApkUtils;
      if (var7 != null) {
         var7.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(var5, var6, var1, var2, var3, var4, this) {
            final Function4<String, String, String, String, Unit> $completedCallback;
            final String $md5;
            final String $packageName;
            final String $path;
            final String $savePath;
            final String $url;
            final PowerScreenReceiver this$0;

            {
               this.$path = var1;
               this.$completedCallback = var2;
               this.$url = var3;
               this.$md5 = var4;
               this.$savePath = var5;
               this.$packageName = var6;
               this.this$0 = var7;
            }

            public void completed() {
               StringBuilder var1 = new StringBuilder();
               var1.append("fileName=");
               var1.append(this.$path);
               var1.append(", completed ");
               L.d(var1.toString());
               Function4 var2 = this.$completedCallback;
               if (var2 != null) {
                  var2.invoke(this.$url, this.$md5, this.$savePath, this.$packageName);
               }

               if (AppManagerKt.getDeviceType() == PadType.I4) {
                  PowerScreenReceiver.checkMd5OrSilentInstall$default(this.this$0, this.$md5, this.$path, false, 4, (Object)null);
               }

            }

            public void error(Throwable var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("fileName=");
               var2.append(this.$path);
               var2.append(", error = ");
               String var3;
               if (var1 != null) {
                  var3 = var1.getMessage();
               } else {
                  var3 = null;
               }

               var2.append(var3);
               L.d(var2.toString());
            }

            public void onPause() {
               StringBuilder var1 = new StringBuilder();
               var1.append("fileName=");
               var1.append(this.$path);
               var1.append(", onPause ");
               L.d(var1.toString());
            }

            public void progress(int var1) {
            }
         }));
      }

      DownLoadUtils var8 = this.mDownloadApkUtils;
      if (var8 != null) {
         StringBuilder var9 = new StringBuilder();
         var9.append("开始下载 url=");
         var9.append(var1);
         var9.append(", path=");
         var9.append(var5);
         L.d(var9.toString());
         var8.downLoadFile(var1, var5, false);
      }

   }

   // $FF: synthetic method
   static void downloadAndInstall$default(PowerScreenReceiver var0, String var1, String var2, String var3, String var4, String var5, Function4 var6, int var7, Object var8) {
      if ((var7 & 32) != 0) {
         var6 = null;
      }

      var0.downloadAndInstall(var1, var2, var3, var4, var5, var6);
   }

   private final void downloadAndSaveResource(DownloadResourceInfo var1, Function1<? super DownloadResourceInfo, Unit> var2) {
      String var4 = var1.getDownloadUrlPrefix();
      String var3 = var1.getFileName();
      StringBuilder var5 = new StringBuilder();
      var5.append(var1.getSavePath());
      var5.append(var3);
      String var7 = var5.toString();
      UtilExtsKt.nullTo(this.mDownloadResourceUtils, (Function0)(new Function0<Unit>(this) {
         final PowerScreenReceiver this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            StringBuilder var2 = new StringBuilder();
            var2.append("downLoadUtils ");
            boolean var1;
            if (this.this$0.mDownloadResourceUtils == null) {
               var1 = true;
            } else {
               var1 = false;
            }

            var2.append(var1);
            L.d(var2.toString());
            this.this$0.mDownloadResourceUtils = new DownLoadUtils();
         }
      }));
      DownLoadUtils var6 = this.mDownloadResourceUtils;
      if (var6 != null) {
         var6.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(var3, var2, var1, this) {
            final Function1<DownloadResourceInfo, Unit> $completedCallback;
            final DownloadResourceInfo $downloadResourceInfo;
            final String $fileName;
            final PowerScreenReceiver this$0;

            {
               this.$fileName = var1;
               this.$completedCallback = var2;
               this.$downloadResourceInfo = var3;
               this.this$0 = var4;
            }

            public void completed() {
               StringBuilder var1 = new StringBuilder();
               var1.append("fileName=");
               var1.append(this.$fileName);
               var1.append(", completed");
               L.d(var1.toString());
               Function1 var2 = this.$completedCallback;
               if (var2 != null) {
                  var2.invoke(this.$downloadResourceInfo);
               }

            }

            public void error(Throwable var1) {
               StringBuilder var2 = new StringBuilder();
               var2.append("fileName=");
               var2.append(this.$fileName);
               var2.append(", error = ");
               String var3;
               if (var1 != null) {
                  var3 = var1.getMessage();
               } else {
                  var3 = null;
               }

               var2.append(var3);
               var2.append(" retry download");
               L.d(var2.toString());
               this.this$0.startDownloadResource();
            }

            public void onPause() {
               StringBuilder var1 = new StringBuilder();
               var1.append("fileName=");
               var1.append(this.$fileName);
               var1.append(", onPause");
               L.d(var1.toString());
            }

            public void progress(int var1) {
            }
         }));
      }

      DownLoadUtils var8 = this.mDownloadResourceUtils;
      if (var8 != null) {
         StringBuilder var9 = new StringBuilder();
         var9.append("开始下载 fileName=");
         var9.append(var3);
         var9.append(", path=");
         var9.append(var7);
         L.d(var9.toString());
         var9 = new StringBuilder();
         var9.append(var4);
         var9.append(var3);
         var8.downLoadFile(var9.toString(), var7, false);
      }

   }

   // $FF: synthetic method
   static void downloadAndSaveResource$default(PowerScreenReceiver var0, DownloadResourceInfo var1, Function1 var2, int var3, Object var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      var0.downloadAndSaveResource(var1, var2);
   }

   private final void pauseDownloadTask() {
      DownLoadUtils var1;
      StringBuilder var2;
      if (this.mDownloadApkQueueScreenStates == PowerScreenReceiver.ScreenStates.SCREEN_OFF) {
         var1 = this.mDownloadApkUtils;
         if (var1 != null) {
            var1.pauseAll();
            if (!this.mDownloadApkQueue.iterator().hasNext()) {
               this.mDownloadApkUtils = null;
            }

            var2 = new StringBuilder();
            var2.append("download apk mDownloadApkUtils pauseAll, have ");
            var2.append(this.mDownloadApkQueue.size());
            var2.append(" files need download");
            L.d(var2.toString());
         }
      }

      if (this.mDownloadResourceQueueScreenStates == PowerScreenReceiver.ScreenStates.SCREEN_OFF) {
         var1 = this.mDownloadResourceUtils;
         if (var1 != null) {
            var1.pauseAll();
            if (!this.mDownloadResourceQueue.iterator().hasNext()) {
               this.mDownloadResourceUtils = null;
            }

            var2 = new StringBuilder();
            var2.append("download resource mDownloadResourceUtils pauseAll, have ");
            var2.append(this.mDownloadResourceQueue.size());
            var2.append(" files need download");
            L.d(var2.toString());
         }
      }

   }

   private final void removeDownloadApkTask(DownloadApkInfo var1) {
      this.mDownloadApkQueue.remove(var1);
   }

   private final void removeDownloadResourceTask(DownloadResourceInfo var1) {
      this.mDownloadResourceQueue.remove(var1);
   }

   private final void startDownloadTask() {
      if (this.mDownloadApkQueueScreenStates == this.mCurrentScreenStates) {
         this.startDownloadApk();
      }

      if (this.mDownloadResourceQueueScreenStates == this.mCurrentScreenStates) {
         this.startDownloadResource();
      }

   }

   // $FF: synthetic method
   public static void writeFileContent$default(PowerScreenReceiver var0, String var1, String var2, DownloadResourceInfo var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = null;
      }

      var0.writeFileContent(var1, var2, var3);
   }

   public final void addDownloadApkTask(DownloadApkInfo var1) {
      Intrinsics.checkNotNullParameter(var1, "item");
      this.mDownloadApkQueue.add(var1);
   }

   public final void addDownloadResourceTask(DownloadResourceInfo var1) {
      Intrinsics.checkNotNullParameter(var1, "item");
      this.mDownloadResourceQueue.add(var1);
   }

   public final void addScreenStatesListener(Function1<? super String, Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      this.mScreenStatesListener = var1;
   }

   public final long getMUploadHeartTime() {
      return this.mUploadHeartTime;
   }

   public void onReceive(Context var1, Intent var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "intent");
      if (Intrinsics.areEqual(var2.getAction(), "android.intent.action.SCREEN_OFF")) {
         this.mCurrentScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_OFF;
         this.startDownloadTask();
         Function1 var3 = this.mScreenStatesListener;
         if (var3 != null) {
            var3.invoke(PowerScreenReceiver.ScreenStates.SCREEN_OFF.getValue());
         }

         Job var5 = this.mUploadHeartBeatJob;
         if (var5 != null) {
            StringBuilder var4 = new StringBuilder();
            var4.append("heartbeat upload uploadHeartBeatJob=");
            var4.append(this.mUploadHeartBeatJob);
            var4.append(" cancel");
            L.d(var4.toString());
            DefaultImpls.cancel$default(var5, (CancellationException)null, 1, (Object)null);
            this.mUploadHeartBeatJob = null;
         }

         this.uploadHeartBeat(PowerScreenReceiver.ScreenStates.SCREEN_OFF.getValue());
      } else if (Intrinsics.areEqual(var2.getAction(), "android.intent.action.SCREEN_ON")) {
         this.mCurrentScreenStates = PowerScreenReceiver.ScreenStates.SCREEN_ON;
         this.startDownloadTask();
         this.pauseDownloadTask();
         UtilExtsKt.nullTo(this.mUploadHeartBeatJob, (Function0)(new Function0<Unit>(this) {
            final PowerScreenReceiver this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               this.this$0.mUploadHeartBeatJob = BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                  private Object L$0;
                  int label;
                  final PowerScreenReceiver this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     Function2 var3 = new <anonymous constructor>(this.this$0, var2);
                     var3.L$0 = var1;
                     return (Continuation)var3;
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     CoroutineScope var8;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        CoroutineScope var5 = (CoroutineScope)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var8 = var5;
                     } else {
                        ResultKt.throwOnFailure(var1);
                        var8 = (CoroutineScope)this.L$0;
                     }

                     long var3;
                     Continuation var7;
                     do {
                        if (!CoroutineScopeKt.isActive(var8)) {
                           return Unit.INSTANCE;
                        }

                        this.this$0.uploadHeartBeat(PowerScreenReceiver.ScreenStates.SCREEN_ON.getValue());
                        var3 = this.this$0.getMUploadHeartTime();
                        var7 = (Continuation)this;
                        this.L$0 = var8;
                        this.label = 1;
                     } while(DelayKt.delay(var3, var7) != var6);

                     return var6;
                  }
               }), 2, (Object)null);
               StringBuilder var1 = new StringBuilder();
               var1.append("heartbeat upload uploadHeartBeatJob=");
               var1.append(this.this$0.mUploadHeartBeatJob);
               var1.append(" create");
               L.d(var1.toString());
            }
         }));
      }

   }

   public final void removeAllDownloadApkTaskByPackageName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Iterable var3 = (Iterable)this.mDownloadApkQueue;
      Collection var2 = (Collection)(new ArrayList());
      Iterator var9 = var3.iterator();

      while(var9.hasNext()) {
         Object var4 = var9.next();
         if (Intrinsics.areEqual(((DownloadApkInfo)var4).getPackageName(), var1)) {
            var2.add(var4);
         }
      }

      List var5 = (List)var2;
      if (((Collection)var5).isEmpty() ^ true) {
         DownLoadUtils var7 = this.mDownloadApkUtils;
         if (var7 != null) {
            var7.pauseAll();
         }

         var9 = ((Iterable)var5).iterator();

         while(var9.hasNext()) {
            DownloadApkInfo var8 = (DownloadApkInfo)var9.next();
            this.removeDownloadApkTask(var8);
            StringBuilder var6 = new StringBuilder();
            var6.append("removeDownloadApkTask ");
            var6.append(var8);
            L.d(var6.toString());
         }

         if (this.mDownloadApkQueueScreenStates == this.mCurrentScreenStates) {
            this.startDownloadApk();
         }
      }

   }

   public final void removeAllDownloadResourceTaskByDownloadLink(String var1) {
      Intrinsics.checkNotNullParameter(var1, "downloadLink");
      Iterable var3 = (Iterable)this.mDownloadResourceQueue;
      Collection var2 = (Collection)(new ArrayList());
      Iterator var4 = var3.iterator();

      while(var4.hasNext()) {
         Object var12 = var4.next();
         DownloadResourceInfo var6 = (DownloadResourceInfo)var12;
         StringBuilder var5 = new StringBuilder();
         var5.append(var6.getDownloadUrlPrefix());
         var5.append(var6.getDownloadUrlSuffix());
         if (Intrinsics.areEqual(var5.toString(), var1)) {
            var2.add(var12);
         }
      }

      List var7 = (List)var2;
      if (((Collection)var7).isEmpty() ^ true) {
         DownLoadUtils var10 = this.mDownloadResourceUtils;
         if (var10 != null) {
            var10.pauseAll();
         }

         StringBuilder var11 = new StringBuilder();
         var11.append("removeDownloadResourceTask remove ");
         var11.append(var7.size());
         var11.append(" tasks");
         L.d(var11.toString());
         Iterator var8 = ((Iterable)var7).iterator();

         while(var8.hasNext()) {
            this.removeDownloadResourceTask((DownloadResourceInfo)var8.next());
         }

         StringBuilder var9 = new StringBuilder();
         var9.append("removeDownloadResourceTask remove after have ");
         var9.append(this.mDownloadResourceQueue.size());
         var9.append(" tasks");
         L.d(var9.toString());
         if (this.mDownloadResourceQueueScreenStates == this.mCurrentScreenStates) {
            this.startDownloadResource();
         }
      }

   }

   public final void removeScreenStatesListener() {
      this.mScreenStatesListener = null;
   }

   public final void setDownloadApkTaskScreenStates(ScreenStates var1) {
      Intrinsics.checkNotNullParameter(var1, "screenStates");
      this.mDownloadApkQueueScreenStates = var1;
   }

   public final void setDownloadResourceTaskScreenStates(ScreenStates var1) {
      Intrinsics.checkNotNullParameter(var1, "screenStates");
      this.mDownloadResourceQueueScreenStates = var1;
   }

   public final void setMUploadHeartTime(long var1) {
      this.mUploadHeartTime = var1;
   }

   public final void startDownloadApk() {
      if (this.mDownloadApkQueue.iterator().hasNext()) {
         Object var1 = this.mDownloadApkQueue.iterator().next();
         Intrinsics.checkNotNullExpressionValue(var1, "mDownloadApkQueue.iterator().next()");
         DownloadApkInfo var4 = (DownloadApkInfo)var1;
         String var2 = var4.getUrl();
         String var3 = var4.getMd5();
         String var7 = var4.getPackageName();
         String var8 = var4.getSavePath();
         StringBuilder var5 = new StringBuilder();
         var5.append(var8);
         var5.append(var7);
         var5.append(this.mDownloadApkNameSuffix);
         String var6 = var5.toString();
         this.checkMd5OrSilentInstall(var3, var6, true);
         this.downloadAndInstall(var2, var3, var8, var7, var6, (Function4)(new Function4<String, String, String, String, Unit>(this) {
            final PowerScreenReceiver this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(String var1, String var2, String var3, String var4) {
               Intrinsics.checkNotNullParameter(var1, "url");
               Intrinsics.checkNotNullParameter(var2, "md5");
               Intrinsics.checkNotNullParameter(var3, "savePath");
               Intrinsics.checkNotNullParameter(var4, "packageName");
               this.this$0.removeDownloadApkTask(new DownloadApkInfo(var1, var2, var4, var3));
               if (this.this$0.mDownloadApkQueue.iterator().hasNext()) {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("download resource have ");
                  var5.append(this.this$0.mDownloadApkQueue.size());
                  var5.append(" files need download");
                  L.d(var5.toString());
                  this.this$0.startDownloadApk();
               } else {
                  DownLoadUtils var6 = this.this$0.mDownloadApkUtils;
                  if (var6 != null) {
                     var6.pauseAll();
                  }

                  this.this$0.mDownloadApkUtils = null;
                  L.d("download apk all success");
               }

            }
         }));
      }

   }

   public final void startDownloadResource() {
      if (this.mDownloadResourceQueue.iterator().hasNext()) {
         Object var1 = this.mDownloadResourceQueue.iterator().next();
         Intrinsics.checkNotNullExpressionValue(var1, "mDownloadResourceQueue.iterator().next()");
         DownloadResourceInfo var2 = (DownloadResourceInfo)var1;
         String var3 = var2.getFileName();
         String var4 = var2.getMd5();
         String var6 = var2.getSavePath();
         StringBuilder var5 = new StringBuilder();
         var5.append(var6);
         var5.append(var3);
         this.checkMd5OrSilentInstall(var4, var5.toString(), true);
         StringBuilder var8 = new StringBuilder();
         var8.append("download resource have ");
         var8.append(this.mDownloadResourceQueue.size());
         var8.append(" files need download");
         L.d(var8.toString());
         this.downloadAndSaveResource(var2, (Function1)(new Function1<DownloadResourceInfo, Unit>(this, var6) {
            final String $path;
            final PowerScreenReceiver this$0;

            {
               this.this$0 = var1;
               this.$path = var2;
            }

            public final void invoke(DownloadResourceInfo var1) {
               Intrinsics.checkNotNullParameter(var1, "downloadResourceInfo");
               String var4 = var1.getFileName();
               String var3 = var1.getMd5();
               String var6 = var1.getFileSize();
               String var2 = var1.getCacheFileName();
               StringBuilder var5 = new StringBuilder();
               var5.append(var4);
               var5.append('|');
               var5.append(var3);
               var5.append('|');
               var5.append(var6);
               var3 = var5.toString();
               PowerScreenReceiver var7 = this.this$0;
               StringBuilder var8 = new StringBuilder();
               var8.append(this.$path);
               var8.append(var2);
               var7.writeFileContent(var8.toString(), var3, var1);
            }
         }));
      } else {
         DownLoadUtils var7 = this.mDownloadResourceUtils;
         if (var7 != null) {
            var7.pauseAll();
         }

         this.mDownloadResourceUtils = null;
         L.d("download resource all success");
      }

   }

   public final void unRegister() {
      Job var1 = this.mWriteFileJob;
      if (var1 != null) {
         DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      this.mWriteFileJob = null;
      var1 = this.mCheckMd5AndDeleteFileJob;
      if (var1 != null) {
         DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      this.mCheckMd5AndDeleteFileJob = null;
      var1 = this.mHeartBeatJob;
      if (var1 != null) {
         DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      this.mHeartBeatJob = null;
      var1 = this.mUploadHeartBeatJob;
      if (var1 != null) {
         DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      this.mUploadHeartBeatJob = null;
      this.mScreenStatesListener = null;
   }

   public final void uploadHeartBeat(String var1) {
      Intrinsics.checkNotNullParameter(var1, "screenStates");
      if (!AppManagerKt.isInternationChannel()) {
         boolean var2;
         if (((CharSequence)TPSKV.INSTANCE.getToken()).length() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2 && !Intrinsics.areEqual(TPSKV.INSTANCE.getToken(), "-1")) {
            this.mHeartBeatJob = BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this, (Continuation)null) {
               final String $screenStates;
               Object L$0;
               Object L$1;
               Object L$2;
               int label;
               final PowerScreenReceiver this$0;

               {
                  this.$screenStates = var1;
                  this.this$0 = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$screenStates, this.this$0, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Exception var10000;
                  label79: {
                     String var4;
                     PowerScreenReceiver var5;
                     boolean var10001;
                     label80: {
                        Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        HashMap var6;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              if (var2 != 2) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              var5 = (PowerScreenReceiver)this.L$2;
                              var4 = (String)this.L$1;
                              var6 = (HashMap)this.L$0;

                              try {
                                 ResultKt.throwOnFailure(var1);
                                 break label80;
                              } catch (Exception var15) {
                                 var10000 = var15;
                                 var10001 = false;
                                 break label79;
                              }
                           }

                           var5 = (PowerScreenReceiver)this.L$2;
                           var4 = (String)this.L$1;
                           var6 = (HashMap)this.L$0;

                           try {
                              ResultKt.throwOnFailure(var1);
                           } catch (Exception var14) {
                              var10000 = var14;
                              var10001 = false;
                              break label79;
                           }
                        } else {
                           ResultKt.throwOnFailure(var1);

                           try {
                              HomePageService var16 = (HomePageService)Companion.getInstance$default(RetrofitToolFactory.Companion, (HashMap)null, 1, (Object)null).getService(HomePageService.class);
                              var6 = new HashMap();
                              var4 = this.$screenStates;
                              var5 = this.this$0;
                              var6.put("userId", TPSKV.INSTANCE.getStudentId());
                              var6.put("onlineStatus", var4);
                              RequestBody var8 = RequestBody.Companion.create(JsonUtil.INSTANCE.toJson(var6), MediaType.Companion.parse("application/json;charset=utf-8"));
                              this.L$0 = var6;
                              this.L$1 = var4;
                              this.L$2 = var5;
                              this.label = 1;
                              var1 = var16.heartbeat(var8, this);
                           } catch (Exception var13) {
                              var10000 = var13;
                              var10001 = false;
                              break label79;
                           }

                           if (var1 == var7) {
                              return var7;
                           }
                        }

                        try {
                           BaseModel var17 = (BaseModel)var1;
                           this.L$0 = var6;
                           this.L$1 = var4;
                           this.L$2 = var5;
                           this.label = 2;
                           var1 = BaseModelKt.executeResponse$default(var17, (Function3)null, (Function2)null, this, 3, (Object)null);
                        } catch (Exception var12) {
                           var10000 = var12;
                           var10001 = false;
                           break label79;
                        }

                        if (var1 == var7) {
                           return var7;
                        }
                     }

                     boolean var3;
                     try {
                        var3 = (Result)var1 instanceof Result.Success;
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label79;
                     }

                     StringBuilder var18;
                     if (var3) {
                        try {
                           var18 = new StringBuilder();
                           var18.append("heartbeat upload uploadHeartBeatJob=");
                           var18.append(var5.mUploadHeartBeatJob);
                           var18.append(",screenStates=");
                           var18.append(var4);
                           var18.append(" completed");
                           L.d(var18.toString());
                           return Unit.INSTANCE;
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                        }
                     } else {
                        try {
                           var18 = new StringBuilder();
                           var18.append("heartbeat upload uploadHeartBeatJob=");
                           var18.append(var5.mUploadHeartBeatJob);
                           var18.append(",screenStates=");
                           var18.append(var4);
                           var18.append(" failed");
                           L.d(var18.toString());
                           return Unit.INSTANCE;
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                        }
                     }
                  }

                  Exception var19 = var10000;
                  var19.printStackTrace();
                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }

      }
   }

   public final boolean uploadHeartBeatJobIsActive() {
      Job var2 = this.mUploadHeartBeatJob;
      boolean var1;
      if (var2 != null) {
         var1 = var2.isActive();
      } else {
         var1 = false;
      }

      return var1;
   }

   public final void writeFileContent(String var1, String var2, DownloadResourceInfo var3) {
      Intrinsics.checkNotNullParameter(var1, "fileName");
      Intrinsics.checkNotNullParameter(var2, "content");
      this.mWriteFileJob = BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, var3, var2, (Continuation)null) {
         final String $content;
         final DownloadResourceInfo $downloadResourceInfo;
         final String $fileName;
         int label;
         final PowerScreenReceiver this$0;

         {
            this.this$0 = var1;
            this.$fileName = var2;
            this.$downloadResourceInfo = var3;
            this.$content = var4;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, this.$fileName, this.$downloadResourceInfo, this.$content, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object param1) {
            // $FF: Couldn't be decompiled
         }
      }), 2, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\t¨\u0006\n"},
      d2 = {"Lcom/tpln/clauncher/broadcast/PowerScreenReceiver$ScreenStates;", "", "value", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getValue", "()Ljava/lang/String;", "SCREEN_ON", "SCREEN_OFF", "SCREEN_UNKNOWN", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static enum ScreenStates {
      private static final ScreenStates[] $VALUES = $values();
      SCREEN_OFF("0"),
      SCREEN_ON("1"),
      SCREEN_UNKNOWN("-1");

      private final String value;

      // $FF: synthetic method
      private static final ScreenStates[] $values() {
         return new ScreenStates[]{SCREEN_ON, SCREEN_OFF, SCREEN_UNKNOWN};
      }

      private ScreenStates(String var3) {
         this.value = var3;
      }

      public final String getValue() {
         return this.value;
      }
   }
}
