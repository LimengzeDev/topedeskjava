package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.app.PendingIntent;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;
import android.os.Bundle;
import android.os.DeadObjectException;
import android.os.Handler;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Looper;
import android.os.Message;
import android.os.RemoteException;
import android.text.TextUtils;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Scope;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class BaseGmsClient<T extends IInterface> {
   public static final int CONNECT_STATE_CONNECTED = 4;
   public static final int CONNECT_STATE_DISCONNECTED = 1;
   public static final int CONNECT_STATE_DISCONNECTING = 5;
   public static final String DEFAULT_ACCOUNT = "<<default account>>";
   public static final String[] GOOGLE_PLUS_REQUIRED_FEATURES = new String[]{"service_esmobile", "service_googleme"};
   public static final String KEY_PENDING_INTENT = "pendingIntent";
   private static final Feature[] zzbt = new Feature[0];
   private final Context mContext;
   final Handler mHandler;
   private final Object mLock;
   private int zzbu;
   private long zzbv;
   private long zzbw;
   private int zzbx;
   private long zzby;
   private zzh zzbz;
   private final Looper zzca;
   private final GmsClientSupervisor zzcb;
   private final GoogleApiAvailabilityLight zzcc;
   private final Object zzcd;
   private IGmsServiceBroker zzce;
   protected ConnectionProgressReportCallbacks zzcf;
   private T zzcg;
   private final ArrayList<zzc<?>> zzch;
   private zze zzci;
   private int zzcj;
   private final BaseConnectionCallbacks zzck;
   private final BaseOnConnectionFailedListener zzcl;
   private final int zzcm;
   private final String zzcn;
   private ConnectionResult zzco;
   private boolean zzcp;
   private volatile com.google.android.gms.common.internal.zzb zzcq;
   protected AtomicInteger zzcr;

   protected BaseGmsClient(Context var1, Handler var2, GmsClientSupervisor var3, GoogleApiAvailabilityLight var4, int var5, BaseConnectionCallbacks var6, BaseOnConnectionFailedListener var7) {
      this.mLock = new Object();
      this.zzcd = new Object();
      this.zzch = new ArrayList();
      this.zzcj = 1;
      this.zzco = null;
      this.zzcp = false;
      this.zzcq = null;
      this.zzcr = new AtomicInteger(0);
      this.mContext = (Context)Preconditions.checkNotNull(var1, "Context must not be null");
      this.mHandler = (Handler)Preconditions.checkNotNull(var2, "Handler must not be null");
      this.zzca = var2.getLooper();
      this.zzcb = (GmsClientSupervisor)Preconditions.checkNotNull(var3, "Supervisor must not be null");
      this.zzcc = (GoogleApiAvailabilityLight)Preconditions.checkNotNull(var4, "API availability must not be null");
      this.zzcm = var5;
      this.zzck = var6;
      this.zzcl = var7;
      this.zzcn = null;
   }

   protected BaseGmsClient(Context var1, Looper var2, int var3, BaseConnectionCallbacks var4, BaseOnConnectionFailedListener var5, String var6) {
      this(var1, var2, GmsClientSupervisor.getInstance(var1), GoogleApiAvailabilityLight.getInstance(), var3, (BaseConnectionCallbacks)Preconditions.checkNotNull(var4), (BaseOnConnectionFailedListener)Preconditions.checkNotNull(var5), var6);
   }

   protected BaseGmsClient(Context var1, Looper var2, GmsClientSupervisor var3, GoogleApiAvailabilityLight var4, int var5, BaseConnectionCallbacks var6, BaseOnConnectionFailedListener var7, String var8) {
      this.mLock = new Object();
      this.zzcd = new Object();
      this.zzch = new ArrayList();
      this.zzcj = 1;
      this.zzco = null;
      this.zzcp = false;
      this.zzcq = null;
      this.zzcr = new AtomicInteger(0);
      this.mContext = (Context)Preconditions.checkNotNull(var1, "Context must not be null");
      this.zzca = (Looper)Preconditions.checkNotNull(var2, "Looper must not be null");
      this.zzcb = (GmsClientSupervisor)Preconditions.checkNotNull(var3, "Supervisor must not be null");
      this.zzcc = (GoogleApiAvailabilityLight)Preconditions.checkNotNull(var4, "API availability must not be null");
      this.mHandler = new zzb(this, var2);
      this.zzcm = var5;
      this.zzck = var6;
      this.zzcl = var7;
      this.zzcn = var8;
   }

   private final void zza(int var1, T var2) {
      boolean var3;
      if (var1 == 4) {
         var3 = true;
      } else {
         var3 = false;
      }

      boolean var4;
      if (var2 != null) {
         var4 = true;
      } else {
         var4 = false;
      }

      boolean var5;
      if (var3 == var4) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      Object var6 = this.mLock;
      synchronized(var6){}

      Throwable var10000;
      boolean var10001;
      label1184: {
         try {
            this.zzcj = var1;
            this.zzcg = var2;
            this.onSetConnectState(var1, var2);
         } catch (Throwable var121) {
            var10000 = var121;
            var10001 = false;
            break label1184;
         }

         if (var1 != 1) {
            if (var1 != 2 && var1 != 3) {
               if (var1 == 4) {
                  try {
                     this.onConnectedLocked(var2);
                  } catch (Throwable var117) {
                     var10000 = var117;
                     var10001 = false;
                     break label1184;
                  }
               }
            } else {
               String var8;
               zzh var122;
               int var125;
               label1169: {
                  try {
                     if (this.zzci == null) {
                        break label1169;
                     }

                     var122 = this.zzbz;
                  } catch (Throwable var120) {
                     var10000 = var120;
                     var10001 = false;
                     break label1184;
                  }

                  if (var122 != null) {
                     try {
                        var8 = var122.zzt();
                        String var7 = this.zzbz.getPackageName();
                        var125 = String.valueOf(var8).length();
                        var1 = String.valueOf(var7).length();
                        StringBuilder var123 = new StringBuilder(var125 + 70 + var1);
                        var123.append("Calling connect() while still connected, missing disconnect() for ");
                        var123.append(var8);
                        var123.append(" on ");
                        var123.append(var7);
                        Log.e("GmsClient", var123.toString());
                        this.zzcb.zza(this.zzbz.zzt(), this.zzbz.getPackageName(), this.zzbz.zzq(), this.zzci, this.zzj());
                        this.zzcr.incrementAndGet();
                     } catch (Throwable var116) {
                        var10000 = var116;
                        var10001 = false;
                        break label1184;
                     }
                  }
               }

               label1188: {
                  try {
                     zze var124 = new zze(this, this.zzcr.get());
                     this.zzci = var124;
                     if (this.zzcj == 3 && this.getLocalStartServiceAction() != null) {
                        var122 = new zzh(this.getContext().getPackageName(), this.getLocalStartServiceAction(), true, 129);
                        break label1188;
                     }
                  } catch (Throwable var119) {
                     var10000 = var119;
                     var10001 = false;
                     break label1184;
                  }

                  try {
                     var122 = new zzh(this.getStartServicePackage(), this.getStartServiceAction(), false, 129);
                  } catch (Throwable var115) {
                     var10000 = var115;
                     var10001 = false;
                     break label1184;
                  }
               }

               try {
                  this.zzbz = var122;
                  GmsClientSupervisor var129 = this.zzcb;
                  var8 = var122.zzt();
                  String var9 = this.zzbz.getPackageName();
                  var1 = this.zzbz.zzq();
                  zze var11 = this.zzci;
                  String var10 = this.zzj();
                  GmsClientSupervisor.zza var126 = new GmsClientSupervisor.zza(var8, var9, var1);
                  if (!var129.zza(var126, var11, var10)) {
                     var8 = this.zzbz.zzt();
                     String var127 = this.zzbz.getPackageName();
                     var125 = String.valueOf(var8).length();
                     var1 = String.valueOf(var127).length();
                     StringBuilder var130 = new StringBuilder(var125 + 34 + var1);
                     var130.append("unable to connect to service: ");
                     var130.append(var8);
                     var130.append(" on ");
                     var130.append(var127);
                     Log.e("GmsClient", var130.toString());
                     this.zza(16, (Bundle)null, this.zzcr.get());
                  }
               } catch (Throwable var118) {
                  var10000 = var118;
                  var10001 = false;
                  break label1184;
               }
            }
         } else {
            try {
               if (this.zzci != null) {
                  this.zzcb.zza(this.zzbz.zzt(), this.zzbz.getPackageName(), this.zzbz.zzq(), this.zzci, this.zzj());
                  this.zzci = null;
               }
            } catch (Throwable var114) {
               var10000 = var114;
               var10001 = false;
               break label1184;
            }
         }

         label1141:
         try {
            return;
         } catch (Throwable var113) {
            var10000 = var113;
            var10001 = false;
            break label1141;
         }
      }

      while(true) {
         Throwable var128 = var10000;

         try {
            throw var128;
         } catch (Throwable var112) {
            var10000 = var112;
            var10001 = false;
            continue;
         }
      }
   }

   // $FF: synthetic method
   static void zza(BaseGmsClient var0, int var1) {
      var0.zzb(16);
   }

   // $FF: synthetic method
   static void zza(BaseGmsClient var0, int var1, IInterface var2) {
      var0.zza(var1, (IInterface)null);
   }

   private final void zza(com.google.android.gms.common.internal.zzb var1) {
      this.zzcq = var1;
   }

   private final boolean zza(int var1, int var2, T var3) {
      Object var4 = this.mLock;
      synchronized(var4){}

      Throwable var10000;
      boolean var10001;
      label123: {
         try {
            if (this.zzcj != var1) {
               return false;
            }
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label123;
         }

         label117:
         try {
            this.zza(var2, var3);
            return true;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label117;
         }
      }

      while(true) {
         Throwable var17 = var10000;

         try {
            throw var17;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            continue;
         }
      }
   }

   private final void zzb(int var1) {
      byte var3;
      if (this.zzk()) {
         var3 = 5;
         this.zzcp = true;
      } else {
         var3 = 4;
      }

      Handler var2 = this.mHandler;
      var2.sendMessage(var2.obtainMessage(var3, this.zzcr.get(), 16));
   }

   // $FF: synthetic method
   static ArrayList zzf(BaseGmsClient var0) {
      return var0.zzch;
   }

   private final String zzj() {
      String var2 = this.zzcn;
      String var1 = var2;
      if (var2 == null) {
         var1 = this.mContext.getClass().getName();
      }

      return var1;
   }

   private final boolean zzk() {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.zzcj == 3) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var2 = var10000;

         try {
            throw var2;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   private final boolean zzl() {
      if (this.zzcp) {
         return false;
      } else if (TextUtils.isEmpty(this.getServiceDescriptor())) {
         return false;
      } else if (TextUtils.isEmpty(this.getLocalStartServiceAction())) {
         return false;
      } else {
         try {
            Class.forName(this.getServiceDescriptor());
            return true;
         } catch (ClassNotFoundException var2) {
            return false;
         }
      }
   }

   public void checkAvailabilityAndConnect() {
      int var1 = this.zzcc.isGooglePlayServicesAvailable(this.mContext, this.getMinApkVersion());
      if (var1 != 0) {
         this.zza(1, (IInterface)null);
         this.triggerNotAvailable(new LegacyClientCallbackAdapter(this), var1, (PendingIntent)null);
      } else {
         this.connect(new LegacyClientCallbackAdapter(this));
      }
   }

   protected final void checkConnected() {
      if (!this.isConnected()) {
         throw new IllegalStateException("Not connected. Call connect() and wait for onConnected() to be called.");
      }
   }

   public void connect(ConnectionProgressReportCallbacks var1) {
      this.zzcf = (ConnectionProgressReportCallbacks)Preconditions.checkNotNull(var1, "Connection progress callbacks cannot be null.");
      this.zza(2, (IInterface)null);
   }

   protected abstract T createServiceInterface(IBinder var1);

   public void disconnect() {
      // $FF: Couldn't be decompiled
   }

   public void dump(String param1, FileDescriptor param2, PrintWriter param3, String[] param4) {
      // $FF: Couldn't be decompiled
   }

   protected boolean enableLocalFallback() {
      return false;
   }

   public Account getAccount() {
      return null;
   }

   public Feature[] getApiFeatures() {
      return zzbt;
   }

   public final Feature[] getAvailableFeatures() {
      com.google.android.gms.common.internal.zzb var1 = this.zzcq;
      return var1 == null ? null : var1.zzdb;
   }

   public Bundle getConnectionHint() {
      return null;
   }

   public final Context getContext() {
      return this.mContext;
   }

   public String getEndpointPackageName() {
      if (this.isConnected()) {
         zzh var1 = this.zzbz;
         if (var1 != null) {
            return var1.getPackageName();
         }
      }

      throw new RuntimeException("Failed to connect when checking package");
   }

   protected Bundle getGetServiceRequestExtraArgs() {
      return new Bundle();
   }

   protected String getLocalStartServiceAction() {
      return null;
   }

   public final Looper getLooper() {
      return this.zzca;
   }

   public int getMinApkVersion() {
      return GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
   }

   public void getRemoteService(IAccountAccessor param1, Set<Scope> param2) {
      // $FF: Couldn't be decompiled
   }

   protected Set<Scope> getScopes() {
      return Collections.EMPTY_SET;
   }

   public final T getService() throws DeadObjectException {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label213: {
         boolean var1;
         label212: {
            label211: {
               label210: {
                  try {
                     if (this.zzcj == 5) {
                        break label211;
                     }

                     this.checkConnected();
                     if (this.zzcg != null) {
                        break label210;
                     }
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label213;
                  }

                  var1 = false;
                  break label212;
               }

               var1 = true;
               break label212;
            }

            try {
               DeadObjectException var25 = new DeadObjectException();
               throw var25;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label213;
            }
         }

         label199:
         try {
            Preconditions.checkState(var1, "Client is connected but service is null");
            IInterface var3 = this.zzcg;
            return var3;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            break label199;
         }
      }

      while(true) {
         Throwable var24 = var10000;

         try {
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            var10001 = false;
            continue;
         }
      }
   }

   public IBinder getServiceBrokerBinder() {
      Object var1 = this.zzcd;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label164: {
         IGmsServiceBroker var2;
         try {
            var2 = this.zzce;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label164;
         }

         if (var2 == null) {
            label158:
            try {
               return null;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               break label158;
            }
         } else {
            label160:
            try {
               IBinder var24 = var2.asBinder();
               return var24;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label160;
            }
         }
      }

      while(true) {
         Throwable var23 = var10000;

         try {
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            continue;
         }
      }
   }

   protected abstract String getServiceDescriptor();

   public Intent getSignInIntent() {
      throw new UnsupportedOperationException("Not a sign in API");
   }

   protected abstract String getStartServiceAction();

   protected String getStartServicePackage() {
      return "com.google.android.gms";
   }

   public boolean isConnected() {
      Object var2 = this.mLock;
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label134: {
         boolean var1;
         label133: {
            label132: {
               try {
                  if (this.zzcj == 4) {
                     break label132;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label134;
               }

               var1 = false;
               break label133;
            }

            var1 = true;
         }

         label126:
         try {
            return var1;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label126;
         }
      }

      while(true) {
         Throwable var3 = var10000;

         try {
            throw var3;
         } catch (Throwable var13) {
            var10000 = var13;
            var10001 = false;
            continue;
         }
      }
   }

   public boolean isConnecting() {
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label151: {
         int var1;
         try {
            var1 = this.zzcj;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label151;
         }

         boolean var2;
         if (var1 != 2 && var1 != 3) {
            var2 = false;
         } else {
            var2 = true;
         }

         label142:
         try {
            return var2;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label142;
         }
      }

      while(true) {
         Throwable var4 = var10000;

         try {
            throw var4;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            continue;
         }
      }
   }

   protected void onConnectedLocked(T var1) {
      this.zzbw = System.currentTimeMillis();
   }

   protected void onConnectionFailed(ConnectionResult var1) {
      this.zzbx = var1.getErrorCode();
      this.zzby = System.currentTimeMillis();
   }

   protected void onConnectionSuspended(int var1) {
      this.zzbu = var1;
      this.zzbv = System.currentTimeMillis();
   }

   protected void onPostInitHandler(int var1, IBinder var2, Bundle var3, int var4) {
      Handler var5 = this.mHandler;
      var5.sendMessage(var5.obtainMessage(1, var4, -1, new zzf(this, var1, var2, var3)));
   }

   void onSetConnectState(int var1, T var2) {
   }

   public void onUserSignOut(SignOutCallbacks var1) {
      var1.onSignOutComplete();
   }

   public boolean providesSignIn() {
      return false;
   }

   public boolean requiresAccount() {
      return false;
   }

   public boolean requiresGooglePlayServices() {
      return true;
   }

   public boolean requiresSignIn() {
      return false;
   }

   public void triggerConnectionSuspended(int var1) {
      Handler var2 = this.mHandler;
      var2.sendMessage(var2.obtainMessage(6, this.zzcr.get(), var1));
   }

   protected void triggerNotAvailable(ConnectionProgressReportCallbacks var1, int var2, PendingIntent var3) {
      this.zzcf = (ConnectionProgressReportCallbacks)Preconditions.checkNotNull(var1, "Connection progress callbacks cannot be null.");
      Handler var4 = this.mHandler;
      var4.sendMessage(var4.obtainMessage(3, this.zzcr.get(), var2, var3));
   }

   protected final void zza(int var1, Bundle var2, int var3) {
      Handler var4 = this.mHandler;
      var4.sendMessage(var4.obtainMessage(7, var3, -1, new zzg(this, var1, (Bundle)null)));
   }

   public interface BaseConnectionCallbacks {
      void onConnected(Bundle var1);

      void onConnectionSuspended(int var1);
   }

   public interface BaseOnConnectionFailedListener {
      void onConnectionFailed(ConnectionResult var1);
   }

   public interface ConnectionProgressReportCallbacks {
      void onReportServiceBinding(ConnectionResult var1);
   }

   protected class LegacyClientCallbackAdapter implements ConnectionProgressReportCallbacks {
      private final BaseGmsClient zzct;

      public LegacyClientCallbackAdapter(BaseGmsClient var1) {
         this.zzct = var1;
      }

      public void onReportServiceBinding(ConnectionResult var1) {
         if (var1.isSuccess()) {
            BaseGmsClient var2 = this.zzct;
            var2.getRemoteService((IAccountAccessor)null, var2.getScopes());
         } else {
            if (this.zzct.zzcl != null) {
               this.zzct.zzcl.onConnectionFailed(var1);
            }

         }
      }
   }

   public interface SignOutCallbacks {
      void onSignOutComplete();
   }

   private abstract class zza extends zzc<Boolean> {
      private final int statusCode;
      private final Bundle zzcs;
      private final BaseGmsClient zzct;

      protected zza(BaseGmsClient var1, int var2, Bundle var3) {
         super(var1, true);
         this.zzct = var1;
         this.statusCode = var2;
         this.zzcs = var3;
      }

      protected abstract void zza(ConnectionResult var1);

      // $FF: synthetic method
      protected final void zza(Object var1) {
         Boolean var3 = (Boolean)var1;
         PendingIntent var4 = null;
         if (var3 == null) {
            BaseGmsClient.zza(this.zzct, 1, (IInterface)null);
         } else {
            int var2 = this.statusCode;
            if (var2 != 0) {
               if (var2 == 10) {
                  BaseGmsClient.zza(this.zzct, 1, (IInterface)null);
                  throw new IllegalStateException(String.format("A fatal developer error has occurred. Class name: %s. Start service action: %s. Service Descriptor: %s. ", this.getClass().getSimpleName(), this.zzct.getStartServiceAction(), this.zzct.getServiceDescriptor()));
               }

               BaseGmsClient.zza(this.zzct, 1, (IInterface)null);
               Bundle var5 = this.zzcs;
               if (var5 != null) {
                  var4 = (PendingIntent)var5.getParcelable("pendingIntent");
               }

               this.zza(new ConnectionResult(this.statusCode, var4));
            } else if (!this.zzm()) {
               BaseGmsClient.zza(this.zzct, 1, (IInterface)null);
               this.zza(new ConnectionResult(8, (PendingIntent)null));
            }

         }
      }

      protected abstract boolean zzm();

      protected final void zzn() {
      }
   }

   final class zzb extends com.google.android.gms.internal.common.zze {
      private final BaseGmsClient zzct;

      public zzb(BaseGmsClient var1, Looper var2) {
         super(var2);
         this.zzct = var1;
      }

      private static void zza(Message var0) {
         zzc var1 = (zzc)var0.obj;
         var1.zzn();
         var1.unregister();
      }

      private static boolean zzb(Message var0) {
         return var0.what == 2 || var0.what == 1 || var0.what == 7;
      }

      public final void handleMessage(Message var1) {
         if (this.zzct.zzcr.get() != var1.arg1) {
            if (zzb(var1)) {
               zza(var1);
            }

         } else if ((var1.what == 1 || var1.what == 7 || var1.what == 4 && !this.zzct.enableLocalFallback() || var1.what == 5) && !this.zzct.isConnecting()) {
            zza(var1);
         } else {
            int var2 = var1.what;
            PendingIntent var3 = null;
            ConnectionResult var5;
            if (var2 == 4) {
               this.zzct.zzco = new ConnectionResult(var1.arg2);
               if (this.zzct.zzl() && !this.zzct.zzcp) {
                  BaseGmsClient.zza(this.zzct, 3, (IInterface)null);
               } else {
                  if (this.zzct.zzco != null) {
                     var5 = this.zzct.zzco;
                  } else {
                     var5 = new ConnectionResult(8);
                  }

                  this.zzct.zzcf.onReportServiceBinding(var5);
                  this.zzct.onConnectionFailed(var5);
               }
            } else if (var1.what == 5) {
               if (this.zzct.zzco != null) {
                  var5 = this.zzct.zzco;
               } else {
                  var5 = new ConnectionResult(8);
               }

               this.zzct.zzcf.onReportServiceBinding(var5);
               this.zzct.onConnectionFailed(var5);
            } else if (var1.what == 3) {
               if (var1.obj instanceof PendingIntent) {
                  var3 = (PendingIntent)var1.obj;
               }

               var5 = new ConnectionResult(var1.arg2, var3);
               this.zzct.zzcf.onReportServiceBinding(var5);
               this.zzct.onConnectionFailed(var5);
            } else if (var1.what == 6) {
               BaseGmsClient.zza(this.zzct, 5, (IInterface)null);
               if (this.zzct.zzck != null) {
                  this.zzct.zzck.onConnectionSuspended(var1.arg2);
               }

               this.zzct.onConnectionSuspended(var1.arg2);
               this.zzct.zza(5, 1, (IInterface)null);
            } else if (var1.what == 2 && !this.zzct.isConnected()) {
               zza(var1);
            } else if (zzb(var1)) {
               ((zzc)var1.obj).zzo();
            } else {
               var2 = var1.what;
               StringBuilder var4 = new StringBuilder(45);
               var4.append("Don't know how to handle message: ");
               var4.append(var2);
               Log.wtf("GmsClient", var4.toString(), new Exception());
            }
         }
      }
   }

   protected abstract class zzc<TListener> {
      private final BaseGmsClient zzct;
      private TListener zzcu;
      private boolean zzcv;

      public zzc(BaseGmsClient var1, Object var2) {
         this.zzct = var1;
         this.zzcu = var2;
         this.zzcv = false;
      }

      public final void removeListener() {
         // $FF: Couldn't be decompiled
      }

      public final void unregister() {
         // $FF: Couldn't be decompiled
      }

      protected abstract void zza(TListener var1);

      protected abstract void zzn();

      public final void zzo() {
         // $FF: Couldn't be decompiled
      }
   }

   public static final class zzd extends IGmsCallbacks.zza {
      private BaseGmsClient zzcw;
      private final int zzcx;

      public zzd(BaseGmsClient var1, int var2) {
         this.zzcw = var1;
         this.zzcx = var2;
      }

      public final void onPostInitComplete(int var1, IBinder var2, Bundle var3) {
         Preconditions.checkNotNull(this.zzcw, "onPostInitComplete can be called only once per call to getRemoteService");
         this.zzcw.onPostInitHandler(var1, var2, var3, this.zzcx);
         this.zzcw = null;
      }

      public final void zza(int var1, Bundle var2) {
         Log.wtf("GmsClient", "received deprecated onAccountValidationComplete callback, ignoring", new Exception());
      }

      public final void zza(int var1, IBinder var2, com.google.android.gms.common.internal.zzb var3) {
         Preconditions.checkNotNull(this.zzcw, "onPostInitCompleteWithConnectionInfo can be called only once per call togetRemoteService");
         Preconditions.checkNotNull(var3);
         this.zzcw.zza(var3);
         this.onPostInitComplete(var1, var2, var3.zzda);
      }
   }

   public final class zze implements ServiceConnection {
      private final BaseGmsClient zzct;
      private final int zzcx;

      public zze(BaseGmsClient var1, int var2) {
         this.zzct = var1;
         this.zzcx = var2;
      }

      public final void onServiceConnected(ComponentName var1, IBinder var2) {
         if (var2 == null) {
            BaseGmsClient.zza(this.zzct, 16);
         } else {
            Object var3 = this.zzct.zzcd;
            synchronized(var3){}

            label432: {
               Throwable var10000;
               boolean var10001;
               label433: {
                  BaseGmsClient var4;
                  try {
                     var4 = this.zzct;
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label433;
                  }

                  Object var47;
                  if (var2 == null) {
                     var47 = null;
                  } else {
                     label437: {
                        IInterface var48;
                        try {
                           var48 = var2.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
                        } catch (Throwable var44) {
                           var10000 = var44;
                           var10001 = false;
                           break label433;
                        }

                        if (var48 != null) {
                           try {
                              if (var48 instanceof IGmsServiceBroker) {
                                 var47 = (IGmsServiceBroker)var48;
                                 break label437;
                              }
                           } catch (Throwable var45) {
                              var10000 = var45;
                              var10001 = false;
                              break label433;
                           }
                        }

                        try {
                           var47 = new IGmsServiceBroker.Stub.zza(var2);
                        } catch (Throwable var43) {
                           var10000 = var43;
                           var10001 = false;
                           break label433;
                        }
                     }
                  }

                  label407:
                  try {
                     var4.zzce = (IGmsServiceBroker)var47;
                     break label432;
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label407;
                  }
               }

               while(true) {
                  Throwable var49 = var10000;

                  try {
                     throw var49;
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     continue;
                  }
               }
            }

            this.zzct.zza(0, (Bundle)null, this.zzcx);
         }
      }

      public final void onServiceDisconnected(ComponentName param1) {
         // $FF: Couldn't be decompiled
      }
   }

   protected final class zzf extends zza {
      private final BaseGmsClient zzct;
      private final IBinder zzcy;

      public zzf(BaseGmsClient var1, int var2, IBinder var3, Bundle var4) {
         super(var1, var2, var4);
         this.zzct = var1;
         this.zzcy = var3;
      }

      protected final void zza(ConnectionResult var1) {
         if (this.zzct.zzcl != null) {
            this.zzct.zzcl.onConnectionFailed(var1);
         }

         this.zzct.onConnectionFailed(var1);
      }

      protected final boolean zzm() {
         String var1;
         try {
            var1 = this.zzcy.getInterfaceDescriptor();
         } catch (RemoteException var4) {
            Log.w("GmsClient", "service probably died");
            return false;
         }

         if (!this.zzct.getServiceDescriptor().equals(var1)) {
            String var3 = this.zzct.getServiceDescriptor();
            StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 34 + String.valueOf(var1).length());
            var2.append("service descriptor mismatch: ");
            var2.append(var3);
            var2.append(" vs. ");
            var2.append(var1);
            Log.e("GmsClient", var2.toString());
            return false;
         } else {
            IInterface var5 = this.zzct.createServiceInterface(this.zzcy);
            if (var5 == null || !this.zzct.zza(2, 4, var5) && !this.zzct.zza(3, 4, var5)) {
               return false;
            } else {
               this.zzct.zzco = null;
               Bundle var6 = this.zzct.getConnectionHint();
               if (this.zzct.zzck != null) {
                  this.zzct.zzck.onConnected(var6);
               }

               return true;
            }
         }
      }
   }

   protected final class zzg extends zza {
      private final BaseGmsClient zzct;

      public zzg(BaseGmsClient var1, int var2, Bundle var3) {
         super(var1, var2, (Bundle)null);
         this.zzct = var1;
      }

      protected final void zza(ConnectionResult var1) {
         if (this.zzct.enableLocalFallback() && this.zzct.zzl()) {
            BaseGmsClient.zza(this.zzct, 16);
         } else {
            this.zzct.zzcf.onReportServiceBinding(var1);
            this.zzct.onConnectionFailed(var1);
         }
      }

      protected final boolean zzm() {
         this.zzct.zzcf.onReportServiceBinding(ConnectionResult.RESULT_SUCCESS);
         return true;
      }
   }
}
