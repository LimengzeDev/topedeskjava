package com.github.gzuliyujiang.wheelpicker.entity;

import com.github.gzuliyujiang.wheelview.contract.TextProvider;
import java.io.Serializable;

public class PhoneCodeEntity implements TextProvider, Serializable {
   private String code;
   private String name;

   public PhoneCodeEntity(String var1, String var2) {
      this.name = var1;
      this.code = var2;
   }

   public String getCode() {
      return this.code;
   }

   public String getName() {
      return this.name;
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
      StringBuilder var1 = new StringBuilder();
      var1.append("PhoneCodeEntity{name='");
      var1.append(this.name);
      var1.append('\'');
      var1.append(", code='");
      var1.append(this.code);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
