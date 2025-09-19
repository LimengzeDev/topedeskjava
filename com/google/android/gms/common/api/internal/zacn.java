package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;

final class zacn implements Runnable {
   private final Result zakv;
   private final zacm zakw;

   zacn(zacm var1, Result var2) {
      this.zakw = var1;
      this.zakv = var2;
   }

   public final void run() {
      boolean var5 = false;

      GoogleApiClient var8;
      label71: {
         try {
            var5 = true;
            BasePendingResult.zadn.set(true);
            PendingResult var1 = zacm.zac(this.zakw).onSuccess(this.zakv);
            zacm.zad(this.zakw).sendMessage(zacm.zad(this.zakw).obtainMessage(0, var1));
            var5 = false;
            break label71;
         } catch (RuntimeException var6) {
            zacm.zad(this.zakw).sendMessage(zacm.zad(this.zakw).obtainMessage(1, var6));
            var5 = false;
         } finally {
            if (var5) {
               BasePendingResult.zadn.set(false);
               zacm.zaa(this.zakw, this.zakv);
               GoogleApiClient var2 = (GoogleApiClient)zacm.zae(this.zakw).get();
               if (var2 != null) {
                  var2.zab(this.zakw);
               }

            }
         }

         BasePendingResult.zadn.set(false);
         zacm.zaa(this.zakw, this.zakv);
         var8 = (GoogleApiClient)zacm.zae(this.zakw).get();
         if (var8 != null) {
            var8.zab(this.zakw);
         }

         return;
      }

      BasePendingResult.zadn.set(false);
      zacm.zaa(this.zakw, this.zakv);
      var8 = (GoogleApiClient)zacm.zae(this.zakw).get();
      if (var8 != null) {
         var8.zab(this.zakw);
      }

   }
}
