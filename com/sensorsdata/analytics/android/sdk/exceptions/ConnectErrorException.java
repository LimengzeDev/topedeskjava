package com.sensorsdata.analytics.android.sdk.exceptions;

public class ConnectErrorException extends Exception {
   private int mRetryAfter;

   public ConnectErrorException(String var1) {
      super(var1);
      this.mRetryAfter = 30000;
   }

   public ConnectErrorException(String var1, String var2) {
      super(var1);

      try {
         this.mRetryAfter = Integer.parseInt(var2);
      } catch (NumberFormatException var3) {
         this.mRetryAfter = 0;
      }

   }

   public ConnectErrorException(Throwable var1) {
      super(var1);
   }

   public int getRetryAfter() {
      return this.mRetryAfter;
   }
}
