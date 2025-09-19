package com.tpln.desktop_login.bean;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u001d\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u000f\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0006\"\u0004\b\u0011\u0010\bR\u001a\u0010\u0012\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0006\"\u0004\b\u0014\u0010\bR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0006\"\u0004\b\u0017\u0010\bR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0006\"\u0004\b\u001a\u0010\bR\u001a\u0010\u001b\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0006\"\u0004\b\u001d\u0010\bR\u001a\u0010\u001e\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001f\u0010\f\"\u0004\b \u0010\u000eR\u001c\u0010!\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0006\"\u0004\b#\u0010\bR\u001a\u0010$\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\f\"\u0004\b%\u0010\u000eR\u001a\u0010&\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\f\"\u0004\b(\u0010\u000eR\u001a\u0010)\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u0006\"\u0004\b+\u0010\bR\u001a\u0010,\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u001a\u00102\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b3\u0010/\"\u0004\b4\u00101R\u001a\u00105\u001a\u00020-X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b6\u0010/\"\u0004\b7\u00101R\u001a\u00108\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010\f\"\u0004\b:\u0010\u000eR\u001c\u0010;\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u0006\"\u0004\b=\u0010\bR\u001a\u0010>\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b?\u0010\f\"\u0004\b@\u0010\u000eR\u001c\u0010A\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u0006\"\u0004\bC\u0010\bR\u001c\u0010D\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bE\u0010\u0006\"\u0004\bF\u0010\bR\u001a\u0010G\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\f\"\u0004\bI\u0010\u000e¨\u0006J"},
   d2 = {"Lcom/tpln/desktop_login/bean/ApplicationItem;", "", "()V", "appIconLink", "", "getAppIconLink", "()Ljava/lang/String;", "setAppIconLink", "(Ljava/lang/String;)V", "appId", "", "getAppId", "()I", "setAppId", "(I)V", "appName", "getAppName", "setAppName", "appSize", "getAppSize", "setAppSize", "checkCode", "getCheckCode", "setCheckCode", "downloadLink", "getDownloadLink", "setDownloadLink", "id", "getId", "setId", "installType", "getInstallType", "setInstallType", "invalidTime", "getInvalidTime", "setInvalidTime", "isNeedPay", "setNeedPay", "lowestVersion", "getLowestVersion", "setLowestVersion", "packageName", "getPackageName", "setPackageName", "powerStatus", "", "getPowerStatus", "()Z", "setPowerStatus", "(Z)V", "showIcon", "getShowIcon", "setShowIcon", "showStatus", "getShowStatus", "setShowStatus", "sort", "getSort", "setSort", "subjectName", "getSubjectName", "setSubjectName", "versionCode", "getVersionCode", "setVersionCode", "versionInfo", "getVersionInfo", "setVersionInfo", "versionName", "getVersionName", "setVersionName", "versionType", "getVersionType", "setVersionType", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class ApplicationItem {
   private String appIconLink;
   private int appId;
   private String appName = "";
   private String appSize = "";
   private String checkCode = "";
   private String downloadLink = "";
   private String id = "";
   private int installType;
   private String invalidTime = "";
   private int isNeedPay;
   private int lowestVersion;
   private String packageName = "";
   private boolean powerStatus;
   private boolean showIcon;
   private boolean showStatus = true;
   private int sort;
   private String subjectName = "";
   private int versionCode;
   private String versionInfo = "";
   private String versionName = "";
   private int versionType;

   public final String getAppIconLink() {
      return this.appIconLink;
   }

   public final int getAppId() {
      return this.appId;
   }

   public final String getAppName() {
      return this.appName;
   }

   public final String getAppSize() {
      return this.appSize;
   }

   public final String getCheckCode() {
      return this.checkCode;
   }

   public final String getDownloadLink() {
      return this.downloadLink;
   }

   public final String getId() {
      return this.id;
   }

   public final int getInstallType() {
      return this.installType;
   }

   public final String getInvalidTime() {
      return this.invalidTime;
   }

   public final int getLowestVersion() {
      return this.lowestVersion;
   }

   public final String getPackageName() {
      return this.packageName;
   }

   public final boolean getPowerStatus() {
      return this.powerStatus;
   }

   public final boolean getShowIcon() {
      return this.showIcon;
   }

   public final boolean getShowStatus() {
      return this.showStatus;
   }

   public final int getSort() {
      return this.sort;
   }

   public final String getSubjectName() {
      return this.subjectName;
   }

   public final int getVersionCode() {
      return this.versionCode;
   }

   public final String getVersionInfo() {
      return this.versionInfo;
   }

   public final String getVersionName() {
      return this.versionName;
   }

   public final int getVersionType() {
      return this.versionType;
   }

   public final int isNeedPay() {
      return this.isNeedPay;
   }

   public final void setAppIconLink(String var1) {
      this.appIconLink = var1;
   }

   public final void setAppId(int var1) {
      this.appId = var1;
   }

   public final void setAppName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.appName = var1;
   }

   public final void setAppSize(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.appSize = var1;
   }

   public final void setCheckCode(String var1) {
      this.checkCode = var1;
   }

   public final void setDownloadLink(String var1) {
      this.downloadLink = var1;
   }

   public final void setId(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.id = var1;
   }

   public final void setInstallType(int var1) {
      this.installType = var1;
   }

   public final void setInvalidTime(String var1) {
      this.invalidTime = var1;
   }

   public final void setLowestVersion(int var1) {
      this.lowestVersion = var1;
   }

   public final void setNeedPay(int var1) {
      this.isNeedPay = var1;
   }

   public final void setPackageName(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.packageName = var1;
   }

   public final void setPowerStatus(boolean var1) {
      this.powerStatus = var1;
   }

   public final void setShowIcon(boolean var1) {
      this.showIcon = var1;
   }

   public final void setShowStatus(boolean var1) {
      this.showStatus = var1;
   }

   public final void setSort(int var1) {
      this.sort = var1;
   }

   public final void setSubjectName(String var1) {
      this.subjectName = var1;
   }

   public final void setVersionCode(int var1) {
      this.versionCode = var1;
   }

   public final void setVersionInfo(String var1) {
      this.versionInfo = var1;
   }

   public final void setVersionName(String var1) {
      this.versionName = var1;
   }

   public final void setVersionType(int var1) {
      this.versionType = var1;
   }
}
