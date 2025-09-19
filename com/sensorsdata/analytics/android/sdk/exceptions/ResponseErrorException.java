package com.sensorsdata.analytics.android.sdk.exceptions;

public class ResponseErrorException extends Exception {
   private int httpCode;

   public ResponseErrorException(String var1, int var2) {
      super(var1);
      this.httpCode = var2;
   }

   public ResponseErrorException(Throwable var1, int var2) {
      super(var1);
      this.httpCode = var2;
   }

   public int getHttpCode() {
      return this.httpCode;
   }
}
