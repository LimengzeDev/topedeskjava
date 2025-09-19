package com.google.android.gms.common;

import android.app.Activity;
import android.app.AlertDialog;
import android.app.Dialog;
import android.app.Notification;
import android.app.NotificationChannel;
import android.app.NotificationManager;
import android.app.PendingIntent;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Resources;
import android.os.Looper;
import android.os.Message;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.widget.ProgressBar;
import androidx.core.app.NotificationCompat;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiActivity;
import com.google.android.gms.common.api.internal.GoogleApiManager;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import com.google.android.gms.common.api.internal.zabq;
import com.google.android.gms.common.api.internal.zabr;
import com.google.android.gms.common.api.internal.zabu;
import com.google.android.gms.common.internal.ConnectionErrorMessages;
import com.google.android.gms.common.internal.DialogRedirect;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.DeviceProperties;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.internal.base.zap;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;
import java.util.ArrayList;
import java.util.Arrays;

public class GoogleApiAvailability extends GoogleApiAvailabilityLight {
   public static final String GOOGLE_PLAY_SERVICES_PACKAGE = "com.google.android.gms";
   public static final int GOOGLE_PLAY_SERVICES_VERSION_CODE;
   private static final Object mLock = new Object();
   private static final GoogleApiAvailability zaao = new GoogleApiAvailability();
   private String zaap;

   static {
      GOOGLE_PLAY_SERVICES_VERSION_CODE = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
   }

   public static GoogleApiAvailability getInstance() {
      return zaao;
   }

   public static Dialog zaa(Activity var0, DialogInterface.OnCancelListener var1) {
      ProgressBar var2 = new ProgressBar(var0, (AttributeSet)null, 16842874);
      var2.setIndeterminate(true);
      var2.setVisibility(0);
      AlertDialog.Builder var3 = new AlertDialog.Builder(var0);
      var3.setView(var2);
      var3.setMessage(ConnectionErrorMessages.getErrorMessage(var0, 18));
      var3.setPositiveButton("", (DialogInterface.OnClickListener)null);
      AlertDialog var4 = var3.create();
      zaa(var0, var4, "GooglePlayServicesUpdatingDialog", var1);
      return var4;
   }

   static Dialog zaa(Context var0, int var1, DialogRedirect var2, DialogInterface.OnCancelListener var3) {
      AlertDialog.Builder var4 = null;
      if (var1 == 0) {
         return null;
      } else {
         TypedValue var5 = new TypedValue();
         var0.getTheme().resolveAttribute(16843529, var5, true);
         if ("Theme.Dialog.Alert".equals(var0.getResources().getResourceEntryName(var5.resourceId))) {
            var4 = new AlertDialog.Builder(var0, 5);
         }

         AlertDialog.Builder var8 = var4;
         if (var4 == null) {
            var8 = new AlertDialog.Builder(var0);
         }

         var8.setMessage(ConnectionErrorMessages.getErrorMessage(var0, var1));
         if (var3 != null) {
            var8.setOnCancelListener(var3);
         }

         String var7 = ConnectionErrorMessages.getErrorDialogButtonMessage(var0, var1);
         if (var7 != null) {
            var8.setPositiveButton(var7, var2);
         }

         String var6 = ConnectionErrorMessages.getErrorTitle(var0, var1);
         if (var6 != null) {
            var8.setTitle(var6);
         }

         return var8.create();
      }
   }

   static void zaa(Activity var0, Dialog var1, String var2, DialogInterface.OnCancelListener var3) {
      if (var0 instanceof FragmentActivity) {
         FragmentManager var5 = ((FragmentActivity)var0).getSupportFragmentManager();
         SupportErrorDialogFragment.newInstance(var1, var3).show(var5, var2);
      } else {
         android.app.FragmentManager var4 = var0.getFragmentManager();
         ErrorDialogFragment.newInstance(var1, var3).show(var4, var2);
      }
   }

