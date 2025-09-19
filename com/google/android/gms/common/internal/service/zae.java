package com.google.android.gms.common.internal.service;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;

final class zae extends zah {
   zae(zad var1, GoogleApiClient var2) {
      super(var2);
   }

   // $FF: synthetic method
   protected final void doExecute(Api.AnyClient var1) throws RemoteException {
      ((zal)((zai)var1).getService()).zaa(new zaf(this));
   }
}
