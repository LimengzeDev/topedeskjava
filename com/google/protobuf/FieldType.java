package com.google.protobuf;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.TypeVariable;
import java.util.List;

public enum FieldType {
   private static final FieldType[] $VALUES;
   BOOL,
   BOOL_LIST,
   BOOL_LIST_PACKED,
   BYTES,
   BYTES_LIST,
   DOUBLE,
   DOUBLE_LIST,
   DOUBLE_LIST_PACKED;

   private static final java.lang.reflect.Type[] EMPTY_TYPES;
   ENUM,
   ENUM_LIST,
   ENUM_LIST_PACKED,
   FIXED32,
   FIXED32_LIST,
   FIXED32_LIST_PACKED,
   FIXED64,
   FIXED64_LIST,
   FIXED64_LIST_PACKED,
   FLOAT,
   FLOAT_LIST,
   FLOAT_LIST_PACKED,
   GROUP,
   GROUP_LIST,
   INT32,
   INT32_LIST,
   INT32_LIST_PACKED,
   INT64,
   INT64_LIST,
   INT64_LIST_PACKED,
   MAP,
   MESSAGE,
   MESSAGE_LIST,
   SFIXED32,
   SFIXED32_LIST,
   SFIXED32_LIST_PACKED,
   SFIXED64,
   SFIXED64_LIST,
   SFIXED64_LIST_PACKED,
   SINT32,
   SINT32_LIST,
   SINT32_LIST_PACKED,
   SINT64,
   SINT64_LIST,
   SINT64_LIST_PACKED,
   STRING,
   STRING_LIST,
   UINT32,
   UINT32_LIST,
   UINT32_LIST_PACKED,
   UINT64,
   UINT64_LIST,
   UINT64_LIST_PACKED;

   private static final FieldType[] VALUES;
   private final Collection collection;
   private final Class<?> elementType;
   private final int id;
   private final JavaType javaType;
   private final boolean primitiveScalar;

