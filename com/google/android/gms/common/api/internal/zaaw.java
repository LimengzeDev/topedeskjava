package com.google.android.gms.common.api.internal;

import android.app.PendingIntent;
import android.content.Context;
import android.os.Bundle;
import android.os.Looper;
import android.util.Log;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.ClientSettings;
import com.google.android.gms.common.internal.GmsClientEventManager;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.service.Common;
import com.google.android.gms.common.util.ClientLibraryUtils;
import com.google.android.gms.signin.SignInOptions;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Set;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;

public final class zaaw extends GoogleApiClient implements zabt {
   private final Context mContext;
   private final Looper zabj;
   private final int zacb;
   private final GoogleApiAvailability zacd;
   private final Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> zace;
   private boolean zach;
   private final Lock zaeo;
   private final ClientSettings zaet;
   private final Map<Api<?>, Boolean> zaew;
   final Queue<BaseImplementation.ApiMethodImpl<?, ?>> zafc = new LinkedList();
   private final GmsClientEventManager zags;
   private zabs zagt = null;
   private volatile boolean zagu;
   private long zagv;
   private long zagw;
   private final zabb zagx;
   private zabq zagy;
   final Map<Api.AnyClientKey<?>, Api.Client> zagz;
   Set<Scope> zaha;
   private final ListenerHolders zahb;
   private final ArrayList<zaq> zahc;
   private Integer zahd;
   Set<zacm> zahe;
   final zacp zahf;
   private final GmsClientEventManager.GmsClientEventState zahg;

   public zaaw(Context var1, Lock var2, Looper var3, ClientSettings var4, GoogleApiAvailability var5, Api.AbstractClientBuilder<? extends com.google.android.gms.signin.zad, SignInOptions> var6, Map<Api<?>, Boolean> var7, List<GoogleApiClient.ConnectionCallbacks> var8, List<GoogleApiClient.OnConnectionFailedListener> var9, Map<Api.AnyClientKey<?>, Api.Client> var10, int var11, int var12, ArrayList<zaq> var13, boolean var14) {
      long var15;
      if (ClientLibraryUtils.isPackageSide()) {
         var15 = 10000L;
      } else {
         var15 = 120000L;
      }

      this.zagv = var15;
      this.zagw = 5000L;
      this.zaha = new HashSet();
      this.zahb = new ListenerHolders();
      this.zahd = null;
      this.zahe = null;
      zaax var17 = new zaax(this);
      this.zahg = var17;
      this.mContext = var1;
      this.zaeo = var2;
      this.zach = false;
      this.zags = new GmsClientEventManager(var3, var17);
      this.zabj = var3;
      this.zagx = new zabb(this, var3);
      this.zacd = var5;
      this.zacb = var11;
      if (var11 >= 0) {
         this.zahd = var12;
      }

      this.zaew = var7;
      this.zagz = var10;
      this.zahc = var13;
      this.zahf = new zacp(var10);
      Iterator var20 = var8.iterator();

      while(var20.hasNext()) {
         GoogleApiClient.ConnectionCallbacks var18 = (GoogleApiClient.ConnectionCallbacks)var20.next();
         this.zags.registerConnectionCallbacks(var18);
      }

      var20 = var9.iterator();

      while(var20.hasNext()) {
         GoogleApiClient.OnConnectionFailedListener var19 = (GoogleApiClient.OnConnectionFailedListener)var20.next();
         this.zags.registerConnectionFailedListener(var19);
      }

      this.zaet = var4;
      this.zace = var6;
   }

   private final void resume() {
      this.zaeo.lock();

      try {
         if (this.zagu) {
            this.zaau();
         }
      } finally {
         this.zaeo.unlock();
      }

   }

   public static int zaa(Iterable<Api.Client> var0, boolean var1) {
      Iterator var6 = var0.iterator();
      boolean var3 = false;
      boolean var2 = false;

      while(var6.hasNext()) {
         Api.Client var5 = (Api.Client)var6.next();
         boolean var4 = var3;
         if (var5.requiresSignIn()) {
            var4 = true;
         }

         var3 = var4;
         if (var5.providesSignIn()) {
            var2 = true;
            var3 = var4;
         }
      }

      if (var3) {
         if (var2 && var1) {
            return 2;
         } else {
            return 1;
         }
      } else {
         return 3;
      }
   }

