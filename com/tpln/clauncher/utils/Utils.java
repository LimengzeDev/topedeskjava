package com.tpln.clauncher.utils;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.core.content.FileProvider;
import androidx.fragment.app.FragmentActivity;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;

public final class Utils {
   public static final ActivityLifecycleImpl ACTIVITY_LIFECYCLE = new ActivityLifecycleImpl();
   private static final String PERMISSION_ACTIVITY_CLASS_NAME = "com.blankj.utilcode.util.PermissionUtils$PermissionActivity";
   private static Application sApplication;

   private Utils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   public static ActivityLifecycleImpl getActivityLifecycle() {
      return ACTIVITY_LIFECYCLE;
   }

   static LinkedList<Activity> getActivityList() {
      return Utils.ActivityLifecycleImpl.mActivityList;
   }

   public static Application getApp() {
      Application var0 = sApplication;
      if (var0 != null) {
         return var0;
      } else {
         var0 = getApplicationByReflect();
         init(var0);
         return var0;
      }
   }

   private static Application getApplicationByReflect() {
      NoSuchMethodException var22;
      label65: {
         IllegalAccessException var21;
         label66: {
            InvocationTargetException var20;
            label67: {
               ClassNotFoundException var10000;
               label49: {
                  Object var14;
                  boolean var10001;
                  try {
                     Class var0 = Class.forName("android.app.ActivityThread");
                     Object var1 = var0.getMethod("currentActivityThread").invoke((Object)null);
                     var14 = var0.getMethod("getApplication").invoke(var1);
                  } catch (NoSuchMethodException var10) {
                     var22 = var10;
                     var10001 = false;
                     break label65;
                  } catch (IllegalAccessException var11) {
                     var21 = var11;
                     var10001 = false;
                     break label66;
                  } catch (InvocationTargetException var12) {
                     var20 = var12;
                     var10001 = false;
                     break label67;
                  } catch (ClassNotFoundException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label49;
                  }

                  if (var14 != null) {
                     try {
                        return (Application)var14;
                     } catch (NoSuchMethodException var2) {
                        var22 = var2;
                        var10001 = false;
                        break label65;
                     } catch (IllegalAccessException var3) {
                        var21 = var3;
                        var10001 = false;
                        break label66;
                     } catch (InvocationTargetException var4) {
                        var20 = var4;
                        var10001 = false;
                        break label67;
                     } catch (ClassNotFoundException var5) {
                        var10000 = var5;
                        var10001 = false;
                     }
                  } else {
                     try {
                        NullPointerException var19 = new NullPointerException("u should init first");
                        throw var19;
                     } catch (NoSuchMethodException var6) {
                        var22 = var6;
                        var10001 = false;
                        break label65;
                     } catch (IllegalAccessException var7) {
                        var21 = var7;
                        var10001 = false;
                        break label66;
                     } catch (InvocationTargetException var8) {
                        var20 = var8;
                        var10001 = false;
                        break label67;
                     } catch (ClassNotFoundException var9) {
                        var10000 = var9;
                        var10001 = false;
                     }
                  }
               }

               ClassNotFoundException var15 = var10000;
               var15.printStackTrace();
               throw new NullPointerException("u should init first");
            }

            InvocationTargetException var16 = var20;
            var16.printStackTrace();
            throw new NullPointerException("u should init first");
         }

         IllegalAccessException var17 = var21;
         var17.printStackTrace();
         throw new NullPointerException("u should init first");
      }

      NoSuchMethodException var18 = var22;
      var18.printStackTrace();
      throw new NullPointerException("u should init first");
   }

   public static FragmentActivity getTopActivity() {
      return (FragmentActivity)ACTIVITY_LIFECYCLE.getTopActivity();
   }

   public static Context getTopActivityOrApp() {
      if (isAppForeground()) {
         Activity var1 = ACTIVITY_LIFECYCLE.getTopActivity();
         Object var0 = var1;
         if (var1 == null) {
            var0 = getApp();
         }

         return (Context)var0;
      } else {
         return getApp();
      }
   }

