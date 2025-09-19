package com.github.gzuliyujiang.wheelpicker.entity;

import com.github.gzuliyujiang.wheelview.contract.TextProvider;
import java.io.Serializable;
import java.util.Objects;

class AddressEntity implements TextProvider, Serializable {
   private String code;
   private String name;

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         AddressEntity var3 = (AddressEntity)var1;
         if (!Objects.equals(this.code, var3.code) || !Objects.equals(this.name, var3.name)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public String getCode() {
      return this.code;
   }

   public String getName() {
      return this.name;
   }

   public int hashCode() {
      return Objects.hash(new Object[]{this.code, this.name});
   }

   public String provideText() {
      return this.name;
   }

   public void setCode(String var1) {
      this.code = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public String toString() {
      return this.name;
   }
}
