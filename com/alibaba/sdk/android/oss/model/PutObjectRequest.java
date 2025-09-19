package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import com.alibaba.sdk.android.oss.callback.OSSRetryCallback;
import java.util.Map;

public class PutObjectRequest extends OSSRequest {
   private String bucketName;
   private Map<String, String> callbackParam;
   private Map<String, String> callbackVars;
   private ObjectMetadata metadata;
   private String objectKey;
   private OSSProgressCallback<PutObjectRequest> progressCallback;
   private OSSRetryCallback retryCallback;
   private byte[] uploadData;
   private String uploadFilePath;

   public PutObjectRequest(String var1, String var2, String var3) {
      this(var1, var2, (String)var3, (ObjectMetadata)null);
   }

   public PutObjectRequest(String var1, String var2, String var3, ObjectMetadata var4) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setUploadFilePath(var3);
      this.setMetadata(var4);
   }

   public PutObjectRequest(String var1, String var2, byte[] var3) {
      this(var1, var2, (byte[])var3, (ObjectMetadata)null);
   }

   public PutObjectRequest(String var1, String var2, byte[] var3, ObjectMetadata var4) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setUploadData(var3);
      this.setMetadata(var4);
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

   public OSSProgressCallback<PutObjectRequest> getProgressCallback() {
      return this.progressCallback;
   }

   public OSSRetryCallback getRetryCallback() {
      return this.retryCallback;
   }

   public byte[] getUploadData() {
      return this.uploadData;
   }

   public String getUploadFilePath() {
      return this.uploadFilePath;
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

   public void setProgressCallback(OSSProgressCallback<PutObjectRequest> var1) {
      this.progressCallback = var1;
   }

   public void setRetryCallback(OSSRetryCallback var1) {
      this.retryCallback = var1;
   }

   public void setUploadData(byte[] var1) {
      this.uploadData = var1;
   }

   public void setUploadFilePath(String var1) {
      this.uploadFilePath = var1;
   }
}
