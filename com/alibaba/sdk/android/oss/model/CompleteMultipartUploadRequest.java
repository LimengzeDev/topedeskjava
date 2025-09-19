package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class CompleteMultipartUploadRequest extends OSSRequest {
   private String bucketName;
   private Map<String, String> callbackParam;
   private Map<String, String> callbackVars;
   private ObjectMetadata metadata;
   private String objectKey;
   private List<PartETag> partETags = new ArrayList();
   private String uploadId;

   public CompleteMultipartUploadRequest(String var1, String var2, String var3, List<PartETag> var4) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setUploadId(var3);
      this.setPartETags(var4);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public Map<String, String> getCallbackParam() {
      return this.callbackParam;
   }

   public Map<String, String> getCallbackVars() {
      return this.callbackVars;
   }

   public ObjectMetadata getMetadata() {
      return this.metadata;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public List<PartETag> getPartETags() {
      return this.partETags;
   }

   public String getUploadId() {
      return this.uploadId;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setCallbackParam(Map<String, String> var1) {
      this.callbackParam = var1;
   }

   public void setCallbackVars(Map<String, String> var1) {
      this.callbackVars = var1;
   }

   public void setMetadata(ObjectMetadata var1) {
      this.metadata = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setPartETags(List<PartETag> var1) {
      this.partETags = var1;
   }

   public void setUploadId(String var1) {
      this.uploadId = var1;
   }
}
