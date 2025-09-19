package com.sensorsdata.analytics.android.sdk;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import org.json.JSONObject;

public final class PropertyBuilder {
   private static final String TAG = "PropertyBuilder";
   private final LinkedHashMap<String, Object> innerPropertyMap = new LinkedHashMap();

   private PropertyBuilder() {
   }

   public static PropertyBuilder newInstance() {
      return new PropertyBuilder();
   }

   public PropertyBuilder append(String var1, Object var2) {
      this.innerPropertyMap.put(var1, var2);
      return this;
   }

   public PropertyBuilder append(Map<String, Object> var1) {
      if (var1 != null && !var1.isEmpty()) {
         this.innerPropertyMap.putAll(var1);
      }

      return this;
   }

   public PropertyBuilder append(Object... var1) {
      if (var1 != null && var1.length > 1) {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            Object var3 = var1[var2];
            ++var2;
            if (var2 >= var1.length) {
               StringBuilder var5 = new StringBuilder();
               var5.append("this element key[index= ");
               var5.append(var2);
               var5.append("] will be ignored, because no element can pair with it. ");
               SALog.i("PropertyBuilder", var5.toString());
               return this;
            }

            Object var4 = var1[var2];
            if (var3 instanceof String) {
               this.innerPropertyMap.put((String)var3, var4);
            } else {
               StringBuilder var6 = new StringBuilder();
               var6.append("this element key[index= ");
               var6.append(var2);
               var6.append("] is not a String, the method will ignore the element and the next element. ");
               SALog.i("PropertyBuilder", var6.toString());
            }
         }

         return this;
      } else {
         SALog.i("PropertyBuilder", "The key value pair is incorrect.");
         return this;
      }
   }

   public void clear() {
      this.innerPropertyMap.clear();
   }

   public Object remove(String var1) {
      return this.innerPropertyMap.remove(var1);
   }

   public int size() {
      return this.innerPropertyMap.size();
   }

   public JSONObject toJSONObject() {
      this.innerPropertyMap.remove((Object)null);
      if (this.innerPropertyMap.isEmpty()) {
         return null;
      } else {
         JSONObject var1 = new JSONObject();
         Iterator var2 = this.innerPropertyMap.keySet().iterator();

         while(var2.hasNext()) {
            String var3 = (String)var2.next();

            try {
               var1.put(var3, this.innerPropertyMap.get(var3));
            } catch (Exception var4) {
               SALog.printStackTrace(var4);
            }
         }

         return var1;
      }
   }
}
