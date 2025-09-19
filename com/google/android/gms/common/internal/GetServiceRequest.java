package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Bundle;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.GoogleApiAvailabilityLight;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class GetServiceRequest extends AbstractSafeParcelable {
   public static final Parcelable.Creator<GetServiceRequest> CREATOR = new zzd();
   private final int version;
   private final int zzdg;
   private int zzdh;
   IBinder zzdi;
   Scope[] zzdj;
   Bundle zzdk;
   Account zzdl;
   Feature[] zzdm;
   Feature[] zzdn;
   private boolean zzdo;
   String zzy;

   public GetServiceRequest(int var1) {
      this.version = 4;
      this.zzdh = GoogleApiAvailabilityLight.GOOGLE_PLAY_SERVICES_VERSION_CODE;
      this.zzdg = var1;
      this.zzdo = true;
   }

   GetServiceRequest(int var1, int var2, int var3, String var4, IBinder var5, Scope[] var6, Bundle var7, Account var8, Feature[] var9, Feature[] var10, boolean var11) {
      this.version = var1;
      this.zzdg = var2;
      this.zzdh = var3;
      if ("com.google.android.gms".equals(var4)) {
         this.zzy = "com.google.android.gms";
      } else {
         this.zzy = var4;
      }

      if (var1 < 2) {
         Account var12 = null;
         if (var5 != null) {
            var12 = AccountAccessor.getAccountBinderSafe(IAccountAccessor.Stub.asInterface(var5));
         }

         this.zzdl = var12;
      } else {
         this.zzdi = var5;
         this.zzdl = var8;
      }

      this.zzdj = var6;
      this.zzdk = var7;
      this.zzdm = var9;
      this.zzdn = var10;
      this.zzdo = var11;
   }

   public Bundle getExtraArgs() {
      return this.zzdk;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.version);
      SafeParcelWriter.writeInt(var1, 2, this.zzdg);
      SafeParcelWriter.writeInt(var1, 3, this.zzdh);
      SafeParcelWriter.writeString(var1, 4, this.zzy, false);
      SafeParcelWriter.writeIBinder(var1, 5, this.zzdi, false);
      SafeParcelWriter.writeTypedArray(var1, 6, this.zzdj, var2, false);
      SafeParcelWriter.writeBundle(var1, 7, this.zzdk, false);
      SafeParcelWriter.writeParcelable(var1, 8, this.zzdl, var2, false);
      SafeParcelWriter.writeTypedArray(var1, 10, this.zzdm, var2, false);
      SafeParcelWriter.writeTypedArray(var1, 11, this.zzdn, var2, false);
      SafeParcelWriter.writeBoolean(var1, 12, this.zzdo);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
