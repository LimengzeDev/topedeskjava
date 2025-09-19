package com.tpln.webview.builder;

import android.text.TextUtils;
import java.io.Serializable;

public class WebSetting implements Serializable {
   private int backgroundColor = -1;
   private boolean cache = false;
   private String cacheDirPath;
   private int cacheMode;
   private boolean displayZoomControls = false;
   private String ebookId = "";
   private Long ebookWebUploadReadInfoTimeInterval = 1000L;
   private boolean enableCocosVideo = false;
   private boolean enableEBookWebLeavePageUploadReadInfo = false;
   private boolean enableEBookWebUploadReadInfo = false;
   private boolean enableMonitorSysHome = false;
   private boolean fileCache = false;
   private boolean gotoPay = false;
   private boolean gotoReg = false;
   private String gson;
   private boolean hardware = false;
   private boolean hideSystemUI = false;
   private boolean isAuthorization = false;
   private boolean isBlockLongClick = true;
   private boolean isClearCache = true;
   private boolean isFileAccess = false;
   private boolean isJavaScriptCanOpenWindowsAutomatically = true;
   private boolean isKeepScreenOn = false;
   private boolean isSaveFormData = false;
   private boolean isSupportEyeProtection = true;
   private String javascriptInterfaceName;
   private boolean keepScreenOn = false;
   private int layoutId = 0;
   private boolean loadWithOverviewMode = true;
   private boolean mediaPlaybackRequiresUserGesture = true;
   private boolean progressWebChromeClient = false;
   private int screenOrientation = 0;
   private boolean soundDialog = false;
   private String title;
   private boolean titleBar = false;
   private String url;
   private boolean useWideViewPort = true;
   private boolean volumeListener = false;
   private Double volumeMultiple = null;
   private String volumeTooLowTip = "";
   private boolean webNetCache = false;
   private WebType webType;
   private boolean wifi = false;
   private boolean windowFocusChanged = false;

   public WebSetting(WebBuilder var1) {
      this.url = var1.url;
      this.webType = var1.webType;
      this.gson = var1.gson;
      this.cache = var1.cache;
      this.fileCache = var1.fileCache;
      this.cacheMode = var1.cacheMode;
      this.keepScreenOn = var1.keepScreenOn;
      this.volumeListener = var1.volumeListener;
      this.hideSystemUI = var1.hideSystemUI;
      this.progressWebChromeClient = var1.progressWebChromeClient;
      this.soundDialog = var1.soundDialog;
      this.gotoPay = var1.gotoPay;
      this.gotoReg = var1.gotoReg;
      this.cacheDirPath = var1.cacheDirPath;
      this.windowFocusChanged = var1.windowFocusChanged;
      this.webNetCache = var1.webNetCache;
      this.layoutId = var1.layoutId;
      this.title = var1.title;
      this.titleBar = var1.titleBar;
      this.hardware = var1.hardware;
      this.backgroundColor = var1.backgroundColor;
      this.screenOrientation = var1.screenOrientation;
      this.displayZoomControls = var1.displayZoomControls;
      this.useWideViewPort = var1.useWideViewPort;
      this.isSupportEyeProtection = var1.isSupportEyeProtection;
      this.mediaPlaybackRequiresUserGesture = var1.mediaPlaybackRequiresUserGesture;
      this.loadWithOverviewMode = var1.loadWithOverviewMode;
      this.isClearCache = var1.isClearCache;
      this.isSaveFormData = var1.isSaveFormData;
      this.isJavaScriptCanOpenWindowsAutomatically = var1.isJavaScriptCanOpenWindowsAutomatically;
      this.isKeepScreenOn = var1.isKeepScreenOn;
      this.isAuthorization = var1.isAuthorization;
      this.isBlockLongClick = var1.isBlockLongClick;
      this.isFileAccess = var1.isFileAccess;
      this.javascriptInterfaceName = var1.javascriptInterfaceName;
      this.volumeTooLowTip = var1.volumeTooLowTip;
      this.volumeMultiple = var1.volumeMultiple;
      this.enableEBookWebLeavePageUploadReadInfo = var1.enableEBookWebLeavePageUploadReadInfo;
      this.enableEBookWebUploadReadInfo = var1.enableEBookWebUploadReadInfo;
      this.ebookWebUploadReadInfoTimeInterval = var1.ebookWebUploadReadInfoTimeInterval;
      this.ebookId = var1.ebookId;
      this.enableCocosVideo = var1.enableCocosVideo;
      this.enableMonitorSysHome = var1.enableMonitorSysHome;
   }

