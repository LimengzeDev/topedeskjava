package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

public class ListPartsResult extends OSSResult {
   private String bucketName;
   private boolean isTruncated = false;
   private String key;
   private int maxParts = 0;
   private int nextPartNumberMarker = 0;
   private int partNumberMarker = 0;
   private List<PartSummary> parts = new ArrayList();
   private String storageClass;
   private String uploadId;

   public String getBucketName() {
      return this.bucketName;
   }

   public String getKey() {
      return this.key;
   }

   public int getMaxParts() {
      return this.maxParts;
   }

   public int getNextPartNumberMarker() {
      return this.nextPartNumberMarker;
   }

   public int getPartNumberMarker() {
      return this.partNumberMarker;
   }

   public List<PartSummary> getParts() {
      return this.parts;
   }

   public String getStorageClass() {
      return this.storageClass;
   }

   public String getUploadId() {
      return this.uploadId;
   }

   public boolean isTruncated() {
      return this.isTruncated;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setKey(String var1) {
      this.key = var1;
   }

   public void setMaxParts(int var1) {
      this.maxParts = var1;
   }

   public void setNextPartNumberMarker(int var1) {
      this.nextPartNumberMarker = var1;
   }

   public void setPartNumberMarker(int var1) {
      this.partNumberMarker = var1;
   }

   public void setParts(List<PartSummary> var1) {
      this.parts.clear();
      if (var1 != null && !var1.isEmpty()) {
         this.parts.addAll(var1);
      }

   }

   public void setStorageClass(String var1) {
      this.storageClass = var1;
   }

   public void setTruncated(boolean var1) {
      this.isTruncated = var1;
   }

   public void setUploadId(String var1) {
      this.uploadId = var1;
   }
}
