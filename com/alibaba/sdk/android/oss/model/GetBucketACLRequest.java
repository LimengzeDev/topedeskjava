package com.alibaba.sdk.android.oss.model;

public class GetBucketACLRequest extends OSSRequest {
   private String bucketName;

   public GetBucketACLRequest(String var1) {
      this.setBucketName(var1);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }
}
