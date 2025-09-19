package com.alibaba.sdk.android.oss.model;

public class PutSymlinkRequest extends OSSRequest {
   private String bucketName;
   private ObjectMetadata metadata;
   private String objectKey;
   private String targetObjectName;

   public String getBucketName() {
      return this.bucketName;
   }

   public ObjectMetadata getMetadata() {
      return this.metadata;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public String getTargetObjectName() {
      return this.targetObjectName;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setMetadata(ObjectMetadata var1) {
      this.metadata = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setTargetObjectName(String var1) {
      this.targetObjectName = var1;
   }
}
