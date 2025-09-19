package com.tpln.core.utils;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0016J\u0010\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\n\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0018\u0010\f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\r\u001a\u00020\bH\u0016J\u0010\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0016J\u0010\u0010\u0010\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0002¨\u0006\u0011"},
   d2 = {"Lcom/tpln/core/utils/ActivityLifecycleImpl;", "Landroid/app/Application$ActivityLifecycleCallbacks;", "()V", "onActivityCreated", "", "activity", "Landroid/app/Activity;", "savedInstanceState", "Landroid/os/Bundle;", "onActivityDestroyed", "onActivityPaused", "onActivityResumed", "onActivitySaveInstanceState", "outState", "onActivityStarted", "onActivityStopped", "setTopActivity", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ActivityLifecycleImpl implements Application.ActivityLifecycleCallbacks {
   private final void setTopActivity(Activity var1) {
      if (MyUtilsKt.getMActivityList().contains(var1)) {
         if (!Intrinsics.areEqual(MyUtilsKt.getMActivityList().getLast(), var1)) {
            MyUtilsKt.getMActivityList().remove(var1);
            MyUtilsKt.getMActivityList().addLast(var1);
         }
      } else {
         MyUtilsKt.getMActivityList().addLast(var1);
      }

   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      this.setTopActivity(var1);
   }

   public void onActivityDestroyed(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      MyUtilsKt.getMActivityList().remove(var1);
   }

   public void onActivityPaused(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
   }

   public void onActivityResumed(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      this.setTopActivity(var1);
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      Intrinsics.checkNotNullParameter(var2, "outState");
   }

   public void onActivityStarted(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
      this.setTopActivity(var1);
   }

   public void onActivityStopped(Activity var1) {
      Intrinsics.checkNotNullParameter(var1, "activity");
   }
}
