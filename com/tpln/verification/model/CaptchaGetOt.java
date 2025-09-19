package com.tpln.verification.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\u0007"},
   d2 = {"Lcom/tpln/verification/model/CaptchaGetOt;", "", "captchaType", "", "(Ljava/lang/String;)V", "getCaptchaType", "()Ljava/lang/String;", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class CaptchaGetOt {
   private final String captchaType;

   public CaptchaGetOt(String var1) {
      Intrinsics.checkNotNullParameter(var1, "captchaType");
      super();
      this.captchaType = var1;
   }

   public final String getCaptchaType() {
      return this.captchaType;
   }
}
