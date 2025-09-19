package io.sentry.android.core;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.os.Bundle;
import io.sentry.Breadcrumb;
import io.sentry.Hint;
import io.sentry.IHub;
import io.sentry.ILogger;
import io.sentry.Integration;
import io.sentry.SentryLevel;
import io.sentry.SentryOptions;
import io.sentry.util.Objects;
import io.sentry.util.StringUtils;
import java.io.Closeable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;

public final class SystemEventsBreadcrumbsIntegration implements Integration, Closeable {
   private final List<String> actions;
   private final Context context;
   private SentryAndroidOptions options;
   SystemEventsBroadcastReceiver receiver;

   public SystemEventsBreadcrumbsIntegration(Context var1) {
      this(var1, getDefaultActions());
   }

   public SystemEventsBreadcrumbsIntegration(Context var1, List<String> var2) {
      this.context = (Context)Objects.requireNonNull(var1, "Context is required");
      this.actions = (List)Objects.requireNonNull(var2, "Actions list is required");
   }

   private static List<String> getDefaultActions() {
      ArrayList var0 = new ArrayList();
      var0.add("android.appwidget.action.APPWIDGET_DELETED");
      var0.add("android.appwidget.action.APPWIDGET_DISABLED");
      var0.add("android.appwidget.action.APPWIDGET_ENABLED");
      var0.add("android.appwidget.action.APPWIDGET_HOST_RESTORED");
      var0.add("android.appwidget.action.APPWIDGET_RESTORED");
      var0.add("android.appwidget.action.APPWIDGET_UPDATE");
      var0.add("android.appwidget.action.APPWIDGET_UPDATE_OPTIONS");
      var0.add("android.intent.action.ACTION_POWER_CONNECTED");
      var0.add("android.intent.action.ACTION_POWER_DISCONNECTED");
      var0.add("android.intent.action.ACTION_SHUTDOWN");
      var0.add("android.intent.action.AIRPLANE_MODE");
      var0.add("android.intent.action.BATTERY_LOW");
      var0.add("android.intent.action.BATTERY_OKAY");
      var0.add("android.intent.action.BOOT_COMPLETED");
      var0.add("android.intent.action.CAMERA_BUTTON");
      var0.add("android.intent.action.CONFIGURATION_CHANGED");
      var0.add("android.intent.action.CONTENT_CHANGED");
      var0.add("android.intent.action.DATE_CHANGED");
      var0.add("android.intent.action.DEVICE_STORAGE_LOW");
      var0.add("android.intent.action.DEVICE_STORAGE_OK");
      var0.add("android.intent.action.DOCK_EVENT");
      var0.add("android.intent.action.DREAMING_STARTED");
      var0.add("android.intent.action.DREAMING_STOPPED");
      var0.add("android.intent.action.INPUT_METHOD_CHANGED");
      var0.add("android.intent.action.LOCALE_CHANGED");
      var0.add("android.intent.action.REBOOT");
      var0.add("android.intent.action.SCREEN_OFF");
      var0.add("android.intent.action.SCREEN_ON");
      var0.add("android.intent.action.TIMEZONE_CHANGED");
      var0.add("android.intent.action.TIME_SET");
      var0.add("android.os.action.DEVICE_IDLE_MODE_CHANGED");
      var0.add("android.os.action.POWER_SAVE_MODE_CHANGED");
      var0.add("android.intent.action.APP_ERROR");
      var0.add("android.intent.action.BUG_REPORT");
      var0.add("android.intent.action.MEDIA_BAD_REMOVAL");
      var0.add("android.intent.action.MEDIA_MOUNTED");
      var0.add("android.intent.action.MEDIA_UNMOUNTABLE");
      var0.add("android.intent.action.MEDIA_UNMOUNTED");
      return var0;
   }

   public void close() throws IOException {
      SystemEventsBroadcastReceiver var1 = this.receiver;
      if (var1 != null) {
         this.context.unregisterReceiver(var1);
         this.receiver = null;
         SentryAndroidOptions var2 = this.options;
         if (var2 != null) {
            var2.getLogger().log(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration remove.");
         }
      }

   }

   public void register(IHub var1, SentryOptions var2) {
      Objects.requireNonNull(var1, "Hub is required");
      SentryAndroidOptions var6;
      if (var2 instanceof SentryAndroidOptions) {
         var6 = (SentryAndroidOptions)var2;
      } else {
         var6 = null;
      }

      var6 = (SentryAndroidOptions)Objects.requireNonNull(var6, "SentryAndroidOptions is required");
      this.options = var6;
      var6.getLogger().log(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration enabled: %s", this.options.isEnableSystemEventBreadcrumbs());
      if (this.options.isEnableSystemEventBreadcrumbs()) {
         this.receiver = new SystemEventsBroadcastReceiver(var1, this.options.getLogger());
         IntentFilter var5 = new IntentFilter();
         Iterator var7 = this.actions.iterator();

         while(var7.hasNext()) {
            var5.addAction((String)var7.next());
         }

         try {
            this.context.registerReceiver(this.receiver, var5);
            this.options.getLogger().log(SentryLevel.DEBUG, "SystemEventsBreadcrumbsIntegration installed.");
         } catch (Throwable var4) {
            this.options.setEnableSystemEventBreadcrumbs(false);
            this.options.getLogger().log(SentryLevel.ERROR, "Failed to initialize SystemEventsBreadcrumbsIntegration.", var4);
            return;
         }
      }

   }

   static final class SystemEventsBroadcastReceiver extends BroadcastReceiver {
      private final IHub hub;
      private final ILogger logger;

      SystemEventsBroadcastReceiver(IHub var1, ILogger var2) {
         this.hub = var1;
         this.logger = var2;
      }

      public void onReceive(Context var1, Intent var2) {
         Breadcrumb var15 = new Breadcrumb();
         var15.setType("system");
         var15.setCategory("device.event");
         String var3 = var2.getAction();
         String var4 = StringUtils.getStringAfterDot(var3);
         if (var4 != null) {
            var15.setData("action", var4);
         }

         Bundle var6 = var2.getExtras();
         HashMap var7 = new HashMap();
         if (var6 != null && !var6.isEmpty()) {
            Iterator var17 = var6.keySet().iterator();

            while(var17.hasNext()) {
               String var5 = (String)var17.next();

               Throwable var10000;
               label136: {
                  Object var8;
                  boolean var10001;
                  try {
                     var8 = var6.get(var5);
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label136;
                  }

                  if (var8 == null) {
                     continue;
                  }

                  label119:
                  try {
                     var7.put(var5, var8.toString());
                     continue;
                  } catch (Throwable var13) {
                     var10000 = var13;
                     var10001 = false;
                     break label119;
                  }
               }

               Throwable var18 = var10000;
               this.logger.log(SentryLevel.ERROR, var18, "%s key of the %s action threw an error.", var5, var3);
            }

            var15.setData("extras", var7);
         }

         var15.setLevel(SentryLevel.INFO);
         Hint var16 = new Hint();
         var16.set("android:intent", var2);
         this.hub.addBreadcrumb(var15, var16);
      }
   }
}
