package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import androidx.collection.ArrayMap;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.util.concurrent.HandlerExecutor;
import com.google.android.gms.signin.SignInOptions;
import com.google.android.gms.tasks.Task;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Condition;
import java.util.concurrent.locks.Lock;

public final class zax implements zabs {
   private final Looper zabj;
   private final GoogleApiManager zabm;
   private final Lock zaeo;
   private final ClientSettings zaet;
   private final Map<Api.AnyClientKey<?>, zaw<?>> zaeu = new HashMap();
   private final Map<Api.AnyClientKey<?>, zaw<?>> zaev = new HashMap();
   private final Map<Api<?>, Boolean> zaew;
   private final zaaw zaex;
   private final GoogleApiAvailabilityLight zaey;
   private final Condition zaez;
   private final boolean zafa;
   private final boolean zafb;
   private final Queue<BaseImplementation.ApiMethodImpl<?, ?>> zafc = new LinkedList();
   private boolean zafd;
   private Map<zai<?>, ConnectionResult> zafe;
   private Map<zai<?>, ConnectionResult> zaff;
   private zaaa zafg;
   private ConnectionResult zafh;

   public zax(Context var1, Lock var2, Looper var3, GoogleApiAvailabilityLight var4, Map<Api.AnyClientKey<?>, Api.Client> var5, ClientSettings var6, Map<Api<?>, Boolean> var7, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var8, ArrayList<zaq> var9, zaaw var10, boolean var11) {
      this.zaeo = var2;
      this.zabj = var3;
      this.zaez = var2.newCondition();
      this.zaey = var4;
      this.zaex = var10;
      this.zaew = var7;
      this.zaet = var6;
      this.zafa = var11;
      HashMap var15 = new HashMap();
      Iterator var16 = var7.keySet().iterator();

      while(var16.hasNext()) {
         Api var19 = (Api)var16.next();
         var15.put(var19.getClientKey(), var19);
      }

      HashMap var17 = new HashMap();
      ArrayList var20 = (ArrayList)var9;
      int var13 = var9.size();
      int var12 = 0;

      while(var12 < var13) {
         Object var21 = var9.get(var12);
         ++var12;
         zaq var22 = (zaq)var21;
         var17.put(var22.mApi, var22);
      }

      Iterator var24 = var5.entrySet().iterator();
      boolean var28 = false;
      boolean var14 = true;
      boolean var27 = false;

      while(var24.hasNext()) {
         Map.Entry var18 = (Map.Entry)var24.next();
         Api var25 = (Api)var15.get(var18.getKey());
         Api.Client var23 = (Api.Client)var18.getValue();
         if (var23.requiresGooglePlayServices()) {
            var11 = (Boolean)this.zaew.get(var25);
            if (!var11) {
               var28 = true;
               var27 = true;
            } else {
               var28 = true;
            }
         } else {
            var14 = false;
         }

         zaw var26 = new zaw(var1, var25, var3, var23, (zaq)var17.get(var25), var6, var8);
         this.zaeu.put((Api.AnyClientKey)var18.getKey(), var26);
         if (var23.requiresSignIn()) {
            this.zaev.put((Api.AnyClientKey)var18.getKey(), var26);
         }
      }

      if (var28 && !var14 && !var27) {
         var11 = true;
      } else {
         var11 = false;
      }

      this.zafb = var11;
      this.zabm = GoogleApiManager.zabc();
   }

   private final ConnectionResult zaa(Api.AnyClientKey<?> var1) {
      this.zaeo.lock();

      Throwable var10000;
      label93: {
         boolean var10001;
         Map var2;
         zaw var9;
         try {
            var9 = (zaw)this.zaeu.get(var1);
            var2 = this.zafe;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label93;
         }

         if (var2 == null || var9 == null) {
            this.zaeo.unlock();
            return null;
         }

         ConnectionResult var11;
         try {
            var11 = (ConnectionResult)var2.get(var9.zak());
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label93;
         }

         this.zaeo.unlock();
         return var11;
      }

      Throwable var10 = var10000;
      this.zaeo.unlock();
      throw var10;
   }

   // $FF: synthetic method
   static ConnectionResult zaa(zax var0, ConnectionResult var1) {
      var0.zafh = var1;
      return var1;
   }

