package com.alibaba.sdk.android.oss.model;

public class DeleteBucketLifecycleRequest extends OSSRequest {
   private String mBucketName;

   public String getBucketName() {
      return this.mBucketName;
   }

   public void setBucketName(String var1) {
      this.mBucketName = var1;
   }
}
