package com.google.android.gms.common.server.converter;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.server.response.FastJsonResponse;

public final class zaa extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zaa> CREATOR = new zab();
   private final int zalf;
   private final StringToIntConverter zapl;

   zaa(int var1, StringToIntConverter var2) {
      this.zalf = var1;
      this.zapl = var2;
   }

   private zaa(StringToIntConverter var1) {
      this.zalf = 1;
      this.zapl = var1;
   }

   public static zaa zaa(FastJsonResponse.FieldConverter<?, ?> var0) {
      if (var0 instanceof StringToIntConverter) {
         return new zaa((StringToIntConverter)var0);
      } else {
         throw new IllegalArgumentException("Unsupported safe parcelable field converter class.");
      }
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeParcelable(var1, 2, this.zapl, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final FastJsonResponse.FieldConverter<?, ?> zaci() {
      StringToIntConverter var1 = this.zapl;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("There was no converter wrapped in this ConverterWrapper.");
      }
   }
}
