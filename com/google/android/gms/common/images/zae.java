package com.google.android.gms.common.images;

import android.net.Uri;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zae implements Parcelable.Creator<WebImage> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var5 = SafeParcelReader.validateObjectHeader(var1);
      int var4 = 0;
      Uri var8 = null;
      int var3 = 0;
      int var2 = 0;

      while(var1.dataPosition() < var5) {
         int var6 = SafeParcelReader.readHeader(var1);
         int var7 = SafeParcelReader.getFieldId(var6);
         if (var7 != 1) {
            if (var7 != 2) {
               if (var7 != 3) {
                  if (var7 != 4) {
                     SafeParcelReader.skipUnknownField(var1, var6);
                  } else {
                     var2 = SafeParcelReader.readInt(var1, var6);
                  }
               } else {
                  var3 = SafeParcelReader.readInt(var1, var6);
               }
            } else {
               var8 = (Uri)SafeParcelReader.createParcelable(var1, var6, Uri.CREATOR);
            }
         } else {
            var4 = SafeParcelReader.readInt(var1, var6);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var5);
      return new WebImage(var4, var8, var3, var2);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new WebImage[var1];
   }
}
