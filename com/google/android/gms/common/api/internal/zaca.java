package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zaca extends RegisterListenerMethod<A, L> {
   private final RegistrationMethods.Builder zakh;

   zaca(RegistrationMethods.Builder var1, ListenerHolder var2, Feature[] var3, boolean var4) {
      super(var2, var3, var4);
      this.zakh = var1;
   }

   protected final void registerListener(A var1, TaskCompletionSource<Void> var2) throws RemoteException {
      RegistrationMethods.Builder.zaa(this.zakh).accept(var1, var2);
   }
}
