package com.tpln.webview;

import com.alibaba.android.arouter.facade.Postcard;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.utils.L;
import com.tpln.webview.builder.WebBuilder;
import com.tpln.webview.builder.WebType;
import java.io.Serializable;
import java.util.Date;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u001a\u001c\u0010\u0000\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007\u001a\u001c\u0010\u0005\u001a\u00020\u00012\b\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003H\u0007¨\u0006\u0006"},
   d2 = {"openPortraitWeb", "", "url", "", "cacheDir", "openThirdPortraitWeb", "webview_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPWebViewExtsKt {
   public static final void openPortraitWeb(String var0) {
      openPortraitWeb$default(var0, (String)null, 2, (Object)null);
   }

   public static final void openPortraitWeb(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var1, "cacheDir");
      if (var0 != null) {
         Postcard var2 = ARouter.getInstance().build("/web/portrait");
         if (!StringsKt.startsWith$default(var0, "https", false, 2, (Object)null)) {
            var0 = StringsKt.replace$default(var0, "http", "https", false, 4, (Object)null);
         }

         StringBuilder var3 = new StringBuilder();
         StringBuilder var4;
         if (StringsKt.contains$default((CharSequence)var0, (CharSequence)"?", false, 2, (Object)null)) {
            var4 = new StringBuilder();
            var4.append(var0);
            var4.append("&t=");
            var0 = var4.toString();
         } else {
            var4 = new StringBuilder();
            var4.append(var0);
            var4.append("?t=");
            var0 = var4.toString();
         }

         var3.append(var0);
         var3.append((new Date()).getTime());
         WebBuilder var6 = new WebBuilder(var3.toString());
         var6.hideSystemUI = true;
         var6.cache = true;
         var6.webNetCache = true;
         var6.cacheDirPath = var1;
         var6.hardware = true;
         var6.isSupportEyeProtection = false;
         var6.webType = WebType.WEB;
         var6.titleBar = true;
         var6.screenOrientation = 0;
         var6.keepScreenOn = true;
         var6.mediaPlaybackRequiresUserGesture = false;
         Unit var5 = Unit.INSTANCE;
         Postcard var7 = var2.withSerializable("webSettingKey", (Serializable)var6.build());
         if (var7 != null) {
            var7.navigation();
         }
      } else {
         L.el("openPortraitWeb()", "url error -> null");
      }

   }

   // $FF: synthetic method
   public static void openPortraitWeb$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         StringBuilder var4 = new StringBuilder();
         var4.append(ConstantsKt.getEnvPath());
         var4.append("webview/web/");
         var1 = var4.toString();
      }

      openPortraitWeb(var0, var1);
   }

   public static final void openThirdPortraitWeb(String var0) {
      openThirdPortraitWeb$default(var0, (String)null, 2, (Object)null);
   }

   public static final void openThirdPortraitWeb(String var0, String var1) {
      Intrinsics.checkNotNullParameter(var1, "cacheDir");
      if (var0 != null) {
         Postcard var2 = ARouter.getInstance().build("/web/portrait");
         if (!StringsKt.startsWith$default(var0, "https", false, 2, (Object)null)) {
            var0 = StringsKt.replace$default(var0, "http", "https", false, 4, (Object)null);
         }

         StringBuilder var3 = new StringBuilder();
         StringBuilder var4;
         if (StringsKt.contains$default((CharSequence)var0, (CharSequence)"?", false, 2, (Object)null)) {
            var4 = new StringBuilder();
            var4.append(var0);
            var4.append("&t=");
            var0 = var4.toString();
         } else {
            var4 = new StringBuilder();
            var4.append(var0);
            var4.append("?t=");
            var0 = var4.toString();
         }

         var3.append(var0);
         var3.append((new Date()).getTime());
         WebBuilder var6 = new WebBuilder(var3.toString());
         var6.hideSystemUI = true;
         var6.cache = true;
         var6.webNetCache = true;
         var6.cacheDirPath = var1;
         var6.hardware = true;
         var6.isSupportEyeProtection = false;
         var6.webType = WebType.WEB_OTHER;
         var6.titleBar = true;
         var6.screenOrientation = 0;
         var6.keepScreenOn = true;
         var6.mediaPlaybackRequiresUserGesture = false;
         Unit var5 = Unit.INSTANCE;
         Postcard var7 = var2.withSerializable("webSettingKey", (Serializable)var6.build());
         if (var7 != null) {
            var7.navigation();
         }
      } else {
         L.el("openPortraitWeb()", "url error -> null");
      }

   }

   // $FF: synthetic method
   public static void openThirdPortraitWeb$default(String var0, String var1, int var2, Object var3) {
      if ((var2 & 2) != 0) {
         StringBuilder var4 = new StringBuilder();
         var4.append(ConstantsKt.getEnvPath());
         var4.append("webview/web/");
         var1 = var4.toString();
      }

      openThirdPortraitWeb(var0, var1);
   }
}
