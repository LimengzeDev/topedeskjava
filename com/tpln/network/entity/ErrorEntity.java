package com.tpln.network.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002R\u001a\u0010\u0003\u001a\u00020\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u000f"},
   d2 = {"Lcom/tpln/network/entity/ErrorEntity;", "", "()V", "code", "", "getCode", "()I", "setCode", "(I)V", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class ErrorEntity {
   private int code;
   private String message = "";

   public final int getCode() {
      return this.code;
   }

   public final String getMessage() {
      return this.message;
   }

   public final void setCode(int var1) {
      this.code = var1;
   }

   public final void setMessage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.message = var1;
   }
}
