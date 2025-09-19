package com.google.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

class MessageReflection {
   static String delimitWithCommas(List<String> var0) {
      StringBuilder var1 = new StringBuilder();

      String var3;
      for(Iterator var2 = var0.iterator(); var2.hasNext(); var1.append(var3)) {
         var3 = (String)var2.next();
         if (var1.length() > 0) {
            var1.append(", ");
         }
      }

      return var1.toString();
   }

   private static void eagerlyMergeMessageSetExtension(CodedInputStream var0, ExtensionRegistry.ExtensionInfo var1, ExtensionRegistryLite var2, MergeTarget var3) throws IOException {
      Descriptors.FieldDescriptor var4 = var1.descriptor;
      var3.setField(var4, var3.parseMessage(var0, var2, var4, var1.defaultInstance));
   }

   static List<String> findMissingFields(MessageOrBuilder var0) {
      ArrayList var1 = new ArrayList();
      findMissingFields(var0, "", var1);
      return var1;
   }

   private static void findMissingFields(MessageOrBuilder var0, String var1, List<String> var2) {
      Iterator var6 = var0.getDescriptorForType().getFields().iterator();

      while(var6.hasNext()) {
         Descriptors.FieldDescriptor var4 = (Descriptors.FieldDescriptor)var6.next();
         if (var4.isRequired() && !var0.hasField(var4)) {
            StringBuilder var5 = new StringBuilder();
            var5.append(var1);
            var5.append(var4.getName());
            var2.add(var5.toString());
         }
      }

      Iterator var7 = var0.getAllFields().entrySet().iterator();

      while(true) {
         while(true) {
            Descriptors.FieldDescriptor var8;
            Object var10;
            do {
               if (!var7.hasNext()) {
                  return;
               }

               Map.Entry var9 = (Map.Entry)var7.next();
               var8 = (Descriptors.FieldDescriptor)var9.getKey();
               var10 = var9.getValue();
            } while(var8.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE);

            if (var8.isRepeated()) {
               int var3 = 0;

               for(var6 = ((List)var10).iterator(); var6.hasNext(); ++var3) {
                  findMissingFields((MessageOrBuilder)var6.next(), subMessagePrefix(var1, var8, var3), var2);
               }
            } else if (var0.hasField(var8)) {
               findMissingFields((MessageOrBuilder)var10, subMessagePrefix(var1, var8, -1), var2);
            }
         }
      }
   }

   static int getSerializedSize(Message var0, Map<Descriptors.FieldDescriptor, Object> var1) {
      boolean var4 = var0.getDescriptorForType().getOptions().getMessageSetWireFormat();
      Iterator var8 = var1.entrySet().iterator();

      int var2;
      int var3;
      for(var2 = 0; var8.hasNext(); var2 += var3) {
         Map.Entry var6 = (Map.Entry)var8.next();
         Descriptors.FieldDescriptor var5 = (Descriptors.FieldDescriptor)var6.getKey();
         Object var9 = var6.getValue();
         if (var4 && var5.isExtension() && var5.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && !var5.isRepeated()) {
            var3 = CodedOutputStream.computeMessageSetExtensionSize(var5.getNumber(), (Message)var9);
         } else {
            var3 = FieldSet.computeFieldSize(var5, var9);
         }
      }

      UnknownFieldSet var7 = var0.getUnknownFields();
      if (var4) {
         var3 = var7.getSerializedSizeAsMessageSet();
      } else {
         var3 = var7.getSerializedSize();
      }

      return var2 + var3;
   }

