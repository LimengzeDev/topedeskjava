package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.SignInOptions;
import java.util.Set;

public final class zace extends com.google.android.gms.signin.internal.zac implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener {
   private static Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> zaki;
   private final Context mContext;
   private final Handler mHandler;
   private Set<Scope> mScopes;
   private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> zaau;
   private ClientSettings zaet;
   private com.google.android.gms.signin.zad zagb;
   private zach zakj;

   static {
      zaki = com.google.android.gms.signin.zaa.zaph;
   }

   public zace(Context var1, Handler var2, ClientSettings var3) {
      this(var1, var2, var3, zaki);
   }

   public zace(Context var1, Handler var2, ClientSettings var3, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var4) {
      this.mContext = var1;
      this.mHandler = var2;
      this.zaet = (ClientSettings)Preconditions.checkNotNull(var3, "ClientSettings must not be null");
      this.mScopes = var3.getRequiredScopes();
      this.zaau = var4;
   }

   // $FF: synthetic method
   static zach zaa(zace var0) {
      return var0.zakj;
   }

   // $FF: synthetic method
   static void zaa(zace var0, com.google.android.gms.signin.internal.zaj var1) {
      var0.zac(var1);
   }

   private final void zac(com.google.android.gms.signin.internal.zaj var1) {
      ConnectionResult var2 = var1.getConnectionResult();
      if (var2.isSuccess()) {
         ResolveAccountResponse var5 = var1.zacx();
         ConnectionResult var4 = var5.getConnectionResult();
         if (!var4.isSuccess()) {
            String var3 = String.valueOf(var4);
            StringBuilder var6 = new StringBuilder(String.valueOf(var3).length() + 48);
            var6.append("Sign-in succeeded with resolve account failure: ");
            var6.append(var3);
            Log.wtf("SignInCoordinator", var6.toString(), new Exception());
            this.zakj.zag(var4);
            this.zagb.disconnect();
            return;
         }

         this.zakj.zaa(var5.getAccountAccessor(), this.mScopes);
      } else {
         this.zakj.zag(var2);
      }

      this.zagb.disconnect();
   }

   public final void onConnected(Bundle var1) {
      this.zagb.zaa(this);
   }

   public final void onConnectionFailed(ConnectionResult var1) {
      this.zakj.zag(var1);
   }

   public final void onConnectionSuspended(int var1) {
      this.zagb.disconnect();
   }

   public final void zaa(zach var1) {
      com.google.android.gms.signin.zad var2 = this.zagb;
      if (var2 != null) {
         var2.disconnect();
      }

      this.zaet.setClientSessionId(System.identityHashCode(this));
      Api.AbstractClientBuilder var4 = this.zaau;
      Context var7 = this.mContext;
      Looper var5 = this.mHandler.getLooper();
      ClientSettings var3 = this.zaet;
      this.zagb = (com.google.android.gms.signin.zad)var4.buildClient(var7, var5, var3, var3.getSignInOptions(), this, this);
      this.zakj = var1;
      Set var6 = this.mScopes;
      if (var6 != null && !var6.isEmpty()) {
         this.zagb.connect();
      } else {
         this.mHandler.post(new zacf(this));
      }
   }

   public final void zab(com.google.android.gms.signin.internal.zaj var1) {
      this.mHandler.post(new zacg(this, var1));
   }

   public final com.google.android.gms.signin.zad zabq() {
      return this.zagb;
   }

   public final void zabs() {
      com.google.android.gms.signin.zad var1 = this.zagb;
      if (var1 != null) {
         var1.disconnect();
      }

   }
}
