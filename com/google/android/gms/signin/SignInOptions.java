package com.google.android.gms.signin;

import com.google.android.gms.common.api.Api;

public final class SignInOptions implements Api.ApiOptions.Optional {
   public static final SignInOptions DEFAULT;
   private final boolean zaaa = false;
   private final String zaab = null;
   private final String zaac = null;
   private final boolean zarv = false;
   private final boolean zarw = false;
   private final Long zarx = null;
   private final Long zary = null;
   private final boolean zay = false;

   static {
      new zaa();
      DEFAULT = new SignInOptions(false, false, (String)null, false, (String)null, false, (Long)null, (Long)null);
   }

   private SignInOptions(boolean var1, boolean var2, String var3, boolean var4, String var5, boolean var6, Long var7, Long var8) {
   }

   public final Long getAuthApiSignInModuleVersion() {
      return this.zarx;
   }

   public final String getHostedDomain() {
      return this.zaac;
   }

   public final Long getRealClientLibraryVersion() {
      return this.zary;
   }

   public final String getServerClientId() {
      return this.zaab;
   }

   public final boolean isForceCodeForRefreshToken() {
      return this.zaaa;
   }

   public final boolean isIdTokenRequested() {
      return this.zay;
   }

   public final boolean isOfflineAccessRequested() {
      return this.zarv;
   }

   public final boolean waitForAccessTokenRefresh() {
      return this.zarw;
   }

   public static final class zaa {
   }
}
