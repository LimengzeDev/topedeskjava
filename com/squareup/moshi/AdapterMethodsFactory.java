package com.squareup.moshi;

import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import javax.annotation.Nullable;

final class AdapterMethodsFactory implements JsonAdapter.Factory {
   private final List<AdapterMethod> fromAdapters;
   private final List<AdapterMethod> toAdapters;

   AdapterMethodsFactory(List<AdapterMethod> var1, List<AdapterMethod> var2) {
      this.toAdapters = var1;
      this.fromAdapters = var2;
   }

   static AdapterMethod fromAdapter(Object var0, Method var1) {
      var1.setAccessible(true);
      Type var5 = var1.getGenericReturnType();
      Set var6 = Util.jsonAnnotations((AnnotatedElement)var1);
      Type[] var4 = var1.getGenericParameterTypes();
      Annotation[][] var3 = var1.getParameterAnnotations();
      if (var4.length >= 1 && var4[0] == JsonReader.class && var5 != Void.TYPE && parametersAreJsonAdapters(1, var4)) {
         return new AdapterMethod(var5, var6, var0, var1, var4.length, 1, true) {
            public Object fromJson(Moshi var1, JsonReader var2) throws IOException, InvocationTargetException {
               return this.invoke(var2);
            }
         };
      } else if (var4.length == 1 && var5 != Void.TYPE) {
         Set var7 = Util.jsonAnnotations(var3[0]);
         boolean var2 = Util.hasNullable(var3[0]);
         return new AdapterMethod(var5, var6, var0, var1, var4.length, 1, var2, var4, var5, var7, var6) {
            JsonAdapter<Object> delegate;
            final Type[] val$parameterTypes;
            final Set val$qualifierAnnotations;
            final Type val$returnType;
            final Set val$returnTypeAnnotations;

            {
               this.val$parameterTypes = var8;
               this.val$returnType = var9;
               this.val$qualifierAnnotations = var10;
               this.val$returnTypeAnnotations = var11;
            }

            public void bind(Moshi var1, JsonAdapter.Factory var2) {
               super.bind(var1, var2);
               JsonAdapter var3;
               if (Types.equals(this.val$parameterTypes[0], this.val$returnType) && this.val$qualifierAnnotations.equals(this.val$returnTypeAnnotations)) {
                  var3 = var1.nextAdapter(var2, this.val$parameterTypes[0], this.val$qualifierAnnotations);
               } else {
                  var3 = var1.adapter(this.val$parameterTypes[0], this.val$qualifierAnnotations);
               }

               this.delegate = var3;
            }

            public Object fromJson(Moshi var1, JsonReader var2) throws IOException, InvocationTargetException {
               return this.invoke(this.delegate.fromJson(var2));
            }
         };
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("Unexpected signature for ");
         var8.append(var1);
         var8.append(".\n@FromJson method signatures may have one of the following structures:\n    <any access modifier> R fromJson(JsonReader jsonReader) throws <any>;\n    <any access modifier> R fromJson(JsonReader jsonReader, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R fromJson(T value) throws <any>;\n");
         throw new IllegalArgumentException(var8.toString());
      }
   }

   @Nullable
   private static AdapterMethod get(List<AdapterMethod> var0, Type var1, Set<? extends Annotation> var2) {
      int var4 = var0.size();

      for(int var3 = 0; var3 < var4; ++var3) {
         AdapterMethod var5 = (AdapterMethod)var0.get(var3);
         if (Types.equals(var5.type, var1) && var5.annotations.equals(var2)) {
            return var5;
         }
      }

      return null;
   }

   public static AdapterMethodsFactory get(Object var0) {
      ArrayList var5 = new ArrayList();
      ArrayList var4 = new ArrayList();

      for(Class var3 = var0.getClass(); var3 != Object.class; var3 = var3.getSuperclass()) {
         Method[] var6 = var3.getDeclaredMethods();
         int var2 = var6.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            Method var9 = var6[var1];
            AdapterMethod var7;
            AdapterMethod var8;
            StringBuilder var10;
            if (var9.isAnnotationPresent(ToJson.class)) {
               var8 = toAdapter(var0, var9);
               var7 = get(var5, var8.type, var8.annotations);
               if (var7 != null) {
                  var10 = new StringBuilder();
                  var10.append("Conflicting @ToJson methods:\n    ");
                  var10.append(var7.method);
                  var10.append("\n    ");
                  var10.append(var8.method);
                  throw new IllegalArgumentException(var10.toString());
               }

               var5.add(var8);
            }

            if (var9.isAnnotationPresent(FromJson.class)) {
               var8 = fromAdapter(var0, var9);
               var7 = get(var4, var8.type, var8.annotations);
               if (var7 != null) {
                  var10 = new StringBuilder();
                  var10.append("Conflicting @FromJson methods:\n    ");
                  var10.append(var7.method);
                  var10.append("\n    ");
                  var10.append(var8.method);
                  throw new IllegalArgumentException(var10.toString());
               }

               var4.add(var8);
            }
         }
      }