   private final void zaa(GoogleApiClient var1, StatusPendingResult var2, boolean var3) {
      Common.zapi.zaa(var1).setResultCallback(new zaba(this, var2, var3, var1));
   }

   // $FF: synthetic method
   static void zaa(zaaw var0) {
      var0.resume();
   }

   // $FF: synthetic method
   static void zaa(zaaw var0, GoogleApiClient var1, StatusPendingResult var2, boolean var3) {
      var0.zaa(var1, var2, true);
   }

   private final void zaau() {
      this.zags.enableCallbacks();
      this.zagt.connect();
   }

   private final void zaav() {
      this.zaeo.lock();

      try {
         if (this.zaaw()) {
            this.zaau();
         }
      } finally {
         this.zaeo.unlock();
      }

   }

   // $FF: synthetic method
   static void zab(zaaw var0) {
      var0.zaav();
   }

   // $FF: synthetic method
   static Context zac(zaaw var0) {
      return var0.mContext;
   }

   private final void zae(int var1) {
      Integer var4 = this.zahd;
      if (var4 == null) {
         this.zahd = var1;
      } else if (var4 != var1) {
         String var11 = zaf(var1);
         String var6 = zaf(this.zahd);
         StringBuilder var10 = new StringBuilder(String.valueOf(var11).length() + 51 + String.valueOf(var6).length());
         var10.append("Cannot use sign-in mode: ");
         var10.append(var11);
         var10.append(". Mode was already set to ");
         var10.append(var6);
         throw new IllegalStateException(var10.toString());
      }

      if (this.zagt == null) {
         Iterator var9 = this.zagz.values().iterator();
         boolean var2 = false;
         boolean var7 = false;

         while(var9.hasNext()) {
            Api.Client var5 = (Api.Client)var9.next();
            boolean var3 = var2;
            if (var5.requiresSignIn()) {
               var3 = true;
            }

            var2 = var3;
            if (var5.providesSignIn()) {
               var7 = true;
               var2 = var3;
            }
         }

         int var8 = this.zahd;
         if (var8 != 1) {
            if (var8 == 2 && var2) {
               if (this.zach) {
                  this.zagt = new zax(this.mContext, this.zaeo, this.zabj, this.zacd, this.zagz, this.zaet, this.zaew, this.zace, this.zahc, this, true);
                  return;
               }

               this.zagt = zas.zaa(this.mContext, this, this.zaeo, this.zabj, this.zacd, this.zagz, this.zaet, this.zaew, this.zace, this.zahc);
               return;
            }
         } else {
            if (!var2) {
               throw new IllegalStateException("SIGN_IN_MODE_REQUIRED cannot be used on a GoogleApiClient that does not contain any authenticated APIs. Use connect() instead.");
            }

            if (var7) {
               throw new IllegalStateException("Cannot use SIGN_IN_MODE_REQUIRED with GOOGLE_SIGN_IN_API. Use connect(SIGN_IN_MODE_OPTIONAL) instead.");
            }
         }

         if (this.zach && !var7) {
            this.zagt = new zax(this.mContext, this.zaeo, this.zabj, this.zacd, this.zagz, this.zaet, this.zaew, this.zace, this.zahc, this, false);
         } else {
            this.zagt = new zabe(this.mContext, this, this.zaeo, this.zabj, this.zacd, this.zagz, this.zaet, this.zaew, this.zace, this.zahc, this);
         }
      }
   }

