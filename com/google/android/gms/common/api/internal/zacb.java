package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zacb extends UnregisterListenerMethod<A, L> {
   private final RegistrationMethods.Builder zakh;

   zacb(RegistrationMethods.Builder var1, ListenerHolder.ListenerKey var2) {
      super(var2);
      this.zakh = var1;
   }

   protected final void unregisterListener(A var1, TaskCompletionSource<Boolean> var2) throws RemoteException {
      RegistrationMethods.Builder.zab(this.zakh).accept(var1, var2);
   }
}
