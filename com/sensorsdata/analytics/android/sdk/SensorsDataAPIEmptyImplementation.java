package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.Dialog;
import android.view.View;
import android.webkit.WebView;
import com.sensorsdata.analytics.android.sdk.deeplink.SensorsDataDeepLinkCallback;
import com.sensorsdata.analytics.android.sdk.listener.SAJSListener;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import org.json.JSONObject;

public class SensorsDataAPIEmptyImplementation extends SensorsDataAPI {
   SensorsDataAPIEmptyImplementation() {
   }

   public void addHeatMapActivities(List<Class<?>> var1) {
   }

   public void addHeatMapActivity(Class<?> var1) {
   }

   public void addSAJSListener(SAJSListener var1) {
   }

   public void addVisualizedAutoTrackActivities(List<Class<?>> var1) {
   }

   public void addVisualizedAutoTrackActivity(Class<?> var1) {
   }

   void appBecomeActive() {
   }

   void appEnterBackground() {
   }

   public void clearGPSLocation() {
   }

   public void clearLastScreenUrl() {
   }

   public void clearReferrerWhenAppEnd() {
   }

   public void clearSuperProperties() {
   }

   public void clearTrackTimer() {
   }

   public void deleteAll() {
   }

   public void disableAutoTrack(SensorsDataAPI.AutoTrackEventType var1) {
   }

   public void disableAutoTrack(List<SensorsDataAPI.AutoTrackEventType> var1) {
   }

   public void enableAppHeatMapConfirmDialog(boolean var1) {
   }

   @Deprecated
   public void enableAutoTrack() {
   }

   void enableAutoTrack(int var1) {
   }

   public void enableAutoTrack(List<SensorsDataAPI.AutoTrackEventType> var1) {
   }

   public void enableAutoTrackFragment(Class<?> var1) {
   }

   public void enableAutoTrackFragments(List<Class<?>> var1) {
   }

   public void enableDataCollect() {
   }

   public void enableHeatMap() {
   }

   public void enableLog(boolean var1) {
   }

   public void enableNetworkRequest(boolean var1) {
   }

   public void enableReactNativeAutoTrack() {
   }

   public void enableTrackScreenOrientation(boolean var1) {
   }

   public void enableVisualizedAutoTrack() {
   }

   public void enableVisualizedAutoTrackConfirmDialog(boolean var1) {
   }

   public void flush() {
   }

   public void flushSync() {
   }

   public String getAnonymousId() {
      return null;
   }

   public String getCookie(boolean var1) {
      return null;
   }

   public String getDistinctId() {
      return null;
   }

   public int getFlushBulkSize() {
      return 100;
   }

   public int getFlushInterval() {
      return 15000;
   }

   public List<Class> getIgnoredViewTypeList() {
      return new ArrayList();
   }

   public JSONObject getLastScreenTrackProperties() {
      return new JSONObject();
   }

   public String getLastScreenUrl() {
      return null;
   }

   public String getLoginId() {
      return null;
   }

   public String getMainProcessName() {
      return "";
   }

   public long getMaxCacheSize() {
      return 33554432L;
   }

   public JSONObject getPresetProperties() {
      return new JSONObject();
   }

   public String getServerUrl() {
      return null;
   }

   public int getSessionIntervalTime() {
      return 30000;
   }

   public JSONObject getSuperProperties() {
      return new JSONObject();
   }

   public void identify(String var1) {
   }

   public void ignoreAutoTrackActivities(List<Class<?>> var1) {
   }

   public void ignoreAutoTrackActivity(Class<?> var1) {
   }

   @Deprecated
   public void ignoreAutoTrackEventType(SensorsDataAPI.AutoTrackEventType var1) {
   }

   @Deprecated
   public void ignoreAutoTrackEventType(List<SensorsDataAPI.AutoTrackEventType> var1) {
   }

   public void ignoreAutoTrackFragment(Class<?> var1) {
   }

   public void ignoreAutoTrackFragments(List<Class<?>> var1) {
   }

   public void ignoreView(View var1) {
   }

   public void ignoreView(View var1, boolean var2) {
   }

   public void ignoreViewType(Class var1) {
   }

   public boolean isActivityAutoTrackAppClickIgnored(Class<?> var1) {
      return true;
   }

   public boolean isActivityAutoTrackAppViewScreenIgnored(Class<?> var1) {
      return true;
   }

   public boolean isAppHeatMapConfirmDialogEnabled() {
      return true;
   }

   public boolean isAutoTrackEnabled() {
      return false;
   }

   public boolean isAutoTrackEventTypeIgnored(int var1) {
      return true;
   }

   public boolean isAutoTrackEventTypeIgnored(SensorsDataAPI.AutoTrackEventType var1) {
      return true;
   }

   public boolean isDebugMode() {
      return false;
   }

   public boolean isFragmentAutoTrackAppViewScreen(Class<?> var1) {
      return false;
   }

   public boolean isHeatMapActivity(Class<?> var1) {
      return false;
   }

   public boolean isHeatMapEnabled() {
      return false;
   }

   public boolean isReactNativeAutoTrackEnabled() {
      return false;
   }

   public boolean isTrackFragmentAppViewScreenEnabled() {
      return false;
   }

   public boolean isVisualizedAutoTrackActivity(Class<?> var1) {
      return false;
   }

   public boolean isVisualizedAutoTrackConfirmDialogEnabled() {
      return false;
   }

   public boolean isVisualizedAutoTrackEnabled() {
      return false;
   }

   public void itemDelete(String var1, String var2) {
   }

