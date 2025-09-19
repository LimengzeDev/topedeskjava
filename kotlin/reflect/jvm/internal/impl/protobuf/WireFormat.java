package kotlin.reflect.jvm.internal.impl.protobuf;

public final class WireFormat {
   static final int MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
   static final int MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
   static final int MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);
   static final int MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);

   public static int getTagFieldNumber(int var0) {
      return var0 >>> 3;
   }

   static int getTagWireType(int var0) {
      return var0 & 7;
   }

   static int makeTag(int var0, int var1) {
      return var0 << 3 | var1;
   }

   public static enum FieldType {
      private static final FieldType[] $VALUES;
      BOOL,
      BYTES,
      DOUBLE,
      ENUM,
      FIXED32,
      FIXED64,
      FLOAT,
      GROUP,
      INT32,
      INT64,
      MESSAGE,
      SFIXED32,
      SFIXED64,
      SINT32,
      SINT64,
      STRING,
      UINT32,
      UINT64;

      private final JavaType javaType;
      private final int wireType;

      static {
         FieldType var17 = new FieldType("DOUBLE", 0, WireFormat.JavaType.DOUBLE, 1);
         DOUBLE = var17;
         FieldType var3 = new FieldType("FLOAT", 1, WireFormat.JavaType.FLOAT, 5);
         FLOAT = var3;
         FieldType var10 = new FieldType("INT64", 2, WireFormat.JavaType.LONG, 0);
         INT64 = var10;
         FieldType var4 = new FieldType("UINT64", 3, WireFormat.JavaType.LONG, 0);
         UINT64 = var4;
         FieldType var11 = new FieldType("INT32", 4, WireFormat.JavaType.INT, 0);
         INT32 = var11;
         FieldType var5 = new FieldType("FIXED64", 5, WireFormat.JavaType.LONG, 1);
         FIXED64 = var5;
         FieldType var13 = new FieldType("FIXED32", 6, WireFormat.JavaType.INT, 5);
         FIXED32 = var13;
         FieldType var7 = new FieldType("BOOL", 7, WireFormat.JavaType.BOOLEAN, 0);
         BOOL = var7;
         FieldType var14 = new FieldType("STRING", 8, WireFormat.JavaType.STRING, 2) {
            public boolean isPackable() {
               return false;
            }
         };
         STRING = var14;
         FieldType var8 = new FieldType("GROUP", 9, WireFormat.JavaType.MESSAGE, 3) {
            public boolean isPackable() {
               return false;
            }
         };
         GROUP = var8;
         FieldType var0 = new FieldType("MESSAGE", 10, WireFormat.JavaType.MESSAGE, 2) {
            public boolean isPackable() {
               return false;
            }
         };
         MESSAGE = var0;
         FieldType var1 = new FieldType("BYTES", 11, WireFormat.JavaType.BYTE_STRING, 2) {
            public boolean isPackable() {
               return false;
            }
         };
         BYTES = var1;
         FieldType var12 = new FieldType("UINT32", 12, WireFormat.JavaType.INT, 0);
         UINT32 = var12;
         FieldType var16 = new FieldType("ENUM", 13, WireFormat.JavaType.ENUM, 0);
         ENUM = var16;
         FieldType var6 = new FieldType("SFIXED32", 14, WireFormat.JavaType.INT, 5);
         SFIXED32 = var6;
         FieldType var9 = new FieldType("SFIXED64", 15, WireFormat.JavaType.LONG, 1);
         SFIXED64 = var9;
         FieldType var2 = new FieldType("SINT32", 16, WireFormat.JavaType.INT, 0);
         SINT32 = var2;
         FieldType var15 = new FieldType("SINT64", 17, WireFormat.JavaType.LONG, 0);
         SINT64 = var15;
         $VALUES = new FieldType[]{var17, var3, var10, var4, var11, var5, var13, var7, var14, var8, var0, var1, var12, var16, var6, var9, var2, var15};
      }

      private FieldType(JavaType var3, int var4) {
         this.javaType = var3;
         this.wireType = var4;
      }

      // $FF: synthetic method
      FieldType(JavaType var3, int var4, Object var5) {
         this(var3, var4);
      }

      public JavaType getJavaType() {
         return this.javaType;
      }

      public int getWireType() {
         return this.wireType;
      }

      public boolean isPackable() {
         return true;
      }
   }

   public static enum JavaType {
      private static final JavaType[] $VALUES;
      BOOLEAN,
      BYTE_STRING,
      DOUBLE,
      ENUM,
      FLOAT,
      INT,
      LONG,
      MESSAGE,
      STRING;

      private final Object defaultDefault;

      static {
         JavaType var6 = new JavaType("INT", 0, 0);
         INT = var6;
         JavaType var4 = new JavaType("LONG", 1, 0L);
         LONG = var4;
         JavaType var8 = new JavaType("FLOAT", 2, 0.0F);
         FLOAT = var8;
         JavaType var5 = new JavaType("DOUBLE", 3, 0.0);
         DOUBLE = var5;
         JavaType var2 = new JavaType("BOOLEAN", 4, false);
         BOOLEAN = var2;
         JavaType var3 = new JavaType("STRING", 5, "");
         STRING = var3;
         JavaType var7 = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
         BYTE_STRING = var7;
         JavaType var0 = new JavaType("ENUM", 7, (Object)null);
         ENUM = var0;
         JavaType var1 = new JavaType("MESSAGE", 8, (Object)null);
         MESSAGE = var1;
         $VALUES = new JavaType[]{var6, var4, var8, var5, var2, var3, var7, var0, var1};
      }

      private JavaType(Object var3) {
         this.defaultDefault = var3;
      }
   }
}
