package com.alibaba.sdk.android.oss.model;

public class CreateBucketRequest extends OSSRequest {
   public static final String TAB_LOCATIONCONSTRAINT = "LocationConstraint";
   public static final String TAB_STORAGECLASS = "StorageClass";
   private CannedAccessControlList bucketACL;
   private String bucketName;
   private StorageClass bucketStorageClass;
   private String locationConstraint;

   public CreateBucketRequest(String var1) {
      this.bucketStorageClass = StorageClass.Standard;
      this.setBucketName(var1);
   }

   public CannedAccessControlList getBucketACL() {
      return this.bucketACL;
   }

   public String getBucketName() {
      return this.bucketName;
   }

   public StorageClass getBucketStorageClass() {
      return this.bucketStorageClass;
   }

   @Deprecated
   public String getLocationConstraint() {
      return this.locationConstraint;
   }

   public void setBucketACL(CannedAccessControlList var1) {
      this.bucketACL = var1;
   }

   public void setBucketName(String var1) {
      this.bucketName = var1;
   }

   public void setBucketStorageClass(StorageClass var1) {
      this.bucketStorageClass = var1;
   }

   @Deprecated
   public void setLocationConstraint(String var1) {
      this.locationConstraint = var1;
   }
}
