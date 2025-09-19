package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zaf extends zad<Void> {
   private final RegisterListenerMethod<Api.AnyClient, ?> zacp;
   private final UnregisterListenerMethod<Api.AnyClient, ?> zacq;

   public zaf(zabw var1, TaskCompletionSource<Void> var2) {
      super(3, var2);
      this.zacp = var1.zajx;
      this.zacq = var1.zajy;
   }

   public final Feature[] zab(GoogleApiManager.zaa<?> var1) {
      return this.zacp.getRequiredFeatures();
   }

   public final boolean zac(GoogleApiManager.zaa<?> var1) {
      return this.zacp.shouldAutoResolveMissingFeatures();
   }

   public final void zad(GoogleApiManager.zaa<?> var1) throws RemoteException {
      this.zacp.registerListener(var1.zaab(), this.zacn);
      if (this.zacp.getListenerKey() != null) {
         var1.zabk().put(this.zacp.getListenerKey(), new zabw(this.zacp, this.zacq));
      }

   }
}
