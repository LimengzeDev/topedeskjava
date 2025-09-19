package com.google.android.gms.common;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class Feature extends AbstractSafeParcelable {
   public static final Parcelable.Creator<Feature> CREATOR = new zzb();
   private final String name;
   @Deprecated
   private final int zzk;
   private final long zzl;

   public Feature(String var1, int var2, long var3) {
      this.name = var1;
      this.zzk = var2;
      this.zzl = var3;
   }

   public Feature(String var1, long var2) {
      this.name = var1;
      this.zzl = var2;
      this.zzk = -1;
   }

   public boolean equals(Object var1) {
      if (var1 instanceof Feature) {
         Feature var2 = (Feature)var1;
         if ((this.getName() != null && this.getName().equals(var2.getName()) || this.getName() == null && var2.getName() == null) && this.getVersion() == var2.getVersion()) {
            return true;
         }
      }

      return false;
   }

   public String getName() {
      return this.name;
   }

   public long getVersion() {
      long var3 = this.zzl;
      long var1 = var3;
      if (var3 == -1L) {
         var1 = (long)this.zzk;
      }

      return var1;
   }

   public int hashCode() {
      return Objects.hashCode(this.getName(), this.getVersion());
   }

   public String toString() {
      return Objects.toStringHelper(this).add("name", this.getName()).add("version", this.getVersion()).toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeString(var1, 1, this.getName(), false);
      SafeParcelWriter.writeInt(var1, 2, this.zzk);
      SafeParcelWriter.writeLong(var1, 3, this.getVersion());
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
