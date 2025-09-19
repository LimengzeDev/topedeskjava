package kotlin.reflect.jvm.internal.impl.metadata.jvm;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.protobuf.AbstractParser;
import kotlin.reflect.jvm.internal.impl.protobuf.ByteString;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedInputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.CodedOutputStream;
import kotlin.reflect.jvm.internal.impl.protobuf.ExtensionRegistryLite;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Internal;
import kotlin.reflect.jvm.internal.impl.protobuf.InvalidProtocolBufferException;
import kotlin.reflect.jvm.internal.impl.protobuf.MessageLite;
import kotlin.reflect.jvm.internal.impl.protobuf.Parser;
import kotlin.reflect.jvm.internal.impl.protobuf.WireFormat;

public final class JvmProtoBuf {
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> anonymousObjectOriginName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> classLocalVariable;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> classModuleName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Constructor, JvmMethodSignature> constructorSignature;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, Integer> flags;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, Boolean> isRaw;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, Integer> jvmClassFlags;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, Integer> lambdaClassOriginName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Function, JvmMethodSignature> methodSignature;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, List<ProtoBuf.Property>> packageLocalVariable;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Package, Integer> packageModuleName;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Property, JvmPropertySignature> propertySignature;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.Type, List<ProtoBuf.Annotation>> typeAnnotation;
   public static final GeneratedMessageLite.GeneratedExtension<ProtoBuf.TypeParameter, List<ProtoBuf.Annotation>> typeParameterAnnotation;

