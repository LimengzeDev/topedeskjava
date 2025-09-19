package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicBoolean;

public final class BackgroundDetector implements Application.ActivityLifecycleCallbacks, ComponentCallbacks2 {
   private static final BackgroundDetector zzat = new BackgroundDetector();
   private final AtomicBoolean zzau = new AtomicBoolean();
   private final AtomicBoolean zzav = new AtomicBoolean();
   private final ArrayList<BackgroundStateChangeListener> zzaw = new ArrayList();
   private boolean zzax = false;

   private BackgroundDetector() {
   }

   public static BackgroundDetector getInstance() {
      return zzat;
   }

   public static void initialize(Application var0) {
      BackgroundDetector var1 = zzat;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!var1.zzax) {
               var0.registerActivityLifecycleCallbacks(var1);
               var0.registerComponentCallbacks(var1);
               var1.zzax = true;
            }
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label119;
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
   }

   private final void onBackgroundStateChanged(boolean var1) {
      BackgroundDetector var4 = zzat;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label283: {
         int var3;
         ArrayList var5;
         try {
            var5 = this.zzaw;
            ArrayList var6 = (ArrayList)var5;
            var3 = var5.size();
         } catch (Throwable var36) {
            var10000 = var36;
            var10001 = false;
            break label283;
         }

         int var2 = 0;

         while(var2 < var3) {
            Object var38;
            try {
               var38 = var5.get(var2);
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label283;
            }

            ++var2;

            try {
               ((BackgroundStateChangeListener)var38).onBackgroundStateChanged(var1);
            } catch (Throwable var34) {
               var10000 = var34;
               var10001 = false;
               break label283;
            }
         }

         label265:
         try {
            return;
         } catch (Throwable var33) {
            var10000 = var33;
            var10001 = false;
            break label265;
         }
      }

      while(true) {
         Throwable var37 = var10000;

         try {
            throw var37;
         } catch (Throwable var32) {
            var10000 = var32;
            var10001 = false;
            continue;
         }
      }
   }

   public final void addListener(BackgroundStateChangeListener param1) {
      // $FF: Couldn't be decompiled
   }

   public final boolean isInBackground() {
      return this.zzau.get();
   }

   public final void onActivityCreated(Activity var1, Bundle var2) {
      boolean var3 = this.zzau.compareAndSet(true, false);
      this.zzav.set(true);
      if (var3) {
         this.onBackgroundStateChanged(false);
      }

   }

   public final void onActivityDestroyed(Activity var1) {
   }

   public final void onActivityPaused(Activity var1) {
   }

   public final void onActivityResumed(Activity var1) {
      boolean var2 = this.zzau.compareAndSet(true, false);
      this.zzav.set(true);
      if (var2) {
         this.onBackgroundStateChanged(false);
      }

   }

   public final void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public final void onActivityStarted(Activity var1) {
   }

   public final void onActivityStopped(Activity var1) {
   }

   public final void onConfigurationChanged(Configuration var1) {
   }

   public final void onLowMemory() {
   }

   public final void onTrimMemory(int var1) {
      if (var1 == 20 && this.zzau.compareAndSet(false, true)) {
         this.zzav.set(true);
         this.onBackgroundStateChanged(true);
      }

   }

   public final boolean readCurrentStateIfPossible(boolean var1) {
      if (!this.zzav.get()) {
         if (!PlatformVersion.isAtLeastJellyBean()) {
            return var1;
         }

         ActivityManager.RunningAppProcessInfo var2 = new ActivityManager.RunningAppProcessInfo();
         ActivityManager.getMyMemoryState(var2);
         if (!this.zzav.getAndSet(true) && var2.importance > 100) {
            this.zzau.set(true);
         }
      }

      return this.isInBackground();
   }

   public interface BackgroundStateChangeListener {
      void onBackgroundStateChanged(boolean var1);
   }
}