   // $FF: synthetic method
   static Map zaa(zax var0, Map var1) {
      var0.zafe = var1;
      return var1;
   }

   // $FF: synthetic method
   static Lock zaa(zax var0) {
      return var0.zaeo;
   }

   private final boolean zaa(zaw<?> var1, ConnectionResult var2) {
      return !var2.isSuccess() && !var2.hasResolution() && (Boolean)this.zaew.get(var1.getApi()) && var1.zaab().requiresGooglePlayServices() && this.zaey.isUserResolvableError(var2.getErrorCode());
   }

   // $FF: synthetic method
   static boolean zaa(zax var0, zaw var1, ConnectionResult var2) {
      return var0.zaa(var1, var2);
   }

   // $FF: synthetic method
   static boolean zaa(zax var0, boolean var1) {
      var0.zafd = false;
      return false;
   }

   private final boolean zaac() {
      this.zaeo.lock();

      Throwable var10000;
      label264: {
         boolean var10001;
         label259: {
            try {
               if (this.zafd && this.zafa) {
                  break label259;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label264;
            }

            this.zaeo.unlock();
            return false;
         }

         Iterator var2;
         try {
            var2 = this.zaev.keySet().iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label264;
         }

         while(true) {
            ConnectionResult var3;
            label246: {
               try {
                  if (var2.hasNext()) {
                     var3 = this.zaa((Api.AnyClientKey)var2.next());
                     break label246;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break;
               }

               this.zaeo.unlock();
               return true;
            }

            if (var3 != null) {
               boolean var1;
               try {
                  var1 = var3.isSuccess();
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break;
               }

               if (var1) {
                  continue;
               }
            }

            this.zaeo.unlock();
            return false;
         }
      }

      Throwable var24 = var10000;
      this.zaeo.unlock();
      throw var24;
   }

   private final void zaad() {
      if (this.zaet == null) {
         this.zaex.zaha = Collections.emptySet();
      } else {
         HashSet var4 = new HashSet(this.zaet.getRequiredScopes());
         Map var5 = this.zaet.getOptionalApiSettings();
         Iterator var2 = var5.keySet().iterator();

         while(var2.hasNext()) {
            Api var3 = (Api)var2.next();
            ConnectionResult var1 = this.getConnectionResult(var3);
            if (var1 != null && var1.isSuccess()) {
               var4.addAll(((ClientSettings.OptionalApiSettings)var5.get(var3)).mScopes);
            }
         }

         this.zaex.zaha = var4;
      }
   }

   private final void zaae() {
      while(!this.zafc.isEmpty()) {
         this.execute((BaseImplementation.ApiMethodImpl)this.zafc.remove());
      }

      this.zaex.zab((Bundle)null);
   }

   private final ConnectionResult zaaf() {
      Iterator var7 = this.zaeu.values().iterator();
      int var2 = 0;
      ConnectionResult var5 = null;
      ConnectionResult var4 = null;
      int var1 = 0;

      while(true) {
         int var3;
         ConnectionResult var10;
         do {
            while(true) {
               Api var8;
               do {
                  do {
                     if (!var7.hasNext()) {
                        if (var5 != null && var4 != null && var2 > var1) {
                           return var4;
                        }

                        return var5;
                     }

                     zaw var6 = (zaw)var7.next();
                     var8 = var6.getApi();
                     zai var9 = var6.zak();
                     var10 = (ConnectionResult)this.zafe.get(var9);
                  } while(var10.isSuccess());
               } while((Boolean)this.zaew.get(var8) && !var10.hasResolution() && !this.zaey.isUserResolvableError(var10.getErrorCode()));

               if (var10.getErrorCode() == 4 && this.zafa) {
                  var3 = var8.zah().getPriority();
                  break;
               }

               var3 = var8.zah().getPriority();
               if (var5 == null || var2 > var3) {
                  var5 = var10;
                  var2 = var3;
               }
            }
         } while(var4 != null && var1 <= var3);

         var4 = var10;
         var1 = var3;
      }
   }

   // $FF: synthetic method
   static Map zab(zax var0, Map var1) {
      var0.zaff = var1;
      return var1;
   }

   private final <T extends BaseImplementation.ApiMethodImpl<? extends Result, ? extends Api.AnyClient>> boolean zab(T var1) {
      Api.AnyClientKey var2 = var1.getClientKey();
      ConnectionResult var3 = this.zaa(var2);
      if (var3 != null && var3.getErrorCode() == 4) {
         var1.setFailedResult(new Status(4, (String)null, this.zabm.zaa(((zaw)this.zaeu.get(var2)).zak(), System.identityHashCode(this.zaex))));
         return true;
      } else {
         return false;
      }
   }

   // $FF: synthetic method
   static boolean zab(zax var0) {
      return var0.zafd;
   }

   // $FF: synthetic method
   static Map zac(zax var0) {
      return var0.zaeu;
   }

   // $FF: synthetic method
   static Map zad(zax var0) {
      return var0.zafe;
   }

   // $FF: synthetic method
   static boolean zae(zax var0) {
      return var0.zafb;
   }

   // $FF: synthetic method
   static ConnectionResult zaf(zax var0) {
      return var0.zaaf();
   }

   // $FF: synthetic method
   static Map zag(zax var0) {
      return var0.zaff;
   }

   // $FF: synthetic method
   static ConnectionResult zah(zax var0) {
      return var0.zafh;
   }

   // $FF: synthetic method
   static void zai(zax var0) {
      var0.zaad();
   }

   // $FF: synthetic method
   static void zaj(zax var0) {
      var0.zaae();
   }

   // $FF: synthetic method
   static zaaw zak(zax var0) {
      return var0.zaex;
   }

   // $FF: synthetic method
   static Condition zal(zax var0) {
      return var0.zaez;
   }

   // $FF: synthetic method
   static Map zam(zax var0) {
      return var0.zaev;
   }

   public final ConnectionResult blockingConnect() {
      this.connect();

      while(this.isConnecting()) {
         try {
            this.zaez.await();
         } catch (InterruptedException var2) {
            Thread.currentThread().interrupt();
            return new ConnectionResult(15, (PendingIntent)null);
         }
      }

      if (this.isConnected()) {
         return ConnectionResult.RESULT_SUCCESS;
      } else {
         ConnectionResult var1 = this.zafh;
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
               var1 = this.zaez.awaitNanos(var1);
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
         ConnectionResult var6 = this.zafh;
         if (var6 != null) {
            return var6;
         } else {
            return new ConnectionResult(13, (PendingIntent)null);
         }
      }
   }

   public final void connect() {
      this.zaeo.lock();

      Throwable var10000;
      label78: {
         boolean var1;
         boolean var10001;
         try {
            var1 = this.zafd;
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label78;
         }

         if (var1) {
            this.zaeo.unlock();
            return;
         }

         try {
            this.zafd = true;
            this.zafe = null;
            this.zaff = null;
            this.zafg = null;
            this.zafh = null;
            this.zabm.zao();
            Task var3 = this.zabm.zaa((Iterable)this.zaeu.values());
            HandlerExecutor var4 = new HandlerExecutor(this.zabj);
            zaz var11 = new zaz(this, (zay)null);
            var3.addOnCompleteListener((Executor)var4, var11);
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         this.zaeo.unlock();
         return;
      }

      Throwable var2 = var10000;
      this.zaeo.unlock();
      throw var2;
   }

   public final void disconnect() {
      this.zaeo.lock();

      label266: {
         Throwable var10000;
         label270: {
            zaaa var1;
            boolean var10001;
            try {
               this.zafd = false;
               this.zafe = null;
               this.zaff = null;
               var1 = this.zafg;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label270;
            }

            if (var1 != null) {
               try {
                  var1.cancel();
                  this.zafg = null;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label270;
               }
            }

            try {
               this.zafh = null;
            } catch (Throwable var28) {
               var10000 = var28;
               var10001 = false;
               break label270;
            }

            while(true) {
               try {
                  if (this.zafc.isEmpty()) {
                     break;
                  }

                  BaseImplementation.ApiMethodImpl var32 = (BaseImplementation.ApiMethodImpl)this.zafc.remove();
                  var32.zaa((zacs)null);
                  var32.cancel();
               } catch (Throwable var29) {
                  var10000 = var29;
                  var10001 = false;
                  break label270;
               }
            }

            label248:
            try {
               this.zaez.signalAll();
               break label266;
            } catch (Throwable var27) {
               var10000 = var27;
               var10001 = false;
               break label248;
            }
         }

         Throwable var33 = var10000;
         this.zaeo.unlock();
         throw var33;
      }

      this.zaeo.unlock();
   }

   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
   }

   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      if (this.zafa && this.zab(var1)) {
         return var1;
      } else if (!this.isConnected()) {
         this.zafc.add(var1);
         return var1;
      } else {
         this.zaex.zahf.zab(var1);
         return ((zaw)this.zaeu.get(var1.getClientKey())).doRead(var1);
      }
   }

   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      Api.AnyClientKey var2 = var1.getClientKey();
      if (this.zafa && this.zab(var1)) {
         return var1;
      } else {
         this.zaex.zahf.zab(var1);
         return ((zaw)this.zaeu.get(var2)).doWrite(var1);
      }
   }

