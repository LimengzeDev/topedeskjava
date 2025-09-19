package com.alibaba.sdk.android.oss.model;

import java.util.Date;

public class OSSObjectSummary {
   private String bucketName;
   private String eTag;
   private String key;
   private Date lastModified;
   private Owner owner;
   private long size;
   private String storageClass;
   private String type;

   public String getBucketName() {
      return this.bucketName;
   }

   public String getETag() {
      return this.eTag;
   }

   public String getKey() {
      return this.key;
   }

   public Date getLastModified() {
      return this.lastModified;
   }

   public Owner getOwner() {
      return this.owner;
   }

   public long getSize() {
      return this.size;
   }

   public String getStorageClass() {
      return this.storageClass;
   }

   public String getType() {
      return this.type;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setETag(String var1) {
      this.eTag = var1;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public void setLastModified(Date var1) {
      this.lastModified = var1;
   }

   public void setOwner(Owner var1) {
      this.owner = var1;
   }

   public void setSize(long var1) {
      this.size = var1;
   }

   public void setStorageClass(String var1) {
      this.storageClass = var1;
   }

   public void setType(String var1) {
      this.type = var1;
   }
}
