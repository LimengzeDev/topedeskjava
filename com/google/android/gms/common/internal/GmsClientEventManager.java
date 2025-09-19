package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.internal.base.zap;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicInteger;

public final class GmsClientEventManager implements Handler.Callback {
   private final Handler mHandler;
   private final Object mLock = new Object();
   private final GmsClientEventState zaol;
   private final ArrayList<GoogleApiClient.ConnectionCallbacks> zaom = new ArrayList();
   private final ArrayList<GoogleApiClient.ConnectionCallbacks> zaon = new ArrayList();
   private final ArrayList<GoogleApiClient.OnConnectionFailedListener> zaoo = new ArrayList();
   private volatile boolean zaop = false;
   private final AtomicInteger zaoq = new AtomicInteger(0);
   private boolean zaor = false;

   public GmsClientEventManager(Looper var1, GmsClientEventState var2) {
      this.zaol = var2;
      this.mHandler = new zap(var1, this);
   }

   public final boolean areCallbacksEnabled() {
      return this.zaop;
   }

   public final void disableCallbacks() {
      this.zaop = false;
      this.zaoq.incrementAndGet();
   }

   public final void enableCallbacks() {
      this.zaop = true;
   }

   public final boolean handleMessage(Message var1) {
      if (var1.what == 1) {
         GoogleApiClient.ConnectionCallbacks var3 = (GoogleApiClient.ConnectionCallbacks)var1.obj;
         Object var17 = this.mLock;
         synchronized(var17){}

         Throwable var10000;
         boolean var10001;
         label152: {
            try {
               if (this.zaop && this.zaol.isConnected() && this.zaom.contains(var3)) {
                  var3.onConnected(this.zaol.getConnectionHint());
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label152;
            }

            label149:
            try {
               return true;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label149;
            }
         }

         while(true) {
            Throwable var18 = var10000;

            try {
               throw var18;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               continue;
            }
         }
      } else {
         int var2 = var1.what;
         StringBuilder var16 = new StringBuilder(45);
         var16.append("Don't know how to handle message: ");
         var16.append(var2);
         Log.wtf("GmsClientEvents", var16.toString(), new Exception());
         return false;
      }
   }

   public final boolean isConnectionCallbacksRegistered(GoogleApiClient.ConnectionCallbacks param1) {
      // $FF: Couldn't be decompiled
   }

   public final boolean isConnectionFailedListenerRegistered(GoogleApiClient.OnConnectionFailedListener param1) {
      // $FF: Couldn't be decompiled
   }

   public final void onConnectionFailure(ConnectionResult var1) {
      Preconditions.checkHandlerThread(this.mHandler, "onConnectionFailure must only be called on the Handler thread");
      this.mHandler.removeMessages(1);
      Object var6 = this.mLock;
      synchronized(var6){}

      Throwable var10000;
      boolean var10001;
      label572: {
         int var4;
         int var5;
         ArrayList var7;
         try {
            var7 = new ArrayList(this.zaoo);
            var5 = this.zaoq.get();
            ArrayList var8 = (ArrayList)var7;
            var4 = var7.size();
         } catch (Throwable var64) {
            var10000 = var64;
            var10001 = false;
            break label572;
         }

         int var2 = 0;

         while(true) {
            if (var2 >= var4) {
               try {
                  return;
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break;
               }
            }

            Object var66;
            try {
               var66 = var7.get(var2);
            } catch (Throwable var61) {
               var10000 = var61;
               var10001 = false;
               break;
            }

            int var3 = var2 + 1;

            GoogleApiClient.OnConnectionFailedListener var67;
            label574: {
               try {
                  var67 = (GoogleApiClient.OnConnectionFailedListener)var66;
                  if (this.zaop && this.zaoq.get() == var5) {
                     break label574;
                  }
               } catch (Throwable var63) {
                  var10000 = var63;
                  var10001 = false;
                  break;
               }

               try {
                  return;
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break;
               }
            }

            var2 = var3;

            try {
               if (!this.zaoo.contains(var67)) {
                  continue;
               }

               var67.onConnectionFailed(var1);
            } catch (Throwable var62) {
               var10000 = var62;
               var10001 = false;
               break;
            }

            var2 = var3;
         }
      }

      while(true) {
         Throwable var65 = var10000;

         try {
            throw var65;
         } catch (Throwable var58) {
            var10000 = var58;
            var10001 = false;
            continue;
         }
      }
   }

   protected final void onConnectionSuccess() {
      // $FF: Couldn't be decompiled
   }

   public final void onConnectionSuccess(Bundle var1) {
      Preconditions.checkHandlerThread(this.mHandler, "onConnectionSuccess must only be called on the Handler thread");
      Object var8 = this.mLock;
      synchronized(var8){}

      Throwable var10000;
      boolean var10001;
      label791: {
         boolean var6;
         try {
            var6 = this.zaor;
         } catch (Throwable var82) {
            var10000 = var82;
            var10001 = false;
            break label791;
         }

         boolean var7 = true;
         if (!var6) {
            var6 = true;
         } else {
            var6 = false;
         }

         label782: {
            label781: {
               try {
                  Preconditions.checkState(var6);
                  this.mHandler.removeMessages(1);
                  this.zaor = true;
                  if (this.zaon.size() == 0) {
                     break label781;
                  }
               } catch (Throwable var81) {
                  var10000 = var81;
                  var10001 = false;
                  break label791;
               }

               var6 = false;
               break label782;
            }

            var6 = var7;
         }

         int var4;
         int var5;
         ArrayList var9;
         try {
            Preconditions.checkState(var6);
            var9 = new ArrayList(this.zaom);
            var4 = this.zaoq.get();
            ArrayList var10 = (ArrayList)var9;
            var5 = var9.size();
         } catch (Throwable var80) {
            var10000 = var80;
            var10001 = false;
            break label791;
         }

         int var2 = 0;

         while(var2 < var5) {
            Object var84;
            try {
               var84 = var9.get(var2);
            } catch (Throwable var77) {
               var10000 = var77;
               var10001 = false;
               break label791;
            }

            int var3 = var2 + 1;

            GoogleApiClient.ConnectionCallbacks var85;
            try {
               var85 = (GoogleApiClient.ConnectionCallbacks)var84;
               if (!this.zaop || !this.zaol.isConnected() || this.zaoq.get() != var4) {
                  break;
               }
            } catch (Throwable var79) {
               var10000 = var79;
               var10001 = false;
               break label791;
            }

            var2 = var3;

            try {
               if (this.zaon.contains(var85)) {
                  continue;
               }

               var85.onConnected(var1);
            } catch (Throwable var78) {
               var10000 = var78;
               var10001 = false;
               break label791;
            }

            var2 = var3;
         }

         label750:
         try {
            this.zaon.clear();
            this.zaor = false;
            return;
         } catch (Throwable var76) {
            var10000 = var76;
            var10001 = false;
            break label750;
         }
      }

      while(true) {
         Throwable var83 = var10000;

         try {
            throw var83;
         } catch (Throwable var75) {
            var10000 = var75;
            var10001 = false;
            continue;
         }
      }
   }

   public final void onUnintentionalDisconnection(int var1) {
      Preconditions.checkHandlerThread(this.mHandler, "onUnintentionalDisconnection must only be called on the Handler thread");
      this.mHandler.removeMessages(1);
      Object var6 = this.mLock;
      synchronized(var6){}

      Throwable var10000;
      boolean var10001;
      label434: {
         int var4;
         int var5;
         ArrayList var7;
         try {
            this.zaor = true;
            var7 = new ArrayList(this.zaom);
            var5 = this.zaoq.get();
            ArrayList var8 = (ArrayList)var7;
            var4 = var7.size();
         } catch (Throwable var50) {
            var10000 = var50;
            var10001 = false;
            break label434;
         }

         int var2 = 0;

         while(var2 < var4) {
            Object var52;
            try {
               var52 = var7.get(var2);
            } catch (Throwable var47) {
               var10000 = var47;
               var10001 = false;
               break label434;
            }

            int var3 = var2 + 1;

            GoogleApiClient.ConnectionCallbacks var53;
            try {
               var53 = (GoogleApiClient.ConnectionCallbacks)var52;
               if (!this.zaop || this.zaoq.get() != var5) {
                  break;
               }
            } catch (Throwable var49) {
               var10000 = var49;
               var10001 = false;
               break label434;
            }

            var2 = var3;

            try {
               if (!this.zaom.contains(var53)) {
                  continue;
               }

               var53.onConnectionSuspended(var1);
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label434;
            }

            var2 = var3;
         }

         label407:
         try {
            this.zaon.clear();
            this.zaor = false;
            return;
         } catch (Throwable var46) {
            var10000 = var46;
            var10001 = false;
            break label407;
         }
      }

      while(true) {
         Throwable var51 = var10000;

         try {
            throw var51;
         } catch (Throwable var45) {
            var10000 = var45;
            var10001 = false;
            continue;
         }
      }
   }

   public final void registerConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.mLock;
      synchronized(var3){}

      label229: {
         Throwable var10000;
         boolean var10001;
         label230: {
            label222: {
               try {
                  if (this.zaom.contains(var1)) {
                     String var4 = String.valueOf(var1);
                     int var2 = String.valueOf(var4).length();
                     StringBuilder var5 = new StringBuilder(var2 + 62);
                     var5.append("registerConnectionCallbacks(): listener ");
                     var5.append(var4);
                     var5.append(" is already registered");
                     Log.w("GmsClientEvents", var5.toString());
                     break label222;
                  }
               } catch (Throwable var25) {
                  var10000 = var25;
                  var10001 = false;
                  break label230;
               }

               try {
                  this.zaom.add(var1);
               } catch (Throwable var24) {
                  var10000 = var24;
                  var10001 = false;
                  break label230;
               }
            }

            label213:
            try {
               break label229;
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label213;
            }
         }

         while(true) {
            Throwable var26 = var10000;

            try {
               throw var26;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               continue;
            }
         }
      }

      if (this.zaol.isConnected()) {
         Handler var27 = this.mHandler;
         var27.sendMessage(var27.obtainMessage(1, var1));
      }

   }

