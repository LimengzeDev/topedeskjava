package com.tpln.clauncher.broadcast;

import android.app.Activity;
import android.app.Application;
import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.alibaba.android.arouter.launcher.ARouter;
import com.tpln.clauncher.notification.LauncherNotificationService;
import com.tpln.core.utils.AppManagerKt;
import com.tpln.core.utils.MyUtilsKt;
import com.tpln.desktop_login.utils.LoginUtils;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;

@Metadata(
   d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \r2\u00020\u0001:\u0001\rB\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0007\u001a\u00020\b2\b\u0010\t\u001a\u0004\u0018\u00010\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082D¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u000e"},
   d2 = {"Lcom/tpln/clauncher/broadcast/AboutLoginBroadcast;", "Landroid/content/BroadcastReceiver;", "()V", "DURATION", "", "currentSystem", "", "onReceive", "", "context", "Landroid/content/Context;", "intent", "Landroid/content/Intent;", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public final class AboutLoginBroadcast extends BroadcastReceiver {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private final int DURATION = 1000;
   private long currentSystem;

   public void onReceive(Context var1, Intent var2) {
      if (this.currentSystem > System.currentTimeMillis()) {
         this.currentSystem = 0L;
      }

      long var5 = System.currentTimeMillis();
      long var3 = this.currentSystem;
      this.currentSystem = System.currentTimeMillis();
      if (var5 - var3 > (long)this.DURATION) {
         Companion.toLogin();
      }

   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0003\u001a\u00020\u0004H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\u0006\u0010\u0006\u001a\u00020\u0004¨\u0006\u0007"},
      d2 = {"Lcom/tpln/clauncher/broadcast/AboutLoginBroadcast$Companion;", "", "()V", "clearLoginInfo", "", "closeMainActivity", "toLogin", "app_tclRelease"},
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

      private final void clearLoginInfo() {
         LoginUtils.Companion.clearLoginInfo();
      }

      private final void closeMainActivity() {
         List var1 = (List)(new ArrayList());
         Iterator var3 = MyUtilsKt.getMActivityList().iterator();

         while(var3.hasNext()) {
            Activity var4 = (Activity)var3.next();
            String var2 = var4.getComponentName().getClassName();
            Intrinsics.checkNotNullExpressionValue(var2, "activity.componentName.className");
            if (!StringsKt.contains$default((CharSequence)var2, (CharSequence)"LoginActivity", false, 2, (Object)null)) {
               var1.add(new WeakReference(var4));
            }
         }

         var3 = var1.iterator();

         while(var3.hasNext()) {
            Activity var5 = (Activity)((WeakReference)var3.next()).get();
            if (var5 != null) {
               var5.finish();
            }
         }

         var1.clear();
      }

      public final void toLogin() {
         Application var1 = AppManagerKt.getApplication();
         if (var1 != null) {
            LauncherNotificationService.Companion.stopService((Context)var1);
         }

         ARouter.getInstance().build("/loginFun/openLogin").addFlags(268468224).navigation();
         this.closeMainActivity();
         this.clearLoginInfo();
      }
   }
}
