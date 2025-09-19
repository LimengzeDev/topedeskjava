package com.alibaba.sdk.android.oss;

import com.alibaba.sdk.android.oss.common.OSSLog;

public class ClientException extends Exception {
   private Boolean canceled;

   public ClientException() {
      this.canceled = false;
   }

   public ClientException(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("[ErrorMessage]: ");
      var2.append(var1);
      super(var2.toString());
      this.canceled = false;
   }

   public ClientException(String var1, Throwable var2) {
      this(var1, var2, false);
   }

   public ClientException(String var1, Throwable var2, Boolean var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("[ErrorMessage]: ");
      var4.append(var1);
      super(var4.toString(), var2);
      this.canceled = false;
      this.canceled = var3;
      OSSLog.logThrowable2Local(this);
   }

   public ClientException(Throwable var1) {
      super(var1);
      this.canceled = false;
   }

   public String getMessage() {
      String var1 = super.getMessage();
      if (this.getCause() != null) {
         StringBuilder var2 = new StringBuilder();
         var2.append(this.getCause().getMessage());
         var2.append("\n");
         var2.append(var1);
         var1 = var2.toString();
      }

      return var1;
   }

   public Boolean isCanceledException() {
      return this.canceled;
   }
}
