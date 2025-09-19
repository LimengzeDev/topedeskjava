package com.alibaba.sdk.android.oss.model;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class CopyObjectRequest extends OSSRequest {
   private String destinationBucketName;
   private String destinationKey;
   private List<String> matchingETagConstraints = new ArrayList();
   private Date modifiedSinceConstraint;
   private ObjectMetadata newObjectMetadata;
   private List<String> nonmatchingEtagConstraints = new ArrayList();
   private String serverSideEncryption;
   private String sourceBucketName;
   private String sourceKey;
   private Date unmodifiedSinceConstraint;

   public CopyObjectRequest(String var1, String var2, String var3, String var4) {
      this.setSourceBucketName(var1);
      this.setSourceKey(var2);
      this.setDestinationBucketName(var3);
      this.setDestinationKey(var4);
   }

   public void clearMatchingETagConstraints() {
      this.matchingETagConstraints.clear();
   }

   public void clearNonmatchingETagConstraints() {
      this.nonmatchingEtagConstraints.clear();
   }

   public String getDestinationBucketName() {
      return this.destinationBucketName;
   }

   public String getDestinationKey() {
      return this.destinationKey;
   }

   public List<String> getMatchingETagConstraints() {
      return this.matchingETagConstraints;
   }

   public Date getModifiedSinceConstraint() {
      return this.modifiedSinceConstraint;
   }

   public ObjectMetadata getNewObjectMetadata() {
      return this.newObjectMetadata;
   }

   public List<String> getNonmatchingEtagConstraints() {
      return this.nonmatchingEtagConstraints;
   }

   public String getServerSideEncryption() {
      return this.serverSideEncryption;
   }

   public String getSourceBucketName() {
      return this.sourceBucketName;
   }

   public String getSourceKey() {
      return this.sourceKey;
   }

   public Date getUnmodifiedSinceConstraint() {
      return this.unmodifiedSinceConstraint;
   }

   public void setDestinationBucketName(String var1) {
      this.destinationBucketName = var1;
   }

   public void setDestinationKey(String var1) {
      this.destinationKey = var1;
   }

   public void setMatchingETagConstraints(List<String> var1) {
      this.matchingETagConstraints.clear();
      if (var1 != null && !var1.isEmpty()) {
         this.matchingETagConstraints.addAll(var1);
      }

   }

   public void setModifiedSinceConstraint(Date var1) {
      this.modifiedSinceConstraint = var1;
   }

   public void setNewObjectMetadata(ObjectMetadata var1) {
      this.newObjectMetadata = var1;
   }

   public void setNonmatchingETagConstraints(List<String> var1) {
      this.nonmatchingEtagConstraints.clear();
      if (var1 != null && !var1.isEmpty()) {
         this.nonmatchingEtagConstraints.addAll(var1);
      }

   }

   public void setServerSideEncryption(String var1) {
      this.serverSideEncryption = var1;
   }

   public void setSourceBucketName(String var1) {
      this.sourceBucketName = var1;
   }

   public void setSourceKey(String var1) {
      this.sourceKey = var1;
   }

   public void setUnmodifiedSinceConstraint(Date var1) {
      this.unmodifiedSinceConstraint = var1;
   }
}
