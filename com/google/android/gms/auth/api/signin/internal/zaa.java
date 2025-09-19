package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zaa implements Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var4 = SafeParcelReader.validateObjectHeader(var1);
      int var3 = 0;
      Bundle var7 = null;
      int var2 = 0;

      while(var1.dataPosition() < var4) {
         int var5 = SafeParcelReader.readHeader(var1);
         int var6 = SafeParcelReader.getFieldId(var5);
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  SafeParcelReader.skipUnknownField(var1, var5);
               } else {
                  var7 = SafeParcelReader.createBundle(var1, var5);
               }
            } else {
               var2 = SafeParcelReader.readInt(var1, var5);
            }
         } else {
            var3 = SafeParcelReader.readInt(var1, var5);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var4);
      return new GoogleSignInOptionsExtensionParcelable(var3, var2, var7);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new GoogleSignInOptionsExtensionParcelable[var1];
   }
}
