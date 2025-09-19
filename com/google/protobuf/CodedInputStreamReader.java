package com.google.protobuf;

import java.io.IOException;
import java.util.List;
import java.util.Map;

final class CodedInputStreamReader implements Reader {
   private static final int FIXED32_MULTIPLE_MASK = 3;
   private static final int FIXED64_MULTIPLE_MASK = 7;
   private static final int NEXT_TAG_UNSET = 0;
   private int endGroupTag;
   private final CodedInputStream input;
   private int nextTag = 0;
   private int tag;

   private CodedInputStreamReader(CodedInputStream var1) {
      var1 = (CodedInputStream)Internal.checkNotNull(var1, "input");
      this.input = var1;
      var1.wrapper = this;
   }

   public static CodedInputStreamReader forCodedInput(CodedInputStream var0) {
      return var0.wrapper != null ? var0.wrapper : new CodedInputStreamReader(var0);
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
            var3 = this.tag;
            var5 = this.endGroupTag;
         } catch (Throwable var12) {
            var10000 = var12;
            var10001 = false;
            break label72;
         }

         if (var3 == var5) {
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

   private <T> T readMessage(Schema<T> var1, ExtensionRegistryLite var2) throws IOException {
      int var3 = this.input.readUInt32();
      if (this.input.recursionDepth < this.input.recursionLimit) {
         var3 = this.input.pushLimit(var3);
         Object var4 = var1.newInstance();
         CodedInputStream var5 = this.input;
         ++var5.recursionDepth;
         var1.mergeFrom(var4, this, var2);
         var1.makeImmutable(var4);
         this.input.checkLastTagWas(0);
         CodedInputStream var6 = this.input;
         --var6.recursionDepth;
         this.input.popLimit(var3);
         return var4;
      } else {
         throw InvalidProtocolBufferException.recursionLimitExceeded();
      }
   }

   private void requirePosition(int var1) throws IOException {
      if (this.input.getTotalBytesRead() != var1) {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   private void requireWireType(int var1) throws IOException {
      if (WireFormat.getTagWireType(this.tag) != var1) {
         throw InvalidProtocolBufferException.invalidWireType();
      }
   }

   private void verifyPackedFixed32Length(int var1) throws IOException {
      if ((var1 & 3) != 0) {
         throw InvalidProtocolBufferException.parseFailure();
      }
   }

   private void verifyPackedFixed64Length(int var1) throws IOException {
      if ((var1 & 7) != 0) {
         throw InvalidProtocolBufferException.parseFailure();
      }
   }

   public int getFieldNumber() throws IOException {
      int var1 = this.nextTag;
      if (var1 != 0) {
         this.tag = var1;
         this.nextTag = 0;
      } else {
         this.tag = this.input.readTag();
      }

      var1 = this.tag;
      return var1 != 0 && var1 != this.endGroupTag ? WireFormat.getTagFieldNumber(var1) : Integer.MAX_VALUE;
   }

   public int getTag() {
      return this.tag;
   }

   public boolean readBool() throws IOException {
      this.requireWireType(0);
      return this.input.readBool();
   }

   public void readBoolList(List<Boolean> var1) throws IOException {
      int var2;
      if (var1 instanceof BooleanArrayList) {
         BooleanArrayList var3 = (BooleanArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addBoolean(this.input.readBool());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addBoolean(this.input.readBool());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readBool());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readBool());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      }

   }

   public ByteString readBytes() throws IOException {
      this.requireWireType(2);
      return this.input.readBytes();
   }

   public void readBytesList(List<ByteString> var1) throws IOException {
      if (WireFormat.getTagWireType(this.tag) != 2) {
         throw InvalidProtocolBufferException.invalidWireType();
      } else {
         int var2;
         do {
            var1.add(this.readBytes());
            if (this.input.isAtEnd()) {
               return;
            }

            var2 = this.input.readTag();
         } while(var2 == this.tag);

         this.nextTag = var2;
      }
   }

   public double readDouble() throws IOException {
      this.requireWireType(1);
      return this.input.readDouble();
   }

   public void readDoubleList(List<Double> var1) throws IOException {
      int var2;
      int var3;
      if (var1 instanceof DoubleArrayList) {
         DoubleArrayList var4 = (DoubleArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 1) {
            do {
               var4.addDouble(this.input.readDouble());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         this.verifyPackedFixed64Length(var2);
         var3 = this.input.getTotalBytesRead();

         do {
            var4.addDouble(this.input.readDouble());
         } while(this.input.getTotalBytesRead() < var3 + var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 1) {
            do {
               var1.add(this.input.readDouble());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed64Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readDouble());
         } while(this.input.getTotalBytesRead() < var2 + var3);
      }

   }

   public int readEnum() throws IOException {
      this.requireWireType(0);
      return this.input.readEnum();
   }

   public void readEnumList(List<Integer> var1) throws IOException {
      int var2;
      if (var1 instanceof IntArrayList) {
         IntArrayList var3 = (IntArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addInt(this.input.readEnum());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addInt(this.input.readEnum());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readEnum());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readEnum());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      }

   }

   public int readFixed32() throws IOException {
      this.requireWireType(5);
      return this.input.readFixed32();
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
               var4.addInt(this.input.readFixed32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed32Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var4.addInt(this.input.readFixed32());
         } while(this.input.getTotalBytesRead() < var2 + var3);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 != 2) {
            if (var2 != 5) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            do {
               var1.add(this.input.readFixed32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed32Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readFixed32());
         } while(this.input.getTotalBytesRead() < var2 + var3);
      }

   }

   public long readFixed64() throws IOException {
      this.requireWireType(1);
      return this.input.readFixed64();
   }

   public void readFixed64List(List<Long> var1) throws IOException {
      int var2;
      int var3;
      if (var1 instanceof LongArrayList) {
         LongArrayList var4 = (LongArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 1) {
            do {
               var4.addLong(this.input.readFixed64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         this.verifyPackedFixed64Length(var2);
         var3 = this.input.getTotalBytesRead();

         do {
            var4.addLong(this.input.readFixed64());
         } while(this.input.getTotalBytesRead() < var3 + var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 1) {
            do {
               var1.add(this.input.readFixed64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed64Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readFixed64());
         } while(this.input.getTotalBytesRead() < var2 + var3);
      }

   }

   public float readFloat() throws IOException {
      this.requireWireType(5);
      return this.input.readFloat();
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
               var4.addFloat(this.input.readFloat());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed32Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var4.addFloat(this.input.readFloat());
         } while(this.input.getTotalBytesRead() < var2 + var3);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 != 2) {
            if (var2 != 5) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            do {
               var1.add(this.input.readFloat());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed32Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readFloat());
         } while(this.input.getTotalBytesRead() < var2 + var3);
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
         int var4 = this.tag;

         while(true) {
            var1.add(this.readGroup(var2, var3));
            if (this.input.isAtEnd() || this.nextTag != 0) {
               break;
            }

            int var5 = this.input.readTag();
            if (var5 != var4) {
               this.nextTag = var5;
               break;
            }
         }

      }
   }

   public <T> void readGroupList(List<T> var1, Class<T> var2, ExtensionRegistryLite var3) throws IOException {
      this.readGroupList(var1, Protobuf.getInstance().schemaFor(var2), var3);
   }

   public int readInt32() throws IOException {
      this.requireWireType(0);
      return this.input.readInt32();
   }

   public void readInt32List(List<Integer> var1) throws IOException {
      int var2;
      if (var1 instanceof IntArrayList) {
         IntArrayList var3 = (IntArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addInt(this.input.readInt32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addInt(this.input.readInt32());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readInt32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readInt32());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      }

   }

   public long readInt64() throws IOException {
      this.requireWireType(0);
      return this.input.readInt64();
   }

   public void readInt64List(List<Long> var1) throws IOException {
      int var2;
      if (var1 instanceof LongArrayList) {
         LongArrayList var3 = (LongArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addLong(this.input.readInt64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addLong(this.input.readInt64());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readInt64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readInt64());
         } while(this.input.getTotalBytesRead() < var2);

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
         int var5 = this.tag;

         while(true) {
            var1.add(this.readMessage(var2, var3));
            if (this.input.isAtEnd() || this.nextTag != 0) {
               break;
            }

            int var4 = this.input.readTag();
            if (var4 != var5) {
               this.nextTag = var4;
               break;
            }
         }

      }
   }

   public <T> void readMessageList(List<T> var1, Class<T> var2, ExtensionRegistryLite var3) throws IOException {
      this.readMessageList(var1, Protobuf.getInstance().schemaFor(var2), var3);
   }

   public int readSFixed32() throws IOException {
      this.requireWireType(5);
      return this.input.readSFixed32();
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
               var4.addInt(this.input.readSFixed32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed32Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var4.addInt(this.input.readSFixed32());
         } while(this.input.getTotalBytesRead() < var2 + var3);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 != 2) {
            if (var2 != 5) {
               throw InvalidProtocolBufferException.invalidWireType();
            }

            do {
               var1.add(this.input.readSFixed32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         var2 = this.input.readUInt32();
         this.verifyPackedFixed32Length(var2);
         var3 = this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readSFixed32());
         } while(this.input.getTotalBytesRead() < var3 + var2);
      }

   }

   public long readSFixed64() throws IOException {
      this.requireWireType(1);
      return this.input.readSFixed64();
   }

   public void readSFixed64List(List<Long> var1) throws IOException {
      int var2;
      int var3;
      if (var1 instanceof LongArrayList) {
         LongArrayList var4 = (LongArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 1) {
            do {
               var4.addLong(this.input.readSFixed64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         this.verifyPackedFixed64Length(var2);
         var3 = this.input.getTotalBytesRead();

         do {
            var4.addLong(this.input.readSFixed64());
         } while(this.input.getTotalBytesRead() < var3 + var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 1) {
            do {
               var1.add(this.input.readSFixed64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var3 = this.input.readUInt32();
         this.verifyPackedFixed64Length(var3);
         var2 = this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readSFixed64());
         } while(this.input.getTotalBytesRead() < var2 + var3);
      }

   }

   public int readSInt32() throws IOException {
      this.requireWireType(0);
      return this.input.readSInt32();
   }

   public void readSInt32List(List<Integer> var1) throws IOException {
      int var2;
      if (var1 instanceof IntArrayList) {
         IntArrayList var3 = (IntArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addInt(this.input.readSInt32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addInt(this.input.readSInt32());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readSInt32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readSInt32());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      }

   }

   public long readSInt64() throws IOException {
      this.requireWireType(0);
      return this.input.readSInt64();
   }

   public void readSInt64List(List<Long> var1) throws IOException {
      int var2;
      if (var1 instanceof LongArrayList) {
         LongArrayList var3 = (LongArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addLong(this.input.readSInt64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addLong(this.input.readSInt64());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readSInt64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readSInt64());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      }

   }

   public String readString() throws IOException {
      this.requireWireType(2);
      return this.input.readString();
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
            LazyStringList var5 = (LazyStringList)var1;

            do {
               var5.add(this.readBytes());
               if (this.input.isAtEnd()) {
                  return;
               }

               var3 = this.input.readTag();
            } while(var3 == this.tag);

            this.nextTag = var3;
         } else {
            do {
               String var4;
               if (var2) {
                  var4 = this.readStringRequireUtf8();
               } else {
                  var4 = this.readString();
               }

               var1.add(var4);
               if (this.input.isAtEnd()) {
                  return;
               }

               var3 = this.input.readTag();
            } while(var3 == this.tag);

            this.nextTag = var3;
         }
      }
   }

   public void readStringListRequireUtf8(List<String> var1) throws IOException {
      this.readStringListInternal(var1, true);
   }

   public String readStringRequireUtf8() throws IOException {
      this.requireWireType(2);
      return this.input.readStringRequireUtf8();
   }

   public int readUInt32() throws IOException {
      this.requireWireType(0);
      return this.input.readUInt32();
   }

   public void readUInt32List(List<Integer> var1) throws IOException {
      int var2;
      if (var1 instanceof IntArrayList) {
         IntArrayList var3 = (IntArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addInt(this.input.readUInt32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addInt(this.input.readUInt32());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readUInt32());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readUInt32());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      }

   }

   public long readUInt64() throws IOException {
      this.requireWireType(0);
      return this.input.readUInt64();
   }

   public void readUInt64List(List<Long> var1) throws IOException {
      int var2;
      if (var1 instanceof LongArrayList) {
         LongArrayList var3 = (LongArrayList)var1;
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var3.addLong(this.input.readUInt64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var3.addLong(this.input.readUInt64());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      } else {
         var2 = WireFormat.getTagWireType(this.tag);
         if (var2 == 0) {
            do {
               var1.add(this.input.readUInt64());
               if (this.input.isAtEnd()) {
                  return;
               }

               var2 = this.input.readTag();
            } while(var2 == this.tag);

            this.nextTag = var2;
            return;
         }

         if (var2 != 2) {
            throw InvalidProtocolBufferException.invalidWireType();
         }

         var2 = this.input.readUInt32();
         var2 += this.input.getTotalBytesRead();

         do {
            var1.add(this.input.readUInt64());
         } while(this.input.getTotalBytesRead() < var2);

         this.requirePosition(var2);
      }

   }

   public boolean shouldDiscardUnknownFields() {
      return this.input.shouldDiscardUnknownFields();
   }

   public boolean skipField() throws IOException {
      if (!this.input.isAtEnd()) {
         int var1 = this.tag;
         if (var1 != this.endGroupTag) {
            return this.input.skipField(var1);
         }
      }

      return false;
   }
}
