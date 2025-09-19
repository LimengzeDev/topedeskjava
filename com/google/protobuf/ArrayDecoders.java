package com.google.protobuf;

import java.io.IOException;
import java.util.Objects;

final class ArrayDecoders {
   static int decodeBoolList(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      BooleanArrayList var8 = (BooleanArrayList)var4;
      var2 = decodeVarint64(var1, var2, var5);
      boolean var7;
      if (var5.long1 != 0L) {
         var7 = true;
      } else {
         var7 = false;
      }

      var8.addBoolean(var7);

      for(; var2 < var3; var8.addBoolean(var7)) {
         int var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var2 = decodeVarint64(var1, var6, var5);
         if (var5.long1 != 0L) {
            var7 = true;
         } else {
            var7 = false;
         }
      }

      return var2;
   }

   static int decodeBytes(byte[] var0, int var1, Registers var2) throws InvalidProtocolBufferException {
      int var3 = decodeVarint32(var0, var1, var2);
      var1 = var2.int1;
      if (var1 >= 0) {
         if (var1 <= var0.length - var3) {
            if (var1 == 0) {
               var2.object1 = ByteString.EMPTY;
               return var3;
            } else {
               var2.object1 = ByteString.copyFrom(var0, var3, var1);
               return var3 + var1;
            }
         } else {
            throw InvalidProtocolBufferException.truncatedMessage();
         }
      } else {
         throw InvalidProtocolBufferException.negativeSize();
      }
   }

   static int decodeBytesList(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) throws InvalidProtocolBufferException {
      var2 = decodeVarint32(var1, var2, var5);
      int var7 = var5.int1;
      if (var7 >= 0) {
         if (var7 > var1.length - var2) {
            throw InvalidProtocolBufferException.truncatedMessage();
         } else {
            if (var7 == 0) {
               var4.add(ByteString.EMPTY);
            } else {
               var4.add(ByteString.copyFrom(var1, var2, var7));
               var2 += var7;
            }

            while(var2 < var3) {
               int var6 = decodeVarint32(var1, var2, var5);
               if (var0 != var5.int1) {
                  break;
               }

               var6 = decodeVarint32(var1, var6, var5);
               var2 = var5.int1;
               if (var2 < 0) {
                  throw InvalidProtocolBufferException.negativeSize();
               }

               if (var2 > var1.length - var6) {
                  throw InvalidProtocolBufferException.truncatedMessage();
               }

               if (var2 == 0) {
                  var4.add(ByteString.EMPTY);
                  var2 = var6;
               } else {
                  var4.add(ByteString.copyFrom(var1, var6, var2));
                  var2 += var6;
               }
            }

            return var2;
         }
      } else {
         throw InvalidProtocolBufferException.negativeSize();
      }
   }

   static double decodeDouble(byte[] var0, int var1) {
      return Double.longBitsToDouble(decodeFixed64(var0, var1));
   }

   static int decodeDoubleList(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      DoubleArrayList var7 = (DoubleArrayList)var4;
      var7.addDouble(decodeDouble(var1, var2));

      int var6;
      for(var2 += 8; var2 < var3; var2 = var6 + 8) {
         var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var7.addDouble(decodeDouble(var1, var6));
      }

      return var2;
   }