   static boolean isInitialized(MessageOrBuilder var0) {
      Iterator var2 = var0.getDescriptorForType().getFields().iterator();

      Descriptors.FieldDescriptor var1;
      while(var2.hasNext()) {
         var1 = (Descriptors.FieldDescriptor)var2.next();
         if (var1.isRequired() && !var0.hasField(var1)) {
            return false;
         }
      }

      Iterator var3 = var0.getAllFields().entrySet().iterator();

      while(true) {
         while(true) {
            Map.Entry var5;
            do {
               if (!var3.hasNext()) {
                  return true;
               }

               var5 = (Map.Entry)var3.next();
               var1 = (Descriptors.FieldDescriptor)var5.getKey();
            } while(var1.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE);

            if (var1.isRepeated()) {
               Iterator var4 = ((List)var5.getValue()).iterator();

               while(var4.hasNext()) {
                  if (!((Message)var4.next()).isInitialized()) {
                     return false;
                  }
               }
            } else if (!((Message)var5.getValue()).isInitialized()) {
               return false;
            }
         }
      }
   }

   static boolean mergeFieldFrom(CodedInputStream var0, UnknownFieldSet.Builder var1, ExtensionRegistryLite var2, Descriptors.Descriptor var3, MergeTarget var4, int var5) throws IOException {
      if (var3.getOptions().getMessageSetWireFormat() && var5 == WireFormat.MESSAGE_SET_ITEM_TAG) {
         mergeMessageSetExtensionFromCodedStream(var0, var1, var2, var3, var4);
         return true;
      } else {
         int var6;
         int var8;
         Descriptors.FieldDescriptor var15;
         Message var17;
         label104: {
            var6 = WireFormat.getTagWireType(var5);
            var8 = WireFormat.getTagFieldNumber(var5);
            boolean var9 = var3.isExtensionNumber(var8);
            Object var11 = null;
            if (var9) {
               if (var2 instanceof ExtensionRegistry) {
                  ExtensionRegistry.ExtensionInfo var10 = var4.findExtensionByNumber((ExtensionRegistry)var2, var3, var8);
                  if (var10 != null) {
                     var15 = var10.descriptor;
                     var17 = var10.defaultInstance;
                     if (var17 == null && var15.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                        StringBuilder var12 = new StringBuilder();
                        var12.append("Message-typed extension lacked default instance: ");
                        var12.append(var15.getFullName());
                        throw new IllegalStateException(var12.toString());
                     }
                     break label104;
                  }
               }
            } else if (var4.getContainerType() == MessageReflection.MergeTarget.ContainerType.MESSAGE) {
               var15 = var3.findFieldByNumber(var8);
               var17 = null;
               break label104;
            }

            var17 = null;
            var15 = (Descriptors.FieldDescriptor)var11;
         }

         boolean var7;
         boolean var16;
         label97: {
            var7 = false;
            if (var15 != null) {
               if (var6 == FieldSet.getWireFormatForFieldType(var15.getLiteType(), false)) {
                  var16 = false;
                  break label97;
               }

               if (var15.isPackable() && var6 == FieldSet.getWireFormatForFieldType(var15.getLiteType(), true)) {
                  var16 = true;
                  break label97;
               }
            }

            var16 = false;
            var7 = true;
         }

         if (var7) {
            return var1 != null ? var1.mergeFieldFrom(var5, var0) : var0.skipField(var5);
         } else {
            if (var16) {
               var6 = var0.pushLimit(var0.readRawVarint32());
               if (var15.getLiteType() == WireFormat.FieldType.ENUM) {
                  while(var0.getBytesUntilLimit() > 0) {
                     var5 = var0.readEnum();
                     if (var15.getFile().supportsUnknownEnumValue()) {
                        var4.addRepeatedField(var15, var15.getEnumType().findValueByNumberCreatingIfUnknown(var5));
                     } else {
                        Descriptors.EnumValueDescriptor var14 = var15.getEnumType().findValueByNumber(var5);
                        if (var14 == null) {
                           if (var1 != null) {
                              var1.mergeVarintField(var8, var5);
                           }
                        } else {
                           var4.addRepeatedField(var15, var14);
                        }
                     }
                  }
               } else {
                  while(var0.getBytesUntilLimit() > 0) {
                     var4.addRepeatedField(var15, WireFormat.readPrimitiveField(var0, var15.getLiteType(), var4.getUtf8Validation(var15)));
                  }
               }

               var0.popLimit(var6);
            } else {
               var5 = null.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$Type[var15.getType().ordinal()];
               Object var13;
               if (var5 != 1) {
                  if (var5 != 2) {
                     if (var5 != 3) {
                        var13 = WireFormat.readPrimitiveField(var0, var15.getLiteType(), var4.getUtf8Validation(var15));
                     } else {
                        var5 = var0.readEnum();
                        if (var15.getFile().supportsUnknownEnumValue()) {
                           var13 = var15.getEnumType().findValueByNumberCreatingIfUnknown(var5);
                        } else {
                           var13 = var15.getEnumType().findValueByNumber(var5);
                           if (var13 == null) {
                              if (var1 != null) {
                                 var1.mergeVarintField(var8, var5);
                              }

                              return true;
                           }
                        }
                     }
                  } else {
                     var13 = var4.parseMessage(var0, var2, var15, var17);
                  }
               } else {
                  var13 = var4.parseGroup(var0, var2, var15, var17);
               }

               if (var15.isRepeated()) {
                  var4.addRepeatedField(var15, var13);
               } else {
                  var4.setField(var15, var13);
               }
            }

            return true;
         }
      }
   }

