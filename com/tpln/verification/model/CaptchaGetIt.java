package com.tpln.verification.model;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\u0003¢\u0006\u0002\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\n\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\b\u001a\u00020\t¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000e¨\u0006\u0017"},
   d2 = {"Lcom/tpln/verification/model/CaptchaGetIt;", "", "originalImageBase64", "", "point", "Lcom/tpln/verification/model/Point;", "jigsawImageBase64", "token", "result", "", "opAdmin", "secretKey", "(Ljava/lang/String;Lcom/tpln/verification/model/Point;Ljava/lang/String;Ljava/lang/String;ZZLjava/lang/String;)V", "getJigsawImageBase64", "()Ljava/lang/String;", "getOpAdmin", "()Z", "getOriginalImageBase64", "getPoint", "()Lcom/tpln/verification/model/Point;", "getResult", "getSecretKey", "getToken", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class CaptchaGetIt {
   private final String jigsawImageBase64;
   private final boolean opAdmin;
   private final String originalImageBase64;
   private final Point point;
   private final boolean result;
   private final String secretKey;
   private final String token;

   public CaptchaGetIt(String var1, Point var2, String var3, String var4, boolean var5, boolean var6, String var7) {
      Intrinsics.checkNotNullParameter(var1, "originalImageBase64");
      Intrinsics.checkNotNullParameter(var2, "point");
      Intrinsics.checkNotNullParameter(var3, "jigsawImageBase64");
      Intrinsics.checkNotNullParameter(var4, "token");
      Intrinsics.checkNotNullParameter(var7, "secretKey");
      super();
      this.originalImageBase64 = var1;
      this.point = var2;
      this.jigsawImageBase64 = var3;
      this.token = var4;
      this.result = var5;
      this.opAdmin = var6;
      this.secretKey = var7;
   }

   public final String getJigsawImageBase64() {
      return this.jigsawImageBase64;
   }

   public final boolean getOpAdmin() {
      return this.opAdmin;
   }

   public final String getOriginalImageBase64() {
      return this.originalImageBase64;
   }

   public final Point getPoint() {
      return this.point;
   }

   public final boolean getResult() {
      return this.result;
   }

   public final String getSecretKey() {
      return this.secretKey;
   }

   public final String getToken() {
      return this.token;
   }
}
