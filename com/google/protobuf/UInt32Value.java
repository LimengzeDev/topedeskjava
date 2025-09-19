package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class UInt32Value extends GeneratedMessageV3 implements UInt32ValueOrBuilder {
   private static final UInt32Value DEFAULT_INSTANCE = new UInt32Value();
   private static final Parser<UInt32Value> PARSER = new AbstractParser<UInt32Value>() {
      public UInt32Value parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new UInt32Value(var1, var2);
      }
   };
   public static final int VALUE_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private int value_;

   private UInt32Value() {
      this.memoizedIsInitialized = -1;
   }

   private UInt32Value(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   UInt32Value(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private UInt32Value(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   UInt32Value(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static UInt32Value getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return WrappersProto.internal_static_google_protobuf_UInt32Value_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(UInt32Value var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static UInt32Value of(int var0) {
      return newBuilder().setValue(var0).build();
   }

   public static UInt32Value parseDelimitedFrom(InputStream var0) throws IOException {
      return (UInt32Value)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static UInt32Value parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (UInt32Value)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static UInt32Value parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (UInt32Value)PARSER.parseFrom(var0);
   }

   public static UInt32Value parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (UInt32Value)PARSER.parseFrom(var0, var1);
   }

   public static UInt32Value parseFrom(CodedInputStream var0) throws IOException {
      return (UInt32Value)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static UInt32Value parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (UInt32Value)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static UInt32Value parseFrom(InputStream var0) throws IOException {
      return (UInt32Value)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static UInt32Value parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (UInt32Value)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static UInt32Value parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (UInt32Value)PARSER.parseFrom(var0);
   }

   public static UInt32Value parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (UInt32Value)PARSER.parseFrom(var0, var1);
   }

   public static UInt32Value parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (UInt32Value)PARSER.parseFrom(var0);
   }

   public static UInt32Value parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (UInt32Value)PARSER.parseFrom(var0, var1);
   }

   public static Parser<UInt32Value> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof UInt32Value)) {
         return super.equals(var1);
      } else {
         UInt32Value var2 = (UInt32Value)var1;
         if (this.getValue() != var2.getValue()) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public UInt32Value getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<UInt32Value> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         int var2 = this.value_;
         if (var2 != 0) {
            var1 = 0 + CodedOutputStream.computeUInt32Size(1, var2);
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public int getValue() {
      return this.value_;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var1 = (((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getValue()) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return WrappersProto.internal_static_google_protobuf_UInt32Value_fieldAccessorTable.ensureFieldAccessorsInitialized(UInt32Value.class, Builder.class);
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
      return new UInt32Value();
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
      int var2 = this.value_;
      if (var2 != 0) {
         var1.writeUInt32(1, var2);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements UInt32ValueOrBuilder {
      private int value_;

      private Builder() {
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return WrappersProto.internal_static_google_protobuf_UInt32Value_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public UInt32Value build() {
         UInt32Value var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public UInt32Value buildPartial() {
         UInt32Value var1 = new UInt32Value(this);
         var1.value_ = this.value_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.value_ = 0;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearValue() {
         this.value_ = 0;
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public UInt32Value getDefaultInstanceForType() {
         return UInt32Value.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return WrappersProto.internal_static_google_protobuf_UInt32Value_descriptor;
      }

      public int getValue() {
         return this.value_;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return WrappersProto.internal_static_google_protobuf_UInt32Value_fieldAccessorTable.ensureFieldAccessorsInitialized(UInt32Value.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         UInt32Value var13;
         label101: {
            InvalidProtocolBufferException var14;
            try {
               var13 = (UInt32Value)UInt32Value.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var14 = var11;
               var13 = (UInt32Value)var11.getUnfinishedMessage();
            } finally {
               ;
            }

            try {
               throw var14.unwrapIOException();
            } finally {
               if (var13 != null) {
                  this.mergeFrom(var13);
               }

               throw var14;
            }
         }

         if (var13 != null) {
            this.mergeFrom(var13);
         }

         return this;
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof UInt32Value) {
            return this.mergeFrom((UInt32Value)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(UInt32Value var1) {
         if (var1 == UInt32Value.getDefaultInstance()) {
            return this;
         } else {
            if (var1.getValue() != 0) {
               this.setValue(var1.getValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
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

      public Builder setValue(int var1) {
         this.value_ = var1;
         this.onChanged();
         return this;
      }
   }
}
