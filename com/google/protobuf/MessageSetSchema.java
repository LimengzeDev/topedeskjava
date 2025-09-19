package com.google.protobuf;

import java.io.IOException;
import java.util.Iterator;
import java.util.Map;

final class MessageSetSchema<T> implements Schema<T> {
   private final MessageLite defaultInstance;
   private final ExtensionSchema<?> extensionSchema;
   private final boolean hasExtensions;
   private final UnknownFieldSchema<?, ?> unknownFieldSchema;

   private MessageSetSchema(UnknownFieldSchema<?, ?> var1, ExtensionSchema<?> var2, MessageLite var3) {
      this.unknownFieldSchema = var1;
      this.hasExtensions = var2.hasExtensions(var3);
      this.extensionSchema = var2;
      this.defaultInstance = var3;
   }

   private <UT, UB> int getUnknownFieldsSerializedSize(UnknownFieldSchema<UT, UB> var1, T var2) {
      return var1.getSerializedSizeAsMessageSet(var1.getFromMessage(var2));
   }

   private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> void mergeFromHelper(UnknownFieldSchema<UT, UB> var1, ExtensionSchema<ET> var2, T var3, Reader var4, ExtensionRegistryLite var5) throws IOException {
      Object var8 = var1.getBuilderFromMessage(var3);
      FieldSet var9 = var2.getMutableExtensions(var3);

      boolean var7;
      do {
         Throwable var10000;
         label94: {
            int var6;
            boolean var10001;
            try {
               var6 = var4.getFieldNumber();
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label94;
            }

            if (var6 == Integer.MAX_VALUE) {
               var1.setBuilderToMessage(var3, var8);
               return;
            }

            label83:
            try {
               var7 = this.parseMessageSetItemOrUnknownField(var4, var5, var2, var9, var1, var8);
               continue;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label83;
            }
         }

         Throwable var16 = var10000;
         var1.setBuilderToMessage(var3, var8);
         throw var16;
      } while(var7);

      var1.setBuilderToMessage(var3, var8);
   }

   static <T> MessageSetSchema<T> newSchema(UnknownFieldSchema<?, ?> var0, ExtensionSchema<?> var1, MessageLite var2) {
      return new MessageSetSchema(var0, var1, var2);
   }

   private <UT, UB, ET extends FieldSet.FieldDescriptorLite<ET>> boolean parseMessageSetItemOrUnknownField(Reader var1, ExtensionRegistryLite var2, ExtensionSchema<ET> var3, FieldSet<ET> var4, UnknownFieldSchema<UT, UB> var5, UB var6) throws IOException {
      int var7 = var1.getTag();
      if (var7 != WireFormat.MESSAGE_SET_ITEM_TAG) {
         if (WireFormat.getTagWireType(var7) == 2) {
            Object var11 = var3.findExtensionByNumber(var2, this.defaultInstance, WireFormat.getTagFieldNumber(var7));
            if (var11 != null) {
               var3.parseLengthPrefixedMessageSetItem(var1, var11, var2, var4);
               return true;
            } else {
               return var5.mergeOneFieldFrom(var6, var1);
            }
         } else {
            return var1.skipField();
         }
      } else {
         var7 = 0;
         Object var10 = null;
         ByteString var9 = null;

         while(var1.getFieldNumber() != Integer.MAX_VALUE) {
            int var8 = var1.getTag();
            if (var8 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
               var7 = var1.readUInt32();
               var10 = var3.findExtensionByNumber(var2, this.defaultInstance, var7);
            } else if (var8 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
               if (var10 != null) {
                  var3.parseLengthPrefixedMessageSetItem(var1, var10, var2, var4);
               } else {
                  var9 = var1.readBytes();
               }
            } else if (!var1.skipField()) {
               break;
            }
         }

         if (var1.getTag() == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
            if (var9 != null) {
               if (var10 != null) {
                  var3.parseMessageSetItem(var9, var10, var2, var4);
               } else {
                  var5.addLengthDelimited(var6, var7, var9);
               }
            }

            return true;
         } else {
            throw InvalidProtocolBufferException.invalidEndTag();
         }
      }
   }

   private <UT, UB> void writeUnknownFieldsHelper(UnknownFieldSchema<UT, UB> var1, T var2, Writer var3) throws IOException {
      var1.writeAsMessageSetTo(var1.getFromMessage(var2), var3);
   }

   public boolean equals(T var1, T var2) {
      if (!this.unknownFieldSchema.getFromMessage(var1).equals(this.unknownFieldSchema.getFromMessage(var2))) {
         return false;
      } else {
         return this.hasExtensions ? this.extensionSchema.getExtensions(var1).equals(this.extensionSchema.getExtensions(var2)) : true;
      }
   }

   public int getSerializedSize(T var1) {
      int var3 = this.getUnknownFieldsSerializedSize(this.unknownFieldSchema, var1) + 0;
      int var2 = var3;
      if (this.hasExtensions) {
         var2 = var3 + this.extensionSchema.getExtensions(var1).getMessageSetSerializedSize();
      }

      return var2;
   }

   public int hashCode(T var1) {
      int var3 = this.unknownFieldSchema.getFromMessage(var1).hashCode();
      int var2 = var3;
      if (this.hasExtensions) {
         var2 = var3 * 53 + this.extensionSchema.getExtensions(var1).hashCode();
      }

      return var2;
   }

