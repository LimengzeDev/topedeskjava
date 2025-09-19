package com.sensorsdata.analytics.android.sdk;

import com.sensorsdata.analytics.android.sdk.encrypt.IPersistentSecretKey;
import javax.net.ssl.SSLSocketFactory;

abstract class AbstractSAConfigOptions {
   boolean isAutoAddChannelCallbackEvent;
   boolean isAutoTrackWebView;
   boolean isDataCollectEnable = true;
   boolean isSubProcessFlushData = false;
   boolean isWebViewSupportJellyBean;
   String mAnonymousId;
   int mAutoTrackEventType;
   public boolean mDisableDebugAssistant;
   public boolean mDisableRandomTimeRequestRemoteConfig;
   boolean mEnableEncrypt = false;
   boolean mEnableMultipleChannelMatch = false;
   boolean mEnableReferrerTitle = false;
   boolean mEnableSaveDeepLinkInfo = false;
   boolean mEnableTrackAppCrash;
   public boolean mEnableTrackPush;
   int mFlushBulkSize;
   int mFlushInterval;
   boolean mHeatMapConfirmDialogEnabled;
   boolean mHeatMapEnabled;
   boolean mLogEnabled;
   long mMaxCacheSize = 33554432L;
   public int mMaxRequestInterval = 48;
   public int mMinRequestInterval = 24;
   int mNetworkTypePolicy = 30;
   IPersistentSecretKey mPersistentSecretKey;
   boolean mRNAutoTrackEnabled;
   public String mRemoteConfigUrl;
   public SSLSocketFactory mSSLSocketFactory;
   String mServerUrl;
   boolean mTrackScreenOrientationEnabled;
   boolean mVisualizedConfirmDialogEnabled;
   boolean mVisualizedEnabled;
}
