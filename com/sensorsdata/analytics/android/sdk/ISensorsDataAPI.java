package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.deeplink.SensorsDataDeepLinkCallback;
import com.sensorsdata.analytics.android.sdk.internal.api.IFragmentAPI;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public interface ISensorsDataAPI extends IFragmentAPI {
   void addHeatMapActivities(List<Class<?>> var1);

   void addHeatMapActivity(Class<?> var1);

   void addVisualizedAutoTrackActivities(List<Class<?>> var1);

   void addVisualizedAutoTrackActivity(Class<?> var1);

   void clearGPSLocation();

   void clearLastScreenUrl();

   void clearReferrerWhenAppEnd();

   void clearSuperProperties();

   void clearTrackTimer();

   void deleteAll();

   void disableAutoTrack(SensorsDataAPI.AutoTrackEventType var1);

   void disableAutoTrack(List<SensorsDataAPI.AutoTrackEventType> var1);

   void enableAppHeatMapConfirmDialog(boolean var1);

   @Deprecated
   void enableAutoTrack();

   void enableAutoTrack(List<SensorsDataAPI.AutoTrackEventType> var1);

   void enableDataCollect();

   void enableHeatMap();

   void enableLog(boolean var1);

   void enableNetworkRequest(boolean var1);

   void enableReactNativeAutoTrack();

   void enableTrackScreenOrientation(boolean var1);

   void enableVisualizedAutoTrack();

   void enableVisualizedAutoTrackConfirmDialog(boolean var1);

   void flush();

   void flushSync();

   String getAnonymousId();

   String getCookie(boolean var1);

   String getDistinctId();

   int getFlushBulkSize();

   int getFlushInterval();

   List<Class> getIgnoredViewTypeList();

   JSONObject getLastScreenTrackProperties();

   String getLastScreenUrl();

   String getLoginId();

   String getMainProcessName();

   long getMaxCacheSize();

   JSONObject getPresetProperties();

   String getScreenOrientation();

   String getServerUrl();

   int getSessionIntervalTime();

   JSONObject getSuperProperties();

   void identify(String var1);

   void ignoreAutoTrackActivities(List<Class<?>> var1);

   void ignoreAutoTrackActivity(Class<?> var1);

   @Deprecated
   void ignoreAutoTrackEventType(SensorsDataAPI.AutoTrackEventType var1);

   @Deprecated
   void ignoreAutoTrackEventType(List<SensorsDataAPI.AutoTrackEventType> var1);

   void ignoreView(View var1);

   void ignoreView(View var1, boolean var2);

   void ignoreViewType(Class var1);

   boolean isActivityAutoTrackAppClickIgnored(Class<?> var1);

   boolean isActivityAutoTrackAppViewScreenIgnored(Class<?> var1);

   boolean isAutoTrackEnabled();

   boolean isAutoTrackEventTypeIgnored(int var1);

   boolean isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType var1);

   boolean isDebugMode();

   boolean isHeatMapActivity(Class<?> var1);

   boolean isHeatMapEnabled();

   boolean isNetworkRequestEnable();

   boolean isReactNativeAutoTrackEnabled();

   boolean isVisualizedAutoTrackActivity(Class<?> var1);

   boolean isVisualizedAutoTrackEnabled();

   void itemDelete(String var1, String var2);

   void itemSet(String var1, String var2, JSONObject var3);

   void login(String var1);

   void login(String var1, JSONObject var2);

   void logout();

   void profileAppend(String var1, String var2);

   void profileAppend(String var1, Set<String> var2);

   void profileDelete();

   void profileIncrement(String var1, Number var2);

   void profileIncrement(Map<String, ? extends Number> var1);

   void profilePushId(String var1, String var2);

   void profileSet(String var1, Object var2);

   void profileSet(JSONObject var1);

   void profileSetOnce(String var1, Object var2);

   void profileSetOnce(JSONObject var1);

   void profileUnset(String var1);

   void profileUnsetPushId(String var1);

   void registerDynamicSuperProperties(SensorsDataDynamicSuperProperties var1);

   void registerSuperProperties(JSONObject var1);

   void removeTimer(String var1);

   @Deprecated
   void resetAnonymousId();

   void resumeAutoTrackActivities(List<Class<?>> var1);

   void resumeAutoTrackActivity(Class<?> var1);

   void resumeTrackScreenOrientation();

   void setCookie(String var1, boolean var2);

   void setDeepLinkCallback(SensorsDataDeepLinkCallback var1);

   void setFlushBulkSize(int var1);

   void setFlushInterval(int var1);

   void setFlushNetworkPolicy(int var1);

   void setGPSLocation(double var1, double var3);

   void setMaxCacheSize(long var1);

   void setServerUrl(String var1);

   void setServerUrl(String var1, boolean var2);

   void setSessionIntervalTime(int var1);

   void setTrackEventCallBack(SensorsDataTrackEventCallBack var1);

   void setViewActivity(View var1, Activity var2);

   void setViewFragmentName(View var1, String var2);

   void setViewID(Dialog var1, String var2);

   void setViewID(View var1, String var2);

   void setViewID(Object var1, String var2);

   void setViewProperties(View var1, JSONObject var2);

   @Deprecated
   void showUpWebView(WebView var1, JSONObject var2, boolean var3, boolean var4);

   void showUpWebView(WebView var1, boolean var2);

   @Deprecated
   void showUpWebView(WebView var1, boolean var2, JSONObject var3);

   void showUpWebView(WebView var1, boolean var2, boolean var3);

   void showUpX5WebView(Object var1);

   @Deprecated
   void showUpX5WebView(Object var1, JSONObject var2, boolean var3, boolean var4);

   void showUpX5WebView(Object var1, boolean var2);

   void startTrackThread();

   void stopTrackScreenOrientation();

   void stopTrackThread();

   void track(String var1);

   void track(String var1, JSONObject var2);

   void trackAppCrash();

   void trackAppInstall();

   void trackAppInstall(JSONObject var1);

   void trackAppInstall(JSONObject var1, boolean var2);

   void trackChannelEvent(String var1);

   void trackChannelEvent(String var1, JSONObject var2);

   void trackEventFromH5(String var1);

   void trackEventFromH5(String var1, boolean var2);

   void trackInstallation(String var1);

   void trackInstallation(String var1, JSONObject var2);

   void trackInstallation(String var1, JSONObject var2, boolean var3);

   @Deprecated
   void trackSignUp(String var1);

   @Deprecated
   void trackSignUp(String var1, JSONObject var2);

   @Deprecated
   void trackTimer(String var1);

   @Deprecated
   void trackTimer(String var1, TimeUnit var2);

   void trackTimerBegin(String var1);

   void trackTimerBegin(String var1, TimeUnit var2);

   void trackTimerEnd(String var1);

   void trackTimerEnd(String var1, JSONObject var2);

   void trackTimerPause(String var1);

   void trackTimerResume(String var1);

   String trackTimerStart(String var1);

   void trackViewAppClick(View var1);

   void trackViewAppClick(View var1, JSONObject var2);

   void trackViewScreen(Activity var1);

   void trackViewScreen(Object var1);

   void trackViewScreen(String var1, JSONObject var2);

   void unregisterSuperProperty(String var1);
}
