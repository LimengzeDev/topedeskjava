package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.Objects;

public final class FieldMask extends GeneratedMessageV3 implements FieldMaskOrBuilder {
   private static final FieldMask DEFAULT_INSTANCE = new FieldMask();
   private static final Parser<FieldMask> PARSER = new AbstractParser<FieldMask>() {
      public FieldMask parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new FieldMask(var1, var2);
      }
   };
   public static final int PATHS_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private LazyStringList paths_;

   private FieldMask() {
      this.memoizedIsInitialized = -1;
      this.paths_ = LazyStringArrayList.EMPTY;
   }

   private FieldMask(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   FieldMask(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private FieldMask(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   FieldMask(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static FieldMask getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return FieldMaskProto.internal_static_google_protobuf_FieldMask_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(FieldMask var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static FieldMask parseDelimitedFrom(InputStream var0) throws IOException {
      return (FieldMask)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static FieldMask parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (FieldMask)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static FieldMask parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (FieldMask)PARSER.parseFrom(var0);
   }

   public static FieldMask parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (FieldMask)PARSER.parseFrom(var0, var1);
   }

   public static FieldMask parseFrom(CodedInputStream var0) throws IOException {
      return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static FieldMask parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static FieldMask parseFrom(InputStream var0) throws IOException {
      return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static FieldMask parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (FieldMask)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static FieldMask parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (FieldMask)PARSER.parseFrom(var0);
   }

   public static FieldMask parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (FieldMask)PARSER.parseFrom(var0, var1);
   }

   public static FieldMask parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (FieldMask)PARSER.parseFrom(var0);
   }

   public static FieldMask parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (FieldMask)PARSER.parseFrom(var0, var1);
   }

   public static Parser<FieldMask> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof FieldMask)) {
         return super.equals(var1);
      } else {
         FieldMask var2 = (FieldMask)var1;
         if (!this.getPathsList().equals(var2.getPathsList())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public FieldMask getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<FieldMask> getParserForType() {
      return PARSER;
   }

   public String getPaths(int var1) {
      return (String)this.paths_.get(var1);
   }

   public ByteString getPathsBytes(int var1) {
      return this.paths_.getByteString(var1);
   }

   public int getPathsCount() {
      return this.paths_.size();
   }

   public ProtocolStringList getPathsList() {
      return this.paths_;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         int var2 = 0;

         for(var1 = 0; var2 < this.paths_.size(); ++var2) {
            var1 += computeStringSizeNoTag(this.paths_.getRaw(var2));
         }

         var1 = 0 + var1 + this.getPathsList().size() * 1 + this.unknownFields.getSerializedSize();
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
         int var2 = 779 + getDescriptor().hashCode();
         int var1 = var2;
         if (this.getPathsCount() > 0) {
            var1 = (var2 * 37 + 1) * 53 + this.getPathsList().hashCode();
         }

         var1 = var1 * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return FieldMaskProto.internal_static_google_protobuf_FieldMask_fieldAccessorTable.ensureFieldAccessorsInitialized(FieldMask.class, Builder.class);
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
      return new FieldMask();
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
      for(int var2 = 0; var2 < this.paths_.size(); ++var2) {
         GeneratedMessageV3.writeString(var1, 1, this.paths_.getRaw(var2));
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FieldMaskOrBuilder {
      private int bitField0_;
      private LazyStringList paths_;

      private Builder() {
         this.paths_ = LazyStringArrayList.EMPTY;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.paths_ = LazyStringArrayList.EMPTY;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      private void ensurePathsIsMutable() {
         if ((this.bitField0_ & 1) == 0) {
            this.paths_ = new LazyStringArrayList(this.paths_);
            this.bitField0_ |= 1;
         }

      }

      public static final Descriptors.Descriptor getDescriptor() {
         return FieldMaskProto.internal_static_google_protobuf_FieldMask_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addAllPaths(Iterable<String> var1) {
         this.ensurePathsIsMutable();
         AbstractMessageLite.Builder.addAll(var1, (List)this.paths_);
         this.onChanged();
         return this;
      }

      public Builder addPaths(String var1) {
         Objects.requireNonNull(var1);
         this.ensurePathsIsMutable();
         this.paths_.add((Object)var1);
         this.onChanged();
         return this;
      }

      public Builder addPathsBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.ensurePathsIsMutable();
         this.paths_.add(var1);
         this.onChanged();
         return this;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public FieldMask build() {
         FieldMask var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public FieldMask buildPartial() {
         FieldMask var1 = new FieldMask(this);
         if ((this.bitField0_ & 1) != 0) {
            this.paths_ = this.paths_.getUnmodifiableView();
            this.bitField0_ &= -2;
         }

         var1.paths_ = this.paths_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.paths_ = LazyStringArrayList.EMPTY;
         this.bitField0_ &= -2;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearPaths() {
         this.paths_ = LazyStringArrayList.EMPTY;
         this.bitField0_ &= -2;
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public FieldMask getDefaultInstanceForType() {
         return FieldMask.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return FieldMaskProto.internal_static_google_protobuf_FieldMask_descriptor;
      }

      public String getPaths(int var1) {
         return (String)this.paths_.get(var1);
      }

      public ByteString getPathsBytes(int var1) {
         return this.paths_.getByteString(var1);
      }

      public int getPathsCount() {
         return this.paths_.size();
      }

      public ProtocolStringList getPathsList() {
         return this.paths_.getUnmodifiableView();
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return FieldMaskProto.internal_static_google_protobuf_FieldMask_fieldAccessorTable.ensureFieldAccessorsInitialized(FieldMask.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         FieldMask var13;
         label99: {
            InvalidProtocolBufferException var14;
            try {
               try {
                  var13 = (FieldMask)FieldMask.PARSER.parsePartialFrom(var1, var2);
                  break label99;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (FieldMask)var11.getUnfinishedMessage();
               }
            } catch (Throwable var12) {
               if (var3 != null) {
                  this.mergeFrom((FieldMask)var3);
               }

               throw var12;
            }

            try {
               throw var14.unwrapIOException();
            } finally {
               ;
            }
         }

         if (var13 != null) {
            this.mergeFrom(var13);
         }

         return this;
      }

      public Builder mergeFrom(FieldMask var1) {
         if (var1 == FieldMask.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.paths_.isEmpty()) {
               if (this.paths_.isEmpty()) {
                  this.paths_ = var1.paths_;
                  this.bitField0_ &= -2;
               } else {
                  this.ensurePathsIsMutable();
                  this.paths_.addAll(var1.paths_);
               }

               this.onChanged();
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(Message var1) {
         if (var1 instanceof FieldMask) {
            return this.mergeFrom((FieldMask)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.setField(var1, var2);
      }

      public Builder setPaths(int var1, String var2) {
         Objects.requireNonNull(var2);
         this.ensurePathsIsMutable();
         this.paths_.set(var1, (Object)var2);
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
