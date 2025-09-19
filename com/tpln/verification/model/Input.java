package com.tpln.verification.model;

import kotlin.Metadata;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0006\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0005¢\u0006\u0002\u0010\u0003R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u0004\u0018\u00018\u0000X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u000f\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\u0007\"\u0004\b\u0012\u0010\tR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0005X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0007\"\u0004\b\u0015\u0010\tR\u001e\u0010\u0016\u001a\u0004\u0018\u00010\u0017X\u0086\u000e¢\u0006\u0010\n\u0002\u0010\u001c\u001a\u0004\b\u0018\u0010\u0019\"\u0004\b\u001a\u0010\u001b¨\u0006\u001d"},
   d2 = {"Lcom/tpln/verification/model/Input;", "T", "", "()V", "code", "", "getCode", "()Ljava/lang/String;", "setCode", "(Ljava/lang/String;)V", "data", "getData", "()Ljava/lang/Object;", "setData", "(Ljava/lang/Object;)V", "Ljava/lang/Object;", "message", "getMessage", "setMessage", "requestId", "getRequestId", "setRequestId", "success", "", "getSuccess", "()Ljava/lang/Boolean;", "setSuccess", "(Ljava/lang/Boolean;)V", "Ljava/lang/Boolean;", "verification_release"},
   k = 1,
   mv = {1, 5, 1},
   xi = 48
)
public final class Input<T> {
   private String code;
   private T data;
   private String message;
   private String requestId;
   private Boolean success;

   public final String getCode() {
      return this.code;
   }

   public final T getData() {
      return this.data;
   }

   public final String getMessage() {
      return this.message;
   }

   public final String getRequestId() {
      return this.requestId;
   }

   public final Boolean getSuccess() {
      return this.success;
   }

   public final void setCode(String var1) {
      this.code = var1;
   }

   public final void setData(T var1) {
      this.data = var1;
   }

   public final void setMessage(String var1) {
      this.message = var1;
   }

   public final void setRequestId(String var1) {
      this.requestId = var1;
   }

   public final void setSuccess(Boolean var1) {
      this.success = var1;
   }
}
