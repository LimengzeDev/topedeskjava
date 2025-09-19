package com.google.android.gms.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.ConnectionResult;
import com.google.android.gms.common.api.Status;

public abstract class zae extends com.google.android.gms.internal.base.zab implements zad {
   public zae() {
      super("com.google.android.gms.signin.internal.ISignInCallbacks");
   }

   protected boolean dispatchTransaction(int var1, Parcel var2, Parcel var3, int var4) throws RemoteException {
      if (var1 != 3) {
         if (var1 != 4) {
            if (var1 != 6) {
               if (var1 != 7) {
                  if (var1 != 8) {
                     return false;
                  }

                  this.zab((zaj)com.google.android.gms.internal.base.zac.zaa(var2, zaj.CREATOR));
               } else {
                  this.zaa((Status)com.google.android.gms.internal.base.zac.zaa(var2, Status.CREATOR), (GoogleSignInAccount)com.google.android.gms.internal.base.zac.zaa(var2, GoogleSignInAccount.CREATOR));
               }
            } else {
               this.zah((Status)com.google.android.gms.internal.base.zac.zaa(var2, Status.CREATOR));
            }
         } else {
            this.zag((Status)com.google.android.gms.internal.base.zac.zaa(var2, Status.CREATOR));
         }
      } else {
         this.zaa((ConnectionResult)com.google.android.gms.internal.base.zac.zaa(var2, ConnectionResult.CREATOR), (zaa)com.google.android.gms.internal.base.zac.zaa(var2, zaa.CREATOR));
      }

      var3.writeNoException();
      return true;
   }
}
