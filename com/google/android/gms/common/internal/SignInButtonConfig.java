package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class SignInButtonConfig extends AbstractSafeParcelable {
   public static final Parcelable.Creator<SignInButtonConfig> CREATOR = new zao();
   private final int zalf;
   @Deprecated
   private final Scope[] zany;
   private final int zapd;
   private final int zape;

   SignInButtonConfig(int var1, int var2, int var3, Scope[] var4) {
      this.zalf = var1;
      this.zapd = var2;
      this.zape = var3;
      this.zany = var4;
   }

   public SignInButtonConfig(int var1, int var2, Scope[] var3) {
      this(1, var1, var2, (Scope[])null);
   }

   public int getButtonSize() {
      return this.zapd;
   }

   public int getColorScheme() {
      return this.zape;
   }

   @Deprecated
   public Scope[] getScopes() {
      return this.zany;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeInt(var1, 2, this.getButtonSize());
      SafeParcelWriter.writeInt(var1, 3, this.getColorScheme());
      SafeParcelWriter.writeTypedArray(var1, 4, this.getScopes(), var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
