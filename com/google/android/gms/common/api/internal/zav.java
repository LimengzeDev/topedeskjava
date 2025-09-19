package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

final class zav implements zabt {
   private final zas zaeq;

   private zav(zas var1) {
      this.zaeq = var1;
   }

   // $FF: synthetic method
   zav(zas var1, zat var2) {
      this(var1);
   }

   public final void zab(int var1, boolean var2) {
      zas.zaa(this.zaeq).lock();

      try {
         if (zas.zac(this.zaeq)) {
            zas.zaa(this.zaeq, false);
            zas.zaa(this.zaeq, var1, var2);
            return;
         }

         zas.zaa(this.zaeq, true);
         zas.zaf(this.zaeq).onConnectionSuspended(var1);
      } finally {
         zas.zaa(this.zaeq).unlock();
      }

   }

   public final void zab(Bundle var1) {
      zas.zaa(this.zaeq).lock();

      try {
         zas.zab(this.zaeq, ConnectionResult.RESULT_SUCCESS);
         zas.zab(this.zaeq);
      } finally {
         zas.zaa(this.zaeq).unlock();
      }

   }

   public final void zac(ConnectionResult var1) {
      zas.zaa(this.zaeq).lock();

      try {
         zas.zab(this.zaeq, var1);
         zas.zab(this.zaeq);
      } finally {
         zas.zaa(this.zaeq).unlock();
      }

   }
}
