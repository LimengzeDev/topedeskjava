package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import java.util.Map;

public class GetObjectRequest extends OSSRequest {
   private String bucketName;
   private String objectKey;
   private OSSProgressCallback progressListener;
   private Range range;
   private Map<String, String> requestHeaders;
   private String xOssProcess;

   public GetObjectRequest(String var1, String var2) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public OSSProgressCallback getProgressListener() {
      return this.progressListener;
   }

   public Range getRange() {
      return this.range;
   }

   public Map<String, String> getRequestHeaders() {
      return this.requestHeaders;
   }

   public String getxOssProcess() {
      return this.xOssProcess;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setProgressListener(OSSProgressCallback<GetObjectRequest> var1) {
      this.progressListener = var1;
   }

   public void setRange(Range var1) {
      this.range = var1;
   }

   public void setRequestHeaders(Map<String, String> var1) {
      this.requestHeaders = var1;
   }

   public void setxOssProcess(String var1) {
      this.xOssProcess = var1;
   }
}
