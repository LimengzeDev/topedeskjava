package com.alibaba.sdk.android.oss.model;

public class PartETag {
   private long crc64;
   private String eTag;
   private int partNumber;
   private long partSize;

   public PartETag(int var1, String var2) {
      this.setPartNumber(var1);
      this.setETag(var2);
   }

   public long getCRC64() {
      return this.crc64;
   }

   public String getETag() {
      return this.eTag;
   }

   public int getPartNumber() {
      return this.partNumber;
   }

   public long getPartSize() {
      return this.partSize;
   }

   public void setCRC64(long var1) {
      this.crc64 = var1;
   }

   public void setETag(String var1) {
      this.eTag = var1;
   }

   public void setPartNumber(int var1) {
      this.partNumber = var1;
   }

   public void setPartSize(long var1) {
      this.partSize = var1;
   }
}
