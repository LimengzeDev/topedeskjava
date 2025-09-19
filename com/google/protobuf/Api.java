package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Api extends GeneratedMessageV3 implements ApiOrBuilder {
   private static final Api DEFAULT_INSTANCE = new Api();
   public static final int METHODS_FIELD_NUMBER = 2;
   public static final int MIXINS_FIELD_NUMBER = 6;
   public static final int NAME_FIELD_NUMBER = 1;
   public static final int OPTIONS_FIELD_NUMBER = 3;
   private static final Parser<Api> PARSER = new AbstractParser<Api>() {
      public Api parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Api(var1, var2);
      }
   };
   public static final int SOURCE_CONTEXT_FIELD_NUMBER = 5;
   public static final int SYNTAX_FIELD_NUMBER = 7;
   public static final int VERSION_FIELD_NUMBER = 4;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private List<Method> methods_;
   private List<Mixin> mixins_;
   private volatile Object name_;
   private List<Option> options_;
   private SourceContext sourceContext_;
   private int syntax_;
   private volatile Object version_;

   private Api() {
      this.memoizedIsInitialized = -1;
      this.name_ = "";
      this.methods_ = Collections.emptyList();
      this.options_ = Collections.emptyList();
      this.version_ = "";
      this.mixins_ = Collections.emptyList();
      this.syntax_ = 0;
   }

   private Api(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Api(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Api(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Api(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Api getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return ApiProto.internal_static_google_protobuf_Api_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Api var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Api parseDelimitedFrom(InputStream var0) throws IOException {
      return (Api)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Api parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Api)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Api parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Api)PARSER.parseFrom(var0);
   }

   public static Api parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Api)PARSER.parseFrom(var0, var1);
   }

   public static Api parseFrom(CodedInputStream var0) throws IOException {
      return (Api)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Api parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Api)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Api parseFrom(InputStream var0) throws IOException {
      return (Api)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Api parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Api)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Api parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Api)PARSER.parseFrom(var0);
   }

   public static Api parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Api)PARSER.parseFrom(var0, var1);
   }

   public static Api parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Api)PARSER.parseFrom(var0);
   }

   public static Api parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Api)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Api> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Api)) {
         return super.equals(var1);
      } else {
         Api var2 = (Api)var1;
         if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (!this.getMethodsList().equals(var2.getMethodsList())) {
            return false;
         } else if (!this.getOptionsList().equals(var2.getOptionsList())) {
            return false;
         } else if (!this.getVersion().equals(var2.getVersion())) {
            return false;
         } else if (this.hasSourceContext() != var2.hasSourceContext()) {
            return false;
         } else if (this.hasSourceContext() && !this.getSourceContext().equals(var2.getSourceContext())) {
            return false;
         } else if (!this.getMixinsList().equals(var2.getMixinsList())) {
            return false;
         } else if (this.syntax_ != var2.syntax_) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Api getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Method getMethods(int var1) {
      return (Method)this.methods_.get(var1);
   }

   public int getMethodsCount() {
      return this.methods_.size();
   }

   public List<Method> getMethodsList() {
      return this.methods_;
   }

   public MethodOrBuilder getMethodsOrBuilder(int var1) {
      return (MethodOrBuilder)this.methods_.get(var1);
   }

   public List<? extends MethodOrBuilder> getMethodsOrBuilderList() {
      return this.methods_;
   }

   public Mixin getMixins(int var1) {
      return (Mixin)this.mixins_.get(var1);
   }

   public int getMixinsCount() {
      return this.mixins_.size();
   }

   public List<Mixin> getMixinsList() {
      return this.mixins_;
   }

   public MixinOrBuilder getMixinsOrBuilder(int var1) {
      return (MixinOrBuilder)this.mixins_.get(var1);
   }

   public List<? extends MixinOrBuilder> getMixinsOrBuilderList() {
      return this.mixins_;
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

   public Parser<Api> getParserForType() {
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
         for(var2 = 0; var2 < this.methods_.size(); ++var2) {
            var1 += CodedOutputStream.computeMessageSize(2, (MessageLite)this.methods_.get(var2));
         }

         for(var2 = 0; var2 < this.options_.size(); ++var2) {
            var1 += CodedOutputStream.computeMessageSize(3, (MessageLite)this.options_.get(var2));
         }

         var2 = var1;
         if (!this.getVersionBytes().isEmpty()) {
            var2 = var1 + GeneratedMessageV3.computeStringSize(4, this.version_);
         }

         var1 = var2;
         int var3 = var4;
         if (this.sourceContext_ != null) {
            var1 = var2 + CodedOutputStream.computeMessageSize(5, this.getSourceContext());
            var3 = var4;
         }

         while(var3 < this.mixins_.size()) {
            var1 += CodedOutputStream.computeMessageSize(6, (MessageLite)this.mixins_.get(var3));
            ++var3;
         }

         var2 = var1;
         if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
            var2 = var1 + CodedOutputStream.computeEnumSize(7, this.syntax_);
         }

         var1 = var2 + this.unknownFields.getSerializedSize();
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

   public String getVersion() {
      Object var1 = this.version_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.version_ = var2;
         return var2;
      }
   }

   public ByteString getVersionBytes() {
      Object var1 = this.version_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.version_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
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
         if (this.getMethodsCount() > 0) {
            var1 = (var2 * 37 + 2) * 53 + this.getMethodsList().hashCode();
         }

         var2 = var1;
         if (this.getOptionsCount() > 0) {
            var2 = (var1 * 37 + 3) * 53 + this.getOptionsList().hashCode();
         }

         var2 = (var2 * 37 + 4) * 53 + this.getVersion().hashCode();
         var1 = var2;
         if (this.hasSourceContext()) {
            var1 = (var2 * 37 + 5) * 53 + this.getSourceContext().hashCode();
         }

         var2 = var1;
         if (this.getMixinsCount() > 0) {
            var2 = (var1 * 37 + 6) * 53 + this.getMixinsList().hashCode();
         }

         var1 = ((var2 * 37 + 7) * 53 + this.syntax_) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return ApiProto.internal_static_google_protobuf_Api_fieldAccessorTable.ensureFieldAccessorsInitialized(Api.class, Builder.class);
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
      return new Api();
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

      byte var3 = 0;

      int var2;
      for(var2 = 0; var2 < this.methods_.size(); ++var2) {
         var1.writeMessage(2, (MessageLite)this.methods_.get(var2));
      }

      for(var2 = 0; var2 < this.options_.size(); ++var2) {
         var1.writeMessage(3, (MessageLite)this.options_.get(var2));
      }

      if (!this.getVersionBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 4, this.version_);
      }

      var2 = var3;
      if (this.sourceContext_ != null) {
         var1.writeMessage(5, this.getSourceContext());
         var2 = var3;
      }

      while(var2 < this.mixins_.size()) {
         var1.writeMessage(6, (MessageLite)this.mixins_.get(var2));
         ++var2;
      }

      if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
         var1.writeEnum(7, this.syntax_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ApiOrBuilder {
      private int bitField0_;
      private RepeatedFieldBuilderV3<Method, Method.Builder, MethodOrBuilder> methodsBuilder_;
      private List<Method> methods_;
      private RepeatedFieldBuilderV3<Mixin, Mixin.Builder, MixinOrBuilder> mixinsBuilder_;
      private List<Mixin> mixins_;
      private Object name_;
      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> optionsBuilder_;
      private List<Option> options_;
      private SingleFieldBuilderV3<SourceContext, SourceContext.Builder, SourceContextOrBuilder> sourceContextBuilder_;
      private SourceContext sourceContext_;
      private int syntax_;
      private Object version_;

      private Builder() {
         this.name_ = "";
         this.methods_ = Collections.emptyList();
         this.options_ = Collections.emptyList();
         this.version_ = "";
         this.mixins_ = Collections.emptyList();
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
         this.methods_ = Collections.emptyList();
         this.options_ = Collections.emptyList();
         this.version_ = "";
         this.mixins_ = Collections.emptyList();
         this.syntax_ = 0;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      private void ensureMethodsIsMutable() {
         if ((this.bitField0_ & 1) == 0) {
            this.methods_ = new ArrayList(this.methods_);
            this.bitField0_ |= 1;
         }

      }

      private void ensureMixinsIsMutable() {
         if ((this.bitField0_ & 4) == 0) {
            this.mixins_ = new ArrayList(this.mixins_);
            this.bitField0_ |= 4;
         }

      }

      private void ensureOptionsIsMutable() {
         if ((this.bitField0_ & 2) == 0) {
            this.options_ = new ArrayList(this.options_);
            this.bitField0_ |= 2;
         }

      }

      public static final Descriptors.Descriptor getDescriptor() {
         return ApiProto.internal_static_google_protobuf_Api_descriptor;
      }

      private RepeatedFieldBuilderV3<Method, Method.Builder, MethodOrBuilder> getMethodsFieldBuilder() {
         if (this.methodsBuilder_ == null) {
            List var3 = this.methods_;
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            this.methodsBuilder_ = new RepeatedFieldBuilderV3(var3, var2, this.getParentForChildren(), this.isClean());
            this.methods_ = null;
         }

         return this.methodsBuilder_;
      }

      private RepeatedFieldBuilderV3<Mixin, Mixin.Builder, MixinOrBuilder> getMixinsFieldBuilder() {
         if (this.mixinsBuilder_ == null) {
            List var2 = this.mixins_;
            boolean var1;
            if ((this.bitField0_ & 4) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            this.mixinsBuilder_ = new RepeatedFieldBuilderV3(var2, var1, this.getParentForChildren(), this.isClean());
            this.mixins_ = null;
         }

         return this.mixinsBuilder_;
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
            this.getMethodsFieldBuilder();
            this.getOptionsFieldBuilder();
            this.getMixinsFieldBuilder();
         }

      }

      public Builder addAllMethods(Iterable<? extends Method> var1) {
         RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
         if (var2 == null) {
            this.ensureMethodsIsMutable();
            AbstractMessageLite.Builder.addAll(var1, this.methods_);
            this.onChanged();
         } else {
            var2.addAllMessages(var1);
         }

         return this;
      }

      public Builder addAllMixins(Iterable<? extends Mixin> var1) {
         RepeatedFieldBuilderV3 var2 = this.mixinsBuilder_;
         if (var2 == null) {
            this.ensureMixinsIsMutable();
            AbstractMessageLite.Builder.addAll(var1, this.mixins_);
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

      public Builder addMethods(int var1, Method.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.methodsBuilder_;
         if (var3 == null) {
            this.ensureMethodsIsMutable();
            this.methods_.add(var1, var2.build());
            this.onChanged();
         } else {
            var3.addMessage(var1, var2.build());
         }

         return this;
      }

      public Builder addMethods(int var1, Method var2) {
         RepeatedFieldBuilderV3 var3 = this.methodsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureMethodsIsMutable();
            this.methods_.add(var1, var2);
            this.onChanged();
         } else {
            var3.addMessage(var1, var2);
         }

         return this;
      }

      public Builder addMethods(Method.Builder var1) {
         RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
         if (var2 == null) {
            this.ensureMethodsIsMutable();
            this.methods_.add(var1.build());
            this.onChanged();
         } else {
            var2.addMessage(var1.build());
         }

         return this;
      }

      public Builder addMethods(Method var1) {
         RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.ensureMethodsIsMutable();
            this.methods_.add(var1);
            this.onChanged();
         } else {
            var2.addMessage(var1);
         }

         return this;
      }

      public Method.Builder addMethodsBuilder() {
         return (Method.Builder)this.getMethodsFieldBuilder().addBuilder(Method.getDefaultInstance());
      }

      public Method.Builder addMethodsBuilder(int var1) {
         return (Method.Builder)this.getMethodsFieldBuilder().addBuilder(var1, Method.getDefaultInstance());
      }

      public Builder addMixins(int var1, Mixin.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.mixinsBuilder_;
         if (var3 == null) {
            this.ensureMixinsIsMutable();
            this.mixins_.add(var1, var2.build());
            this.onChanged();
         } else {
            var3.addMessage(var1, var2.build());
         }

         return this;
      }

      public Builder addMixins(int var1, Mixin var2) {
         RepeatedFieldBuilderV3 var3 = this.mixinsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureMixinsIsMutable();
            this.mixins_.add(var1, var2);
            this.onChanged();
         } else {
            var3.addMessage(var1, var2);
         }

         return this;
      }

      public Builder addMixins(Mixin.Builder var1) {
         RepeatedFieldBuilderV3 var2 = this.mixinsBuilder_;
         if (var2 == null) {
            this.ensureMixinsIsMutable();
            this.mixins_.add(var1.build());
            this.onChanged();
         } else {
            var2.addMessage(var1.build());
         }

         return this;
      }

      public Builder addMixins(Mixin var1) {
         RepeatedFieldBuilderV3 var2 = this.mixinsBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.ensureMixinsIsMutable();
            this.mixins_.add(var1);
            this.onChanged();
         } else {
            var2.addMessage(var1);
         }

         return this;
      }

      public Mixin.Builder addMixinsBuilder() {
         return (Mixin.Builder)this.getMixinsFieldBuilder().addBuilder(Mixin.getDefaultInstance());
      }

      public Mixin.Builder addMixinsBuilder(int var1) {
         return (Mixin.Builder)this.getMixinsFieldBuilder().addBuilder(var1, Mixin.getDefaultInstance());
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

      public Api build() {
         Api var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Api buildPartial() {
         Api var1 = new Api(this);
         var1.name_ = this.name_;
         RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
         if (var2 == null) {
            if ((this.bitField0_ & 1) != 0) {
               this.methods_ = Collections.unmodifiableList(this.methods_);
               this.bitField0_ &= -2;
            }

            var1.methods_ = this.methods_;
         } else {
            var1.methods_ = var2.build();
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

         var1.version_ = this.version_;
         SingleFieldBuilderV3 var3 = this.sourceContextBuilder_;
         if (var3 == null) {
            var1.sourceContext_ = this.sourceContext_;
         } else {
            var1.sourceContext_ = (SourceContext)var3.build();
         }

         var2 = this.mixinsBuilder_;
         if (var2 == null) {
            if ((this.bitField0_ & 4) != 0) {
               this.mixins_ = Collections.unmodifiableList(this.mixins_);
               this.bitField0_ &= -5;
            }

            var1.mixins_ = this.mixins_;
         } else {
            var1.mixins_ = var2.build();
         }

         var1.syntax_ = this.syntax_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.name_ = "";
         RepeatedFieldBuilderV3 var1 = this.methodsBuilder_;
         if (var1 == null) {
            this.methods_ = Collections.emptyList();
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

         this.version_ = "";
         if (this.sourceContextBuilder_ == null) {
            this.sourceContext_ = null;
         } else {
            this.sourceContext_ = null;
            this.sourceContextBuilder_ = null;
         }

         var1 = this.mixinsBuilder_;
         if (var1 == null) {
            this.mixins_ = Collections.emptyList();
            this.bitField0_ &= -5;
         } else {
            var1.clear();
         }

         this.syntax_ = 0;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearMethods() {
         RepeatedFieldBuilderV3 var1 = this.methodsBuilder_;
         if (var1 == null) {
            this.methods_ = Collections.emptyList();
            this.bitField0_ &= -2;
            this.onChanged();
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clearMixins() {
         RepeatedFieldBuilderV3 var1 = this.mixinsBuilder_;
         if (var1 == null) {
            this.mixins_ = Collections.emptyList();
            this.bitField0_ &= -5;
            this.onChanged();
         } else {
            var1.clear();
         }

         return this;
      }

      public Builder clearName() {
         this.name_ = Api.getDefaultInstance().getName();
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

      public Builder clearVersion() {
         this.version_ = Api.getDefaultInstance().getVersion();
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public Api getDefaultInstanceForType() {
         return Api.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return ApiProto.internal_static_google_protobuf_Api_descriptor;
      }

      public Method getMethods(int var1) {
         RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
         return var2 == null ? (Method)this.methods_.get(var1) : (Method)var2.getMessage(var1);
      }

      public Method.Builder getMethodsBuilder(int var1) {
         return (Method.Builder)this.getMethodsFieldBuilder().getBuilder(var1);
      }

      public List<Method.Builder> getMethodsBuilderList() {
         return this.getMethodsFieldBuilder().getBuilderList();
      }

      public int getMethodsCount() {
         RepeatedFieldBuilderV3 var1 = this.methodsBuilder_;
         return var1 == null ? this.methods_.size() : var1.getCount();
      }

      public List<Method> getMethodsList() {
         RepeatedFieldBuilderV3 var1 = this.methodsBuilder_;
         return var1 == null ? Collections.unmodifiableList(this.methods_) : var1.getMessageList();
      }

      public MethodOrBuilder getMethodsOrBuilder(int var1) {
         RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
         return var2 == null ? (MethodOrBuilder)this.methods_.get(var1) : (MethodOrBuilder)var2.getMessageOrBuilder(var1);
      }

      public List<? extends MethodOrBuilder> getMethodsOrBuilderList() {
         RepeatedFieldBuilderV3 var1 = this.methodsBuilder_;
         return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.methods_);
      }

      public Mixin getMixins(int var1) {
         RepeatedFieldBuilderV3 var2 = this.mixinsBuilder_;
         return var2 == null ? (Mixin)this.mixins_.get(var1) : (Mixin)var2.getMessage(var1);
      }

      public Mixin.Builder getMixinsBuilder(int var1) {
         return (Mixin.Builder)this.getMixinsFieldBuilder().getBuilder(var1);
      }

      public List<Mixin.Builder> getMixinsBuilderList() {
         return this.getMixinsFieldBuilder().getBuilderList();
      }

      public int getMixinsCount() {
         RepeatedFieldBuilderV3 var1 = this.mixinsBuilder_;
         return var1 == null ? this.mixins_.size() : var1.getCount();
      }

      public List<Mixin> getMixinsList() {
         RepeatedFieldBuilderV3 var1 = this.mixinsBuilder_;
         return var1 == null ? Collections.unmodifiableList(this.mixins_) : var1.getMessageList();
      }

      public MixinOrBuilder getMixinsOrBuilder(int var1) {
         RepeatedFieldBuilderV3 var2 = this.mixinsBuilder_;
         return var2 == null ? (MixinOrBuilder)this.mixins_.get(var1) : (MixinOrBuilder)var2.getMessageOrBuilder(var1);
      }

      public List<? extends MixinOrBuilder> getMixinsOrBuilderList() {
         RepeatedFieldBuilderV3 var1 = this.mixinsBuilder_;
         return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.mixins_);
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

      public String getVersion() {
         Object var1 = this.version_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.version_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getVersionBytes() {
         Object var1 = this.version_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.version_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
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
         return ApiProto.internal_static_google_protobuf_Api_fieldAccessorTable.ensureFieldAccessorsInitialized(Api.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(Api var1) {
         if (var1 == Api.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
            Object var3 = null;
            if (var2 == null) {
               if (!var1.methods_.isEmpty()) {
                  if (this.methods_.isEmpty()) {
                     this.methods_ = var1.methods_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureMethodsIsMutable();
                     this.methods_.addAll(var1.methods_);
                  }

                  this.onChanged();
               }
            } else if (!var1.methods_.isEmpty()) {
               if (this.methodsBuilder_.isEmpty()) {
                  this.methodsBuilder_.dispose();
                  this.methodsBuilder_ = null;
                  this.methods_ = var1.methods_;
                  this.bitField0_ &= -2;
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getMethodsFieldBuilder();
                  } else {
                     var2 = null;
                  }

                  this.methodsBuilder_ = var2;
               } else {
                  this.methodsBuilder_.addAllMessages(var1.methods_);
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
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getOptionsFieldBuilder();
                  } else {
                     var2 = null;
                  }

                  this.optionsBuilder_ = var2;
               } else {
                  this.optionsBuilder_.addAllMessages(var1.options_);
               }
            }

            if (!var1.getVersion().isEmpty()) {
               this.version_ = var1.version_;
               this.onChanged();
            }

            if (var1.hasSourceContext()) {
               this.mergeSourceContext(var1.getSourceContext());
            }

            if (this.mixinsBuilder_ == null) {
               if (!var1.mixins_.isEmpty()) {
                  if (this.mixins_.isEmpty()) {
                     this.mixins_ = var1.mixins_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureMixinsIsMutable();
                     this.mixins_.addAll(var1.mixins_);
                  }

                  this.onChanged();
               }
            } else if (!var1.mixins_.isEmpty()) {
               if (this.mixinsBuilder_.isEmpty()) {
                  this.mixinsBuilder_.dispose();
                  this.mixinsBuilder_ = null;
                  this.mixins_ = var1.mixins_;
                  this.bitField0_ &= -5;
                  var2 = (RepeatedFieldBuilderV3)var3;
                  if (GeneratedMessageV3.alwaysUseFieldBuilders) {
                     var2 = this.getMixinsFieldBuilder();
                  }

                  this.mixinsBuilder_ = var2;
               } else {
                  this.mixinsBuilder_.addAllMessages(var1.mixins_);
               }
            }

            if (var1.syntax_ != 0) {
               this.setSyntaxValue(var1.getSyntaxValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Api var14;
         label101: {
            InvalidProtocolBufferException var13;
            Api var15;
            try {
               var14 = (Api)Api.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Api)var11.getUnfinishedMessage();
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
         if (var1 instanceof Api) {
            return this.mergeFrom((Api)var1);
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

      public Builder removeMethods(int var1) {
         RepeatedFieldBuilderV3 var2 = this.methodsBuilder_;
         if (var2 == null) {
            this.ensureMethodsIsMutable();
            this.methods_.remove(var1);
            this.onChanged();
         } else {
            var2.remove(var1);
         }

         return this;
      }

      public Builder removeMixins(int var1) {
         RepeatedFieldBuilderV3 var2 = this.mixinsBuilder_;
         if (var2 == null) {
            this.ensureMixinsIsMutable();
            this.mixins_.remove(var1);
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

      public Builder setMethods(int var1, Method.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.methodsBuilder_;
         if (var3 == null) {
            this.ensureMethodsIsMutable();
            this.methods_.set(var1, var2.build());
            this.onChanged();
         } else {
            var3.setMessage(var1, var2.build());
         }

         return this;
      }

      public Builder setMethods(int var1, Method var2) {
         RepeatedFieldBuilderV3 var3 = this.methodsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureMethodsIsMutable();
            this.methods_.set(var1, var2);
            this.onChanged();
         } else {
            var3.setMessage(var1, var2);
         }

         return this;
      }

      public Builder setMixins(int var1, Mixin.Builder var2) {
         RepeatedFieldBuilderV3 var3 = this.mixinsBuilder_;
         if (var3 == null) {
            this.ensureMixinsIsMutable();
            this.mixins_.set(var1, var2.build());
            this.onChanged();
         } else {
            var3.setMessage(var1, var2.build());
         }

         return this;
      }

      public Builder setMixins(int var1, Mixin var2) {
         RepeatedFieldBuilderV3 var3 = this.mixinsBuilder_;
         if (var3 == null) {
            Objects.requireNonNull(var2);
            this.ensureMixinsIsMutable();
            this.mixins_.set(var1, var2);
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

      public Builder setVersion(String var1) {
         Objects.requireNonNull(var1);
         this.version_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setVersionBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.version_ = var1;
         this.onChanged();
         return this;
      }
   }
}
