package com.google.android.gms.signin.internal;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.auth.api.signin.internal.Storage;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClient;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.signin.SignInOptions;

public class SignInClientImpl extends GmsClient<zaf> implements com.google.android.gms.signin.zad {
   private final ClientSettings zaet;
   private Integer zaoe;
   private final boolean zasb;
   private final Bundle zasc;

   private SignInClientImpl(Context var1, Looper var2, boolean var3, ClientSettings var4, Bundle var5, GoogleApiClient.ConnectionCallbacks var6, GoogleApiClient.OnConnectionFailedListener var7) {
      super(var1, var2, 44, var4, var6, var7);
      this.zasb = true;
      this.zaet = var4;
      this.zasc = var5;
      this.zaoe = var4.getClientSessionId();
   }

   public SignInClientImpl(Context var1, Looper var2, boolean var3, ClientSettings var4, SignInOptions var5, GoogleApiClient.ConnectionCallbacks var6, GoogleApiClient.OnConnectionFailedListener var7) {
      this(var1, var2, true, var4, createBundleFromClientSettings(var4), var6, var7);
   }

   public static Bundle createBundleFromClientSettings(ClientSettings var0) {
      SignInOptions var1 = var0.getSignInOptions();
      Integer var2 = var0.getClientSessionId();
      Bundle var3 = new Bundle();
      var3.putParcelable("com.google.android.gms.signin.internal.clientRequestedAccount", var0.getAccount());
      if (var2 != null) {
         var3.putInt("com.google.android.gms.common.internal.ClientSettings.sessionId", var2);
      }

      if (var1 != null) {
         var3.putBoolean("com.google.android.gms.signin.internal.offlineAccessRequested", var1.isOfflineAccessRequested());
         var3.putBoolean("com.google.android.gms.signin.internal.idTokenRequested", var1.isIdTokenRequested());
         var3.putString("com.google.android.gms.signin.internal.serverClientId", var1.getServerClientId());
         var3.putBoolean("com.google.android.gms.signin.internal.usePromptModeForAuthCode", true);
         var3.putBoolean("com.google.android.gms.signin.internal.forceCodeForRefreshToken", var1.isForceCodeForRefreshToken());
         var3.putString("com.google.android.gms.signin.internal.hostedDomain", var1.getHostedDomain());
         var3.putBoolean("com.google.android.gms.signin.internal.waitForAccessTokenRefresh", var1.waitForAccessTokenRefresh());
         if (var1.getAuthApiSignInModuleVersion() != null) {
            var3.putLong("com.google.android.gms.signin.internal.authApiSignInModuleVersion", var1.getAuthApiSignInModuleVersion());
         }

         if (var1.getRealClientLibraryVersion() != null) {
            var3.putLong("com.google.android.gms.signin.internal.realClientLibraryVersion", var1.getRealClientLibraryVersion());
         }
      }

      return var3;
   }

   public final void connect() {
      this.connect(new BaseGmsClient.LegacyClientCallbackAdapter());
   }

   // $FF: synthetic method
   protected IInterface createServiceInterface(IBinder var1) {
      if (var1 == null) {
         return null;
      } else {
         IInterface var2 = var1.queryLocalInterface("com.google.android.gms.signin.internal.ISignInService");
         return (IInterface)(var2 instanceof zaf ? (zaf)var2 : new zag(var1));
      }
   }

   protected Bundle getGetServiceRequestExtraArgs() {
      String var1 = this.zaet.getRealClientPackageName();
      if (!this.getContext().getPackageName().equals(var1)) {
         this.zasc.putString("com.google.android.gms.signin.internal.realClientPackageName", this.zaet.getRealClientPackageName());
      }

      return this.zasc;
   }

   public int getMinApkVersion() {
      return 12451000;
   }

   protected String getServiceDescriptor() {
      return "com.google.android.gms.signin.internal.ISignInService";
   }

   protected String getStartServiceAction() {
      return "com.google.android.gms.signin.service.START";
   }

   public boolean requiresSignIn() {
      return this.zasb;
   }

   public final void zaa(IAccountAccessor var1, boolean var2) {
      try {
         ((zaf)this.getService()).zaa(var1, this.zaoe, var2);
      } catch (RemoteException var3) {
         Log.w("SignInClientImpl", "Remote service probably died when saveDefaultAccount is called");
      }
   }

   public final void zaa(zad var1) {
      Preconditions.checkNotNull(var1, "Expecting a valid ISignInCallbacks");

      RemoteException var10000;
      label41: {
         Account var4;
         boolean var10001;
         try {
            var4 = this.zaet.getAccountOrDefault();
         } catch (RemoteException var8) {
            var10000 = var8;
            var10001 = false;
            break label41;
         }

         GoogleSignInAccount var2 = null;

         try {
            if ("<<default account>>".equals(var4.name)) {
               var2 = Storage.getInstance(this.getContext()).getSavedDefaultGoogleSignInAccount();
            }
         } catch (RemoteException var7) {
            var10000 = var7;
            var10001 = false;
            break label41;
         }

         try {
            ResolveAccountRequest var10 = new ResolveAccountRequest(var4, this.zaoe, var2);
            zaf var11 = (zaf)this.getService();
            zah var12 = new zah(var10);
            var11.zaa(var12, var1);
            return;
         } catch (RemoteException var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      RemoteException var9 = var10000;
      Log.w("SignInClientImpl", "Remote service probably died when signIn is called");

      try {
         zaj var3 = new zaj(8);
         var1.zab(var3);
      } catch (RemoteException var5) {
         Log.wtf("SignInClientImpl", "ISignInCallbacks#onSignInComplete should be executed from the same process, unexpected RemoteException.", var9);
      }
   }

   public final void zacw() {
      try {
         ((zaf)this.getService()).zam(this.zaoe);
      } catch (RemoteException var2) {
         Log.w("SignInClientImpl", "Remote service probably died when clearAccountFromSessionStore is called");
      }
   }
}
