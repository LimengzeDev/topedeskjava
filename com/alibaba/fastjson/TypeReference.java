package com.alibaba.fastjson;

import com.alibaba.fastjson.util.ParameterizedTypeImpl;
import com.alibaba.fastjson.util.TypeUtils;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentMap;

public class TypeReference<T> {
   static ConcurrentMap<Type, Type> classTypeCache = new ConcurrentHashMap(16, 0.75F, 1);
   protected final Type type;

   protected TypeReference() {
      Type var3 = ((ParameterizedType)this.getClass().getGenericSuperclass()).getActualTypeArguments()[0];
      if (var3 instanceof Class) {
         this.type = var3;
      } else {
         Type var2 = (Type)classTypeCache.get(var3);
         Type var1 = var2;
         if (var2 == null) {
            classTypeCache.putIfAbsent(var3, var3);
            var1 = (Type)classTypeCache.get(var3);
         }

         this.type = var1;
      }

   }

   protected TypeReference(Type... var1) {
      Class var5 = this.getClass();
      Type[] var6 = ((ParameterizedType)var5.getGenericSuperclass()).getActualTypeArguments();
      int var4 = 0;
      ParameterizedType var7 = (ParameterizedType)var6[0];
      Type var10 = var7.getRawType();
      Type[] var12 = var7.getActualTypeArguments();

      int var3;
      for(int var2 = 0; var4 < var12.length; var2 = var3) {
         var3 = var2;
         if (var12[var4] instanceof TypeVariable) {
            var3 = var2;
            if (var2 < var1.length) {
               var12[var4] = var1[var2];
               var3 = var2 + 1;
            }
         }

         if (var12[var4] instanceof GenericArrayType) {
            var12[var4] = TypeUtils.checkPrimitiveArray((GenericArrayType)var12[var4]);
         }

         if (var12[var4] instanceof ParameterizedType) {
            var12[var4] = this.handlerParameterizedType((ParameterizedType)var12[var4], var1, var3);
         }

         ++var4;
      }

      ParameterizedTypeImpl var11 = new ParameterizedTypeImpl(var12, var5, var10);
      Type var9 = (Type)classTypeCache.get(var11);
      Type var8 = var9;
      if (var9 == null) {
         classTypeCache.putIfAbsent(var11, var11);
         var8 = (Type)classTypeCache.get(var11);
      }

      this.type = var8;
   }

   private Type handlerParameterizedType(ParameterizedType var1, Type[] var2, int var3) {
      Class var6 = this.getClass();
      Type var7 = var1.getRawType();
      Type[] var8 = var1.getActualTypeArguments();

      int var5;
      for(int var4 = 0; var4 < var8.length; var3 = var5) {
         var5 = var3;
         if (var8[var4] instanceof TypeVariable) {
            var5 = var3;
            if (var3 < var2.length) {
               var8[var4] = var2[var3];
               var5 = var3 + 1;
            }
         }

         if (var8[var4] instanceof GenericArrayType) {
            var8[var4] = TypeUtils.checkPrimitiveArray((GenericArrayType)var8[var4]);
         }

         if (var8[var4] instanceof ParameterizedType) {
            return this.handlerParameterizedType((ParameterizedType)var8[var4], var2, var5);
         }

         ++var4;
      }

      return new ParameterizedTypeImpl(var8, var6, var7);
   }

   public Type getType() {
      return this.type;
   }
}
