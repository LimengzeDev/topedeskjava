package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;

final class zaam implements BaseGmsClient.ConnectionProgressReportCallbacks {
   private final Api<?> mApi;
   private final boolean zaec;
   private final WeakReference<zaak> zagk;

   public zaam(zaak var1, Api<?> var2, boolean var3) {
      this.zagk = new WeakReference(var1);
      this.mApi = var2;
      this.zaec = var3;
   }

   // $FF: synthetic method
   static boolean zaa(zaam var0) {
      return var0.zaec;
   }

   public final void onReportServiceBinding(ConnectionResult var1) {
      zaak var3 = (zaak)this.zagk.get();
      if (var3 != null) {
         boolean var2;
         if (Looper.myLooper() == zaak.zad(var3).zaee.getLooper()) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2, "onReportServiceBinding must be called on the GoogleApiClient handler thread");
         zaak.zac(var3).lock();

         Throwable var10000;
         label184: {
            boolean var10001;
            try {
               var2 = zaak.zaa(var3, 0);
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label184;
            }

            if (!var2) {
               zaak.zac(var3).unlock();
               return;
            }

            try {
               if (!var1.isSuccess()) {
                  zaak.zaa(var3, var1, this.mApi, this.zaec);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label184;
            }

            try {
               if (zaak.zal(var3)) {
                  zaak.zak(var3);
               }
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label184;
            }

            zaak.zac(var3).unlock();
            return;
         }

         Throwable var16 = var10000;
         zaak.zac(var3).unlock();
         throw var16;
      }
   }
}
