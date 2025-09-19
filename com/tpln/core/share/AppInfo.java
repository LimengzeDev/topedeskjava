package com.tpln.core.share;

import android.os.Bundle;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\tJ\t\u0010\u0018\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0005HÆ\u0003J7\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 HÖ\u0003J\t\u0010!\u001a\u00020\u0003HÖ\u0001J\t\u0010\"\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0013\"\u0004\b\u0017\u0010\u0015¨\u0006#"},
   d2 = {"Lcom/tpln/core/share/AppInfo;", "Ljava/io/Serializable;", "appId", "", "routerPath", "", "data", "Landroid/os/Bundle;", "extraJson", "(ILjava/lang/String;Landroid/os/Bundle;Ljava/lang/String;)V", "getAppId", "()I", "setAppId", "(I)V", "getData", "()Landroid/os/Bundle;", "setData", "(Landroid/os/Bundle;)V", "getExtraJson", "()Ljava/lang/String;", "setExtraJson", "(Ljava/lang/String;)V", "getRouterPath", "setRouterPath", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AppInfo implements Serializable {
   private int appId;
   private Bundle data;
   private String extraJson;
   private String routerPath;

   public AppInfo() {
      this(0, (String)null, (Bundle)null, (String)null, 15, (DefaultConstructorMarker)null);
   }

   public AppInfo(int var1, String var2, Bundle var3, String var4) {
      this.appId = var1;
      this.routerPath = var2;
      this.data = var3;
      this.extraJson = var4;
   }

   // $FF: synthetic method
   public AppInfo(int var1, String var2, Bundle var3, String var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = 0;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static AppInfo copy$default(AppInfo var0, int var1, String var2, Bundle var3, String var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.appId;
      }

      if ((var5 & 2) != 0) {
         var2 = var0.routerPath;
      }

      if ((var5 & 4) != 0) {
         var3 = var0.data;
      }

      if ((var5 & 8) != 0) {
         var4 = var0.extraJson;
      }

      return var0.copy(var1, var2, var3, var4);
   }

   public final int component1() {
      return this.appId;
   }

   public final String component2() {
      return this.routerPath;
   }

   public final Bundle component3() {
      return this.data;
   }

   public final String component4() {
      return this.extraJson;
   }

   public final AppInfo copy(int var1, String var2, Bundle var3, String var4) {
      return new AppInfo(var1, var2, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof AppInfo)) {
         return false;
      } else {
         AppInfo var2 = (AppInfo)var1;
         if (this.appId != var2.appId) {
            return false;
         } else if (!Intrinsics.areEqual(this.routerPath, var2.routerPath)) {
            return false;
         } else if (!Intrinsics.areEqual(this.data, var2.data)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.extraJson, var2.extraJson);
         }
      }
   }

   public final int getAppId() {
      return this.appId;
   }

   public final Bundle getData() {
      return this.data;
   }

   public final String getExtraJson() {
      return this.extraJson;
   }

   public final String getRouterPath() {
      return this.routerPath;
   }

   public int hashCode() {
      int var4 = this.appId;
      String var5 = this.routerPath;
      int var3 = 0;
      int var1;
      if (var5 == null) {
         var1 = 0;
      } else {
         var1 = var5.hashCode();
      }

      Bundle var6 = this.data;
      int var2;
      if (var6 == null) {
         var2 = 0;
      } else {
         var2 = var6.hashCode();
      }

      var5 = this.extraJson;
      if (var5 != null) {
         var3 = var5.hashCode();
      }

      return ((var4 * 31 + var1) * 31 + var2) * 31 + var3;
   }

   public final void setAppId(int var1) {
      this.appId = var1;
   }

   public final void setData(Bundle var1) {
      this.data = var1;
   }

   public final void setExtraJson(String var1) {
      this.extraJson = var1;
   }

   public final void setRouterPath(String var1) {
      this.routerPath = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AppInfo(appId=");
      var1.append(this.appId);
      var1.append(", routerPath=");
      var1.append(this.routerPath);
      var1.append(", data=");
      var1.append(this.data);
      var1.append(", extraJson=");
      var1.append(this.extraJson);
      var1.append(')');
      return var1.toString();
   }
}
