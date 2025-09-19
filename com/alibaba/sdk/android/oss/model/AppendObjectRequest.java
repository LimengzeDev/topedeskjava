package com.alibaba.sdk.android.oss.model;

import com.alibaba.sdk.android.oss.callback.OSSProgressCallback;

public class AppendObjectRequest extends OSSRequest {
   private String bucketName;
   private Long initCRC64;
   private ObjectMetadata metadata;
   private String objectKey;
   private long position;
   private OSSProgressCallback<AppendObjectRequest> progressCallback;
   private byte[] uploadData;
   private String uploadFilePath;

   public AppendObjectRequest(String var1, String var2, String var3) {
      this(var1, var2, (String)var3, (ObjectMetadata)null);
   }

   public AppendObjectRequest(String var1, String var2, String var3, ObjectMetadata var4) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setUploadFilePath(var3);
      this.setMetadata(var4);
   }

   public AppendObjectRequest(String var1, String var2, byte[] var3) {
      this(var1, var2, (byte[])var3, (ObjectMetadata)null);
   }

   public AppendObjectRequest(String var1, String var2, byte[] var3, ObjectMetadata var4) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setUploadData(var3);
      this.setMetadata(var4);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public Long getInitCRC64() {
      return this.initCRC64;
   }

   public ObjectMetadata getMetadata() {
      return this.metadata;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public long getPosition() {
      return this.position;
   }

   public OSSProgressCallback<AppendObjectRequest> getProgressCallback() {
      return this.progressCallback;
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

   public void setInitCRC64(Long var1) {
      this.initCRC64 = var1;
   }

   public void setMetadata(ObjectMetadata var1) {
      this.metadata = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setPosition(long var1) {
      this.position = var1;
   }

   public void setProgressCallback(OSSProgressCallback<AppendObjectRequest> var1) {
      this.progressCallback = var1;
   }

   public void setUploadData(byte[] var1) {
      this.uploadData = var1;
   }

   public void setUploadFilePath(String var1) {
      this.uploadFilePath = var1;
   }
}
