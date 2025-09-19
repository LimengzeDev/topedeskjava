package com.tpln.core.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003¢\u0006\u0002\u0010\bJ\t\u0010\u0015\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J;\u0010\u001a\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\u001b\u001a\u00020\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0007\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\n\"\u0004\b\u000e\u0010\fR\u001a\u0010\u0006\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\n\"\u0004\b\u0010\u0010\fR\u001a\u0010\u0005\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\n\"\u0004\b\u0012\u0010\fR\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\n\"\u0004\b\u0014\u0010\f¨\u0006!"},
   d2 = {"Lcom/tpln/core/bean/H5LocalBean;", "", "packageId", "", "version", "remoteUrl", "path", "mimeType", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getMimeType", "()Ljava/lang/String;", "setMimeType", "(Ljava/lang/String;)V", "getPackageId", "setPackageId", "getPath", "setPath", "getRemoteUrl", "setRemoteUrl", "getVersion", "setVersion", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class H5LocalBean {
   private String mimeType;
   private String packageId;
   private String path;
   private String remoteUrl;
   private String version;

   public H5LocalBean(String var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "packageId");
      Intrinsics.checkNotNullParameter(var2, "version");
      Intrinsics.checkNotNullParameter(var3, "remoteUrl");
      Intrinsics.checkNotNullParameter(var4, "path");
      Intrinsics.checkNotNullParameter(var5, "mimeType");
      super();
      this.packageId = var1;
      this.version = var2;
      this.remoteUrl = var3;
      this.path = var4;
      this.mimeType = var5;
   }

   // $FF: synthetic method
   public static H5LocalBean copy$default(H5LocalBean var0, String var1, String var2, String var3, String var4, String var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = var0.packageId;
      }

      if ((var6 & 2) != 0) {
         var2 = var0.version;
      }

      if ((var6 & 4) != 0) {
         var3 = var0.remoteUrl;
      }

      if ((var6 & 8) != 0) {
         var4 = var0.path;
      }

      if ((var6 & 16) != 0) {
         var5 = var0.mimeType;
      }

      return var0.copy(var1, var2, var3, var4, var5);
   }

   public final String component1() {
      return this.packageId;
   }

   public final String component2() {
      return this.version;
   }

   public final String component3() {
      return this.remoteUrl;
   }

   public final String component4() {
      return this.path;
   }

   public final String component5() {
      return this.mimeType;
   }

   public final H5LocalBean copy(String var1, String var2, String var3, String var4, String var5) {
      Intrinsics.checkNotNullParameter(var1, "packageId");
      Intrinsics.checkNotNullParameter(var2, "version");
      Intrinsics.checkNotNullParameter(var3, "remoteUrl");
      Intrinsics.checkNotNullParameter(var4, "path");
      Intrinsics.checkNotNullParameter(var5, "mimeType");
      return new H5LocalBean(var1, var2, var3, var4, var5);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof H5LocalBean)) {
         return false;
      } else {
         H5LocalBean var2 = (H5LocalBean)var1;
         if (!Intrinsics.areEqual(this.packageId, var2.packageId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, var2.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.remoteUrl, var2.remoteUrl)) {
            return false;
         } else if (!Intrinsics.areEqual(this.path, var2.path)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.mimeType, var2.mimeType);
         }
      }
   }

   public final String getMimeType() {
      return this.mimeType;
   }

   public final String getPackageId() {
      return this.packageId;
   }

   public final String getPath() {
      return this.path;
   }

   public final String getRemoteUrl() {
      return this.remoteUrl;
   }

   public final String getVersion() {
      return this.version;
   }

   public int hashCode() {
      return (((this.packageId.hashCode() * 31 + this.version.hashCode()) * 31 + this.remoteUrl.hashCode()) * 31 + this.path.hashCode()) * 31 + this.mimeType.hashCode();
   }

   public final void setMimeType(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.mimeType = var1;
   }

   public final void setPackageId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.packageId = var1;
   }

   public final void setPath(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.path = var1;
   }

   public final void setRemoteUrl(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.remoteUrl = var1;
   }

   public final void setVersion(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.version = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("H5LocalBean(packageId=");
      var1.append(this.packageId);
      var1.append(", version=");
      var1.append(this.version);
      var1.append(", remoteUrl=");
      var1.append(this.remoteUrl);
      var1.append(", path=");
      var1.append(this.path);
      var1.append(", mimeType=");
      var1.append(this.mimeType);
      var1.append(')');
      return var1.toString();
   }
}
