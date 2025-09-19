package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zaj implements Parcelable.Creator<zam> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      String var7 = null;
      FastJsonResponse.Field var6 = null;
      int var2 = 0;

      while(var1.dataPosition() < var3) {
         int var4 = SafeParcelReader.readHeader(var1);
         int var5 = SafeParcelReader.getFieldId(var4);
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  SafeParcelReader.skipUnknownField(var1, var4);
               } else {
                  var6 = (FastJsonResponse.Field)SafeParcelReader.createParcelable(var1, var4, FastJsonResponse.Field.CREATOR);
               }
            } else {
               var7 = SafeParcelReader.createString(var1, var4);
            }
         } else {
            var2 = SafeParcelReader.readInt(var1, var4);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new zam(var2, var7, var6);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new zam[var1];
   }
}
