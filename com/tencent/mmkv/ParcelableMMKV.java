package com.tencent.mmkv;

import android.os.Parcel;
import android.os.ParcelFileDescriptor;
import android.os.Parcelable;
import java.io.IOException;

public final class ParcelableMMKV implements Parcelable {
   public static final Parcelable.Creator<ParcelableMMKV> CREATOR = new Parcelable.Creator<ParcelableMMKV>() {
      public ParcelableMMKV createFromParcel(Parcel var1) {
         String var2 = var1.readString();
         ParcelFileDescriptor var3 = (ParcelFileDescriptor)ParcelFileDescriptor.CREATOR.createFromParcel(var1);
         ParcelFileDescriptor var4 = (ParcelFileDescriptor)ParcelFileDescriptor.CREATOR.createFromParcel(var1);
         String var5 = var1.readString();
         return var3 != null && var4 != null ? new ParcelableMMKV(var2, var3.detachFd(), var4.detachFd(), var5) : null;
      }

      public ParcelableMMKV[] newArray(int var1) {
         return new ParcelableMMKV[var1];
      }
   };
   private int ashmemFD;
   private int ashmemMetaFD;
   private String cryptKey;
   private String mmapID;

   public ParcelableMMKV(MMKV var1) {
      this.ashmemFD = -1;
      this.ashmemMetaFD = -1;
      this.cryptKey = null;
      this.mmapID = var1.mmapID();
      this.ashmemFD = var1.ashmemFD();
      this.ashmemMetaFD = var1.ashmemMetaFD();
      this.cryptKey = var1.cryptKey();
   }

   private ParcelableMMKV(String var1, int var2, int var3, String var4) {
      this.ashmemFD = -1;
      this.ashmemMetaFD = -1;
      this.cryptKey = null;
      this.mmapID = var1;
      this.ashmemFD = var2;
      this.ashmemMetaFD = var3;
      this.cryptKey = var4;
   }

   // $FF: synthetic method
   ParcelableMMKV(String var1, int var2, int var3, String var4, Object var5) {
      this(var1, var2, var3, var4);
   }

   public int describeContents() {
      return 1;
   }

   public MMKV toMMKV() {
      int var2 = this.ashmemFD;
      if (var2 >= 0) {
         int var1 = this.ashmemMetaFD;
         if (var1 >= 0) {
            return MMKV.mmkvWithAshmemFD(this.mmapID, var2, var1, this.cryptKey);
         }
      }

      return null;
   }

   public void writeToParcel(Parcel var1, int var2) {
      IOException var10000;
      label33: {
         boolean var10001;
         ParcelFileDescriptor var3;
         ParcelFileDescriptor var4;
         try {
            var1.writeString(this.mmapID);
            var3 = ParcelFileDescriptor.fromFd(this.ashmemFD);
            var4 = ParcelFileDescriptor.fromFd(this.ashmemMetaFD);
         } catch (IOException var7) {
            var10000 = var7;
            var10001 = false;
            break label33;
         }

         var2 |= 1;

         String var9;
         try {
            var3.writeToParcel(var1, var2);
            var4.writeToParcel(var1, var2);
            var9 = this.cryptKey;
         } catch (IOException var6) {
            var10000 = var6;
            var10001 = false;
            break label33;
         }

         if (var9 == null) {
            return;
         }

         try {
            var1.writeString(var9);
            return;
         } catch (IOException var5) {
            var10000 = var5;
            var10001 = false;
         }
      }

      IOException var8 = var10000;
      var8.printStackTrace();
   }
}
