package com.sensorsdata.analytics.android.sdk.visual.snap;

public class PropertyDescription {
   public final Caller accessor;
   private final String mMutatorName;
   public final String name;
   public final Class<?> targetClass;

   public PropertyDescription(String var1, Class<?> var2, Caller var3, String var4) {
      this.name = var1;
      this.targetClass = var2;
      this.accessor = var3;
      this.mMutatorName = var4;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[PropertyDescription ");
      var1.append(this.name);
      var1.append(",");
      var1.append(this.targetClass);
      var1.append(", ");
      var1.append(this.accessor);
      var1.append("/");
      var1.append(this.mMutatorName);
      var1.append("]");
      return var1.toString();
   }
}
