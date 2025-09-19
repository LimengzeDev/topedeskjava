package com.tpln.verification.model;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010!\n\u0002\b\n\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\u0002\u0010\nR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0019\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0013"},
   d2 = {"Lcom/tpln/verification/model/WordCaptchaGetIt;", "", "originalImageBase64", "", "result", "", "token", "secretKey", "wordList", "", "(Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getOriginalImageBase64", "()Ljava/lang/String;", "getResult", "()Z", "getSecretKey", "getToken", "getWordList", "()Ljava/util/List;", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class WordCaptchaGetIt {
   private final String originalImageBase64;
   private final boolean result;
   private final String secretKey;
   private final String token;
   private final List<String> wordList;

   public WordCaptchaGetIt(String var1, boolean var2, String var3, String var4, List<String> var5) {
      Intrinsics.checkNotNullParameter(var1, "originalImageBase64");
      Intrinsics.checkNotNullParameter(var3, "token");
      Intrinsics.checkNotNullParameter(var4, "secretKey");
      super();
      this.originalImageBase64 = var1;
      this.result = var2;
      this.token = var3;
      this.secretKey = var4;
      this.wordList = var5;
   }

   public final String getOriginalImageBase64() {
      return this.originalImageBase64;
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

   public final List<String> getWordList() {
      return this.wordList;
   }
}