   public final ConnectionResult getConnectionResult(Api<?> var1) {
      return this.zaa(var1.getClientKey());
   }

   public final boolean isConnected() {
      this.zaeo.lock();
      boolean var4 = false;

      boolean var1;
      label46: {
         label45: {
            ConnectionResult var2;
            try {
               var4 = true;
               if (this.zafe == null) {
                  var4 = false;
                  break label45;
               }

               var2 = this.zafh;
               var4 = false;
            } finally {
               if (var4) {
                  this.zaeo.unlock();
               }
            }

            if (var2 == null) {
               var1 = true;
               break label46;
            }
         }

         var1 = false;
      }

      this.zaeo.unlock();
      return var1;
   }

   public final boolean isConnecting() {
      this.zaeo.lock();
      boolean var4 = false;

      boolean var1;
      label46: {
         label45: {
            try {
               var4 = true;
               if (this.zafe != null) {
                  var4 = false;
                  break label45;
               }

               var1 = this.zafd;
               var4 = false;
            } finally {
               if (var4) {
                  this.zaeo.unlock();
               }
            }

            if (var1) {
               var1 = true;
               break label46;
            }
         }

         var1 = false;
      }

      this.zaeo.unlock();
      return var1;
   }

   public final boolean maybeSignIn(SignInConnectionListener var1) {
      this.zaeo.lock();

      try {
         if (this.zafd && !this.zaac()) {
            this.zabm.zao();
            zaaa var2 = new zaaa(this, var1);
            this.zafg = var2;
            Task var6 = this.zabm.zaa((Iterable)this.zaev.values());
            HandlerExecutor var5 = new HandlerExecutor(this.zabj);
            var6.addOnCompleteListener((Executor)var5, this.zafg);
            return true;
         }
      } finally {
         this.zaeo.unlock();
      }

      return false;
   }

