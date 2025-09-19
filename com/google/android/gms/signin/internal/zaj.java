package com.google.android.gms.signin.internal;

import android.app.PendingIntent;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.ResolveAccountResponse;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class zaj extends AbstractSafeParcelable {
   public static final Parcelable.Creator<zaj> CREATOR = new zak();
   private final ConnectionResult zadi;
   private final int zalf;
   private final ResolveAccountResponse zase;

   public zaj(int var1) {
      this(new ConnectionResult(8, (PendingIntent)null), (ResolveAccountResponse)null);
   }

   zaj(int var1, ConnectionResult var2, ResolveAccountResponse var3) {
      this.zalf = var1;
      this.zadi = var2;
      this.zase = var3;
   }

   private zaj(ConnectionResult var1, ResolveAccountResponse var2) {
      this(1, var1, (ResolveAccountResponse)null);
   }

   public final ConnectionResult getConnectionResult() {
      return this.zadi;
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeParcelable(var1, 2, this.zadi, var2, false);
      SafeParcelWriter.writeParcelable(var1, 3, this.zase, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final ResolveAccountResponse zacx() {
      return this.zase;
   }
}
