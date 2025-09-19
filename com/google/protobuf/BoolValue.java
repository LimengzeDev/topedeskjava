package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class BoolValue extends GeneratedMessageV3 implements BoolValueOrBuilder {
   private static final BoolValue DEFAULT_INSTANCE = new BoolValue();
   private static final Parser<BoolValue> PARSER = new AbstractParser<BoolValue>() {
      public BoolValue parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new BoolValue(var1, var2);
      }
   };
   public static final int VALUE_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private boolean value_;

   private BoolValue() {
      this.memoizedIsInitialized = -1;
   }

   private BoolValue(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   BoolValue(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private BoolValue(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   BoolValue(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static BoolValue getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return WrappersProto.internal_static_google_protobuf_BoolValue_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(BoolValue var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static BoolValue of(boolean var0) {
      return newBuilder().setValue(var0).build();
   }

   public static BoolValue parseDelimitedFrom(InputStream var0) throws IOException {
      return (BoolValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static BoolValue parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (BoolValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static BoolValue parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (BoolValue)PARSER.parseFrom(var0);
   }

   public static BoolValue parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (BoolValue)PARSER.parseFrom(var0, var1);
   }

   public static BoolValue parseFrom(CodedInputStream var0) throws IOException {
      return (BoolValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static BoolValue parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (BoolValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static BoolValue parseFrom(InputStream var0) throws IOException {
      return (BoolValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static BoolValue parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (BoolValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static BoolValue parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (BoolValue)PARSER.parseFrom(var0);
   }

   public static BoolValue parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (BoolValue)PARSER.parseFrom(var0, var1);
   }

   public static BoolValue parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (BoolValue)PARSER.parseFrom(var0);
   }

   public static BoolValue parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (BoolValue)PARSER.parseFrom(var0, var1);
   }

   public static Parser<BoolValue> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof BoolValue)) {
         return super.equals(var1);
      } else {
         BoolValue var2 = (BoolValue)var1;
         if (this.getValue() != var2.getValue()) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public BoolValue getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<BoolValue> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         boolean var2 = this.value_;
         if (var2) {
            var1 = 0 + CodedOutputStream.computeBoolSize(1, var2);
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public boolean getValue() {
      return this.value_;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var1 = (((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + Internal.hashBoolean(this.getValue())) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return WrappersProto.internal_static_google_protobuf_BoolValue_fieldAccessorTable.ensureFieldAccessorsInitialized(BoolValue.class, Builder.class);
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
      return new BoolValue();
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
      boolean var2 = this.value_;
      if (var2) {
         var1.writeBool(1, var2);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements BoolValueOrBuilder {
      private boolean value_;

      private Builder() {
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return WrappersProto.internal_static_google_protobuf_BoolValue_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public BoolValue build() {
         BoolValue var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public BoolValue buildPartial() {
         BoolValue var1 = new BoolValue(this);
         var1.value_ = this.value_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.value_ = false;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearValue() {
         this.value_ = false;
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public BoolValue getDefaultInstanceForType() {
         return BoolValue.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return WrappersProto.internal_static_google_protobuf_BoolValue_descriptor;
      }

      public boolean getValue() {
         return this.value_;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return WrappersProto.internal_static_google_protobuf_BoolValue_fieldAccessorTable.ensureFieldAccessorsInitialized(BoolValue.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(BoolValue var1) {
         if (var1 == BoolValue.getDefaultInstance()) {
            return this;
         } else {
            if (var1.getValue()) {
               this.setValue(var1.getValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         BoolValue var14;
         label101: {
            InvalidProtocolBufferException var13;
            BoolValue var15;
            try {
               var14 = (BoolValue)BoolValue.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (BoolValue)var11.getUnfinishedMessage();
            } finally {
               ;
            }

            try {
               throw var13.unwrapIOException();
            } finally {
               if (var15 != null) {
                  this.mergeFrom(var15);
               }

               throw var13;
            }
         }

         if (var14 != null) {
            this.mergeFrom(var14);
         }

         return this;
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof BoolValue) {
            return this.mergeFrom((BoolValue)var1);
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

      public Builder setValue(boolean var1) {
         this.value_ = var1;
         this.onChanged();
         return this;
      }
   }
}
