package com.tpln.webview;

import android.app.Activity;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.webkit.WebView;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import com.alibaba.android.arouter.launcher.ARouter;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;
import com.tpln.core.bean.PluginMsgEntity;
import com.tpln.core.exts.UIExtsKt;
import com.tpln.core.exts.UtilExtsKt;
import com.tpln.core.exts.WindowKt;
import com.tpln.core.router.provider.BookAssistProvider;
import com.tpln.core.router.provider.EyeProtectionProvider;
import com.tpln.core.router.provider.IAVWebViewProvider;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.LDBus;
import com.tpln.core.utils.ResourceUtils;
import com.tpln.core.utils.ThreadManager;
import com.tpln.core.utils.gson.JsonUtil;
import com.tpln.core.utils.international.InternationalConfig;
import com.tpln.core.utils.net.NetChangeConnectListener;
import com.tpln.core.utils.net.NetChangeListener;
import com.tpln.core.utils.net.NetChangeWatcher;
import com.tpln.crossprocess.ClockProvider;
import com.tpln.mvvm.activity.StateBarLessActivity;
import com.tpln.view.dialog.DialogButtonType;
import com.tpln.view.dialog.DialogEnCommonInput;
import com.tpln.view.dialog.DialogEnCommonType;
import com.tpln.view.dialog.DialogStyles;
import com.tpln.view.dialog.EnCommonTipsDialog;
import com.tpln.webview.builder.GameStatus;
import com.tpln.webview.builder.WebSetting;
import com.tpln.webview.builder.WebType;
import com.tpln.webview.databinding.ActivityWebviewShowBinding;
import com.tpln.webview.interation.AudioVisualGameInteraction;
import com.tpln.webview.interation.CommonInteraction;
import com.tpln.webview.listener.ExtraWebViewListener;
import com.tpln.webview.listener.WebViewListener;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.Job.DefaultImpls;
import me.jessyan.autosize.AutoSizeCompat;

