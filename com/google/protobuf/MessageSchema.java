package com.google.protobuf;

import java.io.IOException;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import sun.misc.Unsafe;

final class MessageSchema<T> implements Schema<T> {
   private static final int[] EMPTY_INT_ARRAY = new int[0];
   private static final int ENFORCE_UTF8_MASK = 536870912;
   private static final int FIELD_TYPE_MASK = 267386880;
   private static final int INTS_PER_FIELD = 3;
   private static final int NO_PRESENCE_SENTINEL = 1048575;
   private static final int OFFSET_BITS = 20;
   private static final int OFFSET_MASK = 1048575;
   static final int ONEOF_TYPE_OFFSET = 51;
   private static final int REQUIRED_MASK = 268435456;
   private static final Unsafe UNSAFE = UnsafeUtil.getUnsafe();
   private final int[] buffer;
   private final int checkInitializedCount;
   private final MessageLite defaultInstance;
   private final ExtensionSchema<?> extensionSchema;
   private final boolean hasExtensions;
   private final int[] intArray;
   private final ListFieldSchema listFieldSchema;
   private final boolean lite;
   private final MapFieldSchema mapFieldSchema;
   private final int maxFieldNumber;
   private final int minFieldNumber;
   private final NewInstanceSchema newInstanceSchema;
   private final Object[] objects;
   private final boolean proto3;
   private final int repeatedFieldOffsetStart;
   private final UnknownFieldSchema<?, ?> unknownFieldSchema;
   private final boolean useCachedSizeField;

   private MessageSchema(int[] var1, Object[] var2, int var3, int var4, MessageLite var5, boolean var6, boolean var7, int[] var8, int var9, int var10, NewInstanceSchema var11, ListFieldSchema var12, UnknownFieldSchema<?, ?> var13, ExtensionSchema<?> var14, MapFieldSchema var15) {
      this.buffer = var1;
      this.objects = var2;
      this.minFieldNumber = var3;
      this.maxFieldNumber = var4;
      this.lite = var5 instanceof GeneratedMessageLite;
      this.proto3 = var6;
      if (var14 != null && var14.hasExtensions(var5)) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.hasExtensions = var6;
      this.useCachedSizeField = var7;
      this.intArray = var8;
      this.checkInitializedCount = var9;
      this.repeatedFieldOffsetStart = var10;
      this.newInstanceSchema = var11;
      this.listFieldSchema = var12;
      this.unknownFieldSchema = var13;
      this.extensionSchema = var14;
      this.defaultInstance = var5;
      this.mapFieldSchema = var15;
   }

   private boolean arePresentForEquals(T var1, T var2, int var3) {
      boolean var4;
      if (this.isFieldPresent(var1, var3) == this.isFieldPresent(var2, var3)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private static <T> boolean booleanAt(T var0, long var1) {
      return UnsafeUtil.getBoolean(var0, var1);
   }

   private <K, V> int decodeMapEntry(byte[] var1, int var2, int var3, MapEntryLite.Metadata<K, V> var4, Map<K, V> var5, ArrayDecoders.Registers var6) throws IOException {
      var2 = ArrayDecoders.decodeVarint32(var1, var2, var6);
      int var7 = var6.int1;
      if (var7 >= 0 && var7 <= var3 - var2) {
         int var8 = var2 + var7;
         Object var11 = var4.defaultKey;
         Object var12 = var4.defaultValue;

         while(true) {
            while(var2 < var8) {
               var7 = var2 + 1;
               var2 = var1[var2];
               if (var2 < 0) {
                  var7 = ArrayDecoders.decodeVarint32(var2, var1, var7, var6);
                  var2 = var6.int1;
               }

               int var9 = var2 >>> 3;
               int var10 = var2 & 7;
               if (var9 != 1) {
                  if (var9 == 2 && var10 == var4.valueType.getWireType()) {
                     var2 = this.decodeMapEntryValue(var1, var7, var3, var4.valueType, var4.defaultValue.getClass(), var6);
                     var12 = var6.object1;
                     continue;
                  }
               } else if (var10 == var4.keyType.getWireType()) {
                  var2 = this.decodeMapEntryValue(var1, var7, var3, var4.keyType, (Class)null, var6);
                  var11 = var6.object1;
                  continue;
               }

               var2 = ArrayDecoders.skipField(var2, var1, var7, var3, var6);
            }

            if (var2 == var8) {
               var5.put(var11, var12);
               return var8;
            }

            throw InvalidProtocolBufferException.parseFailure();
         }
      } else {
         throw InvalidProtocolBufferException.truncatedMessage();
      }
   }

   private int decodeMapEntryValue(byte[] var1, int var2, int var3, WireFormat.FieldType var4, Class<?> var5, ArrayDecoders.Registers var6) throws IOException {
      label102: {
         switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var4.ordinal()]) {
            case 1:
               var2 = ArrayDecoders.decodeVarint64(var1, var2, var6);
               boolean var7;
               if (var6.long1 != 0L) {
                  var7 = true;
               } else {
                  var7 = false;
               }

               var6.object1 = var7;
               return var2;
            case 2:
               var2 = ArrayDecoders.decodeBytes(var1, var2, var6);
               return var2;
            case 3:
               var6.object1 = ArrayDecoders.decodeDouble(var1, var2);
               break;
            case 4:
            case 5:
               var6.object1 = ArrayDecoders.decodeFixed32(var1, var2);
               break label102;
            case 6:
            case 7:
               var6.object1 = ArrayDecoders.decodeFixed64(var1, var2);
               break;
            case 8:
               var6.object1 = ArrayDecoders.decodeFloat(var1, var2);
               break label102;
            case 9:
            case 10:
            case 11:
               var2 = ArrayDecoders.decodeVarint32(var1, var2, var6);
               var6.object1 = var6.int1;
               return var2;
            case 12:
            case 13:
               var2 = ArrayDecoders.decodeVarint64(var1, var2, var6);
               var6.object1 = var6.long1;
               return var2;
            case 14:
               var2 = ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor(var5), var1, var2, var3, var6);
               return var2;
            case 15:
               var2 = ArrayDecoders.decodeVarint32(var1, var2, var6);
               var6.object1 = CodedInputStream.decodeZigZag32(var6.int1);
               return var2;
            case 16:
               var2 = ArrayDecoders.decodeVarint64(var1, var2, var6);
               var6.object1 = CodedInputStream.decodeZigZag64(var6.long1);
               return var2;
            case 17:
               var2 = ArrayDecoders.decodeStringRequireUtf8(var1, var2, var6);
               return var2;
            default:
               throw new RuntimeException("unsupported field type.");
         }

         var2 += 8;
         return var2;
      }