   static int decodeExtension(int var0, byte[] var1, int var2, int var3, GeneratedMessageLite.ExtendableMessage<?, ?> var4, GeneratedMessageLite.GeneratedExtension<?, ?> var5, UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> var6, Registers var7) throws IOException {
      FieldSet var12 = var4.extensions;
      int var8 = var0 >>> 3;
      boolean var9 = var5.descriptor.isRepeated();
      IntArrayList var11 = null;
      Object var10 = null;
      UnknownFieldSetLite var20;
      if (var9 && var5.descriptor.isPacked()) {
         LongArrayList var16;
         IntArrayList var17;
         switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var5.getLiteType().ordinal()]) {
            case 1:
               DoubleArrayList var22 = new DoubleArrayList();
               var0 = decodePackedDoubleList(var1, var2, var22, var7);
               var12.setField(var5.descriptor, var22);
               break;
            case 2:
               FloatArrayList var21 = new FloatArrayList();
               var0 = decodePackedFloatList(var1, var2, var21, var7);
               var12.setField(var5.descriptor, var21);
               break;
            case 3:
            case 4:
               var16 = new LongArrayList();
               var0 = decodePackedVarint64List(var1, var2, var16, var7);
               var12.setField(var5.descriptor, var16);
               break;
            case 5:
            case 6:
               var17 = new IntArrayList();
               var0 = decodePackedVarint32List(var1, var2, var17, var7);
               var12.setField(var5.descriptor, var17);
               break;
            case 7:
            case 8:
               var16 = new LongArrayList();
               var0 = decodePackedFixed64List(var1, var2, var16, var7);
               var12.setField(var5.descriptor, var16);
               break;
            case 9:
            case 10:
               var17 = new IntArrayList();
               var0 = decodePackedFixed32List(var1, var2, var17, var7);
               var12.setField(var5.descriptor, var17);
               break;
            case 11:
               BooleanArrayList var18 = new BooleanArrayList();
               var0 = decodePackedBoolList(var1, var2, var18, var7);
               var12.setField(var5.descriptor, var18);
               break;
            case 12:
               var17 = new IntArrayList();
               var0 = decodePackedSInt32List(var1, var2, var17, var7);
               var12.setField(var5.descriptor, var17);
               break;
            case 13:
               var16 = new LongArrayList();
               var0 = decodePackedSInt64List(var1, var2, var16, var7);
               var12.setField(var5.descriptor, var16);
               break;
            case 14:
               var11 = new IntArrayList();
               var0 = decodePackedVarint32List(var1, var2, var11, var7);
               var20 = var4.unknownFields;
               if (var20 == UnknownFieldSetLite.getDefaultInstance()) {
                  var20 = (UnknownFieldSetLite)var10;
               }

               var20 = (UnknownFieldSetLite)SchemaUtil.filterUnknownEnumList(var8, var11, (Internal.EnumLiteMap)var5.descriptor.getEnumType(), var20, var6);
               if (var20 != null) {
                  var4.unknownFields = var20;
               }

               var12.setField(var5.descriptor, var11);
               break;
            default:
               StringBuilder var23 = new StringBuilder();
               var23.append("Type cannot be packed: ");
               var23.append(var5.descriptor.getLiteType());
               throw new IllegalStateException(var23.toString());
         }
      } else {
         Object var13;
         if (var5.getLiteType() == WireFormat.FieldType.ENUM) {
            var2 = decodeVarint32(var1, var2, var7);
            if (var5.descriptor.getEnumType().findValueByNumber(var7.int1) == null) {
               UnknownFieldSetLite var15 = var4.unknownFields;
               var20 = var15;
               if (var15 == UnknownFieldSetLite.getDefaultInstance()) {
                  var20 = UnknownFieldSetLite.newInstance();
                  var4.unknownFields = var20;
               }

               SchemaUtil.storeUnknownEnum(var8, var7.int1, var20, var6);
               return var2;
            }

            var13 = var7.int1;
         } else {
            label125: {
               label101: {
                  switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var5.getLiteType().ordinal()]) {
                     case 1:
                        var13 = decodeDouble(var1, var2);
                        break;
                     case 2:
                        var13 = decodeFloat(var1, var2);
                        break label101;
                     case 3:
                     case 4:
                        var2 = decodeVarint64(var1, var2, var7);
                        var13 = var7.long1;
                        break label125;
                     case 5:
                     case 6:
                        var2 = decodeVarint32(var1, var2, var7);
                        var13 = var7.int1;
                        break label125;
                     case 7:
                     case 8:
                        var13 = decodeFixed64(var1, var2);
                        break;
                     case 9:
                     case 10:
                        var13 = decodeFixed32(var1, var2);
                        break label101;
                     case 11:
                        var2 = decodeVarint64(var1, var2, var7);
                        if (var7.long1 != 0L) {
                           var9 = true;
                        } else {
                           var9 = false;
                        }

                        var13 = var9;
                        break label125;
                     case 12:
                        var2 = decodeVarint32(var1, var2, var7);
                        var13 = CodedInputStream.decodeZigZag32(var7.int1);
                        break label125;
                     case 13:
                        var2 = decodeVarint64(var1, var2, var7);
                        var13 = CodedInputStream.decodeZigZag64(var7.long1);
                        break label125;
                     case 14:
                        throw new IllegalStateException("Shouldn't reach here.");
                     case 15:
                        var2 = decodeBytes(var1, var2, var7);
                        var13 = var7.object1;
                        break label125;
                     case 16:
                        var2 = decodeString(var1, var2, var7);
                        var13 = var7.object1;
                        break label125;
                     case 17:
                        var2 = decodeGroupField(Protobuf.getInstance().schemaFor(var5.getMessageDefaultInstance().getClass()), var1, var2, var3, var8 << 3 | 4, var7);
                        var13 = var7.object1;
                        break label125;
                     case 18:
                        var2 = decodeMessageField(Protobuf.getInstance().schemaFor(var5.getMessageDefaultInstance().getClass()), var1, var2, var3, var7);
                        var13 = var7.object1;
                        break label125;
                     default:
                        var13 = var11;
                        break label125;
                  }

                  var2 += 8;
                  break label125;
               }

               var2 += 4;
            }
         }

         if (var5.isRepeated()) {
            var12.addRepeatedField(var5.descriptor, var13);
         } else {
            var0 = null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var5.getLiteType().ordinal()];
            Object var14;
            if (var0 != 17 && var0 != 18) {
               var14 = var13;
            } else {
               Object var19 = var12.getField(var5.descriptor);
               var14 = var13;
               if (var19 != null) {
                  var14 = Internal.mergeMessage(var19, var13);
               }
            }

            var12.setField(var5.descriptor, var14);
         }

         var0 = var2;
      }

      return var0;
   }

   static int decodeExtensionOrUnknownField(int var0, byte[] var1, int var2, int var3, Object var4, MessageLite var5, UnknownFieldSchema<UnknownFieldSetLite, UnknownFieldSetLite> var6, Registers var7) throws IOException {
      GeneratedMessageLite.GeneratedExtension var8 = var7.extensionRegistry.findLiteExtensionByNumber(var5, var0 >>> 3);
      if (var8 == null) {
         return decodeUnknownField(var0, var1, var2, var3, MessageSchema.getMutableUnknownFields(var4), var7);
      } else {
         GeneratedMessageLite.ExtendableMessage var9 = (GeneratedMessageLite.ExtendableMessage)var4;
         var9.ensureExtensionsAreMutable();
         return decodeExtension(var0, var1, var2, var3, var9, var8, var6, var7);
      }
   }

   static int decodeFixed32(byte[] var0, int var1) {
      byte var2 = var0[var1];
      byte var3 = var0[var1 + 1];
      byte var4 = var0[var1 + 2];
      return (var0[var1 + 3] & 255) << 24 | var2 & 255 | (var3 & 255) << 8 | (var4 & 255) << 16;
   }

   static int decodeFixed32List(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      IntArrayList var7 = (IntArrayList)var4;
      var7.addInt(decodeFixed32(var1, var2));

      int var6;
      for(var2 += 4; var2 < var3; var2 = var6 + 4) {
         var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var7.addInt(decodeFixed32(var1, var6));
      }

      return var2;
   }

   static long decodeFixed64(byte[] var0, int var1) {
      long var4 = (long)var0[var1];
      long var8 = (long)var0[var1 + 1];
      long var10 = (long)var0[var1 + 2];
      long var12 = (long)var0[var1 + 3];
      long var6 = (long)var0[var1 + 4];
      long var2 = (long)var0[var1 + 5];
      long var14 = (long)var0[var1 + 6];
      return ((long)var0[var1 + 7] & 255L) << 56 | var4 & 255L | (var8 & 255L) << 8 | (var10 & 255L) << 16 | (var12 & 255L) << 24 | (var6 & 255L) << 32 | (var2 & 255L) << 40 | (var14 & 255L) << 48;
   }

   static int decodeFixed64List(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      LongArrayList var7 = (LongArrayList)var4;
      var7.addLong(decodeFixed64(var1, var2));

      int var6;
      for(var2 += 8; var2 < var3; var2 = var6 + 8) {
         var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var7.addLong(decodeFixed64(var1, var6));
      }

      return var2;
   }

   static float decodeFloat(byte[] var0, int var1) {
      return Float.intBitsToFloat(decodeFixed32(var0, var1));
   }

   static int decodeFloatList(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      FloatArrayList var7 = (FloatArrayList)var4;
      var7.addFloat(decodeFloat(var1, var2));

      int var6;
      for(var2 += 4; var2 < var3; var2 = var6 + 4) {
         var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var7.addFloat(decodeFloat(var1, var6));
      }

      return var2;
   }

   static int decodeGroupField(Schema var0, byte[] var1, int var2, int var3, int var4, Registers var5) throws IOException {
      MessageSchema var7 = (MessageSchema)var0;
      Object var6 = var7.newInstance();
      var2 = var7.parseProto2Message(var6, var1, var2, var3, var4, var5);
      var7.makeImmutable(var6);
      var5.object1 = var6;
      return var2;
   }

   static int decodeGroupList(Schema var0, int var1, byte[] var2, int var3, int var4, Internal.ProtobufList<?> var5, Registers var6) throws IOException {
      int var7 = var1 & -8 | 4;
      var3 = decodeGroupField(var0, var2, var3, var4, var7, var6);
      var5.add(var6.object1);

      while(var3 < var4) {
         int var8 = decodeVarint32(var2, var3, var6);
         if (var1 != var6.int1) {
            break;
         }

         var3 = decodeGroupField(var0, var2, var8, var4, var7, var6);
         var5.add(var6.object1);
      }

      return var3;
   }

   static int decodeMessageField(Schema var0, byte[] var1, int var2, int var3, Registers var4) throws IOException {
      int var6 = var2 + 1;
      byte var7 = var1[var2];
      var2 = var6;
      int var5 = var7;
      if (var7 < 0) {
         var2 = decodeVarint32(var7, var1, var6, var4);
         var5 = var4.int1;
      }

      if (var5 >= 0 && var5 <= var3 - var2) {
         Object var8 = var0.newInstance();
         var3 = var5 + var2;
         var0.mergeFrom(var8, var1, var2, var3, var4);
         var0.makeImmutable(var8);
         var4.object1 = var8;
         return var3;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodeMessageList(Schema<?> var0, int var1, byte[] var2, int var3, int var4, Internal.ProtobufList<?> var5, Registers var6) throws IOException {
      var3 = decodeMessageField(var0, var2, var3, var4, var6);
      var5.add(var6.object1);

      while(var3 < var4) {
         int var7 = decodeVarint32(var2, var3, var6);
         if (var1 != var6.int1) {
            break;
         }

         var3 = decodeMessageField(var0, var2, var7, var4, var6);
         var5.add(var6.object1);
      }

      return var3;
   }

   static int decodePackedBoolList(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      BooleanArrayList var6 = (BooleanArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);

      int var4;
      boolean var5;
      for(var4 = var3.int1 + var1; var1 < var4; var6.addBoolean(var5)) {
         var1 = decodeVarint64(var0, var1, var3);
         if (var3.long1 != 0L) {
            var5 = true;
         } else {
            var5 = false;
         }
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedDoubleList(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      DoubleArrayList var5 = (DoubleArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);

      int var4;
      for(var4 = var3.int1 + var1; var1 < var4; var1 += 8) {
         var5.addDouble(decodeDouble(var0, var1));
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedFixed32List(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      IntArrayList var5 = (IntArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);

      int var4;
      for(var4 = var3.int1 + var1; var1 < var4; var1 += 4) {
         var5.addInt(decodeFixed32(var0, var1));
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedFixed64List(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      LongArrayList var5 = (LongArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);

      int var4;
      for(var4 = var3.int1 + var1; var1 < var4; var1 += 8) {
         var5.addLong(decodeFixed64(var0, var1));
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedFloatList(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      FloatArrayList var5 = (FloatArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);

      int var4;
      for(var4 = var3.int1 + var1; var1 < var4; var1 += 4) {
         var5.addFloat(decodeFloat(var0, var1));
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedSInt32List(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      IntArrayList var5 = (IntArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);
      int var4 = var3.int1 + var1;

      while(var1 < var4) {
         var1 = decodeVarint32(var0, var1, var3);
         var5.addInt(CodedInputStream.decodeZigZag32(var3.int1));
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedSInt64List(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      LongArrayList var5 = (LongArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);
      int var4 = var3.int1 + var1;

      while(var1 < var4) {
         var1 = decodeVarint64(var0, var1, var3);
         var5.addLong(CodedInputStream.decodeZigZag64(var3.long1));
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedVarint32List(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      IntArrayList var5 = (IntArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);
      int var4 = var3.int1 + var1;

      while(var1 < var4) {
         var1 = decodeVarint32(var0, var1, var3);
         var5.addInt(var3.int1);
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodePackedVarint64List(byte[] var0, int var1, Internal.ProtobufList<?> var2, Registers var3) throws IOException {
      LongArrayList var5 = (LongArrayList)var2;
      var1 = decodeVarint32(var0, var1, var3);
      int var4 = var3.int1 + var1;

      while(var1 < var4) {
         var1 = decodeVarint64(var0, var1, var3);
         var5.addLong(var3.long1);
      }

      if (var1 == var4) {
         return var1;
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   static int decodeSInt32List(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      IntArrayList var7 = (IntArrayList)var4;
      var2 = decodeVarint32(var1, var2, var5);
      var7.addInt(CodedInputStream.decodeZigZag32(var5.int1));

      while(var2 < var3) {
         int var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var2 = decodeVarint32(var1, var6, var5);
         var7.addInt(CodedInputStream.decodeZigZag32(var5.int1));
      }

      return var2;
   }

   static int decodeSInt64List(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      LongArrayList var7 = (LongArrayList)var4;
      var2 = decodeVarint64(var1, var2, var5);
      var7.addLong(CodedInputStream.decodeZigZag64(var5.long1));

      while(var2 < var3) {
         int var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var2 = decodeVarint64(var1, var6, var5);
         var7.addLong(CodedInputStream.decodeZigZag64(var5.long1));
      }

      return var2;
   }

   static int decodeString(byte[] var0, int var1, Registers var2) throws InvalidProtocolBufferException {
      int var3 = decodeVarint32(var0, var1, var2);
      var1 = var2.int1;
      if (var1 >= 0) {
         if (var1 == 0) {
            var2.object1 = "";
            return var3;
         } else {
            var2.object1 = new String(var0, var3, var1, Internal.UTF_8);
            return var3 + var1;
         }
      } else {
         throw InvalidProtocolBufferException.negativeSize();
      }
   }

   static int decodeStringList(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) throws InvalidProtocolBufferException {
      var2 = decodeVarint32(var1, var2, var5);
      int var7 = var5.int1;
      if (var7 < 0) {
         throw InvalidProtocolBufferException.negativeSize();
      } else {
         if (var7 == 0) {
            var4.add("");
         } else {
            var4.add(new String(var1, var2, var7, Internal.UTF_8));
            var2 += var7;
         }

         while(var2 < var3) {
            int var6 = decodeVarint32(var1, var2, var5);
            if (var0 != var5.int1) {
               break;
            }

            var6 = decodeVarint32(var1, var6, var5);
            var2 = var5.int1;
            if (var2 < 0) {
               throw InvalidProtocolBufferException.negativeSize();
            }

            if (var2 == 0) {
               var4.add("");
               var2 = var6;
            } else {
               var4.add(new String(var1, var6, var2, Internal.UTF_8));
               var2 += var6;
            }
         }

         return var2;
      }
   }

   static int decodeStringListRequireUtf8(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) throws InvalidProtocolBufferException {
      var2 = decodeVarint32(var1, var2, var5);
      int var7 = var5.int1;
      if (var7 < 0) {
         throw InvalidProtocolBufferException.negativeSize();
      } else {
         int var6;
         if (var7 == 0) {
            var4.add("");
         } else {
            var6 = var2 + var7;
            if (!Utf8.isValidUtf8(var1, var2, var6)) {
               throw InvalidProtocolBufferException.invalidUtf8();
            }

            var4.add(new String(var1, var2, var7, Internal.UTF_8));
            var2 = var6;
         }

         while(var2 < var3) {
            var6 = decodeVarint32(var1, var2, var5);
            if (var0 != var5.int1) {
               break;
            }

            var2 = decodeVarint32(var1, var6, var5);
            var7 = var5.int1;
            if (var7 < 0) {
               throw InvalidProtocolBufferException.negativeSize();
            }

            if (var7 == 0) {
               var4.add("");
            } else {
               var6 = var2 + var7;
               if (!Utf8.isValidUtf8(var1, var2, var6)) {
                  throw InvalidProtocolBufferException.invalidUtf8();
               }

               var4.add(new String(var1, var2, var7, Internal.UTF_8));
               var2 = var6;
            }
         }

         return var2;
      }
   }

   static int decodeStringRequireUtf8(byte[] var0, int var1, Registers var2) throws InvalidProtocolBufferException {
      var1 = decodeVarint32(var0, var1, var2);
      int var3 = var2.int1;
      if (var3 >= 0) {
         if (var3 == 0) {
            var2.object1 = "";
            return var1;
         } else {
            var2.object1 = Utf8.decodeUtf8(var0, var1, var3);
            return var1 + var3;
         }
      } else {
         throw InvalidProtocolBufferException.negativeSize();
      }
   }

   static int decodeUnknownField(int var0, byte[] var1, int var2, int var3, UnknownFieldSetLite var4, Registers var5) throws InvalidProtocolBufferException {
      if (WireFormat.getTagFieldNumber(var0) == 0) {
         throw InvalidProtocolBufferException.invalidTag();
      } else {
         int var6 = WireFormat.getTagWireType(var0);
         if (var6 == 0) {
            var2 = decodeVarint64(var1, var2, var5);
            var4.storeField(var0, var5.long1);
            return var2;
         } else if (var6 == 1) {
            var4.storeField(var0, decodeFixed64(var1, var2));
            return var2 + 8;
         } else if (var6 == 2) {
            var2 = decodeVarint32(var1, var2, var5);
            var3 = var5.int1;
            if (var3 >= 0) {
               if (var3 <= var1.length - var2) {
                  if (var3 == 0) {
                     var4.storeField(var0, ByteString.EMPTY);
                  } else {
                     var4.storeField(var0, ByteString.copyFrom(var1, var2, var3));
                  }

                  return var2 + var3;
               } else {
                  throw InvalidProtocolBufferException.truncatedMessage();
               }
            } else {
               throw InvalidProtocolBufferException.negativeSize();
            }
         } else if (var6 != 3) {
            if (var6 == 5) {
               var4.storeField(var0, decodeFixed32(var1, var2));
               return var2 + 4;
            } else {
               throw InvalidProtocolBufferException.invalidTag();
            }
         } else {
            UnknownFieldSetLite var9 = UnknownFieldSetLite.newInstance();
            int var8 = var0 & -8 | 4;
            var6 = 0;

            int var7;
            while(true) {
               var7 = var2;
               if (var2 >= var3) {
                  break;
               }

               var7 = decodeVarint32(var1, var2, var5);
               var6 = var5.int1;
               if (var6 == var8) {
                  break;
               }

               var2 = decodeUnknownField(var6, var1, var7, var3, var9, var5);
            }

            if (var7 <= var3 && var6 == var8) {
               var4.storeField(var0, var9);
               return var7;
            } else {
               throw InvalidProtocolBufferException.parseFailure();
            }
         }
      }
   }

   static int decodeVarint32(int var0, byte[] var1, int var2, Registers var3) {
      int var4 = var0 & 127;
      var0 = var2 + 1;
      byte var7 = var1[var2];
      if (var7 >= 0) {
         var3.int1 = var4 | var7 << 7;
         return var0;
      } else {
         var2 = var4 | (var7 & 127) << 7;
         var4 = var0 + 1;
         byte var6 = var1[var0];
         if (var6 >= 0) {
            var3.int1 = var2 | var6 << 14;
            return var4;
         } else {
            var0 = var2 | (var6 & 127) << 14;
            var2 = var4 + 1;
            byte var8 = var1[var4];
            if (var8 >= 0) {
               var3.int1 = var0 | var8 << 21;
               return var2;
            } else {
               var4 = var0 | (var8 & 127) << 21;
               var0 = var2 + 1;
               byte var5 = var1[var2];
               if (var5 >= 0) {
                  var3.int1 = var4 | var5 << 28;
                  return var0;
               } else {
                  while(true) {
                     var2 = var0 + 1;
                     if (var1[var0] >= 0) {
                        var3.int1 = var4 | (var5 & 127) << 28;
                        return var2;
                     }

                     var0 = var2;
                  }
               }
            }
         }
      }
   }

   static int decodeVarint32(byte[] var0, int var1, Registers var2) {
      int var3 = var1 + 1;
      byte var4 = var0[var1];
      if (var4 >= 0) {
         var2.int1 = var4;
         return var3;
      } else {
         return decodeVarint32(var4, var0, var3, var2);
      }
   }

   static int decodeVarint32List(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      IntArrayList var7 = (IntArrayList)var4;
      var2 = decodeVarint32(var1, var2, var5);
      var7.addInt(var5.int1);

      while(var2 < var3) {
         int var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var2 = decodeVarint32(var1, var6, var5);
         var7.addInt(var5.int1);
      }

      return var2;
   }

   static int decodeVarint64(long var0, byte[] var2, int var3, Registers var4) {
      int var7 = var3 + 1;
      byte var6 = var2[var3];
      var0 = var0 & 127L | (long)(var6 & 127) << 7;
      int var5 = 7;

      for(var3 = var7; var6 < 0; ++var3) {
         var6 = var2[var3];
         var5 += 7;
         var0 |= (long)(var6 & 127) << var5;
      }

      var4.long1 = var0;
      return var3;
   }

   static int decodeVarint64(byte[] var0, int var1, Registers var2) {
      int var3 = var1 + 1;
      long var4 = (long)var0[var1];
      if (var4 >= 0L) {
         var2.long1 = var4;
         return var3;
      } else {
         return decodeVarint64(var4, var0, var3, var2);
      }
   }

   static int decodeVarint64List(int var0, byte[] var1, int var2, int var3, Internal.ProtobufList<?> var4, Registers var5) {
      LongArrayList var7 = (LongArrayList)var4;
      var2 = decodeVarint64(var1, var2, var5);
      var7.addLong(var5.long1);

      while(var2 < var3) {
         int var6 = decodeVarint32(var1, var2, var5);
         if (var0 != var5.int1) {
            break;
         }

         var2 = decodeVarint64(var1, var6, var5);
         var7.addLong(var5.long1);
      }

      return var2;
   }

   static int skipField(int var0, byte[] var1, int var2, int var3, Registers var4) throws InvalidProtocolBufferException {
      if (WireFormat.getTagFieldNumber(var0) == 0) {
         throw InvalidProtocolBufferException.invalidTag();
      } else {
         int var5 = WireFormat.getTagWireType(var0);
         if (var5 == 0) {
            return decodeVarint64(var1, var2, var4);
         } else if (var5 == 1) {
            return var2 + 8;
         } else if (var5 == 2) {
            return decodeVarint32(var1, var2, var4) + var4.int1;
         } else if (var5 != 3) {
            if (var5 == 5) {
               return var2 + 4;
            } else {
               throw InvalidProtocolBufferException.invalidTag();
            }
         } else {
            int var6 = var0 & -8 | 4;
            var0 = 0;

            while(true) {
               var5 = var2;
               if (var2 >= var3) {
                  break;
               }

               var5 = decodeVarint32(var1, var2, var4);
               var0 = var4.int1;
               if (var0 == var6) {
                  break;
               }

               var2 = skipField(var0, var1, var5, var3, var4);
            }

            if (var5 <= var3 && var0 == var6) {
               return var5;
            } else {
               throw InvalidProtocolBufferException.parseFailure();
            }
         }
      }
   }

   static final class Registers {
      public final ExtensionRegistryLite extensionRegistry;
      public int int1;
      public long long1;
      public Object object1;

      Registers() {
         this.extensionRegistry = ExtensionRegistryLite.getEmptyRegistry();
      }

      Registers(ExtensionRegistryLite var1) {
         Objects.requireNonNull(var1);
         this.extensionRegistry = var1;
      }
   }
}
