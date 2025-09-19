package com.google.protobuf;

public enum JavaType {
   private static final JavaType[] $VALUES;
   BOOLEAN,
   BYTE_STRING,
   DOUBLE,
   ENUM,
   FLOAT,
   INT,
   LONG,
   MESSAGE,
   STRING,
   VOID;

   private final Class<?> boxedType;
   private final Object defaultDefault;
   private final Class<?> type;

   static {
      JavaType var4 = new JavaType("VOID", 0, Void.class, Void.class, (Object)null);
      VOID = var4;
      JavaType var9 = new JavaType("INT", 1, Integer.TYPE, Integer.class, 0);
      INT = var9;
      JavaType var6 = new JavaType("LONG", 2, Long.TYPE, Long.class, 0L);
      LONG = var6;
      JavaType var7 = new JavaType("FLOAT", 3, Float.TYPE, Float.class, 0.0F);
      FLOAT = var7;
      JavaType var2 = new JavaType("DOUBLE", 4, Double.TYPE, Double.class, 0.0);
      DOUBLE = var2;
      JavaType var1 = new JavaType("BOOLEAN", 5, Boolean.TYPE, Boolean.class, false);
      BOOLEAN = var1;
      JavaType var8 = new JavaType("STRING", 6, String.class, String.class, "");
      STRING = var8;
      JavaType var3 = new JavaType("BYTE_STRING", 7, ByteString.class, ByteString.class, ByteString.EMPTY);
      BYTE_STRING = var3;
      JavaType var0 = new JavaType("ENUM", 8, Integer.TYPE, Integer.class, (Object)null);
      ENUM = var0;
      JavaType var5 = new JavaType("MESSAGE", 9, Object.class, Object.class, (Object)null);
      MESSAGE = var5;
      $VALUES = new JavaType[]{var4, var9, var6, var7, var2, var1, var8, var3, var0, var5};
   }

   private JavaType(Class var3, Class var4, Object var5) {
      this.type = var3;
      this.boxedType = var4;
      this.defaultDefault = var5;
   }

   public Class<?> getBoxedType() {
      return this.boxedType;
   }

   public Object getDefaultDefault() {
      return this.defaultDefault;
   }

   public Class<?> getType() {
      return this.type;
   }

   public boolean isValidType(Class<?> var1) {
      return this.type.isAssignableFrom(var1);
   }
}
