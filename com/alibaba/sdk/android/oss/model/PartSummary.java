package com.alibaba.sdk.android.oss.model;

import java.util.Date;

public class PartSummary {
   private String eTag;
   private Date lastModified;
   private int partNumber;
   private long size;

   public String getETag() {
      return this.eTag;
   }

   public Date getLastModified() {
      return this.lastModified;
   }

   public int getPartNumber() {
      return this.partNumber;
   }

   public long getSize() {
      return this.size;
   }

   public void setETag(String var1) {
      this.eTag = var1;
   }

   public void setLastModified(Date var1) {
      this.lastModified = var1;
   }

   public void setPartNumber(int var1) {
      this.partNumber = var1;
   }

   public void setSize(long var1) {
      this.size = var1;
   }
}
