package io.sentry.android.core.internal.gestures;

import android.app.Activity;
import android.content.res.Resources;
import android.view.GestureDetector;
import android.view.MotionEvent;
import android.view.View;
import android.view.Window;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.ITransaction;
import io.sentry.Scope;
import io.sentry.SentryLevel;
import io.sentry.SpanStatus;
import io.sentry.TransactionContext;
import io.sentry.TransactionOptions;
import io.sentry.android.core.SentryAndroidOptions;
import io.sentry.protocol.TransactionNameSource;
import java.lang.ref.WeakReference;
import java.util.Collections;
import java.util.Map;

public final class SentryGestureListener implements GestureDetector.OnGestureListener {
   static final String UI_ACTION = "ui.action";
   private String activeEventType = null;
   private ITransaction activeTransaction = null;
   private WeakReference<View> activeView = null;
   private final WeakReference<Activity> activityRef;
   private final IHub hub;
   private final boolean isAndroidXAvailable;
   private final SentryAndroidOptions options;
   private final ScrollState scrollState = new ScrollState();

   public SentryGestureListener(Activity var1, IHub var2, SentryAndroidOptions var3, boolean var4) {
      this.activityRef = new WeakReference(var1);
      this.hub = var2;
      this.options = var3;
      this.isAndroidXAvailable = var4;
   }

   private void addBreadcrumb(View var1, String var2, Map<String, Object> var3, MotionEvent var4) {
      String var5 = var1.getClass().getCanonicalName();
      if (var5 == null) {
         var5 = var1.getClass().getSimpleName();
      }

      Hint var6 = new Hint();
      var6.set("android:motionEvent", var4);
      var6.set("android:view", var1);
      this.hub.addBreadcrumb(Breadcrumb.userInteraction(var2, ViewUtils.getResourceIdWithFallback(var1), var5, var3), var6);
   }

   private View ensureWindowDecorView(String var1) {
      Activity var2 = (Activity)this.activityRef.get();
      SentryLevel var7;
      if (var2 == null) {
         ILogger var8 = this.options.getLogger();
         var7 = SentryLevel.DEBUG;
         StringBuilder var9 = new StringBuilder();
         var9.append("Activity is null in ");
         var9.append(var1);
         var9.append(". No breadcrumb captured.");
         var8.log(var7, var9.toString());
         return null;
      } else {
         Window var5 = var2.getWindow();
         StringBuilder var3;
         ILogger var4;
         if (var5 == null) {
            var4 = this.options.getLogger();
            var7 = SentryLevel.DEBUG;
            var3 = new StringBuilder();
            var3.append("Window is null in ");
            var3.append(var1);
            var3.append(". No breadcrumb captured.");
            var4.log(var7, var3.toString());
            return null;
         } else {
            View var6 = var5.getDecorView();
            if (var6 == null) {
               var4 = this.options.getLogger();
               var7 = SentryLevel.DEBUG;
               var3 = new StringBuilder();
               var3.append("DecorView is null in ");
               var3.append(var1);
               var3.append(". No breadcrumb captured.");
               var4.log(var7, var3.toString());
               return null;
            } else {
               return var6;
            }
         }
      }
   }

   private String getActivityName(Activity var1) {
      return var1.getClass().getSimpleName();
   }

   // $FF: synthetic method
   static boolean lambda$onSingleTapUp$0(View var0) {
      return ViewUtils.isViewTappable(var0);
   }

