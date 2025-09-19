package com.alibaba.sdk.android.oss;

import com.alibaba.sdk.android.oss.common.OSSLog;

public class ServiceException extends Exception {
   private static final long serialVersionUID = 430933593095358673L;
   private String errorCode;
   private String hostId;
   private String partEtag;
   private String partNumber;
   private String rawMessage;
   private String requestId;
   private int statusCode;

   public ServiceException(int var1, String var2, String var3, String var4, String var5, String var6) {
      super(var2);
      this.statusCode = var1;
      this.errorCode = var3;
      this.requestId = var4;
      this.hostId = var5;
      this.rawMessage = var6;
      OSSLog.logThrowable2Local(this);
   }

   public String getErrorCode() {
      return this.errorCode;
   }

   public String getHostId() {
      return this.hostId;
   }

   public String getPartEtag() {
      return this.partEtag;
   }

   public String getPartNumber() {
      return this.partNumber;
   }

   public String getRawMessage() {
      return this.rawMessage;
   }

   public String getRequestId() {
      return this.requestId;
   }

   public int getStatusCode() {
      return this.statusCode;
   }

   public void setPartEtag(String var1) {
      this.partEtag = var1;
   }

   public void setPartNumber(String var1) {
      this.partNumber = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[StatusCode]: ");
      var1.append(this.statusCode);
      var1.append(", [Code]: ");
      var1.append(this.getErrorCode());
      var1.append(", [Message]: ");
      var1.append(this.getMessage());
      var1.append(", [Requestid]: ");
      var1.append(this.getRequestId());
      var1.append(", [HostId]: ");
      var1.append(this.getHostId());
      var1.append(", [RawMessage]: ");
      var1.append(this.getRawMessage());
      return var1.toString();
   }
}
