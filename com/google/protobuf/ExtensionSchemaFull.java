package com.google.protobuf;

import java.io.IOException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

final class ExtensionSchemaFull extends ExtensionSchema<Descriptors.FieldDescriptor> {
   private static final long EXTENSION_FIELD_OFFSET = getExtensionsFieldOffset();

   private static <T> long getExtensionsFieldOffset() {
      try {
         long var0 = UnsafeUtil.objectFieldOffset(GeneratedMessageV3.ExtendableMessage.class.getDeclaredField("extensions"));
         return var0;
      } finally {
         throw new IllegalStateException("Unable to lookup extension field offset");
      }
   }

   int extensionNumber(Map.Entry<?, ?> var1) {
      return ((Descriptors.FieldDescriptor)var1.getKey()).getNumber();
   }

   Object findExtensionByNumber(ExtensionRegistryLite var1, MessageLite var2, int var3) {
      return ((ExtensionRegistry)var1).findExtensionByNumber(((Message)var2).getDescriptorForType(), var3);
   }

   public FieldSet<Descriptors.FieldDescriptor> getExtensions(Object var1) {
      return (FieldSet)UnsafeUtil.getObject(var1, EXTENSION_FIELD_OFFSET);
   }

   FieldSet<Descriptors.FieldDescriptor> getMutableExtensions(Object var1) {
      FieldSet var3 = this.getExtensions(var1);
      FieldSet var2 = var3;
      if (var3.isImmutable()) {
         var2 = var3.clone();
         this.setExtensions(var1, var2);
      }

      return var2;
   }

   boolean hasExtensions(MessageLite var1) {
      return var1 instanceof GeneratedMessageV3.ExtendableMessage;
   }

   void makeImmutable(Object var1) {
      this.getExtensions(var1).makeImmutable();
   }

   <UT, UB> UB parseExtension(Reader var1, Object var2, ExtensionRegistryLite var3, FieldSet<Descriptors.FieldDescriptor> var4, UB var5, UnknownFieldSchema<UT, UB> var6) throws IOException {
      ExtensionRegistry.ExtensionInfo var9 = (ExtensionRegistry.ExtensionInfo)var2;
      int var7 = var9.descriptor.getNumber();
      int var8;
      Object var11;
      Descriptors.EnumValueDescriptor var12;
      if (var9.descriptor.isRepeated() && var9.descriptor.isPacked()) {
         ArrayList var15;
         label84: {
            ArrayList var16;
            switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var9.descriptor.getLiteType().ordinal()]) {
               case 1:
                  var15 = new ArrayList();
                  var1.readDoubleList(var15);
                  var16 = var15;
                  break;
               case 2:
                  var15 = new ArrayList();
                  var1.readFloatList(var15);
                  var16 = var15;
                  break;
               case 3:
                  var15 = new ArrayList();
                  var1.readInt64List(var15);
                  var16 = var15;
                  break;
               case 4:
                  var15 = new ArrayList();
                  var1.readUInt64List(var15);
                  var16 = var15;
                  break;
               case 5:
                  var15 = new ArrayList();
                  var1.readInt32List(var15);
                  var16 = var15;
                  break;
               case 6:
                  var15 = new ArrayList();
                  var1.readFixed64List(var15);
                  var16 = var15;
                  break;
               case 7:
                  var15 = new ArrayList();
                  var1.readFixed32List(var15);
                  var16 = var15;
                  break;
               case 8:
                  var15 = new ArrayList();
                  var1.readBoolList(var15);
                  var16 = var15;
                  break;
               case 9:
                  var15 = new ArrayList();
                  var1.readUInt32List(var15);
                  var16 = var15;
                  break;
               case 10:
                  var15 = new ArrayList();
                  var1.readSFixed32List(var15);
                  var16 = var15;
                  break;
               case 11:
                  var15 = new ArrayList();
                  var1.readSFixed64List(var15);
                  var16 = var15;
                  break;
               case 12:
                  var15 = new ArrayList();
                  var1.readSInt32List(var15);
                  var16 = var15;
                  break;
               case 13:
                  var15 = new ArrayList();
                  var1.readSInt64List(var15);
                  var16 = var15;
                  break;
               case 14:
                  var15 = new ArrayList();
                  var1.readEnumList(var15);
                  ArrayList var14 = new ArrayList();
                  Iterator var10 = var15.iterator();
                  var11 = var5;

                  while(true) {
                     var15 = var14;
                     var5 = var11;
                     if (!var10.hasNext()) {
                        break label84;
                     }

                     var8 = (Integer)var10.next();
                     var12 = var9.descriptor.getEnumType().findValueByNumber(var8);
                     if (var12 != null) {
                        var14.add(var12);
                     } else {
                        var11 = SchemaUtil.storeUnknownEnum(var7, var8, var11, var6);
                     }
                  }
               default:
                  StringBuilder var17 = new StringBuilder();
                  var17.append("Type cannot be packed: ");
                  var17.append(var9.descriptor.getLiteType());
                  throw new IllegalStateException(var17.toString());
            }

            var15 = var16;
         }

