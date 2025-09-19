package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class Any extends GeneratedMessageV3 implements AnyOrBuilder {
   private static final Any DEFAULT_INSTANCE = new Any();
   private static final Parser<Any> PARSER = new AbstractParser<Any>() {
      public Any parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Any(var1, var2);
      }
   };
   public static final int TYPE_URL_FIELD_NUMBER = 1;
   public static final int VALUE_FIELD_NUMBER = 2;
   private static final long serialVersionUID = 0L;
   private volatile Message cachedUnpackValue;
   private byte memoizedIsInitialized;
   private volatile Object typeUrl_;
   private ByteString value_;

   private Any() {
      this.memoizedIsInitialized = -1;
      this.typeUrl_ = "";
      this.value_ = ByteString.EMPTY;
   }

   private Any(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Any(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Any(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Any(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Any getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return AnyProto.internal_static_google_protobuf_Any_descriptor;
   }

   private static String getTypeNameFromTypeUrl(String var0) {
      int var1 = var0.lastIndexOf(47);
      if (var1 == -1) {
         var0 = "";
      } else {
         var0 = var0.substring(var1 + 1);
      }

      return var0;
   }

   private static String getTypeUrl(String var0, Descriptors.Descriptor var1) {
      StringBuilder var2;
      if (var0.endsWith("/")) {
         var2 = new StringBuilder();
         var2.append(var0);
         var2.append(var1.getFullName());
         var0 = var2.toString();
      } else {
         var2 = new StringBuilder();
         var2.append(var0);
         var2.append("/");
         var2.append(var1.getFullName());
         var0 = var2.toString();
      }

      return var0;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Any var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static <T extends Message> Any pack(T var0) {
      return newBuilder().setTypeUrl(getTypeUrl("type.googleapis.com", var0.getDescriptorForType())).setValue(var0.toByteString()).build();
   }

   public static <T extends Message> Any pack(T var0, String var1) {
      return newBuilder().setTypeUrl(getTypeUrl(var1, var0.getDescriptorForType())).setValue(var0.toByteString()).build();
   }

   public static Any parseDelimitedFrom(InputStream var0) throws IOException {
      return (Any)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Any parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Any)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Any parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Any)PARSER.parseFrom(var0);
   }

   public static Any parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Any)PARSER.parseFrom(var0, var1);
   }

   public static Any parseFrom(CodedInputStream var0) throws IOException {
      return (Any)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Any parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Any)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Any parseFrom(InputStream var0) throws IOException {
      return (Any)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Any parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Any)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Any parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Any)PARSER.parseFrom(var0);
   }

   public static Any parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Any)PARSER.parseFrom(var0, var1);
   }

   public static Any parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Any)PARSER.parseFrom(var0);
   }

   public static Any parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Any)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Any> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Any)) {
         return super.equals(var1);
      } else {
         Any var2 = (Any)var1;
         if (!this.getTypeUrl().equals(var2.getTypeUrl())) {
            return false;
         } else if (!this.getValue().equals(var2.getValue())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Any getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public Parser<Any> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         if (!this.getTypeUrlBytes().isEmpty()) {
            var1 = 0 + GeneratedMessageV3.computeStringSize(1, this.typeUrl_);
         }

         int var2 = var1;
         if (!this.value_.isEmpty()) {
            var2 = var1 + CodedOutputStream.computeBytesSize(2, this.value_);
         }

         var1 = var2 + this.unknownFields.getSerializedSize();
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

   public ByteString getValue() {
      return this.value_;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         int var1 = (((((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + this.getTypeUrl().hashCode()) * 37 + 2) * 53 + this.getValue().hashCode()) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return AnyProto.internal_static_google_protobuf_Any_fieldAccessorTable.ensureFieldAccessorsInitialized(Any.class, Builder.class);
   }

   public <T extends Message> boolean is(Class<T> var1) {
      Message var2 = (Message)Internal.getDefaultInstance(var1);
      return getTypeNameFromTypeUrl(this.getTypeUrl()).equals(var2.getDescriptorForType().getFullName());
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
      return new Any();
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

   public <T extends Message> T unpack(Class<T> var1) throws InvalidProtocolBufferException {
      boolean var2;
      if (this.cachedUnpackValue != null) {
         if (this.cachedUnpackValue.getClass() == var1) {
            return this.cachedUnpackValue;
         }

         var2 = true;
      } else {
         var2 = false;
      }

      if (!var2 && this.is(var1)) {
         Message var3 = (Message)((Message)Internal.getDefaultInstance(var1)).getParserForType().parseFrom(this.getValue());
         this.cachedUnpackValue = var3;
         return var3;
      } else {
         throw new InvalidProtocolBufferException("Type of the Any message does not match the given class.");
      }
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      if (!this.getTypeUrlBytes().isEmpty()) {
         GeneratedMessageV3.writeString(var1, 1, this.typeUrl_);
      }

      if (!this.value_.isEmpty()) {
         var1.writeBytes(2, this.value_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements AnyOrBuilder {
      private Object typeUrl_;
      private ByteString value_;

      private Builder() {
         this.typeUrl_ = "";
         this.value_ = ByteString.EMPTY;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(Object var1) {
         this();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.typeUrl_ = "";
         this.value_ = ByteString.EMPTY;
         this.maybeForceBuilderInitialization();
      }

      // $FF: synthetic method
      Builder(GeneratedMessageV3.BuilderParent var1, Object var2) {
         this(var1);
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return AnyProto.internal_static_google_protobuf_Any_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public Any build() {
         Any var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Any buildPartial() {
         Any var1 = new Any(this);
         var1.typeUrl_ = this.typeUrl_;
         var1.value_ = this.value_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.typeUrl_ = "";
         this.value_ = ByteString.EMPTY;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearTypeUrl() {
         this.typeUrl_ = Any.getDefaultInstance().getTypeUrl();
         this.onChanged();
         return this;
      }

      public Builder clearValue() {
         this.value_ = Any.getDefaultInstance().getValue();
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public Any getDefaultInstanceForType() {
         return Any.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return AnyProto.internal_static_google_protobuf_Any_descriptor;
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

      public ByteString getValue() {
         return this.value_;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return AnyProto.internal_static_google_protobuf_Any_fieldAccessorTable.ensureFieldAccessorsInitialized(Any.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(Any var1) {
         if (var1 == Any.getDefaultInstance()) {
            return this;
         } else {
            if (!var1.getTypeUrl().isEmpty()) {
               this.typeUrl_ = var1.typeUrl_;
               this.onChanged();
            }

            if (var1.getValue() != ByteString.EMPTY) {
               this.setValue(var1.getValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Any var14;
         label101: {
            InvalidProtocolBufferException var13;
            Any var15;
            try {
               var14 = (Any)Any.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Any)var11.getUnfinishedMessage();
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
         if (var1 instanceof Any) {
            return this.mergeFrom((Any)var1);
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

      public Builder setValue(ByteString var1) {
         Objects.requireNonNull(var1);
         this.value_ = var1;
         this.onChanged();
         return this;
      }
   }
}
