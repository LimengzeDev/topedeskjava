package com.alibaba.sdk.android.oss.model;

public class DeleteBucketRequest extends OSSRequest {
   private String bucketName;

   public DeleteBucketRequest(String var1) {
      this.setBucketName(var1);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }
}
