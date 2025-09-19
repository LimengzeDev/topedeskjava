package com.tpln.clauncher.utils;

import androidx.databinding.ViewDataBinding;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.tpln.clauncher.bean.CheckControllModel;
import com.tpln.desktop_login.base.DeskTopUiStateFragment;
import com.tpln.mvvm.viewmodel.BaseViewModel;
import io.reactivex.disposables.Disposable;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0007\b&\u0018\u0000 \u001e*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u0003:\u0001\u001eB\u0005¢\u0006\u0002\u0010\u0004J\b\u0010\u0017\u001a\u00020\u0018H&J\u0006\u0010\u0019\u001a\u00020\u0018J\b\u0010\u001a\u001a\u00020\u0018H\u0016J\b\u0010\u001b\u001a\u00020\u0018H\u0016J\b\u0010\u001c\u001a\u00020\u0018H\u0016J\b\u0010\u001d\u001a\u00020\u0018H&R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0012X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006\u001f"},
   d2 = {"Lcom/tpln/clauncher/utils/CommonCheckAppFragment;", "T", "Landroidx/databinding/ViewDataBinding;", "Lcom/tpln/desktop_login/base/DeskTopUiStateFragment;", "()V", "mCheckControllModel", "Lcom/tpln/clauncher/bean/CheckControllModel;", "getMCheckControllModel", "()Lcom/tpln/clauncher/bean/CheckControllModel;", "setMCheckControllModel", "(Lcom/tpln/clauncher/bean/CheckControllModel;)V", "openChinese", "", "getOpenChinese", "()Z", "setOpenChinese", "(Z)V", "scheduler", "Lio/reactivex/disposables/Disposable;", "getScheduler", "()Lio/reactivex/disposables/Disposable;", "setScheduler", "(Lio/reactivex/disposables/Disposable;)V", "checkChinese", "", "deposeTime", "initObserve", "onDestroy", "onResume", "openNewChinese", "Companion", "app_tclRelease"},
   k = 1,
   mv = {1, 7, 1},
   xi = 48
)
public abstract class CommonCheckAppFragment<T extends ViewDataBinding> extends DeskTopUiStateFragment<T> {
   public static final String BRODCAST_KEY = "com.tope365.readapp.COMING_SOON_BRODCAST";
   public static final String BRODCAST_KEY_NEWCHINESE = "com.tope365.readapp.COMING_SOON_BRODCAST_NEWCHINESE";
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   public static final String KILL_APP_BRODCAST_KEY_NEWCHINESE = "com.tope365.readapp.KILL_APP_BRODCAST_NEWCHINESE";
   private CheckControllModel mCheckControllModel;
   private boolean openChinese;
   private Disposable scheduler;

   // $FF: synthetic method
   public static void $r8$lambda$uYPVL_INKvqJa0v_ZGIwmkJClVE/* $FF was: $r8$lambda$uYPVL-INKvqJa0v_ZGIwmkJClVE*/(Function1 var0, Object var1) {
      initObserve$lambda$0(var0, var1);
   }

   private static final void initObserve$lambda$0(Function1 var0, Object var1) {
      Intrinsics.checkNotNullParameter(var0, "$tmp0");
      var0.invoke(var1);
   }

   public abstract void checkChinese();

   public final void deposeTime() {
      Disposable var1 = this.scheduler;
      if (var1 != null) {
         var1.dispose();
      }

      this.scheduler = null;
      this.mCheckControllModel = null;
      this.openChinese = false;
   }

   public final CheckControllModel getMCheckControllModel() {
      return this.mCheckControllModel;
   }

   public final boolean getOpenChinese() {
      return this.openChinese;
   }

   public final Disposable getScheduler() {
      return this.scheduler;
   }

   public void initObserve() {
      BaseViewModel var2 = this.getBaseViewModel();
      if (var2 != null) {
         if (var2.getMData().get("chinese_time") != null) {
            var2.getMData().remove("chinese_time");
         }

         MutableLiveData var1 = new MutableLiveData();
         ((Map)var2.getMData()).put("chinese_time", var1);
         var1.observe((LifecycleOwner)this, new CommonCheckAppFragment$$ExternalSyntheticLambda0((Function1)(new Function1<CheckControllModel, Unit>(this) {
            final CommonCheckAppFragment<T> this$0;

            {
               this.this$0 = var1;
            }

            public final void invoke(CheckControllModel var1) {
               CommonCheckAppFragment var2 = this.this$0;
               Intrinsics.checkNotNullExpressionValue(var1, "result");
               CheckAppKt.checkInControll(var2, var1);
            }
         })));
      }

   }

   public void onDestroy() {
      super.onDestroy();
      Disposable var1 = this.scheduler;
      if (var1 != null) {
         var1.dispose();
      }

   }

   public void onResume() {
      super.onResume();
      this.deposeTime();
   }

   public abstract void openNewChinese();

   public final void setMCheckControllModel(CheckControllModel var1) {
      this.mCheckControllModel = var1;
   }

   public final void setOpenChinese(boolean var1) {
      this.openChinese = var1;
   }

   public final void setScheduler(Disposable var1) {
      this.scheduler = var1;
   }

   @Metadata(
      d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u0007"},
      d2 = {"Lcom/tpln/clauncher/utils/CommonCheckAppFragment$Companion;", "", "()V", "BRODCAST_KEY", "", "BRODCAST_KEY_NEWCHINESE", "KILL_APP_BRODCAST_KEY_NEWCHINESE", "app_tclRelease"},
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
   }
}