   static {
      FieldType var5 = new FieldType("DOUBLE", 0, 0, FieldType.Collection.SCALAR, JavaType.DOUBLE);
      DOUBLE = var5;
      FieldType var26 = new FieldType("FLOAT", 1, 1, FieldType.Collection.SCALAR, JavaType.FLOAT);
      FLOAT = var26;
      FieldType var10 = new FieldType("INT64", 2, 2, FieldType.Collection.SCALAR, JavaType.LONG);
      INT64 = var10;
      FieldType var29 = new FieldType("UINT64", 3, 3, FieldType.Collection.SCALAR, JavaType.LONG);
      UINT64 = var29;
      FieldType var9 = new FieldType("INT32", 4, 4, FieldType.Collection.SCALAR, JavaType.INT);
      INT32 = var9;
      FieldType var34 = new FieldType("FIXED64", 5, 5, FieldType.Collection.SCALAR, JavaType.LONG);
      FIXED64 = var34;
      FieldType var39 = new FieldType("FIXED32", 6, 6, FieldType.Collection.SCALAR, JavaType.INT);
      FIXED32 = var39;
      FieldType var2 = new FieldType("BOOL", 7, 7, FieldType.Collection.SCALAR, JavaType.BOOLEAN);
      BOOL = var2;
      FieldType var18 = new FieldType("STRING", 8, 8, FieldType.Collection.SCALAR, JavaType.STRING);
      STRING = var18;
      FieldType var43 = new FieldType("MESSAGE", 9, 9, FieldType.Collection.SCALAR, JavaType.MESSAGE);
      MESSAGE = var43;
      FieldType var35 = new FieldType("BYTES", 10, 10, FieldType.Collection.SCALAR, JavaType.BYTE_STRING);
      BYTES = var35;
      FieldType var41 = new FieldType("UINT32", 11, 11, FieldType.Collection.SCALAR, JavaType.INT);
      UINT32 = var41;
      FieldType var22 = new FieldType("ENUM", 12, 12, FieldType.Collection.SCALAR, JavaType.ENUM);
      ENUM = var22;
      FieldType var47 = new FieldType("SFIXED32", 13, 13, FieldType.Collection.SCALAR, JavaType.INT);
      SFIXED32 = var47;
      FieldType var8 = new FieldType("SFIXED64", 14, 14, FieldType.Collection.SCALAR, JavaType.LONG);
      SFIXED64 = var8;
      FieldType var23 = new FieldType("SINT32", 15, 15, FieldType.Collection.SCALAR, JavaType.INT);
      SINT32 = var23;
      FieldType var21 = new FieldType("SINT64", 16, 16, FieldType.Collection.SCALAR, JavaType.LONG);
      SINT64 = var21;
      FieldType var11 = new FieldType("GROUP", 17, 17, FieldType.Collection.SCALAR, JavaType.MESSAGE);
      GROUP = var11;
      FieldType var19 = new FieldType("DOUBLE_LIST", 18, 18, FieldType.Collection.VECTOR, JavaType.DOUBLE);
      DOUBLE_LIST = var19;
      FieldType var44 = new FieldType("FLOAT_LIST", 19, 19, FieldType.Collection.VECTOR, JavaType.FLOAT);
      FLOAT_LIST = var44;
      FieldType var15 = new FieldType("INT64_LIST", 20, 20, FieldType.Collection.VECTOR, JavaType.LONG);
      INT64_LIST = var15;
      FieldType var3 = new FieldType("UINT64_LIST", 21, 21, FieldType.Collection.VECTOR, JavaType.LONG);
      UINT64_LIST = var3;
      FieldType var42 = new FieldType("INT32_LIST", 22, 22, FieldType.Collection.VECTOR, JavaType.INT);
      INT32_LIST = var42;
      FieldType var24 = new FieldType("FIXED64_LIST", 23, 23, FieldType.Collection.VECTOR, JavaType.LONG);
      FIXED64_LIST = var24;
      FieldType var45 = new FieldType("FIXED32_LIST", 24, 24, FieldType.Collection.VECTOR, JavaType.INT);
      FIXED32_LIST = var45;
      FieldType var31 = new FieldType("BOOL_LIST", 25, 25, FieldType.Collection.VECTOR, JavaType.BOOLEAN);
      BOOL_LIST = var31;
      FieldType var16 = new FieldType("STRING_LIST", 26, 26, FieldType.Collection.VECTOR, JavaType.STRING);
      STRING_LIST = var16;
      FieldType var6 = new FieldType("MESSAGE_LIST", 27, 27, FieldType.Collection.VECTOR, JavaType.MESSAGE);
      MESSAGE_LIST = var6;
      FieldType var13 = new FieldType("BYTES_LIST", 28, 28, FieldType.Collection.VECTOR, JavaType.BYTE_STRING);
      BYTES_LIST = var13;
      FieldType var7 = new FieldType("UINT32_LIST", 29, 29, FieldType.Collection.VECTOR, JavaType.INT);
      UINT32_LIST = var7;
      FieldType var36 = new FieldType("ENUM_LIST", 30, 30, FieldType.Collection.VECTOR, JavaType.ENUM);
      ENUM_LIST = var36;
      FieldType var33 = new FieldType("SFIXED32_LIST", 31, 31, FieldType.Collection.VECTOR, JavaType.INT);
      SFIXED32_LIST = var33;
      FieldType var49 = new FieldType("SFIXED64_LIST", 32, 32, FieldType.Collection.VECTOR, JavaType.LONG);
      SFIXED64_LIST = var49;
      FieldType var20 = new FieldType("SINT32_LIST", 33, 33, FieldType.Collection.VECTOR, JavaType.INT);
      SINT32_LIST = var20;
      FieldType var50 = new FieldType("SINT64_LIST", 34, 34, FieldType.Collection.VECTOR, JavaType.LONG);
      SINT64_LIST = var50;
      FieldType var40 = new FieldType("DOUBLE_LIST_PACKED", 35, 35, FieldType.Collection.PACKED_VECTOR, JavaType.DOUBLE);
      DOUBLE_LIST_PACKED = var40;
      FieldType var4 = new FieldType("FLOAT_LIST_PACKED", 36, 36, FieldType.Collection.PACKED_VECTOR, JavaType.FLOAT);
      FLOAT_LIST_PACKED = var4;
      FieldType var48 = new FieldType("INT64_LIST_PACKED", 37, 37, FieldType.Collection.PACKED_VECTOR, JavaType.LONG);
      INT64_LIST_PACKED = var48;
      FieldType var25 = new FieldType("UINT64_LIST_PACKED", 38, 38, FieldType.Collection.PACKED_VECTOR, JavaType.LONG);
      UINT64_LIST_PACKED = var25;
      FieldType var17 = new FieldType("INT32_LIST_PACKED", 39, 39, FieldType.Collection.PACKED_VECTOR, JavaType.INT);
      INT32_LIST_PACKED = var17;
      FieldType var46 = new FieldType("FIXED64_LIST_PACKED", 40, 40, FieldType.Collection.PACKED_VECTOR, JavaType.LONG);
      FIXED64_LIST_PACKED = var46;
      FieldType var51 = new FieldType("FIXED32_LIST_PACKED", 41, 41, FieldType.Collection.PACKED_VECTOR, JavaType.INT);
      FIXED32_LIST_PACKED = var51;
      FieldType var12 = new FieldType("BOOL_LIST_PACKED", 42, 42, FieldType.Collection.PACKED_VECTOR, JavaType.BOOLEAN);
      BOOL_LIST_PACKED = var12;
      FieldType var38 = new FieldType("UINT32_LIST_PACKED", 43, 43, FieldType.Collection.PACKED_VECTOR, JavaType.INT);
      UINT32_LIST_PACKED = var38;
      FieldType var27 = new FieldType("ENUM_LIST_PACKED", 44, 44, FieldType.Collection.PACKED_VECTOR, JavaType.ENUM);
      ENUM_LIST_PACKED = var27;
      FieldType var37 = new FieldType("SFIXED32_LIST_PACKED", 45, 45, FieldType.Collection.PACKED_VECTOR, JavaType.INT);
      SFIXED32_LIST_PACKED = var37;
      FieldType var14 = new FieldType("SFIXED64_LIST_PACKED", 46, 46, FieldType.Collection.PACKED_VECTOR, JavaType.LONG);
      SFIXED64_LIST_PACKED = var14;
      FieldType var30 = new FieldType("SINT32_LIST_PACKED", 47, 47, FieldType.Collection.PACKED_VECTOR, JavaType.INT);
      SINT32_LIST_PACKED = var30;
      FieldType var52 = new FieldType("SINT64_LIST_PACKED", 48, 48, FieldType.Collection.PACKED_VECTOR, JavaType.LONG);
      SINT64_LIST_PACKED = var52;
      FieldType var28 = new FieldType("GROUP_LIST", 49, 49, FieldType.Collection.VECTOR, JavaType.MESSAGE);
      GROUP_LIST = var28;
      FieldType var32 = new FieldType("MAP", 50, 50, FieldType.Collection.MAP, JavaType.VOID);
      MAP = var32;
      int var0 = 0;
      $VALUES = new FieldType[]{var5, var26, var10, var29, var9, var34, var39, var2, var18, var43, var35, var41, var22, var47, var8, var23, var21, var11, var19, var44, var15, var3, var42, var24, var45, var31, var16, var6, var13, var7, var36, var33, var49, var20, var50, var40, var4, var48, var25, var17, var46, var51, var12, var38, var27, var37, var14, var30, var52, var28, var32};
      EMPTY_TYPES = new java.lang.reflect.Type[0];
      FieldType[] var53 = values();
      VALUES = new FieldType[var53.length];

      for(int var1 = var53.length; var0 < var1; ++var0) {
         var3 = var53[var0];
         VALUES[var3.id] = var3;
      }

   }

