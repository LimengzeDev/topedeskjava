package com.tpln.verification.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\t\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0002\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\n¨\u0006\u000f"},
   d2 = {"Lcom/tpln/verification/model/CaptchaCheckIt;", "", "captchaType", "", "token", "result", "", "opAdmin", "(Ljava/lang/String;Ljava/lang/String;ZZ)V", "getCaptchaType", "()Ljava/lang/String;", "getOpAdmin", "()Z", "getResult", "getToken", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class CaptchaCheckIt {
   private final String captchaType;
   private final boolean opAdmin;
   private final boolean result;
   private final String token;

   public CaptchaCheckIt(String var1, String var2, boolean var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var1, "captchaType");
      Intrinsics.checkNotNullParameter(var2, "token");
      super();
      this.captchaType = var1;
      this.token = var2;
      this.result = var3;
      this.opAdmin = var4;
   }

   public final String getCaptchaType() {
      return this.captchaType;
   }

   public final boolean getOpAdmin() {
      return this.opAdmin;
   }

   public final boolean getResult() {
      return this.result;
   }

   public final String getToken() {
      return this.token;
   }
}
