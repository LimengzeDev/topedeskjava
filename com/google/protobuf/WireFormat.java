package com.google.protobuf;

import java.io.IOException;

public final class WireFormat {
   static final int FIXED32_SIZE = 4;
   static final int FIXED64_SIZE = 8;
   static final int MAX_VARINT32_SIZE = 5;
   static final int MAX_VARINT64_SIZE = 10;
   static final int MAX_VARINT_SIZE = 10;
   static final int MESSAGE_SET_ITEM = 1;
   static final int MESSAGE_SET_ITEM_END_TAG = makeTag(1, 4);
   static final int MESSAGE_SET_ITEM_TAG = makeTag(1, 3);
   static final int MESSAGE_SET_MESSAGE = 3;
   static final int MESSAGE_SET_MESSAGE_TAG = makeTag(3, 2);
   static final int MESSAGE_SET_TYPE_ID = 2;
   static final int MESSAGE_SET_TYPE_ID_TAG = makeTag(2, 0);
   static final int TAG_TYPE_BITS = 3;
   static final int TAG_TYPE_MASK = 7;
   public static final int WIRETYPE_END_GROUP = 4;
   public static final int WIRETYPE_FIXED32 = 5;
   public static final int WIRETYPE_FIXED64 = 1;
   public static final int WIRETYPE_LENGTH_DELIMITED = 2;
   public static final int WIRETYPE_START_GROUP = 3;
   public static final int WIRETYPE_VARINT = 0;

   private WireFormat() {
   }

   public static int getTagFieldNumber(int var0) {
      return var0 >>> 3;
   }

   public static int getTagWireType(int var0) {
      return var0 & 7;
   }

   static int makeTag(int var0, int var1) {
      return var0 << 3 | var1;
   }

