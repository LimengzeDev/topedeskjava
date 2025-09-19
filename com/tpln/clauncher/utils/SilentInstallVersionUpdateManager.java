package com.tpln.clauncher.utils;

import android.text.TextUtils;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.exts.FileExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import java.io.File;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002JI\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\b2!\u0010\u0010\u001a\u001d\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0012\u0012\b\b\u0013\u0012\u0004\b\b(\u0014\u0012\u0004\u0012\u00020\u000b0\u0011J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\b2\u0006\u0010\u0016\u001a\u00020\bH\u0002R\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0017"},
   d2 = {"Lcom/tpln/clauncher/utils/SilentInstallVersionUpdateManager;", "", "()V", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "isDownloading", "", "md5", "", "path", "downLoadAndSilentInstall", "", "packageName", "downloadPath", "checkCode", "versionCode", "silentInstallResult", "Lkotlin/Function1;", "Lkotlin/ParameterName;", "name", "result", "downloadCompletion", "apkFilePath", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class SilentInstallVersionUpdateManager {
   private DownLoadUtils downLoadUtils;
   private boolean isDownloading;
   private String md5;
   private String path = "";

   private final boolean downloadCompletion(String var1, String var2) {
      Ref.BooleanRef var3 = new Ref.BooleanRef();
      BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var1, var3, (Continuation)null) {
         final String $apkFilePath;
         final String $md5;
         final Ref.BooleanRef $silentInstallResult;
         int label;

         {
            this.$apkFilePath = var1;
            this.$md5 = var2;
            this.$silentInstallResult = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$apkFilePath, this.$md5, this.$silentInstallResult, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               StringBuilder var6 = new StringBuilder();
               var6.append("downloadCompletion ");
               var6.append(this.$apkFilePath);
               L.d(var6.toString());
               Ref.BooleanRef var7 = new Ref.BooleanRef();
               String var5 = this.$md5;
               if (var5 != null) {
                  String var4 = FileExtsKt.fileGetMD5(new File(this.$apkFilePath));
                  var7.element = TextUtils.equals((CharSequence)var5, (CharSequence)var4);
                  StringBuilder var3 = new StringBuilder();
                  var3.append("downloadCompletion ");
                  var3.append(var5);
                  var3.append(' ');
                  var3.append(var4);
                  L.d(var3.toString());
               }

               if (var7.element) {
                  L.d("开始安装 ");
                  boolean var2 = MdmUtils.Companion.getINSTANCE().silentInstall(this.$apkFilePath, false);
                  String var8;
                  if (var2) {
                     var8 = "安装成功";
                  } else {
                     var8 = "安装失败";
                  }

                  L.d(var8);
                  this.$silentInstallResult.element = var2;
               } else {
                  FileExtsKt.deleteFiles(this.$apkFilePath);
                  this.$silentInstallResult.element = false;
               }

               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
      return var3.element;
   }

   public final void downLoadAndSilentInstall(String var1, String var2, String var3, String var4, Function1<? super Boolean, Unit> var5) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "downloadPath");
      Intrinsics.checkNotNullParameter(var3, "checkCode");
      Intrinsics.checkNotNullParameter(var4, "versionCode");
      Intrinsics.checkNotNullParameter(var5, "silentInstallResult");
      if (!TextUtils.isEmpty((CharSequence)var2)) {
         this.md5 = var3;
         StringBuilder var7 = new StringBuilder();
         var7.append(ConstantsKt.getEnvPath());
         var7.append(var1);
         var7.append('-');
         var7.append(var4);
         var7.append(".apk");
         this.path = var7.toString();
         this.isDownloading = false;
         UtilExtsKt.nullTo(this.downLoadUtils, (Function0)(new Function0<Object>(this, var5) {
            final Function1<Boolean, Unit> $silentInstallResult;
            final SilentInstallVersionUpdateManager this$0;

            {
               this.this$0 = var1;
               this.$silentInstallResult = var2;
            }

            public final Object invoke() {
               StringBuilder var2 = new StringBuilder();
               var2.append("downLoadUtils ");
               boolean var1;
               if (this.this$0.downLoadUtils == null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               var2.append(var1);
               L.d(var2.toString());
               this.this$0.downLoadUtils = new DownLoadUtils();
               DownLoadUtils var3 = this.this$0.downLoadUtils;
               Unit var4;
               if (var3 != null) {
                  var3.setOnDownLoadListener((OnDownLoadListener)(new OnDownLoadListener(this.$silentInstallResult, this.this$0) {
                     final Function1<Boolean, Unit> $silentInstallResult;
                     final SilentInstallVersionUpdateManager this$0;

                     {
                        this.$silentInstallResult = var1;
                        this.this$0 = var2;
                     }

                     public void completed() {
                        Function1 var1 = this.$silentInstallResult;
                        SilentInstallVersionUpdateManager var2 = this.this$0;
                        var1.invoke(var2.downloadCompletion(var2.md5, this.this$0.path));
                        L.d("completed ");
                        this.this$0.isDownloading = false;
                     }

                     public void error(Throwable var1) {
                        this.this$0.isDownloading = false;
                        StringBuilder var2 = new StringBuilder();
                        var2.append("error = ");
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
                        L.d("onPause ");
                        this.this$0.isDownloading = false;
                     }

                     public void progress(int var1) {
                        StringBuilder var2 = new StringBuilder();
                        var2.append("progress ");
                        var2.append(var1);
                        L.d(var2.toString());
                     }
                  }));
                  var4 = Unit.INSTANCE;
               } else {
                  var4 = null;
               }

               return var4;
            }
         }));
         DownLoadUtils var6 = this.downLoadUtils;
         if (var6 != null) {
            L.d("开始下载 ");
            this.isDownloading = true;
            var6.downLoadFile(var2, this.path, false);
         }

      }
   }
}
