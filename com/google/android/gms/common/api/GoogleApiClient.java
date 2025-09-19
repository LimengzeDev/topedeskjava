package com.google.android.gms.common.api;

import android.accounts.Account;
import android.content.Context;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.internal.BaseImplementation;
import com.google.android.gms.common.api.internal.LifecycleActivity;
import com.google.android.gms.common.api.internal.ListenerHolder;
import com.google.android.gms.common.api.internal.SignInConnectionListener;
import com.google.android.gms.common.api.internal.zacm;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.signin.SignInOptions;
import com.google.android.gms.signin.zad;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.TimeUnit;

public abstract class GoogleApiClient {
   public static final String DEFAULT_ACCOUNT = "<<default account>>";
   public static final int SIGN_IN_MODE_OPTIONAL = 2;
   public static final int SIGN_IN_MODE_REQUIRED = 1;
   private static final Set<GoogleApiClient> zabq = Collections.newSetFromMap(new WeakHashMap());

   public static void dumpAll(String var0, FileDescriptor var1, PrintWriter var2, String[] var3) {
      Set var5 = zabq;
      synchronized(var5){}
      int var4 = 0;

      Throwable var10000;
      boolean var10001;
      label198: {
         String var7;
         Iterator var8;
         try {
            var7 = String.valueOf(var0).concat("  ");
            var8 = var5.iterator();
         } catch (Throwable var27) {
            var10000 = var27;
            var10001 = false;
            break label198;
         }

         while(true) {
            label195: {
               try {
                  if (var8.hasNext()) {
                     GoogleApiClient var6 = (GoogleApiClient)var8.next();
                     var2.append(var0).append("GoogleApiClient#").println(var4);
                     var6.dump(var7, var1, var2, var3);
                     break label195;
                  }
               } catch (Throwable var28) {
                  var10000 = var28;
                  var10001 = false;
                  break;
               }

               try {
                  return;
               } catch (Throwable var26) {
                  var10000 = var26;
                  var10001 = false;
                  break;
               }
            }

            ++var4;
         }
      }

      while(true) {
         Throwable var29 = var10000;

         try {
            throw var29;
         } catch (Throwable var25) {
            var10000 = var25;
            var10001 = false;
            continue;
         }
      }
   }

   public static Set<GoogleApiClient> getAllClients() {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   static Set zal() {
      return zabq;
   }

   public abstract ConnectionResult blockingConnect();

   public abstract ConnectionResult blockingConnect(long var1, TimeUnit var3);

   public abstract PendingResult<Status> clearDefaultAccountAndReconnect();

   public abstract void connect();

   public void connect(int var1) {
      throw new UnsupportedOperationException();
   }

   public abstract void disconnect();

   public abstract void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4);