   private static void mergeMessageSetExtensionFromBytes(ByteString var0, ExtensionRegistry.ExtensionInfo var1, ExtensionRegistryLite var2, MergeTarget var3) throws IOException {
      Descriptors.FieldDescriptor var4 = var1.descriptor;
      if (!var3.hasField(var4) && !ExtensionRegistryLite.isEagerlyParseMessageSets()) {
         var3.setField(var4, new LazyField(var1.defaultInstance, var2, var0));
      } else {
         var3.setField(var4, var3.parseMessageFromBytes(var0, var2, var4, var1.defaultInstance));
      }

   }

   private static void mergeMessageSetExtensionFromCodedStream(CodedInputStream var0, UnknownFieldSet.Builder var1, ExtensionRegistryLite var2, Descriptors.Descriptor var3, MergeTarget var4) throws IOException {
      int var5 = 0;
      ByteString var7 = null;
      ExtensionRegistry.ExtensionInfo var8 = null;

      while(true) {
         int var6 = var0.readTag();
         if (var6 == 0) {
            break;
         }

         if (var6 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
            var6 = var0.readUInt32();
            var5 = var6;
            if (var6 != 0) {
               var5 = var6;
               if (var2 instanceof ExtensionRegistry) {
                  var8 = var4.findExtensionByNumber((ExtensionRegistry)var2, var3, var6);
                  var5 = var6;
               }
            }
         } else if (var6 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
            if (var5 != 0 && var8 != null && ExtensionRegistryLite.isEagerlyParseMessageSets()) {
               eagerlyMergeMessageSetExtension(var0, var8, var2, var4);
               var7 = null;
            } else {
               var7 = var0.readBytes();
            }
         } else if (!var0.skipField(var6)) {
            break;
         }
      }

      var0.checkLastTagWas(WireFormat.MESSAGE_SET_ITEM_END_TAG);
      if (var7 != null && var5 != 0) {
         if (var8 != null) {
            mergeMessageSetExtensionFromBytes(var7, var8, var2, var4);
         } else if (var7 != null && var1 != null) {
            var1.mergeField(var5, UnknownFieldSet.Field.newBuilder().addLengthDelimited(var7).build());
         }
      }

   }

   private static String subMessagePrefix(String var0, Descriptors.FieldDescriptor var1, int var2) {
      StringBuilder var3 = new StringBuilder(var0);
      if (var1.isExtension()) {
         var3.append('(');
         var3.append(var1.getFullName());
         var3.append(')');
      } else {
         var3.append(var1.getName());
      }

      if (var2 != -1) {
         var3.append('[');
         var3.append(var2);
         var3.append(']');
      }

      var3.append('.');
      return var3.toString();
   }

