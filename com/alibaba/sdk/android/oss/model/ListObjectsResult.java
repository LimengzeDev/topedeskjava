package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.List;

public class ListObjectsResult extends OSSResult {
   private String bucketName;
   private List<String> commonPrefixes = new ArrayList();
   private String delimiter;
   private String encodingType;
   private boolean isTruncated;
   private String marker;
   private int maxKeys;
   private String nextMarker;
   private List<OSSObjectSummary> objectSummaries = new ArrayList();
   private String prefix;

   public void addCommonPrefix(String var1) {
      this.commonPrefixes.add(var1);
   }

   public void addObjectSummary(OSSObjectSummary var1) {
      this.objectSummaries.add(var1);
   }

   public void clearCommonPrefixes() {
      this.commonPrefixes.clear();
   }

   public void clearObjectSummaries() {
      this.objectSummaries.clear();
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public List<String> getCommonPrefixes() {
      return this.commonPrefixes;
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

   public int getMaxKeys() {
      return this.maxKeys;
   }

   public String getNextMarker() {
      return this.nextMarker;
   }

   public List<OSSObjectSummary> getObjectSummaries() {
      return this.objectSummaries;
   }

   public String getPrefix() {
      return this.prefix;
   }

   public boolean isTruncated() {
      return this.isTruncated;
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

   public void setMaxKeys(int var1) {
      this.maxKeys = var1;
   }

   public void setNextMarker(String var1) {
      this.nextMarker = var1;
   }

   public void setPrefix(String var1) {
      this.prefix = var1;
   }

   public void setTruncated(boolean var1) {
      this.isTruncated = var1;
   }
}
