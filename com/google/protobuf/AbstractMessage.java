package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public abstract class AbstractMessage extends AbstractMessageLite implements Message {
   protected int memoizedSize = -1;

   private static boolean compareBytes(Object var0, Object var1) {
      return var0 instanceof byte[] && var1 instanceof byte[] ? Arrays.equals((byte[])var0, (byte[])var1) : toByteString(var0).equals(toByteString(var1));
   }

   static boolean compareFields(Map<Descriptors.FieldDescriptor, Object> var0, Map<Descriptors.FieldDescriptor, Object> var1) {
      if (var0.size() != var1.size()) {
         return false;
      } else {
         Iterator var3 = var0.keySet().iterator();

         while(true) {
            while(true) {
               while(var3.hasNext()) {
                  Descriptors.FieldDescriptor var5 = (Descriptors.FieldDescriptor)var3.next();
                  if (!var1.containsKey(var5)) {
                     return false;
                  }

                  Object var6 = var0.get(var5);
                  Object var4 = var1.get(var5);
                  if (var5.getType() == Descriptors.FieldDescriptor.Type.BYTES) {
                     if (var5.isRepeated()) {
                        List var8 = (List)var6;
                        List var7 = (List)var4;
                        if (var8.size() != var7.size()) {
                           return false;
                        }

                        for(int var2 = 0; var2 < var8.size(); ++var2) {
                           if (!compareBytes(var8.get(var2), var7.get(var2))) {
                              return false;
                           }
                        }
                     } else if (!compareBytes(var6, var4)) {
                        return false;
                     }
                  } else if (var5.isMapField()) {
                     if (!compareMapField(var6, var4)) {
                        return false;
                     }
                  } else if (!var6.equals(var4)) {
                     return false;
                  }
               }

               return true;
            }
         }
      }
   }

   private static boolean compareMapField(Object var0, Object var1) {
      return MapFieldLite.equals(convertMapEntryListToMap((List)var0), convertMapEntryListToMap((List)var1));
   }

   private static Map convertMapEntryListToMap(List var0) {
      if (var0.isEmpty()) {
         return Collections.emptyMap();
      } else {
         HashMap var2 = new HashMap();
         Iterator var3 = var0.iterator();
         Message var6 = (Message)var3.next();
         Descriptors.Descriptor var7 = var6.getDescriptorForType();
         Descriptors.FieldDescriptor var4 = var7.findFieldByName("key");
         Descriptors.FieldDescriptor var5 = var7.findFieldByName("value");
         Object var1 = var6.getField(var5);
         Object var8 = var1;
         if (var1 instanceof Descriptors.EnumValueDescriptor) {
            var8 = ((Descriptors.EnumValueDescriptor)var1).getNumber();
         }

         var2.put(var6.getField(var4), var8);

         for(; var3.hasNext(); var2.put(var6.getField(var4), var8)) {
            var6 = (Message)var3.next();
            var1 = var6.getField(var5);
            var8 = var1;
            if (var1 instanceof Descriptors.EnumValueDescriptor) {
               var8 = ((Descriptors.EnumValueDescriptor)var1).getNumber();
            }
         }

         return var2;
      }
   }

   @Deprecated
   protected static int hashBoolean(boolean var0) {
      short var1;
      if (var0) {
         var1 = 1231;
      } else {
         var1 = 1237;
      }

      return var1;
   }

   @Deprecated
   protected static int hashEnum(Internal.EnumLite var0) {
      return var0.getNumber();
   }

   @Deprecated
   protected static int hashEnumList(List<? extends Internal.EnumLite> var0) {
      Iterator var2 = var0.iterator();

      int var1;
      for(var1 = 1; var2.hasNext(); var1 = var1 * 31 + hashEnum((Internal.EnumLite)var2.next())) {
      }

      return var1;
   }

   protected static int hashFields(int var0, Map<Descriptors.FieldDescriptor, Object> var1) {
      int var2;
      for(Iterator var5 = var1.entrySet().iterator(); var5.hasNext(); var0 += var2) {
         Map.Entry var4 = (Map.Entry)var5.next();
         Descriptors.FieldDescriptor var3 = (Descriptors.FieldDescriptor)var4.getKey();
         Object var7 = var4.getValue();
         var0 = var0 * 37 + var3.getNumber();
         if (var3.isMapField()) {
            var2 = var0 * 53;
            var0 = hashMapField(var7);
         } else if (var3.getType() != Descriptors.FieldDescriptor.Type.ENUM) {
            var2 = var0 * 53;
            var0 = var7.hashCode();
         } else if (var3.isRepeated()) {
            List var6 = (List)var7;
            var2 = var0 * 53;
            var0 = Internal.hashEnumList(var6);
         } else {
            var2 = var0 * 53;
            var0 = Internal.hashEnum((Internal.EnumLite)var7);
         }
      }

      return var0;
   }

   @Deprecated
   protected static int hashLong(long var0) {
      return (int)(var0 ^ var0 >>> 32);
   }

   private static int hashMapField(Object var0) {
      return MapFieldLite.calculateHashCodeForMap(convertMapEntryListToMap((List)var0));
   }

   private static ByteString toByteString(Object var0) {
      return var0 instanceof byte[] ? ByteString.copyFrom((byte[])var0) : (ByteString)var0;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Message)) {
         return false;
      } else {
         Message var3 = (Message)var1;
         if (this.getDescriptorForType() != var3.getDescriptorForType()) {
            return false;
         } else {
            if (!compareFields(this.getAllFields(), var3.getAllFields()) || !this.getUnknownFields().equals(var3.getUnknownFields())) {
               var2 = false;
            }

            return var2;
         }
      }
   }

   public List<String> findInitializationErrors() {
      return MessageReflection.findMissingFields(this);
   }

   public String getInitializationErrorString() {
      return MessageReflection.delimitWithCommas(this.findInitializationErrors());
   }

   int getMemoizedSerializedSize() {
      return this.memoizedSize;
   }

   public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
      throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = MessageReflection.getSerializedSize(this, this.getAllFields());
         this.memoizedSize = var1;
         return var1;
      }
   }

   public boolean hasOneof(Descriptors.OneofDescriptor var1) {
      throw new UnsupportedOperationException("hasOneof() is not implemented.");
   }

   public int hashCode() {
      int var2 = this.memoizedHashCode;
      int var1 = var2;
      if (var2 == 0) {
         var1 = hashFields(779 + this.getDescriptorForType().hashCode(), this.getAllFields()) * 29 + this.getUnknownFields().hashCode();
         this.memoizedHashCode = var1;
      }

      return var1;
   }

   public boolean isInitialized() {
      return MessageReflection.isInitialized(this);
   }

   protected Message.Builder newBuilderForType(BuilderParent var1) {
      throw new UnsupportedOperationException("Nested builder is not supported for this type.");
   }

   UninitializedMessageException newUninitializedMessageException() {
      return AbstractMessage.Builder.newUninitializedMessageException(this);
   }

   void setMemoizedSerializedSize(int var1) {
      this.memoizedSize = var1;
   }

   public final String toString() {
      return TextFormat.printer().printToString((MessageOrBuilder)this);
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      MessageReflection.writeMessageTo(this, this.getAllFields(), var1, false);
   }

   public abstract static class Builder<BuilderType extends Builder<BuilderType>> extends AbstractMessageLite.Builder implements Message.Builder {
      protected static UninitializedMessageException newUninitializedMessageException(Message var0) {
         return new UninitializedMessageException(MessageReflection.findMissingFields(var0));
      }

      public BuilderType clear() {
         Iterator var1 = this.getAllFields().entrySet().iterator();

         while(var1.hasNext()) {
            this.clearField((Descriptors.FieldDescriptor)((Map.Entry)var1.next()).getKey());
         }

         return this;
      }

      public BuilderType clearOneof(Descriptors.OneofDescriptor var1) {
         throw new UnsupportedOperationException("clearOneof() is not implemented.");
      }

      public BuilderType clone() {
         throw new UnsupportedOperationException("clone() should be implemented in subclasses.");
      }

      void dispose() {
         throw new IllegalStateException("Should be overridden by subclasses.");
      }

      public List<String> findInitializationErrors() {
         return MessageReflection.findMissingFields(this);
      }

      public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor var1) {
         throw new UnsupportedOperationException("getFieldBuilder() called on an unsupported message type.");
      }

      public String getInitializationErrorString() {
         return MessageReflection.delimitWithCommas(this.findInitializationErrors());
      }

      public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
         throw new UnsupportedOperationException("getOneofFieldDescriptor() is not implemented.");
      }

      public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor var1, int var2) {
         throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on an unsupported message type.");
      }

      public boolean hasOneof(Descriptors.OneofDescriptor var1) {
         throw new UnsupportedOperationException("hasOneof() is not implemented.");
      }

      protected BuilderType internalMergeFrom(AbstractMessageLite var1) {
         return this.mergeFrom((Message)var1);
      }

      void markClean() {
         throw new IllegalStateException("Should be overridden by subclasses.");
      }

      public boolean mergeDelimitedFrom(InputStream var1) throws IOException {
         return super.mergeDelimitedFrom(var1);
      }

      public boolean mergeDelimitedFrom(InputStream var1, ExtensionRegistryLite var2) throws IOException {
         return super.mergeDelimitedFrom(var1, var2);
      }

      public BuilderType mergeFrom(ByteString var1) throws InvalidProtocolBufferException {
         return (Builder)super.mergeFrom(var1);
      }

      public BuilderType mergeFrom(ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return (Builder)super.mergeFrom(var1, var2);
      }

      public BuilderType mergeFrom(CodedInputStream var1) throws IOException {
         return this.mergeFrom((CodedInputStream)var1, (ExtensionRegistryLite)ExtensionRegistry.getEmptyRegistry());
      }

      public BuilderType mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         UnknownFieldSet.Builder var4;
         if (var1.shouldDiscardUnknownFields()) {
            var4 = null;
         } else {
            var4 = UnknownFieldSet.newBuilder(this.getUnknownFields());
         }

         int var3;
         MessageReflection.BuilderAdapter var5;
         do {
            var3 = var1.readTag();
            if (var3 == 0) {
               break;
            }

            var5 = new MessageReflection.BuilderAdapter(this);
         } while(MessageReflection.mergeFieldFrom(var1, var4, var2, this.getDescriptorForType(), var5, var3));

         if (var4 != null) {
            this.setUnknownFields(var4.build());
         }

         return this;
      }

      public BuilderType mergeFrom(Message var1) {
         return this.mergeFrom(var1, var1.getAllFields());
      }

      BuilderType mergeFrom(Message var1, Map<Descriptors.FieldDescriptor, Object> var2) {
         if (var1.getDescriptorForType() != this.getDescriptorForType()) {
            throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
         } else {
            Iterator var3 = var2.entrySet().iterator();

            while(true) {
               while(var3.hasNext()) {
                  Map.Entry var5 = (Map.Entry)var3.next();
                  Descriptors.FieldDescriptor var6 = (Descriptors.FieldDescriptor)var5.getKey();
                  if (var6.isRepeated()) {
                     Iterator var7 = ((List)var5.getValue()).iterator();

                     while(var7.hasNext()) {
                        this.addRepeatedField(var6, var7.next());
                     }
                  } else if (var6.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                     Message var4 = (Message)this.getField(var6);
                     if (var4 == var4.getDefaultInstanceForType()) {
                        this.setField(var6, var5.getValue());
                     } else {
                        this.setField(var6, var4.newBuilderForType().mergeFrom(var4).mergeFrom((Message)var5.getValue()).build());
                     }
                  } else {
                     this.setField(var6, var5.getValue());
                  }
               }

               this.mergeUnknownFields(var1.getUnknownFields());
               return this;
            }
         }
      }

      public BuilderType mergeFrom(InputStream var1) throws IOException {
         return (Builder)super.mergeFrom(var1);
      }

      public BuilderType mergeFrom(InputStream var1, ExtensionRegistryLite var2) throws IOException {
         return (Builder)super.mergeFrom(var1, var2);
      }

      public BuilderType mergeFrom(byte[] var1) throws InvalidProtocolBufferException {
         return (Builder)super.mergeFrom(var1);
      }

      public BuilderType mergeFrom(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException {
         return (Builder)super.mergeFrom(var1, var2, var3);
      }

      public BuilderType mergeFrom(byte[] var1, int var2, int var3, ExtensionRegistryLite var4) throws InvalidProtocolBufferException {
         return (Builder)super.mergeFrom(var1, var2, var3, var4);
      }

      public BuilderType mergeFrom(byte[] var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return (Builder)super.mergeFrom(var1, var2);
      }

      public BuilderType mergeUnknownFields(UnknownFieldSet var1) {
         this.setUnknownFields(UnknownFieldSet.newBuilder(this.getUnknownFields()).mergeFrom(var1).build());
         return this;
      }

      public String toString() {
         return TextFormat.printer().printToString((MessageOrBuilder)this);
      }
   }

   protected interface BuilderParent {
      void markDirty();
   }
}
