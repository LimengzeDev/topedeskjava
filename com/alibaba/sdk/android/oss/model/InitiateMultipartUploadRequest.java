package com.alibaba.sdk.android.oss.model;

public class InitiateMultipartUploadRequest extends OSSRequest {
   private String bucketName;
   public boolean isSequential;
   private ObjectMetadata metadata;
   private String objectKey;

   public InitiateMultipartUploadRequest(String var1, String var2) {
      this(var1, var2, (ObjectMetadata)null);
   }

   public InitiateMultipartUploadRequest(String var1, String var2, ObjectMetadata var3) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setMetadata(var3);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public ObjectMetadata getMetadata() {
      return this.metadata;
   }

   public String getObjectKey() {
      return this.objectKey;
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
}
