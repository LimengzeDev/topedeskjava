package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Map;

abstract class BinaryReader implements Reader {
   private static final int FIXED32_MULTIPLE_MASK = 3;
   private static final int FIXED64_MULTIPLE_MASK = 7;

   private BinaryReader() {
   }

   // $FF: synthetic method
   BinaryReader(Object var1) {
      this();
   }

   public static BinaryReader newInstance(ByteBuffer var0, boolean var1) {
      if (var0.hasArray()) {
         return new SafeHeapReader(var0, var1);
      } else {
         throw new IllegalArgumentException("Direct buffers not yet supported");
      }
   }

   public abstract int getTotalBytesRead();

   public boolean shouldDiscardUnknownFields() {
      return false;
   }

   private static final class SafeHeapReader extends BinaryReader {
      private final byte[] buffer;
      private final boolean bufferIsImmutable;
      private int endGroupTag;
      private final int initialPos;
      private int limit;
      private int pos;
      private int tag;

      public SafeHeapReader(ByteBuffer var1, boolean var2) {
         super(null);
         this.bufferIsImmutable = var2;
         this.buffer = var1.array();
         int var3 = var1.arrayOffset() + var1.position();
         this.pos = var3;
         this.initialPos = var3;
         this.limit = var1.arrayOffset() + var1.limit();
      }

      private boolean isAtEnd() {
         boolean var1;
         if (this.pos == this.limit) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      private byte readByte() throws IOException {
         int var1 = this.pos;
         if (var1 != this.limit) {
            byte[] var2 = this.buffer;
            this.pos = var1 + 1;
            return var2[var1];
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      private Object readField(WireFormat.FieldType var1, Class<?> var2, ExtensionRegistryLite var3) throws IOException {
         switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var1.ordinal()]) {
            case 1:
               return this.readBool();
            case 2:
               return this.readBytes();
            case 3:
               return this.readDouble();
            case 4:
               return this.readEnum();
            case 5:
               return this.readFixed32();
            case 6:
               return this.readFixed64();
            case 7:
               return this.readFloat();
            case 8:
               return this.readInt32();
            case 9:
               return this.readInt64();
            case 10:
               return this.readMessage(var2, var3);
            case 11:
               return this.readSFixed32();
            case 12:
               return this.readSFixed64();
            case 13:
               return this.readSInt32();
            case 14:
               return this.readSInt64();
            case 15:
               return this.readStringRequireUtf8();
            case 16:
               return this.readUInt32();
            case 17:
               return this.readUInt64();
            default:
               throw new RuntimeException("unsupported field type.");
         }
      }

      private <T> T readGroup(Schema<T> var1, ExtensionRegistryLite var2) throws IOException {
         int var4 = this.endGroupTag;
         this.endGroupTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.tag), 4);

         Throwable var10000;
         label72: {
            boolean var10001;
            int var3;
            int var5;
            Object var6;
            try {
               var6 = var1.newInstance();
               var1.mergeFrom(var6, this, var2);
               var1.makeImmutable(var6);
               var5 = this.tag;
               var3 = this.endGroupTag;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label72;
            }

            if (var5 == var3) {
               this.endGroupTag = var4;
               return var6;
            }

            label63:
            try {
               throw InvalidProtocolBufferException.parseFailure();
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label63;
            }
         }

         Throwable var13 = var10000;
         this.endGroupTag = var4;
         throw var13;
      }

      private int readLittleEndian32() throws IOException {
         this.requireBytes(4);
         return this.readLittleEndian32_NoCheck();
      }

      private int readLittleEndian32_NoCheck() {
         int var3 = this.pos;
         byte[] var5 = this.buffer;
         this.pos = var3 + 4;
         byte var1 = var5[var3];
         byte var4 = var5[var3 + 1];
         byte var2 = var5[var3 + 2];
         return (var5[var3 + 3] & 255) << 24 | var1 & 255 | (var4 & 255) << 8 | (var2 & 255) << 16;
      }

      private long readLittleEndian64() throws IOException {
         this.requireBytes(8);
         return this.readLittleEndian64_NoCheck();
      }

