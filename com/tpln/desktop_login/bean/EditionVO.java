package com.tpln.desktop_login.bean;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u001f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u007f\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0006HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0014R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006+"},
   d2 = {"Lcom/tpln/desktop_login/bean/EditionVO;", "Ljava/io/Serializable;", "versionName", "", "downloadLink", "isForced", "", "appName", "appIconLink", "versionInfo", "versionCode", "packageName", "checkCode", "versionShortInfo", "(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppIconLink", "()Ljava/lang/String;", "getAppName", "getCheckCode", "getDownloadLink", "()I", "getPackageName", "getVersionCode", "getVersionInfo", "getVersionName", "getVersionShortInfo", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class EditionVO implements Serializable {
   private final String appIconLink;
   private final String appName;
   private final String checkCode;
   private final String downloadLink;
   private final int isForced;
   private final String packageName;
   private final String versionCode;
   private final String versionInfo;
   private final String versionName;
   private final String versionShortInfo;

   public EditionVO() {
      this((String)null, (String)null, 0, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, 1023, (DefaultConstructorMarker)null);
   }

   public EditionVO(String var1, String var2, int var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10) {
      this.versionName = var1;
      this.downloadLink = var2;
      this.isForced = var3;
      this.appName = var4;
      this.appIconLink = var5;
      this.versionInfo = var6;
      this.versionCode = var7;
      this.packageName = var8;
      this.checkCode = var9;
      this.versionShortInfo = var10;
   }

   // $FF: synthetic method
   public EditionVO(String var1, String var2, int var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, int var11, DefaultConstructorMarker var12) {
      var12 = null;
      if ((var11 & 1) != 0) {
         var1 = null;
      }

      if ((var11 & 2) != 0) {
         var2 = null;
      }

      if ((var11 & 4) != 0) {
         var3 = 0;
      }

      if ((var11 & 8) != 0) {
         var4 = null;
      }

      if ((var11 & 16) != 0) {
         var5 = null;
      }

      if ((var11 & 32) != 0) {
         var6 = null;
      }

      if ((var11 & 64) != 0) {
         var7 = null;
      }

      if ((var11 & 128) != 0) {
         var8 = null;
      }

      if ((var11 & 256) != 0) {
         var9 = null;
      }

      if ((var11 & 512) != 0) {
         var10 = var12;
      }

      this(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   // $FF: synthetic method
   public static EditionVO copy$default(EditionVO var0, String var1, String var2, int var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10, int var11, Object var12) {
      if ((var11 & 1) != 0) {
         var1 = var0.versionName;
      }

      if ((var11 & 2) != 0) {
         var2 = var0.downloadLink;
      }

      if ((var11 & 4) != 0) {
         var3 = var0.isForced;
      }

      if ((var11 & 8) != 0) {
         var4 = var0.appName;
      }

      if ((var11 & 16) != 0) {
         var5 = var0.appIconLink;
      }

      if ((var11 & 32) != 0) {
         var6 = var0.versionInfo;
      }

      if ((var11 & 64) != 0) {
         var7 = var0.versionCode;
      }

      if ((var11 & 128) != 0) {
         var8 = var0.packageName;
      }

      if ((var11 & 256) != 0) {
         var9 = var0.checkCode;
      }

      if ((var11 & 512) != 0) {
         var10 = var0.versionShortInfo;
      }

      return var0.copy(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public final String component1() {
      return this.versionName;
   }

   public final String component10() {
      return this.versionShortInfo;
   }

   public final String component2() {
      return this.downloadLink;
   }

   public final int component3() {
      return this.isForced;
   }

   public final String component4() {
      return this.appName;
   }

   public final String component5() {
      return this.appIconLink;
   }

   public final String component6() {
      return this.versionInfo;
   }

   public final String component7() {
      return this.versionCode;
   }

   public final String component8() {
      return this.packageName;
   }

   public final String component9() {
      return this.checkCode;
   }

   public final EditionVO copy(String var1, String var2, int var3, String var4, String var5, String var6, String var7, String var8, String var9, String var10) {
      return new EditionVO(var1, var2, var3, var4, var5, var6, var7, var8, var9, var10);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof EditionVO)) {
         return false;
      } else {
         EditionVO var2 = (EditionVO)var1;
         if (!Intrinsics.areEqual(this.versionName, var2.versionName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.downloadLink, var2.downloadLink)) {
            return false;
         } else if (this.isForced != var2.isForced) {
            return false;
         } else if (!Intrinsics.areEqual(this.appName, var2.appName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appIconLink, var2.appIconLink)) {
            return false;
         } else if (!Intrinsics.areEqual(this.versionInfo, var2.versionInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.versionCode, var2.versionCode)) {
            return false;
         } else if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.checkCode, var2.checkCode)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.versionShortInfo, var2.versionShortInfo);
         }
      }
   }

   public final String getAppIconLink() {
      return this.appIconLink;
   }

   public final String getAppName() {
      return this.appName;
   }

   public final String getCheckCode() {
      return this.checkCode;
   }

   public final String getDownloadLink() {
      return this.downloadLink;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getVersionCode() {
      return this.versionCode;
   }

   public final String getVersionInfo() {
      return this.versionInfo;
   }

   public final String getVersionName() {
      return this.versionName;
   }

   public final String getVersionShortInfo() {
      return this.versionShortInfo;
   }

   public int hashCode() {
      String var11 = this.versionName;
      int var9 = 0;
      int var1;
      if (var11 == null) {
         var1 = 0;
      } else {
         var1 = var11.hashCode();
      }

      var11 = this.downloadLink;
      int var2;
      if (var11 == null) {
         var2 = 0;
      } else {
         var2 = var11.hashCode();
      }

      int var10 = this.isForced;
      var11 = this.appName;
      int var3;
      if (var11 == null) {
         var3 = 0;
      } else {
         var3 = var11.hashCode();
      }

      var11 = this.appIconLink;
      int var4;
      if (var11 == null) {
         var4 = 0;
      } else {
         var4 = var11.hashCode();
      }

      var11 = this.versionInfo;
      int var5;
      if (var11 == null) {
         var5 = 0;
      } else {
         var5 = var11.hashCode();
      }

      var11 = this.versionCode;
      int var6;
      if (var11 == null) {
         var6 = 0;
      } else {
         var6 = var11.hashCode();
      }

      var11 = this.packageName;
      int var7;
      if (var11 == null) {
         var7 = 0;
      } else {
         var7 = var11.hashCode();
      }

      var11 = this.checkCode;
      int var8;
      if (var11 == null) {
         var8 = 0;
      } else {
         var8 = var11.hashCode();
      }

      var11 = this.versionShortInfo;
      if (var11 != null) {
         var9 = var11.hashCode();
      }

      return ((((((((var1 * 31 + var2) * 31 + var10) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9;
   }

   public final int isForced() {
      return this.isForced;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("EditionVO(versionName=");
      var1.append(this.versionName);
      var1.append(", downloadLink=");
      var1.append(this.downloadLink);
      var1.append(", isForced=");
      var1.append(this.isForced);
      var1.append(", appName=");
      var1.append(this.appName);
      var1.append(", appIconLink=");
      var1.append(this.appIconLink);
      var1.append(", versionInfo=");
      var1.append(this.versionInfo);
      var1.append(", versionCode=");
      var1.append(this.versionCode);
      var1.append(", packageName=");
      var1.append(this.packageName);
      var1.append(", checkCode=");
      var1.append(this.checkCode);
      var1.append(", versionShortInfo=");
      var1.append(this.versionShortInfo);
      var1.append(')');
      return var1.toString();
   }
}
