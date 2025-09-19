package com.alibaba.android.arouter.facade.enums;

public enum TypeKind {
   private static final TypeKind[] $VALUES;
   BOOLEAN,
   BYTE,
   CHAR,
   DOUBLE,
   FLOAT,
   INT,
   LONG,
   OBJECT,
   PARCELABLE,
   SERIALIZABLE,
   SHORT,
   STRING;

   static {
      TypeKind var1 = new TypeKind("BOOLEAN", 0);
      BOOLEAN = var1;
      TypeKind var7 = new TypeKind("BYTE", 1);
      BYTE = var7;
      TypeKind var8 = new TypeKind("SHORT", 2);
      SHORT = var8;
      TypeKind var11 = new TypeKind("INT", 3);
      INT = var11;
      TypeKind var0 = new TypeKind("LONG", 4);
      LONG = var0;
      TypeKind var9 = new TypeKind("CHAR", 5);
      CHAR = var9;
      TypeKind var5 = new TypeKind("FLOAT", 6);
      FLOAT = var5;
      TypeKind var10 = new TypeKind("DOUBLE", 7);
      DOUBLE = var10;
      TypeKind var4 = new TypeKind("STRING", 8);
      STRING = var4;
      TypeKind var2 = new TypeKind("SERIALIZABLE", 9);
      SERIALIZABLE = var2;
      TypeKind var3 = new TypeKind("PARCELABLE", 10);
      PARCELABLE = var3;
      TypeKind var6 = new TypeKind("OBJECT", 11);
      OBJECT = var6;
      $VALUES = new TypeKind[]{var1, var7, var8, var11, var0, var9, var5, var10, var4, var2, var3, var6};
   }
}
