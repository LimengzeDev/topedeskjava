package com.google.android.gms.common;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zzl implements Parcelable.Creator<zzk> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      boolean var6 = false;
      String var8 = null;
      IBinder var7 = null;
      boolean var5 = false;

      while(var1.dataPosition() < var3) {
         int var2 = SafeParcelReader.readHeader(var1);
         int var4 = SafeParcelReader.getFieldId(var2);
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 != 3) {
                  if (var4 != 4) {
                     SafeParcelReader.skipUnknownField(var1, var2);
                  } else {
                     var5 = SafeParcelReader.readBoolean(var1, var2);
                  }
               } else {
                  var6 = SafeParcelReader.readBoolean(var1, var2);
               }
            } else {
               var7 = SafeParcelReader.readIBinder(var1, var2);
            }
         } else {
            var8 = SafeParcelReader.createString(var1, var2);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new zzk(var8, var7, var6, var5);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new zzk[var1];
   }
}
