package com.bumptech.glide.annotation.ksp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\b\u0000\u0018\u00002\u00060\u0001j\u0002`\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0011\u0010\u0003\u001a\u00020\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\b"},
   d2 = {"Lcom/bumptech/glide/annotation/ksp/InvalidGlideSourceException;", "Ljava/lang/Exception;", "Lkotlin/Exception;", "userMessage", "", "(Ljava/lang/String;)V", "getUserMessage", "()Ljava/lang/String;", "javalib"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class InvalidGlideSourceException extends Exception {
   private final String userMessage;

   public InvalidGlideSourceException(String var1) {
      Intrinsics.checkNotNullParameter(var1, "userMessage");
      super(var1);
      this.userMessage = var1;
   }

   public final String getUserMessage() {
      return this.userMessage;
   }
}
