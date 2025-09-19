package com.bumptech.glide.load;

import java.io.IOException;

public final class HttpException extends IOException {
   public static final int UNKNOWN = -1;
   private static final long serialVersionUID = 1L;
   private final int statusCode;

   public HttpException(int var1) {
      this("Http request failed", var1);
   }

   @Deprecated
   public HttpException(String var1) {
      this(var1, -1);
   }

   public HttpException(String var1, int var2) {
      this(var1, var2, (Throwable)null);
   }

   public HttpException(String var1, int var2, Throwable var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var1);
      var4.append(", status code: ");
      var4.append(var2);
      super(var4.toString(), var3);
      this.statusCode = var2;
   }

   public int getStatusCode() {
      return this.statusCode;
   }
}
