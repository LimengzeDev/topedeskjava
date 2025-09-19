package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;

final class zza implements Parcelable.Creator<BinderWrapper> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      return new BinderWrapper(var1, (zza)null);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new BinderWrapper[var1];
   }
}
