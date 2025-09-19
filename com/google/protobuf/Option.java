package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class Option extends GeneratedMessageV3 implements OptionOrBuilder {
   private static final Option DEFAULT_INSTANCE = new Option();
   public static final int NAME_FIELD_NUMBER = 1;
   private static final Parser<Option> PARSER = new AbstractParser<Option>() {
      public Option parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Option(var1, var2);
      }
   };
   public static final int VALUE_FIELD_NUMBER = 2;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private volatile Object name_;
   private Any value_;

   private Option() {
      this.memoizedIsInitialized = -1;
      this.name_ = "";
   }

   private Option(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Option(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Option(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Option(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Option getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return TypeProto.internal_static_google_protobuf_Option_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Option var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Option parseDelimitedFrom(InputStream var0) throws IOException {
      return (Option)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Option parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Option)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Option parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Option)PARSER.parseFrom(var0);
   }

   public static Option parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Option)PARSER.parseFrom(var0, var1);
   }

   public static Option parseFrom(CodedInputStream var0) throws IOException {
      return (Option)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Option parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Option)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Option parseFrom(InputStream var0) throws IOException {
      return (Option)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Option parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Option)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Option parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Option)PARSER.parseFrom(var0);
   }

   public static Option parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Option)PARSER.parseFrom(var0, var1);
   }

   public static Option parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Option)PARSER.parseFrom(var0);
   }

   public static Option parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Option)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Option> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Option)) {
         return super.equals(var1);
      } else {
         Option var2 = (Option)var1;
         if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (this.hasValue() != var2.hasValue()) {
            return false;
         } else if (this.hasValue() && !this.getValue().equals(var2.getValue())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Option getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public String getName() {
      Object var1 = this.name_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.name_ = var2;
         return var2;
      }
   }

   public ByteString getNameBytes() {
      Object var1 = this.name_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.name_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
   }

   public Parser<Option> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         if (!this.getNameBytes().isEmpty()) {
            var1 = 0 + GeneratedMessageV3.computeStringSize(1, this.name_);
         }

         int var2 = var1;
         if (this.value_ != null) {
            var2 = var1 + CodedOutputStream.computeMessageSize(2, this.getValue());
         }

         var1 = var2 + this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public Any getValue() {
      Any var2 = this.value_;
      Any var1 = var2;
      if (var2 == null) {
         var1 = Any.getDefaultInstance();
      }

      return var1;
   }

   public AnyOrBuilder getValueOrBuilder() {
      return this.getValue();
   }

   public boolean hasValue() {
      boolean var1;
      if (this.value_ != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var2 = ((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getName().hashCode();
         int var1 = var2;
         if (this.hasValue()) {
            var1 = (var2 * 37 + 2) * 53 + this.getValue().hashCode();
         }

         var1 = var1 * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return TypeProto.internal_static_google_protobuf_Option_fieldAccessorTable.ensureFieldAccessorsInitialized(Option.class, Builder.class);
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
      return new Option();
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
      if (!this.getNameBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 1, this.name_);
      }

      if (this.value_ != null) {
         var1.writeMessage(2, this.getValue());
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements OptionOrBuilder {
      private Object name_;
      private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> valueBuilder_;
      private Any value_;

      private Builder() {
         this.name_ = "";
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.name_ = "";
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
         return TypeProto.internal_static_google_protobuf_Option_descriptor;
      }

      private SingleFieldBuilderV3<Any, Any.Builder, AnyOrBuilder> getValueFieldBuilder() {
         if (this.valueBuilder_ == null) {
            this.valueBuilder_ = new SingleFieldBuilderV3(this.getValue(), this.getParentForChildren(), this.isClean());
            this.value_ = null;
         }

         return this.valueBuilder_;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public Option build() {
         Option var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Option buildPartial() {
         Option var1 = new Option(this);
         var1.name_ = this.name_;
         SingleFieldBuilderV3 var2 = this.valueBuilder_;
         if (var2 == null) {
            var1.value_ = this.value_;
         } else {
            var1.value_ = (Any)var2.build();
         }

         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.name_ = "";
         if (this.valueBuilder_ == null) {
            this.value_ = null;
         } else {
            this.value_ = null;
            this.valueBuilder_ = null;
         }

         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearName() {
         this.name_ = Option.getDefaultInstance().getName();
         this.onChanged();
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearValue() {
         if (this.valueBuilder_ == null) {
            this.value_ = null;
            this.onChanged();
         } else {
            this.value_ = null;
            this.valueBuilder_ = null;
         }

         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public Option getDefaultInstanceForType() {
         return Option.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return TypeProto.internal_static_google_protobuf_Option_descriptor;
      }

      public String getName() {
         Object var1 = this.name_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.name_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getNameBytes() {
         Object var1 = this.name_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.name_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public Any getValue() {
         SingleFieldBuilderV3 var1 = this.valueBuilder_;
         if (var1 == null) {
            Any var2 = this.value_;
            Any var3 = var2;
            if (var2 == null) {
               var3 = Any.getDefaultInstance();
            }

            return var3;
         } else {
            return (Any)var1.getMessage();
         }
      }

      public Any.Builder getValueBuilder() {
         this.onChanged();
         return (Any.Builder)this.getValueFieldBuilder().getBuilder();
      }

      public AnyOrBuilder getValueOrBuilder() {
         SingleFieldBuilderV3 var1 = this.valueBuilder_;
         if (var1 != null) {
            return (AnyOrBuilder)var1.getMessageOrBuilder();
         } else {
            Any var2 = this.value_;
            Any var3 = var2;
            if (var2 == null) {
               var3 = Any.getDefaultInstance();
            }

            return var3;
         }
      }

      public boolean hasValue() {
         boolean var1;
         if (this.valueBuilder_ == null && this.value_ == null) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return TypeProto.internal_static_google_protobuf_Option_fieldAccessorTable.ensureFieldAccessorsInitialized(Option.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Option var14;
         label101: {
            InvalidProtocolBufferException var13;
            Option var15;
            try {
               var14 = (Option)Option.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Option)var11.getUnfinishedMessage();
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
         if (var1 instanceof Option) {
            return this.mergeFrom((Option)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(Option var1) {
         if (var1 == Option.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            if (var1.hasValue()) {
               this.mergeValue(var1.getValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder mergeValue(Any var1) {
         SingleFieldBuilderV3 var2 = this.valueBuilder_;
         if (var2 == null) {
            Any var3 = this.value_;
            if (var3 != null) {
               this.value_ = Any.newBuilder(var3).mergeFrom(var1).buildPartial();
            } else {
               this.value_ = var1;
            }

            this.onChanged();
         } else {
            var2.mergeFrom(var1);
         }

         return this;
      }

      public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.setField(var1, var2);
      }

      public Builder setName(String var1) {
         Objects.requireNonNull(var1);
         this.name_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setNameBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.name_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         return (Builder)super.setRepeatedField(var1, var2, var3);
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }

      public Builder setValue(Any.Builder var1) {
         SingleFieldBuilderV3 var2 = this.valueBuilder_;
         if (var2 == null) {
            this.value_ = var1.build();
            this.onChanged();
         } else {
            var2.setMessage(var1.build());
         }

         return this;
      }

      public Builder setValue(Any var1) {
         SingleFieldBuilderV3 var2 = this.valueBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.value_ = var1;
            this.onChanged();
         } else {
            var2.setMessage(var1);
         }

         return this;
      }
   }
}
