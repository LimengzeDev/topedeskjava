package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

final class ExtensionSchemaLite extends ExtensionSchema<GeneratedMessageLite.ExtensionDescriptor> {
   int extensionNumber(Map.Entry<?, ?> var1) {
      return ((GeneratedMessageLite.ExtensionDescriptor)var1.getKey()).getNumber();
   }

   Object findExtensionByNumber(ExtensionRegistryLite var1, MessageLite var2, int var3) {
      return var1.findLiteExtensionByNumber(var2, var3);
   }

   FieldSet<GeneratedMessageLite.ExtensionDescriptor> getExtensions(Object var1) {
      return ((GeneratedMessageLite.ExtendableMessage)var1).extensions;
   }

   FieldSet<GeneratedMessageLite.ExtensionDescriptor> getMutableExtensions(Object var1) {
      return ((GeneratedMessageLite.ExtendableMessage)var1).ensureExtensionsAreMutable();
   }

   boolean hasExtensions(MessageLite var1) {
      return var1 instanceof GeneratedMessageLite.ExtendableMessage;
   }

   void makeImmutable(Object var1) {
      this.getExtensions(var1).makeImmutable();
   }

   <UT, UB> UB parseExtension(Reader var1, Object var2, ExtensionRegistryLite var3, FieldSet<GeneratedMessageLite.ExtensionDescriptor> var4, UB var5, UnknownFieldSchema<UT, UB> var6) throws IOException {
      GeneratedMessageLite.GeneratedExtension var9 = (GeneratedMessageLite.GeneratedExtension)var2;
      int var7 = var9.getNumber();
      if (var9.descriptor.isRepeated() && var9.descriptor.isPacked()) {
         ArrayList var12;
         ArrayList var13;
         switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var9.getLiteType().ordinal()]) {
            case 1:
               var12 = new ArrayList();
               var1.readDoubleList(var12);
               var13 = var12;
               break;
            case 2:
               var12 = new ArrayList();
               var1.readFloatList(var12);
               var13 = var12;
               break;
            case 3:
               var12 = new ArrayList();
               var1.readInt64List(var12);
               var13 = var12;
               break;
            case 4:
               var12 = new ArrayList();
               var1.readUInt64List(var12);
               var13 = var12;
               break;
            case 5:
               var12 = new ArrayList();
               var1.readInt32List(var12);
               var13 = var12;
               break;
            case 6:
               var12 = new ArrayList();
               var1.readFixed64List(var12);
               var13 = var12;
               break;
            case 7:
               var12 = new ArrayList();
               var1.readFixed32List(var12);
               var13 = var12;
               break;
            case 8:
               var12 = new ArrayList();
               var1.readBoolList(var12);
               var13 = var12;
               break;
            case 9:
               var12 = new ArrayList();
               var1.readUInt32List(var12);
               var13 = var12;
               break;
            case 10:
               var12 = new ArrayList();
               var1.readSFixed32List(var12);
               var13 = var12;
               break;
            case 11:
               var12 = new ArrayList();
               var1.readSFixed64List(var12);
               var13 = var12;
               break;
            case 12:
               var12 = new ArrayList();
               var1.readSInt32List(var12);
               var13 = var12;
               break;
            case 13:
               var12 = new ArrayList();
               var1.readSInt64List(var12);
               var13 = var12;
               break;
            case 14:
               var12 = new ArrayList();
               var1.readEnumList(var12);
               var5 = SchemaUtil.filterUnknownEnumList(var7, var12, (Internal.EnumLiteMap)var9.descriptor.getEnumType(), var5, var6);
               var13 = var12;
               break;
            default:
               StringBuilder var14 = new StringBuilder();
               var14.append("Type cannot be packed: ");
               var14.append(var9.descriptor.getLiteType());
               throw new IllegalStateException(var14.toString());
         }

