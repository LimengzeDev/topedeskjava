package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;

public final class Timestamp extends GeneratedMessageV3 implements TimestampOrBuilder {
   private static final Timestamp DEFAULT_INSTANCE = new Timestamp();
   public static final int NANOS_FIELD_NUMBER = 2;
   private static final Parser<Timestamp> PARSER = new AbstractParser<Timestamp>() {
      public Timestamp parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Timestamp(var1, var2);
      }
   };
   public static final int SECONDS_FIELD_NUMBER = 1;
   private static final long serialVersionUID = 0L;
   private byte memoizedIsInitialized;
   private int nanos_;
   private long seconds_;

   private Timestamp() {
      this.memoizedIsInitialized = -1;
   }

   private Timestamp(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Timestamp(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Timestamp(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Timestamp(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Timestamp getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return TimestampProto.internal_static_google_protobuf_Timestamp_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Timestamp var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Timestamp parseDelimitedFrom(InputStream var0) throws IOException {
      return (Timestamp)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Timestamp parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Timestamp)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Timestamp parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Timestamp)PARSER.parseFrom(var0);
   }

   public static Timestamp parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Timestamp)PARSER.parseFrom(var0, var1);
   }

   public static Timestamp parseFrom(CodedInputStream var0) throws IOException {
      return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Timestamp parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Timestamp parseFrom(InputStream var0) throws IOException {
      return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Timestamp parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Timestamp)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Timestamp parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Timestamp)PARSER.parseFrom(var0);
   }

   public static Timestamp parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Timestamp)PARSER.parseFrom(var0, var1);
   }

   public static Timestamp parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Timestamp)PARSER.parseFrom(var0);
   }

   public static Timestamp parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Timestamp)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Timestamp> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Timestamp)) {
         return super.equals(var1);
      } else {
         Timestamp var2 = (Timestamp)var1;
         if (this.getSeconds() != var2.getSeconds()) {
            return false;
         } else if (this.getNanos() != var2.getNanos()) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Timestamp getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public int getNanos() {
      return this.nanos_;
   }

   public Parser<Timestamp> getParserForType() {
      return PARSER;
   }

   public long getSeconds() {
      return this.seconds_;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;
         long var4 = this.seconds_;
         if (var4 != 0L) {
            var1 = 0 + CodedOutputStream.computeInt64Size(1, var4);
         }

         int var3 = this.nanos_;
         int var2 = var1;
         if (var3 != 0) {
            var2 = var1 + CodedOutputStream.computeInt32Size(2, var3);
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
         int var1 = (((((779 + getDescriptor().hashCode()) * 37 + 1) * 53 + Internal.hashLong(this.getSeconds())) * 37 + 2) * 53 + this.getNanos()) * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return TimestampProto.internal_static_google_protobuf_Timestamp_fieldAccessorTable.ensureFieldAccessorsInitialized(Timestamp.class, Builder.class);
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
      return new Timestamp();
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
      long var3 = this.seconds_;
      if (var3 != 0L) {
         var1.writeInt64(1, var3);
      }

      int var2 = this.nanos_;
      if (var2 != 0) {
         var1.writeInt32(2, var2);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements TimestampOrBuilder {
      private int nanos_;
      private long seconds_;

      private Builder() {
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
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
         return TimestampProto.internal_static_google_protobuf_Timestamp_descriptor;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public Timestamp build() {
         Timestamp var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Timestamp buildPartial() {
         Timestamp var1 = new Timestamp(this);
         var1.seconds_ = this.seconds_;
         var1.nanos_ = this.nanos_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.seconds_ = 0L;
         this.nanos_ = 0;
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearNanos() {
         this.nanos_ = 0;
         this.onChanged();
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearSeconds() {
         this.seconds_ = 0L;
         this.onChanged();
         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public Timestamp getDefaultInstanceForType() {
         return Timestamp.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return TimestampProto.internal_static_google_protobuf_Timestamp_descriptor;
      }

      public int getNanos() {
         return this.nanos_;
      }

      public long getSeconds() {
         return this.seconds_;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return TimestampProto.internal_static_google_protobuf_Timestamp_fieldAccessorTable.ensureFieldAccessorsInitialized(Timestamp.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Timestamp var13;
         label101: {
            InvalidProtocolBufferException var14;
            try {
               var13 = (Timestamp)Timestamp.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var14 = var11;
               var13 = (Timestamp)var11.getUnfinishedMessage();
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
         if (var1 instanceof Timestamp) {
            return this.mergeFrom((Timestamp)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(Timestamp var1) {
         if (var1 == Timestamp.getDefaultInstance()) {
            return this;
         } else {
            if (var1.getSeconds() != 0L) {
               this.setSeconds(var1.getSeconds());
            }

            if (var1.getNanos() != 0) {
               this.setNanos(var1.getNanos());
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

      public Builder setNanos(int var1) {
         this.nanos_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         return (Builder)super.setRepeatedField(var1, var2, var3);
      }

      public Builder setSeconds(long var1) {
         this.seconds_ = var1;
         this.onChanged();
         return this;
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }
   }
}
