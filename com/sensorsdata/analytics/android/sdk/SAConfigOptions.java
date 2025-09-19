package com.sensorsdata.analytics.android.sdk;

import com.sensorsdata.analytics.android.sdk.encrypt.IPersistentSecretKey;
import com.sensorsdata.analytics.android.sdk.util.ChannelUtils;
import javax.net.ssl.SSLSocketFactory;

public final class SAConfigOptions extends AbstractSAConfigOptions {
   boolean mInvokeHeatMapConfirmDialog;
   boolean mInvokeHeatMapEnabled;
   boolean mInvokeHeatMapSSLCheck;
   boolean mInvokeLog;
   boolean mInvokeVisualizedConfirmDialog;
   boolean mInvokeVisualizedEnabled;
   boolean mInvokeVisualizedSSLCheck;

   private SAConfigOptions() {
   }

   public SAConfigOptions(String var1) {
      this.mServerUrl = var1;
   }

   public SAConfigOptions disableDataCollect() {
      this.isDataCollectEnable = false;
      return this;
   }

   public SAConfigOptions disableDebugAssistant() {
      this.mDisableDebugAssistant = true;
      return this;
   }

   public SAConfigOptions disableRandomTimeRequestRemoteConfig() {
      this.mDisableRandomTimeRequestRemoteConfig = true;
      return this;
   }

   public SAConfigOptions enableAutoAddChannelCallbackEvent(boolean var1) {
      this.isAutoAddChannelCallbackEvent = var1;
      return this;
   }

   public SAConfigOptions enableEncrypt(boolean var1) {
      this.mEnableEncrypt = var1;
      return this;
   }

   public SAConfigOptions enableHeatMap(boolean var1) {
      this.mHeatMapEnabled = var1;
      this.mInvokeHeatMapEnabled = true;
      return this;
   }

   public SAConfigOptions enableHeatMapConfirmDialog(boolean var1) {
      this.mHeatMapConfirmDialogEnabled = var1;
      this.mInvokeHeatMapConfirmDialog = true;
      return this;
   }

   public SAConfigOptions enableJavaScriptBridge(boolean var1) {
      this.isAutoTrackWebView = true;
      this.isWebViewSupportJellyBean = var1;
      return this;
   }

   public SAConfigOptions enableLog(boolean var1) {
      this.mLogEnabled = var1;
      this.mInvokeLog = true;
      return this;
   }

   public SAConfigOptions enableMultipleChannelMatch(boolean var1) {
      this.mEnableMultipleChannelMatch = var1;
      return this;
   }

   public SAConfigOptions enableReactNativeAutoTrack(boolean var1) {
      this.mRNAutoTrackEnabled = var1;
      return this;
   }

   public SAConfigOptions enableReferrerTitle(boolean var1) {
      this.mEnableReferrerTitle = var1;
      return this;
   }

   public SAConfigOptions enableSaveDeepLinkInfo(boolean var1) {
      this.mEnableSaveDeepLinkInfo = var1;
      return this;
   }

   public SAConfigOptions enableSubProcessFlushData() {
      this.isSubProcessFlushData = true;
      return this;
   }

   public SAConfigOptions enableTrackAppCrash() {
      this.mEnableTrackAppCrash = true;
      return this;
   }

   public SAConfigOptions enableTrackPush(boolean var1) {
      this.mEnableTrackPush = var1;
      return this;
   }

   public SAConfigOptions enableTrackScreenOrientation(boolean var1) {
      this.mTrackScreenOrientationEnabled = var1;
      return this;
   }

   public SAConfigOptions enableVisualizedAutoTrack(boolean var1) {
      this.mVisualizedEnabled = var1;
      this.mInvokeVisualizedEnabled = true;
      return this;
   }

   public SAConfigOptions enableVisualizedAutoTrackConfirmDialog(boolean var1) {
      this.mVisualizedConfirmDialogEnabled = var1;
      this.mInvokeVisualizedConfirmDialog = true;
      return this;
   }

   public SAConfigOptions persistentSecretKey(IPersistentSecretKey var1) {
      this.mPersistentSecretKey = var1;
      return this;
   }

   public SAConfigOptions setAnonymousId(String var1) {
      this.mAnonymousId = var1;
      return this;
   }

   public SAConfigOptions setAutoTrackEventType(int var1) {
      this.mAutoTrackEventType = var1;
      return this;
   }

   public SAConfigOptions setFlushBulkSize(int var1) {
      this.mFlushBulkSize = Math.max(50, var1);
      return this;
   }

   public SAConfigOptions setFlushInterval(int var1) {
      this.mFlushInterval = Math.max(5000, var1);
      return this;
   }

   public SAConfigOptions setMaxCacheSize(long var1) {
      this.mMaxCacheSize = Math.max(16777216L, var1);
      return this;
   }

   public SAConfigOptions setMaxRequestInterval(int var1) {
      if (var1 > 0) {
         this.mMaxRequestInterval = Math.min(var1, 168);
      }

      return this;
   }

   public SAConfigOptions setMinRequestInterval(int var1) {
      if (var1 > 0) {
         this.mMinRequestInterval = Math.min(var1, 168);
      }

      return this;
   }

   public SAConfigOptions setNetworkTypePolicy(int var1) {
      this.mNetworkTypePolicy = var1;
      return this;
   }

   public SAConfigOptions setRemoteConfigUrl(String var1) {
      this.mRemoteConfigUrl = var1;
      return this;
   }

   public SAConfigOptions setSSLSocketFactory(SSLSocketFactory var1) {
      this.mSSLSocketFactory = var1;
      return this;
   }

   public SAConfigOptions setServerUrl(String var1) {
      this.mServerUrl = var1;
      return this;
   }

   public SAConfigOptions setSourceChannels(String... var1) {
      ChannelUtils.setSourceChannelKeys(var1);
      return this;
   }
}
