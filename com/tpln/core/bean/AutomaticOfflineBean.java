package com.tpln.core.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b#\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B]\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003¢\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003Jw\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u0003HÆ\u0001J\u0013\u0010&\u001a\u00020'2\b\u0010(\u001a\u0004\u0018\u00010)HÖ\u0003J\t\u0010*\u001a\u00020+HÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0010R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006-"},
   d2 = {"Lcom/tpln/core/bean/AutomaticOfflineBean;", "Ljava/io/Serializable;", "createTime", "", "updateTime", "isValid", "offlineHtmlId", "packageName", "version", "baseUrl", "ossUrl", "fileTypes", "moduleCode", "remarks", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBaseUrl", "()Ljava/lang/String;", "getCreateTime", "getFileTypes", "getModuleCode", "getOfflineHtmlId", "getOssUrl", "getPackageName", "getRemarks", "getUpdateTime", "getVersion", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AutomaticOfflineBean implements Serializable {
   private final String baseUrl;
   private final String createTime;
   private final String fileTypes;
   private final String isValid;
   private final String moduleCode;
   private final String offlineHtmlId;
   private final String ossUrl;
   private final String packageName;
   private final String remarks;
   private final String updateTime;
   private final String version;

   public AutomaticOfflineBean(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11) {
      Intrinsics.checkNotNullParameter(var1, "createTime");
      Intrinsics.checkNotNullParameter(var2, "updateTime");
      Intrinsics.checkNotNullParameter(var3, "isValid");
      Intrinsics.checkNotNullParameter(var4, "offlineHtmlId");
      Intrinsics.checkNotNullParameter(var5, "packageName");
      Intrinsics.checkNotNullParameter(var6, "version");
      Intrinsics.checkNotNullParameter(var7, "baseUrl");
      Intrinsics.checkNotNullParameter(var8, "ossUrl");
      Intrinsics.checkNotNullParameter(var9, "fileTypes");
      Intrinsics.checkNotNullParameter(var10, "moduleCode");
      Intrinsics.checkNotNullParameter(var11, "remarks");
      super();
      this.createTime = var1;
      this.updateTime = var2;
      this.isValid = var3;
      this.offlineHtmlId = var4;
      this.packageName = var5;
      this.version = var6;
      this.baseUrl = var7;
      this.ossUrl = var8;
      this.fileTypes = var9;
      this.moduleCode = var10;
      this.remarks = var11;
   }

   // $FF: synthetic method
   public static AutomaticOfflineBean copy$default(AutomaticOfflineBean var0, String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, int var12, Object var13) {
      if ((var12 & 1) != 0) {
         var1 = var0.createTime;
      }

      if ((var12 & 2) != 0) {
         var2 = var0.updateTime;
      }

      if ((var12 & 4) != 0) {
         var3 = var0.isValid;
      }

      if ((var12 & 8) != 0) {
         var4 = var0.offlineHtmlId;
      }

      if ((var12 & 16) != 0) {
         var5 = var0.packageName;
      }

      if ((var12 & 32) != 0) {
         var6 = var0.version;
      }

      if ((var12 & 64) != 0) {
         var7 = var0.baseUrl;
      }

      if ((var12 & 128) != 0) {
         var8 = var0.ossUrl;
      }

      if ((var12 & 256) != 0) {
         var9 = var0.fileTypes;
      }

      if ((var12 & 512) != 0) {
         var10 = var0.moduleCode;
      }

      if ((var12 & 1024) != 0) {
         var11 = var0.remarks;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public final String component1() {
      return this.createTime;
   }

   public final String component10() {
      return this.moduleCode;
   }

   public final String component11() {
      return this.remarks;
   }

   public final String component2() {
      return this.updateTime;
   }

   public final String component3() {
      return this.isValid;
   }

   public final String component4() {
      return this.offlineHtmlId;
   }

   public final String component5() {
      return this.packageName;
   }

   public final String component6() {
      return this.version;
   }

   public final String component7() {
      return this.baseUrl;
   }

   public final String component8() {
      return this.ossUrl;
   }

   public final String component9() {
      return this.fileTypes;
   }

   public final AutomaticOfflineBean copy(String var1, String var2, String var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11) {
      Intrinsics.checkNotNullParameter(var1, "createTime");
      Intrinsics.checkNotNullParameter(var2, "updateTime");
      Intrinsics.checkNotNullParameter(var3, "isValid");
      Intrinsics.checkNotNullParameter(var4, "offlineHtmlId");
      Intrinsics.checkNotNullParameter(var5, "packageName");
      Intrinsics.checkNotNullParameter(var6, "version");
      Intrinsics.checkNotNullParameter(var7, "baseUrl");
      Intrinsics.checkNotNullParameter(var8, "ossUrl");
      Intrinsics.checkNotNullParameter(var9, "fileTypes");
      Intrinsics.checkNotNullParameter(var10, "moduleCode");
      Intrinsics.checkNotNullParameter(var11, "remarks");
      return new AutomaticOfflineBean(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AutomaticOfflineBean)) {
         return false;
      } else {
         AutomaticOfflineBean var2 = (AutomaticOfflineBean)var1;
         if (!Intrinsics.areEqual(this.createTime, var2.createTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.updateTime, var2.updateTime)) {
            return false;
         } else if (!Intrinsics.areEqual(this.isValid, var2.isValid)) {
            return false;
         } else if (!Intrinsics.areEqual(this.offlineHtmlId, var2.offlineHtmlId)) {
            return false;
         } else if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.version, var2.version)) {
            return false;
         } else if (!Intrinsics.areEqual(this.baseUrl, var2.baseUrl)) {
            return false;
         } else if (!Intrinsics.areEqual(this.ossUrl, var2.ossUrl)) {
            return false;
         } else if (!Intrinsics.areEqual(this.fileTypes, var2.fileTypes)) {
            return false;
         } else if (!Intrinsics.areEqual(this.moduleCode, var2.moduleCode)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.remarks, var2.remarks);
         }
      }
   }

   public final String getBaseUrl() {
      return this.baseUrl;
   }

   public final String getCreateTime() {
      return this.createTime;
   }

   public final String getFileTypes() {
      return this.fileTypes;
   }

   public final String getModuleCode() {
      return this.moduleCode;
   }

   public final String getOfflineHtmlId() {
      return this.offlineHtmlId;
   }

   public final String getOssUrl() {
      return this.ossUrl;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getRemarks() {
      return this.remarks;
   }

   public final String getUpdateTime() {
      return this.updateTime;
   }

   public final String getVersion() {
      return this.version;
   }

   public int hashCode() {
      return (((((((((this.createTime.hashCode() * 31 + this.updateTime.hashCode()) * 31 + this.isValid.hashCode()) * 31 + this.offlineHtmlId.hashCode()) * 31 + this.packageName.hashCode()) * 31 + this.version.hashCode()) * 31 + this.baseUrl.hashCode()) * 31 + this.ossUrl.hashCode()) * 31 + this.fileTypes.hashCode()) * 31 + this.moduleCode.hashCode()) * 31 + this.remarks.hashCode();
   }

   public final String isValid() {
      return this.isValid;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AutomaticOfflineBean(createTime=");
      var1.append(this.createTime);
      var1.append(", updateTime=");
      var1.append(this.updateTime);
      var1.append(", isValid=");
      var1.append(this.isValid);
      var1.append(", offlineHtmlId=");
      var1.append(this.offlineHtmlId);
      var1.append(", packageName=");
      var1.append(this.packageName);
      var1.append(", version=");
      var1.append(this.version);
      var1.append(", baseUrl=");
      var1.append(this.baseUrl);
      var1.append(", ossUrl=");
      var1.append(this.ossUrl);
      var1.append(", fileTypes=");
      var1.append(this.fileTypes);
      var1.append(", moduleCode=");
      var1.append(this.moduleCode);
      var1.append(", remarks=");
      var1.append(this.remarks);
      var1.append(')');
      return var1.toString();
   }
}
