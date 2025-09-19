package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class BytesValue extends GeneratedMessageV3 implements BytesValueOrBuilder {
   private static final BytesValue DEFAULT_INSTANCE = new BytesValue();
   private static final Parser<BytesValue> PARSER = new AbstractParser<BytesValue>() {
      public BytesValue parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new BytesValue(var1, var2);
      }
   };
   public static final int VALUE_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private ByteString value_;

   private BytesValue() {
      this.memoizedIsInitialized = -1;
      this.value_ = ByteString.EMPTY;
   }

   private BytesValue(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   BytesValue(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private BytesValue(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   BytesValue(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static BytesValue getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return WrappersProto.internal_static_google_protobuf_BytesValue_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(BytesValue var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static BytesValue of(ByteString var0) {
      return newBuilder().setValue(var0).build();
   }

   public static BytesValue parseDelimitedFrom(InputStream var0) throws IOException {
      return (BytesValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static BytesValue parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (BytesValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static BytesValue parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (BytesValue)PARSER.parseFrom(var0);
   }

   public static BytesValue parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (BytesValue)PARSER.parseFrom(var0, var1);
   }

   public static BytesValue parseFrom(CodedInputStream var0) throws IOException {
      return (BytesValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static BytesValue parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (BytesValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static BytesValue parseFrom(InputStream var0) throws IOException {
      return (BytesValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static BytesValue parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (BytesValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static BytesValue parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (BytesValue)PARSER.parseFrom(var0);
   }

   public static BytesValue parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (BytesValue)PARSER.parseFrom(var0, var1);
   }

   public static BytesValue parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (BytesValue)PARSER.parseFrom(var0);
   }

   public static BytesValue parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (BytesValue)PARSER.parseFrom(var0, var1);
   }

   public static Parser<BytesValue> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof BytesValue)) {
         return super.equals(var1);
      } else {
         BytesValue var2 = (BytesValue)var1;
         if (!this.getValue().equals(var2.getValue())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public BytesValue getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<BytesValue> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         if (!this.value_.isEmpty()) {
            var1 = 0 + CodedOutputStream.computeBytesSize(1, this.value_);
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public ByteString getValue() {
      return this.value_;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var1 = (((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getValue().hashCode()) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return WrappersProto.internal_static_google_protobuf_BytesValue_fieldAccessorTable.ensureFieldAccessorsInitialized(BytesValue.class, Builder.class);
   }

   public final boolean isInitialized() {
      byte var1 = this.memoizedIsInitialized;
      if (var1 == 1) {
         return true;
      } else if (var1 == 0) {
         return false;
      } else {
         this.memoizedIsInitialized = 1;
         return true;
      }
   }

   public Builder newBuilderForType() {
      return newBuilder();
   }

   protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent var1) {
      return new Builder(var1);
   }

   protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter var1) {
      return new BytesValue();
   }

   public Builder toBuilder() {
      Builder var1;
      if (this == DEFAULT_INSTANCE) {
         var1 = new Builder();
      } else {
         var1 = (new Builder()).mergeFrom(this);
      }

      return var1;
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      if (!this.value_.isEmpty()) {
         var1.writeBytes(1, this.value_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BytesValueOrBuilder {
      private ByteString value_;

      private Builder() {
         this.value_ = ByteString.EMPTY;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.value_ = ByteString.EMPTY;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return WrappersProto.internal_static_google_protobuf_BytesValue_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public BytesValue build() {
         BytesValue var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public BytesValue buildPartial() {
         BytesValue var1 = new BytesValue(this);
         var1.value_ = this.value_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.value_ = ByteString.EMPTY;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearValue() {
         this.value_ = BytesValue.getDefaultInstance().getValue();
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public BytesValue getDefaultInstanceForType() {
         return BytesValue.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return WrappersProto.internal_static_google_protobuf_BytesValue_descriptor;
      }

      public ByteString getValue() {
         return this.value_;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return WrappersProto.internal_static_google_protobuf_BytesValue_fieldAccessorTable.ensureFieldAccessorsInitialized(BytesValue.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(BytesValue var1) {
         if (var1 == BytesValue.getDefaultInstance()) {
            return this;
         } else {
            if (var1.getValue() != ByteString.EMPTY) {
               this.setValue(var1.getValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         BytesValue var13;
         label99: {
            InvalidProtocolBufferException var14;
            try {
               try {
                  var13 = (BytesValue)BytesValue.PARSER.parsePartialFrom(var1, var2);
                  break label99;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (BytesValue)var11.getUnfinishedMessage();
               }
            } catch (Throwable var12) {
               if (var3 != null) {
                  this.mergeFrom((BytesValue)var3);
               }

               throw var12;
            }

            try {
               throw var14.unwrapIOException();
            } finally {
               ;
            }
         }

         if (var13 != null) {
            this.mergeFrom(var13);
         }

         return this;
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof BytesValue) {
            return this.mergeFrom((BytesValue)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.setField(var1, var2);
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         return (Builder)super.setRepeatedField(var1, var2, var3);
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }

      public Builder setValue(ByteString var1) {
         Objects.requireNonNull(var1);
         this.value_ = var1;
         this.onChanged();
         return this;
      }
   }
}
