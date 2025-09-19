package com.google.android.gms.common.api;

public class Response<T extends Result> {
   private T zzap;

   public Response() {
   }

   protected Response(T var1) {
      this.zzap = var1;
   }

   protected T getResult() {
      return this.zzap;
   }

   public void setResult(T var1) {
      this.zzap = var1;
   }
}
