package com.alibaba.sdk.android.oss.model;

public class GetBucketInfoRequest extends OSSRequest {
   private String bucketName;

   public GetBucketInfoRequest(String var1) {
      this.bucketName = var1;
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }
}
