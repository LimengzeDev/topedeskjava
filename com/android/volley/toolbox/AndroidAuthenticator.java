package com.android.volley.toolbox;

import android.accounts.Account;
import android.accounts.AccountManager;
import android.accounts.AccountManagerCallback;
import android.accounts.AccountManagerFuture;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.android.volley.AuthFailureError;

public class AndroidAuthenticator implements Authenticator {
   private final Account mAccount;
   private final AccountManager mAccountManager;
   private final String mAuthTokenType;
   private final boolean mNotifyAuthFailure;

   AndroidAuthenticator(AccountManager var1, Account var2, String var3, boolean var4) {
      this.mAccountManager = var1;
      this.mAccount = var2;
      this.mAuthTokenType = var3;
      this.mNotifyAuthFailure = var4;
   }

   public AndroidAuthenticator(Context var1, Account var2, String var3) {
      this(var1, var2, var3, false);
   }

   public AndroidAuthenticator(Context var1, Account var2, String var3, boolean var4) {
      this(AccountManager.get(var1), var2, var3, var4);
   }

   public Account getAccount() {
      return this.mAccount;
   }

   public String getAuthToken() throws AuthFailureError {
      AccountManagerFuture var4 = this.mAccountManager.getAuthToken(this.mAccount, this.mAuthTokenType, this.mNotifyAuthFailure, (AccountManagerCallback)null, (Handler)null);

      Bundle var3;
      try {
         var3 = (Bundle)var4.getResult();
      } catch (Exception var5) {
         throw new AuthFailureError("Error while retrieving auth token", var5);
      }

      Object var2 = null;
      String var1 = (String)var2;
      if (var4.isDone()) {
         var1 = (String)var2;
         if (!var4.isCancelled()) {
            if (var3.containsKey("intent")) {
               throw new AuthFailureError((Intent)var3.getParcelable("intent"));
            }

            var1 = var3.getString("authtoken");
         }
      }

      if (var1 != null) {
         return var1;
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Got null auth token for type: ");
         var6.append(this.mAuthTokenType);
         throw new AuthFailureError(var6.toString());
      }
   }

   public String getAuthTokenType() {
      return this.mAuthTokenType;
   }

   public void invalidateAuthToken(String var1) {
      this.mAccountManager.invalidateAuthToken(this.mAccount.type, var1);
   }
}
