package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.signin.SignInOptions;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Future;
import java.util.concurrent.locks.Lock;

public final class zaak implements zabd {
   private final Context mContext;
   private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> zace;
   private final Lock zaeo;
   private final ClientSettings zaet;
   private final Map<Api<?>, Boolean> zaew;
   private final GoogleApiAvailabilityLight zaey;
   private ConnectionResult zafh;
   private final zabe zaft;
   private int zafw;
   private int zafx = 0;
   private int zafy;
   private final Bundle zafz = new Bundle();
   private final Set<Api.AnyClientKey> zaga = new HashSet();
   private com.google.android.gms.signin.zad zagb;
   private boolean zagc;
   private boolean zagd;
   private boolean zage;
   private IAccountAccessor zagf;
   private boolean zagg;
   private boolean zagh;
   private ArrayList<Future<?>> zagi = new ArrayList();

   public zaak(zabe var1, ClientSettings var2, Map<Api<?>, Boolean> var3, GoogleApiAvailabilityLight var4, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var5, Lock var6, Context var7) {
      this.zaft = var1;
      this.zaet = var2;
      this.zaew = var3;
      this.zaey = var4;
      this.zace = var5;
      this.zaeo = var6;
      this.mContext = var7;
   }

   // $FF: synthetic method
   static Context zaa(zaak var0) {
      return var0.mContext;
   }

   // $FF: synthetic method
   static void zaa(zaak var0, ConnectionResult var1) {
      var0.zae(var1);
   }

   // $FF: synthetic method
   static void zaa(zaak var0, ConnectionResult var1, Api var2, boolean var3) {
      var0.zab(var1, var2, var3);
   }

   // $FF: synthetic method
   static void zaa(zaak var0, com.google.android.gms.signin.internal.zaj var1) {
      var0.zaa(var1);
   }

   private final void zaa(com.google.android.gms.signin.internal.zaj var1) {
      if (this.zac(0)) {
         ConnectionResult var2 = var1.getConnectionResult();
         if (var2.isSuccess()) {
            ResolveAccountResponse var5 = var1.zacx();
            ConnectionResult var4 = var5.getConnectionResult();
            if (!var4.isSuccess()) {
               String var6 = String.valueOf(var4);
               StringBuilder var3 = new StringBuilder(String.valueOf(var6).length() + 48);
               var3.append("Sign-in succeeded with resolve account failure: ");
               var3.append(var6);
               Log.wtf("GoogleApiClientConnecting", var3.toString(), new Exception());
               this.zae(var4);
            } else {
               this.zage = true;
               this.zagf = var5.getAccountAccessor();
               this.zagg = var5.getSaveDefaultAccount();
               this.zagh = var5.isFromCrossClientAuth();
               this.zaap();
            }
         } else if (this.zad(var2)) {
            this.zaar();
            this.zaap();
         } else {
            this.zae(var2);
         }
      }
   }

   // $FF: synthetic method
   static boolean zaa(zaak var0, int var1) {
      return var0.zac(0);
   }

   private final boolean zaao() {
      int var1 = this.zafy - 1;
      this.zafy = var1;
      if (var1 > 0) {
         return false;
      } else if (var1 < 0) {
         Log.w("GoogleApiClientConnecting", this.zaft.zaee.zaay());
         Log.wtf("GoogleApiClientConnecting", "GoogleApiClient received too many callbacks for the given step. Clients may be in an unexpected state; GoogleApiClient will now disconnect.", new Exception());
         this.zae(new ConnectionResult(8, (PendingIntent)null));
         return false;
      } else if (this.zafh != null) {
         this.zaft.zahs = this.zafw;
         this.zae(this.zafh);
         return false;
      } else {
         return true;
      }
   }

   private final void zaap() {
      if (this.zafy == 0) {
         if (!this.zagd || this.zage) {
            ArrayList var2 = new ArrayList();
            this.zafx = 1;
            this.zafy = this.zaft.zagz.size();
            Iterator var1 = this.zaft.zagz.keySet().iterator();

            while(var1.hasNext()) {
               Api.AnyClientKey var3 = (Api.AnyClientKey)var1.next();
               if (this.zaft.zahp.containsKey(var3)) {
                  if (this.zaao()) {
                     this.zaaq();
                  }
               } else {
                  var2.add((Api.Client)this.zaft.zagz.get(var3));
               }
            }

            if (!var2.isEmpty()) {
               this.zagi.add(zabh.zabb().submit(new zaaq(this, var2)));
            }
         }

      }
   }

