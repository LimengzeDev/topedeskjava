package com.google.android.gms.dynamite;

import android.content.Context;

final class zzg implements DynamiteModule.VersionPolicy {
   public final DynamiteModule.VersionPolicy.zzb zza(Context var1, String var2, DynamiteModule.VersionPolicy.zza var3) throws DynamiteModule.LoadingException {
      DynamiteModule.VersionPolicy.zzb var4 = new DynamiteModule.VersionPolicy.zzb();
      var4.zzir = var3.getLocalVersion(var1, var2);
      if (var4.zzir != 0) {
         var4.zzis = var3.zza(var1, var2, false);
      } else {
         var4.zzis = var3.zza(var1, var2, true);
      }

      if (var4.zzir == 0 && var4.zzis == 0) {
         var4.zzit = 0;
      } else if (var4.zzis >= var4.zzir) {
         var4.zzit = 1;
      } else {
         var4.zzit = -1;
      }

      return var4;
   }
}
