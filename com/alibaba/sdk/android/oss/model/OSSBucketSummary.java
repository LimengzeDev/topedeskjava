package com.alibaba.sdk.android.oss.model;

import java.util.Date;

public class OSSBucketSummary {
   private CannedAccessControlList acl;
   public Date createDate;
   public String extranetEndpoint;
   public String intranetEndpoint;
   public String location;
   public String name;
   public Owner owner;
   public String storageClass;

   public String getAcl() {
      CannedAccessControlList var1 = this.acl;
      String var2;
      if (var1 != null) {
         var2 = var1.toString();
      } else {
         var2 = null;
      }

      return var2;
   }

   public void setAcl(String var1) {
      this.acl = CannedAccessControlList.parseACL(var1);
   }

   public String toString() {
      StringBuilder var1;
      if (this.storageClass == null) {
         var1 = new StringBuilder();
         var1.append("OSSBucket [name=");
         var1.append(this.name);
         var1.append(", creationDate=");
         var1.append(this.createDate);
         var1.append(", owner=");
         var1.append(this.owner.toString());
         var1.append(", location=");
         var1.append(this.location);
         var1.append("]");
         return var1.toString();
      } else {
         var1 = new StringBuilder();
         var1.append("OSSBucket [name=");
         var1.append(this.name);
         var1.append(", creationDate=");
         var1.append(this.createDate);
         var1.append(", owner=");
         var1.append(this.owner.toString());
         var1.append(", location=");
         var1.append(this.location);
         var1.append(", storageClass=");
         var1.append(this.storageClass);
         var1.append("]");
         return var1.toString();
      }
   }
}
