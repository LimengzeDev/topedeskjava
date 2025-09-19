package com.android.volley;

import android.text.TextUtils;

public final class Header {
   private final String mName;
   private final String mValue;

   public Header(String var1, String var2) {
      this.mName = var1;
      this.mValue = var2;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Header var3 = (Header)var1;
         if (!TextUtils.equals(this.mName, var3.mName) || !TextUtils.equals(this.mValue, var3.mValue)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public final String getName() {
      return this.mName;
   }

   public final String getValue() {
      return this.mValue;
   }

   public int hashCode() {
      return this.mName.hashCode() * 31 + this.mValue.hashCode();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Header[name=");
      var1.append(this.mName);
      var1.append(",value=");
      var1.append(this.mValue);
      var1.append("]");
      return var1.toString();
   }
}
