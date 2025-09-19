package com.tpln.webview.interation;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.text.TextUtils;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import com.tpln.core.base.constants.HomeFunType;
import com.tpln.core.bean.MedPlusAVPluginBean;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.router.provider.IAVNodeDownloadProvider;
import com.tpln.core.router.provider.IAudioVisualGameProvider;
import com.tpln.core.router.provider.StatisticService;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.webview.R;
import com.tpln.webview.TPWBUtilKt;
import com.tpln.webview.listener.ExtraWebViewListener;
import com.tpln.webview.listener.WebViewListener;
import com.tpln.webview.model.AudioVisualGameBean;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.io.Serializable;
import java.nio.charset.Charset;
import java.util.Base64;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.io.CloseableKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import ren.yale.android.cachewebviewlib.WebViewCacheInterceptorInst;

@Metadata(
   d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b>\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\nJ\u000e\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u000eJ\b\u0010 \u001a\u00020\u001eH\u0007J\u0010\u0010!\u001a\u00020\u001e2\u0006\u0010\"\u001a\u00020\u0007H\u0007J\u001a\u0010#\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010'\u001a\u00020\u0007H\u0007J\b\u0010(\u001a\u00020\u0007H\u0007J\b\u0010)\u001a\u00020*H\u0007J\u001a\u0010+\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\b\u0010&\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010,\u001a\u00020*H\u0007J\b\u0010-\u001a\u00020\u0007H\u0007J\b\u0010.\u001a\u00020*H\u0007J\b\u0010/\u001a\u00020*H\u0007J\b\u00100\u001a\u00020*H\u0007J\b\u00101\u001a\u00020\u000eH\u0007J\u0010\u00102\u001a\u00020\u00072\u0006\u00103\u001a\u00020\u0007H\u0007J\u0010\u00104\u001a\u00020\u001e2\u0006\u00105\u001a\u00020*H\u0007J\u0018\u00106\u001a\u00020\u001e2\u0006\u00107\u001a\u00020*2\u0006\u00108\u001a\u00020\u0007H\u0007J \u00109\u001a\u00020\u001e2\u0006\u00107\u001a\u00020*2\u0006\u0010:\u001a\u00020*2\u0006\u00108\u001a\u00020\u0007H\u0007J\u0010\u0010;\u001a\u00020\u00072\u0006\u0010<\u001a\u00020\u0007H\u0007J\b\u0010=\u001a\u00020\u000eH\u0007J\b\u0010>\u001a\u00020\u0007H\u0007J\b\u0010?\u001a\u00020\u0007H\u0007J\b\u0010@\u001a\u00020\u0007H\u0007J\u0010\u0010A\u001a\u00020\u000e2\u0006\u0010B\u001a\u00020\u0007H\u0007J\u001a\u0010C\u001a\u00020\u00072\u0006\u0010$\u001a\u00020%2\b\u0010D\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010E\u001a\u00020\u0007H\u0007J\b\u0010F\u001a\u00020*H\u0007J\b\u0010G\u001a\u00020\u0007H\u0007J\b\u0010H\u001a\u00020\u0007H\u0007J\b\u0010I\u001a\u00020\u0007H\u0007J\b\u0010J\u001a\u00020%H\u0007J\b\u0010K\u001a\u00020\u0007H\u0007J\b\u0010L\u001a\u00020\u000eH\u0007J\b\u0010M\u001a\u00020\u000eH\u0007J\b\u0010N\u001a\u00020\u001eH\u0007J\b\u0010O\u001a\u00020\u001eH\u0007J\b\u0010P\u001a\u00020\u000eH\u0002J\b\u0010Q\u001a\u00020\u000eH\u0002J\b\u0010R\u001a\u00020\u000eH\u0007J\b\u0010S\u001a\u00020*H\u0007J\b\u0010T\u001a\u00020*H\u0007J\b\u0010U\u001a\u00020\u001eH\u0007J\b\u0010V\u001a\u00020\u001eH\u0007J\b\u0010W\u001a\u00020\u001eH\u0007J\b\u0010X\u001a\u00020\u001eH\u0007J\b\u0010Y\u001a\u00020\u001eH\u0007J\u0018\u0010Z\u001a\u00020\u001e2\u0006\u00107\u001a\u00020*2\u0006\u0010[\u001a\u00020*H\u0007J\u001a\u0010\\\u001a\u00020\u001e2\u0006\u0010$\u001a\u00020%2\b\u0010D\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010]\u001a\u00020\u001eH\u0007J\u0014\u0010^\u001a\u0004\u0018\u00010\u00072\b\u0010<\u001a\u0004\u0018\u00010\u0007H\u0007J\u0014\u0010_\u001a\u0004\u0018\u00010\u00072\b\u0010<\u001a\u0004\u0018\u00010\u0007H\u0007J\b\u0010`\u001a\u00020\u001eH\u0007J\b\u0010a\u001a\u00020\u001eH\u0007J\b\u0010b\u001a\u00020\u001eH\u0007J\b\u0010c\u001a\u00020\u000eH\u0007J\b\u0010d\u001a\u00020\u001eH\u0017J\b\u0010e\u001a\u00020\u001eH\u0007J\b\u0010f\u001a\u00020\u001eH\u0007J\b\u0010g\u001a\u00020\u000eH\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u000f\u001a\u0004\u0018\u00010\u00108BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012R\u000e\u0010\u0015\u001a\u00020\u000eX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u0004¢\u0006\u0002\n\u0000R\u001d\u0010\u0018\u001a\u0004\u0018\u00010\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0014\u001a\u0004\b\u001a\u0010\u001b¨\u0006h"},
   d2 = {"Lcom/tpln/webview/interation/AudioVisualGameInteraction;", "Lcom/tpln/webview/interation/CommonInteraction;", "context", "Landroid/content/Context;", "webView", "Landroid/webkit/WebView;", "gson", "", "mWebViewListener", "Lcom/tpln/webview/listener/WebViewListener;", "(Landroid/content/Context;Landroid/webkit/WebView;Ljava/lang/String;Lcom/tpln/webview/listener/WebViewListener;)V", "getContext", "()Landroid/content/Context;", "isRecommendGameOver", "", "mAudioVisualGameProvider", "Lcom/tpln/core/router/provider/IAudioVisualGameProvider;", "getMAudioVisualGameProvider", "()Lcom/tpln/core/router/provider/IAudioVisualGameProvider;", "mAudioVisualGameProvider$delegate", "Lkotlin/Lazy;", "mComeFromRecommend", "mGameData", "Lcom/tpln/webview/model/AudioVisualGameBean;", "mNodeDownloadProvider", "Lcom/tpln/core/router/provider/IAVNodeDownloadProvider;", "getMNodeDownloadProvider", "()Lcom/tpln/core/router/provider/IAVNodeDownloadProvider;", "mNodeDownloadProvider$delegate", "closeWinAfterData", "", "isProcessingSuccess", "connectError", "delZip", "url", "downloadResAndCallback", "audioVisualEpisodeId", "", "jsonArrayStr", "getAudioSource", "getAudioVisualVersion", "getBuriedPointReadingLevel", "", "getDownloadResourceList", "getFailClipIndex", "getFriendId", "getGameId", "getGameStatus", "getHardnessLevel", "getIsMedEnterAudiovisual", "getJsonArrayByNodeNames", "nodeNameJsonStr", "getNextCurrEpisode", "currEpisode", "getNextProcess", "stepId", "source", "getNextStep", "ticket", "getPreloadMp4Path", "absFilePath", "getPreloadResAvailable", "getPreloadResMd5", "getPreloadRootPath", "getRecordId", "getResExistsByAbsPath", "fileAbsPath", "getResPathByName", "jsonStr", "getResourceID", "getResourceType", "getSeasonId", "getSeasonName", "getSourceType", "getStaySeconds", "getStepID", "getUsePreloadRes", "getVideoClipFailed", "goBack", "isGameOver", "isNeedOpenSmartPush", "isOpenSmartPushWhenCollect", "isShowSkipGuide", "isSingleSkip", "isSkipAll", "onForceExitByNet", "onPause", "onResume", "onStartWnd", "onStopWnd", "onVideoFinsh", "checkId", "preloadResInvalid", "reStartGame", "readBinaryFile", "readStringFile", "reopenGame", "reqBookRestart", "stopAvPartDownloadService", "switchStatus", "toClose", "toColect", "toHome", "usePreloadAndResAvailable", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AudioVisualGameInteraction extends CommonInteraction {
   private final Context context;
   private boolean isRecommendGameOver;
   private final Lazy mAudioVisualGameProvider$delegate;
   private final boolean mComeFromRecommend;
   private final AudioVisualGameBean mGameData;
   private final Lazy mNodeDownloadProvider$delegate;

   // $FF: synthetic method
   public static void $r8$lambda$JzBjpq0x8LaWKgY95BMkom1Ga_o(AudioVisualGameInteraction var0) {
      toHome$lambda-15(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$LPuEDeV06CFeyaGcUX5psF_tpJM(AudioVisualGameInteraction var0, boolean var1) {
      closeWinAfterData$lambda-23(var0, var1);
   }

   // $FF: synthetic method
   public static void $r8$lambda$QlczaiCHtJj6gMyFBmg1_Kw_BUQ() {
      reopenGame$lambda-9();
   }

   // $FF: synthetic method
   public static void $r8$lambda$VR_IE1txo8BVEt4WjszQBJXjKqk/* $FF was: $r8$lambda$VR-IE1txo8BVEt4WjszQBJXjKqk*/(AudioVisualGameInteraction var0) {
      connectError$lambda-21(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$hawet_ob6si7_mnRvBNd92IM_g4/* $FF was: $r8$lambda$hawet_ob6si7-mnRvBNd92IM_g4*/(AudioVisualGameInteraction var0) {
      goBack$lambda-13(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$pxrIV4N_Vca3qf5eT9RB_jdD7pY/* $FF was: $r8$lambda$pxrIV4N-Vca3qf5eT9RB_jdD7pY*/(AudioVisualGameInteraction var0) {
      toClose$lambda-11(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$tTMN8Y7a3CHBJWqt9MU0Ar5_8O4/* $FF was: $r8$lambda$tTMN8Y7a3CHBJWqt9MU0Ar5-8O4*/(AudioVisualGameInteraction var0) {
      toColect$lambda-17(var0);
   }

   public AudioVisualGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4) {
      super(var1, var2, var3, var4);
      this.context = var1;
      this.mAudioVisualGameProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.mNodeDownloadProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      AudioVisualGameBean var6;
      if (var3 != null) {
         var6 = (AudioVisualGameBean)JsonUtil.INSTANCE.fromJson(var3, AudioVisualGameBean.class);
      } else {
         var6 = null;
      }

      this.mGameData = var6;
      boolean var5;
      if (var6 != null) {
         var5 = Intrinsics.areEqual((Object)var6.getComeFromRecommend(), (Object)true);
      } else {
         var5 = false;
      }

      this.mComeFromRecommend = var5;
   }

   // $FF: synthetic method
   public AudioVisualGameInteraction(Context var1, WebView var2, String var3, WebViewListener var4, int var5, DefaultConstructorMarker var6) {
      if ((var5 & 2) != 0) {
         var2 = null;
      }

      if ((var5 & 8) != 0) {
         var4 = null;
      }

      this(var1, var2, var3, var4);
   }

   private static final void closeWinAfterData$lambda_23/* $FF was: closeWinAfterData$lambda-23*/(AudioVisualGameInteraction var0, boolean var1) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var4 = var0.context;
      if (var4 != null && var4 instanceof Activity) {
         if (!var1) {
            var1 = TPSKV.INSTANCE.isAVCustomTips();
            boolean var3 = false;
            if (var1) {
               TPSKV.INSTANCE.setAVCustomTips(false);
            } else {
               UIExtsKt.toast$default(var4, ResourceUtils.getString(R.string.load_error), 0, 2, (Object)null);
            }

            AudioVisualGameBean var5 = var0.mGameData;
            boolean var2 = var3;
            if (var5 != null) {
               var2 = var3;
               if (var5.getPrePageOrientation() == 1) {
                  var2 = true;
               }
            }

            if (var2) {
               ((Activity)var0.context).setRequestedOrientation(1);
            }
         }

         ((Activity)var0.context).finish();
      }

   }

   private static final void connectError$lambda_21/* $FF was: connectError$lambda-21*/(AudioVisualGameInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ExtraWebViewListener var1 = (ExtraWebViewListener)var0.getMWebViewListener();
      if (var1 != null) {
         var1.connectError();
      }

   }

   private final IAudioVisualGameProvider getMAudioVisualGameProvider() {
      return (IAudioVisualGameProvider)this.mAudioVisualGameProvider$delegate.getValue();
   }

   private final IAVNodeDownloadProvider getMNodeDownloadProvider() {
      return (IAVNodeDownloadProvider)this.mNodeDownloadProvider$delegate.getValue();
   }

   private static final void goBack$lambda_13/* $FF was: goBack$lambda-13*/(AudioVisualGameInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var3 = var0.context;
      if (var3 != null && var3 instanceof Activity) {
         if (var0.isNeedOpenSmartPush()) {
            ((Activity)var0.context).setRequestedOrientation(1);
            Intent var4 = new Intent();
            var4.setAction("ld_bus_key_to_change_home_fragment");
            var4.putExtra("toHome", (Serializable)HomeFunType.RECOMMEND);
            var3 = var0.context;
            if (var3 != null) {
               var3.sendBroadcast(var4);
            }
         } else {
            AudioVisualGameBean var5 = var0.mGameData;
            boolean var2 = false;
            boolean var1 = var2;
            if (var5 != null) {
               var1 = var2;
               if (var5.getPrePageOrientation() == 1) {
                  var1 = true;
               }
            }

            if (var1) {
               ((Activity)var0.context).setRequestedOrientation(1);
            }
         }

         ((Activity)var0.context).finish();
      }

   }

   private final boolean isNeedOpenSmartPush() {
      if (this.mComeFromRecommend) {
         if (this.isRecommendGameOver) {
            StatisticService var1 = this.getMStatisticService();
            if (var1 != null) {
               var1.isNeedToGoHome(1, TPSKV.INSTANCE.getStudentId());
            }
         }

         return true;
      } else {
         return false;
      }
   }

   private final boolean isOpenSmartPushWhenCollect() {
      boolean var4 = this.mComeFromRecommend;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var2 = var3;
         if (this.getMStatisticService() != null) {
            label40: {
               boolean var1;
               StatisticService var5;
               if (this.isRecommendGameOver) {
                  var5 = this.getMStatisticService();
                  if (var5 != null && var5.isNeedToGoHome(1, TPSKV.INSTANCE.getStudentId())) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  if (var1) {
                     break label40;
                  }
               }

               var5 = this.getMStatisticService();
               if (var5 != null && var5.isTimeAllowToGoHome(1, TPSKV.INSTANCE.getStudentId())) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               var2 = var3;
               if (!var1) {
                  return var2;
               }
            }

            var2 = true;
         }
      }

      return var2;
   }

   private static final void reopenGame$lambda_9/* $FF was: reopenGame$lambda-9*/() {
      LDBus.INSTANCE.sendSpecial("web_reload", "");
   }

   private static final void toClose$lambda_11/* $FF was: toClose$lambda-11*/(AudioVisualGameInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var3 = var0.context;
      if (var3 != null && var3 instanceof Activity) {
         if (var0.isNeedOpenSmartPush()) {
            ((Activity)var0.context).setRequestedOrientation(1);
            Intent var5 = new Intent();
            var5.setAction("ld_bus_key_to_change_home_fragment");
            var5.putExtra("toHome", (Serializable)HomeFunType.RECOMMEND);
            Context var4 = var0.context;
            if (var4 != null) {
               var4.sendBroadcast(var5);
            }
         } else {
            AudioVisualGameBean var6 = var0.mGameData;
            boolean var2 = false;
            boolean var1 = var2;
            if (var6 != null) {
               var1 = var2;
               if (var6.getPrePageOrientation() == 1) {
                  var1 = true;
               }
            }

            if (var1) {
               ((Activity)var0.context).setRequestedOrientation(1);
            }
         }

         ((Activity)var0.context).finish();
      }

   }

   private static final void toColect$lambda_17/* $FF was: toColect$lambda-17*/(AudioVisualGameInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var3 = var0.context;
      if (var3 != null && var3 instanceof Activity) {
         if (var0.isOpenSmartPushWhenCollect()) {
            ((Activity)var0.context).setRequestedOrientation(1);
            Intent var4 = new Intent();
            var4.setAction("ld_bus_key_to_change_home_fragment");
            var4.putExtra("toHome", (Serializable)HomeFunType.RECOMMEND);
            var3 = var0.context;
            if (var3 != null) {
               var3.sendBroadcast(var4);
            }
         } else {
            AudioVisualGameBean var5 = var0.mGameData;
            boolean var2 = false;
            boolean var1 = var2;
            if (var5 != null) {
               var1 = var2;
               if (var5.getPrePageOrientation() == 1) {
                  var1 = true;
               }
            }

            if (var1) {
               ((Activity)var0.context).setRequestedOrientation(1);
            }
         }

         ((Activity)var0.context).finish();
      }

   }

   private static final void toHome$lambda_15/* $FF was: toHome$lambda-15*/(AudioVisualGameInteraction var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var3 = var0.context;
      if (var3 != null && var3 instanceof Activity) {
         if (var0.isNeedOpenSmartPush()) {
            ((Activity)var0.context).setRequestedOrientation(1);
            Intent var4 = new Intent();
            var4.setAction("ld_bus_key_to_change_home_fragment");
            var4.putExtra("toHome", (Serializable)HomeFunType.RECOMMEND);
            var3 = var0.context;
            if (var3 != null) {
               var3.sendBroadcast(var4);
            }
         } else {
            AudioVisualGameBean var5 = var0.mGameData;
            boolean var2 = false;
            boolean var1 = var2;
            if (var5 != null) {
               var1 = var2;
               if (var5.getHomePageOrientation() == 1) {
                  var1 = true;
               }
            }

            if (var1) {
               ((Activity)var0.context).setRequestedOrientation(1);
            }

            Intent var6 = new Intent();
            var6.setAction("ld_bus_key_to_change_home_fragment");
            var6.putExtra("toHome", (Serializable)HomeFunType.INITIATION);
            if (TPSKV.INSTANCE.getIsMedEnterAudiovisual()) {
               var6.putExtra("medEnterAudiovisual", true);
            }

            Context var7 = var0.context;
            if (var7 != null) {
               var7.sendBroadcast(var6);
            }
         }

         ((Activity)var0.context).finish();
      }

   }

   public final void closeWinAfterData(boolean var1) {
      this.runOnUiThread(new AudioVisualGameInteraction$$ExternalSyntheticLambda5(this, var1));
   }

   @JavascriptInterface
   public final void connectError() {
      this.runOnUiThread(new AudioVisualGameInteraction$$ExternalSyntheticLambda1(this));
   }

   @JavascriptInterface
   public final void delZip(String var1) {
      Intrinsics.checkNotNullParameter(var1, "url");
      WebViewCacheInterceptorInst.getInstance().clearCache();
   }

   @JavascriptInterface
   public final void downloadResAndCallback(long param1, String param3) {
      // $FF: Couldn't be decompiled
   }

   @JavascriptInterface
   public final String getAudioSource() {
      String var1;
      if (!AppManagerKt.isIEnglish() && !AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchChannel()) {
         var1 = "故事游园";
      } else if (this.mComeFromRecommend) {
         var1 = "推荐";
      } else {
         var1 = "视听入口";
      }

      return var1;
   }

   @JavascriptInterface
   public final String getAudioVisualVersion() {
      return TPSKV.INSTANCE.getAudioVisualVersion();
   }

   @JavascriptInterface
   public final int getBuriedPointReadingLevel() {
      AudioVisualGameBean var2 = this.mGameData;
      int var1;
      if (var2 != null) {
         Integer var3 = var2.getBuriedPointReadingLevel();
         if (var3 != null) {
            var1 = var3;
            return var1;
         }
      }

      var1 = 0;
      return var1;
   }

   public final Context getContext() {
      return this.context;
   }

   @JavascriptInterface
   public final String getDownloadResourceList(long var1, String var3) {
      String var5 = "";

      String var4;
      label40: {
         Exception var10000;
         label33: {
            boolean var10001;
            IAVNodeDownloadProvider var6;
            try {
               var6 = this.getMNodeDownloadProvider();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label33;
            }

            var4 = var5;
            if (var6 == null) {
               return var4;
            }

            try {
               var4 = var6.getDownloadResourceList(var1, var3);
               break label40;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var9 = var10000;
         var9.printStackTrace();
         var4 = var5;
         return var4;
      }

      if (var4 == null) {
         var4 = var5;
      }

      return var4;
   }

   @JavascriptInterface
   public final int getFailClipIndex() {
      AudioVisualGameBean var2 = this.mGameData;
      int var1;
      if (var2 != null) {
         var1 = var2.getFailClipIndex();
      } else {
         var1 = 0;
      }

      return var1;
   }

   @JavascriptInterface
   public final String getFriendId() {
      AudioVisualGameBean var1 = this.mGameData;
      String var3;
      if (var1 != null) {
         String var2 = var1.getFriendId();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "0";
      return var3;
   }

   @JavascriptInterface
   public final int getGameId() {
      AudioVisualGameBean var2 = this.mGameData;
      int var1;
      if (var2 != null) {
         var1 = var2.getGameId();
      } else {
         var1 = 0;
      }

      return var1;
   }

   @JavascriptInterface
   public final int getGameStatus() {
      ExtraWebViewListener var2 = (ExtraWebViewListener)this.getMWebViewListener();
      int var1;
      if (var2 != null) {
         var1 = var2.getGameStatus();
      } else {
         var1 = -1;
      }

      return var1;
   }

   @JavascriptInterface
   public final int getHardnessLevel() {
      AudioVisualGameBean var2 = this.mGameData;
      int var1;
      if (var2 != null) {
         Integer var3 = var2.getHardnessLevel();
         if (var3 != null) {
            var1 = var3;
            return var1;
         }
      }

      var1 = 0;
      return var1;
   }

   @JavascriptInterface
   public final boolean getIsMedEnterAudiovisual() {
      return TPSKV.INSTANCE.getIsMedEnterAudiovisual();
   }

   @JavascriptInterface
   public final String getJsonArrayByNodeNames(String var1) {
      String var3 = "";
      Intrinsics.checkNotNullParameter(var1, "nodeNameJsonStr");

      String var2;
      label40: {
         Exception var10000;
         label33: {
            boolean var10001;
            IAVNodeDownloadProvider var4;
            try {
               var4 = this.getMNodeDownloadProvider();
            } catch (Exception var6) {
               var10000 = var6;
               var10001 = false;
               break label33;
            }

            var2 = var3;
            if (var4 == null) {
               return var2;
            }

            try {
               var2 = var4.getJsonArrayByNodeNames(var1);
               break label40;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         var2 = var3;
         return var2;
      }

      if (var2 == null) {
         var2 = var3;
      }

      return var2;
   }

   @JavascriptInterface
   public final void getNextCurrEpisode(int var1) {
      IAudioVisualGameProvider var2 = this.getMAudioVisualGameProvider();
      if (var2 != null) {
         var2.setNextHighlightEpisode(var1);
      }

   }

   @JavascriptInterface
   public final void getNextProcess(int var1, String var2) {
      Intrinsics.checkNotNullParameter(var2, "source");
      StringBuilder var5 = new StringBuilder();
      var5.append("cocos调用getNextProcess 方法 stepId:");
      var5.append(var1);
      var5.append(" source:");
      var5.append(var2);
      L.d(var5.toString());
      HashMap var9 = new HashMap();
      AudioVisualGameBean var6 = this.mGameData;
      int var3;
      if (var6 != null) {
         var3 = var6.getPrePageOrientation();
      } else {
         var3 = 1;
      }

      var9.put("prePageOrientation", var3);
      var6 = this.mGameData;
      boolean var4;
      if (var6 != null) {
         var4 = var6.isDeductionAllowed();
      } else {
         var4 = false;
      }

      var9.put("isDeductionAllowed", var4);
      var9.put("comeFromRecommend", this.mComeFromRecommend);
      var9.put("source", var2);
      var9.put("friendId", this.getFriendId());
      var9.put("stepId", var1);
      var9.put("seasonId", this.getSeasonId());
      Map var10 = (Map)var9;
      IAudioVisualGameProvider var7 = this.getMAudioVisualGameProvider();
      Unit var8;
      if (var7 != null) {
         var7.getNextProcessCallBackForJS(var10, (Function1)(new Function1<Boolean, Unit>(this) {
            final AudioVisualGameInteraction this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(boolean var1) {
               L.d("进入集接口调用完成");
               this.this$0.closeWinAfterData(var1);
            }
         }));
         var8 = Unit.INSTANCE;
      } else {
         var8 = null;
      }

      if (var8 == null) {
         if (TPSKV.INSTANCE.getIsMedEnterAudiovisual()) {
            LDBus.sendSpecialPlugin$default(LDBus.INSTANCE, (String)null, "ld_bus_key_med_enter_audiovisual", JsonUtil.INSTANCE.toJson(new MedPlusAVPluginBean((long)var1, "com.tpln.plugin.en_audiovisual")), 1, (Object)null);
         }

         L.d("mAudioVisualGameProvider 为null");
      }

   }

   @JavascriptInterface
   public final void getNextStep(int var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var3, "source");
      HashMap var6 = new HashMap();
      AudioVisualGameBean var7 = this.mGameData;
      int var4;
      if (var7 != null) {
         var4 = var7.getPrePageOrientation();
      } else {
         var4 = 1;
      }

      var6.put("prePageOrientation", var4);
      var7 = this.mGameData;
      boolean var5;
      if (var7 != null) {
         var5 = var7.isDeductionAllowed();
      } else {
         var5 = false;
      }

      var6.put("isDeductionAllowed", var5);
      var6.put("comeFromRecommend", this.mComeFromRecommend);
      var6.put("isRecommendGameOver", this.isRecommendGameOver);
      var6.put("source", var3);
      var6.put("friendId", this.getFriendId());
      var6.put("stepId", var1);
      var6.put("seasonId", this.getSeasonId());
      var6.put("ticket", var2);
      Map var10 = (Map)var6;
      IAudioVisualGameProvider var8 = this.getMAudioVisualGameProvider();
      Unit var9;
      if (var8 != null) {
         var8.getNextEpisodeCallBackForJS(var10, (Function1)(new Function1<Boolean, Unit>(this) {
            final AudioVisualGameInteraction this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(boolean var1) {
               this.this$0.closeWinAfterData(var1);
            }
         }));
         var9 = Unit.INSTANCE;
      } else {
         var9 = null;
      }

      if (var9 == null) {
         if (TPSKV.INSTANCE.getIsMedEnterAudiovisual()) {
            LDBus.sendSpecialPlugin$default(LDBus.INSTANCE, (String)null, "ld_bus_key_med_enter_audiovisual", JsonUtil.INSTANCE.toJson(new MedPlusAVPluginBean((long)var1, "com.tpln.plugin.en_audiovisual")), 1, (Object)null);
         }

         L.d("mAudioVisualGameProvider 为null");
      }

   }

   @JavascriptInterface
   public final String getPreloadMp4Path(String var1) {
      Intrinsics.checkNotNullParameter(var1, "absFilePath");
      if (!this.usePreloadAndResAvailable()) {
         return "";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("file://");
         var2.append(TPWBUtilKt.getAVPreloadRootPath());
         var2.append(this.getPreloadResMd5());
         var2.append(var1);
         return var2.toString();
      }
   }

   @JavascriptInterface
   public final boolean getPreloadResAvailable() {
      return TPSKV.INSTANCE.getPreloadResAvailable(this.getStepID());
   }

   @JavascriptInterface
   public final String getPreloadResMd5() {
      String var5;
      if (this.usePreloadAndResAvailable()) {
         AudioVisualGameBean var1 = this.mGameData;
         Object var2 = null;
         if (var1 != null) {
            var5 = var1.getPreloadResMd5();
         } else {
            var5 = null;
         }

         if (!TextUtils.isEmpty((CharSequence)var5)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("anim_");
            var3.append(this.getStepID());
            var3.append('/');
            AudioVisualGameBean var4 = this.mGameData;
            var5 = (String)var2;
            if (var4 != null) {
               var5 = var4.getPreloadResMd5();
            }

            var3.append(var5);
            var3.append('/');
            var5 = var3.toString();
            return var5;
         }
      }

      var5 = "";
      return var5;
   }

   @JavascriptInterface
   public final String getPreloadRootPath() {
      return TPWBUtilKt.getAVPreloadRootPath();
   }

   @JavascriptInterface
   public final String getRecordId() {
      AudioVisualGameBean var1 = this.mGameData;
      String var3;
      if (var1 != null) {
         String var2 = var1.getRecordId();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "";
      return var3;
   }

   @JavascriptInterface
   public final boolean getResExistsByAbsPath(String var1) {
      Intrinsics.checkNotNullParameter(var1, "fileAbsPath");
      boolean var3 = false;

      Exception var10000;
      boolean var2;
      label28: {
         boolean var10001;
         IAVNodeDownloadProvider var4;
         try {
            var4 = this.getMNodeDownloadProvider();
         } catch (Exception var6) {
            var10000 = var6;
            var10001 = false;
            break label28;
         }

         var2 = var3;
         if (var4 == null) {
            return var2;
         }

         try {
            var2 = var4.getResExistsByAbsPath(var1);
            return var2;
         } catch (Exception var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      Exception var7 = var10000;
      var7.printStackTrace();
      var2 = var3;
      return var2;
   }

   @JavascriptInterface
   public final String getResPathByName(long var1, String var3) {
      String var5 = "";

      String var4;
      label40: {
         Exception var10000;
         label33: {
            boolean var10001;
            IAVNodeDownloadProvider var6;
            try {
               var6 = this.getMNodeDownloadProvider();
            } catch (Exception var8) {
               var10000 = var8;
               var10001 = false;
               break label33;
            }

            var4 = var5;
            if (var6 == null) {
               return var4;
            }

            try {
               var4 = var6.getResPathByName(var1, var3);
               break label40;
            } catch (Exception var7) {
               var10000 = var7;
               var10001 = false;
            }
         }

         Exception var9 = var10000;
         var9.printStackTrace();
         var4 = var5;
         return var4;
      }

      if (var4 == null) {
         var4 = var5;
      }

      return var4;
   }

   @JavascriptInterface
   public final String getResourceID() {
      AudioVisualGameBean var1 = this.mGameData;
      String var3;
      if (var1 != null) {
         String var2 = var1.getResourceId();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "";
      return var3;
   }

   @JavascriptInterface
   public final int getResourceType() {
      AudioVisualGameBean var2 = this.mGameData;
      int var1;
      if (var2 != null) {
         Integer var3 = var2.getResourceType();
         if (var3 != null) {
            var1 = var3;
            return var1;
         }
      }

      var1 = 2;
      return var1;
   }

   @JavascriptInterface
   public final String getSeasonId() {
      AudioVisualGameBean var1 = this.mGameData;
      String var3;
      if (var1 != null) {
         String var2 = var1.getSeasonId();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "";
      return var3;
   }

   @JavascriptInterface
   public final String getSeasonName() {
      AudioVisualGameBean var1 = this.mGameData;
      String var3;
      if (var1 != null) {
         String var2 = var1.getSeasonName();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "";
      return var3;
   }

   @JavascriptInterface
   public final String getSourceType() {
      AudioVisualGameBean var1 = this.mGameData;
      String var3;
      if (var1 != null) {
         String var2 = var1.getSourceType();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "";
      return var3;
   }

   @JavascriptInterface
   public final long getStaySeconds() {
      ExtraWebViewListener var3 = (ExtraWebViewListener)this.getMWebViewListener();
      long var1;
      if (var3 != null) {
         var1 = var3.getStaySeconds();
      } else {
         var1 = 0L;
      }

      return var1;
   }

   @JavascriptInterface
   public final String getStepID() {
      AudioVisualGameBean var1 = this.mGameData;
      String var3;
      if (var1 != null) {
         String var2 = var1.getStepId();
         var3 = var2;
         if (var2 != null) {
            return var3;
         }
      }

      var3 = "0";
      return var3;
   }

   @JavascriptInterface
   public final boolean getUsePreloadRes() {
      return TPSKV.INSTANCE.getUsePreloadRes();
   }

   @JavascriptInterface
   public final boolean getVideoClipFailed() {
      AudioVisualGameBean var2 = this.mGameData;
      boolean var1;
      if (var2 != null) {
         var1 = var2.getVideoClipFailed();
      } else {
         var1 = false;
      }

      return var1;
   }

   @JavascriptInterface
   public final void goBack() {
      this.runOnUiThread(new AudioVisualGameInteraction$$ExternalSyntheticLambda2(this));
   }

   @JavascriptInterface
   public final void isGameOver() {
      boolean var1;
      if ((AppManagerKt.isIEnglish() || AppManagerKt.isInternationChannel() || AppManagerKt.isFrenchChannel()) && this.mComeFromRecommend) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.isRecommendGameOver = var1;
   }

   @JavascriptInterface
   public final boolean isShowSkipGuide() {
      AudioVisualGameBean var2 = this.mGameData;
      boolean var1;
      if (var2 != null) {
         Boolean var3 = var2.getShowSkipGuide();
         if (var3 != null) {
            var1 = var3;
            return var1;
         }
      }

      var1 = false;
      return var1;
   }

   @JavascriptInterface
   public final int isSingleSkip() {
      AudioVisualGameBean var2 = this.mGameData;
      int var1;
      if (var2 != null) {
         Integer var3 = var2.getSingleSkip();
         if (var3 != null) {
            var1 = var3;
            return var1;
         }
      }

      var1 = 0;
      return var1;
   }

   @JavascriptInterface
   public final int isSkipAll() {
      AudioVisualGameBean var2 = this.mGameData;
      int var1;
      if (var2 != null) {
         Integer var3 = var2.getSkipAll();
         if (var3 != null) {
            var1 = var3;
            return var1;
         }
      }

      var1 = 0;
      return var1;
   }

   @JavascriptInterface
   public final void onForceExitByNet() {
   }

   @JavascriptInterface
   public final void onPause() {
   }

   @JavascriptInterface
   public final void onResume() {
   }

   @JavascriptInterface
   public final void onStartWnd() {
   }

   @JavascriptInterface
   public final void onStopWnd() {
   }

   @JavascriptInterface
   public final void onVideoFinsh(int var1, int var2) {
   }

   @JavascriptInterface
   public final void preloadResInvalid(long param1, String param3) {
      // $FF: Couldn't be decompiled
   }

   @JavascriptInterface
   public final void reStartGame() {
      HashMap var3 = new HashMap();
      AudioVisualGameBean var4 = this.mGameData;
      int var1;
      if (var4 != null) {
         var1 = var4.getPrePageOrientation();
      } else {
         var1 = 1;
      }

      var3.put("prePageOrientation", var1);
      var4 = this.mGameData;
      boolean var2;
      if (var4 != null) {
         var2 = var4.isDeductionAllowed();
      } else {
         var2 = false;
      }

      var3.put("isDeductionAllowed", var2);
      var3.put("comeFromRecommend", this.mComeFromRecommend);
      var3.put("source", "3");
      var3.put("friendId", this.getFriendId());
      var3.put("stepId", Integer.parseInt(this.getStepID()));
      var3.put("seasonId", this.getSeasonId());
      Map var5 = (Map)var3;
      IAudioVisualGameProvider var7 = this.getMAudioVisualGameProvider();
      Unit var6;
      if (var7 != null) {
         var7.reStartCurrentGameCallBackForJS(var5, (Function1)(new Function1<Boolean, Unit>(this) {
            final AudioVisualGameInteraction this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(boolean var1) {
               this.this$0.closeWinAfterData(var1);
            }
         }));
         var6 = Unit.INSTANCE;
      } else {
         var6 = null;
      }

      if (var6 == null) {
         if (TPSKV.INSTANCE.getIsMedEnterAudiovisual()) {
            LDBus.sendSpecialPlugin$default(LDBus.INSTANCE, (String)null, "ld_bus_key_med_enter_audiovisual", JsonUtil.INSTANCE.toJson(new MedPlusAVPluginBean(Long.parseLong(this.getStepID()), "com.tpln.plugin.en_audiovisual")), 1, (Object)null);
         }

         L.d("mAudioVisualGameProvider 为null");
      }

   }

   @JavascriptInterface
   public final String readBinaryFile(String var1) {
      boolean var2 = true;
      if (var1 == null || !StringsKt.isBlank((CharSequence)var1)) {
         var2 = false;
      }

      if (!var2 && (new File(String.valueOf(var1))).exists()) {
         IOException var10000;
         label944: {
            boolean var10001;
            Closeable var127;
            try {
               FileInputStream var3 = new FileInputStream(var1);
               var127 = (Closeable)var3;
            } catch (IOException var120) {
               var10000 = var120;
               var10001 = false;
               break label944;
            }

            String var134;
            label945: {
               Throwable var132;
               Throwable var135;
               label946: {
                  Closeable var131;
                  FileInputStream var4;
                  byte[] var5;
                  try {
                     var4 = (FileInputStream)var127;
                     var5 = new byte[1024];
                     ByteArrayOutputStream var130 = new ByteArrayOutputStream();
                     var131 = (Closeable)var130;
                  } catch (Throwable var126) {
                     var135 = var126;
                     var10001 = false;
                     break label946;
                  }

                  label947: {
                     label925: {
                        ByteArrayOutputStream var6;
                        try {
                           var6 = (ByteArrayOutputStream)var131;
                        } catch (Throwable var125) {
                           var135 = var125;
                           var10001 = false;
                           break label925;
                        }

                        while(true) {
                           int var129;
                           try {
                              var129 = var4.read(var5);
                           } catch (Throwable var123) {
                              var135 = var123;
                              var10001 = false;
                              break;
                           }

                           if (var129 == -1) {
                              try {
                                 byte[] var133 = var6.toByteArray();
                                 var134 = Base64.getEncoder().encodeToString(var133);
                                 break label947;
                              } catch (Throwable var122) {
                                 var135 = var122;
                                 var10001 = false;
                                 break;
                              }
                           }

                           try {
                              var6.write(var5, 0, var129);
                           } catch (Throwable var124) {
                              var135 = var124;
                              var10001 = false;
                              break;
                           }
                        }
                     }

                     var132 = var135;

                     try {
                        throw var132;
                     } finally {
                        try {
                           CloseableKt.closeFinally(var131, var132);
                        } catch (Throwable var118) {
                           var135 = var118;
                           var10001 = false;
                           break label946;
                        }
                     }
                  }

                  label912:
                  try {
                     CloseableKt.closeFinally(var131, (Throwable)null);
                     break label945;
                  } catch (Throwable var121) {
                     var135 = var121;
                     var10001 = false;
                     break label912;
                  }
               }

               var132 = var135;

               try {
                  throw var132;
               } finally {
                  try {
                     CloseableKt.closeFinally(var127, var132);
                  } catch (IOException var116) {
                     var10000 = var116;
                     var10001 = false;
                     break label944;
                  }
               }
            }

            try {
               CloseableKt.closeFinally(var127, (Throwable)null);
               return var134;
            } catch (IOException var115) {
               var10000 = var115;
               var10001 = false;
            }
         }

         IOException var128 = var10000;
         var128.printStackTrace();
      }

      return null;
   }

   @JavascriptInterface
   public final String readStringFile(String var1) {
      boolean var2 = true;
      if (var1 == null || !StringsKt.isBlank((CharSequence)var1)) {
         var2 = false;
      }

      Object var4 = null;
      String var3 = (String)var4;
      if (!var2) {
         if (!(new File(String.valueOf(var1))).exists()) {
            var3 = (String)var4;
         } else {
            try {
               File var7 = new File(String.valueOf(var1));
               Charset var6 = Charset.forName("UTF-8");
               Intrinsics.checkNotNullExpressionValue(var6, "forName(\"UTF-8\")");
               var3 = FilesKt.readText(var7, var6);
            } catch (IOException var5) {
               var5.printStackTrace();
               var1 = (String)null;
               var3 = (String)var4;
            }
         }
      }

      return var3;
   }

   @JavascriptInterface
   public final void reopenGame() {
      this.runOnUiThread(AudioVisualGameInteraction$$ExternalSyntheticLambda6.INSTANCE);
   }

   @JavascriptInterface
   public final void reqBookRestart() {
      HashMap var3 = new HashMap();
      AudioVisualGameBean var4 = this.mGameData;
      int var1;
      if (var4 != null) {
         var1 = var4.getPrePageOrientation();
      } else {
         var1 = 1;
      }

      var3.put("prePageOrientation", var1);
      var4 = this.mGameData;
      boolean var2;
      if (var4 != null) {
         var2 = var4.isDeductionAllowed();
      } else {
         var2 = false;
      }

      var3.put("isDeductionAllowed", var2);
      var3.put("comeFromRecommend", this.mComeFromRecommend);
      var3.put("source", this.getSourceType());
      var3.put("friendId", this.getFriendId());
      var3.put("stepId", Integer.parseInt(this.getStepID()));
      var3.put("seasonId", this.getSeasonId());
      Map var7 = (Map)var3;
      IAudioVisualGameProvider var5 = this.getMAudioVisualGameProvider();
      Unit var6;
      if (var5 != null) {
         var5.reStartEpisodeGameCallBackForJS(var7, (Function1)(new Function1<Boolean, Unit>(this) {
            final AudioVisualGameInteraction this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(boolean var1) {
               this.this$0.closeWinAfterData(var1);
            }
         }));
         var6 = Unit.INSTANCE;
      } else {
         var6 = null;
      }

      if (var6 == null) {
         if (TPSKV.INSTANCE.getIsMedEnterAudiovisual()) {
            LDBus.sendSpecialPlugin$default(LDBus.INSTANCE, (String)null, "ld_bus_key_med_enter_audiovisual", JsonUtil.INSTANCE.toJson(new MedPlusAVPluginBean(Long.parseLong(this.getStepID()), "com.tpln.plugin.en_audiovisual")), 1, (Object)null);
         }

         L.d("mAudioVisualGameProvider 为null");
      }

   }

   @JavascriptInterface
   public final void stopAvPartDownloadService() {
      // $FF: Couldn't be decompiled
   }

   @JavascriptInterface
   public final boolean switchStatus() {
      return InternationalConfig.getStatus("initiationVideoAndAudio");
   }

   @JavascriptInterface
   public void toClose() {
      this.runOnUiThread(new AudioVisualGameInteraction$$ExternalSyntheticLambda3(this));
   }

   @JavascriptInterface
   public final void toColect() {
      this.runOnUiThread(new AudioVisualGameInteraction$$ExternalSyntheticLambda4(this));
   }

   @JavascriptInterface
   public final void toHome() {
      this.runOnUiThread(new AudioVisualGameInteraction$$ExternalSyntheticLambda0(this));
   }

   @JavascriptInterface
   public final boolean usePreloadAndResAvailable() {
      return TPSKV.INSTANCE.getPreloadResAvailable(this.getStepID());
   }
}
