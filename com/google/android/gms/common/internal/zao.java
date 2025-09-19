package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zao implements Parcelable.Creator<SignInButtonConfig> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var5 = SafeParcelReader.validateObjectHeader(var1);
      int var4 = 0;
      Scope[] var8 = null;
      int var3 = 0;
      int var2 = 0;

      while(var1.dataPosition() < var5) {
         int var7 = SafeParcelReader.readHeader(var1);
         int var6 = SafeParcelReader.getFieldId(var7);
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  if (var6 != 4) {
                     SafeParcelReader.skipUnknownField(var1, var7);
                  } else {
                     var8 = (Scope[])SafeParcelReader.createTypedArray(var1, var7, Scope.CREATOR);
                  }
               } else {
                  var2 = SafeParcelReader.readInt(var1, var7);
               }
            } else {
               var3 = SafeParcelReader.readInt(var1, var7);
            }
         } else {
            var4 = SafeParcelReader.readInt(var1, var7);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var5);
      return new SignInButtonConfig(var4, var3, var2, var8);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new SignInButtonConfig[var1];
   }
}
