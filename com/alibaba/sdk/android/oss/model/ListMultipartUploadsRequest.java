package com.alibaba.sdk.android.oss.model;

public class ListMultipartUploadsRequest extends OSSRequest {
   private String bucketName;
   private String delimiter;
   private String encodingType;
   private String keyMarker;
   private Integer maxUploads;
   private String prefix;
   private String uploadIdMarker;

   public ListMultipartUploadsRequest(String var1) {
      this.bucketName = var1;
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public String getDelimiter() {
      return this.delimiter;
   }

   public String getEncodingType() {
      return this.encodingType;
   }

   public String getKeyMarker() {
      return this.keyMarker;
   }

   public Integer getMaxUploads() {
      return this.maxUploads;
   }

   public String getPrefix() {
      return this.prefix;
   }

   public String getUploadIdMarker() {
      return this.uploadIdMarker;
   }

   public void setDelimiter(String var1) {
      this.delimiter = var1;
   }

   public void setEncodingType(String var1) {
      this.encodingType = var1;
   }

   public void setKeyMarker(String var1) {
      this.keyMarker = var1;
   }

   public void setMaxUploads(Integer var1) {
      this.maxUploads = var1;
   }

   public void setPrefix(String var1) {
      this.prefix = var1;
   }

   public void setUploadIdMarker(String var1) {
      this.uploadIdMarker = var1;
   }
}
