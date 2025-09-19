package com.alibaba.sdk.android.oss.model;

public class GetBucketACLResult extends OSSResult {
   private CannedAccessControlList bucketACL;
   private Owner bucketOwner = new Owner();

   public String getBucketACL() {
      CannedAccessControlList var1 = this.bucketACL;
      String var2;
      if (var1 != null) {
         var2 = var1.toString();
      } else {
         var2 = null;
      }

      return var2;
   }

   public String getBucketOwner() {
      return this.bucketOwner.getDisplayName();
   }

   public String getBucketOwnerID() {
      return this.bucketOwner.getId();
   }

   public Owner getOwner() {
      return this.bucketOwner;
   }

   public void setBucketACL(String var1) {
      this.bucketACL = CannedAccessControlList.parseACL(var1);
   }

   public void setBucketOwner(String var1) {
      this.bucketOwner.setDisplayName(var1);
   }

   public void setBucketOwnerID(String var1) {
      this.bucketOwner.setId(var1);
   }
}
