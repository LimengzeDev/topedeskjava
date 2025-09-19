package com.google.android.gms.common.api.internal;

import android.app.Application;
import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.util.Log;
import androidx.collection.ArrayMap;
import androidx.collection.ArraySet;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.UnsupportedApiCallException;
import com.google.android.gms.common.internal.BaseGmsClient;
import com.google.android.gms.common.internal.GoogleApiAvailabilityCache;
import com.google.android.gms.common.internal.IAccountAccessor;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.SimpleClientAdapter;
import com.google.android.gms.common.util.ArrayUtils;
import com.google.android.gms.common.util.PlatformVersion;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public class GoogleApiManager implements Handler.Callback {
   private static final Object lock = new Object();
   public static final Status zahx = new Status(4, "Sign-out occurred while this API call was in progress.");
   private static final Status zahy = new Status(4, "The user must be signed in to make this API call.");
   private static GoogleApiManager zaic;
   private final Handler handler;
   private long zahz = 5000L;
   private long zaia = 120000L;
   private long zaib = 10000L;
   private final Context zaid;
   private final GoogleApiAvailability zaie;
   private final GoogleApiAvailabilityCache zaif;
   private final AtomicInteger zaig = new AtomicInteger(1);
   private final AtomicInteger zaih = new AtomicInteger(0);
   private final Map<zai<?>, zaa<?>> zaii = new ConcurrentHashMap(5, 0.75F, 1);
   private zaae zaij = null;
   private final Set<zai<?>> zaik = new ArraySet();
   private final Set<zai<?>> zail = new ArraySet();

   private GoogleApiManager(Context var1, Looper var2, GoogleApiAvailability var3) {
      this.zaid = var1;
      com.google.android.gms.internal.base.zap var4 = new com.google.android.gms.internal.base.zap(var2, this);
      this.handler = var4;
      this.zaie = var3;
      this.zaif = new GoogleApiAvailabilityCache(var3);
      var4.sendMessage(var4.obtainMessage(6));
   }

   public static void reportSignOut() {
      Object var0 = lock;
      synchronized(var0){}

      Throwable var10000;
      boolean var10001;
      label176: {
         GoogleApiManager var1;
         try {
            var1 = zaic;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label176;
         }

         if (var1 != null) {
            try {
               var1.zaih.incrementAndGet();
               Handler var22 = var1.handler;
               var22.sendMessageAtFrontOfQueue(var22.obtainMessage(10));
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label176;
            }
         }

         label165:
         try {
            return;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label165;
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            continue;
         }
      }
   }

   public static GoogleApiManager zab(Context var0) {
      Object var1 = lock;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (zaic == null) {
               HandlerThread var2 = new HandlerThread("GoogleApiHandler", 9);
               var2.start();
               Looper var18 = var2.getLooper();
               GoogleApiManager var3 = new GoogleApiManager(var0.getApplicationContext(), var18, GoogleApiAvailability.getInstance());
               zaic = var3;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            GoogleApiManager var17 = zaic;
            return var17;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var16 = var10000;

         try {
            throw var16;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   private final void zab(GoogleApi<?> var1) {
      zai var4 = var1.zak();
      zaa var3 = (zaa)this.zaii.get(var4);
      zaa var2 = var3;
      if (var3 == null) {
         var2 = new zaa(this, var1);
         this.zaii.put(var4, var2);
      }

      if (var2.requiresSignIn()) {
         this.zail.add(var4);
      }

      var2.connect();
   }

   public static GoogleApiManager zabc() {
      // $FF: Couldn't be decompiled
   }

   public boolean handleMessage(Message var1) {
      int var2 = var1.what;
      long var4 = 300000L;
      zai var6 = null;
      zab var9;
      zaa var12;
      StringBuilder var13;
      Iterator var16;
      switch (var2) {
         case 1:
            if ((Boolean)var1.obj) {
               var4 = 10000L;
            }

            this.zaib = var4;
            this.handler.removeMessages(12);
            Iterator var23 = this.zaii.keySet().iterator();

            while(var23.hasNext()) {
               var6 = (zai)var23.next();
               Handler var15 = this.handler;
               var15.sendMessageDelayed(var15.obtainMessage(12, var6), this.zaib);
            }

            return true;
         case 2:
            zak var21 = (zak)var1.obj;
            Iterator var14 = var21.zap().iterator();

            while(var14.hasNext()) {
               zai var25 = (zai)var14.next();
               zaa var22 = (zaa)this.zaii.get(var25);
               if (var22 == null) {
                  var21.zaa(var25, new ConnectionResult(13), (String)null);
                  return true;
               }

               if (var22.isConnected()) {
                  var21.zaa(var25, ConnectionResult.RESULT_SUCCESS, var22.zaab().getEndpointPackageName());
               } else if (var22.zabm() != null) {
                  var21.zaa(var25, var22.zabm(), (String)null);
               } else {
                  var22.zaa(var21);
                  var22.connect();
               }
            }

            return true;
         case 3:
            var16 = this.zaii.values().iterator();

            while(var16.hasNext()) {
               var12 = (zaa)var16.next();
               var12.zabl();
               var12.connect();
            }

            return true;
         case 4:
         case 8:
         case 13:
            zabv var20 = (zabv)var1.obj;
            zaa var18 = (zaa)this.zaii.get(var20.zajt.zak());
            var12 = var18;
            if (var18 == null) {
               this.zab(var20.zajt);
               var12 = (zaa)this.zaii.get(var20.zajt.zak());
            }

            if (var12.requiresSignIn() && this.zaih.get() != var20.zajs) {
               var20.zajr.zaa(zahx);
               var12.zabj();
            } else {
               var12.zaa(var20.zajr);
            }
            break;
         case 5:
            var2 = var1.arg1;
            ConnectionResult var7 = (ConnectionResult)var1.obj;
            Iterator var8 = this.zaii.values().iterator();

            do {
               var12 = var6;
               if (!var8.hasNext()) {
                  break;
               }

               var12 = (zaa)var8.next();
            } while(var12.getInstanceId() != var2);

            if (var12 != null) {
               String var17 = this.zaie.getErrorString(var7.getErrorCode());
               String var24 = var7.getErrorMessage();
               StringBuilder var19 = new StringBuilder(String.valueOf(var17).length() + 69 + String.valueOf(var24).length());
               var19.append("Error resolution was canceled by the user, original error message: ");
               var19.append(var17);
               var19.append(": ");
               var19.append(var24);
               var12.zac(new Status(17, var19.toString()));
            } else {
               var13 = new StringBuilder(76);
               var13.append("Could not find API instance ");
               var13.append(var2);
               var13.append(" while trying to fail enqueued calls.");
               Log.wtf("GoogleApiManager", var13.toString(), new Exception());
            }
            break;
         case 6:
            if (PlatformVersion.isAtLeastIceCreamSandwich() && this.zaid.getApplicationContext() instanceof Application) {
               BackgroundDetector.initialize((Application)this.zaid.getApplicationContext());
               BackgroundDetector.getInstance().addListener(new zabi(this));
               if (!BackgroundDetector.getInstance().readCurrentStateIfPossible(true)) {
                  this.zaib = 300000L;
               }
            }
            break;
         case 7:
            this.zab((GoogleApi)var1.obj);
            break;
         case 9:
            if (this.zaii.containsKey(var1.obj)) {
               ((zaa)this.zaii.get(var1.obj)).resume();
            }
            break;
         case 10:
            var16 = this.zail.iterator();

            while(var16.hasNext()) {
               zai var11 = (zai)var16.next();
               ((zaa)this.zaii.remove(var11)).zabj();
            }

            this.zail.clear();
            break;
         case 11:
            if (this.zaii.containsKey(var1.obj)) {
               ((zaa)this.zaii.get(var1.obj)).zaav();
            }
            break;
         case 12:
            if (this.zaii.containsKey(var1.obj)) {
               ((zaa)this.zaii.get(var1.obj)).zabp();
            }
            break;
         case 14:
            zaaf var10 = (zaaf)var1.obj;
            var6 = var10.zak();
            if (!this.zaii.containsKey(var6)) {
               var10.zaal().setResult(false);
            } else {
               boolean var3 = GoogleApiManager.zaa.zaa((zaa)this.zaii.get(var6), false);
               var10.zaal().setResult(var3);
            }
            break;
         case 15:
            var9 = (zab)var1.obj;
            if (this.zaii.containsKey(var9.zajb)) {
               ((zaa)this.zaii.get(var9.zajb)).zaa(var9);
            }
            break;
         case 16:
            var9 = (zab)var1.obj;
            if (this.zaii.containsKey(var9.zajb)) {
               ((zaa)this.zaii.get(var9.zajb)).zab(var9);
            }
            break;
         default:
            var2 = var1.what;
            var13 = new StringBuilder(31);
            var13.append("Unknown message id: ");
            var13.append(var2);
            Log.w("GoogleApiManager", var13.toString());
            return false;
      }

      return true;
   }

   final void maybeSignOut() {
      this.zaih.incrementAndGet();
      Handler var1 = this.handler;
      var1.sendMessage(var1.obtainMessage(10));
   }

   final PendingIntent zaa(zai<?> var1, int var2) {
      zaa var3 = (zaa)this.zaii.get(var1);
      if (var3 == null) {
         return null;
      } else {
         com.google.android.gms.signin.zad var4 = var3.zabq();
         return var4 == null ? null : PendingIntent.getActivity(this.zaid, var2, var4.getSignInIntent(), 134217728);
      }
   }

   public final <O extends Api.ApiOptions> Task<Boolean> zaa(GoogleApi<O> var1, ListenerHolder.ListenerKey<?> var2) {
      TaskCompletionSource var3 = new TaskCompletionSource();
      zah var5 = new zah(var2, var3);
      Handler var4 = this.handler;
      var4.sendMessage(var4.obtainMessage(13, new zabv(var5, this.zaih.get(), var1)));
      return var3.getTask();
   }

   public final <O extends Api.ApiOptions> Task<Void> zaa(GoogleApi<O> var1, RegisterListenerMethod<Api.AnyClient, ?> var2, UnregisterListenerMethod<Api.AnyClient, ?> var3) {
      TaskCompletionSource var4 = new TaskCompletionSource();
      zaf var6 = new zaf(new zabw(var2, var3), var4);
      Handler var5 = this.handler;
      var5.sendMessage(var5.obtainMessage(8, new zabv(var6, this.zaih.get(), var1)));
      return var4.getTask();
   }

   public final Task<Map<zai<?>, String>> zaa(Iterable<? extends GoogleApi<?>> var1) {
      zak var2 = new zak(var1);
      Handler var3 = this.handler;
      var3.sendMessage(var3.obtainMessage(2, var2));
      return var2.getTask();
   }

   public final void zaa(ConnectionResult var1, int var2) {
      if (!this.zac(var1, var2)) {
         Handler var3 = this.handler;
         var3.sendMessage(var3.obtainMessage(5, var2, 0, var1));
      }

   }

   public final void zaa(GoogleApi<?> var1) {
      Handler var2 = this.handler;
      var2.sendMessage(var2.obtainMessage(7, var1));
   }

   public final <O extends Api.ApiOptions> void zaa(GoogleApi<O> var1, int var2, BaseImplementation.ApiMethodImpl<? extends Result, Api.AnyClient> var3) {
      zae var5 = new zae(var2, var3);
      Handler var4 = this.handler;
      var4.sendMessage(var4.obtainMessage(4, new zabv(var5, this.zaih.get(), var1)));
   }

   public final <O extends Api.ApiOptions, ResultT> void zaa(GoogleApi<O> var1, int var2, TaskApiCall<Api.AnyClient, ResultT> var3, TaskCompletionSource<ResultT> var4, StatusExceptionMapper var5) {
      zag var7 = new zag(var2, var3, var4, var5);
      Handler var6 = this.handler;
      var6.sendMessage(var6.obtainMessage(4, new zabv(var7, this.zaih.get(), var1)));
   }

   public final void zaa(zaae var1) {
      Object var2 = lock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.zaij != var1) {
               this.zaij = var1;
               this.zaik.clear();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            this.zaik.addAll(var1.zaaj());
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   final void zab(zaae var1) {
      Object var2 = lock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (this.zaij == var1) {
               this.zaij = null;
               this.zaik.clear();
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var15 = var10000;

         try {
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            continue;
         }
      }
   }

   public final int zabd() {
      return this.zaig.getAndIncrement();
   }

   public final Task<Boolean> zac(GoogleApi<?> var1) {
      zaaf var2 = new zaaf(var1.zak());
      Handler var3 = this.handler;
      var3.sendMessage(var3.obtainMessage(14, var2));
      return var2.zaal().getTask();
   }

   final boolean zac(ConnectionResult var1, int var2) {
      return this.zaie.zaa(this.zaid, var1, var2);
   }

   public final void zao() {
      Handler var1 = this.handler;
      var1.sendMessage(var1.obtainMessage(3));
   }

   public final class zaa<O extends Api.ApiOptions> implements GoogleApiClient.ConnectionCallbacks, GoogleApiClient.OnConnectionFailedListener, zar {
      private final zai<O> zafq;
      final GoogleApiManager zaim;
      private final Queue<com.google.android.gms.common.api.internal.zab> zain;
      private final Api.Client zaio;
      private final Api.AnyClient zaip;
      private final zaab zaiq;
      private final Set<zak> zair;
      private final Map<ListenerHolder.ListenerKey<?>, zabw> zais;
      private final int zait;
      private final zace zaiu;
      private boolean zaiv;
      private final List<zab> zaiw;
      private ConnectionResult zaix;

      public zaa(GoogleApiManager var1, GoogleApi var2) {
         this.zaim = var1;
         this.zain = new LinkedList();
         this.zair = new HashSet();
         this.zais = new HashMap();
         this.zaiw = new ArrayList();
         this.zaix = null;
         Api.Client var3 = var2.zaa(var1.handler.getLooper(), this);
         this.zaio = var3;
         if (var3 instanceof SimpleClientAdapter) {
            this.zaip = ((SimpleClientAdapter)var3).getClient();
         } else {
            this.zaip = var3;
         }

         this.zafq = var2.zak();
         this.zaiq = new zaab();
         this.zait = var2.getInstanceId();
         if (var3.requiresSignIn()) {
            this.zaiu = var2.zaa(var1.zaid, var1.handler);
         } else {
            this.zaiu = null;
         }
      }

      private final Feature zaa(Feature[] var1) {
         if (var1 != null && var1.length != 0) {
            Feature[] var6 = this.zaio.getAvailableFeatures();
            byte var3 = 0;
            Feature[] var5 = var6;
            if (var6 == null) {
               var5 = new Feature[0];
            }

            ArrayMap var9 = new ArrayMap(var5.length);
            int var4 = var5.length;

            int var2;
            for(var2 = 0; var2 < var4; ++var2) {
               Feature var7 = var5[var2];
               var9.put(var7.getName(), var7.getVersion());
            }

            var4 = var1.length;

            for(var2 = var3; var2 < var4; ++var2) {
               Feature var8 = var1[var2];
               if (!var9.containsKey(var8.getName()) || (Long)var9.get(var8.getName()) < var8.getVersion()) {
                  return var8;
               }
            }
         }

         return null;
      }

      private final void zaa(zab var1) {
         if (this.zaiw.contains(var1)) {
            if (!this.zaiv) {
               if (!this.zaio.isConnected()) {
                  this.connect();
                  return;
               }

               this.zabi();
            }

         }
      }

      // $FF: synthetic method
      static boolean zaa(zaa var0, boolean var1) {
         return var0.zac(false);
      }

      private final void zab(zab var1) {
         if (this.zaiw.remove(var1)) {
            this.zaim.handler.removeMessages(15, var1);
            this.zaim.handler.removeMessages(16, var1);
            Feature var8 = var1.zajc;
            ArrayList var4 = new ArrayList(this.zain.size());
            Iterator var5 = this.zain.iterator();

            while(var5.hasNext()) {
               com.google.android.gms.common.api.internal.zab var6 = (com.google.android.gms.common.api.internal.zab)var5.next();
               if (var6 instanceof com.google.android.gms.common.api.internal.zac) {
                  Feature[] var7 = ((com.google.android.gms.common.api.internal.zac)var6).zab(this);
                  if (var7 != null && ArrayUtils.contains(var7, var8)) {
                     var4.add(var6);
                  }
               }
            }

            ArrayList var9 = (ArrayList)var4;
            int var3 = var4.size();
            int var2 = 0;

            while(var2 < var3) {
               Object var10 = var4.get(var2);
               ++var2;
               com.google.android.gms.common.api.internal.zab var11 = (com.google.android.gms.common.api.internal.zab)var10;
               this.zain.remove(var11);
               var11.zaa((RuntimeException)(new UnsupportedApiCallException(var8)));
            }
         }

      }

      private final boolean zab(com.google.android.gms.common.api.internal.zab var1) {
         if (!(var1 instanceof com.google.android.gms.common.api.internal.zac)) {
            this.zac(var1);
            return true;
         } else {
            com.google.android.gms.common.api.internal.zac var3 = (com.google.android.gms.common.api.internal.zac)var1;
            Feature var4 = this.zaa(var3.zab(this));
            if (var4 == null) {
               this.zac(var1);
               return true;
            } else {
               if (var3.zac(this)) {
                  zab var5 = new zab(this.zafq, var4, (zabi)null);
                  int var2 = this.zaiw.indexOf(var5);
                  if (var2 >= 0) {
                     var5 = (zab)this.zaiw.get(var2);
                     this.zaim.handler.removeMessages(15, var5);
                     this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 15, var5), this.zaim.zahz);
                  } else {
                     this.zaiw.add(var5);
                     this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 15, var5), this.zaim.zahz);
                     this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 16, var5), this.zaim.zaia);
                     ConnectionResult var6 = new ConnectionResult(2, (PendingIntent)null);
                     if (!this.zah(var6)) {
                        this.zaim.zac(var6, this.zait);
                     }
                  }
               } else {
                  var3.zaa((RuntimeException)(new UnsupportedApiCallException(var4)));
               }

               return false;
            }
         }
      }

      private final void zabg() {
         this.zabl();
         this.zai(ConnectionResult.RESULT_SUCCESS);
         this.zabn();
         Iterator var1 = this.zais.values().iterator();

         while(var1.hasNext()) {
            zabw var2 = (zabw)var1.next();
            if (this.zaa(var2.zajx.getRequiredFeatures()) != null) {
               var1.remove();
            } else {
               try {
                  RegisterListenerMethod var4 = var2.zajx;
                  Api.AnyClient var3 = this.zaip;
                  TaskCompletionSource var7 = new TaskCompletionSource();
                  var4.registerListener(var3, var7);
               } catch (DeadObjectException var5) {
                  this.onConnectionSuspended(1);
                  this.zaio.disconnect();
                  break;
               } catch (RemoteException var6) {
                  var1.remove();
               }
            }
         }

         this.zabi();
         this.zabo();
      }

      private final void zabh() {
         this.zabl();
         this.zaiv = true;
         this.zaiq.zaai();
         this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 9, this.zafq), this.zaim.zahz);
         this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 11, this.zafq), this.zaim.zaia);
         this.zaim.zaif.flush();
      }

      private final void zabi() {
         ArrayList var4 = new ArrayList(this.zain);
         ArrayList var5 = (ArrayList)var4;
         int var3 = var4.size();
         int var1 = 0;

         while(var1 < var3) {
            Object var6 = var4.get(var1);
            int var2 = var1 + 1;
            com.google.android.gms.common.api.internal.zab var7 = (com.google.android.gms.common.api.internal.zab)var6;
            if (!this.zaio.isConnected()) {
               break;
            }

            var1 = var2;
            if (this.zab(var7)) {
               this.zain.remove(var7);
               var1 = var2;
            }
         }

      }

      private final void zabn() {
         if (this.zaiv) {
            this.zaim.handler.removeMessages(11, this.zafq);
            this.zaim.handler.removeMessages(9, this.zafq);
            this.zaiv = false;
         }

      }

      private final void zabo() {
         this.zaim.handler.removeMessages(12, this.zafq);
         this.zaim.handler.sendMessageDelayed(this.zaim.handler.obtainMessage(12, this.zafq), this.zaim.zaib);
      }

      private final void zac(com.google.android.gms.common.api.internal.zab var1) {
         var1.zaa(this.zaiq, this.requiresSignIn());

         try {
            var1.zaa(this);
         } catch (DeadObjectException var2) {
            this.onConnectionSuspended(1);
            this.zaio.disconnect();
         }
      }

      private final boolean zac(boolean var1) {
         Preconditions.checkHandlerThread(this.zaim.handler);
         if (this.zaio.isConnected() && this.zais.size() == 0) {
            if (this.zaiq.zaag()) {
               if (var1) {
                  this.zabo();
               }

               return false;
            } else {
               this.zaio.disconnect();
               return true;
            }
         } else {
            return false;
         }
      }

      // $FF: synthetic method
      static void zae(zaa var0) {
         var0.zabg();
      }

      // $FF: synthetic method
      static void zaf(zaa var0) {
         var0.zabh();
      }

      // $FF: synthetic method
      static Api.Client zag(zaa var0) {
         return var0.zaio;
      }

      private final boolean zah(ConnectionResult var1) {
         Object var2 = GoogleApiManager.lock;
         synchronized(var2){}

         Throwable var10000;
         boolean var10001;
         label131: {
            try {
               if (this.zaim.zaij != null && this.zaim.zaik.contains(this.zafq)) {
                  this.zaim.zaij.zab(var1, this.zait);
                  return true;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label131;
            }

            label128:
            try {
               return false;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               break label128;
            }
         }

         while(true) {
            Throwable var15 = var10000;

            try {
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               continue;
            }
         }
      }

      private final void zai(ConnectionResult var1) {
         String var2;
         zak var4;
         for(Iterator var3 = this.zair.iterator(); var3.hasNext(); var4.zaa(this.zafq, var1, var2)) {
            var4 = (zak)var3.next();
            var2 = null;
            if (Objects.equal(var1, ConnectionResult.RESULT_SUCCESS)) {
               var2 = this.zaio.getEndpointPackageName();
            }
         }

         this.zair.clear();
      }

      public final void connect() {
         Preconditions.checkHandlerThread(this.zaim.handler);
         if (!this.zaio.isConnected() && !this.zaio.isConnecting()) {
            int var1 = this.zaim.zaif.getClientAvailability(this.zaim.zaid, this.zaio);
            if (var1 != 0) {
               this.onConnectionFailed(new ConnectionResult(var1, (PendingIntent)null));
               return;
            }

            zac var2 = this.zaim.new zac(this.zaim, this.zaio, this.zafq);
            if (this.zaio.requiresSignIn()) {
               this.zaiu.zaa((zach)var2);
            }

            this.zaio.connect(var2);
         }

      }

      public final int getInstanceId() {
         return this.zait;
      }

      final boolean isConnected() {
         return this.zaio.isConnected();
      }

      public final void onConnected(Bundle var1) {
         if (Looper.myLooper() == this.zaim.handler.getLooper()) {
            this.zabg();
         } else {
            this.zaim.handler.post(new zabj(this));
         }
      }

      public final void onConnectionFailed(ConnectionResult var1) {
         Preconditions.checkHandlerThread(this.zaim.handler);
         zace var2 = this.zaiu;
         if (var2 != null) {
            var2.zabs();
         }

         this.zabl();
         this.zaim.zaif.flush();
         this.zai(var1);
         if (var1.getErrorCode() == 4) {
            this.zac(GoogleApiManager.zahy);
         } else if (this.zain.isEmpty()) {
            this.zaix = var1;
         } else if (!this.zah(var1)) {
            if (!this.zaim.zac(var1, this.zait)) {
               if (var1.getErrorCode() == 18) {
                  this.zaiv = true;
               }

               if (this.zaiv) {
                  this.zaim.handler.sendMessageDelayed(Message.obtain(this.zaim.handler, 9, this.zafq), this.zaim.zahz);
                  return;
               }

               String var4 = this.zafq.zan();
               StringBuilder var3 = new StringBuilder(String.valueOf(var4).length() + 38);
               var3.append("API: ");
               var3.append(var4);
               var3.append(" is not available on this device.");
               this.zac(new Status(17, var3.toString()));
            }

         }
      }

      public final void onConnectionSuspended(int var1) {
         if (Looper.myLooper() == this.zaim.handler.getLooper()) {
            this.zabh();
         } else {
            this.zaim.handler.post(new zabk(this));
         }
      }

      public final boolean requiresSignIn() {
         return this.zaio.requiresSignIn();
      }

      public final void resume() {
         Preconditions.checkHandlerThread(this.zaim.handler);
         if (this.zaiv) {
            this.connect();
         }

      }

      public final void zaa(ConnectionResult var1, Api<?> var2, boolean var3) {
         if (Looper.myLooper() == this.zaim.handler.getLooper()) {
            this.onConnectionFailed(var1);
         } else {
            this.zaim.handler.post(new zabl(this, var1));
         }
      }

      public final void zaa(com.google.android.gms.common.api.internal.zab var1) {
         Preconditions.checkHandlerThread(this.zaim.handler);
         if (this.zaio.isConnected()) {
            if (this.zab(var1)) {
               this.zabo();
            } else {
               this.zain.add(var1);
            }
         } else {
            this.zain.add(var1);
            ConnectionResult var2 = this.zaix;
            if (var2 != null && var2.hasResolution()) {
               this.onConnectionFailed(this.zaix);
            } else {
               this.connect();
            }
         }
      }

      public final void zaa(zak var1) {
         Preconditions.checkHandlerThread(this.zaim.handler);
         this.zair.add(var1);
      }

      public final Api.Client zaab() {
         return this.zaio;
      }

      public final void zaav() {
         Preconditions.checkHandlerThread(this.zaim.handler);
         if (this.zaiv) {
            this.zabn();
            Status var1;
            if (this.zaim.zaie.isGooglePlayServicesAvailable(this.zaim.zaid) == 18) {
               var1 = new Status(8, "Connection timed out while waiting for Google Play services update to complete.");
            } else {
               var1 = new Status(8, "API failed to connect while resuming due to an unknown error.");
            }

            this.zac(var1);
            this.zaio.disconnect();
         }

      }

      public final void zabj() {
         Preconditions.checkHandlerThread(this.zaim.handler);
         this.zac(GoogleApiManager.zahx);
         this.zaiq.zaah();
         ListenerHolder.ListenerKey[] var3 = (ListenerHolder.ListenerKey[])this.zais.keySet().toArray(new ListenerHolder.ListenerKey[this.zais.size()]);
         int var2 = var3.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            this.zaa((com.google.android.gms.common.api.internal.zab)(new zah(var3[var1], new TaskCompletionSource())));
         }

         this.zai(new ConnectionResult(4));
         if (this.zaio.isConnected()) {
            this.zaio.onUserSignOut(new zabm(this));
         }

      }

      public final Map<ListenerHolder.ListenerKey<?>, zabw> zabk() {
         return this.zais;
      }

      public final void zabl() {
         Preconditions.checkHandlerThread(this.zaim.handler);
         this.zaix = null;
      }

      public final ConnectionResult zabm() {
         Preconditions.checkHandlerThread(this.zaim.handler);
         return this.zaix;
      }

      public final boolean zabp() {
         return this.zac(true);
      }

      final com.google.android.gms.signin.zad zabq() {
         zace var1 = this.zaiu;
         return var1 == null ? null : var1.zabq();
      }

      public final void zac(Status var1) {
         Preconditions.checkHandlerThread(this.zaim.handler);
         Iterator var2 = this.zain.iterator();

         while(var2.hasNext()) {
            ((com.google.android.gms.common.api.internal.zab)var2.next()).zaa(var1);
         }

         this.zain.clear();
      }

      public final void zag(ConnectionResult var1) {
         Preconditions.checkHandlerThread(this.zaim.handler);
         this.zaio.disconnect();
         this.onConnectionFailed(var1);
      }
   }

   private static final class zab {
      private final zai<?> zajb;
      private final Feature zajc;

      private zab(zai<?> var1, Feature var2) {
         this.zajb = var1;
         this.zajc = var2;
      }

      // $FF: synthetic method
      zab(zai var1, Feature var2, zabi var3) {
         this(var1, var2);
      }

      public final boolean equals(Object var1) {
         if (var1 != null && var1 instanceof zab) {
            zab var2 = (zab)var1;
            if (Objects.equal(this.zajb, var2.zajb) && Objects.equal(this.zajc, var2.zajc)) {
               return true;
            }
         }

         return false;
      }

      public final int hashCode() {
         return Objects.hashCode(this.zajb, this.zajc);
      }

      public final String toString() {
         return Objects.toStringHelper(this).add("key", this.zajb).add("feature", this.zajc).toString();
      }
   }

   private final class zac implements zach, BaseGmsClient.ConnectionProgressReportCallbacks {
      private final zai<?> zafq;
      final GoogleApiManager zaim;
      private final Api.Client zaio;
      private IAccountAccessor zajd;
      private Set<Scope> zaje;
      private boolean zajf;

      public zac(GoogleApiManager var1, Api.Client var2, zai var3) {
         this.zaim = var1;
         this.zajd = null;
         this.zaje = null;
         this.zajf = false;
         this.zaio = var2;
         this.zafq = var3;
      }

      // $FF: synthetic method
      static Api.Client zaa(zac var0) {
         return var0.zaio;
      }

      // $FF: synthetic method
      static boolean zaa(zac var0, boolean var1) {
         var0.zajf = true;
         return true;
      }

      // $FF: synthetic method
      static void zab(zac var0) {
         var0.zabr();
      }

      private final void zabr() {
         if (this.zajf) {
            IAccountAccessor var1 = this.zajd;
            if (var1 != null) {
               this.zaio.getRemoteService(var1, this.zaje);
            }
         }

      }

      // $FF: synthetic method
      static zai zac(zac var0) {
         return var0.zafq;
      }

      public final void onReportServiceBinding(ConnectionResult var1) {
         this.zaim.handler.post(new zabo(this, var1));
      }

      public final void zaa(IAccountAccessor var1, Set<Scope> var2) {
         if (var1 != null && var2 != null) {
            this.zajd = var1;
            this.zaje = var2;
            this.zabr();
         } else {
            Log.wtf("GoogleApiManager", "Received null response from onSignInSuccess", new Exception());
            this.zag(new ConnectionResult(4));
         }
      }

      public final void zag(ConnectionResult var1) {
         ((zaa)this.zaim.zaii.get(this.zafq)).zag(var1);
      }
   }
}