   private static String zaf(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            return var0 != 3 ? "UNKNOWN" : "SIGN_IN_MODE_NONE";
         } else {
            return "SIGN_IN_MODE_OPTIONAL";
         }
      } else {
         return "SIGN_IN_MODE_REQUIRED";
      }
   }

   public final ConnectionResult blockingConnect() {
      Looper var3 = Looper.myLooper();
      Looper var4 = Looper.getMainLooper();
      boolean var2 = true;
      boolean var1;
      if (var3 != var4) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1, "blockingConnect must not be called on the UI thread");
      this.zaeo.lock();

      Throwable var10000;
      label550: {
         boolean var10001;
         label551: {
            label552: {
               label543: {
                  label542: {
                     try {
                        if (this.zacb < 0) {
                           break label552;
                        }

                        if (this.zahd != null) {
                           break label542;
                        }
                     } catch (Throwable var60) {
                        var10000 = var60;
                        var10001 = false;
                        break label550;
                     }

                     var1 = false;
                     break label543;
                  }

                  var1 = var2;
               }

               try {
                  Preconditions.checkState(var1, "Sign-in mode should have been set explicitly by auto-manage.");
                  break label551;
               } catch (Throwable var57) {
                  var10000 = var57;
                  var10001 = false;
                  break label550;
               }
            }

            Integer var61;
            try {
               var61 = this.zahd;
            } catch (Throwable var58) {
               var10000 = var58;
               var10001 = false;
               break label550;
            }

            if (var61 == null) {
               try {
                  this.zahd = zaa(this.zagz.values(), false);
               } catch (Throwable var56) {
                  var10000 = var56;
                  var10001 = false;
                  break label550;
               }
            } else {
               label553: {
                  try {
                     if (var61 != 2) {
                        break label553;
                     }
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label550;
                  }

                  try {
                     IllegalStateException var62 = new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                     throw var62;
                  } catch (Throwable var55) {
                     var10000 = var55;
                     var10001 = false;
                     break label550;
                  }
               }
            }
         }

         ConnectionResult var64;
         try {
            this.zae(this.zahd);
            this.zags.enableCallbacks();
            var64 = this.zagt.blockingConnect();
         } catch (Throwable var54) {
            var10000 = var54;
            var10001 = false;
            break label550;
         }

         this.zaeo.unlock();
         return var64;
      }

      Throwable var63 = var10000;
      this.zaeo.unlock();
      throw var63;
   }

   public final ConnectionResult blockingConnect(long var1, TimeUnit var3) {
      boolean var4;
      if (Looper.myLooper() != Looper.getMainLooper()) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkState(var4, "blockingConnect must not be called on the UI thread");
      Preconditions.checkNotNull(var3, "TimeUnit must not be null");
      this.zaeo.lock();

      Throwable var10000;
      label289: {
         Integer var5;
         boolean var10001;
         try {
            var5 = this.zahd;
         } catch (Throwable var35) {
            var10000 = var35;
            var10001 = false;
            break label289;
         }

         if (var5 == null) {
            try {
               this.zahd = zaa(this.zagz.values(), false);
            } catch (Throwable var33) {
               var10000 = var33;
               var10001 = false;
               break label289;
            }
         } else {
            label288: {
               try {
                  if (var5 != 2) {
                     break label288;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  var10001 = false;
                  break label289;
               }

               try {
                  IllegalStateException var36 = new IllegalStateException("Cannot call blockingConnect() when sign-in mode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                  throw var36;
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label289;
               }
            }
         }

         ConnectionResult var38;
         try {
            this.zae(this.zahd);
            this.zags.enableCallbacks();
            var38 = this.zagt.blockingConnect(var1, var3);
         } catch (Throwable var31) {
            var10000 = var31;
            var10001 = false;
            break label289;
         }

         this.zaeo.unlock();
         return var38;
      }

      Throwable var37 = var10000;
      this.zaeo.unlock();
      throw var37;
   }

   public final PendingResult<Status> clearDefaultAccountAndReconnect() {
      Preconditions.checkState(this.isConnected(), "GoogleApiClient is not connected yet.");
      boolean var1;
      if (this.zahd != 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      Preconditions.checkState(var1, "Cannot use clearDefaultAccountAndReconnect with GOOGLE_SIGN_IN_API");
      StatusPendingResult var2 = new StatusPendingResult(this);
      if (this.zagz.containsKey(Common.CLIENT_KEY)) {
         this.zaa(this, var2, false);
      } else {
         AtomicReference var3 = new AtomicReference();
         zaay var4 = new zaay(this, var3, var2);
         zaaz var5 = new zaaz(this, var2);
         GoogleApiClient var6 = (new GoogleApiClient.Builder(this.mContext)).addApi(Common.API).addConnectionCallbacks(var4).addOnConnectionFailedListener(var5).setHandler(this.zagx).build();
         var3.set(var6);
         var6.connect();
      }

      return var2;
   }

   public final void connect() {
      this.zaeo.lock();

      Throwable var10000;
      label579: {
         int var1;
         boolean var10001;
         try {
            var1 = this.zacb;
         } catch (Throwable var75) {
            var10000 = var75;
            var10001 = false;
            break label579;
         }

         boolean var2 = false;
         if (var1 >= 0) {
            label556: {
               try {
                  if (this.zahd == null) {
                     break label556;
                  }
               } catch (Throwable var73) {
                  var10000 = var73;
                  var10001 = false;
                  break label579;
               }

               var2 = true;
            }

            try {
               Preconditions.checkState(var2, "Sign-in mode should have been set explicitly by auto-manage.");
            } catch (Throwable var71) {
               var10000 = var71;
               var10001 = false;
               break label579;
            }
         } else {
            Integer var3;
            try {
               var3 = this.zahd;
            } catch (Throwable var72) {
               var10000 = var72;
               var10001 = false;
               break label579;
            }

            if (var3 == null) {
               try {
                  this.zahd = zaa(this.zagz.values(), false);
               } catch (Throwable var70) {
                  var10000 = var70;
                  var10001 = false;
                  break label579;
               }
            } else {
               label578: {
                  try {
                     if (var3 != 2) {
                        break label578;
                     }
                  } catch (Throwable var74) {
                     var10000 = var74;
                     var10001 = false;
                     break label579;
                  }

                  try {
                     IllegalStateException var76 = new IllegalStateException("Cannot call connect() when SignInMode is set to SIGN_IN_MODE_OPTIONAL. Call connect(SIGN_IN_MODE_OPTIONAL) instead.");
                     throw var76;
                  } catch (Throwable var69) {
                     var10000 = var69;
                     var10001 = false;
                     break label579;
                  }
               }
            }
         }

         try {
            this.connect(this.zahd);
         } catch (Throwable var68) {
            var10000 = var68;
            var10001 = false;
            break label579;
         }

         this.zaeo.unlock();
         return;
      }

      Throwable var77 = var10000;
      this.zaeo.unlock();
      throw var77;
   }

   public final void connect(int var1) {
      this.zaeo.lock();
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 3) {
         var2 = var3;
         if (var1 != 1) {
            if (var1 == 2) {
               var2 = var3;
            } else {
               var2 = false;
            }
         }
      }

      try {
         StringBuilder var4 = new StringBuilder(33);
         var4.append("Illegal sign-in mode: ");
         var4.append(var1);
         Preconditions.checkArgument(var2, var4.toString());
         this.zae(var1);
         this.zaau();
      } finally {
         this.zaeo.unlock();
      }

   }

   public final void disconnect() {
      this.zaeo.lock();

      Throwable var10000;
      label378: {
         zabs var1;
         boolean var10001;
         try {
            this.zahf.release();
            var1 = this.zagt;
         } catch (Throwable var44) {
            var10000 = var44;
            var10001 = false;
            break label378;
         }

         if (var1 != null) {
            try {
               var1.disconnect();
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label378;
            }
         }

         Iterator var45;
         try {
            this.zahb.release();
            var45 = this.zafc.iterator();
         } catch (Throwable var41) {
            var10000 = var41;
            var10001 = false;
            break label378;
         }

         while(true) {
            try {
               if (!var45.hasNext()) {
                  break;
               }

               BaseImplementation.ApiMethodImpl var2 = (BaseImplementation.ApiMethodImpl)var45.next();
               var2.zaa((zacs)null);
               var2.cancel();
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               break label378;
            }
         }

         try {
            this.zafc.clear();
            var1 = this.zagt;
         } catch (Throwable var40) {
            var10000 = var40;
            var10001 = false;
            break label378;
         }

         if (var1 == null) {
            this.zaeo.unlock();
            return;
         }

         try {
            this.zaaw();
            this.zags.disableCallbacks();
         } catch (Throwable var39) {
            var10000 = var39;
            var10001 = false;
            break label378;
         }

         this.zaeo.unlock();
         return;
      }

      Throwable var46 = var10000;
      this.zaeo.unlock();
      throw var46;
   }

   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      var3.append(var1).append("mContext=").println(this.mContext);
      var3.append(var1).append("mResuming=").print(this.zagu);
      var3.append(" mWorkQueue.size()=").print(this.zafc.size());
      zacp var5 = this.zahf;
      var3.append(" mUnconsumedApiCalls.size()=").println(var5.zakz.size());
      zabs var6 = this.zagt;
      if (var6 != null) {
         var6.dump(var1, var2, var3, var4);
      }

   }

   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      boolean var2;
      if (var1.getClientKey() != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "This task can not be enqueued (it's probably a Batch or malformed)");
      var2 = this.zagz.containsKey(var1.getClientKey());
      String var3;
      if (var1.getApi() != null) {
         var3 = var1.getApi().getName();
      } else {
         var3 = "the API";
      }

      StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 65);
      var4.append("GoogleApiClient is not configured to use ");
      var4.append(var3);
      var4.append(" required for this call.");
      Preconditions.checkArgument(var2, var4.toString());
      this.zaeo.lock();

      Throwable var10000;
      label153: {
         boolean var10001;
         zabs var18;
         try {
            var18 = this.zagt;
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label153;
         }

         if (var18 == null) {
            label146: {
               try {
                  this.zafc.add(var1);
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label146;
               }

               this.zaeo.unlock();
               return var1;
            }
         } else {
            label149: {
               try {
                  var1 = var18.enqueue(var1);
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label149;
               }

               this.zaeo.unlock();
               return var1;
            }
         }
      }

      Throwable var17 = var10000;
      this.zaeo.unlock();
      throw var17;
   }

   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      boolean var2;
      if (var1.getClientKey() != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "This task can not be executed (it's probably a Batch or malformed)");
      var2 = this.zagz.containsKey(var1.getClientKey());
      String var3;
      if (var1.getApi() != null) {
         var3 = var1.getApi().getName();
      } else {
         var3 = "the API";
      }

      StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 65);
      var4.append("GoogleApiClient is not configured to use ");
      var4.append(var3);
      var4.append(" required for this call.");
      Preconditions.checkArgument(var2, var4.toString());
      this.zaeo.lock();

      Throwable var10000;
      label306: {
         boolean var10001;
         label310: {
            label304: {
               try {
                  if (this.zagt != null) {
                     if (!this.zagu) {
                        break label304;
                     }

                     this.zafc.add(var1);
                     break label310;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label306;
               }

               try {
                  IllegalStateException var25 = new IllegalStateException("GoogleApiClient is not connected yet.");
                  throw var25;
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label306;
               }
            }

            try {
               var1 = this.zagt.execute(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label306;
            }

            this.zaeo.unlock();
            return var1;
         }

         while(true) {
            try {
               if (!this.zafc.isEmpty()) {
                  BaseImplementation.ApiMethodImpl var27 = (BaseImplementation.ApiMethodImpl)this.zafc.remove();
                  this.zahf.zab(var27);
                  var27.setFailedResult(Status.RESULT_INTERNAL_ERROR);
                  continue;
               }
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break;
            }

            this.zaeo.unlock();
            return var1;
         }
      }

      Throwable var26 = var10000;
      this.zaeo.unlock();
      throw var26;
   }

   public final <C extends Api.Client> C getClient(Api.AnyClientKey<C> var1) {
      Api.Client var2 = (Api.Client)this.zagz.get(var1);
      Preconditions.checkNotNull(var2, "Appropriate Api was not requested.");
      return var2;
   }

   public final ConnectionResult getConnectionResult(Api<?> var1) {
      this.zaeo.lock();

      Throwable var10000;
      label451: {
         boolean var10001;
         label456: {
            try {
               if (!this.isConnected() && !this.zagu) {
                  break label456;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label451;
            }

            ConnectionResult var48;
            label441: {
               try {
                  if (this.zagz.containsKey(var1.getClientKey())) {
                     var48 = this.zagt.getConnectionResult(var1);
                     break label441;
                  }
               } catch (Throwable var43) {
                  var10000 = var43;
                  var10001 = false;
                  break label451;
               }

               try {
                  IllegalArgumentException var2 = new IllegalArgumentException(String.valueOf(var1.getName()).concat(" was never registered with GoogleApiClient"));
                  throw var2;
               } catch (Throwable var41) {
                  var10000 = var41;
                  var10001 = false;
                  break label451;
               }
            }

            if (var48 != null) {
               this.zaeo.unlock();
               return var48;
            }

            ConnectionResult var45;
            label432: {
               try {
                  if (!this.zagu) {
                     break label432;
                  }

                  var45 = ConnectionResult.RESULT_SUCCESS;
               } catch (Throwable var42) {
                  var10000 = var42;
                  var10001 = false;
                  break label451;
               }

               this.zaeo.unlock();
               return var45;
            }

            try {
               Log.w("GoogleApiClientImpl", this.zaay());
               String var46 = String.valueOf(var1.getName()).concat(" requested in getConnectionResult is not connected but is not present in the failed  connections map");
               Exception var50 = new Exception();
               Log.wtf("GoogleApiClientImpl", var46, var50);
               var45 = new ConnectionResult(8, (PendingIntent)null);
            } catch (Throwable var40) {
               var10000 = var40;
               var10001 = false;
               break label451;
            }

            this.zaeo.unlock();
            return var45;
         }

         label420:
         try {
            IllegalStateException var49 = new IllegalStateException("Cannot invoke getConnectionResult unless GoogleApiClient is connected");
            throw var49;
         } catch (Throwable var39) {
            var10000 = var39;
            var10001 = false;
            break label420;
         }
      }

      Throwable var47 = var10000;
      this.zaeo.unlock();
      throw var47;
   }

   public final Context getContext() {
      return this.mContext;
   }

   public final Looper getLooper() {
      return this.zabj;
   }

   public final boolean hasApi(Api<?> var1) {
      return this.zagz.containsKey(var1.getClientKey());
   }

   public final boolean hasConnectedApi(Api<?> var1) {
      if (!this.isConnected()) {
         return false;
      } else {
         Api.Client var2 = (Api.Client)this.zagz.get(var1.getClientKey());
         return var2 != null && var2.isConnected();
      }
   }

   public final boolean isConnected() {
      zabs var1 = this.zagt;
      return var1 != null && var1.isConnected();
   }

   public final boolean isConnecting() {
      zabs var1 = this.zagt;
      return var1 != null && var1.isConnecting();
   }

   public final boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks var1) {
      return this.zags.isConnectionCallbacksRegistered(var1);
   }

   public final boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener var1) {
      return this.zags.isConnectionFailedListenerRegistered(var1);
   }

   public final boolean maybeSignIn(SignInConnectionListener var1) {
      zabs var2 = this.zagt;
      return var2 != null && var2.maybeSignIn(var1);
   }

   public final void maybeSignOut() {
      zabs var1 = this.zagt;
      if (var1 != null) {
         var1.maybeSignOut();
      }

   }

   public final void reconnect() {
      this.disconnect();
      this.connect();
   }

   public final void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      this.zags.registerConnectionCallbacks(var1);
   }

   public final void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      this.zags.registerConnectionFailedListener(var1);
   }

   public final <L> ListenerHolder<L> registerListener(L var1) {
      this.zaeo.lock();

      ListenerHolder var4;
      try {
         var4 = this.zahb.zaa(var1, this.zabj, "NO_TYPE");
      } finally {
         this.zaeo.unlock();
      }

      return var4;
   }

   public final void stopAutoManage(FragmentActivity var1) {
      LifecycleActivity var2 = new LifecycleActivity(var1);
      if (this.zacb >= 0) {
         zaj.zaa(var2).zaa(this.zacb);
      } else {
         throw new IllegalStateException("Called stopAutoManage but automatic lifecycle management is not enabled.");
      }
   }

   public final void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      this.zags.unregisterConnectionCallbacks(var1);
   }

   public final void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      this.zags.unregisterConnectionFailedListener(var1);
   }

   public final void zaa(zacm var1) {
      this.zaeo.lock();

      try {
         if (this.zahe == null) {
            HashSet var2 = new HashSet();
            this.zahe = var2;
         }

         this.zahe.add(var1);
      } finally {
         this.zaeo.unlock();
      }

   }

   final boolean zaaw() {
      if (!this.zagu) {
         return false;
      } else {
         this.zagu = false;
         this.zagx.removeMessages(2);
         this.zagx.removeMessages(1);
         zabq var1 = this.zagy;
         if (var1 != null) {
            var1.unregister();
            this.zagy = null;
         }

         return true;
      }
   }

   final boolean zaax() {
      this.zaeo.lock();

      Throwable var10000;
      label78: {
         boolean var10001;
         Set var2;
         try {
            var2 = this.zahe;
         } catch (Throwable var8) {
            var10000 = var8;
            var10001 = false;
            break label78;
         }

         if (var2 == null) {
            this.zaeo.unlock();
            return false;
         }

         boolean var1;
         try {
            var1 = var2.isEmpty();
         } catch (Throwable var7) {
            var10000 = var7;
            var10001 = false;
            break label78;
         }

         this.zaeo.unlock();
         return var1 ^ true;
      }

      Throwable var9 = var10000;
      this.zaeo.unlock();
      throw var9;
   }

   final String zaay() {
      StringWriter var1 = new StringWriter();
      this.dump("", (FileDescriptor)null, new PrintWriter(var1), (String[])null);
      return var1.toString();
   }

   public final void zab(int var1, boolean var2) {
      if (var1 == 1 && !var2 && !this.zagu) {
         this.zagu = true;
         if (this.zagy == null && !ClientLibraryUtils.isPackageSide()) {
            this.zagy = this.zacd.zaa((Context)this.mContext.getApplicationContext(), (zabr)(new zabc(this)));
         }

         zabb var3 = this.zagx;
         var3.sendMessageDelayed(var3.obtainMessage(1), this.zagv);
         var3 = this.zagx;
         var3.sendMessageDelayed(var3.obtainMessage(2), this.zagw);
      }

      this.zahf.zabx();
      this.zags.onUnintentionalDisconnection(var1);
      this.zags.disableCallbacks();
      if (var1 == 2) {
         this.zaau();
      }

   }

   public final void zab(Bundle var1) {
      while(!this.zafc.isEmpty()) {
         this.execute((BaseImplementation.ApiMethodImpl)this.zafc.remove());
      }

      this.zags.onConnectionSuccess(var1);
   }

   public final void zab(zacm var1) {
      this.zaeo.lock();

      label198: {
         Throwable var10000;
         label202: {
            boolean var10001;
            Set var2;
            try {
               var2 = this.zahe;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label202;
            }

            Exception var23;
            if (var2 == null) {
               label184:
               try {
                  var23 = new Exception();
                  Log.wtf("GoogleApiClientImpl", "Attempted to remove pending transform when no transforms are registered.", var23);
               } catch (Throwable var19) {
                  var10000 = var19;
                  var10001 = false;
                  break label184;
               }
            } else {
               label203: {
                  try {
                     if (!var2.remove(var1)) {
                        var23 = new Exception();
                        Log.wtf("GoogleApiClientImpl", "Failed to remove pending transform - this may lead to memory leaks!", var23);
                        break label198;
                     }
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break label203;
                  }

                  label186:
                  try {
                     if (!this.zaax()) {
                        this.zagt.zaw();
                     }
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label186;
                  }
               }
            }
            break label198;
         }

         Throwable var24 = var10000;
         this.zaeo.unlock();
         throw var24;
      }

      this.zaeo.unlock();
   }

   public final void zac(ConnectionResult var1) {
      if (!this.zacd.isPlayServicesPossiblyUpdating(this.mContext, var1.getErrorCode())) {
         this.zaaw();
      }

      if (!this.zagu) {
         this.zags.onConnectionFailure(var1);
         this.zags.disableCallbacks();
      }

   }
}
