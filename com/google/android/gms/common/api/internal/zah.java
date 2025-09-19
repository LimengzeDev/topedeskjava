package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zah extends zad<Boolean> {
   private final ListenerHolder.ListenerKey<?> zact;

   public zah(ListenerHolder.ListenerKey<?> var1, TaskCompletionSource<Boolean> var2) {
      super(4, var2);
      this.zact = var1;
   }

   public final Feature[] zab(GoogleApiManager.zaa<?> var1) {
      zabw var2 = (zabw)var1.zabk().get(this.zact);
      return var2 == null ? null : var2.zajx.getRequiredFeatures();
   }

   public final boolean zac(GoogleApiManager.zaa<?> var1) {
      zabw var2 = (zabw)var1.zabk().get(this.zact);
      return var2 != null && var2.zajx.shouldAutoResolveMissingFeatures();
   }

   public final void zad(GoogleApiManager.zaa<?> var1) throws RemoteException {
      zabw var2 = (zabw)var1.zabk().remove(this.zact);
      if (var2 != null) {
         var2.zajy.unregisterListener(var1.zaab(), this.zacn);
         var2.zajx.clearListener();
      } else {
         this.zacn.trySetResult(false);
      }
   }
}
