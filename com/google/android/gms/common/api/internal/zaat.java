package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;

final class zaat implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
   private final zaak zagj;

   private zaat(zaak var1) {
      this.zagj = var1;
   }

   // $FF: synthetic method
   zaat(zaak var1, zaal var2) {
      this(var1);
   }

   public final void onConnected(Bundle var1) {
      if (zaak.zai(this.zagj).isSignInClientDisconnectFixEnabled()) {
         zaak.zac(this.zagj).lock();

         Throwable var10000;
         label90: {
            boolean var10001;
            com.google.android.gms.signin.zad var9;
            try {
               var9 = zaak.zaf(this.zagj);
            } catch (Throwable var8) {
               var10000 = var8;
               var10001 = false;
               break label90;
            }

            if (var9 == null) {
               zaak.zac(this.zagj).unlock();
               return;
            }

            try {
               var9 = zaak.zaf(this.zagj);
               zaar var2 = new zaar(this.zagj);
               var9.zaa(var2);
            } catch (Throwable var7) {
               var10000 = var7;
               var10001 = false;
               break label90;
            }

            zaak.zac(this.zagj).unlock();
            return;
         }

         Throwable var10 = var10000;
         zaak.zac(this.zagj).unlock();
         throw var10;
      } else {
         zaak.zaf(this.zagj).zaa(new zaar(this.zagj));
      }
   }

   public final void onConnectionFailed(ConnectionResult var1) {
      zaak.zac(this.zagj).lock();

      try {
         if (zaak.zab(this.zagj, var1)) {
            zaak.zaj(this.zagj);
            zaak.zak(this.zagj);
         } else {
            zaak.zaa(this.zagj, var1);
         }
      } finally {
         zaak.zac(this.zagj).unlock();
      }

   }

   public final void onConnectionSuspended(int var1) {
   }
}
