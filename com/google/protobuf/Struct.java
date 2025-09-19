package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;

public final class Struct extends GeneratedMessageV3 implements StructOrBuilder {
   private static final Struct DEFAULT_INSTANCE = new Struct();
   public static final int FIELDS_FIELD_NUMBER = 1;
   private static final Parser<Struct> PARSER = new AbstractParser<Struct>() {
      public Struct parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Struct(var1, var2);
      }
   };
   private static final long serialVersionUID = 0L;
   private MapField<String, Value> fields_;
   private byte memoizedIsInitialized;

   private Struct() {
      this.memoizedIsInitialized = -1;
   }

   private Struct(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Struct(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Struct(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Struct(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Struct getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return StructProto.internal_static_google_protobuf_Struct_descriptor;
   }

   private MapField<String, Value> internalGetFields() {
      MapField var2 = this.fields_;
      MapField var1 = var2;
      if (var2 == null) {
         var1 = MapField.emptyMapField(Struct.FieldsDefaultEntryHolder.defaultEntry);
      }

      return var1;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Struct var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Struct parseDelimitedFrom(InputStream var0) throws IOException {
      return (Struct)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Struct parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Struct)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Struct parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Struct)PARSER.parseFrom(var0);
   }

   public static Struct parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Struct)PARSER.parseFrom(var0, var1);
   }

   public static Struct parseFrom(CodedInputStream var0) throws IOException {
      return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Struct parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Struct parseFrom(InputStream var0) throws IOException {
      return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Struct parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Struct)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Struct parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Struct)PARSER.parseFrom(var0);
   }

   public static Struct parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Struct)PARSER.parseFrom(var0, var1);
   }

   public static Struct parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Struct)PARSER.parseFrom(var0);
   }

   public static Struct parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Struct)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Struct> parser() {
      return PARSER;
   }

   public boolean containsFields(String var1) {
      Objects.requireNonNull(var1);
      return this.internalGetFields().getMap().containsKey(var1);
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Struct)) {
         return super.equals(var1);
      } else {
         Struct var2 = (Struct)var1;
         if (!this.internalGetFields().equals(var2.internalGetFields())) {
            return false;
         } else {
            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public Struct getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   @Deprecated
   public Map<String, Value> getFields() {
      return this.getFieldsMap();
   }

   public int getFieldsCount() {
      return this.internalGetFields().getMap().size();
   }

   public Map<String, Value> getFieldsMap() {
      return this.internalGetFields().getMap();
   }

   public Value getFieldsOrDefault(String var1, Value var2) {
      Objects.requireNonNull(var1);
      Map var3 = this.internalGetFields().getMap();
      if (var3.containsKey(var1)) {
         var2 = (Value)var3.get(var1);
      }

      return var2;
   }

   public Value getFieldsOrThrow(String var1) {
      Objects.requireNonNull(var1);
      Map var2 = this.internalGetFields().getMap();
      if (var2.containsKey(var1)) {
         return (Value)var2.get(var1);
      } else {
         throw new IllegalArgumentException();
      }
   }

   public Parser<Struct> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         var1 = 0;

         Map.Entry var3;
         for(Iterator var2 = this.internalGetFields().getMap().entrySet().iterator(); var2.hasNext(); var1 += CodedOutputStream.computeMessageSize(1, Struct.FieldsDefaultEntryHolder.defaultEntry.newBuilderForType().setKey(var3.getKey()).setValue(var3.getValue()).build())) {
            var3 = (Map.Entry)var2.next();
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
         int var2 = 779 + getDescriptor().hashCode();
         int var1 = var2;
         if (!this.internalGetFields().getMap().isEmpty()) {
            var1 = (var2 * 37 + 1) * 53 + this.internalGetFields().hashCode();
         }

         var1 = var1 * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return StructProto.internal_static_google_protobuf_Struct_fieldAccessorTable.ensureFieldAccessorsInitialized(Struct.class, Builder.class);
   }

   protected MapField internalGetMapField(int var1) {
      if (var1 == 1) {
         return this.internalGetFields();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Invalid map field number: ");
         var2.append(var1);
         throw new RuntimeException(var2.toString());
      }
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
      return new Struct();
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
      GeneratedMessageV3.serializeStringMapTo(var1, this.internalGetFields(), Struct.FieldsDefaultEntryHolder.defaultEntry, 1);
      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements StructOrBuilder {
      private int bitField0_;
      private MapField<String, Value> fields_;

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
         return StructProto.internal_static_google_protobuf_Struct_descriptor;
      }

      private MapField<String, Value> internalGetFields() {
         MapField var2 = this.fields_;
         MapField var1 = var2;
         if (var2 == null) {
            var1 = MapField.emptyMapField(Struct.FieldsDefaultEntryHolder.defaultEntry);
         }

         return var1;
      }

      private MapField<String, Value> internalGetMutableFields() {
         this.onChanged();
         if (this.fields_ == null) {
            this.fields_ = MapField.newMapField(Struct.FieldsDefaultEntryHolder.defaultEntry);
         }

         if (!this.fields_.isMutable()) {
            this.fields_ = this.fields_.copy();
         }

         return this.fields_;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public Struct build() {
         Struct var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Struct buildPartial() {
         Struct var1 = new Struct(this);
         var1.fields_ = this.internalGetFields();
         var1.fields_.makeImmutable();
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.internalGetMutableFields().clear();
         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearFields() {
         this.internalGetMutableFields().getMutableMap().clear();
         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public boolean containsFields(String var1) {
         Objects.requireNonNull(var1);
         return this.internalGetFields().getMap().containsKey(var1);
      }

      public Struct getDefaultInstanceForType() {
         return Struct.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return StructProto.internal_static_google_protobuf_Struct_descriptor;
      }

      @Deprecated
      public Map<String, Value> getFields() {
         return this.getFieldsMap();
      }

      public int getFieldsCount() {
         return this.internalGetFields().getMap().size();
      }

      public Map<String, Value> getFieldsMap() {
         return this.internalGetFields().getMap();
      }

      public Value getFieldsOrDefault(String var1, Value var2) {
         Objects.requireNonNull(var1);
         Map var3 = this.internalGetFields().getMap();
         if (var3.containsKey(var1)) {
            var2 = (Value)var3.get(var1);
         }

         return var2;
      }

      public Value getFieldsOrThrow(String var1) {
         Objects.requireNonNull(var1);
         Map var2 = this.internalGetFields().getMap();
         if (var2.containsKey(var1)) {
            return (Value)var2.get(var1);
         } else {
            throw new IllegalArgumentException();
         }
      }

      @Deprecated
      public Map<String, Value> getMutableFields() {
         return this.internalGetMutableFields().getMutableMap();
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return StructProto.internal_static_google_protobuf_Struct_fieldAccessorTable.ensureFieldAccessorsInitialized(Struct.class, Builder.class);
      }

      protected MapField internalGetMapField(int var1) {
         if (var1 == 1) {
            return this.internalGetFields();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Invalid map field number: ");
            var2.append(var1);
            throw new RuntimeException(var2.toString());
         }
      }

      protected MapField internalGetMutableMapField(int var1) {
         if (var1 == 1) {
            return this.internalGetMutableFields();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Invalid map field number: ");
            var2.append(var1);
            throw new RuntimeException(var2.toString());
         }
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Struct var13;
         label101: {
            InvalidProtocolBufferException var14;
            try {
               var13 = (Struct)Struct.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var14 = var11;
               var13 = (Struct)var11.getUnfinishedMessage();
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
         if (var1 instanceof Struct) {
            return this.mergeFrom((Struct)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(Struct var1) {
         if (var1 == Struct.getDefaultInstance()) {
            return this;
         } else {
            this.internalGetMutableFields().mergeFrom(var1.internalGetFields());
            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder putAllFields(Map<String, Value> var1) {
         this.internalGetMutableFields().getMutableMap().putAll(var1);
         return this;
      }

      public Builder putFields(String var1, Value var2) {
         Objects.requireNonNull(var1);
         Objects.requireNonNull(var2);
         this.internalGetMutableFields().getMutableMap().put(var1, var2);
         return this;
      }

      public Builder removeFields(String var1) {
         Objects.requireNonNull(var1);
         this.internalGetMutableFields().getMutableMap().remove(var1);
         return this;
      }

      public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.setField(var1, var2);
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         return (Builder)super.setRepeatedField(var1, var2, var3);
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }
   }

   private static final class FieldsDefaultEntryHolder {
      static final MapEntry<String, Value> defaultEntry;

      static {
         defaultEntry = MapEntry.newDefaultInstance(StructProto.internal_static_google_protobuf_Struct_FieldsEntry_descriptor, WireFormat.FieldType.STRING, "", WireFormat.FieldType.MESSAGE, Value.getDefaultInstance());
      }
   }
}