   public <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      throw new UnsupportedOperationException();
   }

   public <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      throw new UnsupportedOperationException();
   }

   public <C extends Api.Client> C getClient(Api.AnyClientKey<C> var1) {
      throw new UnsupportedOperationException();
   }

   public abstract ConnectionResult getConnectionResult(Api<?> var1);

   public Context getContext() {
      throw new UnsupportedOperationException();
   }

   public Looper getLooper() {
      throw new UnsupportedOperationException();
   }

   public boolean hasApi(Api<?> var1) {
      throw new UnsupportedOperationException();
   }

   public abstract boolean hasConnectedApi(Api<?> var1);

   public abstract boolean isConnected();

   public abstract boolean isConnecting();

   public abstract boolean isConnectionCallbacksRegistered(ConnectionCallbacks var1);

   public abstract boolean isConnectionFailedListenerRegistered(OnConnectionFailedListener var1);

   public boolean maybeSignIn(SignInConnectionListener var1) {
      throw new UnsupportedOperationException();
   }

   public void maybeSignOut() {
      throw new UnsupportedOperationException();
   }

   public abstract void reconnect();

   public abstract void registerConnectionCallbacks(ConnectionCallbacks var1);

   public abstract void registerConnectionFailedListener(OnConnectionFailedListener var1);

   public <L> ListenerHolder<L> registerListener(L var1) {
      throw new UnsupportedOperationException();
   }

   public abstract void stopAutoManage(FragmentActivity var1);

   public abstract void unregisterConnectionCallbacks(ConnectionCallbacks var1);

   public abstract void unregisterConnectionFailedListener(OnConnectionFailedListener var1);

   public void zaa(zacm var1) {
      throw new UnsupportedOperationException();
   }

   public void zab(zacm var1) {
      throw new UnsupportedOperationException();
   }

   public static final class Builder {
      private final Context mContext;
      private Looper zabj;
      private final Set<Scope> zabr;
      private final Set<Scope> zabs;
      private int zabt;
      private View zabu;
      private String zabv;
      private String zabw;
      private final Map<Api<?>, ClientSettings.OptionalApiSettings> zabx;
      private boolean zaby;
      private final Map<Api<?>, Api.ApiOptions> zabz;
      private LifecycleActivity zaca;
      private int zacb;
      private OnConnectionFailedListener zacc;
      private GoogleApiAvailability zacd;
      private Api.AbstractClientBuilder<? extends zad, SignInOptions> zace;
      private final ArrayList<ConnectionCallbacks> zacf;
      private final ArrayList<OnConnectionFailedListener> zacg;
      private boolean zach;
      private Account zax;

      public Builder(Context var1) {
         this.zabr = new HashSet();
         this.zabs = new HashSet();
         this.zabx = new ArrayMap();
         this.zaby = false;
         this.zabz = new ArrayMap();
         this.zacb = -1;
         this.zacd = GoogleApiAvailability.getInstance();
         this.zace = com.google.android.gms.signin.zaa.zaph;
         this.zacf = new ArrayList();
         this.zacg = new ArrayList();
         this.zach = false;
         this.mContext = var1;
         this.zabj = var1.getMainLooper();
         this.zabv = var1.getPackageName();
         this.zabw = var1.getClass().getName();
      }

      public Builder(Context var1, ConnectionCallbacks var2, OnConnectionFailedListener var3) {
         this(var1);
         Preconditions.checkNotNull(var2, "Must provide a connected listener");
         this.zacf.add(var2);
         Preconditions.checkNotNull(var3, "Must provide a connection failed listener");
         this.zacg.add(var3);
      }

      private final <O extends Api.ApiOptions> void zaa(Api<O> var1, O var2, Scope... var3) {
         HashSet var6 = new HashSet(var1.zah().getImpliedScopes(var2));
         int var5 = var3.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            var6.add(var3[var4]);
         }

         this.zabx.put(var1, new ClientSettings.OptionalApiSettings(var6));
      }

      public final Builder addApi(Api<? extends Api.ApiOptions.NotRequiredOptions> var1) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         this.zabz.put(var1, (Object)null);
         List var2 = var1.zah().getImpliedScopes((Object)null);
         this.zabs.addAll(var2);
         this.zabr.addAll(var2);
         return this;
      }

      public final <O extends Api.ApiOptions.HasOptions> Builder addApi(Api<O> var1, O var2) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         Preconditions.checkNotNull(var2, "Null options are not permitted for this Api");
         this.zabz.put(var1, var2);
         List var3 = var1.zah().getImpliedScopes(var2);
         this.zabs.addAll(var3);
         this.zabr.addAll(var3);
         return this;
      }

      public final <O extends Api.ApiOptions.HasOptions> Builder addApiIfAvailable(Api<O> var1, O var2, Scope... var3) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         Preconditions.checkNotNull(var2, "Null options are not permitted for this Api");
         this.zabz.put(var1, var2);
         this.zaa(var1, var2, var3);
         return this;
      }

      public final Builder addApiIfAvailable(Api<? extends Api.ApiOptions.NotRequiredOptions> var1, Scope... var2) {
         Preconditions.checkNotNull(var1, "Api must not be null");
         this.zabz.put(var1, (Object)null);
         this.zaa(var1, (Api.ApiOptions)null, var2);
         return this;
      }

      public final Builder addConnectionCallbacks(ConnectionCallbacks var1) {
         Preconditions.checkNotNull(var1, "Listener must not be null");
         this.zacf.add(var1);
         return this;
      }

      public final Builder addOnConnectionFailedListener(OnConnectionFailedListener var1) {
         Preconditions.checkNotNull(var1, "Listener must not be null");
         this.zacg.add(var1);
         return this;
      }

      public final Builder addScope(Scope var1) {
         Preconditions.checkNotNull(var1, "Scope must not be null");
         this.zabr.add(var1);
         return this;
      }

      public final Builder addScopeNames(String[] var1) {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            this.zabr.add(new Scope(var1[var2]));
         }

         return this;
      }

      public final GoogleApiClient build() {
         // $FF: Couldn't be decompiled
      }

      public final ClientSettings buildClientSettings() {
         SignInOptions var1 = SignInOptions.DEFAULT;
         if (this.zabz.containsKey(com.google.android.gms.signin.zaa.API)) {
            var1 = (SignInOptions)this.zabz.get(com.google.android.gms.signin.zaa.API);
         }

         return new ClientSettings(this.zax, this.zabr, this.zabx, this.zabt, this.zabu, this.zabv, this.zabw, var1, false);
      }

      public final Builder enableAutoManage(FragmentActivity var1, int var2, OnConnectionFailedListener var3) {
         LifecycleActivity var5 = new LifecycleActivity(var1);
         boolean var4;
         if (var2 >= 0) {
            var4 = true;
         } else {
            var4 = false;
         }

         Preconditions.checkArgument(var4, "clientId must be non-negative");
         this.zacb = var2;
         this.zacc = var3;
         this.zaca = var5;
         return this;
      }

      public final Builder enableAutoManage(FragmentActivity var1, OnConnectionFailedListener var2) {
         return this.enableAutoManage(var1, 0, var2);
      }

      public final Builder setAccountName(String var1) {
         Account var2;
         if (var1 == null) {
            var2 = null;
         } else {
            var2 = new Account(var1, "com.google");
         }

         this.zax = var2;
         return this;
      }

      public final Builder setGravityForPopups(int var1) {
         this.zabt = var1;
         return this;
      }

      public final Builder setHandler(Handler var1) {
         Preconditions.checkNotNull(var1, "Handler must not be null");
         this.zabj = var1.getLooper();
         return this;
      }

      public final Builder setViewForPopups(View var1) {
         Preconditions.checkNotNull(var1, "View must not be null");
         this.zabu = var1;
         return this;
      }

      public final Builder useDefaultAccount() {
         return this.setAccountName("<<default account>>");
      }
   }

   public interface ConnectionCallbacks {
      int CAUSE_NETWORK_LOST = 2;
      int CAUSE_SERVICE_DISCONNECTED = 1;

      void onConnected(Bundle var1);

      void onConnectionSuspended(int var1);
   }

   public interface OnConnectionFailedListener {
      void onConnectionFailed(ConnectionResult var1);
   }
}
