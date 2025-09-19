package com.tpln.core.utils.download;

import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.utils.FileUtilKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004Jl\u0010\u0005\u001a\u00020\u00042\b\b\u0001\u0010\u0006\u001a\u00020\u00072\b\b\u0001\u0010\b\u001a\u00020\u00072\b\b\u0001\u0010\t\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u00072\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00040\f2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\f2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00040\fJ\u0006\u0010\u0010\u001a\u00020\u0004¨\u0006\u0012"},
   d2 = {"Lcom/tpln/core/utils/download/DownloadUnZipUtil;", "", "()V", "clearDownloadCache", "", "downloadUnZipToString", "zipUrl", "", "zipPsw", "unzipPath", "jsonName", "onProgress", "Lkotlin/Function1;", "", "success", "error", "pauseAll", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DownloadUnZipUtil {
   public static final String CODE_DOWNLOAD_ERROR = "1002";
   public static final String CODE_DOWNLOAD_EXCEPTION = "1004";
   public static final String CODE_DOWNLOAD_PAUSE = "1005";
   public static final String CODE_DOWNLOAD_UNZIP_ERROR = "1003";
   public static final String CODE_PARSE_JSON_ERROR = "1001";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String DOWNLOAD_BASE_PATH;
   public static final String DOWNLOAD_JSON_NAME_DEF = "paper.json";
   private static final Lazy<DownLoadUtils> downLoadUtils$delegate;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(ConstantsKt.getEnvPath());
      var0.append("downloadzip/");
      DOWNLOAD_BASE_PATH = var0.toString();
      downLoadUtils$delegate = LazyKt.lazy(LazyThreadSafetyMode.SYNCHRONIZED, (Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public static void downloadUnZipToString$default(DownloadUnZipUtil var0, String var1, String var2, String var3, String var4, Function1 var5, Function1 var6, Function1 var7, int var8, Object var9) {
      if ((var8 & 8) != 0) {
         var4 = "paper.json";
      }

      if ((var8 & 16) != 0) {
         var5 = (Function1)null.INSTANCE;
      }

      var0.downloadUnZipToString(var1, var2, var3, var4, var5, var6, var7);
   }

   public final void clearDownloadCache() {
      FileUtilKt.deleteFileByPath(DOWNLOAD_BASE_PATH);
   }

   public final void downloadUnZipToString(String var1, String var2, String var3, String var4, Function1<? super Integer, Unit> var5, Function1<? super String, Unit> var6, Function1<? super String, Unit> var7) {
      synchronized(this){}

      try {
         Intrinsics.checkNotNullParameter(var1, "zipUrl");
         Intrinsics.checkNotNullParameter(var2, "zipPsw");
         Intrinsics.checkNotNullParameter(var3, "unzipPath");
         Intrinsics.checkNotNullParameter(var4, "jsonName");
         Intrinsics.checkNotNullParameter(var5, "onProgress");
         Intrinsics.checkNotNullParameter(var6, "success");
         Intrinsics.checkNotNullParameter(var7, "error");

         try {
            String var9 = FileUtilKt.getFileName(var1);
            StringBuilder var8 = new StringBuilder();
            var8.append(DOWNLOAD_BASE_PATH);
            var8.append(var9);
            String var10 = var8.toString();
            FileUtilKt.deleteFileByPath(var3);
            DownLoadUtils var17 = Companion.getDownLoadUtils();
            OnDownLoadListener var16 = new OnDownLoadListener(var3, var10, var2, var7, var4, var6, var5) {
               final String $downloadZipPath;
               final Function1<String, Unit> $error;
               final String $jsonName;
               final Function1<Integer, Unit> $onProgress;
               final Function1<String, Unit> $success;
               final String $unzipPath;
               final String $zipPsw;

               {
                  this.$unzipPath = var1;
                  this.$downloadZipPath = var2;
                  this.$zipPsw = var3;
                  this.$error = var4;
                  this.$jsonName = var5;
                  this.$success = var6;
                  this.$onProgress = var7;
               }

               public void completed() {
                  StringBuilder var2 = new StringBuilder();
                  var2.append(this.$unzipPath);
                  var2.append("_zip/");
                  String var5 = var2.toString();
                  String var3 = FileUtilKt.decryptZip(this.$downloadZipPath, this.$zipPsw, var5);
                  FileUtilKt.deleteFileByPath(this.$downloadZipPath);
                  int var1 = FileUtilKt.upZipFile(var3, this.$unzipPath);
                  FileUtilKt.deleteFileByPath(var5);
                  if (var1 == -1) {
                     this.$error.invoke("1003");
                  } else {
                     FileUtilKt.deleteFileByPath(var3);
                     var2 = new StringBuilder();
                     var2.append(this.$unzipPath);
                     var2.append(this.$jsonName);
                     var5 = FileUtilKt.getFilePathToJson(var2.toString());
                     CharSequence var6 = (CharSequence)var5;
                     boolean var4;
                     if (var6 != null && var6.length() != 0) {
                        var4 = false;
                     } else {
                        var4 = true;
                     }

                     if (var4) {
                        this.$error.invoke("1001");
                     } else {
                        this.$success.invoke(var5);
                     }
                  }

               }

               public void error(Throwable var1) {
                  FileUtilKt.deleteFileByPath(this.$unzipPath);
                  FileUtilKt.deleteFileByPath(this.$downloadZipPath);
                  Function1 var3 = this.$error;
                  StringBuilder var2 = new StringBuilder();
                  var2.append("1002，");
                  var2.append(var1);
                  var3.invoke(var2.toString());
               }

               public void onPause() {
                  this.$error.invoke("1005");
               }

               public void progress(int var1) {
                  this.$onProgress.invoke(var1);
               }
            };
            var17.setOnDownLoadListener((OnDownLoadListener)var16);
            DownLoadUtils.downLoadFile$default(var17, var1, var10, false, 4, (Object)null);
         } catch (Exception var13) {
            FileUtilKt.deleteFileByPath(var3);
            StringBuilder var15 = new StringBuilder();
            var15.append("1004  ");
            var15.append(var13);
            var7.invoke(var15.toString());
         }
      } finally {
         ;
      }

   }

   public final void pauseAll() {
      Companion.getDownLoadUtils().pauseAll();
   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u0011\u0010\t\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u000e\u0010\f\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0010¨\u0006\u0013"},
      d2 = {"Lcom/tpln/core/utils/download/DownloadUnZipUtil$Companion;", "", "()V", "CODE_DOWNLOAD_ERROR", "", "CODE_DOWNLOAD_EXCEPTION", "CODE_DOWNLOAD_PAUSE", "CODE_DOWNLOAD_UNZIP_ERROR", "CODE_PARSE_JSON_ERROR", "DOWNLOAD_BASE_PATH", "getDOWNLOAD_BASE_PATH", "()Ljava/lang/String;", "DOWNLOAD_JSON_NAME_DEF", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "getDownLoadUtils", "()Lcom/tpln/core/utils/download/DownLoadUtils;", "downLoadUtils$delegate", "Lkotlin/Lazy;", "core_release"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final String getDOWNLOAD_BASE_PATH() {
         return DownloadUnZipUtil.DOWNLOAD_BASE_PATH;
      }

      public final DownLoadUtils getDownLoadUtils() {
         return (DownLoadUtils)DownloadUnZipUtil.downLoadUtils$delegate.getValue();
      }
   }
}
