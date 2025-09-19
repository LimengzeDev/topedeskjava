package com.tpln.webview.interation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.view.ViewGroup;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.RelativeLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.base.constants.HomeFunType;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.WindowKt;
import com.tpln.core.router.provider.SmartGoHomeService;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ViewUtilsKt;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.sensors.SensorType;
import com.tpln.sensors.SensorUtilsKt;
import com.tpln.view.dialog.CommonTipsDialog;
import com.tpln.webview.R;
import com.tpln.webview.WebInteractionType;
import com.tpln.webview.listener.WebViewListener;
import java.io.Serializable;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.TimeZone;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b)\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0002\b\b\b\u0016\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\b\u0010\u001e\u001a\u00020\u001fH\u0007J\b\u0010 \u001a\u00020\u0007H\u0007J\b\u0010!\u001a\u00020\u0007H\u0007J\u0010\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020\u0007H\u0007J\b\u0010%\u001a\u00020&H\u0007J\b\u0010'\u001a\u00020\u0007H\u0007J \u0010(\u001a\u0004\u0018\u00010\u00072\b\u0010$\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010)\u001a\u0004\u0018\u00010\u0007H\u0016J\b\u0010*\u001a\u00020\u0007H\u0007J\b\u0010+\u001a\u00020\u0007H\u0007J\u0017\u0010,\u001a\u0004\u0018\u00010&2\u0006\u0010$\u001a\u00020\u0007H\u0007¢\u0006\u0002\u0010-J\u0018\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020&2\u0006\u00100\u001a\u00020#H\u0007J\b\u00101\u001a\u00020&H\u0007J\b\u00102\u001a\u00020&H\u0007J\u0010\u00103\u001a\u00020\u001f2\u0006\u00104\u001a\u00020\u0007H\u0007J\u0012\u00105\u001a\u0004\u0018\u00010\u00072\u0006\u0010$\u001a\u00020\u0007H\u0007J\b\u00106\u001a\u00020\u0007H\u0007J\b\u00107\u001a\u00020\u0007H\u0007J\b\u00108\u001a\u00020\u0007H\u0007J\b\u00109\u001a\u00020\u0007H\u0007J\n\u0010:\u001a\u0004\u0018\u00010\u0007H\u0017J\b\u0010;\u001a\u00020\u0007H\u0007J\b\u0010<\u001a\u00020\u0007H\u0007J\b\u0010=\u001a\u00020\u001fH\u0007J\u001c\u0010>\u001a\u00020#2\b\b\u0002\u0010?\u001a\u00020&2\b\b\u0002\u0010@\u001a\u00020#H\u0007J\b\u0010A\u001a\u00020#H\u0007J\b\u0010B\u001a\u00020#H\u0007J\b\u0010C\u001a\u00020#H\u0007J\b\u0010D\u001a\u00020#H\u0007J\u001c\u0010E\u001a\u00020\u001f2\b\u0010F\u001a\u0004\u0018\u00010\u00072\b\u0010G\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010H\u001a\u00020&H\u0007J\b\u0010I\u001a\u00020\u001fH\u0007J\b\u0010J\u001a\u00020\u0007H\u0007J\b\u0010K\u001a\u00020\u001fH\u0016J\b\u0010L\u001a\u00020\u001fH\u0007J\b\u0010M\u001a\u00020\u001fH\u0007J\u0010\u0010N\u001a\u00020\u001f2\u0006\u0010O\u001a\u00020PH\u0007J\u0010\u0010Q\u001a\u00020\u001f2\u0006\u0010R\u001a\u00020SH\u0004J\u0010\u0010T\u001a\u00020\u001f2\u0006\u0010U\u001a\u00020#H\u0007J\u0010\u0010V\u001a\u00020\u001f2\u0006\u0010W\u001a\u00020\u0007H\u0007J\b\u0010X\u001a\u00020\u0007H\u0007J\u001c\u0010Y\u001a\u0004\u0018\u00010\u00072\u0006\u0010Z\u001a\u00020[2\b\u0010\\\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010]\u001a\u00020\u001fH\u0017J\u0018\u0010^\u001a\u00020\u001f2\u0006\u0010_\u001a\u00020\u00072\u0006\u0010`\u001a\u00020#H\u0017J\b\u0010a\u001a\u00020\u001fH\u0007J\b\u0010b\u001a\u00020\u001fH\u0007R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0015\u001a\u0004\u0018\u00010\u00168DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018R\u001c\u0010\b\u001a\u0004\u0018\u00010\tX\u0084\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u001dR\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006c"},
   d2 = {"Lcom/tpln/webview/interation/CommonInteraction;", "", "mContext", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "json", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "getJson", "()Ljava/lang/String;", "setJson", "(Ljava/lang/String;)V", "mSmartGoHomeService", "Lcom/tpln/core/router/provider/SmartGoHomeService;", "getMSmartGoHomeService", "()Lcom/tpln/core/router/provider/SmartGoHomeService;", "mSmartGoHomeService$delegate", "Lkotlin/Lazy;", "mStatisticService", "Lcom/tpln/core/router/provider/StatisticService;", "getMStatisticService", "()Lcom/tpln/core/router/provider/StatisticService;", "mStatisticService$delegate", "getMWebViewListener", "()Lcom/tpln/webview/listener/WebViewListener;", "setMWebViewListener", "(Lcom/tpln/webview/listener/WebViewListener;)V", "closeWin", "", "countryCode", "coutryCode", "getAutoConfig", "", "key", "getChannelType", "", "getCurrentLanguage", "getDataFromGson", "default", "getDeviceType", "getGender", "getInt", "(Ljava/lang/String;)Ljava/lang/Integer;", "getNewVersion", "version", "isUpdate", "getRecommendMode", "getRegisterSource", "getSource", "html", "getString", "getStudentAge", "getStudentID", "getStudentId", "getStudentLevel", "getStudentName", "getToken", "getUserChoiceLanguage", "hideSystemUI", "isCanContinue", "type", "isDone", "isExitDialogShowing", "isFromRecommend", "isInternationChannel", "isSpecialVersionUser", "jSBindTrack", "trackCode", "content", "languageType", "loginOut", "productPower", "release", "reload", "relogin", "resize", "height", "", "runOnUiThread", "runnable", "Ljava/lang/Runnable;", "showLearnClockDialog", "showLearnClock", "showNetWorkErrorDialog", "msg", "timeZone", "timeZoneConvert", "time", "", "format", "toClose", "toNativeView", "pageId", "isCloseWebView", "toRead", "toRecommend", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class CommonInteraction {
   private String json;
   private Context mContext;
   private final Lazy mSmartGoHomeService$delegate;
   private final Lazy mStatisticService$delegate;
   private WebViewListener mWebViewListener;
   private final WebView webView;

   // $FF: synthetic method
   public static void $r8$lambda$5OrcVtNIjKDYJl_dbgg9eUPbKjk(CommonInteraction var0, float var1) {
      resize$lambda-11(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$5RrAyYUWvvN28O__AfuQEumZK_c/* $FF was: $r8$lambda$5RrAyYUWvvN28O--AfuQEumZK-c*/(CommonInteraction var0) {
      hideSystemUI$lambda-7(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$5rdS49gzSkfBSgeyIpR1bLVTwNc(boolean var0) {
      showLearnClockDialog$lambda-14(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$J9s4j810FoMurZi69ZTD5c3v9gs(CommonInteraction var0) {
      toRecommend$lambda-5(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$TSbOL6pMI_IgR6HBmCJWwjuB9E0(String var0, boolean var1, CommonInteraction var2) {
      toNativeView$lambda-15(var0, var1, var2);
   }

   // $FF: synthetic method
   public static void $r8$lambda$fvg_pJW48hlrEISvzZLq5D0OdBM/* $FF was: $r8$lambda$fvg-pJW48hlrEISvzZLq5D0OdBM*/(CommonInteraction var0, String var1) {
      getSource$lambda-9(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$ihq0R1zkMgXBDeYFT5vP4mie0Jo(CommonInteraction var0, String var1) {
      showNetWorkErrorDialog$lambda-3(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$tojkbLAu3yDt1d6ButY2DW8Np2g(CommonInteraction var0) {
      reload$lambda-0(var0);
   }

   public CommonInteraction() {
      this((Context)null, (WebView)null, (String)null, (WebViewListener)null, 15, (DefaultConstructorMarker)null);
   }

   public CommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      this.mContext = var1;
      this.webView = var2;
      this.json = var3;
      this.mWebViewListener = var4;
      this.mStatisticService$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.mSmartGoHomeService$delegate = LazyKt.lazy((Function0)null.INSTANCE);
   }

   // $FF: synthetic method
   public CommonInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 1) != 0) {
         var1 = null;
      }

      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 4) != 0) {
         var3 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   // $FF: synthetic method
   public static String getDataFromGson$default(CommonInteraction var0, String var1, String var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 2) != 0) {
            var2 = "";
         }

         return var0.getDataFromGson(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getDataFromGson");
      }
   }

   private final SmartGoHomeService getMSmartGoHomeService() {
      return (SmartGoHomeService)this.mSmartGoHomeService$delegate.getValue();
   }

   private static final void getSource$lambda_9/* $FF was: getSource$lambda-9*/(CommonInteraction var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$html");
      Context var2 = var0.mContext;
      if (var2 instanceof Activity) {
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.app.Activity");
         if (!((Activity)var2).isFinishing()) {
            CharSequence var4 = (CharSequence)var1;
            if (!StringsKt.contains$default(var4, (CharSequence)"\"code\":\"2010\"", false, 2, (Object)null)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("\"message\":\"");
               var3.append(ResourceUtils.getString(R.string.account_logged_in_on_another_device));
               var3.append('"');
               if (!StringsKt.contains$default(var4, (CharSequence)var3.toString(), false, 2, (Object)null)) {
                  return;
               }
            }

            WebViewListener var5 = var0.mWebViewListener;
            if (var5 != null) {
               var5.onPageLoadFinished(var1);
            }

            var0.loginOut();
         }
      }

   }

   private static final void hideSystemUI$lambda_7/* $FF was: hideSystemUI$lambda-7*/(CommonInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var1 = var0.mContext;
      if (var1 instanceof Activity) {
         Objects.requireNonNull(var1, "null cannot be cast to non-null type android.app.Activity");
         Activity var2 = (Activity)var1;
         if (!var2.isFinishing()) {
            WindowKt.hideSystemUI(var2.getWindow());
         }
      }

   }

   // $FF: synthetic method
   public static boolean isCanContinue$default(CommonInteraction var0, int var1, boolean var2, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 1) != 0) {
            var1 = 0;
         }

         if ((var3 & 2) != 0) {
            var2 = false;
         }

         return var0.isCanContinue(var1, var2);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: isCanContinue");
      }
   }

   private static final void reload$lambda_0/* $FF was: reload$lambda-0*/(CommonInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      if (ViewUtilsKt.interceptFastClick$default(var0, 0, 2, (Object)null)) {
         LDBus.INSTANCE.sendSpecial("web_interaction", WebInteractionType.RELOAD);
      }

   }

   private static final void resize$lambda_11/* $FF was: resize$lambda-11*/(CommonInteraction var0, float var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      WebView var2 = var0.webView;
      if (var2 != null) {
         var2.setLayoutParams((ViewGroup.LayoutParams)(new RelativeLayout.LayoutParams(var2.getResources().getDisplayMetrics().widthPixels, (int)(var1 * var2.getResources().getDisplayMetrics().density))));
      }

   }

   private static final void showLearnClockDialog$lambda_14/* $FF was: showLearnClockDialog$lambda-14*/(boolean var0) {
      ClockProvider var1 = (ClockProvider)ARouter.getInstance().navigation(ClockProvider.class);
      if (var1 != null) {
         var1.showLearnClockDialog(var0);
      }

   }

   private static final void showNetWorkErrorDialog$lambda_3/* $FF was: showNetWorkErrorDialog$lambda-3*/(CommonInteraction var0, String var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intrinsics.checkNotNullParameter(var1, "$msg");
      Context var4 = var0.mContext;
      if (var4 != null) {
         String var3 = var1;
         if (TextUtils.isEmpty((CharSequence)var1)) {
            Context var6 = var0.mContext;
            Intrinsics.checkNotNull(var6);
            var3 = var6.getResources().getString(R.string.no_net_toast);
            Intrinsics.checkNotNullExpressionValue(var3, "{\n                    mC…_toast)\n                }");
         }

         CommonTipsDialog var7 = new CommonTipsDialog(var4, true, false, false, false, false, 52, (DefaultConstructorMarker)null);
         var7.setTitles(R.string.prompt);
         var7.setDes(var3);
         int var2 = R.string.ok;
         Function0 var5 = (Function0)(new Function0<Unit>(var0) {
            final CommonInteraction this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               if (this.this$0.mContext instanceof AppCompatActivity) {
                  Context var1 = this.this$0.mContext;
                  Objects.requireNonNull(var1, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                  ((AppCompatActivity)var1).finish();
               }

            }
         });
         var7.setLeftDes(var2);
         var7.setLeftClick(var5);
         var2 = R.string.cancel;
         var5 = (Function0)null.INSTANCE;
         var7.setRightDes(var2);
         var7.setRightClick(var5);
         var7.show();
      }

   }

   private static final void toNativeView$lambda_15/* $FF was: toNativeView$lambda-15*/(String var0, boolean var1, CommonInteraction var2) {
      Intrinsics.checkNotNullParameter(var0, "$pageId");
      Intrinsics.checkNotNullParameter(var2, "this$0");
      LDBus.INSTANCE.sendSpecial("h5_open_native_page#", var0);
      if (var1) {
         var2.closeWin();
      }

   }

   private static final void toRecommend$lambda_5/* $FF was: toRecommend$lambda-5*/(CommonInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Intent var2 = new Intent();
      var2.setAction("ld_bus_key_to_change_home_fragment");
      var2.putExtra("toHome", (Serializable)HomeFunType.RECOMMEND);
      Context var1 = var0.mContext;
      if (var1 != null) {
         var1.sendBroadcast(var2);
      }

      var0.closeWin();
   }

   @JavascriptInterface
   public final void closeWin() {
      L.dl("", "");
      UtilExtsKt.todo(this.mWebViewListener, (Function0)(new Function0<Object>(this) {
         final CommonInteraction this$0;

         // $FF: synthetic method
         public static void $r8$lambda$Ob2soeXqLDTzewVKHgiwvEd4Rdw(CommonInteraction var0) {
            invoke$lambda-2$lambda-1(var0);
         }

         {
            this.this$0 = var1;
         }

         private static final void invoke$lambda_2$lambda_1/* $FF was: invoke$lambda-2$lambda-1*/(CommonInteraction var0) {
            Intrinsics.checkNotNullParameter(var0, "this$0");

            Exception var10000;
            label28: {
               boolean var10001;
               Context var4;
               try {
                  var4 = var0.mContext;
               } catch (Exception var3) {
                  var10000 = var3;
                  var10001 = false;
                  break label28;
               }

               if (var4 != null) {
                  try {
                     Activity var5 = (Activity)var4;
                     var5.setRequestedOrientation(1);
                     var5.finish();
                     return;
                  } catch (Exception var2) {
                     var10000 = var2;
                     var10001 = false;
                  }
               } else {
                  try {
                     NullPointerException var7 = new NullPointerException("null cannot be cast to non-null type android.app.Activity");
                     throw var7;
                  } catch (Exception var1) {
                     var10000 = var1;
                     var10001 = false;
                  }
               }
            }

            Exception var6 = var10000;
            var6.printStackTrace();
         }

         public final Object invoke() {
            Context var1 = this.this$0.mContext;
            if (var1 != null) {
               CommonInteraction var2 = this.this$0;
               var2.runOnUiThread(new CommonInteraction$closeWin$1$$ExternalSyntheticLambda0(var2));
            } else {
               var1 = null;
            }

            return var1;
         }
      }), (Function0)(new Function0<Unit>(this) {
         final CommonInteraction this$0;

         // $FF: synthetic method
         public static void $r8$lambda$N2_hNW3dJNbqY0gUdrS7LjDSVZU/* $FF was: $r8$lambda$N2-hNW3dJNbqY0gUdrS7LjDSVZU*/(CommonInteraction var0) {
            invoke$lambda-0(var0);
         }

         {
            this.this$0 = var1;
         }

         private static final void invoke$lambda_0/* $FF was: invoke$lambda-0*/(CommonInteraction var0) {
            Intrinsics.checkNotNullParameter(var0, "this$0");
            WebViewListener var1 = var0.getMWebViewListener();
            if (var1 != null) {
               var1.closeWin();
            }

         }

         public final void invoke() {
            CommonInteraction var1 = this.this$0;
            var1.runOnUiThread(new CommonInteraction$closeWin$2$$ExternalSyntheticLambda0(var1));
         }
      }));
   }

   @JavascriptInterface
   public final String countryCode() {
      return TPSKV.INSTANCE.getCountryCode();
   }

   @JavascriptInterface
   public final String coutryCode() {
      return TPSKV.INSTANCE.getCountryCode();
   }

   @JavascriptInterface
   public final boolean getAutoConfig(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return InternationalConfig.getStatus(var1);
   }

   @JavascriptInterface
   public final int getChannelType() {
      byte var1;
      if (AppManagerKt.isIEnglish()) {
         var1 = 1;
      } else if (AppManagerKt.isFrenchChannel()) {
         var1 = 2;
      } else if (AppManagerKt.isIChinese()) {
         var1 = 3;
      } else if (AppManagerKt.isInternationChannel()) {
         var1 = 4;
      } else {
         var1 = 0;
      }

      return var1;
   }

   @JavascriptInterface
   public final String getCurrentLanguage() {
      return TPSKV.INSTANCE.getLanguage();
   }

   public String getDataFromGson(String var1, String var2) {
      String var3 = var2;
      if (var1 != null) {
         label40: {
            label39: {
               label45: {
                  boolean var10001;
                  String var4;
                  try {
                     var4 = this.json;
                  } catch (Exception var6) {
                     var10001 = false;
                     break label39;
                  }

                  if (var4 == null) {
                     break label39;
                  }

                  try {
                     JSONObject var7 = new JSONObject(var4);
                     if (var7.has(var1)) {
                        var1 = var7.get(var1).toString();
                        break label45;
                     }
                  } catch (Exception var5) {
                     var10001 = false;
                     break label39;
                  }

                  var1 = var2;
               }

               var3 = var1;
               if (var1 != null) {
                  break label40;
               }
            }

            var3 = var2;
         }

         if (var3 == null) {
            var3 = var2;
         }
      }

      return var3;
   }

   @JavascriptInterface
   public final String getDeviceType() {
      return CommonInteractionKt.access$getDeviceHeaderName$p();
   }

   @JavascriptInterface
   public final String getGender() {
      return TPSKV.INSTANCE.getGender();
   }

   @JavascriptInterface
   public final Integer getInt(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Object var2 = null;
      String var3 = getDataFromGson$default(this, var1, (String)null, 2, (Object)null);
      Integer var4 = (Integer)var2;
      if (var3 != null) {
         var4 = StringsKt.toIntOrNull(var3);
      }

      return var4;
   }

   protected final String getJson() {
      return this.json;
   }

   protected final StatisticService getMStatisticService() {
      return (StatisticService)this.mStatisticService$delegate.getValue();
   }

   protected final WebViewListener getMWebViewListener() {
      return this.mWebViewListener;
   }

   @JavascriptInterface
   public final void getNewVersion(int var1, boolean var2) {
   }

   @JavascriptInterface
   public final int getRecommendMode() {
      SmartGoHomeService var2 = this.getMSmartGoHomeService();
      int var1;
      if (var2 != null) {
         var1 = var2.getCurrentRecommendMode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   @JavascriptInterface
   public final int getRegisterSource() {
      return TPSKV.INSTANCE.getRegisterSource();
   }

   @JavascriptInterface
   public final void getSource(String var1) {
      Intrinsics.checkNotNullParameter(var1, "html");
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda4(this, var1));
   }

   @JavascriptInterface
   public final String getString(String var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      Object var3 = null;
      var1 = getDataFromGson$default(this, var1, (String)null, 2, (Object)null);
      CharSequence var4 = (CharSequence)var1;
      boolean var2;
      if (var4 != null && var4.length() != 0) {
         var2 = false;
      } else {
         var2 = true;
      }

      if (var2) {
         var1 = (String)var3;
      }

      return var1;
   }

   @JavascriptInterface
   public final String getStudentAge() {
      return String.valueOf(TPSKV.INSTANCE.getAge());
   }

   @JavascriptInterface
   public final String getStudentID() {
      return TPSKV.INSTANCE.getStudentId();
   }

   @JavascriptInterface
   public final String getStudentId() {
      return TPSKV.INSTANCE.getStudentId();
   }

   @JavascriptInterface
   public final String getStudentLevel() {
      return TPSKV.INSTANCE.getTopLevel();
   }

   @JavascriptInterface
   public String getStudentName() {
      return TPSKV.INSTANCE.getStudentName();
   }

   @JavascriptInterface
   public final String getToken() {
      return TPSKV.INSTANCE.getToken();
   }

   @JavascriptInterface
   public final String getUserChoiceLanguage() {
      return TPSKV.INSTANCE.getUserChoiceLanguage();
   }

   @JavascriptInterface
   public final void hideSystemUI() {
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda0(this));
   }

   @JavascriptInterface
   public final boolean isCanContinue(int var1, boolean var2) {
      boolean var4 = true;
      byte var6;
      if (var1 != 1) {
         if (var1 != 2) {
            var6 = 0;
         } else {
            var6 = 9;
         }
      } else {
         var6 = 8;
      }

      SmartGoHomeService var5 = this.getMSmartGoHomeService();
      boolean var3;
      if (var5 != null && !var5.isComingRecommend()) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return true;
      } else if (this.getRecommendMode() > 0) {
         return true;
      } else {
         StatisticService var7;
         if (var2) {
            var7 = this.getMStatisticService();
            if (var7 != null) {
               var2 = var7.isNeedToGoHome(var6, TPSKV.INSTANCE.getStudentId());
            } else {
               var2 = false;
            }

            if (!var2) {
               var2 = var4;
               return var2;
            }
         } else {
            var7 = this.getMStatisticService();
            if (var7 != null) {
               var2 = var7.isTimeAllowToGoHome(var6, TPSKV.INSTANCE.getStudentId());
            } else {
               var2 = false;
            }

            if (!var2) {
               var2 = var4;
               return var2;
            }
         }

         var2 = false;
         return var2;
      }
   }

   @JavascriptInterface
   public final boolean isExitDialogShowing() {
      return TPSKV.INSTANCE.getIsDialogShowing();
   }

   @JavascriptInterface
   public final boolean isFromRecommend() {
      SmartGoHomeService var2 = this.getMSmartGoHomeService();
      boolean var1;
      if (var2 != null) {
         var1 = var2.isComingRecommend();
      } else {
         var1 = false;
      }

      return var1;
   }

   @JavascriptInterface
   public final boolean isInternationChannel() {
      return AppManagerKt.isInternationChannel();
   }

   @JavascriptInterface
   public final boolean isSpecialVersionUser() {
      return TPSKV.INSTANCE.isSpecialVersionUser();
   }

   @JavascriptInterface
   public final void jSBindTrack(String var1, String var2) {
      if (var1 != null) {
         HashMap var3 = new HashMap();
         if (!TextUtils.isEmpty((CharSequence)var2)) {
            label36: {
               Exception var10000;
               label29: {
                  JSONObject var4;
                  Iterator var5;
                  boolean var10001;
                  try {
                     Intrinsics.checkNotNull(var2);
                     var4 = new JSONObject(var2);
                     var5 = var4.keys();
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label29;
                  }

                  while(true) {
                     try {
                        if (!var5.hasNext()) {
                           break label36;
                        }

                        String var6 = (String)var5.next();
                        Map var10 = (Map)var3;
                        Intrinsics.checkNotNullExpressionValue(var6, "key");
                        var10.put(var6, var4.get(var6));
                     } catch (Exception var7) {
                        var10000 = var7;
                        var10001 = false;
                        break;
                     }
                  }
               }

               Exception var9 = var10000;
               var9.printStackTrace();
            }
         }

         SensorUtilsKt.bindTrack$default(var1, (Map)var3, true, (SensorType)null, (Function0)(new Function0<Unit>(var1, this) {
            final String $trackCode;
            final CommonInteraction this$0;

            {
               this.$trackCode = var1;
               this.this$0 = var2;
            }

            public final void invoke() {
               StringBuilder var1 = new StringBuilder();
               var1.append("CommonInteraction:");
               var1.append(this.$trackCode);
               var1.append(" 埋点绑定成功");
               L.d(var1.toString());
               WebViewListener var2 = this.this$0.getMWebViewListener();
               if (var2 != null) {
                  var1 = new StringBuilder();
                  var1.append('"');
                  var1.append(this.$trackCode);
                  var1.append('"');
                  var2.callJSMethod("bindTrackSuccess", var1.toString());
               }

            }
         }), (Function2)(new Function2<Long, String, Unit>(var1, this) {
            final String $trackCode;
            final CommonInteraction this$0;

            {
               this.$trackCode = var1;
               this.this$0 = var2;
            }

            public final void invoke(long var1, String var3) {
               Intrinsics.checkNotNullParameter(var3, "message");
               StringBuilder var4 = new StringBuilder();
               var4.append("CommonInteraction:");
               var4.append(this.$trackCode);
               var4.append(" 埋点绑定失败");
               L.d(var4.toString());
               WebViewListener var5 = this.this$0.getMWebViewListener();
               if (var5 != null) {
                  var4 = new StringBuilder();
                  var4.append('"');
                  var4.append(var1);
                  var4.append("\",\"");
                  var4.append(var3);
                  var4.append('"');
                  var5.callJSMethod("bindTrackError", var4.toString());
               }

            }
         }), 8, (Object)null);
      }

   }

   @JavascriptInterface
   public final int languageType() {
      return LanguageUtilKt.getCurrentLanguageType();
   }

   @JavascriptInterface
   public final void loginOut() {
      this.closeWin();
      LDBus.INSTANCE.sendSpecial("ld_bus_login_out", "");
   }

   @JavascriptInterface
   public final String productPower() {
      return TPSKV.INSTANCE.getProductType();
   }

   public void release() {
   }

   @JavascriptInterface
   public final void reload() {
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda2(this));
   }

   @JavascriptInterface
   public final void relogin() {
      this.loginOut();
   }

   @JavascriptInterface
   public final void resize(float var1) {
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda3(this, var1));
   }

   protected final void runOnUiThread(Runnable var1) {
      Intrinsics.checkNotNullParameter(var1, "runnable");
      Context var2 = this.mContext;
      if (var2 instanceof Activity) {
         Objects.requireNonNull(var2, "null cannot be cast to non-null type android.app.Activity");
         ((Activity)var2).runOnUiThread(var1);
      }

   }

   protected final void setJson(String var1) {
      this.json = var1;
   }

   protected final void setMWebViewListener(WebViewListener var1) {
      this.mWebViewListener = var1;
   }

   @JavascriptInterface
   public final void showLearnClockDialog(boolean var1) {
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda7(var1));
   }

   @JavascriptInterface
   public final void showNetWorkErrorDialog(String var1) {
      Intrinsics.checkNotNullParameter(var1, "msg");
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda5(this, var1));
   }

   @JavascriptInterface
   public final String timeZone() {
      return TPSKV.INSTANCE.getTimeZone();
   }

   @JavascriptInterface
   public final String timeZoneConvert(long var1, String var3) {
      Date var4 = new Date(var1);
      SimpleDateFormat var5 = new SimpleDateFormat(var3);
      var5.setTimeZone(TimeZone.getTimeZone(TPSKV.INSTANCE.getTimeZone()));
      return var5.format(var4);
   }

   @JavascriptInterface
   public void toClose() {
      this.closeWin();
   }

   @JavascriptInterface
   public void toNativeView(String var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "pageId");
      StringBuilder var3 = new StringBuilder();
      var3.append("h5跳转原生界面   toNativeView:");
      var3.append(var1);
      var3.append("    isCloseWebView:");
      var3.append(var2);
      L.d(var3.toString());
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda6(var1, var2, this));
   }

   @JavascriptInterface
   public final void toRead() {
   }

   @JavascriptInterface
   public final void toRecommend() {
      this.runOnUiThread(new CommonInteraction$$ExternalSyntheticLambda1(this));
   }
}