         var4.setField(var9.descriptor, var15);
      } else {
         var2 = null;
         if (var9.descriptor.getLiteType() == WireFormat.FieldType.ENUM) {
            var8 = var1.readInt32();
            var12 = var9.descriptor.getEnumType().findValueByNumber(var8);
            var11 = var12;
            if (var12 == null) {
               return SchemaUtil.storeUnknownEnum(var7, var8, var5, var6);
            }
         } else {
            switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var9.descriptor.getLiteType().ordinal()]) {
               case 1:
                  var11 = var1.readDouble();
                  break;
               case 2:
                  var11 = var1.readFloat();
                  break;
               case 3:
                  var11 = var1.readInt64();
                  break;
               case 4:
                  var11 = var1.readUInt64();
                  break;
               case 5:
                  var11 = var1.readInt32();
                  break;
               case 6:
                  var11 = var1.readFixed64();
                  break;
               case 7:
                  var11 = var1.readFixed32();
                  break;
               case 8:
                  var11 = var1.readBool();
                  break;
               case 9:
                  var11 = var1.readUInt32();
                  break;
               case 10:
                  var11 = var1.readSFixed32();
                  break;
               case 11:
                  var11 = var1.readSFixed64();
                  break;
               case 12:
                  var11 = var1.readSInt32();
                  break;
               case 13:
                  var11 = var1.readSInt64();
                  break;
               case 14:
                  throw new IllegalStateException("Shouldn't reach here.");
               case 15:
                  var11 = var1.readBytes();
                  break;
               case 16:
                  var11 = var1.readString();
                  break;
               case 17:
                  var11 = var1.readGroup(var9.defaultInstance.getClass(), var3);
                  break;
               case 18:
                  var11 = var1.readMessage(var9.defaultInstance.getClass(), var3);
                  break;
               default:
                  var11 = var2;
            }
         }

         if (var9.descriptor.isRepeated()) {
            var4.addRepeatedField(var9.descriptor, var11);
         } else {
            var7 = null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var9.descriptor.getLiteType().ordinal()];
            if (var7 != 17 && var7 != 18) {
               var2 = var11;
            } else {
               Object var13 = var4.getField(var9.descriptor);
               var2 = var11;
               if (var13 != null) {
                  var2 = Internal.mergeMessage(var13, var11);
               }
            }

            var4.setField(var9.descriptor, var2);
         }
      }

      return var5;
   }

   void parseLengthPrefixedMessageSetItem(Reader var1, Object var2, ExtensionRegistryLite var3, FieldSet<Descriptors.FieldDescriptor> var4) throws IOException {
      ExtensionRegistry.ExtensionInfo var6 = (ExtensionRegistry.ExtensionInfo)var2;
      if (ExtensionRegistryLite.isEagerlyParseMessageSets()) {
         Object var5 = var1.readMessage(var6.defaultInstance.getClass(), var3);
         var4.setField(var6.descriptor, var5);
      } else {
         var4.setField(var6.descriptor, new LazyField(var6.defaultInstance, var3, var1.readBytes()));
      }

   }

   void parseMessageSetItem(ByteString var1, Object var2, ExtensionRegistryLite var3, FieldSet<Descriptors.FieldDescriptor> var4) throws IOException {
      ExtensionRegistry.ExtensionInfo var5 = (ExtensionRegistry.ExtensionInfo)var2;
      Message var7 = var5.defaultInstance.newBuilderForType().buildPartial();
      if (ExtensionRegistryLite.isEagerlyParseMessageSets()) {
         BinaryReader var6 = BinaryReader.newInstance(ByteBuffer.wrap(var1.toByteArray()), true);
         Protobuf.getInstance().mergeFrom(var7, var6, var3);
         var4.setField(var5.descriptor, var7);
         if (var6.getFieldNumber() != Integer.MAX_VALUE) {
            throw InvalidProtocolBufferException.invalidEndTag();
         }
      } else {
         var4.setField(var5.descriptor, new LazyField(var5.defaultInstance, var3, var1));
      }

   }

   void serializeExtension(Writer var1, Map.Entry<?, ?> var2) throws IOException {
      Descriptors.FieldDescriptor var3 = (Descriptors.FieldDescriptor)var2.getKey();
      if (var3.isRepeated()) {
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
               List var4 = (List)var2.getValue();
               ArrayList var5 = new ArrayList();
               Iterator var6 = var4.iterator();

               while(var6.hasNext()) {
                  var5.add(((Descriptors.EnumValueDescriptor)var6.next()).getNumber());
               }

               SchemaUtil.writeInt32List(var3.getNumber(), var5, var1, var3.isPacked());
               break;
            case 15:
               SchemaUtil.writeBytesList(var3.getNumber(), (List)var2.getValue(), var1);
               break;
            case 16:
               SchemaUtil.writeStringList(var3.getNumber(), (List)var2.getValue(), var1);
               break;
            case 17:
               SchemaUtil.writeGroupList(var3.getNumber(), (List)var2.getValue(), var1);
               break;
            case 18:
               SchemaUtil.writeMessageList(var3.getNumber(), (List)var2.getValue(), var1);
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
               var1.writeInt32(var3.getNumber(), ((Descriptors.EnumValueDescriptor)var2.getValue()).getNumber());
               break;
            case 15:
               var1.writeBytes(var3.getNumber(), (ByteString)var2.getValue());
               break;
            case 16:
               var1.writeString(var3.getNumber(), (String)var2.getValue());
               break;
            case 17:
               var1.writeGroup(var3.getNumber(), var2.getValue());
               break;
            case 18:
               var1.writeMessage(var3.getNumber(), var2.getValue());
         }
      }

   }

   void setExtensions(Object var1, FieldSet<Descriptors.FieldDescriptor> var2) {
      UnsafeUtil.putObject((Object)var1, EXTENSION_FIELD_OFFSET, var2);
   }
}
