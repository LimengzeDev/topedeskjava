package com.google.android.gms.common.internal;

import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;

public final class BinderWrapper implements Parcelable {
   public static final Parcelable.Creator<BinderWrapper> CREATOR = new zza();
   private IBinder zzcz;

   public BinderWrapper() {
      this.zzcz = null;
   }

   public BinderWrapper(IBinder var1) {
      this.zzcz = null;
      this.zzcz = var1;
   }

   private BinderWrapper(Parcel var1) {
      this.zzcz = null;
      this.zzcz = var1.readStrongBinder();
   }

   // $FF: synthetic method
   BinderWrapper(Parcel var1, zza var2) {
      this(var1);
   }

   public final int describeContents() {
      return 0;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      var1.writeStrongBinder(this.zzcz);
   }
}