   static void writeMessageTo(Message var0, Map<Descriptors.FieldDescriptor, Object> var1, CodedOutputStream var2, boolean var3) throws IOException {
      boolean var4 = var0.getDescriptorForType().getOptions().getMessageSetWireFormat();
      Object var5 = var1;
      Descriptors.FieldDescriptor var8;
      if (var3) {
         var5 = new TreeMap(var1);
         Iterator var6 = var0.getDescriptorForType().getFields().iterator();

         while(var6.hasNext()) {
            var8 = (Descriptors.FieldDescriptor)var6.next();
            if (var8.isRequired() && !((Map)var5).containsKey(var8)) {
               ((Map)var5).put(var8, var0.getField(var8));
            }
         }
      }

      Iterator var9 = ((Map)var5).entrySet().iterator();

      while(true) {
         while(var9.hasNext()) {
            Map.Entry var10 = (Map.Entry)var9.next();
            var8 = (Descriptors.FieldDescriptor)var10.getKey();
            Object var11 = var10.getValue();
            if (var4 && var8.isExtension() && var8.getType() == Descriptors.FieldDescriptor.Type.MESSAGE && !var8.isRepeated()) {
               var2.writeMessageSetExtension(var8.getNumber(), (Message)var11);
            } else {
               FieldSet.writeField(var8, var11, var2);
            }
         }

         UnknownFieldSet var7 = var0.getUnknownFields();
         if (var4) {
            var7.writeAsMessageSetTo(var2);
         } else {
            var7.writeTo(var2);
         }

         return;
      }
   }

   static class BuilderAdapter implements MergeTarget {
      private final Message.Builder builder;

      public BuilderAdapter(Message.Builder var1) {
         this.builder = var1;
      }

      public MergeTarget addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         this.builder.addRepeatedField(var1, var2);
         return this;
      }

      public MergeTarget clearField(Descriptors.FieldDescriptor var1) {
         this.builder.clearField(var1);
         return this;
      }

      public MergeTarget clearOneof(Descriptors.OneofDescriptor var1) {
         this.builder.clearOneof(var1);
         return this;
      }

      public ExtensionRegistry.ExtensionInfo findExtensionByName(ExtensionRegistry var1, String var2) {
         return var1.findImmutableExtensionByName(var2);
      }

      public ExtensionRegistry.ExtensionInfo findExtensionByNumber(ExtensionRegistry var1, Descriptors.Descriptor var2, int var3) {
         return var1.findImmutableExtensionByNumber(var2, var3);
      }

      public Object finish() {
         return this.builder.buildPartial();
      }

      public MergeTarget.ContainerType getContainerType() {
         return MessageReflection.MergeTarget.ContainerType.MESSAGE;
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return this.builder.getDescriptorForType();
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         return this.builder.getField(var1);
      }

