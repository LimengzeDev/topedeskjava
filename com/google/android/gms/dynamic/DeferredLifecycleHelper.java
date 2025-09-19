package com.google.android.gms.dynamic;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.google.android.gms.common.GoogleApiAvailability;
import com.google.android.gms.common.internal.ConnectionErrorMessages;
import java.util.LinkedList;

public abstract class DeferredLifecycleHelper<T extends LifecycleDelegate> {
   private T zarf;
   private Bundle zarg;
   private LinkedList<zaa> zarh;
   private final OnDelegateCreatedListener<T> zari = new com.google.android.gms.dynamic.zaa(this);

   public static void showGooglePlayUnavailableMessage(FrameLayout var0) {
      GoogleApiAvailability var6 = GoogleApiAvailability.getInstance();
      Context var2 = var0.getContext();
      int var1 = var6.isGooglePlayServicesAvailable(var2);
      String var5 = ConnectionErrorMessages.getErrorMessage(var2, var1);
      String var3 = ConnectionErrorMessages.getErrorDialogButtonMessage(var2, var1);
      LinearLayout var4 = new LinearLayout(var0.getContext());
      var4.setOrientation(1);
      var4.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
      var0.addView(var4);
      TextView var7 = new TextView(var0.getContext());
      var7.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
      var7.setText(var5);
      var4.addView(var7);
      Intent var9 = var6.getErrorResolutionIntent(var2, var1, (String)null);
      if (var9 != null) {
         Button var8 = new Button(var2);
         var8.setId(16908313);
         var8.setLayoutParams(new FrameLayout.LayoutParams(-2, -2));
         var8.setText(var3);
         var4.addView(var8);
         var8.setOnClickListener(new zae(var2, var9));
      }

   }

   // $FF: synthetic method
   static Bundle zaa(DeferredLifecycleHelper var0, Bundle var1) {
      var0.zarg = null;
      return null;
   }

   // $FF: synthetic method
   static LifecycleDelegate zaa(DeferredLifecycleHelper var0, LifecycleDelegate var1) {
      var0.zarf = var1;
      return var1;
   }

   // $FF: synthetic method
   static LinkedList zaa(DeferredLifecycleHelper var0) {
      return var0.zarh;
   }

   private final void zaa(Bundle var1, zaa var2) {
      LifecycleDelegate var3 = this.zarf;
      if (var3 != null) {
         var2.zaa(var3);
      } else {
         if (this.zarh == null) {
            this.zarh = new LinkedList();
         }

         this.zarh.add(var2);
         if (var1 != null) {
            Bundle var4 = this.zarg;
            if (var4 == null) {
               this.zarg = (Bundle)var1.clone();
            } else {
               var4.putAll(var1);
            }
         }

         this.createDelegate(this.zari);
      }
   }

   // $FF: synthetic method
   static LifecycleDelegate zab(DeferredLifecycleHelper var0) {
      return var0.zarf;
   }

   private final void zal(int var1) {
      while(!this.zarh.isEmpty() && ((zaa)this.zarh.getLast()).getState() >= var1) {
         this.zarh.removeLast();
      }

   }

   protected abstract void createDelegate(OnDelegateCreatedListener<T> var1);

   public T getDelegate() {
      return this.zarf;
   }

   protected void handleGooglePlayUnavailable(FrameLayout var1) {
      showGooglePlayUnavailableMessage(var1);
   }

   public void onCreate(Bundle var1) {
      this.zaa((Bundle)var1, (zaa)(new zac(this, var1)));
   }

   public View onCreateView(LayoutInflater var1, ViewGroup var2, Bundle var3) {
      FrameLayout var4 = new FrameLayout(var1.getContext());
      this.zaa((Bundle)var3, (zaa)(new zad(this, var4, var1, var2, var3)));
      if (this.zarf == null) {
         this.handleGooglePlayUnavailable(var4);
      }

      return var4;
   }

   public void onDestroy() {
      LifecycleDelegate var1 = this.zarf;
      if (var1 != null) {
         var1.onDestroy();
      } else {
         this.zal(1);
      }
   }

   public void onDestroyView() {
      LifecycleDelegate var1 = this.zarf;
      if (var1 != null) {
         var1.onDestroyView();
      } else {
         this.zal(2);
      }
   }

   public void onInflate(Activity var1, Bundle var2, Bundle var3) {
      this.zaa((Bundle)var3, (zaa)(new zab(this, var1, var2, var3)));
   }

   public void onLowMemory() {
      LifecycleDelegate var1 = this.zarf;
      if (var1 != null) {
         var1.onLowMemory();
      }

   }

   public void onPause() {
      LifecycleDelegate var1 = this.zarf;
      if (var1 != null) {
         var1.onPause();
      } else {
         this.zal(5);
      }
   }

   public void onResume() {
      this.zaa((Bundle)null, (zaa)(new zag(this)));
   }

   public void onSaveInstanceState(Bundle var1) {
      LifecycleDelegate var2 = this.zarf;
      if (var2 != null) {
         var2.onSaveInstanceState(var1);
      } else {
         Bundle var3 = this.zarg;
         if (var3 != null) {
            var1.putAll(var3);
         }

      }
   }

   public void onStart() {
      this.zaa((Bundle)null, (zaa)(new zaf(this)));
   }

   public void onStop() {
      LifecycleDelegate var1 = this.zarf;
      if (var1 != null) {
         var1.onStop();
      } else {
         this.zal(4);
      }
   }

   private interface zaa {
      int getState();

      void zaa(LifecycleDelegate var1);
   }
}
