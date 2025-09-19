package me.jessyan.autosize;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import androidx.fragment.app.FragmentActivity;

public class ActivityLifecycleCallbacksImpl implements Application.ActivityLifecycleCallbacks {
   private AutoAdaptStrategy mAutoAdaptStrategy;
   private FragmentLifecycleCallbacksImpl mFragmentLifecycleCallbacks;
   private FragmentLifecycleCallbacksImplToAndroidx mFragmentLifecycleCallbacksToAndroidx;

   public ActivityLifecycleCallbacksImpl(AutoAdaptStrategy var1) {
      if (AutoSizeConfig.DEPENDENCY_ANDROIDX) {
         this.mFragmentLifecycleCallbacksToAndroidx = new FragmentLifecycleCallbacksImplToAndroidx(var1);
      } else if (AutoSizeConfig.DEPENDENCY_SUPPORT) {
         this.mFragmentLifecycleCallbacks = new FragmentLifecycleCallbacksImpl(var1);
      }

      this.mAutoAdaptStrategy = var1;
   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      if (AutoSizeConfig.getInstance().isCustomFragment()) {
         if (this.mFragmentLifecycleCallbacksToAndroidx != null && var1 instanceof FragmentActivity) {
            ((FragmentActivity)var1).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.mFragmentLifecycleCallbacksToAndroidx, true);
         } else if (this.mFragmentLifecycleCallbacks != null && var1 instanceof FragmentActivity) {
            ((FragmentActivity)var1).getSupportFragmentManager().registerFragmentLifecycleCallbacks(this.mFragmentLifecycleCallbacks, true);
         }
      }

      AutoAdaptStrategy var3 = this.mAutoAdaptStrategy;
      if (var3 != null) {
         var3.applyAdapt(var1, var1);
      }

   }

   public void onActivityDestroyed(Activity var1) {
   }

   public void onActivityPaused(Activity var1) {
   }

   public void onActivityResumed(Activity var1) {
   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public void onActivityStarted(Activity var1) {
      AutoAdaptStrategy var2 = this.mAutoAdaptStrategy;
      if (var2 != null) {
         var2.applyAdapt(var1, var1);
      }

   }

   public void onActivityStopped(Activity var1) {
   }

   public void setAutoAdaptStrategy(AutoAdaptStrategy var1) {
      this.mAutoAdaptStrategy = var1;
      FragmentLifecycleCallbacksImplToAndroidx var2 = this.mFragmentLifecycleCallbacksToAndroidx;
      if (var2 != null) {
         var2.setAutoAdaptStrategy(var1);
      } else {
         FragmentLifecycleCallbacksImpl var3 = this.mFragmentLifecycleCallbacks;
         if (var3 != null) {
            var3.setAutoAdaptStrategy(var1);
         }
      }

   }
}
