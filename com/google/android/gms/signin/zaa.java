package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.signin.internal.SignInClientImpl;

public final class zaa {
   public static final Api<SignInOptions> API;
   private static final Api.ClientKey<SignInClientImpl> CLIENT_KEY;
   public static final Api.AbstractClientBuilder<SignInClientImpl, SignInOptions> zaph;
   private static final Scope zar;
   private static final Api.ClientKey<SignInClientImpl> zars;
   private static final Api.AbstractClientBuilder<SignInClientImpl, Object> zart;
   private static final Api<Object> zaru;
   private static final Scope zas;

   static {
      Api.ClientKey var2 = new Api.ClientKey();
      CLIENT_KEY = var2;
      Api.ClientKey var0 = new Api.ClientKey();
      zars = var0;
      zab var1 = new zab();
      zaph = var1;
      zac var3 = new zac();
      zart = var3;
      zar = new Scope("profile");
      zas = new Scope("email");
      API = new Api("SignIn.API", var1, var2);
      zaru = new Api("SignIn.INTERNAL_API", var3, var0);
   }
}
