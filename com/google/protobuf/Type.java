package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Type extends GeneratedMessageV3 implements TypeOrBuilder {
   private static final Type DEFAULT_INSTANCE = new Type();
   public static final int FIELDS_FIELD_NUMBER = 2;
   public static final int NAME_FIELD_NUMBER = 1;
   public static final int ONEOFS_FIELD_NUMBER = 3;
   public static final int OPTIONS_FIELD_NUMBER = 4;
   private static final Parser<Type> PARSER = new AbstractParser<Type>() {
      public Type parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Type(var1, var2);
      }
   };
   public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
   public static final int SYNTAX_FIELD_NUMBER = 6;
   private static final long serialVersionUID = 0L;
   private List<Field> fields_;
   private byte memoizedIsInitialized;
   private volatile Object name_;
   private LazyStringList oneofs_;
   private List<Option> options_;
   private SourceContext sourceContext_;
   private int syntax_;

   private Type() {
      this.memoizedIsInitialized = -1;
      this.name_ = "";
      this.fields_ = Collections.emptyList();
      this.oneofs_ = LazyStringArrayList.EMPTY;
      this.options_ = Collections.emptyList();
      this.syntax_ = 0;
   }

   private Type(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Type(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Type(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Type(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Type getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return TypeProto.internal_static_google_protobuf_Type_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Type var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Type parseDelimitedFrom(InputStream var0) throws IOException {
      return (Type)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Type parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Type)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Type parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Type)PARSER.parseFrom(var0);
   }

   public static Type parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Type)PARSER.parseFrom(var0, var1);
   }

   public static Type parseFrom(CodedInputStream var0) throws IOException {
      return (Type)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Type parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Type)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Type parseFrom(InputStream var0) throws IOException {
      return (Type)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Type parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Type)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Type parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Type)PARSER.parseFrom(var0);
   }

   public static Type parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Type)PARSER.parseFrom(var0, var1);
   }

   public static Type parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Type)PARSER.parseFrom(var0);
   }

   public static Type parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Type)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Type> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Type)) {
         return super.equals(var1);
      } else {
         Type var2 = (Type)var1;
         if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (!this.getFieldsList().equals(var2.getFieldsList())) {
            return false;
         } else if (!this.getOneofsList().equals(var2.getOneofsList())) {
            return false;
         } else if (!this.getOptionsList().equals(var2.getOptionsList())) {
            return false;
         } else if (this.hasSourceContext() != var2.hasSourceContext()) {
            return false;
         } else if (this.hasSourceContext() && !this.getSourceContext().equals(var2.getSourceContext())) {
            return false;
         } else if (this.syntax_ != var2.syntax_) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Type getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Field getFields(int var1) {
      return (Field)this.fields_.get(var1);
   }

   public int getFieldsCount() {
      return this.fields_.size();
   }

   public List<Field> getFieldsList() {
      return this.fields_;
   }

   public FieldOrBuilder getFieldsOrBuilder(int var1) {
      return (FieldOrBuilder)this.fields_.get(var1);
   }

   public List<? extends FieldOrBuilder> getFieldsOrBuilderList() {
      return this.fields_;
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

   public String getOneofs(int var1) {
      return (String)this.oneofs_.get(var1);
   }

   public ByteString getOneofsBytes(int var1) {
      return this.oneofs_.getByteString(var1);
   }

   public int getOneofsCount() {
      return this.oneofs_.size();
   }

   public ProtocolStringList getOneofsList() {
      return this.oneofs_;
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

   public Parser<Type> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         boolean var5 = this.getNameBytes().isEmpty();
         byte var4 = 0;
         if (!var5) {
            var1 = GeneratedMessageV3.computeStringSize(1, this.name_) + 0;
         } else {
            var1 = 0;
         }

         int var2;
         for(var2 = 0; var2 < this.fields_.size(); ++var2) {
            var1 += CodedOutputStream.computeMessageSize(2, (MessageLite)this.fields_.get(var2));
         }

         var2 = 0;

         int var3;
         for(var3 = 0; var2 < this.oneofs_.size(); ++var2) {
            var3 += computeStringSizeNoTag(this.oneofs_.getRaw(var2));
         }

         var1 = var1 + var3 + this.getOneofsList().size() * 1;

         for(var2 = var4; var2 < this.options_.size(); ++var2) {
            var1 += CodedOutputStream.computeMessageSize(4, (MessageLite)this.options_.get(var2));
         }

         var2 = var1;
         if (this.sourceContext_ != null) {
            var2 = var1 + CodedOutputStream.computeMessageSize(5, this.getSourceContext());
         }

         var1 = var2;
         if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            var1 = var2 + CodedOutputStream.computeEnumSize(6, this.syntax_);
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public SourceContext getSourceContext() {
      SourceContext var2 = this.sourceContext_;
      SourceContext var1 = var2;
      if (var2 == null) {
         var1 = SourceContext.getDefaultInstance();
      }

      return var1;
   }

   public SourceContextOrBuilder getSourceContextOrBuilder() {
      return this.getSourceContext();
   }

   public Syntax getSyntax() {
      Syntax var2 = Syntax.valueOf(this.syntax_);
      Syntax var1 = var2;
      if (var2 == null) {
         var1 = Syntax.UNRECOGNIZED;
      }

      return var1;
   }

   public int getSyntaxValue() {
      return this.syntax_;
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public boolean hasSourceContext() {
      boolean var1;
      if (this.sourceContext_ != null) {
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
         int var1 = ((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getName().hashCode();
         int var2 = var1;
         if (this.getFieldsCount() > 0) {
            var2 = (var1 * 37 + 2) * 53 + this.getFieldsList().hashCode();
         }

         var1 = var2;
         if (this.getOneofsCount() > 0) {
            var1 = (var2 * 37 + 3) * 53 + this.getOneofsList().hashCode();
         }

         var2 = var1;
         if (this.getOptionsCount() > 0) {
            var2 = (var1 * 37 + 4) * 53 + this.getOptionsList().hashCode();
         }

         var1 = var2;
         if (this.hasSourceContext()) {
            var1 = (var2 * 37 + 5) * 53 + this.getSourceContext().hashCode();
         }

         var1 = ((var1 * 37 + 6) * 53 + this.syntax_) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return TypeProto.internal_static_google_protobuf_Type_fieldAccessorTable.ensureFieldAccessorsInitialized(Type.class, Builder.class);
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
      return new Type();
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

      byte var4 = 0;

      int var2;
      for(var2 = 0; var2 < this.fields_.size(); ++var2) {
         var1.writeMessage(2, (MessageLite)this.fields_.get(var2));
      }

      int var3 = 0;

      while(true) {
         var2 = var4;
         if (var3 >= this.oneofs_.size()) {
            while(var2 < this.options_.size()) {
               var1.writeMessage(4, (MessageLite)this.options_.get(var2));
               ++var2;
            }

            if (this.sourceContext_ != null) {
               var1.writeMessage(5, this.getSourceContext());
            }

            if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
               var1.writeEnum(6, this.syntax_);
            }

            this.unknownFields.writeTo(var1);
            return;
         }

         GeneratedMessageV3.writeString(var1, 3, this.oneofs_.getRaw(var3));
         ++var3;
      }
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TypeOrBuilder {
      private int bitField0_;
      private RepeatedFieldBuilderV3<Field, Field.Builder, FieldOrBuilder> fieldsBuilder_;
      private List<Field> fields_;
      private Object name_;
      private LazyStringList oneofs_;
      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> optionsBuilder_;
      private List<Option> options_;
      private SingleFieldBuilderV3<SourceContext, SourceContext.Builder, SourceContextOrBuilder> sourceContextBuilder_;
      private SourceContext sourceContext_;
      private int syntax_;

      private Builder() {
         this.name_ = "";
         this.fields_ = Collections.emptyList();
         this.oneofs_ = LazyStringArrayList.EMPTY;
         this.options_ = Collections.emptyList();
         this.syntax_ = 0;
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.name_ = "";
         this.fields_ = Collections.emptyList();
         this.oneofs_ = LazyStringArrayList.EMPTY;
         this.options_ = Collections.emptyList();
         this.syntax_ = 0;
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

      private void ensureFieldsIsMutable() {
         if ((this.bitField0_ & 1) == 0) {
            this.fields_ = new ArrayList(this.fields_);
            this.bitField0_ |= 1;
         }

      }

      private void ensureOneofsIsMutable() {
         if ((this.bitField0_ & 2) == 0) {
            this.oneofs_ = new LazyStringArrayList(this.oneofs_);
            this.bitField0_ |= 2;
         }

      }

      private void ensureOptionsIsMutable() {
         if ((this.bitField0_ & 4) == 0) {
            this.options_ = new ArrayList(this.options_);
            this.bitField0_ |= 4;
         }

      }

      public static final Descriptors.Descriptor getDescriptor() {
         return TypeProto.internal_static_google_protobuf_Type_descriptor;
      }

      private RepeatedFieldBuilderV3<Field, Field.Builder, FieldOrBuilder> getFieldsFieldBuilder() {
         if (this.fieldsBuilder_ == null) {
            List var3 = this.fields_;
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            this.fieldsBuilder_ = new RepeatedFieldBuilderV3(var3, var2, this.getParentForChildren(), this.isClean());
            this.fields_ = null;
         }

         return this.fieldsBuilder_;
      }

      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> getOptionsFieldBuilder() {
         if (this.optionsBuilder_ == null) {
            List var2 = this.options_;
            boolean var1;
            if ((this.bitField0_ & 4) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            this.optionsBuilder_ = new RepeatedFieldBuilderV3(var2, var1, this.getParentForChildren(), this.isClean());
            this.options_ = null;
         }

         return this.optionsBuilder_;
      }

      private SingleFieldBuilderV3<SourceContext, SourceContext.Builder, SourceContextOrBuilder> getSourceContextFieldBuilder() {
         if (this.sourceContextBuilder_ == null) {
            this.sourceContextBuilder_ = new SingleFieldBuilderV3(this.getSourceContext(), this.getParentForChildren(), this.isClean());
            this.sourceContext_ = null;
         }

         return this.sourceContextBuilder_;
      }

      private void maybeForceBuilderInitialization() {
         if (GeneratedMessageV3.alwaysUseFieldBuilders) {
            this.getFieldsFieldBuilder();
            this.getOptionsFieldBuilder();
         }

      }

      public Builder addAllFields(Iterable<? extends Field> var1) {
         RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
         if (var2 == null) {
            this.ensureFieldsIsMutable();
            AbstractMessageLite.Builder.addAll(var1, this.fields_);
            this.onChanged();
         } else {
            var2.addAllMessages(var1);
         }

         return this;
      }

      public Builder addAllOneofs(Iterable<String> var1) {
         this.ensureOneofsIsMutable();
         AbstractMessageLite.Builder.addAll(var1, (List)this.oneofs_);
         this.onChanged();
         return this;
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

      public Builder addFields(int var1, Field.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.fieldsBuilder_;
         if (var3 == null) {
            this.ensureFieldsIsMutable();
            this.fields_.add(var1, var2.build());
            this.onChanged();
         } else {
            var3.addMessage(var1, var2.build());
         }

         return this;
      }

      public Builder addFields(int var1, Field var2) {
         RepeatedFieldBuilderV3 var3 = this.fieldsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureFieldsIsMutable();
            this.fields_.add(var1, var2);
            this.onChanged();
         } else {
            var3.addMessage(var1, var2);
         }

         return this;
      }

      public Builder addFields(Field.Builder var1) {
         RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
         if (var2 == null) {
            this.ensureFieldsIsMutable();
            this.fields_.add(var1.build());
            this.onChanged();
         } else {
            var2.addMessage(var1.build());
         }

         return this;
      }

      public Builder addFields(Field var1) {
         RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.ensureFieldsIsMutable();
            this.fields_.add(var1);
            this.onChanged();
         } else {
            var2.addMessage(var1);
         }

         return this;
      }

      public Field.Builder addFieldsBuilder() {
         return (Field.Builder)this.getFieldsFieldBuilder().addBuilder(Field.getDefaultInstance());
      }

      public Field.Builder addFieldsBuilder(int var1) {
         return (Field.Builder)this.getFieldsFieldBuilder().addBuilder(var1, Field.getDefaultInstance());
      }

      public Builder addOneofs(String var1) {
         Objects.requireNonNull(var1);
         this.ensureOneofsIsMutable();
         this.oneofs_.add((Object)var1);
         this.onChanged();
         return this;
      }

      public Builder addOneofsBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.ensureOneofsIsMutable();
         this.oneofs_.add(var1);
         this.onChanged();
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

      public Type build() {
         Type var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Type buildPartial() {
         Type var1 = new Type(this);
         var1.name_ = this.name_;
         RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
         if (var2 == null) {
            if ((this.bitField0_ & 1) != 0) {
               this.fields_ = Collections.unmodifiableList(this.fields_);
               this.bitField0_ &= -2;
            }

            var1.fields_ = this.fields_;
         } else {
            var1.fields_ = var2.build();
         }

         if ((this.bitField0_ & 2) != 0) {
            this.oneofs_ = this.oneofs_.getUnmodifiableView();
            this.bitField0_ &= -3;
         }

         var1.oneofs_ = this.oneofs_;
         var2 = this.optionsBuilder_;
         if (var2 == null) {
            if ((this.bitField0_ & 4) != 0) {
               this.options_ = Collections.unmodifiableList(this.options_);
               this.bitField0_ &= -5;
            }

            var1.options_ = this.options_;
         } else {
            var1.options_ = var2.build();
         }

         SingleFieldBuilderV3 var3 = this.sourceContextBuilder_;
         if (var3 == null) {
            var1.sourceContext_ = this.sourceContext_;
         } else {
            var1.sourceContext_ = (SourceContext)var3.build();
         }

         var1.syntax_ = this.syntax_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.name_ = "";
         RepeatedFieldBuilderV3 var1 = this.fieldsBuilder_;
         if (var1 == null) {
            this.fields_ = Collections.emptyList();
            this.bitField0_ &= -2;
         } else {
            var1.clear();
         }

         this.oneofs_ = LazyStringArrayList.EMPTY;
         this.bitField0_ &= -3;
         var1 = this.optionsBuilder_;
         if (var1 == null) {
            this.options_ = Collections.emptyList();
            this.bitField0_ &= -5;
         } else {
            var1.clear();
         }

         if (this.sourceContextBuilder_ == null) {
            this.sourceContext_ = null;
         } else {
            this.sourceContext_ = null;
            this.sourceContextBuilder_ = null;
         }

         this.syntax_ = 0;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearFields() {
         RepeatedFieldBuilderV3 var1 = this.fieldsBuilder_;
         if (var1 == null) {
            this.fields_ = Collections.emptyList();
            this.bitField0_ &= -2;
            this.onChanged();
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clearName() {
         this.name_ = Type.getDefaultInstance().getName();
         this.onChanged();
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearOneofs() {
         this.oneofs_ = LazyStringArrayList.EMPTY;
         this.bitField0_ &= -3;
         this.onChanged();
         return this;
      }

      public Builder clearOptions() {
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         if (var1 == null) {
            this.options_ = Collections.emptyList();
            this.bitField0_ &= -5;
            this.onChanged();
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clearSourceContext() {
         if (this.sourceContextBuilder_ == null) {
            this.sourceContext_ = null;
            this.onChanged();
         } else {
            this.sourceContext_ = null;
            this.sourceContextBuilder_ = null;
         }

         return this;
      }

      public Builder clearSyntax() {
         this.syntax_ = 0;
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public Type getDefaultInstanceForType() {
         return Type.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return TypeProto.internal_static_google_protobuf_Type_descriptor;
      }

      public Field getFields(int var1) {
         RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
         return var2 == null ? (Field)this.fields_.get(var1) : (Field)var2.getMessage(var1);
      }

      public Field.Builder getFieldsBuilder(int var1) {
         return (Field.Builder)this.getFieldsFieldBuilder().getBuilder(var1);
      }

      public List<Field.Builder> getFieldsBuilderList() {
         return this.getFieldsFieldBuilder().getBuilderList();
      }

      public int getFieldsCount() {
         RepeatedFieldBuilderV3 var1 = this.fieldsBuilder_;
         return var1 == null ? this.fields_.size() : var1.getCount();
      }

      public List<Field> getFieldsList() {
         RepeatedFieldBuilderV3 var1 = this.fieldsBuilder_;
         return var1 == null ? Collections.unmodifiableList(this.fields_) : var1.getMessageList();
      }

      public FieldOrBuilder getFieldsOrBuilder(int var1) {
         RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
         return var2 == null ? (FieldOrBuilder)this.fields_.get(var1) : (FieldOrBuilder)var2.getMessageOrBuilder(var1);
      }

      public List<? extends FieldOrBuilder> getFieldsOrBuilderList() {
         RepeatedFieldBuilderV3 var1 = this.fieldsBuilder_;
         return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.fields_);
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

      public String getOneofs(int var1) {
         return (String)this.oneofs_.get(var1);
      }

      public ByteString getOneofsBytes(int var1) {
         return this.oneofs_.getByteString(var1);
      }

      public int getOneofsCount() {
         return this.oneofs_.size();
      }

      public ProtocolStringList getOneofsList() {
         return this.oneofs_.getUnmodifiableView();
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

      public SourceContext getSourceContext() {
         SingleFieldBuilderV3 var1 = this.sourceContextBuilder_;
         if (var1 == null) {
            SourceContext var2 = this.sourceContext_;
            SourceContext var3 = var2;
            if (var2 == null) {
               var3 = SourceContext.getDefaultInstance();
            }

            return var3;
         } else {
            return (SourceContext)var1.getMessage();
         }
      }

      public SourceContext.Builder getSourceContextBuilder() {
         this.onChanged();
         return (SourceContext.Builder)this.getSourceContextFieldBuilder().getBuilder();
      }

      public SourceContextOrBuilder getSourceContextOrBuilder() {
         SingleFieldBuilderV3 var1 = this.sourceContextBuilder_;
         if (var1 != null) {
            return (SourceContextOrBuilder)var1.getMessageOrBuilder();
         } else {
            SourceContext var2 = this.sourceContext_;
            SourceContext var3 = var2;
            if (var2 == null) {
               var3 = SourceContext.getDefaultInstance();
            }

            return var3;
         }
      }

      public Syntax getSyntax() {
         Syntax var2 = Syntax.valueOf(this.syntax_);
         Syntax var1 = var2;
         if (var2 == null) {
            var1 = Syntax.UNRECOGNIZED;
         }

         return var1;
      }

      public int getSyntaxValue() {
         return this.syntax_;
      }

      public boolean hasSourceContext() {
         boolean var1;
         if (this.sourceContextBuilder_ == null && this.sourceContext_ == null) {
            var1 = false;
         } else {
            var1 = true;
         }

         return var1;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return TypeProto.internal_static_google_protobuf_Type_fieldAccessorTable.ensureFieldAccessorsInitialized(Type.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Type var14;
         label101: {
            InvalidProtocolBufferException var13;
            Type var15;
            try {
               var14 = (Type)Type.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Type)var11.getUnfinishedMessage();
            } finally {
               ;
            }

            try {
               throw var13.unwrapIOException();
            } catch (Throwable var10) {
               if (var15 != null) {
                  this.mergeFrom(var15);
               }

               throw var10;
            }
         }

         if (var14 != null) {
            this.mergeFrom(var14);
         }

         return this;
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof Type) {
            return this.mergeFrom((Type)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(Type var1) {
         if (var1 == Type.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
            Object var3 = null;
            if (var2 == null) {
               if (!var1.fields_.isEmpty()) {
                  if (this.fields_.isEmpty()) {
                     this.fields_ = var1.fields_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureFieldsIsMutable();
                     this.fields_.addAll(var1.fields_);
                  }

                  this.onChanged();
               }
            } else if (!var1.fields_.isEmpty()) {
               if (this.fieldsBuilder_.isEmpty()) {
                  this.fieldsBuilder_.dispose();
                  this.fieldsBuilder_ = null;
                  this.fields_ = var1.fields_;
                  this.bitField0_ &= -2;
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getFieldsFieldBuilder();
                  } else {
                     var2 = null;
                  }

                  this.fieldsBuilder_ = var2;
               } else {
                  this.fieldsBuilder_.addAllMessages(var1.fields_);
               }
            }

            if (!var1.oneofs_.isEmpty()) {
               if (this.oneofs_.isEmpty()) {
                  this.oneofs_ = var1.oneofs_;
                  this.bitField0_ &= -3;
               } else {
                  this.ensureOneofsIsMutable();
                  this.oneofs_.addAll(var1.oneofs_);
               }

               this.onChanged();
            }

            if (this.optionsBuilder_ == null) {
               if (!var1.options_.isEmpty()) {
                  if (this.options_.isEmpty()) {
                     this.options_ = var1.options_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureOptionsIsMutable();
                     this.options_.addAll(var1.options_);
                  }

                  this.onChanged();
               }
            } else if (!var1.options_.isEmpty()) {
               if (this.optionsBuilder_.isEmpty()) {
                  this.optionsBuilder_.dispose();
                  this.optionsBuilder_ = null;
                  this.options_ = var1.options_;
                  this.bitField0_ &= -5;
                  var2 = (RepeatedFieldBuilderV3)var3;
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getOptionsFieldBuilder();
                  }

                  this.optionsBuilder_ = var2;
               } else {
                  this.optionsBuilder_.addAllMessages(var1.options_);
               }
            }

            if (var1.hasSourceContext()) {
               this.mergeSourceContext(var1.getSourceContext());
            }

            if (var1.syntax_ != 0) {
               this.setSyntaxValue(var1.getSyntaxValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeSourceContext(SourceContext var1) {
         SingleFieldBuilderV3 var2 = this.sourceContextBuilder_;
         if (var2 == null) {
            SourceContext var3 = this.sourceContext_;
            if (var3 != null) {
               this.sourceContext_ = SourceContext.newBuilder(var3).mergeFrom(var1).buildPartial();
            } else {
               this.sourceContext_ = var1;
            }

            this.onChanged();
         } else {
            var2.mergeFrom(var1);
         }

         return this;
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder removeFields(int var1) {
         RepeatedFieldBuilderV3 var2 = this.fieldsBuilder_;
         if (var2 == null) {
            this.ensureFieldsIsMutable();
            this.fields_.remove(var1);
            this.onChanged();
         } else {
            var2.remove(var1);
         }

         return this;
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

      public Builder setFields(int var1, Field.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.fieldsBuilder_;
         if (var3 == null) {
            this.ensureFieldsIsMutable();
            this.fields_.set(var1, var2.build());
            this.onChanged();
         } else {
            var3.setMessage(var1, var2.build());
         }

         return this;
      }

      public Builder setFields(int var1, Field var2) {
         RepeatedFieldBuilderV3 var3 = this.fieldsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureFieldsIsMutable();
            this.fields_.set(var1, var2);
            this.onChanged();
         } else {
            var3.setMessage(var1, var2);
         }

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

      public Builder setOneofs(int var1, String var2) {
         Objects.requireNonNull(var2);
         this.ensureOneofsIsMutable();
         this.oneofs_.set(var1, (Object)var2);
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

      public Builder setSourceContext(SourceContext.Builder var1) {
         SingleFieldBuilderV3 var2 = this.sourceContextBuilder_;
         if (var2 == null) {
            this.sourceContext_ = var1.build();
            this.onChanged();
         } else {
            var2.setMessage(var1.build());
         }

         return this;
      }

      public Builder setSourceContext(SourceContext var1) {
         SingleFieldBuilderV3 var2 = this.sourceContextBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.sourceContext_ = var1;
            this.onChanged();
         } else {
            var2.setMessage(var1);
         }

         return this;
      }

      public Builder setSyntax(Syntax var1) {
         Objects.requireNonNull(var1);
         this.syntax_ = var1.getNumber();
         this.onChanged();
         return this;
      }

      public Builder setSyntaxValue(int var1) {
         this.syntax_ = var1;
         this.onChanged();
         return this;
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }
   }
}
