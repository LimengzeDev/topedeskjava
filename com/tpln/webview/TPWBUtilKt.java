package com.tpln.webview;

import android.text.TextUtils;
import android.webkit.CookieManager;
import com.tpln.core.base.constants.ConstantsKt;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000\u001a\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\u001a\u0010\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0001H\u0002\u001a\u0010\u0010\u0010\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001\u001a\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0006\u0010\u0013\u001a\u00020\u0001\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000\"\u000e\u0010\u0003\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0005\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0006\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u0007\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\b\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\t\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\n\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\u000b\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000\"\u000e\u0010\f\u001a\u00020\u0001X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0014"},
   d2 = {"BLANK", "", "CUSTOM_URL", "ENGKK", "FILE_SUFFIX", "IENG365", "IENGLISH_CN", "IPEIYINLA", "JSCRIPT", "RELEASE", "RELEASE_SEA", "SOBOT", "VIPWEBCHAT", "checkCustomUrl", "", "url", "checkUrlLegality", "clearCookie", "", "getAVPreloadRootPath", "webview_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPWBUtilKt {
   private static final String BLANK = "about:blank";
   private static final String CUSTOM_URL = AppManagerKt.getMetaDataByString("WEBVIEW_WHITELIST");
   private static final String ENGKK = "engkk.com";
   private static final String FILE_SUFFIX = "file:///";
   private static final String IENG365 = "ieng365.com";
   private static final String IENGLISH_CN = "ienglish.cn";
   private static final String IPEIYINLA = "ipeiyinla.com";
   private static final String JSCRIPT = "javascript:";
   private static final String RELEASE = "tope365.com";
   private static final String RELEASE_SEA = "toplearning.com";
   private static final String SOBOT = "sobot.com";
   private static final String VIPWEBCHAT = "vipwebchat6303";

   private static final boolean checkCustomUrl(String var0) {
      if (!TPSKV.INSTANCE.getH5Intercept()) {
         return true;
      } else {
         String var3 = CUSTOM_URL;
         boolean var2 = TextUtils.isEmpty((CharSequence)var3);
         boolean var1 = false;
         if (!var2) {
            Iterator var5 = ((Iterable)StringsKt.split$default((CharSequence)var3, new String[]{"|"}, false, 0, 6, (Object)null)).iterator();
            var1 = false;

            while(var5.hasNext()) {
               CharSequence var4 = (CharSequence)((String)var5.next());
               if (!TextUtils.isEmpty(var4) && StringsKt.contains$default((CharSequence)var0, var4, false, 2, (Object)null)) {
                  var1 = true;
               }
            }
         }

         return var1;
      }
   }

   public static final boolean checkUrlLegality(String var0) {
      boolean var1 = AppManagerKt.getDebugConfig();
      boolean var2 = true;
      if (var1) {
         var1 = var2;
      } else {
         CharSequence var3 = (CharSequence)var0;
         if (TextUtils.isEmpty(var3)) {
            return false;
         }

         Intrinsics.checkNotNull(var0);
         var1 = var2;
         if (!StringsKt.contains$default(var3, (CharSequence)RELEASE, false, 2, (Object)null)) {
            String var4 = BLANK;
            var1 = var2;
            if (!StringsKt.contains$default(var3, (CharSequence)var4, false, 2, (Object)null)) {
               var1 = var2;
               if (!StringsKt.contains$default(var3, (CharSequence)SOBOT, false, 2, (Object)null)) {
                  var1 = var2;
                  if (!StringsKt.contains$default(var3, (CharSequence)IENG365, false, 2, (Object)null)) {
                     var1 = var2;
                     if (!StringsKt.contains$default(var3, (CharSequence)ENGKK, false, 2, (Object)null)) {
                        var1 = var2;
                        if (!StringsKt.contains$default(var3, (CharSequence)VIPWEBCHAT, false, 2, (Object)null)) {
                           var1 = var2;
                           if (!StringsKt.contains$default(var3, (CharSequence)FILE_SUFFIX, false, 2, (Object)null)) {
                              var1 = var2;
                              if (!StringsKt.contains$default(var3, (CharSequence)JSCRIPT, false, 2, (Object)null)) {
                                 var1 = var2;
                                 if (!StringsKt.contains$default(var3, (CharSequence)var4, false, 2, (Object)null)) {
                                    var1 = var2;
                                    if (!StringsKt.contains$default(var3, (CharSequence)IPEIYINLA, false, 2, (Object)null)) {
                                       var1 = var2;
                                       if (!StringsKt.contains$default(var3, (CharSequence)RELEASE_SEA, false, 2, (Object)null)) {
                                          var1 = var2;
                                          if (!StringsKt.contains$default(var3, (CharSequence)IENGLISH_CN, false, 2, (Object)null)) {
                                             if (checkCustomUrl(var0)) {
                                                var1 = var2;
                                             } else {
                                                var1 = false;
                                             }
                                          }
                                       }
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   public static final void clearCookie() {
      CookieManager var0 = CookieManager.getInstance();
      if (var0 != null) {
         var0.removeSessionCookie();
         var0.removeAllCookie();
      }

   }

   public static final String getAVPreloadRootPath() {
      StringBuilder var0;
      String var1;
      if (!AppManagerKt.isIEnglish() && !AppManagerKt.isInternationChannel()) {
         if (AppManagerKt.isIChinese()) {
            var0 = new StringBuilder();
            var0.append(ConstantsKt.getEnvPath());
            var0.append("readwin/cache/video/localPreloadRes/");
            var1 = var0.toString();
         } else if (AppManagerKt.isITextWins()) {
            var0 = new StringBuilder();
            var0.append(ConstantsKt.getEnvPath());
            var0.append("textwins/cache/video/localPreloadRes/");
            var1 = var0.toString();
         } else if (AppManagerKt.isFrenchChannel()) {
            var0 = new StringBuilder();
            var0.append(ConstantsKt.getEnvPath());
            var0.append("french/cache/video/localPreloadRes/");
            var1 = var0.toString();
         } else {
            var0 = new StringBuilder();
            var0.append(ConstantsKt.getEnvPath());
            var0.append("readapp/cache/video/localPreloadRes/");
            var1 = var0.toString();
         }
      } else {
         var0 = new StringBuilder();
         var0.append(ConstantsKt.getEnvPath());
         var0.append("readapp/cache/video/localPreloadRes/");
         var1 = var0.toString();
      }

      return var1;
   }
}
