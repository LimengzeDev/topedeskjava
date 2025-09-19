package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class EnumValue extends GeneratedMessageV3 implements EnumValueOrBuilder {
   private static final EnumValue DEFAULT_INSTANCE = new EnumValue();
   public static final int NAME_FIELD_NUMBER = 1;
   public static final int NUMBER_FIELD_NUMBER = 2;
   public static final int OPTIONS_FIELD_NUMBER = 3;
   private static final Parser<EnumValue> PARSER = new AbstractParser<EnumValue>() {
      public EnumValue parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new EnumValue(var1, var2);
      }
   };
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private volatile Object name_;
   private int number_;
   private List<Option> options_;

   private EnumValue() {
      this.memoizedIsInitialized = -1;
      this.name_ = "";
      this.options_ = Collections.emptyList();
   }

   private EnumValue(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   EnumValue(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private EnumValue(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   EnumValue(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static EnumValue getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return TypeProto.internal_static_google_protobuf_EnumValue_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(EnumValue var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static EnumValue parseDelimitedFrom(InputStream var0) throws IOException {
      return (EnumValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static EnumValue parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (EnumValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static EnumValue parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (EnumValue)PARSER.parseFrom(var0);
   }

   public static EnumValue parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (EnumValue)PARSER.parseFrom(var0, var1);
   }

   public static EnumValue parseFrom(CodedInputStream var0) throws IOException {
      return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static EnumValue parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static EnumValue parseFrom(InputStream var0) throws IOException {
      return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static EnumValue parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (EnumValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static EnumValue parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (EnumValue)PARSER.parseFrom(var0);
   }

   public static EnumValue parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (EnumValue)PARSER.parseFrom(var0, var1);
   }

   public static EnumValue parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (EnumValue)PARSER.parseFrom(var0);
   }

   public static EnumValue parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (EnumValue)PARSER.parseFrom(var0, var1);
   }

   public static Parser<EnumValue> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof EnumValue)) {
         return super.equals(var1);
      } else {
         EnumValue var2 = (EnumValue)var1;
         if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (this.getNumber() != var2.getNumber()) {
            return false;
         } else if (!this.getOptionsList().equals(var2.getOptionsList())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public EnumValue getDefaultInstanceForType() {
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

   public int getNumber() {
      return this.number_;
   }

   public Option getOptions(int var1) {
      return (Option)this.options_.get(var1);
   }

   public int getOptionsCount() {
      return this.options_.size();
   }

   public List<Option> getOptionsList() {
      return this.options_;
   }

   public OptionOrBuilder getOptionsOrBuilder(int var1) {
      return (OptionOrBuilder)this.options_.get(var1);
   }

   public List<? extends OptionOrBuilder> getOptionsOrBuilderList() {
      return this.options_;
   }

   public Parser<EnumValue> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         boolean var6 = this.getNameBytes().isEmpty();
         byte var4 = 0;
         int var2;
         if (!var6) {
            var2 = GeneratedMessageV3.computeStringSize(1, this.name_) + 0;
         } else {
            var2 = 0;
         }

         int var5 = this.number_;
         var1 = var2;
         int var3 = var4;
         if (var5 != 0) {
            var1 = var2 + CodedOutputStream.computeInt32Size(2, var5);
            var3 = var4;
         }

         while(var3 < this.options_.size()) {
            var1 += CodedOutputStream.computeMessageSize(3, (MessageLite)this.options_.get(var3));
            ++var3;
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var2 = ((((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getName().hashCode()) * 37 + 2) * 53 + this.getNumber();
         int var1 = var2;
         if (this.getOptionsCount() > 0) {
            var1 = (var2 * 37 + 3) * 53 + this.getOptionsList().hashCode();
         }

         var1 = var1 * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return TypeProto.internal_static_google_protobuf_EnumValue_fieldAccessorTable.ensureFieldAccessorsInitialized(EnumValue.class, Builder.class);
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
      return new EnumValue();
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

      int var2 = this.number_;
      if (var2 != 0) {
         var1.writeInt32(2, var2);
      }

      for(var2 = 0; var2 < this.options_.size(); ++var2) {
         var1.writeMessage(3, (MessageLite)this.options_.get(var2));
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements EnumValueOrBuilder {
      private int bitField0_;
      private Object name_;
      private int number_;
      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> optionsBuilder_;
      private List<Option> options_;

      private Builder() {
         this.name_ = "";
         this.options_ = Collections.emptyList();
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.name_ = "";
         this.options_ = Collections.emptyList();
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      private void ensureOptionsIsMutable() {
         if ((this.bitField0_ & 1) == 0) {
            this.options_ = new ArrayList(this.options_);
            this.bitField0_ |= 1;
         }

      }

      public static final Descriptors.Descriptor getDescriptor() {
         return TypeProto.internal_static_google_protobuf_EnumValue_descriptor;
      }

      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> getOptionsFieldBuilder() {
         if (this.optionsBuilder_ == null) {
            List var3 = this.options_;
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            this.optionsBuilder_ = new RepeatedFieldBuilderV3(var3, var2, this.getParentForChildren(), this.isClean());
            this.options_ = null;
         }

         return this.optionsBuilder_;
      }

      private void maybeForceBuilderInitialization() {
         if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            this.getOptionsFieldBuilder();
         }

      }

      public Builder addAllOptions(Iterable<? extends Option> var1) {
         RepeatedFieldBuilderV3 var2 = this.optionsBuilder_;
         if (var2 == null) {
            this.ensureOptionsIsMutable();
            AbstractMessageLite.Builder.addAll(var1, this.options_);
            this.onChanged();
         } else {
            var2.addAllMessages(var1);
         }

         return this;
      }

      public Builder addOptions(int var1, Option.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.optionsBuilder_;
         if (var3 == null) {
            this.ensureOptionsIsMutable();
            this.options_.add(var1, var2.build());
            this.onChanged();
         } else {
            var3.addMessage(var1, var2.build());
         }

         return this;
      }

      public Builder addOptions(int var1, Option var2) {
         RepeatedFieldBuilderV3 var3 = this.optionsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureOptionsIsMutable();
            this.options_.add(var1, var2);
            this.onChanged();
         } else {
            var3.addMessage(var1, var2);
         }

         return this;
      }

      public Builder addOptions(Option.Builder var1) {
         RepeatedFieldBuilderV3 var2 = this.optionsBuilder_;
         if (var2 == null) {
            this.ensureOptionsIsMutable();
            this.options_.add(var1.build());
            this.onChanged();
         } else {
            var2.addMessage(var1.build());
         }

         return this;
      }

      public Builder addOptions(Option var1) {
         RepeatedFieldBuilderV3 var2 = this.optionsBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.ensureOptionsIsMutable();
            this.options_.add(var1);
            this.onChanged();
         } else {
            var2.addMessage(var1);
         }

         return this;
      }

      public Option.Builder addOptionsBuilder() {
         return (Option.Builder)this.getOptionsFieldBuilder().addBuilder(Option.getDefaultInstance());
      }

      public Option.Builder addOptionsBuilder(int var1) {
         return (Option.Builder)this.getOptionsFieldBuilder().addBuilder(var1, Option.getDefaultInstance());
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public EnumValue build() {
         EnumValue var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public EnumValue buildPartial() {
         EnumValue var1 = new EnumValue(this);
         var1.name_ = this.name_;
         var1.number_ = this.number_;
         RepeatedFieldBuilderV3 var2 = this.optionsBuilder_;
         if (var2 == null) {
            if ((this.bitField0_ & 1) != 0) {
               this.options_ = Collections.unmodifiableList(this.options_);
               this.bitField0_ &= -2;
            }

            var1.options_ = this.options_;
         } else {
            var1.options_ = var2.build();
         }

         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.name_ = "";
         this.number_ = 0;
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         if (var1 == null) {
            this.options_ = Collections.emptyList();
            this.bitField0_ &= -2;
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearName() {
         this.name_ = EnumValue.getDefaultInstance().getName();
         this.onChanged();
         return this;
      }

      public Builder clearNumber() {
         this.number_ = 0;
         this.onChanged();
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearOptions() {
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         if (var1 == null) {
            this.options_ = Collections.emptyList();
            this.bitField0_ &= -2;
            this.onChanged();
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public EnumValue getDefaultInstanceForType() {
         return EnumValue.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return TypeProto.internal_static_google_protobuf_EnumValue_descriptor;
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

      public int getNumber() {
         return this.number_;
      }

      public Option getOptions(int var1) {
         RepeatedFieldBuilderV3 var2 = this.optionsBuilder_;
         return var2 == null ? (Option)this.options_.get(var1) : (Option)var2.getMessage(var1);
      }

      public Option.Builder getOptionsBuilder(int var1) {
         return (Option.Builder)this.getOptionsFieldBuilder().getBuilder(var1);
      }

      public List<Option.Builder> getOptionsBuilderList() {
         return this.getOptionsFieldBuilder().getBuilderList();
      }

      public int getOptionsCount() {
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         return var1 == null ? this.options_.size() : var1.getCount();
      }

      public List<Option> getOptionsList() {
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         return var1 == null ? Collections.unmodifiableList(this.options_) : var1.getMessageList();
      }

      public OptionOrBuilder getOptionsOrBuilder(int var1) {
         RepeatedFieldBuilderV3 var2 = this.optionsBuilder_;
         return var2 == null ? (OptionOrBuilder)this.options_.get(var1) : (OptionOrBuilder)var2.getMessageOrBuilder(var1);
      }

      public List<? extends OptionOrBuilder> getOptionsOrBuilderList() {
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.options_);
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return TypeProto.internal_static_google_protobuf_EnumValue_fieldAccessorTable.ensureFieldAccessorsInitialized(EnumValue.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         EnumValue var14;
         label101: {
            InvalidProtocolBufferException var13;
            EnumValue var15;
            try {
               var14 = (EnumValue)EnumValue.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (EnumValue)var11.getUnfinishedMessage();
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

      public Builder mergeFrom(EnumValue var1) {
         if (var1 == EnumValue.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            if (var1.getNumber() != 0) {
               this.setNumber(var1.getNumber());
            }

            if (this.optionsBuilder_ == null) {
               if (!var1.options_.isEmpty()) {
                  if (this.options_.isEmpty()) {
                     this.options_ = var1.options_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureOptionsIsMutable();
                     this.options_.addAll(var1.options_);
                  }

                  this.onChanged();
               }
            } else if (!var1.options_.isEmpty()) {
               if (this.optionsBuilder_.isEmpty()) {
                  this.optionsBuilder_.dispose();
                  RepeatedFieldBuilderV3 var2 = null;
                  this.optionsBuilder_ = null;
                  this.options_ = var1.options_;
                  this.bitField0_ &= -2;
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getOptionsFieldBuilder();
                  }

                  this.optionsBuilder_ = var2;
               } else {
                  this.optionsBuilder_.addAllMessages(var1.options_);
               }
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof EnumValue) {
            return this.mergeFrom((EnumValue)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder removeOptions(int var1) {
         RepeatedFieldBuilderV3 var2 = this.optionsBuilder_;
         if (var2 == null) {
            this.ensureOptionsIsMutable();
            this.options_.remove(var1);
            this.onChanged();
         } else {
            var2.remove(var1);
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

      public Builder setNumber(int var1) {
         this.number_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setOptions(int var1, Option.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.optionsBuilder_;
         if (var3 == null) {
            this.ensureOptionsIsMutable();
            this.options_.set(var1, var2.build());
            this.onChanged();
         } else {
            var3.setMessage(var1, var2.build());
         }

         return this;
      }

      public Builder setOptions(int var1, Option var2) {
         RepeatedFieldBuilderV3 var3 = this.optionsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureOptionsIsMutable();
            this.options_.set(var1, var2);
            this.onChanged();
         } else {
            var3.setMessage(var1, var2);
         }

         return this;
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         return (Builder)super.setRepeatedField(var1, var2, var3);
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }
   }
}
