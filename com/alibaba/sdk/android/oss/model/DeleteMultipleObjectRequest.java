package com.alibaba.sdk.android.oss.model;

import java.util.List;

public class DeleteMultipleObjectRequest extends OSSRequest {
   private String bucketName;
   private boolean isQuiet;
   private List<String> objectKeys;

   public DeleteMultipleObjectRequest(String var1, List<String> var2, Boolean var3) {
      this.setBucketName(var1);
      this.setObjectKeys(var2);
      this.setQuiet(var3);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public List<String> getObjectKeys() {
      return this.objectKeys;
   }

   public Boolean getQuiet() {
      return this.isQuiet;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setObjectKeys(List<String> var1) {
      this.objectKeys = var1;
   }

   public void setQuiet(Boolean var1) {
      this.isQuiet = var1;
   }
}
