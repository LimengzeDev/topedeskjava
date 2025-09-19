package com.tpln.webview.builder;

import com.tpln.core.base.constants.ConstantsKt;
import java.io.Serializable;
import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u001f\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u000f\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\u0002\u0010\u0004J\u0006\u00106\u001a\u000207R\u0012\u0010\u0005\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\t\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\r\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u000f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0010\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0011\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0014\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0015\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0017\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0018\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0019\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001a\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001b\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001c\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001d\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001e\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u001f\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010 \u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010!\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\"\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010#\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010$\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010%\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010&\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010'\u001a\u00020\u00068\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010(\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u0010)\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010*\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0002\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010+\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010,\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0016\u0010-\u001a\u0004\u0018\u00010.8\u0006@\u0006X\u0087\u000e¢\u0006\u0004\n\u0002\u0010/R\u0014\u00100\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00101\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0014\u00102\u001a\u0004\u0018\u0001038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00104\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u00105\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u00068"},
   d2 = {"Lcom/tpln/webview/builder/WebBuilder;", "Ljava/io/Serializable;", "url", "", "(Ljava/lang/String;)V", "backgroundColor", "", "cache", "", "cacheDirPath", "cacheMode", "displayZoomControls", "ebookId", "ebookWebUploadReadInfoTimeInterval", "", "enableCocosVideo", "enableEBookWebLeavePageUploadReadInfo", "enableEBookWebUploadReadInfo", "enableMonitorSysHome", "fileCache", "gotoPay", "gotoReg", "gson", "hardware", "hideSystemUI", "isAuthorization", "isBlockLongClick", "isClearCache", "isFileAccess", "isJavaScriptCanOpenWindowsAutomatically", "isKeepScreenOn", "isSaveFormData", "isSupportEyeProtection", "javascriptInterfaceName", "keepScreenOn", "layoutId", "loadWithOverviewMode", "mediaPlaybackRequiresUserGesture", "progressWebChromeClient", "screenOrientation", "soundDialog", "title", "titleBar", "useWideViewPort", "volumeListener", "volumeMultiple", "", "Ljava/lang/Double;", "volumeTooLowTip", "webNetCache", "webType", "Lcom/tpln/webview/builder/WebType;", "wifi", "windowFocusChanged", "build", "Lcom/tpln/webview/builder/WebSetting;", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class WebBuilder implements Serializable {
   public int backgroundColor;
   public boolean cache;
   public String cacheDirPath;
   public int cacheMode;
   public boolean displayZoomControls;
   public String ebookId;
   public long ebookWebUploadReadInfoTimeInterval;
   public boolean enableCocosVideo;
   public boolean enableEBookWebLeavePageUploadReadInfo;
   public boolean enableEBookWebUploadReadInfo;
   public boolean enableMonitorSysHome;
   public boolean fileCache;
   public boolean gotoPay;
   public boolean gotoReg;
   public String gson;
   public boolean hardware;
   public boolean hideSystemUI;
   public boolean isAuthorization;
   public boolean isBlockLongClick;
   public boolean isClearCache;
   public boolean isFileAccess;
   public boolean isJavaScriptCanOpenWindowsAutomatically;
   public boolean isKeepScreenOn;
   public boolean isSaveFormData;
   public boolean isSupportEyeProtection;
   public String javascriptInterfaceName;
   public boolean keepScreenOn;
   public int layoutId;
   public boolean loadWithOverviewMode;
   public boolean mediaPlaybackRequiresUserGesture;
   public boolean progressWebChromeClient;
   public int screenOrientation;
   public boolean soundDialog;
   public String title;
   public boolean titleBar;
   public final String url;
   public boolean useWideViewPort;
   public boolean volumeListener;
   public Double volumeMultiple;
   public String volumeTooLowTip;
   public boolean webNetCache;
   public WebType webType;
   public boolean wifi;
   public boolean windowFocusChanged;

   public WebBuilder(String var1) {
      this.url = var1;
      this.webType = WebType.WEB;
      StringBuilder var2 = new StringBuilder();
      var2.append(ConstantsKt.getEnvPath());
      var2.append("webview/games/");
      this.cacheDirPath = var2.toString();
      this.useWideViewPort = true;
      this.isSupportEyeProtection = true;
      this.mediaPlaybackRequiresUserGesture = true;
      this.loadWithOverviewMode = true;
      this.isJavaScriptCanOpenWindowsAutomatically = true;
      this.isBlockLongClick = true;
      this.ebookWebUploadReadInfoTimeInterval = 1000L;
      this.ebookId = "";
   }

   public final WebSetting build() {
      return new WebSetting(this);
   }
}
