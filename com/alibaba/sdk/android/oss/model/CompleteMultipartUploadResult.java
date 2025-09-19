package com.alibaba.sdk.android.oss.model;

public class CompleteMultipartUploadResult extends OSSResult {
   private String bucketName;
   private String eTag;
   private String location;
   private String objectKey;
   private String serverCallbackReturnBody;

   public String getBucketName() {
      return this.bucketName;
   }

   public String getETag() {
      return this.eTag;
   }

   public String getLocation() {
      return this.location;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public String getServerCallbackReturnBody() {
      return this.serverCallbackReturnBody;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setETag(String var1) {
      this.eTag = var1;
   }

   public void setLocation(String var1) {
      this.location = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setServerCallbackReturnBody(String var1) {
      this.serverCallbackReturnBody = var1;
   }
}