   public int getBackgroundColor() {
      return this.backgroundColor;
   }

   public String getCacheDirPath() {
      return this.cacheDirPath;
   }

   public int getCacheMode() {
      return this.cacheMode;
   }

   public String getEbookId() {
      return this.ebookId;
   }

   public Long getEbookWebUploadReadInfoTimeInterval() {
      return this.ebookWebUploadReadInfoTimeInterval;
   }

   public String getGson() {
      return this.gson;
   }

   public String getJavascriptInterfaceName() {
      return this.javascriptInterfaceName;
   }

   public int getLayoutId() {
      return this.layoutId;
   }

   public int getScreenOrientation() {
      return this.screenOrientation;
   }

   public String getTitle() {
      return this.title;
   }

   public String getUrl() {
      if (TextUtils.isEmpty(this.url)) {
         this.url = ":about:blank";
      }

      return this.url;
   }

   public double getVolumeMultiple() {
      return this.volumeMultiple;
   }

   public String getVolumeTooLowTip() {
      return this.volumeTooLowTip;
   }

   public WebType getWebType() {
      return this.webType;
   }

   public boolean isAuthorization() {
      return this.isAuthorization;
   }

   public boolean isBlockLongClick() {
      return this.isBlockLongClick;
   }

   public boolean isCache() {
      return this.cache;
   }

   public boolean isClearCache() {
      return this.isClearCache;
   }

   public boolean isDisplayZoomControls() {
      return this.displayZoomControls;
   }

   public boolean isEnableCocosVideo() {
      return this.enableCocosVideo;
   }

   public boolean isEnableEBookWebLeavePageUploadReadInfo() {
      return this.enableEBookWebLeavePageUploadReadInfo;
   }

   public boolean isEnableEBookWebUploadReadInfo() {
      return this.enableEBookWebUploadReadInfo;
   }

   public boolean isEnableMonitorSysHome() {
      return this.enableMonitorSysHome;
   }

   public boolean isFileAccess() {
      return this.isFileAccess;
   }

   public boolean isFileCache() {
      return this.fileCache;
   }

   public boolean isGotoPay() {
      return this.gotoPay;
   }

   public boolean isGotoReg() {
      return this.gotoReg;
   }

   public boolean isHardware() {
      return this.hardware;
   }

   public boolean isHideSystemUI() {
      return this.hideSystemUI;
   }

   public boolean isJavaScriptCanOpenWindowsAutomatically() {
      return this.isJavaScriptCanOpenWindowsAutomatically;
   }

   public boolean isKeepScreenOn() {
      return this.keepScreenOn;
   }

   public boolean isLoadWithOverviewMode() {
      return this.loadWithOverviewMode;
   }

   public boolean isMediaPlaybackRequiresUserGesture() {
      return this.mediaPlaybackRequiresUserGesture;
   }

   public boolean isProgressWebChromeClient() {
      return this.progressWebChromeClient;
   }

   public boolean isSaveFormData() {
      return this.isSaveFormData;
   }

   public boolean isSoundDialog() {
      return this.soundDialog;
   }

   public boolean isSupportEyeProtection() {
      return this.isSupportEyeProtection;
   }

   public boolean isTitleBar() {
      return this.titleBar;
   }

   public boolean isUseWideViewPort() {
      return this.useWideViewPort;
   }

