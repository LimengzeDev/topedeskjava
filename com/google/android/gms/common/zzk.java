package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.util.Log;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.dynamic.IObjectWrapper;
import com.google.android.gms.dynamic.ObjectWrapper;
import javax.annotation.Nullable;

public final class zzk extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zzk> CREATOR = new zzl();
   private final boolean zzaa;
   private final boolean zzab;
   private final String zzy;
   @Nullable
   private final zze zzz;

   zzk(String var1, @Nullable IBinder var2, boolean var3, boolean var4) {
      this.zzy = var1;
      this.zzz = zza(var2);
      this.zzaa = var3;
      this.zzab = var4;
   }

   zzk(String var1, @Nullable zze var2, boolean var3, boolean var4) {
      this.zzy = var1;
      this.zzz = var2;
      this.zzaa = var3;
      this.zzab = var4;
   }

   @Nullable
   private static zze zza(@Nullable IBinder var0) {
      Object var1 = null;
      if (var0 == null) {
         return null;
      } else {
         IObjectWrapper var3;
         try {
            var3 = com.google.android.gms.common.internal.zzj.zzb(var0).zzb();
         } catch (RemoteException var2) {
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate", var2);
            return null;
         }

         byte[] var4;
         if (var3 == null) {
            var4 = null;
         } else {
            var4 = (byte[])ObjectWrapper.unwrap(var3);
         }

         zzf var5;
         if (var4 != null) {
            var5 = new zzf(var4);
         } else {
            Log.e("GoogleCertificatesQuery", "Could not unwrap certificate");
            var5 = (zzf)var1;
         }

         return var5;
      }
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeString(var1, 1, this.zzy, false);
      zze var3 = this.zzz;
      IBinder var4;
      if (var3 == null) {
         Log.w("GoogleCertificatesQuery", "certificate binder is null");
         var4 = null;
      } else {
         var4 = var3.asBinder();
      }

      SafeParcelWriter.writeIBinder(var1, 2, var4, false);
      SafeParcelWriter.writeBoolean(var1, 3, this.zzaa);
      SafeParcelWriter.writeBoolean(var1, 4, this.zzab);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
