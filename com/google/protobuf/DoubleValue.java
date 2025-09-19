package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class DoubleValue extends GeneratedMessageV3 implements DoubleValueOrBuilder {
   private static final DoubleValue DEFAULT_INSTANCE = new DoubleValue();
   private static final Parser<DoubleValue> PARSER = new AbstractParser<DoubleValue>() {
      public DoubleValue parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new DoubleValue(var1, var2);
      }
   };
   public static final int VALUE_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private double value_;

   private DoubleValue() {
      this.memoizedIsInitialized = -1;
   }

   private DoubleValue(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   DoubleValue(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private DoubleValue(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   DoubleValue(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static DoubleValue getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return WrappersProto.internal_static_google_protobuf_DoubleValue_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(DoubleValue var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static DoubleValue of(double var0) {
      return newBuilder().setValue(var0).build();
   }

   public static DoubleValue parseDelimitedFrom(InputStream var0) throws IOException {
      return (DoubleValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static DoubleValue parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (DoubleValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static DoubleValue parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (DoubleValue)PARSER.parseFrom(var0);
   }

   public static DoubleValue parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (DoubleValue)PARSER.parseFrom(var0, var1);
   }

   public static DoubleValue parseFrom(CodedInputStream var0) throws IOException {
      return (DoubleValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static DoubleValue parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (DoubleValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static DoubleValue parseFrom(InputStream var0) throws IOException {
      return (DoubleValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static DoubleValue parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (DoubleValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static DoubleValue parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (DoubleValue)PARSER.parseFrom(var0);
   }

   public static DoubleValue parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (DoubleValue)PARSER.parseFrom(var0, var1);
   }

   public static DoubleValue parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (DoubleValue)PARSER.parseFrom(var0);
   }

   public static DoubleValue parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (DoubleValue)PARSER.parseFrom(var0, var1);
   }

   public static Parser<DoubleValue> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof DoubleValue)) {
         return super.equals(var1);
      } else {
         DoubleValue var2 = (DoubleValue)var1;
         if (Double.doubleToLongBits(this.getValue()) != Double.doubleToLongBits(var2.getValue())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public DoubleValue getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<DoubleValue> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var3 = this.memoizedSize;
      if (var3 != -1) {
         return var3;
      } else {
         var3 = 0;
         double var1 = this.value_;
         if (var1 != 0.0) {
            var3 = 0 + CodedOutputStream.computeDoubleSize(1, var1);
         }

         var3 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var3;
         return var3;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public double getValue() {
      return this.value_;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var1 = (((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + Internal.hashLong(Double.doubleToLongBits(this.getValue()))) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return WrappersProto.internal_static_google_protobuf_DoubleValue_fieldAccessorTable.ensureFieldAccessorsInitialized(DoubleValue.class, Builder.class);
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
      return new DoubleValue();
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
      double var2 = this.value_;
      if (var2 != 0.0) {
         var1.writeDouble(1, var2);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements DoubleValueOrBuilder {
      private double value_;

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
         return WrappersProto.internal_static_google_protobuf_DoubleValue_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public DoubleValue build() {
         DoubleValue var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public DoubleValue buildPartial() {
         DoubleValue var1 = new DoubleValue(this);
         var1.value_ = this.value_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.value_ = 0.0;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearValue() {
         this.value_ = 0.0;
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public DoubleValue getDefaultInstanceForType() {
         return DoubleValue.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return WrappersProto.internal_static_google_protobuf_DoubleValue_descriptor;
      }

      public double getValue() {
         return this.value_;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return WrappersProto.internal_static_google_protobuf_DoubleValue_fieldAccessorTable.ensureFieldAccessorsInitialized(DoubleValue.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         DoubleValue var13;
         label101: {
            InvalidProtocolBufferException var14;
            try {
               var13 = (DoubleValue)DoubleValue.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var14 = var11;
               var13 = (DoubleValue)var11.getUnfinishedMessage();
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

      public Builder mergeFrom(DoubleValue var1) {
         if (var1 == DoubleValue.getDefaultInstance()) {
            return this;
         } else {
            if (var1.getValue() != 0.0) {
               this.setValue(var1.getValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof DoubleValue) {
            return this.mergeFrom((DoubleValue)var1);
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

      public Builder setValue(double var1) {
         this.value_ = var1;
         this.onChanged();
         return this;
      }
   }
}
