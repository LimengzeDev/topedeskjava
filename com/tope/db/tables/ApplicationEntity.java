package com.tope.db.tables;

import java.util.Objects;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\bq\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\t\u0010t\u001a\u00020\u0003HÆ\u0003J\t\u0010u\u001a\u00020\u0005HÆ\u0003J\t\u0010v\u001a\u00020\u0007HÆ\u0003J'\u0010w\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0007HÆ\u0001J\u0013\u0010x\u001a\u00020y2\b\u0010z\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\u0006\u0010{\u001a\u00020\u0007J\t\u0010|\u001a\u00020\u0007HÖ\u0001J\t\u0010}\u001a\u00020\u0005HÖ\u0001R\u001a\u0010\t\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0010\"\u0004\b\u0015\u0010\u0012R\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0010\"\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0019\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u000b\"\u0004\b\u001b\u0010\rR\u001a\u0010\u001c\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\u000b\"\u0004\b\u001e\u0010\rR\u001a\u0010\u001f\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u000b\"\u0004\b!\u0010\rR\u001c\u0010\"\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0010\"\u0004\b$\u0010\u0012R\u001a\u0010%\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u000b\"\u0004\b'\u0010\rR\u001a\u0010(\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b)\u0010\u000b\"\u0004\b*\u0010\rR\u001a\u0010+\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u000b\"\u0004\b-\u0010\rR\u001c\u0010.\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b/\u0010\u0010\"\u0004\b0\u0010\u0012R\u001c\u00101\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0010\"\u0004\b3\u0010\u0012R\u001c\u00104\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b5\u0010\u0010\"\u0004\b6\u0010\u0012R\u001c\u00107\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u0010\"\u0004\b9\u0010\u0012R\u001a\u0010:\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b;\u0010\u000b\"\u0004\b<\u0010\rR\u001a\u0010=\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u000b\"\u0004\b?\u0010\rR\u001e\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u000b\"\u0004\bD\u0010\rR\u001c\u0010E\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0010\"\u0004\bG\u0010\u0012R\u001c\u0010H\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0010\"\u0004\bJ\u0010\u0012R\u001a\u0010K\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u000b\"\u0004\bM\u0010\rR\u001c\u0010N\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bO\u0010\u0010\"\u0004\bP\u0010\u0012R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bQ\u0010\u0010\"\u0004\bR\u0010\u0012R\u001c\u0010S\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bT\u0010\u0010\"\u0004\bU\u0010\u0012R\u001c\u0010V\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bW\u0010\u0010\"\u0004\bX\u0010\u0012R\u001c\u0010Y\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bZ\u0010\u0010\"\u0004\b[\u0010\u0012R\u001a\u0010\\\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b]\u0010\u000b\"\u0004\b^\u0010\rR\u001a\u0010_\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b`\u0010\u000b\"\u0004\ba\u0010\rR\u001a\u0010b\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bc\u0010\u000b\"\u0004\bd\u0010\rR\u001c\u0010e\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bf\u0010\u0010\"\u0004\bg\u0010\u0012R\u001c\u0010h\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bi\u0010\u0010\"\u0004\bj\u0010\u0012R\u001c\u0010k\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bl\u0010\u0010\"\u0004\bm\u0010\u0012R\u001c\u0010n\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bo\u0010\u0010\"\u0004\bp\u0010\u0012R\u001a\u0010q\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\br\u0010\u000b\"\u0004\bs\u0010\r¨\u0006~"},
   d2 = {"Lcom/tope/db/tables/ApplicationEntity;", "", "id", "", "packageName", "", "isValid", "", "(JLjava/lang/String;I)V", "adapterType", "getAdapterType", "()I", "setAdapterType", "(I)V", "appIconLink", "getAppIconLink", "()Ljava/lang/String;", "setAppIconLink", "(Ljava/lang/String;)V", "appName", "getAppName", "setAppName", "appSize", "getAppSize", "setAppSize", "applicationRegulateID", "getApplicationRegulateID", "setApplicationRegulateID", "applyProperty", "getApplyProperty", "setApplyProperty", "channel", "getChannel", "setChannel", "checkCode", "getCheckCode", "setCheckCode", "clientPlatformFlag", "getClientPlatformFlag", "setClientPlatformFlag", "connectInternet", "getConnectInternet", "setConnectInternet", "controlStatus", "getControlStatus", "setControlStatus", "createTime", "getCreateTime", "setCreateTime", "createUserName", "getCreateUserName", "setCreateUserName", "downloadLink", "getDownloadLink", "setDownloadLink", "edition", "getEdition", "setEdition", "forceUpdateVersion", "getForceUpdateVersion", "setForceUpdateVersion", "forcedInstallation", "getForcedInstallation", "setForcedInstallation", "getId", "()J", "setId", "(J)V", "setValid", "launcherName", "getLauncherName", "setLauncherName", "locPath", "getLocPath", "setLocPath", "nableStatus", "getNableStatus", "setNableStatus", "netAddress", "getNetAddress", "setNetAddress", "getPackageName", "setPackageName", "releaseChannel", "getReleaseChannel", "setReleaseChannel", "remarks", "getRemarks", "setRemarks", "screenType", "getScreenType", "setScreenType", "silentControl", "getSilentControl", "setSilentControl", "source", "getSource", "setSource", "trustworthiness", "getTrustworthiness", "setTrustworthiness", "updateTime", "getUpdateTime", "setUpdateTime", "versionCode", "getVersionCode", "setVersionCode", "versionLevel", "getVersionLevel", "setVersionLevel", "versionName", "getVersionName", "setVersionName", "whitelist", "getWhitelist", "setWhitelist", "component1", "component2", "component3", "copy", "equals", "", "other", "getmId", "hashCode", "toString", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class ApplicationEntity {
   private int adapterType;
   private String appIconLink;
   private String appName;
   private String appSize;
   private int applicationRegulateID;
   private int applyProperty;
   private int channel;
   private String checkCode;
   private int clientPlatformFlag;
   private int connectInternet;
   private int controlStatus;
   private String createTime;
   private String createUserName;
   private String downloadLink;
   private String edition;
   private int forceUpdateVersion;
   private int forcedInstallation;
   private long id;
   private int isValid;
   private String launcherName;
   private String locPath;
   private int nableStatus;
   private String netAddress;
   private String packageName;
   private String releaseChannel;
   private String remarks;
   private String screenType;
   private int silentControl;
   private int source;
   private int trustworthiness;
   private String updateTime;
   private String versionCode;
   private String versionLevel;
   private String versionName;
   private int whitelist;

   public ApplicationEntity(long var1, String var3, int var4) {
      Intrinsics.checkNotNullParameter(var3, "packageName");
      super();
      this.id = var1;
      this.packageName = var3;
      this.isValid = var4;
   }

   // $FF: synthetic method
   public static ApplicationEntity copy$default(ApplicationEntity var0, long var1, String var3, int var4, int var5, Object var6) {
      if ((var5 & 1) != 0) {
         var1 = var0.id;
      }

      if ((var5 & 2) != 0) {
         var3 = var0.packageName;
      }

      if ((var5 & 4) != 0) {
         var4 = var0.isValid;
      }

      return var0.copy(var1, var3, var4);
   }

   public final long component1() {
      return this.id;
   }

   public final String component2() {
      return this.packageName;
   }

   public final int component3() {
      return this.isValid;
   }

   public final ApplicationEntity copy(long var1, String var3, int var4) {
      Intrinsics.checkNotNullParameter(var3, "packageName");
      return new ApplicationEntity(var1, var3, var4);
   }

   public boolean equals(Object var1) {
      if (this != var1) {
         if (!(var1 instanceof ApplicationEntity)) {
            return false;
         }

         ApplicationEntity var2 = (ApplicationEntity)var1;
         if (this.id != var2.id || !Intrinsics.areEqual(this.packageName, var2.packageName) || this.isValid != var2.isValid) {
            return false;
         }
      }

      return true;
   }

   public final int getAdapterType() {
      return this.adapterType;
   }

   public final String getAppIconLink() {
      return this.appIconLink;
   }

   public final String getAppName() {
      return this.appName;
   }

   public final String getAppSize() {
      return this.appSize;
   }

   public final int getApplicationRegulateID() {
      return this.applicationRegulateID;
   }

   public final int getApplyProperty() {
      return this.applyProperty;
   }

   public final int getChannel() {
      return this.channel;
   }

   public final String getCheckCode() {
      return this.checkCode;
   }

   public final int getClientPlatformFlag() {
      return this.clientPlatformFlag;
   }

   public final int getConnectInternet() {
      return this.connectInternet;
   }

   public final int getControlStatus() {
      return this.controlStatus;
   }

   public final String getCreateTime() {
      return this.createTime;
   }

   public final String getCreateUserName() {
      return this.createUserName;
   }

   public final String getDownloadLink() {
      return this.downloadLink;
   }

   public final String getEdition() {
      return this.edition;
   }

   public final int getForceUpdateVersion() {
      return this.forceUpdateVersion;
   }

   public final int getForcedInstallation() {
      return this.forcedInstallation;
   }

   public final long getId() {
      return this.id;
   }

   public final String getLauncherName() {
      return this.launcherName;
   }

   public final String getLocPath() {
      return this.locPath;
   }

   public final int getNableStatus() {
      return this.nableStatus;
   }

   public final String getNetAddress() {
      return this.netAddress;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final String getReleaseChannel() {
      return this.releaseChannel;
   }

   public final String getRemarks() {
      return this.remarks;
   }

   public final String getScreenType() {
      return this.screenType;
   }

   public final int getSilentControl() {
      return this.silentControl;
   }

   public final int getSource() {
      return this.source;
   }

   public final int getTrustworthiness() {
      return this.trustworthiness;
   }

   public final String getUpdateTime() {
      return this.updateTime;
   }

   public final String getVersionCode() {
      return this.versionCode;
   }

   public final String getVersionLevel() {
      return this.versionLevel;
   }

   public final String getVersionName() {
      return this.versionName;
   }

   public final int getWhitelist() {
      return this.whitelist;
   }

   public final int getmId() {
      int var1;
      if (String.valueOf(this.id).length() > 6) {
         String var2 = String.valueOf(this.id);
         Objects.requireNonNull(var2, "null cannot be cast to non-null type java.lang.String");
         var2 = var2.substring(0, 6);
         Intrinsics.checkNotNullExpressionValue(var2, "(this as java.lang.Strin…ing(startIndex, endIndex)");
         var1 = Integer.parseInt(var2);
      } else {
         var1 = (int)this.id;
      }

      return var1;
   }

   public int hashCode() {
      int var2 = ApplicationEntity$$ExternalSyntheticBackport0.m(this.id);
      String var3 = this.packageName;
      int var1;
      if (var3 != null) {
         var1 = var3.hashCode();
      } else {
         var1 = 0;
      }

      return (var2 * 31 + var1) * 31 + this.isValid;
   }

   public final int isValid() {
      return this.isValid;
   }

   public final void setAdapterType(int var1) {
      this.adapterType = var1;
   }

   public final void setAppIconLink(String var1) {
      this.appIconLink = var1;
   }

   public final void setAppName(String var1) {
      this.appName = var1;
   }

   public final void setAppSize(String var1) {
      this.appSize = var1;
   }

   public final void setApplicationRegulateID(int var1) {
      this.applicationRegulateID = var1;
   }

   public final void setApplyProperty(int var1) {
      this.applyProperty = var1;
   }

   public final void setChannel(int var1) {
      this.channel = var1;
   }

   public final void setCheckCode(String var1) {
      this.checkCode = var1;
   }

   public final void setClientPlatformFlag(int var1) {
      this.clientPlatformFlag = var1;
   }

   public final void setConnectInternet(int var1) {
      this.connectInternet = var1;
   }

   public final void setControlStatus(int var1) {
      this.controlStatus = var1;
   }

   public final void setCreateTime(String var1) {
      this.createTime = var1;
   }

   public final void setCreateUserName(String var1) {
      this.createUserName = var1;
   }

   public final void setDownloadLink(String var1) {
      this.downloadLink = var1;
   }

   public final void setEdition(String var1) {
      this.edition = var1;
   }

   public final void setForceUpdateVersion(int var1) {
      this.forceUpdateVersion = var1;
   }

   public final void setForcedInstallation(int var1) {
      this.forcedInstallation = var1;
   }

   public final void setId(long var1) {
      this.id = var1;
   }

   public final void setLauncherName(String var1) {
      this.launcherName = var1;
   }

   public final void setLocPath(String var1) {
      this.locPath = var1;
   }

   public final void setNableStatus(int var1) {
      this.nableStatus = var1;
   }

   public final void setNetAddress(String var1) {
      this.netAddress = var1;
   }

   public final void setPackageName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.packageName = var1;
   }

   public final void setReleaseChannel(String var1) {
      this.releaseChannel = var1;
   }

   public final void setRemarks(String var1) {
      this.remarks = var1;
   }

   public final void setScreenType(String var1) {
      this.screenType = var1;
   }

   public final void setSilentControl(int var1) {
      this.silentControl = var1;
   }

   public final void setSource(int var1) {
      this.source = var1;
   }

   public final void setTrustworthiness(int var1) {
      this.trustworthiness = var1;
   }

   public final void setUpdateTime(String var1) {
      this.updateTime = var1;
   }

   public final void setValid(int var1) {
      this.isValid = var1;
   }

   public final void setVersionCode(String var1) {
      this.versionCode = var1;
   }

   public final void setVersionLevel(String var1) {
      this.versionLevel = var1;
   }

   public final void setVersionName(String var1) {
      this.versionName = var1;
   }

   public final void setWhitelist(int var1) {
      this.whitelist = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("ApplicationEntity(id=");
      var1.append(this.id);
      var1.append(", packageName=");
      var1.append(this.packageName);
      var1.append(", isValid=");
      var1.append(this.isValid);
      var1.append(")");
      return var1.toString();
   }
}
