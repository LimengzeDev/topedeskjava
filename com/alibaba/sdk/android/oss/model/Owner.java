package com.alibaba.sdk.android.oss.model;

import java.io.Serializable;

public class Owner implements Serializable {
   private static final long serialVersionUID = -1942759024112448066L;
   private String displayName;
   private String id;

   public Owner() {
      this((String)null, (String)null);
   }

   public Owner(String var1, String var2) {
      this.id = var1;
      this.displayName = var2;
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Owner;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Owner var8 = (Owner)var1;
         String var4 = var8.getId();
         String var5 = var8.getDisplayName();
         String var6 = this.getId();
         String var7 = this.getDisplayName();
         String var9 = var4;
         if (var4 == null) {
            var9 = "";
         }

         var4 = var5;
         if (var5 == null) {
            var4 = "";
         }

         var5 = var6;
         if (var6 == null) {
            var5 = "";
         }

         var6 = var7;
         if (var7 == null) {
            var6 = "";
         }

         var2 = var3;
         if (var9.equals(var5)) {
            var2 = var3;
            if (var4.equals(var6)) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public String getId() {
      return this.id;
   }

   public int hashCode() {
      String var1 = this.id;
      return var1 != null ? var1.hashCode() : 0;
   }

   public void setDisplayName(String var1) {
      this.displayName = var1;
   }

   public void setId(String var1) {
      this.id = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Owner [name=");
      var1.append(this.getDisplayName());
      var1.append(",id=");
      var1.append(this.getId());
      var1.append("]");
      return var1.toString();
   }
}
