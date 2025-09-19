package io.sentry.android.core;

import android.content.Context;
import android.telephony.PhoneStateListener;
import android.telephony.TelephonyManager;
import io.sentry.Breadcrumb;
import io.sentry.IHub;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.android.core.internal.util.Permissions;
import io.sentry.util.Objects;
import java.io.Closeable;
import java.io.IOException;

public final class PhoneStateBreadcrumbsIntegration implements Integration, Closeable {
   private final Context context;
   PhoneStateChangeListener listener;
   private SentryAndroidOptions options;
   private TelephonyManager telephonyManager;

   public PhoneStateBreadcrumbsIntegration(Context var1) {
      this.context = (Context)Objects.requireNonNull(var1, "Context is required");
   }

   public void close() throws IOException {
      TelephonyManager var1 = this.telephonyManager;
      if (var1 != null) {
         PhoneStateChangeListener var2 = this.listener;
         if (var2 != null) {
            var1.listen(var2, 0);
            this.listener = null;
            SentryAndroidOptions var3 = this.options;
            if (var3 != null) {
               var3.getLogger().log(SentryLevel.DEBUG, "PhoneStateBreadcrumbsIntegration removed.");
            }
         }
      }

   }

   public void register(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      SentryAndroidOptions var3;
      if (var2 instanceof SentryAndroidOptions) {
         var3 = (SentryAndroidOptions)var2;
      } else {
         var3 = null;
      }

      var3 = (SentryAndroidOptions)Objects.requireNonNull(var3, "SentryAndroidOptions is required");
      this.options = var3;
      var3.getLogger().log(SentryLevel.DEBUG, "enableSystemEventBreadcrumbs enabled: %s", this.options.isEnableSystemEventBreadcrumbs());
      if (this.options.isEnableSystemEventBreadcrumbs() && Permissions.hasPermission(this.context, "android.permission.READ_PHONE_STATE")) {
         TelephonyManager var6 = (TelephonyManager)this.context.getSystemService("phone");
         this.telephonyManager = var6;
         if (var6 != null) {
            try {
               PhoneStateChangeListener var7 = new PhoneStateChangeListener(var1);
               this.listener = var7;
               this.telephonyManager.listen(var7, 32);
               var2.getLogger().log(SentryLevel.DEBUG, "PhoneStateBreadcrumbsIntegration installed.");
            } catch (Throwable var5) {
               this.options.getLogger().log(SentryLevel.INFO, var5, "TelephonyManager is not available or ready to use.");
               return;
            }
         } else {
            this.options.getLogger().log(SentryLevel.INFO, "TelephonyManager is not available");
         }
      }

   }

   static final class PhoneStateChangeListener extends PhoneStateListener {
      private final IHub hub;

      PhoneStateChangeListener(IHub var1) {
         this.hub = var1;
      }

      public void onCallStateChanged(int var1, String var2) {
         if (var1 == 1) {
            Breadcrumb var3 = new Breadcrumb();
            var3.setType("system");
            var3.setCategory("device.event");
            var3.setData("action", "CALL_STATE_RINGING");
            var3.setMessage("Device ringing");
            var3.setLevel(SentryLevel.INFO);
            this.hub.addBreadcrumb(var3);
         }

      }
   }
}
