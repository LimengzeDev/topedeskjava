package com.google.android.gms.common.api.internal;

import android.util.Log;
import android.util.SparseArray;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.internal.Preconditions;
import java.io.FileDescriptor;
import java.io.PrintWriter;

public class zaj extends zal {
   private final SparseArray<zaa> zacw = new SparseArray();

   private zaj(LifecycleFragment var1) {
      super(var1);
      this.mLifecycleFragment.addCallback("AutoManageHelper", this);
   }

   public static zaj zaa(LifecycleActivity var0) {
      LifecycleFragment var1 = getFragment(var0);
      zaj var2 = (zaj)var1.getCallbackOrNull("AutoManageHelper", zaj.class);
      return var2 != null ? var2 : new zaj(var1);
   }

   private final zaa zab(int var1) {
      if (this.zacw.size() <= var1) {
         return null;
      } else {
         SparseArray var2 = this.zacw;
         return (zaa)var2.get(var2.keyAt(var1));
      }
   }

   public void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      for(int var5 = 0; var5 < this.zacw.size(); ++var5) {
         zaa var6 = this.zab(var5);
         if (var6 != null) {
            var3.append(var1).append("GoogleApiClient #").print(var6.zacx);
            var3.println(":");
            var6.zacy.dump(String.valueOf(var1).concat("  "), var2, var3, var4);
         }
      }

   }

   public void onStart() {
      super.onStart();
      boolean var2 = this.mStarted;
      String var3 = String.valueOf(this.zacw);
      StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 14);
      var4.append("onStart ");
      var4.append(var2);
      var4.append(" ");
      var4.append(var3);
      Log.d("AutoManageHelper", var4.toString());
      if (this.zadf.get() == null) {
         for(int var1 = 0; var1 < this.zacw.size(); ++var1) {
            zaa var5 = this.zab(var1);
            if (var5 != null) {
               var5.zacy.connect();
            }
         }
      }

   }

   public void onStop() {
      super.onStop();

      for(int var1 = 0; var1 < this.zacw.size(); ++var1) {
         zaa var2 = this.zab(var1);
         if (var2 != null) {
            var2.zacy.disconnect();
         }
      }

   }

   public final void zaa(int var1) {
      zaa var2 = (zaa)this.zacw.get(var1);
      this.zacw.remove(var1);
      if (var2 != null) {
         var2.zacy.unregisterConnectionFailedListener(var2);
         var2.zacy.disconnect();
      }

   }

   public final void zaa(int var1, GoogleApiClient var2, GoogleApiClient.OnConnectionFailedListener var3) {
      Preconditions.checkNotNull(var2, "GoogleApiClient instance cannot be null");
      boolean var4;
      if (this.zacw.indexOfKey(var1) < 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      StringBuilder var5 = new StringBuilder(54);
      var5.append("Already managing a GoogleApiClient with id ");
      var5.append(var1);
      Preconditions.checkState(var4, var5.toString());
      zam var10 = (zam)this.zadf.get();
      var4 = this.mStarted;
      String var7 = String.valueOf(var10);
      StringBuilder var6 = new StringBuilder(String.valueOf(var7).length() + 49);
      var6.append("starting AutoManage for client ");
      var6.append(var1);
      var6.append(" ");
      var6.append(var4);
      var6.append(" ");
      var6.append(var7);
      Log.d("AutoManageHelper", var6.toString());
      zaa var8 = new zaa(this, var1, var2, var3);
      this.zacw.put(var1, var8);
      if (this.mStarted && var10 == null) {
         String var9 = String.valueOf(var2);
         var5 = new StringBuilder(String.valueOf(var9).length() + 11);
         var5.append("connecting ");
         var5.append(var9);
         Log.d("AutoManageHelper", var5.toString());
         var2.connect();
      }

   }

   protected final void zaa(ConnectionResult var1, int var2) {
      Log.w("AutoManageHelper", "Unresolved error while connecting client. Stopping auto-manage.");
      if (var2 < 0) {
         Log.wtf("AutoManageHelper", "AutoManageLifecycleHelper received onErrorResolutionFailed callback but no failing client ID is set", new Exception());
      } else {
         zaa var3 = (zaa)this.zacw.get(var2);
         if (var3 != null) {
            this.zaa(var2);
            GoogleApiClient.OnConnectionFailedListener var4 = var3.zacz;
            if (var4 != null) {
               var4.onConnectionFailed(var1);
            }
         }

      }
   }

   protected final void zao() {
      for(int var1 = 0; var1 < this.zacw.size(); ++var1) {
         zaa var2 = this.zab(var1);
         if (var2 != null) {
            var2.zacy.connect();
         }
      }

   }

   private final class zaa implements GoogleApiClient.OnConnectionFailedListener {
      public final int zacx;
      public final GoogleApiClient zacy;
      public final GoogleApiClient.OnConnectionFailedListener zacz;
      private final zaj zada;

      public zaa(zaj var1, int var2, GoogleApiClient var3, GoogleApiClient.OnConnectionFailedListener var4) {
         this.zada = var1;
         this.zacx = var2;
         this.zacy = var3;
         this.zacz = var4;
         var3.registerConnectionFailedListener(this);
      }

      public final void onConnectionFailed(ConnectionResult var1) {
         String var3 = String.valueOf(var1);
         StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 27);
         var2.append("beginFailureResolution for ");
         var2.append(var3);
         Log.d("AutoManageHelper", var2.toString());
         this.zada.zab(var1, this.zacx);
      }
   }
}
