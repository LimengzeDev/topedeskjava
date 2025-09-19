package com.squareup.moshi;

import com.squareup.moshi.internal.Util;
import java.io.ObjectInputStream;
import java.io.ObjectStreamClass;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

abstract class ClassFactory<T> {
   public static <T> ClassFactory<T> get(Class<?> var0) {
      ClassFactory var12;
      try {
         Constructor var15 = var0.getDeclaredConstructor();
         var15.setAccessible(true);
         var12 = new ClassFactory<T>(var15, var0) {
            final Constructor val$constructor;
            final Class val$rawType;

            {
               this.val$constructor = var1;
               this.val$rawType = var2;
            }

            public T newInstance() throws IllegalAccessException, InvocationTargetException, InstantiationException {
               return this.val$constructor.newInstance((Object[])null);
            }

            public String toString() {
               return this.val$rawType.getName();
            }
         };
         return var12;
      } catch (NoSuchMethodException var10) {
         try {
            Class var14 = Class.forName("sun.misc.Unsafe");
            Field var3 = var14.getDeclaredField("theUnsafe");
            var3.setAccessible(true);
            Object var13 = var3.get((Object)null);
            var12 = new ClassFactory<T>(var14.getMethod("allocateInstance", Class.class), var13, var0) {
               final Method val$allocateInstance;
               final Class val$rawType;
               final Object val$unsafe;

               {
                  this.val$allocateInstance = var1;
                  this.val$unsafe = var2;
                  this.val$rawType = var3;
               }

               public T newInstance() throws InvocationTargetException, IllegalAccessException {
                  return this.val$allocateInstance.invoke(this.val$unsafe, this.val$rawType);
               }

               public String toString() {
                  return this.val$rawType.getName();
               }
            };
            return var12;
         } catch (IllegalAccessException var8) {
            throw new AssertionError();
         } catch (NoSuchMethodException | NoSuchFieldException | ClassNotFoundException var9) {
            Method var11;
            try {
               var11 = ObjectStreamClass.class.getDeclaredMethod("getConstructorId", Class.class);
               var11.setAccessible(true);
               int var1 = (Integer)var11.invoke((Object)null, Object.class);
               var11 = ObjectStreamClass.class.getDeclaredMethod("newInstance", Class.class, Integer.TYPE);
               var11.setAccessible(true);
               var12 = new ClassFactory<T>(var11, var0, var1) {
                  final int val$constructorId;
                  final Method val$newInstance;
                  final Class val$rawType;

                  {
                     this.val$newInstance = var1;
                     this.val$rawType = var2;
                     this.val$constructorId = var3;
                  }

                  public T newInstance() throws InvocationTargetException, IllegalAccessException {
                     return this.val$newInstance.invoke((Object)null, this.val$rawType, this.val$constructorId);
                  }

                  public String toString() {
                     return this.val$rawType.getName();
                  }
               };
               return var12;
            } catch (IllegalAccessException var5) {
               throw new AssertionError();
            } catch (InvocationTargetException var6) {
               throw Util.rethrowCause(var6);
            } catch (NoSuchMethodException var7) {
               try {
                  var11 = ObjectInputStream.class.getDeclaredMethod("newInstance", Class.class, Class.class);
                  var11.setAccessible(true);
                  var12 = new ClassFactory<T>(var11, var0) {
                     final Method val$newInstance;
                     final Class val$rawType;

                     {
                        this.val$newInstance = var1;
                        this.val$rawType = var2;
                     }

                     public T newInstance() throws InvocationTargetException, IllegalAccessException {
                        return this.val$newInstance.invoke((Object)null, this.val$rawType, Object.class);
                     }

                     public String toString() {
                        return this.val$rawType.getName();
                     }
                  };
                  return var12;
               } catch (Exception var4) {
                  StringBuilder var2 = new StringBuilder();
                  var2.append("cannot construct instances of ");
                  var2.append(var0.getName());
                  throw new IllegalArgumentException(var2.toString());
               }
            }
         }
      }
   }

   abstract T newInstance() throws InvocationTargetException, IllegalAccessException, InstantiationException;
}
