package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.dynamic.IObjectWrapper;

public abstract class zzj extends com.google.android.gms.internal.common.zzb implements zzi {
   public zzj() {
      super("com.google.android.gms.common.internal.ICertData");
   }

   public static zzi zzb(IBinder var0) {
      if (var0 == null) {
         return null;
      } else {
         IInterface var1 = var0.queryLocalInterface("com.google.android.gms.common.internal.ICertData");
         return (zzi)(var1 instanceof zzi ? (zzi)var1 : new zzk(var0));
      }
   }

   protected final boolean zza(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      if (var1 != 1) {
         if (var1 != 2) {
            return false;
         }

         var1 = this.zzc();
         var3.writeNoException();
         var3.writeInt(var1);
      } else {
         IObjectWrapper var5 = this.zzb();
         var3.writeNoException();
         com.google.android.gms.internal.common.zzc.zza(var3, (IInterface)var5);
      }

      return true;
   }
}
