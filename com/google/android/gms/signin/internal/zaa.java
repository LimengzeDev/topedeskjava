package com.google.android.gms.signin.internal;

import android.content.Intent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zaa extends AbstractSafeParcelable implements Result {
   public static final Parcelable.Creator<zaa> CREATOR = new zab();
   private final int zalf;
   private int zarz;
   private Intent zasa;

   public zaa() {
      this(0, (Intent)null);
   }

   zaa(int var1, int var2, Intent var3) {
      this.zalf = var1;
      this.zarz = var2;
      this.zasa = var3;
   }

   private zaa(int var1, Intent var2) {
      this(2, 0, (Intent)null);
   }

   public final Status getStatus() {
      return this.zarz == 0 ? Status.RESULT_SUCCESS : Status.RESULT_CANCELED;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeInt(var1, 2, this.zarz);
      SafeParcelWriter.writeParcelable(var1, 3, this.zasa, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
