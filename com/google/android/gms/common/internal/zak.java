package com.google.android.gms.common.internal;

import com.google.android.gms.common.api.Response;
import com.google.android.gms.common.api.Result;

final class zak implements PendingResultUtil.ResultConverter<R, T> {
   private final Response zaoz;

   zak(Response var1) {
      this.zaoz = var1;
   }

   // $FF: synthetic method
   public final Object convert(Result var1) {
      this.zaoz.setResult(var1);
      return this.zaoz;
   }
}
