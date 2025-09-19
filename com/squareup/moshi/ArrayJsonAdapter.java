package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Set;
import javax.annotation.Nullable;

final class ArrayJsonAdapter extends JsonAdapter<Object> {
   public static final JsonAdapter.Factory FACTORY = new JsonAdapter.Factory() {
      @Nullable
      public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
         var1 = Types.arrayComponentType(var1);
         if (var1 == null) {
            return null;
         } else {
            return !var2.isEmpty() ? null : (new ArrayJsonAdapter(Types.getRawType(var1), var3.adapter(var1))).nullSafe();
         }
      }
   };
   private final JsonAdapter<Object> elementAdapter;
   private final Class<?> elementClass;

   ArrayJsonAdapter(Class<?> var1, JsonAdapter<Object> var2) {
      this.elementClass = var1;
      this.elementAdapter = var2;
   }

   public Object fromJson(JsonReader var1) throws IOException {
      ArrayList var3 = new ArrayList();
      var1.beginArray();

      while(var1.hasNext()) {
         var3.add(this.elementAdapter.fromJson(var1));
      }

      var1.endArray();
      Object var4 = Array.newInstance(this.elementClass, var3.size());

      for(int var2 = 0; var2 < var3.size(); ++var2) {
         Array.set(var4, var2, var3.get(var2));
      }

      return var4;
   }

   public void toJson(JsonWriter var1, Object var2) throws IOException {
      var1.beginArray();
      int var4 = Array.getLength(var2);

      for(int var3 = 0; var3 < var4; ++var3) {
         this.elementAdapter.toJson(var1, Array.get(var2, var3));
      }

      var1.endArray();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.elementAdapter);
      var1.append(".array()");
      return var1.toString();
   }
}