   public static void init(Application var0) {
      if (sApplication == null) {
         if (var0 == null) {
            sApplication = getApplicationByReflect();
         } else {
            sApplication = var0;
         }

         sApplication.registerActivityLifecycleCallbacks(ACTIVITY_LIFECYCLE);
      } else if (var0 != null && var0.getClass() != sApplication.getClass()) {
         Application var1 = sApplication;
         ActivityLifecycleImpl var2 = ACTIVITY_LIFECYCLE;
         var1.unregisterActivityLifecycleCallbacks(var2);
         Utils.ActivityLifecycleImpl.mActivityList.clear();
         sApplication = var0;
         var0.registerActivityLifecycleCallbacks(var2);
      }

   }

   public static void init(Context var0) {
      if (var0 == null) {
         init(getApplicationByReflect());
      } else {
         init((Application)var0.getApplicationContext());
      }
   }

   static boolean isAppForeground() {
      ActivityManager var0 = (ActivityManager)getApp().getSystemService("activity");
      if (var0 == null) {
         return false;
      } else {
         List var2 = var0.getRunningAppProcesses();
         if (var2 != null && var2.size() != 0) {
            Iterator var3 = var2.iterator();

            while(var3.hasNext()) {
               ActivityManager.RunningAppProcessInfo var1 = (ActivityManager.RunningAppProcessInfo)var3.next();
               if (var1.importance == 100) {
                  return var1.processName.equals(getApp().getPackageName());
               }
            }
         }

         return false;
      }
   }

   public static void loadImage(ImageView var0, int var1) {
      var0.setImageResource(var1);
   }

   public static class ActivityLifecycleImpl implements Application.ActivityLifecycleCallbacks {
      public static final LinkedList<Activity> mActivityList = new LinkedList();
      private int mConfigCount = 0;
      final Map<Activity, Set<OnActivityDestroyedListener>> mDestroyedListenerMap = new HashMap();
      private int mForegroundCount = 0;
      private boolean mIsBackground = false;
      final Map<Object, OnAppStatusChangedListener> mStatusListenerMap = new HashMap();

      private void consumeOnActivityDestroyedListener(Activity var1) {
         Iterator var2 = this.mDestroyedListenerMap.entrySet().iterator();

         while(true) {
            Map.Entry var3;
            do {
               if (!var2.hasNext()) {
                  return;
               }

               var3 = (Map.Entry)var2.next();
            } while(var3.getKey() != var1);

            Iterator var4 = ((Set)var3.getValue()).iterator();

            while(var4.hasNext()) {
               ((OnActivityDestroyedListener)var4.next()).onActivityDestroyed(var1);
            }

            var2.remove();
         }
      }

      private static void fixSoftInputLeaks(Activity var0) {
         if (var0 != null) {
            InputMethodManager var2 = (InputMethodManager)Utils.getApp().getSystemService("input_method");
            if (var2 != null) {
               for(int var1 = 0; var1 < 4; ++var1) {
                  String var3 = (new String[]{"mLastSrvView", "mCurRootView", "mServedView", "mNextServedView"})[var1];

                  Throwable var10000;
                  label293: {
                     Field var4;
                     boolean var10001;
                     try {
                        var4 = InputMethodManager.class.getDeclaredField(var3);
                     } catch (Throwable var24) {
                        var10000 = var24;
                        var10001 = false;
                        break label293;
                     }

                     if (var4 == null) {
                        continue;
                     }

                     try {
                        if (!var4.isAccessible()) {
                           var4.setAccessible(true);
                        }
                     } catch (Throwable var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label293;
                     }

                     Object var25;
                     try {
                        var25 = var4.get(var2);
                        if (!(var25 instanceof View)) {
                           continue;
                        }
                     } catch (Throwable var22) {
                        var10000 = var22;
                        var10001 = false;
                        break label293;
                     }

                     label274:
                     try {
                        if (((View)var25).getRootView() == var0.getWindow().getDecorView().getRootView()) {
                           var4.set(var2, (Object)null);
                        }
                        continue;
                     } catch (Throwable var21) {
                        var10000 = var21;
                        var10001 = false;
                        break label274;
                     }
                  }

                  Throwable var26 = var10000;
                  var26.printStackTrace();
               }

            }
         }
      }

