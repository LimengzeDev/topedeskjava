package com.alibaba.sdk.android.oss.model;

public class GetBucketLoggingResult extends OSSResult {
   private boolean mLoggingEnabled = false;
   private String mTargetBucketName;
   private String mTargetPrefix;

   public String getTargetBucketName() {
      return this.mTargetBucketName;
   }

   public String getTargetPrefix() {
      return this.mTargetPrefix;
   }

   public boolean loggingEnabled() {
      return this.mLoggingEnabled;
   }

   public void setLoggingEnabled(boolean var1) {
      this.mLoggingEnabled = var1;
   }

   public void setTargetBucketName(String var1) {
      this.mTargetBucketName = var1;
   }

   public void setTargetPrefix(String var1) {
      this.mTargetPrefix = var1;
   }
}
