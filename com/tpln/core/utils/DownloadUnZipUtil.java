package com.tpln.core.utils;

import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002JV\u0010\u0003\u001a\u00020\u00042\b\b\u0001\u0010\u0005\u001a\u00020\u00062\b\b\u0001\u0010\u0007\u001a\u00020\u00062\b\b\u0001\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\u00062\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u000b2\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00040\u000b¨\u0006\u000e"},
   d2 = {"Lcom/tpln/core/utils/DownloadUnZipUtil;", "", "()V", "downloadUnZipToString", "", "zipUrl", "", "zipPsw", "downPath", "jsonName", "success", "Lkotlin/Function1;", "error", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class DownloadUnZipUtil {
   public static final String CODE_DOWNLOAD_ERROR = "1003";
   public static final String CODE_DOWNLOAD_EXCEPTION = "1004";
   public static final String CODE_PARSE_JSON_ERROR = "1001";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final Lazy<DownLoadUtils> downLoadUtils$delegate;

   static {
      downLoadUtils$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public static void downloadUnZipToString$default(DownloadUnZipUtil var0, String var1, String var2, String var3, String var4, Function1 var5, Function1 var6, int var7, Object var8) {
      if ((var7 & 8) != 0) {
         var4 = "";
      }

      var0.downloadUnZipToString(var1, var2, var3, var4, var5, var6);
   }

   public final void downloadUnZipToString(String var1, String var2, String var3, String var4, Function1<? super String, Unit> var5, Function1<? super String, Unit> var6) {
      Intrinsics.checkNotNullParameter(var1, "zipUrl");
      Intrinsics.checkNotNullParameter(var2, "zipPsw");
      Intrinsics.checkNotNullParameter(var3, "downPath");
      Intrinsics.checkNotNullParameter(var4, "jsonName");
      Intrinsics.checkNotNullParameter(var5, "success");
      Intrinsics.checkNotNullParameter(var6, "error");

      try {
         StringBuilder var7 = new StringBuilder();
         var7.append(var3);
         var7.append('_');
         var7.append("mzip.zip");
         String var9 = var7.toString();
         FileUtilKt.deleteFileByPath(var3);
         DownLoadUtils var12 = Companion.getDownLoadUtils();
         OnDownLoadListener var8 = new OnDownLoadListener(var3, var9, var2, var6, var4, var5) {
            final String $downPath;
            final Function1<String, Unit> $error;
            final String $jsonName;
            final Function1<String, Unit> $success;
            final String $zipPath;
            final String $zipPsw;

            {
               this.$downPath = var1;
               this.$zipPath = var2;
               this.$zipPsw = var3;
               this.$error = var4;
               this.$jsonName = var5;
               this.$success = var6;
            }

            public void completed() {
               StringBuilder var3 = new StringBuilder();
               var3.append(this.$downPath);
               var3.append("_zip/");
               String var6 = var3.toString();
               String var4 = FileUtilKt.decryptZip(this.$zipPath, this.$zipPsw, var6);
               FileUtilKt.deleteFileByPath(this.$zipPath);
               int var1 = FileUtilKt.upZipFile(var4, this.$downPath);
               FileUtilKt.deleteFileByPath(var6);
               if (var1 == -1) {
                  this.$error.invoke("1003");
               } else {
                  FileUtilKt.deleteFileByPath(var4);
                  var1 = ((CharSequence)this.$jsonName).length();
                  boolean var2 = true;
                  boolean var5;
                  if (var1 > 0) {
                     var5 = true;
                  } else {
                     var5 = false;
                  }

                  if (var5) {
                     var3 = new StringBuilder();
                     var3.append(this.$downPath);
                     var3.append(this.$jsonName);
                     var4 = FileUtilKt.getFilePathToJson(var3.toString());
                     CharSequence var7 = (CharSequence)var4;
                     var5 = var2;
                     if (var7 != null) {
                        if (var7.length() == 0) {
                           var5 = var2;
                        } else {
                           var5 = false;
                        }
                     }

                     if (var5) {
                        this.$error.invoke("1001");
                     } else {
                        this.$success.invoke(var4);
                     }
                  } else {
                     this.$success.invoke("");
                  }
               }

            }

            public void error(Throwable var1) {
               Function1 var2 = this.$error;
               StringBuilder var3 = new StringBuilder();
               var3.append("1002，");
               var3.append(var1);
               var2.invoke(var3.toString());
            }

            public void onPause() {
            }

            public void progress(int var1) {
            }
         };
         var12.setOnDownLoadListener((OnDownLoadListener)var8);
         DownLoadUtils.downLoadFile$default(var12, var1, var9, false, 4, (Object)null);
      } catch (Exception var10) {
         StringBuilder var11 = new StringBuilder();
         var11.append("1004  ");
         var11.append(var10);
         var6.invoke(var11.toString());
      }

   }

   @Metadata(
      d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u001b\u0010\u0007\u001a\u00020\b8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\n¨\u0006\r"},
      d2 = {"Lcom/tpln/core/utils/DownloadUnZipUtil$Companion;", "", "()V", "CODE_DOWNLOAD_ERROR", "", "CODE_DOWNLOAD_EXCEPTION", "CODE_PARSE_JSON_ERROR", "downLoadUtils", "Lcom/tpln/core/utils/download/DownLoadUtils;", "getDownLoadUtils", "()Lcom/tpln/core/utils/download/DownLoadUtils;", "downLoadUtils$delegate", "Lkotlin/Lazy;", "core_release"},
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

      public final DownLoadUtils getDownLoadUtils() {
         return (DownLoadUtils)DownloadUnZipUtil.downLoadUtils$delegate.getValue();
      }
   }
}
