package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zap implements Parcelable.Creator<SafeParcelResponse> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      Parcel var7 = null;
      zak var6 = null;
      int var2 = 0;

      while(var1.dataPosition() < var3) {
         int var5 = SafeParcelReader.readHeader(var1);
         int var4 = SafeParcelReader.getFieldId(var5);
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  SafeParcelReader.skipUnknownField(var1, var5);
               } else {
                  var6 = (zak)SafeParcelReader.createParcelable(var1, var5, zak.CREATOR);
               }
            } else {
               var7 = SafeParcelReader.createParcel(var1, var5);
            }
         } else {
            var2 = SafeParcelReader.readInt(var1, var5);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new SafeParcelResponse(var2, var7, var6);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new SafeParcelResponse[var1];
   }
}
