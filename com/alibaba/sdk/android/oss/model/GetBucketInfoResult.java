package com.alibaba.sdk.android.oss.model;

public class GetBucketInfoResult extends OSSResult {
   private OSSBucketSummary bucket;

   public OSSBucketSummary getBucket() {
      return this.bucket;
   }

   public void setBucket(OSSBucketSummary var1) {
      this.bucket = var1;
   }

   public String toString() {
      return String.format("GetBucketInfoResult<%s>:\n bucket:%s", super.toString(), this.bucket.toString());
   }
}