   private final void zaaq() {
      this.zaft.zaba();
      zabh.zabb().execute(new zaal(this));
      com.google.android.gms.signin.zad var1 = this.zagb;
      if (var1 != null) {
         if (this.zagg) {
            var1.zaa(this.zagf, this.zagh);
         }

         this.zab(false);
      }

      Iterator var3 = this.zaft.zahp.keySet().iterator();

      while(var3.hasNext()) {
         Api.AnyClientKey var2 = (Api.AnyClientKey)var3.next();
         ((Api.Client)this.zaft.zagz.get(var2)).disconnect();
      }

      Bundle var4;
      if (this.zafz.isEmpty()) {
         var4 = null;
      } else {
         var4 = this.zafz;
      }

      this.zaft.zaht.zab(var4);
   }

   private final void zaar() {
      this.zagd = false;
      this.zaft.zaee.zaha = Collections.emptySet();
      Iterator var2 = this.zaga.iterator();

      while(var2.hasNext()) {
         Api.AnyClientKey var1 = (Api.AnyClientKey)var2.next();
         if (!this.zaft.zahp.containsKey(var1)) {
            this.zaft.zahp.put(var1, new ConnectionResult(17, (PendingIntent)null));
         }
      }

   }

   private final void zaas() {
      ArrayList var3 = this.zagi;
      ArrayList var4 = (ArrayList)var3;
      int var2 = var3.size();
      int var1 = 0;

      while(var1 < var2) {
         Object var5 = var3.get(var1);
         ++var1;
         ((Future)var5).cancel(true);
      }

      this.zagi.clear();
   }

   private final Set<Scope> zaat() {
      if (this.zaet == null) {
         return Collections.emptySet();
      } else {
         HashSet var2 = new HashSet(this.zaet.getRequiredScopes());
         Map var1 = this.zaet.getOptionalApiSettings();
         Iterator var4 = var1.keySet().iterator();

         while(var4.hasNext()) {
            Api var3 = (Api)var4.next();
            if (!this.zaft.zahp.containsKey(var3.getClientKey())) {
               var2.addAll(((ClientSettings.OptionalApiSettings)var1.get(var3)).mScopes);
            }
         }

         return var2;
      }
   }

   // $FF: synthetic method
   static GoogleApiAvailabilityLight zab(zaak var0) {
      return var0.zaey;
   }

   private final void zab(ConnectionResult var1, Api<?> var2, boolean var3) {
      boolean var4;
      int var7;
      label34: {
         var7 = var2.zah().getPriority();
         boolean var6 = false;
         if (var3) {
            boolean var5;
            if (!var1.hasResolution() && this.zaey.getErrorResolutionIntent(var1.getErrorCode()) == null) {
               var5 = false;
            } else {
               var5 = true;
            }

            var4 = var6;
            if (!var5) {
               break label34;
            }
         }

         if (this.zafh != null) {
            var4 = var6;
            if (var7 >= this.zafw) {
               break label34;
            }
         }

         var4 = true;
      }

      if (var4) {
         this.zafh = var1;
         this.zafw = var7;
      }

      this.zaft.zahp.put(var2.getClientKey(), var1);
   }

   private final void zab(boolean var1) {
      com.google.android.gms.signin.zad var2 = this.zagb;
      if (var2 != null) {
         if (var2.isConnected() && var1) {
            this.zagb.zacw();
         }

         this.zagb.disconnect();
         if (this.zaet.isSignInClientDisconnectFixEnabled()) {
            this.zagb = null;
         }

         this.zagf = null;
      }

   }

   // $FF: synthetic method
   static boolean zab(zaak var0, ConnectionResult var1) {
      return var0.zad(var1);
   }

   // $FF: synthetic method
   static Lock zac(zaak var0) {
      return var0.zaeo;
   }

