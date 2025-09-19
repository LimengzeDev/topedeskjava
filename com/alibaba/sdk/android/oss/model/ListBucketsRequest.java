package com.alibaba.sdk.android.oss.model;

public class ListBucketsRequest extends OSSRequest {
   private static final int MAX_RETURNED_KEYS_LIMIT = 1000;
   private String marker;
   private Integer maxKeys;
   private String prefix;

   public ListBucketsRequest() {
   }

   public ListBucketsRequest(String var1) {
      this(var1, (String)null);
   }

   public ListBucketsRequest(String var1, String var2) {
      this(var1, var2, 100);
   }

   public ListBucketsRequest(String var1, String var2, Integer var3) {
      this.prefix = var1;
      this.marker = var2;
      this.maxKeys = var3;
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

   public void setMarker(String var1) {
      this.marker = var1;
   }

   public void setMaxKeys(Integer var1) {
      this.maxKeys = var1;
   }

   public void setPrefix(String var1) {
      this.prefix = var1;
   }
}
