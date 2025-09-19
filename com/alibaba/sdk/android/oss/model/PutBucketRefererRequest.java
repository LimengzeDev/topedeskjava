package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;

public class PutBucketRefererRequest extends OSSRequest {
   private boolean mAllowEmpty;
   private String mBucketName;
   private ArrayList<String> mReferers;

   public String getBucketName() {
      return this.mBucketName;
   }

   public ArrayList<String> getReferers() {
      return this.mReferers;
   }

   public boolean isAllowEmpty() {
      return this.mAllowEmpty;
   }

   public void setAllowEmpty(boolean var1) {
      this.mAllowEmpty = var1;
   }

   public void setBucketName(String var1) {
      this.mBucketName = var1;
   }

   public void setReferers(ArrayList<String> var1) {
      this.mReferers = var1;
   }
}
