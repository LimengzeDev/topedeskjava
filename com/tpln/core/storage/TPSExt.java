package com.tpln.core.storage;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002J\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004J\u0006\u0010\u0007\u001a\u00020\bJ\u000e\u0010\u0007\u001a\u00020\t2\u0006\u0010\u0007\u001a\u00020\bJ\u0010\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T¢\u0006\u0002\n\u0000¨\u0006\f"},
   d2 = {"Lcom/tpln/core/storage/TPSExt;", "", "()V", "tps_is_login", "", "tps_token", "getToken", "isLogin", "", "", "setToken", "token", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TPSExt {
   public static final TPSExt INSTANCE = new TPSExt();
   private static final String tps_is_login = "tps_process_is_login";
   private static final String tps_token = "tps_process_token";

   private TPSExt() {
   }

   public final String getToken() {
      return TPS.INSTANCE.getCommonString("tps_process_token");
   }

   public final void isLogin(boolean var1) {
      TPS.INSTANCE.putBoolean("tps_process_is_login", var1);
   }

   public final boolean isLogin() {
      return TPS.INSTANCE.getCommonBoolean("tps_process_is_login");
   }

   public final void setToken(String var1) {
      TPS.INSTANCE.putString("tps_process_token", var1);
   }
}
