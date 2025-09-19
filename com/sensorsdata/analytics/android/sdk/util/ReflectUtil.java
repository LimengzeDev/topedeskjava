package com.sensorsdata.analytics.android.sdk.util;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class ReflectUtil {
   public static <T> T callMethod(Object var0, String var1, Object... var2) {
      Class[] var4 = new Class[var2.length];

      for(int var3 = 0; var3 < var2.length; ++var3) {
         var4[var3] = var2[var3].getClass();
      }

      Method var6 = getMethod(var0.getClass(), var1, var4);
      if (var6 != null) {
         try {
            var0 = var6.invoke(var0, var2);
            return var0;
         } catch (Exception var5) {
         }
      }

      return null;
   }

   public static <T> T callStaticMethod(Class<?> var0, String var1, Object... var2) {
      Class[] var4 = new Class[var2.length];

      for(int var3 = 0; var3 < var2.length; ++var3) {
         var4[var3] = var2[var3].getClass();
      }

      if (var0 != null) {
         Method var6 = getMethod(var0, var1, var4);
         if (var6 != null) {
            try {
               Object var7 = var6.invoke((Object)null, var2);
               return var7;
            } catch (Exception var5) {
            }
         }
      }

      return null;
   }

   static <T> T findField(Class<?> var0, Object var1, String... var2) {
      Field var4 = findFieldObj(var0, var2);
      if (var4 == null) {
         return null;
      } else {
         try {
            Object var5 = var4.get(var1);
            return var5;
         } catch (Exception | IllegalAccessException var3) {
            return null;
         }
      }
   }

   static <T> T findField(String[] var0, Object var1, String... var2) {
      Class var3 = getCurrentClass(var0);
      return var3 != null ? findField(var3, var1, var2) : null;
   }

   static Field findFieldObj(Class<?> param0, String... param1) {
      // $FF: Couldn't be decompiled
   }

   static Field findFieldObjRecur(Class<?> var0, String var1) {
      while(var0 != Object.class) {
         try {
            Field var2 = var0.getDeclaredField(var1);
            var2.setAccessible(true);
            return var2;
         } catch (NoSuchFieldException var3) {
            var0 = var0.getSuperclass();
         }
      }

      return null;
   }

   static <T> T findFieldRecur(Object var0, String var1) {
      Field var3 = findFieldObjRecur(var0.getClass(), var1);
      if (var3 != null) {
         try {
            var0 = var3.get(var0);
            return var0;
         } catch (IllegalAccessException var2) {
         }
      }

      return null;
   }

   public static Class<?> getCurrentClass(String[] var0) {
      if (var0 != null && var0.length != 0) {
         int var1 = 0;

         Class var2;
         for(var2 = null; var1 < var0.length; ++var1) {
            try {
               var2 = Class.forName(var0[var1]);
            } catch (Exception var3) {
               var2 = null;
            }

            if (var2 != null) {
               break;
            }
         }

         return var2;
      } else {
         return null;
      }
   }

   static Method getDeclaredRecur(Class<?> var0, String var1, Class<?>... var2) {
      while(true) {
         if (var0 != Object.class) {
            Method var3;
            try {
               var3 = var0.getDeclaredMethod(var1, var2);
            } catch (NoSuchMethodException var4) {
               var0 = var0.getSuperclass();
               continue;
            }

            if (var3 == null) {
               continue;
            }

            return var3;
         }

         return null;
      }
   }

   static Method getMethod(Class<?> var0, String var1, Class<?>... var2) {
      try {
         Method var4 = var0.getMethod(var1, var2);
         return var4;
      } catch (NoSuchMethodException var3) {
         return null;
      }
   }
}
