package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Field extends GeneratedMessageV3 implements FieldOrBuilder {
   public static final int CARDINALITY_FIELD_NUMBER = 2;
   private static final Field DEFAULT_INSTANCE = new Field();
   public static final int DEFAULT_VALUE_FIELD_NUMBER = 11;
   public static final int JSON_NAME_FIELD_NUMBER = 10;
   public static final int KIND_FIELD_NUMBER = 1;
   public static final int NAME_FIELD_NUMBER = 4;
   public static final int NUMBER_FIELD_NUMBER = 3;
   public static final int ONEOF_INDEX_FIELD_NUMBER = 7;
   public static final int OPTIONS_FIELD_NUMBER = 9;
   public static final int PACKED_FIELD_NUMBER = 8;
   private static final Parser<Field> PARSER = new AbstractParser<Field>() {
      public Field parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Field(var1, var2);
      }
   };
   public static final int TYPE_URL_FIELD_NUMBER = 6;
   private static final long serialVersionUID = 0L;
   private int cardinality_;
   private volatile Object defaultValue_;
   private volatile Object jsonName_;
   private int kind_;
   private byte memoizedIsInitialized;
   private volatile Object name_;
   private int number_;
   private int oneofIndex_;
   private List<Option> options_;
   private boolean packed_;
   private volatile Object typeUrl_;

   private Field() {
      this.memoizedIsInitialized = -1;
      this.kind_ = 0;
      this.cardinality_ = 0;
      this.name_ = "";
      this.typeUrl_ = "";
      this.options_ = Collections.emptyList();
      this.jsonName_ = "";
      this.defaultValue_ = "";
   }

   private Field(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Field(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Field(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Field(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Field getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return TypeProto.internal_static_google_protobuf_Field_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Field var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Field parseDelimitedFrom(InputStream var0) throws IOException {
      return (Field)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Field parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Field)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Field parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Field)PARSER.parseFrom(var0);
   }

   public static Field parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Field)PARSER.parseFrom(var0, var1);
   }

   public static Field parseFrom(CodedInputStream var0) throws IOException {
      return (Field)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Field parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Field)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Field parseFrom(InputStream var0) throws IOException {
      return (Field)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Field parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Field)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Field parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Field)PARSER.parseFrom(var0);
   }

   public static Field parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Field)PARSER.parseFrom(var0, var1);
   }

   public static Field parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Field)PARSER.parseFrom(var0);
   }

   public static Field parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Field)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Field> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Field)) {
         return super.equals(var1);
      } else {
         Field var2 = (Field)var1;
         if (this.kind_ != var2.kind_) {
            return false;
         } else if (this.cardinality_ != var2.cardinality_) {
            return false;
         } else if (this.getNumber() != var2.getNumber()) {
            return false;
         } else if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (!this.getTypeUrl().equals(var2.getTypeUrl())) {
            return false;
         } else if (this.getOneofIndex() != var2.getOneofIndex()) {
            return false;
         } else if (this.getPacked() != var2.getPacked()) {
            return false;
         } else if (!this.getOptionsList().equals(var2.getOptionsList())) {
            return false;
         } else if (!this.getJsonName().equals(var2.getJsonName())) {
            return false;
         } else if (!this.getDefaultValue().equals(var2.getDefaultValue())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Cardinality getCardinality() {
      Cardinality var2 = Field.Cardinality.valueOf(this.cardinality_);
      Cardinality var1 = var2;
      if (var2 == null) {
         var1 = Field.Cardinality.UNRECOGNIZED;
      }

      return var1;
   }

   public int getCardinalityValue() {
      return this.cardinality_;
   }

   public Field getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public String getDefaultValue() {
      Object var1 = this.defaultValue_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.defaultValue_ = var2;
         return var2;
      }
   }

   public ByteString getDefaultValueBytes() {
      Object var1 = this.defaultValue_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.defaultValue_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
   }

   public String getJsonName() {
      Object var1 = this.jsonName_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.jsonName_ = var2;
         return var2;
      }
   }

   public ByteString getJsonNameBytes() {
      Object var1 = this.jsonName_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.jsonName_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
   }

   public Kind getKind() {
      Kind var2 = Field.Kind.valueOf(this.kind_);
      Kind var1 = var2;
      if (var2 == null) {
         var1 = Field.Kind.UNRECOGNIZED;
      }

      return var1;
   }

   public int getKindValue() {
      return this.kind_;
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

   public int getOneofIndex() {
      return this.oneofIndex_;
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

   public boolean getPacked() {
      return this.packed_;
   }

   public Parser<Field> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         int var2 = this.kind_;
         var1 = Field.Kind.TYPE_UNKNOWN.getNumber();
         byte var4 = 0;
         if (var2 != var1) {
            var2 = CodedOutputStream.computeEnumSize(1, this.kind_) + 0;
         } else {
            var2 = 0;
         }

         var1 = var2;
         if (this.cardinality_ != Field.Cardinality.CARDINALITY_UNKNOWN.getNumber()) {
            var1 = var2 + CodedOutputStream.computeEnumSize(2, this.cardinality_);
         }

         int var3 = this.number_;
         var2 = var1;
         if (var3 != 0) {
            var2 = var1 + CodedOutputStream.computeInt32Size(3, var3);
         }

         var3 = var2;
         if (!this.getNameBytes().isEmpty()) {
            var3 = var2 + GeneratedMessageV3.computeStringSize(4, this.name_);
         }

         var1 = var3;
         if (!this.getTypeUrlBytes().isEmpty()) {
            var1 = var3 + GeneratedMessageV3.computeStringSize(6, this.typeUrl_);
         }

         var3 = this.oneofIndex_;
         var2 = var1;
         if (var3 != 0) {
            var2 = var1 + CodedOutputStream.computeInt32Size(7, var3);
         }

         boolean var5 = this.packed_;
         var1 = var2;
         var3 = var4;
         if (var5) {
            var1 = var2 + CodedOutputStream.computeBoolSize(8, var5);
            var3 = var4;
         }

         while(var3 < this.options_.size()) {
            var1 += CodedOutputStream.computeMessageSize(9, (MessageLite)this.options_.get(var3));
            ++var3;
         }

         var2 = var1;
         if (!this.getJsonNameBytes().isEmpty()) {
            var2 = var1 + GeneratedMessageV3.computeStringSize(10, this.jsonName_);
         }

         var1 = var2;
         if (!this.getDefaultValueBytes().isEmpty()) {
            var1 = var2 + GeneratedMessageV3.computeStringSize(11, this.defaultValue_);
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public String getTypeUrl() {
      Object var1 = this.typeUrl_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.typeUrl_ = var2;
         return var2;
      }
   }

   public ByteString getTypeUrlBytes() {
      Object var1 = this.typeUrl_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.typeUrl_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var2 = ((((((((((((((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.kind_) * 37 + 2) * 53 + this.cardinality_) * 37 + 3) * 53 + this.getNumber()) * 37 + 4) * 53 + this.getName().hashCode()) * 37 + 6) * 53 + this.getTypeUrl().hashCode()) * 37 + 7) * 53 + this.getOneofIndex()) * 37 + 8) * 53 + Internal.hashBoolean(this.getPacked());
         int var1 = var2;
         if (this.getOptionsCount() > 0) {
            var1 = (var2 * 37 + 9) * 53 + this.getOptionsList().hashCode();
         }

         var1 = ((((var1 * 37 + 10) * 53 + this.getJsonName().hashCode()) * 37 + 11) * 53 + this.getDefaultValue().hashCode()) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return TypeProto.internal_static_google_protobuf_Field_fieldAccessorTable.ensureFieldAccessorsInitialized(Field.class, Builder.class);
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
      return new Field();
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
      if (this.kind_ != Field.Kind.TYPE_UNKNOWN.getNumber()) {
         var1.writeEnum(1, this.kind_);
      }

      if (this.cardinality_ != Field.Cardinality.CARDINALITY_UNKNOWN.getNumber()) {
         var1.writeEnum(2, this.cardinality_);
      }

      int var2 = this.number_;
      if (var2 != 0) {
         var1.writeInt32(3, var2);
      }

      if (!this.getNameBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 4, this.name_);
      }

      if (!this.getTypeUrlBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 6, this.typeUrl_);
      }

      var2 = this.oneofIndex_;
      if (var2 != 0) {
         var1.writeInt32(7, var2);
      }

      boolean var3 = this.packed_;
      if (var3) {
         var1.writeBool(8, var3);
      }

      for(var2 = 0; var2 < this.options_.size(); ++var2) {
         var1.writeMessage(9, (MessageLite)this.options_.get(var2));
      }

      if (!this.getJsonNameBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 10, this.jsonName_);
      }

      if (!this.getDefaultValueBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 11, this.defaultValue_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FieldOrBuilder {
      private int bitField0_;
      private int cardinality_;
      private Object defaultValue_;
      private Object jsonName_;
      private int kind_;
      private Object name_;
      private int number_;
      private int oneofIndex_;
      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> optionsBuilder_;
      private List<Option> options_;
      private boolean packed_;
      private Object typeUrl_;

      private Builder() {
         this.kind_ = 0;
         this.cardinality_ = 0;
         this.name_ = "";
         this.typeUrl_ = "";
         this.options_ = Collections.emptyList();
         this.jsonName_ = "";
         this.defaultValue_ = "";
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.kind_ = 0;
         this.cardinality_ = 0;
         this.name_ = "";
         this.typeUrl_ = "";
         this.options_ = Collections.emptyList();
         this.jsonName_ = "";
         this.defaultValue_ = "";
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
         return TypeProto.internal_static_google_protobuf_Field_descriptor;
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

      public Field build() {
         Field var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Field buildPartial() {
         Field var1 = new Field(this);
         var1.kind_ = this.kind_;
         var1.cardinality_ = this.cardinality_;
         var1.number_ = this.number_;
         var1.name_ = this.name_;
         var1.typeUrl_ = this.typeUrl_;
         var1.oneofIndex_ = this.oneofIndex_;
         var1.packed_ = this.packed_;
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

         var1.jsonName_ = this.jsonName_;
         var1.defaultValue_ = this.defaultValue_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.kind_ = 0;
         this.cardinality_ = 0;
         this.number_ = 0;
         this.name_ = "";
         this.typeUrl_ = "";
         this.oneofIndex_ = 0;
         this.packed_ = false;
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         if (var1 == null) {
            this.options_ = Collections.emptyList();
            this.bitField0_ &= -2;
         } else {
            var1.clear();
         }

         this.jsonName_ = "";
         this.defaultValue_ = "";
         return this;
      }

      public Builder clearCardinality() {
         this.cardinality_ = 0;
         this.onChanged();
         return this;
      }

      public Builder clearDefaultValue() {
         this.defaultValue_ = Field.getDefaultInstance().getDefaultValue();
         this.onChanged();
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearJsonName() {
         this.jsonName_ = Field.getDefaultInstance().getJsonName();
         this.onChanged();
         return this;
      }

      public Builder clearKind() {
         this.kind_ = 0;
         this.onChanged();
         return this;
      }

      public Builder clearName() {
         this.name_ = Field.getDefaultInstance().getName();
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

      public Builder clearOneofIndex() {
         this.oneofIndex_ = 0;
         this.onChanged();
         return this;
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

      public Builder clearPacked() {
         this.packed_ = false;
         this.onChanged();
         return this;
      }

      public Builder clearTypeUrl() {
         this.typeUrl_ = Field.getDefaultInstance().getTypeUrl();
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public Cardinality getCardinality() {
         Cardinality var2 = Field.Cardinality.valueOf(this.cardinality_);
         Cardinality var1 = var2;
         if (var2 == null) {
            var1 = Field.Cardinality.UNRECOGNIZED;
         }

         return var1;
      }

      public int getCardinalityValue() {
         return this.cardinality_;
      }

      public Field getDefaultInstanceForType() {
         return Field.getDefaultInstance();
      }

      public String getDefaultValue() {
         Object var1 = this.defaultValue_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.defaultValue_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getDefaultValueBytes() {
         Object var1 = this.defaultValue_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.defaultValue_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return TypeProto.internal_static_google_protobuf_Field_descriptor;
      }

      public String getJsonName() {
         Object var1 = this.jsonName_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.jsonName_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getJsonNameBytes() {
         Object var1 = this.jsonName_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.jsonName_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public Kind getKind() {
         Kind var2 = Field.Kind.valueOf(this.kind_);
         Kind var1 = var2;
         if (var2 == null) {
            var1 = Field.Kind.UNRECOGNIZED;
         }

         return var1;
      }

      public int getKindValue() {
         return this.kind_;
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

      public int getOneofIndex() {
         return this.oneofIndex_;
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

      public boolean getPacked() {
         return this.packed_;
      }

      public String getTypeUrl() {
         Object var1 = this.typeUrl_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.typeUrl_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getTypeUrlBytes() {
         Object var1 = this.typeUrl_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.typeUrl_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return TypeProto.internal_static_google_protobuf_Field_fieldAccessorTable.ensureFieldAccessorsInitialized(Field.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Field var14;
         label101: {
            InvalidProtocolBufferException var13;
            Field var15;
            try {
               var14 = (Field)Field.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Field)var11.getUnfinishedMessage();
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

      public Builder mergeFrom(Field var1) {
         if (var1 == Field.getDefaultInstance()) {
            return this;
         } else {
            if (var1.kind_ != 0) {
               this.setKindValue(var1.getKindValue());
            }

            if (var1.cardinality_ != 0) {
               this.setCardinalityValue(var1.getCardinalityValue());
            }

            if (var1.getNumber() != 0) {
               this.setNumber(var1.getNumber());
            }

            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            if (!var1.getTypeUrl().isEmpty()) {
               this.typeUrl_ = var1.typeUrl_;
               this.onChanged();
            }

            if (var1.getOneofIndex() != 0) {
               this.setOneofIndex(var1.getOneofIndex());
            }

            if (var1.getPacked()) {
               this.setPacked(var1.getPacked());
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

            if (!var1.getJsonName().isEmpty()) {
               this.jsonName_ = var1.jsonName_;
               this.onChanged();
            }

            if (!var1.getDefaultValue().isEmpty()) {
               this.defaultValue_ = var1.defaultValue_;
               this.onChanged();
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof Field) {
            return this.mergeFrom((Field)var1);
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

      public Builder setCardinality(Cardinality var1) {
         Objects.requireNonNull(var1);
         this.cardinality_ = var1.getNumber();
         this.onChanged();
         return this;
      }

      public Builder setCardinalityValue(int var1) {
         this.cardinality_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setDefaultValue(String var1) {
         Objects.requireNonNull(var1);
         this.defaultValue_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setDefaultValueBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.defaultValue_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.setField(var1, var2);
      }

      public Builder setJsonName(String var1) {
         Objects.requireNonNull(var1);
         this.jsonName_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setJsonNameBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.jsonName_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setKind(Kind var1) {
         Objects.requireNonNull(var1);
         this.kind_ = var1.getNumber();
         this.onChanged();
         return this;
      }

      public Builder setKindValue(int var1) {
         this.kind_ = var1;
         this.onChanged();
         return this;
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

      public Builder setOneofIndex(int var1) {
         this.oneofIndex_ = var1;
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

      public Builder setPacked(boolean var1) {
         this.packed_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         return (Builder)super.setRepeatedField(var1, var2, var3);
      }

      public Builder setTypeUrl(String var1) {
         Objects.requireNonNull(var1);
         this.typeUrl_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setTypeUrlBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.typeUrl_ = var1;
         this.onChanged();
         return this;
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }
   }

   public static enum Cardinality implements ProtocolMessageEnum {
      private static final Cardinality[] $VALUES;
      CARDINALITY_OPTIONAL;

      public static final int CARDINALITY_OPTIONAL_VALUE = 1;
      CARDINALITY_REPEATED;

      public static final int CARDINALITY_REPEATED_VALUE = 3;
      CARDINALITY_REQUIRED;

      public static final int CARDINALITY_REQUIRED_VALUE = 2;
      CARDINALITY_UNKNOWN;

      public static final int CARDINALITY_UNKNOWN_VALUE = 0;
      UNRECOGNIZED;

      private static final Cardinality[] VALUES;
      private static final Internal.EnumLiteMap<Cardinality> internalValueMap;
      private final int value;

      static {
         Cardinality var4 = new Cardinality("CARDINALITY_UNKNOWN", 0, 0);
         CARDINALITY_UNKNOWN = var4;
         Cardinality var3 = new Cardinality("CARDINALITY_OPTIONAL", 1, 1);
         CARDINALITY_OPTIONAL = var3;
         Cardinality var0 = new Cardinality("CARDINALITY_REQUIRED", 2, 2);
         CARDINALITY_REQUIRED = var0;
         Cardinality var1 = new Cardinality("CARDINALITY_REPEATED", 3, 3);
         CARDINALITY_REPEATED = var1;
         Cardinality var2 = new Cardinality("UNRECOGNIZED", 4, -1);
         UNRECOGNIZED = var2;
         $VALUES = new Cardinality[]{var4, var3, var0, var1, var2};
         internalValueMap = new Internal.EnumLiteMap<Cardinality>() {
            public Cardinality findValueByNumber(int var1) {
               return Field.Cardinality.forNumber(var1);
            }
         };
         VALUES = values();
      }

      private Cardinality(int var3) {
         this.value = var3;
      }

      public static Cardinality forNumber(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  return var0 != 3 ? null : CARDINALITY_REPEATED;
               } else {
                  return CARDINALITY_REQUIRED;
               }
            } else {
               return CARDINALITY_OPTIONAL;
            }
         } else {
            return CARDINALITY_UNKNOWN;
         }
      }

      public static final Descriptors.EnumDescriptor getDescriptor() {
         return (Descriptors.EnumDescriptor)Field.getDescriptor().getEnumTypes().get(1);
      }

      public static Internal.EnumLiteMap<Cardinality> internalGetValueMap() {
         return internalValueMap;
      }

      @Deprecated
      public static Cardinality valueOf(int var0) {
         return forNumber(var0);
      }

      public static Cardinality valueOf(Descriptors.EnumValueDescriptor var0) {
         if (var0.getType() == getDescriptor()) {
            return var0.getIndex() == -1 ? UNRECOGNIZED : VALUES[var0.getIndex()];
         } else {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
         }
      }

      public final Descriptors.EnumDescriptor getDescriptorForType() {
         return getDescriptor();
      }

      public final int getNumber() {
         if (this != UNRECOGNIZED) {
            return this.value;
         } else {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
         }
      }

      public final Descriptors.EnumValueDescriptor getValueDescriptor() {
         if (this != UNRECOGNIZED) {
            return (Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(this.ordinal());
         } else {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
         }
      }
   }

   public static enum Kind implements ProtocolMessageEnum {
      private static final Kind[] $VALUES;
      TYPE_BOOL;

      public static final int TYPE_BOOL_VALUE = 8;
      TYPE_BYTES;

      public static final int TYPE_BYTES_VALUE = 12;
      TYPE_DOUBLE;

      public static final int TYPE_DOUBLE_VALUE = 1;
      TYPE_ENUM;

      public static final int TYPE_ENUM_VALUE = 14;
      TYPE_FIXED32;

      public static final int TYPE_FIXED32_VALUE = 7;
      TYPE_FIXED64;

      public static final int TYPE_FIXED64_VALUE = 6;
      TYPE_FLOAT;

      public static final int TYPE_FLOAT_VALUE = 2;
      TYPE_GROUP;

      public static final int TYPE_GROUP_VALUE = 10;
      TYPE_INT32;

      public static final int TYPE_INT32_VALUE = 5;
      TYPE_INT64;

      public static final int TYPE_INT64_VALUE = 3;
      TYPE_MESSAGE;

      public static final int TYPE_MESSAGE_VALUE = 11;
      TYPE_SFIXED32;

      public static final int TYPE_SFIXED32_VALUE = 15;
      TYPE_SFIXED64;

      public static final int TYPE_SFIXED64_VALUE = 16;
      TYPE_SINT32;

      public static final int TYPE_SINT32_VALUE = 17;
      TYPE_SINT64;

      public static final int TYPE_SINT64_VALUE = 18;
      TYPE_STRING;

      public static final int TYPE_STRING_VALUE = 9;
      TYPE_UINT32;

      public static final int TYPE_UINT32_VALUE = 13;
      TYPE_UINT64;

      public static final int TYPE_UINT64_VALUE = 4;
      TYPE_UNKNOWN;

      public static final int TYPE_UNKNOWN_VALUE = 0;
      UNRECOGNIZED;

      private static final Kind[] VALUES;
      private static final Internal.EnumLiteMap<Kind> internalValueMap;
      private final int value;

      static {
         Kind var0 = new Kind("TYPE_UNKNOWN", 0, 0);
         TYPE_UNKNOWN = var0;
         Kind var6 = new Kind("TYPE_DOUBLE", 1, 1);
         TYPE_DOUBLE = var6;
         Kind var17 = new Kind("TYPE_FLOAT", 2, 2);
         TYPE_FLOAT = var17;
         Kind var4 = new Kind("TYPE_INT64", 3, 3);
         TYPE_INT64 = var4;
         Kind var15 = new Kind("TYPE_UINT64", 4, 4);
         TYPE_UINT64 = var15;
         Kind var16 = new Kind("TYPE_INT32", 5, 5);
         TYPE_INT32 = var16;
         Kind var1 = new Kind("TYPE_FIXED64", 6, 6);
         TYPE_FIXED64 = var1;
         Kind var5 = new Kind("TYPE_FIXED32", 7, 7);
         TYPE_FIXED32 = var5;
         Kind var13 = new Kind("TYPE_BOOL", 8, 8);
         TYPE_BOOL = var13;
         Kind var10 = new Kind("TYPE_STRING", 9, 9);
         TYPE_STRING = var10;
         Kind var12 = new Kind("TYPE_GROUP", 10, 10);
         TYPE_GROUP = var12;
         Kind var14 = new Kind("TYPE_MESSAGE", 11, 11);
         TYPE_MESSAGE = var14;
         Kind var18 = new Kind("TYPE_BYTES", 12, 12);
         TYPE_BYTES = var18;
         Kind var19 = new Kind("TYPE_UINT32", 13, 13);
         TYPE_UINT32 = var19;
         Kind var2 = new Kind("TYPE_ENUM", 14, 14);
         TYPE_ENUM = var2;
         Kind var11 = new Kind("TYPE_SFIXED32", 15, 15);
         TYPE_SFIXED32 = var11;
         Kind var3 = new Kind("TYPE_SFIXED64", 16, 16);
         TYPE_SFIXED64 = var3;
         Kind var7 = new Kind("TYPE_SINT32", 17, 17);
         TYPE_SINT32 = var7;
         Kind var8 = new Kind("TYPE_SINT64", 18, 18);
         TYPE_SINT64 = var8;
         Kind var9 = new Kind("UNRECOGNIZED", 19, -1);
         UNRECOGNIZED = var9;
         $VALUES = new Kind[]{var0, var6, var17, var4, var15, var16, var1, var5, var13, var10, var12, var14, var18, var19, var2, var11, var3, var7, var8, var9};
         internalValueMap = new Internal.EnumLiteMap<Kind>() {
            public Kind findValueByNumber(int var1) {
               return Field.Kind.forNumber(var1);
            }
         };
         VALUES = values();
      }

      private Kind(int var3) {
         this.value = var3;
      }

      public static Kind forNumber(int var0) {
         switch (var0) {
            case 0:
               return TYPE_UNKNOWN;
            case 1:
               return TYPE_DOUBLE;
            case 2:
               return TYPE_FLOAT;
            case 3:
               return TYPE_INT64;
            case 4:
               return TYPE_UINT64;
            case 5:
               return TYPE_INT32;
            case 6:
               return TYPE_FIXED64;
            case 7:
               return TYPE_FIXED32;
            case 8:
               return TYPE_BOOL;
            case 9:
               return TYPE_STRING;
            case 10:
               return TYPE_GROUP;
            case 11:
               return TYPE_MESSAGE;
            case 12:
               return TYPE_BYTES;
            case 13:
               return TYPE_UINT32;
            case 14:
               return TYPE_ENUM;
            case 15:
               return TYPE_SFIXED32;
            case 16:
               return TYPE_SFIXED64;
            case 17:
               return TYPE_SINT32;
            case 18:
               return TYPE_SINT64;
            default:
               return null;
         }
      }

      public static final Descriptors.EnumDescriptor getDescriptor() {
         return (Descriptors.EnumDescriptor)Field.getDescriptor().getEnumTypes().get(0);
      }

      public static Internal.EnumLiteMap<Kind> internalGetValueMap() {
         return internalValueMap;
      }

      @Deprecated
      public static Kind valueOf(int var0) {
         return forNumber(var0);
      }

      public static Kind valueOf(Descriptors.EnumValueDescriptor var0) {
         if (var0.getType() == getDescriptor()) {
            return var0.getIndex() == -1 ? UNRECOGNIZED : VALUES[var0.getIndex()];
         } else {
            throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
         }
      }

      public final Descriptors.EnumDescriptor getDescriptorForType() {
         return getDescriptor();
      }

      public final int getNumber() {
         if (this != UNRECOGNIZED) {
            return this.value;
         } else {
            throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
         }
      }

      public final Descriptors.EnumValueDescriptor getValueDescriptor() {
         if (this != UNRECOGNIZED) {
            return (Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(this.ordinal());
         } else {
            throw new IllegalStateException("Can't get the descriptor of an unrecognized enum value.");
         }
      }
   }
}
