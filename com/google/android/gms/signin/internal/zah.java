package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ResolveAccountRequest;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zah extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zah> CREATOR = new zai();
   private final int zalf;
   private final ResolveAccountRequest zasd;

   zah(int var1, ResolveAccountRequest var2) {
      this.zalf = var1;
      this.zasd = var2;
   }

   public zah(ResolveAccountRequest var1) {
      this(1, var1);
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeParcelable(var1, 2, this.zasd, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
