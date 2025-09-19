package com.squareup.moshi;

import com.squareup.moshi.internal.Util;
import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Map;
import java.util.Set;
import java.util.TreeMap;
import javax.annotation.Nullable;

final class ClassJsonAdapter<T> extends JsonAdapter<T> {
   public static final JsonAdapter.Factory FACTORY = new JsonAdapter.Factory() {
      private void createFieldBindings(Moshi var1, Type var2, Map<String, FieldBinding<?>> var3) {
         Class var9 = Types.getRawType(var2);
         boolean var6 = Util.isPlatformType(var9);
         Field[] var8 = var9.getDeclaredFields();
         int var5 = var8.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            Field var10 = var8[var4];
            if (this.includeField(var6, var10.getModifiers())) {
               Type var12 = Util.resolve(var2, var9, var10.getGenericType());
               Set var11 = Util.jsonAnnotations((AnnotatedElement)var10);
               String var7 = var10.getName();
               JsonAdapter var14 = var1.adapter(var12, var11, var7);
               var10.setAccessible(true);
               Json var16 = (Json)var10.getAnnotation(Json.class);
               if (var16 != null) {
                  var7 = var16.name();
               }

               FieldBinding var13 = new FieldBinding(var7, var10, var14);
               FieldBinding var17 = (FieldBinding)var3.put(var7, var13);
               if (var17 != null) {
                  StringBuilder var15 = new StringBuilder();
                  var15.append("Conflicting fields:\n    ");
                  var15.append(var17.field);
                  var15.append("\n    ");
                  var15.append(var13.field);
                  throw new IllegalArgumentException(var15.toString());
               }
            }
         }

      }

      private boolean includeField(boolean var1, int var2) {
         boolean var5 = Modifier.isStatic(var2);
         boolean var4 = false;
         boolean var3 = var4;
         if (!var5) {
            if (Modifier.isTransient(var2)) {
               var3 = var4;
            } else {
               if (!Modifier.isPublic(var2) && !Modifier.isProtected(var2)) {
                  var3 = var4;
                  if (var1) {
                     return var3;
                  }
               }

               var3 = true;
            }
         }

         return var3;
      }

