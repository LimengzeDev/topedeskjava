package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Enum extends GeneratedMessageV3 implements EnumOrBuilder {
   private static final Enum DEFAULT_INSTANCE = new Enum();
   public static final int ENUMVALUE_FIELD_NUMBER = 2;
   public static final int NAME_FIELD_NUMBER = 1;
   public static final int OPTIONS_FIELD_NUMBER = 3;
   private static final Parser<Enum> PARSER = new AbstractParser<Enum>() {
      public Enum parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Enum(var1, var2);
      }
   };
   public static final int SOURCE_CONTEXT_FIELD_NUMBER = 4;
   public static final int SYNTAX_FIELD_NUMBER = 5;
   private static final long serialVersionUID = 0L;
   private List<EnumValue> enumvalue_;
   private byte memoizedIsInitialized;
   private volatile Object name_;
   private List<Option> options_;
   private SourceContext sourceContext_;
   private int syntax_;

   private Enum() {
      this.memoizedIsInitialized = -1;
      this.name_ = "";
      this.enumvalue_ = Collections.emptyList();
      this.options_ = Collections.emptyList();
      this.syntax_ = 0;
   }

   private Enum(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Enum(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Enum(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Enum(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Enum getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return TypeProto.internal_static_google_protobuf_Enum_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Enum var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Enum parseDelimitedFrom(InputStream var0) throws IOException {
      return (Enum)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Enum parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Enum)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Enum parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Enum)PARSER.parseFrom(var0);
   }

   public static Enum parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Enum)PARSER.parseFrom(var0, var1);
   }

   public static Enum parseFrom(CodedInputStream var0) throws IOException {
      return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Enum parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Enum parseFrom(InputStream var0) throws IOException {
      return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Enum parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Enum)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Enum parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Enum)PARSER.parseFrom(var0);
   }

   public static Enum parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Enum)PARSER.parseFrom(var0, var1);
   }

   public static Enum parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Enum)PARSER.parseFrom(var0);
   }

   public static Enum parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Enum)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Enum> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Enum)) {
         return super.equals(var1);
      } else {
         Enum var2 = (Enum)var1;
         if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (!this.getEnumvalueList().equals(var2.getEnumvalueList())) {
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

   public Enum getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public EnumValue getEnumvalue(int var1) {
      return (EnumValue)this.enumvalue_.get(var1);
   }

   public int getEnumvalueCount() {
      return this.enumvalue_.size();
   }

   public List<EnumValue> getEnumvalueList() {
      return this.enumvalue_;
   }

   public EnumValueOrBuilder getEnumvalueOrBuilder(int var1) {
      return (EnumValueOrBuilder)this.enumvalue_.get(var1);
   }

   public List<? extends EnumValueOrBuilder> getEnumvalueOrBuilderList() {
      return this.enumvalue_;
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

   public Parser<Enum> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         boolean var6 = this.getNameBytes().isEmpty();
         byte var5 = 0;
         int var2;
         if (!var6) {
            var2 = GeneratedMessageV3.computeStringSize(1, this.name_) + 0;
         } else {
            var2 = 0;
         }

         int var3 = 0;

         while(true) {
            var1 = var2;
            int var4 = var5;
            if (var3 >= this.enumvalue_.size()) {
               while(var4 < this.options_.size()) {
                  var1 += CodedOutputStream.computeMessageSize(3, (MessageLite)this.options_.get(var4));
                  ++var4;
               }

               var2 = var1;
               if (this.sourceContext_ != null) {
                  var2 = var1 + CodedOutputStream.computeMessageSize(4, this.getSourceContext());
               }

               var1 = var2;
               if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
                  var1 = var2 + CodedOutputStream.computeEnumSize(5, this.syntax_);
               }

               var1 += this.unknownFields.getSerializedSize();
               this.memoizedSize = var1;
               return var1;
            }

            var2 += CodedOutputStream.computeMessageSize(2, (MessageLite)this.enumvalue_.get(var3));
            ++var3;
         }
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
         int var2 = ((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getName().hashCode();
         int var1 = var2;
         if (this.getEnumvalueCount() > 0) {
            var1 = (var2 * 37 + 2) * 53 + this.getEnumvalueList().hashCode();
         }

         var2 = var1;
         if (this.getOptionsCount() > 0) {
            var2 = (var1 * 37 + 3) * 53 + this.getOptionsList().hashCode();
         }

         var1 = var2;
         if (this.hasSourceContext()) {
            var1 = (var2 * 37 + 4) * 53 + this.getSourceContext().hashCode();
         }

         var1 = ((var1 * 37 + 5) * 53 + this.syntax_) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return TypeProto.internal_static_google_protobuf_Enum_fieldAccessorTable.ensureFieldAccessorsInitialized(Enum.class, Builder.class);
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
      return new Enum();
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
      int var3 = 0;

      while(true) {
         int var2 = var4;
         if (var3 >= this.enumvalue_.size()) {
            while(var2 < this.options_.size()) {
               var1.writeMessage(3, (MessageLite)this.options_.get(var2));
               ++var2;
            }

            if (this.sourceContext_ != null) {
               var1.writeMessage(4, this.getSourceContext());
            }

            if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
               var1.writeEnum(5, this.syntax_);
            }

            this.unknownFields.writeTo(var1);
            return;
         }

         var1.writeMessage(2, (MessageLite)this.enumvalue_.get(var3));
         ++var3;
      }
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements EnumOrBuilder {
      private int bitField0_;
      private RepeatedFieldBuilderV3<EnumValue, EnumValue.Builder, EnumValueOrBuilder> enumvalueBuilder_;
      private List<EnumValue> enumvalue_;
      private Object name_;
      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> optionsBuilder_;
      private List<Option> options_;
      private SingleFieldBuilderV3<SourceContext, SourceContext.Builder, SourceContextOrBuilder> sourceContextBuilder_;
      private SourceContext sourceContext_;
      private int syntax_;

      private Builder() {
         this.name_ = "";
         this.enumvalue_ = Collections.emptyList();
         this.options_ = Collections.emptyList();
         this.syntax_ = 0;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.name_ = "";
         this.enumvalue_ = Collections.emptyList();
         this.options_ = Collections.emptyList();
         this.syntax_ = 0;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      private void ensureEnumvalueIsMutable() {
         if ((this.bitField0_ & 1) == 0) {
            this.enumvalue_ = new ArrayList(this.enumvalue_);
            this.bitField0_ |= 1;
         }

      }

      private void ensureOptionsIsMutable() {
         if ((this.bitField0_ & 2) == 0) {
            this.options_ = new ArrayList(this.options_);
            this.bitField0_ |= 2;
         }

      }

      public static final Descriptors.Descriptor getDescriptor() {
         return TypeProto.internal_static_google_protobuf_Enum_descriptor;
      }

      private RepeatedFieldBuilderV3<EnumValue, EnumValue.Builder, EnumValueOrBuilder> getEnumvalueFieldBuilder() {
         if (this.enumvalueBuilder_ == null) {
            List var3 = this.enumvalue_;
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            this.enumvalueBuilder_ = new RepeatedFieldBuilderV3(var3, var2, this.getParentForChildren(), this.isClean());
            this.enumvalue_ = null;
         }

         return this.enumvalueBuilder_;
      }

      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> getOptionsFieldBuilder() {
         if (this.optionsBuilder_ == null) {
            List var2 = this.options_;
            boolean var1;
            if ((this.bitField0_ & 2) != 0) {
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
            this.getEnumvalueFieldBuilder();
            this.getOptionsFieldBuilder();
         }

      }

      public Builder addAllEnumvalue(Iterable<? extends EnumValue> var1) {
         RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
         if (var2 == null) {
            this.ensureEnumvalueIsMutable();
            AbstractMessageLite.Builder.addAll(var1, this.enumvalue_);
            this.onChanged();
         } else {
            var2.addAllMessages(var1);
         }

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

      public Builder addEnumvalue(int var1, EnumValue.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.enumvalueBuilder_;
         if (var3 == null) {
            this.ensureEnumvalueIsMutable();
            this.enumvalue_.add(var1, var2.build());
            this.onChanged();
         } else {
            var3.addMessage(var1, var2.build());
         }

         return this;
      }

      public Builder addEnumvalue(int var1, EnumValue var2) {
         RepeatedFieldBuilderV3 var3 = this.enumvalueBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureEnumvalueIsMutable();
            this.enumvalue_.add(var1, var2);
            this.onChanged();
         } else {
            var3.addMessage(var1, var2);
         }

         return this;
      }

      public Builder addEnumvalue(EnumValue.Builder var1) {
         RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
         if (var2 == null) {
            this.ensureEnumvalueIsMutable();
            this.enumvalue_.add(var1.build());
            this.onChanged();
         } else {
            var2.addMessage(var1.build());
         }

         return this;
      }

      public Builder addEnumvalue(EnumValue var1) {
         RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.ensureEnumvalueIsMutable();
            this.enumvalue_.add(var1);
            this.onChanged();
         } else {
            var2.addMessage(var1);
         }

         return this;
      }

      public EnumValue.Builder addEnumvalueBuilder() {
         return (EnumValue.Builder)this.getEnumvalueFieldBuilder().addBuilder(EnumValue.getDefaultInstance());
      }

      public EnumValue.Builder addEnumvalueBuilder(int var1) {
         return (EnumValue.Builder)this.getEnumvalueFieldBuilder().addBuilder(var1, EnumValue.getDefaultInstance());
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

      public Enum build() {
         Enum var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Enum buildPartial() {
         Enum var1 = new Enum(this);
         var1.name_ = this.name_;
         RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
         if (var2 == null) {
            if ((this.bitField0_ & 1) != 0) {
               this.enumvalue_ = Collections.unmodifiableList(this.enumvalue_);
               this.bitField0_ &= -2;
            }

            var1.enumvalue_ = this.enumvalue_;
         } else {
            var1.enumvalue_ = var2.build();
         }

         var2 = this.optionsBuilder_;
         if (var2 == null) {
            if ((this.bitField0_ & 2) != 0) {
               this.options_ = Collections.unmodifiableList(this.options_);
               this.bitField0_ &= -3;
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
         RepeatedFieldBuilderV3 var1 = this.enumvalueBuilder_;
         if (var1 == null) {
            this.enumvalue_ = Collections.emptyList();
            this.bitField0_ &= -2;
         } else {
            var1.clear();
         }

         var1 = this.optionsBuilder_;
         if (var1 == null) {
            this.options_ = Collections.emptyList();
            this.bitField0_ &= -3;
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

      public Builder clearEnumvalue() {
         RepeatedFieldBuilderV3 var1 = this.enumvalueBuilder_;
         if (var1 == null) {
            this.enumvalue_ = Collections.emptyList();
            this.bitField0_ &= -2;
            this.onChanged();
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearName() {
         this.name_ = Enum.getDefaultInstance().getName();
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
            this.bitField0_ &= -3;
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

      public Enum getDefaultInstanceForType() {
         return Enum.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return TypeProto.internal_static_google_protobuf_Enum_descriptor;
      }

      public EnumValue getEnumvalue(int var1) {
         RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
         return var2 == null ? (EnumValue)this.enumvalue_.get(var1) : (EnumValue)var2.getMessage(var1);
      }

      public EnumValue.Builder getEnumvalueBuilder(int var1) {
         return (EnumValue.Builder)this.getEnumvalueFieldBuilder().getBuilder(var1);
      }

      public List<EnumValue.Builder> getEnumvalueBuilderList() {
         return this.getEnumvalueFieldBuilder().getBuilderList();
      }

      public int getEnumvalueCount() {
         RepeatedFieldBuilderV3 var1 = this.enumvalueBuilder_;
         return var1 == null ? this.enumvalue_.size() : var1.getCount();
      }

      public List<EnumValue> getEnumvalueList() {
         RepeatedFieldBuilderV3 var1 = this.enumvalueBuilder_;
         return var1 == null ? Collections.unmodifiableList(this.enumvalue_) : var1.getMessageList();
      }

      public EnumValueOrBuilder getEnumvalueOrBuilder(int var1) {
         RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
         return var2 == null ? (EnumValueOrBuilder)this.enumvalue_.get(var1) : (EnumValueOrBuilder)var2.getMessageOrBuilder(var1);
      }

      public List<? extends EnumValueOrBuilder> getEnumvalueOrBuilderList() {
         RepeatedFieldBuilderV3 var1 = this.enumvalueBuilder_;
         return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.enumvalue_);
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
         return TypeProto.internal_static_google_protobuf_Enum_fieldAccessorTable.ensureFieldAccessorsInitialized(Enum.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Enum var14;
         label101: {
            InvalidProtocolBufferException var13;
            Enum var15;
            try {
               var14 = (Enum)Enum.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Enum)var11.getUnfinishedMessage();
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

      public Builder mergeFrom(Enum var1) {
         if (var1 == Enum.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
            Object var3 = null;
            if (var2 == null) {
               if (!var1.enumvalue_.isEmpty()) {
                  if (this.enumvalue_.isEmpty()) {
                     this.enumvalue_ = var1.enumvalue_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureEnumvalueIsMutable();
                     this.enumvalue_.addAll(var1.enumvalue_);
                  }

                  this.onChanged();
               }
            } else if (!var1.enumvalue_.isEmpty()) {
               if (this.enumvalueBuilder_.isEmpty()) {
                  this.enumvalueBuilder_.dispose();
                  this.enumvalueBuilder_ = null;
                  this.enumvalue_ = var1.enumvalue_;
                  this.bitField0_ &= -2;
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getEnumvalueFieldBuilder();
                  } else {
                     var2 = null;
                  }

                  this.enumvalueBuilder_ = var2;
               } else {
                  this.enumvalueBuilder_.addAllMessages(var1.enumvalue_);
               }
            }

            if (this.optionsBuilder_ == null) {
               if (!var1.options_.isEmpty()) {
                  if (this.options_.isEmpty()) {
                     this.options_ = var1.options_;
                     this.bitField0_ &= -3;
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
                  this.bitField0_ &= -3;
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

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof Enum) {
            return this.mergeFrom((Enum)var1);
         } else {
            super.mergeFrom(var1);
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

      public Builder removeEnumvalue(int var1) {
         RepeatedFieldBuilderV3 var2 = this.enumvalueBuilder_;
         if (var2 == null) {
            this.ensureEnumvalueIsMutable();
            this.enumvalue_.remove(var1);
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

      public Builder setEnumvalue(int var1, EnumValue.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.enumvalueBuilder_;
         if (var3 == null) {
            this.ensureEnumvalueIsMutable();
            this.enumvalue_.set(var1, var2.build());
            this.onChanged();
         } else {
            var3.setMessage(var1, var2.build());
         }

         return this;
      }

      public Builder setEnumvalue(int var1, EnumValue var2) {
         RepeatedFieldBuilderV3 var3 = this.enumvalueBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureEnumvalueIsMutable();
            this.enumvalue_.set(var1, var2);
            this.onChanged();
         } else {
            var3.setMessage(var1, var2);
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
