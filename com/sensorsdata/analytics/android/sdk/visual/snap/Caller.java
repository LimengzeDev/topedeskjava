package com.sensorsdata.analytics.android.sdk.visual.snap;

import android.view.View;
import com.sensorsdata.analytics.android.sdk.SALog;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

public class Caller {
   private static final String TAG = "SA.Caller";
   private final Object[] mMethodArgs;
   private final String mMethodName;
   private final Class<?> mMethodResultType;
   private final Class<?> mTargetClass;
   private final Method mTargetMethod;

   public Caller(Class<?> var1, String var2, Object[] var3, Class<?> var4) throws NoSuchMethodException {
      this.mMethodName = var2;
      this.mMethodArgs = var3;
      this.mMethodResultType = var4;
      Method var5 = this.pickMethod(var1);
      this.mTargetMethod = var5;
      if (var5 != null) {
         this.mTargetClass = var5.getDeclaringClass();
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Method ");
         var6.append(var1.getName());
         var6.append(".");
         var6.append(var2);
         var6.append(" doesn't exit");
         throw new NoSuchMethodException(var6.toString());
      }
   }

   private static Class<?> assignableArgType(Class<?> var0) {
      Class var1;
      if (var0 == Byte.class) {
         var1 = Byte.TYPE;
      } else if (var0 == Short.class) {
         var1 = Short.TYPE;
      } else if (var0 == Integer.class) {
         var1 = Integer.TYPE;
      } else if (var0 == Long.class) {
         var1 = Long.TYPE;
      } else if (var0 == Float.class) {
         var1 = Float.TYPE;
      } else if (var0 == Double.class) {
         var1 = Double.TYPE;
      } else if (var0 == Boolean.class) {
         var1 = Boolean.TYPE;
      } else {
         var1 = var0;
         if (var0 == Character.class) {
            var1 = Character.TYPE;
         }
      }

      return var1;
   }

   private Method pickMethod(Class<?> var1) {
      Class[] var6 = new Class[this.mMethodArgs.length];
      int var2 = 0;

      while(true) {
         Object[] var7 = this.mMethodArgs;
         if (var2 >= var7.length) {
            Method[] var11 = var1.getMethods();
            int var4 = var11.length;

            for(var2 = 0; var2 < var4; ++var2) {
               Method var8 = var11[var2];
               String var9 = var8.getName();
               Class[] var10 = var8.getParameterTypes();
               if (var9.equals(this.mMethodName) && var10.length == this.mMethodArgs.length && assignableArgType(this.mMethodResultType).isAssignableFrom(assignableArgType(var8.getReturnType()))) {
                  boolean var5 = true;

                  for(int var3 = 0; var3 < var10.length && var5; ++var3) {
                     Class var12 = assignableArgType(var6[var3]);
                     var5 = assignableArgType(var10[var3]).isAssignableFrom(var12);
                  }

                  if (var5) {
                     return var8;
                  }
               }
            }

            return null;
         }

         var6[var2] = var7[var2].getClass();
         ++var2;
      }
   }

   public Object applyMethod(View var1) {
      return this.applyMethodWithArguments(var1, this.mMethodArgs);
   }

   public Object applyMethodWithArguments(View var1, Object[] var2) {
      Class var3 = var1.getClass();
      if (this.mTargetClass.isAssignableFrom(var3)) {
         StringBuilder var8;
         try {
            Object var7 = this.mTargetMethod.invoke(var1, var2);
            return var7;
         } catch (IllegalAccessException var4) {
            var8 = new StringBuilder();
            var8.append("Method ");
            var8.append(this.mTargetMethod.getName());
            var8.append(" appears not to be public");
            SALog.i("SA.Caller", var8.toString(), var4);
         } catch (IllegalArgumentException var5) {
            var8 = new StringBuilder();
            var8.append("Method ");
            var8.append(this.mTargetMethod.getName());
            var8.append(" called with arguments of the wrong type");
            SALog.i("SA.Caller", var8.toString(), var5);
         } catch (InvocationTargetException var6) {
            var8 = new StringBuilder();
            var8.append("Method ");
            var8.append(this.mTargetMethod.getName());
            var8.append(" threw an exception");
            SALog.i("SA.Caller", var8.toString(), var6);
         }
      }

      return null;
   }

   public boolean argsAreApplicable(Object[] var1) {
      Class[] var4 = this.mTargetMethod.getParameterTypes();
      if (var1.length != var4.length) {
         return false;
      } else {
         for(int var2 = 0; var2 < var1.length; ++var2) {
            Class var3 = assignableArgType(var4[var2]);
            if (var1[var2] == null) {
               if (var3 == Byte.TYPE || var3 == Short.TYPE || var3 == Integer.TYPE || var3 == Long.TYPE || var3 == Float.TYPE || var3 == Double.TYPE || var3 == Boolean.TYPE || var3 == Character.TYPE) {
                  return false;
               }
            } else if (!var3.isAssignableFrom(assignableArgType(var1[var2].getClass()))) {
               return false;
            }
         }

         return true;
      }
   }

   public Object[] getArgs() {
      return this.mMethodArgs;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("[Caller ");
      var1.append(this.mMethodName);
      var1.append("(");
      var1.append(this.mMethodArgs);
      var1.append(")]");
      return var1.toString();
   }
}
