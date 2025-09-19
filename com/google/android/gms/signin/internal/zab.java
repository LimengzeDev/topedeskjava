package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zab implements Parcelable.Creator<zaa> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var4 = SafeParcelReader.validateObjectHeader(var1);
      int var3 = 0;
      Intent var7 = null;
      int var2 = 0;

      while(var1.dataPosition() < var4) {
         int var6 = SafeParcelReader.readHeader(var1);
         int var5 = SafeParcelReader.getFieldId(var6);
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  SafeParcelReader.skipUnknownField(var1, var6);
               } else {
                  var7 = (Intent)SafeParcelReader.createParcelable(var1, var6, Intent.CREATOR);
               }
            } else {
               var2 = SafeParcelReader.readInt(var1, var6);
            }
         } else {
            var3 = SafeParcelReader.readInt(var1, var6);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var4);
      return new zaa(var3, var2, var7);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new zaa[var1];
   }
}
