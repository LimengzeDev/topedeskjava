package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class Mixin extends GeneratedMessageV3 implements MixinOrBuilder {
   private static final Mixin DEFAULT_INSTANCE = new Mixin();
   public static final int NAME_FIELD_NUMBER = 1;
   private static final Parser<Mixin> PARSER = new AbstractParser<Mixin>() {
      public Mixin parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Mixin(var1, var2);
      }
   };
   public static final int ROOT_FIELD_NUMBER = 2;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private volatile Object name_;
   private volatile Object root_;

   private Mixin() {
      this.memoizedIsInitialized = -1;
      this.name_ = "";
      this.root_ = "";
   }

   private Mixin(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Mixin(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Mixin(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Mixin(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Mixin getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return ApiProto.internal_static_google_protobuf_Mixin_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Mixin var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Mixin parseDelimitedFrom(InputStream var0) throws IOException {
      return (Mixin)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Mixin parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Mixin)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Mixin parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Mixin)PARSER.parseFrom(var0);
   }

   public static Mixin parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Mixin)PARSER.parseFrom(var0, var1);
   }

   public static Mixin parseFrom(CodedInputStream var0) throws IOException {
      return (Mixin)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Mixin parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Mixin)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Mixin parseFrom(InputStream var0) throws IOException {
      return (Mixin)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Mixin parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Mixin)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Mixin parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Mixin)PARSER.parseFrom(var0);
   }

   public static Mixin parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Mixin)PARSER.parseFrom(var0, var1);
   }

   public static Mixin parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Mixin)PARSER.parseFrom(var0);
   }

   public static Mixin parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Mixin)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Mixin> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Mixin)) {
         return super.equals(var1);
      } else {
         Mixin var2 = (Mixin)var1;
         if (!this.getName().equals(var2.getName())) {
            return false;
         } else if (!this.getRoot().equals(var2.getRoot())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Mixin getDefaultInstanceForType() {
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

   public Parser<Mixin> getParserForType() {
      return PARSER;
   }

   public String getRoot() {
      Object var1 = this.root_;
      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         this.root_ = var2;
         return var2;
      }
   }

   public ByteString getRootBytes() {
      Object var1 = this.root_;
      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         this.root_ = var2;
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
         var1 = 0;
         if (!this.getNameBytes().isEmpty()) {
            var1 = 0 + GeneratedMessageV3.computeStringSize(1, this.name_);
         }

         int var2 = var1;
         if (!this.getRootBytes().isEmpty()) {
            var2 = var1 + GeneratedMessageV3.computeStringSize(2, this.root_);
         }

         var1 = var2 + this.unknownFields.getSerializedSize();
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
         int var1 = (((((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getName().hashCode()) * 37 + 2) * 53 + this.getRoot().hashCode()) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return ApiProto.internal_static_google_protobuf_Mixin_fieldAccessorTable.ensureFieldAccessorsInitialized(Mixin.class, Builder.class);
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
      return new Mixin();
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

      if (!this.getRootBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 2, this.root_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements MixinOrBuilder {
      private Object name_;
      private Object root_;

      private Builder() {
         this.name_ = "";
         this.root_ = "";
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.name_ = "";
         this.root_ = "";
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
         return ApiProto.internal_static_google_protobuf_Mixin_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public Mixin build() {
         Mixin var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Mixin buildPartial() {
         Mixin var1 = new Mixin(this);
         var1.name_ = this.name_;
         var1.root_ = this.root_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.name_ = "";
         this.root_ = "";
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearName() {
         this.name_ = Mixin.getDefaultInstance().getName();
         this.onChanged();
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearRoot() {
         this.root_ = Mixin.getDefaultInstance().getRoot();
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public Mixin getDefaultInstanceForType() {
         return Mixin.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return ApiProto.internal_static_google_protobuf_Mixin_descriptor;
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

      public String getRoot() {
         Object var1 = this.root_;
         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            this.root_ = var2;
            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getRootBytes() {
         Object var1 = this.root_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.root_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return ApiProto.internal_static_google_protobuf_Mixin_fieldAccessorTable.ensureFieldAccessorsInitialized(Mixin.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Mixin var14;
         label101: {
            InvalidProtocolBufferException var13;
            Mixin var15;
            try {
               var14 = (Mixin)Mixin.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Mixin)var11.getUnfinishedMessage();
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
         if (var1 instanceof Mixin) {
            return this.mergeFrom((Mixin)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(Mixin var1) {
         if (var1 == Mixin.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getName().isEmpty()) {
               this.name_ = var1.name_;
               this.onChanged();
            }

            if (!var1.getRoot().isEmpty()) {
               this.root_ = var1.root_;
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

      public Builder setRoot(String var1) {
         Objects.requireNonNull(var1);
         this.root_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setRootBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.root_ = var1;
         this.onChanged();
         return this;
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }
   }
}
