package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Result;

public final class zabp<O extends Api.ApiOptions> extends zaag {
   private final GoogleApi<O> zajh;

   public zabp(GoogleApi<O> var1) {
      super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
      this.zajh = var1;
   }

   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      return this.zajh.doRead(var1);
   }

   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      return this.zajh.doWrite(var1);
   }

   public final Context getContext() {
      return this.zajh.getApplicationContext();
   }

   public final Looper getLooper() {
      return this.zajh.getLooper();
   }

   public final void zaa(zacm var1) {
   }

   public final void zab(zacm var1) {
   }
}
