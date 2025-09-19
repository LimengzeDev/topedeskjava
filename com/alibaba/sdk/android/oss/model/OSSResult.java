package com.alibaba.sdk.android.oss.model;

import java.util.Map;

public class OSSResult {
   private Long clientCRC;
   private String requestId;
   private Map<String, String> responseHeader;
   private Long serverCRC;
   private int statusCode;

   public Long getClientCRC() {
      return this.clientCRC;
   }

   public String getRequestId() {
      return this.requestId;
   }

   public Map<String, String> getResponseHeader() {
      return this.responseHeader;
   }

   public Long getServerCRC() {
      return this.serverCRC;
   }

   public int getStatusCode() {
      return this.statusCode;
   }

   public void setClientCRC(Long var1) {
      if (var1 != null && var1 != 0L) {
         this.clientCRC = var1;
      }

   }

   public void setRequestId(String var1) {
      this.requestId = var1;
   }

   public void setResponseHeader(Map<String, String> var1) {
      this.responseHeader = var1;
   }

   public void setServerCRC(Long var1) {
      if (var1 != null && var1 != 0L) {
         this.serverCRC = var1;
      }

   }

   public void setStatusCode(int var1) {
      this.statusCode = var1;
   }

   public String toString() {
      return String.format("OSSResult<%s>: \nstatusCode:%d,\nresponseHeader:%s,\nrequestId:%s", super.toString(), this.statusCode, this.responseHeader.toString(), this.requestId);
   }
}
