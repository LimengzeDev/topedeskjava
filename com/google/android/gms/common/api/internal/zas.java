package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;

final class zas implements zabs {
   private final Context mContext;
   private final Looper zabj;
   private final zaaw zaee;
   private final zabe zaef;
   private final zabe zaeg;
   private final Map<Api.AnyClientKey<?>, zabe> zaeh;
   private final Set<SignInConnectionListener> zaei = Collections.newSetFromMap(new WeakHashMap());
   private final Api.Client zaej;
   private Bundle zaek;
   private ConnectionResult zael = null;
   private ConnectionResult zaem = null;
   private boolean zaen = false;
   private final Lock zaeo;
   private int zaep = 0;

   private zas(Context var1, zaaw var2, Lock var3, Looper var4, GoogleApiAvailabilityLight var5, Map<Api.AnyClientKey<?>, Api.Client> var6, Map<Api.AnyClientKey<?>, Api.Client> var7, ClientSettings var8, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var9, Api.Client var10, ArrayList<zaq> var11, ArrayList<zaq> var12, Map<Api<?>, Boolean> var13, Map<Api<?>, Boolean> var14) {
      this.mContext = var1;
      this.zaee = var2;
      this.zaeo = var3;
      this.zabj = var4;
      this.zaej = var10;
      this.zaef = new zabe(var1, var2, var3, var4, var5, var7, (ClientSettings)null, var14, (Api.AbstractClientBuilder)null, var12, new zau(this, (zat)null));
      this.zaeg = new zabe(var1, var2, var3, var4, var5, var6, var8, var13, var9, var11, new zav(this, (zat)null));
      ArrayMap var15 = new ArrayMap();
      Iterator var16 = var7.keySet().iterator();

      while(var16.hasNext()) {
         var15.put((Api.AnyClientKey)var16.next(), this.zaef);
      }

      var16 = var6.keySet().iterator();

      while(var16.hasNext()) {
         var15.put((Api.AnyClientKey)var16.next(), this.zaeg);
      }

      this.zaeh = Collections.unmodifiableMap(var15);
   }

   // $FF: synthetic method
   static ConnectionResult zaa(zas var0, ConnectionResult var1) {
      var0.zael = var1;
      return var1;
   }

   public static zas zaa(Context var0, zaaw var1, Lock var2, Looper var3, GoogleApiAvailabilityLight var4, Map<Api.AnyClientKey<?>, Api.Client> var5, ClientSettings var6, Map<Api<?>, Boolean> var7, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var8, ArrayList<zaq> var9) {
      ArrayMap var13 = new ArrayMap();
      ArrayMap var14 = new ArrayMap();
      Iterator var15 = var5.entrySet().iterator();
      Api.Client var19 = null;

      while(var15.hasNext()) {
         Map.Entry var16 = (Map.Entry)var15.next();
         Api.Client var12 = (Api.Client)var16.getValue();
         if (var12.providesSignIn()) {
            var19 = var12;
         }

         if (var12.requiresSignIn()) {
            var13.put((Api.AnyClientKey)var16.getKey(), var12);
         } else {
            var14.put((Api.AnyClientKey)var16.getKey(), var12);
         }
      }

      Preconditions.checkState(var13.isEmpty() ^ true, "CompositeGoogleApiClient should not be used without any APIs that require sign-in.");
      ArrayMap var21 = new ArrayMap();
      ArrayMap var22 = new ArrayMap();
      Iterator var23 = var7.keySet().iterator();

      while(var23.hasNext()) {
         Api var17 = (Api)var23.next();
         Api.AnyClientKey var18 = var17.getClientKey();
         if (var13.containsKey(var18)) {
            var21.put(var17, (Boolean)var7.get(var17));
         } else {
            if (!var14.containsKey(var18)) {
               throw new IllegalStateException("Each API in the isOptionalMap must have a corresponding client in the clients map.");
            }

            var22.put(var17, (Boolean)var7.get(var17));
         }
      }

      ArrayList var20 = new ArrayList();
      ArrayList var24 = new ArrayList();
      ArrayList var25 = (ArrayList)var9;
      int var11 = var9.size();
      int var10 = 0;

      while(var10 < var11) {
         Object var26 = var9.get(var10);
         ++var10;
         zaq var27 = (zaq)var26;
         if (var21.containsKey(var27.mApi)) {
            var20.add(var27);
         } else {
            if (!var22.containsKey(var27.mApi)) {
               throw new IllegalStateException("Each ClientCallbacks must have a corresponding API in the isOptionalMap");
            }

            var24.add(var27);
         }
      }

      return new zas(var0, var1, var2, var3, var4, var13, var14, var6, var8, var19, var20, var24, var21, var22);
   }