   public void itemSet(String var1, String var2, JSONObject var3) {
   }

   public void login(String var1) {
   }

   public void login(String var1, JSONObject var2) {
   }

   public void logout() {
   }

   public void profileAppend(String var1, String var2) {
   }

   public void profileAppend(String var1, Set<String> var2) {
   }

   public void profileDelete() {
   }

   public void profileIncrement(String var1, Number var2) {
   }

   public void profileIncrement(Map<String, ? extends Number> var1) {
   }

   public void profilePushId(String var1, String var2) {
   }

   public void profileSet(String var1, Object var2) {
   }

   public void profileSet(JSONObject var1) {
   }

   public void profileSetOnce(String var1, Object var2) {
   }

   public void profileSetOnce(JSONObject var1) {
   }

   public void profileUnset(String var1) {
   }

   public void profileUnsetPushId(String var1) {
   }

   public void registerDynamicSuperProperties(SensorsDataDynamicSuperProperties var1) {
   }

   public void registerSuperProperties(JSONObject var1) {
   }

   public void removeTimer(String var1) {
      super.removeTimer(var1);
   }

   public void resetAnonymousId() {
   }

   public void resumeAutoTrackActivities(List<Class<?>> var1) {
   }

   public void resumeAutoTrackActivity(Class<?> var1) {
   }

   public void resumeIgnoredAutoTrackFragment(Class<?> var1) {
   }

   public void resumeIgnoredAutoTrackFragments(List<Class<?>> var1) {
   }

   public void resumeTrackScreenOrientation() {
   }

   public void setCookie(String var1, boolean var2) {
   }

   public void setDebugMode(SensorsDataAPI.DebugMode var1) {
   }

   public void setDeepLinkCallback(SensorsDataDeepLinkCallback var1) {
   }

   public void setFlushBulkSize(int var1) {
   }

   public void setFlushInterval(int var1) {
   }

   public void setFlushNetworkPolicy(int var1) {
   }

   public void setGPSLocation(double var1, double var3) {
   }

   public void setMaxCacheSize(long var1) {
   }

   public void setServerUrl(String var1) {
   }

   public void setServerUrl(String var1, boolean var2) {
   }

   public void setSessionIntervalTime(int var1) {
   }

   public void setTrackEventCallBack(SensorsDataTrackEventCallBack var1) {
   }

   public void setViewActivity(View var1, Activity var2) {
   }

   public void setViewFragmentName(View var1, String var2) {
   }

   public void setViewID(Dialog var1, String var2) {
   }

   public void setViewID(View var1, String var2) {
   }

   public void setViewID(Object var1, String var2) {
   }

   public void setViewProperties(View var1, JSONObject var2) {
   }

   @Deprecated
   public void showUpWebView(WebView var1, JSONObject var2, boolean var3, boolean var4) {
   }

   public void showUpWebView(WebView var1, boolean var2) {
   }

   @Deprecated
   public void showUpWebView(WebView var1, boolean var2, JSONObject var3) {
   }

   public void showUpWebView(WebView var1, boolean var2, boolean var3) {
   }

   public void showUpX5WebView(Object var1) {
   }

   @Deprecated
   public void showUpX5WebView(Object var1, JSONObject var2, boolean var3, boolean var4) {
   }

   public void showUpX5WebView(Object var1, boolean var2) {
   }

   public void startTrackThread() {
   }

   public void stopTrackScreenOrientation() {
   }

   public void stopTrackThread() {
   }

   public void track(String var1) {
   }

   public void track(String var1, JSONObject var2) {
   }

   public void trackAppCrash() {
   }

   public void trackAppInstall() {
   }

   public void trackAppInstall(JSONObject var1) {
   }

   public void trackAppInstall(JSONObject var1, boolean var2) {
   }

   public void trackChannelEvent(String var1) {
   }

   public void trackChannelEvent(String var1, JSONObject var2) {
   }

   protected void trackEvent(EventType var1, String var2, JSONObject var3, String var4) {
   }

   public void trackEventFromH5(String var1) {
   }

   public void trackEventFromH5(String var1, boolean var2) {
   }

   public void trackFragmentAppViewScreen() {
   }

   public void trackInstallation(String var1) {
   }

   public void trackInstallation(String var1, JSONObject var2) {
   }

   public void trackInstallation(String var1, JSONObject var2, boolean var3) {
   }

   public void trackInternal(String var1, JSONObject var2) {
   }

   @Deprecated
   public void trackSignUp(String var1) {
   }

   @Deprecated
   public void trackSignUp(String var1, JSONObject var2) {
   }

   @Deprecated
   public void trackTimer(String var1) {
   }

   @Deprecated
   public void trackTimer(String var1, TimeUnit var2) {
   }

   public void trackTimerBegin(String var1) {
   }

   public void trackTimerBegin(String var1, TimeUnit var2) {
   }

   public void trackTimerEnd(String var1) {
   }

   public void trackTimerEnd(String var1, JSONObject var2) {
   }

   public void trackTimerPause(String var1) {
   }

   public void trackTimerResume(String var1) {
   }

   public String trackTimerStart(String var1) {
      return "";
   }

   public void trackViewAppClick(View var1) {
   }

   public void trackViewAppClick(View var1, JSONObject var2) {
   }

   public void trackViewScreen(Activity var1) {
   }

   public void trackViewScreen(Object var1) {
   }

   public void trackViewScreen(String var1, JSONObject var2) {
   }

   public void unregisterSuperProperty(String var1) {
   }
}
