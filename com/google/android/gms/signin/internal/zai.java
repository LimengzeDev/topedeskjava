package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zai implements Parcelable.Creator<zah> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      int var2 = 0;
      ResolveAccountRequest var6 = null;

      while(var1.dataPosition() < var3) {
         int var5 = SafeParcelReader.readHeader(var1);
         int var4 = SafeParcelReader.getFieldId(var5);
         if (var4 != 1) {
            if (var4 != 2) {
               SafeParcelReader.skipUnknownField(var1, var5);
            } else {
               var6 = (ResolveAccountRequest)SafeParcelReader.createParcelable(var1, var5, ResolveAccountRequest.CREATOR);
            }
         } else {
            var2 = SafeParcelReader.readInt(var1, var5);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new zah(var2, var6);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new zah[var1];
   }
}
