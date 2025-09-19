package retrofit2;

import java.io.IOException;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.GenericDeclaration;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.NoSuchElementException;
import java.util.Objects;
import javax.annotation.Nullable;
import okhttp3.ResponseBody;
import okio.Buffer;

final class Utils {
   static final Type[] EMPTY_TYPE_ARRAY = new Type[0];

   private Utils() {
   }

   static ResponseBody buffer(ResponseBody var0) throws IOException {
      Buffer var1 = new Buffer();
      var0.source().readAll(var1);
      return ResponseBody.create(var0.contentType(), var0.contentLength(), var1);
   }

   static <T> T checkNotNull(@Nullable T var0, String var1) {
      Objects.requireNonNull(var0, var1);
      return var0;
   }

   static void checkNotPrimitive(Type var0) {
      if (var0 instanceof Class && ((Class)var0).isPrimitive()) {
         throw new IllegalArgumentException();
      }
   }

   @Nullable
   private static Class<?> declaringClassOf(TypeVariable<?> var0) {
      GenericDeclaration var1 = var0.getGenericDeclaration();
      Class var2;
      if (var1 instanceof Class) {
         var2 = (Class)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   static boolean equals(Type var0, Type var1) {
      boolean var4 = true;
      boolean var3 = true;
      boolean var2 = true;
      if (var0 == var1) {
         return true;
      } else if (var0 instanceof Class) {
         return var0.equals(var1);
      } else if (var0 instanceof ParameterizedType) {
         if (!(var1 instanceof ParameterizedType)) {
            return false;
         } else {
            ParameterizedType var10 = (ParameterizedType)var0;
            ParameterizedType var6 = (ParameterizedType)var1;
            var1 = var10.getOwnerType();
            Type var5 = var6.getOwnerType();
            if (var1 != var5 && (var1 == null || !var1.equals(var5)) || !var10.getRawType().equals(var6.getRawType()) || !Arrays.equals(var10.getActualTypeArguments(), var6.getActualTypeArguments())) {
               var2 = false;
            }

            return var2;
         }
      } else if (var0 instanceof GenericArrayType) {
         if (!(var1 instanceof GenericArrayType)) {
            return false;
         } else {
            GenericArrayType var9 = (GenericArrayType)var0;
            GenericArrayType var13 = (GenericArrayType)var1;
            return equals(var9.getGenericComponentType(), var13.getGenericComponentType());
         }
      } else if (var0 instanceof WildcardType) {
         if (!(var1 instanceof WildcardType)) {
            return false;
         } else {
            WildcardType var8 = (WildcardType)var0;
            WildcardType var12 = (WildcardType)var1;
            if (Arrays.equals(var8.getUpperBounds(), var12.getUpperBounds()) && Arrays.equals(var8.getLowerBounds(), var12.getLowerBounds())) {
               var2 = var4;
            } else {
               var2 = false;
            }

            return var2;
         }
      } else if (var0 instanceof TypeVariable) {
         if (!(var1 instanceof TypeVariable)) {
            return false;
         } else {
            TypeVariable var7 = (TypeVariable)var0;
            TypeVariable var11 = (TypeVariable)var1;
            if (var7.getGenericDeclaration() == var11.getGenericDeclaration() && var7.getName().equals(var11.getName())) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   static Type getGenericSupertype(Type var0, Class<?> var1, Class<?> var2) {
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

   static Type getParameterLowerBound(int var0, ParameterizedType var1) {
      Type var2 = var1.getActualTypeArguments()[var0];
      Type var3 = var2;
      if (var2 instanceof WildcardType) {
         var3 = ((WildcardType)var2).getLowerBounds()[0];
      }

      return var3;
   }

   static Type getParameterUpperBound(int var0, ParameterizedType var1) {
      Type[] var2 = var1.getActualTypeArguments();
      if (var0 >= 0 && var0 < var2.length) {
         Type var5 = var2[var0];
         Type var4 = var5;
         if (var5 instanceof WildcardType) {
            var4 = ((WildcardType)var5).getUpperBounds()[0];
         }

         return var4;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Index ");
         var3.append(var0);
         var3.append(" not in range [0,");
         var3.append(var2.length);
         var3.append(") for ");
         var3.append(var1);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   static Class<?> getRawType(Type var0) {
      checkNotNull(var0, "type == null");
      if (var0 instanceof Class) {
         return (Class)var0;
      } else if (var0 instanceof ParameterizedType) {
         var0 = ((ParameterizedType)var0).getRawType();
         if (var0 instanceof Class) {
            return (Class)var0;
         } else {
            throw new IllegalArgumentException();
         }
      } else if (var0 instanceof GenericArrayType) {
         return Array.newInstance(getRawType(((GenericArrayType)var0).getGenericComponentType()), 0).getClass();
      } else if (var0 instanceof TypeVariable) {
         return Object.class;
      } else if (var0 instanceof WildcardType) {
         return getRawType(((WildcardType)var0).getUpperBounds()[0]);
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
         var1.append(var0);
         var1.append("> is of type ");
         var1.append(var0.getClass().getName());
         throw new IllegalArgumentException(var1.toString());
      }
   }

   static Type getSupertype(Type var0, Class<?> var1, Class<?> var2) {
      if (var2.isAssignableFrom(var1)) {
         return resolve(var0, var1, getGenericSupertype(var0, var1, var2));
      } else {
         throw new IllegalArgumentException();
      }
   }

   static boolean hasUnresolvableType(@Nullable Type var0) {
      if (var0 instanceof Class) {
         return false;
      } else if (var0 instanceof ParameterizedType) {
         Type[] var5 = ((ParameterizedType)var0).getActualTypeArguments();
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            if (hasUnresolvableType(var5[var1])) {
               return true;
            }
         }

         return false;
      } else if (var0 instanceof GenericArrayType) {
         return hasUnresolvableType(((GenericArrayType)var0).getGenericComponentType());
      } else if (var0 instanceof TypeVariable) {
         return true;
      } else if (var0 instanceof WildcardType) {
         return true;
      } else {
         String var3;
         if (var0 == null) {
            var3 = "null";
         } else {
            var3 = var0.getClass().getName();
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
         var4.append(var0);
         var4.append("> is of type ");
         var4.append(var3);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   private static int indexOf(Object[] var0, Object var1) {
      for(int var2 = 0; var2 < var0.length; ++var2) {
         if (var1.equals(var0[var2])) {
            return var2;
         }
      }

      throw new NoSuchElementException();
   }

   static boolean isAnnotationPresent(Annotation[] var0, Class<? extends Annotation> var1) {
      int var3 = var0.length;

      for(int var2 = 0; var2 < var3; ++var2) {
         if (var1.isInstance(var0[var2])) {
            return true;
         }
      }

      return false;
   }

   static RuntimeException methodError(Method var0, String var1, Object... var2) {
      return methodError(var0, (Throwable)null, var1, var2);
   }

   static RuntimeException methodError(Method var0, @Nullable Throwable var1, String var2, Object... var3) {
      String var5 = String.format(var2, var3);
      StringBuilder var4 = new StringBuilder();
      var4.append(var5);
      var4.append("\n    for method ");
      var4.append(var0.getDeclaringClass().getSimpleName());
      var4.append(".");
      var4.append(var0.getName());
      return new IllegalArgumentException(var4.toString(), var1);
   }

   static RuntimeException parameterError(Method var0, int var1, String var2, Object... var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append(var2);
      var4.append(" (parameter #");
      var4.append(var1 + 1);
      var4.append(")");
      return methodError(var0, var4.toString(), var3);
   }

   static RuntimeException parameterError(Method var0, Throwable var1, int var2, String var3, Object... var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var3);
      var5.append(" (parameter #");
      var5.append(var2 + 1);
      var5.append(")");
      return methodError(var0, var1, var5.toString(), var4);
   }

   static Type resolve(Type var0, Class<?> var1, Type var2) {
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
                  var14 = new GenericArrayTypeImpl(var0);
               }

               return (Type)var14;
            }
         }

         Type var22;
         if (var2 instanceof GenericArrayType) {
            GenericArrayType var18 = (GenericArrayType)var2;
            var22 = var18.getGenericComponentType();
            var0 = resolve(var0, var1, var22);
            if (var22 == var0) {
               var14 = var18;
            } else {
               var14 = new GenericArrayTypeImpl(var0);
            }

            return (Type)var14;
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
                  return new WildcardTypeImpl(new Type[]{Object.class}, new Type[]{var0});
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
                     Type[] var15 = EMPTY_TYPE_ARRAY;
                     return new WildcardTypeImpl(new Type[]{var0}, var15);
                  }
               }
            }
         }

         return (Type)var20;
      }
   }

   private static Type resolveTypeVariable(Type var0, Class<?> var1, TypeVariable<?> var2) {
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

   static void throwIfFatal(Throwable var0) {
      if (!(var0 instanceof VirtualMachineError)) {
         if (!(var0 instanceof ThreadDeath)) {
            if (var0 instanceof LinkageError) {
               throw (LinkageError)var0;
            }
         } else {
            throw (ThreadDeath)var0;
         }
      } else {
         throw (VirtualMachineError)var0;
      }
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

   static <T> void validateServiceInterface(Class<T> var0) {
      if (var0.isInterface()) {
         if (var0.getInterfaces().length > 0) {
            throw new IllegalArgumentException("API interfaces must not extend other interfaces.");
         }
      } else {
         throw new IllegalArgumentException("API declarations must be interfaces.");
      }
   }

   private static final class GenericArrayTypeImpl implements GenericArrayType {
      private final Type componentType;

      GenericArrayTypeImpl(Type var1) {
         this.componentType = var1;
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof GenericArrayType && Utils.equals(this, (GenericArrayType)var1)) {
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
         var1.append(Utils.typeToString(this.componentType));
         var1.append("[]");
         return var1.toString();
      }
   }

   static final class ParameterizedTypeImpl implements ParameterizedType {
      @Nullable
      private final Type ownerType;
      private final Type rawType;
      private final Type[] typeArguments;

      ParameterizedTypeImpl(@Nullable Type var1, Type var2, Type... var3) {
         boolean var7 = var2 instanceof Class;
         byte var6 = 0;
         if (var7) {
            boolean var5 = true;
            boolean var4;
            if (var1 == null) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (((Class)var2).getEnclosingClass() != null) {
               var5 = false;
            }

            if (var4 != var5) {
               throw new IllegalArgumentException();
            }
         }

         int var10 = var3.length;

         for(int var9 = var6; var9 < var10; ++var9) {
            Type var8 = var3[var9];
            Utils.checkNotNull(var8, "typeArgument == null");
            Utils.checkNotPrimitive(var8);
         }

         this.ownerType = var1;
         this.rawType = var2;
         this.typeArguments = (Type[])var3.clone();
      }

      public boolean equals(Object var1) {
         boolean var2;
         if (var1 instanceof ParameterizedType && Utils.equals(this, (ParameterizedType)var1)) {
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
         int var3 = Arrays.hashCode(this.typeArguments);
         int var2 = this.rawType.hashCode();
         Type var4 = this.ownerType;
         int var1;
         if (var4 != null) {
            var1 = var4.hashCode();
         } else {
            var1 = 0;
         }

         return var3 ^ var2 ^ var1;
      }

      public String toString() {
         Type[] var3 = this.typeArguments;
         if (var3.length == 0) {
            return Utils.typeToString(this.rawType);
         } else {
            int var2 = var3.length;
            int var1 = 1;
            StringBuilder var4 = new StringBuilder((var2 + 1) * 30);
            var4.append(Utils.typeToString(this.rawType));
            var4.append("<");
            var4.append(Utils.typeToString(this.typeArguments[0]));

            while(var1 < this.typeArguments.length) {
               var4.append(", ");
               var4.append(Utils.typeToString(this.typeArguments[var1]));
               ++var1;
            }

            var4.append(">");
            return var4.toString();
         }
      }
   }

   private static final class WildcardTypeImpl implements WildcardType {
      @Nullable
      private final Type lowerBound;
      private final Type upperBound;

      WildcardTypeImpl(Type[] var1, Type[] var2) {
         if (var2.length <= 1) {
            if (var1.length == 1) {
               if (var2.length == 1) {
                  Objects.requireNonNull(var2[0]);
                  Utils.checkNotPrimitive(var2[0]);
                  if (var1[0] != Object.class) {
                     throw new IllegalArgumentException();
                  }

                  this.lowerBound = var2[0];
                  this.upperBound = Object.class;
               } else {
                  Objects.requireNonNull(var1[0]);
                  Utils.checkNotPrimitive(var1[0]);
                  this.lowerBound = null;
                  this.upperBound = var1[0];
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
         if (var1 instanceof WildcardType && Utils.equals(this, (WildcardType)var1)) {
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
            var1 = Utils.EMPTY_TYPE_ARRAY;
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
            var1.append(Utils.typeToString(this.lowerBound));
            return var1.toString();
         } else if (this.upperBound == Object.class) {
            return "?";
         } else {
            var1 = new StringBuilder();
            var1.append("? extends ");
            var1.append(Utils.typeToString(this.upperBound));
            return var1.toString();
         }
      }
   }
}
