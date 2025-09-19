package com.tpln.clauncher;

import android.app.Application;
import android.content.Context;
import android.content.res.Configuration;
import android.os.Build;
import android.os.Handler;
import android.os.Looper;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleObserver;
import androidx.lifecycle.OnLifecycleEvent;
import androidx.lifecycle.ProcessLifecycleOwner;
import androidx.lifecycle.Lifecycle.Event;
import androidx.multidex.MultiDexApplication;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tencent.bugly.crashreport.CrashReport;
import com.tpln.clauncher.notification.LauncherNotificationService;
import com.tpln.clauncher.utils.Constant;
import com.tpln.core.share.TplnShareUtils;
import com.tpln.core.storage.TPS;
import com.tpln.core.utils.ActivityLifecycleImpl;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.FileUtilKt;
import com.tpln.core.utils.L;
import com.tpln.core.utils.MdmUtils;
import com.tpln.core.utils.PadType;
import com.tpln.core.utils.ThreadManager;
import com.tpln.desktop_login.utils.Constants;
import com.tpln.msgpush.utils.FloatWindowManager;
import com.tpln.sensors.SensorUtilsKt;
import com.tpln.view.theme.ThemeResourceManager;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0011B\u0005¢\u0006\u0002\u0010\u0002J\u0010\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\rH\u0016R\u0019\u0010\u0003\u001a\n \u0005*\u0004\u0018\u00010\u00040\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0012"},
   d2 = {"Lcom/tpln/clauncher/LauncherApplication;", "Landroidx/multidex/MultiDexApplication;", "()V", "TAG", "", "kotlin.jvm.PlatformType", "getTAG", "()Ljava/lang/String;", "activityReferences", "", "isActivityChangingConfigurations", "", "onConfigurationChanged", "", "newConfig", "Landroid/content/res/Configuration;", "onCreate", "AppLifecycleListener", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class LauncherApplication extends MultiDexApplication {
   private final String TAG = "LauncherApplication";
   private int activityReferences;
   private boolean isActivityChangingConfigurations;

   // $FF: synthetic method
   public static void $r8$lambda$18R55tIs_8zFCsN7VW28i22_SQo(LauncherApplication var0) {
      onCreate$lambda$2(var0);
   }

   // $FF: synthetic method
   public static void $r8$lambda$PC4tbCQ4tJm_Gwm_vjHCkXwNmdg/* $FF was: $r8$lambda$PC4tbCQ4tJm-Gwm_vjHCkXwNmdg*/() {
      onCreate$lambda$0();
   }

   // $FF: synthetic method
   public static void $r8$lambda$RTG6CT6h8X7NN27I_2wq39t_5m0/* $FF was: $r8$lambda$RTG6CT6h8X7NN27I_2wq39t-5m0*/(LauncherApplication var0) {
      onCreate$lambda$1(var0);
   }

   private static final void onCreate$lambda$0() {
      TplnShareUtils.INSTANCE.initUri();
   }

   private static final void onCreate$lambda$1(LauncherApplication var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      ProcessLifecycleOwner.get().getLifecycle().addObserver((LifecycleObserver)(var0.new AppLifecycleListener(var0)));
   }

   private static final void onCreate$lambda$2(LauncherApplication var0) {
      Intrinsics.checkNotNullParameter(var0, "this$0");
      Context var1 = (Context)var0;
      StringBuilder var2 = new StringBuilder();
      var2.append(ThemeResourceManager.INSTANCE.getThemeResourceZipPath());
      var2.append("test_theme_resource.zip");
      FileUtilKt.zipAssetsFolder$default(var1, "theme_resource", var2.toString(), (String)null, 8, (Object)null);
      ThemeResourceManager var3 = ThemeResourceManager.INSTANCE;
      var2 = new StringBuilder();
      var2.append(ThemeResourceManager.INSTANCE.getThemeResourceZipPath());
      var2.append("test_theme_resource.zip");
      ThemeResourceManager.init$default(var3, var2.toString(), ThemeResourceManager.INSTANCE.getThemeResourceZipPath(), (Function0)null, (Function2)null, 12, (Object)null);
   }

   public final String getTAG() {
      return this.TAG;
   }

   public void onConfigurationChanged(Configuration var1) {
      Intrinsics.checkNotNullParameter(var1, "newConfig");
      super.onConfigurationChanged(var1);
      FloatWindowManager.INSTANCE.onConfigurationChanged();
   }

   public void onCreate() {
      super.onCreate();
      TPS.INSTANCE.initMMKV();
      MdmUtils.Companion.getINSTANCE().isOnline();
      String var5 = AppManagerKt.getMetaDataByString("CHANNEL");
      if (!Constant.Companion.isHWChannel(var5)) {
         MdmUtils var6 = MdmUtils.Companion.getINSTANCE();
         String var7 = this.getPackageName();
         Application var8 = AppManagerKt.getApplication();
         if (var8 != null) {
            var5 = var8.getString(2131821203);
         } else {
            var5 = null;
         }

         var6.setHomeLauncher(var7, var5);
      }

      ThreadManager.Companion.getINSTANCE().setExecutors(LauncherApplication$$ExternalSyntheticLambda2.INSTANCE);
      boolean var2 = AppManagerKt.getDebugConfig();
      boolean var1 = true;
      if (var2) {
         ARouter.openLog();
         ARouter.openDebug();
      } else {
         CrashReport.initCrashReport((Context)this, "028d64954d", true);
      }

      ARouter.init((Application)this);
      if (AppManagerKt.isInternationChannel()) {
         SensorUtilsKt.initSensors(false, false);
      } else {
         SensorUtilsKt.initSensors(true, true);
      }

      this.registerActivityLifecycleCallbacks((Application.ActivityLifecycleCallbacks)(new ActivityLifecycleImpl()));
      long var3 = Build.TIME;
      Constants.Companion var9 = Constants.Companion;
      if (!((double)var3 >= 1.59980889E12)) {
         var1 = false;
      }

      var9.setI4LatestVersion(var1);
      if (!AppManagerKt.getDebugConfig() && (PadType.I4 == AppManagerKt.getDeviceType() || PadType.I5 == AppManagerKt.getDeviceType() || PadType.I5NORMAL == AppManagerKt.getDeviceType())) {
         AppManagerKt.uninstallOtherApp((Function1)null.INSTANCE);
      }

      (new Handler(Looper.getMainLooper())).postDelayed(new LauncherApplication$$ExternalSyntheticLambda1(this), 1000L);
      File var10 = new File(ThemeResourceManager.INSTANCE.getThemeResourceZipPath());
      if (!var10.exists()) {
         var10.mkdirs();
      }

      if (PadType.I5NORMAL == AppManagerKt.getDeviceType()) {
         StringBuilder var11 = new StringBuilder();
         var11.append(ThemeResourceManager.INSTANCE.getThemeResourceZipPath());
         var11.append("/theme_resource");
         var10 = new File(var11.toString());
         if (var10.exists() && var10.isDirectory()) {
            ThemeResourceManager.init$default(ThemeResourceManager.INSTANCE, (String)null, (String)null, (Function0)null, (Function2)null, 15, (Object)null);
         } else {
            ThreadManager.Companion.getINSTANCE().setExecutors(new LauncherApplication$$ExternalSyntheticLambda0(this));
         }
      } else {
         ThemeResourceManager.INSTANCE.open(false);
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0007J\b\u0010\u0005\u001a\u00020\u0004H\u0007¨\u0006\u0006"},
      d2 = {"Lcom/tpln/clauncher/LauncherApplication$AppLifecycleListener;", "Landroidx/lifecycle/LifecycleObserver;", "(Lcom/tpln/clauncher/LauncherApplication;)V", "onEnterBackground", "", "onEnterForeground", "app_tclRelease"},
      k = 1,
      mv = {1, 7, 1},
      xi = 48
   )
   public final class AppLifecycleListener implements LifecycleObserver {
      final LauncherApplication this$0;

      public AppLifecycleListener(LauncherApplication var1) {
         this.this$0 = var1;
      }

      @OnLifecycleEvent(Event.ON_STOP)
      public final void onEnterBackground() {
         String var1 = this.this$0.getTAG();
         Intrinsics.checkNotNullExpressionValue(var1, "TAG");
         L.dl(var1, "app进入后台");
         LauncherNotificationService.Companion var2 = LauncherNotificationService.Companion;
         Context var3 = this.this$0.getApplicationContext();
         Intrinsics.checkNotNullExpressionValue(var3, "applicationContext");
         var2.sendStartReceivePushMsg(var3, false);
      }

      @OnLifecycleEvent(Event.ON_RESUME)
      public final void onEnterForeground() {
         Lifecycle.State var1 = ProcessLifecycleOwner.get().getLifecycle().getCurrentState();
         Intrinsics.checkNotNullExpressionValue(var1, "get().lifecycle.currentState");
         String var2 = this.this$0.getTAG();
         Intrinsics.checkNotNullExpressionValue(var2, "TAG");
         StringBuilder var3 = new StringBuilder();
         var3.append("app进入前台-");
         var3.append(var1);
         L.dl(var2, var3.toString());
      }
   }
}
