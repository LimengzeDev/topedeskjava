package com.alibaba.fastjson.util;

import com.alibaba.fastjson.JSONAware;
import com.alibaba.fastjson.annotation.JSONField;
import java.lang.reflect.Array;
import java.lang.reflect.Field;
import java.lang.reflect.GenericArrayType;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;

public class FieldInfo implements Comparable<FieldInfo> {
   public final String[] alternateNames;
   public final Class<?> declaringClass;
   public final Field field;
   public final boolean fieldAccess;
   private final JSONField fieldAnnotation;
   public final Class<?> fieldClass;
   public final boolean fieldTransient;
   public final Type fieldType;
   public final String format;
   public final boolean getOnly;
   public final boolean isEnum;
   public final Method method;
   private final JSONField methodAnnotation;
   public final String name;
   public final long nameHashCode;
   private int ordinal;
   public final int serialzeFeatures;

   public FieldInfo(String var1, Class<?> var2, Class<?> var3, Type var4, Field var5, int var6, int var7) {
      this.ordinal = 0;
      this.name = var1;
      this.declaringClass = var2;
      this.fieldClass = var3;
      this.fieldType = var4;
      this.method = null;
      this.field = var5;
      this.ordinal = var6;
      this.serialzeFeatures = var7;
      boolean var8;
      if (var3.isEnum() && !JSONAware.class.isAssignableFrom(var3)) {
         var8 = true;
      } else {
         var8 = false;
      }

      this.isEnum = var8;
      this.fieldAnnotation = null;
      this.methodAnnotation = null;
      if (var5 != null) {
         var6 = var5.getModifiers();
         this.fieldAccess = true;
         this.fieldTransient = Modifier.isTransient(var6);
      } else {
         this.fieldAccess = false;
         this.fieldTransient = false;
      }

      this.getOnly = false;
      long var9 = -3750763034362895579L;

      for(var6 = 0; var6 < var1.length(); ++var6) {
         var9 = (var9 ^ (long)var1.charAt(var6)) * 1099511628211L;
      }

      this.nameHashCode = var9;
      this.format = null;
      this.alternateNames = new String[0];
   }

   public FieldInfo(String var1, Method var2, Field var3, Class<?> var4, Type var5, int var6, int var7, JSONField var8, JSONField var9, boolean var10) {
      boolean var12 = false;
      boolean var13 = false;
      this.ordinal = 0;
      this.name = var1;
      this.method = var2;
      this.field = var3;
      this.ordinal = var6;
      this.methodAnnotation = var8;
      this.fieldAnnotation = var9;
      this.serialzeFeatures = var7;
      JSONField var17 = this.getAnnotation();
      Object var16 = null;
      String var26;
      if (var17 != null) {
         String var27 = var17.format();
         var26 = var27;
         if (var27.trim().length() == 0) {
            var26 = null;
         }

         this.alternateNames = var17.alternateNames();
      } else {
         this.alternateNames = new String[0];
         var26 = null;
      }

      this.format = var26;
      if (var3 != null) {
         var6 = var3.getModifiers();
         boolean var11;
         if (var2 == null || (var6 & 1) != 0 && var2.getReturnType() == var3.getType()) {
            var11 = true;
         } else {
            var11 = false;
         }

         this.fieldAccess = var11;
         if ((var6 & 128) != 0) {
            var11 = true;
         } else {
            var11 = false;
         }

         this.fieldTransient = var11;
      } else {
         this.fieldAccess = false;
         this.fieldTransient = false;
      }

      long var14 = -3750763034362895579L;

      for(var6 = 0; var6 < var1.length(); ++var6) {
         var14 = (var14 ^ (long)var1.charAt(var6)) * 1099511628211L;
      }

      this.nameHashCode = var14;
      Class var20;
      Class var21;
      Object var24;
      if (var2 != null) {
         Class[] var19 = var2.getParameterTypes();
         if (var19.length == 1) {
            var20 = var19[0];
            if (var20 != Class.class && var20 != String.class && !var20.isPrimitive() && var10) {
               var24 = var2.getGenericParameterTypes()[0];
            } else {
               var24 = var20;
            }

            this.getOnly = false;
         } else {
            var20 = var2.getReturnType();
            if (var20 != Class.class && var10) {
               var24 = var2.getGenericReturnType();
            } else {
               var24 = var20;
            }

            this.getOnly = true;
         }

         this.declaringClass = var2.getDeclaringClass();
      } else {
         var21 = var3.getType();
         Object var22;
         if (!var21.isPrimitive() && var21 != String.class && !var21.isEnum() && var10) {
            var22 = var3.getGenericType();
         } else {
            var22 = var21;
         }

         this.declaringClass = var3.getDeclaringClass();
         this.getOnly = Modifier.isFinal(var3.getModifiers());
         var24 = var22;
         var20 = var21;
      }

      if (var4 != null && var20 == Object.class && var24 instanceof TypeVariable) {
         TypeVariable var33 = (TypeVariable)var24;
         Type[] var23;
         if (var5 instanceof ParameterizedType) {
            var23 = ((ParameterizedType)var5).getActualTypeArguments();
         } else {
            var23 = null;
         }

         Type[] var29;
         for(Class var28 = var4; var28 != null && var28 != Object.class && var28 != this.declaringClass; var23 = var29) {
            Type var18 = var28.getGenericSuperclass();
            var29 = var23;
            if (var18 instanceof ParameterizedType) {
               var29 = ((ParameterizedType)var18).getActualTypeArguments();
               TypeUtils.getArgument(var29, var28.getTypeParameters(), var23);
            }

            var28 = var28.getSuperclass();
         }

         Type var30 = (Type)var16;
         if (var23 != null) {
            TypeVariable[] var31 = this.declaringClass.getTypeParameters();
            var6 = 0;

            while(true) {
               var30 = (Type)var16;
               if (var6 >= var31.length) {
                  break;
               }

               if (var33.equals(var31[var6])) {
                  var30 = var23[var6];
                  break;
               }

               ++var6;
            }
         }

         if (var30 != null) {
            this.fieldClass = TypeUtils.getClass(var30);
            this.fieldType = var30;
            var10 = var13;
            if (var20.isEnum()) {
               var10 = var13;
               if (!JSONAware.class.isAssignableFrom(var20)) {
                  var10 = true;
               }
            }

            this.isEnum = var10;
            return;
         }
      }

      var21 = var20;
      Object var32 = var24;
      if (!(var24 instanceof Class)) {
         Object var25;
         if (var5 != null) {
            var25 = var5;
         } else {
            var25 = var4;
         }

         var32 = getFieldType(var4, (Type)var25, (Type)var24);
         var21 = var20;
         if (var32 != var24) {
            if (var32 instanceof ParameterizedType) {
               var21 = TypeUtils.getClass((Type)var32);
            } else {
               var21 = var20;
               if (var32 instanceof Class) {
                  var21 = TypeUtils.getClass((Type)var32);
               }
            }
         }
      }

      this.fieldType = (Type)var32;
      this.fieldClass = var21;
      var10 = var12;
      if (!var21.isArray()) {
         var10 = var12;
         if (var21.isEnum()) {
            var10 = var12;
            if (!JSONAware.class.isAssignableFrom(var21)) {
               var10 = true;
            }
         }
      }

      this.isEnum = var10;
   }

