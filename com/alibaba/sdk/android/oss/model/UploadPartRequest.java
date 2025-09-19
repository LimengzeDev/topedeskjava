package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;

public class UploadPartRequest extends OSSRequest {
   private String bucketName;
   private String md5Digest;
   private String objectKey;
   private byte[] partContent;
   private int partNumber;
   private OSSProgressCallback<UploadPartRequest> progressCallback;
   private String uploadId;

   public UploadPartRequest() {
   }

   public UploadPartRequest(String var1, String var2, String var3, int var4) {
      this.bucketName = var1;
      this.objectKey = var2;
      this.uploadId = var3;
      this.partNumber = var4;
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public String getMd5Digest() {
      return this.md5Digest;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public byte[] getPartContent() {
      return this.partContent;
   }

   public int getPartNumber() {
      return this.partNumber;
   }

   public OSSProgressCallback<UploadPartRequest> getProgressCallback() {
      return this.progressCallback;
   }

   public String getUploadId() {
      return this.uploadId;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setMd5Digest(String var1) {
      this.md5Digest = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setPartContent(byte[] var1) {
      this.partContent = var1;
   }

   public void setPartNumber(int var1) {
      this.partNumber = var1;
   }

   public void setProgressCallback(OSSProgressCallback<UploadPartRequest> var1) {
      this.progressCallback = var1;
   }

   public void setUploadId(String var1) {
      this.uploadId = var1;
   }
}
