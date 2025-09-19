package com.tpln.core.base.ui.activity;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import androidx.appcompat.app.AppCompatActivity;
import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LifecycleRegistry;
import androidx.lifecycle.Lifecycle.State;
import androidx.viewbinding.ViewBinding;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.core.R;
import com.tpln.core.exts.ActivityKt;
import com.tpln.core.router.provider.ConnectionCallback;
import com.tpln.core.router.provider.IEyeProtectionProvider;
import com.tpln.core.router.provider.IMultiAppProvider;
import com.tpln.core.storage.TPSKV;
import com.tpln.core.utils.AppInstallUtilsKt;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.DateUtil;
import com.tpln.core.utils.L;
import com.tpln.core.utils.multilanguage.LanguageUtilKt;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000t\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0006\b&\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\u00020\u0003B\u0005¢\u0006\u0002\u0010\u0004J\u0012\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010(H\u0014J\b\u0010)\u001a\u00020&H&J\b\u0010*\u001a\u00020&H\u0004J\u0016\u0010+\u001a\u00020&2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020&0-H\u0016J\b\u0010.\u001a\u00020&H\u0016J\b\u0010/\u001a\u00020\u000bH\u0004J\b\u00100\u001a\u00020\u001eH'J\u0013\u0010!\u001a\u0002H1\"\u0004\b\u0001\u00101H\u0004¢\u0006\u0002\u00102J\u000f\u00103\u001a\u0004\u0018\u00010\u001eH\u0016¢\u0006\u0002\u00104J\u0010\u00105\u001a\u00020&2\u0006\u00106\u001a\u000207H\u0016J\b\u00108\u001a\u00020&H\u0016J\b\u00109\u001a\u00020&H&J\b\u0010:\u001a\u00020&H&J\b\u0010;\u001a\u00020&H&J\b\u0010<\u001a\u00020\rH\u0016J\b\u0010=\u001a\u00020\rH\u0016J\b\u0010>\u001a\u00020&H\u0002J\u0010\u0010?\u001a\u00020&2\u0006\u0010@\u001a\u00020\rH\u0002J\b\u0010A\u001a\u00020\u000bH\u0016J\u0012\u0010B\u001a\u00020&2\b\u0010C\u001a\u0004\u0018\u00010DH\u0014J\b\u0010E\u001a\u00020&H\u0014J\u0012\u0010F\u001a\u00020&2\b\u0010G\u001a\u0004\u0018\u00010HH\u0014J\b\u0010I\u001a\u00020&H\u0014J\b\u0010J\u001a\u00020&H\u0014J\b\u0010K\u001a\u00020&H\u0014J\b\u0010L\u001a\u00020&H\u0016J\u0010\u0010M\u001a\u00020&2\u0006\u00106\u001a\u000207H\u0002J\b\u0010N\u001a\u00020&H\u0016J\u0012\u0010O\u001a\u00020&2\b\b\u0002\u0010P\u001a\u00020\u000bH\u0016J\b\u0010Q\u001a\u00020RH\u0016J\u0010\u0010S\u001a\u00020&2\u0006\u0010T\u001a\u00020\rH\u0004J\b\u0010U\u001a\u00020&H\u0002J\u0014\u0010V\u001a\u00020&2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010HH\u0016J\b\u0010W\u001a\u00020&H\u0004R\u001b\u0010\u0005\u001a\u00028\u00008VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u00020\rX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u000e\u0010\u0012\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000R\u001d\u0010\u0014\u001a\u0004\u0018\u00010\u00158DX\u0084\u0084\u0002¢\u0006\f\n\u0004\b\u0018\u0010\t\u001a\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0019\u001a\u00020\u001aX\u0084\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u001eX\u0082\u000e¢\u0006\u0002\n\u0000R\u001c\u0010\u001f\u001a\u0004\u0018\u00010 X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006X"},
   d2 = {"Lcom/tpln/core/base/ui/activity/BaseActivity;", "T", "Landroidx/databinding/ViewDataBinding;", "Landroidx/appcompat/app/AppCompatActivity;", "()V", "binding", "getBinding", "()Landroidx/databinding/ViewDataBinding;", "binding$delegate", "Lkotlin/Lazy;", "durationTime", "", "hasAnim", "", "getHasAnim", "()Z", "setHasAnim", "(Z)V", "isMUnbindService", "lazyResume", "mEyeProtectionProvider", "Lcom/tpln/core/router/provider/IEyeProtectionProvider;", "getMEyeProtectionProvider", "()Lcom/tpln/core/router/provider/IEyeProtectionProvider;", "mEyeProtectionProvider$delegate", "mHandler", "Landroid/os/Handler;", "getMHandler", "()Landroid/os/Handler;", "normalFlag", "", "rootBinding", "Landroidx/viewbinding/ViewBinding;", "getRootBinding", "()Landroidx/viewbinding/ViewBinding;", "setRootBinding", "(Landroidx/viewbinding/ViewBinding;)V", "attachBaseContext", "", "newBase", "Landroid/content/Context;", "bindAction", "bindService", "exec", "function", "Lkotlin/Function0;", "finish", "getDurationTime", "getLayoutId", "ROOT", "()Ljava/lang/Object;", "getStatusColor", "()Ljava/lang/Integer;", "handlerMessage", "msg", "Landroid/os/Message;", "initArgus", "initData", "initObserve", "initView", "isKeepScreenOn", "isShowProtection", "keepScreenOn", "keepScreenOnOrOff", "isKeepOn", "keepScreenOnSpaceTime", "onCreate", "savedInstanceState", "Landroid/os/Bundle;", "onDestroy", "onNewIntent", "intent", "Landroid/content/Intent;", "onPause", "onResume", "onStart", "resumeRemoteData", "sendKeepOnMessage", "sensorsExposure", "sensorsLeave", "duration", "setTag", "", "showDistanceAlert", "isShow", "showProtection", "start", "unbindService", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class BaseActivity<T extends ViewDataBinding> extends AppCompatActivity {
   private final Lazy binding$delegate = ActivityKt.bind(this);
   private volatile long durationTime;
   private boolean hasAnim;
   private boolean isMUnbindService;
   private boolean lazyResume;
   private final Lazy mEyeProtectionProvider$delegate;
   private final Handler mHandler;
   private int normalFlag;
   private ViewBinding rootBinding;

   public BaseActivity() {
      this.mEyeProtectionProvider$delegate = LazyKt.lazy((Function0)null.INSTANCE);
      this.mHandler = (Handler)(new Handler(this, Looper.getMainLooper()) {
         final BaseActivity<T> this$0;

         {
            this.this$0 = var1;
         }

         public void handleMessage(Message var1) {
            Intrinsics.checkNotNullParameter(var1, "msg");
            super.handleMessage(var1);
            if (var1.what == -1234) {
               this.this$0.sendKeepOnMessage(var1);
            } else {
               this.this$0.handlerMessage(var1);
            }

         }
      });
   }

   private final void keepScreenOn() {
      if (this.isKeepScreenOn()) {
         Handler var2 = this.mHandler;
         Message var1 = Message.obtain();
         var1.what = -1234;
         var1.obj = true;
         var2.sendMessage(var1);
      }

   }

   private final void keepScreenOnOrOff(boolean var1) {
      if (var1) {
         this.getWindow().addFlags(128);
      } else {
         this.getWindow().clearFlags(128);
      }

   }

   private final void sendKeepOnMessage(Message var1) {
      if (this.isKeepScreenOn()) {
         if (Intrinsics.areEqual(var1.obj, true)) {
            this.keepScreenOnOrOff(true);
         } else {
            this.keepScreenOnOrOff(false);
         }

         Handler var2 = this.mHandler;
         var1 = Message.obtain();
         var1.what = -1234;
         var1.obj = false;
         var2.sendMessageDelayed(var1, this.keepScreenOnSpaceTime());
      }

   }

   // $FF: synthetic method
   public static void sensorsLeave$default(BaseActivity var0, long var1, int var3, Object var4) {
      if (var4 == null) {
         if ((var3 & 1) != 0) {
            var1 = 0L;
         }

         var0.sensorsLeave(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: sensorsLeave");
      }
   }

   private final void showProtection() {
      IEyeProtectionProvider var1 = this.getMEyeProtectionProvider();
      if (var1 != null) {
         var1.show(this.isShowProtection(), this.getClass().getSimpleName());
      }

   }

   // $FF: synthetic method
   public static void start$default(BaseActivity var0, Intent var1, int var2, Object var3) {
      if (var3 == null) {
         if ((var2 & 1) != 0) {
            var1 = null;
         }

         var0.start(var1);
      } else {
         throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: start");
      }
   }

   protected void attachBaseContext(Context var1) {
      if (!AppManagerKt.isInternationChannel() && !AppManagerKt.isFrenchInternationChannel()) {
         super.attachBaseContext(var1);
      } else {
         super.attachBaseContext(LanguageUtilKt.attachLanguageContext(var1));
      }

   }

   public abstract void bindAction();

   protected final void bindService() {
      if (!AppManagerKt.isInternationChannel()) {
         this.isMUnbindService = false;
         IEyeProtectionProvider var1 = this.getMEyeProtectionProvider();
         if (var1 != null) {
            var1.bindService((Context)this, (ConnectionCallback)(new ConnectionCallback(this) {
               final BaseActivity<T> this$0;

               {
                  this.this$0 = var1;
               }

               public void onConnection() {
                  L.d("onConnection");
                  this.this$0.showProtection();
               }

               public void onDisConnection() {
                  if (!this.this$0.isMUnbindService) {
                     this.this$0.bindService();
                  }

               }
            }));
         }
      }

   }

   public void exec(Function0<Unit> var1) {
      Intrinsics.checkNotNullParameter(var1, "function");
      BuildersKt.launch$default((CoroutineScope)LifecycleOwnerKt.getLifecycleScope((LifecycleOwner)this), (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final Function0<Unit> $function;
         int label;

         {
            this.$function = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$function, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label == 0) {
               ResultKt.throwOnFailure(var1);
               this.$function.invoke();
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }), 2, (Object)null);
   }

   public void finish() {
      super.finish();
      if (this.hasAnim) {
         this.overridePendingTransition(R.anim.in_from_left, R.anim.out_to_right);
      }

   }

   public T getBinding() {
      return (ViewDataBinding)this.binding$delegate.getValue();
   }

   protected final long getDurationTime() {
      return DateUtil.INSTANCE.systemCurrentTime() - this.durationTime;
   }

   public final boolean getHasAnim() {
      return this.hasAnim;
   }

   public abstract int getLayoutId();

   protected final IEyeProtectionProvider getMEyeProtectionProvider() {
      return (IEyeProtectionProvider)this.mEyeProtectionProvider$delegate.getValue();
   }

   protected final Handler getMHandler() {
      return this.mHandler;
   }

   public final ViewBinding getRootBinding() {
      return this.rootBinding;
   }

   protected final <ROOT> ROOT getRootBinding() {
      return (Object)this.rootBinding;
   }

   public Integer getStatusColor() {
      return null;
   }

   public void handlerMessage(Message var1) {
      Intrinsics.checkNotNullParameter(var1, "msg");
   }

   public void initArgus() {
      this.hasAnim = this.getIntent().getBooleanExtra("hasAnim", false);
   }

   public abstract void initData();

   public abstract void initObserve();

   public abstract void initView();

   public boolean isKeepScreenOn() {
      return false;
   }

   public boolean isShowProtection() {
      return false;
   }

   public long keepScreenOnSpaceTime() {
      return 90000L;
   }

   protected void onCreate(Bundle var1) {
      Integer var3 = this.getStatusColor();
      if (var3 != null) {
         int var2 = ((Number)var3).intValue();
         ActivityKt.setStatusBarColor((Activity)this, var2);
      }

      if (var1 != null) {
         if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
            super.onCreate((Bundle)null);
            TPSKV.INSTANCE.setSystemRecycleType("1");
            this.finish();
         } else {
            super.onCreate(var1);
            TPSKV.INSTANCE.setSystemRecycleType("2");
            if (this.normalFlag == 0) {
               if (!AppInstallUtilsKt.isInstallApkByName("com.tpln.clauncher", (Context)this)) {
                  ARouter.getInstance().build("/logincomponent/login").addFlags(268468224).navigation();
                  this.finish();
               } else {
                  IMultiAppProvider var4 = (IMultiAppProvider)ARouter.getInstance().navigation(IMultiAppProvider.class);
                  if (var4 != null) {
                     var4.logout();
                  }
               }
            }
         }
      } else {
         super.onCreate((Bundle)null);
      }

      this.normalFlag = 1;
      this.initArgus();
      ViewDataBinding var7 = this.getBinding();
      LifecycleOwner var5 = (LifecycleOwner)this;
      var7.setLifecycleOwner(var5);
      this.bindAction();
      this.initObserve();
      LifecycleOwnerKt.getLifecycleScope(var5).launchWhenCreated((Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         int label;
         final BaseActivity<T> this$0;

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
               this.this$0.initView();
               this.this$0.initData();
               return Unit.INSTANCE;
            } else {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
         }
      }));
      if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
         Lifecycle var6 = this.getLifecycle();
         Intrinsics.checkNotNullExpressionValue(var6, "lifecycle");
         if (var6 instanceof LifecycleRegistry) {
            ((LifecycleRegistry)var6).setCurrentState(State.CREATED);
         }
      }

   }

   protected void onDestroy() {
      super.onDestroy();
      this.mHandler.removeCallbacksAndMessages((Object)null);
      if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
         Lifecycle var1 = this.getLifecycle();
         Intrinsics.checkNotNullExpressionValue(var1, "lifecycle");
         if (var1 instanceof LifecycleRegistry) {
            ((LifecycleRegistry)var1).setCurrentState(State.DESTROYED);
         }
      }

   }

   protected void onNewIntent(Intent var1) {
      super.onNewIntent(var1);
      this.start(var1);
   }

   protected void onPause() {
      super.onPause();
      this.sensorsLeave(DateUtil.INSTANCE.systemCurrentTime() - this.durationTime);
   }

   protected void onResume() {
      super.onResume();
      if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
         Lifecycle var1 = this.getLifecycle();
         Intrinsics.checkNotNullExpressionValue(var1, "lifecycle");
         if (var1 instanceof LifecycleRegistry) {
            ((LifecycleRegistry)var1).setCurrentState(State.RESUMED);
         }
      }

      this.keepScreenOn();
      this.durationTime = DateUtil.INSTANCE.systemCurrentTime();
      this.exec((Function0)(new Function0<Unit>(this) {
         final BaseActivity<T> this$0;

         {
            this.this$0 = var1;
         }

         public final void invoke() {
            if (this.this$0.lazyResume) {
               this.this$0.resumeRemoteData();
            }

            this.this$0.lazyResume = true;
         }
      }));
      this.showProtection();
      this.sensorsExposure();
   }

   protected void onStart() {
      super.onStart();
      if (Intrinsics.areEqual(AppManagerKt.isPlugin(), true)) {
         Lifecycle var1 = this.getLifecycle();
         Intrinsics.checkNotNullExpressionValue(var1, "lifecycle");
         if (var1 instanceof LifecycleRegistry) {
            ((LifecycleRegistry)var1).setCurrentState(State.STARTED);
         }
      }

      start$default(this, (Intent)null, 1, (Object)null);
   }

   public void resumeRemoteData() {
      L.d("resumeRemoteData");
   }

   public void sensorsExposure() {
   }

   public void sensorsLeave(long var1) {
   }

   public final void setHasAnim(boolean var1) {
      this.hasAnim = var1;
   }

   public final void setRootBinding(ViewBinding var1) {
      this.rootBinding = var1;
   }

   public String setTag() {
      String var1 = this.getClass().getSimpleName();
      Intrinsics.checkNotNullExpressionValue(var1, "this.javaClass.simpleName");
      return var1;
   }

   protected final void showDistanceAlert(boolean var1) {
      IEyeProtectionProvider var2 = this.getMEyeProtectionProvider();
      if (var2 != null) {
         var2.showDistanceAlert(var1);
      }

   }

   public void start(Intent var1) {
      L.d("start");
   }

   protected final void unbindService() {
      this.isMUnbindService = true;
      IEyeProtectionProvider var1 = this.getMEyeProtectionProvider();
      if (var1 != null) {
         var1.unbindService((Context)this);
      }

   }
}
