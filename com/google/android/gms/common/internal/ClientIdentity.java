package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class ClientIdentity extends AbstractSafeParcelable {
   public static final Parcelable.Creator<ClientIdentity> CREATOR = new zab();
   private final String packageName;
   private final int uid;

   public ClientIdentity(int var1, String var2) {
      this.uid = var1;
      this.packageName = var2;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else {
         if (var1 != null && var1 instanceof ClientIdentity) {
            ClientIdentity var2 = (ClientIdentity)var1;
            if (var2.uid == this.uid && Objects.equal(var2.packageName, this.packageName)) {
               return true;
            }
         }

         return false;
      }
   }

   public int hashCode() {
      return this.uid;
   }

   public String toString() {
      int var1 = this.uid;
      String var3 = this.packageName;
      StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 12);
      var2.append(var1);
      var2.append(":");
      var2.append(var3);
      return var2.toString();
   }

   public void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.uid);
      SafeParcelWriter.writeString(var1, 2, this.packageName, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