   static {
      constructorSignature = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Constructor.getDefaultInstance(), JvmProtoBuf.JvmMethodSignature.getDefaultInstance(), JvmProtoBuf.JvmMethodSignature.getDefaultInstance(), (Internal.EnumLiteMap)null, 100, WireFormat.FieldType.MESSAGE, JvmMethodSignature.class);
      methodSignature = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Function.getDefaultInstance(), JvmProtoBuf.JvmMethodSignature.getDefaultInstance(), JvmProtoBuf.JvmMethodSignature.getDefaultInstance(), (Internal.EnumLiteMap)null, 100, WireFormat.FieldType.MESSAGE, JvmMethodSignature.class);
      ProtoBuf.Function var0 = ProtoBuf.Function.getDefaultInstance();
      Integer var1 = 0;
      lambdaClassOriginName = GeneratedMessageLite.newSingularGeneratedExtension(var0, var1, (MessageLite)null, (Internal.EnumLiteMap)null, 101, WireFormat.FieldType.INT32, Integer.class);
      propertySignature = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Property.getDefaultInstance(), JvmProtoBuf.JvmPropertySignature.getDefaultInstance(), JvmProtoBuf.JvmPropertySignature.getDefaultInstance(), (Internal.EnumLiteMap)null, 100, WireFormat.FieldType.MESSAGE, JvmPropertySignature.class);
      flags = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Property.getDefaultInstance(), var1, (MessageLite)null, (Internal.EnumLiteMap)null, 101, WireFormat.FieldType.INT32, Integer.class);
      typeAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Type.getDefaultInstance(), ProtoBuf.Annotation.getDefaultInstance(), (Internal.EnumLiteMap)null, 100, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Annotation.class);
      isRaw = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Type.getDefaultInstance(), false, (MessageLite)null, (Internal.EnumLiteMap)null, 101, WireFormat.FieldType.BOOL, Boolean.class);
      typeParameterAnnotation = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.TypeParameter.getDefaultInstance(), ProtoBuf.Annotation.getDefaultInstance(), (Internal.EnumLiteMap)null, 100, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Annotation.class);
      classModuleName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), var1, (MessageLite)null, (Internal.EnumLiteMap)null, 101, WireFormat.FieldType.INT32, Integer.class);
      classLocalVariable = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), (Internal.EnumLiteMap)null, 102, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Property.class);
      anonymousObjectOriginName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), var1, (MessageLite)null, (Internal.EnumLiteMap)null, 103, WireFormat.FieldType.INT32, Integer.class);
      jvmClassFlags = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Class.getDefaultInstance(), var1, (MessageLite)null, (Internal.EnumLiteMap)null, 104, WireFormat.FieldType.INT32, Integer.class);
      packageModuleName = GeneratedMessageLite.newSingularGeneratedExtension(ProtoBuf.Package.getDefaultInstance(), var1, (MessageLite)null, (Internal.EnumLiteMap)null, 101, WireFormat.FieldType.INT32, Integer.class);
      packageLocalVariable = GeneratedMessageLite.newRepeatedGeneratedExtension(ProtoBuf.Package.getDefaultInstance(), ProtoBuf.Property.getDefaultInstance(), (Internal.EnumLiteMap)null, 102, WireFormat.FieldType.MESSAGE, false, ProtoBuf.Property.class);
   }

   public static void registerAllExtensions(ExtensionRegistryLite var0) {
      var0.add(constructorSignature);
      var0.add(methodSignature);
      var0.add(lambdaClassOriginName);
      var0.add(propertySignature);
      var0.add(flags);
      var0.add(typeAnnotation);
      var0.add(isRaw);
      var0.add(typeParameterAnnotation);
      var0.add(classModuleName);
      var0.add(classLocalVariable);
      var0.add(anonymousObjectOriginName);
      var0.add(jvmClassFlags);
      var0.add(packageModuleName);
      var0.add(packageLocalVariable);
   }

   public static final class JvmFieldSignature extends GeneratedMessageLite implements JvmProtoBuf$JvmFieldSignatureOrBuilder {
      public static Parser<JvmFieldSignature> PARSER = new AbstractParser<JvmFieldSignature>() {
         public JvmFieldSignature parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new JvmFieldSignature(var1, var2);
         }
      };
      private static final JvmFieldSignature defaultInstance;
      private int bitField0_;
      private int desc_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private final ByteString unknownFields;

      static {
         JvmFieldSignature var0 = new JvmFieldSignature(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private JvmFieldSignature(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      JvmFieldSignature(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private JvmFieldSignature(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      JvmFieldSignature(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private JvmFieldSignature(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static JvmFieldSignature getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.name_ = 0;
         this.desc_ = 0;
      }

      public static Builder newBuilder() {
         return JvmProtoBuf.JvmFieldSignature.Builder.create();
      }

      public static Builder newBuilder(JvmFieldSignature var0) {
         return newBuilder().mergeFrom(var0);
      }

      public JvmFieldSignature getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getDesc() {
         return this.desc_;
      }

      public int getName() {
         return this.name_;
      }

      public Parser<JvmFieldSignature> getParserForType() {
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

            int var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.desc_);
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasDesc() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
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
            var1.writeInt32(1, this.name_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.desc_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<JvmFieldSignature, Builder> implements JvmProtoBuf$JvmFieldSignatureOrBuilder {
         private int bitField0_;
         private int desc_;
         private int name_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public JvmFieldSignature build() {
            JvmFieldSignature var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public JvmFieldSignature buildPartial() {
            JvmFieldSignature var4 = new JvmFieldSignature(this);
            int var3 = this.bitField0_;
            byte var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.name_ = this.name_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.desc_ = this.desc_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public JvmFieldSignature getDefaultInstanceForType() {
            return JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(JvmFieldSignature var1) {
            if (var1 == JvmProtoBuf.JvmFieldSignature.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasDesc()) {
                  this.setDesc(var1.getDesc());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            JvmFieldSignature var14;
            label101: {
               InvalidProtocolBufferException var13;
               JvmFieldSignature var15;
               try {
                  var14 = (JvmFieldSignature)JvmProtoBuf.JvmFieldSignature.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (JvmFieldSignature)var11.getUnfinishedMessage();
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

         public Builder setDesc(int var1) {
            this.bitField0_ |= 2;
            this.desc_ = var1;
            return this;
         }

         public Builder setName(int var1) {
            this.bitField0_ |= 1;
            this.name_ = var1;
            return this;
         }
      }
   }

   public static final class JvmMethodSignature extends GeneratedMessageLite implements JvmProtoBuf$JvmMethodSignatureOrBuilder {
      public static Parser<JvmMethodSignature> PARSER = new AbstractParser<JvmMethodSignature>() {
         public JvmMethodSignature parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new JvmMethodSignature(var1, var2);
         }
      };
      private static final JvmMethodSignature defaultInstance;
      private int bitField0_;
      private int desc_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private int name_;
      private final ByteString unknownFields;

      static {
         JvmMethodSignature var0 = new JvmMethodSignature(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private JvmMethodSignature(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      JvmMethodSignature(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private JvmMethodSignature(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      JvmMethodSignature(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private JvmMethodSignature(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static JvmMethodSignature getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.name_ = 0;
         this.desc_ = 0;
      }

      public static Builder newBuilder() {
         return JvmProtoBuf.JvmMethodSignature.Builder.create();
      }

      public static Builder newBuilder(JvmMethodSignature var0) {
         return newBuilder().mergeFrom(var0);
      }

      public JvmMethodSignature getDefaultInstanceForType() {
         return defaultInstance;
      }

      public int getDesc() {
         return this.desc_;
      }

      public int getName() {
         return this.name_;
      }

      public Parser<JvmMethodSignature> getParserForType() {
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

            int var2 = var1;
            if ((this.bitField0_ & 2) == 2) {
               var2 = var1 + CodedOutputStream.computeInt32Size(2, this.desc_);
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public boolean hasDesc() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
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
            var1.writeInt32(1, this.name_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeInt32(2, this.desc_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<JvmMethodSignature, Builder> implements JvmProtoBuf$JvmMethodSignatureOrBuilder {
         private int bitField0_;
         private int desc_;
         private int name_;

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public JvmMethodSignature build() {
            JvmMethodSignature var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public JvmMethodSignature buildPartial() {
            JvmMethodSignature var4 = new JvmMethodSignature(this);
            int var3 = this.bitField0_;
            byte var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.name_ = this.name_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.desc_ = this.desc_;
            var4.bitField0_ = var2;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public JvmMethodSignature getDefaultInstanceForType() {
            return JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(JvmMethodSignature var1) {
            if (var1 == JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasName()) {
                  this.setName(var1.getName());
               }

               if (var1.hasDesc()) {
                  this.setDesc(var1.getDesc());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Throwable var3 = null;

            JvmMethodSignature var13;
            label107: {
               JvmMethodSignature var14;
               label102: {
                  InvalidProtocolBufferException var15;
                  try {
                     try {
                        var13 = (JvmMethodSignature)JvmProtoBuf.JvmMethodSignature.PARSER.parsePartialFrom(var1, var2);
                        break label107;
                     } catch (InvalidProtocolBufferException var11) {
                        var15 = var11;
                        var13 = (JvmMethodSignature)var11.getUnfinishedMessage();
                     }
                  } catch (Throwable var12) {
                     var14 = var3;
                     var3 = var12;
                     break label102;
                  }

                  label97:
                  try {
                     throw var15;
                  } catch (Throwable var10) {
                     var3 = var10;
                     var14 = var13;
                     break label97;
                  }
               }

               if (var14 != null) {
                  this.mergeFrom(var14);
               }

               throw var3;
            }

            if (var13 != null) {
               this.mergeFrom(var13);
            }

            return this;
         }

         public Builder setDesc(int var1) {
            this.bitField0_ |= 2;
            this.desc_ = var1;
            return this;
         }

         public Builder setName(int var1) {
            this.bitField0_ |= 1;
            this.name_ = var1;
            return this;
         }
      }
   }

   public static final class JvmPropertySignature extends GeneratedMessageLite implements JvmProtoBuf$JvmPropertySignatureOrBuilder {
      public static Parser<JvmPropertySignature> PARSER = new AbstractParser<JvmPropertySignature>() {
         public JvmPropertySignature parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new JvmPropertySignature(var1, var2);
         }
      };
      private static final JvmPropertySignature defaultInstance;
      private int bitField0_;
      private JvmMethodSignature delegateMethod_;
      private JvmFieldSignature field_;
      private JvmMethodSignature getter_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private JvmMethodSignature setter_;
      private JvmMethodSignature syntheticMethod_;
      private final ByteString unknownFields;

      static {
         JvmPropertySignature var0 = new JvmPropertySignature(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private JvmPropertySignature(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      JvmPropertySignature(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private JvmPropertySignature(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      JvmPropertySignature(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private JvmPropertySignature(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static JvmPropertySignature getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.field_ = JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
         this.syntheticMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         this.getter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         this.setter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         this.delegateMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
      }

      public static Builder newBuilder() {
         return JvmProtoBuf.JvmPropertySignature.Builder.create();
      }

      public static Builder newBuilder(JvmPropertySignature var0) {
         return newBuilder().mergeFrom(var0);
      }

      public JvmPropertySignature getDefaultInstanceForType() {
         return defaultInstance;
      }

      public JvmMethodSignature getDelegateMethod() {
         return this.delegateMethod_;
      }

      public JvmFieldSignature getField() {
         return this.field_;
      }

      public JvmMethodSignature getGetter() {
         return this.getter_;
      }

      public Parser<JvmPropertySignature> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var2 = 0 + CodedOutputStream.computeMessageSize(1, this.field_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeMessageSize(2, this.syntheticMethod_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.getter_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) == 8) {
               var1 = var2 + CodedOutputStream.computeMessageSize(4, this.setter_);
            }

            var2 = var1;
            if ((this.bitField0_ & 16) == 16) {
               var2 = var1 + CodedOutputStream.computeMessageSize(5, this.delegateMethod_);
            }

            var1 = var2 + this.unknownFields.size();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public JvmMethodSignature getSetter() {
         return this.setter_;
      }

      public JvmMethodSignature getSyntheticMethod() {
         return this.syntheticMethod_;
      }

      public boolean hasDelegateMethod() {
         boolean var1;
         if ((this.bitField0_ & 16) == 16) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasField() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasGetter() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSetter() {
         boolean var1;
         if ((this.bitField0_ & 8) == 8) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSyntheticMethod() {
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
            var1.writeMessage(1, this.field_);
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeMessage(2, this.syntheticMethod_);
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeMessage(3, this.getter_);
         }

         if ((this.bitField0_ & 8) == 8) {
            var1.writeMessage(4, this.setter_);
         }

         if ((this.bitField0_ & 16) == 16) {
            var1.writeMessage(5, this.delegateMethod_);
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<JvmPropertySignature, Builder> implements JvmProtoBuf$JvmPropertySignatureOrBuilder {
         private int bitField0_;
         private JvmMethodSignature delegateMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         private JvmFieldSignature field_ = JvmProtoBuf.JvmFieldSignature.getDefaultInstance();
         private JvmMethodSignature getter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         private JvmMethodSignature setter_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();
         private JvmMethodSignature syntheticMethod_ = JvmProtoBuf.JvmMethodSignature.getDefaultInstance();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void maybeForceBuilderInitialization() {
         }

         public JvmPropertySignature build() {
            JvmPropertySignature var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public JvmPropertySignature buildPartial() {
            JvmPropertySignature var4 = new JvmPropertySignature(this);
            int var3 = this.bitField0_;
            int var1 = 1;
            if ((var3 & 1) != 1) {
               var1 = 0;
            }

            var4.field_ = this.field_;
            int var2 = var1;
            if ((var3 & 2) == 2) {
               var2 = var1 | 2;
            }

            var4.syntheticMethod_ = this.syntheticMethod_;
            var1 = var2;
            if ((var3 & 4) == 4) {
               var1 = var2 | 4;
            }

            var4.getter_ = this.getter_;
            var2 = var1;
            if ((var3 & 8) == 8) {
               var2 = var1 | 8;
            }

            var4.setter_ = this.setter_;
            var1 = var2;
            if ((var3 & 16) == 16) {
               var1 = var2 | 16;
            }

            var4.delegateMethod_ = this.delegateMethod_;
            var4.bitField0_ = var1;
            return var4;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public JvmPropertySignature getDefaultInstanceForType() {
            return JvmProtoBuf.JvmPropertySignature.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeDelegateMethod(JvmMethodSignature var1) {
            if ((this.bitField0_ & 16) == 16 && this.delegateMethod_ != JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               this.delegateMethod_ = JvmProtoBuf.JvmMethodSignature.newBuilder(this.delegateMethod_).mergeFrom(var1).buildPartial();
            } else {
               this.delegateMethod_ = var1;
            }

            this.bitField0_ |= 16;
            return this;
         }

         public Builder mergeField(JvmFieldSignature var1) {
            if ((this.bitField0_ & 1) == 1 && this.field_ != JvmProtoBuf.JvmFieldSignature.getDefaultInstance()) {
               this.field_ = JvmProtoBuf.JvmFieldSignature.newBuilder(this.field_).mergeFrom(var1).buildPartial();
            } else {
               this.field_ = var1;
            }

            this.bitField0_ |= 1;
            return this;
         }

         public Builder mergeFrom(JvmPropertySignature var1) {
            if (var1 == JvmProtoBuf.JvmPropertySignature.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasField()) {
                  this.mergeField(var1.getField());
               }

               if (var1.hasSyntheticMethod()) {
                  this.mergeSyntheticMethod(var1.getSyntheticMethod());
               }

               if (var1.hasGetter()) {
                  this.mergeGetter(var1.getGetter());
               }

               if (var1.hasSetter()) {
                  this.mergeSetter(var1.getSetter());
               }

               if (var1.hasDelegateMethod()) {
                  this.mergeDelegateMethod(var1.getDelegateMethod());
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            JvmPropertySignature var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (JvmPropertySignature)JvmProtoBuf.JvmPropertySignature.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (JvmPropertySignature)var11.getUnfinishedMessage();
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

         public Builder mergeGetter(JvmMethodSignature var1) {
            if ((this.bitField0_ & 4) == 4 && this.getter_ != JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               this.getter_ = JvmProtoBuf.JvmMethodSignature.newBuilder(this.getter_).mergeFrom(var1).buildPartial();
            } else {
               this.getter_ = var1;
            }

            this.bitField0_ |= 4;
            return this;
         }

         public Builder mergeSetter(JvmMethodSignature var1) {
            if ((this.bitField0_ & 8) == 8 && this.setter_ != JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               this.setter_ = JvmProtoBuf.JvmMethodSignature.newBuilder(this.setter_).mergeFrom(var1).buildPartial();
            } else {
               this.setter_ = var1;
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder mergeSyntheticMethod(JvmMethodSignature var1) {
            if ((this.bitField0_ & 2) == 2 && this.syntheticMethod_ != JvmProtoBuf.JvmMethodSignature.getDefaultInstance()) {
               this.syntheticMethod_ = JvmProtoBuf.JvmMethodSignature.newBuilder(this.syntheticMethod_).mergeFrom(var1).buildPartial();
            } else {
               this.syntheticMethod_ = var1;
            }

            this.bitField0_ |= 2;
            return this;
         }
      }
   }

   public static final class StringTableTypes extends GeneratedMessageLite implements JvmProtoBuf$StringTableTypesOrBuilder {
      public static Parser<StringTableTypes> PARSER = new AbstractParser<StringTableTypes>() {
         public StringTableTypes parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new StringTableTypes(var1, var2);
         }
      };
      private static final StringTableTypes defaultInstance;
      private int localNameMemoizedSerializedSize;
      private List<Integer> localName_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private List<Record> record_;
      private final ByteString unknownFields;

      static {
         StringTableTypes var0 = new StringTableTypes(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private StringTableTypes(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      StringTableTypes(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private StringTableTypes(GeneratedMessageLite.Builder var1) {
         super(var1);
         this.localNameMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      StringTableTypes(GeneratedMessageLite.Builder var1, Object var2) {
         this(var1);
      }

      private StringTableTypes(boolean var1) {
         this.localNameMemoizedSerializedSize = -1;
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = ByteString.EMPTY;
      }

      public static StringTableTypes getDefaultInstance() {
         return defaultInstance;
      }

      private void initFields() {
         this.record_ = Collections.emptyList();
         this.localName_ = Collections.emptyList();
      }

      public static Builder newBuilder() {
         return JvmProtoBuf.StringTableTypes.Builder.create();
      }

      public static Builder newBuilder(StringTableTypes var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static StringTableTypes parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (StringTableTypes)PARSER.parseDelimitedFrom(var0, var1);
      }

      public StringTableTypes getDefaultInstanceForType() {
         return defaultInstance;
      }

      public List<Integer> getLocalNameList() {
         return this.localName_;
      }

      public Parser<StringTableTypes> getParserForType() {
         return PARSER;
      }

      public List<Record> getRecordList() {
         return this.record_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var3 = 0;
            int var2 = 0;

            for(var1 = 0; var2 < this.record_.size(); ++var2) {
               var1 += CodedOutputStream.computeMessageSize(1, (MessageLite)this.record_.get(var2));
            }

            for(var2 = 0; var3 < this.localName_.size(); ++var3) {
               var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.localName_.get(var3));
            }

            var3 = var1 + var2;
            var1 = var3;
            if (!this.getLocalNameList().isEmpty()) {
               var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
            }

            this.localNameMemoizedSerializedSize = var2;
            var1 += this.unknownFields.size();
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
         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < this.record_.size(); ++var2) {
            var1.writeMessage(1, (MessageLite)this.record_.get(var2));
         }

         var2 = var3;
         if (this.getLocalNameList().size() > 0) {
            var1.writeRawVarint32(42);
            var1.writeRawVarint32(this.localNameMemoizedSerializedSize);
            var2 = var3;
         }

         while(var2 < this.localName_.size()) {
            var1.writeInt32NoTag((Integer)this.localName_.get(var2));
            ++var2;
         }

         var1.writeRawBytes(this.unknownFields);
      }

      public static final class Builder extends GeneratedMessageLite.Builder<StringTableTypes, Builder> implements JvmProtoBuf$StringTableTypesOrBuilder {
         private int bitField0_;
         private List<Integer> localName_ = Collections.emptyList();
         private List<Record> record_ = Collections.emptyList();

         private Builder() {
            this.maybeForceBuilderInitialization();
         }

         private static Builder create() {
            return new Builder();
         }

         private void ensureLocalNameIsMutable() {
            if ((this.bitField0_ & 2) != 2) {
               this.localName_ = new ArrayList(this.localName_);
               this.bitField0_ |= 2;
            }

         }

         private void ensureRecordIsMutable() {
            if ((this.bitField0_ & 1) != 1) {
               this.record_ = new ArrayList(this.record_);
               this.bitField0_ |= 1;
            }

         }

         private void maybeForceBuilderInitialization() {
         }

         public StringTableTypes build() {
            StringTableTypes var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public StringTableTypes buildPartial() {
            StringTableTypes var1 = new StringTableTypes(this);
            if ((this.bitField0_ & 1) == 1) {
               this.record_ = Collections.unmodifiableList(this.record_);
               this.bitField0_ &= -2;
            }

            var1.record_ = this.record_;
            if ((this.bitField0_ & 2) == 2) {
               this.localName_ = Collections.unmodifiableList(this.localName_);
               this.bitField0_ &= -3;
            }

            var1.localName_ = this.localName_;
            return var1;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public StringTableTypes getDefaultInstanceForType() {
            return JvmProtoBuf.StringTableTypes.getDefaultInstance();
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(StringTableTypes var1) {
            if (var1 == JvmProtoBuf.StringTableTypes.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.record_.isEmpty()) {
                  if (this.record_.isEmpty()) {
                     this.record_ = var1.record_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureRecordIsMutable();
                     this.record_.addAll(var1.record_);
                  }
               }

               if (!var1.localName_.isEmpty()) {
                  if (this.localName_.isEmpty()) {
                     this.localName_ = var1.localName_;
                     this.bitField0_ &= -3;
                  } else {
                     this.ensureLocalNameIsMutable();
                     this.localName_.addAll(var1.localName_);
                  }
               }

               this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
               return this;
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            StringTableTypes var14;
            label101: {
               InvalidProtocolBufferException var13;
               StringTableTypes var15;
               try {
                  var14 = (StringTableTypes)JvmProtoBuf.StringTableTypes.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (StringTableTypes)var11.getUnfinishedMessage();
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

      public static final class Record extends GeneratedMessageLite implements JvmProtoBuf$StringTableTypes$RecordOrBuilder {
         public static Parser<Record> PARSER = new AbstractParser<Record>() {
            public Record parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new Record(var1, var2);
            }
         };
         private static final Record defaultInstance;
         private int bitField0_;
         private byte memoizedIsInitialized;
         private int memoizedSerializedSize;
         private Operation operation_;
         private int predefinedIndex_;
         private int range_;
         private int replaceCharMemoizedSerializedSize;
         private List<Integer> replaceChar_;
         private Object string_;
         private int substringIndexMemoizedSerializedSize;
         private List<Integer> substringIndex_;
         private final ByteString unknownFields;

         static {
            Record var0 = new Record(true);
            defaultInstance = var0;
            var0.initFields();
         }

         private Record(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $FF: Couldn't be decompiled
         }

         // $FF: synthetic method
         Record(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
            this(var1, var2);
         }

         private Record(GeneratedMessageLite.Builder var1) {
            super(var1);
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = var1.getUnknownFields();
         }

         // $FF: synthetic method
         Record(GeneratedMessageLite.Builder var1, Object var2) {
            this(var1);
         }

         private Record(boolean var1) {
            this.substringIndexMemoizedSerializedSize = -1;
            this.replaceCharMemoizedSerializedSize = -1;
            this.memoizedIsInitialized = -1;
            this.memoizedSerializedSize = -1;
            this.unknownFields = ByteString.EMPTY;
         }

         public static Record getDefaultInstance() {
            return defaultInstance;
         }

         private void initFields() {
            this.range_ = 1;
            this.predefinedIndex_ = 0;
            this.string_ = "";
            this.operation_ = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
            this.substringIndex_ = Collections.emptyList();
            this.replaceChar_ = Collections.emptyList();
         }

         public static Builder newBuilder() {
            return JvmProtoBuf.StringTableTypes.Record.Builder.create();
         }

         public static Builder newBuilder(Record var0) {
            return newBuilder().mergeFrom(var0);
         }

         public Record getDefaultInstanceForType() {
            return defaultInstance;
         }

         public Operation getOperation() {
            return this.operation_;
         }

         public Parser<Record> getParserForType() {
            return PARSER;
         }

         public int getPredefinedIndex() {
            return this.predefinedIndex_;
         }

         public int getRange() {
            return this.range_;
         }

         public int getReplaceCharCount() {
            return this.replaceChar_.size();
         }

         public List<Integer> getReplaceCharList() {
            return this.replaceChar_;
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
                  var2 = CodedOutputStream.computeInt32Size(1, this.range_) + 0;
               } else {
                  var2 = 0;
               }

               var1 = var2;
               if ((this.bitField0_ & 2) == 2) {
                  var1 = var2 + CodedOutputStream.computeInt32Size(2, this.predefinedIndex_);
               }

               var2 = var1;
               if ((this.bitField0_ & 8) == 8) {
                  var2 = var1 + CodedOutputStream.computeEnumSize(3, this.operation_.getNumber());
               }

               var1 = 0;

               int var3;
               for(var3 = 0; var1 < this.substringIndex_.size(); ++var1) {
                  var3 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.substringIndex_.get(var1));
               }

               var2 += var3;
               var1 = var2;
               if (!this.getSubstringIndexList().isEmpty()) {
                  var1 = var2 + 1 + CodedOutputStream.computeInt32SizeNoTag(var3);
               }

               this.substringIndexMemoizedSerializedSize = var3;
               var2 = 0;

               for(var3 = var4; var3 < this.replaceChar_.size(); ++var3) {
                  var2 += CodedOutputStream.computeInt32SizeNoTag((Integer)this.replaceChar_.get(var3));
               }

               var3 = var1 + var2;
               var1 = var3;
               if (!this.getReplaceCharList().isEmpty()) {
                  var1 = var3 + 1 + CodedOutputStream.computeInt32SizeNoTag(var2);
               }

               this.replaceCharMemoizedSerializedSize = var2;
               var2 = var1;
               if ((this.bitField0_ & 4) == 4) {
                  var2 = var1 + CodedOutputStream.computeBytesSize(6, this.getStringBytes());
               }

               var1 = var2 + this.unknownFields.size();
               this.memoizedSerializedSize = var1;
               return var1;
            }
         }

         public String getString() {
            Object var1 = this.string_;
            if (var1 instanceof String) {
               return (String)var1;
            } else {
               ByteString var3 = (ByteString)var1;
               String var2 = var3.toStringUtf8();
               if (var3.isValidUtf8()) {
                  this.string_ = var2;
               }

               return var2;
            }
         }

         public ByteString getStringBytes() {
            Object var1 = this.string_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.string_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public int getSubstringIndexCount() {
            return this.substringIndex_.size();
         }

         public List<Integer> getSubstringIndexList() {
            return this.substringIndex_;
         }

         public boolean hasOperation() {
            boolean var1;
            if ((this.bitField0_ & 8) == 8) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasPredefinedIndex() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasRange() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasString() {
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
               var1.writeInt32(1, this.range_);
            }

            if ((this.bitField0_ & 2) == 2) {
               var1.writeInt32(2, this.predefinedIndex_);
            }

            if ((this.bitField0_ & 8) == 8) {
               var1.writeEnum(3, this.operation_.getNumber());
            }

            if (this.getSubstringIndexList().size() > 0) {
               var1.writeRawVarint32(34);
               var1.writeRawVarint32(this.substringIndexMemoizedSerializedSize);
            }

            byte var3 = 0;

            int var2;
            for(var2 = 0; var2 < this.substringIndex_.size(); ++var2) {
               var1.writeInt32NoTag((Integer)this.substringIndex_.get(var2));
            }

            var2 = var3;
            if (this.getReplaceCharList().size() > 0) {
               var1.writeRawVarint32(42);
               var1.writeRawVarint32(this.replaceCharMemoizedSerializedSize);
               var2 = var3;
            }

            while(var2 < this.replaceChar_.size()) {
               var1.writeInt32NoTag((Integer)this.replaceChar_.get(var2));
               ++var2;
            }

            if ((this.bitField0_ & 4) == 4) {
               var1.writeBytes(6, this.getStringBytes());
            }

            var1.writeRawBytes(this.unknownFields);
         }

         public static final class Builder extends GeneratedMessageLite.Builder<Record, Builder> implements JvmProtoBuf$StringTableTypes$RecordOrBuilder {
            private int bitField0_;
            private Operation operation_;
            private int predefinedIndex_;
            private int range_ = 1;
            private List<Integer> replaceChar_;
            private Object string_ = "";
            private List<Integer> substringIndex_;

            private Builder() {
               this.operation_ = JvmProtoBuf.StringTableTypes.Record.Operation.NONE;
               this.substringIndex_ = Collections.emptyList();
               this.replaceChar_ = Collections.emptyList();
               this.maybeForceBuilderInitialization();
            }

            private static Builder create() {
               return new Builder();
            }

            private void ensureReplaceCharIsMutable() {
               if ((this.bitField0_ & 32) != 32) {
                  this.replaceChar_ = new ArrayList(this.replaceChar_);
                  this.bitField0_ |= 32;
               }

            }

            private void ensureSubstringIndexIsMutable() {
               if ((this.bitField0_ & 16) != 16) {
                  this.substringIndex_ = new ArrayList(this.substringIndex_);
                  this.bitField0_ |= 16;
               }

            }

            private void maybeForceBuilderInitialization() {
            }

            public Record build() {
               Record var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public Record buildPartial() {
               Record var4 = new Record(this);
               int var3 = this.bitField0_;
               int var1 = 1;
               if ((var3 & 1) != 1) {
                  var1 = 0;
               }

               var4.range_ = this.range_;
               int var2 = var1;
               if ((var3 & 2) == 2) {
                  var2 = var1 | 2;
               }

               var4.predefinedIndex_ = this.predefinedIndex_;
               var1 = var2;
               if ((var3 & 4) == 4) {
                  var1 = var2 | 4;
               }

               var4.string_ = this.string_;
               var2 = var1;
               if ((var3 & 8) == 8) {
                  var2 = var1 | 8;
               }

               var4.operation_ = this.operation_;
               if ((this.bitField0_ & 16) == 16) {
                  this.substringIndex_ = Collections.unmodifiableList(this.substringIndex_);
                  this.bitField0_ &= -17;
               }

               var4.substringIndex_ = this.substringIndex_;
               if ((this.bitField0_ & 32) == 32) {
                  this.replaceChar_ = Collections.unmodifiableList(this.replaceChar_);
                  this.bitField0_ &= -33;
               }

               var4.replaceChar_ = this.replaceChar_;
               var4.bitField0_ = var2;
               return var4;
            }

            public Builder clone() {
               return create().mergeFrom(this.buildPartial());
            }

            public Record getDefaultInstanceForType() {
               return JvmProtoBuf.StringTableTypes.Record.getDefaultInstance();
            }

            public final boolean isInitialized() {
               return true;
            }

            public Builder mergeFrom(Record var1) {
               if (var1 == JvmProtoBuf.StringTableTypes.Record.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasRange()) {
                     this.setRange(var1.getRange());
                  }

                  if (var1.hasPredefinedIndex()) {
                     this.setPredefinedIndex(var1.getPredefinedIndex());
                  }

                  if (var1.hasString()) {
                     this.bitField0_ |= 4;
                     this.string_ = var1.string_;
                  }

                  if (var1.hasOperation()) {
                     this.setOperation(var1.getOperation());
                  }

                  if (!var1.substringIndex_.isEmpty()) {
                     if (this.substringIndex_.isEmpty()) {
                        this.substringIndex_ = var1.substringIndex_;
                        this.bitField0_ &= -17;
                     } else {
                        this.ensureSubstringIndexIsMutable();
                        this.substringIndex_.addAll(var1.substringIndex_);
                     }
                  }

                  if (!var1.replaceChar_.isEmpty()) {
                     if (this.replaceChar_.isEmpty()) {
                        this.replaceChar_ = var1.replaceChar_;
                        this.bitField0_ &= -33;
                     } else {
                        this.ensureReplaceCharIsMutable();
                        this.replaceChar_.addAll(var1.replaceChar_);
                     }
                  }

                  this.setUnknownFields(this.getUnknownFields().concat(var1.unknownFields));
                  return this;
               }
            }

            public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               Record var13;
               label101: {
                  InvalidProtocolBufferException var14;
                  try {
                     var13 = (Record)JvmProtoBuf.StringTableTypes.Record.PARSER.parsePartialFrom(var1, var2);
                     break label101;
                  } catch (InvalidProtocolBufferException var11) {
                     var14 = var11;
                     var13 = (Record)var11.getUnfinishedMessage();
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

            public Builder setOperation(Operation var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 8;
               this.operation_ = var1;
               return this;
            }

            public Builder setPredefinedIndex(int var1) {
               this.bitField0_ |= 2;
               this.predefinedIndex_ = var1;
               return this;
            }

            public Builder setRange(int var1) {
               this.bitField0_ |= 1;
               this.range_ = var1;
               return this;
            }
         }

         public static enum Operation implements Internal.EnumLite {
            private static final Operation[] $VALUES;
            DESC_TO_CLASS_ID,
            INTERNAL_TO_CLASS_ID,
            NONE;

            private static Internal.EnumLiteMap<Operation> internalValueMap;
            private final int value;

            static {
               Operation var0 = new Operation("NONE", 0, 0, 0);
               NONE = var0;
               Operation var1 = new Operation("INTERNAL_TO_CLASS_ID", 1, 1, 1);
               INTERNAL_TO_CLASS_ID = var1;
               Operation var2 = new Operation("DESC_TO_CLASS_ID", 2, 2, 2);
               DESC_TO_CLASS_ID = var2;
               $VALUES = new Operation[]{var0, var1, var2};
               internalValueMap = new Internal.EnumLiteMap<Operation>() {
                  public Operation findValueByNumber(int var1) {
                     return JvmProtoBuf.StringTableTypes.Record.Operation.valueOf(var1);
                  }
               };
            }

            private Operation(int var3, int var4) {
               this.value = var4;
            }

            public static Operation valueOf(int var0) {
               if (var0 != 0) {
                  if (var0 != 1) {
                     return var0 != 2 ? null : DESC_TO_CLASS_ID;
                  } else {
                     return INTERNAL_TO_CLASS_ID;
                  }
               } else {
                  return NONE;
               }
            }

            public final int getNumber() {
               return this.value;
            }
         }
      }
   }
}
