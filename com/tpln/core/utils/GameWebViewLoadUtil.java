package com.tpln.core.utils;

import android.text.TextUtils;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.download.DownLoadUtils;
import com.tpln.core.utils.download.OnDownLoadListener;
import java.io.File;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J,\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u00042\u0006\u0010\n\u001a\u00020\u000bJ\u0010\u0010\f\u001a\u00020\u00062\u0006\u0010\n\u001a\u00020\u000bH\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/tpln/core/utils/GameWebViewLoadUtil;", "", "()V", "ZIP", "", "updateResourceZip", "", "zipurl", "moduleCode", "version", "listener", "Lcom/tpln/core/utils/UpdateResourceZipListener;", "updateResourceZipEnd", "Companion", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class GameWebViewLoadUtil {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static HashMap<String, DownLoadUtils> map = new HashMap();
   private final String ZIP = ".zip";

   private final void updateResourceZipEnd(UpdateResourceZipListener var1) {
      var1.complete();
   }

   public final void updateResourceZip(String var1, String var2, String var3, UpdateResourceZipListener var4) {
      Intrinsics.checkNotNullParameter(var4, "listener");
      StringBuilder var6 = new StringBuilder();
      var6.append(ConstantsKt.getEnvGamePath());
      var6.append(var2);
      var6.append('/');
      String var5;
      if (var3 != null) {
         var5 = StringsKt.trim((CharSequence)var3).toString();
      } else {
         var5 = null;
      }

      var6.append(var5);
      var6.append('/');
      var5 = var6.toString();
      FileUtils.Companion var7 = FileUtils.Companion;
      var6 = new StringBuilder();
      var6.append(ConstantsKt.getEnvGamePath());
      var6.append(var2);
      var6.append('/');
      var7.delFile(new File(var6.toString()));
      var6 = new StringBuilder();
      var6.append(var1);
      var6.append(var3);
      var6.append(this.ZIP);
      var1 = var6.toString();
      var6 = new StringBuilder();
      var6.append(var5);
      var6.append(this.ZIP);
      String var10 = var6.toString();
      StringBuilder var11 = new StringBuilder();
      var11.append(var1);
      var11.append("Zip包下载路径          ");
      var11.append(var10);
      var11.append("    本地存储的zip的名称");
      L.e(var11.toString());
      if (!TextUtils.isEmpty((CharSequence)var1)) {
         DownLoadUtils var12 = new DownLoadUtils();
         OnDownLoadListener var8 = new OnDownLoadListener(var2, var10, var5, var3, this, var4) {
            final UpdateResourceZipListener $listener;
            final String $moduleCode;
            final String $version;
            final String $zipFilePathDir;
            final String $zipSaveFilePath;
            final GameWebViewLoadUtil this$0;

            {
               this.$moduleCode = var1;
               this.$zipSaveFilePath = var2;
               this.$zipFilePathDir = var3;
               this.$version = var4;
               this.this$0 = var5;
               this.$listener = var6;
            }

            public void completed() {
               try {
                  L.e("下载完成");
                  Map var1 = (Map)GameWebViewLoadUtil.Companion.getMap();
                  String var2 = this.$moduleCode;
                  TypeIntrinsics.asMutableMap(var1).remove(var2);
                  FileUtils.Companion.upZipFile(this.$zipSaveFilePath, this.$zipFilePathDir);
                  TPSKV.INSTANCE.setGameVersion(this.$moduleCode, this.$version);
                  TPSKV.INSTANCE.setNewVersion(this.$version);
                  FileUtils.Companion var4 = FileUtils.Companion;
                  File var5 = new File(this.$zipSaveFilePath);
                  var4.delFile(var5);
               } catch (Exception var3) {
                  var3.printStackTrace();
               }

               this.this$0.updateResourceZipEnd(this.$listener);
            }

            public void error(Throwable var1) {
               this.this$0.updateResourceZipEnd(this.$listener);
            }

            public void onPause() {
               this.this$0.updateResourceZipEnd(this.$listener);
            }

            public void progress(int var1) {
            }
         };
         if (var2 != null) {
            if (map.get(var2) != null) {
               DownLoadUtils var9 = (DownLoadUtils)map.get(var2);
               if (var9 != null) {
                  var9.pause();
               }
            }

            ((Map)map).put(var2, var12);
         }

         var12.setOnDownLoadListener((OnDownLoadListener)var8);
         var12.downLoadFile(var1, var10, false);
      } else {
         this.updateResourceZipEnd(var4);
      }

   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R6\u0010\u0003\u001a\u001e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004j\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006`\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000b¨\u0006\f"},
      d2 = {"Lcom/tpln/core/utils/GameWebViewLoadUtil$Companion;", "", "()V", "map", "Ljava/util/HashMap;", "", "Lcom/tpln/core/utils/download/DownLoadUtils;", "Lkotlin/collections/HashMap;", "getMap", "()Ljava/util/HashMap;", "setMap", "(Ljava/util/HashMap;)V", "core_release"},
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

      public final HashMap<String, DownLoadUtils> getMap() {
         return GameWebViewLoadUtil.map;
      }

      public final void setMap(HashMap<String, DownLoadUtils> var1) {
         Intrinsics.checkNotNullParameter(var1, "<set-?>");
         GameWebViewLoadUtil.map = var1;
      }
   }
}