   private final void zaa(Context var1, int var2, String var3, PendingIntent var4) {
      if (var2 == 18) {
         this.zaa(var1);
      } else if (var4 == null) {
         if (var2 == 6) {
            Log.w("GoogleApiAvailability", "Missing resolution for ConnectionResult.RESOLUTION_REQUIRED. Call GoogleApiAvailability#showErrorNotification(Context, ConnectionResult) instead.");
         }

      } else {
         String var6 = ConnectionErrorMessages.getErrorNotificationTitle(var1, var2);
         var3 = ConnectionErrorMessages.getErrorNotificationMessage(var1, var2);
         Resources var7 = var1.getResources();
         NotificationManager var5 = (NotificationManager)var1.getSystemService("notification");
         NotificationCompat.Builder var12 = (new NotificationCompat.Builder(var1)).setLocalOnly(true).setAutoCancel(true).setContentTitle(var6).setStyle((new NotificationCompat.BigTextStyle()).bigText(var3));
         if (DeviceProperties.isWearable(var1)) {
            Preconditions.checkState(PlatformVersion.isAtLeastKitKatWatch());
            var12.setSmallIcon(var1.getApplicationInfo().icon).setPriority(2);
            if (DeviceProperties.isWearableWithoutPlayStore(var1)) {
               var12.addAction(com.google.android.gms.base.R.drawable.common_full_open_on_phone, var7.getString(com.google.android.gms.base.R.string.common_open_on_phone), var4);
            } else {
               var12.setContentIntent(var4);
            }
         } else {
            var12.setSmallIcon(17301642).setTicker(var7.getString(com.google.android.gms.base.R.string.common_google_play_services_notification_ticker)).setWhen(System.currentTimeMillis()).setContentIntent(var4).setContentText(var3);
         }

         if (PlatformVersion.isAtLeastO()) {
            Preconditions.checkState(PlatformVersion.isAtLeastO());
            String var11 = this.zag();
            var3 = var11;
            if (var11 == null) {
               var11 = "com.google.android.gms.availability";
               NotificationChannel var13 = var5.getNotificationChannel("com.google.android.gms.availability");
               String var8 = ConnectionErrorMessages.getDefaultNotificationChannelName(var1);
               if (var13 == null) {
                  var5.createNotificationChannel(new NotificationChannel("com.google.android.gms.availability", var8, 4));
                  var3 = var11;
               } else {
                  var3 = var11;
                  if (!var8.contentEquals(var13.getName())) {
                     var13.setName(var8);
                     var5.createNotificationChannel(var13);
                     var3 = var11;
                  }
               }
            }

            var12.setChannelId(var3);
         }

         Notification var9 = var12.build();
         char var10;
         if (var2 != 1 && var2 != 2 && var2 != 3) {
            var10 = '魭';
         } else {
            var10 = 10436;
            GooglePlayServicesUtilLight.sCanceledAvailabilityNotification.set(false);
         }

         var5.notify(var10, var9);
      }
   }

   private final String zag() {
      // $FF: Couldn't be decompiled
   }

   public Task<Void> checkApiAvailability(GoogleApi<?> var1, GoogleApi<?>... var2) {
      Preconditions.checkNotNull(var1, "Requested API must not be null.");
      int var4 = var2.length;

      for(int var3 = 0; var3 < var4; ++var3) {
         Preconditions.checkNotNull(var2[var3], "Requested API must not be null.");
      }

      ArrayList var5 = new ArrayList(var2.length + 1);
      var5.add(var1);
      var5.addAll(Arrays.asList(var2));
      return GoogleApiManager.zabc().zaa((Iterable)var5).continueWith(new com.google.android.gms.common.zaa(this));
   }

   public int getClientVersion(Context var1) {
      return super.getClientVersion(var1);
   }

   public Dialog getErrorDialog(Activity var1, int var2, int var3) {
      return this.getErrorDialog(var1, var2, var3, (DialogInterface.OnCancelListener)null);
   }

   public Dialog getErrorDialog(Activity var1, int var2, int var3, DialogInterface.OnCancelListener var4) {
      return zaa(var1, var2, (DialogRedirect)DialogRedirect.getInstance(var1, this.getErrorResolutionIntent(var1, var2, "d"), var3), (DialogInterface.OnCancelListener)var4);
   }

   public Intent getErrorResolutionIntent(Context var1, int var2, String var3) {
      return super.getErrorResolutionIntent(var1, var2, var3);
   }

   public PendingIntent getErrorResolutionPendingIntent(Context var1, int var2, int var3) {
      return super.getErrorResolutionPendingIntent(var1, var2, var3);
   }

   public PendingIntent getErrorResolutionPendingIntent(Context var1, ConnectionResult var2) {
      return var2.hasResolution() ? var2.getResolution() : this.getErrorResolutionPendingIntent(var1, var2.getErrorCode(), 0);
   }

   public final String getErrorString(int var1) {
      return super.getErrorString(var1);
   }

   public int isGooglePlayServicesAvailable(Context var1) {
      return super.isGooglePlayServicesAvailable(var1);
   }

