package com.google.android.gms.common.server.response;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zam extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zam> CREATOR = new zaj();
   private final int versionCode;
   final String zaqz;
   final FastJsonResponse.Field<?, ?> zara;

   zam(int var1, String var2, FastJsonResponse.Field<?, ?> var3) {
      this.versionCode = var1;
      this.zaqz = var2;
      this.zara = var3;
   }

   zam(String var1, FastJsonResponse.Field<?, ?> var2) {
      this.versionCode = 1;
      this.zaqz = var1;
      this.zara = var2;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.versionCode);
      SafeParcelWriter.writeString(var1, 2, this.zaqz, false);
      SafeParcelWriter.writeParcelable(var1, 3, this.zara, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