   private FieldType(int var3, Collection var4, JavaType var5) {
      this.id = var3;
      this.collection = var4;
      this.javaType = var5;
      var2 = null.$SwitchMap$com$google$protobuf$FieldType$Collection[var4.ordinal()];
      boolean var6 = true;
      if (var2 != 1) {
         if (var2 != 2) {
            this.elementType = null;
         } else {
            this.elementType = var5.getBoxedType();
         }
      } else {
         this.elementType = var5.getBoxedType();
      }

      label23: {
         if (var4 == FieldType.Collection.SCALAR) {
            var2 = null.$SwitchMap$com$google$protobuf$JavaType[var5.ordinal()];
            if (var2 != 1 && var2 != 2 && var2 != 3) {
               break label23;
            }
         }

         var6 = false;
      }

      this.primitiveScalar = var6;
   }

   public static FieldType forId(int var0) {
      if (var0 >= 0) {
         FieldType[] var1 = VALUES;
         if (var0 < var1.length) {
            return var1[var0];
         }
      }

      return null;
   }

   private static java.lang.reflect.Type getGenericSuperList(Class<?> var0) {
      java.lang.reflect.Type[] var3 = var0.getGenericInterfaces();
      int var2 = var3.length;

      for(int var1 = 0; var1 < var2; ++var1) {
         java.lang.reflect.Type var4 = var3[var1];
         if (var4 instanceof ParameterizedType && List.class.isAssignableFrom((Class)((ParameterizedType)var4).getRawType())) {
            return var4;
         }
      }

      java.lang.reflect.Type var5 = var0.getGenericSuperclass();
      if (var5 instanceof ParameterizedType && List.class.isAssignableFrom((Class)((ParameterizedType)var5).getRawType())) {
         return var5;
      } else {
         return null;
      }
   }

