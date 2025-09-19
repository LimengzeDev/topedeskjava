package com.tpln.core.share;

import com.tope.db.tables.ApplicationEntity..ExternalSyntheticBackport0;
import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B{\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u000fJ\t\u0010*\u001a\u00020\u0003HÆ\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010,\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0007HÆ\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u007f\u00104\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0005HÆ\u0001J\u0013\u00105\u001a\u0002062\b\u00107\u001a\u0004\u0018\u000108HÖ\u0003J\t\u00109\u001a\u00020:HÖ\u0001J\t\u0010;\u001a\u00020\u0005HÖ\u0001R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u001c\u0010\b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001c\u0010\r\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u0015\"\u0004\b\u001f\u0010\u0017R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u0015\"\u0004\b!\u0010\u0017R\u001c\u0010\n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001c\u0010\t\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u0015\"\u0004\b'\u0010\u0017R\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u0015\"\u0004\b)\u0010\u0017¨\u0006<"},
   d2 = {"Lcom/tpln/core/share/ShareBean;", "Ljava/io/Serializable;", "id", "", "loginInfo", "", "appInfo", "Lcom/tpln/core/share/AppInfo;", "applicationItem", "pwd", "loginName", "token", "imei", "extraJson", "padType", "(JLjava/lang/String;Lcom/tpln/core/share/AppInfo;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAppInfo", "()Lcom/tpln/core/share/AppInfo;", "setAppInfo", "(Lcom/tpln/core/share/AppInfo;)V", "getApplicationItem", "()Ljava/lang/String;", "setApplicationItem", "(Ljava/lang/String;)V", "getExtraJson", "setExtraJson", "getId", "()J", "setId", "(J)V", "getImei", "setImei", "getLoginInfo", "setLoginInfo", "getLoginName", "setLoginName", "getPadType", "setPadType", "getPwd", "setPwd", "getToken", "setToken", "component1", "component10", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "", "hashCode", "", "toString", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ShareBean implements Serializable {
   private AppInfo appInfo;
   private String applicationItem;
   private String extraJson;
   private long id;
   private String imei;
   private String loginInfo;
   private String loginName;
   private String padType;
   private String pwd;
   private String token;

   public ShareBean() {
      this(0L, (String)null, (AppInfo)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, (String)null, 1023, (DefaultConstructorMarker)null);
   }

   public ShareBean(long var1, String var3, AppInfo var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11) {
      this.id = var1;
      this.loginInfo = var3;
      this.appInfo = var4;
      this.applicationItem = var5;
      this.pwd = var6;
      this.loginName = var7;
      this.token = var8;
      this.imei = var9;
      this.extraJson = var10;
      this.padType = var11;
   }

   // $FF: synthetic method
   public ShareBean(long var1, String var3, AppInfo var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, int var12, DefaultConstructorMarker var13) {
      if ((var12 & 1) != 0) {
         var1 = -1L;
      }

      var13 = null;
      if ((var12 & 2) != 0) {
         var3 = null;
      }

      if ((var12 & 4) != 0) {
         var4 = null;
      }

      if ((var12 & 8) != 0) {
         var5 = null;
      }

      if ((var12 & 16) != 0) {
         var6 = null;
      }

      if ((var12 & 32) != 0) {
         var7 = null;
      }

      if ((var12 & 64) != 0) {
         var8 = null;
      }

      if ((var12 & 128) != 0) {
         var9 = null;
      }

      if ((var12 & 256) != 0) {
         var10 = null;
      }

      if ((var12 & 512) != 0) {
         var11 = var13;
      }

      this(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   // $FF: synthetic method
   public static ShareBean copy$default(ShareBean var0, long var1, String var3, AppInfo var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11, int var12, Object var13) {
      if ((var12 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var12 & 2) != 0) {
         var3 = var0.loginInfo;
      }

      if ((var12 & 4) != 0) {
         var4 = var0.appInfo;
      }

      if ((var12 & 8) != 0) {
         var5 = var0.applicationItem;
      }

      if ((var12 & 16) != 0) {
         var6 = var0.pwd;
      }

      if ((var12 & 32) != 0) {
         var7 = var0.loginName;
      }

      if ((var12 & 64) != 0) {
         var8 = var0.token;
      }

      if ((var12 & 128) != 0) {
         var9 = var0.imei;
      }

      if ((var12 & 256) != 0) {
         var10 = var0.extraJson;
      }

      if ((var12 & 512) != 0) {
         var11 = var0.padType;
      }

      return var0.copy(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public final long component1() {
      return this.id;
   }

   public final String component10() {
      return this.padType;
   }

   public final String component2() {
      return this.loginInfo;
   }

   public final AppInfo component3() {
      return this.appInfo;
   }

   public final String component4() {
      return this.applicationItem;
   }

   public final String component5() {
      return this.pwd;
   }

   public final String component6() {
      return this.loginName;
   }

   public final String component7() {
      return this.token;
   }

   public final String component8() {
      return this.imei;
   }

   public final String component9() {
      return this.extraJson;
   }

   public final ShareBean copy(long var1, String var3, AppInfo var4, String var5, String var6, String var7, String var8, String var9, String var10, String var11) {
      return new ShareBean(var1, var3, var4, var5, var6, var7, var8, var9, var10, var11);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ShareBean)) {
         return false;
      } else {
         ShareBean var2 = (ShareBean)var1;
         if (this.id != var2.id) {
            return false;
         } else if (!Intrinsics.areEqual(this.loginInfo, var2.loginInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.appInfo, var2.appInfo)) {
            return false;
         } else if (!Intrinsics.areEqual(this.applicationItem, var2.applicationItem)) {
            return false;
         } else if (!Intrinsics.areEqual(this.pwd, var2.pwd)) {
            return false;
         } else if (!Intrinsics.areEqual(this.loginName, var2.loginName)) {
            return false;
         } else if (!Intrinsics.areEqual(this.token, var2.token)) {
            return false;
         } else if (!Intrinsics.areEqual(this.imei, var2.imei)) {
            return false;
         } else if (!Intrinsics.areEqual(this.extraJson, var2.extraJson)) {
            return false;
         } else {
            return Intrinsics.areEqual(this.padType, var2.padType);
         }
      }
   }

   public final AppInfo getAppInfo() {
      return this.appInfo;
   }

   public final String getApplicationItem() {
      return this.applicationItem;
   }

   public final String getExtraJson() {
      return this.extraJson;
   }

   public final long getId() {
      return this.id;
   }

   public final String getImei() {
      return this.imei;
   }

   public final String getLoginInfo() {
      return this.loginInfo;
   }

   public final String getLoginName() {
      return this.loginName;
   }

   public final String getPadType() {
      return this.padType;
   }

   public final String getPwd() {
      return this.pwd;
   }

   public final String getToken() {
      return this.token;
   }

   public int hashCode() {
      int var10 = ExternalSyntheticBackport0.m(this.id);
      String var11 = this.loginInfo;
      int var9 = 0;
      int var1;
      if (var11 == null) {
         var1 = 0;
      } else {
         var1 = var11.hashCode();
      }

      AppInfo var12 = this.appInfo;
      int var2;
      if (var12 == null) {
         var2 = 0;
      } else {
         var2 = var12.hashCode();
      }

      var11 = this.applicationItem;
      int var3;
      if (var11 == null) {
         var3 = 0;
      } else {
         var3 = var11.hashCode();
      }

      var11 = this.pwd;
      int var4;
      if (var11 == null) {
         var4 = 0;
      } else {
         var4 = var11.hashCode();
      }

      var11 = this.loginName;
      int var5;
      if (var11 == null) {
         var5 = 0;
      } else {
         var5 = var11.hashCode();
      }

      var11 = this.token;
      int var6;
      if (var11 == null) {
         var6 = 0;
      } else {
         var6 = var11.hashCode();
      }

      var11 = this.imei;
      int var7;
      if (var11 == null) {
         var7 = 0;
      } else {
         var7 = var11.hashCode();
      }

      var11 = this.extraJson;
      int var8;
      if (var11 == null) {
         var8 = 0;
      } else {
         var8 = var11.hashCode();
      }

      var11 = this.padType;
      if (var11 != null) {
         var9 = var11.hashCode();
      }

      return ((((((((var10 * 31 + var1) * 31 + var2) * 31 + var3) * 31 + var4) * 31 + var5) * 31 + var6) * 31 + var7) * 31 + var8) * 31 + var9;
   }

   public final void setAppInfo(AppInfo var1) {
      this.appInfo = var1;
   }

   public final void setApplicationItem(String var1) {
      this.applicationItem = var1;
   }

   public final void setExtraJson(String var1) {
      this.extraJson = var1;
   }

   public final void setId(long var1) {
      this.id = var1;
   }

   public final void setImei(String var1) {
      this.imei = var1;
   }

   public final void setLoginInfo(String var1) {
      this.loginInfo = var1;
   }

   public final void setLoginName(String var1) {
      this.loginName = var1;
   }

   public final void setPadType(String var1) {
      this.padType = var1;
   }

   public final void setPwd(String var1) {
      this.pwd = var1;
   }

   public final void setToken(String var1) {
      this.token = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ShareBean(id=");
      var1.append(this.id);
      var1.append(", loginInfo=");
      var1.append(this.loginInfo);
      var1.append(", appInfo=");
      var1.append(this.appInfo);
      var1.append(", applicationItem=");
      var1.append(this.applicationItem);
      var1.append(", pwd=");
      var1.append(this.pwd);
      var1.append(", loginName=");
      var1.append(this.loginName);
      var1.append(", token=");
      var1.append(this.token);
      var1.append(", imei=");
      var1.append(this.imei);
      var1.append(", extraJson=");
      var1.append(this.extraJson);
      var1.append(", padType=");
      var1.append(this.padType);
      var1.append(')');
      return var1.toString();
   }
}
