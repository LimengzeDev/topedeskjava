package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class Method extends GeneratedMessageV3 implements MethodOrBuilder {
   private static final Method DEFAULT_INSTANCE = new Method();
   public static final int NAME_FIELD_NUMBER = 1;
   public static final int OPTIONS_FIELD_NUMBER = 6;
   private static final Parser<Method> PARSER = new AbstractParser<Method>() {
      public Method parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Method(var1, var2);
      }
   };
   public static final int REQUEST_STREAMING_FIELD_NUMBER = 3;
   public static final int REQUEST_TYPE_URL_FIELD_NUMBER = 2;
   public static final int RESPONSE_STREAMING_FIELD_NUMBER = 5;
   public static final int RESPONSE_TYPE_URL_FIELD_NUMBER = 4;
   public static final int SYNTAX_FIELD_NUMBER = 7;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private volatile Object name_;
   private List<Option> options_;
   private boolean requestStreaming_;
   private volatile Object requestTypeUrl_;
   private boolean responseStreaming_;
   private volatile Object responseTypeUrl_;
   private int syntax_;

   private Method() {
      this.memoizedIsInitialized = -1;
      this.name_ = "";
      this.requestTypeUrl_ = "";
      this.responseTypeUrl_ = "";
      this.options_ = Collections.emptyList();
      this.syntax_ = 0;
   }

   private Method(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Method(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Method(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Method(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Method getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return ApiProto.internal_static_google_protobuf_Method_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Method var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Method parseDelimitedFrom(InputStream var0) throws IOException {
      return (Method)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Method parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Method)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Method parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Method)PARSER.parseFrom(var0);
   }

   public static Method parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Method)PARSER.parseFrom(var0, var1);
   }

   public static Method parseFrom(CodedInputStream var0) throws IOException {
      return (Method)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Method parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Method)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Method parseFrom(InputStream var0) throws IOException {
      return (Method)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Method parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Method)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Method parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Method)PARSER.parseFrom(var0);
   }

   public static Method parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Method)PARSER.parseFrom(var0, var1);
   }

   public static Method parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Method)PARSER.parseFrom(var0);
   }

   public static Method parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Method)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Method> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Method)) {
         return super.equals(var1);
      } else {
         Method var2 = (Method)var1;
         if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (!this.getRequestTypeUrl().equals(var2.getRequestTypeUrl())) {
            return false;
         } else if (this.getRequestStreaming() != var2.getRequestStreaming()) {
            return false;
         } else if (!this.getResponseTypeUrl().equals(var2.getResponseTypeUrl())) {
            return false;
         } else if (this.getResponseStreaming() != var2.getResponseStreaming()) {
            return false;
         } else if (!this.getOptionsList().equals(var2.getOptionsList())) {
            return false;
         } else if (this.syntax_ != var2.syntax_) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Method getDefaultInstanceForType() {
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

   public Parser<Method> getParserForType() {
      return PARSER;
   }

   public boolean getRequestStreaming() {
      return this.requestStreaming_;
   }

   public String getRequestTypeUrl() {
      Object var1 = this.requestTypeUrl_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.requestTypeUrl_ = var2;
         return var2;
      }
   }

   public ByteString getRequestTypeUrlBytes() {
      Object var1 = this.requestTypeUrl_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.requestTypeUrl_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
   }

   public boolean getResponseStreaming() {
      return this.responseStreaming_;
   }

   public String getResponseTypeUrl() {
      Object var1 = this.responseTypeUrl_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.responseTypeUrl_ = var2;
         return var2;
      }
   }

   public ByteString getResponseTypeUrlBytes() {
      Object var1 = this.responseTypeUrl_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.responseTypeUrl_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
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

         int var2 = var1;
         if (!this.getRequestTypeUrlBytes().isEmpty()) {
            var2 = var1 + GeneratedMessageV3.computeStringSize(2, this.requestTypeUrl_);
         }

         var5 = this.requestStreaming_;
         var1 = var2;
         if (var5) {
            var1 = var2 + CodedOutputStream.computeBoolSize(3, var5);
         }

         var2 = var1;
         if (!this.getResponseTypeUrlBytes().isEmpty()) {
            var2 = var1 + GeneratedMessageV3.computeStringSize(4, this.responseTypeUrl_);
         }

         var5 = this.responseStreaming_;
         var1 = var2;
         int var3 = var4;
         if (var5) {
            var1 = var2 + CodedOutputStream.computeBoolSize(5, var5);
            var3 = var4;
         }

         while(var3 < this.options_.size()) {
            var1 += CodedOutputStream.computeMessageSize(6, (MessageLite)this.options_.get(var3));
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

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var2 = ((((((((((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getName().hashCode()) * 37 + 2) * 53 + this.getRequestTypeUrl().hashCode()) * 37 + 3) * 53 + Internal.hashBoolean(this.getRequestStreaming())) * 37 + 4) * 53 + this.getResponseTypeUrl().hashCode()) * 37 + 5) * 53 + Internal.hashBoolean(this.getResponseStreaming());
         int var1 = var2;
         if (this.getOptionsCount() > 0) {
            var1 = (var2 * 37 + 6) * 53 + this.getOptionsList().hashCode();
         }

         var1 = ((var1 * 37 + 7) * 53 + this.syntax_) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return ApiProto.internal_static_google_protobuf_Method_fieldAccessorTable.ensureFieldAccessorsInitialized(Method.class, Builder.class);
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
      return new Method();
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

      if (!this.getRequestTypeUrlBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 2, this.requestTypeUrl_);
      }

      boolean var3 = this.requestStreaming_;
      if (var3) {
         var1.writeBool(3, var3);
      }

      if (!this.getResponseTypeUrlBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 4, this.responseTypeUrl_);
      }

      var3 = this.responseStreaming_;
      if (var3) {
         var1.writeBool(5, var3);
      }

      for(int var2 = 0; var2 < this.options_.size(); ++var2) {
         var1.writeMessage(6, (MessageLite)this.options_.get(var2));
      }

      if (this.syntax_ != Syntax.SYNTAX_PROTO2.getNumber()) {
         var1.writeEnum(7, this.syntax_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MethodOrBuilder {
      private int bitField0_;
      private Object name_;
      private RepeatedFieldBuilderV3<Option, Option.Builder, OptionOrBuilder> optionsBuilder_;
      private List<Option> options_;
      private boolean requestStreaming_;
      private Object requestTypeUrl_;
      private boolean responseStreaming_;
      private Object responseTypeUrl_;
      private int syntax_;

      private Builder() {
         this.name_ = "";
         this.requestTypeUrl_ = "";
         this.responseTypeUrl_ = "";
         this.options_ = Collections.emptyList();
         this.syntax_ = 0;
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.name_ = "";
         this.requestTypeUrl_ = "";
         this.responseTypeUrl_ = "";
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

      private void ensureOptionsIsMutable() {
         if ((this.bitField0_ & 1) == 0) {
            this.options_ = new ArrayList(this.options_);
            this.bitField0_ |= 1;
         }

      }

      public static final Descriptors.Descriptor getDescriptor() {
         return ApiProto.internal_static_google_protobuf_Method_descriptor;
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

      public Method build() {
         Method var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Method buildPartial() {
         Method var1 = new Method(this);
         var1.name_ = this.name_;
         var1.requestTypeUrl_ = this.requestTypeUrl_;
         var1.requestStreaming_ = this.requestStreaming_;
         var1.responseTypeUrl_ = this.responseTypeUrl_;
         var1.responseStreaming_ = this.responseStreaming_;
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

         var1.syntax_ = this.syntax_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.name_ = "";
         this.requestTypeUrl_ = "";
         this.requestStreaming_ = false;
         this.responseTypeUrl_ = "";
         this.responseStreaming_ = false;
         RepeatedFieldBuilderV3 var1 = this.optionsBuilder_;
         if (var1 == null) {
            this.options_ = Collections.emptyList();
            this.bitField0_ &= -2;
         } else {
            var1.clear();
         }

         this.syntax_ = 0;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearName() {
         this.name_ = Method.getDefaultInstance().getName();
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

      public Builder clearRequestStreaming() {
         this.requestStreaming_ = false;
         this.onChanged();
         return this;
      }

      public Builder clearRequestTypeUrl() {
         this.requestTypeUrl_ = Method.getDefaultInstance().getRequestTypeUrl();
         this.onChanged();
         return this;
      }

      public Builder clearResponseStreaming() {
         this.responseStreaming_ = false;
         this.onChanged();
         return this;
      }

      public Builder clearResponseTypeUrl() {
         this.responseTypeUrl_ = Method.getDefaultInstance().getResponseTypeUrl();
         this.onChanged();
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

      public Method getDefaultInstanceForType() {
         return Method.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return ApiProto.internal_static_google_protobuf_Method_descriptor;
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

      public boolean getRequestStreaming() {
         return this.requestStreaming_;
      }

      public String getRequestTypeUrl() {
         Object var1 = this.requestTypeUrl_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.requestTypeUrl_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getRequestTypeUrlBytes() {
         Object var1 = this.requestTypeUrl_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.requestTypeUrl_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public boolean getResponseStreaming() {
         return this.responseStreaming_;
      }

      public String getResponseTypeUrl() {
         Object var1 = this.responseTypeUrl_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.responseTypeUrl_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getResponseTypeUrlBytes() {
         Object var1 = this.responseTypeUrl_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.responseTypeUrl_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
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

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return ApiProto.internal_static_google_protobuf_Method_fieldAccessorTable.ensureFieldAccessorsInitialized(Method.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Method var13;
         label101: {
            InvalidProtocolBufferException var14;
            try {
               var13 = (Method)Method.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var14 = var11;
               var13 = (Method)var11.getUnfinishedMessage();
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
         if (var1 instanceof Method) {
            return this.mergeFrom((Method)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(Method var1) {
         if (var1 == Method.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            if (!var1.getRequestTypeUrl().isEmpty()) {
               this.requestTypeUrl_ = var1.requestTypeUrl_;
               this.onChanged();
            }

            if (var1.getRequestStreaming()) {
               this.setRequestStreaming(var1.getRequestStreaming());
            }

            if (!var1.getResponseTypeUrl().isEmpty()) {
               this.responseTypeUrl_ = var1.responseTypeUrl_;
               this.onChanged();
            }

            if (var1.getResponseStreaming()) {
               this.setResponseStreaming(var1.getResponseStreaming());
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

            if (var1.syntax_ != 0) {
               this.setSyntaxValue(var1.getSyntaxValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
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

      public Builder setRequestStreaming(boolean var1) {
         this.requestStreaming_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setRequestTypeUrl(String var1) {
         Objects.requireNonNull(var1);
         this.requestTypeUrl_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setRequestTypeUrlBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.requestTypeUrl_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setResponseStreaming(boolean var1) {
         this.responseStreaming_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setResponseTypeUrl(String var1) {
         Objects.requireNonNull(var1);
         this.responseTypeUrl_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setResponseTypeUrlBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.responseTypeUrl_ = var1;
         this.onChanged();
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
