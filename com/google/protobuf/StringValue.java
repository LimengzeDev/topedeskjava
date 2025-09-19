package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class StringValue extends GeneratedMessageV3 implements StringValueOrBuilder {
   private static final StringValue DEFAULT_INSTANCE = new StringValue();
   private static final Parser<StringValue> PARSER = new AbstractParser<StringValue>() {
      public StringValue parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new StringValue(var1, var2);
      }
   };
   public static final int VALUE_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private volatile Object value_;

   private StringValue() {
      this.memoizedIsInitialized = -1;
      this.value_ = "";
   }

   private StringValue(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   StringValue(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private StringValue(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   StringValue(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static StringValue getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return WrappersProto.internal_static_google_protobuf_StringValue_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(StringValue var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static StringValue of(String var0) {
      return newBuilder().setValue(var0).build();
   }

   public static StringValue parseDelimitedFrom(InputStream var0) throws IOException {
      return (StringValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static StringValue parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (StringValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static StringValue parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (StringValue)PARSER.parseFrom(var0);
   }

   public static StringValue parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (StringValue)PARSER.parseFrom(var0, var1);
   }

   public static StringValue parseFrom(CodedInputStream var0) throws IOException {
      return (StringValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static StringValue parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (StringValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static StringValue parseFrom(InputStream var0) throws IOException {
      return (StringValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static StringValue parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (StringValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static StringValue parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (StringValue)PARSER.parseFrom(var0);
   }

   public static StringValue parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (StringValue)PARSER.parseFrom(var0, var1);
   }

   public static StringValue parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (StringValue)PARSER.parseFrom(var0);
   }

   public static StringValue parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (StringValue)PARSER.parseFrom(var0, var1);
   }

   public static Parser<StringValue> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof StringValue)) {
         return super.equals(var1);
      } else {
         StringValue var2 = (StringValue)var1;
         if (!this.getValue().equals(var2.getValue())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public StringValue getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<StringValue> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         if (!this.getValueBytes().isEmpty()) {
            var1 = 0 + GeneratedMessageV3.computeStringSize(1, this.value_);
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public String getValue() {
      Object var1 = this.value_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.value_ = var2;
         return var2;
      }
   }

   public ByteString getValueBytes() {
      Object var1 = this.value_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.value_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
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
      return WrappersProto.internal_static_google_protobuf_StringValue_fieldAccessorTable.ensureFieldAccessorsInitialized(StringValue.class, Builder.class);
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
      return new StringValue();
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
      if (!this.getValueBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 1, this.value_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StringValueOrBuilder {
      private Object value_;

      private Builder() {
         this.value_ = "";
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.value_ = "";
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
         return WrappersProto.internal_static_google_protobuf_StringValue_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public StringValue build() {
         StringValue var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public StringValue buildPartial() {
         StringValue var1 = new StringValue(this);
         var1.value_ = this.value_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.value_ = "";
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearValue() {
         this.value_ = StringValue.getDefaultInstance().getValue();
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public StringValue getDefaultInstanceForType() {
         return StringValue.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return WrappersProto.internal_static_google_protobuf_StringValue_descriptor;
      }

      public String getValue() {
         Object var1 = this.value_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.value_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getValueBytes() {
         Object var1 = this.value_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.value_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return WrappersProto.internal_static_google_protobuf_StringValue_fieldAccessorTable.ensureFieldAccessorsInitialized(StringValue.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         StringValue var14;
         label101: {
            InvalidProtocolBufferException var13;
            StringValue var15;
            try {
               var14 = (StringValue)StringValue.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (StringValue)var11.getUnfinishedMessage();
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
         if (var1 instanceof StringValue) {
            return this.mergeFrom((StringValue)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(StringValue var1) {
         if (var1 == StringValue.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getValue().isEmpty()) {
               this.value_ = var1.value_;
               this.onChanged();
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

      public Builder setValue(String var1) {
         Objects.requireNonNull(var1);
         this.value_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setValueBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.value_ = var1;
         this.onChanged();
         return this;
      }
   }
}
