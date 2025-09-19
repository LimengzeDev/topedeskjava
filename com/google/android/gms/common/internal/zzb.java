package com.google.android.gms.common.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zzb extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zzb> CREATOR = new zzc();
   Bundle zzda;
   Feature[] zzdb;

   public zzb() {
   }

   zzb(Bundle var1, Feature[] var2) {
      this.zzda = var1;
      this.zzdb = var2;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeBundle(var1, 1, this.zzda, false);
      SafeParcelWriter.writeTypedArray(var1, 2, this.zzdb, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
