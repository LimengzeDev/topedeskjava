package com.squareup.moshi;

import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;

final class StandardJsonAdapters {
   static final JsonAdapter<Boolean> BOOLEAN_JSON_ADAPTER = new JsonAdapter<Boolean>() {
      public Boolean fromJson(JsonReader var1) throws IOException {
         return var1.nextBoolean();
      }

      public void toJson(JsonWriter var1, Boolean var2) throws IOException {
         var1.value(var2);
      }

      public String toString() {
         return "JsonAdapter(Boolean)";
      }
   };
   static final JsonAdapter<Byte> BYTE_JSON_ADAPTER = new JsonAdapter<Byte>() {
      public Byte fromJson(JsonReader var1) throws IOException {
         return (byte)StandardJsonAdapters.rangeCheckNextInt(var1, "a byte", -128, 255);
      }

      public void toJson(JsonWriter var1, Byte var2) throws IOException {
         var1.value((long)(var2.intValue() & 255));
      }

      public String toString() {
         return "JsonAdapter(Byte)";
      }
   };
   static final JsonAdapter<Character> CHARACTER_JSON_ADAPTER = new JsonAdapter<Character>() {
      public Character fromJson(JsonReader var1) throws IOException {
         String var2 = var1.nextString();
         if (var2.length() <= 1) {
            return var2.charAt(0);
         } else {
            StringBuilder var3 = new StringBuilder();
            var3.append('"');
            var3.append(var2);
            var3.append('"');
            throw new JsonDataException(String.format("Expected %s but was %s at path %s", "a char", var3.toString(), var1.getPath()));
         }
      }

      public void toJson(JsonWriter var1, Character var2) throws IOException {
         var1.value(var2.toString());
      }

      public String toString() {
         return "JsonAdapter(Character)";
      }
   };
   static final JsonAdapter<Double> DOUBLE_JSON_ADAPTER = new JsonAdapter<Double>() {
      public Double fromJson(JsonReader var1) throws IOException {
         return var1.nextDouble();
      }

      public void toJson(JsonWriter var1, Double var2) throws IOException {
         var1.value(var2);
      }

      public String toString() {
         return "JsonAdapter(Double)";
      }
   };
   private static final String ERROR_FORMAT = "Expected %s but was %s at path %s";
   public static final JsonAdapter.Factory FACTORY = new JsonAdapter.Factory() {
      public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
         if (!var2.isEmpty()) {
            return null;
         } else if (var1 == Boolean.TYPE) {
            return StandardJsonAdapters.BOOLEAN_JSON_ADAPTER;
         } else if (var1 == Byte.TYPE) {
            return StandardJsonAdapters.BYTE_JSON_ADAPTER;
         } else if (var1 == Character.TYPE) {
            return StandardJsonAdapters.CHARACTER_JSON_ADAPTER;
         } else if (var1 == Double.TYPE) {
            return StandardJsonAdapters.DOUBLE_JSON_ADAPTER;
         } else if (var1 == Float.TYPE) {
            return StandardJsonAdapters.FLOAT_JSON_ADAPTER;
         } else if (var1 == Integer.TYPE) {
            return StandardJsonAdapters.INTEGER_JSON_ADAPTER;
         } else if (var1 == Long.TYPE) {
            return StandardJsonAdapters.LONG_JSON_ADAPTER;
         } else if (var1 == Short.TYPE) {
            return StandardJsonAdapters.SHORT_JSON_ADAPTER;
         } else if (var1 == Boolean.class) {
            return StandardJsonAdapters.BOOLEAN_JSON_ADAPTER.nullSafe();
         } else if (var1 == Byte.class) {
            return StandardJsonAdapters.BYTE_JSON_ADAPTER.nullSafe();
         } else if (var1 == Character.class) {
            return StandardJsonAdapters.CHARACTER_JSON_ADAPTER.nullSafe();
         } else if (var1 == Double.class) {
            return StandardJsonAdapters.DOUBLE_JSON_ADAPTER.nullSafe();
         } else if (var1 == Float.class) {
            return StandardJsonAdapters.FLOAT_JSON_ADAPTER.nullSafe();
         } else if (var1 == Integer.class) {
            return StandardJsonAdapters.INTEGER_JSON_ADAPTER.nullSafe();
         } else if (var1 == Long.class) {
            return StandardJsonAdapters.LONG_JSON_ADAPTER.nullSafe();
         } else if (var1 == Short.class) {
            return StandardJsonAdapters.SHORT_JSON_ADAPTER.nullSafe();
         } else if (var1 == String.class) {
            return StandardJsonAdapters.STRING_JSON_ADAPTER.nullSafe();
         } else if (var1 == Object.class) {
            return (new ObjectJsonAdapter(var3)).nullSafe();
         } else {
            Class var5 = Types.getRawType(var1);
            JsonAdapter var4 = Util.generatedAdapter(var3, var1, var5);
            if (var4 != null) {
               return var4;
            } else {
               return var5.isEnum() ? (new EnumJsonAdapter(var5)).nullSafe() : null;
            }
         }
      }
   };
   static final JsonAdapter<Float> FLOAT_JSON_ADAPTER = new JsonAdapter<Float>() {
      public Float fromJson(JsonReader var1) throws IOException {
         float var2 = (float)var1.nextDouble();
         if (!var1.isLenient() && Float.isInfinite(var2)) {
            StringBuilder var3 = new StringBuilder();
            var3.append("JSON forbids NaN and infinities: ");
            var3.append(var2);
            var3.append(" at path ");
            var3.append(var1.getPath());
            throw new JsonDataException(var3.toString());
         } else {
            return var2;
         }
      }

      public void toJson(JsonWriter var1, Float var2) throws IOException {
         Objects.requireNonNull(var2);
         var1.value((Number)var2);
      }

      public String toString() {
         return "JsonAdapter(Float)";
      }
   };
   static final JsonAdapter<Integer> INTEGER_JSON_ADAPTER = new JsonAdapter<Integer>() {
      public Integer fromJson(JsonReader var1) throws IOException {
         return var1.nextInt();
      }

      public void toJson(JsonWriter var1, Integer var2) throws IOException {
         var1.value((long)var2);
      }

      public String toString() {
         return "JsonAdapter(Integer)";
      }
   };
   static final JsonAdapter<Long> LONG_JSON_ADAPTER = new JsonAdapter<Long>() {
      public Long fromJson(JsonReader var1) throws IOException {
         return var1.nextLong();
      }

      public void toJson(JsonWriter var1, Long var2) throws IOException {
         var1.value(var2);
      }

      public String toString() {
         return "JsonAdapter(Long)";
      }
   };
   static final JsonAdapter<Short> SHORT_JSON_ADAPTER = new JsonAdapter<Short>() {
      public Short fromJson(JsonReader var1) throws IOException {
         return (short)StandardJsonAdapters.rangeCheckNextInt(var1, "a short", -32768, 32767);
      }

      public void toJson(JsonWriter var1, Short var2) throws IOException {
         var1.value((long)var2.intValue());
      }

      public String toString() {
         return "JsonAdapter(Short)";
      }
   };
   static final JsonAdapter<String> STRING_JSON_ADAPTER = new JsonAdapter<String>() {
      public String fromJson(JsonReader var1) throws IOException {
         return var1.nextString();
      }

      public void toJson(JsonWriter var1, String var2) throws IOException {
         var1.value(var2);
      }

      public String toString() {
         return "JsonAdapter(String)";
      }
   };

   private StandardJsonAdapters() {
   }

   static int rangeCheckNextInt(JsonReader var0, String var1, int var2, int var3) throws IOException {
      int var4 = var0.nextInt();
      if (var4 >= var2 && var4 <= var3) {
         return var4;
      } else {
         throw new JsonDataException(String.format("Expected %s but was %s at path %s", var1, var4, var0.getPath()));
      }
   }

   static final class EnumJsonAdapter<T extends Enum<T>> extends JsonAdapter<T> {
      private final T[] constants;
      private final Class<T> enumType;
      private final String[] nameStrings;
      private final JsonReader.Options options;

      EnumJsonAdapter(Class<T> var1) {
         this.enumType = var1;

         NoSuchFieldException var10000;
         label61: {
            Enum[] var3;
            boolean var10001;
            try {
               var3 = (Enum[])var1.getEnumConstants();
               this.constants = var3;
               this.nameStrings = new String[var3.length];
            } catch (NoSuchFieldException var11) {
               var10000 = var11;
               var10001 = false;
               break label61;
            }

            int var2 = 0;

            while(true) {
               try {
                  var3 = this.constants;
                  if (var2 >= var3.length) {
                     break;
                  }
               } catch (NoSuchFieldException var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label61;
               }

               Enum var4 = var3[var2];

               Json var12;
               try {
                  var12 = (Json)var1.getField(var4.name()).getAnnotation(Json.class);
               } catch (NoSuchFieldException var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label61;
               }

               String var13;
               if (var12 != null) {
                  try {
                     var13 = var12.name();
                  } catch (NoSuchFieldException var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label61;
                  }
               } else {
                  try {
                     var13 = var4.name();
                  } catch (NoSuchFieldException var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label61;
                  }
               }

               try {
                  this.nameStrings[var2] = var13;
               } catch (NoSuchFieldException var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label61;
               }

               ++var2;
            }

            try {
               this.options = JsonReader.Options.of(this.nameStrings);
               return;
            } catch (NoSuchFieldException var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         NoSuchFieldException var14 = var10000;
         StringBuilder var15 = new StringBuilder();
         var15.append("Missing field in ");
         var15.append(var1.getName());
         throw new AssertionError(var15.toString(), var14);
      }

      public T fromJson(JsonReader var1) throws IOException {
         int var2 = var1.selectString(this.options);
         if (var2 != -1) {
            return this.constants[var2];
         } else {
            String var3 = var1.getPath();
            String var4 = var1.nextString();
            StringBuilder var5 = new StringBuilder();
            var5.append("Expected one of ");
            var5.append(Arrays.asList(this.nameStrings));
            var5.append(" but was ");
            var5.append(var4);
            var5.append(" at path ");
            var5.append(var3);
            throw new JsonDataException(var5.toString());
         }
      }

      public void toJson(JsonWriter var1, T var2) throws IOException {
         var1.value(this.nameStrings[var2.ordinal()]);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("JsonAdapter(");
         var1.append(this.enumType.getName());
         var1.append(")");
         return var1.toString();
      }
   }

   static final class ObjectJsonAdapter extends JsonAdapter<Object> {
      private final JsonAdapter<Boolean> booleanAdapter;
      private final JsonAdapter<Double> doubleAdapter;
      private final JsonAdapter<List> listJsonAdapter;
      private final JsonAdapter<Map> mapAdapter;
      private final Moshi moshi;
      private final JsonAdapter<String> stringAdapter;

      ObjectJsonAdapter(Moshi var1) {
         this.moshi = var1;
         this.listJsonAdapter = var1.adapter(List.class);
         this.mapAdapter = var1.adapter(Map.class);
         this.stringAdapter = var1.adapter(String.class);
         this.doubleAdapter = var1.adapter(Double.class);
         this.booleanAdapter = var1.adapter(Boolean.class);
      }

      private Class<?> toJsonType(Class<?> var1) {
         if (Map.class.isAssignableFrom(var1)) {
            return Map.class;
         } else {
            Class var2 = var1;
            if (Collection.class.isAssignableFrom(var1)) {
               var2 = Collection.class;
            }

            return var2;
         }
      }

      public Object fromJson(JsonReader var1) throws IOException {
         switch (null.$SwitchMap$com$squareup$moshi$JsonReader$Token[var1.peek().ordinal()]) {
            case 1:
               return this.listJsonAdapter.fromJson(var1);
            case 2:
               return this.mapAdapter.fromJson(var1);
            case 3:
               return this.stringAdapter.fromJson(var1);
            case 4:
               return this.doubleAdapter.fromJson(var1);
            case 5:
               return this.booleanAdapter.fromJson(var1);
            case 6:
               return var1.nextNull();
            default:
               StringBuilder var2 = new StringBuilder();
               var2.append("Expected a value but was ");
               var2.append(var1.peek());
               var2.append(" at path ");
               var2.append(var1.getPath());
               throw new IllegalStateException(var2.toString());
         }
      }

      public void toJson(JsonWriter var1, Object var2) throws IOException {
         Class var3 = var2.getClass();
         if (var3 == Object.class) {
            var1.beginObject();
            var1.endObject();
         } else {
            this.moshi.adapter(this.toJsonType(var3), (Set)Util.NO_ANNOTATIONS).toJson(var1, var2);
         }

      }

      public String toString() {
         return "JsonAdapter(Object)";
      }
   }
}
