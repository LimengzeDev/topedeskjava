package com.squareup.moshi.internal;

import com.squareup.moshi.JsonAdapter;
import com.squareup.moshi.JsonClass;
import com.squareup.moshi.JsonQualifier;
import com.squareup.moshi.Moshi;
import com.squareup.moshi.Types;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.Set;
import javax.annotation.Nullable;

public final class Util {
   public static final Type[] EMPTY_TYPE_ARRAY = new Type[0];
   public static final Set<Annotation> NO_ANNOTATIONS = Collections.emptySet();

   private Util() {
   }

   public static Type canonicalize(Type var0) {
      if (var0 instanceof Class) {
         Class var1 = (Class)var0;
         Object var4 = var1;
         if (var1.isArray()) {
            var4 = new GenericArrayTypeImpl(canonicalize(var1.getComponentType()));
         }

         return (Type)var4;
      } else if (var0 instanceof ParameterizedType) {
         if (var0 instanceof ParameterizedTypeImpl) {
            return var0;
         } else {
            ParameterizedType var3 = (ParameterizedType)var0;
            return new ParameterizedTypeImpl(var3.getOwnerType(), var3.getRawType(), var3.getActualTypeArguments());
         }
      } else if (var0 instanceof GenericArrayType) {
         return (Type)(var0 instanceof GenericArrayTypeImpl ? var0 : new GenericArrayTypeImpl(((GenericArrayType)var0).getGenericComponentType()));
      } else if (var0 instanceof WildcardType) {
         if (var0 instanceof WildcardTypeImpl) {
            return var0;
         } else {
            WildcardType var2 = (WildcardType)var0;
            return new WildcardTypeImpl(var2.getUpperBounds(), var2.getLowerBounds());
         }
      } else {
         return var0;
      }
   }

