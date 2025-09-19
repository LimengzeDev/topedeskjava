package com.google.android.gms.common.api;

import android.app.Activity;
import android.app.PendingIntent;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public final class Status extends AbstractSafeParcelable implements Result, ReflectedParcelable {
   public static final Parcelable.Creator<Status> CREATOR = new zzb();
   public static final Status RESULT_CANCELED = new Status(16);
   public static final Status RESULT_DEAD_CLIENT = new Status(18);
   public static final Status RESULT_INTERNAL_ERROR = new Status(8);
   public static final Status RESULT_INTERRUPTED = new Status(14);
   public static final Status RESULT_SUCCESS = new Status(0);
   public static final Status RESULT_TIMEOUT = new Status(15);
   private static final Status zzar = new Status(17);
   private final int zzg;
   private final int zzh;
   private final PendingIntent zzi;
   private final String zzj;

   public Status(int var1) {
      this(var1, (String)null);
   }

   Status(int var1, int var2, String var3, PendingIntent var4) {
      this.zzg = var1;
      this.zzh = var2;
      this.zzj = var3;
      this.zzi = var4;
   }

   public Status(int var1, String var2) {
      this(1, var1, var2, (PendingIntent)null);
   }

   public Status(int var1, String var2, PendingIntent var3) {
      this(1, var1, var2, var3);
   }

   public final boolean equals(Object var1) {
      if (!(var1 instanceof Status)) {
         return false;
      } else {
         Status var2 = (Status)var1;
         return this.zzg == var2.zzg && this.zzh == var2.zzh && Objects.equal(this.zzj, var2.zzj) && Objects.equal(this.zzi, var2.zzi);
      }
   }

   public final PendingIntent getResolution() {
      return this.zzi;
   }

   public final Status getStatus() {
      return this;
   }

   public final int getStatusCode() {
      return this.zzh;
   }

   public final String getStatusMessage() {
      return this.zzj;
   }

   public final boolean hasResolution() {
      return this.zzi != null;
   }

   public final int hashCode() {
      return Objects.hashCode(this.zzg, this.zzh, this.zzj, this.zzi);
   }

   public final boolean isCanceled() {
      return this.zzh == 16;
   }

   public final boolean isInterrupted() {
      return this.zzh == 14;
   }

   public final boolean isSuccess() {
      return this.zzh <= 0;
   }

   public final void startResolutionForResult(Activity var1, int var2) throws IntentSender.SendIntentException {
      if (this.hasResolution()) {
         var1.startIntentSenderForResult(this.zzi.getIntentSender(), var2, (Intent)null, 0, 0, 0);
      }
   }

   public final String toString() {
      return Objects.toStringHelper(this).add("statusCode", this.zzg()).add("resolution", this.zzi).toString();
   }

   public final void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.getStatusCode());
      SafeParcelWriter.writeString(var1, 2, this.getStatusMessage(), false);
      SafeParcelWriter.writeParcelable(var1, 3, this.zzi, var2, false);
      SafeParcelWriter.writeInt(var1, 1000, this.zzg);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }

   public final String zzg() {
      String var1 = this.zzj;
      return var1 != null ? var1 : CommonStatusCodes.getStatusCodeString(this.zzh);
   }
}
