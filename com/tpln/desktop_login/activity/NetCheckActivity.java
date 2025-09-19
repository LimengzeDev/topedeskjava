package com.tpln.desktop_login.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.net.http.SslError;
import android.view.View;
import android.webkit.JavascriptInterface;
import android.webkit.SslErrorHandler;
import android.webkit.WebChromeClient;
import android.webkit.WebResourceRequest;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import android.widget.ImageView;
import com.sensorsdata.analytics.android.sdk.SensorsDataAutoTrackHelper;
import com.tpln.core.exts.ViewKt;
import com.tpln.core.utils.L;
import com.tpln.desktop_login.R;
import com.tpln.desktop_login.databinding.ActivityNetCheckBinding;
import com.tpln.mvvm.activity.StateLessActivity;
import java.io.Closeable;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.Call;
import okhttp3.Callback;
import okhttp3.Dns;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONObject;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u0000 \u000e2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\r\u000eB\u0005¢\u0006\u0002\u0010\u0003J\u0014\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002J\b\u0010\u0007\u001a\u00020\bH\u0016J\b\u0010\t\u001a\u00020\nH\u0016J\b\u0010\u000b\u001a\u00020\nH\u0016J\b\u0010\f\u001a\u00020\nH\u0016¨\u0006\u000f"},
   d2 = {"Lcom/tpln/desktop_login/activity/NetCheckActivity;", "Lcom/tpln/mvvm/activity/StateLessActivity;", "Lcom/tpln/desktop_login/databinding/ActivityNetCheckBinding;", "()V", "checkLength", "", "body", "getLayoutId", "", "initData", "", "initObserve", "initView", "CommonInteraction", "Companion", "desktop_login_release"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class NetCheckActivity extends StateLessActivity<ActivityNetCheckBinding> {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String INTENT_URL = "intent_url";

   private final String checkLength(String var1) {
      String var2 = var1;
      if (var1 != null) {
         var2 = var1;
         if (var1.length() > 256) {
            var2 = var1.substring(0, 256);
            Intrinsics.checkNotNullExpressionValue(var2, "this as java.lang.String…ing(startIndex, endIndex)");
         }
      }

      if (var2 != null) {
         var1 = StringsKt.replace$default(var2, "\n", "", false, 4, (Object)null);
         if (var1 != null) {
            var1 = StringsKt.replace$default(var1, "\r", "", false, 4, (Object)null);
            if (var1 != null) {
               var1 = StringsKt.replace$default(var1, "'", "", false, 4, (Object)null);
               return var1;
            }
         }
      }

      var1 = null;
      return var1;
   }

   public int getLayoutId() {
      return R.layout.activity_net_check;
   }

   public void initData() {
      WebSettings var1 = ((ActivityNetCheckBinding)this.getBinding()).webView.getSettings();
      Intrinsics.checkNotNullExpressionValue(var1, "binding.webView.settings");
      var1.setSupportZoom(false);
      var1.setJavaScriptEnabled(true);
      ((ActivityNetCheckBinding)this.getBinding()).webView.addJavascriptInterface(new CommonInteraction(this), "commInteract");
      ((ActivityNetCheckBinding)this.getBinding()).webView.setWebChromeClient(new WebChromeClient());
      ((ActivityNetCheckBinding)this.getBinding()).webView.setWebViewClient((WebViewClient)(new WebViewClient() {
         public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
            Intrinsics.checkNotNullParameter(var1, "view");
            Intrinsics.checkNotNullParameter(var2, "handler");
            Intrinsics.checkNotNullParameter(var3, "error");
            var2.proceed();
         }

         public boolean shouldOverrideUrlLoading(WebView var1, WebResourceRequest var2) {
            return super.shouldOverrideUrlLoading(var1, var2);
         }
      }));
      String var3 = this.getIntent().getStringExtra("intent_url");
      if (var3 != null) {
         WebView var2 = ((ActivityNetCheckBinding)this.getBinding()).webView;
         var2.loadUrl(var3);
         SensorsDataAutoTrackHelper.loadUrl2(var2, var3);
      }

   }

   public void initObserve() {
   }

   public void initView() {
      ViewKt.clickDelay$default((View)((ActivityNetCheckBinding)this.getBinding()).ivBack, (Function1)((Function1)(new Function1<ImageView, Unit>(this) {
         final NetCheckActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(ImageView var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.finish();
         }
      })), 0, 0, false, 14, (Object)null);
   }

   @Metadata(
      d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0007¨\u0006\b"},
      d2 = {"Lcom/tpln/desktop_login/activity/NetCheckActivity$CommonInteraction;", "", "(Lcom/tpln/desktop_login/activity/NetCheckActivity;)V", "androidFetch", "", "url", "", "ipString", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class CommonInteraction {
      final NetCheckActivity this$0;

      public CommonInteraction(NetCheckActivity var1) {
         this.this$0 = var1;
      }

      @JavascriptInterface
      public final void androidFetch(String var1, String var2) {
         boolean var3;
         OkHttpClient.Builder var5;
         label21: {
            Intrinsics.checkNotNullParameter(var1, "url");
            var5 = new OkHttpClient.Builder();
            boolean var4 = true;
            if (var2 != null) {
               if (((CharSequence)var2).length() > 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  var3 = var4;
                  break label21;
               }
            }

            var3 = false;
         }

         if (var3) {
            var5.dns((Dns)(new Dns(var2) {
               final String $ipString;

               {
                  this.$ipString = var1;
               }

               public List<InetAddress> lookup(String var1) {
                  Intrinsics.checkNotNullParameter(var1, "hostname");
                  InetAddress[] var2 = InetAddress.getAllByName(this.$ipString);
                  Intrinsics.checkNotNullExpressionValue(var2, "getAllByName(ipString)");
                  return ArraysKt.asList((Object[])var2);
               }
            }));
         }

         var5.build().newCall((new Request.Builder()).url(var1).build()).enqueue((Callback)(new Callback(this.this$0, var1) {
            final String $url;
            final NetCheckActivity this$0;

            // $FF: synthetic method
            public static void $r8$lambda$2F9jKz7zzF9vxxTbkzBRyUSFfRk(String var0, String var1) {
               onResponse$lambda$4$lambda$3$lambda$2(var0, var1);
            }

            // $FF: synthetic method
            public static void $r8$lambda$ICFqGVQ8ERkfNU6JXADsvq1JJVg(String var0, JSONObject var1, String var2, NetCheckActivity var3) {
               onResponse$lambda$4$lambda$3(var0, var1, var2, var3);
            }

            // $FF: synthetic method
            public static void $r8$lambda$eHUgUXCwIVJmVTujRI8UJaYe0R4(String var0, JSONObject var1, String var2, NetCheckActivity var3, IOException var4) {
               onFailure$lambda$1(var0, var1, var2, var3, var4);
            }

            // $FF: synthetic method
            public static void $r8$lambda$zeEAZL_eI2_scMSmm_BStJMwu8Q/* $FF was: $r8$lambda$zeEAZL-eI2_scMSmm_BStJMwu8Q*/(String var0, String var1) {
               onFailure$lambda$1$lambda$0(var0, var1);
            }

            {
               this.this$0 = var1;
               this.$url = var2;
            }

            private static final void onFailure$lambda$1(String var0, JSONObject var1, String var2, NetCheckActivity var3, IOException var4) {
               Intrinsics.checkNotNullParameter(var0, "$url");
               Intrinsics.checkNotNullParameter(var1, "$jo");
               Intrinsics.checkNotNullParameter(var3, "this$0");
               Intrinsics.checkNotNullParameter(var4, "$e");
               StringBuilder var5 = new StringBuilder();
               var5.append(var0);
               var5.append(" androidFetchResponse('");
               var5.append(var1);
               var5.append("','");
               var5.append(var2);
               var5.append("')");
               L.e(var5.toString());
               WebView var6 = ((ActivityNetCheckBinding)var3.getBinding()).webView;
               StringBuilder var7 = new StringBuilder();
               var7.append("androidFetchResponse('");
               var7.append(var1);
               var7.append("','");
               var4.printStackTrace();
               var7.append(Unit.INSTANCE);
               var7.append("')");
               var6.evaluateJavascript(var7.toString(), new NetCheckActivity$CommonInteraction$androidFetch$2$$ExternalSyntheticLambda1(var0));
            }

            private static final void onFailure$lambda$1$lambda$0(String var0, String var1) {
               Intrinsics.checkNotNullParameter(var0, "$url");
               StringBuilder var2 = new StringBuilder();
               var2.append(var0);
               var2.append(" androidFetchResponse:");
               var2.append(var1);
               L.e(var2.toString());
            }

            private static final void onResponse$lambda$4$lambda$3(String var0, JSONObject var1, String var2, NetCheckActivity var3) {
               Intrinsics.checkNotNullParameter(var0, "$url");
               Intrinsics.checkNotNullParameter(var1, "$jo");
               Intrinsics.checkNotNullParameter(var3, "this$0");
               StringBuilder var4 = new StringBuilder();
               var4.append(var0);
               var4.append(" androidFetchResponse('");
               var4.append(var1);
               var4.append("','");
               var4.append(var2);
               var4.append("')");
               L.e(var4.toString());
               WebView var5 = ((ActivityNetCheckBinding)var3.getBinding()).webView;
               var4 = new StringBuilder();
               var4.append("androidFetchResponse('");
               var4.append(var1);
               var4.append("','");
               var4.append(var2);
               var4.append("')");
               var5.evaluateJavascript(var4.toString(), new NetCheckActivity$CommonInteraction$androidFetch$2$$ExternalSyntheticLambda0(var0));
            }

            private static final void onResponse$lambda$4$lambda$3$lambda$2(String var0, String var1) {
               Intrinsics.checkNotNullParameter(var0, "$url");
               StringBuilder var2 = new StringBuilder();
               var2.append(var0);
               var2.append(" androidFetchResponse:");
               var2.append(var1);
               L.e(var2.toString());
            }

            public void onFailure(Call var1, IOException var2) {
               Intrinsics.checkNotNullParameter(var1, "call");
               Intrinsics.checkNotNullParameter(var2, "e");
               NetCheckActivity var5 = this.this$0;
               var2.printStackTrace();
               String var4 = var5.checkLength(String.valueOf(Unit.INSTANCE));
               JSONObject var3 = new JSONObject();
               var3.put("code", "6000");
               var3.put("url", this.$url);
               var5 = this.this$0;
               var5.runOnUiThread(new NetCheckActivity$CommonInteraction$androidFetch$2$$ExternalSyntheticLambda3(this.$url, var3, var4, var5, var2));
               var2.printStackTrace();
            }

            public void onResponse(Call var1, Response var2) {
               Intrinsics.checkNotNullParameter(var1, "call");
               Intrinsics.checkNotNullParameter(var2, "response");
               Closeable var121 = (Closeable)var2;
               NetCheckActivity var5 = this.this$0;
               String var6 = this.$url;

               label763: {
                  Throwable var10000;
                  label764: {
                     Response var7;
                     boolean var10001;
                     ResponseBody var119;
                     try {
                        var7 = (Response)var121;
                        var119 = var7.body();
                     } catch (Throwable var118) {
                        var10000 = var118;
                        var10001 = false;
                        break label764;
                     }

                     long var3;
                     if (var119 != null) {
                        try {
                           var3 = var119.contentLength();
                        } catch (Throwable var117) {
                           var10000 = var117;
                           var10001 = false;
                           break label764;
                        }
                     } else {
                        var3 = 0L;
                     }

                     String var122;
                     if (var3 > 10000L) {
                        StringBuilder var8;
                        try {
                           var8 = new StringBuilder();
                           var8.append("结果太大：");
                           var119 = var7.body();
                        } catch (Throwable var116) {
                           var10000 = var116;
                           var10001 = false;
                           break label764;
                        }

                        Long var120;
                        if (var119 != null) {
                           try {
                              var120 = var119.contentLength();
                           } catch (Throwable var115) {
                              var10000 = var115;
                              var10001 = false;
                              break label764;
                           }
                        } else {
                           var120 = null;
                        }

                        try {
                           var8.append(var120);
                           var122 = var8.toString();
                        } catch (Throwable var114) {
                           var10000 = var114;
                           var10001 = false;
                           break label764;
                        }
                     } else {
                        try {
                           var119 = var7.body();
                        } catch (Throwable var113) {
                           var10000 = var113;
                           var10001 = false;
                           break label764;
                        }

                        if (var119 != null) {
                           try {
                              var122 = var119.string();
                           } catch (Throwable var112) {
                              var10000 = var112;
                              var10001 = false;
                              break label764;
                           }
                        } else {
                           var122 = null;
                        }

                        try {
                           var122 = var5.checkLength(var122);
                        } catch (Throwable var111) {
                           var10000 = var111;
                           var10001 = false;
                           break label764;
                        }
                     }

                     label736:
                     try {
                        JSONObject var126 = new JSONObject();
                        var126.put("code", var7.code());
                        var126.put("url", var6);
                        NetCheckActivity$CommonInteraction$androidFetch$2$$ExternalSyntheticLambda2 var125 = new NetCheckActivity$CommonInteraction$androidFetch$2$$ExternalSyntheticLambda2(var6, var126, var122, var5);
                        var5.runOnUiThread(var125);
                        L.d(var126.toString());
                        Unit var124 = Unit.INSTANCE;
                        break label763;
                     } catch (Throwable var110) {
                        var10000 = var110;
                        var10001 = false;
                        break label736;
                     }
                  }

                  Throwable var123 = var10000;

                  try {
                     throw var123;
                  } finally {
                     CloseableKt.closeFinally(var121, var123);
                  }
               }

               CloseableKt.closeFinally(var121, (Throwable)null);
            }
         }));
      }
   }

   @Metadata(
      d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\n"},
      d2 = {"Lcom/tpln/desktop_login/activity/NetCheckActivity$Companion;", "", "()V", "INTENT_URL", "", "start", "", "a", "Landroid/app/Activity;", "url", "desktop_login_release"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }

      public final void start(Activity var1, String var2) {
         Intrinsics.checkNotNullParameter(var1, "a");
         Intrinsics.checkNotNullParameter(var2, "url");
         Intent var3 = new Intent((Context)var1, NetCheckActivity.class);
         var3.putExtra("intent_url", var2);
         var1.startActivity(var3);
      }
   }
}
