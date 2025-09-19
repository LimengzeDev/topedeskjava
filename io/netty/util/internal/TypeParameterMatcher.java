package io.netty.util.internal;

import java.lang.reflect.Array;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.HashMap;
import java.util.Map;

public abstract class TypeParameterMatcher {
   private static final TypeParameterMatcher NOOP = new TypeParameterMatcher() {
      public boolean match(Object var1) {
         return true;
      }
   };

   TypeParameterMatcher() {
   }

   private static Class<?> fail(Class<?> var0, String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("cannot determine the type of the type parameter '");
      var2.append(var1);
      var2.append("': ");
      var2.append(var0);
      throw new IllegalStateException(var2.toString());
   }

   public static TypeParameterMatcher find(Object var0, Class<?> var1, String var2) {
      Map var5 = InternalThreadLocalMap.get().typeParameterMatcherFindCache();
      Class var6 = var0.getClass();
      Map var4 = (Map)var5.get(var6);
      Object var3 = var4;
      if (var4 == null) {
         var3 = new HashMap();
         var5.put(var6, var3);
      }

      TypeParameterMatcher var7 = (TypeParameterMatcher)((Map)var3).get(var2);
      TypeParameterMatcher var8 = var7;
      if (var7 == null) {
         var8 = get(find0(var0, var1, var2));
         ((Map)var3).put(var2, var8);
      }

      return var8;
   }

   private static Class<?> find0(Object var0, Class<?> var1, String var2) {
      Class var6 = var0.getClass();
      Class var8 = var6;

      while(true) {
         while(var8.getSuperclass() != var1) {
            Class var7 = var8.getSuperclass();
            var8 = var7;
            if (var7 == null) {
               return fail(var6, var2);
            }
         }

         byte var5 = -1;
         TypeVariable[] var13 = var8.getSuperclass().getTypeParameters();
         int var3 = 0;

         int var4;
         while(true) {
            var4 = var5;
            if (var3 >= var13.length) {
               break;
            }

            if (var2.equals(var13[var3].getName())) {
               var4 = var3;
               break;
            }

            ++var3;
         }

         if (var4 < 0) {
            StringBuilder var12 = new StringBuilder();
            var12.append("unknown type parameter '");
            var12.append(var2);
            var12.append("': ");
            var12.append(var1);
            throw new IllegalStateException(var12.toString());
         }

         Type var9 = var8.getGenericSuperclass();
         if (!(var9 instanceof ParameterizedType)) {
            return Object.class;
         }

         Type var10 = ((ParameterizedType)var9).getActualTypeArguments()[var4];
         var9 = var10;
         if (var10 instanceof ParameterizedType) {
            var9 = ((ParameterizedType)var10).getRawType();
         }

         if (var9 instanceof Class) {
            return (Class)var9;
         }

         if (var9 instanceof GenericArrayType) {
            Type var14 = ((GenericArrayType)var9).getGenericComponentType();
            var10 = var14;
            if (var14 instanceof ParameterizedType) {
               var10 = ((ParameterizedType)var14).getRawType();
            }

            if (var10 instanceof Class) {
               return Array.newInstance((Class)var10, 0).getClass();
            }
         }

         if (!(var9 instanceof TypeVariable)) {
            return fail(var6, var2);
         }

         TypeVariable var11 = (TypeVariable)var9;
         if (!(var11.getGenericDeclaration() instanceof Class)) {
            return Object.class;
         }

         var1 = (Class)var11.getGenericDeclaration();
         var2 = var11.getName();
         if (!var1.isAssignableFrom(var6)) {
            return Object.class;
         }

         var8 = var6;
      }
   }

   public static TypeParameterMatcher get(Class<?> var0) {
      Map var3 = InternalThreadLocalMap.get().typeParameterMatcherGetCache();
      TypeParameterMatcher var2 = (TypeParameterMatcher)var3.get(var0);
      Object var1 = var2;
      if (var2 == null) {
         if (var0 == Object.class) {
            var1 = NOOP;
         } else {
            var1 = new ReflectiveMatcher(var0);
         }

         var3.put(var0, var1);
      }

      return (TypeParameterMatcher)var1;
   }

   public abstract boolean match(Object var1);

   private static final class ReflectiveMatcher extends TypeParameterMatcher {
      private final Class<?> type;

      ReflectiveMatcher(Class<?> var1) {
         this.type = var1;
      }

      public boolean match(Object var1) {
         return this.type.isInstance(var1);
      }
   }
}
