package com.tpln.desktop_login.activity;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006¢\u0006\u0002\u0010\u0007J\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00062\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0014\u001a\u00020\u0015HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u001a\u0010\u0005\u001a\u00020\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\n\"\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\t¨\u0006\u0017"},
   d2 = {"Lcom/tpln/desktop_login/activity/PackageInfo;", "", "packageName", "", "appName", "isChecked", "", "(Ljava/lang/String;Ljava/lang/String;Z)V", "getAppName", "()Ljava/lang/String;", "()Z", "setChecked", "(Z)V", "getPackageName", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class PackageInfo {
   private final String appName;
   private boolean isChecked;
   private final String packageName;

   public PackageInfo(String var1, String var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "appName");
      super();
      this.packageName = var1;
      this.appName = var2;
      this.isChecked = var3;
   }

   // $FF: synthetic method
   public PackageInfo(String var1, String var2, boolean var3, int var4, DefaultConstructorMarker var5) {
      if ((var4 & 4) != 0) {
         var3 = false;
      }

      this(var1, var2, var3);
   }

   // $FF: synthetic method
   public static PackageInfo copy$default(PackageInfo var0, String var1, String var2, boolean var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = var0.packageName;
      }

      if ((var4 & 2) != 0) {
         var2 = var0.appName;
      }

      if ((var4 & 4) != 0) {
         var3 = var0.isChecked;
      }

      return var0.copy(var1, var2, var3);
   }

   public final String component1() {
      return this.packageName;
   }

   public final String component2() {
      return this.appName;
   }

   public final boolean component3() {
      return this.isChecked;
   }

   public final PackageInfo copy(String var1, String var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "packageName");
      Intrinsics.checkNotNullParameter(var2, "appName");
      return new PackageInfo(var1, var2, var3);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof PackageInfo)) {
         return false;
      } else {
         PackageInfo var2 = (PackageInfo)var1;
         if (!Intrinsics.areEqual(this.packageName, var2.packageName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appName, var2.appName)) {
            return false;
         } else {
            return this.isChecked == var2.isChecked;
         }
      }
   }

   public final String getAppName() {
      return this.appName;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public int hashCode() {
      int var3 = this.packageName.hashCode();
      int var4 = this.appName.hashCode();
      byte var2 = this.isChecked;
      byte var1 = var2;
      if (var2 != 0) {
         var1 = 1;
      }

      return (var3 * 31 + var4) * 31 + var1;
   }

   public final boolean isChecked() {
      return this.isChecked;
   }

   public final void setChecked(boolean var1) {
      this.isChecked = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("PackageInfo(packageName=");
      var1.append(this.packageName);
      var1.append(", appName=");
      var1.append(this.appName);
      var1.append(", isChecked=");
      var1.append(this.isChecked);
      var1.append(')');
      return var1.toString();
   }
}
