package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;

public class ResolveAccountRequest extends AbstractSafeParcelable {
   public static final Parcelable.Creator<ResolveAccountRequest> CREATOR = new zam();
   private final int zalf;
   private final int zapa;
   private final GoogleSignInAccount zapb;
   private final Account zax;

   ResolveAccountRequest(int var1, Account var2, int var3, GoogleSignInAccount var4) {
      this.zalf = var1;
      this.zax = var2;
      this.zapa = var3;
      this.zapb = var4;
   }

   public ResolveAccountRequest(Account var1, int var2, GoogleSignInAccount var3) {
      this(2, var1, var2, var3);
   }

   public Account getAccount() {
      return this.zax;
   }

   public int getSessionId() {
      return this.zapa;
   }

   public GoogleSignInAccount getSignInAccountHint() {
      return this.zapb;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeParcelable(var1, 2, this.getAccount(), var2, false);
      SafeParcelWriter.writeInt(var1, 3, this.getSessionId());
      SafeParcelWriter.writeParcelable(var1, 4, this.getSignInAccountHint(), var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
