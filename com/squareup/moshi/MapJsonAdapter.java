package com.squareup.moshi;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;
import javax.annotation.Nullable;

final class MapJsonAdapter<K, V> extends JsonAdapter<Map<K, V>> {
   public static final JsonAdapter.Factory FACTORY = new JsonAdapter.Factory() {
      @Nullable
      public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
         if (!var2.isEmpty()) {
            return null;
         } else {
            Class var5 = Types.getRawType(var1);
            if (var5 != Map.class) {
               return null;
            } else {
               Type[] var4 = Types.mapKeyAndValueTypes(var1, var5);
               return (new MapJsonAdapter(var3, var4[0], var4[1])).nullSafe();
            }
         }
      }
   };
   private final JsonAdapter<K> keyAdapter;
   private final JsonAdapter<V> valueAdapter;

   MapJsonAdapter(Moshi var1, Type var2, Type var3) {
      this.keyAdapter = var1.adapter(var2);
      this.valueAdapter = var1.adapter(var3);
   }

   public Map<K, V> fromJson(JsonReader var1) throws IOException {
      LinkedHashTreeMap var5 = new LinkedHashTreeMap();
      var1.beginObject();

      Object var2;
      Object var3;
      Object var4;
      do {
         if (!var1.hasNext()) {
            var1.endObject();
            return var5;
         }

         var1.promoteNameToValue();
         var3 = this.keyAdapter.fromJson(var1);
         var2 = this.valueAdapter.fromJson(var1);
         var4 = var5.put(var3, var2);
      } while(var4 == null);

      StringBuilder var6 = new StringBuilder();
      var6.append("Map key '");
      var6.append(var3);
      var6.append("' has multiple values at path ");
      var6.append(var1.getPath());
      var6.append(": ");
      var6.append(var4);
      var6.append(" and ");
      var6.append(var2);
      throw new JsonDataException(var6.toString());
   }

   public void toJson(JsonWriter var1, Map<K, V> var2) throws IOException {
      var1.beginObject();
      Iterator var3 = var2.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var4 = (Map.Entry)var3.next();
         if (var4.getKey() == null) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Map key is null at ");
            var5.append(var1.getPath());
            throw new JsonDataException(var5.toString());
         }

         var1.promoteValueToName();
         this.keyAdapter.toJson(var1, var4.getKey());
         this.valueAdapter.toJson(var1, var4.getValue());
      }

      var1.endObject();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JsonAdapter(");
      var1.append(this.keyAdapter);
      var1.append("=");
      var1.append(this.valueAdapter);
      var1.append(")");
      return var1.toString();
   }
}
