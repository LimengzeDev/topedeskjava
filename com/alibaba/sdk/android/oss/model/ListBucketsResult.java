package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

public class ListBucketsResult extends OSSResult {
   private List<OSSBucketSummary> buckets = new ArrayList();
   private boolean isTruncated;
   private String marker;
   private int maxKeys;
   private String nextMarker;
   private String ownerDisplayName;
   private String ownerId;
   private String prefix;

   public void addBucket(OSSBucketSummary var1) {
      this.buckets.add(var1);
   }

   public void clearBucketList() {
      this.buckets.clear();
   }

   public List<OSSBucketSummary> getBuckets() {
      return this.buckets;
   }

   public String getMarker() {
      return this.marker;
   }

   public int getMaxKeys() {
      return this.maxKeys;
   }

   public String getNextMarker() {
      return this.nextMarker;
   }

   public String getOwnerDisplayName() {
      return this.ownerDisplayName;
   }

   public String getOwnerId() {
      return this.ownerId;
   }

   public String getPrefix() {
      return this.prefix;
   }

   public boolean getTruncated() {
      return this.isTruncated;
   }

   public void setBuckets(List<OSSBucketSummary> var1) {
      this.buckets = var1;
   }

   public void setMarker(String var1) {
      this.marker = var1;
   }

   public void setMaxKeys(int var1) {
      this.maxKeys = var1;
   }

   public void setNextMarker(String var1) {
      this.nextMarker = var1;
   }

   public void setOwnerDisplayName(String var1) {
      this.ownerDisplayName = var1;
   }

   public void setOwnerId(String var1) {
      this.ownerId = var1;
   }

   public void setPrefix(String var1) {
      this.prefix = var1;
   }

   public void setTruncated(boolean var1) {
      this.isTruncated = var1;
   }
}