   private void startTracing(View var1, String var2) {
      if (this.options.isTracingEnabled() && this.options.isEnableUserInteractionTracing()) {
         Activity var5 = (Activity)this.activityRef.get();
         if (var5 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Activity is null, no transaction captured.");
         } else {
            String var4;
            try {
               var4 = ViewUtils.getResourceId(var1);
            } catch (Resources.NotFoundException var6) {
               this.options.getLogger().log(SentryLevel.DEBUG, "View id cannot be retrieved from Resources, no transaction captured.");
               return;
            }

            WeakReference var3 = this.activeView;
            View var9;
            if (var3 != null) {
               var9 = (View)var3.get();
            } else {
               var9 = null;
            }

            StringBuilder var10;
            if (this.activeTransaction != null) {
               if (var1.equals(var9) && var2.equals(this.activeEventType) && !this.activeTransaction.isFinished()) {
                  ILogger var8 = this.options.getLogger();
                  SentryLevel var7 = SentryLevel.DEBUG;
                  var10 = new StringBuilder();
                  var10.append("The view with id: ");
                  var10.append(var4);
                  var10.append(" already has an ongoing transaction assigned. Rescheduling finish");
                  var8.log(var7, var10.toString());
                  if (this.options.getIdleTimeout() != null) {
                     this.activeTransaction.scheduleFinish();
                  }

                  return;
               }

               this.stopTracing(SpanStatus.OK);
            }

            var10 = new StringBuilder();
            var10.append(this.getActivityName(var5));
            var10.append(".");
            var10.append(var4);
            String var12 = var10.toString();
            StringBuilder var11 = new StringBuilder();
            var11.append("ui.action.");
            var11.append(var2);
            var4 = var11.toString();
            TransactionOptions var14 = new TransactionOptions();
            var14.setWaitForChildren(true);
            var14.setIdleTimeout(this.options.getIdleTimeout());
            var14.setTrimEnd(true);
            ITransaction var13 = this.hub.startTransaction(new TransactionContext(var12, TransactionNameSource.COMPONENT, var4), var14);
            this.hub.configureScope(new SentryGestureListener$$ExternalSyntheticLambda3(this, var13));
            this.activeTransaction = var13;
            this.activeView = new WeakReference(var1);
            this.activeEventType = var2;
         }
      }
   }

   void applyScope(Scope var1, ITransaction var2) {
      var1.withTransaction(new SentryGestureListener$$ExternalSyntheticLambda1(this, var1, var2));
   }

   void clearScope(Scope var1) {
      var1.withTransaction(new SentryGestureListener$$ExternalSyntheticLambda0(this, var1));
   }

   // $FF: synthetic method
   public void lambda$applyScope$4$io_sentry_android_core_internal_gestures_SentryGestureListener/* $FF was: lambda$applyScope$4$io-sentry-android-core-internal-gestures-SentryGestureListener*/(Scope var1, ITransaction var2, ITransaction var3) {
      if (var3 == null) {
         var1.setTransaction(var2);
      } else {
         this.options.getLogger().log(SentryLevel.DEBUG, "Transaction '%s' won't be bound to the Scope since there's one already in there.", var2.getName());
      }

   }

   // $FF: synthetic method
   public void lambda$clearScope$3$io_sentry_android_core_internal_gestures_SentryGestureListener/* $FF was: lambda$clearScope$3$io-sentry-android-core-internal-gestures-SentryGestureListener*/(Scope var1, ITransaction var2) {
      if (var2 == this.activeTransaction) {
         var1.clearTransaction();
      }

   }

   // $FF: synthetic method
   public void lambda$startTracing$1$io_sentry_android_core_internal_gestures_SentryGestureListener/* $FF was: lambda$startTracing$1$io-sentry-android-core-internal-gestures-SentryGestureListener*/(ITransaction var1, Scope var2) {
      this.applyScope(var2, var1);
   }

   // $FF: synthetic method
   public void lambda$stopTracing$2$io_sentry_android_core_internal_gestures_SentryGestureListener/* $FF was: lambda$stopTracing$2$io-sentry-android-core-internal-gestures-SentryGestureListener*/(Scope var1) {
      this.clearScope(var1);
   }

   public boolean onDown(MotionEvent var1) {
      if (var1 == null) {
         return false;
      } else {
         this.scrollState.reset();
         this.scrollState.startX = var1.getX();
         this.scrollState.startY = var1.getY();
         return false;
      }
   }

