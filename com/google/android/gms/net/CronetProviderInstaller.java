package com.google.android.gms.net;

import android.content.Context;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.GooglePlayServicesNotAvailableException;
import com.google.android.gms.common.GooglePlayServicesRepairableException;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.dynamite.DynamiteModule;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

public class CronetProviderInstaller {
   public static final String PROVIDER_NAME = "Google-Play-Services-Cronet-Provider";
   private static final String zza = "CronetProviderInstaller";
   private static final GoogleApiAvailabilityLight zzb = GoogleApiAvailabilityLight.getInstance();
   private static final Object zzc = new Object();
   private static DynamiteModule zzd = null;
   private static String zze = "0";

   private CronetProviderInstaller() {
   }

   public static Task<Void> installProvider(Context var0) {
      Preconditions.checkNotNull(var0, "Context must not be null");
      TaskCompletionSource var1 = new TaskCompletionSource();
      if (isInstalled()) {
         var1.setResult((Object)null);
         return var1.getTask();
      } else {
         (new Thread(new zza(var0, var1))).start();
         return var1.getTask();
      }
   }

   public static boolean isInstalled() {
      return zza() != null;
   }

   static DynamiteModule zza() {
      // $FF: Couldn't be decompiled
   }

   static String zzb() {
      // $FF: Couldn't be decompiled
   }

   @Deprecated
   public static void zzc(Context param0) throws GooglePlayServicesNotAvailableException, GooglePlayServicesRepairableException {
      // $FF: Couldn't be decompiled
   }
}