   static void checkNotPrimitive(Type var0) {
      if (var0 instanceof Class && ((Class)var0).isPrimitive()) {
         StringBuilder var1 = new StringBuilder();
         var1.append("Unexpected primitive ");
         var1.append(var0);
         var1.append(". Use the boxed type.");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   @Nullable
   static Class<?> declaringClassOf(TypeVariable<?> var0) {
      GenericDeclaration var1 = var0.getGenericDeclaration();
      Class var2;
      if (var1 instanceof Class) {
         var2 = (Class)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   @Nullable
   public static JsonAdapter<?> generatedAdapter(Moshi var0, Type var1, Class<?> var2) {
      JsonClass var3 = (JsonClass)var2.getAnnotation(JsonClass.class);
      if (var3 != null && var3.generateAdapter()) {
         StringBuilder var13 = new StringBuilder();
         var13.append(var2.getName().replace("$", "_"));
         var13.append("JsonAdapter");
         String var14 = var13.toString();

         StringBuilder var9;
         try {
            Class var15 = Class.forName(var14, true, var2.getClassLoader());
            if (var1 instanceof ParameterizedType) {
               Constructor var16 = var15.getDeclaredConstructor(Moshi.class, Type[].class);
               var16.setAccessible(true);
               return ((JsonAdapter)var16.newInstance(var0, ((ParameterizedType)var1).getActualTypeArguments())).nullSafe();
            } else {
               Constructor var12 = var15.getDeclaredConstructor(Moshi.class);
               var12.setAccessible(true);
               JsonAdapter var11 = ((JsonAdapter)var12.newInstance(var0)).nullSafe();
               return var11;
            }
         } catch (ClassNotFoundException var4) {
            var9 = new StringBuilder();
            var9.append("Failed to find the generated JsonAdapter class for ");
            var9.append(var2);
            throw new RuntimeException(var9.toString(), var4);
         } catch (NoSuchMethodException var5) {
            var9 = new StringBuilder();
            var9.append("Failed to find the generated JsonAdapter constructor for ");
            var9.append(var2);
            throw new RuntimeException(var9.toString(), var5);
         } catch (IllegalAccessException var6) {
            StringBuilder var10 = new StringBuilder();
            var10.append("Failed to access the generated JsonAdapter for ");
            var10.append(var2);
            throw new RuntimeException(var10.toString(), var6);
         } catch (InstantiationException var7) {
            var9 = new StringBuilder();
            var9.append("Failed to instantiate the generated JsonAdapter for ");
            var9.append(var2);
            throw new RuntimeException(var9.toString(), var7);
         } catch (InvocationTargetException var8) {
            throw rethrowCause(var8);
         }
      } else {
         return null;
      }
   }

   public static Type getGenericSupertype(Type var0, Class<?> var1, Class<?> var2) {
      if (var2 == var1) {
         return var0;
      } else {
         if (var2.isInterface()) {
            Class[] var5 = var1.getInterfaces();
            int var3 = 0;

            for(int var4 = var5.length; var3 < var4; ++var3) {
               if (var5[var3] == var2) {
                  return var1.getGenericInterfaces()[var3];
               }

               if (var2.isAssignableFrom(var5[var3])) {
                  return getGenericSupertype(var1.getGenericInterfaces()[var3], var5[var3], var2);
               }
            }
         }

         if (!var1.isInterface()) {
            while(var1 != Object.class) {
               Class var6 = var1.getSuperclass();
               if (var6 == var2) {
                  return var1.getGenericSuperclass();
               }

               if (var2.isAssignableFrom(var6)) {
                  return getGenericSupertype(var1.getGenericSuperclass(), var6, var2);
               }

               var1 = var6;
            }
         }

         return var2;
      }
   }

   public static boolean hasNullable(Annotation[] var0) {
      int var2 = var0.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         if (var0[var1].annotationType().getSimpleName().equals("Nullable")) {
            return true;
         }
      }

      return false;
   }

   static int hashCodeOrZero(@Nullable Object var0) {
      int var1;
      if (var0 != null) {
         var1 = var0.hashCode();
      } else {
         var1 = 0;
      }

      return var1;
   }

   static int indexOf(Object[] var0, Object var1) {
      for(int var2 = 0; var2 < var0.length; ++var2) {
         if (var1.equals(var0[var2])) {
            return var2;
         }
      }

      throw new NoSuchElementException();
   }

   public static boolean isAnnotationPresent(Set<? extends Annotation> var0, Class<? extends Annotation> var1) {
      if (var0.isEmpty()) {
         return false;
      } else {
         Iterator var2 = var0.iterator();

         do {
            if (!var2.hasNext()) {
               return false;
            }
         } while(((Annotation)var2.next()).annotationType() != var1);

         return true;
      }
   }

   public static boolean isPlatformType(Class<?> var0) {
      String var2 = var0.getName();
      boolean var1;
      if (!var2.startsWith("android.") && !var2.startsWith("androidx.") && !var2.startsWith("java.") && !var2.startsWith("javax.") && !var2.startsWith("kotlin.") && !var2.startsWith("scala.")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static Set<? extends Annotation> jsonAnnotations(AnnotatedElement var0) {
      return jsonAnnotations(var0.getAnnotations());
   }

   public static Set<? extends Annotation> jsonAnnotations(Annotation[] var0) {
      int var2 = var0.length;
      LinkedHashSet var3 = null;

      LinkedHashSet var4;
      for(int var1 = 0; var1 < var2; var3 = var4) {
         Annotation var5 = var0[var1];
         var4 = var3;
         if (var5.annotationType().isAnnotationPresent(JsonQualifier.class)) {
            var4 = var3;
            if (var3 == null) {
               var4 = new LinkedHashSet();
            }

            var4.add(var5);
         }

         ++var1;
      }

      Set var6;
      if (var3 != null) {
         var6 = Collections.unmodifiableSet(var3);
      } else {
         var6 = NO_ANNOTATIONS;
      }

      return var6;
   }

   public static Type resolve(Type var0, Class<?> var1, Type var2) {
      while(true) {
         if (var2 instanceof TypeVariable) {
            TypeVariable var25 = (TypeVariable)var2;
            var2 = resolveTypeVariable(var0, var1, var25);
            if (var2 != var25) {
               continue;
            }

            return var2;
         }

         Object var14;
         if (var2 instanceof Class) {
            Class var8 = (Class)var2;
            if (var8.isArray()) {
               Class var19 = var8.getComponentType();
               var0 = resolve(var0, var1, var19);
               if (var19 == var0) {
                  var14 = var8;
               } else {
                  var14 = Types.arrayOf(var0);
               }

               return (Type)var14;
            }
         }

         Type var22;
         if (var2 instanceof GenericArrayType) {
            GenericArrayType var18 = (GenericArrayType)var2;
            var22 = var18.getGenericComponentType();
            var0 = resolve(var0, var1, var22);
            GenericArrayType var15;
            if (var22 == var0) {
               var15 = var18;
            } else {
               var15 = Types.arrayOf(var0);
            }

            return var15;
         }

         boolean var7 = var2 instanceof ParameterizedType;
         int var5 = 0;
         if (var7) {
            ParameterizedType var21 = (ParameterizedType)var2;
            var2 = var21.getOwnerType();
            Type var23 = resolve(var0, var1, var2);
            boolean var3;
            if (var23 != var2) {
               var3 = true;
            } else {
               var3 = false;
            }

            Type[] var17 = var21.getActualTypeArguments();

            Type[] var24;
            for(int var6 = var17.length; var5 < var6; var17 = var24) {
               Type var11 = resolve(var0, var1, var17[var5]);
               boolean var4 = var3;
               var24 = var17;
               if (var11 != var17[var5]) {
                  var4 = var3;
                  var24 = var17;
                  if (!var3) {
                     var24 = (Type[])var17.clone();
                     var4 = true;
                  }

                  var24[var5] = var11;
               }

               ++var5;
               var3 = var4;
            }

            var14 = var21;
            if (var3) {
               var14 = new ParameterizedTypeImpl(var23, var21.getRawType(), var17);
            }

            return (Type)var14;
         }

         Object var20 = var2;
         if (var2 instanceof WildcardType) {
            WildcardType var16 = (WildcardType)var2;
            Type[] var10 = var16.getLowerBounds();
            Type[] var9 = var16.getUpperBounds();
            if (var10.length == 1) {
               var0 = resolve(var0, var1, var10[0]);
               var20 = var16;
               if (var0 != var10[0]) {
                  return Types.supertypeOf(var0);
               }
            } else {
               var20 = var16;
               if (var9.length == 1) {
                  var22 = var9[0];

                  try {
                     var0 = resolve(var0, var1, var22);
                  } finally {
                     ;
                  }

                  var20 = var16;
                  if (var0 != var9[0]) {
                     return Types.subtypeOf(var0);
                  }
               }
            }
         }

         return (Type)var20;
      }
   }

   static Type resolveTypeVariable(Type var0, Class<?> var1, TypeVariable<?> var2) {
      Class var4 = declaringClassOf(var2);
      if (var4 == null) {
         return var2;
      } else {
         var0 = getGenericSupertype(var0, var1, var4);
         if (var0 instanceof ParameterizedType) {
            int var3 = indexOf(var4.getTypeParameters(), var2);
            return ((ParameterizedType)var0).getActualTypeArguments()[var3];
         } else {
            return var2;
         }
      }
   }

   public static RuntimeException rethrowCause(InvocationTargetException var0) {
      Throwable var1 = var0.getTargetException();
      if (!(var1 instanceof RuntimeException)) {
         if (var1 instanceof Error) {
            throw (Error)var1;
         } else {
            throw new RuntimeException(var1);
         }
      } else {
         throw (RuntimeException)var1;
      }
   }

   public static String typeAnnotatedWithAnnotations(Type var0, Set<? extends Annotation> var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append(var0);
      String var3;
      if (var1.isEmpty()) {
         var3 = " (with no annotations)";
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(" annotated ");
         var4.append(var1);
         var3 = var4.toString();
      }

      var2.append(var3);
      return var2.toString();
   }

   static String typeToString(Type var0) {
      String var1;
      if (var0 instanceof Class) {
         var1 = ((Class)var0).getName();
      } else {
         var1 = var0.toString();
      }

      return var1;
   }

   public static boolean typesMatch(Type var0, Type var1) {
      return Types.equals(var0, var1);
   }

   public static final class GenericArrayTypeImpl implements GenericArrayType {
      private final Type componentType;

      public GenericArrayTypeImpl(Type var1) {
         this.componentType = Util.canonicalize(var1);
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof GenericArrayType && Types.equals(this, (GenericArrayType)var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public Type getGenericComponentType() {
         return this.componentType;
      }

      public int hashCode() {
         return this.componentType.hashCode();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append(Util.typeToString(this.componentType));
         var1.append("[]");
         return var1.toString();
      }
   }

   public static final class ParameterizedTypeImpl implements ParameterizedType {
      @Nullable
      private final Type ownerType;
      private final Type rawType;
      public final Type[] typeArguments;

      public ParameterizedTypeImpl(@Nullable Type var1, Type var2, Type... var3) {
         if (var2 instanceof Class) {
            Class var5 = ((Class)var2).getEnclosingClass();
            if (var1 != null) {
               if (var5 == null || Types.getRawType(var1) != var5) {
                  StringBuilder var8 = new StringBuilder();
                  var8.append("unexpected owner type for ");
                  var8.append(var2);
                  var8.append(": ");
                  var8.append(var1);
                  throw new IllegalArgumentException(var8.toString());
               }
            } else if (var5 != null) {
               StringBuilder var7 = new StringBuilder();
               var7.append("unexpected owner type for ");
               var7.append(var2);
               var7.append(": null");
               throw new IllegalArgumentException(var7.toString());
            }
         }

         if (var1 == null) {
            var1 = null;
         } else {
            var1 = Util.canonicalize(var1);
         }

         this.ownerType = var1;
         this.rawType = Util.canonicalize(var2);
         this.typeArguments = (Type[])var3.clone();
         int var4 = 0;

         while(true) {
            Type[] var6 = this.typeArguments;
            if (var4 >= var6.length) {
               return;
            }

            Objects.requireNonNull(var6[var4]);
            Util.checkNotPrimitive(var6[var4]);
            var6 = this.typeArguments;
            var6[var4] = Util.canonicalize(var6[var4]);
            ++var4;
         }
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof ParameterizedType && Types.equals(this, (ParameterizedType)var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public Type[] getActualTypeArguments() {
         return (Type[])this.typeArguments.clone();
      }

      @Nullable
      public Type getOwnerType() {
         return this.ownerType;
      }

      public Type getRawType() {
         return this.rawType;
      }

      public int hashCode() {
         return Arrays.hashCode(this.typeArguments) ^ this.rawType.hashCode() ^ Util.hashCodeOrZero(this.ownerType);
      }

      public String toString() {
         int var2 = this.typeArguments.length;
         int var1 = 1;
         StringBuilder var3 = new StringBuilder((var2 + 1) * 30);
         var3.append(Util.typeToString(this.rawType));
         if (this.typeArguments.length == 0) {
            return var3.toString();
         } else {
            var3.append("<");
            var3.append(Util.typeToString(this.typeArguments[0]));

            while(var1 < this.typeArguments.length) {
               var3.append(", ");
               var3.append(Util.typeToString(this.typeArguments[var1]));
               ++var1;
            }

            var3.append(">");
            return var3.toString();
         }
      }
   }

   public static final class WildcardTypeImpl implements WildcardType {
      @Nullable
      private final Type lowerBound;
      private final Type upperBound;

      public WildcardTypeImpl(Type[] var1, Type[] var2) {
         if (var2.length <= 1) {
            if (var1.length == 1) {
               if (var2.length == 1) {
                  Objects.requireNonNull(var2[0]);
                  Util.checkNotPrimitive(var2[0]);
                  if (var1[0] != Object.class) {
                     throw new IllegalArgumentException();
                  }

                  this.lowerBound = Util.canonicalize(var2[0]);
                  this.upperBound = Object.class;
               } else {
                  Objects.requireNonNull(var1[0]);
                  Util.checkNotPrimitive(var1[0]);
                  this.lowerBound = null;
                  this.upperBound = Util.canonicalize(var1[0]);
               }

            } else {
               throw new IllegalArgumentException();
            }
         } else {
            throw new IllegalArgumentException();
         }
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof WildcardType && Types.equals(this, (WildcardType)var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public Type[] getLowerBounds() {
         Type var2 = this.lowerBound;
         Type[] var1;
         if (var2 != null) {
            var1 = new Type[]{var2};
         } else {
            var1 = Util.EMPTY_TYPE_ARRAY;
         }

         return var1;
      }

      public Type[] getUpperBounds() {
         return new Type[]{this.upperBound};
      }

      public int hashCode() {
         Type var2 = this.lowerBound;
         int var1;
         if (var2 != null) {
            var1 = var2.hashCode() + 31;
         } else {
            var1 = 1;
         }

         return var1 ^ this.upperBound.hashCode() + 31;
      }

      public String toString() {
         StringBuilder var1;
         if (this.lowerBound != null) {
            var1 = new StringBuilder();
            var1.append("? super ");
            var1.append(Util.typeToString(this.lowerBound));
            return var1.toString();
         } else if (this.upperBound == Object.class) {
            return "?";
         } else {
            var1 = new StringBuilder();
            var1.append("? extends ");
            var1.append(Util.typeToString(this.upperBound));
            return var1.toString();
         }
      }
   }
}
