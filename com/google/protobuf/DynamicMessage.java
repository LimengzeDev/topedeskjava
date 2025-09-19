package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class DynamicMessage extends AbstractMessage {
   private final FieldSet<Descriptors.FieldDescriptor> fields;
   private int memoizedSize = -1;
   private final Descriptors.FieldDescriptor[] oneofCases;
   private final Descriptors.Descriptor type;
   private final UnknownFieldSet unknownFields;

   DynamicMessage(Descriptors.Descriptor var1, FieldSet<Descriptors.FieldDescriptor> var2, Descriptors.FieldDescriptor[] var3, UnknownFieldSet var4) {
      this.type = var1;
      this.fields = var2;
      this.oneofCases = var3;
      this.unknownFields = var4;
   }

   public static DynamicMessage getDefaultInstance(Descriptors.Descriptor var0) {
      Descriptors.FieldDescriptor[] var1 = new Descriptors.FieldDescriptor[var0.toProto().getOneofDeclCount()];
      return new DynamicMessage(var0, FieldSet.emptySet(), var1, UnknownFieldSet.getDefaultInstance());
   }

   static boolean isInitialized(Descriptors.Descriptor var0, FieldSet<Descriptors.FieldDescriptor> var1) {
      Iterator var2 = var0.getFields().iterator();

      Descriptors.FieldDescriptor var3;
      do {
         if (!var2.hasNext()) {
            return var1.isInitialized();
         }

         var3 = (Descriptors.FieldDescriptor)var2.next();
      } while(!var3.isRequired() || var1.hasField(var3));

      return false;
   }

   public static Builder newBuilder(Descriptors.Descriptor var0) {
      return new Builder(var0);
   }

   public static Builder newBuilder(Message var0) {
      return (new Builder(var0.getDescriptorForType())).mergeFrom(var0);
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, ByteString var1) throws InvalidProtocolBufferException {
      return ((Builder)newBuilder(var0).mergeFrom((ByteString)var1)).buildParsed();
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, ByteString var1, ExtensionRegistry var2) throws InvalidProtocolBufferException {
      return ((Builder)newBuilder(var0).mergeFrom(var1, var2)).buildParsed();
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, CodedInputStream var1) throws IOException {
      return ((Builder)newBuilder(var0).mergeFrom((CodedInputStream)var1)).buildParsed();
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, CodedInputStream var1, ExtensionRegistry var2) throws IOException {
      return ((Builder)newBuilder(var0).mergeFrom(var1, var2)).buildParsed();
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, InputStream var1) throws IOException {
      return ((Builder)newBuilder(var0).mergeFrom((InputStream)var1)).buildParsed();
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, InputStream var1, ExtensionRegistry var2) throws IOException {
      return ((Builder)newBuilder(var0).mergeFrom(var1, var2)).buildParsed();
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, byte[] var1) throws InvalidProtocolBufferException {
      return ((Builder)newBuilder(var0).mergeFrom((byte[])var1)).buildParsed();
   }

   public static DynamicMessage parseFrom(Descriptors.Descriptor var0, byte[] var1, ExtensionRegistry var2) throws InvalidProtocolBufferException {
      return ((Builder)newBuilder(var0).mergeFrom(var1, var2)).buildParsed();
   }

   private void verifyContainingType(Descriptors.FieldDescriptor var1) {
      if (var1.getContainingType() != this.type) {
         throw new IllegalArgumentException("FieldDescriptor does not match message type.");
      }
   }

   private void verifyOneofContainingType(Descriptors.OneofDescriptor var1) {
      if (var1.getContainingType() != this.type) {
         throw new IllegalArgumentException("OneofDescriptor does not match message type.");
      }
   }

   public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
      return this.fields.getAllFields();
   }

   public DynamicMessage getDefaultInstanceForType() {
      return getDefaultInstance(this.type);
   }

   public Descriptors.Descriptor getDescriptorForType() {
      return this.type;
   }

   public Object getField(Descriptors.FieldDescriptor var1) {
      this.verifyContainingType(var1);
      Object var3 = this.fields.getField(var1);
      Object var2 = var3;
      if (var3 == null) {
         if (var1.isRepeated()) {
            var2 = Collections.emptyList();
         } else if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            var2 = getDefaultInstance(var1.getMessageType());
         } else {
            var2 = var1.getDefaultValue();
         }
      }

      return var2;
   }

   public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
      this.verifyOneofContainingType(var1);
      return this.oneofCases[var1.getIndex()];
   }

   public Parser<DynamicMessage> getParserForType() {
      return new AbstractParser<DynamicMessage>(this) {
         final DynamicMessage this$0;

         {
            this.this$0 = var1;
         }

         public DynamicMessage parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            Builder var3 = DynamicMessage.newBuilder(this.this$0.type);

            try {
               var3.mergeFrom(var1, var2);
            } catch (InvalidProtocolBufferException var4) {
               throw var4.setUnfinishedMessage(var3.buildPartial());
            } catch (IOException var5) {
               throw (new InvalidProtocolBufferException(var5)).setUnfinishedMessage(var3.buildPartial());
            }

            return var3.buildPartial();
         }
      };
   }

   public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
      this.verifyContainingType(var1);
      return this.fields.getRepeatedField(var1, var2);
   }

   public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
      this.verifyContainingType(var1);
      return this.fields.getRepeatedFieldCount(var1);
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         int var2;
         if (this.type.getOptions().getMessageSetWireFormat()) {
            var1 = this.fields.getMessageSetSerializedSize();
            var2 = this.unknownFields.getSerializedSizeAsMessageSet();
         } else {
            var1 = this.fields.getSerializedSize();
            var2 = this.unknownFields.getSerializedSize();
         }

         var1 += var2;
         this.memoizedSize = var1;
         return var1;
      }
   }

   public UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public boolean hasField(Descriptors.FieldDescriptor var1) {
      this.verifyContainingType(var1);
      return this.fields.hasField(var1);
   }

   public boolean hasOneof(Descriptors.OneofDescriptor var1) {
      this.verifyOneofContainingType(var1);
      return this.oneofCases[var1.getIndex()] != null;
   }

   public boolean isInitialized() {
      return isInitialized(this.type, this.fields);
   }

   public Builder newBuilderForType() {
      return new Builder(this.type);
   }

   public Builder toBuilder() {
      return this.newBuilderForType().mergeFrom(this);
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      if (this.type.getOptions().getMessageSetWireFormat()) {
         this.fields.writeMessageSetTo(var1);
         this.unknownFields.writeAsMessageSetTo(var1);
      } else {
         this.fields.writeTo(var1);
         this.unknownFields.writeTo(var1);
      }

   }

   public static final class Builder extends AbstractMessage.Builder<Builder> {
      private FieldSet<Descriptors.FieldDescriptor> fields;
      private final Descriptors.FieldDescriptor[] oneofCases;
      private final Descriptors.Descriptor type;
      private UnknownFieldSet unknownFields;

      private Builder(Descriptors.Descriptor var1) {
         this.type = var1;
         this.fields = FieldSet.newFieldSet();
         this.unknownFields = UnknownFieldSet.getDefaultInstance();
         this.oneofCases = new Descriptors.FieldDescriptor[var1.toProto().getOneofDeclCount()];
      }

      // $FF: synthetic method
      Builder(Descriptors.Descriptor var1, Object var2) {
         this(var1);
      }

      private DynamicMessage buildParsed() throws InvalidProtocolBufferException {
         if (this.isInitialized()) {
            return this.buildPartial();
         } else {
            Descriptors.Descriptor var1 = this.type;
            FieldSet var2 = this.fields;
            Descriptors.FieldDescriptor[] var3 = this.oneofCases;
            throw newUninitializedMessageException(new DynamicMessage(var1, var2, (Descriptors.FieldDescriptor[])Arrays.copyOf(var3, var3.length), this.unknownFields)).asInvalidProtocolBufferException();
         }
      }

      private void ensureEnumValueDescriptor(Descriptors.FieldDescriptor var1, Object var2) {
         if (var1.isRepeated()) {
            Iterator var3 = ((List)var2).iterator();

            while(var3.hasNext()) {
               this.ensureSingularEnumValueDescriptor(var1, var3.next());
            }
         } else {
            this.ensureSingularEnumValueDescriptor(var1, var2);
         }

      }

      private void ensureIsMutable() {
         if (this.fields.isImmutable()) {
            this.fields = this.fields.clone();
         }

      }

      private void ensureSingularEnumValueDescriptor(Descriptors.FieldDescriptor var1, Object var2) {
         Internal.checkNotNull(var2);
         if (!(var2 instanceof Descriptors.EnumValueDescriptor)) {
            throw new IllegalArgumentException("DynamicMessage should use EnumValueDescriptor to set Enum Value.");
         }
      }

      private void verifyContainingType(Descriptors.FieldDescriptor var1) {
         if (var1.getContainingType() != this.type) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
         }
      }

      private void verifyOneofContainingType(Descriptors.OneofDescriptor var1) {
         if (var1.getContainingType() != this.type) {
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
         }
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         this.verifyContainingType(var1);
         this.ensureIsMutable();
         this.fields.addRepeatedField(var1, var2);
         return this;
      }

      public DynamicMessage build() {
         if (this.isInitialized()) {
            return this.buildPartial();
         } else {
            Descriptors.Descriptor var3 = this.type;
            FieldSet var1 = this.fields;
            Descriptors.FieldDescriptor[] var2 = this.oneofCases;
            throw newUninitializedMessageException(new DynamicMessage(var3, var1, (Descriptors.FieldDescriptor[])Arrays.copyOf(var2, var2.length), this.unknownFields));
         }
      }

      public DynamicMessage buildPartial() {
         if (this.type.getOptions().getMapEntry()) {
            Iterator var1 = this.type.getFields().iterator();

            while(var1.hasNext()) {
               Descriptors.FieldDescriptor var2 = (Descriptors.FieldDescriptor)var1.next();
               if (var2.isOptional() && !this.fields.hasField(var2)) {
                  if (var2.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                     this.fields.setField(var2, DynamicMessage.getDefaultInstance(var2.getMessageType()));
                  } else {
                     this.fields.setField(var2, var2.getDefaultValue());
                  }
               }
            }
         }

         this.fields.makeImmutable();
         Descriptors.Descriptor var3 = this.type;
         FieldSet var4 = this.fields;
         Descriptors.FieldDescriptor[] var5 = this.oneofCases;
         return new DynamicMessage(var3, var4, (Descriptors.FieldDescriptor[])Arrays.copyOf(var5, var5.length), this.unknownFields);
      }

      public Builder clear() {
         if (this.fields.isImmutable()) {
            this.fields = FieldSet.newFieldSet();
         } else {
            this.fields.clear();
         }

         this.unknownFields = UnknownFieldSet.getDefaultInstance();
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         this.verifyContainingType(var1);
         this.ensureIsMutable();
         Descriptors.OneofDescriptor var3 = var1.getContainingOneof();
         if (var3 != null) {
            int var2 = var3.getIndex();
            Descriptors.FieldDescriptor[] var4 = this.oneofCases;
            if (var4[var2] == var1) {
               var4[var2] = null;
            }
         }

         this.fields.clearField(var1);
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         this.verifyOneofContainingType(var1);
         Descriptors.FieldDescriptor var2 = this.oneofCases[var1.getIndex()];
         if (var2 != null) {
            this.clearField(var2);
         }

         return this;
      }

      public Builder clone() {
         Builder var1 = new Builder(this.type);
         var1.fields.mergeFrom(this.fields);
         var1.mergeUnknownFields(this.unknownFields);
         Descriptors.FieldDescriptor[] var2 = this.oneofCases;
         System.arraycopy(var2, 0, var1.oneofCases, 0, var2.length);
         return var1;
      }

      public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
         return this.fields.getAllFields();
      }

      public DynamicMessage getDefaultInstanceForType() {
         return DynamicMessage.getDefaultInstance(this.type);
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return this.type;
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         this.verifyContainingType(var1);
         Object var3 = this.fields.getField(var1);
         Object var2 = var3;
         if (var3 == null) {
            if (var1.isRepeated()) {
               var2 = Collections.emptyList();
            } else if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
               var2 = DynamicMessage.getDefaultInstance(var1.getMessageType());
            } else {
               var2 = var1.getDefaultValue();
            }
         }

         return var2;
      }

      public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor var1) {
         throw new UnsupportedOperationException("getFieldBuilder() called on a dynamic message type.");
      }

      public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
         this.verifyOneofContainingType(var1);
         return this.oneofCases[var1.getIndex()];
      }

      public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
         this.verifyContainingType(var1);
         return this.fields.getRepeatedField(var1, var2);
      }

      public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor var1, int var2) {
         throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a dynamic message type.");
      }

      public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
         this.verifyContainingType(var1);
         return this.fields.getRepeatedFieldCount(var1);
      }

      public UnknownFieldSet getUnknownFields() {
         return this.unknownFields;
      }

      public boolean hasField(Descriptors.FieldDescriptor var1) {
         this.verifyContainingType(var1);
         return this.fields.hasField(var1);
      }

      public boolean hasOneof(Descriptors.OneofDescriptor var1) {
         this.verifyOneofContainingType(var1);
         return this.oneofCases[var1.getIndex()] != null;
      }

      public boolean isInitialized() {
         return DynamicMessage.isInitialized(this.type, this.fields);
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof DynamicMessage) {
            DynamicMessage var3 = (DynamicMessage)var1;
            if (var3.type == this.type) {
               this.ensureIsMutable();
               this.fields.mergeFrom(var3.fields);
               this.mergeUnknownFields(var3.unknownFields);
               int var2 = 0;

               while(true) {
                  Descriptors.FieldDescriptor[] var4 = this.oneofCases;
                  if (var2 >= var4.length) {
                     return this;
                  }

                  if (var4[var2] == null) {
                     var4[var2] = var3.oneofCases[var2];
                  } else if (var3.oneofCases[var2] != null && this.oneofCases[var2] != var3.oneofCases[var2]) {
                     this.fields.clearField(this.oneofCases[var2]);
                     this.oneofCases[var2] = var3.oneofCases[var2];
                  }

                  ++var2;
               }
            } else {
               throw new IllegalArgumentException("mergeFrom(Message) can only merge messages of the same type.");
            }
         } else {
            return (Builder)super.mergeFrom(var1);
         }
      }

      public Builder mergeUnknownFields(UnknownFieldSet var1) {
         this.unknownFields = UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(var1).build();
         return this;
      }

      public Builder newBuilderForField(Descriptors.FieldDescriptor var1) {
         this.verifyContainingType(var1);
         if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return new Builder(var1.getMessageType());
         } else {
            throw new IllegalArgumentException("newBuilderForField is only valid for fields with message type.");
         }
      }

      public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
         this.verifyContainingType(var1);
         this.ensureIsMutable();
         if (var1.getType() == Descriptors.FieldDescriptor.Type.ENUM) {
            this.ensureEnumValueDescriptor(var1, var2);
         }

         Descriptors.OneofDescriptor var4 = var1.getContainingOneof();
         if (var4 != null) {
            int var3 = var4.getIndex();
            Descriptors.FieldDescriptor var5 = this.oneofCases[var3];
            if (var5 != null && var5 != var1) {
               this.fields.clearField(var5);
            }

            this.oneofCases[var3] = var1;
         } else if (var1.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO3 && !var1.isRepeated() && var1.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE && var2.equals(var1.getDefaultValue())) {
            this.fields.clearField(var1);
            return this;
         }

         this.fields.setField(var1, var2);
         return this;
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         this.verifyContainingType(var1);
         this.ensureIsMutable();
         this.fields.setRepeatedField(var1, var2, var3);
         return this;
      }

      public Builder setUnknownFields(UnknownFieldSet var1) {
         this.unknownFields = var1;
         return this;
      }
   }
}
