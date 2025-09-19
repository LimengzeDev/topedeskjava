package com.alibaba.sdk.android.oss.model;

public class ListObjectsRequest extends OSSRequest {
   private static final int MAX_RETURNED_KEYS_LIMIT = 1000;
   private String bucketName;
   private String delimiter;
   private String encodingType;
   private String marker;
   private Integer maxKeys;
   private String prefix;

   public ListObjectsRequest() {
      this((String)null);
   }

   public ListObjectsRequest(String var1) {
      this(var1, (String)null, (String)null, (String)null, (Integer)null);
   }

   public ListObjectsRequest(String var1, String var2, String var3, String var4, Integer var5) {
      this.setBucketName(var1);
      this.setPrefix(var2);
      this.setMarker(var3);
      this.setDelimiter(var4);
      if (var5 != null) {
         this.setMaxKeys(var5);
      }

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

   public String getMarker() {
      return this.marker;
   }

   public Integer getMaxKeys() {
      return this.maxKeys;
   }

   public String getPrefix() {
      return this.prefix;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setDelimiter(String var1) {
      this.delimiter = var1;
   }

   public void setEncodingType(String var1) {
      this.encodingType = var1;
   }

   public void setMarker(String var1) {
      this.marker = var1;
   }

   public void setMaxKeys(Integer var1) {
      if (var1 >= 0 && var1 <= 1000) {
         this.maxKeys = var1;
      } else {
         throw new IllegalArgumentException("Maxkeys should less can not exceed 1000.");
      }
   }

   public void setPrefix(String var1) {
      this.prefix = var1;
   }
}