      private long readLittleEndian64_NoCheck() {
         int var1 = this.pos;
         byte[] var16 = this.buffer;
         this.pos = var1 + 8;
         long var4 = (long)var16[var1];
         long var8 = (long)var16[var1 + 1];
         long var12 = (long)var16[var1 + 2];
         long var14 = (long)var16[var1 + 3];
         long var2 = (long)var16[var1 + 4];
         long var10 = (long)var16[var1 + 5];
         long var6 = (long)var16[var1 + 6];
         return ((long)var16[var1 + 7] & 255L) << 56 | var4 & 255L | (var8 & 255L) << 8 | (var12 & 255L) << 16 | (var14 & 255L) << 24 | (var2 & 255L) << 32 | (var10 & 255L) << 40 | (var6 & 255L) << 48;
      }

      private <T> T readMessage(Schema<T> var1, ExtensionRegistryLite var2) throws IOException {
         int var4 = this.readVarint32();
         this.requireBytes(var4);
         int var3 = this.limit;
         int var5 = this.pos + var4;
         this.limit = var5;

         Throwable var10000;
         label72: {
            boolean var10001;
            Object var6;
            try {
               var6 = var1.newInstance();
               var1.mergeFrom(var6, this, var2);
               var1.makeImmutable(var6);
               var4 = this.pos;
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label72;
            }

            if (var4 == var5) {
               this.limit = var3;
               return var6;
            }

            label63:
            try {
               throw InvalidProtocolBufferException.parseFailure();
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label63;
            }
         }

         Throwable var13 = var10000;
         this.limit = var3;
         throw var13;
      }

