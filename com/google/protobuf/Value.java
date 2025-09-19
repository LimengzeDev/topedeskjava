package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class Value extends GeneratedMessageV3 implements ValueOrBuilder {
   public static final int BOOL_VALUE_FIELD_NUMBER = 4;
   private static final Value DEFAULT_INSTANCE = new Value();
   public static final int LIST_VALUE_FIELD_NUMBER = 6;
   public static final int NULL_VALUE_FIELD_NUMBER = 1;
   public static final int NUMBER_VALUE_FIELD_NUMBER = 2;
   private static final Parser<Value> PARSER = new AbstractParser<Value>() {
      public Value parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return new Value(var1, var2);
      }
   };
   public static final int STRING_VALUE_FIELD_NUMBER = 3;
   public static final int STRUCT_VALUE_FIELD_NUMBER = 5;
   private static final long serialVersionUID = 0L;
   private int kindCase_;
   private Object kind_;
   private byte memoizedIsInitialized;

   private Value() {
      this.kindCase_ = 0;
      this.memoizedIsInitialized = -1;
   }

   private Value(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   // $FF: synthetic method
   Value(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
      this(var1, var2);
   }

   private Value(GeneratedMessageV3.Builder<?> var1) {
      super(var1);
      this.kindCase_ = 0;
      this.memoizedIsInitialized = -1;
   }

   // $FF: synthetic method
   Value(GeneratedMessageV3.Builder var1, Object var2) {
      this(var1);
   }

   public static Value getDefaultInstance() {
      return DEFAULT_INSTANCE;
   }

   public static final Descriptors.Descriptor getDescriptor() {
      return StructProto.internal_static_google_protobuf_Value_descriptor;
   }

   public static Builder newBuilder() {
      return DEFAULT_INSTANCE.toBuilder();
   }

   public static Builder newBuilder(Value var0) {
      return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
   }

   public static Value parseDelimitedFrom(InputStream var0) throws IOException {
      return (Value)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
   }

   public static Value parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Value)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
   }

   public static Value parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return (Value)PARSER.parseFrom(var0);
   }

   public static Value parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Value)PARSER.parseFrom(var0, var1);
   }

   public static Value parseFrom(CodedInputStream var0) throws IOException {
      return (Value)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Value parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Value)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Value parseFrom(InputStream var0) throws IOException {
      return (Value)GeneratedMessageV3.parseWithIOException(PARSER, var0);
   }

   public static Value parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
      return (Value)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
   }

   public static Value parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
      return (Value)PARSER.parseFrom(var0);
   }

   public static Value parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Value)PARSER.parseFrom(var0, var1);
   }

   public static Value parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return (Value)PARSER.parseFrom(var0);
   }

   public static Value parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
      return (Value)PARSER.parseFrom(var0, var1);
   }

   public static Parser<Value> parser() {
      return PARSER;
   }

   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof Value)) {
         return super.equals(var1);
      } else {
         Value var2 = (Value)var1;
         if (!this.getKindCase().equals(var2.getKindCase())) {
            return false;
         } else {
            switch (this.kindCase_) {
               case 1:
                  if (this.getNullValueValue() != var2.getNullValueValue()) {
                     return false;
                  }
                  break;
               case 2:
                  if (Double.doubleToLongBits(this.getNumberValue()) != Double.doubleToLongBits(var2.getNumberValue())) {
                     return false;
                  }
                  break;
               case 3:
                  if (!this.getStringValue().equals(var2.getStringValue())) {
                     return false;
                  }
                  break;
               case 4:
                  if (this.getBoolValue() != var2.getBoolValue()) {
                     return false;
                  }
                  break;
               case 5:
                  if (!this.getStructValue().equals(var2.getStructValue())) {
                     return false;
                  }
                  break;
               case 6:
                  if (!this.getListValue().equals(var2.getListValue())) {
                     return false;
                  }
            }

            return this.unknownFields.equals(var2.unknownFields);
         }
      }
   }

   public boolean getBoolValue() {
      return this.kindCase_ == 4 ? (Boolean)this.kind_ : false;
   }

   public Value getDefaultInstanceForType() {
      return DEFAULT_INSTANCE;
   }

   public KindCase getKindCase() {
      return Value.KindCase.forNumber(this.kindCase_);
   }

   public ListValue getListValue() {
      return this.kindCase_ == 6 ? (ListValue)this.kind_ : ListValue.getDefaultInstance();
   }

   public ListValueOrBuilder getListValueOrBuilder() {
      return this.kindCase_ == 6 ? (ListValue)this.kind_ : ListValue.getDefaultInstance();
   }

   public NullValue getNullValue() {
      if (this.kindCase_ == 1) {
         NullValue var2 = NullValue.valueOf((Integer)this.kind_);
         NullValue var1 = var2;
         if (var2 == null) {
            var1 = NullValue.UNRECOGNIZED;
         }

         return var1;
      } else {
         return NullValue.NULL_VALUE;
      }
   }

   public int getNullValueValue() {
      return this.kindCase_ == 1 ? (Integer)this.kind_ : 0;
   }

   public double getNumberValue() {
      return this.kindCase_ == 2 ? (Double)this.kind_ : 0.0;
   }

   public Parser<Value> getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         int var2 = 0;
         if (this.kindCase_ == 1) {
            var2 = 0 + CodedOutputStream.computeEnumSize(1, (Integer)this.kind_);
         }

         var1 = var2;
         if (this.kindCase_ == 2) {
            var1 = var2 + CodedOutputStream.computeDoubleSize(2, (Double)this.kind_);
         }

         var2 = var1;
         if (this.kindCase_ == 3) {
            var2 = var1 + GeneratedMessageV3.computeStringSize(3, this.kind_);
         }

         var1 = var2;
         if (this.kindCase_ == 4) {
            var1 = var2 + CodedOutputStream.computeBoolSize(4, (Boolean)this.kind_);
         }

         var2 = var1;
         if (this.kindCase_ == 5) {
            var2 = var1 + CodedOutputStream.computeMessageSize(5, (Struct)this.kind_);
         }

         var1 = var2;
         if (this.kindCase_ == 6) {
            var1 = var2 + CodedOutputStream.computeMessageSize(6, (ListValue)this.kind_);
         }

         var1 += this.unknownFields.getSerializedSize();
         this.memoizedSize = var1;
         return var1;
      }
   }

   public String getStringValue() {
      Object var1;
      if (this.kindCase_ == 3) {
         var1 = this.kind_;
      } else {
         var1 = "";
      }

      if (var1 instanceof String) {
         return (String)var1;
      } else {
         String var2 = ((ByteString)var1).toStringUtf8();
         if (this.kindCase_ == 3) {
            this.kind_ = var2;
         }

         return var2;
      }
   }

   public ByteString getStringValueBytes() {
      Object var1;
      if (this.kindCase_ == 3) {
         var1 = this.kind_;
      } else {
         var1 = "";
      }

      if (var1 instanceof String) {
         ByteString var2 = ByteString.copyFromUtf8((String)var1);
         if (this.kindCase_ == 3) {
            this.kind_ = var2;
         }

         return var2;
      } else {
         return (ByteString)var1;
      }
   }

   public Struct getStructValue() {
      return this.kindCase_ == 5 ? (Struct)this.kind_ : Struct.getDefaultInstance();
   }

   public StructOrBuilder getStructValueOrBuilder() {
      return this.kindCase_ == 5 ? (Struct)this.kind_ : Struct.getDefaultInstance();
   }

   public final UnknownFieldSet getUnknownFields() {
      return this.unknownFields;
   }

   public boolean hasBoolValue() {
      boolean var1;
      if (this.kindCase_ == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasListValue() {
      boolean var1;
      if (this.kindCase_ == 6) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasNullValue() {
      int var1 = this.kindCase_;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean hasNumberValue() {
      boolean var1;
      if (this.kindCase_ == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasStringValue() {
      boolean var1;
      if (this.kindCase_ == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasStructValue() {
      boolean var1;
      if (this.kindCase_ == 5) {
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
         int var1;
         label21: {
            var1 = 779 + getDescriptor().hashCode();
            int var2;
            switch (this.kindCase_) {
               case 1:
                  var1 = (var1 * 37 + 1) * 53;
                  var2 = this.getNullValueValue();
                  break;
               case 2:
                  var1 = (var1 * 37 + 2) * 53;
                  var2 = Internal.hashLong(Double.doubleToLongBits(this.getNumberValue()));
                  break;
               case 3:
                  var1 = (var1 * 37 + 3) * 53;
                  var2 = this.getStringValue().hashCode();
                  break;
               case 4:
                  var1 = (var1 * 37 + 4) * 53;
                  var2 = Internal.hashBoolean(this.getBoolValue());
                  break;
               case 5:
                  var1 = (var1 * 37 + 5) * 53;
                  var2 = this.getStructValue().hashCode();
                  break;
               case 6:
                  var1 = (var1 * 37 + 6) * 53;
                  var2 = this.getListValue().hashCode();
                  break;
               default:
                  break label21;
            }

            var1 += var2;
         }

         var1 = var1 * 29 + this.unknownFields.hashCode();
         this.memoizedHashCode = var1;
         return var1;
      }
   }

   protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
      return StructProto.internal_static_google_protobuf_Value_fieldAccessorTable.ensureFieldAccessorsInitialized(Value.class, Builder.class);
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
      return new Value();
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
      if (this.kindCase_ == 1) {
         var1.writeEnum(1, (Integer)this.kind_);
      }

      if (this.kindCase_ == 2) {
         var1.writeDouble(2, (Double)this.kind_);
      }

      if (this.kindCase_ == 3) {
         GeneratedMessageV3.writeString(var1, 3, this.kind_);
      }

      if (this.kindCase_ == 4) {
         var1.writeBool(4, (Boolean)this.kind_);
      }

      if (this.kindCase_ == 5) {
         var1.writeMessage(5, (Struct)this.kind_);
      }

      if (this.kindCase_ == 6) {
         var1.writeMessage(6, (ListValue)this.kind_);
      }

      this.unknownFields.writeTo(var1);
   }

   public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ValueOrBuilder {
      private int kindCase_;
      private Object kind_;
      private SingleFieldBuilderV3<ListValue, ListValue.Builder, ListValueOrBuilder> listValueBuilder_;
      private SingleFieldBuilderV3<Struct, Struct.Builder, StructOrBuilder> structValueBuilder_;

      private Builder() {
         this.kindCase_ = 0;
         this.maybeForceBuilderInitialization();
      }

      private Builder(GeneratedMessageV3.BuilderParent var1) {
         super(var1);
         this.kindCase_ = 0;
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
         return StructProto.internal_static_google_protobuf_Value_descriptor;
      }

      private SingleFieldBuilderV3<ListValue, ListValue.Builder, ListValueOrBuilder> getListValueFieldBuilder() {
         if (this.listValueBuilder_ == null) {
            if (this.kindCase_ != 6) {
               this.kind_ = ListValue.getDefaultInstance();
            }

            this.listValueBuilder_ = new SingleFieldBuilderV3((ListValue)this.kind_, this.getParentForChildren(), this.isClean());
            this.kind_ = null;
         }

         this.kindCase_ = 6;
         this.onChanged();
         return this.listValueBuilder_;
      }

      private SingleFieldBuilderV3<Struct, Struct.Builder, StructOrBuilder> getStructValueFieldBuilder() {
         if (this.structValueBuilder_ == null) {
            if (this.kindCase_ != 5) {
               this.kind_ = Struct.getDefaultInstance();
            }

            this.structValueBuilder_ = new SingleFieldBuilderV3((Struct)this.kind_, this.getParentForChildren(), this.isClean());
            this.kind_ = null;
         }

         this.kindCase_ = 5;
         this.onChanged();
         return this.structValueBuilder_;
      }

      private void maybeForceBuilderInitialization() {
         boolean var1 = GeneratedMessageV3.alwaysUseFieldBuilders;
      }

      public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.addRepeatedField(var1, var2);
      }

      public Value build() {
         Value var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public Value buildPartial() {
         Value var1 = new Value(this);
         if (this.kindCase_ == 1) {
            var1.kind_ = this.kind_;
         }

         if (this.kindCase_ == 2) {
            var1.kind_ = this.kind_;
         }

         if (this.kindCase_ == 3) {
            var1.kind_ = this.kind_;
         }

         if (this.kindCase_ == 4) {
            var1.kind_ = this.kind_;
         }

         SingleFieldBuilderV3 var2;
         if (this.kindCase_ == 5) {
            var2 = this.structValueBuilder_;
            if (var2 == null) {
               var1.kind_ = this.kind_;
            } else {
               var1.kind_ = var2.build();
            }
         }

         if (this.kindCase_ == 6) {
            var2 = this.listValueBuilder_;
            if (var2 == null) {
               var1.kind_ = this.kind_;
            } else {
               var1.kind_ = var2.build();
            }
         }

         var1.kindCase_ = this.kindCase_;
         this.onBuilt();
         return var1;
      }

      public Builder clear() {
         super.clear();
         this.kindCase_ = 0;
         this.kind_ = null;
         return this;
      }

      public Builder clearBoolValue() {
         if (this.kindCase_ == 4) {
            this.kindCase_ = 0;
            this.kind_ = null;
            this.onChanged();
         }

         return this;
      }

      public Builder clearField(Descriptors.FieldDescriptor var1) {
         return (Builder)super.clearField(var1);
      }

      public Builder clearKind() {
         this.kindCase_ = 0;
         this.kind_ = null;
         this.onChanged();
         return this;
      }

      public Builder clearListValue() {
         SingleFieldBuilderV3 var1 = this.listValueBuilder_;
         if (var1 == null) {
            if (this.kindCase_ == 6) {
               this.kindCase_ = 0;
               this.kind_ = null;
               this.onChanged();
            }
         } else {
            if (this.kindCase_ == 6) {
               this.kindCase_ = 0;
               this.kind_ = null;
            }

            var1.clear();
         }

         return this;
      }

      public Builder clearNullValue() {
         if (this.kindCase_ == 1) {
            this.kindCase_ = 0;
            this.kind_ = null;
            this.onChanged();
         }

         return this;
      }

      public Builder clearNumberValue() {
         if (this.kindCase_ == 2) {
            this.kindCase_ = 0;
            this.kind_ = null;
            this.onChanged();
         }

         return this;
      }

      public Builder clearOneof(Descriptors.OneofDescriptor var1) {
         return (Builder)super.clearOneof(var1);
      }

      public Builder clearStringValue() {
         if (this.kindCase_ == 3) {
            this.kindCase_ = 0;
            this.kind_ = null;
            this.onChanged();
         }

         return this;
      }

      public Builder clearStructValue() {
         SingleFieldBuilderV3 var1 = this.structValueBuilder_;
         if (var1 == null) {
            if (this.kindCase_ == 5) {
               this.kindCase_ = 0;
               this.kind_ = null;
               this.onChanged();
            }
         } else {
            if (this.kindCase_ == 5) {
               this.kindCase_ = 0;
               this.kind_ = null;
            }

            var1.clear();
         }

         return this;
      }

      public Builder clone() {
         return (Builder)super.clone();
      }

      public boolean getBoolValue() {
         return this.kindCase_ == 4 ? (Boolean)this.kind_ : false;
      }

      public Value getDefaultInstanceForType() {
         return Value.getDefaultInstance();
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return StructProto.internal_static_google_protobuf_Value_descriptor;
      }

      public KindCase getKindCase() {
         return Value.KindCase.forNumber(this.kindCase_);
      }

      public ListValue getListValue() {
         SingleFieldBuilderV3 var1 = this.listValueBuilder_;
         if (var1 == null) {
            return this.kindCase_ == 6 ? (ListValue)this.kind_ : ListValue.getDefaultInstance();
         } else {
            return this.kindCase_ == 6 ? (ListValue)var1.getMessage() : ListValue.getDefaultInstance();
         }
      }

      public ListValue.Builder getListValueBuilder() {
         return (ListValue.Builder)this.getListValueFieldBuilder().getBuilder();
      }

      public ListValueOrBuilder getListValueOrBuilder() {
         int var1 = this.kindCase_;
         if (var1 == 6) {
            SingleFieldBuilderV3 var2 = this.listValueBuilder_;
            if (var2 != null) {
               return (ListValueOrBuilder)var2.getMessageOrBuilder();
            }
         }

         return var1 == 6 ? (ListValue)this.kind_ : ListValue.getDefaultInstance();
      }

      public NullValue getNullValue() {
         if (this.kindCase_ == 1) {
            NullValue var2 = NullValue.valueOf((Integer)this.kind_);
            NullValue var1 = var2;
            if (var2 == null) {
               var1 = NullValue.UNRECOGNIZED;
            }

            return var1;
         } else {
            return NullValue.NULL_VALUE;
         }
      }

      public int getNullValueValue() {
         return this.kindCase_ == 1 ? (Integer)this.kind_ : 0;
      }

      public double getNumberValue() {
         return this.kindCase_ == 2 ? (Double)this.kind_ : 0.0;
      }

      public String getStringValue() {
         Object var1;
         if (this.kindCase_ == 3) {
            var1 = this.kind_;
         } else {
            var1 = "";
         }

         if (!(var1 instanceof String)) {
            String var2 = ((ByteString)var1).toStringUtf8();
            if (this.kindCase_ == 3) {
               this.kind_ = var2;
            }

            return var2;
         } else {
            return (String)var1;
         }
      }

      public ByteString getStringValueBytes() {
         Object var1;
         if (this.kindCase_ == 3) {
            var1 = this.kind_;
         } else {
            var1 = "";
         }

         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            if (this.kindCase_ == 3) {
               this.kind_ = var2;
            }

            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public Struct getStructValue() {
         SingleFieldBuilderV3 var1 = this.structValueBuilder_;
         if (var1 == null) {
            return this.kindCase_ == 5 ? (Struct)this.kind_ : Struct.getDefaultInstance();
         } else {
            return this.kindCase_ == 5 ? (Struct)var1.getMessage() : Struct.getDefaultInstance();
         }
      }

      public Struct.Builder getStructValueBuilder() {
         return (Struct.Builder)this.getStructValueFieldBuilder().getBuilder();
      }

      public StructOrBuilder getStructValueOrBuilder() {
         int var1 = this.kindCase_;
         if (var1 == 5) {
            SingleFieldBuilderV3 var2 = this.structValueBuilder_;
            if (var2 != null) {
               return (StructOrBuilder)var2.getMessageOrBuilder();
            }
         }

         return var1 == 5 ? (Struct)this.kind_ : Struct.getDefaultInstance();
      }

      public boolean hasBoolValue() {
         boolean var1;
         if (this.kindCase_ == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasListValue() {
         boolean var1;
         if (this.kindCase_ == 6) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasNullValue() {
         int var1 = this.kindCase_;
         boolean var2 = true;
         if (var1 != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasNumberValue() {
         boolean var1;
         if (this.kindCase_ == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasStringValue() {
         boolean var1;
         if (this.kindCase_ == 3) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasStructValue() {
         boolean var1;
         if (this.kindCase_ == 5) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return StructProto.internal_static_google_protobuf_Value_fieldAccessorTable.ensureFieldAccessorsInitialized(Value.class, Builder.class);
      }

      public final boolean isInitialized() {
         return true;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         Object var3 = null;

         Value var14;
         label101: {
            InvalidProtocolBufferException var13;
            Value var15;
            try {
               var14 = (Value)Value.PARSER.parsePartialFrom(var1, var2);
               break label101;
            } catch (InvalidProtocolBufferException var11) {
               var13 = var11;
               var15 = (Value)var11.getUnfinishedMessage();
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
         if (var1 instanceof Value) {
            return this.mergeFrom((Value)var1);
         } else {
            super.mergeFrom(var1);
            return this;
         }
      }

      public Builder mergeFrom(Value var1) {
         if (var1 == Value.getDefaultInstance()) {
            return this;
         } else {
            switch (null.$SwitchMap$com$google$protobuf$Value$KindCase[var1.getKindCase().ordinal()]) {
               case 1:
                  this.setNullValueValue(var1.getNullValueValue());
                  break;
               case 2:
                  this.setNumberValue(var1.getNumberValue());
                  break;
               case 3:
                  this.kindCase_ = 3;
                  this.kind_ = var1.kind_;
                  this.onChanged();
                  break;
               case 4:
                  this.setBoolValue(var1.getBoolValue());
                  break;
               case 5:
                  this.mergeStructValue(var1.getStructValue());
                  break;
               case 6:
                  this.mergeListValue(var1.getListValue());
            }

            this.mergeUnknownFields(var1.unknownFields);
            this.onChanged();
            return this;
         }
      }

      public Builder mergeListValue(ListValue var1) {
         SingleFieldBuilderV3 var2 = this.listValueBuilder_;
         if (var2 == null) {
            if (this.kindCase_ == 6 && this.kind_ != ListValue.getDefaultInstance()) {
               this.kind_ = ListValue.newBuilder((ListValue)this.kind_).mergeFrom(var1).buildPartial();
            } else {
               this.kind_ = var1;
            }

            this.onChanged();
         } else {
            if (this.kindCase_ == 6) {
               var2.mergeFrom(var1);
            }

            this.listValueBuilder_.setMessage(var1);
         }

         this.kindCase_ = 6;
         return this;
      }

      public Builder mergeStructValue(Struct var1) {
         SingleFieldBuilderV3 var2 = this.structValueBuilder_;
         if (var2 == null) {
            if (this.kindCase_ == 5 && this.kind_ != Struct.getDefaultInstance()) {
               this.kind_ = Struct.newBuilder((Struct)this.kind_).mergeFrom(var1).buildPartial();
            } else {
               this.kind_ = var1;
            }

            this.onChanged();
         } else {
            if (this.kindCase_ == 5) {
               var2.mergeFrom(var1);
            }

            this.structValueBuilder_.setMessage(var1);
         }

         this.kindCase_ = 5;
         return this;
      }

      public final Builder mergeUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.mergeUnknownFields(var1);
      }

      public Builder setBoolValue(boolean var1) {
         this.kindCase_ = 4;
         this.kind_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
         return (Builder)super.setField(var1, var2);
      }

      public Builder setListValue(ListValue.Builder var1) {
         SingleFieldBuilderV3 var2 = this.listValueBuilder_;
         if (var2 == null) {
            this.kind_ = var1.build();
            this.onChanged();
         } else {
            var2.setMessage(var1.build());
         }

         this.kindCase_ = 6;
         return this;
      }

      public Builder setListValue(ListValue var1) {
         SingleFieldBuilderV3 var2 = this.listValueBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.kind_ = var1;
            this.onChanged();
         } else {
            var2.setMessage(var1);
         }

         this.kindCase_ = 6;
         return this;
      }

      public Builder setNullValue(NullValue var1) {
         Objects.requireNonNull(var1);
         this.kindCase_ = 1;
         this.kind_ = var1.getNumber();
         this.onChanged();
         return this;
      }

      public Builder setNullValueValue(int var1) {
         this.kindCase_ = 1;
         this.kind_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setNumberValue(double var1) {
         this.kindCase_ = 2;
         this.kind_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         return (Builder)super.setRepeatedField(var1, var2, var3);
      }

      public Builder setStringValue(String var1) {
         Objects.requireNonNull(var1);
         this.kindCase_ = 3;
         this.kind_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setStringValueBytes(ByteString var1) {
         Objects.requireNonNull(var1);
         AbstractMessageLite.checkByteStringIsUtf8(var1);
         this.kindCase_ = 3;
         this.kind_ = var1;
         this.onChanged();
         return this;
      }

      public Builder setStructValue(Struct.Builder var1) {
         SingleFieldBuilderV3 var2 = this.structValueBuilder_;
         if (var2 == null) {
            this.kind_ = var1.build();
            this.onChanged();
         } else {
            var2.setMessage(var1.build());
         }

         this.kindCase_ = 5;
         return this;
      }

      public Builder setStructValue(Struct var1) {
         SingleFieldBuilderV3 var2 = this.structValueBuilder_;
         if (var2 == null) {
            Objects.requireNonNull(var1);
            this.kind_ = var1;
            this.onChanged();
         } else {
            var2.setMessage(var1);
         }

         this.kindCase_ = 5;
         return this;
      }

      public final Builder setUnknownFields(UnknownFieldSet var1) {
         return (Builder)super.setUnknownFields(var1);
      }
   }

   public static enum KindCase implements Internal.EnumLite, AbstractMessageLite.InternalOneOfEnum {
      private static final KindCase[] $VALUES;
      BOOL_VALUE,
      KIND_NOT_SET,
      LIST_VALUE,
      NULL_VALUE,
      NUMBER_VALUE,
      STRING_VALUE,
      STRUCT_VALUE;

      private final int value;

      static {
         KindCase var4 = new KindCase("NULL_VALUE", 0, 1);
         NULL_VALUE = var4;
         KindCase var5 = new KindCase("NUMBER_VALUE", 1, 2);
         NUMBER_VALUE = var5;
         KindCase var0 = new KindCase("STRING_VALUE", 2, 3);
         STRING_VALUE = var0;
         KindCase var6 = new KindCase("BOOL_VALUE", 3, 4);
         BOOL_VALUE = var6;
         KindCase var2 = new KindCase("STRUCT_VALUE", 4, 5);
         STRUCT_VALUE = var2;
         KindCase var1 = new KindCase("LIST_VALUE", 5, 6);
         LIST_VALUE = var1;
         KindCase var3 = new KindCase("KIND_NOT_SET", 6, 0);
         KIND_NOT_SET = var3;
         $VALUES = new KindCase[]{var4, var5, var0, var6, var2, var1, var3};
      }

      private KindCase(int var3) {
         this.value = var3;
      }

      public static KindCase forNumber(int var0) {
         switch (var0) {
            case 0:
               return KIND_NOT_SET;
            case 1:
               return NULL_VALUE;
            case 2:
               return NUMBER_VALUE;
            case 3:
               return STRING_VALUE;
            case 4:
               return BOOL_VALUE;
            case 5:
               return STRUCT_VALUE;
            case 6:
               return LIST_VALUE;
            default:
               return null;
         }
      }

      @Deprecated
      public static KindCase valueOf(int var0) {
         return forNumber(var0);
      }

      public int getNumber() {
         return this.value;
      }
   }
}
