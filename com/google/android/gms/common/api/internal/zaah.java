package com.google.android.gms.common.api.internal;

import android.os.Bundle;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import java.util.Iterator;

public final class zaah implements zabd {
   private final zabe zaft;
   private boolean zafu = false;

   public zaah(zabe var1) {
      this.zaft = var1;
   }

   // $FF: synthetic method
   static zabe zaa(zaah var0) {
      return var0.zaft;
   }

   public final void begin() {
   }

   public final void connect() {
      if (this.zafu) {
         this.zafu = false;
         this.zaft.zaa((zabf)(new zaaj(this, this)));
      }

   }

   public final boolean disconnect() {
      if (this.zafu) {
         return false;
      } else if (!this.zaft.zaee.zaax()) {
         this.zaft.zaf((ConnectionResult)null);
         return true;
      } else {
         this.zafu = true;
         Iterator var1 = this.zaft.zaee.zahe.iterator();

         while(var1.hasNext()) {
            ((zacm)var1.next()).zabv();
         }

         return false;
      }
   }

   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      return this.execute(var1);
   }

   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T param1) {
      // $FF: Couldn't be decompiled
   }

   public final void onConnected(Bundle var1) {
   }

   public final void onConnectionSuspended(int var1) {
      this.zaft.zaf((ConnectionResult)null);
      this.zaft.zaht.zab(var1, this.zafu);
   }

   public final void zaa(ConnectionResult var1, Api<?> var2, boolean var3) {
   }

   final void zaam() {
      if (this.zafu) {
         this.zafu = false;
         this.zaft.zaee.zahf.release();
         this.disconnect();
      }

   }
}
