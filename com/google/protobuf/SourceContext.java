package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class SourceContext extends GeneratedMessageV3 implements SourceContextOrBuilder {
   private static final SourceContext DEFAULT_INSTANCE = new SourceContext();
   public static final int FILE_NAME_FIELD_NUMBER = 1;
   private static final Parser<SourceContext> PARSER = new AbstractParser<SourceContext>() {
      public SourceContext parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new SourceContext(var1, var2);
      }
   };
   private static final long serialVersionUID = 0L;
   private volatile Object fileName_;
   private byte memoizedIsInitialized;

   private SourceContext() {
      this.memoizedIsInitialized = -1;
      this.fileName_ = "";
   }

   private SourceContext(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   SourceContext(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private SourceContext(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   SourceContext(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static SourceContext getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return SourceContextProto.internal_static_google_protobuf_SourceContext_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(SourceContext var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static SourceContext parseDelimitedFrom(InputStream var0) throws IOException {
      return (SourceContext)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static SourceContext parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (SourceContext)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static SourceContext parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (SourceContext)PARSER.parseFrom(var0);
   }

   public static SourceContext parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (SourceContext)PARSER.parseFrom(var0, var1);
   }

   public static SourceContext parseFrom(CodedInputStream var0) throws IOException {
      return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static SourceContext parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static SourceContext parseFrom(InputStream var0) throws IOException {
      return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static SourceContext parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (SourceContext)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static SourceContext parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (SourceContext)PARSER.parseFrom(var0);
   }

   public static SourceContext parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (SourceContext)PARSER.parseFrom(var0, var1);
   }

   public static SourceContext parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (SourceContext)PARSER.parseFrom(var0);
   }

   public static SourceContext parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (SourceContext)PARSER.parseFrom(var0, var1);
   }

   public static Parser<SourceContext> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof SourceContext)) {
         return super.equals(var1);
      } else {
         SourceContext var2 = (SourceContext)var1;
         if (!this.getFileName().equals(var2.getFileName())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public SourceContext getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public String getFileName() {
      Object var1 = this.fileName_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.fileName_ = var2;
         return var2;
      }
   }

   public ByteString getFileNameBytes() {
      Object var1 = this.fileName_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.fileName_ = var2;
         return var2;
      } else {
         return (ByteString)var1;
      }
   }

   public Parser<SourceContext> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         if (!this.getFileNameBytes().isEmpty()) {
            var1 = 0 + GeneratedMessageV3.computeStringSize(1, this.fileName_);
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
         int var1 = (((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getFileName().hashCode()) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return SourceContextProto.internal_static_google_protobuf_SourceContext_fieldAccessorTable.ensureFieldAccessorsInitialized(SourceContext.class, Builder.class);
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
      return new SourceContext();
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
      if (!this.getFileNameBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 1, this.fileName_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements SourceContextOrBuilder {
      private Object fileName_;

      private Builder() {
         this.fileName_ = "";
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.fileName_ = "";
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
         return SourceContextProto.internal_static_google_protobuf_SourceContext_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public SourceContext build() {
         SourceContext var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public SourceContext buildPartial() {
         SourceContext var1 = new SourceContext(this);
         var1.fileName_ = this.fileName_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.fileName_ = "";
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearFileName() {
         this.fileName_ = SourceContext.getDefaultInstance().getFileName();
         this.onChanged();
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public SourceContext getDefaultInstanceForType() {
         return SourceContext.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return SourceContextProto.internal_static_google_protobuf_SourceContext_descriptor;
      }

      public String getFileName() {
         Object var1 = this.fileName_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.fileName_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getFileNameBytes() {
         Object var1 = this.fileName_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.fileName_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return SourceContextProto.internal_static_google_protobuf_SourceContext_fieldAccessorTable.ensureFieldAccessorsInitialized(SourceContext.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         SourceContext var14;
         label101: {
            InvalidProtocolBufferException var13;
            SourceContext var15;
            try {
               var14 = (SourceContext)SourceContext.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (SourceContext)var11.getUnfinishedMessage();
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
         if (var1 instanceof SourceContext) {
            return this.mergeFrom((SourceContext)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(SourceContext var1) {
         if (var1 == SourceContext.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getFileName().isEmpty()) {
               this.fileName_ = var1.fileName_;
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

      public Builder setFileName(String var1) {
         Objects.requireNonNull(var1);
         this.fileName_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setFileNameBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.fileName_ = var1;
         this.onChanged();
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
