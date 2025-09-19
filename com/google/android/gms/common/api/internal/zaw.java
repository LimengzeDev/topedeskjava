package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.signin.SignInOptions;

public final class zaw<O extends Api.ApiOptions> extends GoogleApi<O> {
   private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> zace;
   private final Api.Client zaer;
   private final zaq zaes;
   private final ClientSettings zaet;

   public zaw(Context var1, Api<O> var2, Looper var3, Api.Client var4, zaq var5, ClientSettings var6, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var7) {
      super(var1, var2, var3);
      this.zaer = var4;
      this.zaes = var5;
      this.zaet = var6;
      this.zace = var7;
      this.zabm.zaa((GoogleApi)this);
   }

   public final Api.Client zaa(Looper var1, GoogleApiManager.zaa<O> var2) {
      this.zaes.zaa(var2);
      return this.zaer;
   }

   public final zace zaa(Context var1, Handler var2) {
      return new zace(var1, var2, this.zaet, this.zace);
   }

   public final Api.Client zaab() {
      return this.zaer;
   }
}
