package com.sensorsdata.analytics.android.sdk.encrypt;

public class SecreteKey {
   public String key;
   public int version;

   public SecreteKey(String var1, int var2) {
      this.key = var1;
      this.version = var2;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("{\"key\":\"");
      var1.append(this.key);
      var1.append("\",\"version\":");
      var1.append(this.version);
      var1.append("}");
      return var1.toString();
   }
}