      private int readVarint32() throws IOException {
         int var3 = this.pos;
         int var1 = this.limit;
         if (var1 != var3) {
            byte[] var6 = this.buffer;
            int var2 = var3 + 1;
            byte var7 = var6[var3];
            if (var7 >= 0) {
               this.pos = var2;
               return var7;
            } else if (var1 - var2 < 9) {
               return (int)this.readVarint64SlowPath();
            } else {
               var1 = var2 + 1;
               var3 = var7 ^ var6[var2] << 7;
               if (var3 < 0) {
                  var2 = var3 ^ -128;
               } else {
                  var2 = var1 + 1;
                  var3 ^= var6[var1] << 14;
                  if (var3 >= 0) {
                     var3 ^= 16256;
                     var1 = var2;
                     var2 = var3;
                  } else {
                     var1 = var2 + 1;
                     var2 = var3 ^ var6[var2] << 21;
                     if (var2 < 0) {
                        var2 ^= -2080896;
                     } else {
                        int var4 = var1 + 1;
                        int var5 = var6[var1];
                        var3 = var2 ^ var5 << 28 ^ 266354560;
                        var2 = var3;
                        var1 = var4;
                        if (var5 < 0) {
                           var5 = var4 + 1;
                           var2 = var3;
                           var1 = var5;
                           if (var6[var4] < 0) {
                              var4 = var5 + 1;
                              var2 = var3;
                              var1 = var4;
                              if (var6[var5] < 0) {
                                 var5 = var4 + 1;
                                 var2 = var3;
                                 var1 = var5;
                                 if (var6[var4] < 0) {
                                    var4 = var5 + 1;
                                    var2 = var3;
                                    var1 = var4;
                                    if (var6[var5] < 0) {
                                       var1 = var4 + 1;
                                       if (var6[var4] < 0) {
                                          throw InvalidProtocolBufferException.malformedVarint();
                                       }

                                       var2 = var3;
                                    }
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               this.pos = var1;
               return var2;
            }
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      private long readVarint64SlowPath() throws IOException {
         long var3 = 0L;

         for(int var1 = 0; var1 < 64; var1 += 7) {
            byte var2 = this.readByte();
            var3 |= (long)(var2 & 127) << var1;
            if ((var2 & 128) == 0) {
               return var3;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private void requireBytes(int var1) throws IOException {
         if (var1 < 0 || var1 > this.limit - this.pos) {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      private void requirePosition(int var1) throws IOException {
         if (this.pos != var1) {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      }

      private void requireWireType(int var1) throws IOException {
         if (WireFormat.getTagWireType(this.tag) != var1) {
            throw InvalidProtocolBufferException.invalidWireType();
         }
      }

      private void skipBytes(int var1) throws IOException {
         this.requireBytes(var1);
         this.pos += var1;
      }

      private void skipGroup() throws IOException {
         int var1 = this.endGroupTag;
         this.endGroupTag = WireFormat.makeTag(WireFormat.getTagFieldNumber(this.tag), 4);

         while(this.getFieldNumber() != Integer.MAX_VALUE && this.skipField()) {
         }

         if (this.tag == this.endGroupTag) {
            this.endGroupTag = var1;
         } else {
            throw InvalidProtocolBufferException.parseFailure();
         }
      }

      private void skipVarint() throws IOException {
         int var2 = this.limit;
         int var1 = this.pos;
         if (var2 - var1 >= 10) {
            byte[] var4 = this.buffer;

            int var3;
            for(var2 = 0; var2 < 10; var1 = var3) {
               var3 = var1 + 1;
               if (var4[var1] >= 0) {
                  this.pos = var3;
                  return;
               }

               ++var2;
            }
         }

         this.skipVarintSlowPath();
      }

      private void skipVarintSlowPath() throws IOException {
         for(int var1 = 0; var1 < 10; ++var1) {
            if (this.readByte() >= 0) {
               return;
            }
         }

         throw InvalidProtocolBufferException.malformedVarint();
      }

      private void verifyPackedFixed32Length(int var1) throws IOException {
         this.requireBytes(var1);
         if ((var1 & 3) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
         }
      }

      private void verifyPackedFixed64Length(int var1) throws IOException {
         this.requireBytes(var1);
         if ((var1 & 7) != 0) {
            throw InvalidProtocolBufferException.parseFailure();
         }
      }

      public int getFieldNumber() throws IOException {
         if (this.isAtEnd()) {
            return Integer.MAX_VALUE;
         } else {
            int var1 = this.readVarint32();
            this.tag = var1;
            return var1 == this.endGroupTag ? Integer.MAX_VALUE : WireFormat.getTagFieldNumber(var1);
         }
      }

      public int getTag() {
         return this.tag;
      }

      public int getTotalBytesRead() {
         return this.pos - this.initialPos;
      }

      public boolean readBool() throws IOException {
         boolean var1 = false;
         this.requireWireType(0);
         if (this.readVarint32() != 0) {
            var1 = true;
         }

         return var1;
      }

      public void readBoolList(List<Boolean> var1) throws IOException {
         int var2;
         boolean var3;
         if (var1 instanceof BooleanArrayList) {
            BooleanArrayList var4 = (BooleanArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var4.addBoolean(this.readBool());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();

            for(var2 += this.pos; this.pos < var2; var4.addBoolean(var3)) {
               if (this.readVarint32() != 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }
            }

            this.requirePosition(var2);
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readBool());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();

            for(var2 += this.pos; this.pos < var2; var1.add(var3)) {
               if (this.readVarint32() != 0) {
                  var3 = true;
               } else {
                  var3 = false;
               }
            }

            this.requirePosition(var2);
         }

      }

      public ByteString readBytes() throws IOException {
         this.requireWireType(2);
         int var1 = this.readVarint32();
         if (var1 == 0) {
            return ByteString.EMPTY;
         } else {
            this.requireBytes(var1);
            ByteString var2;
            if (this.bufferIsImmutable) {
               var2 = ByteString.wrap(this.buffer, this.pos, var1);
            } else {
               var2 = ByteString.copyFrom(this.buffer, this.pos, var1);
            }

            this.pos += var1;
            return var2;
         }
      }

      public void readBytesList(List<ByteString> var1) throws IOException {
         if (WireFormat.getTagWireType(this.tag) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         } else {
            int var2;
            do {
               var1.add(this.readBytes());
               if (this.isAtEnd()) {
                  return;
               }

               var2 = this.pos;
            } while(this.readVarint32() == this.tag);

            this.pos = var2;
         }
      }

      public double readDouble() throws IOException {
         this.requireWireType(1);
         return Double.longBitsToDouble(this.readLittleEndian64());
      }

      public void readDoubleList(List<Double> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof DoubleArrayList) {
            DoubleArrayList var4 = (DoubleArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 1) {
               do {
                  var4.addDouble(this.readDouble());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            this.verifyPackedFixed64Length(var3);
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addDouble(Double.longBitsToDouble(this.readLittleEndian64_NoCheck()));
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 1) {
               do {
                  var1.add(this.readDouble());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            this.verifyPackedFixed64Length(var3);
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var1.add(Double.longBitsToDouble(this.readLittleEndian64_NoCheck()));
            }
         }

      }

      public int readEnum() throws IOException {
         this.requireWireType(0);
         return this.readVarint32();
      }

      public void readEnumList(List<Integer> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof IntArrayList) {
            IntArrayList var4 = (IntArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var4.addInt(this.readEnum());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addInt(this.readVarint32());
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readEnum());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var1.add(this.readVarint32());
            }
         }

      }

      public int readFixed32() throws IOException {
         this.requireWireType(5);
         return this.readLittleEndian32();
      }

      public void readFixed32List(List<Integer> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof IntArrayList) {
            IntArrayList var4 = (IntArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 != 2) {
               if (var2 != 5) {
                  throw InvalidProtocolBufferException.invalidWireType();
               }

               do {
                  var4.addInt(this.readFixed32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            var3 = this.readVarint32();
            this.verifyPackedFixed32Length(var3);
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addInt(this.readLittleEndian32_NoCheck());
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 != 2) {
               if (var2 != 5) {
                  throw InvalidProtocolBufferException.invalidWireType();
               }

               do {
                  var1.add(this.readFixed32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            var3 = this.readVarint32();
            this.verifyPackedFixed32Length(var3);
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var1.add(this.readLittleEndian32_NoCheck());
            }
         }

      }

      public long readFixed64() throws IOException {
         this.requireWireType(1);
         return this.readLittleEndian64();
      }

      public void readFixed64List(List<Long> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof LongArrayList) {
            LongArrayList var4 = (LongArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 1) {
               do {
                  var4.addLong(this.readFixed64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            this.verifyPackedFixed64Length(var3);
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addLong(this.readLittleEndian64_NoCheck());
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 1) {
               do {
                  var1.add(this.readFixed64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            this.verifyPackedFixed64Length(var3);
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var1.add(this.readLittleEndian64_NoCheck());
            }
         }

      }

      public float readFloat() throws IOException {
         this.requireWireType(5);
         return Float.intBitsToFloat(this.readLittleEndian32());
      }

      public void readFloatList(List<Float> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof FloatArrayList) {
            FloatArrayList var4 = (FloatArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 != 2) {
               if (var2 != 5) {
                  throw InvalidProtocolBufferException.invalidWireType();
               }

               do {
                  var4.addFloat(this.readFloat());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            var2 = this.readVarint32();
            this.verifyPackedFixed32Length(var2);
            var3 = this.pos;

            while(this.pos < var3 + var2) {
               var4.addFloat(Float.intBitsToFloat(this.readLittleEndian32_NoCheck()));
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 != 2) {
               if (var2 != 5) {
                  throw InvalidProtocolBufferException.invalidWireType();
               }

               do {
                  var1.add(this.readFloat());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            var2 = this.readVarint32();
            this.verifyPackedFixed32Length(var2);
            var3 = this.pos;

            while(this.pos < var3 + var2) {
               var1.add(Float.intBitsToFloat(this.readLittleEndian32_NoCheck()));
            }
         }

      }

      public <T> T readGroup(Class<T> var1, ExtensionRegistryLite var2) throws IOException {
         this.requireWireType(3);
         return this.readGroup(Protobuf.getInstance().schemaFor(var1), var2);
      }

      public <T> T readGroupBySchemaWithCheck(Schema<T> var1, ExtensionRegistryLite var2) throws IOException {
         this.requireWireType(3);
         return this.readGroup(var1, var2);
      }

      public <T> void readGroupList(List<T> var1, Schema<T> var2, ExtensionRegistryLite var3) throws IOException {
         if (WireFormat.getTagWireType(this.tag) != 3) {
            throw InvalidProtocolBufferException.invalidWireType();
         } else {
            int var5 = this.tag;

            int var4;
            do {
               var1.add(this.readGroup(var2, var3));
               if (this.isAtEnd()) {
                  return;
               }

               var4 = this.pos;
            } while(this.readVarint32() == var5);

            this.pos = var4;
         }
      }

      public <T> void readGroupList(List<T> var1, Class<T> var2, ExtensionRegistryLite var3) throws IOException {
         this.readGroupList(var1, Protobuf.getInstance().schemaFor(var2), var3);
      }

      public int readInt32() throws IOException {
         this.requireWireType(0);
         return this.readVarint32();
      }

      public void readInt32List(List<Integer> var1) throws IOException {
         int var2;
         if (var1 instanceof IntArrayList) {
            IntArrayList var3 = (IntArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var3.addInt(this.readInt32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            var2 += this.pos;

            while(this.pos < var2) {
               var3.addInt(this.readVarint32());
            }

            this.requirePosition(var2);
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readInt32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            var2 += this.pos;

            while(this.pos < var2) {
               var1.add(this.readVarint32());
            }

            this.requirePosition(var2);
         }

      }

      public long readInt64() throws IOException {
         this.requireWireType(0);
         return this.readVarint64();
      }

      public void readInt64List(List<Long> var1) throws IOException {
         int var2;
         if (var1 instanceof LongArrayList) {
            LongArrayList var3 = (LongArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var3.addLong(this.readInt64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            var2 += this.pos;

            while(this.pos < var2) {
               var3.addLong(this.readVarint64());
            }

            this.requirePosition(var2);
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readInt64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            var2 += this.pos;

            while(this.pos < var2) {
               var1.add(this.readVarint64());
            }

            this.requirePosition(var2);
         }

      }

      public <K, V> void readMap(Map<K, V> param1, MapEntryLite.Metadata<K, V> param2, ExtensionRegistryLite param3) throws IOException {
         // $FF: Couldn't be decompiled
      }

      public <T> T readMessage(Class<T> var1, ExtensionRegistryLite var2) throws IOException {
         this.requireWireType(2);
         return this.readMessage(Protobuf.getInstance().schemaFor(var1), var2);
      }

      public <T> T readMessageBySchemaWithCheck(Schema<T> var1, ExtensionRegistryLite var2) throws IOException {
         this.requireWireType(2);
         return this.readMessage(var1, var2);
      }

      public <T> void readMessageList(List<T> var1, Schema<T> var2, ExtensionRegistryLite var3) throws IOException {
         if (WireFormat.getTagWireType(this.tag) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         } else {
            int var4 = this.tag;

            int var5;
            do {
               var1.add(this.readMessage(var2, var3));
               if (this.isAtEnd()) {
                  return;
               }

               var5 = this.pos;
            } while(this.readVarint32() == var4);

            this.pos = var5;
         }
      }

      public <T> void readMessageList(List<T> var1, Class<T> var2, ExtensionRegistryLite var3) throws IOException {
         this.readMessageList(var1, Protobuf.getInstance().schemaFor(var2), var3);
      }

      public int readSFixed32() throws IOException {
         this.requireWireType(5);
         return this.readLittleEndian32();
      }

      public void readSFixed32List(List<Integer> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof IntArrayList) {
            IntArrayList var4 = (IntArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 != 2) {
               if (var2 != 5) {
                  throw InvalidProtocolBufferException.invalidWireType();
               }

               do {
                  var4.addInt(this.readSFixed32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            var3 = this.readVarint32();
            this.verifyPackedFixed32Length(var3);
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addInt(this.readLittleEndian32_NoCheck());
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 != 2) {
               if (var2 != 5) {
                  throw InvalidProtocolBufferException.invalidWireType();
               }

               do {
                  var1.add(this.readSFixed32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            var2 = this.readVarint32();
            this.verifyPackedFixed32Length(var2);
            var3 = this.pos;

            while(this.pos < var3 + var2) {
               var1.add(this.readLittleEndian32_NoCheck());
            }
         }

      }

      public long readSFixed64() throws IOException {
         this.requireWireType(1);
         return this.readLittleEndian64();
      }

      public void readSFixed64List(List<Long> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof LongArrayList) {
            LongArrayList var4 = (LongArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 1) {
               do {
                  var4.addLong(this.readSFixed64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            this.verifyPackedFixed64Length(var2);
            var3 = this.pos;

            while(this.pos < var3 + var2) {
               var4.addLong(this.readLittleEndian64_NoCheck());
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 1) {
               do {
                  var1.add(this.readSFixed64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            this.verifyPackedFixed64Length(var2);
            var3 = this.pos;

            while(this.pos < var3 + var2) {
               var1.add(this.readLittleEndian64_NoCheck());
            }
         }

      }

      public int readSInt32() throws IOException {
         this.requireWireType(0);
         return CodedInputStream.decodeZigZag32(this.readVarint32());
      }

      public void readSInt32List(List<Integer> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof IntArrayList) {
            IntArrayList var4 = (IntArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var4.addInt(this.readSInt32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addInt(CodedInputStream.decodeZigZag32(this.readVarint32()));
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readSInt32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var1.add(CodedInputStream.decodeZigZag32(this.readVarint32()));
            }
         }

      }

      public long readSInt64() throws IOException {
         this.requireWireType(0);
         return CodedInputStream.decodeZigZag64(this.readVarint64());
      }

      public void readSInt64List(List<Long> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof LongArrayList) {
            LongArrayList var4 = (LongArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var4.addLong(this.readSInt64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addLong(CodedInputStream.decodeZigZag64(this.readVarint64()));
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readSInt64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var1.add(CodedInputStream.decodeZigZag64(this.readVarint64()));
            }
         }

      }

      public String readString() throws IOException {
         return this.readStringInternal(false);
      }

      public String readStringInternal(boolean var1) throws IOException {
         this.requireWireType(2);
         int var3 = this.readVarint32();
         if (var3 == 0) {
            return "";
         } else {
            this.requireBytes(var3);
            if (var1) {
               byte[] var4 = this.buffer;
               int var2 = this.pos;
               if (!Utf8.isValidUtf8(var4, var2, var2 + var3)) {
                  throw InvalidProtocolBufferException.invalidUtf8();
               }
            }

            String var5 = new String(this.buffer, this.pos, var3, Internal.UTF_8);
            this.pos += var3;
            return var5;
         }
      }

      public void readStringList(List<String> var1) throws IOException {
         this.readStringListInternal(var1, false);
      }

      public void readStringListInternal(List<String> var1, boolean var2) throws IOException {
         if (WireFormat.getTagWireType(this.tag) != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         } else {
            int var3;
            if (var1 instanceof LazyStringList && !var2) {
               LazyStringList var4 = (LazyStringList)var1;

               do {
                  var4.add(this.readBytes());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var3 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var3;
            } else {
               do {
                  var1.add(this.readStringInternal(var2));
                  if (this.isAtEnd()) {
                     return;
                  }

                  var3 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var3;
            }
         }
      }

      public void readStringListRequireUtf8(List<String> var1) throws IOException {
         this.readStringListInternal(var1, true);
      }

      public String readStringRequireUtf8() throws IOException {
         return this.readStringInternal(true);
      }

      public int readUInt32() throws IOException {
         this.requireWireType(0);
         return this.readVarint32();
      }

      public void readUInt32List(List<Integer> var1) throws IOException {
         int var2;
         int var3;
         if (var1 instanceof IntArrayList) {
            IntArrayList var4 = (IntArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var4.addInt(this.readUInt32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var3 = this.readVarint32();
            var2 = this.pos;

            while(this.pos < var2 + var3) {
               var4.addInt(this.readVarint32());
            }
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readUInt32());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            var3 = this.pos;

            while(this.pos < var3 + var2) {
               var1.add(this.readVarint32());
            }
         }

      }

      public long readUInt64() throws IOException {
         this.requireWireType(0);
         return this.readVarint64();
      }

      public void readUInt64List(List<Long> var1) throws IOException {
         int var2;
         if (var1 instanceof LongArrayList) {
            LongArrayList var3 = (LongArrayList)var1;
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var3.addLong(this.readUInt64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            var2 += this.pos;

            while(this.pos < var2) {
               var3.addLong(this.readVarint64());
            }

            this.requirePosition(var2);
         } else {
            var2 = WireFormat.getTagWireType(this.tag);
            if (var2 == 0) {
               do {
                  var1.add(this.readUInt64());
                  if (this.isAtEnd()) {
                     return;
                  }

                  var2 = this.pos;
               } while(this.readVarint32() == this.tag);

               this.pos = var2;
               return;
            }

            if (var2 != 2) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            var2 = this.readVarint32();
            var2 += this.pos;

            while(this.pos < var2) {
               var1.add(this.readVarint64());
            }

            this.requirePosition(var2);
         }

      }

      public long readVarint64() throws IOException {
         int var3 = this.pos;
         int var1 = this.limit;
         if (var1 == var3) {
            throw InvalidProtocolBufferException.truncatedMessage();
         } else {
            byte[] var8 = this.buffer;
            int var2 = var3 + 1;
            byte var9 = var8[var3];
            if (var9 >= 0) {
               this.pos = var2;
               return (long)var9;
            } else if (var1 - var2 < 9) {
               return this.readVarint64SlowPath();
            } else {
               long var4;
               label54: {
                  var1 = var2 + 1;
                  var3 = var9 ^ var8[var2] << 7;
                  if (var3 < 0) {
                     var2 = var3 ^ -128;
                  } else {
                     var2 = var1 + 1;
                     var3 ^= var8[var1] << 14;
                     if (var3 >= 0) {
                        var4 = (long)(var3 ^ 16256);
                        var1 = var2;
                        break label54;
                     }

                     var1 = var2 + 1;
                     var2 = var3 ^ var8[var2] << 21;
                     if (var2 >= 0) {
                        long var6;
                        label46: {
                           var4 = (long)var2;
                           var2 = var1 + 1;
                           var6 = var4 ^ (long)var8[var1] << 28;
                           if (var6 >= 0L) {
                              var4 = 266354560L;
                              var1 = var2;
                           } else {
                              var1 = var2 + 1;
                              var6 ^= (long)var8[var2] << 35;
                              if (var6 < 0L) {
                                 var4 = -34093383808L;
                                 break label46;
                              }

                              var2 = var1 + 1;
                              var6 ^= (long)var8[var1] << 42;
                              if (var6 < 0L) {
                                 var1 = var2 + 1;
                                 var6 ^= (long)var8[var2] << 49;
                                 if (var6 >= 0L) {
                                    var2 = var1 + 1;
                                    var4 = var6 ^ (long)var8[var1] << 56 ^ 71499008037633920L;
                                    if (var4 < 0L) {
                                       var1 = var2 + 1;
                                       if ((long)var8[var2] < 0L) {
                                          throw InvalidProtocolBufferException.malformedVarint();
                                       }
                                    } else {
                                       var1 = var2;
                                    }
                                    break label54;
                                 }

                                 var4 = -558586000294016L;
                                 break label46;
                              }

                              var4 = 4363953127296L;
                              var1 = var2;
                           }

                           var4 ^= var6;
                           break label54;
                        }

                        var4 ^= var6;
                        break label54;
                     }

                     var2 ^= -2080896;
                  }

                  var4 = (long)var2;
               }

               this.pos = var1;
               return var4;
            }
         }
      }

      public boolean skipField() throws IOException {
         if (!this.isAtEnd()) {
            int var1 = this.tag;
            if (var1 != this.endGroupTag) {
               var1 = WireFormat.getTagWireType(var1);
               if (var1 != 0) {
                  if (var1 != 1) {
                     if (var1 != 2) {
                        if (var1 != 3) {
                           if (var1 == 5) {
                              this.skipBytes(4);
                              return true;
                           }

                           throw InvalidProtocolBufferException.invalidWireType();
                        }

                        this.skipGroup();
                        return true;
                     }

                     this.skipBytes(this.readVarint32());
                     return true;
                  }

                  this.skipBytes(8);
                  return true;
               }

               this.skipVarint();
               return true;
            }
         }

         return false;
      }
   }
}
