package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.IBinder;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.common.api.Scope;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;
import javax.annotation.Nullable;

public class AuthAccountRequest extends AbstractSafeParcelable {
   public static final Parcelable.Creator<AuthAccountRequest> CREATOR = new zaa();
   private final int zalf;
   @Deprecated
   private final IBinder zanx;
   private final Scope[] zany;
   private Integer zanz;
   private Integer zaoa;
   private Account zax;

   AuthAccountRequest(int var1, IBinder var2, Scope[] var3, Integer var4, Integer var5, Account var6) {
      this.zalf = var1;
      this.zanx = var2;
      this.zany = var3;
      this.zanz = var4;
      this.zaoa = var5;
      this.zax = var6;
   }

   public AuthAccountRequest(Account var1, Set<Scope> var2) {
      this(3, (IBinder)null, (Scope[])var2.toArray(new Scope[var2.size()]), (Integer)null, (Integer)null, (Account)Preconditions.checkNotNull(var1));
   }

   @Deprecated
   public AuthAccountRequest(IAccountAccessor var1, Set<Scope> var2) {
      this(3, var1.asBinder(), (Scope[])var2.toArray(new Scope[var2.size()]), (Integer)null, (Integer)null, (Account)null);
   }

   public Account getAccount() {
      Account var1 = this.zax;
      if (var1 == null) {
         IBinder var2 = this.zanx;
         if (var2 != null) {
            var1 = AccountAccessor.getAccountBinderSafe(IAccountAccessor.Stub.asInterface(var2));
         } else {
            var1 = null;
         }
      }

      return var1;
   }

   @Nullable
   public Integer getOauthPolicy() {
      return this.zanz;
   }

   @Nullable
   public Integer getPolicyAction() {
      return this.zaoa;
   }

   public Set<Scope> getScopes() {
      return new HashSet(Arrays.asList(this.zany));
   }

   public AuthAccountRequest setOauthPolicy(@Nullable Integer var1) {
      this.zanz = var1;
      return this;
   }

   public AuthAccountRequest setPolicyAction(@Nullable Integer var1) {
      this.zaoa = var1;
      return this;
   }

   public void writeToParcel(Parcel var1, int var2) {
      int var3 = SafeParcelWriter.beginObjectHeader(var1);
      SafeParcelWriter.writeInt(var1, 1, this.zalf);
      SafeParcelWriter.writeIBinder(var1, 2, this.zanx, false);
      SafeParcelWriter.writeTypedArray(var1, 3, this.zany, var2, false);
      SafeParcelWriter.writeIntegerObject(var1, 4, this.zanz, false);
      SafeParcelWriter.writeIntegerObject(var1, 5, this.zaoa, false);
      SafeParcelWriter.writeParcelable(var1, 6, this.zax, var2, false);
      SafeParcelWriter.finishObjectHeader(var1, var3);
   }
}
