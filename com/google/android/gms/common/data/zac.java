package com.google.android.gms.common.data;

import android.database.CursorWindow;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zac implements Parcelable.Creator<DataHolder> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var4 = SafeParcelReader.validateObjectHeader(var1);
      String[] var9 = null;
      CursorWindow[] var8 = null;
      Object var7 = var8;
      int var3 = 0;
      int var2 = 0;

      while(var1.dataPosition() < var4) {
         int var6 = SafeParcelReader.readHeader(var1);
         int var5 = SafeParcelReader.getFieldId(var6);
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  if (var5 != 4) {
                     if (var5 != 1000) {
                        SafeParcelReader.skipUnknownField(var1, var6);
                     } else {
                        var3 = SafeParcelReader.readInt(var1, var6);
                     }
                  } else {
                     var7 = SafeParcelReader.createBundle(var1, var6);
                  }
               } else {
                  var2 = SafeParcelReader.readInt(var1, var6);
               }
            } else {
               var8 = (CursorWindow[])SafeParcelReader.createTypedArray(var1, var6, CursorWindow.CREATOR);
            }
         } else {
            var9 = SafeParcelReader.createStringArray(var1, var6);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var4);
      DataHolder var10 = new DataHolder(var3, var9, var8, var2, (Bundle)var7);
      var10.zaca();
      return var10;
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new DataHolder[var1];
   }
}
