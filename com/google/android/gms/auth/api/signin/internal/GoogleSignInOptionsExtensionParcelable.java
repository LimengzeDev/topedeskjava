package com.google.android.gms.auth.api.signin.internal;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInOptionsExtension;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class GoogleSignInOptionsExtensionParcelable extends AbstractSafeParcelable {
   public static final Parcelable.Creator<GoogleSignInOptionsExtensionParcelable> CREATOR = new zaa();
   private Bundle mBundle;
   private int mType;
   private final int versionCode;

   GoogleSignInOptionsExtensionParcelable(int var1, int var2, Bundle var3) {
      this.versionCode = var1;
      this.mType = var2;
      this.mBundle = var3;
   }

   public GoogleSignInOptionsExtensionParcelable(GoogleSignInOptionsExtension var1) {
      this(1, var1.getExtensionType(), var1.toBundle());
   }

   public int getType() {
      return this.mType;
   }

   public void writeToParcel(Parcel var1, int var2) {
      var2 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.versionCode);
      SafeParcelWriter.writeInt(var1, 2, this.getType());
      SafeParcelWriter.writeBundle(var1, 3, this.mBundle, false);
      SafeParcelWriter.finishObjectHeader(var1, var2);
   }
}
