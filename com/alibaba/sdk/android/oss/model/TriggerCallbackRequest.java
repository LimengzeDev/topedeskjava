package com.alibaba.sdk.android.oss.model;

import java.util.Map;

public class TriggerCallbackRequest extends OSSRequest {
   private String mBucketName;
   private Map<String, String> mCallbackParam;
   private Map<String, String> mCallbackVars;
   private String mObjectKey;

   public TriggerCallbackRequest(String var1, String var2, Map<String, String> var3, Map<String, String> var4) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setCallbackParam(var3);
      this.setCallbackVars(var4);
   }

   public String getBucketName() {
      return this.mBucketName;
   }

   public Map<String, String> getCallbackParam() {
      return this.mCallbackParam;
   }

   public Map<String, String> getCallbackVars() {
      return this.mCallbackVars;
   }

   public String getObjectKey() {
      return this.mObjectKey;
   }

   public void setBucketName(String var1) {
      this.mBucketName = var1;
   }

   public void setCallbackParam(Map<String, String> var1) {
      this.mCallbackParam = var1;
   }

   public void setCallbackVars(Map<String, String> var1) {
      this.mCallbackVars = var1;
   }

   public void setObjectKey(String var1) {
      this.mObjectKey = var1;
   }
}
