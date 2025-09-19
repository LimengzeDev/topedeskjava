package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;

final class zau implements zabt {
   private final zas zaeq;

   private zau(zas var1) {
      this.zaeq = var1;
   }

   // $FF: synthetic method
   zau(zas var1, zat var2) {
      this(var1);
   }

   public final void zab(int var1, boolean var2) {
      zas.zaa(this.zaeq).lock();

      Throwable var10000;
      label166: {
         boolean var10001;
         label169: {
            try {
               if (!zas.zac(this.zaeq) && zas.zad(this.zaeq) != null && zas.zad(this.zaeq).isSuccess()) {
                  break label169;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label166;
            }

            try {
               zas.zaa(this.zaeq, false);
               zas.zaa(this.zaeq, var1, var2);
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label166;
            }

            zas.zaa(this.zaeq).unlock();
            return;
         }

         try {
            zas.zaa(this.zaeq, true);
            zas.zae(this.zaeq).onConnectionSuspended(var1);
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label166;
         }

         zas.zaa(this.zaeq).unlock();
         return;
      }

      Throwable var3 = var10000;
      zas.zaa(this.zaeq).unlock();
      throw var3;
   }

   public final void zab(Bundle var1) {
      zas.zaa(this.zaeq).lock();

      try {
         zas.zaa(this.zaeq, var1);
         zas.zaa(this.zaeq, ConnectionResult.RESULT_SUCCESS);
         zas.zab(this.zaeq);
      } finally {
         zas.zaa(this.zaeq).unlock();
      }

   }

   public final void zac(ConnectionResult var1) {
      zas.zaa(this.zaeq).lock();

      try {
         zas.zaa(this.zaeq, var1);
         zas.zab(this.zaeq);
      } finally {
         zas.zaa(this.zaeq).unlock();
      }

   }
}