@Metadata(
   d1 = {"\u0000®\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0017\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u000e\u0010/\u001a\u0002002\u0006\u00101\u001a\u000202J\u0012\u0010/\u001a\u0002002\b\u00103\u001a\u0004\u0018\u00010\u0014H\u0016J\u001c\u0010/\u001a\u0002002\b\u00103\u001a\u0004\u0018\u00010\u00142\b\u00104\u001a\u0004\u0018\u00010\u0014H\u0016J\u0014\u00105\u001a\u0004\u0018\u00010\u00142\b\u00103\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u00106\u001a\u000200H\u0017J\b\u00107\u001a\u000200H\u0016J\b\u00108\u001a\u000200H\u0002J\b\u00109\u001a\u000200H\u0016J\b\u0010:\u001a\u000200H\u0002J\b\u0010;\u001a\u00020\u0011H\u0016J\b\u0010<\u001a\u00020\u0011H\u0016J\b\u0010=\u001a\u00020>H\u0016J\b\u0010?\u001a\u000200H\u0016J\b\u0010@\u001a\u000200H\u0016J\b\u0010A\u001a\u000200H\u0016J\b\u0010B\u001a\u000200H\u0002J\b\u0010C\u001a\u000200H\u0016J\u0006\u0010D\u001a\u000200J\u0010\u0010\t\u001a\u0002002\u0006\u0010\t\u001a\u00020\nH\u0016J\u0012\u0010E\u001a\u0002002\b\u0010F\u001a\u0004\u0018\u00010GH\u0014J\b\u0010H\u001a\u000200H\u0014J\u001a\u0010I\u001a\u00020\n2\u0006\u0010J\u001a\u00020\u00112\b\u0010K\u001a\u0004\u0018\u00010LH\u0016J\u0010\u0010M\u001a\u0002002\u0006\u0010N\u001a\u00020\u0014H\u0016J\u0012\u0010O\u001a\u0002002\b\u0010P\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010Q\u001a\u0002002\b\u0010P\u001a\u0004\u0018\u00010\u0014H\u0016J\u0012\u0010R\u001a\u0002002\b\u0010P\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010S\u001a\u000200H\u0014J\b\u0010T\u001a\u000200H\u0014J\b\u0010U\u001a\u000200H\u0014J\b\u0010V\u001a\u000200H\u0014J\u0010\u0010W\u001a\u0002002\u0006\u0010X\u001a\u00020\nH\u0016J\b\u0010Y\u001a\u000200H\u0002J\b\u0010Z\u001a\u000200H\u0002J\b\u0010[\u001a\u000200H\u0002J\b\u0010\\\u001a\u000200H\u0016J\b\u0010]\u001a\u000200H\u0002J\u0010\u0010^\u001a\u0002002\u0006\u0010_\u001a\u00020\nH\u0016J\u001c\u0010`\u001a\u00020\n2\b\u0010a\u001a\u0004\u0018\u00010b2\b\u0010P\u001a\u0004\u0018\u00010\u0014H\u0016J\b\u0010c\u001a\u000200H\u0002J\b\u0010d\u001a\u000200H\u0002J \u0010e\u001a\u0002002\u0006\u0010f\u001a\u00020\u00142\u0006\u0010g\u001a\u00020\u00112\u0006\u0010h\u001a\u00020\u0014H\u0016R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u000fX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u000e¢\u0006\u0002\n\u0000R*\u0010\u0012\u001a\u001e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u00140\u0013j\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u0014`\u0015X\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u001cX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u001f\u001a\u0004\u0018\u00010 X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\"X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\nX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0019X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u0004¢\u0006\u0002\n\u0000R\u001b\u0010)\u001a\u00020*8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b+\u0010,¨\u0006i"},
   d2 = {"Lcom/tpln/webview/WebViewLandscapeActivity;", "Lcom/tpln/mvvm/activity/StateBarLessActivity;", "Lcom/tpln/webview/databinding/ActivityWebviewShowBinding;", "Lcom/tpln/webview/listener/ExtraWebViewListener;", "()V", "bookAssist", "Lcom/tpln/core/router/provider/BookAssistProvider;", "eyeProtection", "Lcom/tpln/core/router/provider/EyeProtectionProvider;", "isCanClose", "", "isClose", "isInitOk", "isShowErrorUrl", "mEbookUploadInfoJob", "Lkotlinx/coroutines/Job;", "mGameStatus", "", "mHeaders", "Ljava/util/HashMap;", "", "Lkotlin/collections/HashMap;", "mHomeKeyReceiver", "Lcom/tpln/webview/HomeKeyReceiver;", "mNextPageReceiver", "Landroid/content/BroadcastReceiver;", "mPlannerReceiver", "mVolumeChangeUtil", "Lcom/tpln/webview/VolumeChangeUtil;", "mVolumeDialog", "Lcom/tpln/view/dialog/EnCommonTipsDialog;", "mWebSetting", "Lcom/tpln/webview/builder/WebSetting;", "mWebType", "Lcom/tpln/webview/builder/WebType;", "mbackEnable", "netChangeWatcher", "Lcom/tpln/core/utils/net/NetChangeWatcher;", "receiver", "scope", "Lkotlinx/coroutines/CoroutineScope;", "tpWebView", "Lcom/tpln/webview/TPWebView;", "getTpWebView", "()Lcom/tpln/webview/TPWebView;", "tpWebView$delegate", "Lkotlin/Lazy;", "callJSMethod", "", "gameStatus", "Lcom/tpln/webview/builder/GameStatus;", "method", "params", "callJSMethodForValue", "closeWin", "connectError", "ebookBack", "finish", "finishSkipOrientation", "getGameStatus", "getLayoutId", "getStaySeconds", "", "initArgus", "initData", "initObserve", "initSysHomeListener", "initView", "initVolumeListener", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onKeyDown", "keyCode", "event", "Landroid/view/KeyEvent;", "onOpenRace", "gameUrl", "onPageLoadErrorPage", "url", "onPageLoadFinished", "onPageStarted", "onPause", "onResume", "onStart", "onStop", "onWindowFocusChanged", "hasFocus", "registPlannerReceiver", "registPluginLoadReceiver", "registerNextPageReceiver", "returnAchievement", "sendEbookUploadInfoBroadcast", "setBackEnable", "enable", "shouldOverrideUrlLoading", "webView", "Landroid/webkit/WebView;", "showExitDialog", "showGameExitDialog", "showTranslateDialog", "paramBookId", "paramTranslateType", "paramContent", "webview_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class WebViewLandscapeActivity extends StateBarLessActivity<ActivityWebviewShowBinding> implements ExtraWebViewListener {
   public Map<Integer, View> _$_findViewCache;
   private BookAssistProvider bookAssist;
   private EyeProtectionProvider eyeProtection;
   private boolean isCanClose;
   private boolean isClose;
   private boolean isInitOk;
   private boolean isShowErrorUrl;
   private Job mEbookUploadInfoJob;
   private int mGameStatus;
   private HashMap<String, String> mHeaders;
   private HomeKeyReceiver mHomeKeyReceiver;
   private final BroadcastReceiver mNextPageReceiver;
   private final BroadcastReceiver mPlannerReceiver;
   private VolumeChangeUtil mVolumeChangeUtil;
   private EnCommonTipsDialog mVolumeDialog;
   private WebSetting mWebSetting;
   private WebType mWebType;
   private boolean mbackEnable;
   private final NetChangeWatcher netChangeWatcher;
   private final BroadcastReceiver receiver;
   private final CoroutineScope scope;
   private final Lazy tpWebView$delegate;

   public WebViewLandscapeActivity() {
      this._$_findViewCache = (Map)(new LinkedHashMap());
      super();
      this.mWebType = WebType.WEB;
      this.netChangeWatcher = new NetChangeWatcher();
      this.isCanClose = true;
      this.mbackEnable = true;
      this.tpWebView$delegate = LazyKt.lazy((Function0)(new Function0<TPWebView>(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public final TPWebView invoke() {
            Context var1 = this.this$0.getApplicationContext();
            Intrinsics.checkNotNullExpressionValue(var1, "applicationContext");
            return new TPWebView(var1);
         }
      }));
      this.mHeaders = new HashMap();
      this.scope = CoroutineScopeKt.CoroutineScope(JobKt.Job$default((Job)null, 1, (Object)null).plus((CoroutineContext)Dispatchers.getMain()));
      this.receiver = (BroadcastReceiver)(new BroadcastReceiver(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onReceive(Context var1, Intent var2) {
            Object var3 = null;
            String var4;
            if (var2 != null) {
               var4 = var2.getAction();
            } else {
               var4 = null;
            }

            if (Intrinsics.areEqual((Object)"av_action_node_resource_download_finish", (Object)var4) && !this.this$0.isFinishing() && !this.this$0.isDestroyed()) {
               Boolean var5 = (Boolean)var3;
               if (var2 != null) {
                  var5 = var2.getBooleanExtra("isSuccess", false);
               }

               if (var5) {
                  L.d("WebViewLandscapeActivity:cocos批量资源下载成功");
                  this.this$0.callJSMethod("localResourceReady");
               } else {
                  L.d("WebViewLandscapeActivity:cocos批量资源下载失败");
                  this.this$0.callJSMethod("localResourceError");
               }
            }

         }
      });
      this.mPlannerReceiver = (BroadcastReceiver)(new BroadcastReceiver(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onReceive(Context var1, Intent var2) {
            String var3;
            if (var2 != null) {
               var3 = var2.getAction();
            } else {
               var3 = null;
            }

            if (Intrinsics.areEqual((Object)"planner_action_finish_orderly_task", (Object)var3) && !this.this$0.isFinishing() && !this.this$0.isDestroyed()) {
               this.this$0.setRequestedOrientation(1);
               this.this$0.finish();
            }

         }
      });
      this.mNextPageReceiver = (BroadcastReceiver)(new BroadcastReceiver(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public void onReceive(Context var1, Intent var2) {
            String var3;
            if (var2 != null) {
               var3 = var2.getAction();
            } else {
               var3 = null;
            }

            if (Intrinsics.areEqual((Object)"plugin_action_jump_finished", (Object)var3) && !this.this$0.isFinishing() && !this.this$0.isDestroyed()) {
               Log.e("openNextPage", "接收到目标页面打开的结果消息");
               if (this.this$0.isInitOk && this.this$0.mWebType == WebType.AUDIOVISUAL_GAME) {
                  this.this$0.finishSkipOrientation();
               }
            }

         }
      });
   }

   private final void ebookBack() {
      Job var3 = this.mEbookUploadInfoJob;
      boolean var2 = false;
      boolean var1;
      if (var3 != null && var3.isActive()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         var3 = this.mEbookUploadInfoJob;
         if (var3 != null) {
            DefaultImpls.cancel$default(var3, (CancellationException)null, 1, (Object)null);
         }

         this.mEbookUploadInfoJob = null;
      }

      WebSetting var4 = this.mWebSetting;
      var1 = var2;
      if (var4 != null) {
         var1 = var2;
         if (var4.isEnableEBookWebLeavePageUploadReadInfo()) {
            var1 = true;
         }
      }

      if (var1) {
         this.sendEbookUploadInfoBroadcast();
      }

      this.closeWin();
   }

   private final void finishSkipOrientation() {
      BuildersKt.launch$default(this.scope, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               this.this$0.getTpWebView().setVisibility(4);
               this.this$0.finish();
               this.this$0.getTpWebView().reload();
               L.e("webview finish 调用, 不设置恢复竖屏");
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   private final TPWebView getTpWebView() {
      return (TPWebView)this.tpWebView$delegate.getValue();
   }

   private final void initSysHomeListener() {
      WebSetting var2 = this.mWebSetting;
      boolean var1 = true;
      if (var2 == null || !var2.isEnableMonitorSysHome()) {
         var1 = false;
      }

      if (var1) {
         UtilExtsKt.nullTo(this.mHomeKeyReceiver, (Function0)(new Function0<Unit>(this) {
            final WebViewLandscapeActivity this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke() {
               this.this$0.mHomeKeyReceiver = new HomeKeyReceiver();
            }
         }));
         IntentFilter var3 = new IntentFilter("android.intent.action.CLOSE_SYSTEM_DIALOGS");
         this.registerReceiver((BroadcastReceiver)this.mHomeKeyReceiver, var3);
         HomeKeyReceiver var4 = this.mHomeKeyReceiver;
         if (var4 != null) {
            var4.setHomeKeyListener((HomeKeyReceiver.HomeKeyListener)(new HomeKeyReceiver.HomeKeyListener(this) {
               final WebViewLandscapeActivity this$0;

               {
                  this.this$0 = var1;
               }

               public void onHomeKeyPressed() {
                  this.this$0.callJSMethod("onClickSysHome");
               }
            }));
         }
      }

   }

   private final void registPlannerReceiver() {
      if (InternationalConfig.getStatus("planner")) {
         IntentFilter var1 = new IntentFilter();
         var1.addAction("planner_action_finish_orderly_task");
         this.registerReceiver(this.mPlannerReceiver, var1);
      }

   }

   private final void registPluginLoadReceiver() {
      if (this.mWebType == WebType.AUDIOVISUAL_GAME) {
         IntentFilter var1 = new IntentFilter();
         var1.addAction("av_action_node_resource_download_finish");
         this.registerReceiver(this.receiver, var1);
      }

   }

   private final void registerNextPageReceiver() {
      IntentFilter var1 = new IntentFilter();
      var1.addAction("plugin_action_jump_finished");
      this.registerReceiver(this.mNextPageReceiver, var1);
   }

   private final void sendEbookUploadInfoBroadcast() {
      Intent var3 = new Intent();
      var3.setAction("ebook.intent.action.UPLOAD_INFO");
      WebSetting var1 = this.mWebSetting;
      String var4;
      if (var1 != null) {
         var4 = var1.getEbookId();
      } else {
         var4 = null;
      }

      String var2 = var4;
      if (var4 == null) {
         var2 = "";
      }

      var3.putExtra("ebook.intent.extra.EBOOK_ID", var2);
      this.sendBroadcast(var3);
   }

   private final void showExitDialog() {
   }

   private final void showGameExitDialog() {
   }

   public void _$_clearFindViewByIdCache() {
      this._$_findViewCache.clear();
   }

   public View _$_findCachedViewById(int var1) {
      Map var4 = this._$_findViewCache;
      View var3 = (View)var4.get(var1);
      View var2 = var3;
      if (var3 == null) {
         var2 = this.findViewById(var1);
         if (var2 != null) {
            var4.put(var1, var2);
         } else {
            var2 = null;
         }
      }

      return var2;
   }

   public final void callJSMethod(GameStatus var1) {
      Intrinsics.checkNotNullParameter(var1, "gameStatus");
      this.mGameStatus = var1.getIndex();
      this.callJSMethod(var1.getAliasName(), (String)null);
   }

   public void callJSMethod(String var1) {
      this.callJSMethod(var1, (String)null);
   }

   public void callJSMethod(String var1, String var2) {
      if (var2 == null) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append("()");
         var1 = var4.toString();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(var1);
         var3.append('(');
         var3.append(var2);
         var3.append(')');
         var1 = var3.toString();
      }

      this.exec((Function0)(new Function0<Unit>(this, var1) {
         final String $jsCmd;
         final WebViewLandscapeActivity this$0;

         // $FF: synthetic method
         public static void $r8$lambda$wINX7RJ_MP9yDR0gUM55Xq5RAF4(String var0, String var1) {
            invoke$lambda-0(var0, var1);
         }

         {
            this.this$0 = var1;
            this.$jsCmd = var2;
         }

         private static final void invoke$lambda_0/* $FF was: invoke$lambda-0*/(String var0, String var1) {
            Intrinsics.checkNotNullParameter(var0, "$jsCmd");
            StringBuilder var2 = new StringBuilder();
            var2.append(var0);
            var2.append("  ");
            var2.append(var1);
            L.el("return", var2.toString());
         }

         public final void invoke() {
            TPWebView var2 = this.this$0.getTpWebView();
            String var1 = this.$jsCmd;
            var2.evaluateJavascript(var1, new WebViewLandscapeActivity$callJSMethod$1$$ExternalSyntheticLambda0(var1));
         }
      }));
   }

   public String callJSMethodForValue(String var1) {
      Ref.ObjectRef var2 = new Ref.ObjectRef();
      this.exec((Function0)(new Function0<Unit>(this, var1, var2) {
         final Ref.ObjectRef<String> $backValue;
         final String $method;
         final WebViewLandscapeActivity this$0;

         // $FF: synthetic method
         public static void $r8$lambda$bDeXMFq5MfDQap2l3UJAInW78ao(Ref.ObjectRef var0, String var1, String var2) {
            invoke$lambda-0(var0, var1, var2);
         }

         {
            this.this$0 = var1;
            this.$method = var2;
            this.$backValue = var3;
         }

         private static final void invoke$lambda_0/* $FF was: invoke$lambda-0*/(Ref.ObjectRef var0, String var1, String var2) {
            Intrinsics.checkNotNullParameter(var0, "$backValue");
            var0.element = var2;
            StringBuilder var3 = new StringBuilder();
            var3.append(var1);
            var3.append("  ");
            var3.append(var2);
            L.el("return", var3.toString());
         }

         public final void invoke() {
            TPWebView var1 = this.this$0.getTpWebView();
            StringBuilder var2 = new StringBuilder();
            var2.append(this.$method);
            var2.append("()");
            var1.evaluateJavascript(var2.toString(), new WebViewLandscapeActivity$callJSMethodForValue$1$$ExternalSyntheticLambda0(this.$backValue, this.$method));
         }
      }));
      return (String)var2.element;
   }

   public void closeWin() {
      this.isClose = true;
      this.finish();
      L.e("Webview closeWin finish 调用");
   }

   public void connectError() {
   }

   public void finish() {
      this.setRequestedOrientation(1);
      this.getTpWebView().setVisibility(4);
      super.finish();
      this.getTpWebView().reload();
      L.e("webview finish 调用");
   }

   public int getGameStatus() {
      return this.mGameStatus;
   }

   public int getLayoutId() {
      return R.layout.activity_webview_show;
   }

   public long getStaySeconds() {
      return this.getDurationTime();
   }

   public void initArgus() {
      Intent var1;
      WebSetting var5;
      String var7;
      label57: {
         super.initArgus();
         var1 = this.getIntent();
         if (var1 != null) {
            Bundle var2 = var1.getExtras();
            if (var2 != null) {
               if (TextUtils.isEmpty((CharSequence)var2.getString("webSettingKeyJson"))) {
                  var5 = (WebSetting)var2.getSerializable("webSettingKey");
               } else {
                  JsonUtil var6 = JsonUtil.INSTANCE;
                  var7 = String.valueOf(var2.getString("webSettingKeyJson"));
                  Gson var8 = var6.getMMapGson();
                  Object var9;
                  if (var8 != null) {
                     var9 = var8.fromJson(var7, (new TypeToken<WebSetting>() {
                     }).getType());
                  } else {
                     var9 = null;
                  }

                  var5 = (WebSetting)var9;
               }
               break label57;
            }
         }

         var5 = null;
      }

      this.mWebSetting = var5;
      var1 = this.getIntent();
      if (var1 != null) {
         Bundle var13 = var1.getExtras();
         if (var13 != null) {
            var13 = var13.getBundle("webview_settings_headers");
            if (var13 != null) {
               Set var10 = var13.keySet();
               Intrinsics.checkNotNullExpressionValue(var10, "keySet()");
               Iterator var3 = ((Iterable)var10).iterator();

               while(var3.hasNext()) {
                  var7 = (String)var3.next();
                  Map var4 = (Map)this.mHeaders;
                  Intrinsics.checkNotNullExpressionValue(var7, "it");
                  var4.put(var7, String.valueOf(var13.get(var7)));
               }
            }
         }
      }

      var5 = this.mWebSetting;
      if (var5 != null) {
         WebType var11 = var5.getWebType();
         Intrinsics.checkNotNullExpressionValue(var11, "webType");
         this.mWebType = var11;
         if (var11 != WebType.WEB) {
            Window var12 = this.getWindow();
            if (var12 != null) {
               Intrinsics.checkNotNullExpressionValue(var12, "window");
               WindowKt.hideSystemUI(var12);
               WindowKt.addOnGlobalLayoutListener(var12);
            }
         }

         if (this.mWebType != WebType.ETP_WEB) {
            L.d("open etp");
         }

         if (this.mWebType == WebType.AUDIOVISUAL_GAME) {
            ((ClockProvider)ARouter.getInstance().navigation(ClockProvider.class)).showLearnClockDialog(false);
         }

         if (this.mWebType == WebType.EBOOK_WEB && var5.isEnableEBookWebUploadReadInfo()) {
            this.mEbookUploadInfoJob = BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, this, (Continuation)null) {
               final WebSetting $this_run;
               private Object L$0;
               int label;
               final WebViewLandscapeActivity this$0;

               {
                  this.$this_run = var1;
                  this.this$0 = var2;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  Function2 var3 = new <anonymous constructor>(this.$this_run, this.this$0, var2);
                  var3.L$0 = var1;
                  return (Continuation)var3;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  CoroutineScope var5;
                  <undefinedtype> var8;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var5 = (CoroutineScope)this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var8 = this;
                     this.this$0.sendEbookUploadInfoBroadcast();
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var5 = (CoroutineScope)this.L$0;
                     var8 = this;
                  }

                  while(CoroutineScopeKt.isActive(var5)) {
                     Long var7 = var8.$this_run.getEbookWebUploadReadInfoTimeInterval();
                     Intrinsics.checkNotNullExpressionValue(var7, "ebookWebUploadReadInfoTimeInterval");
                     long var3 = ((Number)var7).longValue();
                     Continuation var9 = (Continuation)var8;
                     var8.L$0 = var5;
                     var8.label = 1;
                     if (DelayKt.delay(var3, var9) == var6) {
                        return var6;
                     }

                     var8.this$0.sendEbookUploadInfoBroadcast();
                  }

                  return Unit.INSTANCE;
               }
            }), 2, (Object)null);
         }
      }

   }

   public void initData() {
      this.eyeProtection = (EyeProtectionProvider)ARouter.getInstance().navigation(EyeProtectionProvider.class);
      this.bookAssist = (BookAssistProvider)ARouter.getInstance().navigation(BookAssistProvider.class);
      this.registPlannerReceiver();
      this.registerNextPageReceiver();
      this.registPluginLoadReceiver();
      this.initVolumeListener();
      this.initSysHomeListener();
   }

   public void initObserve() {
      LDBus var2 = LDBus.INSTANCE;
      LifecycleOwner var1 = (LifecycleOwner)this;
      var2.multiObservers(var1, "plugin_action_jump_finished", (Function1)(new Function1<Object, Unit>(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            if (var1 instanceof PluginMsgEntity) {
               Log.e("openNextPage", "接收到目标页面打开的结果消息");
               if (this.this$0.isInitOk && this.this$0.mWebType == WebType.AUDIOVISUAL_GAME && !TPSKV.INSTANCE.getIsMedEnterAudiovisual()) {
                  this.this$0.setRequestedOrientation(1);
                  this.this$0.finish();
               }
            }

         }
      }));
      LDBus.INSTANCE.observer("web_reload", (Function1)(new Function1<Object, Unit>(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            this.this$0.getTpWebView().reload();
         }
      }));
      LDBus.INSTANCE.multiObservers(var1, "ld_bus_key_med_enter_audiovisual_game_result", (Function1)(new Function1<Object, Unit>(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke(Object var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            StringBuilder var2 = new StringBuilder();
            var2.append("observer msg is ");
            var2.append(JsonUtil.INSTANCE.toJson(var1));
            L.e(var2.toString());
            if (this.this$0.mWebType == WebType.AUDIOVISUAL_GAME) {
               L.e("接收插件跳转的LDBus");
               if (this.this$0.isInitOk) {
                  Exception var10000;
                  label47: {
                     boolean var10001;
                     String var7;
                     label48: {
                        try {
                           if (var1 instanceof PluginMsgEntity) {
                              var7 = ((PluginMsgEntity)var1).getParams();
                              break label48;
                           }
                        } catch (Exception var6) {
                           var10000 = var6;
                           var10001 = false;
                           break label47;
                        }

                        try {
                           var7 = var1.toString();
                        } catch (Exception var5) {
                           var10000 = var5;
                           var10001 = false;
                           break label47;
                        }
                     }

                     CommonInteraction var9;
                     try {
                        var9 = this.this$0.getTpWebView().getCommonInteraction();
                     } catch (Exception var4) {
                        var10000 = var4;
                        var10001 = false;
                        break label47;
                     }

                     if (var9 == null) {
                        return;
                     }

                     try {
                        ((AudioVisualGameInteraction)var9).closeWinAfterData(Intrinsics.areEqual((Object)var7, (Object)"1"));
                        return;
                     } catch (Exception var3) {
                        var10000 = var3;
                        var10001 = false;
                     }
                  }

                  Exception var8 = var10000;
                  var8.printStackTrace();
               }
            }

         }
      }));
   }

   public void initView() {
      ARouter.getInstance().inject(this);
      LinearLayout.LayoutParams var4 = new LinearLayout.LayoutParams(-1, -1);
      ((ActivityWebviewShowBinding)this.getBinding()).rootLayout.addView((View)this.getTpWebView(), (ViewGroup.LayoutParams)var4);
      WebSetting var6 = this.mWebSetting;
      byte var2 = 0;
      boolean var3;
      if (var6 != null) {
         var3 = var6.isTitleBar();
      } else {
         var3 = false;
      }

      this.hideHeader(var3);
      var6 = this.mWebSetting;
      String var7;
      if (var6 != null) {
         var7 = var6.getTitle();
      } else {
         var7 = null;
      }

      this.updateTitleText(var7);
      this.getTpWebView().setHeaders(this.mHeaders);
      this.getTpWebView().setWebAttribute((Context)this, this.mWebSetting, (WebViewListener)this);
      var6 = this.mWebSetting;
      boolean var1;
      if (var6 != null && var6.isKeepScreenOn()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         this.getWindow().addFlags(128);
      }

      var6 = this.mWebSetting;
      if (var6 != null) {
         Intrinsics.checkNotNull(var6);
         byte var5 = var2;
         if (var6.getScreenOrientation() == 0) {
            var5 = 1;
         }

         this.setRequestedOrientation(var5);
      }

   }

   public final void initVolumeListener() {
      WebSetting var4 = this.mWebSetting;
      boolean var3 = true;
      if (var4 == null || !var4.isVolumeListener()) {
         var3 = false;
      }

      if (var3) {
         VolumeChangeUtil var8;
         if (this.mVolumeChangeUtil == null) {
            this.mVolumeChangeUtil = new VolumeChangeUtil((Activity)this);
            var4 = this.mWebSetting;
            if (var4 != null) {
               double var1 = var4.getVolumeMultiple();
               var8 = this.mVolumeChangeUtil;
               if (var8 != null) {
                  var8.setSound(var1);
               }
            }
         }

         var8 = this.mVolumeChangeUtil;
         if (var8 != null) {
            var8.registerReceiver();
         }

         if (this.mVolumeDialog == null) {
            Context var6;
            DialogEnCommonType var7;
            String var10;
            label32: {
               var6 = (Context)this;
               var7 = DialogEnCommonType.LANDSCAPE_GAME_ONE;
               var4 = this.mWebSetting;
               if (var4 != null) {
                  String var5 = var4.getVolumeTooLowTip();
                  var10 = var5;
                  if (var5 != null) {
                     break label32;
                  }
               }

               var10 = ResourceUtils.getString(R.string.text_cannot_be_empty);
            }

            DialogEnCommonInput var9 = new DialogEnCommonInput(var7, (String)null, var10, (DialogStyles)null, ResourceUtils.getString(R.string.ok), (String)null, 42, (DefaultConstructorMarker)null);
            var9.setContentGravity(17);
            var9.setCanceledOnTouchOutside(false);
            var9.setCancelable(false);
            Unit var11 = Unit.INSTANCE;
            this.mVolumeDialog = new EnCommonTipsDialog(var6, var9, (Function2)(new Function2<EnCommonTipsDialog, DialogButtonType, Unit>(this) {
               final WebViewLandscapeActivity this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(EnCommonTipsDialog var1, DialogButtonType var2) {
                  Intrinsics.checkNotNullParameter(var1, "<anonymous parameter 0>");
                  Intrinsics.checkNotNullParameter(var2, "dbt");
                  int var3 = null.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
                  boolean var4 = true;
                  if (var3 == 1) {
                     VolumeChangeUtil var5 = this.this$0.mVolumeChangeUtil;
                     if (var5 != null) {
                        var3 = var5.getCurSound();
                     } else {
                        var3 = 0;
                     }

                     if (var3 > 0) {
                        var1 = this.this$0.mVolumeDialog;
                        if (var1 != null) {
                           var1.dismiss();
                        }
                     } else {
                        var5 = this.this$0.mVolumeChangeUtil;
                        boolean var6;
                        if (var5 != null && var5.getCurSound() == -999) {
                           var6 = true;
                        } else {
                           var6 = false;
                        }

                        if (!var6) {
                           var5 = this.this$0.mVolumeChangeUtil;
                           if (var5 != null) {
                              var5.setNormalSound();
                           }

                           var5 = this.this$0.mVolumeChangeUtil;
                           if (var5 != null && var5.getSystemCurSound()) {
                              var6 = var4;
                           } else {
                              var6 = false;
                           }

                           if (!var6) {
                              L.i("当前设备音量太低，请增加音量后继续操作");
                              UIExtsKt.toast$default((Activity)this.this$0, ResourceUtils.getString(R.string.web_special_user_exit), 0, 2, (Object)null);
                           }
                        }
                     }
                  }

               }

               // $FF: synthetic class
               @Metadata(
                  k = 3,
                  mv = {1, 6, 0},
                  xi = 48
               )
               public final class WhenMappings {
                  public static final int[] $EnumSwitchMapping$0;

                  static {
                     int[] var0 = new int[DialogButtonType.values().length];
                     var0[DialogButtonType.SURE.ordinal()] = 1;
                     $EnumSwitchMapping$0 = var0;
                  }
               }
            }));
         }

         var8 = this.mVolumeChangeUtil;
         if (var8 != null) {
            var8.setVolumeChangeListener((VolumeChangeUtil.VolumeChangeListener)(new VolumeChangeUtil.VolumeChangeListener(this) {
               final WebViewLandscapeActivity this$0;

               {
                  this.this$0 = var1;
               }

               public void onVolumeChanged(int var1) {
                  if (this.this$0.mVolumeDialog != null) {
                     EnCommonTipsDialog var4;
                     if (var1 > 0) {
                        if (var1 == 999) {
                           VolumeChangeUtil var2 = this.this$0.mVolumeChangeUtil;
                           boolean var3 = true;
                           if (var2 == null || !var2.getSystemCurSound()) {
                              var3 = false;
                           }

                           if (!var3) {
                              var4 = this.this$0.mVolumeDialog;
                              if (var4 != null) {
                                 var4.show();
                              }

                              return;
                           }
                        }

                        var4 = this.this$0.mVolumeDialog;
                        if (var4 != null) {
                           var4.dismiss();
                        }
                     } else if (var1 != -999) {
                        var4 = this.this$0.mVolumeDialog;
                        if (var4 != null) {
                           var4.show();
                        }
                     }
                  }

               }
            }));
         }
      }

   }

   public void isCanClose(boolean var1) {
      this.isCanClose = var1;
   }

   protected void onCreate(Bundle var1) {
      Boolean var5 = AppManagerKt.isPlugin();
      boolean var4 = true;
      boolean var3 = true;
      if (Intrinsics.areEqual((Object)var5, (Object)true)) {
         L.d("webview 插件");
         Window var7 = this.getWindow();
         if (var7 != null) {
            var7.setBackgroundDrawableResource(R.color.white);
            this.setTheme(R.style.Theme_AppCompat_NoActionBar);
         }
      }

      boolean var2;
      CharSequence var6;
      String var8;
      StringBuilder var9;
      if (TPSKV.INSTANCE.getIsMedEnterAudiovisual()) {
         LDBus.INSTANCE.sendSpecialPlugin((String)null, "home_hide_med_jump_av_game_loading", "");
         var8 = this.getIntent().getStringExtra("fromPackage");
         var6 = (CharSequence)var8;
         var2 = var3;
         if (var6 != null) {
            if (StringsKt.isBlank(var6)) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }

         if (var2) {
            L.d("通知书籍(或webview) 视听下一个环节游戏打开成功");
            LDBus.INSTANCE.sendSpecialPlugin((String)null, "ld_bus_key_med_enter_audiovisual_game_result", "1");
         } else {
            var9 = new StringBuilder();
            var9.append("通知 ");
            var9.append(var8);
            var9.append(" 视听下一个环节游戏打开成功");
            L.d(var9.toString());
            LDBus.INSTANCE.sendSpecialPlugin(var8, "ld_bus_key_med_enter_audiovisual_game_result", "1");
         }
      } else {
         var8 = this.getIntent().getStringExtra("fromPackage");
         var6 = (CharSequence)var8;
         var2 = var4;
         if (var6 != null) {
            if (StringsKt.isBlank(var6)) {
               var2 = var4;
            } else {
               var2 = false;
            }
         }

         if (var2) {
            L.d("通知宿主 下一个页面打开了，可以关闭自身了");
            LDBus.INSTANCE.sendSpecialPlugin((String)null, "plugin_action_jump_finished", "");
         } else {
            var9 = new StringBuilder();
            var9.append("通知 ");
            var9.append(var8);
            var9.append(" 下一个页面打开了，可以关闭自身了");
            L.d(var9.toString());
            LDBus.INSTANCE.sendSpecialPlugin(var8, "plugin_action_jump_finished", "");
         }
      }

      super.onCreate(var1);
   }

   protected void onDestroy() {
      WebSetting var3 = this.mWebSetting;
      boolean var2 = false;
      boolean var1;
      if (var3 != null && var3.isVolumeListener()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         EnCommonTipsDialog var8 = this.mVolumeDialog;
         if (var8 != null) {
            var8.dismiss();
         }

         VolumeChangeUtil var9 = this.mVolumeChangeUtil;
         if (var9 != null) {
            var9.unregisterReceiver();
         }
      }

      L.e("webview onDestroy 调用 start");
      this.callJSMethod("onForceExitByNet");
      TPWebView var10 = this.getTpWebView();
      var10.release();
      var10.stopLoading();
      var10.getSettings().setJavaScriptEnabled(false);
      var10.clearHistory();
      var10.clearView();
      var10.removeAllViews();
      var10.destroy();
      if (this.mWebType == WebType.AUDIOVISUAL_GAME) {
         ((ClockProvider)ARouter.getInstance().navigation(ClockProvider.class)).showLearnClockDialog(true);

         try {
            this.unregisterReceiver(this.receiver);
         } catch (Exception var7) {
            var7.printStackTrace();
         }
      }

      if (InternationalConfig.getStatus("planner")) {
         try {
            this.unregisterReceiver(this.mPlannerReceiver);
         } catch (Exception var6) {
            var6.printStackTrace();
         }
      }

      try {
         this.unregisterReceiver(this.mNextPageReceiver);
      } catch (Exception var5) {
         var5.printStackTrace();
      }

      var3 = this.mWebSetting;
      if (var3 != null && var3.isEnableMonitorSysHome()) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         try {
            this.unregisterReceiver((BroadcastReceiver)this.mHomeKeyReceiver);
         } catch (Exception var4) {
            var4.printStackTrace();
         }
      }

      LDBus.INSTANCE.remove("web_reload");
      Job var11 = this.mEbookUploadInfoJob;
      var1 = var2;
      if (var11 != null) {
         var1 = var2;
         if (var11.isActive()) {
            var1 = true;
         }
      }

      if (var1) {
         var11 = this.mEbookUploadInfoJob;
         if (var11 != null) {
            DefaultImpls.cancel$default(var11, (CancellationException)null, 1, (Object)null);
         }

         this.mEbookUploadInfoJob = null;
      }

      super.onDestroy();
      CoroutineScopeKt.cancel$default(this.scope, (CancellationException)null, 1, (Object)null);
      L.e("webview onDestroy 调用 end");
   }

   public boolean onKeyDown(int var1, KeyEvent var2) {
      boolean var4 = this.isClose;
      boolean var3 = true;
      StringBuilder var7;
      if (var4) {
         var7 = new StringBuilder();
         var7.append("webview onKeyDown isClose=");
         var7.append(this.isClose);
         var7.append(" return ");
         L.e(var7.toString());
         return true;
      } else {
         if (var1 == 4) {
            if (!this.mbackEnable) {
               var7 = new StringBuilder();
               var7.append("webview onKeyDown mbackEnable=");
               var7.append(this.mbackEnable);
               var7.append(" return");
               L.e(var7.toString());
               return true;
            }

            if ((this.getTpWebView().canGoBack() || !this.isCanClose) && !this.isShowErrorUrl) {
               StringBuilder var8 = new StringBuilder();
               var8.append("webview onKeyDown tpWebView.canGoBack()=");
               var8.append(this.getTpWebView().canGoBack());
               var8.append(" isCanClose=");
               var8.append(this.isCanClose);
               var8.append(" isShowErrorUrl=");
               var8.append(this.isShowErrorUrl);
               L.e(var8.toString());
               if (this.mWebType == WebType.EBOOK_WEB) {
                  this.ebookBack();
                  super.onKeyDown(var1, var2);
               } else if (this.mWebType != WebType.PAYMENT_WEB && this.mWebType != WebType.WEB_OTHER) {
                  BuildersKt.async$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
                     int label;
                     final WebViewLandscapeActivity this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.this$0, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                        } else {
                           ResultKt.throwOnFailure(var1);
                           Continuation var4 = (Continuation)this;
                           this.label = 1;
                           if (DelayKt.delay(20L, var4) == var3) {
                              return var3;
                           }
                        }

                        this.this$0.callJSMethod("onPageBack");
                        return Unit.INSTANCE;
                     }
                  }), 3, (Object)null);
               } else {
                  this.closeWin();
               }
            } else if (this.mWebType == WebType.ETP_WEB) {
               this.showExitDialog();
            } else if (this.mWebType != WebType.GAME_WEB && this.mWebType != WebType.LISTEN_SPEAK_WRITE_GAME && this.mWebType != WebType.FLASHCARD_GAME && this.mWebType != WebType.AUDIOVISUAL_GAME) {
               if (this.mWebType == WebType.CHINESE_GAME) {
                  this.callJSMethod("onForceExitByNet");
                  BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, var1, var2, (Continuation)null) {
                     final KeyEvent $event;
                     final int $keyCode;
                     int label;
                     final WebViewLandscapeActivity this$0;

                     {
                        this.this$0 = var1;
                        this.$keyCode = var2;
                        this.$event = var3;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.this$0, this.$keyCode, this.$event, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var2 = this.label;
                        if (var2 != 0) {
                           if (var2 != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           ResultKt.throwOnFailure(var1);
                        } else {
                           ResultKt.throwOnFailure(var1);
                           Continuation var4 = (Continuation)this;
                           this.label = 1;
                           if (DelayKt.delay(400L, var4) == var3) {
                              return var3;
                           }
                        }

                        this.this$0.closeWin();
                        this.this$0.onKeyDown(this.$keyCode, this.$event);
                        L.e("webview onKeyDown no type call onForceExitByNet");
                        return Unit.INSTANCE;
                     }
                  }), 3, (Object)null);
               } else if (this.mWebType == WebType.EBOOK_WEB) {
                  this.ebookBack();
                  super.onKeyDown(var1, var2);
               } else {
                  this.callJSMethod("onForceExitByNet");
                  this.finish();
                  super.onKeyDown(var1, var2);
                  L.e("webview onKeyDown no type call onForceExitByNet");
               }
            } else {
               this.callJSMethod(GameStatus.ON_PAUSE);
               Context var6 = (Context)this;
               DialogEnCommonInput var5 = new DialogEnCommonInput(DialogEnCommonType.LANDSCAPE_GAME_TWO, ResourceUtils.getString(R.string.prompt), ResourceUtils.getString(R.string.web_special_user_exit), (DialogStyles)null, ResourceUtils.getString(R.string.sure), ResourceUtils.getString(R.string.cancel), 8, (DefaultConstructorMarker)null);
               var5.setContentGravity(17);
               var5.setCanceledOnTouchOutside(false);
               var5.setCancelable(false);
               (new EnCommonTipsDialog(var6, var5, (Function2)(new Function2<EnCommonTipsDialog, DialogButtonType, Unit>(this) {
                  final WebViewLandscapeActivity this$0;

                  {
                     this.this$0 = var1;
                  }

                  public final void invoke(EnCommonTipsDialog var1, DialogButtonType var2) {
                     Intrinsics.checkNotNullParameter(var1, "<anonymous parameter 0>");
                     Intrinsics.checkNotNullParameter(var2, "dbt");
                     int var3 = null.WhenMappings.$EnumSwitchMapping$0[var2.ordinal()];
                     if (var3 != 1) {
                        if (var3 == 2) {
                           TPSKV.INSTANCE.setIsDialogShowing(false);
                           this.this$0.callJSMethod("onForceExitByNet");
                           BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this.this$0), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
                              int label;
                              final WebViewLandscapeActivity this$0;

                              {
                                 this.this$0 = var1;
                              }

                              public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                 return (Continuation)(new <anonymous constructor>(this.this$0, var2));
                              }

                              public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                                 return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                              }

                              public final Object invokeSuspend(Object var1) {
                                 Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                 int var2 = this.label;
                                 if (var2 != 0) {
                                    if (var2 != 1) {
                                       throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                    }

                                    ResultKt.throwOnFailure(var1);
                                 } else {
                                    ResultKt.throwOnFailure(var1);
                                    Continuation var4 = (Continuation)this;
                                    this.label = 1;
                                    if (DelayKt.delay(400L, var4) == var3) {
                                       return var3;
                                    }
                                 }

                                 if (this.this$0.mWebType == WebType.AUDIOVISUAL_GAME) {
                                    IAVWebViewProvider var5 = (IAVWebViewProvider)ARouter.getInstance().navigation(IAVWebViewProvider.class);
                                    if (var5 != null) {
                                       var5.cancelNextOperate();
                                    }
                                 }

                                 this.this$0.closeWin();
                                 return Unit.INSTANCE;
                              }
                           }), 3, (Object)null);
                        }
                     } else {
                        TPSKV.INSTANCE.setIsDialogShowing(false);
                        this.this$0.callJSMethod(GameStatus.ON_RESUME);
                     }

                  }

                  // $FF: synthetic class
                  @Metadata(
                     k = 3,
                     mv = {1, 6, 0},
                     xi = 48
                  )
                  public final class WhenMappings {
                     public static final int[] $EnumSwitchMapping$0;

                     static {
                        int[] var0 = new int[DialogButtonType.values().length];
                        var0[DialogButtonType.CANCEL.ordinal()] = 1;
                        var0[DialogButtonType.SURE.ordinal()] = 2;
                        $EnumSwitchMapping$0 = var0;
                     }
                  }
               }))).show();
               TPSKV.INSTANCE.setIsDialogShowing(true);
            }
         } else {
            var3 = super.onKeyDown(var1, var2);
         }

         return var3;
      }
   }

   public void onOpenRace(String var1) {
      Intrinsics.checkNotNullParameter(var1, "gameUrl");
   }

   public void onPageLoadErrorPage(String var1) {
   }

   public void onPageLoadFinished(String var1) {
      boolean var2 = false;
      if (StringsKt.equals$default(var1, "file:///android_asset/no_net_error.html", false, 2, (Object)null) || StringsKt.equals$default(var1, "file:///android_asset/no_net_error_exit.html", false, 2, (Object)null)) {
         var2 = true;
      }

      this.isShowErrorUrl = var2;
   }

   public void onPageStarted(String var1) {
   }

   protected void onPause() {
      super.onPause();
      this.callJSMethod(GameStatus.ON_PAUSE);
      this.getTpWebView().onPause();
      this.callJSMethod(GameStatus.ON_STOP_WND);
      this.netChangeWatcher.stopWatcher();
   }

   protected void onResume() {
      super.onResume();
      WebSetting var3 = this.mWebSetting;
      if (var3 != null) {
         Intrinsics.checkNotNull(var3);
         byte var2;
         if (var3.getScreenOrientation() == 0) {
            var2 = 1;
         } else {
            var2 = 0;
         }

         this.setRequestedOrientation(var2);
         var3 = this.mWebSetting;
         Intrinsics.checkNotNull(var3);
         float var1;
         if (var3.getScreenOrientation() == 0) {
            var1 = 600.0F;
         } else {
            var1 = 885.0F;
         }

         if (this.mWebType == WebType.AUDIOVISUAL_GAME) {
            AutoSizeCompat.autoConvertDensityBaseOnWidth(this.getResources(), var1);
         }
      }

      var3 = this.mWebSetting;
      boolean var4;
      if (var3 != null && var3.isVolumeListener()) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         VolumeChangeUtil var5 = this.mVolumeChangeUtil;
         if (var5 != null && !var5.getSystemCurSound()) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4 && this.mVolumeDialog != null) {
            L.el("web-volume", "info-reflash");
            EnCommonTipsDialog var6 = this.mVolumeDialog;
            if (var6 != null) {
               var6.show();
            }
         }
      }

      this.callJSMethod(GameStatus.ON_START_WND);
      this.callJSMethod(GameStatus.ON_RESUME);
      this.getTpWebView().onResume();
      this.netChangeWatcher.watcher((NetChangeListener)(new NetChangeConnectListener(this) {
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
         }

         public void connected() {
         }

         public void disconnected() {
            WebSetting var1 = this.this$0.mWebSetting;
            WebType var2;
            if (var1 != null) {
               var2 = var1.getWebType();
            } else {
               var2 = null;
            }

            if (var2 == WebType.AUDIOVISUAL_GAME) {
               this.this$0.getTpWebView().loadExitHtml();
            }

            this.this$0.callJSMethod("onForceExitByNet");
         }

         public void mobileToWifi() {
            this.this$0.callJSMethod("mobileToWifi");
         }

         public void wifiToMobile() {
            this.this$0.callJSMethod("wifiToMobile");
         }
      }));
      var3 = this.mWebSetting;
      if (var3 != null && var3.isSupportEyeProtection()) {
         var4 = true;
      } else {
         var4 = false;
      }

      EyeProtectionProvider var7;
      if (var4) {
         var7 = this.eyeProtection;
         if (var7 != null) {
            var7.show(true, this.getClass().getSimpleName());
         }
      } else {
         var7 = this.eyeProtection;
         if (var7 != null) {
            var7.show(false, this.getClass().getSimpleName());
         }
      }

      this.isInitOk = true;
   }

   protected void onStart() {
      super.onStart();
      this.callJSMethod(GameStatus.ON_GAME_START);
   }

   protected void onStop() {
      super.onStop();
      this.callJSMethod(GameStatus.ON_GAME_STOP);
   }

   public void onWindowFocusChanged(boolean var1) {
      super.onWindowFocusChanged(var1);
      WebSetting var4 = this.mWebSetting;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4 != null) {
         var2 = var3;
         if (!var4.isWindowFocusChanged()) {
            var2 = true;
         }
      }

      if (var2 && var1) {
         Window var5 = this.getWindow();
         if (var5 != null) {
            WindowKt.hideSystemUILater(var5);
         }
      }

   }

   public void returnAchievement() {
   }

   public void setBackEnable(boolean var1) {
      this.mbackEnable = var1;
   }

   public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
      return false;
   }

   public void showTranslateDialog(String var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "paramBookId");
      Intrinsics.checkNotNullParameter(var3, "paramContent");
      ThreadManager.Companion.getINSTANCE().mainThread((Function0)(new Function0<Unit>(this, var1, var2, var3) {
         final String $paramBookId;
         final String $paramContent;
         final int $paramTranslateType;
         final WebViewLandscapeActivity this$0;

         {
            this.this$0 = var1;
            this.$paramBookId = var2;
            this.$paramTranslateType = var3;
            this.$paramContent = var4;
         }

         public final void invoke() {
            if (!this.this$0.isFinishing()) {
               BookAssistProvider var1 = this.this$0.bookAssist;
               if (var1 != null) {
                  com.tpln.core.router.provider.BookAssistProvider.DefaultImpls.showTranslateDialog$default(var1, (Context)this.this$0, this.$paramBookId, this.$paramTranslateType, this.$paramContent, (Function0)(new Function0<Unit>(this.this$0) {
                     final WebViewLandscapeActivity this$0;

                     {
                        this.this$0 = var1;
                     }

                     public final void invoke() {
                        this.this$0.callJSMethod("hideTranslateDialog");
                     }
                  }), false, 32, (Object)null);
               }
            }

         }
      }));
   }
}
