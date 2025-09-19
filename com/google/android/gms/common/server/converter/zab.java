package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zab implements Parcelable.Creator<zaa> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      int var2 = 0;
      StringToIntConverter var6 = null;

      while(var1.dataPosition() < var3) {
         int var5 = SafeParcelReader.readHeader(var1);
         int var4 = SafeParcelReader.getFieldId(var5);
         if (var4 != 1) {
            if (var4 != 2) {
               SafeParcelReader.skipUnknownField(var1, var5);
            } else {
               var6 = (StringToIntConverter)SafeParcelReader.createParcelable(var1, var5, StringToIntConverter.CREATOR);
            }
         } else {
            var2 = SafeParcelReader.readInt(var1, var5);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new zaa(var2, var6);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new zaa[var1];
   }
}
