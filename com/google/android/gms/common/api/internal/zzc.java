package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.os.Looper;
import androidx.collection.ArrayMap;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.google.android.gms.internal.common.zze;
import java.io.FileDescriptor;
import java.io.PrintWriter;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.Map;
import java.util.WeakHashMap;

public final class zzc extends Fragment implements LifecycleFragment {
   private static WeakHashMap<FragmentActivity, WeakReference<zzc>> zzbe = new WeakHashMap();
   private Map<String, LifecycleCallback> zzbf = new ArrayMap();
   private int zzbg = 0;
   private Bundle zzbh;

   // $FF: synthetic method
   static int zza(zzc var0) {
      return var0.zzbg;
   }

   public static zzc zza(FragmentActivity var0) {
      WeakReference var1 = (WeakReference)zzbe.get(var0);
      zzc var4;
      if (var1 != null) {
         var4 = (zzc)var1.get();
         if (var4 != null) {
            return var4;
         }
      }

      zzc var2;
      try {
         var2 = (zzc)var0.getSupportFragmentManager().findFragmentByTag("SupportLifecycleFragmentImpl");
      } catch (ClassCastException var3) {
         throw new IllegalStateException("Fragment with tag SupportLifecycleFragmentImpl is not a SupportLifecycleFragmentImpl", var3);
      }

      label20: {
         if (var2 != null) {
            var4 = var2;
            if (!var2.isRemoving()) {
               break label20;
            }
         }

         var4 = new zzc();
         var0.getSupportFragmentManager().beginTransaction().add(var4, "SupportLifecycleFragmentImpl").commitAllowingStateLoss();
      }

      zzbe.put(var0, new WeakReference(var4));
      return var4;
   }

   // $FF: synthetic method
   static Bundle zzb(zzc var0) {
      return var0.zzbh;
   }

   public final void addCallback(String var1, LifecycleCallback var2) {
      if (!this.zzbf.containsKey(var1)) {
         this.zzbf.put(var1, var2);
         if (this.zzbg > 0) {
            (new zze(Looper.getMainLooper())).post(new zzd(this, var2, var1));
         }

      } else {
         StringBuilder var3 = new StringBuilder(String.valueOf(var1).length() + 59);
         var3.append("LifecycleCallback with tag ");
         var3.append(var1);
         var3.append(" already added to this fragment.");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public final void dump(String var1, FileDescriptor var2, PrintWriter var3, String[] var4) {
      super.dump(var1, var2, var3, var4);
      Iterator var5 = this.zzbf.values().iterator();

      while(var5.hasNext()) {
         ((LifecycleCallback)var5.next()).dump(var1, var2, var3, var4);
      }

   }

   public final <T extends LifecycleCallback> T getCallbackOrNull(String var1, Class<T> var2) {
      return (LifecycleCallback)var2.cast(this.zzbf.get(var1));
   }

   // $FF: synthetic method
   public final Activity getLifecycleActivity() {
      return this.getActivity();
   }

   public final boolean isCreated() {
      return this.zzbg > 0;
   }

   public final boolean isStarted() {
      return this.zzbg >= 2;
   }

   public final void onActivityResult(int var1, int var2, Intent var3) {
      super.onActivityResult(var1, var2, var3);
      Iterator var4 = this.zzbf.values().iterator();

      while(var4.hasNext()) {
         ((LifecycleCallback)var4.next()).onActivityResult(var1, var2, var3);
      }

   }

   public final void onCreate(Bundle var1) {
      super.onCreate(var1);
      this.zzbg = 1;
      this.zzbh = var1;

      LifecycleCallback var3;
      Bundle var5;
      for(Iterator var4 = this.zzbf.entrySet().iterator(); var4.hasNext(); var3.onCreate(var5)) {
         Map.Entry var2 = (Map.Entry)var4.next();
         var3 = (LifecycleCallback)var2.getValue();
         if (var1 != null) {
            var5 = var1.getBundle((String)var2.getKey());
         } else {
            var5 = null;
         }
      }

   }

   public final void onDestroy() {
      super.onDestroy();
      this.zzbg = 5;
      Iterator var1 = this.zzbf.values().iterator();

      while(var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onDestroy();
      }

   }

   public final void onResume() {
      super.onResume();
      this.zzbg = 3;
      Iterator var1 = this.zzbf.values().iterator();

      while(var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onResume();
      }

   }

   public final void onSaveInstanceState(Bundle var1) {
      super.onSaveInstanceState(var1);
      if (var1 != null) {
         Iterator var2 = this.zzbf.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            Bundle var4 = new Bundle();
            ((LifecycleCallback)var3.getValue()).onSaveInstanceState(var4);
            var1.putBundle((String)var3.getKey(), var4);
         }

      }
   }

   public final void onStart() {
      super.onStart();
      this.zzbg = 2;
      Iterator var1 = this.zzbf.values().iterator();

      while(var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onStart();
      }

   }

   public final void onStop() {
      super.onStop();
      this.zzbg = 4;
      Iterator var1 = this.zzbf.values().iterator();

      while(var1.hasNext()) {
         ((LifecycleCallback)var1.next()).onStop();
      }

   }
}
