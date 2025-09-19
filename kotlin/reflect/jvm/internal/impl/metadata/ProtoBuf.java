package kotlin.reflect.jvm.internal.impl.metadata;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringArrayList;
import kotlin.reflect.jvm.internal.impl.protobuf.LazyStringList;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.ProtocolStringList;

public final class ProtoBuf {
   public static final class Annotation extends GeneratedMessageLite implements ProtoBuf$AnnotationOrBuilder {
      public static Parser<Annotation> PARSER = new AbstractParser<Annotation>() {
         public Annotation parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Annotation(var1, var2);
         }
      };
      private static final Annotation defaultInstance;
      private List<Argument> argument_;
      private int bitField0_;
      private int id_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private final ByteString unknownFields;

      static {
         Annotation var0 = new Annotation(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Annotation(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Annotation(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Annotation(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Annotation(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private Annotation(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Annotation getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.id_ = 0;
         this.argument_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Annotation.Builder.create();
      }

      public static Builder newBuilder(Annotation var0) {
         return newBuilder().mergeFrom(var0);
      }

      public Argument getArgument(int var1) {
         return (Argument)this.argument_.get(var1);
      }

      public int getArgumentCount() {
         return this.argument_.size();
      }

      public List<Argument> getArgumentList() {
         return this.argument_;
      }

      public Annotation getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getId() {
         return this.id_;
      }

      public Parser<Annotation> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var2 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeInt32Size(1, this.id_) + 0;
            } else {
               var1 = 0;
            }

            while(var2 < this.argument_.size()) {
               var1 += CodedOutputStream.computeMessageSize(2, (MessageLite)this.argument_.get(var2));
               ++var2;
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasId() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasId()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getArgumentCount(); ++var1) {
               if (!this.getArgument(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.id_);
         }

         for(int var2 = 0; var2 < this.argument_.size(); ++var2) {
            var1.writeMessage(2, (MessageLite)this.argument_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Argument extends GeneratedMessageLite implements ProtoBuf$Annotation$ArgumentOrBuilder {
         public static Parser<Argument> PARSER = new AbstractParser<Argument>() {
            public Argument parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new Argument(var1, var2);
            }
         };
         private static final Argument defaultInstance;
         private int bitField0_;
         private byte memoizedIsInitialized;
         private int memoizedSerializedSize;
         private int nameId_;
         private final ByteString unknownFields;
         private Value value_;

         static {
            Argument var0 = new Argument(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private Argument(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $FF: Couldn't be decompiled
         }

         // $FF: synthetic method
         Argument(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
            this(var1, var2);
         }

         private Argument(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = var1.getUnknownFields();
         }

         // $FF: synthetic method
         Argument(GeneratedMessageLite.Builder var1, Object var2) {
            this(var1);
         }

         private Argument(boolean var1) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
         }

         public static Argument getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.nameId_ = 0;
            this.value_ = ProtoBuf.Annotation.Argument.Value.getDefaultInstance();
         }

         public static Builder newBuilder() {
            return ProtoBuf.Annotation.Argument.Builder.create();
         }

         public static Builder newBuilder(Argument var0) {
            return newBuilder().mergeFrom(var0);
         }

         public Argument getDefaultInstanceForType() {
            return defaultInstance;
         }

         public int getNameId() {
            return this.nameId_;
         }

         public Parser<Argument> getParserForType() {
            return PARSER;
         }

         public int getSerializedSize() {
            int var1 = this.memoizedSerializedSize;
            if (var1 != -1) {
               return var1;
            } else {
               var1 = 0;
               if ((this.bitField0_ & 1) == 1) {
                  var1 = 0 + CodedOutputStream.computeInt32Size(1, this.nameId_);
               }

               int var2 = var1;
               if ((this.bitField0_ & 2) == 2) {
                  var2 = var1 + CodedOutputStream.computeMessageSize(2, this.value_);
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public Value getValue() {
            return this.value_;
         }

         public boolean hasNameId() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasValue() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            byte var1 = this.memoizedIsInitialized;
            if (var1 == 1) {
               return true;
            } else if (var1 == 0) {
               return false;
            } else if (!this.hasNameId()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.hasValue()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.getValue().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }

         public Builder newBuilderForType() {
            return newBuilder();
         }

         public Builder toBuilder() {
            return newBuilder(this);
         }

         public void writeTo(CodedOutputStream var1) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
               var1.writeInt32(1, this.nameId_);
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeMessage(2, this.value_);
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ProtoBuf$Annotation$ArgumentOrBuilder {
            private int bitField0_;
            private int nameId_;
            private Value value_ = ProtoBuf.Annotation.Argument.Value.getDefaultInstance();

            private Builder() {
               this.maybeForceBuilderInitialization();
            }

            private static Builder create() {
               return new Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            public Argument build() {
               Argument var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public Argument buildPartial() {
               Argument var4 = new Argument(this);
               int var3 = this.bitField0_;
               byte var1 = 1;
               if ((var3 & 1) != 1) {
                  var1 = 0;
               }

               var4.nameId_ = this.nameId_;
               int var2 = var1;
               if ((var3 & 2) == 2) {
                  var2 = var1 | 2;
               }

               var4.value_ = this.value_;
               var4.bitField0_ = var2;
               return var4;
            }

            public Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public Argument getDefaultInstanceForType() {
               return ProtoBuf.Annotation.Argument.getDefaultInstance();
            }

            public Value getValue() {
               return this.value_;
            }

            public boolean hasNameId() {
               int var1 = this.bitField0_;
               boolean var2 = true;
               if ((var1 & 1) != 1) {
                  var2 = false;
               }

               return var2;
            }

            public boolean hasValue() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public final boolean isInitialized() {
               if (!this.hasNameId()) {
                  return false;
               } else if (!this.hasValue()) {
                  return false;
               } else {
                  return this.getValue().isInitialized();
               }
            }

            public Builder mergeFrom(Argument var1) {
               if (var1 == ProtoBuf.Annotation.Argument.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasNameId()) {
                     this.setNameId(var1.getNameId());
                  }

                  if (var1.hasValue()) {
                     this.mergeValue(var1.getValue());
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               Argument var13;
               label101: {
                  InvalidProtocolBufferException var14;
                  try {
                     var13 = (Argument)ProtoBuf.Annotation.Argument.PARSER.parsePartialFrom(var1, var2);
                     break label101;
                  } catch (InvalidProtocolBufferException var11) {
                     var14 = var11;
                     var13 = (Argument)var11.getUnfinishedMessage();
                  } finally {
                     ;
                  }

                  try {
                     throw var14;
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

            public Builder mergeValue(Value var1) {
               if ((this.bitField0_ & 2) == 2 && this.value_ != ProtoBuf.Annotation.Argument.Value.getDefaultInstance()) {
                  this.value_ = ProtoBuf.Annotation.Argument.Value.newBuilder(this.value_).mergeFrom(var1).buildPartial();
               } else {
                  this.value_ = var1;
               }

               this.bitField0_ |= 2;
               return this;
            }

            public Builder setNameId(int var1) {
               this.bitField0_ |= 1;
               this.nameId_ = var1;
               return this;
            }
         }

         public static final class Value extends GeneratedMessageLite implements ProtoBuf$Annotation$Argument$ValueOrBuilder {
            public static Parser<Value> PARSER = new AbstractParser<Value>() {
               public Value parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
                  return new Value(var1, var2);
               }
            };
            private static final Value defaultInstance;
            private Annotation annotation_;
            private int arrayDimensionCount_;
            private List<Value> arrayElement_;
            private int bitField0_;
            private int classId_;
            private double doubleValue_;
            private int enumValueId_;
            private int flags_;
            private float floatValue_;
            private long intValue_;
            private byte memoizedIsInitialized;
            private int memoizedSerializedSize;
            private int stringValue_;
            private Type type_;
            private final ByteString unknownFields;

            static {
               Value var0 = new Value(true);
               defaultInstance = var0;
               var0.initFields();
            }

            private Value(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
               // $FF: Couldn't be decompiled
            }

            // $FF: synthetic method
            Value(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
               this(var1, var2);
            }

            private Value(GeneratedMessageLite.Builder var1) {
               super(var1);
               this.memoizedIsInitialized = -1;
               this.memoizedSerializedSize = -1;
               this.unknownFields = var1.getUnknownFields();
            }

            // $FF: synthetic method
            Value(GeneratedMessageLite.Builder var1, Object var2) {
               this(var1);
            }

            private Value(boolean var1) {
               this.memoizedIsInitialized = -1;
               this.memoizedSerializedSize = -1;
               this.unknownFields = ByteString.EMPTY;
            }

            public static Value getDefaultInstance() {
               return defaultInstance;
            }

            private void initFields() {
               this.type_ = ProtoBuf.Annotation.Argument.Value.Type.BYTE;
               this.intValue_ = 0L;
               this.floatValue_ = 0.0F;
               this.doubleValue_ = 0.0;
               this.stringValue_ = 0;
               this.classId_ = 0;
               this.enumValueId_ = 0;
               this.annotation_ = ProtoBuf.Annotation.getDefaultInstance();
               this.arrayElement_ = Collections.emptyList();
               this.arrayDimensionCount_ = 0;
               this.flags_ = 0;
            }

            public static Builder newBuilder() {
               return ProtoBuf.Annotation.Argument.Value.Builder.create();
            }

            public static Builder newBuilder(Value var0) {
               return newBuilder().mergeFrom(var0);
            }

            public Annotation getAnnotation() {
               return this.annotation_;
            }

            public int getArrayDimensionCount() {
               return this.arrayDimensionCount_;
            }

            public Value getArrayElement(int var1) {
               return (Value)this.arrayElement_.get(var1);
            }

            public int getArrayElementCount() {
               return this.arrayElement_.size();
            }

            public List<Value> getArrayElementList() {
               return this.arrayElement_;
            }

            public int getClassId() {
               return this.classId_;
            }

            public Value getDefaultInstanceForType() {
               return defaultInstance;
            }

            public double getDoubleValue() {
               return this.doubleValue_;
            }

            public int getEnumValueId() {
               return this.enumValueId_;
            }

            public int getFlags() {
               return this.flags_;
            }

            public float getFloatValue() {
               return this.floatValue_;
            }

            public long getIntValue() {
               return this.intValue_;
            }

            public Parser<Value> getParserForType() {
               return PARSER;
            }

            public int getSerializedSize() {
               int var1 = this.memoizedSerializedSize;
               if (var1 != -1) {
                  return var1;
               } else {
                  var1 = this.bitField0_;
                  byte var4 = 0;
                  int var2;
                  if ((var1 & 1) == 1) {
                     var2 = CodedOutputStream.computeEnumSize(1, this.type_.getNumber()) + 0;
                  } else {
                     var2 = 0;
                  }

                  var1 = var2;
                  if ((this.bitField0_ & 2) == 2) {
                     var1 = var2 + CodedOutputStream.computeSInt64Size(2, this.intValue_);
                  }

                  var2 = var1;
                  if ((this.bitField0_ & 4) == 4) {
                     var2 = var1 + CodedOutputStream.computeFloatSize(3, this.floatValue_);
                  }

                  int var3 = var2;
                  if ((this.bitField0_ & 8) == 8) {
                     var3 = var2 + CodedOutputStream.computeDoubleSize(4, this.doubleValue_);
                  }

                  var1 = var3;
                  if ((this.bitField0_ & 16) == 16) {
                     var1 = var3 + CodedOutputStream.computeInt32Size(5, this.stringValue_);
                  }

                  var3 = var1;
                  if ((this.bitField0_ & 32) == 32) {
                     var3 = var1 + CodedOutputStream.computeInt32Size(6, this.classId_);
                  }

                  var2 = var3;
                  if ((this.bitField0_ & 64) == 64) {
                     var2 = var3 + CodedOutputStream.computeInt32Size(7, this.enumValueId_);
                  }

                  var1 = var2;
                  var3 = var4;
                  if ((this.bitField0_ & 128) == 128) {
                     var1 = var2 + CodedOutputStream.computeMessageSize(8, this.annotation_);
                     var3 = var4;
                  }

                  while(var3 < this.arrayElement_.size()) {
                     var1 += CodedOutputStream.computeMessageSize(9, (MessageLite)this.arrayElement_.get(var3));
                     ++var3;
                  }

                  var2 = var1;
                  if ((this.bitField0_ & 512) == 512) {
                     var2 = var1 + CodedOutputStream.computeInt32Size(10, this.flags_);
                  }

                  var1 = var2;
                  if ((this.bitField0_ & 256) == 256) {
                     var1 = var2 + CodedOutputStream.computeInt32Size(11, this.arrayDimensionCount_);
                  }

                  var1 += this.unknownFields.size();
                  this.memoizedSerializedSize = var1;
                  return var1;
               }
            }

            public int getStringValue() {
               return this.stringValue_;
            }

            public Type getType() {
               return this.type_;
            }

            public boolean hasAnnotation() {
               boolean var1;
               if ((this.bitField0_ & 128) == 128) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasArrayDimensionCount() {
               boolean var1;
               if ((this.bitField0_ & 256) == 256) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasClassId() {
               boolean var1;
               if ((this.bitField0_ & 32) == 32) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasDoubleValue() {
               boolean var1;
               if ((this.bitField0_ & 8) == 8) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasEnumValueId() {
               boolean var1;
               if ((this.bitField0_ & 64) == 64) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasFlags() {
               boolean var1;
               if ((this.bitField0_ & 512) == 512) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasFloatValue() {
               boolean var1;
               if ((this.bitField0_ & 4) == 4) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasIntValue() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasStringValue() {
               boolean var1;
               if ((this.bitField0_ & 16) == 16) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasType() {
               int var1 = this.bitField0_;
               boolean var2 = true;
               if ((var1 & 1) != 1) {
                  var2 = false;
               }

               return var2;
            }

            public final boolean isInitialized() {
               int var1 = this.memoizedIsInitialized;
               if (var1 == 1) {
                  return true;
               } else if (var1 == 0) {
                  return false;
               } else if (this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  for(var1 = 0; var1 < this.getArrayElementCount(); ++var1) {
                     if (!this.getArrayElement(var1).isInitialized()) {
                        this.memoizedIsInitialized = 0;
                        return false;
                     }
                  }

                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }

            public Builder newBuilderForType() {
               return newBuilder();
            }

            public Builder toBuilder() {
               return newBuilder(this);
            }

            public void writeTo(CodedOutputStream var1) throws IOException {
               this.getSerializedSize();
               if ((this.bitField0_ & 1) == 1) {
                  var1.writeEnum(1, this.type_.getNumber());
               }

               if ((this.bitField0_ & 2) == 2) {
                  var1.writeSInt64(2, this.intValue_);
               }

               if ((this.bitField0_ & 4) == 4) {
                  var1.writeFloat(3, this.floatValue_);
               }

               if ((this.bitField0_ & 8) == 8) {
                  var1.writeDouble(4, this.doubleValue_);
               }

               if ((this.bitField0_ & 16) == 16) {
                  var1.writeInt32(5, this.stringValue_);
               }

               if ((this.bitField0_ & 32) == 32) {
                  var1.writeInt32(6, this.classId_);
               }

               if ((this.bitField0_ & 64) == 64) {
                  var1.writeInt32(7, this.enumValueId_);
               }

               if ((this.bitField0_ & 128) == 128) {
                  var1.writeMessage(8, this.annotation_);
               }

               for(int var2 = 0; var2 < this.arrayElement_.size(); ++var2) {
                  var1.writeMessage(9, (MessageLite)this.arrayElement_.get(var2));
               }

               if ((this.bitField0_ & 512) == 512) {
                  var1.writeInt32(10, this.flags_);
               }

               if ((this.bitField0_ & 256) == 256) {
                  var1.writeInt32(11, this.arrayDimensionCount_);
               }

               var1.writeRawBytes(this.unknownFields);
            }

            public static final class Builder extends GeneratedMessageLite.Builder<Value, Builder> implements ProtoBuf$Annotation$Argument$ValueOrBuilder {
               private Annotation annotation_;
               private int arrayDimensionCount_;
               private List<Value> arrayElement_;
               private int bitField0_;
               private int classId_;
               private double doubleValue_;
               private int enumValueId_;
               private int flags_;
               private float floatValue_;
               private long intValue_;
               private int stringValue_;
               private Type type_;

               private Builder() {
                  this.type_ = ProtoBuf.Annotation.Argument.Value.Type.BYTE;
                  this.annotation_ = ProtoBuf.Annotation.getDefaultInstance();
                  this.arrayElement_ = Collections.emptyList();
                  this.maybeForceBuilderInitialization();
               }

               private static Builder create() {
                  return new Builder();
               }

               private void ensureArrayElementIsMutable() {
                  if ((this.bitField0_ & 256) != 256) {
                     this.arrayElement_ = new ArrayList(this.arrayElement_);
                     this.bitField0_ |= 256;
                  }

               }

               private void maybeForceBuilderInitialization() {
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
                  Value var5 = new Value(this);
                  int var4 = this.bitField0_;
                  int var2 = 1;
                  if ((var4 & 1) != 1) {
                     var2 = 0;
                  }

                  var5.type_ = this.type_;
                  int var1 = var2;
                  if ((var4 & 2) == 2) {
                     var1 = var2 | 2;
                  }

                  var5.intValue_ = this.intValue_;
                  int var3 = var1;
                  if ((var4 & 4) == 4) {
                     var3 = var1 | 4;
                  }

                  var5.floatValue_ = this.floatValue_;
                  var2 = var3;
                  if ((var4 & 8) == 8) {
                     var2 = var3 | 8;
                  }

                  var5.doubleValue_ = this.doubleValue_;
                  var1 = var2;
                  if ((var4 & 16) == 16) {
                     var1 = var2 | 16;
                  }

                  var5.stringValue_ = this.stringValue_;
                  var2 = var1;
                  if ((var4 & 32) == 32) {
                     var2 = var1 | 32;
                  }

                  var5.classId_ = this.classId_;
                  var1 = var2;
                  if ((var4 & 64) == 64) {
                     var1 = var2 | 64;
                  }

                  var5.enumValueId_ = this.enumValueId_;
                  var2 = var1;
                  if ((var4 & 128) == 128) {
                     var2 = var1 | 128;
                  }

                  var5.annotation_ = this.annotation_;
                  if ((this.bitField0_ & 256) == 256) {
                     this.arrayElement_ = Collections.unmodifiableList(this.arrayElement_);
                     this.bitField0_ &= -257;
                  }

                  var5.arrayElement_ = this.arrayElement_;
                  var1 = var2;
                  if ((var4 & 512) == 512) {
                     var1 = var2 | 256;
                  }

                  var5.arrayDimensionCount_ = this.arrayDimensionCount_;
                  var2 = var1;
                  if ((var4 & 1024) == 1024) {
                     var2 = var1 | 512;
                  }

                  var5.flags_ = this.flags_;
                  var5.bitField0_ = var2;
                  return var5;
               }

               public Builder clone() {
                  return create().mergeFrom(this.buildPartial());
               }

               public Annotation getAnnotation() {
                  return this.annotation_;
               }

               public Value getArrayElement(int var1) {
                  return (Value)this.arrayElement_.get(var1);
               }

               public int getArrayElementCount() {
                  return this.arrayElement_.size();
               }

               public Value getDefaultInstanceForType() {
                  return ProtoBuf.Annotation.Argument.Value.getDefaultInstance();
               }

               public boolean hasAnnotation() {
                  boolean var1;
                  if ((this.bitField0_ & 128) == 128) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  return var1;
               }

               public final boolean isInitialized() {
                  if (this.hasAnnotation() && !this.getAnnotation().isInitialized()) {
                     return false;
                  } else {
                     for(int var1 = 0; var1 < this.getArrayElementCount(); ++var1) {
                        if (!this.getArrayElement(var1).isInitialized()) {
                           return false;
                        }
                     }

                     return true;
                  }
               }

               public Builder mergeAnnotation(Annotation var1) {
                  if ((this.bitField0_ & 128) == 128 && this.annotation_ != ProtoBuf.Annotation.getDefaultInstance()) {
                     this.annotation_ = ProtoBuf.Annotation.newBuilder(this.annotation_).mergeFrom(var1).buildPartial();
                  } else {
                     this.annotation_ = var1;
                  }

                  this.bitField0_ |= 128;
                  return this;
               }

               public Builder mergeFrom(Value var1) {
                  if (var1 == ProtoBuf.Annotation.Argument.Value.getDefaultInstance()) {
                     return this;
                  } else {
                     if (var1.hasType()) {
                        this.setType(var1.getType());
                     }

                     if (var1.hasIntValue()) {
                        this.setIntValue(var1.getIntValue());
                     }

                     if (var1.hasFloatValue()) {
                        this.setFloatValue(var1.getFloatValue());
                     }

                     if (var1.hasDoubleValue()) {
                        this.setDoubleValue(var1.getDoubleValue());
                     }

                     if (var1.hasStringValue()) {
                        this.setStringValue(var1.getStringValue());
                     }

                     if (var1.hasClassId()) {
                        this.setClassId(var1.getClassId());
                     }

                     if (var1.hasEnumValueId()) {
                        this.setEnumValueId(var1.getEnumValueId());
                     }

                     if (var1.hasAnnotation()) {
                        this.mergeAnnotation(var1.getAnnotation());
                     }

                     if (!var1.arrayElement_.isEmpty()) {
                        if (this.arrayElement_.isEmpty()) {
                           this.arrayElement_ = var1.arrayElement_;
                           this.bitField0_ &= -257;
                        } else {
                           this.ensureArrayElementIsMutable();
                           this.arrayElement_.addAll(var1.arrayElement_);
                        }
                     }

                     if (var1.hasArrayDimensionCount()) {
                        this.setArrayDimensionCount(var1.getArrayDimensionCount());
                     }

                     if (var1.hasFlags()) {
                        this.setFlags(var1.getFlags());
                     }

                     this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                     return this;
                  }
               }

               public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
                  Object var3 = null;

                  Value var13;
                  label101: {
                     InvalidProtocolBufferException var14;
                     try {
                        var13 = (Value)ProtoBuf.Annotation.Argument.Value.PARSER.parsePartialFrom(var1, var2);
                        break label101;
                     } catch (InvalidProtocolBufferException var11) {
                        var14 = var11;
                        var13 = (Value)var11.getUnfinishedMessage();
                     } finally {
                        ;
                     }

                     try {
                        throw var14;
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

               public Builder setArrayDimensionCount(int var1) {
                  this.bitField0_ |= 512;
                  this.arrayDimensionCount_ = var1;
                  return this;
               }

               public Builder setClassId(int var1) {
                  this.bitField0_ |= 32;
                  this.classId_ = var1;
                  return this;
               }

               public Builder setDoubleValue(double var1) {
                  this.bitField0_ |= 8;
                  this.doubleValue_ = var1;
                  return this;
               }

               public Builder setEnumValueId(int var1) {
                  this.bitField0_ |= 64;
                  this.enumValueId_ = var1;
                  return this;
               }

               public Builder setFlags(int var1) {
                  this.bitField0_ |= 1024;
                  this.flags_ = var1;
                  return this;
               }

               public Builder setFloatValue(float var1) {
                  this.bitField0_ |= 4;
                  this.floatValue_ = var1;
                  return this;
               }

               public Builder setIntValue(long var1) {
                  this.bitField0_ |= 2;
                  this.intValue_ = var1;
                  return this;
               }

               public Builder setStringValue(int var1) {
                  this.bitField0_ |= 16;
                  this.stringValue_ = var1;
                  return this;
               }

               public Builder setType(Type var1) {
                  Objects.requireNonNull(var1);
                  this.bitField0_ |= 1;
                  this.type_ = var1;
                  return this;
               }
            }

            public static enum Type implements Internal.EnumLite {
               private static final Type[] $VALUES;
               ANNOTATION,
               ARRAY,
               BOOLEAN,
               BYTE,
               CHAR,
               CLASS,
               DOUBLE,
               ENUM,
               FLOAT,
               INT,
               LONG,
               SHORT,
               STRING;

               private static Internal.EnumLiteMap<Type> internalValueMap;
               private final int value;

               static {
                  Type var5 = new Type("BYTE", 0, 0, 0);
                  BYTE = var5;
                  Type var6 = new Type("CHAR", 1, 1, 1);
                  CHAR = var6;
                  Type var0 = new Type("SHORT", 2, 2, 2);
                  SHORT = var0;
                  Type var12 = new Type("INT", 3, 3, 3);
                  INT = var12;
                  Type var8 = new Type("LONG", 4, 4, 4);
                  LONG = var8;
                  Type var2 = new Type("FLOAT", 5, 5, 5);
                  FLOAT = var2;
                  Type var7 = new Type("DOUBLE", 6, 6, 6);
                  DOUBLE = var7;
                  Type var3 = new Type("BOOLEAN", 7, 7, 7);
                  BOOLEAN = var3;
                  Type var11 = new Type("STRING", 8, 8, 8);
                  STRING = var11;
                  Type var10 = new Type("CLASS", 9, 9, 9);
                  CLASS = var10;
                  Type var4 = new Type("ENUM", 10, 10, 10);
                  ENUM = var4;
                  Type var9 = new Type("ANNOTATION", 11, 11, 11);
                  ANNOTATION = var9;
                  Type var1 = new Type("ARRAY", 12, 12, 12);
                  ARRAY = var1;
                  $VALUES = new Type[]{var5, var6, var0, var12, var8, var2, var7, var3, var11, var10, var4, var9, var1};
                  internalValueMap = new Internal.EnumLiteMap<Type>() {
                     public Type findValueByNumber(int var1) {
                        return ProtoBuf.Annotation.Argument.Value.Type.valueOf(var1);
                     }
                  };
               }

               private Type(int var3, int var4) {
                  this.value = var4;
               }

               public static Type valueOf(int var0) {
                  switch (var0) {
                     case 0:
                        return BYTE;
                     case 1:
                        return CHAR;
                     case 2:
                        return SHORT;
                     case 3:
                        return INT;
                     case 4:
                        return LONG;
                     case 5:
                        return FLOAT;
                     case 6:
                        return DOUBLE;
                     case 7:
                        return BOOLEAN;
                     case 8:
                        return STRING;
                     case 9:
                        return CLASS;
                     case 10:
                        return ENUM;
                     case 11:
                        return ANNOTATION;
                     case 12:
                        return ARRAY;
                     default:
                        return null;
                  }
               }

               public final int getNumber() {
                  return this.value;
               }
            }
         }
      }

      public static final class Builder extends GeneratedMessageLite.Builder<Annotation, Builder> implements ProtoBuf$AnnotationOrBuilder {
         private List<Argument> argument_ = Collections.emptyList();
         private int bitField0_;
         private int id_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureArgumentIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.argument_ = new ArrayList(this.argument_);
               this.bitField0_ |= 2;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Annotation build() {
            Annotation var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Annotation buildPartial() {
            Annotation var3 = new Annotation(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) != 1) {
               var1 = 0;
            }

            var3.id_ = this.id_;
            if ((this.bitField0_ & 2) == 2) {
               this.argument_ = Collections.unmodifiableList(this.argument_);
               this.bitField0_ &= -3;
            }

            var3.argument_ = this.argument_;
            var3.bitField0_ = var1;
            return var3;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Argument getArgument(int var1) {
            return (Argument)this.argument_.get(var1);
         }

         public int getArgumentCount() {
            return this.argument_.size();
         }

         public Annotation getDefaultInstanceForType() {
            return ProtoBuf.Annotation.getDefaultInstance();
         }

         public boolean hasId() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public final boolean isInitialized() {
            if (!this.hasId()) {
               return false;
            } else {
               for(int var1 = 0; var1 < this.getArgumentCount(); ++var1) {
                  if (!this.getArgument(var1).isInitialized()) {
                     return false;
                  }
               }

               return true;
            }
         }

         public Builder mergeFrom(Annotation var1) {
            if (var1 == ProtoBuf.Annotation.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasId()) {
                  this.setId(var1.getId());
               }

               if (!var1.argument_.isEmpty()) {
                  if (this.argument_.isEmpty()) {
                     this.argument_ = var1.argument_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureArgumentIsMutable();
                     this.argument_.addAll(var1.argument_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Annotation var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (Annotation)ProtoBuf.Annotation.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (Annotation)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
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

         public Builder setId(int var1) {
            this.bitField0_ |= 1;
            this.id_ = var1;
            return this;
         }
      }
   }

   public static final class Class extends GeneratedMessageLite.ExtendableMessage<Class> implements ProtoBuf$ClassOrBuilder {
      public static Parser<Class> PARSER = new AbstractParser<Class>() {
         public Class parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Class(var1, var2);
         }
      };
      private static final Class defaultInstance;
      private int bitField0_;
      private int companionObjectName_;
      private List<Constructor> constructor_;
      private int contextReceiverTypeIdMemoizedSerializedSize;
      private List<Integer> contextReceiverTypeId_;
      private List<Type> contextReceiverType_;
      private List<EnumEntry> enumEntry_;
      private int flags_;
      private int fqName_;
      private List<Function> function_;
      private int inlineClassUnderlyingPropertyName_;
      private int inlineClassUnderlyingTypeId_;
      private Type inlineClassUnderlyingType_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int multiFieldValueClassUnderlyingNameMemoizedSerializedSize;
      private List<Integer> multiFieldValueClassUnderlyingName_;
      private int multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize;
      private List<Integer> multiFieldValueClassUnderlyingTypeId_;
      private List<Type> multiFieldValueClassUnderlyingType_;
      private int nestedClassNameMemoizedSerializedSize;
      private List<Integer> nestedClassName_;
      private List<Property> property_;
      private int sealedSubclassFqNameMemoizedSerializedSize;
      private List<Integer> sealedSubclassFqName_;
      private int supertypeIdMemoizedSerializedSize;
      private List<Integer> supertypeId_;
      private List<Type> supertype_;
      private List<TypeAlias> typeAlias_;
      private List<TypeParameter> typeParameter_;
      private TypeTable typeTable_;
      private final ByteString unknownFields;
      private VersionRequirementTable versionRequirementTable_;
      private List<Integer> versionRequirement_;

      static {
         Class var0 = new Class(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Class(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Class(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Class(GeneratedMessageLite.ExtendableBuilder<Class, ?> var1) {
         super(var1);
         this.supertypeIdMemoizedSerializedSize = -1;
         this.nestedClassNameMemoizedSerializedSize = -1;
         this.contextReceiverTypeIdMemoizedSerializedSize = -1;
         this.sealedSubclassFqNameMemoizedSerializedSize = -1;
         this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
         this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Class(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private Class(boolean var1) {
         this.supertypeIdMemoizedSerializedSize = -1;
         this.nestedClassNameMemoizedSerializedSize = -1;
         this.contextReceiverTypeIdMemoizedSerializedSize = -1;
         this.sealedSubclassFqNameMemoizedSerializedSize = -1;
         this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = -1;
         this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Class getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.fqName_ = 0;
         this.companionObjectName_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.supertype_ = Collections.emptyList();
         this.supertypeId_ = Collections.emptyList();
         this.nestedClassName_ = Collections.emptyList();
         this.contextReceiverType_ = Collections.emptyList();
         this.contextReceiverTypeId_ = Collections.emptyList();
         this.constructor_ = Collections.emptyList();
         this.function_ = Collections.emptyList();
         this.property_ = Collections.emptyList();
         this.typeAlias_ = Collections.emptyList();
         this.enumEntry_ = Collections.emptyList();
         this.sealedSubclassFqName_ = Collections.emptyList();
         this.inlineClassUnderlyingPropertyName_ = 0;
         this.inlineClassUnderlyingType_ = ProtoBuf.Type.getDefaultInstance();
         this.inlineClassUnderlyingTypeId_ = 0;
         this.multiFieldValueClassUnderlyingName_ = Collections.emptyList();
         this.multiFieldValueClassUnderlyingType_ = Collections.emptyList();
         this.multiFieldValueClassUnderlyingTypeId_ = Collections.emptyList();
         this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         this.versionRequirement_ = Collections.emptyList();
         this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Class.Builder.create();
      }

      public static Builder newBuilder(Class var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static Class parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (Class)PARSER.parseFrom(var0, var1);
      }

      public int getCompanionObjectName() {
         return this.companionObjectName_;
      }

      public Constructor getConstructor(int var1) {
         return (Constructor)this.constructor_.get(var1);
      }

      public int getConstructorCount() {
         return this.constructor_.size();
      }

      public List<Constructor> getConstructorList() {
         return this.constructor_;
      }

      public Type getContextReceiverType(int var1) {
         return (Type)this.contextReceiverType_.get(var1);
      }

      public int getContextReceiverTypeCount() {
         return this.contextReceiverType_.size();
      }

      public List<Integer> getContextReceiverTypeIdList() {
         return this.contextReceiverTypeId_;
      }

      public List<Type> getContextReceiverTypeList() {
         return this.contextReceiverType_;
      }

      public Class getDefaultInstanceForType() {
         return defaultInstance;
      }

      public EnumEntry getEnumEntry(int var1) {
         return (EnumEntry)this.enumEntry_.get(var1);
      }

      public int getEnumEntryCount() {
         return this.enumEntry_.size();
      }

      public List<EnumEntry> getEnumEntryList() {
         return this.enumEntry_;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getFqName() {
         return this.fqName_;
      }

      public Function getFunction(int var1) {
         return (Function)this.function_.get(var1);
      }

      public int getFunctionCount() {
         return this.function_.size();
      }

      public List<Function> getFunctionList() {
         return this.function_;
      }

      public int getInlineClassUnderlyingPropertyName() {
         return this.inlineClassUnderlyingPropertyName_;
      }

      public Type getInlineClassUnderlyingType() {
         return this.inlineClassUnderlyingType_;
      }

      public int getInlineClassUnderlyingTypeId() {
         return this.inlineClassUnderlyingTypeId_;
      }

      public int getMultiFieldValueClassUnderlyingNameCount() {
         return this.multiFieldValueClassUnderlyingName_.size();
      }

      public List<Integer> getMultiFieldValueClassUnderlyingNameList() {
         return this.multiFieldValueClassUnderlyingName_;
      }

      public Type getMultiFieldValueClassUnderlyingType(int var1) {
         return (Type)this.multiFieldValueClassUnderlyingType_.get(var1);
      }

      public int getMultiFieldValueClassUnderlyingTypeCount() {
         return this.multiFieldValueClassUnderlyingType_.size();
      }

      public int getMultiFieldValueClassUnderlyingTypeIdCount() {
         return this.multiFieldValueClassUnderlyingTypeId_.size();
      }

      public List<Integer> getMultiFieldValueClassUnderlyingTypeIdList() {
         return this.multiFieldValueClassUnderlyingTypeId_;
      }

      public List<Type> getMultiFieldValueClassUnderlyingTypeList() {
         return this.multiFieldValueClassUnderlyingType_;
      }

      public List<Integer> getNestedClassNameList() {
         return this.nestedClassName_;
      }

      public Parser<Class> getParserForType() {
         return PARSER;
      }

      public Property getProperty(int var1) {
         return (Property)this.property_.get(var1);
      }

      public int getPropertyCount() {
         return this.property_.size();
      }

      public List<Property> getPropertyList() {
         return this.property_;
      }

      public List<Integer> getSealedSubclassFqNameList() {
         return this.sealedSubclassFqName_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var1 = 0;
            }

            int var3 = 0;

            int var2;
            for(var2 = 0; var3 < this.supertypeId_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.supertypeId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getSupertypeIdList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.supertypeIdMemoizedSerializedSize = var2;
            var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(3, this.fqName_);
            }

            var1 = var2;
            if ((this.bitField0_ & 4) == 4) {
               var1 = var2 + CodedOutputStream.computeInt32Size(4, this.companionObjectName_);
            }

            for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(5, (MessageLite)this.typeParameter_.get(var2));
            }

            for(var2 = 0; var2 < this.supertype_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(6, (MessageLite)this.supertype_.get(var2));
            }

            var3 = 0;

            for(var2 = 0; var3 < this.nestedClassName_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.nestedClassName_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getNestedClassNameList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.nestedClassNameMemoizedSerializedSize = var2;

            for(var2 = 0; var2 < this.constructor_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(8, (MessageLite)this.constructor_.get(var2));
            }

            for(var2 = 0; var2 < this.function_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(9, (MessageLite)this.function_.get(var2));
            }

            for(var2 = 0; var2 < this.property_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(10, (MessageLite)this.property_.get(var2));
            }

            for(var2 = 0; var2 < this.typeAlias_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(11, (MessageLite)this.typeAlias_.get(var2));
            }

            for(var2 = 0; var2 < this.enumEntry_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(13, (MessageLite)this.enumEntry_.get(var2));
            }

            var3 = 0;

            for(var2 = 0; var3 < this.sealedSubclassFqName_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.sealedSubclassFqName_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getSealedSubclassFqNameList().isEmpty()) {
               var1 = var3 + 2 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.sealedSubclassFqNameMemoizedSerializedSize = var2;
            var3 = var1;
            if ((this.bitField0_ & 8) == 8) {
               var3 = var1 + CodedOutputStream.computeInt32Size(17, this.inlineClassUnderlyingPropertyName_);
            }

            var2 = var3;
            if ((this.bitField0_ & 16) == 16) {
               var2 = var3 + CodedOutputStream.computeMessageSize(18, this.inlineClassUnderlyingType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 32) == 32) {
               var1 = var2 + CodedOutputStream.computeInt32Size(19, this.inlineClassUnderlyingTypeId_);
            }

            for(var2 = 0; var2 < this.contextReceiverType_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(20, (MessageLite)this.contextReceiverType_.get(var2));
            }

            var3 = 0;

            for(var2 = 0; var3 < this.contextReceiverTypeId_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.contextReceiverTypeId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getContextReceiverTypeIdList().isEmpty()) {
               var1 = var3 + 2 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.contextReceiverTypeIdMemoizedSerializedSize = var2;
            var3 = 0;

            for(var2 = 0; var3 < this.multiFieldValueClassUnderlyingName_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.multiFieldValueClassUnderlyingName_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getMultiFieldValueClassUnderlyingNameList().isEmpty()) {
               var1 = var3 + 2 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize = var2;

            for(var2 = 0; var2 < this.multiFieldValueClassUnderlyingType_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(23, (MessageLite)this.multiFieldValueClassUnderlyingType_.get(var2));
            }

            var3 = 0;

            for(var2 = 0; var3 < this.multiFieldValueClassUnderlyingTypeId_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.multiFieldValueClassUnderlyingTypeId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getMultiFieldValueClassUnderlyingTypeIdList().isEmpty()) {
               var1 = var3 + 2 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize = var2;
            var2 = var1;
            if ((this.bitField0_ & 64) == 64) {
               var2 = var1 + CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }

            var3 = 0;

            for(var1 = var4; var1 < this.versionRequirement_.size(); ++var1) {
               var3 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.versionRequirement_.get(var1));
            }

            var2 = var2 + var3 + this.getVersionRequirementList().size() * 2;
            var1 = var2;
            if ((this.bitField0_ & 128) == 128) {
               var1 = var2 + CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
            }

            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public Type getSupertype(int var1) {
         return (Type)this.supertype_.get(var1);
      }

      public int getSupertypeCount() {
         return this.supertype_.size();
      }

      public List<Integer> getSupertypeIdList() {
         return this.supertypeId_;
      }

      public List<Type> getSupertypeList() {
         return this.supertype_;
      }

      public TypeAlias getTypeAlias(int var1) {
         return (TypeAlias)this.typeAlias_.get(var1);
      }

      public int getTypeAliasCount() {
         return this.typeAlias_.size();
      }

      public List<TypeAlias> getTypeAliasList() {
         return this.typeAlias_;
      }

      public TypeParameter getTypeParameter(int var1) {
         return (TypeParameter)this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public TypeTable getTypeTable() {
         return this.typeTable_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public VersionRequirementTable getVersionRequirementTable() {
         return this.versionRequirementTable_;
      }

      public boolean hasCompanionObjectName() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasFqName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasInlineClassUnderlyingPropertyName() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasInlineClassUnderlyingType() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasInlineClassUnderlyingTypeId() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeTable() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVersionRequirementTable() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasFqName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
               if (!this.getTypeParameter(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getSupertypeCount(); ++var1) {
               if (!this.getSupertype(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getContextReceiverTypeCount(); ++var1) {
               if (!this.getContextReceiverType(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getConstructorCount(); ++var1) {
               if (!this.getConstructor(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getFunctionCount(); ++var1) {
               if (!this.getFunction(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getPropertyCount(); ++var1) {
               if (!this.getProperty(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getTypeAliasCount(); ++var1) {
               if (!this.getTypeAlias(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getEnumEntryCount(); ++var1) {
               if (!this.getEnumEntry(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasInlineClassUnderlyingType() && !this.getInlineClassUnderlyingType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               for(var1 = 0; var1 < this.getMultiFieldValueClassUnderlyingTypeCount(); ++var1) {
                  if (!this.getMultiFieldValueClassUnderlyingType(var1).isInitialized()) {
                     this.memoizedIsInitialized = 0;
                     return false;
                  }
               }

               if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else if (!this.extensionsAreInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var4 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if (this.getSupertypeIdList().size() > 0) {
            var1.writeRawVarint32(18);
            var1.writeRawVarint32(this.supertypeIdMemoizedSerializedSize);
         }

         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < this.supertypeId_.size(); ++var2) {
            var1.writeInt32NoTag((Integer)this.supertypeId_.get(var2));
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(3, this.fqName_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeInt32(4, this.companionObjectName_);
         }

         for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
            var1.writeMessage(5, (MessageLite)this.typeParameter_.get(var2));
         }

         for(var2 = 0; var2 < this.supertype_.size(); ++var2) {
            var1.writeMessage(6, (MessageLite)this.supertype_.get(var2));
         }

         if (this.getNestedClassNameList().size() > 0) {
            var1.writeRawVarint32(58);
            var1.writeRawVarint32(this.nestedClassNameMemoizedSerializedSize);
         }

         for(var2 = 0; var2 < this.nestedClassName_.size(); ++var2) {
            var1.writeInt32NoTag((Integer)this.nestedClassName_.get(var2));
         }

         for(var2 = 0; var2 < this.constructor_.size(); ++var2) {
            var1.writeMessage(8, (MessageLite)this.constructor_.get(var2));
         }

         for(var2 = 0; var2 < this.function_.size(); ++var2) {
            var1.writeMessage(9, (MessageLite)this.function_.get(var2));
         }

         for(var2 = 0; var2 < this.property_.size(); ++var2) {
            var1.writeMessage(10, (MessageLite)this.property_.get(var2));
         }

         for(var2 = 0; var2 < this.typeAlias_.size(); ++var2) {
            var1.writeMessage(11, (MessageLite)this.typeAlias_.get(var2));
         }

         for(var2 = 0; var2 < this.enumEntry_.size(); ++var2) {
            var1.writeMessage(13, (MessageLite)this.enumEntry_.get(var2));
         }

         if (this.getSealedSubclassFqNameList().size() > 0) {
            var1.writeRawVarint32(130);
            var1.writeRawVarint32(this.sealedSubclassFqNameMemoizedSerializedSize);
         }

         for(var2 = 0; var2 < this.sealedSubclassFqName_.size(); ++var2) {
            var1.writeInt32NoTag((Integer)this.sealedSubclassFqName_.get(var2));
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(17, this.inlineClassUnderlyingPropertyName_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeMessage(18, this.inlineClassUnderlyingType_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(19, this.inlineClassUnderlyingTypeId_);
         }

         for(var2 = 0; var2 < this.contextReceiverType_.size(); ++var2) {
            var1.writeMessage(20, (MessageLite)this.contextReceiverType_.get(var2));
         }

         if (this.getContextReceiverTypeIdList().size() > 0) {
            var1.writeRawVarint32(170);
            var1.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
         }

         for(var2 = 0; var2 < this.contextReceiverTypeId_.size(); ++var2) {
            var1.writeInt32NoTag((Integer)this.contextReceiverTypeId_.get(var2));
         }

         if (this.getMultiFieldValueClassUnderlyingNameList().size() > 0) {
            var1.writeRawVarint32(178);
            var1.writeRawVarint32(this.multiFieldValueClassUnderlyingNameMemoizedSerializedSize);
         }

         for(var2 = 0; var2 < this.multiFieldValueClassUnderlyingName_.size(); ++var2) {
            var1.writeInt32NoTag((Integer)this.multiFieldValueClassUnderlyingName_.get(var2));
         }

         for(var2 = 0; var2 < this.multiFieldValueClassUnderlyingType_.size(); ++var2) {
            var1.writeMessage(23, (MessageLite)this.multiFieldValueClassUnderlyingType_.get(var2));
         }

         if (this.getMultiFieldValueClassUnderlyingTypeIdList().size() > 0) {
            var1.writeRawVarint32(194);
            var1.writeRawVarint32(this.multiFieldValueClassUnderlyingTypeIdMemoizedSerializedSize);
         }

         for(var2 = 0; var2 < this.multiFieldValueClassUnderlyingTypeId_.size(); ++var2) {
            var1.writeInt32NoTag((Integer)this.multiFieldValueClassUnderlyingTypeId_.get(var2));
         }

         var2 = var3;
         if ((this.bitField0_ & 64) == 64) {
            var1.writeMessage(30, this.typeTable_);
            var2 = var3;
         }

         while(var2 < this.versionRequirement_.size()) {
            var1.writeInt32(31, (Integer)this.versionRequirement_.get(var2));
            ++var2;
         }

         if ((this.bitField0_ & 128) == 128) {
            var1.writeMessage(32, this.versionRequirementTable_);
         }

         var4.writeUntil(19000, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Class, Builder> implements ProtoBuf$ClassOrBuilder {
         private int bitField0_;
         private int companionObjectName_;
         private List<Constructor> constructor_ = Collections.emptyList();
         private List<Integer> contextReceiverTypeId_ = Collections.emptyList();
         private List<Type> contextReceiverType_ = Collections.emptyList();
         private List<EnumEntry> enumEntry_ = Collections.emptyList();
         private int flags_ = 6;
         private int fqName_;
         private List<Function> function_ = Collections.emptyList();
         private int inlineClassUnderlyingPropertyName_;
         private int inlineClassUnderlyingTypeId_;
         private Type inlineClassUnderlyingType_ = ProtoBuf.Type.getDefaultInstance();
         private List<Integer> multiFieldValueClassUnderlyingName_ = Collections.emptyList();
         private List<Integer> multiFieldValueClassUnderlyingTypeId_ = Collections.emptyList();
         private List<Type> multiFieldValueClassUnderlyingType_ = Collections.emptyList();
         private List<Integer> nestedClassName_ = Collections.emptyList();
         private List<Property> property_ = Collections.emptyList();
         private List<Integer> sealedSubclassFqName_ = Collections.emptyList();
         private List<Integer> supertypeId_ = Collections.emptyList();
         private List<Type> supertype_ = Collections.emptyList();
         private List<TypeAlias> typeAlias_ = Collections.emptyList();
         private List<TypeParameter> typeParameter_ = Collections.emptyList();
         private TypeTable typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         private VersionRequirementTable versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
         private List<Integer> versionRequirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureConstructorIsMutable() {
            if ((this.bitField0_ & 512) != 512) {
               this.constructor_ = new ArrayList(this.constructor_);
               this.bitField0_ |= 512;
            }

         }

         private void ensureContextReceiverTypeIdIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
               this.contextReceiverTypeId_ = new ArrayList(this.contextReceiverTypeId_);
               this.bitField0_ |= 256;
            }

         }

         private void ensureContextReceiverTypeIsMutable() {
            if ((this.bitField0_ & 128) != 128) {
               this.contextReceiverType_ = new ArrayList(this.contextReceiverType_);
               this.bitField0_ |= 128;
            }

         }

         private void ensureEnumEntryIsMutable() {
            if ((this.bitField0_ & 8192) != 8192) {
               this.enumEntry_ = new ArrayList(this.enumEntry_);
               this.bitField0_ |= 8192;
            }

         }

         private void ensureFunctionIsMutable() {
            if ((this.bitField0_ & 1024) != 1024) {
               this.function_ = new ArrayList(this.function_);
               this.bitField0_ |= 1024;
            }

         }

         private void ensureMultiFieldValueClassUnderlyingNameIsMutable() {
            if ((this.bitField0_ & 262144) != 262144) {
               this.multiFieldValueClassUnderlyingName_ = new ArrayList(this.multiFieldValueClassUnderlyingName_);
               this.bitField0_ |= 262144;
            }

         }

         private void ensureMultiFieldValueClassUnderlyingTypeIdIsMutable() {
            if ((this.bitField0_ & 1048576) != 1048576) {
               this.multiFieldValueClassUnderlyingTypeId_ = new ArrayList(this.multiFieldValueClassUnderlyingTypeId_);
               this.bitField0_ |= 1048576;
            }

         }

         private void ensureMultiFieldValueClassUnderlyingTypeIsMutable() {
            if ((this.bitField0_ & 524288) != 524288) {
               this.multiFieldValueClassUnderlyingType_ = new ArrayList(this.multiFieldValueClassUnderlyingType_);
               this.bitField0_ |= 524288;
            }

         }

         private void ensureNestedClassNameIsMutable() {
            if ((this.bitField0_ & 64) != 64) {
               this.nestedClassName_ = new ArrayList(this.nestedClassName_);
               this.bitField0_ |= 64;
            }

         }

         private void ensurePropertyIsMutable() {
            if ((this.bitField0_ & 2048) != 2048) {
               this.property_ = new ArrayList(this.property_);
               this.bitField0_ |= 2048;
            }

         }

         private void ensureSealedSubclassFqNameIsMutable() {
            if ((this.bitField0_ & 16384) != 16384) {
               this.sealedSubclassFqName_ = new ArrayList(this.sealedSubclassFqName_);
               this.bitField0_ |= 16384;
            }

         }

         private void ensureSupertypeIdIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.supertypeId_ = new ArrayList(this.supertypeId_);
               this.bitField0_ |= 32;
            }

         }

         private void ensureSupertypeIsMutable() {
            if ((this.bitField0_ & 16) != 16) {
               this.supertype_ = new ArrayList(this.supertype_);
               this.bitField0_ |= 16;
            }

         }

         private void ensureTypeAliasIsMutable() {
            if ((this.bitField0_ & 4096) != 4096) {
               this.typeAlias_ = new ArrayList(this.typeAlias_);
               this.bitField0_ |= 4096;
            }

         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 8) != 8) {
               this.typeParameter_ = new ArrayList(this.typeParameter_);
               this.bitField0_ |= 8;
            }

         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 4194304) != 4194304) {
               this.versionRequirement_ = new ArrayList(this.versionRequirement_);
               this.bitField0_ |= 4194304;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Class build() {
            Class var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Class buildPartial() {
            Class var5 = new Class(this);
            int var4 = this.bitField0_;
            int var1 = 1;
            if ((var4 & 1) != 1) {
               var1 = 0;
            }

            var5.flags_ = this.flags_;
            int var2 = var1;
            if ((var4 & 2) == 2) {
               var2 = var1 | 2;
            }

            var5.fqName_ = this.fqName_;
            var1 = var2;
            if ((var4 & 4) == 4) {
               var1 = var2 | 4;
            }

            var5.companionObjectName_ = this.companionObjectName_;
            if ((this.bitField0_ & 8) == 8) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -9;
            }

            var5.typeParameter_ = this.typeParameter_;
            if ((this.bitField0_ & 16) == 16) {
               this.supertype_ = Collections.unmodifiableList(this.supertype_);
               this.bitField0_ &= -17;
            }

            var5.supertype_ = this.supertype_;
            if ((this.bitField0_ & 32) == 32) {
               this.supertypeId_ = Collections.unmodifiableList(this.supertypeId_);
               this.bitField0_ &= -33;
            }

            var5.supertypeId_ = this.supertypeId_;
            if ((this.bitField0_ & 64) == 64) {
               this.nestedClassName_ = Collections.unmodifiableList(this.nestedClassName_);
               this.bitField0_ &= -65;
            }

            var5.nestedClassName_ = this.nestedClassName_;
            if ((this.bitField0_ & 128) == 128) {
               this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
               this.bitField0_ &= -129;
            }

            var5.contextReceiverType_ = this.contextReceiverType_;
            if ((this.bitField0_ & 256) == 256) {
               this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
               this.bitField0_ &= -257;
            }

            var5.contextReceiverTypeId_ = this.contextReceiverTypeId_;
            if ((this.bitField0_ & 512) == 512) {
               this.constructor_ = Collections.unmodifiableList(this.constructor_);
               this.bitField0_ &= -513;
            }

            var5.constructor_ = this.constructor_;
            if ((this.bitField0_ & 1024) == 1024) {
               this.function_ = Collections.unmodifiableList(this.function_);
               this.bitField0_ &= -1025;
            }

            var5.function_ = this.function_;
            if ((this.bitField0_ & 2048) == 2048) {
               this.property_ = Collections.unmodifiableList(this.property_);
               this.bitField0_ &= -2049;
            }

            var5.property_ = this.property_;
            if ((this.bitField0_ & 4096) == 4096) {
               this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
               this.bitField0_ &= -4097;
            }

            var5.typeAlias_ = this.typeAlias_;
            if ((this.bitField0_ & 8192) == 8192) {
               this.enumEntry_ = Collections.unmodifiableList(this.enumEntry_);
               this.bitField0_ &= -8193;
            }

            var5.enumEntry_ = this.enumEntry_;
            if ((this.bitField0_ & 16384) == 16384) {
               this.sealedSubclassFqName_ = Collections.unmodifiableList(this.sealedSubclassFqName_);
               this.bitField0_ &= -16385;
            }

            var5.sealedSubclassFqName_ = this.sealedSubclassFqName_;
            int var3 = var1;
            if ((var4 & '耀') == 32768) {
               var3 = var1 | 8;
            }

            var5.inlineClassUnderlyingPropertyName_ = this.inlineClassUnderlyingPropertyName_;
            var2 = var3;
            if ((var4 & 65536) == 65536) {
               var2 = var3 | 16;
            }

            var5.inlineClassUnderlyingType_ = this.inlineClassUnderlyingType_;
            var1 = var2;
            if ((var4 & 131072) == 131072) {
               var1 = var2 | 32;
            }

            var5.inlineClassUnderlyingTypeId_ = this.inlineClassUnderlyingTypeId_;
            if ((this.bitField0_ & 262144) == 262144) {
               this.multiFieldValueClassUnderlyingName_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingName_);
               this.bitField0_ &= -262145;
            }

            var5.multiFieldValueClassUnderlyingName_ = this.multiFieldValueClassUnderlyingName_;
            if ((this.bitField0_ & 524288) == 524288) {
               this.multiFieldValueClassUnderlyingType_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingType_);
               this.bitField0_ &= -524289;
            }

            var5.multiFieldValueClassUnderlyingType_ = this.multiFieldValueClassUnderlyingType_;
            if ((this.bitField0_ & 1048576) == 1048576) {
               this.multiFieldValueClassUnderlyingTypeId_ = Collections.unmodifiableList(this.multiFieldValueClassUnderlyingTypeId_);
               this.bitField0_ &= -1048577;
            }

            var5.multiFieldValueClassUnderlyingTypeId_ = this.multiFieldValueClassUnderlyingTypeId_;
            var2 = var1;
            if ((var4 & 2097152) == 2097152) {
               var2 = var1 | 64;
            }

            var5.typeTable_ = this.typeTable_;
            if ((this.bitField0_ & 4194304) == 4194304) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -4194305;
            }

            var5.versionRequirement_ = this.versionRequirement_;
            var1 = var2;
            if ((var4 & 8388608) == 8388608) {
               var1 = var2 | 128;
            }

            var5.versionRequirementTable_ = this.versionRequirementTable_;
            var5.bitField0_ = var1;
            return var5;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Constructor getConstructor(int var1) {
            return (Constructor)this.constructor_.get(var1);
         }

         public int getConstructorCount() {
            return this.constructor_.size();
         }

         public Type getContextReceiverType(int var1) {
            return (Type)this.contextReceiverType_.get(var1);
         }

         public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
         }

         public Class getDefaultInstanceForType() {
            return ProtoBuf.Class.getDefaultInstance();
         }

         public EnumEntry getEnumEntry(int var1) {
            return (EnumEntry)this.enumEntry_.get(var1);
         }

         public int getEnumEntryCount() {
            return this.enumEntry_.size();
         }

         public Function getFunction(int var1) {
            return (Function)this.function_.get(var1);
         }

         public int getFunctionCount() {
            return this.function_.size();
         }

         public Type getInlineClassUnderlyingType() {
            return this.inlineClassUnderlyingType_;
         }

         public Type getMultiFieldValueClassUnderlyingType(int var1) {
            return (Type)this.multiFieldValueClassUnderlyingType_.get(var1);
         }

         public int getMultiFieldValueClassUnderlyingTypeCount() {
            return this.multiFieldValueClassUnderlyingType_.size();
         }

         public Property getProperty(int var1) {
            return (Property)this.property_.get(var1);
         }

         public int getPropertyCount() {
            return this.property_.size();
         }

         public Type getSupertype(int var1) {
            return (Type)this.supertype_.get(var1);
         }

         public int getSupertypeCount() {
            return this.supertype_.size();
         }

         public TypeAlias getTypeAlias(int var1) {
            return (TypeAlias)this.typeAlias_.get(var1);
         }

         public int getTypeAliasCount() {
            return this.typeAlias_.size();
         }

         public TypeParameter getTypeParameter(int var1) {
            return (TypeParameter)this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public TypeTable getTypeTable() {
            return this.typeTable_;
         }

         public boolean hasFqName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasInlineClassUnderlyingType() {
            boolean var1;
            if ((this.bitField0_ & 65536) == 65536) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasTypeTable() {
            boolean var1;
            if ((this.bitField0_ & 2097152) == 2097152) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (!this.hasFqName()) {
               return false;
            } else {
               int var1;
               for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getSupertypeCount(); ++var1) {
                  if (!this.getSupertype(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getContextReceiverTypeCount(); ++var1) {
                  if (!this.getContextReceiverType(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getConstructorCount(); ++var1) {
                  if (!this.getConstructor(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getFunctionCount(); ++var1) {
                  if (!this.getFunction(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getPropertyCount(); ++var1) {
                  if (!this.getProperty(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getTypeAliasCount(); ++var1) {
                  if (!this.getTypeAlias(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getEnumEntryCount(); ++var1) {
                  if (!this.getEnumEntry(var1).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasInlineClassUnderlyingType() && !this.getInlineClassUnderlyingType().isInitialized()) {
                  return false;
               } else {
                  for(var1 = 0; var1 < this.getMultiFieldValueClassUnderlyingTypeCount(); ++var1) {
                     if (!this.getMultiFieldValueClassUnderlyingType(var1).isInitialized()) {
                        return false;
                     }
                  }

                  if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                     return false;
                  } else if (!this.extensionsAreInitialized()) {
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }

         public Builder mergeFrom(Class var1) {
            if (var1 == ProtoBuf.Class.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasFqName()) {
                  this.setFqName(var1.getFqName());
               }

               if (var1.hasCompanionObjectName()) {
                  this.setCompanionObjectName(var1.getCompanionObjectName());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -9;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (!var1.supertype_.isEmpty()) {
                  if (this.supertype_.isEmpty()) {
                     this.supertype_ = var1.supertype_;
                     this.bitField0_ &= -17;
                  } else {
                     this.ensureSupertypeIsMutable();
                     this.supertype_.addAll(var1.supertype_);
                  }
               }

               if (!var1.supertypeId_.isEmpty()) {
                  if (this.supertypeId_.isEmpty()) {
                     this.supertypeId_ = var1.supertypeId_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureSupertypeIdIsMutable();
                     this.supertypeId_.addAll(var1.supertypeId_);
                  }
               }

               if (!var1.nestedClassName_.isEmpty()) {
                  if (this.nestedClassName_.isEmpty()) {
                     this.nestedClassName_ = var1.nestedClassName_;
                     this.bitField0_ &= -65;
                  } else {
                     this.ensureNestedClassNameIsMutable();
                     this.nestedClassName_.addAll(var1.nestedClassName_);
                  }
               }

               if (!var1.contextReceiverType_.isEmpty()) {
                  if (this.contextReceiverType_.isEmpty()) {
                     this.contextReceiverType_ = var1.contextReceiverType_;
                     this.bitField0_ &= -129;
                  } else {
                     this.ensureContextReceiverTypeIsMutable();
                     this.contextReceiverType_.addAll(var1.contextReceiverType_);
                  }
               }

               if (!var1.contextReceiverTypeId_.isEmpty()) {
                  if (this.contextReceiverTypeId_.isEmpty()) {
                     this.contextReceiverTypeId_ = var1.contextReceiverTypeId_;
                     this.bitField0_ &= -257;
                  } else {
                     this.ensureContextReceiverTypeIdIsMutable();
                     this.contextReceiverTypeId_.addAll(var1.contextReceiverTypeId_);
                  }
               }

               if (!var1.constructor_.isEmpty()) {
                  if (this.constructor_.isEmpty()) {
                     this.constructor_ = var1.constructor_;
                     this.bitField0_ &= -513;
                  } else {
                     this.ensureConstructorIsMutable();
                     this.constructor_.addAll(var1.constructor_);
                  }
               }

               if (!var1.function_.isEmpty()) {
                  if (this.function_.isEmpty()) {
                     this.function_ = var1.function_;
                     this.bitField0_ &= -1025;
                  } else {
                     this.ensureFunctionIsMutable();
                     this.function_.addAll(var1.function_);
                  }
               }

               if (!var1.property_.isEmpty()) {
                  if (this.property_.isEmpty()) {
                     this.property_ = var1.property_;
                     this.bitField0_ &= -2049;
                  } else {
                     this.ensurePropertyIsMutable();
                     this.property_.addAll(var1.property_);
                  }
               }

               if (!var1.typeAlias_.isEmpty()) {
                  if (this.typeAlias_.isEmpty()) {
                     this.typeAlias_ = var1.typeAlias_;
                     this.bitField0_ &= -4097;
                  } else {
                     this.ensureTypeAliasIsMutable();
                     this.typeAlias_.addAll(var1.typeAlias_);
                  }
               }

               if (!var1.enumEntry_.isEmpty()) {
                  if (this.enumEntry_.isEmpty()) {
                     this.enumEntry_ = var1.enumEntry_;
                     this.bitField0_ &= -8193;
                  } else {
                     this.ensureEnumEntryIsMutable();
                     this.enumEntry_.addAll(var1.enumEntry_);
                  }
               }

               if (!var1.sealedSubclassFqName_.isEmpty()) {
                  if (this.sealedSubclassFqName_.isEmpty()) {
                     this.sealedSubclassFqName_ = var1.sealedSubclassFqName_;
                     this.bitField0_ &= -16385;
                  } else {
                     this.ensureSealedSubclassFqNameIsMutable();
                     this.sealedSubclassFqName_.addAll(var1.sealedSubclassFqName_);
                  }
               }

               if (var1.hasInlineClassUnderlyingPropertyName()) {
                  this.setInlineClassUnderlyingPropertyName(var1.getInlineClassUnderlyingPropertyName());
               }

               if (var1.hasInlineClassUnderlyingType()) {
                  this.mergeInlineClassUnderlyingType(var1.getInlineClassUnderlyingType());
               }

               if (var1.hasInlineClassUnderlyingTypeId()) {
                  this.setInlineClassUnderlyingTypeId(var1.getInlineClassUnderlyingTypeId());
               }

               if (!var1.multiFieldValueClassUnderlyingName_.isEmpty()) {
                  if (this.multiFieldValueClassUnderlyingName_.isEmpty()) {
                     this.multiFieldValueClassUnderlyingName_ = var1.multiFieldValueClassUnderlyingName_;
                     this.bitField0_ &= -262145;
                  } else {
                     this.ensureMultiFieldValueClassUnderlyingNameIsMutable();
                     this.multiFieldValueClassUnderlyingName_.addAll(var1.multiFieldValueClassUnderlyingName_);
                  }
               }

               if (!var1.multiFieldValueClassUnderlyingType_.isEmpty()) {
                  if (this.multiFieldValueClassUnderlyingType_.isEmpty()) {
                     this.multiFieldValueClassUnderlyingType_ = var1.multiFieldValueClassUnderlyingType_;
                     this.bitField0_ &= -524289;
                  } else {
                     this.ensureMultiFieldValueClassUnderlyingTypeIsMutable();
                     this.multiFieldValueClassUnderlyingType_.addAll(var1.multiFieldValueClassUnderlyingType_);
                  }
               }

               if (!var1.multiFieldValueClassUnderlyingTypeId_.isEmpty()) {
                  if (this.multiFieldValueClassUnderlyingTypeId_.isEmpty()) {
                     this.multiFieldValueClassUnderlyingTypeId_ = var1.multiFieldValueClassUnderlyingTypeId_;
                     this.bitField0_ &= -1048577;
                  } else {
                     this.ensureMultiFieldValueClassUnderlyingTypeIdIsMutable();
                     this.multiFieldValueClassUnderlyingTypeId_.addAll(var1.multiFieldValueClassUnderlyingTypeId_);
                  }
               }

               if (var1.hasTypeTable()) {
                  this.mergeTypeTable(var1.getTypeTable());
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -4194305;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               if (var1.hasVersionRequirementTable()) {
                  this.mergeVersionRequirementTable(var1.getVersionRequirementTable());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Class var14;
            label101: {
               InvalidProtocolBufferException var13;
               Class var15;
               try {
                  var14 = (Class)ProtoBuf.Class.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Class)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder mergeInlineClassUnderlyingType(Type var1) {
            if ((this.bitField0_ & 65536) == 65536 && this.inlineClassUnderlyingType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.inlineClassUnderlyingType_ = ProtoBuf.Type.newBuilder(this.inlineClassUnderlyingType_).mergeFrom(var1).buildPartial();
            } else {
               this.inlineClassUnderlyingType_ = var1;
            }

            this.bitField0_ |= 65536;
            return this;
         }

         public Builder mergeTypeTable(TypeTable var1) {
            if ((this.bitField0_ & 2097152) == 2097152 && this.typeTable_ != ProtoBuf.TypeTable.getDefaultInstance()) {
               this.typeTable_ = ProtoBuf.TypeTable.newBuilder(this.typeTable_).mergeFrom(var1).buildPartial();
            } else {
               this.typeTable_ = var1;
            }

            this.bitField0_ |= 2097152;
            return this;
         }

         public Builder mergeVersionRequirementTable(VersionRequirementTable var1) {
            if ((this.bitField0_ & 8388608) == 8388608 && this.versionRequirementTable_ != ProtoBuf.VersionRequirementTable.getDefaultInstance()) {
               this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(var1).buildPartial();
            } else {
               this.versionRequirementTable_ = var1;
            }

            this.bitField0_ |= 8388608;
            return this;
         }

         public Builder setCompanionObjectName(int var1) {
            this.bitField0_ |= 4;
            this.companionObjectName_ = var1;
            return this;
         }

         public Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public Builder setFqName(int var1) {
            this.bitField0_ |= 2;
            this.fqName_ = var1;
            return this;
         }

         public Builder setInlineClassUnderlyingPropertyName(int var1) {
            this.bitField0_ |= 32768;
            this.inlineClassUnderlyingPropertyName_ = var1;
            return this;
         }

         public Builder setInlineClassUnderlyingTypeId(int var1) {
            this.bitField0_ |= 131072;
            this.inlineClassUnderlyingTypeId_ = var1;
            return this;
         }
      }

      public static enum Kind implements Internal.EnumLite {
         private static final Kind[] $VALUES;
         ANNOTATION_CLASS,
         CLASS,
         COMPANION_OBJECT,
         ENUM_CLASS,
         ENUM_ENTRY,
         INTERFACE,
         OBJECT;

         private static Internal.EnumLiteMap<Kind> internalValueMap;
         private final int value;

         static {
            Kind var0 = new Kind("CLASS", 0, 0, 0);
            CLASS = var0;
            Kind var2 = new Kind("INTERFACE", 1, 1, 1);
            INTERFACE = var2;
            Kind var3 = new Kind("ENUM_CLASS", 2, 2, 2);
            ENUM_CLASS = var3;
            Kind var1 = new Kind("ENUM_ENTRY", 3, 3, 3);
            ENUM_ENTRY = var1;
            Kind var6 = new Kind("ANNOTATION_CLASS", 4, 4, 4);
            ANNOTATION_CLASS = var6;
            Kind var5 = new Kind("OBJECT", 5, 5, 5);
            OBJECT = var5;
            Kind var4 = new Kind("COMPANION_OBJECT", 6, 6, 6);
            COMPANION_OBJECT = var4;
            $VALUES = new Kind[]{var0, var2, var3, var1, var6, var5, var4};
            internalValueMap = new Internal.EnumLiteMap<Kind>() {
               public Kind findValueByNumber(int var1) {
                  return ProtoBuf.Class.Kind.valueOf(var1);
               }
            };
         }

         private Kind(int var3, int var4) {
            this.value = var4;
         }

         public static Kind valueOf(int var0) {
            switch (var0) {
               case 0:
                  return CLASS;
               case 1:
                  return INTERFACE;
               case 2:
                  return ENUM_CLASS;
               case 3:
                  return ENUM_ENTRY;
               case 4:
                  return ANNOTATION_CLASS;
               case 5:
                  return OBJECT;
               case 6:
                  return COMPANION_OBJECT;
               default:
                  return null;
            }
         }

         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class Constructor extends GeneratedMessageLite.ExtendableMessage<Constructor> implements ProtoBuf$ConstructorOrBuilder {
      public static Parser<Constructor> PARSER = new AbstractParser<Constructor>() {
         public Constructor parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Constructor(var1, var2);
         }
      };
      private static final Constructor defaultInstance;
      private int bitField0_;
      private int flags_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private final ByteString unknownFields;
      private List<ValueParameter> valueParameter_;
      private List<Integer> versionRequirement_;

      static {
         Constructor var0 = new Constructor(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Constructor(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Constructor(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Constructor(GeneratedMessageLite.ExtendableBuilder<Constructor, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Constructor(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private Constructor(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Constructor getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.valueParameter_ = Collections.emptyList();
         this.versionRequirement_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Constructor.Builder.create();
      }

      public static Builder newBuilder(Constructor var0) {
         return newBuilder().mergeFrom(var0);
      }

      public Constructor getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public Parser<Constructor> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var3 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var1 = 0;
            }

            int var2;
            for(var2 = 0; var2 < this.valueParameter_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(2, (MessageLite)this.valueParameter_.get(var2));
            }

            byte var4 = 0;
            var2 = var3;

            for(var3 = var4; var2 < this.versionRequirement_.size(); ++var2) {
               var3 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.versionRequirement_.get(var2));
            }

            var1 = var1 + var3 + this.getVersionRequirementList().size() * 2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public ValueParameter getValueParameter(int var1) {
         return (ValueParameter)this.valueParameter_.get(var1);
      }

      public int getValueParameterCount() {
         return this.valueParameter_.size();
      }

      public List<ValueParameter> getValueParameterList() {
         return this.valueParameter_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getValueParameterCount(); ++var1) {
               if (!this.getValueParameter(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var5 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         byte var4 = 0;
         int var2 = 0;

         while(true) {
            int var3 = var4;
            if (var2 >= this.valueParameter_.size()) {
               while(var3 < this.versionRequirement_.size()) {
                  var1.writeInt32(31, (Integer)this.versionRequirement_.get(var3));
                  ++var3;
               }

               var5.writeUntil(19000, var1);
               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(2, (MessageLite)this.valueParameter_.get(var2));
            ++var2;
         }
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Constructor, Builder> implements ProtoBuf$ConstructorOrBuilder {
         private int bitField0_;
         private int flags_ = 6;
         private List<ValueParameter> valueParameter_ = Collections.emptyList();
         private List<Integer> versionRequirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureValueParameterIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.valueParameter_ = new ArrayList(this.valueParameter_);
               this.bitField0_ |= 2;
            }

         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
               this.versionRequirement_ = new ArrayList(this.versionRequirement_);
               this.bitField0_ |= 4;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Constructor build() {
            Constructor var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Constructor buildPartial() {
            Constructor var3 = new Constructor(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) != 1) {
               var1 = 0;
            }

            var3.flags_ = this.flags_;
            if ((this.bitField0_ & 2) == 2) {
               this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
               this.bitField0_ &= -3;
            }

            var3.valueParameter_ = this.valueParameter_;
            if ((this.bitField0_ & 4) == 4) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -5;
            }

            var3.versionRequirement_ = this.versionRequirement_;
            var3.bitField0_ = var1;
            return var3;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Constructor getDefaultInstanceForType() {
            return ProtoBuf.Constructor.getDefaultInstance();
         }

         public ValueParameter getValueParameter(int var1) {
            return (ValueParameter)this.valueParameter_.get(var1);
         }

         public int getValueParameterCount() {
            return this.valueParameter_.size();
         }

         public final boolean isInitialized() {
            for(int var1 = 0; var1 < this.getValueParameterCount(); ++var1) {
               if (!this.getValueParameter(var1).isInitialized()) {
                  return false;
               }
            }

            if (!this.extensionsAreInitialized()) {
               return false;
            } else {
               return true;
            }
         }

         public Builder mergeFrom(Constructor var1) {
            if (var1 == ProtoBuf.Constructor.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (!var1.valueParameter_.isEmpty()) {
                  if (this.valueParameter_.isEmpty()) {
                     this.valueParameter_ = var1.valueParameter_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureValueParameterIsMutable();
                     this.valueParameter_.addAll(var1.valueParameter_);
                  }
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Constructor var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (Constructor)ProtoBuf.Constructor.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (Constructor)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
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

         public Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }
      }
   }

   public static final class Contract extends GeneratedMessageLite implements ProtoBuf$ContractOrBuilder {
      public static Parser<Contract> PARSER = new AbstractParser<Contract>() {
         public Contract parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Contract(var1, var2);
         }
      };
      private static final Contract defaultInstance;
      private List<Effect> effect_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private final ByteString unknownFields;

      static {
         Contract var0 = new Contract(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Contract(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Contract(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Contract(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Contract(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private Contract(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Contract getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.effect_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Contract.Builder.create();
      }

      public static Builder newBuilder(Contract var0) {
         return newBuilder().mergeFrom(var0);
      }

      public Contract getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Effect getEffect(int var1) {
         return (Effect)this.effect_.get(var1);
      }

      public int getEffectCount() {
         return this.effect_.size();
      }

      public Parser<Contract> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;

            for(var1 = 0; var2 < this.effect_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(1, (MessageLite)this.effect_.get(var2));
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getEffectCount(); ++var1) {
               if (!this.getEffect(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for(int var2 = 0; var2 < this.effect_.size(); ++var2) {
            var1.writeMessage(1, (MessageLite)this.effect_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<Contract, Builder> implements ProtoBuf$ContractOrBuilder {
         private int bitField0_;
         private List<Effect> effect_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureEffectIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.effect_ = new ArrayList(this.effect_);
               this.bitField0_ |= 1;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Contract build() {
            Contract var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Contract buildPartial() {
            Contract var1 = new Contract(this);
            if ((this.bitField0_ & 1) == 1) {
               this.effect_ = Collections.unmodifiableList(this.effect_);
               this.bitField0_ &= -2;
            }

            var1.effect_ = this.effect_;
            return var1;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Contract getDefaultInstanceForType() {
            return ProtoBuf.Contract.getDefaultInstance();
         }

         public Effect getEffect(int var1) {
            return (Effect)this.effect_.get(var1);
         }

         public int getEffectCount() {
            return this.effect_.size();
         }

         public final boolean isInitialized() {
            for(int var1 = 0; var1 < this.getEffectCount(); ++var1) {
               if (!this.getEffect(var1).isInitialized()) {
                  return false;
               }
            }

            return true;
         }

         public Builder mergeFrom(Contract var1) {
            if (var1 == ProtoBuf.Contract.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.effect_.isEmpty()) {
                  if (this.effect_.isEmpty()) {
                     this.effect_ = var1.effect_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureEffectIsMutable();
                     this.effect_.addAll(var1.effect_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Contract var14;
            label101: {
               InvalidProtocolBufferException var13;
               Contract var15;
               try {
                  var14 = (Contract)ProtoBuf.Contract.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Contract)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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
      }
   }

   public static final class Effect extends GeneratedMessageLite implements ProtoBuf$EffectOrBuilder {
      public static Parser<Effect> PARSER = new AbstractParser<Effect>() {
         public Effect parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Effect(var1, var2);
         }
      };
      private static final Effect defaultInstance;
      private int bitField0_;
      private Expression conclusionOfConditionalEffect_;
      private List<Expression> effectConstructorArgument_;
      private EffectType effectType_;
      private InvocationKind kind_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private final ByteString unknownFields;

      static {
         Effect var0 = new Effect(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Effect(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Effect(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Effect(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Effect(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private Effect(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Effect getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.effectType_ = ProtoBuf.Effect.EffectType.RETURNS_CONSTANT;
         this.effectConstructorArgument_ = Collections.emptyList();
         this.conclusionOfConditionalEffect_ = ProtoBuf.Expression.getDefaultInstance();
         this.kind_ = ProtoBuf.Effect.InvocationKind.AT_MOST_ONCE;
      }

      public static Builder newBuilder() {
         return ProtoBuf.Effect.Builder.create();
      }

      public static Builder newBuilder(Effect var0) {
         return newBuilder().mergeFrom(var0);
      }

      public Expression getConclusionOfConditionalEffect() {
         return this.conclusionOfConditionalEffect_;
      }

      public Effect getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Expression getEffectConstructorArgument(int var1) {
         return (Expression)this.effectConstructorArgument_.get(var1);
      }

      public int getEffectConstructorArgumentCount() {
         return this.effectConstructorArgument_.size();
      }

      public EffectType getEffectType() {
         return this.effectType_;
      }

      public InvocationKind getKind() {
         return this.kind_;
      }

      public Parser<Effect> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var2 = 0;
            if ((var1 & 1) == 1) {
               var1 = CodedOutputStream.computeEnumSize(1, this.effectType_.getNumber()) + 0;
            } else {
               var1 = 0;
            }

            while(var2 < this.effectConstructorArgument_.size()) {
               var1 += CodedOutputStream.computeMessageSize(2, (MessageLite)this.effectConstructorArgument_.get(var2));
               ++var2;
            }

            var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.conclusionOfConditionalEffect_);
            }

            var1 = var2;
            if ((this.bitField0_ & 4) == 4) {
               var1 = var2 + CodedOutputStream.computeEnumSize(4, this.kind_.getNumber());
            }

            var1 += this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasConclusionOfConditionalEffect() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasEffectType() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasKind() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getEffectConstructorArgumentCount(); ++var1) {
               if (!this.getEffectConstructorArgument(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasConclusionOfConditionalEffect() && !this.getConclusionOfConditionalEffect().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeEnum(1, this.effectType_.getNumber());
         }

         for(int var2 = 0; var2 < this.effectConstructorArgument_.size(); ++var2) {
            var1.writeMessage(2, (MessageLite)this.effectConstructorArgument_.get(var2));
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeMessage(3, this.conclusionOfConditionalEffect_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeEnum(4, this.kind_.getNumber());
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<Effect, Builder> implements ProtoBuf$EffectOrBuilder {
         private int bitField0_;
         private Expression conclusionOfConditionalEffect_;
         private List<Expression> effectConstructorArgument_;
         private EffectType effectType_;
         private InvocationKind kind_;

         private Builder() {
            this.effectType_ = ProtoBuf.Effect.EffectType.RETURNS_CONSTANT;
            this.effectConstructorArgument_ = Collections.emptyList();
            this.conclusionOfConditionalEffect_ = ProtoBuf.Expression.getDefaultInstance();
            this.kind_ = ProtoBuf.Effect.InvocationKind.AT_MOST_ONCE;
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureEffectConstructorArgumentIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.effectConstructorArgument_ = new ArrayList(this.effectConstructorArgument_);
               this.bitField0_ |= 2;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Effect build() {
            Effect var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Effect buildPartial() {
            Effect var4 = new Effect(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.effectType_ = this.effectType_;
            if ((this.bitField0_ & 2) == 2) {
               this.effectConstructorArgument_ = Collections.unmodifiableList(this.effectConstructorArgument_);
               this.bitField0_ &= -3;
            }

            var4.effectConstructorArgument_ = this.effectConstructorArgument_;
            int var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 2;
            }

            var4.conclusionOfConditionalEffect_ = this.conclusionOfConditionalEffect_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 4;
            }

            var4.kind_ = this.kind_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Expression getConclusionOfConditionalEffect() {
            return this.conclusionOfConditionalEffect_;
         }

         public Effect getDefaultInstanceForType() {
            return ProtoBuf.Effect.getDefaultInstance();
         }

         public Expression getEffectConstructorArgument(int var1) {
            return (Expression)this.effectConstructorArgument_.get(var1);
         }

         public int getEffectConstructorArgumentCount() {
            return this.effectConstructorArgument_.size();
         }

         public boolean hasConclusionOfConditionalEffect() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            for(int var1 = 0; var1 < this.getEffectConstructorArgumentCount(); ++var1) {
               if (!this.getEffectConstructorArgument(var1).isInitialized()) {
                  return false;
               }
            }

            if (this.hasConclusionOfConditionalEffect() && !this.getConclusionOfConditionalEffect().isInitialized()) {
               return false;
            } else {
               return true;
            }
         }

         public Builder mergeConclusionOfConditionalEffect(Expression var1) {
            if ((this.bitField0_ & 4) == 4 && this.conclusionOfConditionalEffect_ != ProtoBuf.Expression.getDefaultInstance()) {
               this.conclusionOfConditionalEffect_ = ProtoBuf.Expression.newBuilder(this.conclusionOfConditionalEffect_).mergeFrom(var1).buildPartial();
            } else {
               this.conclusionOfConditionalEffect_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public Builder mergeFrom(Effect var1) {
            if (var1 == ProtoBuf.Effect.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasEffectType()) {
                  this.setEffectType(var1.getEffectType());
               }

               if (!var1.effectConstructorArgument_.isEmpty()) {
                  if (this.effectConstructorArgument_.isEmpty()) {
                     this.effectConstructorArgument_ = var1.effectConstructorArgument_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureEffectConstructorArgumentIsMutable();
                     this.effectConstructorArgument_.addAll(var1.effectConstructorArgument_);
                  }
               }

               if (var1.hasConclusionOfConditionalEffect()) {
                  this.mergeConclusionOfConditionalEffect(var1.getConclusionOfConditionalEffect());
               }

               if (var1.hasKind()) {
                  this.setKind(var1.getKind());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Effect var14;
            label101: {
               InvalidProtocolBufferException var13;
               Effect var15;
               try {
                  var14 = (Effect)ProtoBuf.Effect.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Effect)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
               } catch (Throwable var10) {
                  if (var15 != null) {
                     this.mergeFrom(var15);
                  }

                  throw var10;
               }
            }

            if (var14 != null) {
               this.mergeFrom(var14);
            }

            return this;
         }

         public Builder setEffectType(EffectType var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.effectType_ = var1;
            return this;
         }

         public Builder setKind(InvocationKind var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.kind_ = var1;
            return this;
         }
      }

      public static enum EffectType implements Internal.EnumLite {
         private static final EffectType[] $VALUES;
         CALLS,
         RETURNS_CONSTANT,
         RETURNS_NOT_NULL;

         private static Internal.EnumLiteMap<EffectType> internalValueMap;
         private final int value;

         static {
            EffectType var1 = new EffectType("RETURNS_CONSTANT", 0, 0, 0);
            RETURNS_CONSTANT = var1;
            EffectType var2 = new EffectType("CALLS", 1, 1, 1);
            CALLS = var2;
            EffectType var0 = new EffectType("RETURNS_NOT_NULL", 2, 2, 2);
            RETURNS_NOT_NULL = var0;
            $VALUES = new EffectType[]{var1, var2, var0};
            internalValueMap = new Internal.EnumLiteMap<EffectType>() {
               public EffectType findValueByNumber(int var1) {
                  return ProtoBuf.Effect.EffectType.valueOf(var1);
               }
            };
         }

         private EffectType(int var3, int var4) {
            this.value = var4;
         }

         public static EffectType valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : RETURNS_NOT_NULL;
               } else {
                  return CALLS;
               }
            } else {
               return RETURNS_CONSTANT;
            }
         }

         public final int getNumber() {
            return this.value;
         }
      }

      public static enum InvocationKind implements Internal.EnumLite {
         private static final InvocationKind[] $VALUES;
         AT_LEAST_ONCE,
         AT_MOST_ONCE,
         EXACTLY_ONCE;

         private static Internal.EnumLiteMap<InvocationKind> internalValueMap;
         private final int value;

         static {
            InvocationKind var0 = new InvocationKind("AT_MOST_ONCE", 0, 0, 0);
            AT_MOST_ONCE = var0;
            InvocationKind var1 = new InvocationKind("EXACTLY_ONCE", 1, 1, 1);
            EXACTLY_ONCE = var1;
            InvocationKind var2 = new InvocationKind("AT_LEAST_ONCE", 2, 2, 2);
            AT_LEAST_ONCE = var2;
            $VALUES = new InvocationKind[]{var0, var1, var2};
            internalValueMap = new Internal.EnumLiteMap<InvocationKind>() {
               public InvocationKind findValueByNumber(int var1) {
                  return ProtoBuf.Effect.InvocationKind.valueOf(var1);
               }
            };
         }

         private InvocationKind(int var3, int var4) {
            this.value = var4;
         }

         public static InvocationKind valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : AT_LEAST_ONCE;
               } else {
                  return EXACTLY_ONCE;
               }
            } else {
               return AT_MOST_ONCE;
            }
         }

         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class EnumEntry extends GeneratedMessageLite.ExtendableMessage<EnumEntry> implements ProtoBuf$EnumEntryOrBuilder {
      public static Parser<EnumEntry> PARSER = new AbstractParser<EnumEntry>() {
         public EnumEntry parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new EnumEntry(var1, var2);
         }
      };
      private static final EnumEntry defaultInstance;
      private int bitField0_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private final ByteString unknownFields;

      static {
         EnumEntry var0 = new EnumEntry(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private EnumEntry(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      EnumEntry(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private EnumEntry(GeneratedMessageLite.ExtendableBuilder<EnumEntry, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      EnumEntry(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private EnumEntry(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static EnumEntry getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.name_ = 0;
      }

      public static Builder newBuilder() {
         return ProtoBuf.EnumEntry.Builder.create();
      }

      public static Builder newBuilder(EnumEntry var0) {
         return newBuilder().mergeFrom(var0);
      }

      public EnumEntry getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getName() {
         return this.name_;
      }

      public Parser<EnumEntry> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var1 = 0 + CodedOutputStream.computeInt32Size(1, this.name_);
            }

            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasName() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var2 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.name_);
         }

         var2.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<EnumEntry, Builder> implements ProtoBuf$EnumEntryOrBuilder {
         private int bitField0_;
         private int name_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public EnumEntry build() {
            EnumEntry var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public EnumEntry buildPartial() {
            EnumEntry var3 = new EnumEntry(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) != 1) {
               var1 = 0;
            }

            var3.name_ = this.name_;
            var3.bitField0_ = var1;
            return var3;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public EnumEntry getDefaultInstanceForType() {
            return ProtoBuf.EnumEntry.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return this.extensionsAreInitialized();
         }

         public Builder mergeFrom(EnumEntry var1) {
            if (var1 == ProtoBuf.EnumEntry.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            EnumEntry var14;
            label101: {
               InvalidProtocolBufferException var13;
               EnumEntry var15;
               try {
                  var14 = (EnumEntry)ProtoBuf.EnumEntry.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (EnumEntry)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder setName(int var1) {
            this.bitField0_ |= 1;
            this.name_ = var1;
            return this;
         }
      }
   }

   public static final class Expression extends GeneratedMessageLite implements ProtoBuf$ExpressionOrBuilder {
      public static Parser<Expression> PARSER = new AbstractParser<Expression>() {
         public Expression parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Expression(var1, var2);
         }
      };
      private static final Expression defaultInstance;
      private List<Expression> andArgument_;
      private int bitField0_;
      private ConstantValue constantValue_;
      private int flags_;
      private int isInstanceTypeId_;
      private Type isInstanceType_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private List<Expression> orArgument_;
      private final ByteString unknownFields;
      private int valueParameterReference_;

      static {
         Expression var0 = new Expression(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Expression(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Expression(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Expression(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Expression(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private Expression(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Expression getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 0;
         this.valueParameterReference_ = 0;
         this.constantValue_ = ProtoBuf.Expression.ConstantValue.TRUE;
         this.isInstanceType_ = ProtoBuf.Type.getDefaultInstance();
         this.isInstanceTypeId_ = 0;
         this.andArgument_ = Collections.emptyList();
         this.orArgument_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Expression.Builder.create();
      }

      public static Builder newBuilder(Expression var0) {
         return newBuilder().mergeFrom(var0);
      }

      public Expression getAndArgument(int var1) {
         return (Expression)this.andArgument_.get(var1);
      }

      public int getAndArgumentCount() {
         return this.andArgument_.size();
      }

      public ConstantValue getConstantValue() {
         return this.constantValue_;
      }

      public Expression getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public Type getIsInstanceType() {
         return this.isInstanceType_;
      }

      public int getIsInstanceTypeId() {
         return this.isInstanceTypeId_;
      }

      public Expression getOrArgument(int var1) {
         return (Expression)this.orArgument_.get(var1);
      }

      public int getOrArgumentCount() {
         return this.orArgument_.size();
      }

      public Parser<Expression> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var5 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.valueParameterReference_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeEnumSize(3, this.constantValue_.getNumber());
            }

            int var3 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var3 = var2 + CodedOutputStream.computeMessageSize(4, this.isInstanceType_);
            }

            var1 = var3;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var3 + CodedOutputStream.computeInt32Size(5, this.isInstanceTypeId_);
            }

            var2 = 0;

            while(true) {
               var3 = var1;
               int var4 = var5;
               if (var2 >= this.andArgument_.size()) {
                  while(var4 < this.orArgument_.size()) {
                     var3 += CodedOutputStream.computeMessageSize(7, (MessageLite)this.orArgument_.get(var4));
                     ++var4;
                  }

                  var1 = var3 + this.unknownFields.size();
                  this.memoizedSerializedSize = var1;
                  return var1;
               }

               var1 += CodedOutputStream.computeMessageSize(6, (MessageLite)this.andArgument_.get(var2));
               ++var2;
            }
         }
      }

      public int getValueParameterReference() {
         return this.valueParameterReference_;
      }

      public boolean hasConstantValue() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasIsInstanceType() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasIsInstanceTypeId() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasValueParameterReference() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getAndArgumentCount(); ++var1) {
               if (!this.getAndArgument(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getOrArgumentCount(); ++var1) {
               if (!this.getOrArgument(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.valueParameterReference_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeEnum(3, this.constantValue_.getNumber());
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(4, this.isInstanceType_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(5, this.isInstanceTypeId_);
         }

         byte var4 = 0;
         int var3 = 0;

         while(true) {
            int var2 = var4;
            if (var3 >= this.andArgument_.size()) {
               while(var2 < this.orArgument_.size()) {
                  var1.writeMessage(7, (MessageLite)this.orArgument_.get(var2));
                  ++var2;
               }

               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(6, (MessageLite)this.andArgument_.get(var3));
            ++var3;
         }
      }

      public static final class Builder extends GeneratedMessageLite.Builder<Expression, Builder> implements ProtoBuf$ExpressionOrBuilder {
         private List<Expression> andArgument_;
         private int bitField0_;
         private ConstantValue constantValue_;
         private int flags_;
         private int isInstanceTypeId_;
         private Type isInstanceType_;
         private List<Expression> orArgument_;
         private int valueParameterReference_;

         private Builder() {
            this.constantValue_ = ProtoBuf.Expression.ConstantValue.TRUE;
            this.isInstanceType_ = ProtoBuf.Type.getDefaultInstance();
            this.andArgument_ = Collections.emptyList();
            this.orArgument_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureAndArgumentIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.andArgument_ = new ArrayList(this.andArgument_);
               this.bitField0_ |= 32;
            }

         }

         private void ensureOrArgumentIsMutable() {
            if ((this.bitField0_ & 64) != 64) {
               this.orArgument_ = new ArrayList(this.orArgument_);
               this.bitField0_ |= 64;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Expression build() {
            Expression var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Expression buildPartial() {
            Expression var4 = new Expression(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.flags_ = this.flags_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.valueParameterReference_ = this.valueParameterReference_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.constantValue_ = this.constantValue_;
            var1 = var2;
            if ((var3 & 8) == 8) {
               var1 = var2 | 8;
            }

            var4.isInstanceType_ = this.isInstanceType_;
            var2 = var1;
            if ((var3 & 16) == 16) {
               var2 = var1 | 16;
            }

            var4.isInstanceTypeId_ = this.isInstanceTypeId_;
            if ((this.bitField0_ & 32) == 32) {
               this.andArgument_ = Collections.unmodifiableList(this.andArgument_);
               this.bitField0_ &= -33;
            }

            var4.andArgument_ = this.andArgument_;
            if ((this.bitField0_ & 64) == 64) {
               this.orArgument_ = Collections.unmodifiableList(this.orArgument_);
               this.bitField0_ &= -65;
            }

            var4.orArgument_ = this.orArgument_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Expression getAndArgument(int var1) {
            return (Expression)this.andArgument_.get(var1);
         }

         public int getAndArgumentCount() {
            return this.andArgument_.size();
         }

         public Expression getDefaultInstanceForType() {
            return ProtoBuf.Expression.getDefaultInstance();
         }

         public Type getIsInstanceType() {
            return this.isInstanceType_;
         }

         public Expression getOrArgument(int var1) {
            return (Expression)this.orArgument_.get(var1);
         }

         public int getOrArgumentCount() {
            return this.orArgument_.size();
         }

         public boolean hasIsInstanceType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (this.hasIsInstanceType() && !this.getIsInstanceType().isInitialized()) {
               return false;
            } else {
               int var1;
               for(var1 = 0; var1 < this.getAndArgumentCount(); ++var1) {
                  if (!this.getAndArgument(var1).isInitialized()) {
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getOrArgumentCount(); ++var1) {
                  if (!this.getOrArgument(var1).isInitialized()) {
                     return false;
                  }
               }

               return true;
            }
         }

         public Builder mergeFrom(Expression var1) {
            if (var1 == ProtoBuf.Expression.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasValueParameterReference()) {
                  this.setValueParameterReference(var1.getValueParameterReference());
               }

               if (var1.hasConstantValue()) {
                  this.setConstantValue(var1.getConstantValue());
               }

               if (var1.hasIsInstanceType()) {
                  this.mergeIsInstanceType(var1.getIsInstanceType());
               }

               if (var1.hasIsInstanceTypeId()) {
                  this.setIsInstanceTypeId(var1.getIsInstanceTypeId());
               }

               if (!var1.andArgument_.isEmpty()) {
                  if (this.andArgument_.isEmpty()) {
                     this.andArgument_ = var1.andArgument_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureAndArgumentIsMutable();
                     this.andArgument_.addAll(var1.andArgument_);
                  }
               }

               if (!var1.orArgument_.isEmpty()) {
                  if (this.orArgument_.isEmpty()) {
                     this.orArgument_ = var1.orArgument_;
                     this.bitField0_ &= -65;
                  } else {
                     this.ensureOrArgumentIsMutable();
                     this.orArgument_.addAll(var1.orArgument_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Expression var14;
            label101: {
               InvalidProtocolBufferException var13;
               Expression var15;
               try {
                  var14 = (Expression)ProtoBuf.Expression.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Expression)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder mergeIsInstanceType(Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.isInstanceType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.isInstanceType_ = ProtoBuf.Type.newBuilder(this.isInstanceType_).mergeFrom(var1).buildPartial();
            } else {
               this.isInstanceType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder setConstantValue(ConstantValue var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.constantValue_ = var1;
            return this;
         }

         public Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public Builder setIsInstanceTypeId(int var1) {
            this.bitField0_ |= 16;
            this.isInstanceTypeId_ = var1;
            return this;
         }

         public Builder setValueParameterReference(int var1) {
            this.bitField0_ |= 2;
            this.valueParameterReference_ = var1;
            return this;
         }
      }

      public static enum ConstantValue implements Internal.EnumLite {
         private static final ConstantValue[] $VALUES;
         FALSE,
         NULL,
         TRUE;

         private static Internal.EnumLiteMap<ConstantValue> internalValueMap;
         private final int value;

         static {
            ConstantValue var1 = new ConstantValue("TRUE", 0, 0, 0);
            TRUE = var1;
            ConstantValue var0 = new ConstantValue("FALSE", 1, 1, 1);
            FALSE = var0;
            ConstantValue var2 = new ConstantValue("NULL", 2, 2, 2);
            NULL = var2;
            $VALUES = new ConstantValue[]{var1, var0, var2};
            internalValueMap = new Internal.EnumLiteMap<ConstantValue>() {
               public ConstantValue findValueByNumber(int var1) {
                  return ProtoBuf.Expression.ConstantValue.valueOf(var1);
               }
            };
         }

         private ConstantValue(int var3, int var4) {
            this.value = var4;
         }

         public static ConstantValue valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : NULL;
               } else {
                  return FALSE;
               }
            } else {
               return TRUE;
            }
         }

         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class Function extends GeneratedMessageLite.ExtendableMessage<Function> implements ProtoBuf$FunctionOrBuilder {
      public static Parser<Function> PARSER = new AbstractParser<Function>() {
         public Function parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Function(var1, var2);
         }
      };
      private static final Function defaultInstance;
      private int bitField0_;
      private int contextReceiverTypeIdMemoizedSerializedSize;
      private List<Integer> contextReceiverTypeId_;
      private List<Type> contextReceiverType_;
      private Contract contract_;
      private int flags_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private int oldFlags_;
      private int receiverTypeId_;
      private Type receiverType_;
      private int returnTypeId_;
      private Type returnType_;
      private List<TypeParameter> typeParameter_;
      private TypeTable typeTable_;
      private final ByteString unknownFields;
      private List<ValueParameter> valueParameter_;
      private List<Integer> versionRequirement_;

      static {
         Function var0 = new Function(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Function(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Function(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Function(GeneratedMessageLite.ExtendableBuilder<Function, ?> var1) {
         super(var1);
         this.contextReceiverTypeIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Function(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private Function(boolean var1) {
         this.contextReceiverTypeIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Function getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.oldFlags_ = 6;
         this.name_ = 0;
         this.returnType_ = ProtoBuf.Type.getDefaultInstance();
         this.returnTypeId_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
         this.receiverTypeId_ = 0;
         this.contextReceiverType_ = Collections.emptyList();
         this.contextReceiverTypeId_ = Collections.emptyList();
         this.valueParameter_ = Collections.emptyList();
         this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         this.versionRequirement_ = Collections.emptyList();
         this.contract_ = ProtoBuf.Contract.getDefaultInstance();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Function.Builder.create();
      }

      public static Builder newBuilder(Function var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static Function parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (Function)PARSER.parseFrom(var0, var1);
      }

      public Type getContextReceiverType(int var1) {
         return (Type)this.contextReceiverType_.get(var1);
      }

      public int getContextReceiverTypeCount() {
         return this.contextReceiverType_.size();
      }

      public List<Integer> getContextReceiverTypeIdList() {
         return this.contextReceiverTypeId_;
      }

      public List<Type> getContextReceiverTypeList() {
         return this.contextReceiverType_;
      }

      public Contract getContract() {
         return this.contract_;
      }

      public Function getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getName() {
         return this.name_;
      }

      public int getOldFlags() {
         return this.oldFlags_;
      }

      public Parser<Function> getParserForType() {
         return PARSER;
      }

      public Type getReceiverType() {
         return this.receiverType_;
      }

      public int getReceiverTypeId() {
         return this.receiverTypeId_;
      }

      public Type getReturnType() {
         return this.returnType_;
      }

      public int getReturnTypeId() {
         return this.returnTypeId_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            if ((var1 & 2) == 2) {
               var1 = CodedOutputStream.computeInt32Size(1, this.oldFlags_) + 0;
            } else {
               var1 = 0;
            }

            int var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeMessageSize(3, this.returnType_);
            }

            for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(4, (MessageLite)this.typeParameter_.get(var2));
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }

            int var3 = 0;

            for(var1 = var2; var3 < this.valueParameter_.size(); ++var3) {
               var1 += CodedOutputStream.computeMessageSize(6, (MessageLite)this.valueParameter_.get(var3));
            }

            var2 = var1;
            if ((this.bitField0_ & 16) == 16) {
               var2 = var1 + CodedOutputStream.computeInt32Size(7, this.returnTypeId_);
            }

            var3 = var2;
            if ((this.bitField0_ & 64) == 64) {
               var3 = var2 + CodedOutputStream.computeInt32Size(8, this.receiverTypeId_);
            }

            var1 = var3;
            if ((this.bitField0_ & 1) == 1) {
               var1 = var3 + CodedOutputStream.computeInt32Size(9, this.flags_);
            }

            for(var2 = 0; var2 < this.contextReceiverType_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(10, (MessageLite)this.contextReceiverType_.get(var2));
            }

            var3 = 0;

            for(var2 = 0; var3 < this.contextReceiverTypeId_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.contextReceiverTypeId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getContextReceiverTypeIdList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.contextReceiverTypeIdMemoizedSerializedSize = var2;
            var2 = var1;
            if ((this.bitField0_ & 128) == 128) {
               var2 = var1 + CodedOutputStream.computeMessageSize(30, this.typeTable_);
            }

            var1 = 0;

            for(var3 = var4; var3 < this.versionRequirement_.size(); ++var3) {
               var1 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.versionRequirement_.get(var3));
            }

            var2 = var2 + var1 + this.getVersionRequirementList().size() * 2;
            var1 = var2;
            if ((this.bitField0_ & 256) == 256) {
               var1 = var2 + CodedOutputStream.computeMessageSize(32, this.contract_);
            }

            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public TypeParameter getTypeParameter(int var1) {
         return (TypeParameter)this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public TypeTable getTypeTable() {
         return this.typeTable_;
      }

      public ValueParameter getValueParameter(int var1) {
         return (ValueParameter)this.valueParameter_.get(var1);
      }

      public int getValueParameterCount() {
         return this.valueParameter_.size();
      }

      public List<ValueParameter> getValueParameterList() {
         return this.valueParameter_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasContract() {
         boolean var1;
         if ((this.bitField0_ & 256) == 256) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasOldFlags() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverType() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverTypeId() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnType() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnTypeId() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeTable() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
               if (!this.getTypeParameter(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               for(var1 = 0; var1 < this.getContextReceiverTypeCount(); ++var1) {
                  if (!this.getContextReceiverType(var1).isInitialized()) {
                     this.memoizedIsInitialized = 0;
                     return false;
                  }
               }

               for(var1 = 0; var1 < this.getValueParameterCount(); ++var1) {
                  if (!this.getValueParameter(var1).isInitialized()) {
                     this.memoizedIsInitialized = 0;
                     return false;
                  }
               }

               if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else if (this.hasContract() && !this.getContract().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else if (!this.extensionsAreInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var4 = this.newExtensionWriter();
         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(1, this.oldFlags_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(3, this.returnType_);
         }

         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
            var1.writeMessage(4, (MessageLite)this.typeParameter_.get(var2));
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeMessage(5, this.receiverType_);
         }

         for(var2 = 0; var2 < this.valueParameter_.size(); ++var2) {
            var1.writeMessage(6, (MessageLite)this.valueParameter_.get(var2));
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(7, this.returnTypeId_);
         }

         if ((this.bitField0_ & 64) == 64) {
            var1.writeInt32(8, this.receiverTypeId_);
         }

         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(9, this.flags_);
         }

         for(var2 = 0; var2 < this.contextReceiverType_.size(); ++var2) {
            var1.writeMessage(10, (MessageLite)this.contextReceiverType_.get(var2));
         }

         if (this.getContextReceiverTypeIdList().size() > 0) {
            var1.writeRawVarint32(90);
            var1.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
         }

         for(var2 = 0; var2 < this.contextReceiverTypeId_.size(); ++var2) {
            var1.writeInt32NoTag((Integer)this.contextReceiverTypeId_.get(var2));
         }

         var2 = var3;
         if ((this.bitField0_ & 128) == 128) {
            var1.writeMessage(30, this.typeTable_);
            var2 = var3;
         }

         while(var2 < this.versionRequirement_.size()) {
            var1.writeInt32(31, (Integer)this.versionRequirement_.get(var2));
            ++var2;
         }

         if ((this.bitField0_ & 256) == 256) {
            var1.writeMessage(32, this.contract_);
         }

         var4.writeUntil(19000, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Function, Builder> implements ProtoBuf$FunctionOrBuilder {
         private int bitField0_;
         private List<Integer> contextReceiverTypeId_ = Collections.emptyList();
         private List<Type> contextReceiverType_ = Collections.emptyList();
         private Contract contract_ = ProtoBuf.Contract.getDefaultInstance();
         private int flags_ = 6;
         private int name_;
         private int oldFlags_ = 6;
         private int receiverTypeId_;
         private Type receiverType_ = ProtoBuf.Type.getDefaultInstance();
         private int returnTypeId_;
         private Type returnType_ = ProtoBuf.Type.getDefaultInstance();
         private List<TypeParameter> typeParameter_ = Collections.emptyList();
         private TypeTable typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         private List<ValueParameter> valueParameter_ = Collections.emptyList();
         private List<Integer> versionRequirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureContextReceiverTypeIdIsMutable() {
            if ((this.bitField0_ & 512) != 512) {
               this.contextReceiverTypeId_ = new ArrayList(this.contextReceiverTypeId_);
               this.bitField0_ |= 512;
            }

         }

         private void ensureContextReceiverTypeIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
               this.contextReceiverType_ = new ArrayList(this.contextReceiverType_);
               this.bitField0_ |= 256;
            }

         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.typeParameter_ = new ArrayList(this.typeParameter_);
               this.bitField0_ |= 32;
            }

         }

         private void ensureValueParameterIsMutable() {
            if ((this.bitField0_ & 1024) != 1024) {
               this.valueParameter_ = new ArrayList(this.valueParameter_);
               this.bitField0_ |= 1024;
            }

         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 4096) != 4096) {
               this.versionRequirement_ = new ArrayList(this.versionRequirement_);
               this.bitField0_ |= 4096;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Function build() {
            Function var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Function buildPartial() {
            Function var4 = new Function(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.flags_ = this.flags_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.oldFlags_ = this.oldFlags_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.name_ = this.name_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.returnType_ = this.returnType_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 16;
            }

            var4.returnTypeId_ = this.returnTypeId_;
            if ((this.bitField0_ & 32) == 32) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -33;
            }

            var4.typeParameter_ = this.typeParameter_;
            var2 = var1;
            if ((var3 & 64) == 64) {
               var2 = var1 | 32;
            }

            var4.receiverType_ = this.receiverType_;
            var1 = var2;
            if ((var3 & 128) == 128) {
               var1 = var2 | 64;
            }

            var4.receiverTypeId_ = this.receiverTypeId_;
            if ((this.bitField0_ & 256) == 256) {
               this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
               this.bitField0_ &= -257;
            }

            var4.contextReceiverType_ = this.contextReceiverType_;
            if ((this.bitField0_ & 512) == 512) {
               this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
               this.bitField0_ &= -513;
            }

            var4.contextReceiverTypeId_ = this.contextReceiverTypeId_;
            if ((this.bitField0_ & 1024) == 1024) {
               this.valueParameter_ = Collections.unmodifiableList(this.valueParameter_);
               this.bitField0_ &= -1025;
            }

            var4.valueParameter_ = this.valueParameter_;
            var2 = var1;
            if ((var3 & 2048) == 2048) {
               var2 = var1 | 128;
            }

            var4.typeTable_ = this.typeTable_;
            if ((this.bitField0_ & 4096) == 4096) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -4097;
            }

            var4.versionRequirement_ = this.versionRequirement_;
            var1 = var2;
            if ((var3 & 8192) == 8192) {
               var1 = var2 | 256;
            }

            var4.contract_ = this.contract_;
            var4.bitField0_ = var1;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Type getContextReceiverType(int var1) {
            return (Type)this.contextReceiverType_.get(var1);
         }

         public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
         }

         public Contract getContract() {
            return this.contract_;
         }

         public Function getDefaultInstanceForType() {
            return ProtoBuf.Function.getDefaultInstance();
         }

         public Type getReceiverType() {
            return this.receiverType_;
         }

         public Type getReturnType() {
            return this.returnType_;
         }

         public TypeParameter getTypeParameter(int var1) {
            return (TypeParameter)this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public TypeTable getTypeTable() {
            return this.typeTable_;
         }

         public ValueParameter getValueParameter(int var1) {
            return (ValueParameter)this.valueParameter_.get(var1);
         }

         public int getValueParameterCount() {
            return this.valueParameter_.size();
         }

         public boolean hasContract() {
            boolean var1;
            if ((this.bitField0_ & 8192) == 8192) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReceiverType() {
            boolean var1;
            if ((this.bitField0_ & 64) == 64) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReturnType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasTypeTable() {
            boolean var1;
            if ((this.bitField0_ & 2048) == 2048) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
               return false;
            } else {
               int var1;
               for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
                  return false;
               } else {
                  for(var1 = 0; var1 < this.getContextReceiverTypeCount(); ++var1) {
                     if (!this.getContextReceiverType(var1).isInitialized()) {
                        return false;
                     }
                  }

                  for(var1 = 0; var1 < this.getValueParameterCount(); ++var1) {
                     if (!this.getValueParameter(var1).isInitialized()) {
                        return false;
                     }
                  }

                  if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
                     return false;
                  } else if (this.hasContract() && !this.getContract().isInitialized()) {
                     return false;
                  } else if (!this.extensionsAreInitialized()) {
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }

         public Builder mergeContract(Contract var1) {
            if ((this.bitField0_ & 8192) == 8192 && this.contract_ != ProtoBuf.Contract.getDefaultInstance()) {
               this.contract_ = ProtoBuf.Contract.newBuilder(this.contract_).mergeFrom(var1).buildPartial();
            } else {
               this.contract_ = var1;
            }

            this.bitField0_ |= 8192;
            return this;
         }

         public Builder mergeFrom(Function var1) {
            if (var1 == ProtoBuf.Function.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasOldFlags()) {
                  this.setOldFlags(var1.getOldFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasReturnType()) {
                  this.mergeReturnType(var1.getReturnType());
               }

               if (var1.hasReturnTypeId()) {
                  this.setReturnTypeId(var1.getReturnTypeId());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (var1.hasReceiverType()) {
                  this.mergeReceiverType(var1.getReceiverType());
               }

               if (var1.hasReceiverTypeId()) {
                  this.setReceiverTypeId(var1.getReceiverTypeId());
               }

               if (!var1.contextReceiverType_.isEmpty()) {
                  if (this.contextReceiverType_.isEmpty()) {
                     this.contextReceiverType_ = var1.contextReceiverType_;
                     this.bitField0_ &= -257;
                  } else {
                     this.ensureContextReceiverTypeIsMutable();
                     this.contextReceiverType_.addAll(var1.contextReceiverType_);
                  }
               }

               if (!var1.contextReceiverTypeId_.isEmpty()) {
                  if (this.contextReceiverTypeId_.isEmpty()) {
                     this.contextReceiverTypeId_ = var1.contextReceiverTypeId_;
                     this.bitField0_ &= -513;
                  } else {
                     this.ensureContextReceiverTypeIdIsMutable();
                     this.contextReceiverTypeId_.addAll(var1.contextReceiverTypeId_);
                  }
               }

               if (!var1.valueParameter_.isEmpty()) {
                  if (this.valueParameter_.isEmpty()) {
                     this.valueParameter_ = var1.valueParameter_;
                     this.bitField0_ &= -1025;
                  } else {
                     this.ensureValueParameterIsMutable();
                     this.valueParameter_.addAll(var1.valueParameter_);
                  }
               }

               if (var1.hasTypeTable()) {
                  this.mergeTypeTable(var1.getTypeTable());
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -4097;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               if (var1.hasContract()) {
                  this.mergeContract(var1.getContract());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Function var14;
            label101: {
               InvalidProtocolBufferException var13;
               Function var15;
               try {
                  var14 = (Function)ProtoBuf.Function.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Function)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder mergeReceiverType(Type var1) {
            if ((this.bitField0_ & 64) == 64 && this.receiverType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.receiverType_ = ProtoBuf.Type.newBuilder(this.receiverType_).mergeFrom(var1).buildPartial();
            } else {
               this.receiverType_ = var1;
            }

            this.bitField0_ |= 64;
            return this;
         }

         public Builder mergeReturnType(Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.returnType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.returnType_ = ProtoBuf.Type.newBuilder(this.returnType_).mergeFrom(var1).buildPartial();
            } else {
               this.returnType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder mergeTypeTable(TypeTable var1) {
            if ((this.bitField0_ & 2048) == 2048 && this.typeTable_ != ProtoBuf.TypeTable.getDefaultInstance()) {
               this.typeTable_ = ProtoBuf.TypeTable.newBuilder(this.typeTable_).mergeFrom(var1).buildPartial();
            } else {
               this.typeTable_ = var1;
            }

            this.bitField0_ |= 2048;
            return this;
         }

         public Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public Builder setName(int var1) {
            this.bitField0_ |= 4;
            this.name_ = var1;
            return this;
         }

         public Builder setOldFlags(int var1) {
            this.bitField0_ |= 2;
            this.oldFlags_ = var1;
            return this;
         }

         public Builder setReceiverTypeId(int var1) {
            this.bitField0_ |= 128;
            this.receiverTypeId_ = var1;
            return this;
         }

         public Builder setReturnTypeId(int var1) {
            this.bitField0_ |= 16;
            this.returnTypeId_ = var1;
            return this;
         }
      }
   }

   public static enum MemberKind implements Internal.EnumLite {
      private static final MemberKind[] $VALUES;
      DECLARATION,
      DELEGATION,
      FAKE_OVERRIDE,
      SYNTHESIZED;

      private static Internal.EnumLiteMap<MemberKind> internalValueMap;
      private final int value;

      static {
         MemberKind var0 = new MemberKind("DECLARATION", 0, 0, 0);
         DECLARATION = var0;
         MemberKind var3 = new MemberKind("FAKE_OVERRIDE", 1, 1, 1);
         FAKE_OVERRIDE = var3;
         MemberKind var2 = new MemberKind("DELEGATION", 2, 2, 2);
         DELEGATION = var2;
         MemberKind var1 = new MemberKind("SYNTHESIZED", 3, 3, 3);
         SYNTHESIZED = var1;
         $VALUES = new MemberKind[]{var0, var3, var2, var1};
         internalValueMap = new Internal.EnumLiteMap<MemberKind>() {
            public MemberKind findValueByNumber(int var1) {
               return ProtoBuf.MemberKind.valueOf(var1);
            }
         };
      }

      private MemberKind(int var3, int var4) {
         this.value = var4;
      }

      public static MemberKind valueOf(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  return var0 != 3 ? null : SYNTHESIZED;
               } else {
                  return DELEGATION;
               }
            } else {
               return FAKE_OVERRIDE;
            }
         } else {
            return DECLARATION;
         }
      }

      public final int getNumber() {
         return this.value;
      }
   }

   public static enum Modality implements Internal.EnumLite {
      private static final Modality[] $VALUES;
      ABSTRACT,
      FINAL,
      OPEN,
      SEALED;

      private static Internal.EnumLiteMap<Modality> internalValueMap;
      private final int value;

      static {
         Modality var2 = new Modality("FINAL", 0, 0, 0);
         FINAL = var2;
         Modality var0 = new Modality("OPEN", 1, 1, 1);
         OPEN = var0;
         Modality var1 = new Modality("ABSTRACT", 2, 2, 2);
         ABSTRACT = var1;
         Modality var3 = new Modality("SEALED", 3, 3, 3);
         SEALED = var3;
         $VALUES = new Modality[]{var2, var0, var1, var3};
         internalValueMap = new Internal.EnumLiteMap<Modality>() {
            public Modality findValueByNumber(int var1) {
               return ProtoBuf.Modality.valueOf(var1);
            }
         };
      }

      private Modality(int var3, int var4) {
         this.value = var4;
      }

      public static Modality valueOf(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  return var0 != 3 ? null : SEALED;
               } else {
                  return ABSTRACT;
               }
            } else {
               return OPEN;
            }
         } else {
            return FINAL;
         }
      }

      public final int getNumber() {
         return this.value;
      }
   }

   public static final class Package extends GeneratedMessageLite.ExtendableMessage<Package> implements ProtoBuf$PackageOrBuilder {
      public static Parser<Package> PARSER = new AbstractParser<Package>() {
         public Package parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Package(var1, var2);
         }
      };
      private static final Package defaultInstance;
      private int bitField0_;
      private List<Function> function_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private List<Property> property_;
      private List<TypeAlias> typeAlias_;
      private TypeTable typeTable_;
      private final ByteString unknownFields;
      private VersionRequirementTable versionRequirementTable_;

      static {
         Package var0 = new Package(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Package(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Package(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Package(GeneratedMessageLite.ExtendableBuilder<Package, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Package(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private Package(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Package getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.function_ = Collections.emptyList();
         this.property_ = Collections.emptyList();
         this.typeAlias_ = Collections.emptyList();
         this.typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Package.Builder.create();
      }

      public static Builder newBuilder(Package var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static Package parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (Package)PARSER.parseFrom(var0, var1);
      }

      public Package getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Function getFunction(int var1) {
         return (Function)this.function_.get(var1);
      }

      public int getFunctionCount() {
         return this.function_.size();
      }

      public List<Function> getFunctionList() {
         return this.function_;
      }

      public Parser<Package> getParserForType() {
         return PARSER;
      }

      public Property getProperty(int var1) {
         return (Property)this.property_.get(var1);
      }

      public int getPropertyCount() {
         return this.property_.size();
      }

      public List<Property> getPropertyList() {
         return this.property_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            byte var5 = 0;
            var1 = 0;

            int var2;
            for(var2 = 0; var1 < this.function_.size(); ++var1) {
               var2 += CodedOutputStream.computeMessageSize(3, (MessageLite)this.function_.get(var1));
            }

            int var3 = 0;

            while(true) {
               int var4 = var5;
               var1 = var2;
               if (var3 >= this.property_.size()) {
                  while(var4 < this.typeAlias_.size()) {
                     var1 += CodedOutputStream.computeMessageSize(5, (MessageLite)this.typeAlias_.get(var4));
                     ++var4;
                  }

                  var2 = var1;
                  if ((this.bitField0_ & 1) == 1) {
                     var2 = var1 + CodedOutputStream.computeMessageSize(30, this.typeTable_);
                  }

                  var1 = var2;
                  if ((this.bitField0_ & 2) == 2) {
                     var1 = var2 + CodedOutputStream.computeMessageSize(32, this.versionRequirementTable_);
                  }

                  var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
                  this.memoizedSerializedSize = var1;
                  return var1;
               }

               var2 += CodedOutputStream.computeMessageSize(4, (MessageLite)this.property_.get(var3));
               ++var3;
            }
         }
      }

      public TypeAlias getTypeAlias(int var1) {
         return (TypeAlias)this.typeAlias_.get(var1);
      }

      public int getTypeAliasCount() {
         return this.typeAlias_.size();
      }

      public List<TypeAlias> getTypeAliasList() {
         return this.typeAlias_;
      }

      public TypeTable getTypeTable() {
         return this.typeTable_;
      }

      public VersionRequirementTable getVersionRequirementTable() {
         return this.versionRequirementTable_;
      }

      public boolean hasTypeTable() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasVersionRequirementTable() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getFunctionCount(); ++var1) {
               if (!this.getFunction(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getPropertyCount(); ++var1) {
               if (!this.getProperty(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getTypeAliasCount(); ++var1) {
               if (!this.getTypeAlias(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var5 = this.newExtensionWriter();
         byte var4 = 0;

         int var2;
         for(var2 = 0; var2 < this.function_.size(); ++var2) {
            var1.writeMessage(3, (MessageLite)this.function_.get(var2));
         }

         var2 = 0;

         while(true) {
            int var3 = var4;
            if (var2 >= this.property_.size()) {
               while(var3 < this.typeAlias_.size()) {
                  var1.writeMessage(5, (MessageLite)this.typeAlias_.get(var3));
                  ++var3;
               }

               if ((this.bitField0_ & 1) == 1) {
                  var1.writeMessage(30, this.typeTable_);
               }

               if ((this.bitField0_ & 2) == 2) {
                  var1.writeMessage(32, this.versionRequirementTable_);
               }

               var5.writeUntil(200, var1);
               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(4, (MessageLite)this.property_.get(var2));
            ++var2;
         }
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Package, Builder> implements ProtoBuf$PackageOrBuilder {
         private int bitField0_;
         private List<Function> function_ = Collections.emptyList();
         private List<Property> property_ = Collections.emptyList();
         private List<TypeAlias> typeAlias_ = Collections.emptyList();
         private TypeTable typeTable_ = ProtoBuf.TypeTable.getDefaultInstance();
         private VersionRequirementTable versionRequirementTable_ = ProtoBuf.VersionRequirementTable.getDefaultInstance();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureFunctionIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.function_ = new ArrayList(this.function_);
               this.bitField0_ |= 1;
            }

         }

         private void ensurePropertyIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.property_ = new ArrayList(this.property_);
               this.bitField0_ |= 2;
            }

         }

         private void ensureTypeAliasIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
               this.typeAlias_ = new ArrayList(this.typeAlias_);
               this.bitField0_ |= 4;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Package build() {
            Package var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Package buildPartial() {
            Package var4 = new Package(this);
            int var3 = this.bitField0_;
            byte var1 = 1;
            if ((var3 & 1) == 1) {
               this.function_ = Collections.unmodifiableList(this.function_);
               this.bitField0_ &= -2;
            }

            var4.function_ = this.function_;
            if ((this.bitField0_ & 2) == 2) {
               this.property_ = Collections.unmodifiableList(this.property_);
               this.bitField0_ &= -3;
            }

            var4.property_ = this.property_;
            if ((this.bitField0_ & 4) == 4) {
               this.typeAlias_ = Collections.unmodifiableList(this.typeAlias_);
               this.bitField0_ &= -5;
            }

            var4.typeAlias_ = this.typeAlias_;
            if ((var3 & 8) != 8) {
               var1 = 0;
            }

            var4.typeTable_ = this.typeTable_;
            int var2 = var1;
            if ((var3 & 16) == 16) {
               var2 = var1 | 2;
            }

            var4.versionRequirementTable_ = this.versionRequirementTable_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Package getDefaultInstanceForType() {
            return ProtoBuf.Package.getDefaultInstance();
         }

         public Function getFunction(int var1) {
            return (Function)this.function_.get(var1);
         }

         public int getFunctionCount() {
            return this.function_.size();
         }

         public Property getProperty(int var1) {
            return (Property)this.property_.get(var1);
         }

         public int getPropertyCount() {
            return this.property_.size();
         }

         public TypeAlias getTypeAlias(int var1) {
            return (TypeAlias)this.typeAlias_.get(var1);
         }

         public int getTypeAliasCount() {
            return this.typeAlias_.size();
         }

         public TypeTable getTypeTable() {
            return this.typeTable_;
         }

         public boolean hasTypeTable() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            int var1;
            for(var1 = 0; var1 < this.getFunctionCount(); ++var1) {
               if (!this.getFunction(var1).isInitialized()) {
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getPropertyCount(); ++var1) {
               if (!this.getProperty(var1).isInitialized()) {
                  return false;
               }
            }

            for(var1 = 0; var1 < this.getTypeAliasCount(); ++var1) {
               if (!this.getTypeAlias(var1).isInitialized()) {
                  return false;
               }
            }

            if (this.hasTypeTable() && !this.getTypeTable().isInitialized()) {
               return false;
            } else if (!this.extensionsAreInitialized()) {
               return false;
            } else {
               return true;
            }
         }

         public Builder mergeFrom(Package var1) {
            if (var1 == ProtoBuf.Package.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.function_.isEmpty()) {
                  if (this.function_.isEmpty()) {
                     this.function_ = var1.function_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureFunctionIsMutable();
                     this.function_.addAll(var1.function_);
                  }
               }

               if (!var1.property_.isEmpty()) {
                  if (this.property_.isEmpty()) {
                     this.property_ = var1.property_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensurePropertyIsMutable();
                     this.property_.addAll(var1.property_);
                  }
               }

               if (!var1.typeAlias_.isEmpty()) {
                  if (this.typeAlias_.isEmpty()) {
                     this.typeAlias_ = var1.typeAlias_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureTypeAliasIsMutable();
                     this.typeAlias_.addAll(var1.typeAlias_);
                  }
               }

               if (var1.hasTypeTable()) {
                  this.mergeTypeTable(var1.getTypeTable());
               }

               if (var1.hasVersionRequirementTable()) {
                  this.mergeVersionRequirementTable(var1.getVersionRequirementTable());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Throwable var3 = null;

            Package var13;
            label107: {
               label102: {
                  InvalidProtocolBufferException var14;
                  Package var15;
                  try {
                     try {
                        var13 = (Package)ProtoBuf.Package.PARSER.parsePartialFrom(var1, var2);
                        break label107;
                     } catch (InvalidProtocolBufferException var11) {
                        var14 = var11;
                        var15 = (Package)var11.getUnfinishedMessage();
                     }
                  } catch (Throwable var12) {
                     var13 = var3;
                     var3 = var12;
                     break label102;
                  }

                  label97:
                  try {
                     throw var14;
                  } catch (Throwable var10) {
                     var3 = var10;
                     var13 = var15;
                     break label97;
                  }
               }

               if (var13 != null) {
                  this.mergeFrom(var13);
               }

               throw var3;
            }

            if (var13 != null) {
               this.mergeFrom(var13);
            }

            return this;
         }

         public Builder mergeTypeTable(TypeTable var1) {
            if ((this.bitField0_ & 8) == 8 && this.typeTable_ != ProtoBuf.TypeTable.getDefaultInstance()) {
               this.typeTable_ = ProtoBuf.TypeTable.newBuilder(this.typeTable_).mergeFrom(var1).buildPartial();
            } else {
               this.typeTable_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder mergeVersionRequirementTable(VersionRequirementTable var1) {
            if ((this.bitField0_ & 16) == 16 && this.versionRequirementTable_ != ProtoBuf.VersionRequirementTable.getDefaultInstance()) {
               this.versionRequirementTable_ = ProtoBuf.VersionRequirementTable.newBuilder(this.versionRequirementTable_).mergeFrom(var1).buildPartial();
            } else {
               this.versionRequirementTable_ = var1;
            }

            this.bitField0_ |= 16;
            return this;
         }
      }
   }

   public static final class PackageFragment extends GeneratedMessageLite.ExtendableMessage<PackageFragment> implements ProtoBuf$PackageFragmentOrBuilder {
      public static Parser<PackageFragment> PARSER = new AbstractParser<PackageFragment>() {
         public PackageFragment parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new PackageFragment(var1, var2);
         }
      };
      private static final PackageFragment defaultInstance;
      private int bitField0_;
      private List<Class> class__;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private Package package_;
      private QualifiedNameTable qualifiedNames_;
      private StringTable strings_;
      private final ByteString unknownFields;

      static {
         PackageFragment var0 = new PackageFragment(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private PackageFragment(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      PackageFragment(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private PackageFragment(GeneratedMessageLite.ExtendableBuilder<PackageFragment, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      PackageFragment(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private PackageFragment(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static PackageFragment getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.strings_ = ProtoBuf.StringTable.getDefaultInstance();
         this.qualifiedNames_ = ProtoBuf.QualifiedNameTable.getDefaultInstance();
         this.package_ = ProtoBuf.Package.getDefaultInstance();
         this.class__ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.PackageFragment.Builder.create();
      }

      public static Builder newBuilder(PackageFragment var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static PackageFragment parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (PackageFragment)PARSER.parseFrom(var0, var1);
      }

      public Class getClass_(int var1) {
         return (Class)this.class__.get(var1);
      }

      public int getClass_Count() {
         return this.class__.size();
      }

      public List<Class> getClass_List() {
         return this.class__;
      }

      public PackageFragment getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Package getPackage() {
         return this.package_;
      }

      public Parser<PackageFragment> getParserForType() {
         return PARSER;
      }

      public QualifiedNameTable getQualifiedNames() {
         return this.qualifiedNames_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeMessageSize(1, this.strings_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeMessageSize(2, this.qualifiedNames_);
            }

            var2 = var1;
            int var3 = var4;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.package_);
               var3 = var4;
            }

            while(var3 < this.class__.size()) {
               var2 += CodedOutputStream.computeMessageSize(4, (MessageLite)this.class__.get(var3));
               ++var3;
            }

            var1 = var2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public StringTable getStrings() {
         return this.strings_;
      }

      public boolean hasPackage() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasQualifiedNames() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasStrings() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (this.hasQualifiedNames() && !this.getQualifiedNames().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasPackage() && !this.getPackage().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getClass_Count(); ++var1) {
               if (!this.getClass_(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var3 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeMessage(1, this.strings_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeMessage(2, this.qualifiedNames_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(3, this.package_);
         }

         for(int var2 = 0; var2 < this.class__.size(); ++var2) {
            var1.writeMessage(4, (MessageLite)this.class__.get(var2));
         }

         var3.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<PackageFragment, Builder> implements ProtoBuf$PackageFragmentOrBuilder {
         private int bitField0_;
         private List<Class> class__ = Collections.emptyList();
         private Package package_ = ProtoBuf.Package.getDefaultInstance();
         private QualifiedNameTable qualifiedNames_ = ProtoBuf.QualifiedNameTable.getDefaultInstance();
         private StringTable strings_ = ProtoBuf.StringTable.getDefaultInstance();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureClass_IsMutable() {
            if ((this.bitField0_ & 8) != 8) {
               this.class__ = new ArrayList(this.class__);
               this.bitField0_ |= 8;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public PackageFragment build() {
            PackageFragment var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public PackageFragment buildPartial() {
            PackageFragment var4 = new PackageFragment(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.strings_ = this.strings_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.qualifiedNames_ = this.qualifiedNames_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.package_ = this.package_;
            if ((this.bitField0_ & 8) == 8) {
               this.class__ = Collections.unmodifiableList(this.class__);
               this.bitField0_ &= -9;
            }

            var4.class__ = this.class__;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Class getClass_(int var1) {
            return (Class)this.class__.get(var1);
         }

         public int getClass_Count() {
            return this.class__.size();
         }

         public PackageFragment getDefaultInstanceForType() {
            return ProtoBuf.PackageFragment.getDefaultInstance();
         }

         public Package getPackage() {
            return this.package_;
         }

         public QualifiedNameTable getQualifiedNames() {
            return this.qualifiedNames_;
         }

         public boolean hasPackage() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasQualifiedNames() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (this.hasQualifiedNames() && !this.getQualifiedNames().isInitialized()) {
               return false;
            } else if (this.hasPackage() && !this.getPackage().isInitialized()) {
               return false;
            } else {
               for(int var1 = 0; var1 < this.getClass_Count(); ++var1) {
                  if (!this.getClass_(var1).isInitialized()) {
                     return false;
                  }
               }

               if (!this.extensionsAreInitialized()) {
                  return false;
               } else {
                  return true;
               }
            }
         }

         public Builder mergeFrom(PackageFragment var1) {
            if (var1 == ProtoBuf.PackageFragment.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasStrings()) {
                  this.mergeStrings(var1.getStrings());
               }

               if (var1.hasQualifiedNames()) {
                  this.mergeQualifiedNames(var1.getQualifiedNames());
               }

               if (var1.hasPackage()) {
                  this.mergePackage(var1.getPackage());
               }

               if (!var1.class__.isEmpty()) {
                  if (this.class__.isEmpty()) {
                     this.class__ = var1.class__;
                     this.bitField0_ &= -9;
                  } else {
                     this.ensureClass_IsMutable();
                     this.class__.addAll(var1.class__);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            PackageFragment var14;
            label101: {
               InvalidProtocolBufferException var13;
               PackageFragment var15;
               try {
                  var14 = (PackageFragment)ProtoBuf.PackageFragment.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (PackageFragment)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder mergePackage(Package var1) {
            if ((this.bitField0_ & 4) == 4 && this.package_ != ProtoBuf.Package.getDefaultInstance()) {
               this.package_ = ProtoBuf.Package.newBuilder(this.package_).mergeFrom(var1).buildPartial();
            } else {
               this.package_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public Builder mergeQualifiedNames(QualifiedNameTable var1) {
            if ((this.bitField0_ & 2) == 2 && this.qualifiedNames_ != ProtoBuf.QualifiedNameTable.getDefaultInstance()) {
               this.qualifiedNames_ = ProtoBuf.QualifiedNameTable.newBuilder(this.qualifiedNames_).mergeFrom(var1).buildPartial();
            } else {
               this.qualifiedNames_ = var1;
            }

            this.bitField0_ |= 2;
            return this;
         }

         public Builder mergeStrings(StringTable var1) {
            if ((this.bitField0_ & 1) == 1 && this.strings_ != ProtoBuf.StringTable.getDefaultInstance()) {
               this.strings_ = ProtoBuf.StringTable.newBuilder(this.strings_).mergeFrom(var1).buildPartial();
            } else {
               this.strings_ = var1;
            }

            this.bitField0_ |= 1;
            return this;
         }
      }
   }

   public static final class Property extends GeneratedMessageLite.ExtendableMessage<Property> implements ProtoBuf$PropertyOrBuilder {
      public static Parser<Property> PARSER = new AbstractParser<Property>() {
         public Property parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Property(var1, var2);
         }
      };
      private static final Property defaultInstance;
      private int bitField0_;
      private int contextReceiverTypeIdMemoizedSerializedSize;
      private List<Integer> contextReceiverTypeId_;
      private List<Type> contextReceiverType_;
      private int flags_;
      private int getterFlags_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private int oldFlags_;
      private int receiverTypeId_;
      private Type receiverType_;
      private int returnTypeId_;
      private Type returnType_;
      private int setterFlags_;
      private ValueParameter setterValueParameter_;
      private List<TypeParameter> typeParameter_;
      private final ByteString unknownFields;
      private List<Integer> versionRequirement_;

      static {
         Property var0 = new Property(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Property(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Property(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Property(GeneratedMessageLite.ExtendableBuilder<Property, ?> var1) {
         super(var1);
         this.contextReceiverTypeIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Property(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private Property(boolean var1) {
         this.contextReceiverTypeIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Property getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 518;
         this.oldFlags_ = 2054;
         this.name_ = 0;
         this.returnType_ = ProtoBuf.Type.getDefaultInstance();
         this.returnTypeId_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.receiverType_ = ProtoBuf.Type.getDefaultInstance();
         this.receiverTypeId_ = 0;
         this.contextReceiverType_ = Collections.emptyList();
         this.contextReceiverTypeId_ = Collections.emptyList();
         this.setterValueParameter_ = ProtoBuf.ValueParameter.getDefaultInstance();
         this.getterFlags_ = 0;
         this.setterFlags_ = 0;
         this.versionRequirement_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.Property.Builder.create();
      }

      public static Builder newBuilder(Property var0) {
         return newBuilder().mergeFrom(var0);
      }

      public Type getContextReceiverType(int var1) {
         return (Type)this.contextReceiverType_.get(var1);
      }

      public int getContextReceiverTypeCount() {
         return this.contextReceiverType_.size();
      }

      public List<Integer> getContextReceiverTypeIdList() {
         return this.contextReceiverTypeId_;
      }

      public List<Type> getContextReceiverTypeList() {
         return this.contextReceiverType_;
      }

      public Property getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getGetterFlags() {
         return this.getterFlags_;
      }

      public int getName() {
         return this.name_;
      }

      public int getOldFlags() {
         return this.oldFlags_;
      }

      public Parser<Property> getParserForType() {
         return PARSER;
      }

      public Type getReceiverType() {
         return this.receiverType_;
      }

      public int getReceiverTypeId() {
         return this.receiverTypeId_;
      }

      public Type getReturnType() {
         return this.returnType_;
      }

      public int getReturnTypeId() {
         return this.returnTypeId_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            if ((var1 & 2) == 2) {
               var1 = CodedOutputStream.computeInt32Size(1, this.oldFlags_) + 0;
            } else {
               var1 = 0;
            }

            int var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeMessageSize(3, this.returnType_);
            }

            for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(4, (MessageLite)this.typeParameter_.get(var2));
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeMessageSize(5, this.receiverType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 128) == 128) {
               var1 = var2 + CodedOutputStream.computeMessageSize(6, this.setterValueParameter_);
            }

            int var3 = var1;
            if ((this.bitField0_ & 256) == 256) {
               var3 = var1 + CodedOutputStream.computeInt32Size(7, this.getterFlags_);
            }

            var2 = var3;
            if ((this.bitField0_ & 512) == 512) {
               var2 = var3 + CodedOutputStream.computeInt32Size(8, this.setterFlags_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeInt32Size(9, this.returnTypeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 64) == 64) {
               var2 = var1 + CodedOutputStream.computeInt32Size(10, this.receiverTypeId_);
            }

            var1 = var2;
            if ((this.bitField0_ & 1) == 1) {
               var1 = var2 + CodedOutputStream.computeInt32Size(11, this.flags_);
            }

            for(var2 = 0; var2 < this.contextReceiverType_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(12, (MessageLite)this.contextReceiverType_.get(var2));
            }

            var3 = 0;

            for(var2 = 0; var3 < this.contextReceiverTypeId_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.contextReceiverTypeId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getContextReceiverTypeIdList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.contextReceiverTypeIdMemoizedSerializedSize = var2;
            var3 = 0;

            for(var2 = var4; var2 < this.versionRequirement_.size(); ++var2) {
               var3 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.versionRequirement_.get(var2));
            }

            var1 = var1 + var3 + this.getVersionRequirementList().size() * 2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public int getSetterFlags() {
         return this.setterFlags_;
      }

      public ValueParameter getSetterValueParameter() {
         return this.setterValueParameter_;
      }

      public TypeParameter getTypeParameter(int var1) {
         return (TypeParameter)this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasGetterFlags() {
         boolean var1;
         if ((this.bitField0_ & 256) == 256) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasOldFlags() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverType() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReceiverTypeId() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnType() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReturnTypeId() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSetterFlags() {
         boolean var1;
         if ((this.bitField0_ & 512) == 512) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSetterValueParameter() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
               if (!this.getTypeParameter(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               for(var1 = 0; var1 < this.getContextReceiverTypeCount(); ++var1) {
                  if (!this.getContextReceiverType(var1).isInitialized()) {
                     this.memoizedIsInitialized = 0;
                     return false;
                  }
               }

               if (this.hasSetterValueParameter() && !this.getSetterValueParameter().isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else if (!this.extensionsAreInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var5 = this.newExtensionWriter();
         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(1, this.oldFlags_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(3, this.returnType_);
         }

         byte var4 = 0;

         int var2;
         for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
            var1.writeMessage(4, (MessageLite)this.typeParameter_.get(var2));
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeMessage(5, this.receiverType_);
         }

         if ((this.bitField0_ & 128) == 128) {
            var1.writeMessage(6, this.setterValueParameter_);
         }

         if ((this.bitField0_ & 256) == 256) {
            var1.writeInt32(7, this.getterFlags_);
         }

         if ((this.bitField0_ & 512) == 512) {
            var1.writeInt32(8, this.setterFlags_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(9, this.returnTypeId_);
         }

         if ((this.bitField0_ & 64) == 64) {
            var1.writeInt32(10, this.receiverTypeId_);
         }

         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(11, this.flags_);
         }

         for(var2 = 0; var2 < this.contextReceiverType_.size(); ++var2) {
            var1.writeMessage(12, (MessageLite)this.contextReceiverType_.get(var2));
         }

         if (this.getContextReceiverTypeIdList().size() > 0) {
            var1.writeRawVarint32(106);
            var1.writeRawVarint32(this.contextReceiverTypeIdMemoizedSerializedSize);
         }

         int var3 = 0;

         while(true) {
            var2 = var4;
            if (var3 >= this.contextReceiverTypeId_.size()) {
               while(var2 < this.versionRequirement_.size()) {
                  var1.writeInt32(31, (Integer)this.versionRequirement_.get(var2));
                  ++var2;
               }

               var5.writeUntil(19000, var1);
               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeInt32NoTag((Integer)this.contextReceiverTypeId_.get(var3));
            ++var3;
         }
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Property, Builder> implements ProtoBuf$PropertyOrBuilder {
         private int bitField0_;
         private List<Integer> contextReceiverTypeId_ = Collections.emptyList();
         private List<Type> contextReceiverType_ = Collections.emptyList();
         private int flags_ = 518;
         private int getterFlags_;
         private int name_;
         private int oldFlags_ = 2054;
         private int receiverTypeId_;
         private Type receiverType_ = ProtoBuf.Type.getDefaultInstance();
         private int returnTypeId_;
         private Type returnType_ = ProtoBuf.Type.getDefaultInstance();
         private int setterFlags_;
         private ValueParameter setterValueParameter_ = ProtoBuf.ValueParameter.getDefaultInstance();
         private List<TypeParameter> typeParameter_ = Collections.emptyList();
         private List<Integer> versionRequirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureContextReceiverTypeIdIsMutable() {
            if ((this.bitField0_ & 512) != 512) {
               this.contextReceiverTypeId_ = new ArrayList(this.contextReceiverTypeId_);
               this.bitField0_ |= 512;
            }

         }

         private void ensureContextReceiverTypeIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
               this.contextReceiverType_ = new ArrayList(this.contextReceiverType_);
               this.bitField0_ |= 256;
            }

         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.typeParameter_ = new ArrayList(this.typeParameter_);
               this.bitField0_ |= 32;
            }

         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 8192) != 8192) {
               this.versionRequirement_ = new ArrayList(this.versionRequirement_);
               this.bitField0_ |= 8192;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Property build() {
            Property var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Property buildPartial() {
            Property var4 = new Property(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.flags_ = this.flags_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.oldFlags_ = this.oldFlags_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.name_ = this.name_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.returnType_ = this.returnType_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 16;
            }

            var4.returnTypeId_ = this.returnTypeId_;
            if ((this.bitField0_ & 32) == 32) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -33;
            }

            var4.typeParameter_ = this.typeParameter_;
            var2 = var1;
            if ((var3 & 64) == 64) {
               var2 = var1 | 32;
            }

            var4.receiverType_ = this.receiverType_;
            var1 = var2;
            if ((var3 & 128) == 128) {
               var1 = var2 | 64;
            }

            var4.receiverTypeId_ = this.receiverTypeId_;
            if ((this.bitField0_ & 256) == 256) {
               this.contextReceiverType_ = Collections.unmodifiableList(this.contextReceiverType_);
               this.bitField0_ &= -257;
            }

            var4.contextReceiverType_ = this.contextReceiverType_;
            if ((this.bitField0_ & 512) == 512) {
               this.contextReceiverTypeId_ = Collections.unmodifiableList(this.contextReceiverTypeId_);
               this.bitField0_ &= -513;
            }

            var4.contextReceiverTypeId_ = this.contextReceiverTypeId_;
            var2 = var1;
            if ((var3 & 1024) == 1024) {
               var2 = var1 | 128;
            }

            var4.setterValueParameter_ = this.setterValueParameter_;
            var1 = var2;
            if ((var3 & 2048) == 2048) {
               var1 = var2 | 256;
            }

            var4.getterFlags_ = this.getterFlags_;
            var2 = var1;
            if ((var3 & 4096) == 4096) {
               var2 = var1 | 512;
            }

            var4.setterFlags_ = this.setterFlags_;
            if ((this.bitField0_ & 8192) == 8192) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -8193;
            }

            var4.versionRequirement_ = this.versionRequirement_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Type getContextReceiverType(int var1) {
            return (Type)this.contextReceiverType_.get(var1);
         }

         public int getContextReceiverTypeCount() {
            return this.contextReceiverType_.size();
         }

         public Property getDefaultInstanceForType() {
            return ProtoBuf.Property.getDefaultInstance();
         }

         public Type getReceiverType() {
            return this.receiverType_;
         }

         public Type getReturnType() {
            return this.returnType_;
         }

         public ValueParameter getSetterValueParameter() {
            return this.setterValueParameter_;
         }

         public TypeParameter getTypeParameter(int var1) {
            return (TypeParameter)this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReceiverType() {
            boolean var1;
            if ((this.bitField0_ & 64) == 64) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasReturnType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasSetterValueParameter() {
            boolean var1;
            if ((this.bitField0_ & 1024) == 1024) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else if (this.hasReturnType() && !this.getReturnType().isInitialized()) {
               return false;
            } else {
               int var1;
               for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasReceiverType() && !this.getReceiverType().isInitialized()) {
                  return false;
               } else {
                  for(var1 = 0; var1 < this.getContextReceiverTypeCount(); ++var1) {
                     if (!this.getContextReceiverType(var1).isInitialized()) {
                        return false;
                     }
                  }

                  if (this.hasSetterValueParameter() && !this.getSetterValueParameter().isInitialized()) {
                     return false;
                  } else if (!this.extensionsAreInitialized()) {
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }

         public Builder mergeFrom(Property var1) {
            if (var1 == ProtoBuf.Property.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasOldFlags()) {
                  this.setOldFlags(var1.getOldFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasReturnType()) {
                  this.mergeReturnType(var1.getReturnType());
               }

               if (var1.hasReturnTypeId()) {
                  this.setReturnTypeId(var1.getReturnTypeId());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (var1.hasReceiverType()) {
                  this.mergeReceiverType(var1.getReceiverType());
               }

               if (var1.hasReceiverTypeId()) {
                  this.setReceiverTypeId(var1.getReceiverTypeId());
               }

               if (!var1.contextReceiverType_.isEmpty()) {
                  if (this.contextReceiverType_.isEmpty()) {
                     this.contextReceiverType_ = var1.contextReceiverType_;
                     this.bitField0_ &= -257;
                  } else {
                     this.ensureContextReceiverTypeIsMutable();
                     this.contextReceiverType_.addAll(var1.contextReceiverType_);
                  }
               }

               if (!var1.contextReceiverTypeId_.isEmpty()) {
                  if (this.contextReceiverTypeId_.isEmpty()) {
                     this.contextReceiverTypeId_ = var1.contextReceiverTypeId_;
                     this.bitField0_ &= -513;
                  } else {
                     this.ensureContextReceiverTypeIdIsMutable();
                     this.contextReceiverTypeId_.addAll(var1.contextReceiverTypeId_);
                  }
               }

               if (var1.hasSetterValueParameter()) {
                  this.mergeSetterValueParameter(var1.getSetterValueParameter());
               }

               if (var1.hasGetterFlags()) {
                  this.setGetterFlags(var1.getGetterFlags());
               }

               if (var1.hasSetterFlags()) {
                  this.setSetterFlags(var1.getSetterFlags());
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -8193;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Property var14;
            label101: {
               InvalidProtocolBufferException var13;
               Property var15;
               try {
                  var14 = (Property)ProtoBuf.Property.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Property)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder mergeReceiverType(Type var1) {
            if ((this.bitField0_ & 64) == 64 && this.receiverType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.receiverType_ = ProtoBuf.Type.newBuilder(this.receiverType_).mergeFrom(var1).buildPartial();
            } else {
               this.receiverType_ = var1;
            }

            this.bitField0_ |= 64;
            return this;
         }

         public Builder mergeReturnType(Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.returnType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.returnType_ = ProtoBuf.Type.newBuilder(this.returnType_).mergeFrom(var1).buildPartial();
            } else {
               this.returnType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder mergeSetterValueParameter(ValueParameter var1) {
            if ((this.bitField0_ & 1024) == 1024 && this.setterValueParameter_ != ProtoBuf.ValueParameter.getDefaultInstance()) {
               this.setterValueParameter_ = ProtoBuf.ValueParameter.newBuilder(this.setterValueParameter_).mergeFrom(var1).buildPartial();
            } else {
               this.setterValueParameter_ = var1;
            }

            this.bitField0_ |= 1024;
            return this;
         }

         public Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public Builder setGetterFlags(int var1) {
            this.bitField0_ |= 2048;
            this.getterFlags_ = var1;
            return this;
         }

         public Builder setName(int var1) {
            this.bitField0_ |= 4;
            this.name_ = var1;
            return this;
         }

         public Builder setOldFlags(int var1) {
            this.bitField0_ |= 2;
            this.oldFlags_ = var1;
            return this;
         }

         public Builder setReceiverTypeId(int var1) {
            this.bitField0_ |= 128;
            this.receiverTypeId_ = var1;
            return this;
         }

         public Builder setReturnTypeId(int var1) {
            this.bitField0_ |= 16;
            this.returnTypeId_ = var1;
            return this;
         }

         public Builder setSetterFlags(int var1) {
            this.bitField0_ |= 4096;
            this.setterFlags_ = var1;
            return this;
         }
      }
   }

   public static final class QualifiedNameTable extends GeneratedMessageLite implements ProtoBuf$QualifiedNameTableOrBuilder {
      public static Parser<QualifiedNameTable> PARSER = new AbstractParser<QualifiedNameTable>() {
         public QualifiedNameTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new QualifiedNameTable(var1, var2);
         }
      };
      private static final QualifiedNameTable defaultInstance;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private List<QualifiedName> qualifiedName_;
      private final ByteString unknownFields;

      static {
         QualifiedNameTable var0 = new QualifiedNameTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private QualifiedNameTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      QualifiedNameTable(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private QualifiedNameTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      QualifiedNameTable(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private QualifiedNameTable(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static QualifiedNameTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.qualifiedName_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.QualifiedNameTable.Builder.create();
      }

      public static Builder newBuilder(QualifiedNameTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public QualifiedNameTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Parser<QualifiedNameTable> getParserForType() {
         return PARSER;
      }

      public QualifiedName getQualifiedName(int var1) {
         return (QualifiedName)this.qualifiedName_.get(var1);
      }

      public int getQualifiedNameCount() {
         return this.qualifiedName_.size();
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;

            int var2;
            for(var2 = 0; var1 < this.qualifiedName_.size(); ++var1) {
               var2 += CodedOutputStream.computeMessageSize(1, (MessageLite)this.qualifiedName_.get(var1));
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getQualifiedNameCount(); ++var1) {
               if (!this.getQualifiedName(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for(int var2 = 0; var2 < this.qualifiedName_.size(); ++var2) {
            var1.writeMessage(1, (MessageLite)this.qualifiedName_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<QualifiedNameTable, Builder> implements ProtoBuf$QualifiedNameTableOrBuilder {
         private int bitField0_;
         private List<QualifiedName> qualifiedName_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureQualifiedNameIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.qualifiedName_ = new ArrayList(this.qualifiedName_);
               this.bitField0_ |= 1;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public QualifiedNameTable build() {
            QualifiedNameTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public QualifiedNameTable buildPartial() {
            QualifiedNameTable var1 = new QualifiedNameTable(this);
            if ((this.bitField0_ & 1) == 1) {
               this.qualifiedName_ = Collections.unmodifiableList(this.qualifiedName_);
               this.bitField0_ &= -2;
            }

            var1.qualifiedName_ = this.qualifiedName_;
            return var1;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public QualifiedNameTable getDefaultInstanceForType() {
            return ProtoBuf.QualifiedNameTable.getDefaultInstance();
         }

         public QualifiedName getQualifiedName(int var1) {
            return (QualifiedName)this.qualifiedName_.get(var1);
         }

         public int getQualifiedNameCount() {
            return this.qualifiedName_.size();
         }

         public final boolean isInitialized() {
            for(int var1 = 0; var1 < this.getQualifiedNameCount(); ++var1) {
               if (!this.getQualifiedName(var1).isInitialized()) {
                  return false;
               }
            }

            return true;
         }

         public Builder mergeFrom(QualifiedNameTable var1) {
            if (var1 == ProtoBuf.QualifiedNameTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.qualifiedName_.isEmpty()) {
                  if (this.qualifiedName_.isEmpty()) {
                     this.qualifiedName_ = var1.qualifiedName_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureQualifiedNameIsMutable();
                     this.qualifiedName_.addAll(var1.qualifiedName_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            QualifiedNameTable var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (QualifiedNameTable)ProtoBuf.QualifiedNameTable.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (QualifiedNameTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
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
      }

      public static final class QualifiedName extends GeneratedMessageLite implements ProtoBuf$QualifiedNameTable$QualifiedNameOrBuilder {
         public static Parser<QualifiedName> PARSER = new AbstractParser<QualifiedName>() {
            public QualifiedName parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new QualifiedName(var1, var2);
            }
         };
         private static final QualifiedName defaultInstance;
         private int bitField0_;
         private Kind kind_;
         private byte memoizedIsInitialized;
         private int memoizedSerializedSize;
         private int parentQualifiedName_;
         private int shortName_;
         private final ByteString unknownFields;

         static {
            QualifiedName var0 = new QualifiedName(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private QualifiedName(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $FF: Couldn't be decompiled
         }

         // $FF: synthetic method
         QualifiedName(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
            this(var1, var2);
         }

         private QualifiedName(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = var1.getUnknownFields();
         }

         // $FF: synthetic method
         QualifiedName(GeneratedMessageLite.Builder var1, Object var2) {
            this(var1);
         }

         private QualifiedName(boolean var1) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
         }

         public static QualifiedName getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.parentQualifiedName_ = -1;
            this.shortName_ = 0;
            this.kind_ = ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE;
         }

         public static Builder newBuilder() {
            return ProtoBuf.QualifiedNameTable.QualifiedName.Builder.create();
         }

         public static Builder newBuilder(QualifiedName var0) {
            return newBuilder().mergeFrom(var0);
         }

         public QualifiedName getDefaultInstanceForType() {
            return defaultInstance;
         }

         public Kind getKind() {
            return this.kind_;
         }

         public int getParentQualifiedName() {
            return this.parentQualifiedName_;
         }

         public Parser<QualifiedName> getParserForType() {
            return PARSER;
         }

         public int getSerializedSize() {
            int var1 = this.memoizedSerializedSize;
            if (var1 != -1) {
               return var1;
            } else {
               int var2 = 0;
               if ((this.bitField0_ & 1) == 1) {
                  var2 = 0 + CodedOutputStream.computeInt32Size(1, this.parentQualifiedName_);
               }

               var1 = var2;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = var2 + CodedOutputStream.computeInt32Size(2, this.shortName_);
               }

               var2 = var1;
               if ((this.bitField0_ & 4) == 4) {
                  var2 = var1 + CodedOutputStream.computeEnumSize(3, this.kind_.getNumber());
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public int getShortName() {
            return this.shortName_;
         }

         public boolean hasKind() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasParentQualifiedName() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasShortName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            byte var1 = this.memoizedIsInitialized;
            if (var1 == 1) {
               return true;
            } else if (var1 == 0) {
               return false;
            } else if (!this.hasShortName()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }

         public Builder newBuilderForType() {
            return newBuilder();
         }

         public Builder toBuilder() {
            return newBuilder(this);
         }

         public void writeTo(CodedOutputStream var1) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
               var1.writeInt32(1, this.parentQualifiedName_);
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeInt32(2, this.shortName_);
            }

            if ((this.bitField0_ & 4) == 4) {
               var1.writeEnum(3, this.kind_.getNumber());
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder extends GeneratedMessageLite.Builder<QualifiedName, Builder> implements ProtoBuf$QualifiedNameTable$QualifiedNameOrBuilder {
            private int bitField0_;
            private Kind kind_;
            private int parentQualifiedName_ = -1;
            private int shortName_;

            private Builder() {
               this.kind_ = ProtoBuf.QualifiedNameTable.QualifiedName.Kind.PACKAGE;
               this.maybeForceBuilderInitialization();
            }

            private static Builder create() {
               return new Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            public QualifiedName build() {
               QualifiedName var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public QualifiedName buildPartial() {
               QualifiedName var4 = new QualifiedName(this);
               int var3 = this.bitField0_;
               int var2 = 1;
               if ((var3 & 1) != 1) {
                  var2 = 0;
               }

               var4.parentQualifiedName_ = this.parentQualifiedName_;
               int var1 = var2;
               if ((var3 & 2) == 2) {
                  var1 = var2 | 2;
               }

               var4.shortName_ = this.shortName_;
               var2 = var1;
               if ((var3 & 4) == 4) {
                  var2 = var1 | 4;
               }

               var4.kind_ = this.kind_;
               var4.bitField0_ = var2;
               return var4;
            }

            public Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public QualifiedName getDefaultInstanceForType() {
               return ProtoBuf.QualifiedNameTable.QualifiedName.getDefaultInstance();
            }

            public boolean hasShortName() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public final boolean isInitialized() {
               return this.hasShortName();
            }

            public Builder mergeFrom(QualifiedName var1) {
               if (var1 == ProtoBuf.QualifiedNameTable.QualifiedName.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasParentQualifiedName()) {
                     this.setParentQualifiedName(var1.getParentQualifiedName());
                  }

                  if (var1.hasShortName()) {
                     this.setShortName(var1.getShortName());
                  }

                  if (var1.hasKind()) {
                     this.setKind(var1.getKind());
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               QualifiedName var14;
               label101: {
                  InvalidProtocolBufferException var13;
                  QualifiedName var15;
                  try {
                     var14 = (QualifiedName)ProtoBuf.QualifiedNameTable.QualifiedName.PARSER.parsePartialFrom(var1, var2);
                     break label101;
                  } catch (InvalidProtocolBufferException var11) {
                     var13 = var11;
                     var15 = (QualifiedName)var11.getUnfinishedMessage();
                  } finally {
                     ;
                  }

                  try {
                     throw var13;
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

            public Builder setKind(Kind var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 4;
               this.kind_ = var1;
               return this;
            }

            public Builder setParentQualifiedName(int var1) {
               this.bitField0_ |= 1;
               this.parentQualifiedName_ = var1;
               return this;
            }

            public Builder setShortName(int var1) {
               this.bitField0_ |= 2;
               this.shortName_ = var1;
               return this;
            }
         }

         public static enum Kind implements Internal.EnumLite {
            private static final Kind[] $VALUES;
            CLASS,
            LOCAL,
            PACKAGE;

            private static Internal.EnumLiteMap<Kind> internalValueMap;
            private final int value;

            static {
               Kind var0 = new Kind("CLASS", 0, 0, 0);
               CLASS = var0;
               Kind var2 = new Kind("PACKAGE", 1, 1, 1);
               PACKAGE = var2;
               Kind var1 = new Kind("LOCAL", 2, 2, 2);
               LOCAL = var1;
               $VALUES = new Kind[]{var0, var2, var1};
               internalValueMap = new Internal.EnumLiteMap<Kind>() {
                  public Kind findValueByNumber(int var1) {
                     return ProtoBuf.QualifiedNameTable.QualifiedName.Kind.valueOf(var1);
                  }
               };
            }

            private Kind(int var3, int var4) {
               this.value = var4;
            }

            public static Kind valueOf(int var0) {
               if (var0 != 0) {
                  if (var0 != 1) {
                     return var0 != 2 ? null : LOCAL;
                  } else {
                     return PACKAGE;
                  }
               } else {
                  return CLASS;
               }
            }

            public final int getNumber() {
               return this.value;
            }
         }
      }
   }

   public static final class StringTable extends GeneratedMessageLite implements ProtoBuf$StringTableOrBuilder {
      public static Parser<StringTable> PARSER = new AbstractParser<StringTable>() {
         public StringTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new StringTable(var1, var2);
         }
      };
      private static final StringTable defaultInstance;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private LazyStringList string_;
      private final ByteString unknownFields;

      static {
         StringTable var0 = new StringTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private StringTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      StringTable(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private StringTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      StringTable(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private StringTable(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static StringTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.string_ = LazyStringArrayList.EMPTY;
      }

      public static Builder newBuilder() {
         return ProtoBuf.StringTable.Builder.create();
      }

      public static Builder newBuilder(StringTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public StringTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Parser<StringTable> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;

            for(var1 = 0; var2 < this.string_.size(); ++var2) {
               var1 += CodedOutputStream.computeBytesSizeNoTag(this.string_.getByteString(var2));
            }

            var1 = 0 + var1 + this.getStringList().size() * 1 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public String getString(int var1) {
         return (String)this.string_.get(var1);
      }

      public ProtocolStringList getStringList() {
         return this.string_;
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

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for(int var2 = 0; var2 < this.string_.size(); ++var2) {
            var1.writeBytes(1, this.string_.getByteString(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<StringTable, Builder> implements ProtoBuf$StringTableOrBuilder {
         private int bitField0_;
         private LazyStringList string_;

         private Builder() {
            this.string_ = LazyStringArrayList.EMPTY;
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureStringIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.string_ = new LazyStringArrayList(this.string_);
               this.bitField0_ |= 1;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public StringTable build() {
            StringTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public StringTable buildPartial() {
            StringTable var1 = new StringTable(this);
            if ((this.bitField0_ & 1) == 1) {
               this.string_ = this.string_.getUnmodifiableView();
               this.bitField0_ &= -2;
            }

            var1.string_ = this.string_;
            return var1;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public StringTable getDefaultInstanceForType() {
            return ProtoBuf.StringTable.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(StringTable var1) {
            if (var1 == ProtoBuf.StringTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.string_.isEmpty()) {
                  if (this.string_.isEmpty()) {
                     this.string_ = var1.string_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureStringIsMutable();
                     this.string_.addAll(var1.string_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            StringTable var14;
            label101: {
               InvalidProtocolBufferException var13;
               StringTable var15;
               try {
                  var14 = (StringTable)ProtoBuf.StringTable.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (StringTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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
      }
   }

   public static final class Type extends GeneratedMessageLite.ExtendableMessage<Type> implements ProtoBuf$TypeOrBuilder {
      public static Parser<Type> PARSER = new AbstractParser<Type>() {
         public Type parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Type(var1, var2);
         }
      };
      private static final Type defaultInstance;
      private int abbreviatedTypeId_;
      private Type abbreviatedType_;
      private List<Argument> argument_;
      private int bitField0_;
      private int className_;
      private int flags_;
      private int flexibleTypeCapabilitiesId_;
      private int flexibleUpperBoundId_;
      private Type flexibleUpperBound_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private boolean nullable_;
      private int outerTypeId_;
      private Type outerType_;
      private int typeAliasName_;
      private int typeParameterName_;
      private int typeParameter_;
      private final ByteString unknownFields;

      static {
         Type var0 = new Type(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private Type(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Type(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Type(GeneratedMessageLite.ExtendableBuilder<Type, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      Type(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private Type(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static Type getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.argument_ = Collections.emptyList();
         this.nullable_ = false;
         this.flexibleTypeCapabilitiesId_ = 0;
         this.flexibleUpperBound_ = getDefaultInstance();
         this.flexibleUpperBoundId_ = 0;
         this.className_ = 0;
         this.typeParameter_ = 0;
         this.typeParameterName_ = 0;
         this.typeAliasName_ = 0;
         this.outerType_ = getDefaultInstance();
         this.outerTypeId_ = 0;
         this.abbreviatedType_ = getDefaultInstance();
         this.abbreviatedTypeId_ = 0;
         this.flags_ = 0;
      }

      public static Builder newBuilder() {
         return ProtoBuf.Type.Builder.create();
      }

      public static Builder newBuilder(Type var0) {
         return newBuilder().mergeFrom(var0);
      }

      public Type getAbbreviatedType() {
         return this.abbreviatedType_;
      }

      public int getAbbreviatedTypeId() {
         return this.abbreviatedTypeId_;
      }

      public Argument getArgument(int var1) {
         return (Argument)this.argument_.get(var1);
      }

      public int getArgumentCount() {
         return this.argument_.size();
      }

      public List<Argument> getArgumentList() {
         return this.argument_;
      }

      public int getClassName() {
         return this.className_;
      }

      public Type getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getFlexibleTypeCapabilitiesId() {
         return this.flexibleTypeCapabilitiesId_;
      }

      public Type getFlexibleUpperBound() {
         return this.flexibleUpperBound_;
      }

      public int getFlexibleUpperBoundId() {
         return this.flexibleUpperBoundId_;
      }

      public boolean getNullable() {
         return this.nullable_;
      }

      public Type getOuterType() {
         return this.outerType_;
      }

      public int getOuterTypeId() {
         return this.outerTypeId_;
      }

      public Parser<Type> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var2 = 0;
            if ((var1 & 4096) == 4096) {
               var1 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var1 = 0;
            }

            while(var2 < this.argument_.size()) {
               var1 += CodedOutputStream.computeMessageSize(2, (MessageLite)this.argument_.get(var2));
               ++var2;
            }

            var2 = var1;
            if ((this.bitField0_ & 1) == 1) {
               var2 = var1 + CodedOutputStream.computeBoolSize(3, this.nullable_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(4, this.flexibleTypeCapabilitiesId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(5, this.flexibleUpperBound_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeInt32Size(6, this.className_);
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeInt32Size(7, this.typeParameter_);
            }

            int var3 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var3 = var2 + CodedOutputStream.computeInt32Size(8, this.flexibleUpperBoundId_);
            }

            var1 = var3;
            if ((this.bitField0_ & 64) == 64) {
               var1 = var3 + CodedOutputStream.computeInt32Size(9, this.typeParameterName_);
            }

            var2 = var1;
            if ((this.bitField0_ & 256) == 256) {
               var2 = var1 + CodedOutputStream.computeMessageSize(10, this.outerType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 512) == 512) {
               var1 = var2 + CodedOutputStream.computeInt32Size(11, this.outerTypeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 128) == 128) {
               var2 = var1 + CodedOutputStream.computeInt32Size(12, this.typeAliasName_);
            }

            var1 = var2;
            if ((this.bitField0_ & 1024) == 1024) {
               var1 = var2 + CodedOutputStream.computeMessageSize(13, this.abbreviatedType_);
            }

            var2 = var1;
            if ((this.bitField0_ & 2048) == 2048) {
               var2 = var1 + CodedOutputStream.computeInt32Size(14, this.abbreviatedTypeId_);
            }

            var1 = var2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public int getTypeAliasName() {
         return this.typeAliasName_;
      }

      public int getTypeParameter() {
         return this.typeParameter_;
      }

      public int getTypeParameterName() {
         return this.typeParameterName_;
      }

      public boolean hasAbbreviatedType() {
         boolean var1;
         if ((this.bitField0_ & 1024) == 1024) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasAbbreviatedTypeId() {
         boolean var1;
         if ((this.bitField0_ & 2048) == 2048) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasClassName() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         boolean var1;
         if ((this.bitField0_ & 4096) == 4096) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlexibleTypeCapabilitiesId() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlexibleUpperBound() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlexibleUpperBoundId() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasNullable() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasOuterType() {
         boolean var1;
         if ((this.bitField0_ & 256) == 256) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasOuterTypeId() {
         boolean var1;
         if ((this.bitField0_ & 512) == 512) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeAliasName() {
         boolean var1;
         if ((this.bitField0_ & 128) == 128) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeParameter() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeParameterName() {
         boolean var1;
         if ((this.bitField0_ & 64) == 64) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getArgumentCount(); ++var1) {
               if (!this.getArgument(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasFlexibleUpperBound() && !this.getFlexibleUpperBound().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasOuterType() && !this.getOuterType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasAbbreviatedType() && !this.getAbbreviatedType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var3 = this.newExtensionWriter();
         if ((this.bitField0_ & 4096) == 4096) {
            var1.writeInt32(1, this.flags_);
         }

         for(int var2 = 0; var2 < this.argument_.size(); ++var2) {
            var1.writeMessage(2, (MessageLite)this.argument_.get(var2));
         }

         if ((this.bitField0_ & 1) == 1) {
            var1.writeBool(3, this.nullable_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(4, this.flexibleTypeCapabilitiesId_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(5, this.flexibleUpperBound_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(6, this.className_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(7, this.typeParameter_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(8, this.flexibleUpperBoundId_);
         }

         if ((this.bitField0_ & 64) == 64) {
            var1.writeInt32(9, this.typeParameterName_);
         }

         if ((this.bitField0_ & 256) == 256) {
            var1.writeMessage(10, this.outerType_);
         }

         if ((this.bitField0_ & 512) == 512) {
            var1.writeInt32(11, this.outerTypeId_);
         }

         if ((this.bitField0_ & 128) == 128) {
            var1.writeInt32(12, this.typeAliasName_);
         }

         if ((this.bitField0_ & 1024) == 1024) {
            var1.writeMessage(13, this.abbreviatedType_);
         }

         if ((this.bitField0_ & 2048) == 2048) {
            var1.writeInt32(14, this.abbreviatedTypeId_);
         }

         var3.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Argument extends GeneratedMessageLite implements ProtoBuf$Type$ArgumentOrBuilder {
         public static Parser<Argument> PARSER = new AbstractParser<Argument>() {
            public Argument parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new Argument(var1, var2);
            }
         };
         private static final Argument defaultInstance;
         private int bitField0_;
         private byte memoizedIsInitialized;
         private int memoizedSerializedSize;
         private Projection projection_;
         private int typeId_;
         private Type type_;
         private final ByteString unknownFields;

         static {
            Argument var0 = new Argument(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private Argument(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $FF: Couldn't be decompiled
         }

         // $FF: synthetic method
         Argument(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
            this(var1, var2);
         }

         private Argument(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = var1.getUnknownFields();
         }

         // $FF: synthetic method
         Argument(GeneratedMessageLite.Builder var1, Object var2) {
            this(var1);
         }

         private Argument(boolean var1) {
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
         }

         public static Argument getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.projection_ = ProtoBuf.Type.Argument.Projection.INV;
            this.type_ = ProtoBuf.Type.getDefaultInstance();
            this.typeId_ = 0;
         }

         public static Builder newBuilder() {
            return ProtoBuf.Type.Argument.Builder.create();
         }

         public static Builder newBuilder(Argument var0) {
            return newBuilder().mergeFrom(var0);
         }

         public Argument getDefaultInstanceForType() {
            return defaultInstance;
         }

         public Parser<Argument> getParserForType() {
            return PARSER;
         }

         public Projection getProjection() {
            return this.projection_;
         }

         public int getSerializedSize() {
            int var1 = this.memoizedSerializedSize;
            if (var1 != -1) {
               return var1;
            } else {
               int var2 = 0;
               if ((this.bitField0_ & 1) == 1) {
                  var2 = 0 + CodedOutputStream.computeEnumSize(1, this.projection_.getNumber());
               }

               var1 = var2;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = var2 + CodedOutputStream.computeMessageSize(2, this.type_);
               }

               var2 = var1;
               if ((this.bitField0_ & 4) == 4) {
                  var2 = var1 + CodedOutputStream.computeInt32Size(3, this.typeId_);
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public Type getType() {
            return this.type_;
         }

         public int getTypeId() {
            return this.typeId_;
         }

         public boolean hasProjection() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasType() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasTypeId() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            byte var1 = this.memoizedIsInitialized;
            if (var1 == 1) {
               return true;
            } else if (var1 == 0) {
               return false;
            } else if (this.hasType() && !this.getType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }

         public Builder newBuilderForType() {
            return newBuilder();
         }

         public Builder toBuilder() {
            return newBuilder(this);
         }

         public void writeTo(CodedOutputStream var1) throws IOException {
            this.getSerializedSize();
            if ((this.bitField0_ & 1) == 1) {
               var1.writeEnum(1, this.projection_.getNumber());
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeMessage(2, this.type_);
            }

            if ((this.bitField0_ & 4) == 4) {
               var1.writeInt32(3, this.typeId_);
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder extends GeneratedMessageLite.Builder<Argument, Builder> implements ProtoBuf$Type$ArgumentOrBuilder {
            private int bitField0_;
            private Projection projection_;
            private int typeId_;
            private Type type_;

            private Builder() {
               this.projection_ = ProtoBuf.Type.Argument.Projection.INV;
               this.type_ = ProtoBuf.Type.getDefaultInstance();
               this.maybeForceBuilderInitialization();
            }

            private static Builder create() {
               return new Builder();
            }

            private void maybeForceBuilderInitialization() {
            }

            public Argument build() {
               Argument var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public Argument buildPartial() {
               Argument var4 = new Argument(this);
               int var3 = this.bitField0_;
               int var2 = 1;
               if ((var3 & 1) != 1) {
                  var2 = 0;
               }

               var4.projection_ = this.projection_;
               int var1 = var2;
               if ((var3 & 2) == 2) {
                  var1 = var2 | 2;
               }

               var4.type_ = this.type_;
               var2 = var1;
               if ((var3 & 4) == 4) {
                  var2 = var1 | 4;
               }

               var4.typeId_ = this.typeId_;
               var4.bitField0_ = var2;
               return var4;
            }

            public Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public Argument getDefaultInstanceForType() {
               return ProtoBuf.Type.Argument.getDefaultInstance();
            }

            public Type getType() {
               return this.type_;
            }

            public boolean hasType() {
               boolean var1;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public final boolean isInitialized() {
               return !this.hasType() || this.getType().isInitialized();
            }

            public Builder mergeFrom(Argument var1) {
               if (var1 == ProtoBuf.Type.Argument.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasProjection()) {
                     this.setProjection(var1.getProjection());
                  }

                  if (var1.hasType()) {
                     this.mergeType(var1.getType());
                  }

                  if (var1.hasTypeId()) {
                     this.setTypeId(var1.getTypeId());
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               Argument var13;
               label101: {
                  InvalidProtocolBufferException var14;
                  try {
                     var13 = (Argument)ProtoBuf.Type.Argument.PARSER.parsePartialFrom(var1, var2);
                     break label101;
                  } catch (InvalidProtocolBufferException var11) {
                     var14 = var11;
                     var13 = (Argument)var11.getUnfinishedMessage();
                  } finally {
                     ;
                  }

                  try {
                     throw var14;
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

            public Builder mergeType(Type var1) {
               if ((this.bitField0_ & 2) == 2 && this.type_ != ProtoBuf.Type.getDefaultInstance()) {
                  this.type_ = ProtoBuf.Type.newBuilder(this.type_).mergeFrom(var1).buildPartial();
               } else {
                  this.type_ = var1;
               }

               this.bitField0_ |= 2;
               return this;
            }

            public Builder setProjection(Projection var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 1;
               this.projection_ = var1;
               return this;
            }

            public Builder setTypeId(int var1) {
               this.bitField0_ |= 4;
               this.typeId_ = var1;
               return this;
            }
         }

         public static enum Projection implements Internal.EnumLite {
            private static final Projection[] $VALUES;
            IN,
            INV,
            OUT,
            STAR;

            private static Internal.EnumLiteMap<Projection> internalValueMap;
            private final int value;

            static {
               Projection var1 = new Projection("IN", 0, 0, 0);
               IN = var1;
               Projection var2 = new Projection("OUT", 1, 1, 1);
               OUT = var2;
               Projection var3 = new Projection("INV", 2, 2, 2);
               INV = var3;
               Projection var0 = new Projection("STAR", 3, 3, 3);
               STAR = var0;
               $VALUES = new Projection[]{var1, var2, var3, var0};
               internalValueMap = new Internal.EnumLiteMap<Projection>() {
                  public Projection findValueByNumber(int var1) {
                     return ProtoBuf.Type.Argument.Projection.valueOf(var1);
                  }
               };
            }

            private Projection(int var3, int var4) {
               this.value = var4;
            }

            public static Projection valueOf(int var0) {
               if (var0 != 0) {
                  if (var0 != 1) {
                     if (var0 != 2) {
                        return var0 != 3 ? null : STAR;
                     } else {
                        return INV;
                     }
                  } else {
                     return OUT;
                  }
               } else {
                  return IN;
               }
            }

            public final int getNumber() {
               return this.value;
            }
         }
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<Type, Builder> implements ProtoBuf$TypeOrBuilder {
         private int abbreviatedTypeId_;
         private Type abbreviatedType_ = ProtoBuf.Type.getDefaultInstance();
         private List<Argument> argument_ = Collections.emptyList();
         private int bitField0_;
         private int className_;
         private int flags_;
         private int flexibleTypeCapabilitiesId_;
         private int flexibleUpperBoundId_;
         private Type flexibleUpperBound_ = ProtoBuf.Type.getDefaultInstance();
         private boolean nullable_;
         private int outerTypeId_;
         private Type outerType_ = ProtoBuf.Type.getDefaultInstance();
         private int typeAliasName_;
         private int typeParameterName_;
         private int typeParameter_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureArgumentIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.argument_ = new ArrayList(this.argument_);
               this.bitField0_ |= 1;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public Type build() {
            Type var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Type buildPartial() {
            Type var5 = new Type(this);
            int var4 = this.bitField0_;
            int var2 = 1;
            if ((var4 & 1) == 1) {
               this.argument_ = Collections.unmodifiableList(this.argument_);
               this.bitField0_ &= -2;
            }

            var5.argument_ = this.argument_;
            if ((var4 & 2) != 2) {
               var2 = 0;
            }

            var5.nullable_ = this.nullable_;
            int var1 = var2;
            if ((var4 & 4) == 4) {
               var1 = var2 | 2;
            }

            var5.flexibleTypeCapabilitiesId_ = this.flexibleTypeCapabilitiesId_;
            var2 = var1;
            if ((var4 & 8) == 8) {
               var2 = var1 | 4;
            }

            var5.flexibleUpperBound_ = this.flexibleUpperBound_;
            var1 = var2;
            if ((var4 & 16) == 16) {
               var1 = var2 | 8;
            }

            var5.flexibleUpperBoundId_ = this.flexibleUpperBoundId_;
            int var3 = var1;
            if ((var4 & 32) == 32) {
               var3 = var1 | 16;
            }

            var5.className_ = this.className_;
            var2 = var3;
            if ((var4 & 64) == 64) {
               var2 = var3 | 32;
            }

            var5.typeParameter_ = this.typeParameter_;
            var1 = var2;
            if ((var4 & 128) == 128) {
               var1 = var2 | 64;
            }

            var5.typeParameterName_ = this.typeParameterName_;
            var2 = var1;
            if ((var4 & 256) == 256) {
               var2 = var1 | 128;
            }

            var5.typeAliasName_ = this.typeAliasName_;
            var1 = var2;
            if ((var4 & 512) == 512) {
               var1 = var2 | 256;
            }

            var5.outerType_ = this.outerType_;
            var2 = var1;
            if ((var4 & 1024) == 1024) {
               var2 = var1 | 512;
            }

            var5.outerTypeId_ = this.outerTypeId_;
            var1 = var2;
            if ((var4 & 2048) == 2048) {
               var1 = var2 | 1024;
            }

            var5.abbreviatedType_ = this.abbreviatedType_;
            var2 = var1;
            if ((var4 & 4096) == 4096) {
               var2 = var1 | 2048;
            }

            var5.abbreviatedTypeId_ = this.abbreviatedTypeId_;
            var1 = var2;
            if ((var4 & 8192) == 8192) {
               var1 = var2 | 4096;
            }

            var5.flags_ = this.flags_;
            var5.bitField0_ = var1;
            return var5;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Type getAbbreviatedType() {
            return this.abbreviatedType_;
         }

         public Argument getArgument(int var1) {
            return (Argument)this.argument_.get(var1);
         }

         public int getArgumentCount() {
            return this.argument_.size();
         }

         public Type getDefaultInstanceForType() {
            return ProtoBuf.Type.getDefaultInstance();
         }

         public Type getFlexibleUpperBound() {
            return this.flexibleUpperBound_;
         }

         public Type getOuterType() {
            return this.outerType_;
         }

         public boolean hasAbbreviatedType() {
            boolean var1;
            if ((this.bitField0_ & 2048) == 2048) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasFlexibleUpperBound() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasOuterType() {
            boolean var1;
            if ((this.bitField0_ & 512) == 512) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            for(int var1 = 0; var1 < this.getArgumentCount(); ++var1) {
               if (!this.getArgument(var1).isInitialized()) {
                  return false;
               }
            }

            if (this.hasFlexibleUpperBound() && !this.getFlexibleUpperBound().isInitialized()) {
               return false;
            } else if (this.hasOuterType() && !this.getOuterType().isInitialized()) {
               return false;
            } else if (this.hasAbbreviatedType() && !this.getAbbreviatedType().isInitialized()) {
               return false;
            } else if (!this.extensionsAreInitialized()) {
               return false;
            } else {
               return true;
            }
         }

         public Builder mergeAbbreviatedType(Type var1) {
            if ((this.bitField0_ & 2048) == 2048 && this.abbreviatedType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.abbreviatedType_ = ProtoBuf.Type.newBuilder(this.abbreviatedType_).mergeFrom(var1).buildPartial();
            } else {
               this.abbreviatedType_ = var1;
            }

            this.bitField0_ |= 2048;
            return this;
         }

         public Builder mergeFlexibleUpperBound(Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.flexibleUpperBound_ != ProtoBuf.Type.getDefaultInstance()) {
               this.flexibleUpperBound_ = ProtoBuf.Type.newBuilder(this.flexibleUpperBound_).mergeFrom(var1).buildPartial();
            } else {
               this.flexibleUpperBound_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder mergeFrom(Type var1) {
            if (var1 == ProtoBuf.Type.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.argument_.isEmpty()) {
                  if (this.argument_.isEmpty()) {
                     this.argument_ = var1.argument_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureArgumentIsMutable();
                     this.argument_.addAll(var1.argument_);
                  }
               }

               if (var1.hasNullable()) {
                  this.setNullable(var1.getNullable());
               }

               if (var1.hasFlexibleTypeCapabilitiesId()) {
                  this.setFlexibleTypeCapabilitiesId(var1.getFlexibleTypeCapabilitiesId());
               }

               if (var1.hasFlexibleUpperBound()) {
                  this.mergeFlexibleUpperBound(var1.getFlexibleUpperBound());
               }

               if (var1.hasFlexibleUpperBoundId()) {
                  this.setFlexibleUpperBoundId(var1.getFlexibleUpperBoundId());
               }

               if (var1.hasClassName()) {
                  this.setClassName(var1.getClassName());
               }

               if (var1.hasTypeParameter()) {
                  this.setTypeParameter(var1.getTypeParameter());
               }

               if (var1.hasTypeParameterName()) {
                  this.setTypeParameterName(var1.getTypeParameterName());
               }

               if (var1.hasTypeAliasName()) {
                  this.setTypeAliasName(var1.getTypeAliasName());
               }

               if (var1.hasOuterType()) {
                  this.mergeOuterType(var1.getOuterType());
               }

               if (var1.hasOuterTypeId()) {
                  this.setOuterTypeId(var1.getOuterTypeId());
               }

               if (var1.hasAbbreviatedType()) {
                  this.mergeAbbreviatedType(var1.getAbbreviatedType());
               }

               if (var1.hasAbbreviatedTypeId()) {
                  this.setAbbreviatedTypeId(var1.getAbbreviatedTypeId());
               }

               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Type var14;
            label101: {
               InvalidProtocolBufferException var13;
               Type var15;
               try {
                  var14 = (Type)ProtoBuf.Type.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Type)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder mergeOuterType(Type var1) {
            if ((this.bitField0_ & 512) == 512 && this.outerType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.outerType_ = ProtoBuf.Type.newBuilder(this.outerType_).mergeFrom(var1).buildPartial();
            } else {
               this.outerType_ = var1;
            }

            this.bitField0_ |= 512;
            return this;
         }

         public Builder setAbbreviatedTypeId(int var1) {
            this.bitField0_ |= 4096;
            this.abbreviatedTypeId_ = var1;
            return this;
         }

         public Builder setClassName(int var1) {
            this.bitField0_ |= 32;
            this.className_ = var1;
            return this;
         }

         public Builder setFlags(int var1) {
            this.bitField0_ |= 8192;
            this.flags_ = var1;
            return this;
         }

         public Builder setFlexibleTypeCapabilitiesId(int var1) {
            this.bitField0_ |= 4;
            this.flexibleTypeCapabilitiesId_ = var1;
            return this;
         }

         public Builder setFlexibleUpperBoundId(int var1) {
            this.bitField0_ |= 16;
            this.flexibleUpperBoundId_ = var1;
            return this;
         }

         public Builder setNullable(boolean var1) {
            this.bitField0_ |= 2;
            this.nullable_ = var1;
            return this;
         }

         public Builder setOuterTypeId(int var1) {
            this.bitField0_ |= 1024;
            this.outerTypeId_ = var1;
            return this;
         }

         public Builder setTypeAliasName(int var1) {
            this.bitField0_ |= 256;
            this.typeAliasName_ = var1;
            return this;
         }

         public Builder setTypeParameter(int var1) {
            this.bitField0_ |= 64;
            this.typeParameter_ = var1;
            return this;
         }

         public Builder setTypeParameterName(int var1) {
            this.bitField0_ |= 128;
            this.typeParameterName_ = var1;
            return this;
         }
      }
   }

   public static final class TypeAlias extends GeneratedMessageLite.ExtendableMessage<TypeAlias> implements ProtoBuf$TypeAliasOrBuilder {
      public static Parser<TypeAlias> PARSER = new AbstractParser<TypeAlias>() {
         public TypeAlias parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new TypeAlias(var1, var2);
         }
      };
      private static final TypeAlias defaultInstance;
      private List<Annotation> annotation_;
      private int bitField0_;
      private int expandedTypeId_;
      private Type expandedType_;
      private int flags_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private List<TypeParameter> typeParameter_;
      private int underlyingTypeId_;
      private Type underlyingType_;
      private final ByteString unknownFields;
      private List<Integer> versionRequirement_;

      static {
         TypeAlias var0 = new TypeAlias(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private TypeAlias(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      TypeAlias(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private TypeAlias(GeneratedMessageLite.ExtendableBuilder<TypeAlias, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      TypeAlias(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private TypeAlias(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static TypeAlias getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 6;
         this.name_ = 0;
         this.typeParameter_ = Collections.emptyList();
         this.underlyingType_ = ProtoBuf.Type.getDefaultInstance();
         this.underlyingTypeId_ = 0;
         this.expandedType_ = ProtoBuf.Type.getDefaultInstance();
         this.expandedTypeId_ = 0;
         this.annotation_ = Collections.emptyList();
         this.versionRequirement_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.TypeAlias.Builder.create();
      }

      public static Builder newBuilder(TypeAlias var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static TypeAlias parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (TypeAlias)PARSER.parseDelimitedFrom(var0, var1);
      }

      public Annotation getAnnotation(int var1) {
         return (Annotation)this.annotation_.get(var1);
      }

      public int getAnnotationCount() {
         return this.annotation_.size();
      }

      public List<Annotation> getAnnotationList() {
         return this.annotation_;
      }

      public TypeAlias getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Type getExpandedType() {
         return this.expandedType_;
      }

      public int getExpandedTypeId() {
         return this.expandedTypeId_;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getName() {
         return this.name_;
      }

      public Parser<TypeAlias> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var3 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeInt32Size(1, this.flags_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(3, (MessageLite)this.typeParameter_.get(var2));
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(4, this.underlyingType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeInt32Size(5, this.underlyingTypeId_);
            }

            var2 = var1;
            if ((this.bitField0_ & 16) == 16) {
               var2 = var1 + CodedOutputStream.computeMessageSize(6, this.expandedType_);
            }

            var1 = var2;
            if ((this.bitField0_ & 32) == 32) {
               var1 = var2 + CodedOutputStream.computeInt32Size(7, this.expandedTypeId_);
            }

            for(var2 = 0; var2 < this.annotation_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(8, (MessageLite)this.annotation_.get(var2));
            }

            byte var4 = 0;
            var2 = var3;

            for(var3 = var4; var2 < this.versionRequirement_.size(); ++var2) {
               var3 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.versionRequirement_.get(var2));
            }

            var1 = var1 + var3 + this.getVersionRequirementList().size() * 2 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public TypeParameter getTypeParameter(int var1) {
         return (TypeParameter)this.typeParameter_.get(var1);
      }

      public int getTypeParameterCount() {
         return this.typeParameter_.size();
      }

      public List<TypeParameter> getTypeParameterList() {
         return this.typeParameter_;
      }

      public Type getUnderlyingType() {
         return this.underlyingType_;
      }

      public int getUnderlyingTypeId() {
         return this.underlyingTypeId_;
      }

      public List<Integer> getVersionRequirementList() {
         return this.versionRequirement_;
      }

      public boolean hasExpandedType() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasExpandedTypeId() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasUnderlyingType() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasUnderlyingTypeId() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
               if (!this.getTypeParameter(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (this.hasUnderlyingType() && !this.getUnderlyingType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else if (this.hasExpandedType() && !this.getExpandedType().isInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               for(var1 = 0; var1 < this.getAnnotationCount(); ++var1) {
                  if (!this.getAnnotation(var1).isInitialized()) {
                     this.memoizedIsInitialized = 0;
                     return false;
                  }
               }

               if (!this.extensionsAreInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               } else {
                  this.memoizedIsInitialized = 1;
                  return true;
               }
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var5 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.name_);
         }

         byte var4 = 0;

         int var2;
         for(var2 = 0; var2 < this.typeParameter_.size(); ++var2) {
            var1.writeMessage(3, (MessageLite)this.typeParameter_.get(var2));
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(4, this.underlyingType_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(5, this.underlyingTypeId_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeMessage(6, this.expandedType_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(7, this.expandedTypeId_);
         }

         var2 = 0;

         while(true) {
            int var3 = var4;
            if (var2 >= this.annotation_.size()) {
               while(var3 < this.versionRequirement_.size()) {
                  var1.writeInt32(31, (Integer)this.versionRequirement_.get(var3));
                  ++var3;
               }

               var5.writeUntil(200, var1);
               var1.writeRawBytes(this.unknownFields);
               return;
            }

            var1.writeMessage(8, (MessageLite)this.annotation_.get(var2));
            ++var2;
         }
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeAlias, Builder> implements ProtoBuf$TypeAliasOrBuilder {
         private List<Annotation> annotation_ = Collections.emptyList();
         private int bitField0_;
         private int expandedTypeId_;
         private Type expandedType_ = ProtoBuf.Type.getDefaultInstance();
         private int flags_ = 6;
         private int name_;
         private List<TypeParameter> typeParameter_ = Collections.emptyList();
         private int underlyingTypeId_;
         private Type underlyingType_ = ProtoBuf.Type.getDefaultInstance();
         private List<Integer> versionRequirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureAnnotationIsMutable() {
            if ((this.bitField0_ & 128) != 128) {
               this.annotation_ = new ArrayList(this.annotation_);
               this.bitField0_ |= 128;
            }

         }

         private void ensureTypeParameterIsMutable() {
            if ((this.bitField0_ & 4) != 4) {
               this.typeParameter_ = new ArrayList(this.typeParameter_);
               this.bitField0_ |= 4;
            }

         }

         private void ensureVersionRequirementIsMutable() {
            if ((this.bitField0_ & 256) != 256) {
               this.versionRequirement_ = new ArrayList(this.versionRequirement_);
               this.bitField0_ |= 256;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public TypeAlias build() {
            TypeAlias var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public TypeAlias buildPartial() {
            TypeAlias var4 = new TypeAlias(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.flags_ = this.flags_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.name_ = this.name_;
            if ((this.bitField0_ & 4) == 4) {
               this.typeParameter_ = Collections.unmodifiableList(this.typeParameter_);
               this.bitField0_ &= -5;
            }

            var4.typeParameter_ = this.typeParameter_;
            var1 = var2;
            if ((var3 & 8) == 8) {
               var1 = var2 | 4;
            }

            var4.underlyingType_ = this.underlyingType_;
            var2 = var1;
            if ((var3 & 16) == 16) {
               var2 = var1 | 8;
            }

            var4.underlyingTypeId_ = this.underlyingTypeId_;
            var1 = var2;
            if ((var3 & 32) == 32) {
               var1 = var2 | 16;
            }

            var4.expandedType_ = this.expandedType_;
            var2 = var1;
            if ((var3 & 64) == 64) {
               var2 = var1 | 32;
            }

            var4.expandedTypeId_ = this.expandedTypeId_;
            if ((this.bitField0_ & 128) == 128) {
               this.annotation_ = Collections.unmodifiableList(this.annotation_);
               this.bitField0_ &= -129;
            }

            var4.annotation_ = this.annotation_;
            if ((this.bitField0_ & 256) == 256) {
               this.versionRequirement_ = Collections.unmodifiableList(this.versionRequirement_);
               this.bitField0_ &= -257;
            }

            var4.versionRequirement_ = this.versionRequirement_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public Annotation getAnnotation(int var1) {
            return (Annotation)this.annotation_.get(var1);
         }

         public int getAnnotationCount() {
            return this.annotation_.size();
         }

         public TypeAlias getDefaultInstanceForType() {
            return ProtoBuf.TypeAlias.getDefaultInstance();
         }

         public Type getExpandedType() {
            return this.expandedType_;
         }

         public TypeParameter getTypeParameter(int var1) {
            return (TypeParameter)this.typeParameter_.get(var1);
         }

         public int getTypeParameterCount() {
            return this.typeParameter_.size();
         }

         public Type getUnderlyingType() {
            return this.underlyingType_;
         }

         public boolean hasExpandedType() {
            boolean var1;
            if ((this.bitField0_ & 32) == 32) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasUnderlyingType() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else {
               int var1;
               for(var1 = 0; var1 < this.getTypeParameterCount(); ++var1) {
                  if (!this.getTypeParameter(var1).isInitialized()) {
                     return false;
                  }
               }

               if (this.hasUnderlyingType() && !this.getUnderlyingType().isInitialized()) {
                  return false;
               } else if (this.hasExpandedType() && !this.getExpandedType().isInitialized()) {
                  return false;
               } else {
                  for(var1 = 0; var1 < this.getAnnotationCount(); ++var1) {
                     if (!this.getAnnotation(var1).isInitialized()) {
                        return false;
                     }
                  }

                  if (!this.extensionsAreInitialized()) {
                     return false;
                  } else {
                     return true;
                  }
               }
            }
         }

         public Builder mergeExpandedType(Type var1) {
            if ((this.bitField0_ & 32) == 32 && this.expandedType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.expandedType_ = ProtoBuf.Type.newBuilder(this.expandedType_).mergeFrom(var1).buildPartial();
            } else {
               this.expandedType_ = var1;
            }

            this.bitField0_ |= 32;
            return this;
         }

         public Builder mergeFrom(TypeAlias var1) {
            if (var1 == ProtoBuf.TypeAlias.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (!var1.typeParameter_.isEmpty()) {
                  if (this.typeParameter_.isEmpty()) {
                     this.typeParameter_ = var1.typeParameter_;
                     this.bitField0_ &= -5;
                  } else {
                     this.ensureTypeParameterIsMutable();
                     this.typeParameter_.addAll(var1.typeParameter_);
                  }
               }

               if (var1.hasUnderlyingType()) {
                  this.mergeUnderlyingType(var1.getUnderlyingType());
               }

               if (var1.hasUnderlyingTypeId()) {
                  this.setUnderlyingTypeId(var1.getUnderlyingTypeId());
               }

               if (var1.hasExpandedType()) {
                  this.mergeExpandedType(var1.getExpandedType());
               }

               if (var1.hasExpandedTypeId()) {
                  this.setExpandedTypeId(var1.getExpandedTypeId());
               }

               if (!var1.annotation_.isEmpty()) {
                  if (this.annotation_.isEmpty()) {
                     this.annotation_ = var1.annotation_;
                     this.bitField0_ &= -129;
                  } else {
                     this.ensureAnnotationIsMutable();
                     this.annotation_.addAll(var1.annotation_);
                  }
               }

               if (!var1.versionRequirement_.isEmpty()) {
                  if (this.versionRequirement_.isEmpty()) {
                     this.versionRequirement_ = var1.versionRequirement_;
                     this.bitField0_ &= -257;
                  } else {
                     this.ensureVersionRequirementIsMutable();
                     this.versionRequirement_.addAll(var1.versionRequirement_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            TypeAlias var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (TypeAlias)ProtoBuf.TypeAlias.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (TypeAlias)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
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

         public Builder mergeUnderlyingType(Type var1) {
            if ((this.bitField0_ & 8) == 8 && this.underlyingType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.underlyingType_ = ProtoBuf.Type.newBuilder(this.underlyingType_).mergeFrom(var1).buildPartial();
            } else {
               this.underlyingType_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder setExpandedTypeId(int var1) {
            this.bitField0_ |= 64;
            this.expandedTypeId_ = var1;
            return this;
         }

         public Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public Builder setName(int var1) {
            this.bitField0_ |= 2;
            this.name_ = var1;
            return this;
         }

         public Builder setUnderlyingTypeId(int var1) {
            this.bitField0_ |= 16;
            this.underlyingTypeId_ = var1;
            return this;
         }
      }
   }

   public static final class TypeParameter extends GeneratedMessageLite.ExtendableMessage<TypeParameter> implements ProtoBuf$TypeParameterOrBuilder {
      public static Parser<TypeParameter> PARSER = new AbstractParser<TypeParameter>() {
         public TypeParameter parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new TypeParameter(var1, var2);
         }
      };
      private static final TypeParameter defaultInstance;
      private int bitField0_;
      private int id_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private boolean reified_;
      private final ByteString unknownFields;
      private int upperBoundIdMemoizedSerializedSize;
      private List<Integer> upperBoundId_;
      private List<Type> upperBound_;
      private Variance variance_;

      static {
         TypeParameter var0 = new TypeParameter(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private TypeParameter(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      TypeParameter(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private TypeParameter(GeneratedMessageLite.ExtendableBuilder<TypeParameter, ?> var1) {
         super(var1);
         this.upperBoundIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      TypeParameter(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private TypeParameter(boolean var1) {
         this.upperBoundIdMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static TypeParameter getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.id_ = 0;
         this.name_ = 0;
         this.reified_ = false;
         this.variance_ = ProtoBuf.TypeParameter.Variance.INV;
         this.upperBound_ = Collections.emptyList();
         this.upperBoundId_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.TypeParameter.Builder.create();
      }

      public static Builder newBuilder(TypeParameter var0) {
         return newBuilder().mergeFrom(var0);
      }

      public TypeParameter getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getId() {
         return this.id_;
      }

      public int getName() {
         return this.name_;
      }

      public Parser<TypeParameter> getParserForType() {
         return PARSER;
      }

      public boolean getReified() {
         return this.reified_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            int var3 = 0;
            int var2;
            if ((var1 & 1) == 1) {
               var2 = CodedOutputStream.computeInt32Size(1, this.id_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeBoolSize(3, this.reified_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeEnumSize(4, this.variance_.getNumber());
            }

            for(var2 = 0; var2 < this.upperBound_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(5, (MessageLite)this.upperBound_.get(var2));
            }

            for(var2 = 0; var3 < this.upperBoundId_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.upperBoundId_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getUpperBoundIdList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.upperBoundIdMemoizedSerializedSize = var2;
            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public Type getUpperBound(int var1) {
         return (Type)this.upperBound_.get(var1);
      }

      public int getUpperBoundCount() {
         return this.upperBound_.size();
      }

      public List<Integer> getUpperBoundIdList() {
         return this.upperBoundId_;
      }

      public List<Type> getUpperBoundList() {
         return this.upperBound_;
      }

      public Variance getVariance() {
         return this.variance_;
      }

      public boolean hasId() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasReified() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVariance() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasId()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            for(var1 = 0; var1 < this.getUpperBoundCount(); ++var1) {
               if (!this.getUpperBound(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            if (!this.extensionsAreInitialized()) {
               this.memoizedIsInitialized = 0;
               return false;
            } else {
               this.memoizedIsInitialized = 1;
               return true;
            }
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var4 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.id_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeBool(3, this.reified_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeEnum(4, this.variance_.getNumber());
         }

         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < this.upperBound_.size(); ++var2) {
            var1.writeMessage(5, (MessageLite)this.upperBound_.get(var2));
         }

         var2 = var3;
         if (this.getUpperBoundIdList().size() > 0) {
            var1.writeRawVarint32(50);
            var1.writeRawVarint32(this.upperBoundIdMemoizedSerializedSize);
            var2 = var3;
         }

         while(var2 < this.upperBoundId_.size()) {
            var1.writeInt32NoTag((Integer)this.upperBoundId_.get(var2));
            ++var2;
         }

         var4.writeUntil(1000, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<TypeParameter, Builder> implements ProtoBuf$TypeParameterOrBuilder {
         private int bitField0_;
         private int id_;
         private int name_;
         private boolean reified_;
         private List<Integer> upperBoundId_;
         private List<Type> upperBound_;
         private Variance variance_;

         private Builder() {
            this.variance_ = ProtoBuf.TypeParameter.Variance.INV;
            this.upperBound_ = Collections.emptyList();
            this.upperBoundId_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureUpperBoundIdIsMutable() {
            if ((this.bitField0_ & 32) != 32) {
               this.upperBoundId_ = new ArrayList(this.upperBoundId_);
               this.bitField0_ |= 32;
            }

         }

         private void ensureUpperBoundIsMutable() {
            if ((this.bitField0_ & 16) != 16) {
               this.upperBound_ = new ArrayList(this.upperBound_);
               this.bitField0_ |= 16;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public TypeParameter build() {
            TypeParameter var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public TypeParameter buildPartial() {
            TypeParameter var4 = new TypeParameter(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.id_ = this.id_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.name_ = this.name_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.reified_ = this.reified_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.variance_ = this.variance_;
            if ((this.bitField0_ & 16) == 16) {
               this.upperBound_ = Collections.unmodifiableList(this.upperBound_);
               this.bitField0_ &= -17;
            }

            var4.upperBound_ = this.upperBound_;
            if ((this.bitField0_ & 32) == 32) {
               this.upperBoundId_ = Collections.unmodifiableList(this.upperBoundId_);
               this.bitField0_ &= -33;
            }

            var4.upperBoundId_ = this.upperBoundId_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public TypeParameter getDefaultInstanceForType() {
            return ProtoBuf.TypeParameter.getDefaultInstance();
         }

         public Type getUpperBound(int var1) {
            return (Type)this.upperBound_.get(var1);
         }

         public int getUpperBoundCount() {
            return this.upperBound_.size();
         }

         public boolean hasId() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (!this.hasId()) {
               return false;
            } else if (!this.hasName()) {
               return false;
            } else {
               for(int var1 = 0; var1 < this.getUpperBoundCount(); ++var1) {
                  if (!this.getUpperBound(var1).isInitialized()) {
                     return false;
                  }
               }

               if (!this.extensionsAreInitialized()) {
                  return false;
               } else {
                  return true;
               }
            }
         }

         public Builder mergeFrom(TypeParameter var1) {
            if (var1 == ProtoBuf.TypeParameter.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasId()) {
                  this.setId(var1.getId());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasReified()) {
                  this.setReified(var1.getReified());
               }

               if (var1.hasVariance()) {
                  this.setVariance(var1.getVariance());
               }

               if (!var1.upperBound_.isEmpty()) {
                  if (this.upperBound_.isEmpty()) {
                     this.upperBound_ = var1.upperBound_;
                     this.bitField0_ &= -17;
                  } else {
                     this.ensureUpperBoundIsMutable();
                     this.upperBound_.addAll(var1.upperBound_);
                  }
               }

               if (!var1.upperBoundId_.isEmpty()) {
                  if (this.upperBoundId_.isEmpty()) {
                     this.upperBoundId_ = var1.upperBoundId_;
                     this.bitField0_ &= -33;
                  } else {
                     this.ensureUpperBoundIdIsMutable();
                     this.upperBoundId_.addAll(var1.upperBoundId_);
                  }
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            TypeParameter var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (TypeParameter)ProtoBuf.TypeParameter.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (TypeParameter)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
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

         public Builder setId(int var1) {
            this.bitField0_ |= 1;
            this.id_ = var1;
            return this;
         }

         public Builder setName(int var1) {
            this.bitField0_ |= 2;
            this.name_ = var1;
            return this;
         }

         public Builder setReified(boolean var1) {
            this.bitField0_ |= 4;
            this.reified_ = var1;
            return this;
         }

         public Builder setVariance(Variance var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.variance_ = var1;
            return this;
         }
      }

      public static enum Variance implements Internal.EnumLite {
         private static final Variance[] $VALUES;
         IN,
         INV,
         OUT;

         private static Internal.EnumLiteMap<Variance> internalValueMap;
         private final int value;

         static {
            Variance var1 = new Variance("IN", 0, 0, 0);
            IN = var1;
            Variance var0 = new Variance("OUT", 1, 1, 1);
            OUT = var0;
            Variance var2 = new Variance("INV", 2, 2, 2);
            INV = var2;
            $VALUES = new Variance[]{var1, var0, var2};
            internalValueMap = new Internal.EnumLiteMap<Variance>() {
               public Variance findValueByNumber(int var1) {
                  return ProtoBuf.TypeParameter.Variance.valueOf(var1);
               }
            };
         }

         private Variance(int var3, int var4) {
            this.value = var4;
         }

         public static Variance valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : INV;
               } else {
                  return OUT;
               }
            } else {
               return IN;
            }
         }

         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class TypeTable extends GeneratedMessageLite implements ProtoBuf$TypeTableOrBuilder {
      public static Parser<TypeTable> PARSER = new AbstractParser<TypeTable>() {
         public TypeTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new TypeTable(var1, var2);
         }
      };
      private static final TypeTable defaultInstance;
      private int bitField0_;
      private int firstNullable_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private List<Type> type_;
      private final ByteString unknownFields;

      static {
         TypeTable var0 = new TypeTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private TypeTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      TypeTable(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private TypeTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      TypeTable(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private TypeTable(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static TypeTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.type_ = Collections.emptyList();
         this.firstNullable_ = -1;
      }

      public static Builder newBuilder() {
         return ProtoBuf.TypeTable.Builder.create();
      }

      public static Builder newBuilder(TypeTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public TypeTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFirstNullable() {
         return this.firstNullable_;
      }

      public Parser<TypeTable> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;

            for(var1 = 0; var2 < this.type_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(1, (MessageLite)this.type_.get(var2));
            }

            var2 = var1;
            if ((this.bitField0_ & 1) == 1) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.firstNullable_);
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public Type getType(int var1) {
         return (Type)this.type_.get(var1);
      }

      public int getTypeCount() {
         return this.type_.size();
      }

      public List<Type> getTypeList() {
         return this.type_;
      }

      public boolean hasFirstNullable() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getTypeCount(); ++var1) {
               if (!this.getType(var1).isInitialized()) {
                  this.memoizedIsInitialized = 0;
                  return false;
               }
            }

            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for(int var2 = 0; var2 < this.type_.size(); ++var2) {
            var1.writeMessage(1, (MessageLite)this.type_.get(var2));
         }

         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(2, this.firstNullable_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<TypeTable, Builder> implements ProtoBuf$TypeTableOrBuilder {
         private int bitField0_;
         private int firstNullable_ = -1;
         private List<Type> type_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureTypeIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.type_ = new ArrayList(this.type_);
               this.bitField0_ |= 1;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public TypeTable build() {
            TypeTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public TypeTable buildPartial() {
            TypeTable var3 = new TypeTable(this);
            int var2 = this.bitField0_;
            byte var1 = 1;
            if ((var2 & 1) == 1) {
               this.type_ = Collections.unmodifiableList(this.type_);
               this.bitField0_ &= -2;
            }

            var3.type_ = this.type_;
            if ((var2 & 2) != 2) {
               var1 = 0;
            }

            var3.firstNullable_ = this.firstNullable_;
            var3.bitField0_ = var1;
            return var3;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public TypeTable getDefaultInstanceForType() {
            return ProtoBuf.TypeTable.getDefaultInstance();
         }

         public Type getType(int var1) {
            return (Type)this.type_.get(var1);
         }

         public int getTypeCount() {
            return this.type_.size();
         }

         public final boolean isInitialized() {
            for(int var1 = 0; var1 < this.getTypeCount(); ++var1) {
               if (!this.getType(var1).isInitialized()) {
                  return false;
               }
            }

            return true;
         }

         public Builder mergeFrom(TypeTable var1) {
            if (var1 == ProtoBuf.TypeTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.type_.isEmpty()) {
                  if (this.type_.isEmpty()) {
                     this.type_ = var1.type_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureTypeIsMutable();
                     this.type_.addAll(var1.type_);
                  }
               }

               if (var1.hasFirstNullable()) {
                  this.setFirstNullable(var1.getFirstNullable());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            TypeTable var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (TypeTable)ProtoBuf.TypeTable.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (TypeTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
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

         public Builder setFirstNullable(int var1) {
            this.bitField0_ |= 2;
            this.firstNullable_ = var1;
            return this;
         }
      }
   }

   public static final class ValueParameter extends GeneratedMessageLite.ExtendableMessage<ValueParameter> implements ProtoBuf$ValueParameterOrBuilder {
      public static Parser<ValueParameter> PARSER = new AbstractParser<ValueParameter>() {
         public ValueParameter parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ValueParameter(var1, var2);
         }
      };
      private static final ValueParameter defaultInstance;
      private int bitField0_;
      private int flags_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private int typeId_;
      private Type type_;
      private final ByteString unknownFields;
      private int varargElementTypeId_;
      private Type varargElementType_;

      static {
         ValueParameter var0 = new ValueParameter(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private ValueParameter(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      ValueParameter(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private ValueParameter(GeneratedMessageLite.ExtendableBuilder<ValueParameter, ?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      ValueParameter(GeneratedMessageLite.ExtendableBuilder var1, Object var2) {
         this(var1);
      }

      private ValueParameter(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static ValueParameter getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.flags_ = 0;
         this.name_ = 0;
         this.type_ = ProtoBuf.Type.getDefaultInstance();
         this.typeId_ = 0;
         this.varargElementType_ = ProtoBuf.Type.getDefaultInstance();
         this.varargElementTypeId_ = 0;
      }

      public static Builder newBuilder() {
         return ProtoBuf.ValueParameter.Builder.create();
      }

      public static Builder newBuilder(ValueParameter var0) {
         return newBuilder().mergeFrom(var0);
      }

      public ValueParameter getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getFlags() {
         return this.flags_;
      }

      public int getName() {
         return this.name_;
      }

      public Parser<ValueParameter> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var2 = 0 + CodedOutputStream.computeInt32Size(1, this.flags_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.name_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.type_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeMessageSize(4, this.varargElementType_);
            }

            var2 = var1;
            if ((this.bitField0_ & 8) == 8) {
               var2 = var1 + CodedOutputStream.computeInt32Size(5, this.typeId_);
            }

            var1 = var2;
            if ((this.bitField0_ & 32) == 32) {
               var1 = var2 + CodedOutputStream.computeInt32Size(6, this.varargElementTypeId_);
            }

            var1 = var1 + this.extensionsSerializedSize() + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public Type getType() {
         return this.type_;
      }

      public int getTypeId() {
         return this.typeId_;
      }

      public Type getVarargElementType() {
         return this.varargElementType_;
      }

      public int getVarargElementTypeId() {
         return this.varargElementTypeId_;
      }

      public boolean hasFlags() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasName() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasType() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasTypeId() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVarargElementType() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVarargElementTypeId() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasName()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasType() && !this.getType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (this.hasVarargElementType() && !this.getVarargElementType().isInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (!this.extensionsAreInitialized()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else {
            this.memoizedIsInitialized = 1;
            return true;
         }
      }

      public Builder newBuilderForType() {
         return newBuilder();
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         GeneratedMessageLite.ExtendableMessage.ExtensionWriter var2 = this.newExtensionWriter();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.flags_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.name_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(3, this.type_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeMessage(4, this.varargElementType_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(5, this.typeId_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeInt32(6, this.varargElementTypeId_);
         }

         var2.writeUntil(200, var1);
         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.ExtendableBuilder<ValueParameter, Builder> implements ProtoBuf$ValueParameterOrBuilder {
         private int bitField0_;
         private int flags_;
         private int name_;
         private int typeId_;
         private Type type_ = ProtoBuf.Type.getDefaultInstance();
         private int varargElementTypeId_;
         private Type varargElementType_ = ProtoBuf.Type.getDefaultInstance();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public ValueParameter build() {
            ValueParameter var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ValueParameter buildPartial() {
            ValueParameter var4 = new ValueParameter(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.flags_ = this.flags_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.name_ = this.name_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.type_ = this.type_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.typeId_ = this.typeId_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 16;
            }

            var4.varargElementType_ = this.varargElementType_;
            var2 = var1;
            if ((var3 & 32) == 32) {
               var2 = var1 | 32;
            }

            var4.varargElementTypeId_ = this.varargElementTypeId_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ValueParameter getDefaultInstanceForType() {
            return ProtoBuf.ValueParameter.getDefaultInstance();
         }

         public Type getType() {
            return this.type_;
         }

         public Type getVarargElementType() {
            return this.varargElementType_;
         }

         public boolean hasName() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasType() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasVarargElementType() {
            boolean var1;
            if ((this.bitField0_ & 16) == 16) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public final boolean isInitialized() {
            if (!this.hasName()) {
               return false;
            } else if (this.hasType() && !this.getType().isInitialized()) {
               return false;
            } else if (this.hasVarargElementType() && !this.getVarargElementType().isInitialized()) {
               return false;
            } else {
               return this.extensionsAreInitialized();
            }
         }

         public Builder mergeFrom(ValueParameter var1) {
            if (var1 == ProtoBuf.ValueParameter.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasFlags()) {
                  this.setFlags(var1.getFlags());
               }

               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasType()) {
                  this.mergeType(var1.getType());
               }

               if (var1.hasTypeId()) {
                  this.setTypeId(var1.getTypeId());
               }

               if (var1.hasVarargElementType()) {
                  this.mergeVarargElementType(var1.getVarargElementType());
               }

               if (var1.hasVarargElementTypeId()) {
                  this.setVarargElementTypeId(var1.getVarargElementTypeId());
               }

               this.mergeExtensionFields(var1);
               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            ValueParameter var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (ValueParameter)ProtoBuf.ValueParameter.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (ValueParameter)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var14;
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

         public Builder mergeType(Type var1) {
            if ((this.bitField0_ & 4) == 4 && this.type_ != ProtoBuf.Type.getDefaultInstance()) {
               this.type_ = ProtoBuf.Type.newBuilder(this.type_).mergeFrom(var1).buildPartial();
            } else {
               this.type_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public Builder mergeVarargElementType(Type var1) {
            if ((this.bitField0_ & 16) == 16 && this.varargElementType_ != ProtoBuf.Type.getDefaultInstance()) {
               this.varargElementType_ = ProtoBuf.Type.newBuilder(this.varargElementType_).mergeFrom(var1).buildPartial();
            } else {
               this.varargElementType_ = var1;
            }

            this.bitField0_ |= 16;
            return this;
         }

         public Builder setFlags(int var1) {
            this.bitField0_ |= 1;
            this.flags_ = var1;
            return this;
         }

         public Builder setName(int var1) {
            this.bitField0_ |= 2;
            this.name_ = var1;
            return this;
         }

         public Builder setTypeId(int var1) {
            this.bitField0_ |= 8;
            this.typeId_ = var1;
            return this;
         }

         public Builder setVarargElementTypeId(int var1) {
            this.bitField0_ |= 32;
            this.varargElementTypeId_ = var1;
            return this;
         }
      }
   }

   public static final class VersionRequirement extends GeneratedMessageLite implements ProtoBuf$VersionRequirementOrBuilder {
      public static Parser<VersionRequirement> PARSER = new AbstractParser<VersionRequirement>() {
         public VersionRequirement parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new VersionRequirement(var1, var2);
         }
      };
      private static final VersionRequirement defaultInstance;
      private int bitField0_;
      private int errorCode_;
      private Level level_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int message_;
      private final ByteString unknownFields;
      private int versionFull_;
      private VersionKind versionKind_;
      private int version_;

      static {
         VersionRequirement var0 = new VersionRequirement(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private VersionRequirement(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      VersionRequirement(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private VersionRequirement(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      VersionRequirement(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private VersionRequirement(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static VersionRequirement getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.version_ = 0;
         this.versionFull_ = 0;
         this.level_ = ProtoBuf.VersionRequirement.Level.ERROR;
         this.errorCode_ = 0;
         this.message_ = 0;
         this.versionKind_ = ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION;
      }

      public static Builder newBuilder() {
         return ProtoBuf.VersionRequirement.Builder.create();
      }

      public static Builder newBuilder(VersionRequirement var0) {
         return newBuilder().mergeFrom(var0);
      }

      public VersionRequirement getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getErrorCode() {
         return this.errorCode_;
      }

      public Level getLevel() {
         return this.level_;
      }

      public int getMessage() {
         return this.message_;
      }

      public Parser<VersionRequirement> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var1 = 0 + CodedOutputStream.computeInt32Size(1, this.version_);
            }

            int var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.versionFull_);
            }

            var1 = var2;
            if ((this.bitField0_ & 4) == 4) {
               var1 = var2 + CodedOutputStream.computeEnumSize(3, this.level_.getNumber());
            }

            var2 = var1;
            if ((this.bitField0_ & 8) == 8) {
               var2 = var1 + CodedOutputStream.computeInt32Size(4, this.errorCode_);
            }

            var1 = var2;
            if ((this.bitField0_ & 16) == 16) {
               var1 = var2 + CodedOutputStream.computeInt32Size(5, this.message_);
            }

            var2 = var1;
            if ((this.bitField0_ & 32) == 32) {
               var2 = var1 + CodedOutputStream.computeEnumSize(6, this.versionKind_.getNumber());
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public int getVersion() {
         return this.version_;
      }

      public int getVersionFull() {
         return this.versionFull_;
      }

      public VersionKind getVersionKind() {
         return this.versionKind_;
      }

      public boolean hasErrorCode() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasLevel() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasMessage() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVersion() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasVersionFull() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasVersionKind() {
         boolean var1;
         if ((this.bitField0_ & 32) == 32) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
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

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeInt32(1, this.version_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.versionFull_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeEnum(3, this.level_.getNumber());
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeInt32(4, this.errorCode_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeInt32(5, this.message_);
         }

         if ((this.bitField0_ & 32) == 32) {
            var1.writeEnum(6, this.versionKind_.getNumber());
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirement, Builder> implements ProtoBuf$VersionRequirementOrBuilder {
         private int bitField0_;
         private int errorCode_;
         private Level level_;
         private int message_;
         private int versionFull_;
         private VersionKind versionKind_;
         private int version_;

         private Builder() {
            this.level_ = ProtoBuf.VersionRequirement.Level.ERROR;
            this.versionKind_ = ProtoBuf.VersionRequirement.VersionKind.LANGUAGE_VERSION;
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public VersionRequirement build() {
            VersionRequirement var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public VersionRequirement buildPartial() {
            VersionRequirement var4 = new VersionRequirement(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.version_ = this.version_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.versionFull_ = this.versionFull_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.level_ = this.level_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.errorCode_ = this.errorCode_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 16;
            }

            var4.message_ = this.message_;
            var2 = var1;
            if ((var3 & 32) == 32) {
               var2 = var1 | 32;
            }

            var4.versionKind_ = this.versionKind_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public VersionRequirement getDefaultInstanceForType() {
            return ProtoBuf.VersionRequirement.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(VersionRequirement var1) {
            if (var1 == ProtoBuf.VersionRequirement.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasVersion()) {
                  this.setVersion(var1.getVersion());
               }

               if (var1.hasVersionFull()) {
                  this.setVersionFull(var1.getVersionFull());
               }

               if (var1.hasLevel()) {
                  this.setLevel(var1.getLevel());
               }

               if (var1.hasErrorCode()) {
                  this.setErrorCode(var1.getErrorCode());
               }

               if (var1.hasMessage()) {
                  this.setMessage(var1.getMessage());
               }

               if (var1.hasVersionKind()) {
                  this.setVersionKind(var1.getVersionKind());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            VersionRequirement var14;
            label101: {
               InvalidProtocolBufferException var13;
               VersionRequirement var15;
               try {
                  var14 = (VersionRequirement)ProtoBuf.VersionRequirement.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (VersionRequirement)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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

         public Builder setErrorCode(int var1) {
            this.bitField0_ |= 8;
            this.errorCode_ = var1;
            return this;
         }

         public Builder setLevel(Level var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.level_ = var1;
            return this;
         }

         public Builder setMessage(int var1) {
            this.bitField0_ |= 16;
            this.message_ = var1;
            return this;
         }

         public Builder setVersion(int var1) {
            this.bitField0_ |= 1;
            this.version_ = var1;
            return this;
         }

         public Builder setVersionFull(int var1) {
            this.bitField0_ |= 2;
            this.versionFull_ = var1;
            return this;
         }

         public Builder setVersionKind(VersionKind var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 32;
            this.versionKind_ = var1;
            return this;
         }
      }

      public static enum Level implements Internal.EnumLite {
         private static final Level[] $VALUES;
         ERROR,
         HIDDEN,
         WARNING;

         private static Internal.EnumLiteMap<Level> internalValueMap;
         private final int value;

         static {
            Level var2 = new Level("WARNING", 0, 0, 0);
            WARNING = var2;
            Level var1 = new Level("ERROR", 1, 1, 1);
            ERROR = var1;
            Level var0 = new Level("HIDDEN", 2, 2, 2);
            HIDDEN = var0;
            $VALUES = new Level[]{var2, var1, var0};
            internalValueMap = new Internal.EnumLiteMap<Level>() {
               public Level findValueByNumber(int var1) {
                  return ProtoBuf.VersionRequirement.Level.valueOf(var1);
               }
            };
         }

         private Level(int var3, int var4) {
            this.value = var4;
         }

         public static Level valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : HIDDEN;
               } else {
                  return ERROR;
               }
            } else {
               return WARNING;
            }
         }

         public final int getNumber() {
            return this.value;
         }
      }

      public static enum VersionKind implements Internal.EnumLite {
         private static final VersionKind[] $VALUES;
         API_VERSION,
         COMPILER_VERSION,
         LANGUAGE_VERSION;

         private static Internal.EnumLiteMap<VersionKind> internalValueMap;
         private final int value;

         static {
            VersionKind var1 = new VersionKind("LANGUAGE_VERSION", 0, 0, 0);
            LANGUAGE_VERSION = var1;
            VersionKind var0 = new VersionKind("COMPILER_VERSION", 1, 1, 1);
            COMPILER_VERSION = var0;
            VersionKind var2 = new VersionKind("API_VERSION", 2, 2, 2);
            API_VERSION = var2;
            $VALUES = new VersionKind[]{var1, var0, var2};
            internalValueMap = new Internal.EnumLiteMap<VersionKind>() {
               public VersionKind findValueByNumber(int var1) {
                  return ProtoBuf.VersionRequirement.VersionKind.valueOf(var1);
               }
            };
         }

         private VersionKind(int var3, int var4) {
            this.value = var4;
         }

         public static VersionKind valueOf(int var0) {
            if (var0 != 0) {
               if (var0 != 1) {
                  return var0 != 2 ? null : API_VERSION;
               } else {
                  return COMPILER_VERSION;
               }
            } else {
               return LANGUAGE_VERSION;
            }
         }

         public final int getNumber() {
            return this.value;
         }
      }
   }

   public static final class VersionRequirementTable extends GeneratedMessageLite implements ProtoBuf$VersionRequirementTableOrBuilder {
      public static Parser<VersionRequirementTable> PARSER = new AbstractParser<VersionRequirementTable>() {
         public VersionRequirementTable parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new VersionRequirementTable(var1, var2);
         }
      };
      private static final VersionRequirementTable defaultInstance;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private List<VersionRequirement> requirement_;
      private final ByteString unknownFields;

      static {
         VersionRequirementTable var0 = new VersionRequirementTable(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private VersionRequirementTable(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      VersionRequirementTable(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private VersionRequirementTable(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      VersionRequirementTable(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private VersionRequirementTable(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static VersionRequirementTable getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.requirement_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return ProtoBuf.VersionRequirementTable.Builder.create();
      }

      public static Builder newBuilder(VersionRequirementTable var0) {
         return newBuilder().mergeFrom(var0);
      }

      public VersionRequirementTable getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Parser<VersionRequirementTable> getParserForType() {
         return PARSER;
      }

      public int getRequirementCount() {
         return this.requirement_.size();
      }

      public List<VersionRequirement> getRequirementList() {
         return this.requirement_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;

            int var2;
            for(var2 = 0; var1 < this.requirement_.size(); ++var1) {
               var2 += CodedOutputStream.computeMessageSize(1, (MessageLite)this.requirement_.get(var1));
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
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

      public Builder toBuilder() {
         return newBuilder(this);
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();

         for(int var2 = 0; var2 < this.requirement_.size(); ++var2) {
            var1.writeMessage(1, (MessageLite)this.requirement_.get(var2));
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<VersionRequirementTable, Builder> implements ProtoBuf$VersionRequirementTableOrBuilder {
         private int bitField0_;
         private List<VersionRequirement> requirement_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureRequirementIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.requirement_ = new ArrayList(this.requirement_);
               this.bitField0_ |= 1;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public VersionRequirementTable build() {
            VersionRequirementTable var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public VersionRequirementTable buildPartial() {
            VersionRequirementTable var1 = new VersionRequirementTable(this);
            if ((this.bitField0_ & 1) == 1) {
               this.requirement_ = Collections.unmodifiableList(this.requirement_);
               this.bitField0_ &= -2;
            }

            var1.requirement_ = this.requirement_;
            return var1;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public VersionRequirementTable getDefaultInstanceForType() {
            return ProtoBuf.VersionRequirementTable.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(VersionRequirementTable var1) {
            if (var1 == ProtoBuf.VersionRequirementTable.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.requirement_.isEmpty()) {
                  if (this.requirement_.isEmpty()) {
                     this.requirement_ = var1.requirement_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureRequirementIsMutable();
                     this.requirement_.addAll(var1.requirement_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            VersionRequirementTable var14;
            label101: {
               InvalidProtocolBufferException var13;
               VersionRequirementTable var15;
               try {
                  var14 = (VersionRequirementTable)ProtoBuf.VersionRequirementTable.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (VersionRequirementTable)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13;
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
      }
   }

   public static enum Visibility implements Internal.EnumLite {
      private static final Visibility[] $VALUES;
      INTERNAL,
      LOCAL,
      PRIVATE,
      PRIVATE_TO_THIS,
      PROTECTED,
      PUBLIC;

      private static Internal.EnumLiteMap<Visibility> internalValueMap;
      private final int value;

      static {
         Visibility var3 = new Visibility("INTERNAL", 0, 0, 0);
         INTERNAL = var3;
         Visibility var4 = new Visibility("PRIVATE", 1, 1, 1);
         PRIVATE = var4;
         Visibility var2 = new Visibility("PROTECTED", 2, 2, 2);
         PROTECTED = var2;
         Visibility var5 = new Visibility("PUBLIC", 3, 3, 3);
         PUBLIC = var5;
         Visibility var0 = new Visibility("PRIVATE_TO_THIS", 4, 4, 4);
         PRIVATE_TO_THIS = var0;
         Visibility var1 = new Visibility("LOCAL", 5, 5, 5);
         LOCAL = var1;
         $VALUES = new Visibility[]{var3, var4, var2, var5, var0, var1};
         internalValueMap = new Internal.EnumLiteMap<Visibility>() {
            public Visibility findValueByNumber(int var1) {
               return ProtoBuf.Visibility.valueOf(var1);
            }
         };
      }

      private Visibility(int var3, int var4) {
         this.value = var4;
      }

      public static Visibility valueOf(int var0) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  if (var0 != 3) {
                     if (var0 != 4) {
                        return var0 != 5 ? null : LOCAL;
                     } else {
                        return PRIVATE_TO_THIS;
                     }
                  } else {
                     return PUBLIC;
                  }
               } else {
                  return PROTECTED;
               }
            } else {
               return PRIVATE;
            }
         } else {
            return INTERNAL;
         }
      }

      public final int getNumber() {
         return this.value;
      }
   }
}