      private Activity getTopActivityByReflect() {
         // $FF: Couldn't be decompiled
      }

      private void postStatus(boolean var1) {
         if (!this.mStatusListenerMap.isEmpty()) {
            Iterator var2 = this.mStatusListenerMap.values().iterator();

            while(var2.hasNext()) {
               OnAppStatusChangedListener var3 = (OnAppStatusChangedListener)var2.next();
               if (var3 == null) {
                  return;
               }

               if (var1) {
                  var3.onForeground();
               } else {
                  var3.onBackground();
               }
            }

         }
      }

      private void setTopActivity(Activity var1) {
         if (!"com.blankj.utilcode.util.PermissionUtils$PermissionActivity".equals(var1.getClass().getName())) {
            LinkedList var2 = mActivityList;
            if (var2.contains(var1)) {
               if (!((Activity)var2.getLast()).equals(var1)) {
                  var2.remove(var1);
                  var2.addLast(var1);
               }
            } else {
               var2.addLast(var1);
            }

         }
      }

      public void addOnActivityDestroyedListener(Activity var1, OnActivityDestroyedListener var2) {
         if (var1 != null && var2 != null) {
            Object var4;
            if (!this.mDestroyedListenerMap.containsKey(var1)) {
               HashSet var3 = new HashSet();
               this.mDestroyedListenerMap.put(var1, var3);
               var4 = var3;
            } else {
               Set var5 = (Set)this.mDestroyedListenerMap.get(var1);
               var4 = var5;
               if (var5.contains(var2)) {
                  return;
               }
            }

            ((Set)var4).add(var2);
         }

      }

      void addOnAppStatusChangedListener(Object var1, OnAppStatusChangedListener var2) {
         this.mStatusListenerMap.put(var1, var2);
      }

      Activity getTopActivity() {
         LinkedList var1 = mActivityList;
         Activity var2;
         if (!var1.isEmpty()) {
            var2 = (Activity)var1.getLast();
            if (var2 != null) {
               return var2;
            }
         }

         var2 = this.getTopActivityByReflect();
         if (var2 != null) {
            this.setTopActivity(var2);
         }

         return var2;
      }

      public void onActivityCreated(Activity var1, Bundle var2) {
         this.setTopActivity(var1);
      }

      public void onActivityDestroyed(Activity var1) {
         mActivityList.remove(var1);
         this.consumeOnActivityDestroyedListener(var1);
         fixSoftInputLeaks(var1);
      }

      public void onActivityPaused(Activity var1) {
      }

      public void onActivityResumed(Activity var1) {
         this.setTopActivity(var1);
         if (this.mIsBackground) {
            this.mIsBackground = false;
            this.postStatus(true);
         }

      }

      public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      }

      public void onActivityStarted(Activity var1) {
         if (!this.mIsBackground) {
            this.setTopActivity(var1);
         }

         int var2 = this.mConfigCount;
         if (var2 < 0) {
            this.mConfigCount = var2 + 1;
         } else {
            ++this.mForegroundCount;
         }

      }

      public void onActivityStopped(Activity var1) {
         if (var1.isChangingConfigurations()) {
            --this.mConfigCount;
         } else {
            int var2 = this.mForegroundCount - 1;
            this.mForegroundCount = var2;
            if (var2 <= 0) {
               this.mIsBackground = true;
               this.postStatus(false);
            }
         }

      }

      void removeOnActivityDestroyedListener(Activity var1) {
         if (var1 != null) {
            this.mDestroyedListenerMap.remove(var1);
         }
      }

      void removeOnAppStatusChangedListener(Object var1) {
         this.mStatusListenerMap.remove(var1);
      }
   }

   public static final class FileProvider4UtilCode extends FileProvider {
      public boolean onCreate() {
         Utils.init(this.getContext());
         return true;
      }
   }

   public interface OnActivityDestroyedListener {
      void onActivityDestroyed(Activity var1);
   }

   public interface OnAppStatusChangedListener {
      void onBackground();

      void onForeground();
   }
}