   public int isGooglePlayServicesAvailable(Context var1, int var2) {
      return super.isGooglePlayServicesAvailable(var1, var2);
   }

   public final boolean isUserResolvableError(int var1) {
      return super.isUserResolvableError(var1);
   }

   public Task<Void> makeGooglePlayServicesAvailable(Activity var1) {
      int var2 = GOOGLE_PLAY_SERVICES_VERSION_CODE;
      Preconditions.checkMainThread("makeGooglePlayServicesAvailable must be called from the main thread");
      var2 = this.isGooglePlayServicesAvailable(var1, var2);
      if (var2 == 0) {
         return Tasks.forResult((Object)null);
      } else {
         zabu var3 = zabu.zac(var1);
         var3.zab(new ConnectionResult(var2, (PendingIntent)null), 0);
         return var3.getTask();
      }
   }

   public void setDefaultNotificationChannelId(Context param1, String param2) {
      // $FF: Couldn't be decompiled
   }

   public boolean showErrorDialogFragment(Activity var1, int var2, int var3) {
      return this.showErrorDialogFragment(var1, var2, var3, (DialogInterface.OnCancelListener)null);
   }

   public boolean showErrorDialogFragment(Activity var1, int var2, int var3, DialogInterface.OnCancelListener var4) {
      Dialog var5 = this.getErrorDialog(var1, var2, var3, var4);
      if (var5 == null) {
         return false;
      } else {
         zaa(var1, var5, "GooglePlayServicesErrorDialog", var4);
         return true;
      }
   }

   public void showErrorNotification(Context var1, int var2) {
      this.zaa(var1, var2, (String)null, (PendingIntent)this.getErrorResolutionPendingIntent(var1, var2, 0, "n"));
   }

   public void showErrorNotification(Context var1, ConnectionResult var2) {
      PendingIntent var3 = this.getErrorResolutionPendingIntent(var1, var2);
      this.zaa(var1, var2.getErrorCode(), (String)null, (PendingIntent)var3);
   }

   public final zabq zaa(Context var1, zabr var2) {
      IntentFilter var3 = new IntentFilter("android.intent.action.PACKAGE_ADDED");
      var3.addDataScheme("package");
      zabq var4 = new zabq(var2);
      var1.registerReceiver(var4, var3);
      var4.zac(var1);
      if (!this.isUninstalledAppPossiblyUpdating(var1, "com.google.android.gms")) {
         var2.zas();
         var4.unregister();
         return null;
      } else {
         return var4;
      }
   }

   final void zaa(Context var1) {
      (new zaa(this, var1)).sendEmptyMessageDelayed(1, 120000L);
   }

   public final boolean zaa(Activity var1, LifecycleFragment var2, int var3, int var4, DialogInterface.OnCancelListener var5) {
      Dialog var6 = zaa(var1, var3, (DialogRedirect)DialogRedirect.getInstance((LifecycleFragment)var2, this.getErrorResolutionIntent(var1, var3, "d"), 2), (DialogInterface.OnCancelListener)var5);
      if (var6 == null) {
         return false;
      } else {
         zaa(var1, var6, "GooglePlayServicesErrorDialog", var5);
         return true;
      }
   }

   public final boolean zaa(Context var1, ConnectionResult var2, int var3) {
      PendingIntent var4 = this.getErrorResolutionPendingIntent(var1, var2);
      if (var4 != null) {
         this.zaa(var1, var2.getErrorCode(), (String)null, (PendingIntent)GoogleApiActivity.zaa(var1, var4, var3));
         return true;
      } else {
         return false;
      }
   }

   private final class zaa extends zap {
      private final Context zaaq;
      private final GoogleApiAvailability zaar;

      public zaa(GoogleApiAvailability var1, Context var2) {
         this.zaar = var1;
         Looper var3;
         if (Looper.myLooper() == null) {
            var3 = Looper.getMainLooper();
         } else {
            var3 = Looper.myLooper();
         }

         super(var3);
         this.zaaq = var2.getApplicationContext();
      }

      public final void handleMessage(Message var1) {
         int var2;
         if (var1.what != 1) {
            var2 = var1.what;
            StringBuilder var3 = new StringBuilder(50);
            var3.append("Don't know how to handle this message: ");
            var3.append(var2);
            Log.w("GoogleApiAvailability", var3.toString());
         } else {
            var2 = this.zaar.isGooglePlayServicesAvailable(this.zaaq);
            if (this.zaar.isUserResolvableError(var2)) {
               this.zaar.showErrorNotification(this.zaaq, var2);
            }
         }

      }
   }
}
