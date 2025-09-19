package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zad implements Parcelable.Creator<StringToIntConverter.zaa> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var4 = SafeParcelReader.validateObjectHeader(var1);
      int var3 = 0;
      String var7 = null;
      int var2 = 0;

      while(var1.dataPosition() < var4) {
         int var6 = SafeParcelReader.readHeader(var1);
         int var5 = SafeParcelReader.getFieldId(var6);
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  SafeParcelReader.skipUnknownField(var1, var6);
               } else {
                  var2 = SafeParcelReader.readInt(var1, var6);
               }
            } else {
               var7 = SafeParcelReader.createString(var1, var6);
            }
         } else {
            var3 = SafeParcelReader.readInt(var1, var6);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var4);
      return new StringToIntConverter.zaa(var3, var7, var2);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new StringToIntConverter.zaa[var1];
   }
}
