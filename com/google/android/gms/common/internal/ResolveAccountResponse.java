package com.google.android.gms.common.internal;

import android.app.PendingIntent;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class ResolveAccountResponse extends AbstractSafeParcelable {
   public static final Parcelable.Creator<ResolveAccountResponse> CREATOR = new zan();
   private ConnectionResult zadi;
   private boolean zagg;
   private final int zalf;
   private IBinder zanx;
   private boolean zapc;

   public ResolveAccountResponse(int var1) {
      this(new ConnectionResult(var1, (PendingIntent)null));
   }

   ResolveAccountResponse(int var1, IBinder var2, ConnectionResult var3, boolean var4, boolean var5) {
      this.zalf = var1;
      this.zanx = var2;
      this.zadi = var3;
      this.zagg = var4;
      this.zapc = var5;
   }

   public ResolveAccountResponse(ConnectionResult var1) {
      this(1, (IBinder)null, var1, false, false);
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof ResolveAccountResponse)) {
         return false;
      } else {
         ResolveAccountResponse var2 = (ResolveAccountResponse)var1;
         return this.zadi.equals(var2.zadi) && this.getAccountAccessor().equals(var2.getAccountAccessor());
      }
   }

   public IAccountAccessor getAccountAccessor() {
      return IAccountAccessor.Stub.asInterface(this.zanx);
   }

   public ConnectionResult getConnectionResult() {
      return this.zadi;
   }

   public boolean getSaveDefaultAccount() {
      return this.zagg;
   }

   public boolean isFromCrossClientAuth() {
      return this.zapc;
   }

   public ResolveAccountResponse setAccountAccessor(IAccountAccessor var1) {
      IBinder var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = var1.asBinder();
      }

      this.zanx = var2;
      return this;
   }

   public ResolveAccountResponse setIsFromCrossClientAuth(boolean var1) {
      this.zapc = var1;
      return this;
   }

   public ResolveAccountResponse setSaveDefaultAccount(boolean var1) {
      this.zagg = var1;
      return this;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeIBinder(var1, 2, this.zanx, false);
      SafeParcelWriter.writeParcelable(var1, 3, this.getConnectionResult(), var2, false);
      SafeParcelWriter.writeBoolean(var1, 4, this.getSaveDefaultAccount());
      SafeParcelWriter.writeBoolean(var1, 5, this.isFromCrossClientAuth());
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