   private final boolean zac(int var1) {
      if (this.zafx != var1) {
         Log.w("GoogleApiClientConnecting", this.zaft.zaee.zaay());
         String var4 = String.valueOf(this);
         StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 23);
         var3.append("Unexpected callback in ");
         var3.append(var4);
         Log.w("GoogleApiClientConnecting", var3.toString());
         int var2 = this.zafy;
         var3 = new StringBuilder(33);
         var3.append("mRemainingConnections=");
         var3.append(var2);
         Log.w("GoogleApiClientConnecting", var3.toString());
         String var6 = zad(this.zafx);
         String var5 = zad(var1);
         StringBuilder var7 = new StringBuilder(String.valueOf(var6).length() + 70 + String.valueOf(var5).length());
         var7.append("GoogleApiClient connecting is in step ");
         var7.append(var6);
         var7.append(" but received callback for step ");
         var7.append(var5);
         Log.wtf("GoogleApiClientConnecting", var7.toString(), new Exception());
         this.zae(new ConnectionResult(8, (PendingIntent)null));
         return false;
      } else {
         return true;
      }
   }

   // $FF: synthetic method
   static zabe zad(zaak var0) {
      return var0.zaft;
   }

   private static String zad(int var0) {
      if (var0 != 0) {
         return var0 != 1 ? "UNKNOWN" : "STEP_GETTING_REMOTE_SERVICE";
      } else {
         return "STEP_SERVICE_BINDINGS_AND_SIGN_IN";
      }
   }

   private final boolean zad(ConnectionResult var1) {
      return this.zagc && !var1.hasResolution();
   }

   private final void zae(ConnectionResult var1) {
      this.zaas();
      this.zab(var1.hasResolution() ^ true);
      this.zaft.zaf(var1);
      this.zaft.zaht.zac(var1);
   }

   // $FF: synthetic method
   static boolean zae(zaak var0) {
      return var0.zagd;
   }

   // $FF: synthetic method
   static com.google.android.gms.signin.zad zaf(zaak var0) {
      return var0.zagb;
   }

   // $FF: synthetic method
   static Set zag(zaak var0) {
      return var0.zaat();
   }

   // $FF: synthetic method
   static IAccountAccessor zah(zaak var0) {
      return var0.zagf;
   }

   // $FF: synthetic method
   static ClientSettings zai(zaak var0) {
      return var0.zaet;
   }

   // $FF: synthetic method
   static void zaj(zaak var0) {
      var0.zaar();
   }

   // $FF: synthetic method
   static void zak(zaak var0) {
      var0.zaap();
   }

   // $FF: synthetic method
   static boolean zal(zaak var0) {
      return var0.zaao();
   }

   public final void begin() {
      this.zaft.zahp.clear();
      this.zagd = false;
      this.zafh = null;
      this.zafx = 0;
      this.zagc = true;
      this.zage = false;
      this.zagg = false;
      HashMap var4 = new HashMap();
      Iterator var5 = this.zaew.keySet().iterator();

      boolean var1;
      boolean var3;
      Api var6;
      Api.Client var7;
      for(var1 = false; var5.hasNext(); var4.put(var7, new zaam(this, var6, var3))) {
         var6 = (Api)var5.next();
         var7 = (Api.Client)this.zaft.zagz.get(var6.getClientKey());
         boolean var2;
         if (var6.zah().getPriority() == 1) {
            var2 = true;
         } else {
            var2 = false;
         }

         var1 |= var2;
         var3 = (Boolean)this.zaew.get(var6);
         if (var7.requiresSignIn()) {
            this.zagd = true;
            if (var3) {
               this.zaga.add(var6.getClientKey());
            } else {
               this.zagc = false;
            }
         }
      }

      if (var1) {
         this.zagd = false;
      }

      if (this.zagd) {
         this.zaet.setClientSessionId(System.identityHashCode(this.zaft.zaee));
         zaat var12 = new zaat(this, (zaal)null);
         Api.AbstractClientBuilder var11 = this.zace;
         Context var9 = this.mContext;
         Looper var10 = this.zaft.zaee.getLooper();
         ClientSettings var8 = this.zaet;
         this.zagb = (com.google.android.gms.signin.zad)var11.buildClient(var9, var10, var8, var8.getSignInOptions(), var12, var12);
      }

      this.zafy = this.zaft.zagz.size();
      this.zagi.add(zabh.zabb().submit(new zaan(this, var4)));
   }

   public final void connect() {
   }

   public final boolean disconnect() {
      this.zaas();
      this.zab(true);
      this.zaft.zaf((ConnectionResult)null);
      return true;
   }

   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      this.zaft.zaee.zafc.add(var1);
      return var1;
   }

   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      throw new IllegalStateException("GoogleApiClient is not connected yet.");
   }

   public final void onConnected(Bundle var1) {
      if (this.zac(1)) {
         if (var1 != null) {
            this.zafz.putAll(var1);
         }

         if (this.zaao()) {
            this.zaaq();
         }

      }
   }

   public final void onConnectionSuspended(int var1) {
      this.zae(new ConnectionResult(8, (PendingIntent)null));
   }

   public final void zaa(ConnectionResult var1, Api<?> var2, boolean var3) {
      if (this.zac(1)) {
         this.zab(var1, var2, var3);
         if (this.zaao()) {
            this.zaaq();
         }

      }
   }
}
