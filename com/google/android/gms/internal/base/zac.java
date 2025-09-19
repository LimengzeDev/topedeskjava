package com.google.android.gms.internal.base;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;

public class zac {
   private static final ClassLoader zad = zac.class.getClassLoader();

   private zac() {
   }

   public static void writeBoolean(Parcel var0, boolean var1) {
      var0.writeInt(var1);
   }

   public static <T extends Parcelable> T zaa(Parcel var0, Parcelable.Creator<T> var1) {
      return var0.readInt() == 0 ? null : (Parcelable)var1.createFromParcel(var0);
   }

   public static void zaa(Parcel var0, IInterface var1) {
      if (var1 == null) {
         var0.writeStrongBinder((IBinder)null);
      } else {
         var0.writeStrongBinder(var1.asBinder());
      }
   }

   public static void zaa(Parcel var0, Parcelable var1) {
      if (var1 == null) {
         var0.writeInt(0);
      } else {
         var0.writeInt(1);
         var1.writeToParcel(var0, 0);
      }
   }
}
