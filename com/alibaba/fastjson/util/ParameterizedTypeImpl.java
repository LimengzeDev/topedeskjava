package com.alibaba.fastjson.util;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.util.Arrays;

public class ParameterizedTypeImpl implements ParameterizedType {
   private final Type[] actualTypeArguments;
   private final Type ownerType;
   private final Type rawType;

   public ParameterizedTypeImpl(Type[] var1, Type var2, Type var3) {
      this.actualTypeArguments = var1;
      this.ownerType = var2;
      this.rawType = var3;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         ParameterizedTypeImpl var4 = (ParameterizedTypeImpl)var1;
         if (!Arrays.equals(this.actualTypeArguments, var4.actualTypeArguments)) {
            return false;
         } else {
            Type var3;
            label33: {
               var3 = this.ownerType;
               if (var3 != null) {
                  if (var3.equals(var4.ownerType)) {
                     break label33;
                  }
               } else if (var4.ownerType == null) {
                  break label33;
               }

               return false;
            }

            var3 = this.rawType;
            Type var5 = var4.rawType;
            if (var3 != null) {
               var2 = var3.equals(var5);
            } else if (var5 != null) {
               var2 = false;
            }

            return var2;
         }
      } else {
         return false;
      }
   }

   public Type[] getActualTypeArguments() {
      return this.actualTypeArguments;
   }

   public Type getOwnerType() {
      return this.ownerType;
   }

   public Type getRawType() {
      return this.rawType;
   }

   public int hashCode() {
      Type[] var4 = this.actualTypeArguments;
      int var3 = 0;
      int var1;
      if (var4 != null) {
         var1 = Arrays.hashCode(var4);
      } else {
         var1 = 0;
      }

      Type var5 = this.ownerType;
      int var2;
      if (var5 != null) {
         var2 = var5.hashCode();
      } else {
         var2 = 0;
      }

      var5 = this.rawType;
      if (var5 != null) {
         var3 = var5.hashCode();
      }

      return (var1 * 31 + var2) * 31 + var3;
   }
}
