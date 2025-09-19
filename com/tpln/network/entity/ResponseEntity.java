package com.tpln.network.entity;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0016\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001a\u0010\u0004\u001a\u00020\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001a\u0010\u0010\u001a\u00020\u0011X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015¨\u0006\u0016"},
   d2 = {"Lcom/tpln/network/entity/ResponseEntity;", "T", "", "()V", "code", "", "getCode", "()I", "setCode", "(I)V", "data", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "message", "", "getMessage", "()Ljava/lang/String;", "setMessage", "(Ljava/lang/String;)V", "network_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class ResponseEntity<T> {
   private int code;
   private T data;
   private String message = "";

   public final int getCode() {
      return this.code;
   }

   public final T getData() {
      return this.data;
   }

   public final String getMessage() {
      return this.message;
   }

   public final void setCode(int var1) {
      this.code = var1;
   }

   public final void setData(T var1) {
      this.data = var1;
   }

   public final void setMessage(String var1) {
      Intrinsics.checkNotNullParameter(var1, "<set-?>");
      this.message = var1;
   }
}
