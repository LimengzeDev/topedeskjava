package com.bumptech.glide.integration.okhttp3;

import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLSession;

// $FF: synthetic class
public final class OkHttpUrlLoader$Factory$$ExternalSyntheticLambda0 implements HostnameVerifier {
   public static final OkHttpUrlLoader$Factory$$ExternalSyntheticLambda0 INSTANCE = new OkHttpUrlLoader$Factory$$ExternalSyntheticLambda0();

   // $FF: synthetic method
   private OkHttpUrlLoader$Factory$$ExternalSyntheticLambda0() {
   }

   public final boolean verify(String var1, SSLSession var2) {
      return OkHttpUrlLoader.Factory.lambda$getInternalClient$0(var1, var2);
   }
}