      if (var5.isEmpty() && var4.isEmpty()) {
         StringBuilder var11 = new StringBuilder();
         var11.append("Expected at least one @ToJson or @FromJson method on ");
         var11.append(var0.getClass().getName());
         throw new IllegalArgumentException(var11.toString());
      } else {
         return new AdapterMethodsFactory(var5, var4);
      }
   }

   private static boolean parametersAreJsonAdapters(int var0, Type[] var1) {
      for(int var2 = var1.length; var0 < var2; ++var0) {
         if (!(var1[var0] instanceof ParameterizedType)) {
            return false;
         }

         if (((ParameterizedType)var1[var0]).getRawType() != JsonAdapter.class) {
            return false;
         }
      }

      return true;
   }

   static AdapterMethod toAdapter(Object var0, Method var1) {
      var1.setAccessible(true);
      Type var6 = var1.getGenericReturnType();
      Type[] var3 = var1.getGenericParameterTypes();
      Annotation[][] var7 = var1.getParameterAnnotations();
      Set var4;
      if (var3.length >= 2 && var3[0] == JsonWriter.class && var6 == Void.TYPE && parametersAreJsonAdapters(2, var3)) {
         var4 = Util.jsonAnnotations(var7[1]);
         return new AdapterMethod(var3[1], var4, var0, var1, var3.length, 2, true) {
            public void toJson(Moshi var1, JsonWriter var2, @Nullable Object var3) throws IOException, InvocationTargetException {
               this.invoke(var2, var3);
            }
         };
      } else if (var3.length == 1 && var6 != Void.TYPE) {
         var4 = Util.jsonAnnotations((AnnotatedElement)var1);
         Set var5 = Util.jsonAnnotations(var7[0]);
         boolean var2 = Util.hasNullable(var7[0]);
         return new AdapterMethod(var3[0], var5, var0, var1, var3.length, 1, var2, var3, var6, var5, var4) {
            private JsonAdapter<Object> delegate;
            final Type[] val$parameterTypes;
            final Set val$qualifierAnnotations;
            final Type val$returnType;
            final Set val$returnTypeAnnotations;

            {
               this.val$parameterTypes = var8;
               this.val$returnType = var9;
               this.val$qualifierAnnotations = var10;
               this.val$returnTypeAnnotations = var11;
            }

            public void bind(Moshi var1, JsonAdapter.Factory var2) {
               super.bind(var1, var2);
               JsonAdapter var3;
               if (Types.equals(this.val$parameterTypes[0], this.val$returnType) && this.val$qualifierAnnotations.equals(this.val$returnTypeAnnotations)) {
                  var3 = var1.nextAdapter(var2, this.val$returnType, this.val$returnTypeAnnotations);
               } else {
                  var3 = var1.adapter(this.val$returnType, this.val$returnTypeAnnotations);
               }

               this.delegate = var3;
            }

            public void toJson(Moshi var1, JsonWriter var2, @Nullable Object var3) throws IOException, InvocationTargetException {
               Object var4 = this.invoke(var3);
               this.delegate.toJson(var2, var4);
            }
         };
      } else {
         StringBuilder var8 = new StringBuilder();
         var8.append("Unexpected signature for ");
         var8.append(var1);
         var8.append(".\n@ToJson method signatures may have one of the following structures:\n    <any access modifier> void toJson(JsonWriter writer, T value) throws <any>;\n    <any access modifier> void toJson(JsonWriter writer, T value, JsonAdapter<any> delegate, <any more delegates>) throws <any>;\n    <any access modifier> R toJson(T value) throws <any>;\n");
         throw new IllegalArgumentException(var8.toString());
      }
   }

   @Nullable
   public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
      AdapterMethod var5 = get(this.toAdapters, var1, var2);
      AdapterMethod var6 = get(this.fromAdapters, var1, var2);
      JsonAdapter var4 = null;
      if (var5 == null && var6 == null) {
         return null;
      } else {
         if (var5 == null || var6 == null) {
            try {
               var4 = var3.nextAdapter(this, var1, var2);
            } catch (IllegalArgumentException var7) {
               String var9;
               if (var5 == null) {
                  var9 = "@ToJson";
               } else {
                  var9 = "@FromJson";
               }

               StringBuilder var8 = new StringBuilder();
               var8.append("No ");
               var8.append(var9);
               var8.append(" adapter for ");
               var8.append(Util.typeAnnotatedWithAnnotations(var1, var2));
               throw new IllegalArgumentException(var8.toString(), var7);
            }
         }

         if (var5 != null) {
            var5.bind(var3, this);
         }

         if (var6 != null) {
            var6.bind(var3, this);
         }

         return new JsonAdapter<Object>(this, var5, var4, var3, var6, var2, var1) {
            final AdapterMethodsFactory this$0;
            final Set val$annotations;
            final JsonAdapter val$delegate;
            final AdapterMethod val$fromAdapter;
            final Moshi val$moshi;
            final AdapterMethod val$toAdapter;
            final Type val$type;

            {
               this.this$0 = var1;
               this.val$toAdapter = var2;
               this.val$delegate = var3;
               this.val$moshi = var4;
               this.val$fromAdapter = var5;
               this.val$annotations = var6;
               this.val$type = var7;
            }

            @Nullable
            public Object fromJson(JsonReader var1) throws IOException {
               AdapterMethod var2 = this.val$fromAdapter;
               if (var2 == null) {
                  return this.val$delegate.fromJson(var1);
               } else if (!var2.nullable && var1.peek() == JsonReader.Token.NULL) {
                  var1.nextNull();
                  return null;
               } else {
                  try {
                     Object var6 = this.val$fromAdapter.fromJson(this.val$moshi, var1);
                     return var6;
                  } catch (InvocationTargetException var4) {
                     Throwable var5 = var4.getCause();
                     if (var5 instanceof IOException) {
                        throw (IOException)var5;
                     } else {
                        StringBuilder var3 = new StringBuilder();
                        var3.append(var5);
                        var3.append(" at ");
                        var3.append(var1.getPath());
                        throw new JsonDataException(var3.toString(), var5);
                     }
                  }
               }
            }

            public void toJson(JsonWriter var1, @Nullable Object var2) throws IOException {
               AdapterMethod var3 = this.val$toAdapter;
               if (var3 == null) {
                  this.val$delegate.toJson(var1, var2);
               } else if (!var3.nullable && var2 == null) {
                  var1.nullValue();
               } else {
                  try {
                     this.val$toAdapter.toJson(this.val$moshi, var1, var2);
                  } catch (InvocationTargetException var4) {
                     Throwable var6 = var4.getCause();
                     if (var6 instanceof IOException) {
                        throw (IOException)var6;
                     }

                     StringBuilder var5 = new StringBuilder();
                     var5.append(var6);
                     var5.append(" at ");
                     var5.append(var1.getPath());
                     throw new JsonDataException(var5.toString(), var6);
                  }
               }

            }

            public String toString() {
               StringBuilder var1 = new StringBuilder();
               var1.append("JsonAdapter");
               var1.append(this.val$annotations);
               var1.append("(");
               var1.append(this.val$type);
               var1.append(")");
               return var1.toString();
            }
         };
      }
   }

   abstract static class AdapterMethod {
      final Object adapter;
      final int adaptersOffset;
      final Set<? extends Annotation> annotations;
      final JsonAdapter<?>[] jsonAdapters;
      final Method method;
      final boolean nullable;
      final Type type;

      AdapterMethod(Type var1, Set<? extends Annotation> var2, Object var3, Method var4, int var5, int var6, boolean var7) {
         this.type = Util.canonicalize(var1);
         this.annotations = var2;
         this.adapter = var3;
         this.method = var4;
         this.adaptersOffset = var6;
         this.jsonAdapters = new JsonAdapter[var5 - var6];
         this.nullable = var7;
      }

      public void bind(Moshi var1, JsonAdapter.Factory var2) {
         if (this.jsonAdapters.length > 0) {
            Type[] var9 = this.method.getGenericParameterTypes();
            Annotation[][] var8 = this.method.getParameterAnnotations();
            int var3 = this.adaptersOffset;

            for(int var4 = var9.length; var3 < var4; ++var3) {
               Type var10 = ((ParameterizedType)var9[var3]).getActualTypeArguments()[0];
               Set var6 = Util.jsonAnnotations(var8[var3]);
               JsonAdapter[] var7 = this.jsonAdapters;
               int var5 = this.adaptersOffset;
               JsonAdapter var11;
               if (Types.equals(this.type, var10) && this.annotations.equals(var6)) {
                  var11 = var1.nextAdapter(var2, var10, var6);
               } else {
                  var11 = var1.adapter(var10, var6);
               }

               var7[var3 - var5] = var11;
            }
         }

      }

      @Nullable
      public Object fromJson(Moshi var1, JsonReader var2) throws IOException, InvocationTargetException {
         throw new AssertionError();
      }

      @Nullable
      protected Object invoke(@Nullable Object var1) throws InvocationTargetException {
         JsonAdapter[] var2 = this.jsonAdapters;
         Object[] var3 = new Object[var2.length + 1];
         var3[0] = var1;
         System.arraycopy(var2, 0, var3, 1, var2.length);

         try {
            var1 = this.method.invoke(this.adapter, var3);
            return var1;
         } catch (IllegalAccessException var4) {
            throw new AssertionError();
         }
      }

      protected Object invoke(@Nullable Object var1, @Nullable Object var2) throws InvocationTargetException {
         JsonAdapter[] var4 = this.jsonAdapters;
         Object[] var3 = new Object[var4.length + 2];
         var3[0] = var1;
         var3[1] = var2;
         System.arraycopy(var4, 0, var3, 2, var4.length);

         try {
            var1 = this.method.invoke(this.adapter, var3);
            return var1;
         } catch (IllegalAccessException var5) {
            throw new AssertionError();
         }
      }

      public void toJson(Moshi var1, JsonWriter var2, @Nullable Object var3) throws IOException, InvocationTargetException {
         throw new AssertionError();
      }
   }
}