   private static java.lang.reflect.Type getListParameter(Class<?> var0, java.lang.reflect.Type[] var1) {
      label62:
      while(true) {
         int var2 = 0;
         if (var0 == List.class) {
            if (var1.length == 1) {
               return var1[0];
            }

            throw new RuntimeException("Unable to identify parameter type for List<T>");
         }

         java.lang.reflect.Type var4 = getGenericSuperList(var0);
         int var3;
         if (!(var4 instanceof ParameterizedType)) {
            var1 = EMPTY_TYPES;
            Class[] var12 = var0.getInterfaces();

            for(var3 = var12.length; var2 < var3; ++var2) {
               Class var11 = var12[var2];
               if (List.class.isAssignableFrom(var11)) {
                  var0 = var11;
                  continue label62;
               }
            }

            var0 = var0.getSuperclass();
         } else {
            ParameterizedType var6 = (ParameterizedType)var4;
            java.lang.reflect.Type[] var10 = var6.getActualTypeArguments();

            for(var2 = 0; var2 < var10.length; ++var2) {
               java.lang.reflect.Type var5 = var10[var2];
               if (var5 instanceof TypeVariable) {
                  TypeVariable[] var7 = var0.getTypeParameters();
                  if (var1.length != var7.length) {
                     throw new RuntimeException("Type array mismatch");
                  }

                  var3 = 0;

                  boolean var9;
                  while(true) {
                     if (var3 >= var7.length) {
                        var9 = false;
                        break;
                     }

                     if (var5 == var7[var3]) {
                        var10[var2] = var1[var3];
                        var9 = true;
                        break;
                     }

                     ++var3;
                  }

                  if (!var9) {
                     StringBuilder var8 = new StringBuilder();
                     var8.append("Unable to find replacement for ");
                     var8.append(var5);
                     throw new RuntimeException(var8.toString());
                  }
               }
            }

            var0 = (Class)var6.getRawType();
            var1 = var10;
         }
      }
   }

   private boolean isValidForList(java.lang.reflect.Field var1) {
      Class var3 = var1.getType();
      if (!this.javaType.getType().isAssignableFrom(var3)) {
         return false;
      } else {
         java.lang.reflect.Type[] var2 = EMPTY_TYPES;
         if (var1.getGenericType() instanceof ParameterizedType) {
            var2 = ((ParameterizedType)var1.getGenericType()).getActualTypeArguments();
         }

         java.lang.reflect.Type var4 = getListParameter(var3, var2);
         return !(var4 instanceof Class) ? true : this.elementType.isAssignableFrom((Class)var4);
      }
   }

   public JavaType getJavaType() {
      return this.javaType;
   }

   public int id() {
      return this.id;
   }

   public boolean isList() {
      return this.collection.isList();
   }

   public boolean isMap() {
      boolean var1;
      if (this.collection == FieldType.Collection.MAP) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isPacked() {
      return FieldType.Collection.PACKED_VECTOR.equals(this.collection);
   }

   public boolean isPrimitiveScalar() {
      return this.primitiveScalar;
   }

   public boolean isScalar() {
      boolean var1;
      if (this.collection == FieldType.Collection.SCALAR) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isValidForField(java.lang.reflect.Field var1) {
      return FieldType.Collection.VECTOR.equals(this.collection) ? this.isValidForList(var1) : this.javaType.getType().isAssignableFrom(var1.getType());
   }

   static enum Collection {
      private static final Collection[] $VALUES;
      MAP,
      PACKED_VECTOR,
      SCALAR,
      VECTOR;

      private final boolean isList;

      static {
         Collection var0 = new Collection("SCALAR", 0, false);
         SCALAR = var0;
         Collection var1 = new Collection("VECTOR", 1, true);
         VECTOR = var1;
         Collection var2 = new Collection("PACKED_VECTOR", 2, true);
         PACKED_VECTOR = var2;
         Collection var3 = new Collection("MAP", 3, false);
         MAP = var3;
         $VALUES = new Collection[]{var0, var1, var2, var3};
      }

      private Collection(boolean var3) {
         this.isList = var3;
      }

      public boolean isList() {
         return this.isList;
      }
   }
}
