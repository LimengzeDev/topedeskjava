package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zan implements Parcelable.Creator<ResolveAccountResponse> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var3 = SafeParcelReader.validateObjectHeader(var1);
      IBinder var9 = null;
      ConnectionResult var8 = null;
      int var2 = 0;
      boolean var7 = false;
      boolean var6 = false;

      while(var1.dataPosition() < var3) {
         int var4 = SafeParcelReader.readHeader(var1);
         int var5 = SafeParcelReader.getFieldId(var4);
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  if (var5 != 4) {
                     if (var5 != 5) {
                        SafeParcelReader.skipUnknownField(var1, var4);
                     } else {
                        var6 = SafeParcelReader.readBoolean(var1, var4);
                     }
                  } else {
                     var7 = SafeParcelReader.readBoolean(var1, var4);
                  }
               } else {
                  var8 = (ConnectionResult)SafeParcelReader.createParcelable(var1, var4, ConnectionResult.CREATOR);
               }
            } else {
               var9 = SafeParcelReader.readIBinder(var1, var4);
            }
         } else {
            var2 = SafeParcelReader.readInt(var1, var4);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var3);
      return new ResolveAccountResponse(var2, var9, var8, var7, var6);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new ResolveAccountResponse[var1];
   }
}