   // $FF: synthetic method
   static Lock zaa(zas var0) {
      return var0.zaeo;
   }

   private final void zaa(int var1, boolean var2) {
      this.zaee.zab(var1, var2);
      this.zaem = null;
      this.zael = null;
   }

   private final void zaa(Bundle var1) {
      Bundle var2 = this.zaek;
      if (var2 == null) {
         this.zaek = var1;
      } else {
         if (var1 != null) {
            var2.putAll(var1);
         }

      }
   }

   private final void zaa(ConnectionResult var1) {
      label14: {
         int var2 = this.zaep;
         if (var2 != 1) {
            if (var2 != 2) {
               Log.wtf("CompositeGAC", "Attempted to call failure callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new Exception());
               break label14;
            }

            this.zaee.zac(var1);
         }

         this.zay();
      }

      this.zaep = 0;
   }

   // $FF: synthetic method
   static void zaa(zas var0, int var1, boolean var2) {
      var0.zaa(var1, var2);
   }

   // $FF: synthetic method
   static void zaa(zas var0, Bundle var1) {
      var0.zaa(var1);
   }

   private final boolean zaa(BaseImplementation.ApiMethodImpl<? extends Result, ? extends Api.AnyClient> var1) {
      Api.AnyClientKey var2 = var1.getClientKey();
      Preconditions.checkArgument(this.zaeh.containsKey(var2), "GoogleApiClient is not configured to use the API required for this call.");
      return ((zabe)this.zaeh.get(var2)).equals(this.zaeg);
   }

   // $FF: synthetic method
   static boolean zaa(zas var0, boolean var1) {
      var0.zaen = var1;
      return var1;
   }

   private final PendingIntent zaaa() {
      return this.zaej == null ? null : PendingIntent.getActivity(this.mContext, System.identityHashCode(this.zaee), this.zaej.getSignInIntent(), 134217728);
   }

   // $FF: synthetic method
   static ConnectionResult zab(zas var0, ConnectionResult var1) {
      var0.zaem = var1;
      return var1;
   }

   // $FF: synthetic method
   static void zab(zas var0) {
      var0.zax();
   }

   private static boolean zab(ConnectionResult var0) {
      return var0 != null && var0.isSuccess();
   }

   // $FF: synthetic method
   static boolean zac(zas var0) {
      return var0.zaen;
   }

   // $FF: synthetic method
   static ConnectionResult zad(zas var0) {
      return var0.zaem;
   }

   // $FF: synthetic method
   static zabe zae(zas var0) {
      return var0.zaeg;
   }

   // $FF: synthetic method
   static zabe zaf(zas var0) {
      return var0.zaef;
   }

   private final void zax() {
      ConnectionResult var2;
      if (zab(this.zael)) {
         if (zab(this.zaem) || this.zaz()) {
            label41: {
               int var1 = this.zaep;
               if (var1 != 1) {
                  if (var1 != 2) {
                     Log.wtf("CompositeGAC", "Attempted to call success callbacks in CONNECTION_MODE_NONE. Callbacks should be disabled via GmsClientSupervisor", new AssertionError());
                     break label41;
                  }

                  this.zaee.zab(this.zaek);
               }

               this.zay();
            }

            this.zaep = 0;
            return;
         }

         var2 = this.zaem;
         if (var2 != null) {
            if (this.zaep == 1) {
               this.zay();
               return;
            }

            this.zaa(var2);
            this.zaef.disconnect();
            return;
         }
      } else {
         if (this.zael != null && zab(this.zaem)) {
            this.zaeg.disconnect();
            this.zaa(this.zael);
            return;
         }

         var2 = this.zael;
         if (var2 != null && this.zaem != null) {
            if (this.zaeg.zahs < this.zaef.zahs) {
               var2 = this.zaem;
            }

            this.zaa(var2);
         }
      }

   }

   private final void zay() {
      Iterator var1 = this.zaei.iterator();

      while(var1.hasNext()) {
         ((SignInConnectionListener)var1.next()).onComplete();
      }

      this.zaei.clear();
   }

   private final boolean zaz() {
      ConnectionResult var1 = this.zaem;
      return var1 != null && var1.getErrorCode() == 4;
   }

   public final ConnectionResult blockingConnect() {
      throw new UnsupportedOperationException();
   }

   public final ConnectionResult blockingConnect(long var1, TimeUnit var3) {
      throw new UnsupportedOperationException();
   }

   public final void connect() {
      this.zaep = 2;
      this.zaen = false;
      this.zaem = null;
      this.zael = null;
      this.zaef.connect();
      this.zaeg.connect();
   }

   public final void disconnect() {
      this.zaem = null;
      this.zael = null;
      this.zaep = 0;
      this.zaef.disconnect();
      this.zaeg.disconnect();
      this.zay();
   }

   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      var3.append(var1).append("authClient").println(":");
      this.zaeg.dump(String.valueOf(var1).concat("  "), var2, var3, var4);
      var3.append(var1).append("anonClient").println(":");
      this.zaef.dump(String.valueOf(var1).concat("  "), var2, var3, var4);
   }

   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      if (this.zaa(var1)) {
         if (this.zaz()) {
            var1.setFailedResult(new Status(4, (String)null, this.zaaa()));
            return var1;
         } else {
            return this.zaeg.enqueue(var1);
         }
      } else {
         return this.zaef.enqueue(var1);
      }
   }

   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      if (this.zaa(var1)) {
         if (this.zaz()) {
            var1.setFailedResult(new Status(4, (String)null, this.zaaa()));
            return var1;
         } else {
            return this.zaeg.execute(var1);
         }
      } else {
         return this.zaef.execute(var1);
      }
   }

   public final ConnectionResult getConnectionResult(Api<?> var1) {
      if (((zabe)this.zaeh.get(var1.getClientKey())).equals(this.zaeg)) {
         return this.zaz() ? new ConnectionResult(4, this.zaaa()) : this.zaeg.getConnectionResult(var1);
      } else {
         return this.zaef.getConnectionResult(var1);
      }
   }

   public final boolean isConnected() {
      this.zaeo.lock();

      boolean var2;
      label176: {
         label175: {
            Throwable var10000;
            label180: {
               boolean var10001;
               try {
                  var2 = this.zaef.isConnected();
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label180;
               }

               boolean var3 = true;
               if (!var2) {
                  break label175;
               }

               var2 = var3;

               try {
                  if (this.zaeg.isConnected()) {
                     break label176;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label180;
               }

               var2 = var3;

               int var1;
               try {
                  if (this.zaz()) {
                     break label176;
                  }

                  var1 = this.zaep;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label180;
               }

               if (var1 == 1) {
                  var2 = var3;
                  break label176;
               }
               break label175;
            }

            Throwable var4 = var10000;
            this.zaeo.unlock();
            throw var4;
         }

         var2 = false;
      }

      this.zaeo.unlock();
      return var2;
   }

   public final boolean isConnecting() {
      this.zaeo.lock();
      boolean var5 = false;

      int var1;
      try {
         var5 = true;
         var1 = this.zaep;
         var5 = false;
      } finally {
         if (var5) {
            this.zaeo.unlock();
         }
      }

      boolean var2;
      if (var1 == 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.zaeo.unlock();
      return var2;
   }

   public final boolean maybeSignIn(SignInConnectionListener var1) {
      this.zaeo.lock();

      try {
         if (!this.isConnecting() && !this.isConnected() || this.zaeg.isConnected()) {
            return false;
         }

         this.zaei.add(var1);
         if (this.zaep == 0) {
            this.zaep = 1;
         }

         this.zaem = null;
         this.zaeg.connect();
      } finally {
         this.zaeo.unlock();
      }

      return true;
   }

   public final void maybeSignOut() {
      this.zaeo.lock();

      label106: {
         Throwable var10000;
         label105: {
            boolean var1;
            boolean var10001;
            try {
               var1 = this.isConnecting();
               this.zaeg.disconnect();
               ConnectionResult var2 = new ConnectionResult(4);
               this.zaem = var2;
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label105;
            }

            if (var1) {
               label99:
               try {
                  com.google.android.gms.internal.base.zap var3 = new com.google.android.gms.internal.base.zap(this.zabj);
                  zat var16 = new zat(this);
                  var3.post(var16);
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label99;
               }
            } else {
               label101:
               try {
                  this.zay();
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label101;
               }
            }
            break label106;
         }

         Throwable var17 = var10000;
         this.zaeo.unlock();
         throw var17;
      }

      this.zaeo.unlock();
   }

   public final void zaw() {
      this.zaef.zaw();
      this.zaeg.zaw();
   }
}