      public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
         return this.builder.getOneofFieldDescriptor(var1);
      }

      public WireFormat.Utf8Validation getUtf8Validation(Descriptors.FieldDescriptor var1) {
         if (var1.needsUtf8Check()) {
            return WireFormat.Utf8Validation.STRICT;
         } else {
            return !var1.isRepeated() && this.builder instanceof GeneratedMessage.Builder ? WireFormat.Utf8Validation.LAZY : WireFormat.Utf8Validation.LOOSE;
         }
      }

      public boolean hasField(Descriptors.FieldDescriptor var1) {
         return this.builder.hasField(var1);
      }

      public boolean hasOneof(Descriptors.OneofDescriptor var1) {
         return this.builder.hasOneof(var1);
      }

      public MergeTarget newEmptyTargetForField(Descriptors.FieldDescriptor var1, Message var2) {
         Message.Builder var3;
         if (var2 != null) {
            var3 = var2.newBuilderForType();
         } else {
            var3 = this.builder.newBuilderForField(var1);
         }

         return new BuilderAdapter(var3);
      }

      public MergeTarget newMergeTargetForField(Descriptors.FieldDescriptor var1, Message var2) {
         Message.Builder var4;
         if (var2 != null) {
            var4 = var2.newBuilderForType();
         } else {
            var4 = this.builder.newBuilderForField(var1);
         }

         if (!var1.isRepeated()) {
            Message var3 = (Message)this.getField(var1);
            if (var3 != null) {
               var4.mergeFrom(var3);
            }
         }

         return new BuilderAdapter(var4);
      }

      public Object parseGroup(CodedInputStream var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException {
         Message.Builder var6;
         if (var4 != null) {
            var6 = var4.newBuilderForType();
         } else {
            var6 = this.builder.newBuilderForField(var3);
         }

         if (!var3.isRepeated()) {
            Message var5 = (Message)this.getField(var3);
            if (var5 != null) {
               var6.mergeFrom(var5);
            }
         }

         var1.readGroup(var3.getNumber(), (MessageLite.Builder)var6, var2);
         return var6.buildPartial();
      }

      public Object parseMessage(CodedInputStream var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException {
         Message.Builder var6;
         if (var4 != null) {
            var6 = var4.newBuilderForType();
         } else {
            var6 = this.builder.newBuilderForField(var3);
         }

         if (!var3.isRepeated()) {
            Message var5 = (Message)this.getField(var3);
            if (var5 != null) {
               var6.mergeFrom(var5);
            }
         }

         var1.readMessage((MessageLite.Builder)var6, var2);
         return var6.buildPartial();
      }

      public Object parseMessageFromBytes(ByteString var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException {
         Message.Builder var6;
         if (var4 != null) {
            var6 = var4.newBuilderForType();
         } else {
            var6 = this.builder.newBuilderForField(var3);
         }

         if (!var3.isRepeated()) {
            Message var5 = (Message)this.getField(var3);
            if (var5 != null) {
               var6.mergeFrom(var5);
            }
         }

         var6.mergeFrom(var1, var2);
         return var6.buildPartial();
      }

      public MergeTarget setField(Descriptors.FieldDescriptor var1, Object var2) {
         this.builder.setField(var1, var2);
         return this;
      }

      public MergeTarget setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         this.builder.setRepeatedField(var1, var2, var3);
         return this;
      }
   }

   static class ExtensionAdapter implements MergeTarget {
      private final FieldSet<Descriptors.FieldDescriptor> extensions;

      ExtensionAdapter(FieldSet<Descriptors.FieldDescriptor> var1) {
         this.extensions = var1;
      }

      public MergeTarget addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         this.extensions.addRepeatedField(var1, var2);
         return this;
      }

      public MergeTarget clearField(Descriptors.FieldDescriptor var1) {
         this.extensions.clearField(var1);
         return this;
      }

      public MergeTarget clearOneof(Descriptors.OneofDescriptor var1) {
         return this;
      }

      public ExtensionRegistry.ExtensionInfo findExtensionByName(ExtensionRegistry var1, String var2) {
         return var1.findImmutableExtensionByName(var2);
      }

      public ExtensionRegistry.ExtensionInfo findExtensionByNumber(ExtensionRegistry var1, Descriptors.Descriptor var2, int var3) {
         return var1.findImmutableExtensionByNumber(var2, var3);
      }

      public Object finish() {
         throw new UnsupportedOperationException("finish() called on FieldSet object");
      }

      public MergeTarget.ContainerType getContainerType() {
         return MessageReflection.MergeTarget.ContainerType.EXTENSION_SET;
      }

      public Descriptors.Descriptor getDescriptorForType() {
         throw new UnsupportedOperationException("getDescriptorForType() called on FieldSet object");
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         return this.extensions.getField(var1);
      }

      public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
         return null;
      }

      public WireFormat.Utf8Validation getUtf8Validation(Descriptors.FieldDescriptor var1) {
         return var1.needsUtf8Check() ? WireFormat.Utf8Validation.STRICT : WireFormat.Utf8Validation.LOOSE;
      }

      public boolean hasField(Descriptors.FieldDescriptor var1) {
         return this.extensions.hasField(var1);
      }

      public boolean hasOneof(Descriptors.OneofDescriptor var1) {
         return false;
      }

      public MergeTarget newEmptyTargetForField(Descriptors.FieldDescriptor var1, Message var2) {
         throw new UnsupportedOperationException("newEmptyTargetForField() called on FieldSet object");
      }

      public MergeTarget newMergeTargetForField(Descriptors.FieldDescriptor var1, Message var2) {
         throw new UnsupportedOperationException("newMergeTargetForField() called on FieldSet object");
      }

      public Object parseGroup(CodedInputStream var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException {
         Message.Builder var6 = var4.newBuilderForType();
         if (!var3.isRepeated()) {
            Message var5 = (Message)this.getField(var3);
            if (var5 != null) {
               var6.mergeFrom(var5);
            }
         }

         var1.readGroup(var3.getNumber(), (MessageLite.Builder)var6, var2);
         return var6.buildPartial();
      }

      public Object parseMessage(CodedInputStream var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException {
         Message.Builder var6 = var4.newBuilderForType();
         if (!var3.isRepeated()) {
            Message var5 = (Message)this.getField(var3);
            if (var5 != null) {
               var6.mergeFrom(var5);
            }
         }

         var1.readMessage((MessageLite.Builder)var6, var2);
         return var6.buildPartial();
      }

      public Object parseMessageFromBytes(ByteString var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException {
         Message.Builder var6 = var4.newBuilderForType();
         if (!var3.isRepeated()) {
            Message var5 = (Message)this.getField(var3);
            if (var5 != null) {
               var6.mergeFrom(var5);
            }
         }

         var6.mergeFrom(var1, var2);
         return var6.buildPartial();
      }

      public MergeTarget setField(Descriptors.FieldDescriptor var1, Object var2) {
         this.extensions.setField(var1, var2);
         return this;
      }

      public MergeTarget setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         this.extensions.setRepeatedField(var1, var2, var3);
         return this;
      }
   }

   interface MergeTarget {
      MergeTarget addRepeatedField(Descriptors.FieldDescriptor var1, Object var2);

      MergeTarget clearField(Descriptors.FieldDescriptor var1);

      MergeTarget clearOneof(Descriptors.OneofDescriptor var1);

      ExtensionRegistry.ExtensionInfo findExtensionByName(ExtensionRegistry var1, String var2);

      ExtensionRegistry.ExtensionInfo findExtensionByNumber(ExtensionRegistry var1, Descriptors.Descriptor var2, int var3);

      Object finish();

      ContainerType getContainerType();

      Descriptors.Descriptor getDescriptorForType();

      Object getField(Descriptors.FieldDescriptor var1);

      Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1);

      WireFormat.Utf8Validation getUtf8Validation(Descriptors.FieldDescriptor var1);

      boolean hasField(Descriptors.FieldDescriptor var1);

      boolean hasOneof(Descriptors.OneofDescriptor var1);

      MergeTarget newEmptyTargetForField(Descriptors.FieldDescriptor var1, Message var2);

      MergeTarget newMergeTargetForField(Descriptors.FieldDescriptor var1, Message var2);

      Object parseGroup(CodedInputStream var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException;

      Object parseMessage(CodedInputStream var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException;

      Object parseMessageFromBytes(ByteString var1, ExtensionRegistryLite var2, Descriptors.FieldDescriptor var3, Message var4) throws IOException;

      MergeTarget setField(Descriptors.FieldDescriptor var1, Object var2);

      MergeTarget setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3);

      public static enum ContainerType {
         private static final ContainerType[] $VALUES;
         EXTENSION_SET,
         MESSAGE;

         static {
            ContainerType var0 = new ContainerType("MESSAGE", 0);
            MESSAGE = var0;
            ContainerType var1 = new ContainerType("EXTENSION_SET", 1);
            EXTENSION_SET = var1;
            $VALUES = new ContainerType[]{var0, var1};
         }
      }
   }
}
