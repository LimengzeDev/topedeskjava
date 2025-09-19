package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.ServiceConnection;

public abstract class GmsClientSupervisor {
   private static final Object zzdp = new Object();
   private static GmsClientSupervisor zzdq;

   public static GmsClientSupervisor getInstance(Context var0) {
      Object var1 = zzdp;
      synchronized(var1){}

      Throwable var10000;
      boolean var10001;
      label131: {
         try {
            if (zzdq == null) {
               zze var2 = new zze(var0.getApplicationContext());
               zzdq = var2;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            var10001 = false;
            break label131;
         }

         label128:
         try {
            return zzdq;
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

   public boolean bindService(ComponentName var1, ServiceConnection var2, String var3) {
      return this.zza(new zza(var1, 129), var2, var3);
   }

   public boolean bindService(String var1, ServiceConnection var2, String var3) {
      return this.zza(new zza(var1, 129), var2, var3);
   }

   public void unbindService(ComponentName var1, ServiceConnection var2, String var3) {
      this.zzb(new zza(var1, 129), var2, var3);
   }

   public void unbindService(String var1, ServiceConnection var2, String var3) {
      this.zzb(new zza(var1, 129), var2, var3);
   }

   public final void zza(String var1, String var2, int var3, ServiceConnection var4, String var5) {
      this.zzb(new zza(var1, var2, var3), var4, var5);
   }

   protected abstract boolean zza(zza var1, ServiceConnection var2, String var3);

   protected abstract void zzb(zza var1, ServiceConnection var2, String var3);

   protected static final class zza {
      private final ComponentName mComponentName;
      private final String zzdr;
      private final String zzds;
      private final int zzdt;

      public zza(ComponentName var1, int var2) {
         this.zzdr = null;
         this.zzds = null;
         this.mComponentName = (ComponentName)Preconditions.checkNotNull(var1);
         this.zzdt = 129;
      }

      public zza(String var1, int var2) {
         this.zzdr = Preconditions.checkNotEmpty(var1);
         this.zzds = "com.google.android.gms";
         this.mComponentName = null;
         this.zzdt = 129;
      }

      public zza(String var1, String var2, int var3) {
         this.zzdr = Preconditions.checkNotEmpty(var1);
         this.zzds = Preconditions.checkNotEmpty(var2);
         this.mComponentName = null;
         this.zzdt = var3;
      }

      public final boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof zza)) {
            return false;
         } else {
            zza var2 = (zza)var1;
            return Objects.equal(this.zzdr, var2.zzdr) && Objects.equal(this.zzds, var2.zzds) && Objects.equal(this.mComponentName, var2.mComponentName) && this.zzdt == var2.zzdt;
         }
      }

      public final ComponentName getComponentName() {
         return this.mComponentName;
      }

      public final String getPackage() {
         return this.zzds;
      }

      public final int hashCode() {
         return Objects.hashCode(this.zzdr, this.zzds, this.mComponentName, this.zzdt);
      }

      public final String toString() {
         String var2 = this.zzdr;
         String var1 = var2;
         if (var2 == null) {
            var1 = this.mComponentName.flattenToString();
         }

         return var1;
      }

      public final Intent zzb(Context var1) {
         Intent var2;
         if (this.zzdr != null) {
            var2 = (new Intent(this.zzdr)).setPackage(this.zzds);
         } else {
            var2 = (new Intent()).setComponent(this.mComponentName);
         }

         return var2;
      }

      public final int zzq() {
         return this.zzdt;
      }
   }
}
