package com.lzy.okgo.model;

import java.util.Objects;

public final class Result<T> {
   private final Throwable error;
   private final Response<T> response;

   private Result(Response<T> var1, Throwable var2) {
      this.response = var1;
      this.error = var2;
   }

   public static <T> Result<T> error(Throwable var0) {
      Objects.requireNonNull(var0, "error == null");
      return new Result((Response)null, var0);
   }

   public static <T> Result<T> response(Response<T> var0) {
      Objects.requireNonNull(var0, "response == null");
      return new Result(var0, (Throwable)null);
   }

   public Throwable error() {
      return this.error;
   }

   public boolean isError() {
      boolean var1;
      if (this.error != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Response<T> response() {
      return this.response;
   }

   public String toString() {
      StringBuilder var1;
      if (this.error != null) {
         var1 = new StringBuilder();
         var1.append("Result{isError=true, error=\"");
         var1.append(this.error);
         var1.append("\"}");
         return var1.toString();
      } else {
         var1 = new StringBuilder();
         var1.append("Result{isError=false, response=");
         var1.append(this.response);
         var1.append('}');
         return var1.toString();
      }
   }
}
