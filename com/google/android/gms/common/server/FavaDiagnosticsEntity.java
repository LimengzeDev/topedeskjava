package com.google.android.gms.common.server;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class FavaDiagnosticsEntity extends AbstractSafeParcelable implements ReflectedParcelable {
   public static final Parcelable.Creator<FavaDiagnosticsEntity> CREATOR = new zaa();
   private final int zalf;
   private final String zapj;
   private final int zapk;

   public FavaDiagnosticsEntity(int var1, String var2, int var3) {
      this.zalf = var1;
      this.zapj = var2;
      this.zapk = var3;
   }

   public FavaDiagnosticsEntity(String var1, int var2) {
      this.zalf = 1;
      this.zapj = var1;
      this.zapk = var2;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeString(var1, 2, this.zapj, false);
      SafeParcelWriter.writeInt(var1, 3, this.zapk);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