   public boolean isVolumeListener() {
      return this.volumeListener;
   }

   public boolean isWebNetCache() {
      return this.webNetCache;
   }

   public boolean isWifi() {
      return this.wifi;
   }

   public boolean isWindowFocusChanged() {
      return this.windowFocusChanged;
   }

   public void keepScreenOn(boolean var1) {
      this.keepScreenOn = var1;
   }

   public void setAuthorization(boolean var1) {
      this.isAuthorization = var1;
   }

   public void setBackgroundColor(int var1) {
      this.backgroundColor = var1;
   }

   public void setBlockLongClick(boolean var1) {
      this.isBlockLongClick = var1;
   }

   public void setCache(boolean var1) {
      this.cache = var1;
   }

   public void setCacheDirPath(String var1) {
      this.cacheDirPath = var1;
   }

   public void setCacheMode(int var1) {
      this.cacheMode = var1;
   }

   public void setClearCache(boolean var1) {
      this.isClearCache = var1;
   }

   public void setDisplayZoomControls(boolean var1) {
      this.displayZoomControls = var1;
   }

   public void setEnableCocosVideo(boolean var1) {
      this.enableCocosVideo = var1;
   }

   public void setEnableMonitorSysHome(boolean var1) {
      this.enableMonitorSysHome = var1;
   }

   public void setFileAccess(boolean var1) {
      this.isFileAccess = var1;
   }

   public void setGotoPay(boolean var1) {
      this.gotoPay = var1;
   }

   public void setGotoReg(boolean var1) {
      this.gotoReg = var1;
   }

   public void setGson(String var1) {
      this.gson = var1;
   }

   public void setHardware(boolean var1) {
      this.hardware = var1;
   }

   public void setHideSystemUI(boolean var1) {
      this.hideSystemUI = var1;
   }

   public void setJavaScriptCanOpenWindowsAutomatically(boolean var1) {
      this.isJavaScriptCanOpenWindowsAutomatically = var1;
   }

   public void setJavascriptInterfaceName(String var1) {
      this.javascriptInterfaceName = var1;
   }

   public void setKeepScreenOn(boolean var1) {
      this.keepScreenOn = var1;
   }

   public void setLayoutId(int var1) {
      this.layoutId = var1;
   }

   public void setLoadWithOverviewMode(boolean var1) {
      this.loadWithOverviewMode = var1;
   }

   public void setMediaPlaybackRequiresUserGesture(boolean var1) {
      this.mediaPlaybackRequiresUserGesture = var1;
   }

   public void setProgressWebChromeClient(boolean var1) {
      this.progressWebChromeClient = var1;
   }

   public void setSaveFormData(boolean var1) {
      this.isSaveFormData = var1;
   }

   public void setScreenOrientation(int var1) {
      this.screenOrientation = var1;
   }

   public void setSoundDialog(boolean var1) {
      this.soundDialog = var1;
   }

   public void setSupportEyeProtection(boolean var1) {
      this.isSupportEyeProtection = var1;
   }

   public void setTitle(String var1) {
      this.title = var1;
   }

   public void setTitleBar(boolean var1) {
      this.titleBar = var1;
   }

   public void setUrl(String var1) {
      this.url = var1;
   }

   public void setUseWideViewPort(boolean var1) {
      this.useWideViewPort = var1;
   }

   public void setVolumeListener(boolean var1) {
      this.volumeListener = var1;
   }

   public void setVolumeMultiple(double var1) {
      this.volumeMultiple = var1;
   }

   public void setVolumeTooLowTip(String var1) {
      this.volumeTooLowTip = var1;
   }

   public void setWebNetCache(boolean var1) {
      this.webNetCache = var1;
   }

   public void setWebType(WebType var1) {
      this.webType = var1;
   }

   public void setWifi(boolean var1) {
      this.wifi = var1;
   }

   public void setWindowFocusChanged(boolean var1) {
      this.windowFocusChanged = var1;
   }
}
