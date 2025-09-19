package com.alibaba.sdk.android.oss.model;

public class PutObjectResult extends OSSResult {
   private String eTag;
   private String serverCallbackReturnBody;

   public String getETag() {
      return this.eTag;
   }

   public String getServerCallbackReturnBody() {
      return this.serverCallbackReturnBody;
   }

   public void setETag(String var1) {
      this.eTag = var1;
   }

   public void setServerCallbackReturnBody(String var1) {
      this.serverCallbackReturnBody = var1;
   }
}
