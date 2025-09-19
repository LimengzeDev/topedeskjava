package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;

public class PutBucketLifecycleRequest extends OSSRequest {
   ArrayList<BucketLifecycleRule> lifecycleRules;
   private String mBucketName;

   public String getBucketName() {
      return this.mBucketName;
   }

   public ArrayList<BucketLifecycleRule> getLifecycleRules() {
      return this.lifecycleRules;
   }

   public void setBucketName(String var1) {
      this.mBucketName = var1;
   }

   public void setLifecycleRules(ArrayList<BucketLifecycleRule> var1) {
      this.lifecycleRules = var1;
   }
}
