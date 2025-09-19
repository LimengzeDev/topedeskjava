package com.alibaba.sdk.android.oss.model;

public class GetObjectACLResult extends OSSResult {
   private CannedAccessControlList objectACL;
   private Owner objectOwner = new Owner();

   public String getObjectACL() {
      CannedAccessControlList var1 = this.objectACL;
      String var2;
      if (var1 != null) {
         var2 = var1.toString();
      } else {
         var2 = null;
      }

      return var2;
   }

   public String getObjectOwner() {
      return this.objectOwner.getDisplayName();
   }

   public String getObjectOwnerID() {
      return this.objectOwner.getId();
   }

   public Owner getOwner() {
      return this.objectOwner;
   }

   public void setObjectACL(String var1) {
      this.objectACL = CannedAccessControlList.parseACL(var1);
   }

   public void setObjectOwner(String var1) {
      this.objectOwner.setDisplayName(var1);
   }

   public void setObjectOwnerID(String var1) {
      this.objectOwner.setId(var1);
   }
}
