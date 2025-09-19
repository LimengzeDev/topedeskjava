package com.alibaba.sdk.android.oss.exception;

import java.io.IOException;

public class InconsistentException extends IOException {
   private Long clientChecksum;
   private String requestId;
   private Long serverChecksum;

   public InconsistentException(Long var1, Long var2, String var3) {
      this.clientChecksum = var1;
      this.serverChecksum = var2;
      this.requestId = var3;
   }

   public String getMessage() {
      StringBuilder var1 = new StringBuilder();
      var1.append("InconsistentException: inconsistent object\n[RequestId]: ");
      var1.append(this.requestId);
      var1.append("\n[ClientChecksum]: ");
      var1.append(this.clientChecksum);
      var1.append("\n[ServerChecksum]: ");
      var1.append(this.serverChecksum);
      return var1.toString();
   }
}
