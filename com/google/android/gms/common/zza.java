package com.google.android.gms.common;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zza implements Parcelable.Creator<ConnectionResult> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var4 = SafeParcelReader.validateObjectHeader(var1);
      PendingIntent var8 = null;
      String var7 = null;
      int var3 = 0;
      int var2 = 0;

      while(var1.dataPosition() < var4) {
         int var5 = SafeParcelReader.readHeader(var1);
         int var6 = SafeParcelReader.getFieldId(var5);
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  if (var6 != 4) {
                     SafeParcelReader.skipUnknownField(var1, var5);
                  } else {
                     var7 = SafeParcelReader.createString(var1, var5);
                  }
               } else {
                  var8 = (PendingIntent)SafeParcelReader.createParcelable(var1, var5, PendingIntent.CREATOR);
               }
            } else {
               var2 = SafeParcelReader.readInt(var1, var5);
            }
         } else {
            var3 = SafeParcelReader.readInt(var1, var5);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var4);
      return new ConnectionResult(var3, var2, var8, var7);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new ConnectionResult[var1];
   }
}
