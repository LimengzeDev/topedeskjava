package com.alibaba.android.arouter.core;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import com.alibaba.android.arouter.launcher.ARouter;

@Deprecated
public class AutowiredLifecycleCallback implements Application.ActivityLifecycleCallbacks {
   public void onActivityCreated(Activity var1, Bundle var2) {
      ARouter.getInstance().inject(var1);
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
   }

   public void onActivityStopped(Activity var1) {
   }
}
