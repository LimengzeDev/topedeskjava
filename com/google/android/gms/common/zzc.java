package com.google.android.gms.common;

import android.content.Context;
import android.os.StrictMode;
import android.util.Log;
import javax.annotation.CheckReturnValue;

@CheckReturnValue
final class zzc {
   private static volatile com.google.android.gms.common.internal.zzm zzn;
   private static final Object zzo = new Object();
   private static Context zzp;

   static zzm zza(String var0, zze var1, boolean var2, boolean var3) {
      StrictMode.ThreadPolicy var4 = StrictMode.allowThreadDiskReads();

      zzm var7;
      try {
         var7 = zzb(var0, var1, var2, var3);
      } finally {
         StrictMode.setThreadPolicy(var4);
      }

      return var7;
   }

   // $FF: synthetic method
   static final String zza(boolean var0, String var1, zze var2) throws Exception {
      boolean var3 = true;
      if (var0 || !zzb(var1, var2, true, false).zzad) {
         var3 = false;
      }

      return zzm.zzc(var1, var2, var0, var3);
   }

   static void zza(Context var0) {
      Class var1 = zzc.class;
      synchronized(var1){}

      Throwable var10000;
      label135: {
         boolean var10001;
         label140: {
            try {
               if (zzp != null) {
                  break label140;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label135;
            }

            if (var0 == null) {
               return;
            }

            try {
               zzp = var0.getApplicationContext();
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label135;
            }

            return;
         }

         label129:
         try {
            Log.w("GoogleCertificates", "GoogleCertificates has been initialized already");
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label129;
         }
      }

      Throwable var14 = var10000;
      throw var14;
   }

   private static zzm zzb(String param0, zze param1, boolean param2, boolean param3) {
      // $FF: Couldn't be decompiled
   }
}
