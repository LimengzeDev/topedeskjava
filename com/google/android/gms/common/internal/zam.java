package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.SafeParcelReader;

public final class zam implements Parcelable.Creator<ResolveAccountRequest> {
   // $FF: synthetic method
   public final Object createFromParcel(Parcel var1) {
      int var4 = SafeParcelReader.validateObjectHeader(var1);
      Account var8 = null;
      GoogleSignInAccount var7 = null;
      int var3 = 0;
      int var2 = 0;

      while(var1.dataPosition() < var4) {
         int var6 = SafeParcelReader.readHeader(var1);
         int var5 = SafeParcelReader.getFieldId(var6);
         if (var5 != 1) {
            if (var5 != 2) {
               if (var5 != 3) {
                  if (var5 != 4) {
                     SafeParcelReader.skipUnknownField(var1, var6);
                  } else {
                     var7 = (GoogleSignInAccount)SafeParcelReader.createParcelable(var1, var6, GoogleSignInAccount.CREATOR);
                  }
               } else {
                  var2 = SafeParcelReader.readInt(var1, var6);
               }
            } else {
               var8 = (Account)SafeParcelReader.createParcelable(var1, var6, Account.CREATOR);
            }
         } else {
            var3 = SafeParcelReader.readInt(var1, var6);
         }
      }

      SafeParcelReader.ensureAtEnd(var1, var4);
      return new ResolveAccountRequest(var3, var8, var2, var7);
   }

   // $FF: synthetic method
   public final Object[] newArray(int var1) {
      return new ResolveAccountRequest[var1];
   }
}
