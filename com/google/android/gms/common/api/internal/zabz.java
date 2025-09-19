package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

// $FF: synthetic class
final class zabz implements RemoteCall {
   private final RegistrationMethods.Builder zakg;

   zabz(RegistrationMethods.Builder var1) {
      this.zakg = var1;
   }

   public final void accept(Object var1, Object var2) {
      this.zakg.zaa((Api.AnyClient)var1, (TaskCompletionSource)var2);
   }
}