      @Nullable
      public JsonAdapter<?> create(Type var1, Set<? extends Annotation> var2, Moshi var3) {
         if (!(var1 instanceof Class) && !(var1 instanceof ParameterizedType)) {
            return null;
         } else {
            Class var4 = Types.getRawType(var1);
            if (!var4.isInterface() && !var4.isEnum()) {
               if (Util.isPlatformType(var4) && !Types.isAllowedPlatformType(var4)) {
                  StringBuilder var7 = new StringBuilder();
                  var7.append("Platform ");
                  var7.append(Util.typeAnnotatedWithAnnotations(var1, var2));
                  var7.append(" requires explicit JsonAdapter to be registered");
                  throw new IllegalArgumentException(var7.toString());
               } else if (!var2.isEmpty()) {
                  return null;
               } else {
                  StringBuilder var5;
                  if (var4.isAnonymousClass()) {
                     var5 = new StringBuilder();
                     var5.append("Cannot serialize anonymous class ");
                     var5.append(var4.getName());
                     throw new IllegalArgumentException(var5.toString());
                  } else if (var4.isLocalClass()) {
                     var5 = new StringBuilder();
                     var5.append("Cannot serialize local class ");
                     var5.append(var4.getName());
                     throw new IllegalArgumentException(var5.toString());
                  } else if (var4.getEnclosingClass() != null && !Modifier.isStatic(var4.getModifiers())) {
                     var5 = new StringBuilder();
                     var5.append("Cannot serialize non-static nested class ");
                     var5.append(var4.getName());
                     throw new IllegalArgumentException(var5.toString());
                  } else if (Modifier.isAbstract(var4.getModifiers())) {
                     var5 = new StringBuilder();
                     var5.append("Cannot serialize abstract class ");
                     var5.append(var4.getName());
                     throw new IllegalArgumentException(var5.toString());
                  } else {
                     ClassFactory var6 = ClassFactory.get(var4);

                     TreeMap var8;
                     for(var8 = new TreeMap(); var1 != Object.class; var1 = Types.getGenericSuperclass(var1)) {
                        this.createFieldBindings(var3, var1, var8);
                     }

                     return (new ClassJsonAdapter(var6, var8)).nullSafe();
                  }
               }
            } else {
               return null;
            }
         }
      }
   };
   private final ClassFactory<T> classFactory;
   private final FieldBinding<?>[] fieldsArray;
   private final JsonReader.Options options;

   ClassJsonAdapter(ClassFactory<T> var1, Map<String, FieldBinding<?>> var2) {
      this.classFactory = var1;
      this.fieldsArray = (FieldBinding[])var2.values().toArray(new FieldBinding[var2.size()]);
      this.options = JsonReader.Options.of((String[])var2.keySet().toArray(new String[var2.size()]));
   }

   public T fromJson(JsonReader var1) throws IOException {
      Object var3;
      try {
         var3 = this.classFactory.newInstance();
      } catch (InstantiationException var4) {
         throw new RuntimeException(var4);
      } catch (InvocationTargetException var5) {
         throw Util.rethrowCause(var5);
      } catch (IllegalAccessException var6) {
         throw new AssertionError();
      }

      boolean var10001;
      try {
         var1.beginObject();
      } catch (IllegalAccessException var10) {
         var10001 = false;
         throw new AssertionError();
      }

      while(true) {
         int var2;
         try {
            if (!var1.hasNext()) {
               break;
            }

            var2 = var1.selectName(this.options);
         } catch (IllegalAccessException var11) {
            var10001 = false;
            throw new AssertionError();
         }

         if (var2 == -1) {
            try {
               var1.skipName();
               var1.skipValue();
            } catch (IllegalAccessException var9) {
               var10001 = false;
               throw new AssertionError();
            }
         } else {
            try {
               this.fieldsArray[var2].read(var1, var3);
            } catch (IllegalAccessException var8) {
               var10001 = false;
               throw new AssertionError();
            }
         }
      }

      try {
         var1.endObject();
         return var3;
      } catch (IllegalAccessException var7) {
         var10001 = false;
         throw new AssertionError();
      }
   }

   public void toJson(JsonWriter var1, T var2) throws IOException {
      boolean var10001;
      int var4;
      FieldBinding[] var6;
      try {
         var1.beginObject();
         var6 = this.fieldsArray;
         var4 = var6.length;
      } catch (IllegalAccessException var9) {
         var10001 = false;
         throw new AssertionError();
      }

      for(int var3 = 0; var3 < var4; ++var3) {
         FieldBinding var5 = var6[var3];

         try {
            var1.name(var5.name);
            var5.write(var1, var2);
         } catch (IllegalAccessException var8) {
            var10001 = false;
            throw new AssertionError();
         }
      }

      try {
         var1.endObject();
      } catch (IllegalAccessException var7) {
         var10001 = false;
         throw new AssertionError();
      }
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("JsonAdapter(");
      var1.append(this.classFactory);
      var1.append(")");
      return var1.toString();
   }

   static class FieldBinding<T> {
      final JsonAdapter<T> adapter;
      final Field field;
      final String name;

      FieldBinding(String var1, Field var2, JsonAdapter<T> var3) {
         this.name = var1;
         this.field = var2;
         this.adapter = var3;
      }

      void read(JsonReader var1, Object var2) throws IOException, IllegalAccessException {
         Object var3 = this.adapter.fromJson(var1);
         this.field.set(var2, var3);
      }

      void write(JsonWriter var1, Object var2) throws IllegalAccessException, IOException {
         var2 = this.field.get(var2);
         this.adapter.toJson(var1, var2);
      }
   }
}
