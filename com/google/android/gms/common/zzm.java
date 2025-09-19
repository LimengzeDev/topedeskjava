package com.google.android.gms.common;

import android.util.Log;
import com.google.android.gms.common.util.AndroidUtilsLight;
import com.google.android.gms.common.util.Hex;
import java.util.concurrent.Callable;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

@CheckReturnValue
class zzm {
   private static final zzm zzac = new zzm(true, (String)null, (Throwable)null);
   private final Throwable cause;
   final boolean zzad;
   private final String zzae;

   zzm(boolean var1, @Nullable String var2, @Nullable Throwable var3) {
      this.zzad = var1;
      this.zzae = var2;
      this.cause = var3;
   }

   static zzm zza(String var0, Throwable var1) {
      return new zzm(false, var0, var1);
   }

   static zzm zza(Callable<String> var0) {
      return new zzo(var0, (zzn)null);
   }

   static zzm zzb(String var0) {
      return new zzm(false, var0, (Throwable)null);
   }

   static String zzc(String var0, zze var1, boolean var2, boolean var3) {
      String var4;
      if (var3) {
         var4 = "debug cert rejected";
      } else {
         var4 = "not whitelisted";
      }

      return String.format("%s: pkg=%s, sha1=%s, atk=%s, ver=%s", var4, var0, Hex.bytesToStringLowercase(AndroidUtilsLight.zzj("SHA-1").digest(var1.getBytes())), var2, "12451009.false");
   }

   static zzm zze() {
      return zzac;
   }

   @Nullable
   String getErrorMessage() {
      return this.zzae;
   }

   final void zzf() {
      if (!this.zzad && Log.isLoggable("GoogleCertificatesRslt", 3)) {
         if (this.cause != null) {
            Log.d("GoogleCertificatesRslt", this.getErrorMessage(), this.cause);
            return;
         }

         Log.d("GoogleCertificatesRslt", this.getErrorMessage());
      }

   }
}
