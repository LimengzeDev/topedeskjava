package com.google.android.gms.dynamic;

import android.os.IBinder;
import java.lang.reflect.Field;

public final class ObjectWrapper<T> extends IObjectWrapper.Stub {
   private final T zzib;

   private ObjectWrapper(T var1) {
      this.zzib = var1;
   }

   public static <T> T unwrap(IObjectWrapper var0) {
      if (var0 instanceof ObjectWrapper) {
         return ((ObjectWrapper)var0).zzib;
      } else {
         IBinder var6 = var0.asBinder();
         Field[] var7 = var6.getClass().getDeclaredFields();
         Field var10 = null;
         int var4 = var7.length;
         int var3 = 0;

         int var1;
         int var2;
         for(var1 = 0; var3 < var4; var1 = var2) {
            Field var5 = var7[var3];
            var2 = var1;
            if (!var5.isSynthetic()) {
               var2 = var1 + 1;
               var10 = var5;
            }

            ++var3;
         }

         if (var1 == 1) {
            if (!var10.isAccessible()) {
               var10.setAccessible(true);

               try {
                  Object var12 = var10.get(var6);
                  return var12;
               } catch (NullPointerException var8) {
                  throw new IllegalArgumentException("Binder object is null.", var8);
               } catch (IllegalAccessException var9) {
                  throw new IllegalArgumentException("Could not access the field in remoteBinder.", var9);
               }
            } else {
               throw new IllegalArgumentException("IObjectWrapper declared field not private!");
            }
         } else {
            var1 = var7.length;
            StringBuilder var11 = new StringBuilder(64);
            var11.append("Unexpected number of IObjectWrapper declared fields: ");
            var11.append(var1);
            throw new IllegalArgumentException(var11.toString());
         }
      }
   }

   public static <T> IObjectWrapper wrap(T var0) {
      return new ObjectWrapper(var0);
   }
}
