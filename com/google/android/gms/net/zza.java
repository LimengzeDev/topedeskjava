package com.google.android.gms.net;

import android.content.Context;
import com.google.android.gms.tasks.TaskCompletionSource;

// $FF: synthetic class
public final class zza implements Runnable {
   public final Context zza;
   public final TaskCompletionSource zzb;

   // $FF: synthetic method
   public zza(Context var1, TaskCompletionSource var2) {
      this.zza = var1;
      this.zzb = var2;
   }

   public final void run() {
      Context var2 = this.zza;
      TaskCompletionSource var1 = this.zzb;
      String var3 = CronetProviderInstaller.PROVIDER_NAME;

      try {
         CronetProviderInstaller.zzc(var2);
         var1.setResult((Object)null);
      } catch (Exception var4) {
         var1.setException(var4);
      }
   }
}
