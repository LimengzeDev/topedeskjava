package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class zabe implements zabs, zar {
   private final Context mContext;
   private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> zace;
   final zaaw zaee;
   private final Lock zaeo;
   private final ClientSettings zaet;
   private final Map<Api<?>, Boolean> zaew;
   private final GoogleApiAvailabilityLight zaey;
   final Map<Api.AnyClientKey<?>, Api.Client> zagz;
   private final Condition zahn;
   private final zabg zaho;
   final Map<Api.AnyClientKey<?>, ConnectionResult> zahp = new HashMap();
   private volatile zabd zahq;
   private ConnectionResult zahr = null;
   int zahs;
   final zabt zaht;

   public zabe(Context var1, zaaw var2, Lock var3, Looper var4, GoogleApiAvailabilityLight var5, Map<Api.AnyClientKey<?>, Api.Client> var6, ClientSettings var7, Map<Api<?>, Boolean> var8, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var9, ArrayList<zaq> var10, zabt var11) {
      this.mContext = var1;
      this.zaeo = var3;
      this.zaey = var5;
      this.zagz = var6;
      this.zaet = var7;
      this.zaew = var8;
      this.zace = var9;
      this.zaee = var2;
      this.zaht = var11;
      ArrayList var14 = (ArrayList)var10;
      int var13 = var10.size();
      int var12 = 0;

      while(var12 < var13) {
         Object var15 = var10.get(var12);
         ++var12;
         ((zaq)var15).zaa(this);
      }

      this.zaho = new zabg(this, var4);
      this.zahn = var3.newCondition();
      this.zahq = new zaav(this);
   }

   // $FF: synthetic method
   static Lock zaa(zabe var0) {
      return var0.zaeo;
   }

   // $FF: synthetic method
   static zabd zab(zabe var0) {
      return var0.zahq;
   }

   public final ConnectionResult blockingConnect() {
      this.connect();

      while(this.isConnecting()) {
         try {
            this.zahn.await();
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, (PendingIntent)null);
         }
      }

      if (this.isConnected()) {
         return ConnectionResult.RESULT_SUCCESS;
      } else {
         ConnectionResult var1 = this.zahr;
         return var1 != null ? var1 : new ConnectionResult(13, (PendingIntent)null);
      }
   }

   public final ConnectionResult blockingConnect(long var1, TimeUnit var3) {
      this.connect();
      var1 = var3.toNanos(var1);

      while(this.isConnecting()) {
         boolean var10001;
         if (var1 <= 0L) {
            try {
               this.disconnect();
               return new ConnectionResult(14, (PendingIntent)null);
            } catch (InterruptedException var4) {
               var10001 = false;
            }
         } else {
            try {
               var1 = this.zahn.awaitNanos(var1);
               continue;
            } catch (InterruptedException var5) {
               var10001 = false;
            }
         }

         Thread.currentThread().interrupt();
         return new ConnectionResult(15, (PendingIntent)null);
      }

      if (this.isConnected()) {
         return ConnectionResult.RESULT_SUCCESS;
      } else {
         ConnectionResult var6 = this.zahr;
         if (var6 != null) {
            return var6;
         } else {
            return new ConnectionResult(13, (PendingIntent)null);
         }
      }
   }

   public final void connect() {
      this.zahq.connect();
   }

   public final void disconnect() {
      if (this.zahq.disconnect()) {
         this.zahp.clear();
      }

   }

   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      String var5 = String.valueOf(var1).concat("  ");
      var3.append(var1).append("mState=").println(this.zahq);
      Iterator var7 = this.zaew.keySet().iterator();

      while(var7.hasNext()) {
         Api var6 = (Api)var7.next();
         var3.append(var1).append(var6.getName()).println(":");
         ((Api.Client)this.zagz.get(var6.getClientKey())).dump(var5, var2, var3, var4);
      }

   }

   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      var1.zau();
      return this.zahq.enqueue(var1);
   }

   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      var1.zau();
      return this.zahq.execute(var1);
   }

   public final ConnectionResult getConnectionResult(Api<?> var1) {
      Api.AnyClientKey var2 = var1.getClientKey();
      if (this.zagz.containsKey(var2)) {
         if (((Api.Client)this.zagz.get(var2)).isConnected()) {
            return ConnectionResult.RESULT_SUCCESS;
         }

         if (this.zahp.containsKey(var2)) {
            return (ConnectionResult)this.zahp.get(var2);
         }
      }

      return null;
   }

   public final boolean isConnected() {
      return this.zahq instanceof zaah;
   }

   public final boolean isConnecting() {
      return this.zahq instanceof zaak;
   }

   public final boolean maybeSignIn(SignInConnectionListener var1) {
      return false;
   }

   public final void maybeSignOut() {
   }

   public final void onConnected(Bundle var1) {
      this.zaeo.lock();

      try {
         this.zahq.onConnected(var1);
      } finally {
         this.zaeo.unlock();
      }

   }

   public final void onConnectionSuspended(int var1) {
      this.zaeo.lock();

      try {
         this.zahq.onConnectionSuspended(var1);
      } finally {
         this.zaeo.unlock();
      }

   }

   public final void zaa(ConnectionResult var1, Api<?> var2, boolean var3) {
      this.zaeo.lock();

      try {
         this.zahq.zaa(var1, var2, var3);
      } finally {
         this.zaeo.unlock();
      }

   }

   final void zaa(zabf var1) {
      Message var2 = this.zaho.obtainMessage(1, var1);
      this.zaho.sendMessage(var2);
   }

   final void zaaz() {
      this.zaeo.lock();

      try {
         zaak var1 = new zaak(this, this.zaet, this.zaew, this.zaey, this.zace, this.zaeo, this.mContext);
         this.zahq = var1;
         this.zahq.begin();
         this.zahn.signalAll();
      } finally {
         this.zaeo.unlock();
      }

   }

   final void zab(RuntimeException var1) {
      Message var2 = this.zaho.obtainMessage(2, var1);
      this.zaho.sendMessage(var2);
   }

   final void zaba() {
      this.zaeo.lock();

      try {
         this.zaee.zaaw();
         zaah var1 = new zaah(this);
         this.zahq = var1;
         this.zahq.begin();
         this.zahn.signalAll();
      } finally {
         this.zaeo.unlock();
      }

   }

   final void zaf(ConnectionResult var1) {
      this.zaeo.lock();

      try {
         this.zahr = var1;
         zaav var4 = new zaav(this);
         this.zahq = var4;
         this.zahq.begin();
         this.zahn.signalAll();
      } finally {
         this.zaeo.unlock();
      }

   }

   public final void zaw() {
      if (this.isConnected()) {
         ((zaah)this.zahq).zaam();
      }

   }
}