   static Object readPrimitiveField(CodedInputStream var0, FieldType var1, Utf8Validation var2) throws IOException {
      switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var1.ordinal()]) {
         case 1:
            return var0.readDouble();
         case 2:
            return var0.readFloat();
         case 3:
            return var0.readInt64();
         case 4:
            return var0.readUInt64();
         case 5:
            return var0.readInt32();
         case 6:
            return var0.readFixed64();
         case 7:
            return var0.readFixed32();
         case 8:
            return var0.readBool();
         case 9:
            return var0.readBytes();
         case 10:
            return var0.readUInt32();
         case 11:
            return var0.readSFixed32();
         case 12:
            return var0.readSFixed64();
         case 13:
            return var0.readSInt32();
         case 14:
            return var0.readSInt64();
         case 15:
            return var2.readString(var0);
         case 16:
            throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
         case 17:
            throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
         case 18:
            throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
         default:
            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
      }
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
         FieldType var3 = new FieldType("DOUBLE", 0, WireFormat.JavaType.DOUBLE, 1);
         DOUBLE = var3;
         FieldType var2 = new FieldType("FLOAT", 1, WireFormat.JavaType.FLOAT, 5);
         FLOAT = var2;
         FieldType var16 = new FieldType("INT64", 2, WireFormat.JavaType.LONG, 0);
         INT64 = var16;
         FieldType var6 = new FieldType("UINT64", 3, WireFormat.JavaType.LONG, 0);
         UINT64 = var6;
         FieldType var14 = new FieldType("INT32", 4, WireFormat.JavaType.INT, 0);
         INT32 = var14;
         FieldType var1 = new FieldType("FIXED64", 5, WireFormat.JavaType.LONG, 1);
         FIXED64 = var1;
         FieldType var9 = new FieldType("FIXED32", 6, WireFormat.JavaType.INT, 5);
         FIXED32 = var9;
         FieldType var4 = new FieldType("BOOL", 7, WireFormat.JavaType.BOOLEAN, 0);
         BOOL = var4;
         FieldType var8 = new FieldType("STRING", 8, WireFormat.JavaType.STRING, 2) {
            public boolean isPackable() {
               return false;
            }
         };
         STRING = var8;
         FieldType var0 = new FieldType("GROUP", 9, WireFormat.JavaType.MESSAGE, 3) {
            public boolean isPackable() {
               return false;
            }
         };
         GROUP = var0;
         FieldType var7 = new FieldType("MESSAGE", 10, WireFormat.JavaType.MESSAGE, 2) {
            public boolean isPackable() {
               return false;
            }
         };
         MESSAGE = var7;
         FieldType var17 = new FieldType("BYTES", 11, WireFormat.JavaType.BYTE_STRING, 2) {
            public boolean isPackable() {
               return false;
            }
         };
         BYTES = var17;
         FieldType var11 = new FieldType("UINT32", 12, WireFormat.JavaType.INT, 0);
         UINT32 = var11;
         FieldType var12 = new FieldType("ENUM", 13, WireFormat.JavaType.ENUM, 0);
         ENUM = var12;
         FieldType var13 = new FieldType("SFIXED32", 14, WireFormat.JavaType.INT, 5);
         SFIXED32 = var13;
         FieldType var15 = new FieldType("SFIXED64", 15, WireFormat.JavaType.LONG, 1);
         SFIXED64 = var15;
         FieldType var10 = new FieldType("SINT32", 16, WireFormat.JavaType.INT, 0);
         SINT32 = var10;
         FieldType var5 = new FieldType("SINT64", 17, WireFormat.JavaType.LONG, 0);
         SINT64 = var5;
         $VALUES = new FieldType[]{var3, var2, var16, var6, var14, var1, var9, var4, var8, var0, var7, var17, var11, var12, var13, var15, var10, var5};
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
         JavaType var2 = new JavaType("INT", 0, 0);
         INT = var2;
         JavaType var3 = new JavaType("LONG", 1, 0L);
         LONG = var3;
         JavaType var7 = new JavaType("FLOAT", 2, 0.0F);
         FLOAT = var7;
         JavaType var0 = new JavaType("DOUBLE", 3, 0.0);
         DOUBLE = var0;
         JavaType var6 = new JavaType("BOOLEAN", 4, false);
         BOOLEAN = var6;
         JavaType var1 = new JavaType("STRING", 5, "");
         STRING = var1;
         JavaType var5 = new JavaType("BYTE_STRING", 6, ByteString.EMPTY);
         BYTE_STRING = var5;
         JavaType var8 = new JavaType("ENUM", 7, (Object)null);
         ENUM = var8;
         JavaType var4 = new JavaType("MESSAGE", 8, (Object)null);
         MESSAGE = var4;
         $VALUES = new JavaType[]{var2, var3, var7, var0, var6, var1, var5, var8, var4};
      }

      private JavaType(Object var3) {
         this.defaultDefault = var3;
      }

      Object getDefaultDefault() {
         return this.defaultDefault;
      }
   }

   static enum Utf8Validation {
      private static final Utf8Validation[] $VALUES;
      LAZY,
      LOOSE,
      STRICT;

      static {
         Utf8Validation var0 = new Utf8Validation("LOOSE", 0) {
            Object readString(CodedInputStream var1) throws IOException {
               return var1.readString();
            }
         };
         LOOSE = var0;
         Utf8Validation var1 = new Utf8Validation("STRICT", 1) {
            Object readString(CodedInputStream var1) throws IOException {
               return var1.readStringRequireUtf8();
            }
         };
         STRICT = var1;
         Utf8Validation var2 = new Utf8Validation("LAZY", 2) {
            Object readString(CodedInputStream var1) throws IOException {
               return var1.readBytes();
            }
         };
         LAZY = var2;
         $VALUES = new Utf8Validation[]{var0, var1, var2};
      }

      private Utf8Validation() {
      }

      // $FF: synthetic method
      Utf8Validation(Object var3) {
         this();
      }

      abstract Object readString(CodedInputStream var1) throws IOException;
   }
}