   public final boolean isInitialized(T var1) {
      return this.extensionSchema.getExtensions(var1).isInitialized();
   }

   public void makeImmutable(T var1) {
      this.unknownFieldSchema.makeImmutable(var1);
      this.extensionSchema.makeImmutable(var1);
   }

   public void mergeFrom(T var1, Reader var2, ExtensionRegistryLite var3) throws IOException {
      this.mergeFromHelper(this.unknownFieldSchema, this.extensionSchema, var1, var2, var3);
   }

   public void mergeFrom(T var1, T var2) {
      SchemaUtil.mergeUnknownFields(this.unknownFieldSchema, var1, var2);
      if (this.hasExtensions) {
         SchemaUtil.mergeExtensions(this.extensionSchema, var1, var2);
      }

   }

   public void mergeFrom(T var1, byte[] var2, int var3, int var4, ArrayDecoders.Registers var5) throws IOException {
      GeneratedMessageLite var12 = (GeneratedMessageLite)var1;
      UnknownFieldSetLite var11 = var12.unknownFields;
      UnknownFieldSetLite var10 = var11;
      if (var11 == UnknownFieldSetLite.getDefaultInstance()) {
         var10 = UnknownFieldSetLite.newInstance();
         var12.unknownFields = var10;
      }

      FieldSet var15 = ((GeneratedMessageLite.ExtendableMessage)var1).ensureExtensionsAreMutable();
      GeneratedMessageLite.GeneratedExtension var13 = null;

      while(true) {
         while(var3 < var4) {
            var3 = ArrayDecoders.decodeVarint32(var2, var3, var5);
            int var6 = var5.int1;
            if (var6 != WireFormat.MESSAGE_SET_ITEM_TAG) {
               if (WireFormat.getTagWireType(var6) == 2) {
                  var13 = (GeneratedMessageLite.GeneratedExtension)this.extensionSchema.findExtensionByNumber(var5.extensionRegistry, this.defaultInstance, WireFormat.getTagFieldNumber(var6));
                  if (var13 != null) {
                     var3 = ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor(var13.getMessageDefaultInstance().getClass()), var2, var3, var4, var5);
                     var15.setField(var13.descriptor, var5.object1);
                  } else {
                     var3 = ArrayDecoders.decodeUnknownField(var6, var2, var3, var4, var10, var5);
                  }
               } else {
                  var3 = ArrayDecoders.skipField(var6, var2, var3, var4, var5);
               }
            } else {
               int var7 = 0;
               ByteString var14 = null;

               while(true) {
                  var6 = var3;
                  if (var3 >= var4) {
                     break;
                  }

                  var6 = ArrayDecoders.decodeVarint32(var2, var3, var5);
                  int var9 = var5.int1;
                  int var8 = WireFormat.getTagFieldNumber(var9);
                  var3 = WireFormat.getTagWireType(var9);
                  if (var8 != 2) {
                     if (var8 == 3) {
                        if (var13 != null) {
                           var3 = ArrayDecoders.decodeMessageField(Protobuf.getInstance().schemaFor(var13.getMessageDefaultInstance().getClass()), var2, var6, var4, var5);
                           var15.setField(var13.descriptor, var5.object1);
                           continue;
                        }

                        if (var3 == 2) {
                           var3 = ArrayDecoders.decodeBytes(var2, var6, var5);
                           var14 = (ByteString)var5.object1;
                           continue;
                        }
                     }
                  } else if (var3 == 0) {
                     var3 = ArrayDecoders.decodeVarint32(var2, var6, var5);
                     var7 = var5.int1;
                     var13 = (GeneratedMessageLite.GeneratedExtension)this.extensionSchema.findExtensionByNumber(var5.extensionRegistry, this.defaultInstance, var7);
                     continue;
                  }

                  if (var9 == WireFormat.MESSAGE_SET_ITEM_END_TAG) {
                     break;
                  }

                  var3 = ArrayDecoders.skipField(var9, var2, var6, var4, var5);
               }

               if (var14 != null) {
                  var10.storeField(WireFormat.makeTag(var7, 2), var14);
               }

               var3 = var6;
            }
         }

         if (var3 == var4) {
            return;
         }

         throw InvalidProtocolBufferException.parseFailure();
      }
   }

   public T newInstance() {
      return this.defaultInstance.newBuilderForType().buildPartial();
   }

   public void writeTo(T var1, Writer var2) throws IOException {
      Iterator var5 = this.extensionSchema.getExtensions(var1).iterator();

      while(var5.hasNext()) {
         Map.Entry var3 = (Map.Entry)var5.next();
         FieldSet.FieldDescriptorLite var4 = (FieldSet.FieldDescriptorLite)var3.getKey();
         if (var4.getLiteJavaType() != WireFormat.JavaType.MESSAGE || var4.isRepeated() || var4.isPacked()) {
            throw new IllegalStateException("Found invalid MessageSet item.");
         }

         if (var3 instanceof LazyField.LazyEntry) {
            var2.writeMessageSetItem(var4.getNumber(), ((LazyField.LazyEntry)var3).getField().toByteString());
         } else {
            var2.writeMessageSetItem(var4.getNumber(), var3.getValue());
         }
      }

      this.writeUnknownFieldsHelper(this.unknownFieldSchema, var1, var2);
   }
}
