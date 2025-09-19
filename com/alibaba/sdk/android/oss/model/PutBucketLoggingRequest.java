package com.alibaba.sdk.android.oss.model;

public class PutBucketLoggingRequest extends OSSRequest {
   private String mBucketName;
   private String mTargetBucketName;
   private String mTargetPrefix;

   public String getBucketName() {
      return this.mBucketName;
   }

   public String getTargetBucketName() {
      return this.mTargetBucketName;
   }

   public String getTargetPrefix() {
      return this.mTargetPrefix;
   }

   public void setBucketName(String var1) {
      this.mBucketName = var1;
   }

   public void setTargetBucketName(String var1) {
      this.mTargetBucketName = var1;
   }

   public void setTargetPrefix(String var1) {
      this.mTargetPrefix = var1;
   }
}
