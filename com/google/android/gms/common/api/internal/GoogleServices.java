package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import com.google.android.gms.common.R;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.StringResourceValueReader;
import com.google.android.gms.common.internal.zzp;

@Deprecated
public final class GoogleServices {
   private static final Object sLock = new Object();
   private static GoogleServices zzay;
   private final String zzaz;
   private final Status zzba;
   private final boolean zzbb;
   private final boolean zzbc;

   GoogleServices(Context var1) {
      Resources var5 = var1.getResources();
      int var2 = var5.getIdentifier("google_app_measurement_enable", "integer", var5.getResourcePackageName(R.string.common_google_play_services_unknown_issue));
      boolean var3 = false;
      boolean var4 = true;
      if (var2 != 0) {
         if (var5.getInteger(var2) != 0) {
            var3 = true;
         }

         this.zzbc = var3 ^ true;
      } else {
         this.zzbc = false;
         var3 = var4;
      }

      this.zzbb = var3;
      String var6 = zzp.zzc(var1);
      String var7 = var6;
      if (var6 == null) {
         var7 = (new StringResourceValueReader(var1)).getString("google_app_id");
      }

      if (TextUtils.isEmpty(var7)) {
         this.zzba = new Status(10, "Missing google app id value from from string resources with name google_app_id.");
         this.zzaz = null;
      } else {
         this.zzaz = var7;
         this.zzba = Status.RESULT_SUCCESS;
      }
   }

   GoogleServices(String var1, boolean var2) {
      this.zzaz = var1;
      this.zzba = Status.RESULT_SUCCESS;
      this.zzbb = var2;
      this.zzbc = var2 ^ true;
   }

   private static GoogleServices checkInitialized(String var0) {
      Object var2 = sLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label163: {
         GoogleServices var3;
         try {
            var3 = zzay;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label163;
         }

         if (var3 != null) {
            label157:
            try {
               return var3;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label157;
            }
         } else {
            label159:
            try {
               int var1 = String.valueOf(var0).length();
               StringBuilder var4 = new StringBuilder(var1 + 34);
               var4.append("Initialize must be called before ");
               var4.append(var0);
               var4.append(".");
               IllegalStateException var26 = new IllegalStateException(var4.toString());
               throw var26;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label159;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   static void clearInstanceForTest() {
      // $FF: Couldn't be decompiled
   }

   public static String getGoogleAppId() {
      return checkInitialized("getGoogleAppId").zzaz;
   }

   public static Status initialize(Context var0) {
      Preconditions.checkNotNull(var0, "Context must not be null.");
      Object var1 = sLock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (zzay == null) {
               GoogleServices var2 = new GoogleServices(var0);
               zzay = var2;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            Status var16 = zzay.zzba;
            return var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public static Status initialize(Context var0, String var1, boolean var2) {
      Preconditions.checkNotNull(var0, "Context must not be null.");
      Preconditions.checkNotEmpty(var1, "App ID must be nonempty.");
      Object var24 = sLock;
      synchronized(var24){}

      Throwable var10000;
      boolean var10001;
      label164: {
         GoogleServices var3;
         try {
            var3 = zzay;
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label164;
         }

         Status var25;
         if (var3 != null) {
            label158:
            try {
               var25 = var3.checkGoogleAppId(var1);
               return var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label158;
            }
         } else {
            label160:
            try {
               var3 = new GoogleServices(var1, var2);
               zzay = var3;
               var25 = var3.zzba;
               return var25;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label160;
            }
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public static boolean isMeasurementEnabled() {
      GoogleServices var0 = checkInitialized("isMeasurementEnabled");
      return var0.zzba.isSuccess() && var0.zzbb;
   }

   public static boolean isMeasurementExplicitlyDisabled() {
      return checkInitialized("isMeasurementExplicitlyDisabled").zzbc;
   }

   final Status checkGoogleAppId(String var1) {
      String var2 = this.zzaz;
      if (var2 != null && !var2.equals(var1)) {
         var1 = this.zzaz;
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 97);
         var3.append("Initialize was called with two different Google App IDs.  Only the first app ID will be used: '");
         var3.append(var1);
         var3.append("'.");
         return new Status(10, var3.toString());
      } else {
         return Status.RESULT_SUCCESS;
      }
   }
}
