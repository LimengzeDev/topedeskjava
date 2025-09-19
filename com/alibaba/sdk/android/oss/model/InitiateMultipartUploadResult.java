package com.alibaba.sdk.android.oss.model;

public class InitiateMultipartUploadResult extends OSSResult {
   private String bucketName;
   private String objectKey;
   private String uploadId;

   public String getBucketName() {
      return this.bucketName;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public String getUploadId() {
      return this.uploadId;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setUploadId(String var1) {
      this.uploadId = var1;
   }
}
