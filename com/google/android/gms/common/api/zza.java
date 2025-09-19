package com.google.android.gms.common.api;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zza implements Parcelable.Creator<Scope> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      int var2 = 0;
      String var6 = null;

      while(var1.dataPosition() < var3) {
         int var4 = SafeParcelReader.readHeader(var1);
         int var5 = SafeParcelReader.getFieldId(var4);
         if (var5 != 1) {
            if (var5 != 2) {
               SafeParcelReader.skipUnknownField(var1, var4);
            } else {
               var6 = SafeParcelReader.createString(var1, var4);
            }
         } else {
            var2 = SafeParcelReader.readInt(var1, var4);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new Scope(var2, var6);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new Scope[var1];
   }
}