         var4.setField(var9.descriptor, var13);
      } else {
         var2 = null;
         Object var10;
         if (var9.getLiteType() == WireFormat.FieldType.ENUM) {
            int var8 = var1.readInt32();
            if (var9.descriptor.getEnumType().findValueByNumber(var8) == null) {
               return SchemaUtil.storeUnknownEnum(var7, var8, var5, var6);
            }

            var10 = var8;
         } else {
            switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var9.getLiteType().ordinal()]) {
               case 1:
                  var10 = var1.readDouble();
                  break;
               case 2:
                  var10 = var1.readFloat();
                  break;
               case 3:
                  var10 = var1.readInt64();
                  break;
               case 4:
                  var10 = var1.readUInt64();
                  break;
               case 5:
                  var10 = var1.readInt32();
                  break;
               case 6:
                  var10 = var1.readFixed64();
                  break;
               case 7:
                  var10 = var1.readFixed32();
                  break;
               case 8:
                  var10 = var1.readBool();
                  break;
               case 9:
                  var10 = var1.readUInt32();
                  break;
               case 10:
                  var10 = var1.readSFixed32();
                  break;
               case 11:
                  var10 = var1.readSFixed64();
                  break;
               case 12:
                  var10 = var1.readSInt32();
                  break;
               case 13:
                  var10 = var1.readSInt64();
                  break;
               case 14:
                  throw new IllegalStateException("Shouldn't reach here.");
               case 15:
                  var10 = var1.readBytes();
                  break;
               case 16:
                  var10 = var1.readString();
                  break;
               case 17:
                  var10 = var1.readGroup(var9.getMessageDefaultInstance().getClass(), var3);
                  break;
               case 18:
                  var10 = var1.readMessage(var9.getMessageDefaultInstance().getClass(), var3);
                  break;
               default:
                  var10 = var2;
            }
         }

         if (var9.isRepeated()) {
            var4.addRepeatedField(var9.descriptor, var10);
         } else {
            var7 = null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var9.getLiteType().ordinal()];
            if (var7 != 17 && var7 != 18) {
               var2 = var10;
            } else {
               Object var11 = var4.getField(var9.descriptor);
               var2 = var10;
               if (var11 != null) {
                  var2 = Internal.mergeMessage(var11, var10);
               }
            }

            var4.setField(var9.descriptor, var2);
         }
      }

      return var5;
   }

   void parseLengthPrefixedMessageSetItem(Reader var1, Object var2, ExtensionRegistryLite var3, FieldSet<GeneratedMessageLite.ExtensionDescriptor> var4) throws IOException {
      GeneratedMessageLite.GeneratedExtension var6 = (GeneratedMessageLite.GeneratedExtension)var2;
      Object var5 = var1.readMessage(var6.getMessageDefaultInstance().getClass(), var3);
      var4.setField(var6.descriptor, var5);
   }

   void parseMessageSetItem(ByteString var1, Object var2, ExtensionRegistryLite var3, FieldSet<GeneratedMessageLite.ExtensionDescriptor> var4) throws IOException {
      GeneratedMessageLite.GeneratedExtension var5 = (GeneratedMessageLite.GeneratedExtension)var2;
      MessageLite var7 = var5.getMessageDefaultInstance().newBuilderForType().buildPartial();
      BinaryReader var6 = BinaryReader.newInstance(ByteBuffer.wrap(var1.toByteArray()), true);
      Protobuf.getInstance().mergeFrom(var7, var6, var3);
      var4.setField(var5.descriptor, var7);
      if (var6.getFieldNumber() != Integer.MAX_VALUE) {
         throw InvalidProtocolBufferException.invalidEndTag();
      }
   }

   void serializeExtension(Writer var1, Map.Entry<?, ?> var2) throws IOException {
      GeneratedMessageLite.ExtensionDescriptor var3 = (GeneratedMessageLite.ExtensionDescriptor)var2.getKey();
      if (var3.isRepeated()) {
         List var4;
         switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var3.getLiteType().ordinal()]) {
            case 1:
               SchemaUtil.writeDoubleList(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 2:
               SchemaUtil.writeFloatList(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 3:
               SchemaUtil.writeInt64List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 4:
               SchemaUtil.writeUInt64List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 5:
               SchemaUtil.writeInt32List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 6:
               SchemaUtil.writeFixed64List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 7:
               SchemaUtil.writeFixed32List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 8:
               SchemaUtil.writeBoolList(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 9:
               SchemaUtil.writeUInt32List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 10:
               SchemaUtil.writeSFixed32List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 11:
               SchemaUtil.writeSFixed64List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 12:
               SchemaUtil.writeSInt32List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 13:
               SchemaUtil.writeSInt64List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 14:
               SchemaUtil.writeInt32List(var3.getNumber(), (List)var2.getValue(), var1, var3.isPacked());
               break;
            case 15:
               SchemaUtil.writeBytesList(var3.getNumber(), (List)var2.getValue(), var1);
               break;
            case 16:
               SchemaUtil.writeStringList(var3.getNumber(), (List)var2.getValue(), var1);
               break;
            case 17:
               var4 = (List)var2.getValue();
               if (var4 != null && !var4.isEmpty()) {
                  SchemaUtil.writeGroupList(var3.getNumber(), (List)var2.getValue(), var1, Protobuf.getInstance().schemaFor(var4.get(0).getClass()));
               }
               break;
            case 18:
               var4 = (List)var2.getValue();
               if (var4 != null && !var4.isEmpty()) {
                  SchemaUtil.writeMessageList(var3.getNumber(), (List)var2.getValue(), var1, Protobuf.getInstance().schemaFor(var4.get(0).getClass()));
               }
         }
      } else {
         switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var3.getLiteType().ordinal()]) {
            case 1:
               var1.writeDouble(var3.getNumber(), (Double)var2.getValue());
               break;
            case 2:
               var1.writeFloat(var3.getNumber(), (Float)var2.getValue());
               break;
            case 3:
               var1.writeInt64(var3.getNumber(), (Long)var2.getValue());
               break;
            case 4:
               var1.writeUInt64(var3.getNumber(), (Long)var2.getValue());
               break;
            case 5:
               var1.writeInt32(var3.getNumber(), (Integer)var2.getValue());
               break;
            case 6:
               var1.writeFixed64(var3.getNumber(), (Long)var2.getValue());
               break;
            case 7:
               var1.writeFixed32(var3.getNumber(), (Integer)var2.getValue());
               break;
            case 8:
               var1.writeBool(var3.getNumber(), (Boolean)var2.getValue());
               break;
            case 9:
               var1.writeUInt32(var3.getNumber(), (Integer)var2.getValue());
               break;
            case 10:
               var1.writeSFixed32(var3.getNumber(), (Integer)var2.getValue());
               break;
            case 11:
               var1.writeSFixed64(var3.getNumber(), (Long)var2.getValue());
               break;
            case 12:
               var1.writeSInt32(var3.getNumber(), (Integer)var2.getValue());
               break;
            case 13:
               var1.writeSInt64(var3.getNumber(), (Long)var2.getValue());
               break;
            case 14:
               var1.writeInt32(var3.getNumber(), (Integer)var2.getValue());
               break;
            case 15:
               var1.writeBytes(var3.getNumber(), (ByteString)var2.getValue());
               break;
            case 16:
               var1.writeString(var3.getNumber(), (String)var2.getValue());
               break;
            case 17:
               var1.writeGroup(var3.getNumber(), var2.getValue(), Protobuf.getInstance().schemaFor(var2.getValue().getClass()));
               break;
            case 18:
               var1.writeMessage(var3.getNumber(), var2.getValue(), Protobuf.getInstance().schemaFor(var2.getValue().getClass()));
         }
      }

   }

   void setExtensions(Object var1, FieldSet<GeneratedMessageLite.ExtensionDescriptor> var2) {
      ((GeneratedMessageLite.ExtendableMessage)var1).extensions = var2;
   }
}