      var2 += 4;
      return var2;
   }

   private static <T> double doubleAt(T var0, long var1) {
      return UnsafeUtil.getDouble(var0, var1);
   }

   private boolean equals(T var1, T var2, int var3) {
      int var4 = this.typeAndOffsetAt(var3);
      long var25 = offset(var4);
      var4 = type(var4);
      boolean var21 = false;
      boolean var8 = false;
      boolean var13 = false;
      boolean var17 = false;
      boolean var23 = false;
      boolean var9 = false;
      boolean var19 = false;
      boolean var18 = false;
      boolean var20 = false;
      boolean var6 = false;
      boolean var10 = false;
      boolean var11 = false;
      boolean var16 = false;
      boolean var24 = false;
      boolean var15 = false;
      boolean var7 = false;
      boolean var14 = false;
      boolean var12 = false;
      boolean var22 = false;
      boolean var5;
      switch (var4) {
         case 0:
            var5 = var12;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var12;
               if (Double.doubleToLongBits(UnsafeUtil.getDouble(var1, var25)) == Double.doubleToLongBits(UnsafeUtil.getDouble(var2, var25))) {
                  var5 = true;
               }
            }

            return var5;
         case 1:
            var5 = var14;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var14;
               if (Float.floatToIntBits(UnsafeUtil.getFloat(var1, var25)) == Float.floatToIntBits(UnsafeUtil.getFloat(var2, var25))) {
                  var5 = true;
               }
            }

            return var5;
         case 2:
            var5 = var7;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var7;
               if (UnsafeUtil.getLong(var1, var25) == UnsafeUtil.getLong(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 3:
            var5 = var15;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var15;
               if (UnsafeUtil.getLong(var1, var25) == UnsafeUtil.getLong(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 4:
            var5 = var24;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var24;
               if (UnsafeUtil.getInt(var1, var25) == UnsafeUtil.getInt(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 5:
            var5 = var16;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var16;
               if (UnsafeUtil.getLong(var1, var25) == UnsafeUtil.getLong(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 6:
            var5 = var11;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var11;
               if (UnsafeUtil.getInt(var1, var25) == UnsafeUtil.getInt(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 7:
            var5 = var10;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var10;
               if (UnsafeUtil.getBoolean(var1, var25) == UnsafeUtil.getBoolean(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 8:
            var5 = var6;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var6;
               if (SchemaUtil.safeEquals(UnsafeUtil.getObject(var1, var25), UnsafeUtil.getObject(var2, var25))) {
                  var5 = true;
               }
            }

            return var5;
         case 9:
            var5 = var20;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var20;
               if (SchemaUtil.safeEquals(UnsafeUtil.getObject(var1, var25), UnsafeUtil.getObject(var2, var25))) {
                  var5 = true;
               }
            }

            return var5;
         case 10:
            var5 = var18;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var18;
               if (SchemaUtil.safeEquals(UnsafeUtil.getObject(var1, var25), UnsafeUtil.getObject(var2, var25))) {
                  var5 = true;
               }
            }

            return var5;
         case 11:
            var5 = var19;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var19;
               if (UnsafeUtil.getInt(var1, var25) == UnsafeUtil.getInt(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 12:
            var5 = var9;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var9;
               if (UnsafeUtil.getInt(var1, var25) == UnsafeUtil.getInt(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 13:
            var5 = var23;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var23;
               if (UnsafeUtil.getInt(var1, var25) == UnsafeUtil.getInt(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 14:
            var5 = var17;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var17;
               if (UnsafeUtil.getLong(var1, var25) == UnsafeUtil.getLong(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 15:
            var5 = var13;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var13;
               if (UnsafeUtil.getInt(var1, var25) == UnsafeUtil.getInt(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 16:
            var5 = var8;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var8;
               if (UnsafeUtil.getLong(var1, var25) == UnsafeUtil.getLong(var2, var25)) {
                  var5 = true;
               }
            }

            return var5;
         case 17:
            var5 = var21;
            if (this.arePresentForEquals(var1, var2, var3)) {
               var5 = var21;
               if (SchemaUtil.safeEquals(UnsafeUtil.getObject(var1, var25), UnsafeUtil.getObject(var2, var25))) {
                  var5 = true;
               }
            }

            return var5;
         case 18:
         case 19:
         case 20:
         case 21:
         case 22:
         case 23:
         case 24:
         case 25:
         case 26:
         case 27:
         case 28:
         case 29:
         case 30:
         case 31:
         case 32:
         case 33:
         case 34:
         case 35:
         case 36:
         case 37:
         case 38:
         case 39:
         case 40:
         case 41:
         case 42:
         case 43:
         case 44:
         case 45:
         case 46:
         case 47:
         case 48:
         case 49:
            return SchemaUtil.safeEquals(UnsafeUtil.getObject(var1, var25), UnsafeUtil.getObject(var2, var25));
         case 50:
            return SchemaUtil.safeEquals(UnsafeUtil.getObject(var1, var25), UnsafeUtil.getObject(var2, var25));
         case 51:
         case 52:
         case 53:
         case 54:
         case 55:
         case 56:
         case 57:
         case 58:
         case 59:
         case 60:
         case 61:
         case 62:
         case 63:
         case 64:
         case 65:
         case 66:
         case 67:
         case 68:
            var5 = var22;
            if (this.isOneofCaseEqual(var1, var2, var3)) {
               var5 = var22;
               if (SchemaUtil.safeEquals(UnsafeUtil.getObject(var1, var25), UnsafeUtil.getObject(var2, var25))) {
                  var5 = true;
               }
            }

            return var5;
         default:
            return true;
      }
   }

   private final <UT, UB> UB filterMapUnknownEnumValues(Object var1, int var2, UB var3, UnknownFieldSchema<UT, UB> var4) {
      int var5 = this.numberAt(var2);
      var1 = UnsafeUtil.getObject(var1, offset(this.typeAndOffsetAt(var2)));
      if (var1 == null) {
         return var3;
      } else {
         Internal.EnumVerifier var6 = this.getEnumFieldVerifier(var2);
         return var6 == null ? var3 : this.filterUnknownEnumMap(var2, var5, this.mapFieldSchema.forMutableMapData(var1), var6, var3, var4);
      }
   }

   private final <K, V, UT, UB> UB filterUnknownEnumMap(int var1, int var2, Map<K, V> var3, Internal.EnumVerifier var4, UB var5, UnknownFieldSchema<UT, UB> var6) {
      MapEntryLite.Metadata var7 = this.mapFieldSchema.forMapMetadata(this.getMapFieldDefaultEntry(var1));
      Iterator var8 = var3.entrySet().iterator();

      while(var8.hasNext()) {
         Map.Entry var9 = (Map.Entry)var8.next();
         if (!var4.isInRange((Integer)var9.getValue())) {
            Object var12 = var5;
            if (var5 == null) {
               var12 = var6.newBuilder();
            }

            ByteString.CodedBuilder var10 = ByteString.newCodedBuilder(MapEntryLite.computeSerializedSize(var7, var9.getKey(), var9.getValue()));
            CodedOutputStream var13 = var10.getCodedOutput();

            try {
               MapEntryLite.writeTo(var13, var7, var9.getKey(), var9.getValue());
            } catch (IOException var11) {
               throw new RuntimeException(var11);
            }

            var6.addLengthDelimited(var12, var2, var10.build());
            var8.remove();
            var5 = var12;
         }
      }

      return var5;
   }

   private static <T> float floatAt(T var0, long var1) {
      return UnsafeUtil.getFloat(var0, var1);
   }

   private Internal.EnumVerifier getEnumFieldVerifier(int var1) {
      return (Internal.EnumVerifier)this.objects[var1 / 3 * 2 + 1];
   }

   private Object getMapFieldDefaultEntry(int var1) {
      return this.objects[var1 / 3 * 2];
   }

   private Schema getMessageFieldSchema(int var1) {
      var1 = var1 / 3 * 2;
      Schema var2 = (Schema)this.objects[var1];
      if (var2 != null) {
         return var2;
      } else {
         var2 = Protobuf.getInstance().schemaFor((Class)this.objects[var1 + 1]);
         this.objects[var1] = var2;
         return var2;
      }
   }

   static UnknownFieldSetLite getMutableUnknownFields(Object var0) {
      GeneratedMessageLite var2 = (GeneratedMessageLite)var0;
      UnknownFieldSetLite var1 = var2.unknownFields;
      UnknownFieldSetLite var3 = var1;
      if (var1 == UnknownFieldSetLite.getDefaultInstance()) {
         var3 = UnknownFieldSetLite.newInstance();
         var2.unknownFields = var3;
      }

      return var3;
   }

   private int getSerializedSizeProto2(T var1) {
      Unsafe var17 = UNSAFE;
      int var6 = 0;
      int var5 = 0;
      int var4 = 1048575;

      int var2;
      int var3;
      int var7;
      for(int var8 = 0; var6 < this.buffer.length; var4 = var7) {
         int var13 = this.typeAndOffsetAt(var6);
         int var12 = this.numberAt(var6);
         int var14 = type(var13);
         int var9;
         if (var14 <= 17) {
            var2 = this.buffer[var6 + 2];
            int var11 = var2 & 1048575;
            int var10 = 1 << (var2 >>> 20);
            var7 = var4;
            var3 = var2;
            var9 = var10;
            if (var11 != var4) {
               var8 = var17.getInt(var1, (long)var11);
               var7 = var11;
               var3 = var2;
               var9 = var10;
            }
         } else {
            if (this.useCachedSizeField && var14 >= FieldType.DOUBLE_LIST_PACKED.id() && var14 <= FieldType.SINT64_LIST_PACKED.id()) {
               var2 = this.buffer[var6 + 2] & 1048575;
            } else {
               var2 = 0;
            }

            var9 = 0;
            var3 = var2;
            var7 = var4;
         }

         label330: {
            label329: {
               label328: {
                  label327: {
                     long var15 = offset(var13);
                     Object var18;
                     switch (var14) {
                        case 0:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeDoubleSize(var12, 0.0);
                           break label328;
                        case 1:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeFloatSize(var12, 0.0F);
                           break label328;
                        case 2:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeInt64Size(var12, var17.getLong(var1, var15));
                           break label328;
                        case 3:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeUInt64Size(var12, var17.getLong(var1, var15));
                           break label328;
                        case 4:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeInt32Size(var12, var17.getInt(var1, var15));
                           break label328;
                        case 5:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeFixed64Size(var12, 0L);
                           break label328;
                        case 6:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeFixed32Size(var12, 0);
                           break label328;
                        case 7:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeBoolSize(var12, true);
                           break label329;
                        case 8:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var18 = var17.getObject(var1, var15);
                           if (var18 instanceof ByteString) {
                              var2 = CodedOutputStream.computeBytesSize(var12, (ByteString)var18);
                           } else {
                              var2 = CodedOutputStream.computeStringSize(var12, (String)var18);
                           }
                           break label329;
                        case 9:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = SchemaUtil.computeSizeMessage(var12, var17.getObject(var1, var15), this.getMessageFieldSchema(var6));
                           break label329;
                        case 10:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeBytesSize(var12, (ByteString)var17.getObject(var1, var15));
                           break label329;
                        case 11:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeUInt32Size(var12, var17.getInt(var1, var15));
                           break label329;
                        case 12:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeEnumSize(var12, var17.getInt(var1, var15));
                           break label329;
                        case 13:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSFixed32Size(var12, 0);
                           break label327;
                        case 14:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSFixed64Size(var12, 0L);
                           break label329;
                        case 15:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSInt32Size(var12, var17.getInt(var1, var15));
                           break label329;
                        case 16:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSInt64Size(var12, var17.getLong(var1, var15));
                           break label329;
                        case 17:
                           var2 = var5;
                           if ((var8 & var9) == 0) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeGroupSize(var12, (MessageLite)var17.getObject(var1, var15), this.getMessageFieldSchema(var6));
                           break label329;
                        case 18:
                           var2 = SchemaUtil.computeSizeFixed64List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 19:
                           var2 = SchemaUtil.computeSizeFixed32List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 20:
                           var2 = SchemaUtil.computeSizeInt64List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 21:
                           var2 = SchemaUtil.computeSizeUInt64List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 22:
                           var2 = SchemaUtil.computeSizeInt32List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 23:
                           var2 = SchemaUtil.computeSizeFixed64List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 24:
                           var2 = SchemaUtil.computeSizeFixed32List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 25:
                           var2 = SchemaUtil.computeSizeBoolList(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 26:
                           var2 = SchemaUtil.computeSizeStringList(var12, (List)var17.getObject(var1, var15));
                           break label329;
                        case 27:
                           var2 = SchemaUtil.computeSizeMessageList(var12, (List)var17.getObject(var1, var15), this.getMessageFieldSchema(var6));
                           break label329;
                        case 28:
                           var2 = SchemaUtil.computeSizeByteStringList(var12, (List)var17.getObject(var1, var15));
                           break label329;
                        case 29:
                           var2 = SchemaUtil.computeSizeUInt32List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 30:
                           var2 = SchemaUtil.computeSizeEnumList(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 31:
                           var2 = SchemaUtil.computeSizeFixed32List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 32:
                           var2 = SchemaUtil.computeSizeFixed64List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 33:
                           var2 = SchemaUtil.computeSizeSInt32List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 34:
                           var2 = SchemaUtil.computeSizeSInt64List(var12, (List)var17.getObject(var1, var15), false);
                           break label329;
                        case 35:
                           var9 = SchemaUtil.computeSizeFixed64ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var9 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var9);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var4 = CodedOutputStream.computeUInt32SizeNoTag(var9);
                           var2 = var9;
                           break;
                        case 36:
                           var4 = SchemaUtil.computeSizeFixed32ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 37:
                           var4 = SchemaUtil.computeSizeInt64ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 38:
                           var4 = SchemaUtil.computeSizeUInt64ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 39:
                           var4 = SchemaUtil.computeSizeInt32ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 40:
                           var4 = SchemaUtil.computeSizeFixed64ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 41:
                           var4 = SchemaUtil.computeSizeFixed32ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 42:
                           var4 = SchemaUtil.computeSizeBoolListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 43:
                           var4 = SchemaUtil.computeSizeUInt32ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 44:
                           var4 = SchemaUtil.computeSizeEnumListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 45:
                           var4 = SchemaUtil.computeSizeFixed32ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 46:
                           var4 = SchemaUtil.computeSizeFixed64ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 47:
                           var4 = SchemaUtil.computeSizeSInt32ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 48:
                           var4 = SchemaUtil.computeSizeSInt64ListNoTag((List)var17.getObject(var1, var15));
                           var2 = var5;
                           if (var4 <= 0) {
                              break label330;
                           }

                           if (this.useCachedSizeField) {
                              var17.putInt(var1, (long)var3, var4);
                           }

                           var3 = CodedOutputStream.computeTagSize(var12);
                           var9 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                           var2 = var4;
                           var4 = var9;
                           break;
                        case 49:
                           var2 = SchemaUtil.computeSizeGroupList(var12, (List)var17.getObject(var1, var15), this.getMessageFieldSchema(var6));
                           break label329;
                        case 50:
                           var2 = this.mapFieldSchema.getSerializedSize(var12, var17.getObject(var1, var15), this.getMapFieldDefaultEntry(var6));
                           break label329;
                        case 51:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeDoubleSize(var12, 0.0);
                           break label329;
                        case 52:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeFloatSize(var12, 0.0F);
                           break label329;
                        case 53:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeInt64Size(var12, oneofLongAt(var1, var15));
                           break label329;
                        case 54:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeUInt64Size(var12, oneofLongAt(var1, var15));
                           break label329;
                        case 55:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeInt32Size(var12, oneofIntAt(var1, var15));
                           break label329;
                        case 56:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeFixed64Size(var12, 0L);
                           break label329;
                        case 57:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeFixed32Size(var12, 0);
                           break label327;
                        case 58:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeBoolSize(var12, true);
                           break label329;
                        case 59:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var18 = var17.getObject(var1, var15);
                           if (var18 instanceof ByteString) {
                              var2 = CodedOutputStream.computeBytesSize(var12, (ByteString)var18);
                           } else {
                              var2 = CodedOutputStream.computeStringSize(var12, (String)var18);
                           }
                           break label329;
                        case 60:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = SchemaUtil.computeSizeMessage(var12, var17.getObject(var1, var15), this.getMessageFieldSchema(var6));
                           break label329;
                        case 61:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeBytesSize(var12, (ByteString)var17.getObject(var1, var15));
                           break label329;
                        case 62:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeUInt32Size(var12, oneofIntAt(var1, var15));
                           break label329;
                        case 63:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeEnumSize(var12, oneofIntAt(var1, var15));
                           break label329;
                        case 64:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSFixed32Size(var12, 0);
                           break label327;
                        case 65:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSFixed64Size(var12, 0L);
                           break label329;
                        case 66:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSInt32Size(var12, oneofIntAt(var1, var15));
                           break label329;
                        case 67:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeSInt64Size(var12, oneofLongAt(var1, var15));
                           break label329;
                        case 68:
                           var2 = var5;
                           if (!this.isOneofPresent(var1, var12, var6)) {
                              break label330;
                           }

                           var2 = CodedOutputStream.computeGroupSize(var12, (MessageLite)var17.getObject(var1, var15), this.getMessageFieldSchema(var6));
                           break label329;
                        default:
                           var2 = var5;
                           break label330;
                     }

                     var2 += var3 + var4;
                  }

                  var2 += var5;
                  break label330;
               }

               var2 += var5;
               break label330;
            }

            var2 += var5;
         }

         var6 += 3;
         var5 = var2;
      }

      var3 = var5 + this.getUnknownFieldsSerializedSize(this.unknownFieldSchema, var1);
      var2 = var3;
      if (this.hasExtensions) {
         var2 = var3 + this.extensionSchema.getExtensions(var1).getSerializedSize();
      }

      return var2;
   }

   private int getSerializedSizeProto3(T var1) {
      Unsafe var11 = UNSAFE;
      int var6 = 0;

      int var3;
      int var5;
      for(var5 = 0; var6 < this.buffer.length; var5 = var3) {
         int var2 = this.typeAndOffsetAt(var6);
         var3 = type(var2);
         int var8 = this.numberAt(var6);
         long var9 = offset(var2);
         if (var3 >= FieldType.DOUBLE_LIST_PACKED.id() && var3 <= FieldType.SINT64_LIST_PACKED.id()) {
            var2 = this.buffer[var6 + 2] & 1048575;
         } else {
            var2 = 0;
         }

         label311: {
            label310: {
               int var4;
               int var7;
               Object var12;
               switch (var3) {
                  case 0:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeDoubleSize(var8, 0.0);
                     break label310;
                  case 1:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeFloatSize(var8, 0.0F);
                     break label310;
                  case 2:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeInt64Size(var8, UnsafeUtil.getLong(var1, var9));
                     break label310;
                  case 3:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeUInt64Size(var8, UnsafeUtil.getLong(var1, var9));
                     break label310;
                  case 4:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeInt32Size(var8, UnsafeUtil.getInt(var1, var9));
                     break label310;
                  case 5:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeFixed64Size(var8, 0L);
                     break label310;
                  case 6:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeFixed32Size(var8, 0);
                     break label310;
                  case 7:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeBoolSize(var8, true);
                     break label310;
                  case 8:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var12 = UnsafeUtil.getObject(var1, var9);
                     if (var12 instanceof ByteString) {
                        var2 = CodedOutputStream.computeBytesSize(var8, (ByteString)var12);
                     } else {
                        var2 = CodedOutputStream.computeStringSize(var8, (String)var12);
                     }
                     break label310;
                  case 9:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = SchemaUtil.computeSizeMessage(var8, UnsafeUtil.getObject(var1, var9), this.getMessageFieldSchema(var6));
                     break label310;
                  case 10:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeBytesSize(var8, (ByteString)UnsafeUtil.getObject(var1, var9));
                     break label310;
                  case 11:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeUInt32Size(var8, UnsafeUtil.getInt(var1, var9));
                     break label310;
                  case 12:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeEnumSize(var8, UnsafeUtil.getInt(var1, var9));
                     break label310;
                  case 13:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSFixed32Size(var8, 0);
                     break label310;
                  case 14:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSFixed64Size(var8, 0L);
                     break label310;
                  case 15:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSInt32Size(var8, UnsafeUtil.getInt(var1, var9));
                     break label310;
                  case 16:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSInt64Size(var8, UnsafeUtil.getLong(var1, var9));
                     break label310;
                  case 17:
                     var3 = var5;
                     if (!this.isFieldPresent(var1, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeGroupSize(var8, (MessageLite)UnsafeUtil.getObject(var1, var9), this.getMessageFieldSchema(var6));
                     break label310;
                  case 18:
                     var2 = SchemaUtil.computeSizeFixed64List(var8, listAt(var1, var9), false);
                     break label310;
                  case 19:
                     var2 = SchemaUtil.computeSizeFixed32List(var8, listAt(var1, var9), false);
                     break label310;
                  case 20:
                     var2 = SchemaUtil.computeSizeInt64List(var8, listAt(var1, var9), false);
                     break label310;
                  case 21:
                     var2 = SchemaUtil.computeSizeUInt64List(var8, listAt(var1, var9), false);
                     break label310;
                  case 22:
                     var2 = SchemaUtil.computeSizeInt32List(var8, listAt(var1, var9), false);
                     break label310;
                  case 23:
                     var2 = SchemaUtil.computeSizeFixed64List(var8, listAt(var1, var9), false);
                     break label310;
                  case 24:
                     var2 = SchemaUtil.computeSizeFixed32List(var8, listAt(var1, var9), false);
                     break label310;
                  case 25:
                     var2 = SchemaUtil.computeSizeBoolList(var8, listAt(var1, var9), false);
                     break label310;
                  case 26:
                     var2 = SchemaUtil.computeSizeStringList(var8, listAt(var1, var9));
                     break label310;
                  case 27:
                     var2 = SchemaUtil.computeSizeMessageList(var8, listAt(var1, var9), this.getMessageFieldSchema(var6));
                     break label310;
                  case 28:
                     var2 = SchemaUtil.computeSizeByteStringList(var8, listAt(var1, var9));
                     break label310;
                  case 29:
                     var2 = SchemaUtil.computeSizeUInt32List(var8, listAt(var1, var9), false);
                     break label310;
                  case 30:
                     var2 = SchemaUtil.computeSizeEnumList(var8, listAt(var1, var9), false);
                     break label310;
                  case 31:
                     var2 = SchemaUtil.computeSizeFixed32List(var8, listAt(var1, var9), false);
                     break label310;
                  case 32:
                     var2 = SchemaUtil.computeSizeFixed64List(var8, listAt(var1, var9), false);
                     break label310;
                  case 33:
                     var2 = SchemaUtil.computeSizeSInt32List(var8, listAt(var1, var9), false);
                     break label310;
                  case 34:
                     var2 = SchemaUtil.computeSizeSInt64List(var8, listAt(var1, var9), false);
                     break label310;
                  case 35:
                     var7 = SchemaUtil.computeSizeFixed64ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var7 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var7);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var4 = CodedOutputStream.computeUInt32SizeNoTag(var7);
                     var3 = var7;
                     break;
                  case 36:
                     var4 = SchemaUtil.computeSizeFixed32ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 37:
                     var4 = SchemaUtil.computeSizeInt64ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 38:
                     var4 = SchemaUtil.computeSizeUInt64ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 39:
                     var4 = SchemaUtil.computeSizeInt32ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 40:
                     var4 = SchemaUtil.computeSizeFixed64ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 41:
                     var4 = SchemaUtil.computeSizeFixed32ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 42:
                     var4 = SchemaUtil.computeSizeBoolListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 43:
                     var4 = SchemaUtil.computeSizeUInt32ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 44:
                     var4 = SchemaUtil.computeSizeEnumListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 45:
                     var4 = SchemaUtil.computeSizeFixed32ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 46:
                     var4 = SchemaUtil.computeSizeFixed64ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 47:
                     var4 = SchemaUtil.computeSizeSInt32ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 48:
                     var4 = SchemaUtil.computeSizeSInt64ListNoTag((List)var11.getObject(var1, var9));
                     var3 = var5;
                     if (var4 <= 0) {
                        break label311;
                     }

                     if (this.useCachedSizeField) {
                        var11.putInt(var1, (long)var2, var4);
                     }

                     var2 = CodedOutputStream.computeTagSize(var8);
                     var7 = CodedOutputStream.computeUInt32SizeNoTag(var4);
                     var3 = var4;
                     var4 = var7;
                     break;
                  case 49:
                     var2 = SchemaUtil.computeSizeGroupList(var8, listAt(var1, var9), this.getMessageFieldSchema(var6));
                     break label310;
                  case 50:
                     var2 = this.mapFieldSchema.getSerializedSize(var8, UnsafeUtil.getObject(var1, var9), this.getMapFieldDefaultEntry(var6));
                     break label310;
                  case 51:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeDoubleSize(var8, 0.0);
                     break label310;
                  case 52:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeFloatSize(var8, 0.0F);
                     break label310;
                  case 53:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeInt64Size(var8, oneofLongAt(var1, var9));
                     break label310;
                  case 54:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeUInt64Size(var8, oneofLongAt(var1, var9));
                     break label310;
                  case 55:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeInt32Size(var8, oneofIntAt(var1, var9));
                     break label310;
                  case 56:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeFixed64Size(var8, 0L);
                     break label310;
                  case 57:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeFixed32Size(var8, 0);
                     break label310;
                  case 58:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeBoolSize(var8, true);
                     break label310;
                  case 59:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var12 = UnsafeUtil.getObject(var1, var9);
                     if (var12 instanceof ByteString) {
                        var2 = CodedOutputStream.computeBytesSize(var8, (ByteString)var12);
                     } else {
                        var2 = CodedOutputStream.computeStringSize(var8, (String)var12);
                     }
                     break label310;
                  case 60:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = SchemaUtil.computeSizeMessage(var8, UnsafeUtil.getObject(var1, var9), this.getMessageFieldSchema(var6));
                     break label310;
                  case 61:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeBytesSize(var8, (ByteString)UnsafeUtil.getObject(var1, var9));
                     break label310;
                  case 62:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeUInt32Size(var8, oneofIntAt(var1, var9));
                     break label310;
                  case 63:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeEnumSize(var8, oneofIntAt(var1, var9));
                     break label310;
                  case 64:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSFixed32Size(var8, 0);
                     break label310;
                  case 65:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSFixed64Size(var8, 0L);
                     break label310;
                  case 66:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSInt32Size(var8, oneofIntAt(var1, var9));
                     break label310;
                  case 67:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeSInt64Size(var8, oneofLongAt(var1, var9));
                     break label310;
                  case 68:
                     var3 = var5;
                     if (!this.isOneofPresent(var1, var8, var6)) {
                        break label311;
                     }

                     var2 = CodedOutputStream.computeGroupSize(var8, (MessageLite)UnsafeUtil.getObject(var1, var9), this.getMessageFieldSchema(var6));
                     break label310;
                  default:
                     var3 = var5;
                     break label311;
               }

               var2 = var2 + var4 + var3;
            }

            var3 = var5 + var2;
         }

         var6 += 3;
      }

      return var5 + this.getUnknownFieldsSerializedSize(this.unknownFieldSchema, var1);
   }

   private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> var1, T var2) {
      return var1.getSerializedSize(var1.getFromMessage(var2));
   }

   private static <T> int intAt(T var0, long var1) {
      return UnsafeUtil.getInt(var0, var1);
   }

   private static boolean isEnforceUtf8(int var0) {
      boolean var1;
      if ((var0 & 536870912) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean isFieldPresent(T var1, int var2) {
      // $FF: Couldn't be decompiled
   }

   private boolean isFieldPresent(T var1, int var2, int var3, int var4, int var5) {
      if (var3 == 1048575) {
         return this.isFieldPresent(var1, var2);
      } else {
         boolean var6;
         if ((var4 & var5) != 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         return var6;
      }
   }

   private static boolean isInitialized(Object var0, int var1, Schema var2) {
      return var2.isInitialized(UnsafeUtil.getObject(var0, offset(var1)));
   }

   private <N> boolean isListInitialized(Object var1, int var2, int var3) {
      List var4 = (List)UnsafeUtil.getObject(var1, offset(var2));
      if (var4.isEmpty()) {
         return true;
      } else {
         Schema var5 = this.getMessageFieldSchema(var3);

         for(var2 = 0; var2 < var4.size(); ++var2) {
            if (!var5.isInitialized(var4.get(var2))) {
               return false;
            }
         }

         return true;
      }
   }

   private boolean isMapInitialized(T var1, int var2, int var3) {
      Map var4 = this.mapFieldSchema.forMapData(UnsafeUtil.getObject(var1, offset(var2)));
      if (var4.isEmpty()) {
         return true;
      } else {
         var1 = this.getMapFieldDefaultEntry(var3);
         if (this.mapFieldSchema.forMapMetadata(var1).valueType.getJavaType() != WireFormat.JavaType.MESSAGE) {
            return true;
         } else {
            Schema var7 = null;
            Iterator var5 = var4.values().iterator();

            Object var6;
            Schema var8;
            do {
               if (!var5.hasNext()) {
                  return true;
               }

               var6 = var5.next();
               var8 = var7;
               if (var7 == null) {
                  var8 = Protobuf.getInstance().schemaFor(var6.getClass());
               }

               var7 = var8;
            } while(var8.isInitialized(var6));

            return false;
         }
      }
   }

   private boolean isOneofCaseEqual(T var1, T var2, int var3) {
      long var5 = (long)(this.presenceMaskAndOffsetAt(var3) & 1048575);
      boolean var4;
      if (UnsafeUtil.getInt(var1, var5) == UnsafeUtil.getInt(var2, var5)) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private boolean isOneofPresent(T var1, int var2, int var3) {
      boolean var4;
      if (UnsafeUtil.getInt(var1, (long)(this.presenceMaskAndOffsetAt(var3) & 1048575)) == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      return var4;
   }

   private static boolean isRequired(int var0) {
      boolean var1;
      if ((var0 & 268435456) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static List<?> listAt(Object var0, long var1) {
      return (List)UnsafeUtil.getObject(var0, var1);
   }

   private static <T> long longAt(T var0, long var1) {
      return UnsafeUtil.getLong(var0, var1);
   }

   private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(UnknownFieldSchema<UT, UB> param1, ExtensionSchema<ET> param2, T param3, Reader param4, ExtensionRegistryLite param5) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private final <K, V> void mergeMap(Object var1, int var2, Object var3, ExtensionRegistryLite var4, Reader var5) throws IOException {
      long var6 = offset(this.typeAndOffsetAt(var2));
      Object var9 = UnsafeUtil.getObject(var1, var6);
      Object var8;
      if (var9 == null) {
         var8 = this.mapFieldSchema.newMapField(var3);
         UnsafeUtil.putObject(var1, var6, var8);
      } else {
         var8 = var9;
         if (this.mapFieldSchema.isImmutable(var9)) {
            var8 = this.mapFieldSchema.newMapField(var3);
            this.mapFieldSchema.mergeFrom(var8, var9);
            UnsafeUtil.putObject(var1, var6, var8);
         }
      }

      var5.readMap(this.mapFieldSchema.forMutableMapData(var8), this.mapFieldSchema.forMapMetadata(var3), var4);
   }

   private void mergeMessage(T var1, T var2, int var3) {
      long var4 = offset(this.typeAndOffsetAt(var3));
      if (this.isFieldPresent(var2, var3)) {
         Object var6 = UnsafeUtil.getObject(var1, var4);
         var2 = UnsafeUtil.getObject(var2, var4);
         if (var6 != null && var2 != null) {
            UnsafeUtil.putObject(var1, var4, Internal.mergeMessage(var6, var2));
            this.setFieldPresent(var1, var3);
         } else if (var2 != null) {
            UnsafeUtil.putObject(var1, var4, var2);
            this.setFieldPresent(var1, var3);
         }

      }
   }

   private void mergeOneofMessage(T var1, T var2, int var3) {
      int var5 = this.typeAndOffsetAt(var3);
      int var4 = this.numberAt(var3);
      long var6 = offset(var5);
      if (this.isOneofPresent(var2, var4, var3)) {
         Object var8 = null;
         if (this.isOneofPresent(var1, var4, var3)) {
            var8 = UnsafeUtil.getObject(var1, var6);
         }

         var2 = UnsafeUtil.getObject(var2, var6);
         if (var8 != null && var2 != null) {
            UnsafeUtil.putObject(var1, var6, Internal.mergeMessage(var8, var2));
            this.setOneofPresent(var1, var4, var3);
         } else if (var2 != null) {
            UnsafeUtil.putObject(var1, var6, var2);
            this.setOneofPresent(var1, var4, var3);
         }

      }
   }

   private void mergeSingleField(T var1, T var2, int var3) {
      // $FF: Couldn't be decompiled
   }

   static <T> MessageSchema<T> newSchema(Class<T> var0, MessageInfo var1, NewInstanceSchema var2, ListFieldSchema var3, UnknownFieldSchema<?, ?> var4, ExtensionSchema<?> var5, MapFieldSchema var6) {
      return var1 instanceof RawMessageInfo ? newSchemaForRawMessageInfo((RawMessageInfo)var1, var2, var3, var4, var5, var6) : newSchemaForMessageInfo((StructuralMessageInfo)var1, var2, var3, var4, var5, var6);
   }

   static <T> MessageSchema<T> newSchemaForMessageInfo(StructuralMessageInfo var0, NewInstanceSchema var1, ListFieldSchema var2, UnknownFieldSchema<?, ?> var3, ExtensionSchema<?> var4, MapFieldSchema var5) {
      boolean var15;
      if (var0.getSyntax() == ProtoSyntax.PROTO3) {
         var15 = true;
      } else {
         var15 = false;
      }

      FieldInfo[] var22 = var0.getFields();
      int var8;
      int var9;
      if (var22.length == 0) {
         var9 = 0;
         var8 = 0;
      } else {
         var9 = var22[0].getFieldNumber();
         var8 = var22[var22.length - 1].getFieldNumber();
      }

      int var6 = var22.length;
      int[] var20 = new int[var6 * 3];
      Object[] var21 = new Object[var6 * 2];
      int var13 = var22.length;
      int var7 = 0;
      int var10 = 0;

      int var11;
      int var12;
      for(var6 = 0; var7 < var13; var6 = var12) {
         FieldInfo var16 = var22[var7];
         if (var16.getType() == FieldType.MAP) {
            var11 = var10 + 1;
            var12 = var6;
         } else {
            var11 = var10;
            var12 = var6;
            if (var16.getType().id() >= 18) {
               var11 = var10;
               var12 = var6;
               if (var16.getType().id() <= 49) {
                  var12 = var6 + 1;
                  var11 = var10;
               }
            }
         }

         ++var7;
         var10 = var11;
      }

      int[] var17 = null;
      int[] var23;
      if (var10 > 0) {
         var23 = new int[var10];
      } else {
         var23 = null;
      }

      if (var6 > 0) {
         var17 = new int[var6];
      }

      int[] var19 = var0.getCheckInitialized();
      int[] var18 = var19;
      if (var19 == null) {
         var18 = EMPTY_INT_ARRAY;
      }

      var12 = 0;
      var10 = 0;
      var7 = 0;
      var6 = 0;

      for(var11 = 0; var12 < var22.length; var7 = var13) {
         FieldInfo var24 = var22[var12];
         int var14 = var24.getFieldNumber();
         storeFieldData(var24, var20, var10, var21);
         var13 = var7;
         if (var7 < var18.length) {
            var13 = var7;
            if (var18[var7] == var14) {
               var18[var7] = var10;
               var13 = var7 + 1;
            }
         }

         label68: {
            if (var24.getType() == FieldType.MAP) {
               var23[var6] = var10;
               var7 = var6 + 1;
            } else {
               var7 = var6;
               if (var24.getType().id() >= 18) {
                  var7 = var6;
                  if (var24.getType().id() <= 49) {
                     var17[var11] = (int)UnsafeUtil.objectFieldOffset(var24.getField());
                     ++var11;
                     break label68;
                  }
               }
            }

            var6 = var7;
         }

         ++var12;
         var10 += 3;
      }

      var19 = var23;
      if (var23 == null) {
         var19 = EMPTY_INT_ARRAY;
      }

      var23 = var17;
      if (var17 == null) {
         var23 = EMPTY_INT_ARRAY;
      }

      var17 = new int[var18.length + var19.length + var23.length];
      System.arraycopy(var18, 0, var17, 0, var18.length);
      System.arraycopy(var19, 0, var17, var18.length, var19.length);
      System.arraycopy(var23, 0, var17, var18.length + var19.length, var23.length);
      return new MessageSchema(var20, var21, var9, var8, var0.getDefaultInstance(), var15, true, var17, var18.length, var18.length + var19.length, var1, var2, var3, var4, var5);
   }

   static <T> MessageSchema<T> newSchemaForRawMessageInfo(RawMessageInfo var0, NewInstanceSchema var1, ListFieldSchema var2, UnknownFieldSchema<?, ?> var3, ExtensionSchema<?> var4, MapFieldSchema var5) {
      boolean var26;
      if (var0.getSyntax() == ProtoSyntax.PROTO3) {
         var26 = true;
      } else {
         var26 = false;
      }

      String var29 = var0.getStringInfo();
      int var20 = var29.length();
      int var6;
      int var7;
      int var8;
      if (var29.charAt(0) >= '\ud800') {
         var6 = 1;

         while(true) {
            var8 = var6 + 1;
            var7 = var8;
            if (var29.charAt(var6) < '\ud800') {
               break;
            }

            var6 = var8;
         }
      } else {
         var7 = 1;
      }

      var6 = var7 + 1;
      char var35 = var29.charAt(var7);
      int var9 = var6;
      var7 = var35;
      char var36;
      if (var35 >= '\ud800') {
         var8 = var35 & 8191;
         var7 = 13;
         var9 = var6;

         while(true) {
            var6 = var9 + 1;
            var36 = var29.charAt(var9);
            if (var36 < '\ud800') {
               var7 = var8 | var36 << var7;
               var9 = var6;
               break;
            }

            var8 |= (var36 & 8191) << var7;
            var7 += 13;
            var9 = var6;
         }
      }

      int var10;
      int var11;
      int var12;
      int var13;
      int var14;
      int var15;
      int[] var27;
      char var41;
      if (var7 == 0) {
         var27 = EMPTY_INT_ARRAY;
         var15 = 0;
         var10 = 0;
         var13 = 0;
         var14 = 0;
         var11 = 0;
         var7 = 0;
         var12 = 0;
      } else {
         var7 = var9 + 1;
         var35 = var29.charAt(var9);
         var6 = var35;
         var9 = var7;
         if (var35 >= '\ud800') {
            var8 = var35 & 8191;
            var6 = 13;
            var9 = var7;

            while(true) {
               var7 = var9 + 1;
               var36 = var29.charAt(var9);
               if (var36 < '\ud800') {
                  var6 = var8 | var36 << var6;
                  var9 = var7;
                  break;
               }

               var8 |= (var36 & 8191) << var6;
               var6 += 13;
               var9 = var7;
            }
         }

         var8 = var9 + 1;
         char var37 = var29.charAt(var9);
         var13 = var37;
         var9 = var8;
         char var38;
         if (var37 >= '\ud800') {
            var9 = var37 & 8191;
            var7 = 13;
            var10 = var8;

            while(true) {
               var8 = var10 + 1;
               var38 = var29.charAt(var10);
               if (var38 < '\ud800') {
                  var13 = var9 | var38 << var7;
                  var9 = var8;
                  break;
               }

               var9 |= (var38 & 8191) << var7;
               var7 += 13;
               var10 = var8;
            }
         }

         var7 = var9 + 1;
         var38 = var29.charAt(var9);
         var8 = var38;
         var9 = var7;
         if (var38 >= '\ud800') {
            var9 = var38 & 8191;
            var8 = 13;
            var10 = var7;

            while(true) {
               var7 = var10 + 1;
               var38 = var29.charAt(var10);
               if (var38 < '\ud800') {
                  var8 = var9 | var38 << var8;
                  var9 = var7;
                  break;
               }

               var9 |= (var38 & 8191) << var8;
               var8 += 13;
               var10 = var7;
            }
         }

         var10 = var9 + 1;
         var37 = var29.charAt(var9);
         var9 = var37;
         var11 = var10;
         if (var37 >= '\ud800') {
            var9 = var37 & 8191;
            var7 = 13;
            var11 = var10;
            var10 = var9;

            while(true) {
               var9 = var11 + 1;
               char var39 = var29.charAt(var11);
               if (var39 < '\ud800') {
                  var7 = var10 | var39 << var7;
                  var11 = var9;
                  var9 = var7;
                  break;
               }

               var10 |= (var39 & 8191) << var7;
               var7 += 13;
               var11 = var9;
            }
         }

         var7 = var11 + 1;
         char var40 = var29.charAt(var11);
         var10 = var40;
         var11 = var7;
         if (var40 >= '\ud800') {
            var11 = var40 & 8191;
            var10 = 13;
            var12 = var7;

            while(true) {
               var7 = var12 + 1;
               var40 = var29.charAt(var12);
               if (var40 < '\ud800') {
                  var10 = var11 | var40 << var10;
                  var11 = var7;
                  break;
               }

               var11 |= (var40 & 8191) << var10;
               var10 += 13;
               var12 = var7;
            }
         }

         var7 = var11 + 1;
         var41 = var29.charAt(var11);
         var11 = var41;
         var12 = var7;
         if (var41 >= '\ud800') {
            var12 = var41 & 8191;
            var11 = 13;
            var14 = var7;

            while(true) {
               var7 = var14 + 1;
               var41 = var29.charAt(var14);
               if (var41 < '\ud800') {
                  var11 = var12 | var41 << var11;
                  var12 = var7;
                  break;
               }

               var12 |= (var41 & 8191) << var11;
               var11 += 13;
               var14 = var7;
            }
         }

         var7 = var12 + 1;
         char var42 = var29.charAt(var12);
         var14 = var42;
         var12 = var7;
         if (var42 >= '\ud800') {
            var14 = var42 & 8191;
            var12 = 13;
            var15 = var7;

            while(true) {
               var7 = var15 + 1;
               var42 = var29.charAt(var15);
               if (var42 < '\ud800') {
                  var14 |= var42 << var12;
                  var12 = var7;
                  break;
               }

               var14 |= (var42 & 8191) << var12;
               var12 += 13;
               var15 = var7;
            }
         }

         var15 = var12 + 1;
         int var16 = var29.charAt(var12);
         var7 = var16;
         var12 = var15;
         if (var16 >= 55296) {
            var12 = var16 & 8191;
            var7 = 13;
            var16 = var15;
            var15 = var12;

            while(true) {
               var12 = var16 + 1;
               char var43 = var29.charAt(var16);
               if (var43 < '\ud800') {
                  var7 = var15 | var43 << var7;
                  break;
               }

               var15 |= (var43 & 8191) << var7;
               var7 += 13;
               var16 = var12;
            }
         }

         var27 = new int[var7 + var11 + var14];
         var13 += var6 * 2;
         var16 = var12;
         var12 = var13;
         var14 = var10;
         var13 = var9;
         var10 = var8;
         var15 = var6;
         var9 = var16;
      }

      Unsafe var34 = UNSAFE;
      Object[] var32 = var0.getObjects();
      Class var31 = var0.getDefaultInstance().getClass();
      int[] var33 = new int[var14 * 3];
      Object[] var28 = new Object[var14 * 2];
      int var23 = var7 + var11;
      var6 = var7;
      var8 = var23;
      byte var44 = 0;
      int var19 = 0;
      var11 = var12;
      int var17 = var7;
      var12 = var44;

      for(var7 = var20; var9 < var7; var12 = var10) {
         var14 = var9 + 1;
         var20 = var29.charAt(var9);
         if (var20 < 55296) {
            var10 = var14;
         } else {
            var13 = var20 & 8191;
            var9 = 13;

            while(true) {
               var10 = var14 + 1;
               var41 = var29.charAt(var14);
               if (var41 < '\ud800') {
                  var20 = var13 | var41 << var9;
                  break;
               }

               var13 |= (var41 & 8191) << var9;
               var9 += 13;
               var14 = var10;
            }
         }

         var9 = var10 + 1;
         int var21 = var29.charAt(var10);
         if (var21 < 55296) {
            var13 = var9;
            var9 = var7;
         } else {
            var14 = var21 & 8191;
            var10 = 13;

            while(true) {
               var13 = var9 + 1;
               char var46 = var29.charAt(var9);
               var9 = var7;
               if (var46 < '\ud800') {
                  var21 = var14 | var46 << var10;
                  break;
               }

               var14 |= (var46 & 8191) << var10;
               var10 += 13;
               var7 = var7;
               var9 = var13;
            }
         }

         int var25 = var21 & 255;
         var10 = var12;
         if ((var21 & 1024) != 0) {
            var27[var12] = var19;
            var10 = var12 + 1;
         }

         int var22;
         int var24;
         java.lang.reflect.Field var30;
         Object var47;
         if (var25 >= 51) {
            var12 = var13 + 1;
            var41 = var29.charAt(var13);
            var13 = var41;
            var7 = var12;
            if (var41 >= '\ud800') {
               var13 = var41 & 8191;
               var7 = 13;
               var14 = var12;

               while(true) {
                  var12 = var14 + 1;
                  var41 = var29.charAt(var14);
                  if (var41 < '\ud800') {
                     var13 |= var41 << var7;
                     var7 = var12;
                     break;
                  }

                  var13 |= (var41 & 8191) << var7;
                  var7 += 13;
                  var14 = var12;
               }
            }

            label378: {
               var14 = var25 - 51;
               if (var14 != 9 && var14 != 17) {
                  var12 = var11;
                  if (var14 != 12) {
                     break label378;
                  }

                  var12 = var11;
                  if (var26) {
                     break label378;
                  }

                  var14 = var19 / 3;
                  var12 = var11 + 1;
                  var28[var14 * 2 + 1] = var32[var11];
                  var11 = var12;
               } else {
                  var14 = var19 / 3;
                  var12 = var11 + 1;
                  var28[var14 * 2 + 1] = var32[var11];
                  var11 = var12;
               }

               var12 = var11;
            }

            var11 = var13 * 2;
            var47 = var32[var11];
            if (var47 instanceof java.lang.reflect.Field) {
               var30 = (java.lang.reflect.Field)var47;
            } else {
               var30 = reflectField(var31, (String)var47);
               var32[var11] = var30;
            }

            var22 = (int)var34.objectFieldOffset(var30);
            ++var11;
            var47 = var32[var11];
            if (var47 instanceof java.lang.reflect.Field) {
               var30 = (java.lang.reflect.Field)var47;
            } else {
               var30 = reflectField(var31, (String)var47);
               var32[var11] = var30;
            }

            var14 = (int)var34.objectFieldOffset(var30);
            var13 = 0;
            var11 = var12;
         } else {
            label380: {
               var12 = var11 + 1;
               var30 = reflectField(var31, (String)var32[var11]);
               if (var25 != 9 && var25 != 17) {
                  if (var25 == 27 || var25 == 49) {
                     var11 = var19 / 3;
                     var7 = var12 + 1;
                     var28[var11 * 2 + 1] = var32[var12];
                     break label380;
                  }

                  if (var25 != 12 && var25 != 30 && var25 != 44) {
                     var11 = var12;
                     var7 = var6;
                     if (var25 == 50) {
                        var7 = var6 + 1;
                        var27[var6] = var19;
                        var6 = var19 / 3 * 2;
                        var14 = var12 + 1;
                        var28[var6] = var32[var12];
                        if ((var21 & 2048) == 0) {
                           var6 = var7;
                           var7 = var14;
                           break label380;
                        }

                        var11 = var14 + 1;
                        var28[var6 + 1] = var32[var14];
                     }
                  } else {
                     var11 = var12;
                     var7 = var6;
                     if (!var26) {
                        var11 = var19 / 3;
                        var7 = var12 + 1;
                        var28[var11 * 2 + 1] = var32[var12];
                        break label380;
                     }
                  }

                  var6 = var7;
               } else {
                  var28[var19 / 3 * 2 + 1] = var30.getType();
                  var11 = var12;
               }

               var7 = var11;
            }

            var24 = (int)var34.objectFieldOffset(var30);
            boolean var45;
            if ((var21 & 4096) == 4096) {
               var45 = true;
            } else {
               var45 = false;
            }

            if (var45 && var25 <= 17) {
               var11 = var13 + 1;
               var12 = var29.charAt(var13);
               if (var12 >= 55296) {
                  var13 = var12 & 8191;
                  var12 = 13;
                  var14 = var11;

                  while(true) {
                     var11 = var14 + 1;
                     var41 = var29.charAt(var14);
                     if (var41 < '\ud800') {
                        var12 = var13 | var41 << var12;
                        break;
                     }

                     var13 |= (var41 & 8191) << var12;
                     var12 += 13;
                     var14 = var11;
                  }
               }

               var13 = var15 * 2 + var12 / 32;
               var47 = var32[var13];
               if (var47 instanceof java.lang.reflect.Field) {
                  var30 = (java.lang.reflect.Field)var47;
               } else {
                  var30 = reflectField(var31, (String)var47);
                  var32[var13] = var30;
               }

               var13 = (int)var34.objectFieldOffset(var30);
               var12 %= 32;
            } else {
               var14 = 1048575;
               var11 = var13;
               var12 = 0;
               var13 = var14;
            }

            var14 = var8;
            if (var25 >= 18) {
               var14 = var8;
               if (var25 <= 49) {
                  var27[var8] = var24;
                  var14 = var8 + 1;
               }
            }

            var22 = var7;
            var7 = var11;
            var8 = var14;
            var11 = var22;
            var14 = var13;
            var22 = var24;
            var13 = var12;
         }

         var24 = var19 + 1;
         var33[var19] = var20;
         var20 = var24 + 1;
         if ((var21 & 512) != 0) {
            var12 = 536870912;
         } else {
            var12 = 0;
         }

         if ((var21 & 256) != 0) {
            var19 = 268435456;
         } else {
            var19 = 0;
         }

         var33[var24] = var19 | var12 | var25 << 20 | var22;
         var19 = var20 + 1;
         var33[var20] = var13 << 20 | var14;
         var12 = var7;
         var7 = var9;
         var9 = var12;
      }

      return new MessageSchema(var33, var28, var10, var13, var0.getDefaultInstance(), var26, false, var27, var17, var23, var1, var2, var3, var4, var5);
   }

   private int numberAt(int var1) {
      return this.buffer[var1];
   }

   private static long offset(int var0) {
      return (long)(var0 & 1048575);
   }

   private static <T> boolean oneofBooleanAt(T var0, long var1) {
      return (Boolean)UnsafeUtil.getObject(var0, var1);
   }

   private static <T> double oneofDoubleAt(T var0, long var1) {
      return (Double)UnsafeUtil.getObject(var0, var1);
   }

   private static <T> float oneofFloatAt(T var0, long var1) {
      return (Float)UnsafeUtil.getObject(var0, var1);
   }

   private static <T> int oneofIntAt(T var0, long var1) {
      return (Integer)UnsafeUtil.getObject(var0, var1);
   }

   private static <T> long oneofLongAt(T var0, long var1) {
      return (Long)UnsafeUtil.getObject(var0, var1);
   }

   private <K, V> int parseMapField(T var1, byte[] var2, int var3, int var4, int var5, long var6, ArrayDecoders.Registers var8) throws IOException {
      Unsafe var12 = UNSAFE;
      Object var11 = this.getMapFieldDefaultEntry(var5);
      Object var10 = var12.getObject(var1, var6);
      Object var9 = var10;
      if (this.mapFieldSchema.isImmutable(var10)) {
         var9 = this.mapFieldSchema.newMapField(var11);
         this.mapFieldSchema.mergeFrom(var9, var10);
         var12.putObject(var1, var6, var9);
      }

      return this.decodeMapEntry(var2, var3, var4, this.mapFieldSchema.forMapMetadata(var11), this.mapFieldSchema.forMutableMapData(var9), var8);
   }

   private int parseOneofField(T var1, byte[] var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9, long var10, int var12, ArrayDecoders.Registers var13) throws IOException {
      Unsafe var17 = UNSAFE;
      long var14 = (long)(this.buffer[var12 + 2] & 1048575);
      Object var18;
      switch (var9) {
         case 51:
            if (var7 == 1) {
               var17.putObject(var1, var10, ArrayDecoders.decodeDouble(var2, var3));
               var3 += 8;
               var17.putInt(var1, var14, var6);
            }
            break;
         case 52:
            if (var7 == 5) {
               var17.putObject(var1, var10, ArrayDecoders.decodeFloat(var2, var3));
               var3 += 4;
               var17.putInt(var1, var14, var6);
            }
            break;
         case 53:
         case 54:
            if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint64(var2, var3, var13);
               var17.putObject(var1, var10, var13.long1);
               var17.putInt(var1, var14, var6);
            }
            break;
         case 55:
         case 62:
            if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint32(var2, var3, var13);
               var17.putObject(var1, var10, var13.int1);
               var17.putInt(var1, var14, var6);
            }
            break;
         case 56:
         case 65:
            if (var7 == 1) {
               var17.putObject(var1, var10, ArrayDecoders.decodeFixed64(var2, var3));
               var3 += 8;
               var17.putInt(var1, var14, var6);
            }
            break;
         case 57:
         case 64:
            if (var7 == 5) {
               var17.putObject(var1, var10, ArrayDecoders.decodeFixed32(var2, var3));
               var3 += 4;
               var17.putInt(var1, var14, var6);
            }
            break;
         case 58:
            if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint64(var2, var3, var13);
               boolean var16;
               if (var13.long1 != 0L) {
                  var16 = true;
               } else {
                  var16 = false;
               }

               var17.putObject(var1, var10, var16);
               var17.putInt(var1, var14, var6);
            }
            break;
         case 59:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodeVarint32(var2, var3, var13);
               var4 = var13.int1;
               if (var4 == 0) {
                  var17.putObject(var1, var10, "");
               } else {
                  if ((var8 & 536870912) != 0 && !Utf8.isValidUtf8(var2, var3, var3 + var4)) {
                     throw InvalidProtocolBufferException.invalidUtf8();
                  }

                  var17.putObject(var1, var10, new String(var2, var3, var4, Internal.UTF_8));
                  var3 += var4;
               }

               var17.putInt(var1, var14, var6);
            }
            break;
         case 60:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodeMessageField(this.getMessageFieldSchema(var12), var2, var3, var4, var13);
               if (var17.getInt(var1, var14) == var6) {
                  var18 = var17.getObject(var1, var10);
               } else {
                  var18 = null;
               }

               if (var18 == null) {
                  var17.putObject(var1, var10, var13.object1);
               } else {
                  var17.putObject(var1, var10, Internal.mergeMessage(var18, var13.object1));
               }

               var17.putInt(var1, var14, var6);
            }
            break;
         case 61:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodeBytes(var2, var3, var13);
               var17.putObject(var1, var10, var13.object1);
               var17.putInt(var1, var14, var6);
            }
            break;
         case 63:
            if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint32(var2, var3, var13);
               var4 = var13.int1;
               Internal.EnumVerifier var19 = this.getEnumFieldVerifier(var12);
               if (var19 != null && !var19.isInRange(var4)) {
                  getMutableUnknownFields(var1).storeField(var5, (long)var4);
               } else {
                  var17.putObject(var1, var10, var4);
                  var17.putInt(var1, var14, var6);
               }
            }
            break;
         case 66:
            if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint32(var2, var3, var13);
               var17.putObject(var1, var10, CodedInputStream.decodeZigZag32(var13.int1));
               var17.putInt(var1, var14, var6);
            }
            break;
         case 67:
            if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint64(var2, var3, var13);
               var17.putObject(var1, var10, CodedInputStream.decodeZigZag64(var13.long1));
               var17.putInt(var1, var14, var6);
            }
            break;
         case 68:
            if (var7 == 3) {
               var3 = ArrayDecoders.decodeGroupField(this.getMessageFieldSchema(var12), var2, var3, var4, var5 & -8 | 4, var13);
               if (var17.getInt(var1, var14) == var6) {
                  var18 = var17.getObject(var1, var10);
               } else {
                  var18 = null;
               }

               if (var18 == null) {
                  var17.putObject(var1, var10, var13.object1);
               } else {
                  var17.putObject(var1, var10, Internal.mergeMessage(var18, var13.object1));
               }

               var17.putInt(var1, var14, var6);
            }
      }

      return var3;
   }

   private int parseProto3Message(T var1, byte[] var2, int var3, int var4, ArrayDecoders.Registers var5) throws IOException {
      Object var19 = UNSAFE;
      int var8 = var3;
      int var6 = -1;
      int var10 = 0;
      var3 = 0;
      int var7 = 1048575;

      while(true) {
         int var9;
         int var11;
         int var12;
         label173:
         while(true) {
            if (var8 >= var4) {
               if (var7 != 1048575) {
                  ((Unsafe)var19).putInt(var1, (long)var7, var3);
               }

               if (var8 == var4) {
                  return var8;
               }

               throw InvalidProtocolBufferException.parseFailure();
            }

            var9 = var8 + 1;
            var11 = var2[var8];
            if (var11 < 0) {
               var9 = ArrayDecoders.decodeVarint32(var11, var2, var9, var5);
               var11 = var5.int1;
            }

            var8 = var11 >>> 3;
            int var13 = var11 & 7;
            if (var8 > var6) {
               var6 = this.positionForFieldNumber(var8, var10 / 3);
            } else {
               var6 = this.positionForFieldNumber(var8);
            }

            label170: {
               label186: {
                  if (var6 == -1) {
                     var6 = 0;
                  } else {
                     int var14 = this.buffer[var6 + 1];
                     int var15 = type(var14);
                     long var17 = offset(var14);
                     if (var15 <= 17) {
                        label181: {
                           var10 = this.buffer[var6 + 2];
                           boolean var16 = true;
                           var12 = 1 << (var10 >>> 20);
                           var10 &= 1048575;
                           if (var10 != var7) {
                              if (var7 != 1048575) {
                                 ((Unsafe)var19).putInt(var1, (long)var7, var3);
                              }

                              if (var10 != 1048575) {
                                 var3 = ((Unsafe)var19).getInt(var1, (long)var10);
                              }

                              var7 = var10;
                              var10 = var3;
                           } else {
                              var10 = var3;
                           }

                           label162: {
                              label161: {
                                 Object var23 = var19;
                                 switch (var15) {
                                    case 0:
                                       if (var13 == 1) {
                                          UnsafeUtil.putDouble(var1, var17, ArrayDecoders.decodeDouble(var2, var9));
                                          var3 = var9 + 8;
                                          break label161;
                                       }
                                       break;
                                    case 1:
                                       if (var13 == 5) {
                                          UnsafeUtil.putFloat(var1, var17, ArrayDecoders.decodeFloat(var2, var9));
                                          var3 = var9 + 4;
                                          break label161;
                                       }
                                       break;
                                    case 2:
                                    case 3:
                                       if (var13 == 0) {
                                          var3 = ArrayDecoders.decodeVarint64(var2, var9, var5);
                                          ((Unsafe)var19).putLong(var1, var17, var5.long1);
                                          break label162;
                                       }
                                       break;
                                    case 4:
                                    case 11:
                                       if (var13 == 0) {
                                          var3 = ArrayDecoders.decodeVarint32(var2, var9, var5);
                                          ((Unsafe)var19).putInt(var1, var17, var5.int1);
                                          break label161;
                                       }
                                       break;
                                    case 5:
                                    case 14:
                                       if (var13 == 1) {
                                          ((Unsafe)var19).putLong(var1, var17, ArrayDecoders.decodeFixed64(var2, var9));
                                          var3 = var9 + 8;
                                          break label161;
                                       }
                                       break;
                                    case 6:
                                    case 13:
                                       if (var13 == 5) {
                                          ((Unsafe)var19).putInt(var1, var17, ArrayDecoders.decodeFixed32(var2, var9));
                                          var3 = var9 + 4;
                                          break label173;
                                       }
                                       break;
                                    case 7:
                                       if (var13 == 0) {
                                          var3 = ArrayDecoders.decodeVarint64(var2, var9, var5);
                                          if (var5.long1 == 0L) {
                                             var16 = false;
                                          }

                                          UnsafeUtil.putBoolean(var1, var17, var16);
                                          break label173;
                                       }
                                       break;
                                    case 8:
                                       if (var13 == 2) {
                                          if ((var14 & 536870912) == 0) {
                                             var3 = ArrayDecoders.decodeString(var2, var9, var5);
                                          } else {
                                             var3 = ArrayDecoders.decodeStringRequireUtf8(var2, var9, var5);
                                          }

                                          ((Unsafe)var19).putObject(var1, var17, var5.object1);
                                          break label173;
                                       }
                                       break;
                                    case 9:
                                       if (var13 == 2) {
                                          var3 = ArrayDecoders.decodeMessageField(this.getMessageFieldSchema(var6), var2, var9, var4, var5);
                                          var19 = ((Unsafe)var19).getObject(var1, var17);
                                          if (var19 == null) {
                                             ((Unsafe)var23).putObject(var1, var17, var5.object1);
                                          } else {
                                             ((Unsafe)var23).putObject(var1, var17, Internal.mergeMessage(var19, var5.object1));
                                          }
                                          break label173;
                                       }
                                       break;
                                    case 10:
                                       if (var13 == 2) {
                                          var3 = ArrayDecoders.decodeBytes(var2, var9, var5);
                                          ((Unsafe)var19).putObject(var1, var17, var5.object1);
                                          break label161;
                                       }
                                       break;
                                    case 12:
                                       if (var13 == 0) {
                                          var3 = ArrayDecoders.decodeVarint32(var2, var9, var5);
                                          ((Unsafe)var19).putInt(var1, var17, var5.int1);
                                          break label161;
                                       }
                                       break;
                                    case 15:
                                       if (var13 == 0) {
                                          var3 = ArrayDecoders.decodeVarint32(var2, var9, var5);
                                          ((Unsafe)var19).putInt(var1, var17, CodedInputStream.decodeZigZag32(var5.int1));
                                          break label161;
                                       }
                                       break;
                                    case 16:
                                       if (var13 == 0) {
                                          var3 = ArrayDecoders.decodeVarint64(var2, var9, var5);
                                          ((Unsafe)var19).putLong(var1, var17, CodedInputStream.decodeZigZag64(var5.long1));
                                          break label162;
                                       }
                                 }

                                 var19 = var19;
                                 var3 = var10;
                                 break label181;
                              }

                              var10 |= var12;
                              var9 = var3;
                              var3 = var10;
                              break label186;
                           }

                           var10 |= var12;
                           var19 = var19;
                           var9 = var3;
                           var3 = var10;
                           break label186;
                        }
                     } else if (var15 != 27) {
                        label141: {
                           label140: {
                              if (var15 <= 49) {
                                 var12 = this.parseRepeatedField(var1, var2, var9, var4, var11, var8, var13, var6, (long)var14, var15, var17, var5);
                                 var10 = var12;
                                 if (var12 == var9) {
                                    break label140;
                                 }

                                 var9 = var12;
                              } else if (var15 == 50) {
                                 if (var13 != 2) {
                                    break label141;
                                 }

                                 var12 = this.parseMapField(var1, var2, var9, var4, var6, var17, var5);
                                 var10 = var12;
                                 if (var12 == var9) {
                                    break label140;
                                 }

                                 var9 = var12;
                              } else {
                                 var12 = this.parseOneofField(var1, var2, var9, var4, var11, var8, var13, var14, var15, var17, var6, var5);
                                 var10 = var12;
                                 if (var12 == var9) {
                                    break label140;
                                 }

                                 var9 = var12;
                              }

                              var10 = var6;
                              break label170;
                           }

                           var9 = var10;
                        }
                     } else if (var13 == 2) {
                        Internal.ProtobufList var22 = (Internal.ProtobufList)((Unsafe)var19).getObject(var1, var17);
                        Internal.ProtobufList var20 = var22;
                        if (!var22.isModifiable()) {
                           var10 = var22.size();
                           if (var10 == 0) {
                              var10 = 10;
                           } else {
                              var10 *= 2;
                           }

                           var20 = var22.mutableCopyWithCapacity(var10);
                           ((Unsafe)var19).putObject(var1, var17, var20);
                        }

                        var9 = ArrayDecoders.decodeMessageList(this.getMessageFieldSchema(var6), var11, var2, var9, var4, var20, var5);
                        break label186;
                     }
                  }

                  var9 = ArrayDecoders.decodeUnknownField(var11, var2, var9, var4, getMutableUnknownFields(var1), var5);
                  var10 = var6;
                  break label170;
               }

               var10 = var6;
               var6 = var8;
               var8 = var9;
               continue;
            }

            var6 = var8;
            var8 = var9;
         }

         var11 = var10 | var12;
         var19 = var19;
         var9 = var8;
         var10 = var6;
         var8 = var3;
         var6 = var9;
         var3 = var11;
      }
   }

   private int parseRepeatedField(T var1, byte[] var2, int var3, int var4, int var5, int var6, int var7, int var8, long var9, int var11, long var12, ArrayDecoders.Registers var14) throws IOException {
      Unsafe var18 = UNSAFE;
      Internal.ProtobufList var17 = (Internal.ProtobufList)var18.getObject(var1, var12);
      Internal.ProtobufList var16 = var17;
      if (!var17.isModifiable()) {
         int var15 = var17.size();
         if (var15 == 0) {
            var15 = 10;
         } else {
            var15 *= 2;
         }

         var16 = var17.mutableCopyWithCapacity(var15);
         var18.putObject(var1, var12, var16);
      }

      switch (var11) {
         case 18:
         case 35:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedDoubleList(var2, var3, var16, var14);
            } else if (var7 == 1) {
               var3 = ArrayDecoders.decodeDoubleList(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 19:
         case 36:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedFloatList(var2, var3, var16, var14);
            } else if (var7 == 5) {
               var3 = ArrayDecoders.decodeFloatList(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 20:
         case 21:
         case 37:
         case 38:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedVarint64List(var2, var3, var16, var14);
            } else if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint64List(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 22:
         case 29:
         case 39:
         case 43:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedVarint32List(var2, var3, var16, var14);
            } else if (var7 == 0) {
               var3 = ArrayDecoders.decodeVarint32List(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 23:
         case 32:
         case 40:
         case 46:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedFixed64List(var2, var3, var16, var14);
            } else if (var7 == 1) {
               var3 = ArrayDecoders.decodeFixed64List(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 24:
         case 31:
         case 41:
         case 45:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedFixed32List(var2, var3, var16, var14);
            } else if (var7 == 5) {
               var3 = ArrayDecoders.decodeFixed32List(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 25:
         case 42:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedBoolList(var2, var3, var16, var14);
            } else if (var7 == 0) {
               var3 = ArrayDecoders.decodeBoolList(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 26:
            if (var7 == 2) {
               if ((var9 & 536870912L) == 0L) {
                  var3 = ArrayDecoders.decodeStringList(var5, var2, var3, var4, var16, var14);
               } else {
                  var3 = ArrayDecoders.decodeStringListRequireUtf8(var5, var2, var3, var4, var16, var14);
               }
            }
            break;
         case 27:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodeMessageList(this.getMessageFieldSchema(var8), var5, var2, var3, var4, var16, var14);
            }
            break;
         case 28:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodeBytesList(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 30:
         case 44:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedVarint32List(var2, var3, var16, var14);
            } else {
               if (var7 != 0) {
                  break;
               }

               var3 = ArrayDecoders.decodeVarint32List(var5, var2, var3, var4, var16, var14);
            }

            GeneratedMessageLite var21 = (GeneratedMessageLite)var1;
            UnknownFieldSetLite var20 = var21.unknownFields;
            UnknownFieldSetLite var19 = var20;
            if (var20 == UnknownFieldSetLite.getDefaultInstance()) {
               var19 = null;
            }

            var19 = (UnknownFieldSetLite)SchemaUtil.filterUnknownEnumList(var6, var16, (Internal.EnumVerifier)this.getEnumFieldVerifier(var8), var19, this.unknownFieldSchema);
            if (var19 != null) {
               var21.unknownFields = var19;
            }
            break;
         case 33:
         case 47:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedSInt32List(var2, var3, var16, var14);
            } else if (var7 == 0) {
               var3 = ArrayDecoders.decodeSInt32List(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 34:
         case 48:
            if (var7 == 2) {
               var3 = ArrayDecoders.decodePackedSInt64List(var2, var3, var16, var14);
            } else if (var7 == 0) {
               var3 = ArrayDecoders.decodeSInt64List(var5, var2, var3, var4, var16, var14);
            }
            break;
         case 49:
            if (var7 == 3) {
               var3 = ArrayDecoders.decodeGroupList(this.getMessageFieldSchema(var8), var5, var2, var3, var4, var16, var14);
            }
      }

      return var3;
   }

   private int positionForFieldNumber(int var1) {
      return var1 >= this.minFieldNumber && var1 <= this.maxFieldNumber ? this.slowPositionForFieldNumber(var1, 0) : -1;
   }

   private int positionForFieldNumber(int var1, int var2) {
      return var1 >= this.minFieldNumber && var1 <= this.maxFieldNumber ? this.slowPositionForFieldNumber(var1, var2) : -1;
   }

   private int presenceMaskAndOffsetAt(int var1) {
      return this.buffer[var1 + 2];
   }

   private <E> void readGroupList(Object var1, long var2, Reader var4, Schema<E> var5, ExtensionRegistryLite var6) throws IOException {
      var4.readGroupList(this.listFieldSchema.mutableListAt(var1, var2), var5, var6);
   }

   private <E> void readMessageList(Object var1, int var2, Reader var3, Schema<E> var4, ExtensionRegistryLite var5) throws IOException {
      long var6 = offset(var2);
      var3.readMessageList(this.listFieldSchema.mutableListAt(var1, var6), var4, var5);
   }

   private void readString(Object var1, int var2, Reader var3) throws IOException {
      if (isEnforceUtf8(var2)) {
         UnsafeUtil.putObject((Object)var1, offset(var2), var3.readStringRequireUtf8());
      } else if (this.lite) {
         UnsafeUtil.putObject((Object)var1, offset(var2), var3.readString());
      } else {
         UnsafeUtil.putObject((Object)var1, offset(var2), var3.readBytes());
      }

   }

   private void readStringList(Object var1, int var2, Reader var3) throws IOException {
      if (isEnforceUtf8(var2)) {
         var3.readStringListRequireUtf8(this.listFieldSchema.mutableListAt(var1, offset(var2)));
      } else {
         var3.readStringList(this.listFieldSchema.mutableListAt(var1, offset(var2)));
      }

   }

   private static java.lang.reflect.Field reflectField(Class<?> var0, String var1) {
      try {
         java.lang.reflect.Field var8 = var0.getDeclaredField(var1);
         return var8;
      } catch (NoSuchFieldException var6) {
         java.lang.reflect.Field[] var4 = var0.getDeclaredFields();
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            java.lang.reflect.Field var5 = var4[var2];
            if (var1.equals(var5.getName())) {
               return var5;
            }
         }

         StringBuilder var7 = new StringBuilder();
         var7.append("Field ");
         var7.append(var1);
         var7.append(" for ");
         var7.append(var0.getName());
         var7.append(" not found. Known fields are ");
         var7.append(Arrays.toString(var4));
         throw new RuntimeException(var7.toString());
      }
   }

   private void setFieldPresent(T var1, int var2) {
      var2 = this.presenceMaskAndOffsetAt(var2);
      long var3 = (long)(1048575 & var2);
      if (var3 != 1048575L) {
         UnsafeUtil.putInt(var1, var3, 1 << (var2 >>> 20) | UnsafeUtil.getInt(var1, var3));
      }
   }

   private void setOneofPresent(T var1, int var2, int var3) {
      UnsafeUtil.putInt(var1, (long)(this.presenceMaskAndOffsetAt(var3) & 1048575), var2);
   }

   private int slowPositionForFieldNumber(int var1, int var2) {
      int var3 = this.buffer.length / 3 - 1;

      while(var2 <= var3) {
         int var5 = var3 + var2 >>> 1;
         int var4 = var5 * 3;
         int var6 = this.numberAt(var4);
         if (var1 == var6) {
            return var4;
         }

         if (var1 < var6) {
            var3 = var5 - 1;
         } else {
            var2 = var5 + 1;
         }
      }

      return -1;
   }

   private static void storeFieldData(FieldInfo var0, int[] var1, int var2, Object[] var3) {
      int var4;
      int var5;
      int var6;
      int var7;
      int var9;
      label53: {
         label52: {
            OneofInfo var12 = var0.getOneof();
            var9 = 0;
            long var10;
            if (var12 != null) {
               var5 = var0.getType().id() + 51;
               var4 = (int)UnsafeUtil.objectFieldOffset(var12.getValueField());
               var10 = UnsafeUtil.objectFieldOffset(var12.getCaseField());
            } else {
               FieldType var14 = var0.getType();
               var4 = (int)UnsafeUtil.objectFieldOffset(var0.getField());
               var5 = var14.id();
               if (!var14.isList() && !var14.isMap()) {
                  java.lang.reflect.Field var15 = var0.getPresenceField();
                  if (var15 == null) {
                     var6 = 1048575;
                  } else {
                     var6 = (int)UnsafeUtil.objectFieldOffset(var15);
                  }

                  var7 = Integer.numberOfTrailingZeros(var0.getPresenceMask());
                  break label53;
               }

               if (var0.getCachedSizeField() == null) {
                  var6 = 0;
                  break label52;
               }

               var10 = UnsafeUtil.objectFieldOffset(var0.getCachedSizeField());
            }

            var6 = (int)var10;
         }

         var7 = 0;
      }

      var1[var2] = var0.getFieldNumber();
      int var8;
      if (var0.isEnforceUtf8()) {
         var8 = 536870912;
      } else {
         var8 = 0;
      }

      if (var0.isRequired()) {
         var9 = 268435456;
      }

      var1[var2 + 1] = var9 | var8 | var5 << 20 | var4;
      var1[var2 + 2] = var6 | var7 << 20;
      Class var13 = var0.getMessageFieldClass();
      if (var0.getMapDefaultEntry() != null) {
         var2 = var2 / 3 * 2;
         var3[var2] = var0.getMapDefaultEntry();
         if (var13 != null) {
            var3[var2 + 1] = var13;
         } else if (var0.getEnumVerifier() != null) {
            var3[var2 + 1] = var0.getEnumVerifier();
         }
      } else if (var13 != null) {
         var3[var2 / 3 * 2 + 1] = var13;
      } else if (var0.getEnumVerifier() != null) {
         var3[var2 / 3 * 2 + 1] = var0.getEnumVerifier();
      }

   }

   private static int type(int var0) {
      return (var0 & 267386880) >>> 20;
   }

   private int typeAndOffsetAt(int var1) {
      return this.buffer[var1 + 1];
   }

   private void writeFieldsInAscendingOrderProto2(T var1, Writer var2) throws IOException {
      Iterator var17;
      Map.Entry var19;
      label196: {
         if (this.hasExtensions) {
            FieldSet var15 = this.extensionSchema.getExtensions(var1);
            if (!var15.isEmpty()) {
               var17 = var15.iterator();
               var19 = (Map.Entry)var17.next();
               break label196;
            }
         }

         var17 = null;
         var19 = null;
      }

      int var8 = this.buffer.length;
      Unsafe var18 = UNSAFE;
      int var6 = 0;
      int var4 = 1048575;
      int var3 = 0;

      while(true) {
         Map.Entry var16 = var19;
         if (var6 >= var8) {
            while(var16 != null) {
               this.extensionSchema.serializeExtension(var2, var16);
               if (var17.hasNext()) {
                  var16 = (Map.Entry)var17.next();
               } else {
                  var16 = null;
               }
            }

            this.writeUnknownInMessageTo(this.unknownFieldSchema, var1, var2);
            return;
         }

         int var11 = this.typeAndOffsetAt(var6);
         int var9 = this.numberAt(var6);
         int var10 = type(var11);
         int var7;
         if (var10 <= 17) {
            int var12 = this.buffer[var6 + 2];
            var7 = var12 & 1048575;
            int var5 = var4;
            if (var7 != var4) {
               var3 = var18.getInt(var1, (long)var7);
               var5 = var7;
            }

            var7 = 1 << (var12 >>> 20);
            var4 = var5;
         } else {
            var7 = 0;
         }

         while(var19 != null && this.extensionSchema.extensionNumber(var19) <= var9) {
            this.extensionSchema.serializeExtension(var2, var19);
            if (var17.hasNext()) {
               var19 = (Map.Entry)var17.next();
            } else {
               var19 = null;
            }
         }

         long var13 = offset(var11);
         switch (var10) {
            case 0:
               if ((var7 & var3) != 0) {
                  var2.writeDouble(var9, doubleAt(var1, var13));
               }
               break;
            case 1:
               if ((var7 & var3) != 0) {
                  var2.writeFloat(var9, floatAt(var1, var13));
               }
               break;
            case 2:
               if ((var7 & var3) != 0) {
                  var2.writeInt64(var9, var18.getLong(var1, var13));
               }
               break;
            case 3:
               if ((var7 & var3) != 0) {
                  var2.writeUInt64(var9, var18.getLong(var1, var13));
               }
               break;
            case 4:
               if ((var7 & var3) != 0) {
                  var2.writeInt32(var9, var18.getInt(var1, var13));
               }
               break;
            case 5:
               if ((var7 & var3) != 0) {
                  var2.writeFixed64(var9, var18.getLong(var1, var13));
               }
               break;
            case 6:
               if ((var7 & var3) != 0) {
                  var2.writeFixed32(var9, var18.getInt(var1, var13));
               }
               break;
            case 7:
               if ((var7 & var3) != 0) {
                  var2.writeBool(var9, booleanAt(var1, var13));
               }
               break;
            case 8:
               if ((var7 & var3) != 0) {
                  this.writeString(var9, var18.getObject(var1, var13), var2);
               }
               break;
            case 9:
               if ((var7 & var3) != 0) {
                  var2.writeMessage(var9, var18.getObject(var1, var13), this.getMessageFieldSchema(var6));
               }
               break;
            case 10:
               if ((var7 & var3) != 0) {
                  var2.writeBytes(var9, (ByteString)var18.getObject(var1, var13));
               }
               break;
            case 11:
               if ((var7 & var3) != 0) {
                  var2.writeUInt32(var9, var18.getInt(var1, var13));
               }
               break;
            case 12:
               if ((var7 & var3) != 0) {
                  var2.writeEnum(var9, var18.getInt(var1, var13));
               }
               break;
            case 13:
               if ((var7 & var3) != 0) {
                  var2.writeSFixed32(var9, var18.getInt(var1, var13));
               }
               break;
            case 14:
               if ((var7 & var3) != 0) {
                  var2.writeSFixed64(var9, var18.getLong(var1, var13));
               }
               break;
            case 15:
               if ((var7 & var3) != 0) {
                  var2.writeSInt32(var9, var18.getInt(var1, var13));
               }
               break;
            case 16:
               if ((var7 & var3) != 0) {
                  var2.writeSInt64(var9, var18.getLong(var1, var13));
               }
               break;
            case 17:
               if ((var7 & var3) != 0) {
                  var2.writeGroup(var9, var18.getObject(var1, var13), this.getMessageFieldSchema(var6));
               }
               break;
            case 18:
               SchemaUtil.writeDoubleList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 19:
               SchemaUtil.writeFloatList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 20:
               SchemaUtil.writeInt64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 21:
               SchemaUtil.writeUInt64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 22:
               SchemaUtil.writeInt32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 23:
               SchemaUtil.writeFixed64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 24:
               SchemaUtil.writeFixed32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 25:
               SchemaUtil.writeBoolList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 26:
               SchemaUtil.writeStringList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2);
               break;
            case 27:
               SchemaUtil.writeMessageList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, this.getMessageFieldSchema(var6));
               break;
            case 28:
               SchemaUtil.writeBytesList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2);
               break;
            case 29:
               SchemaUtil.writeUInt32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 30:
               SchemaUtil.writeEnumList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 31:
               SchemaUtil.writeSFixed32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 32:
               SchemaUtil.writeSFixed64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 33:
               SchemaUtil.writeSInt32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 34:
               SchemaUtil.writeSInt64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, false);
               break;
            case 35:
               SchemaUtil.writeDoubleList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 36:
               SchemaUtil.writeFloatList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 37:
               SchemaUtil.writeInt64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 38:
               SchemaUtil.writeUInt64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 39:
               SchemaUtil.writeInt32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 40:
               SchemaUtil.writeFixed64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 41:
               SchemaUtil.writeFixed32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 42:
               SchemaUtil.writeBoolList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 43:
               SchemaUtil.writeUInt32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 44:
               SchemaUtil.writeEnumList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 45:
               SchemaUtil.writeSFixed32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 46:
               SchemaUtil.writeSFixed64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 47:
               SchemaUtil.writeSInt32List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 48:
               SchemaUtil.writeSInt64List(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, true);
               break;
            case 49:
               SchemaUtil.writeGroupList(this.numberAt(var6), (List)var18.getObject(var1, var13), var2, this.getMessageFieldSchema(var6));
               break;
            case 50:
               this.writeMapHelper(var2, var9, var18.getObject(var1, var13), var6);
               break;
            case 51:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeDouble(var9, oneofDoubleAt(var1, var13));
               }
               break;
            case 52:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeFloat(var9, oneofFloatAt(var1, var13));
               }
               break;
            case 53:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeInt64(var9, oneofLongAt(var1, var13));
               }
               break;
            case 54:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeUInt64(var9, oneofLongAt(var1, var13));
               }
               break;
            case 55:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeInt32(var9, oneofIntAt(var1, var13));
               }
               break;
            case 56:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeFixed64(var9, oneofLongAt(var1, var13));
               }
               break;
            case 57:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeFixed32(var9, oneofIntAt(var1, var13));
               }
               break;
            case 58:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeBool(var9, oneofBooleanAt(var1, var13));
               }
               break;
            case 59:
               if (this.isOneofPresent(var1, var9, var6)) {
                  this.writeString(var9, var18.getObject(var1, var13), var2);
               }
               break;
            case 60:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeMessage(var9, var18.getObject(var1, var13), this.getMessageFieldSchema(var6));
               }
               break;
            case 61:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeBytes(var9, (ByteString)var18.getObject(var1, var13));
               }
               break;
            case 62:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeUInt32(var9, oneofIntAt(var1, var13));
               }
               break;
            case 63:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeEnum(var9, oneofIntAt(var1, var13));
               }
               break;
            case 64:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeSFixed32(var9, oneofIntAt(var1, var13));
               }
               break;
            case 65:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeSFixed64(var9, oneofLongAt(var1, var13));
               }
               break;
            case 66:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeSInt32(var9, oneofIntAt(var1, var13));
               }
               break;
            case 67:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeSInt64(var9, oneofLongAt(var1, var13));
               }
               break;
            case 68:
               if (this.isOneofPresent(var1, var9, var6)) {
                  var2.writeGroup(var9, var18.getObject(var1, var13), this.getMessageFieldSchema(var6));
               }
         }

         var6 += 3;
      }
   }

   private void writeFieldsInAscendingOrderProto3(T var1, Writer var2) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private void writeFieldsInDescendingOrder(T var1, Writer var2) throws IOException {
      // $FF: Couldn't be decompiled
   }

   private <K, V> void writeMapHelper(Writer var1, int var2, Object var3, int var4) throws IOException {
      if (var3 != null) {
         var1.writeMap(var2, this.mapFieldSchema.forMapMetadata(this.getMapFieldDefaultEntry(var4)), this.mapFieldSchema.forMapData(var3));
      }

   }

   private void writeString(int var1, Object var2, Writer var3) throws IOException {
      if (var2 instanceof String) {
         var3.writeString(var1, (String)var2);
      } else {
         var3.writeBytes(var1, (ByteString)var2);
      }

   }

   private <UT, UB> void writeUnknownInMessageTo(UnknownFieldSchema<UT, UB> var1, T var2, Writer var3) throws IOException {
      var1.writeTo(var1.getFromMessage(var2), var3);
   }

   public boolean equals(T var1, T var2) {
      int var4 = this.buffer.length;

      for(int var3 = 0; var3 < var4; var3 += 3) {
         if (!this.equals(var1, var2, var3)) {
            return false;
         }
      }

      if (!this.unknownFieldSchema.getFromMessage(var1).equals(this.unknownFieldSchema.getFromMessage(var2))) {
         return false;
      } else if (this.hasExtensions) {
         return this.extensionSchema.getExtensions(var1).equals(this.extensionSchema.getExtensions(var2));
      } else {
         return true;
      }
   }

   int getSchemaSize() {
      return this.buffer.length * 3;
   }

   public int getSerializedSize(T var1) {
      int var2;
      if (this.proto3) {
         var2 = this.getSerializedSizeProto3(var1);
      } else {
         var2 = this.getSerializedSizeProto2(var1);
      }

      return var2;
   }

   public int hashCode(T var1) {
      int var5 = this.buffer.length;
      int var4 = 0;

      int var2;
      int var3;
      for(var3 = 0; var4 < var5; var3 = var2) {
         label118: {
            label117: {
               var2 = this.typeAndOffsetAt(var4);
               int var6 = this.numberAt(var4);
               long var8 = offset(var2);
               int var7 = type(var2);
               var2 = 37;
               Object var10;
               switch (var7) {
                  case 0:
                     var2 = var3 * 53;
                     var3 = Internal.hashLong(Double.doubleToLongBits(UnsafeUtil.getDouble(var1, var8)));
                     break label117;
                  case 1:
                     var2 = var3 * 53;
                     var3 = Float.floatToIntBits(UnsafeUtil.getFloat(var1, var8));
                     break label117;
                  case 2:
                     var2 = var3 * 53;
                     var3 = Internal.hashLong(UnsafeUtil.getLong(var1, var8));
                     break label117;
                  case 3:
                     var2 = var3 * 53;
                     var3 = Internal.hashLong(UnsafeUtil.getLong(var1, var8));
                     break label117;
                  case 4:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getInt(var1, var8);
                     break label117;
                  case 5:
                     var2 = var3 * 53;
                     var3 = Internal.hashLong(UnsafeUtil.getLong(var1, var8));
                     break label117;
                  case 6:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getInt(var1, var8);
                     break label117;
                  case 7:
                     var2 = var3 * 53;
                     var3 = Internal.hashBoolean(UnsafeUtil.getBoolean(var1, var8));
                     break label117;
                  case 8:
                     var2 = var3 * 53;
                     var3 = ((String)UnsafeUtil.getObject(var1, var8)).hashCode();
                     break label117;
                  case 9:
                     var10 = UnsafeUtil.getObject(var1, var8);
                     if (var10 != null) {
                        var2 = var10.hashCode();
                     }
                     break;
                  case 10:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getObject(var1, var8).hashCode();
                     break label117;
                  case 11:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getInt(var1, var8);
                     break label117;
                  case 12:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getInt(var1, var8);
                     break label117;
                  case 13:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getInt(var1, var8);
                     break label117;
                  case 14:
                     var2 = var3 * 53;
                     var3 = Internal.hashLong(UnsafeUtil.getLong(var1, var8));
                     break label117;
                  case 15:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getInt(var1, var8);
                     break label117;
                  case 16:
                     var2 = var3 * 53;
                     var3 = Internal.hashLong(UnsafeUtil.getLong(var1, var8));
                     break label117;
                  case 17:
                     var10 = UnsafeUtil.getObject(var1, var8);
                     if (var10 != null) {
                        var2 = var10.hashCode();
                     }
                     break;
                  case 18:
                  case 19:
                  case 20:
                  case 21:
                  case 22:
                  case 23:
                  case 24:
                  case 25:
                  case 26:
                  case 27:
                  case 28:
                  case 29:
                  case 30:
                  case 31:
                  case 32:
                  case 33:
                  case 34:
                  case 35:
                  case 36:
                  case 37:
                  case 38:
                  case 39:
                  case 40:
                  case 41:
                  case 42:
                  case 43:
                  case 44:
                  case 45:
                  case 46:
                  case 47:
                  case 48:
                  case 49:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getObject(var1, var8).hashCode();
                     break label117;
                  case 50:
                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getObject(var1, var8).hashCode();
                     break label117;
                  case 51:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Internal.hashLong(Double.doubleToLongBits(oneofDoubleAt(var1, var8)));
                     break label117;
                  case 52:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Float.floatToIntBits(oneofFloatAt(var1, var8));
                     break label117;
                  case 53:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Internal.hashLong(oneofLongAt(var1, var8));
                     break label117;
                  case 54:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Internal.hashLong(oneofLongAt(var1, var8));
                     break label117;
                  case 55:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = oneofIntAt(var1, var8);
                     break label117;
                  case 56:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Internal.hashLong(oneofLongAt(var1, var8));
                     break label117;
                  case 57:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = oneofIntAt(var1, var8);
                     break label117;
                  case 58:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Internal.hashBoolean(oneofBooleanAt(var1, var8));
                     break label117;
                  case 59:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = ((String)UnsafeUtil.getObject(var1, var8)).hashCode();
                     break label117;
                  case 60:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var10 = UnsafeUtil.getObject(var1, var8);
                     var2 = var3 * 53;
                     var3 = var10.hashCode();
                     break label117;
                  case 61:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = UnsafeUtil.getObject(var1, var8).hashCode();
                     break label117;
                  case 62:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = oneofIntAt(var1, var8);
                     break label117;
                  case 63:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = oneofIntAt(var1, var8);
                     break label117;
                  case 64:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = oneofIntAt(var1, var8);
                     break label117;
                  case 65:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Internal.hashLong(oneofLongAt(var1, var8));
                     break label117;
                  case 66:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = oneofIntAt(var1, var8);
                     break label117;
                  case 67:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var2 = var3 * 53;
                     var3 = Internal.hashLong(oneofLongAt(var1, var8));
                     break label117;
                  case 68:
                     var2 = var3;
                     if (!this.isOneofPresent(var1, var6, var4)) {
                        break label118;
                     }

                     var10 = UnsafeUtil.getObject(var1, var8);
                     var2 = var3 * 53;
                     var3 = var10.hashCode();
                     break label117;
                  default:
                     var2 = var3;
                     break label118;
               }

               var2 += var3 * 53;
               break label118;
            }

            var2 += var3;
         }

         var4 += 3;
      }

      var3 = var3 * 53 + this.unknownFieldSchema.getFromMessage(var1).hashCode();
      var2 = var3;
      if (this.hasExtensions) {
         var2 = var3 * 53 + this.extensionSchema.getExtensions(var1).hashCode();
      }

      return var2;
   }

   public final boolean isInitialized(T var1) {
      int var3 = 1048575;
      int var2 = 0;

      for(int var4 = 0; var4 < this.checkInitializedCount; ++var4) {
         int var6 = this.intArray[var4];
         int var8 = this.numberAt(var6);
         int var7 = this.typeAndOffsetAt(var6);
         int var9 = this.buffer[var6 + 2];
         int var5 = var9 & 1048575;
         var9 = 1 << (var9 >>> 20);
         if (var5 != var3) {
            if (var5 != 1048575) {
               var2 = UNSAFE.getInt(var1, (long)var5);
            }

            var3 = var5;
         }

         if (isRequired(var7) && !this.isFieldPresent(var1, var6, var3, var2, var9)) {
            return false;
         }

         var5 = type(var7);
         if (var5 != 9 && var5 != 17) {
            if (var5 != 27) {
               if (var5 == 60 || var5 == 68) {
                  if (this.isOneofPresent(var1, var8, var6) && !isInitialized(var1, var7, this.getMessageFieldSchema(var6))) {
                     return false;
                  }
                  continue;
               }

               if (var5 != 49) {
                  if (var5 == 50 && !this.isMapInitialized(var1, var7, var6)) {
                     return false;
                  }
                  continue;
               }
            }

            if (!this.isListInitialized(var1, var7, var6)) {
               return false;
            }
         } else if (this.isFieldPresent(var1, var6, var3, var2, var9) && !isInitialized(var1, var7, this.getMessageFieldSchema(var6))) {
            return false;
         }
      }

      if (this.hasExtensions && !this.extensionSchema.getExtensions(var1).isInitialized()) {
         return false;
      } else {
         return true;
      }
   }

   public void makeImmutable(T var1) {
      int var2 = this.checkInitializedCount;

      while(true) {
         int var3 = this.repeatedFieldOffsetStart;
         if (var2 >= var3) {
            int var4 = this.intArray.length;

            for(var2 = var3; var2 < var4; ++var2) {
               this.listFieldSchema.makeImmutableListAt(var1, (long)this.intArray[var2]);
            }

            this.unknownFieldSchema.makeImmutable(var1);
            if (this.hasExtensions) {
               this.extensionSchema.makeImmutable(var1);
            }

            return;
         }

         long var5 = offset(this.typeAndOffsetAt(this.intArray[var2]));
         Object var7 = UnsafeUtil.getObject(var1, var5);
         if (var7 != null) {
            UnsafeUtil.putObject(var1, var5, this.mapFieldSchema.toImmutable(var7));
         }

         ++var2;
      }
   }

   public void mergeFrom(T var1, Reader var2, ExtensionRegistryLite var3) throws IOException {
      Objects.requireNonNull(var3);
      this.mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, var1, var2, var3);
   }

   public void mergeFrom(T var1, T var2) {
      Objects.requireNonNull(var2);

      for(int var3 = 0; var3 < this.buffer.length; var3 += 3) {
         this.mergeSingleField(var1, var2, var3);
      }

      SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, var1, var2);
      if (this.hasExtensions) {
         SchemaUtil.mergeExtensions(this.extensionSchema, var1, var2);
      }

   }

   public void mergeFrom(T var1, byte[] var2, int var3, int var4, ArrayDecoders.Registers var5) throws IOException {
      if (this.proto3) {
         this.parseProto3Message(var1, var2, var3, var4, var5);
      } else {
         this.parseProto2Message(var1, var2, var3, var4, 0, var5);
      }

   }

   public T newInstance() {
      return this.newInstanceSchema.newInstance(this.defaultInstance);
   }

   int parseProto2Message(T var1, byte[] var2, int var3, int var4, int var5, ArrayDecoders.Registers var6) throws IOException {
      Object var20 = var1;
      int var11 = var5;
      Unsafe var21 = UNSAFE;
      int var12 = -1;
      int var13 = 0;
      int var7 = 0;
      int var8 = 0;
      int var9 = 1048575;

      int var10;
      while(true) {
         if (var3 >= var4) {
            var10 = var11;
            var5 = var7;
            break;
         }

         int var14 = var3 + 1;
         var3 = var2[var3];
         if (var3 < 0) {
            var14 = ArrayDecoders.decodeVarint32(var3, var2, var14, var6);
            var3 = var6.int1;
         }

         var10 = var3 >>> 3;
         int var15 = var3 & 7;
         if (var10 > var12) {
            var7 = this.positionForFieldNumber(var10, var13 / 3);
         } else {
            var7 = this.positionForFieldNumber(var10);
         }

         label286: {
            if (var7 == -1) {
               var12 = var14;
               var7 = var11;
               var11 = 0;
            } else {
               label278: {
                  label254: {
                     label253: {
                        label294: {
                           label287: {
                              var12 = this.buffer[var7 + 1];
                              int var16 = type(var12);
                              long var18 = offset(var12);
                              if (var16 <= 17) {
                                 var11 = this.buffer[var7 + 2];
                                 var13 = 1 << (var11 >>> 20);
                                 var11 &= 1048575;
                                 if (var11 != var9) {
                                    if (var9 != 1048575) {
                                       var21.putInt(var20, (long)var9, var8);
                                    }

                                    var8 = var21.getInt(var20, (long)var11);
                                    var9 = var11;
                                    var11 = var8;
                                 } else {
                                    var11 = var8;
                                 }

                                 label284: {
                                    switch (var16) {
                                       case 0:
                                          if (var15 != 1) {
                                             break label254;
                                          }

                                          UnsafeUtil.putDouble(var20, var18, ArrayDecoders.decodeDouble(var2, var14));
                                          var8 = var14 + 8;
                                          break;
                                       case 1:
                                          if (var15 != 5) {
                                             break label254;
                                          }

                                          UnsafeUtil.putFloat(var20, var18, ArrayDecoders.decodeFloat(var2, var14));
                                          var8 = var14 + 4;
                                          break;
                                       case 2:
                                       case 3:
                                          if (var15 != 0) {
                                             break label254;
                                          }

                                          var12 = ArrayDecoders.decodeVarint64(var2, var14, var6);
                                          var21.putLong(var1, var18, var6.long1);
                                          var8 = var11 | var13;
                                          break label287;
                                       case 4:
                                       case 11:
                                          if (var15 != 0) {
                                             break label254;
                                          }

                                          var8 = ArrayDecoders.decodeVarint32(var2, var14, var6);
                                          var21.putInt(var20, var18, var6.int1);
                                          break;
                                       case 5:
                                       case 14:
                                          if (var15 != 1) {
                                             break label254;
                                          }

                                          var21.putLong(var1, var18, ArrayDecoders.decodeFixed64(var2, var14));
                                          var12 = var14 + 8;
                                          var8 = var11 | var13;
                                          break label287;
                                       case 6:
                                       case 13:
                                          if (var15 != 5) {
                                             break label254;
                                          }

                                          var21.putInt(var20, var18, ArrayDecoders.decodeFixed32(var2, var14));
                                          var8 = var14 + 4;
                                          break label253;
                                       case 7:
                                          if (var15 != 0) {
                                             break label254;
                                          }

                                          var8 = ArrayDecoders.decodeVarint64(var2, var14, var6);
                                          boolean var17;
                                          if (var6.long1 != 0L) {
                                             var17 = true;
                                          } else {
                                             var17 = false;
                                          }

                                          UnsafeUtil.putBoolean(var20, var18, var17);
                                          break label253;
                                       case 8:
                                          if (var15 != 2) {
                                             break label254;
                                          }

                                          if ((var12 & 536870912) == 0) {
                                             var8 = ArrayDecoders.decodeString(var2, var14, var6);
                                          } else {
                                             var8 = ArrayDecoders.decodeStringRequireUtf8(var2, var14, var6);
                                          }

                                          var21.putObject(var20, var18, var6.object1);
                                          break label253;
                                       case 9:
                                          if (var15 != 2) {
                                             break label254;
                                          }

                                          var8 = ArrayDecoders.decodeMessageField(this.getMessageFieldSchema(var7), var2, var14, var4, var6);
                                          if ((var11 & var13) == 0) {
                                             var21.putObject(var20, var18, var6.object1);
                                          } else {
                                             var21.putObject(var20, var18, Internal.mergeMessage(var21.getObject(var20, var18), var6.object1));
                                          }
                                          break label253;
                                       case 10:
                                          if (var15 != 2) {
                                             break label254;
                                          }

                                          var8 = ArrayDecoders.decodeBytes(var2, var14, var6);
                                          var21.putObject(var20, var18, var6.object1);
                                          break;
                                       case 12:
                                          if (var15 != 0) {
                                             break label254;
                                          }

                                          var8 = ArrayDecoders.decodeVarint32(var2, var14, var6);
                                          var12 = var6.int1;
                                          Internal.EnumVerifier var27 = this.getEnumFieldVerifier(var7);
                                          if (var27 != null && !var27.isInRange(var12)) {
                                             getMutableUnknownFields(var1).storeField(var3, (long)var12);
                                             break label284;
                                          }

                                          var21.putInt(var20, var18, var12);
                                          break;
                                       case 15:
                                          if (var15 != 0) {
                                             break label254;
                                          }

                                          var8 = ArrayDecoders.decodeVarint32(var2, var14, var6);
                                          var12 = CodedInputStream.decodeZigZag32(var6.int1);
                                          var20 = var1;
                                          var21.putInt(var1, var18, var12);
                                          break;
                                       case 16:
                                          if (var15 != 0) {
                                             break label254;
                                          }

                                          var8 = ArrayDecoders.decodeVarint64(var2, var14, var6);
                                          var21.putLong(var1, var18, CodedInputStream.decodeZigZag64(var6.long1));
                                          var11 |= var13;
                                          var20 = var1;
                                          break label284;
                                       case 17:
                                          if (var15 == 3) {
                                             var12 = ArrayDecoders.decodeGroupField(this.getMessageFieldSchema(var7), var2, var14, var4, var10 << 3 | 4, var6);
                                             if ((var11 & var13) == 0) {
                                                var21.putObject(var20, var18, var6.object1);
                                             } else {
                                                var21.putObject(var20, var18, Internal.mergeMessage(var21.getObject(var20, var18), var6.object1));
                                             }

                                             var14 = var11 | var13;
                                             var11 = var5;
                                             var8 = var3;
                                             var3 = var12;
                                             var12 = var10;
                                             var13 = var7;
                                             var7 = var8;
                                             var8 = var14;
                                             continue;
                                          }
                                       default:
                                          break label254;
                                    }

                                    var11 |= var13;
                                 }

                                 var12 = var8;
                                 var8 = var11;
                                 break label287;
                              } else if (var16 != 27) {
                                 label214: {
                                    if (var16 <= 49) {
                                       var12 = this.parseRepeatedField(var1, var2, var14, var4, var3, var10, var15, var7, (long)var12, var16, var18, var6);
                                       var11 = var12;
                                       if (var12 != var14) {
                                          var11 = var12;
                                          break label286;
                                       }
                                    } else if (var16 == 50) {
                                       if (var15 != 2) {
                                          break label214;
                                       }

                                       var12 = this.parseMapField(var1, var2, var14, var4, var7, var18, var6);
                                       var11 = var12;
                                       if (var12 != var14) {
                                          var11 = var12;
                                          break label286;
                                       }
                                    } else {
                                       var12 = this.parseOneofField(var1, var2, var14, var4, var3, var10, var15, var12, var16, var18, var7, var6);
                                       var11 = var12;
                                       if (var12 != var14) {
                                          var11 = var12;
                                          break label286;
                                       }
                                    }

                                    var12 = var11;
                                    break label294;
                                 }
                              } else if (var15 == 2) {
                                 Internal.ProtobufList var23 = (Internal.ProtobufList)var21.getObject(var20, var18);
                                 Internal.ProtobufList var22 = var23;
                                 if (!var23.isModifiable()) {
                                    var11 = var23.size();
                                    if (var11 == 0) {
                                       var11 = 10;
                                    } else {
                                       var11 *= 2;
                                    }

                                    var22 = var23.mutableCopyWithCapacity(var11);
                                    var21.putObject(var20, var18, var22);
                                 }

                                 Schema var26 = this.getMessageFieldSchema(var7);
                                 var12 = ArrayDecoders.decodeMessageList(var26, var3, var2, var14, var4, var22, var6);
                                 var20 = var1;
                                 break label287;
                              }

                              var12 = var14;
                              break label294;
                           }

                           var11 = var3;
                           var3 = var12;
                           var12 = var10;
                           var13 = var7;
                           var7 = var11;
                           var11 = var5;
                           continue;
                        }

                        var11 = var7;
                        var7 = var5;
                        break label278;
                     }

                     var15 = var3;
                     var11 |= var13;
                     var3 = var8;
                     var12 = var10;
                     var13 = var7;
                     var7 = var15;
                     var8 = var11;
                     var11 = var5;
                     continue;
                  }

                  var12 = var14;
                  var8 = var11;
                  var11 = var7;
                  var7 = var5;
               }
            }

            var13 = var3;
            if (var3 == var7 && var7 != 0) {
               var3 = var12;
               var5 = var13;
               var10 = var7;
               break;
            }

            if (this.hasExtensions && var6.extensionRegistry != ExtensionRegistryLite.getEmptyRegistry()) {
               var3 = ArrayDecoders.decodeExtensionOrUnknownField(var3, var2, var12, var4, var1, this.defaultInstance, this.unknownFieldSchema, var6);
            } else {
               var3 = ArrayDecoders.decodeUnknownField(var3, var2, var12, var4, getMutableUnknownFields(var1), var6);
            }

            var20 = var1;
            var14 = var13;
            var13 = var11;
            var11 = var7;
            var12 = var10;
            var7 = var14;
            continue;
         }

         var20 = var1;
         var12 = var10;
         var10 = var3;
         var3 = var11;
         var13 = var7;
         var7 = var10;
         var11 = var5;
      }

      MessageSchema var25 = this;
      if (var9 != 1048575) {
         var21.putInt(var1, (long)var9, var8);
      }

      UnknownFieldSetLite var24 = null;

      for(var7 = this.checkInitializedCount; var7 < var25.repeatedFieldOffsetStart; ++var7) {
         var24 = (UnknownFieldSetLite)var25.filterMapUnknownEnumValues(var1, var25.intArray[var7], var24, var25.unknownFieldSchema);
      }

      if (var24 != null) {
         var25.unknownFieldSchema.setBuilderToMessage(var1, var24);
      }

      if (var10 == 0) {
         if (var3 != var4) {
            throw InvalidProtocolBufferException.parseFailure();
         }
      } else if (var3 > var4 || var5 != var10) {
         throw InvalidProtocolBufferException.parseFailure();
      }

      return var3;
   }

   public void writeTo(T var1, Writer var2) throws IOException {
      if (var2.fieldOrder() == Writer.FieldOrder.DESCENDING) {
         this.writeFieldsInDescendingOrder(var1, var2);
      } else if (this.proto3) {
         this.writeFieldsInAscendingOrderProto3(var1, var2);
      } else {
         this.writeFieldsInAscendingOrderProto2(var1, var2);
      }

   }
}