   public boolean onFling(MotionEvent var1, MotionEvent var2, float var3, float var4) {
      this.scrollState.type = "swipe";
      return false;
   }

   public void onLongPress(MotionEvent var1) {
   }

   public boolean onScroll(MotionEvent var1, MotionEvent var2, float var3, float var4) {
      View var6 = this.ensureWindowDecorView("onScroll");
      if (var6 != null && var1 != null && this.scrollState.type == null) {
         View var5 = ViewUtils.findTarget(var6, var1.getX(), var1.getY(), new ViewTargetSelector(this) {
            final SentryGestureListener this$0;

            {
               this.this$0 = var1;
            }

            public boolean select(View var1) {
               return ViewUtils.isViewScrollable(var1, this.this$0.isAndroidXAvailable);
            }

            public boolean skipChildren() {
               return true;
            }
         });
         if (var5 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Unable to find scroll target. No breadcrumb captured.");
            return false;
         }

         this.scrollState.setTarget(var5);
         this.scrollState.type = "scroll";
      }

      return false;
   }

   public void onShowPress(MotionEvent var1) {
   }

   public boolean onSingleTapUp(MotionEvent var1) {
      View var2 = this.ensureWindowDecorView("onSingleTapUp");
      if (var2 != null && var1 != null) {
         var2 = ViewUtils.findTarget(var2, var1.getX(), var1.getY(), SentryGestureListener$$ExternalSyntheticLambda4.INSTANCE);
         if (var2 == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Unable to find click target. No breadcrumb captured.");
            return false;
         }

         this.addBreadcrumb(var2, "click", Collections.emptyMap(), var1);
         this.startTracing(var2, "click");
      }

      return false;
   }

   public void onUp(MotionEvent var1) {
      View var3 = this.ensureWindowDecorView("onUp");
      View var2 = (View)this.scrollState.targetRef.get();
      if (var3 != null && var2 != null) {
         if (this.scrollState.type == null) {
            this.options.getLogger().log(SentryLevel.DEBUG, "Unable to define scroll type. No breadcrumb captured.");
            return;
         }

         String var4 = this.scrollState.calculateDirection(var1);
         this.addBreadcrumb(var2, this.scrollState.type, Collections.singletonMap("direction", var4), var1);
         this.startTracing(var2, this.scrollState.type);
         this.scrollState.reset();
      }

   }

   void stopTracing(SpanStatus var1) {
      ITransaction var2 = this.activeTransaction;
      if (var2 != null) {
         var2.finish(var1);
      }

      this.hub.configureScope(new SentryGestureListener$$ExternalSyntheticLambda2(this));
      this.activeTransaction = null;
      WeakReference var3 = this.activeView;
      if (var3 != null) {
         var3.clear();
      }

      this.activeEventType = null;
   }

   private static final class ScrollState {
      private float startX;
      private float startY;
      private WeakReference<View> targetRef;
      private String type;

      private ScrollState() {
         this.type = null;
         this.targetRef = new WeakReference((Object)null);
         this.startX = 0.0F;
         this.startY = 0.0F;
      }

      // $FF: synthetic method
      ScrollState(Object var1) {
         this();
      }

      private String calculateDirection(MotionEvent var1) {
         float var2 = var1.getX() - this.startX;
         float var3 = var1.getY() - this.startY;
         String var4;
         if (Math.abs(var2) > Math.abs(var3)) {
            if (var2 > 0.0F) {
               var4 = "right";
            } else {
               var4 = "left";
            }
         } else if (var3 > 0.0F) {
            var4 = "down";
         } else {
            var4 = "up";
         }

         return var4;
      }

      private void reset() {
         this.targetRef.clear();
         this.type = null;
         this.startX = 0.0F;
         this.startY = 0.0F;
      }

      private void setTarget(View var1) {
         this.targetRef = new WeakReference(var1);
      }
   }
}