   public final void registerConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label195: {
         label189: {
            try {
               if (this.zaoo.contains(var1)) {
                  String var25 = String.valueOf(var1);
                  int var2 = String.valueOf(var25).length();
                  StringBuilder var4 = new StringBuilder(var2 + 67);
                  var4.append("registerConnectionFailedListener(): listener ");
                  var4.append(var25);
                  var4.append(" is already registered");
                  Log.w("GmsClientEvents", var4.toString());
                  break label189;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label195;
            }

            try {
               this.zaoo.add(var1);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label195;
            }
         }

         label180:
         try {
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label180;
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public final void unregisterConnectionCallbacks(GoogleApiClient.ConnectionCallbacks var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label200: {
         label204: {
            try {
               if (!this.zaom.remove(var1)) {
                  String var4 = String.valueOf(var1);
                  int var2 = String.valueOf(var4).length();
                  StringBuilder var25 = new StringBuilder(var2 + 52);
                  var25.append("unregisterConnectionCallbacks(): listener ");
                  var25.append(var4);
                  var25.append(" not found");
                  Log.w("GmsClientEvents", var25.toString());
                  break label204;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label200;
            }

            try {
               if (this.zaor) {
                  this.zaon.add(var1);
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label200;
            }
         }

         label190:
         try {
            return;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label190;
         }
      }

      while(true) {
         Throwable var26 = var10000;

         try {
            throw var26;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public final void unregisterConnectionFailedListener(GoogleApiClient.OnConnectionFailedListener var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.mLock;
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label122: {
         try {
            if (!this.zaoo.remove(var1)) {
               String var17 = String.valueOf(var1);
               int var2 = String.valueOf(var17).length();
               StringBuilder var4 = new StringBuilder(var2 + 57);
               var4.append("unregisterConnectionFailedListener(): listener ");
               var4.append(var17);
               var4.append(" not found");
               Log.w("GmsClientEvents", var4.toString());
            }
         } catch (Throwable var16) {
            var10000 = var16;
            var10001 = false;
            break label122;
         }

         label119:
         try {
            return;
         } catch (Throwable var15) {
            var10000 = var15;
            var10001 = false;
            break label119;
         }
      }

      while(true) {
         Throwable var18 = var10000;

         try {
            throw var18;
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            continue;
         }
      }
   }

   public interface GmsClientEventState {
      Bundle getConnectionHint();

      boolean isConnected();
   }
}