   public static Type getFieldType(Class<?> var0, Type var1, Type var2) {
      if (var0 != null && var1 != null) {
         if (var2 instanceof GenericArrayType) {
            Type var17 = ((GenericArrayType)var2).getGenericComponentType();
            Type var14 = getFieldType(var0, var1, var17);
            if (var17 != var14) {
               return Array.newInstance(TypeUtils.getClass(var14), 0).getClass();
            }

            return var2;
         }

         if (!TypeUtils.isGenericParamType(var1)) {
            return var2;
         }

         ParameterizedType var8;
         TypeVariable var9;
         if (var2 instanceof TypeVariable) {
            var8 = (ParameterizedType)TypeUtils.getGenericParamType(var1);
            Class var10 = TypeUtils.getClass(var8);
            var9 = (TypeVariable)var2;

            for(int var3 = 0; var3 < var10.getTypeParameters().length; ++var3) {
               if (var10.getTypeParameters()[var3].getName().equals(var9.getName())) {
                  return var8.getActualTypeArguments()[var3];
               }
            }
         }

         if (var2 instanceof ParameterizedType) {
            ParameterizedType var11 = (ParameterizedType)var2;
            Type[] var19 = var11.getActualTypeArguments();
            boolean var7 = var1 instanceof ParameterizedType;
            var9 = null;
            TypeVariable[] var15;
            if (var7) {
               var8 = (ParameterizedType)var1;
               var15 = var0.getTypeParameters();
            } else if (var0.getGenericSuperclass() instanceof ParameterizedType) {
               var8 = (ParameterizedType)var0.getGenericSuperclass();
               var15 = var0.getSuperclass().getTypeParameters();
            } else {
               var15 = null;
               var8 = null;
            }

            int var4 = 0;
            boolean var16 = false;

            boolean var6;
            for(Type[] var13 = var9; var4 < var19.length && var8 != null; var16 = var6) {
               Type var12 = var19[var4];
               Type[] var18 = var13;
               var6 = var16;
               if (var12 instanceof TypeVariable) {
                  TypeVariable var20 = (TypeVariable)var12;
                  int var5 = 0;

                  while(true) {
                     var18 = var13;
                     var6 = var16;
                     if (var5 >= var15.length) {
                        break;
                     }

                     var18 = var13;
                     if (var15[var5].getName().equals(var20.getName())) {
                        var18 = var13;
                        if (var13 == null) {
                           var18 = var8.getActualTypeArguments();
                        }

                        var19[var4] = var18[var5];
                        var16 = true;
                     }

                     ++var5;
                     var13 = var18;
                  }
               }

               ++var4;
               var13 = var18;
            }

            if (var16) {
               return new ParameterizedTypeImpl(var19, var11.getOwnerType(), var11.getRawType());
            }
         }
      }

      return var2;
   }

   public int compareTo(FieldInfo var1) {
      int var2 = this.ordinal;
      int var3 = var1.ordinal;
      if (var2 < var3) {
         return -1;
      } else {
         return var2 > var3 ? 1 : this.name.compareTo(var1.name);
      }
   }

   public boolean equals(FieldInfo var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else {
         if (this.compareTo(var1) != 0) {
            var2 = false;
         }

         return var2;
      }
   }

   public Object get(Object var1) throws IllegalAccessException, InvocationTargetException {
      return this.fieldAccess ? this.field.get(var1) : this.method.invoke(var1);
   }

   public JSONField getAnnotation() {
      JSONField var1 = this.fieldAnnotation;
      return var1 != null ? var1 : this.methodAnnotation;
   }

   public void set(Object var1, Object var2) throws IllegalAccessException, InvocationTargetException {
      Method var3 = this.method;
      if (var3 != null) {
         var3.invoke(var1, var2);
      } else {
         this.field.set(var1, var2);
      }
   }

   public String toString() {
      return this.name;
   }
}
