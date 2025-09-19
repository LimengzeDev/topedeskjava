package com.tpln.clauncher.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003¢\u0006\u0002\u0010\nJ\t\u0010\u0013\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003JO\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eHÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f¨\u0006\""},
   d2 = {"Lcom/tpln/clauncher/bean/DownloadResourceInfo;", "Ljava/io/Serializable;", "downloadUrlPrefix", "", "downloadUrlSuffix", "fileName", "md5", "fileSize", "savePath", "cacheFileName", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCacheFileName", "()Ljava/lang/String;", "getDownloadUrlPrefix", "getDownloadUrlSuffix", "getFileName", "getFileSize", "getMd5", "getSavePath", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "hashCode", "", "toString", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class DownloadResourceInfo implements Serializable {
   private final String cacheFileName;
   private final String downloadUrlPrefix;
   private final String downloadUrlSuffix;
   private final String fileName;
   private final String fileSize;
   private final String md5;
   private final String savePath;

   public DownloadResourceInfo(String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      Intrinsics.checkNotNullParameter(var1, "downloadUrlPrefix");
      Intrinsics.checkNotNullParameter(var2, "downloadUrlSuffix");
      Intrinsics.checkNotNullParameter(var3, "fileName");
      Intrinsics.checkNotNullParameter(var4, "md5");
      Intrinsics.checkNotNullParameter(var5, "fileSize");
      Intrinsics.checkNotNullParameter(var6, "savePath");
      Intrinsics.checkNotNullParameter(var7, "cacheFileName");
      super();
      this.downloadUrlPrefix = var1;
      this.downloadUrlSuffix = var2;
      this.fileName = var3;
      this.md5 = var4;
      this.fileSize = var5;
      this.savePath = var6;
      this.cacheFileName = var7;
   }

   // $FF: synthetic method
   public static DownloadResourceInfo copy$default(DownloadResourceInfo var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, int var8, Object var9) {
      if ((var8 & 1) != 0) {
         var1 = var0.downloadUrlPrefix;
      }

      if ((var8 & 2) != 0) {
         var2 = var0.downloadUrlSuffix;
      }

      if ((var8 & 4) != 0) {
         var3 = var0.fileName;
      }

      if ((var8 & 8) != 0) {
         var4 = var0.md5;
      }

      if ((var8 & 16) != 0) {
         var5 = var0.fileSize;
      }

      if ((var8 & 32) != 0) {
         var6 = var0.savePath;
      }

      if ((var8 & 64) != 0) {
         var7 = var0.cacheFileName;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7);
   }

   public final String component1() {
      return this.downloadUrlPrefix;
   }

   public final String component2() {
      return this.downloadUrlSuffix;
   }

   public final String component3() {
      return this.fileName;
   }

   public final String component4() {
      return this.md5;
   }

   public final String component5() {
      return this.fileSize;
   }

   public final String component6() {
      return this.savePath;
   }

   public final String component7() {
      return this.cacheFileName;
   }

   public final DownloadResourceInfo copy(String var1, String var2, String var3, String var4, String var5, String var6, String var7) {
      Intrinsics.checkNotNullParameter(var1, "downloadUrlPrefix");
      Intrinsics.checkNotNullParameter(var2, "downloadUrlSuffix");
      Intrinsics.checkNotNullParameter(var3, "fileName");
      Intrinsics.checkNotNullParameter(var4, "md5");
      Intrinsics.checkNotNullParameter(var5, "fileSize");
      Intrinsics.checkNotNullParameter(var6, "savePath");
      Intrinsics.checkNotNullParameter(var7, "cacheFileName");
      return new DownloadResourceInfo(var1, var2, var3, var4, var5, var6, var7);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DownloadResourceInfo)) {
         return false;
      } else {
         DownloadResourceInfo var2 = (DownloadResourceInfo)var1;
         if (!Intrinsics.areEqual(this.downloadUrlPrefix, var2.downloadUrlPrefix)) {
            return false;
         } else if (!Intrinsics.areEqual(this.downloadUrlSuffix, var2.downloadUrlSuffix)) {
            return false;
         } else if (!Intrinsics.areEqual(this.fileName, var2.fileName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.md5, var2.md5)) {
            return false;
         } else if (!Intrinsics.areEqual(this.fileSize, var2.fileSize)) {
            return false;
         } else if (!Intrinsics.areEqual(this.savePath, var2.savePath)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.cacheFileName, var2.cacheFileName);
         }
      }
   }

   public final String getCacheFileName() {
      return this.cacheFileName;
   }

   public final String getDownloadUrlPrefix() {
      return this.downloadUrlPrefix;
   }

   public final String getDownloadUrlSuffix() {
      return this.downloadUrlSuffix;
   }

   public final String getFileName() {
      return this.fileName;
   }

   public final String getFileSize() {
      return this.fileSize;
   }

   public final String getMd5() {
      return this.md5;
   }

   public final String getSavePath() {
      return this.savePath;
   }

   public int hashCode() {
      return (((((this.downloadUrlPrefix.hashCode() * 31 + this.downloadUrlSuffix.hashCode()) * 31 + this.fileName.hashCode()) * 31 + this.md5.hashCode()) * 31 + this.fileSize.hashCode()) * 31 + this.savePath.hashCode()) * 31 + this.cacheFileName.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("DownloadResourceInfo(downloadUrlPrefix=");
      var1.append(this.downloadUrlPrefix);
      var1.append(", downloadUrlSuffix=");
      var1.append(this.downloadUrlSuffix);
      var1.append(", fileName=");
      var1.append(this.fileName);
      var1.append(", md5=");
      var1.append(this.md5);
      var1.append(", fileSize=");
      var1.append(this.fileSize);
      var1.append(", savePath=");
      var1.append(this.savePath);
      var1.append(", cacheFileName=");
      var1.append(this.cacheFileName);
      var1.append(')');
      return var1.toString();
   }
}
