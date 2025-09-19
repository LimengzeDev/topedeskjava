package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;
import android.os.Message;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

final class zzf implements ServiceConnection {
   private ComponentName mComponentName;
   private int mState;
   private IBinder zzcz;
   private final Set<ServiceConnection> zzdz;
   private boolean zzea;
   private final GmsClientSupervisor.zza zzeb;
   private final zze zzec;

   public zzf(zze var1, GmsClientSupervisor.zza var2) {
      this.zzec = var1;
      this.zzeb = var2;
      this.zzdz = new HashSet();
      this.mState = 2;
   }

   public final IBinder getBinder() {
      return this.zzcz;
   }

   public final ComponentName getComponentName() {
      return this.mComponentName;
   }

   public final int getState() {
      return this.mState;
   }

   public final boolean isBound() {
      return this.zzea;
   }

   public final void onServiceConnected(ComponentName var1, IBinder var2) {
      HashMap var3 = zze.zza(this.zzec);
      synchronized(var3){}

      Throwable var10000;
      boolean var10001;
      label198: {
         Iterator var4;
         try {
            zze.zzb(this.zzec).removeMessages(1, this.zzeb);
            this.zzcz = var2;
            this.mComponentName = var1;
            var4 = this.zzdz.iterator();
         } catch (Throwable var23) {
            var10000 = var23;
            var10001 = false;
            break label198;
         }

         while(true) {
            try {
               if (var4.hasNext()) {
                  ((ServiceConnection)var4.next()).onServiceConnected(var1, var2);
                  continue;
               }
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break;
            }

            try {
               this.mState = 1;
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break;
            }
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public final void onServiceDisconnected(ComponentName var1) {
      HashMap var2 = zze.zza(this.zzec);
      synchronized(var2){}

      Throwable var10000;
      boolean var10001;
      label198: {
         Iterator var3;
         try {
            zze.zzb(this.zzec).removeMessages(1, this.zzeb);
            this.zzcz = null;
            this.mComponentName = var1;
            var3 = this.zzdz.iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label198;
         }

         while(true) {
            try {
               if (var3.hasNext()) {
                  ((ServiceConnection)var3.next()).onServiceDisconnected(var1);
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break;
            }

            try {
               this.mState = 2;
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break;
            }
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

   public final void zza(ServiceConnection var1, String var2) {
      zze.zzd(this.zzec);
      zze.zzc(this.zzec);
      this.zzeb.zzb(zze.zzc(this.zzec));
      this.zzdz.add(var1);
   }

   public final boolean zza(ServiceConnection var1) {
      return this.zzdz.contains(var1);
   }

   public final void zzb(ServiceConnection var1, String var2) {
      zze.zzd(this.zzec);
      zze.zzc(this.zzec);
      this.zzdz.remove(var1);
   }

   public final void zze(String var1) {
      this.mState = 3;
      boolean var2 = zze.zzd(this.zzec).zza(zze.zzc(this.zzec), var1, this.zzeb.zzb(zze.zzc(this.zzec)), this, this.zzeb.zzq());
      this.zzea = var2;
      if (var2) {
         Message var4 = zze.zzb(this.zzec).obtainMessage(1, this.zzeb);
         zze.zzb(this.zzec).sendMessageDelayed(var4, zze.zze(this.zzec));
      } else {
         this.mState = 2;

         try {
            zze.zzd(this.zzec).unbindService(zze.zzc(this.zzec), this);
         } catch (IllegalArgumentException var3) {
         }

      }
   }

   public final void zzf(String var1) {
      zze.zzb(this.zzec).removeMessages(1, this.zzeb);
      zze.zzd(this.zzec).unbindService(zze.zzc(this.zzec), this);
      this.zzea = false;
      this.mState = 2;
   }

   public final boolean zzr() {
      return this.zzdz.isEmpty();
   }
}
