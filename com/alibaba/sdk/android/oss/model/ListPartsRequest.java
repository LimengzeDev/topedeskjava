package com.alibaba.sdk.android.oss.model;

public class ListPartsRequest extends OSSRequest {
   private String bucketName;
   private Integer maxParts;
   private String objectKey;
   private Integer partNumberMarker;
   private String uploadId;

   public ListPartsRequest(String var1, String var2, String var3) {
      this.setBucketName(var1);
      this.setObjectKey(var2);
      this.setUploadId(var3);
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public Integer getMaxParts() {
      return this.maxParts;
   }

   public String getObjectKey() {
      return this.objectKey;
   }

   public Integer getPartNumberMarker() {
      return this.partNumberMarker;
   }

   public String getUploadId() {
      return this.uploadId;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setMaxParts(int var1) {
      this.maxParts = var1;
   }

   public void setObjectKey(String var1) {
      this.objectKey = var1;
   }

   public void setPartNumberMarker(Integer var1) {
      this.partNumberMarker = var1;
   }

   public void setUploadId(String var1) {
      this.uploadId = var1;
   }
}