   public final void maybeSignOut() {
      this.zaeo.lock();

      label492: {
         Throwable var10000;
         label496: {
            zaaa var1;
            boolean var10001;
            try {
               this.zabm.maybeSignOut();
               var1 = this.zafg;
            } catch (Throwable var59) {
               var10000 = var59;
               var10001 = false;
               break label496;
            }

            if (var1 != null) {
               try {
                  var1.cancel();
                  this.zafg = null;
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label496;
               }
            }

            try {
               if (this.zaff == null) {
                  ArrayMap var60 = new ArrayMap(this.zaev.size());
                  this.zaff = var60;
               }
            } catch (Throwable var57) {
               var10000 = var57;
               var10001 = false;
               break label496;
            }

            Iterator var2;
            ConnectionResult var61;
            try {
               var61 = new ConnectionResult(4);
               var2 = this.zaev.values().iterator();
            } catch (Throwable var55) {
               var10000 = var55;
               var10001 = false;
               break label496;
            }

            while(true) {
               try {
                  if (!var2.hasNext()) {
                     break;
                  }

                  zaw var3 = (zaw)var2.next();
                  this.zaff.put(var3.zak(), var61);
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label496;
               }
            }

            Map var62;
            try {
               var62 = this.zafe;
            } catch (Throwable var54) {
               var10000 = var54;
               var10001 = false;
               break label496;
            }

            if (var62 == null) {
               break label492;
            }

            label467:
            try {
               var62.putAll(this.zaff);
               break label492;
            } catch (Throwable var53) {
               var10000 = var53;
               var10001 = false;
               break label467;
            }
         }

         Throwable var63 = var10000;
         this.zaeo.unlock();
         throw var63;
      }

      this.zaeo.unlock();
   }

   public final void zaw() {
   }
}
