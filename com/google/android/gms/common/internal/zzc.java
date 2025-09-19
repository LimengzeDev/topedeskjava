package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zzc implements Parcelable.Creator<zzb> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      Bundle var6 = null;
      Feature[] var5 = null;

      while(var1.dataPosition() < var3) {
         int var2 = SafeParcelReader.readHeader(var1);
         int var4 = SafeParcelReader.getFieldId(var2);
         if (var4 != 1) {
            if (var4 != 2) {
               SafeParcelReader.skipUnknownField(var1, var2);
            } else {
               var5 = (Feature[])SafeParcelReader.createTypedArray(var1, var2, Feature.CREATOR);
            }
         } else {
            var6 = SafeParcelReader.createBundle(var1, var2);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new zzb(var6, var5);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new zzb[var1];
   }
}
