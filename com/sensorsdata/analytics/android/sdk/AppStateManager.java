package com.sensorsdata.analytics.android.sdk;

import android.app.Activity;
import android.app.Application;
import android.os.Bundle;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;

public class AppStateManager implements Application.ActivityLifecycleCallbacks {
   private static final String TAG = "AppStateManager";
   private static volatile AppStateManager mSingleton;
   private String mCurrentFragmentName = null;
   private int mCurrentRootWindowsHashCode = -1;
   private WeakReference<Activity> mForeGroundActivity = new WeakReference((Object)null);

   private AppStateManager() {
   }

   public static AppStateManager getInstance() {
      if (mSingleton == null) {
         Class var0 = AppStateManager.class;
         synchronized(var0){}

         Throwable var10000;
         boolean var10001;
         label144: {
            try {
               if (mSingleton == null) {
                  AppStateManager var1 = new AppStateManager();
                  mSingleton = var1;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label144;
            }

            label141:
            try {
               return mSingleton;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label141;
            }
         }

         while(true) {
            Throwable var14 = var10000;

            try {
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               continue;
            }
         }
      } else {
         return mSingleton;
      }
   }

   private void setForegroundActivity(Activity var1) {
      this.mForeGroundActivity = new WeakReference(var1);
   }

   public int getCurrentRootWindowsHashCode() {
      if (this.mCurrentRootWindowsHashCode == -1) {
         WeakReference var1 = this.mForeGroundActivity;
         if (var1 != null && var1.get() != null) {
            this.mCurrentRootWindowsHashCode = ((Activity)this.mForeGroundActivity.get()).getWindow().getDecorView().hashCode();
         }
      }

      return this.mCurrentRootWindowsHashCode;
   }

   public Activity getForegroundActivity() {
      return (Activity)this.mForeGroundActivity.get();
   }

   public String getFragmentScreenName() {
      return this.mCurrentFragmentName;
   }

   public void onActivityCreated(Activity var1, Bundle var2) {
      this.setForegroundActivity(var1);
      if (!var1.isChild()) {
         this.mCurrentRootWindowsHashCode = -1;
      }

   }

   public void onActivityDestroyed(Activity var1) {
   }

   public void onActivityPaused(Activity var1) {
      if (!var1.isChild()) {
         this.mCurrentRootWindowsHashCode = -1;
      }

   }

   public void onActivityResumed(Activity var1) {
      this.setForegroundActivity(var1);
      if (!var1.isChild()) {
         this.mCurrentRootWindowsHashCode = var1.getWindow().getDecorView().hashCode();
      }

   }

   public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public void onActivityStarted(Activity var1) {
   }

   public void onActivityStopped(Activity var1) {
   }

   void setFragmentScreenName(Object var1, String var2) {
      boolean var10001;
      Method var3;
      try {
         var3 = var1.getClass().getMethod("getParentFragment");
      } catch (Exception var7) {
         var10001 = false;
         return;
      }

      if (var3 != null) {
         try {
            var1 = var3.invoke(var1);
         } catch (Exception var6) {
            var10001 = false;
            return;
         }

         StringBuilder var8;
         if (var1 == null) {
            try {
               this.mCurrentFragmentName = var2;
               var8 = new StringBuilder();
               var8.append("setFragmentScreenName | ");
               var8.append(var2);
               var8.append(" is not nested fragment and set");
               SALog.i("AppStateManager", var8.toString());
            } catch (Exception var4) {
               var10001 = false;
            }
         } else {
            try {
               var8 = new StringBuilder();
               var8.append("setFragmentScreenName | ");
               var8.append(var2);
               var8.append(" is nested fragment and ignored");
               SALog.i("AppStateManager", var8.toString());
            } catch (Exception var5) {
               var10001 = false;
            }
         }
      }

   }
}
