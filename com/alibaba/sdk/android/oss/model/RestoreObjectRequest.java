package com.alibaba.sdk.android.oss.model;

public class RestoreObjectRequest extends OSSRequest {
   private String bucketName;
   private String objectKey;

   public String getBucketName() {
      return this.bucketName;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }
}
