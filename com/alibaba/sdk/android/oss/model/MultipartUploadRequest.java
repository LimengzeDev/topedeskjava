package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;
import java.util.Map;

public class MultipartUploadRequest<T extends MultipartUploadRequest> extends OSSRequest {
   protected String bucketName;
   protected Map<String, String> callbackParam;
   protected Map<String, String> callbackVars;
   protected ObjectMetadata metadata;
   protected String objectKey;
   protected long partSize;
   protected OSSProgressCallback<T> progressCallback;
   protected String uploadFilePath;
   protected String uploadId;

   public MultipartUploadRequest(String var1, String var2, String var3) {
      this(var1, var2, var3, (ObjectMetadata)null);
   }

   public MultipartUploadRequest(String var1, String var2, String var3, ObjectMetadata var4) {
      this.partSize = 262144L;
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setUploadFilePath(var3);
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

   public long getPartSize() {
      return this.partSize;
   }

   public OSSProgressCallback<T> getProgressCallback() {
      return this.progressCallback;
   }

   public String getUploadFilePath() {
      return this.uploadFilePath;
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

   public void setPartSize(long var1) {
      this.partSize = var1;
   }

   public void setProgressCallback(OSSProgressCallback<T> var1) {
      this.progressCallback = var1;
   }

   public void setUploadFilePath(String var1) {
      this.uploadFilePath = var1;
   }

   public void setUploadId(String var1) {
      this.uploadId = var1;
   }
}
