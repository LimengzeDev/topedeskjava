package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class ListValue extends GeneratedMessageV3 implements ListValueOrBuilder {
   private static final ListValue DEFAULT_INSTANCE = new ListValue();
   private static final Parser<ListValue> PARSER = new AbstractParser<ListValue>() {
      public ListValue parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new ListValue(var1, var2);
      }
   };
   public static final int VALUES_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private List<Value> values_;

   private ListValue() {
      this.memoizedIsInitialized = -1;
      this.values_ = Collections.emptyList();
   }

   private ListValue(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   ListValue(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private ListValue(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   ListValue(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static ListValue getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return StructProto.internal_static_google_protobuf_ListValue_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(ListValue var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static ListValue parseDelimitedFrom(InputStream var0) throws IOException {
      return (ListValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static ListValue parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (ListValue)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static ListValue parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (ListValue)PARSER.parseFrom(var0);
   }

   public static ListValue parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (ListValue)PARSER.parseFrom(var0, var1);
   }

   public static ListValue parseFrom(CodedInputStream var0) throws IOException {
      return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static ListValue parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static ListValue parseFrom(InputStream var0) throws IOException {
      return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static ListValue parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (ListValue)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static ListValue parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (ListValue)PARSER.parseFrom(var0);
   }

   public static ListValue parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (ListValue)PARSER.parseFrom(var0, var1);
   }

   public static ListValue parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (ListValue)PARSER.parseFrom(var0);
   }

   public static ListValue parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (ListValue)PARSER.parseFrom(var0, var1);
   }

   public static Parser<ListValue> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof ListValue)) {
         return super.equals(var1);
      } else {
         ListValue var2 = (ListValue)var1;
         if (!this.getValuesList().equals(var2.getValuesList())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public ListValue getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<ListValue> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         int var2 = 0;

         for(var1 = 0; var2 < this.values_.size(); ++var2) {
            var1 += CodedOutputStream.computeMessageSize(1, (MessageLite)this.values_.get(var2));
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public Value getValues(int var1) {
      return (Value)this.values_.get(var1);
   }

   public int getValuesCount() {
      return this.values_.size();
   }

   public List<Value> getValuesList() {
      return this.values_;
   }

   public ValueOrBuilder getValuesOrBuilder(int var1) {
      return (ValueOrBuilder)this.values_.get(var1);
   }

   public List<? extends ValueOrBuilder> getValuesOrBuilderList() {
      return this.values_;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var2 = 779 + getDescriptor().hashCode();
         int var1 = var2;
         if (this.getValuesCount() > 0) {
            var1 = (var2 * 37 + 1) * 53 + this.getValuesList().hashCode();
         }

         var1 = var1 * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable.ensureFieldAccessorsInitialized(ListValue.class, Builder.class);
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
      return new ListValue();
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
      for(int var2 = 0; var2 < this.values_.size(); ++var2) {
         var1.writeMessage(1, (MessageLite)this.values_.get(var2));
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ListValueOrBuilder {
      private int bitField0_;
      private RepeatedFieldBuilderV3<Value, Value.Builder, ValueOrBuilder> valuesBuilder_;
      private List<Value> values_;

      private Builder() {
         this.values_ = Collections.emptyList();
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.values_ = Collections.emptyList();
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

      private void ensureValuesIsMutable() {
         if ((this.bitField0_ & 1) == 0) {
            this.values_ = new ArrayList(this.values_);
            this.bitField0_ |= 1;
         }

      }

      public static final Descriptors.Descriptor getDescriptor() {
         return StructProto.internal_static_google_protobuf_ListValue_descriptor;
      }

      private RepeatedFieldBuilderV3<Value, Value.Builder, ValueOrBuilder> getValuesFieldBuilder() {
         if (this.valuesBuilder_ == null) {
            List var3 = this.values_;
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            this.valuesBuilder_ = new RepeatedFieldBuilderV3(var3, var2, this.getParentForChildren(), this.isClean());
            this.values_ = null;
         }

         return this.valuesBuilder_;
      }

      private void maybeForceBuilderInitialization() {
         if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            this.getValuesFieldBuilder();
         }

      }

      public Builder addAllValues(Iterable<? extends Value> var1) {
         RepeatedFieldBuilderV3 var2 = this.valuesBuilder_;
         if (var2 == null) {
            this.ensureValuesIsMutable();
            AbstractMessageLite.Builder.addAll(var1, this.values_);
            this.onChanged();
         } else {
            var2.addAllMessages(var1);
         }

         return this;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public Builder addValues(int var1, Value.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.valuesBuilder_;
         if (var3 == null) {
            this.ensureValuesIsMutable();
            this.values_.add(var1, var2.build());
            this.onChanged();
         } else {
            var3.addMessage(var1, var2.build());
         }

         return this;
      }

      public Builder addValues(int var1, Value var2) {
         RepeatedFieldBuilderV3 var3 = this.valuesBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureValuesIsMutable();
            this.values_.add(var1, var2);
            this.onChanged();
         } else {
            var3.addMessage(var1, var2);
         }

         return this;
      }

      public Builder addValues(Value.Builder var1) {
         RepeatedFieldBuilderV3 var2 = this.valuesBuilder_;
         if (var2 == null) {
            this.ensureValuesIsMutable();
            this.values_.add(var1.build());
            this.onChanged();
         } else {
            var2.addMessage(var1.build());
         }

         return this;
      }

      public Builder addValues(Value var1) {
         RepeatedFieldBuilderV3 var2 = this.valuesBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.ensureValuesIsMutable();
            this.values_.add(var1);
            this.onChanged();
         } else {
            var2.addMessage(var1);
         }

         return this;
      }

      public Value.Builder addValuesBuilder() {
         return (Value.Builder)this.getValuesFieldBuilder().addBuilder(Value.getDefaultInstance());
      }

      public Value.Builder addValuesBuilder(int var1) {
         return (Value.Builder)this.getValuesFieldBuilder().addBuilder(var1, Value.getDefaultInstance());
      }

      public ListValue build() {
         ListValue var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public ListValue buildPartial() {
         ListValue var2 = new ListValue(this);
         int var1 = this.bitField0_;
         RepeatedFieldBuilderV3 var3 = this.valuesBuilder_;
         if (var3 == null) {
            if ((var1 & 1) != 0) {
               this.values_ = Collections.unmodifiableList(this.values_);
               this.bitField0_ &= -2;
            }

            var2.values_ = this.values_;
         } else {
            var2.values_ = var3.build();
         }

         this.onBuilt();
         return var2;
      }

      public Builder clear() {
         super.clear();
         RepeatedFieldBuilderV3 var1 = this.valuesBuilder_;
         if (var1 == null) {
            this.values_ = Collections.emptyList();
            this.bitField0_ &= -2;
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearValues() {
         RepeatedFieldBuilderV3 var1 = this.valuesBuilder_;
         if (var1 == null) {
            this.values_ = Collections.emptyList();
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

      public ListValue getDefaultInstanceForType() {
         return ListValue.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return StructProto.internal_static_google_protobuf_ListValue_descriptor;
      }

      public Value getValues(int var1) {
         RepeatedFieldBuilderV3 var2 = this.valuesBuilder_;
         return var2 == null ? (Value)this.values_.get(var1) : (Value)var2.getMessage(var1);
      }

      public Value.Builder getValuesBuilder(int var1) {
         return (Value.Builder)this.getValuesFieldBuilder().getBuilder(var1);
      }

      public List<Value.Builder> getValuesBuilderList() {
         return this.getValuesFieldBuilder().getBuilderList();
      }

      public int getValuesCount() {
         RepeatedFieldBuilderV3 var1 = this.valuesBuilder_;
         return var1 == null ? this.values_.size() : var1.getCount();
      }

      public List<Value> getValuesList() {
         RepeatedFieldBuilderV3 var1 = this.valuesBuilder_;
         return var1 == null ? Collections.unmodifiableList(this.values_) : var1.getMessageList();
      }

      public ValueOrBuilder getValuesOrBuilder(int var1) {
         RepeatedFieldBuilderV3 var2 = this.valuesBuilder_;
         return var2 == null ? (ValueOrBuilder)this.values_.get(var1) : (ValueOrBuilder)var2.getMessageOrBuilder(var1);
      }

      public List<? extends ValueOrBuilder> getValuesOrBuilderList() {
         RepeatedFieldBuilderV3 var1 = this.valuesBuilder_;
         return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.values_);
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return StructProto.internal_static_google_protobuf_ListValue_fieldAccessorTable.ensureFieldAccessorsInitialized(ListValue.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         ListValue var14;
         label101: {
            InvalidProtocolBufferException var13;
            ListValue var15;
            try {
               var14 = (ListValue)ListValue.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (ListValue)var11.getUnfinishedMessage();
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

      public Builder mergeFrom(ListValue var1) {
         if (var1 == ListValue.getDefaultInstance()) {
            return this;
         } else {
            if (this.valuesBuilder_ == null) {
               if (!var1.values_.isEmpty()) {
                  if (this.values_.isEmpty()) {
                     this.values_ = var1.values_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureValuesIsMutable();
                     this.values_.addAll(var1.values_);
                  }

                  this.onChanged();
               }
            } else if (!var1.values_.isEmpty()) {
               if (this.valuesBuilder_.isEmpty()) {
                  this.valuesBuilder_.dispose();
                  RepeatedFieldBuilderV3 var2 = null;
                  this.valuesBuilder_ = null;
                  this.values_ = var1.values_;
                  this.bitField0_ &= -2;
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getValuesFieldBuilder();
                  }

                  this.valuesBuilder_ = var2;
               } else {
                  this.valuesBuilder_.addAllMessages(var1.values_);
               }
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof ListValue) {
            return this.mergeFrom((ListValue)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder removeValues(int var1) {
         RepeatedFieldBuilderV3 var2 = this.valuesBuilder_;
         if (var2 == null) {
            this.ensureValuesIsMutable();
            this.values_.remove(var1);
            this.onChanged();
         } else {
            var2.remove(var1);
         }

         return this;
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

      public Builder setValues(int var1, Value.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.valuesBuilder_;
         if (var3 == null) {
            this.ensureValuesIsMutable();
            this.values_.set(var1, var2.build());
            this.onChanged();
         } else {
            var3.setMessage(var1, var2.build());
         }

         return this;
      }

      public Builder setValues(int var1, Value var2) {
         RepeatedFieldBuilderV3 var3 = this.valuesBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureValuesIsMutable();
            this.values_.set(var1, var2);
            this.onChanged();
         } else {
            var3.setMessage(var1, var2);
         }

         return this;
      }
   }
}
