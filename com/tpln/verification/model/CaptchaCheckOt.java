package com.tpln.verification.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003¢\u0006\u0002\u0010\u0006R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b¨\u0006\u000b"},
   d2 = {"Lcom/tpln/verification/model/CaptchaCheckOt;", "", "captchaType", "", "pointJson", "token", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCaptchaType", "()Ljava/lang/String;", "getPointJson", "getToken", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class CaptchaCheckOt {
   private final String captchaType;
   private final String pointJson;
   private final String token;

   public CaptchaCheckOt(String var1, String var2, String var3) {
      Intrinsics.checkNotNullParameter(var1, "captchaType");
      Intrinsics.checkNotNullParameter(var2, "pointJson");
      Intrinsics.checkNotNullParameter(var3, "token");
      super();
      this.captchaType = var1;
      this.pointJson = var2;
      this.token = var3;
   }

   public final String getCaptchaType() {
      return this.captchaType;
   }

   public final String getPointJson() {
      return this.pointJson;
   }

   public final String getToken() {
      return this.token;
   }
}
