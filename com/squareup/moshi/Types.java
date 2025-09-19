package com.squareup.moshi;

import com.squareup.moshi.internal.Util;
import java.lang.annotation.Annotation;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Proxy;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.lang.reflect.WildcardType;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import javax.annotation.CheckReturnValue;
import javax.annotation.Nullable;

@CheckReturnValue
public final class Types {
   private Types() {
   }

   static Type arrayComponentType(Type var0) {
      if (var0 instanceof GenericArrayType) {
         return ((GenericArrayType)var0).getGenericComponentType();
      } else {
         return var0 instanceof Class ? ((Class)var0).getComponentType() : null;
      }
   }

   public static GenericArrayType arrayOf(Type var0) {
      return new Util.GenericArrayTypeImpl(var0);
   }

   public static Type collectionElementType(Type var0, Class<?> var1) {
      Type var2 = getSupertype(var0, var1, Collection.class);
      var0 = var2;
      if (var2 instanceof WildcardType) {
         var0 = ((WildcardType)var2).getUpperBounds()[0];
      }

      return (Type)(var0 instanceof ParameterizedType ? ((ParameterizedType)var0).getActualTypeArguments()[0] : Object.class);
   }

   static <T extends Annotation> T createJsonQualifierImplementation(Class<T> var0) {
      StringBuilder var1;
      if (var0.isAnnotation()) {
         if (var0.isAnnotationPresent(JsonQualifier.class)) {
            if (var0.getDeclaredMethods().length == 0) {
               ClassLoader var3 = var0.getClassLoader();
               InvocationHandler var2 = new InvocationHandler(var0) {
                  final Class val$annotationType;

                  {
                     this.val$annotationType = var1;
                  }

                  public Object invoke(Object var1, Method var2, Object[] var3) throws Throwable {
                     String var6 = var2.getName();
                     var6.hashCode();
                     int var5 = var6.hashCode();
                     byte var4 = -1;
                     switch (var5) {
                        case -1776922004:
                           if (var6.equals("toString")) {
                              var4 = 0;
                           }
                           break;
                        case -1295482945:
                           if (var6.equals("equals")) {
                              var4 = 1;
                           }
                           break;
                        case 147696667:
                           if (var6.equals("hashCode")) {
                              var4 = 2;
                           }
                           break;
                        case 1444986633:
                           if (var6.equals("annotationType")) {
                              var4 = 3;
                           }
                     }

                     switch (var4) {
                        case 0:
                           StringBuilder var7 = new StringBuilder();
                           var7.append("@");
                           var7.append(this.val$annotationType.getName());
                           var7.append("()");
                           return var7.toString();
                        case 1:
                           var1 = var3[0];
                           return this.val$annotationType.isInstance(var1);
                        case 2:
                           return 0;
                        case 3:
                           return this.val$annotationType;
                        default:
                           return var2.invoke(var1, var3);
                     }
                  }
               };
               return (Annotation)Proxy.newProxyInstance(var3, new Class[]{var0}, var2);
            } else {
               var1 = new StringBuilder();
               var1.append(var0);
               var1.append(" must not declare methods.");
               throw new IllegalArgumentException(var1.toString());
            }
         } else {
            var1 = new StringBuilder();
            var1.append(var0);
            var1.append(" must have @JsonQualifier.");
            throw new IllegalArgumentException(var1.toString());
         }
      } else {
         var1 = new StringBuilder();
         var1.append(var0);
         var1.append(" must be an annotation.");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   public static boolean equals(@Nullable Type var0, @Nullable Type var1) {
      boolean var4 = true;
      boolean var2 = true;
      boolean var3 = true;
      if (var0 == var1) {
         return true;
      } else if (var0 instanceof Class) {
         return var1 instanceof GenericArrayType ? equals(((Class)var0).getComponentType(), ((GenericArrayType)var1).getGenericComponentType()) : var0.equals(var1);
      } else if (var0 instanceof ParameterizedType) {
         if (!(var1 instanceof ParameterizedType)) {
            return false;
         } else {
            ParameterizedType var5 = (ParameterizedType)var0;
            ParameterizedType var6 = (ParameterizedType)var1;
            Type[] var10;
            if (var5 instanceof Util.ParameterizedTypeImpl) {
               var10 = ((Util.ParameterizedTypeImpl)var5).typeArguments;
            } else {
               var10 = var5.getActualTypeArguments();
            }

            Type[] var14;
            if (var6 instanceof Util.ParameterizedTypeImpl) {
               var14 = ((Util.ParameterizedTypeImpl)var6).typeArguments;
            } else {
               var14 = var6.getActualTypeArguments();
            }

            if (equals(var5.getOwnerType(), var6.getOwnerType()) && var5.getRawType().equals(var6.getRawType()) && Arrays.equals(var10, var14)) {
               var2 = var3;
            } else {
               var2 = false;
            }

            return var2;
         }
      } else if (var0 instanceof GenericArrayType) {
         if (var1 instanceof Class) {
            return equals(((Class)var1).getComponentType(), ((GenericArrayType)var0).getGenericComponentType());
         } else if (!(var1 instanceof GenericArrayType)) {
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
            if (var7.getGenericDeclaration() != var11.getGenericDeclaration() || !var7.getName().equals(var11.getName())) {
               var2 = false;
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   public static Set<? extends Annotation> getFieldJsonQualifierAnnotations(Class<?> var0, String var1) {
      NoSuchFieldException var10000;
      label40: {
         int var3;
         LinkedHashSet var5;
         Annotation[] var10;
         boolean var10001;
         try {
            Field var4 = var0.getDeclaredField(var1);
            var4.setAccessible(true);
            var10 = var4.getDeclaredAnnotations();
            var5 = new LinkedHashSet(var10.length);
            var3 = var10.length;
         } catch (NoSuchFieldException var9) {
            var10000 = var9;
            var10001 = false;
            break label40;
         }

         for(int var2 = 0; var2 < var3; ++var2) {
            Annotation var6 = var10[var2];

            try {
               if (var6.annotationType().isAnnotationPresent(JsonQualifier.class)) {
                  var5.add(var6);
               }
            } catch (NoSuchFieldException var8) {
               var10000 = var8;
               var10001 = false;
               break label40;
            }
         }

         try {
            Set var12 = Collections.unmodifiableSet(var5);
            return var12;
         } catch (NoSuchFieldException var7) {
            var10000 = var7;
            var10001 = false;
         }
      }

      NoSuchFieldException var11 = var10000;
      StringBuilder var13 = new StringBuilder();
      var13.append("Could not access field ");
      var13.append(var1);
      var13.append(" on class ");
      var13.append(var0.getCanonicalName());
      throw new IllegalArgumentException(var13.toString(), var11);
   }

   static Type getGenericSuperclass(Type var0) {
      Class var1 = getRawType(var0);
      return Util.resolve(var0, var1, var1.getGenericSuperclass());
   }

   public static Class<?> getRawType(Type var0) {
      if (var0 instanceof Class) {
         return (Class)var0;
      } else if (var0 instanceof ParameterizedType) {
         return (Class)((ParameterizedType)var0).getRawType();
      } else if (var0 instanceof GenericArrayType) {
         return Array.newInstance(getRawType(((GenericArrayType)var0).getGenericComponentType()), 0).getClass();
      } else if (var0 instanceof TypeVariable) {
         return Object.class;
      } else if (var0 instanceof WildcardType) {
         return getRawType(((WildcardType)var0).getUpperBounds()[0]);
      } else {
         String var1;
         if (var0 == null) {
            var1 = "null";
         } else {
            var1 = var0.getClass().getName();
         }

         StringBuilder var2 = new StringBuilder();
         var2.append("Expected a Class, ParameterizedType, or GenericArrayType, but <");
         var2.append(var0);
         var2.append("> is of type ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   static Type getSupertype(Type var0, Class<?> var1, Class<?> var2) {
      if (var2.isAssignableFrom(var1)) {
         return Util.resolve(var0, var1, Util.getGenericSupertype(var0, var1, var2));
      } else {
         throw new IllegalArgumentException();
      }
   }

   static boolean isAllowedPlatformType(Type var0) {
      boolean var1;
      if (var0 != Boolean.class && var0 != Byte.class && var0 != Character.class && var0 != Double.class && var0 != Float.class && var0 != Integer.class && var0 != Long.class && var0 != Short.class && var0 != String.class && var0 != Object.class) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   static Type[] mapKeyAndValueTypes(Type var0, Class<?> var1) {
      if (var0 == Properties.class) {
         return new Type[]{String.class, String.class};
      } else {
         var0 = getSupertype(var0, var1, Map.class);
         return var0 instanceof ParameterizedType ? ((ParameterizedType)var0).getActualTypeArguments() : new Type[]{Object.class, Object.class};
      }
   }

   public static ParameterizedType newParameterizedType(Type var0, Type... var1) {
      return new Util.ParameterizedTypeImpl((Type)null, var0, var1);
   }

   public static ParameterizedType newParameterizedTypeWithOwner(Type var0, Type var1, Type... var2) {
      return new Util.ParameterizedTypeImpl(var0, var1, var2);
   }

   @Nullable
   public static Set<? extends Annotation> nextAnnotations(Set<? extends Annotation> var0, Class<? extends Annotation> var1) {
      if (var1.isAnnotationPresent(JsonQualifier.class)) {
         if (var0.isEmpty()) {
            return null;
         } else {
            Iterator var3 = var0.iterator();

            Annotation var2;
            do {
               if (!var3.hasNext()) {
                  return null;
               }

               var2 = (Annotation)var3.next();
            } while(!var1.equals(var2.annotationType()));

            LinkedHashSet var5 = new LinkedHashSet(var0);
            var5.remove(var2);
            return Collections.unmodifiableSet(var5);
         }
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append(var1);
         var4.append(" is not a JsonQualifier.");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public static WildcardType subtypeOf(Type var0) {
      Type[] var1 = Util.EMPTY_TYPE_ARRAY;
      return new Util.WildcardTypeImpl(new Type[]{var0}, var1);
   }

   public static WildcardType supertypeOf(Type var0) {
      return new Util.WildcardTypeImpl(new Type[]{Object.class}, new Type[]{var0});
   }
}
