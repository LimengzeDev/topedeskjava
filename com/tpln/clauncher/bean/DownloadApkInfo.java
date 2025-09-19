package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003¢\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J1\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t¨\u0006\u0019"},
   d2 = {"Lcom/tpln/clauncher/bean/DownloadApkInfo;", "Ljava/io/Serializable;", "url", "", "md5", "packageName", "savePath", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMd5", "()Ljava/lang/String;", "getPackageName", "getSavePath", "getUrl", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DownloadApkInfo implements Serializable {
   private final String md5;
   private final String packageName;
   private final String savePath;
   private final String url;

   public DownloadApkInfo(String var1, String var2, String var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "md5");
      Intrinsics.checkNotNullParameter(var3, "packageName");
      Intrinsics.checkNotNullParameter(var4, "savePath");
      super();
      this.url = var1;
      this.md5 = var2;
      this.packageName = var3;
      this.savePath = var4;
   }

   // $FF: synthetic method
   public static DownloadApkInfo copy$default(DownloadApkInfo var0, String var1, String var2, String var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.url;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.md5;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.packageName;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.savePath;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final String component1() {
      return this.url;
   }

   public final String component2() {
      return this.md5;
   }

   public final String component3() {
      return this.packageName;
   }

   public final String component4() {
      return this.savePath;
   }

   public final DownloadApkInfo copy(String var1, String var2, String var3, String var4) {
      Intrinsics.checkNotNullParameter(var1, "url");
      Intrinsics.checkNotNullParameter(var2, "md5");
      Intrinsics.checkNotNullParameter(var3, "packageName");
      Intrinsics.checkNotNullParameter(var4, "savePath");
      return new DownloadApkInfo(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DownloadApkInfo)) {
         return false;
      } else {
         DownloadApkInfo var2 = (DownloadApkInfo)var1;
         if (!Intrinsics.areEqual(this.url, var2.url)) {
            return false;
         } else if (!Intrinsics.areEqual(this.md5, var2.md5)) {
            return false;
         } else if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.savePath, var2.savePath);
         }
      }
   }

   public final String getMd5() {
      return this.md5;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getSavePath() {
      return this.savePath;
   }

   public final String getUrl() {
      return this.url;
   }

   public int hashCode() {
      return ((this.url.hashCode() * 31 + this.md5.hashCode()) * 31 + this.packageName.hashCode()) * 31 + this.savePath.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DownloadApkInfo(url=");
      var1.append(this.url);
      var1.append(", md5=");
      var1.append(this.md5);
      var1.append(", packageName=");
      var1.append(this.packageName);
      var1.append(", savePath=");
      var1.append(this.savePath);
      var1.append(')');
      return var1.toString();
   }
}
