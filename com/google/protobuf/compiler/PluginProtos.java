package com.google.protobuf.compiler;

import com.google.protobuf.AbstractMessageLite;
import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.DescriptorProtos;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.Internal;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.LazyStringArrayList;
import com.google.protobuf.LazyStringList;
import com.google.protobuf.Message;
import com.google.protobuf.MessageLite;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.ProtocolMessageEnum;
import com.google.protobuf.ProtocolStringList;
import com.google.protobuf.RepeatedFieldBuilderV3;
import com.google.protobuf.SingleFieldBuilderV3;
import com.google.protobuf.UnknownFieldSet;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Objects;

public final class PluginProtos {
   private static Descriptors.FileDescriptor descriptor;
   private static final Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
   private static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable;
   private static final Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
   private static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable;
   private static final Descriptors.Descriptor internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
   private static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable;
   private static final Descriptors.Descriptor internal_static_google_protobuf_compiler_Version_descriptor;
   private static final GeneratedMessageV3.FieldAccessorTable internal_static_google_protobuf_compiler_Version_fieldAccessorTable;

   static {
      Descriptors.FileDescriptor var0 = DescriptorProtos.getDescriptor();
      descriptor = Descriptors.FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n%google/protobuf/compiler/plugin.proto\u0012\u0018google.protobuf.compiler\u001a google/protobuf/descriptor.proto\"F\n\u0007Version\u0012\r\n\u0005major\u0018\u0001 \u0001(\u0005\u0012\r\n\u0005minor\u0018\u0002 \u0001(\u0005\u0012\r\n\u0005patch\u0018\u0003 \u0001(\u0005\u0012\u000e\n\u0006suffix\u0018\u0004 \u0001(\t\"º\u0001\n\u0014CodeGeneratorRequest\u0012\u0018\n\u0010file_to_generate\u0018\u0001 \u0003(\t\u0012\u0011\n\tparameter\u0018\u0002 \u0001(\t\u00128\n\nproto_file\u0018\u000f \u0003(\u000b2$.google.protobuf.FileDescriptorProto\u0012;\n\u0010compiler_version\u0018\u0003 \u0001(\u000b2!.google.protobuf.compiler.Version\"Á\u0002\n\u0015CodeGeneratorResponse\u0012\r\n\u0005error\u0018\u0001 \u0001(\t\u0012\u001a\n\u0012supported_features\u0018\u0002 \u0001(\u0004\u0012B\n\u0004file\u0018\u000f \u0003(\u000b24.google.protobuf.compiler.CodeGeneratorResponse.File\u001a\u007f\n\u0004File\u0012\f\n\u0004name\u0018\u0001 \u0001(\t\u0012\u0017\n\u000finsertion_point\u0018\u0002 \u0001(\t\u0012\u000f\n\u0007content\u0018\u000f \u0001(\t\u0012?\n\u0013generated_code_info\u0018\u0010 \u0001(\u000b2\".google.protobuf.GeneratedCodeInfo\"8\n\u0007Feature\u0012\u0010\n\fFEATURE_NONE\u0010\u0000\u0012\u001b\n\u0017FEATURE_PROTO3_OPTIONAL\u0010\u0001BW\n\u001ccom.google.protobuf.compilerB\fPluginProtosZ)google.golang.org/protobuf/types/pluginpb"}, new Descriptors.FileDescriptor[]{var0});
      Descriptors.Descriptor var1 = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
      internal_static_google_protobuf_compiler_Version_descriptor = var1;
      internal_static_google_protobuf_compiler_Version_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(var1, new String[]{"Major", "Minor", "Patch", "Suffix"});
      var1 = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(1);
      internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor = var1;
      internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(var1, new String[]{"FileToGenerate", "Parameter", "ProtoFile", "CompilerVersion"});
      var1 = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(2);
      internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor = var1;
      internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(var1, new String[]{"Error", "SupportedFeatures", "File"});
      var1 = (Descriptors.Descriptor)var1.getNestedTypes().get(0);
      internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor = var1;
      internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(var1, new String[]{"Name", "InsertionPoint", "Content", "GeneratedCodeInfo"});
      DescriptorProtos.getDescriptor();
   }

   private PluginProtos() {
   }

   public static Descriptors.FileDescriptor getDescriptor() {
      return descriptor;
   }

   public static void registerAllExtensions(ExtensionRegistry var0) {
      registerAllExtensions((ExtensionRegistryLite)var0);
   }

   public static void registerAllExtensions(ExtensionRegistryLite var0) {
   }

   public static final class CodeGeneratorRequest extends GeneratedMessageV3 implements CodeGeneratorRequestOrBuilder {
      public static final int COMPILER_VERSION_FIELD_NUMBER = 3;
      private static final CodeGeneratorRequest DEFAULT_INSTANCE = new CodeGeneratorRequest();
      public static final int FILE_TO_GENERATE_FIELD_NUMBER = 1;
      public static final int PARAMETER_FIELD_NUMBER = 2;
      @Deprecated
      public static final Parser<CodeGeneratorRequest> PARSER = new AbstractParser<CodeGeneratorRequest>() {
         public CodeGeneratorRequest parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new CodeGeneratorRequest(var1, var2);
         }
      };
      public static final int PROTO_FILE_FIELD_NUMBER = 15;
      private static final long serialVersionUID = 0L;
      private int bitField0_;
      private Version compilerVersion_;
      private LazyStringList fileToGenerate_;
      private byte memoizedIsInitialized;
      private volatile Object parameter_;
      private List<DescriptorProtos.FileDescriptorProto> protoFile_;

      private CodeGeneratorRequest() {
         this.memoizedIsInitialized = -1;
         this.fileToGenerate_ = LazyStringArrayList.EMPTY;
         this.parameter_ = "";
         this.protoFile_ = Collections.emptyList();
      }

      private CodeGeneratorRequest(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      CodeGeneratorRequest(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private CodeGeneratorRequest(GeneratedMessageV3.Builder<?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
      }

      // $FF: synthetic method
      CodeGeneratorRequest(GeneratedMessageV3.Builder var1, Object var2) {
         this(var1);
      }

      public static CodeGeneratorRequest getDefaultInstance() {
         return DEFAULT_INSTANCE;
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
      }

      public static Builder newBuilder() {
         return DEFAULT_INSTANCE.toBuilder();
      }

      public static Builder newBuilder(CodeGeneratorRequest var0) {
         return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
      }

      public static CodeGeneratorRequest parseDelimitedFrom(InputStream var0) throws IOException {
         return (CodeGeneratorRequest)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
      }

      public static CodeGeneratorRequest parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (CodeGeneratorRequest)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
      }

      public static CodeGeneratorRequest parseFrom(ByteString var0) throws InvalidProtocolBufferException {
         return (CodeGeneratorRequest)PARSER.parseFrom(var0);
      }

      public static CodeGeneratorRequest parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (CodeGeneratorRequest)PARSER.parseFrom(var0, var1);
      }

      public static CodeGeneratorRequest parseFrom(CodedInputStream var0) throws IOException {
         return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static CodeGeneratorRequest parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static CodeGeneratorRequest parseFrom(InputStream var0) throws IOException {
         return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static CodeGeneratorRequest parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (CodeGeneratorRequest)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static CodeGeneratorRequest parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
         return (CodeGeneratorRequest)PARSER.parseFrom(var0);
      }

      public static CodeGeneratorRequest parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (CodeGeneratorRequest)PARSER.parseFrom(var0, var1);
      }

      public static CodeGeneratorRequest parseFrom(byte[] var0) throws InvalidProtocolBufferException {
         return (CodeGeneratorRequest)PARSER.parseFrom(var0);
      }

      public static CodeGeneratorRequest parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (CodeGeneratorRequest)PARSER.parseFrom(var0, var1);
      }

      public static Parser<CodeGeneratorRequest> parser() {
         return PARSER;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof CodeGeneratorRequest)) {
            return super.equals(var1);
         } else {
            CodeGeneratorRequest var2 = (CodeGeneratorRequest)var1;
            if (!this.getFileToGenerateList().equals(var2.getFileToGenerateList())) {
               return false;
            } else if (this.hasParameter() != var2.hasParameter()) {
               return false;
            } else if (this.hasParameter() && !this.getParameter().equals(var2.getParameter())) {
               return false;
            } else if (!this.getProtoFileList().equals(var2.getProtoFileList())) {
               return false;
            } else if (this.hasCompilerVersion() != var2.hasCompilerVersion()) {
               return false;
            } else if (this.hasCompilerVersion() && !this.getCompilerVersion().equals(var2.getCompilerVersion())) {
               return false;
            } else {
               return this.unknownFields.equals(var2.unknownFields);
            }
         }
      }

      public Version getCompilerVersion() {
         Version var2 = this.compilerVersion_;
         Version var1 = var2;
         if (var2 == null) {
            var1 = PluginProtos.Version.getDefaultInstance();
         }

         return var1;
      }

      public VersionOrBuilder getCompilerVersionOrBuilder() {
         Version var2 = this.compilerVersion_;
         Version var1 = var2;
         if (var2 == null) {
            var1 = PluginProtos.Version.getDefaultInstance();
         }

         return var1;
      }

      public CodeGeneratorRequest getDefaultInstanceForType() {
         return DEFAULT_INSTANCE;
      }

      public String getFileToGenerate(int var1) {
         return (String)this.fileToGenerate_.get(var1);
      }

      public ByteString getFileToGenerateBytes(int var1) {
         return this.fileToGenerate_.getByteString(var1);
      }

      public int getFileToGenerateCount() {
         return this.fileToGenerate_.size();
      }

      public ProtocolStringList getFileToGenerateList() {
         return this.fileToGenerate_;
      }

      public String getParameter() {
         Object var1 = this.parameter_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            ByteString var2 = (ByteString)var1;
            String var3 = var2.toStringUtf8();
            if (var2.isValidUtf8()) {
               this.parameter_ = var3;
            }

            return var3;
         }
      }

      public ByteString getParameterBytes() {
         Object var1 = this.parameter_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.parameter_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public Parser<CodeGeneratorRequest> getParserForType() {
         return PARSER;
      }

      public DescriptorProtos.FileDescriptorProto getProtoFile(int var1) {
         return (DescriptorProtos.FileDescriptorProto)this.protoFile_.get(var1);
      }

      public int getProtoFileCount() {
         return this.protoFile_.size();
      }

      public List<DescriptorProtos.FileDescriptorProto> getProtoFileList() {
         return this.protoFile_;
      }

      public DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int var1) {
         return (DescriptorProtos.FileDescriptorProtoOrBuilder)this.protoFile_.get(var1);
      }

      public List<? extends DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileOrBuilderList() {
         return this.protoFile_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSize;
         if (var1 != -1) {
            return var1;
         } else {
            byte var4 = 0;
            var1 = 0;

            int var2;
            for(var2 = 0; var1 < this.fileToGenerate_.size(); ++var1) {
               var2 += computeStringSizeNoTag(this.fileToGenerate_.getRaw(var1));
            }

            var2 = var2 + 0 + this.getFileToGenerateList().size() * 1;
            var1 = var2;
            if ((this.bitField0_ & 1) != 0) {
               var1 = var2 + GeneratedMessageV3.computeStringSize(2, this.parameter_);
            }

            int var3 = var4;
            var2 = var1;
            if ((this.bitField0_ & 2) != 0) {
               var2 = var1 + CodedOutputStream.computeMessageSize(3, this.getCompilerVersion());
               var3 = var4;
            }

            while(var3 < this.protoFile_.size()) {
               var2 += CodedOutputStream.computeMessageSize(15, (MessageLite)this.protoFile_.get(var3));
               ++var3;
            }

            var1 = var2 + this.unknownFields.getSerializedSize();
            this.memoizedSize = var1;
            return var1;
         }
      }

      public final UnknownFieldSet getUnknownFields() {
         return this.unknownFields;
      }

      public boolean hasCompilerVersion() {
         boolean var1;
         if ((this.bitField0_ & 2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasParameter() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) == 0) {
            var2 = false;
         }

         return var2;
      }

      public int hashCode() {
         if (this.memoizedHashCode != 0) {
            return this.memoizedHashCode;
         } else {
            int var2 = 779 + getDescriptor().hashCode();
            int var1 = var2;
            if (this.getFileToGenerateCount() > 0) {
               var1 = (var2 * 37 + 1) * 53 + this.getFileToGenerateList().hashCode();
            }

            var2 = var1;
            if (this.hasParameter()) {
               var2 = (var1 * 37 + 2) * 53 + this.getParameter().hashCode();
            }

            var1 = var2;
            if (this.getProtoFileCount() > 0) {
               var1 = (var2 * 37 + 15) * 53 + this.getProtoFileList().hashCode();
            }

            var2 = var1;
            if (this.hasCompilerVersion()) {
               var2 = (var1 * 37 + 3) * 53 + this.getCompilerVersion().hashCode();
            }

            var1 = var2 * 29 + this.unknownFields.hashCode();
            this.memoizedHashCode = var1;
            return var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(CodeGeneratorRequest.class, Builder.class);
      }

      public final boolean isInitialized() {
         int var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else {
            for(var1 = 0; var1 < this.getProtoFileCount(); ++var1) {
               if (!this.getProtoFile(var1).isInitialized()) {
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

      protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent var1) {
         return new Builder(var1);
      }

      protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter var1) {
         return new CodeGeneratorRequest();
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
         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < this.fileToGenerate_.size(); ++var2) {
            GeneratedMessageV3.writeString(var1, 1, this.fileToGenerate_.getRaw(var2));
         }

         if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(var1, 2, this.parameter_);
         }

         var2 = var3;
         if ((this.bitField0_ & 2) != 0) {
            var1.writeMessage(3, this.getCompilerVersion());
            var2 = var3;
         }

         while(var2 < this.protoFile_.size()) {
            var1.writeMessage(15, (MessageLite)this.protoFile_.get(var2));
            ++var2;
         }

         this.unknownFields.writeTo(var1);
      }

      public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CodeGeneratorRequestOrBuilder {
         private int bitField0_;
         private SingleFieldBuilderV3<Version, Version.Builder, VersionOrBuilder> compilerVersionBuilder_;
         private Version compilerVersion_;
         private LazyStringList fileToGenerate_;
         private Object parameter_;
         private RepeatedFieldBuilderV3<DescriptorProtos.FileDescriptorProto, DescriptorProtos.FileDescriptorProto.Builder, DescriptorProtos.FileDescriptorProtoOrBuilder> protoFileBuilder_;
         private List<DescriptorProtos.FileDescriptorProto> protoFile_;

         private Builder() {
            this.fileToGenerate_ = LazyStringArrayList.EMPTY;
            this.parameter_ = "";
            this.protoFile_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private Builder(GeneratedMessageV3.BuilderParent var1) {
            super(var1);
            this.fileToGenerate_ = LazyStringArrayList.EMPTY;
            this.parameter_ = "";
            this.protoFile_ = Collections.emptyList();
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

         private void ensureFileToGenerateIsMutable() {
            if ((this.bitField0_ & 1) == 0) {
               this.fileToGenerate_ = new LazyStringArrayList(this.fileToGenerate_);
               this.bitField0_ |= 1;
            }

         }

         private void ensureProtoFileIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
               this.protoFile_ = new ArrayList(this.protoFile_);
               this.bitField0_ |= 4;
            }

         }

         private SingleFieldBuilderV3<Version, Version.Builder, VersionOrBuilder> getCompilerVersionFieldBuilder() {
            if (this.compilerVersionBuilder_ == null) {
               this.compilerVersionBuilder_ = new SingleFieldBuilderV3(this.getCompilerVersion(), this.getParentForChildren(), this.isClean());
               this.compilerVersion_ = null;
            }

            return this.compilerVersionBuilder_;
         }

         public static final Descriptors.Descriptor getDescriptor() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
         }

         private RepeatedFieldBuilderV3<DescriptorProtos.FileDescriptorProto, DescriptorProtos.FileDescriptorProto.Builder, DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileFieldBuilder() {
            if (this.protoFileBuilder_ == null) {
               List var2 = this.protoFile_;
               boolean var1;
               if ((this.bitField0_ & 4) != 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               this.protoFileBuilder_ = new RepeatedFieldBuilderV3(var2, var1, this.getParentForChildren(), this.isClean());
               this.protoFile_ = null;
            }

            return this.protoFileBuilder_;
         }

         private void maybeForceBuilderInitialization() {
            if (PluginProtos.CodeGeneratorRequest.alwaysUseFieldBuilders) {
               this.getProtoFileFieldBuilder();
               this.getCompilerVersionFieldBuilder();
            }

         }

         public Builder addAllFileToGenerate(Iterable<String> var1) {
            this.ensureFileToGenerateIsMutable();
            AbstractMessageLite.Builder.addAll(var1, (List)this.fileToGenerate_);
            this.onChanged();
            return this;
         }

         public Builder addAllProtoFile(Iterable<? extends DescriptorProtos.FileDescriptorProto> var1) {
            RepeatedFieldBuilderV3 var2 = this.protoFileBuilder_;
            if (var2 == null) {
               this.ensureProtoFileIsMutable();
               AbstractMessageLite.Builder.addAll(var1, this.protoFile_);
               this.onChanged();
            } else {
               var2.addAllMessages(var1);
            }

            return this;
         }

         public Builder addFileToGenerate(String var1) {
            Objects.requireNonNull(var1);
            this.ensureFileToGenerateIsMutable();
            this.fileToGenerate_.add((Object)var1);
            this.onChanged();
            return this;
         }

         public Builder addFileToGenerateBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.ensureFileToGenerateIsMutable();
            this.fileToGenerate_.add(var1);
            this.onChanged();
            return this;
         }

         public Builder addProtoFile(int var1, DescriptorProtos.FileDescriptorProto.Builder var2) {
            RepeatedFieldBuilderV3 var3 = this.protoFileBuilder_;
            if (var3 == null) {
               this.ensureProtoFileIsMutable();
               this.protoFile_.add(var1, var2.build());
               this.onChanged();
            } else {
               var3.addMessage(var1, var2.build());
            }

            return this;
         }

         public Builder addProtoFile(int var1, DescriptorProtos.FileDescriptorProto var2) {
            RepeatedFieldBuilderV3 var3 = this.protoFileBuilder_;
            if (var3 == null) {
               Objects.requireNonNull(var2);
               this.ensureProtoFileIsMutable();
               this.protoFile_.add(var1, var2);
               this.onChanged();
            } else {
               var3.addMessage(var1, var2);
            }

            return this;
         }

         public Builder addProtoFile(DescriptorProtos.FileDescriptorProto.Builder var1) {
            RepeatedFieldBuilderV3 var2 = this.protoFileBuilder_;
            if (var2 == null) {
               this.ensureProtoFileIsMutable();
               this.protoFile_.add(var1.build());
               this.onChanged();
            } else {
               var2.addMessage(var1.build());
            }

            return this;
         }

         public Builder addProtoFile(DescriptorProtos.FileDescriptorProto var1) {
            RepeatedFieldBuilderV3 var2 = this.protoFileBuilder_;
            if (var2 == null) {
               Objects.requireNonNull(var1);
               this.ensureProtoFileIsMutable();
               this.protoFile_.add(var1);
               this.onChanged();
            } else {
               var2.addMessage(var1);
            }

            return this;
         }

         public DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder() {
            return (DescriptorProtos.FileDescriptorProto.Builder)this.getProtoFileFieldBuilder().addBuilder(DescriptorProtos.FileDescriptorProto.getDefaultInstance());
         }

         public DescriptorProtos.FileDescriptorProto.Builder addProtoFileBuilder(int var1) {
            return (DescriptorProtos.FileDescriptorProto.Builder)this.getProtoFileFieldBuilder().addBuilder(var1, DescriptorProtos.FileDescriptorProto.getDefaultInstance());
         }

         public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
            return (Builder)super.addRepeatedField(var1, var2);
         }

         public CodeGeneratorRequest build() {
            CodeGeneratorRequest var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public CodeGeneratorRequest buildPartial() {
            CodeGeneratorRequest var4 = new CodeGeneratorRequest(this);
            int var3 = this.bitField0_;
            if ((var3 & 1) != 0) {
               this.fileToGenerate_ = this.fileToGenerate_.getUnmodifiableView();
               this.bitField0_ &= -2;
            }

            var4.fileToGenerate_ = this.fileToGenerate_;
            byte var1;
            if ((var3 & 2) != 0) {
               var1 = 1;
            } else {
               var1 = 0;
            }

            var4.parameter_ = this.parameter_;
            RepeatedFieldBuilderV3 var5 = this.protoFileBuilder_;
            if (var5 == null) {
               if ((this.bitField0_ & 4) != 0) {
                  this.protoFile_ = Collections.unmodifiableList(this.protoFile_);
                  this.bitField0_ &= -5;
               }

               var4.protoFile_ = this.protoFile_;
            } else {
               var4.protoFile_ = var5.build();
            }

            int var2 = var1;
            if ((var3 & 8) != 0) {
               SingleFieldBuilderV3 var6 = this.compilerVersionBuilder_;
               if (var6 == null) {
                  var4.compilerVersion_ = this.compilerVersion_;
               } else {
                  var4.compilerVersion_ = (Version)var6.build();
               }

               var2 = var1 | 2;
            }

            var4.bitField0_ = var2;
            this.onBuilt();
            return var4;
         }

         public Builder clear() {
            super.clear();
            this.fileToGenerate_ = LazyStringArrayList.EMPTY;
            int var1 = this.bitField0_ & -2;
            this.bitField0_ = var1;
            this.parameter_ = "";
            this.bitField0_ = var1 & -3;
            RepeatedFieldBuilderV3 var2 = this.protoFileBuilder_;
            if (var2 == null) {
               this.protoFile_ = Collections.emptyList();
               this.bitField0_ &= -5;
            } else {
               var2.clear();
            }

            SingleFieldBuilderV3 var3 = this.compilerVersionBuilder_;
            if (var3 == null) {
               this.compilerVersion_ = null;
            } else {
               var3.clear();
            }

            this.bitField0_ &= -9;
            return this;
         }

         public Builder clearCompilerVersion() {
            SingleFieldBuilderV3 var1 = this.compilerVersionBuilder_;
            if (var1 == null) {
               this.compilerVersion_ = null;
               this.onChanged();
            } else {
               var1.clear();
            }

            this.bitField0_ &= -9;
            return this;
         }

         public Builder clearField(Descriptors.FieldDescriptor var1) {
            return (Builder)super.clearField(var1);
         }

         public Builder clearFileToGenerate() {
            this.fileToGenerate_ = LazyStringArrayList.EMPTY;
            this.bitField0_ &= -2;
            this.onChanged();
            return this;
         }

         public Builder clearOneof(Descriptors.OneofDescriptor var1) {
            return (Builder)super.clearOneof(var1);
         }

         public Builder clearParameter() {
            this.bitField0_ &= -3;
            this.parameter_ = PluginProtos.CodeGeneratorRequest.getDefaultInstance().getParameter();
            this.onChanged();
            return this;
         }

         public Builder clearProtoFile() {
            RepeatedFieldBuilderV3 var1 = this.protoFileBuilder_;
            if (var1 == null) {
               this.protoFile_ = Collections.emptyList();
               this.bitField0_ &= -5;
               this.onChanged();
            } else {
               var1.clear();
            }

            return this;
         }

         public Builder clone() {
            return (Builder)super.clone();
         }

         public Version getCompilerVersion() {
            SingleFieldBuilderV3 var1 = this.compilerVersionBuilder_;
            if (var1 == null) {
               Version var2 = this.compilerVersion_;
               Version var3 = var2;
               if (var2 == null) {
                  var3 = PluginProtos.Version.getDefaultInstance();
               }

               return var3;
            } else {
               return (Version)var1.getMessage();
            }
         }

         public Version.Builder getCompilerVersionBuilder() {
            this.bitField0_ |= 8;
            this.onChanged();
            return (Version.Builder)this.getCompilerVersionFieldBuilder().getBuilder();
         }

         public VersionOrBuilder getCompilerVersionOrBuilder() {
            SingleFieldBuilderV3 var1 = this.compilerVersionBuilder_;
            if (var1 != null) {
               return (VersionOrBuilder)var1.getMessageOrBuilder();
            } else {
               Version var2 = this.compilerVersion_;
               Version var3 = var2;
               if (var2 == null) {
                  var3 = PluginProtos.Version.getDefaultInstance();
               }

               return var3;
            }
         }

         public CodeGeneratorRequest getDefaultInstanceForType() {
            return PluginProtos.CodeGeneratorRequest.getDefaultInstance();
         }

         public Descriptors.Descriptor getDescriptorForType() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_descriptor;
         }

         public String getFileToGenerate(int var1) {
            return (String)this.fileToGenerate_.get(var1);
         }

         public ByteString getFileToGenerateBytes(int var1) {
            return this.fileToGenerate_.getByteString(var1);
         }

         public int getFileToGenerateCount() {
            return this.fileToGenerate_.size();
         }

         public ProtocolStringList getFileToGenerateList() {
            return this.fileToGenerate_.getUnmodifiableView();
         }

         public String getParameter() {
            Object var1 = this.parameter_;
            if (!(var1 instanceof String)) {
               ByteString var3 = (ByteString)var1;
               String var2 = var3.toStringUtf8();
               if (var3.isValidUtf8()) {
                  this.parameter_ = var2;
               }

               return var2;
            } else {
               return (String)var1;
            }
         }

         public ByteString getParameterBytes() {
            Object var1 = this.parameter_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.parameter_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public DescriptorProtos.FileDescriptorProto getProtoFile(int var1) {
            RepeatedFieldBuilderV3 var2 = this.protoFileBuilder_;
            return var2 == null ? (DescriptorProtos.FileDescriptorProto)this.protoFile_.get(var1) : (DescriptorProtos.FileDescriptorProto)var2.getMessage(var1);
         }

         public DescriptorProtos.FileDescriptorProto.Builder getProtoFileBuilder(int var1) {
            return (DescriptorProtos.FileDescriptorProto.Builder)this.getProtoFileFieldBuilder().getBuilder(var1);
         }

         public List<DescriptorProtos.FileDescriptorProto.Builder> getProtoFileBuilderList() {
            return this.getProtoFileFieldBuilder().getBuilderList();
         }

         public int getProtoFileCount() {
            RepeatedFieldBuilderV3 var1 = this.protoFileBuilder_;
            return var1 == null ? this.protoFile_.size() : var1.getCount();
         }

         public List<DescriptorProtos.FileDescriptorProto> getProtoFileList() {
            RepeatedFieldBuilderV3 var1 = this.protoFileBuilder_;
            return var1 == null ? Collections.unmodifiableList(this.protoFile_) : var1.getMessageList();
         }

         public DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int var1) {
            RepeatedFieldBuilderV3 var2 = this.protoFileBuilder_;
            return var2 == null ? (DescriptorProtos.FileDescriptorProtoOrBuilder)this.protoFile_.get(var1) : (DescriptorProtos.FileDescriptorProtoOrBuilder)var2.getMessageOrBuilder(var1);
         }

         public List<? extends DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileOrBuilderList() {
            RepeatedFieldBuilderV3 var1 = this.protoFileBuilder_;
            return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.protoFile_);
         }

         public boolean hasCompilerVersion() {
            boolean var1;
            if ((this.bitField0_ & 8) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasParameter() {
            boolean var1;
            if ((this.bitField0_ & 2) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorRequest_fieldAccessorTable.ensureFieldAccessorsInitialized(CodeGeneratorRequest.class, Builder.class);
         }

         public final boolean isInitialized() {
            for(int var1 = 0; var1 < this.getProtoFileCount(); ++var1) {
               if (!this.getProtoFile(var1).isInitialized()) {
                  return false;
               }
            }

            return true;
         }

         public Builder mergeCompilerVersion(Version var1) {
            SingleFieldBuilderV3 var2 = this.compilerVersionBuilder_;
            if (var2 == null) {
               label17: {
                  if ((this.bitField0_ & 8) != 0) {
                     Version var3 = this.compilerVersion_;
                     if (var3 != null && var3 != PluginProtos.Version.getDefaultInstance()) {
                        this.compilerVersion_ = PluginProtos.Version.newBuilder(this.compilerVersion_).mergeFrom(var1).buildPartial();
                        break label17;
                     }
                  }

                  this.compilerVersion_ = var1;
               }

               this.onChanged();
            } else {
               var2.mergeFrom(var1);
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            CodeGeneratorRequest var14;
            label101: {
               InvalidProtocolBufferException var13;
               CodeGeneratorRequest var15;
               try {
                  var14 = (CodeGeneratorRequest)PluginProtos.CodeGeneratorRequest.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (CodeGeneratorRequest)var11.getUnfinishedMessage();
               } finally {
                  ;
               }

               try {
                  throw var13.unwrapIOException();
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

         public Builder mergeFrom(Message var1) {
            if (var1 instanceof CodeGeneratorRequest) {
               return this.mergeFrom((CodeGeneratorRequest)var1);
            } else {
               super.mergeFrom(var1);
               return this;
            }
         }

         public Builder mergeFrom(CodeGeneratorRequest var1) {
            if (var1 == PluginProtos.CodeGeneratorRequest.getDefaultInstance()) {
               return this;
            } else {
               if (!var1.fileToGenerate_.isEmpty()) {
                  if (this.fileToGenerate_.isEmpty()) {
                     this.fileToGenerate_ = var1.fileToGenerate_;
                     this.bitField0_ &= -2;
                  } else {
                     this.ensureFileToGenerateIsMutable();
                     this.fileToGenerate_.addAll(var1.fileToGenerate_);
                  }

                  this.onChanged();
               }

               if (var1.hasParameter()) {
                  this.bitField0_ |= 2;
                  this.parameter_ = var1.parameter_;
                  this.onChanged();
               }

               if (this.protoFileBuilder_ == null) {
                  if (!var1.protoFile_.isEmpty()) {
                     if (this.protoFile_.isEmpty()) {
                        this.protoFile_ = var1.protoFile_;
                        this.bitField0_ &= -5;
                     } else {
                        this.ensureProtoFileIsMutable();
                        this.protoFile_.addAll(var1.protoFile_);
                     }

                     this.onChanged();
                  }
               } else if (!var1.protoFile_.isEmpty()) {
                  if (this.protoFileBuilder_.isEmpty()) {
                     this.protoFileBuilder_.dispose();
                     RepeatedFieldBuilderV3 var2 = null;
                     this.protoFileBuilder_ = null;
                     this.protoFile_ = var1.protoFile_;
                     this.bitField0_ &= -5;
                     if (PluginProtos.CodeGeneratorRequest.alwaysUseFieldBuilders) {
                        var2 = this.getProtoFileFieldBuilder();
                     }

                     this.protoFileBuilder_ = var2;
                  } else {
                     this.protoFileBuilder_.addAllMessages(var1.protoFile_);
                  }
               }

               if (var1.hasCompilerVersion()) {
                  this.mergeCompilerVersion(var1.getCompilerVersion());
               }

               this.mergeUnknownFields(var1.unknownFields);
               this.onChanged();
               return this;
            }
         }

         public final Builder mergeUnknownFields(UnknownFieldSet var1) {
            return (Builder)super.mergeUnknownFields(var1);
         }

         public Builder removeProtoFile(int var1) {
            RepeatedFieldBuilderV3 var2 = this.protoFileBuilder_;
            if (var2 == null) {
               this.ensureProtoFileIsMutable();
               this.protoFile_.remove(var1);
               this.onChanged();
            } else {
               var2.remove(var1);
            }

            return this;
         }

         public Builder setCompilerVersion(Version.Builder var1) {
            SingleFieldBuilderV3 var2 = this.compilerVersionBuilder_;
            if (var2 == null) {
               this.compilerVersion_ = var1.build();
               this.onChanged();
            } else {
               var2.setMessage(var1.build());
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder setCompilerVersion(Version var1) {
            SingleFieldBuilderV3 var2 = this.compilerVersionBuilder_;
            if (var2 == null) {
               Objects.requireNonNull(var1);
               this.compilerVersion_ = var1;
               this.onChanged();
            } else {
               var2.setMessage(var1);
            }

            this.bitField0_ |= 8;
            return this;
         }

         public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
            return (Builder)super.setField(var1, var2);
         }

         public Builder setFileToGenerate(int var1, String var2) {
            Objects.requireNonNull(var2);
            this.ensureFileToGenerateIsMutable();
            this.fileToGenerate_.set(var1, (Object)var2);
            this.onChanged();
            return this;
         }

         public Builder setParameter(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 2;
            this.parameter_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setParameterBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 2;
            this.parameter_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setProtoFile(int var1, DescriptorProtos.FileDescriptorProto.Builder var2) {
            RepeatedFieldBuilderV3 var3 = this.protoFileBuilder_;
            if (var3 == null) {
               this.ensureProtoFileIsMutable();
               this.protoFile_.set(var1, var2.build());
               this.onChanged();
            } else {
               var3.setMessage(var1, var2.build());
            }

            return this;
         }

         public Builder setProtoFile(int var1, DescriptorProtos.FileDescriptorProto var2) {
            RepeatedFieldBuilderV3 var3 = this.protoFileBuilder_;
            if (var3 == null) {
               Objects.requireNonNull(var2);
               this.ensureProtoFileIsMutable();
               this.protoFile_.set(var1, var2);
               this.onChanged();
            } else {
               var3.setMessage(var1, var2);
            }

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

   public interface CodeGeneratorRequestOrBuilder extends MessageOrBuilder {
      Version getCompilerVersion();

      VersionOrBuilder getCompilerVersionOrBuilder();

      String getFileToGenerate(int var1);

      ByteString getFileToGenerateBytes(int var1);

      int getFileToGenerateCount();

      List<String> getFileToGenerateList();

      String getParameter();

      ByteString getParameterBytes();

      DescriptorProtos.FileDescriptorProto getProtoFile(int var1);

      int getProtoFileCount();

      List<DescriptorProtos.FileDescriptorProto> getProtoFileList();

      DescriptorProtos.FileDescriptorProtoOrBuilder getProtoFileOrBuilder(int var1);

      List<? extends DescriptorProtos.FileDescriptorProtoOrBuilder> getProtoFileOrBuilderList();

      boolean hasCompilerVersion();

      boolean hasParameter();
   }

   public static final class CodeGeneratorResponse extends GeneratedMessageV3 implements CodeGeneratorResponseOrBuilder {
      private static final CodeGeneratorResponse DEFAULT_INSTANCE = new CodeGeneratorResponse();
      public static final int ERROR_FIELD_NUMBER = 1;
      public static final int FILE_FIELD_NUMBER = 15;
      @Deprecated
      public static final Parser<CodeGeneratorResponse> PARSER = new AbstractParser<CodeGeneratorResponse>() {
         public CodeGeneratorResponse parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new CodeGeneratorResponse(var1, var2);
         }
      };
      public static final int SUPPORTED_FEATURES_FIELD_NUMBER = 2;
      private static final long serialVersionUID = 0L;
      private int bitField0_;
      private volatile Object error_;
      private List<File> file_;
      private byte memoizedIsInitialized;
      private long supportedFeatures_;

      private CodeGeneratorResponse() {
         this.memoizedIsInitialized = -1;
         this.error_ = "";
         this.file_ = Collections.emptyList();
      }

      private CodeGeneratorResponse(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      CodeGeneratorResponse(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private CodeGeneratorResponse(GeneratedMessageV3.Builder<?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
      }

      // $FF: synthetic method
      CodeGeneratorResponse(GeneratedMessageV3.Builder var1, Object var2) {
         this(var1);
      }

      public static CodeGeneratorResponse getDefaultInstance() {
         return DEFAULT_INSTANCE;
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
      }

      public static Builder newBuilder() {
         return DEFAULT_INSTANCE.toBuilder();
      }

      public static Builder newBuilder(CodeGeneratorResponse var0) {
         return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
      }

      public static CodeGeneratorResponse parseDelimitedFrom(InputStream var0) throws IOException {
         return (CodeGeneratorResponse)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
      }

      public static CodeGeneratorResponse parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (CodeGeneratorResponse)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
      }

      public static CodeGeneratorResponse parseFrom(ByteString var0) throws InvalidProtocolBufferException {
         return (CodeGeneratorResponse)PARSER.parseFrom(var0);
      }

      public static CodeGeneratorResponse parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (CodeGeneratorResponse)PARSER.parseFrom(var0, var1);
      }

      public static CodeGeneratorResponse parseFrom(CodedInputStream var0) throws IOException {
         return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static CodeGeneratorResponse parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static CodeGeneratorResponse parseFrom(InputStream var0) throws IOException {
         return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static CodeGeneratorResponse parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (CodeGeneratorResponse)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static CodeGeneratorResponse parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
         return (CodeGeneratorResponse)PARSER.parseFrom(var0);
      }

      public static CodeGeneratorResponse parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (CodeGeneratorResponse)PARSER.parseFrom(var0, var1);
      }

      public static CodeGeneratorResponse parseFrom(byte[] var0) throws InvalidProtocolBufferException {
         return (CodeGeneratorResponse)PARSER.parseFrom(var0);
      }

      public static CodeGeneratorResponse parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (CodeGeneratorResponse)PARSER.parseFrom(var0, var1);
      }

      public static Parser<CodeGeneratorResponse> parser() {
         return PARSER;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof CodeGeneratorResponse)) {
            return super.equals(var1);
         } else {
            CodeGeneratorResponse var2 = (CodeGeneratorResponse)var1;
            if (this.hasError() != var2.hasError()) {
               return false;
            } else if (this.hasError() && !this.getError().equals(var2.getError())) {
               return false;
            } else if (this.hasSupportedFeatures() != var2.hasSupportedFeatures()) {
               return false;
            } else if (this.hasSupportedFeatures() && this.getSupportedFeatures() != var2.getSupportedFeatures()) {
               return false;
            } else if (!this.getFileList().equals(var2.getFileList())) {
               return false;
            } else {
               return this.unknownFields.equals(var2.unknownFields);
            }
         }
      }

      public CodeGeneratorResponse getDefaultInstanceForType() {
         return DEFAULT_INSTANCE;
      }

      public String getError() {
         Object var1 = this.error_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            ByteString var2 = (ByteString)var1;
            String var3 = var2.toStringUtf8();
            if (var2.isValidUtf8()) {
               this.error_ = var3;
            }

            return var3;
         }
      }

      public ByteString getErrorBytes() {
         Object var1 = this.error_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.error_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public File getFile(int var1) {
         return (File)this.file_.get(var1);
      }

      public int getFileCount() {
         return this.file_.size();
      }

      public List<File> getFileList() {
         return this.file_;
      }

      public FileOrBuilder getFileOrBuilder(int var1) {
         return (FileOrBuilder)this.file_.get(var1);
      }

      public List<? extends FileOrBuilder> getFileOrBuilderList() {
         return this.file_;
      }

      public Parser<CodeGeneratorResponse> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = this.bitField0_;
            byte var4 = 0;
            int var2;
            if ((var1 & 1) != 0) {
               var2 = GeneratedMessageV3.computeStringSize(1, this.error_) + 0;
            } else {
               var2 = 0;
            }

            var1 = var2;
            int var3 = var4;
            if ((this.bitField0_ & 2) != 0) {
               var1 = var2 + CodedOutputStream.computeUInt64Size(2, this.supportedFeatures_);
               var3 = var4;
            }

            while(var3 < this.file_.size()) {
               var1 += CodedOutputStream.computeMessageSize(15, (MessageLite)this.file_.get(var3));
               ++var3;
            }

            var1 += this.unknownFields.getSerializedSize();
            this.memoizedSize = var1;
            return var1;
         }
      }

      public long getSupportedFeatures() {
         return this.supportedFeatures_;
      }

      public final UnknownFieldSet getUnknownFields() {
         return this.unknownFields;
      }

      public boolean hasError() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) == 0) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasSupportedFeatures() {
         boolean var1;
         if ((this.bitField0_ & 2) != 0) {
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
            int var2 = 779 + getDescriptor().hashCode();
            int var1 = var2;
            if (this.hasError()) {
               var1 = (var2 * 37 + 1) * 53 + this.getError().hashCode();
            }

            var2 = var1;
            if (this.hasSupportedFeatures()) {
               var2 = (var1 * 37 + 2) * 53 + Internal.hashLong(this.getSupportedFeatures());
            }

            var1 = var2;
            if (this.getFileCount() > 0) {
               var1 = (var2 * 37 + 15) * 53 + this.getFileList().hashCode();
            }

            var1 = var1 * 29 + this.unknownFields.hashCode();
            this.memoizedHashCode = var1;
            return var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(CodeGeneratorResponse.class, Builder.class);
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
         return new CodeGeneratorResponse();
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
         if ((this.bitField0_ & 1) != 0) {
            GeneratedMessageV3.writeString(var1, 1, this.error_);
         }

         if ((this.bitField0_ & 2) != 0) {
            var1.writeUInt64(2, this.supportedFeatures_);
         }

         for(int var2 = 0; var2 < this.file_.size(); ++var2) {
            var1.writeMessage(15, (MessageLite)this.file_.get(var2));
         }

         this.unknownFields.writeTo(var1);
      }

      public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements CodeGeneratorResponseOrBuilder {
         private int bitField0_;
         private Object error_;
         private RepeatedFieldBuilderV3<File, File.Builder, FileOrBuilder> fileBuilder_;
         private List<File> file_;
         private long supportedFeatures_;

         private Builder() {
            this.error_ = "";
            this.file_ = Collections.emptyList();
            this.maybeForceBuilderInitialization();
         }

         private Builder(GeneratedMessageV3.BuilderParent var1) {
            super(var1);
            this.error_ = "";
            this.file_ = Collections.emptyList();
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

         private void ensureFileIsMutable() {
            if ((this.bitField0_ & 4) == 0) {
               this.file_ = new ArrayList(this.file_);
               this.bitField0_ |= 4;
            }

         }

         public static final Descriptors.Descriptor getDescriptor() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
         }

         private RepeatedFieldBuilderV3<File, File.Builder, FileOrBuilder> getFileFieldBuilder() {
            if (this.fileBuilder_ == null) {
               List var2 = this.file_;
               boolean var1;
               if ((this.bitField0_ & 4) != 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               this.fileBuilder_ = new RepeatedFieldBuilderV3(var2, var1, this.getParentForChildren(), this.isClean());
               this.file_ = null;
            }

            return this.fileBuilder_;
         }

         private void maybeForceBuilderInitialization() {
            if (PluginProtos.CodeGeneratorResponse.alwaysUseFieldBuilders) {
               this.getFileFieldBuilder();
            }

         }

         public Builder addAllFile(Iterable<? extends File> var1) {
            RepeatedFieldBuilderV3 var2 = this.fileBuilder_;
            if (var2 == null) {
               this.ensureFileIsMutable();
               AbstractMessageLite.Builder.addAll(var1, this.file_);
               this.onChanged();
            } else {
               var2.addAllMessages(var1);
            }

            return this;
         }

         public Builder addFile(int var1, File.Builder var2) {
            RepeatedFieldBuilderV3 var3 = this.fileBuilder_;
            if (var3 == null) {
               this.ensureFileIsMutable();
               this.file_.add(var1, var2.build());
               this.onChanged();
            } else {
               var3.addMessage(var1, var2.build());
            }

            return this;
         }

         public Builder addFile(int var1, File var2) {
            RepeatedFieldBuilderV3 var3 = this.fileBuilder_;
            if (var3 == null) {
               Objects.requireNonNull(var2);
               this.ensureFileIsMutable();
               this.file_.add(var1, var2);
               this.onChanged();
            } else {
               var3.addMessage(var1, var2);
            }

            return this;
         }

         public Builder addFile(File.Builder var1) {
            RepeatedFieldBuilderV3 var2 = this.fileBuilder_;
            if (var2 == null) {
               this.ensureFileIsMutable();
               this.file_.add(var1.build());
               this.onChanged();
            } else {
               var2.addMessage(var1.build());
            }

            return this;
         }

         public Builder addFile(File var1) {
            RepeatedFieldBuilderV3 var2 = this.fileBuilder_;
            if (var2 == null) {
               Objects.requireNonNull(var1);
               this.ensureFileIsMutable();
               this.file_.add(var1);
               this.onChanged();
            } else {
               var2.addMessage(var1);
            }

            return this;
         }

         public File.Builder addFileBuilder() {
            return (File.Builder)this.getFileFieldBuilder().addBuilder(PluginProtos.CodeGeneratorResponse.File.getDefaultInstance());
         }

         public File.Builder addFileBuilder(int var1) {
            return (File.Builder)this.getFileFieldBuilder().addBuilder(var1, PluginProtos.CodeGeneratorResponse.File.getDefaultInstance());
         }

         public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
            return (Builder)super.addRepeatedField(var1, var2);
         }

         public CodeGeneratorResponse build() {
            CodeGeneratorResponse var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public CodeGeneratorResponse buildPartial() {
            CodeGeneratorResponse var5 = new CodeGeneratorResponse(this);
            int var3 = this.bitField0_;
            byte var1;
            if ((var3 & 1) != 0) {
               var1 = 1;
            } else {
               var1 = 0;
            }

            var5.error_ = this.error_;
            int var2 = var1;
            if ((var3 & 2) != 0) {
               var5.supportedFeatures_ = this.supportedFeatures_;
               var2 = var1 | 2;
            }

            RepeatedFieldBuilderV3 var4 = this.fileBuilder_;
            if (var4 == null) {
               if ((this.bitField0_ & 4) != 0) {
                  this.file_ = Collections.unmodifiableList(this.file_);
                  this.bitField0_ &= -5;
               }

               var5.file_ = this.file_;
            } else {
               var5.file_ = var4.build();
            }

            var5.bitField0_ = var2;
            this.onBuilt();
            return var5;
         }

         public Builder clear() {
            super.clear();
            this.error_ = "";
            int var1 = this.bitField0_ & -2;
            this.bitField0_ = var1;
            this.supportedFeatures_ = 0L;
            this.bitField0_ = var1 & -3;
            RepeatedFieldBuilderV3 var2 = this.fileBuilder_;
            if (var2 == null) {
               this.file_ = Collections.emptyList();
               this.bitField0_ &= -5;
            } else {
               var2.clear();
            }

            return this;
         }

         public Builder clearError() {
            this.bitField0_ &= -2;
            this.error_ = PluginProtos.CodeGeneratorResponse.getDefaultInstance().getError();
            this.onChanged();
            return this;
         }

         public Builder clearField(Descriptors.FieldDescriptor var1) {
            return (Builder)super.clearField(var1);
         }

         public Builder clearFile() {
            RepeatedFieldBuilderV3 var1 = this.fileBuilder_;
            if (var1 == null) {
               this.file_ = Collections.emptyList();
               this.bitField0_ &= -5;
               this.onChanged();
            } else {
               var1.clear();
            }

            return this;
         }

         public Builder clearOneof(Descriptors.OneofDescriptor var1) {
            return (Builder)super.clearOneof(var1);
         }

         public Builder clearSupportedFeatures() {
            this.bitField0_ &= -3;
            this.supportedFeatures_ = 0L;
            this.onChanged();
            return this;
         }

         public Builder clone() {
            return (Builder)super.clone();
         }

         public CodeGeneratorResponse getDefaultInstanceForType() {
            return PluginProtos.CodeGeneratorResponse.getDefaultInstance();
         }

         public Descriptors.Descriptor getDescriptorForType() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_descriptor;
         }

         public String getError() {
            Object var1 = this.error_;
            if (!(var1 instanceof String)) {
               ByteString var3 = (ByteString)var1;
               String var2 = var3.toStringUtf8();
               if (var3.isValidUtf8()) {
                  this.error_ = var2;
               }

               return var2;
            } else {
               return (String)var1;
            }
         }

         public ByteString getErrorBytes() {
            Object var1 = this.error_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.error_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public File getFile(int var1) {
            RepeatedFieldBuilderV3 var2 = this.fileBuilder_;
            return var2 == null ? (File)this.file_.get(var1) : (File)var2.getMessage(var1);
         }

         public File.Builder getFileBuilder(int var1) {
            return (File.Builder)this.getFileFieldBuilder().getBuilder(var1);
         }

         public List<File.Builder> getFileBuilderList() {
            return this.getFileFieldBuilder().getBuilderList();
         }

         public int getFileCount() {
            RepeatedFieldBuilderV3 var1 = this.fileBuilder_;
            return var1 == null ? this.file_.size() : var1.getCount();
         }

         public List<File> getFileList() {
            RepeatedFieldBuilderV3 var1 = this.fileBuilder_;
            return var1 == null ? Collections.unmodifiableList(this.file_) : var1.getMessageList();
         }

         public FileOrBuilder getFileOrBuilder(int var1) {
            RepeatedFieldBuilderV3 var2 = this.fileBuilder_;
            return var2 == null ? (FileOrBuilder)this.file_.get(var1) : (FileOrBuilder)var2.getMessageOrBuilder(var1);
         }

         public List<? extends FileOrBuilder> getFileOrBuilderList() {
            RepeatedFieldBuilderV3 var1 = this.fileBuilder_;
            return var1 != null ? var1.getMessageOrBuilderList() : Collections.unmodifiableList(this.file_);
         }

         public long getSupportedFeatures() {
            return this.supportedFeatures_;
         }

         public boolean hasError() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasSupportedFeatures() {
            boolean var1;
            if ((this.bitField0_ & 2) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_fieldAccessorTable.ensureFieldAccessorsInitialized(CodeGeneratorResponse.class, Builder.class);
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            CodeGeneratorResponse var13;
            label101: {
               InvalidProtocolBufferException var14;
               try {
                  var13 = (CodeGeneratorResponse)PluginProtos.CodeGeneratorResponse.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var14 = var11;
                  var13 = (CodeGeneratorResponse)var11.getUnfinishedMessage();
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
            if (var1 instanceof CodeGeneratorResponse) {
               return this.mergeFrom((CodeGeneratorResponse)var1);
            } else {
               super.mergeFrom(var1);
               return this;
            }
         }

         public Builder mergeFrom(CodeGeneratorResponse var1) {
            if (var1 == PluginProtos.CodeGeneratorResponse.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasError()) {
                  this.bitField0_ |= 1;
                  this.error_ = var1.error_;
                  this.onChanged();
               }

               if (var1.hasSupportedFeatures()) {
                  this.setSupportedFeatures(var1.getSupportedFeatures());
               }

               if (this.fileBuilder_ == null) {
                  if (!var1.file_.isEmpty()) {
                     if (this.file_.isEmpty()) {
                        this.file_ = var1.file_;
                        this.bitField0_ &= -5;
                     } else {
                        this.ensureFileIsMutable();
                        this.file_.addAll(var1.file_);
                     }

                     this.onChanged();
                  }
               } else if (!var1.file_.isEmpty()) {
                  if (this.fileBuilder_.isEmpty()) {
                     this.fileBuilder_.dispose();
                     RepeatedFieldBuilderV3 var2 = null;
                     this.fileBuilder_ = null;
                     this.file_ = var1.file_;
                     this.bitField0_ &= -5;
                     if (PluginProtos.CodeGeneratorResponse.alwaysUseFieldBuilders) {
                        var2 = this.getFileFieldBuilder();
                     }

                     this.fileBuilder_ = var2;
                  } else {
                     this.fileBuilder_.addAllMessages(var1.file_);
                  }
               }

               this.mergeUnknownFields(var1.unknownFields);
               this.onChanged();
               return this;
            }
         }

         public final Builder mergeUnknownFields(UnknownFieldSet var1) {
            return (Builder)super.mergeUnknownFields(var1);
         }

         public Builder removeFile(int var1) {
            RepeatedFieldBuilderV3 var2 = this.fileBuilder_;
            if (var2 == null) {
               this.ensureFileIsMutable();
               this.file_.remove(var1);
               this.onChanged();
            } else {
               var2.remove(var1);
            }

            return this;
         }

         public Builder setError(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.error_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setErrorBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.error_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
            return (Builder)super.setField(var1, var2);
         }

         public Builder setFile(int var1, File.Builder var2) {
            RepeatedFieldBuilderV3 var3 = this.fileBuilder_;
            if (var3 == null) {
               this.ensureFileIsMutable();
               this.file_.set(var1, var2.build());
               this.onChanged();
            } else {
               var3.setMessage(var1, var2.build());
            }

            return this;
         }

         public Builder setFile(int var1, File var2) {
            RepeatedFieldBuilderV3 var3 = this.fileBuilder_;
            if (var3 == null) {
               Objects.requireNonNull(var2);
               this.ensureFileIsMutable();
               this.file_.set(var1, var2);
               this.onChanged();
            } else {
               var3.setMessage(var1, var2);
            }

            return this;
         }

         public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
            return (Builder)super.setRepeatedField(var1, var2, var3);
         }

         public Builder setSupportedFeatures(long var1) {
            this.bitField0_ |= 2;
            this.supportedFeatures_ = var1;
            this.onChanged();
            return this;
         }

         public final Builder setUnknownFields(UnknownFieldSet var1) {
            return (Builder)super.setUnknownFields(var1);
         }
      }

      public static enum Feature implements ProtocolMessageEnum {
         private static final Feature[] $VALUES;
         FEATURE_NONE;

         public static final int FEATURE_NONE_VALUE = 0;
         FEATURE_PROTO3_OPTIONAL;

         public static final int FEATURE_PROTO3_OPTIONAL_VALUE = 1;
         private static final Feature[] VALUES;
         private static final Internal.EnumLiteMap<Feature> internalValueMap;
         private final int value;

         static {
            Feature var1 = new Feature("FEATURE_NONE", 0, 0);
            FEATURE_NONE = var1;
            Feature var0 = new Feature("FEATURE_PROTO3_OPTIONAL", 1, 1);
            FEATURE_PROTO3_OPTIONAL = var0;
            $VALUES = new Feature[]{var1, var0};
            internalValueMap = new Internal.EnumLiteMap<Feature>() {
               public Feature findValueByNumber(int var1) {
                  return PluginProtos.CodeGeneratorResponse.Feature.forNumber(var1);
               }
            };
            VALUES = values();
         }

         private Feature(int var3) {
            this.value = var3;
         }

         public static Feature forNumber(int var0) {
            if (var0 != 0) {
               return var0 != 1 ? null : FEATURE_PROTO3_OPTIONAL;
            } else {
               return FEATURE_NONE;
            }
         }

         public static final Descriptors.EnumDescriptor getDescriptor() {
            return (Descriptors.EnumDescriptor)PluginProtos.CodeGeneratorResponse.getDescriptor().getEnumTypes().get(0);
         }

         public static Internal.EnumLiteMap<Feature> internalGetValueMap() {
            return internalValueMap;
         }

         @Deprecated
         public static Feature valueOf(int var0) {
            return forNumber(var0);
         }

         public static Feature valueOf(Descriptors.EnumValueDescriptor var0) {
            if (var0.getType() == getDescriptor()) {
               return VALUES[var0.getIndex()];
            } else {
               throw new IllegalArgumentException("EnumValueDescriptor is not for this type.");
            }
         }

         public final Descriptors.EnumDescriptor getDescriptorForType() {
            return getDescriptor();
         }

         public final int getNumber() {
            return this.value;
         }

         public final Descriptors.EnumValueDescriptor getValueDescriptor() {
            return (Descriptors.EnumValueDescriptor)getDescriptor().getValues().get(this.ordinal());
         }
      }

      public static final class File extends GeneratedMessageV3 implements FileOrBuilder {
         public static final int CONTENT_FIELD_NUMBER = 15;
         private static final File DEFAULT_INSTANCE = new File();
         public static final int GENERATED_CODE_INFO_FIELD_NUMBER = 16;
         public static final int INSERTION_POINT_FIELD_NUMBER = 2;
         public static final int NAME_FIELD_NUMBER = 1;
         @Deprecated
         public static final Parser<File> PARSER = new AbstractParser<File>() {
            public File parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new File(var1, var2);
            }
         };
         private static final long serialVersionUID = 0L;
         private int bitField0_;
         private volatile Object content_;
         private DescriptorProtos.GeneratedCodeInfo generatedCodeInfo_;
         private volatile Object insertionPoint_;
         private byte memoizedIsInitialized;
         private volatile Object name_;

         private File() {
            this.memoizedIsInitialized = -1;
            this.name_ = "";
            this.insertionPoint_ = "";
            this.content_ = "";
         }

         private File(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
            // $FF: Couldn't be decompiled
         }

         // $FF: synthetic method
         File(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
            this(var1, var2);
         }

         private File(GeneratedMessageV3.Builder<?> var1) {
            super(var1);
            this.memoizedIsInitialized = -1;
         }

         // $FF: synthetic method
         File(GeneratedMessageV3.Builder var1, Object var2) {
            this(var1);
         }

         public static File getDefaultInstance() {
            return DEFAULT_INSTANCE;
         }

         public static final Descriptors.Descriptor getDescriptor() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
         }

         public static Builder newBuilder() {
            return DEFAULT_INSTANCE.toBuilder();
         }

         public static Builder newBuilder(File var0) {
            return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
         }

         public static File parseDelimitedFrom(InputStream var0) throws IOException {
            return (File)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
         }

         public static File parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
            return (File)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
         }

         public static File parseFrom(ByteString var0) throws InvalidProtocolBufferException {
            return (File)PARSER.parseFrom(var0);
         }

         public static File parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
            return (File)PARSER.parseFrom(var0, var1);
         }

         public static File parseFrom(CodedInputStream var0) throws IOException {
            return (File)GeneratedMessageV3.parseWithIOException(PARSER, var0);
         }

         public static File parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
            return (File)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
         }

         public static File parseFrom(InputStream var0) throws IOException {
            return (File)GeneratedMessageV3.parseWithIOException(PARSER, var0);
         }

         public static File parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
            return (File)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
         }

         public static File parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
            return (File)PARSER.parseFrom(var0);
         }

         public static File parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
            return (File)PARSER.parseFrom(var0, var1);
         }

         public static File parseFrom(byte[] var0) throws InvalidProtocolBufferException {
            return (File)PARSER.parseFrom(var0);
         }

         public static File parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
            return (File)PARSER.parseFrom(var0, var1);
         }

         public static Parser<File> parser() {
            return PARSER;
         }

         public boolean equals(Object var1) {
            if (var1 == this) {
               return true;
            } else if (!(var1 instanceof File)) {
               return super.equals(var1);
            } else {
               File var2 = (File)var1;
               if (this.hasName() != var2.hasName()) {
                  return false;
               } else if (this.hasName() && !this.getName().equals(var2.getName())) {
                  return false;
               } else if (this.hasInsertionPoint() != var2.hasInsertionPoint()) {
                  return false;
               } else if (this.hasInsertionPoint() && !this.getInsertionPoint().equals(var2.getInsertionPoint())) {
                  return false;
               } else if (this.hasContent() != var2.hasContent()) {
                  return false;
               } else if (this.hasContent() && !this.getContent().equals(var2.getContent())) {
                  return false;
               } else if (this.hasGeneratedCodeInfo() != var2.hasGeneratedCodeInfo()) {
                  return false;
               } else if (this.hasGeneratedCodeInfo() && !this.getGeneratedCodeInfo().equals(var2.getGeneratedCodeInfo())) {
                  return false;
               } else {
                  return this.unknownFields.equals(var2.unknownFields);
               }
            }
         }

         public String getContent() {
            Object var1 = this.content_;
            if (var1 instanceof String) {
               return (String)var1;
            } else {
               ByteString var2 = (ByteString)var1;
               String var3 = var2.toStringUtf8();
               if (var2.isValidUtf8()) {
                  this.content_ = var3;
               }

               return var3;
            }
         }

         public ByteString getContentBytes() {
            Object var1 = this.content_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.content_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public File getDefaultInstanceForType() {
            return DEFAULT_INSTANCE;
         }

         public DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo() {
            DescriptorProtos.GeneratedCodeInfo var2 = this.generatedCodeInfo_;
            DescriptorProtos.GeneratedCodeInfo var1 = var2;
            if (var2 == null) {
               var1 = DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
            }

            return var1;
         }

         public DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder() {
            DescriptorProtos.GeneratedCodeInfo var2 = this.generatedCodeInfo_;
            DescriptorProtos.GeneratedCodeInfo var1 = var2;
            if (var2 == null) {
               var1 = DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
            }

            return var1;
         }

         public String getInsertionPoint() {
            Object var1 = this.insertionPoint_;
            if (var1 instanceof String) {
               return (String)var1;
            } else {
               ByteString var2 = (ByteString)var1;
               String var3 = var2.toStringUtf8();
               if (var2.isValidUtf8()) {
                  this.insertionPoint_ = var3;
               }

               return var3;
            }
         }

         public ByteString getInsertionPointBytes() {
            Object var1 = this.insertionPoint_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.insertionPoint_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public String getName() {
            Object var1 = this.name_;
            if (var1 instanceof String) {
               return (String)var1;
            } else {
               ByteString var2 = (ByteString)var1;
               String var3 = var2.toStringUtf8();
               if (var2.isValidUtf8()) {
                  this.name_ = var3;
               }

               return var3;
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

         public Parser<File> getParserForType() {
            return PARSER;
         }

         public int getSerializedSize() {
            int var1 = this.memoizedSize;
            if (var1 != -1) {
               return var1;
            } else {
               int var2 = 0;
               if ((this.bitField0_ & 1) != 0) {
                  var2 = 0 + GeneratedMessageV3.computeStringSize(1, this.name_);
               }

               var1 = var2;
               if ((this.bitField0_ & 2) != 0) {
                  var1 = var2 + GeneratedMessageV3.computeStringSize(2, this.insertionPoint_);
               }

               var2 = var1;
               if ((this.bitField0_ & 4) != 0) {
                  var2 = var1 + GeneratedMessageV3.computeStringSize(15, this.content_);
               }

               var1 = var2;
               if ((this.bitField0_ & 8) != 0) {
                  var1 = var2 + CodedOutputStream.computeMessageSize(16, this.getGeneratedCodeInfo());
               }

               var1 += this.unknownFields.getSerializedSize();
               this.memoizedSize = var1;
               return var1;
            }
         }

         public final UnknownFieldSet getUnknownFields() {
            return this.unknownFields;
         }

         public boolean hasContent() {
            boolean var1;
            if ((this.bitField0_ & 4) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasGeneratedCodeInfo() {
            boolean var1;
            if ((this.bitField0_ & 8) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasInsertionPoint() {
            boolean var1;
            if ((this.bitField0_ & 2) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasName() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            return var2;
         }

         public int hashCode() {
            if (this.memoizedHashCode != 0) {
               return this.memoizedHashCode;
            } else {
               int var2 = 779 + getDescriptor().hashCode();
               int var1 = var2;
               if (this.hasName()) {
                  var1 = (var2 * 37 + 1) * 53 + this.getName().hashCode();
               }

               var2 = var1;
               if (this.hasInsertionPoint()) {
                  var2 = (var1 * 37 + 2) * 53 + this.getInsertionPoint().hashCode();
               }

               var1 = var2;
               if (this.hasContent()) {
                  var1 = (var2 * 37 + 15) * 53 + this.getContent().hashCode();
               }

               var2 = var1;
               if (this.hasGeneratedCodeInfo()) {
                  var2 = (var1 * 37 + 16) * 53 + this.getGeneratedCodeInfo().hashCode();
               }

               var1 = var2 * 29 + this.unknownFields.hashCode();
               this.memoizedHashCode = var1;
               return var1;
            }
         }

         protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable.ensureFieldAccessorsInitialized(File.class, Builder.class);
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
            return new File();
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
            if ((this.bitField0_ & 1) != 0) {
               GeneratedMessageV3.writeString(var1, 1, this.name_);
            }

            if ((this.bitField0_ & 2) != 0) {
               GeneratedMessageV3.writeString(var1, 2, this.insertionPoint_);
            }

            if ((this.bitField0_ & 4) != 0) {
               GeneratedMessageV3.writeString(var1, 15, this.content_);
            }

            if ((this.bitField0_ & 8) != 0) {
               var1.writeMessage(16, this.getGeneratedCodeInfo());
            }

            this.unknownFields.writeTo(var1);
         }

         public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements FileOrBuilder {
            private int bitField0_;
            private Object content_;
            private SingleFieldBuilderV3<DescriptorProtos.GeneratedCodeInfo, DescriptorProtos.GeneratedCodeInfo.Builder, DescriptorProtos.GeneratedCodeInfoOrBuilder> generatedCodeInfoBuilder_;
            private DescriptorProtos.GeneratedCodeInfo generatedCodeInfo_;
            private Object insertionPoint_;
            private Object name_;

            private Builder() {
               this.name_ = "";
               this.insertionPoint_ = "";
               this.content_ = "";
               this.maybeForceBuilderInitialization();
            }

            private Builder(GeneratedMessageV3.BuilderParent var1) {
               super(var1);
               this.name_ = "";
               this.insertionPoint_ = "";
               this.content_ = "";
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
               return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
            }

            private SingleFieldBuilderV3<DescriptorProtos.GeneratedCodeInfo, DescriptorProtos.GeneratedCodeInfo.Builder, DescriptorProtos.GeneratedCodeInfoOrBuilder> getGeneratedCodeInfoFieldBuilder() {
               if (this.generatedCodeInfoBuilder_ == null) {
                  this.generatedCodeInfoBuilder_ = new SingleFieldBuilderV3(this.getGeneratedCodeInfo(), this.getParentForChildren(), this.isClean());
                  this.generatedCodeInfo_ = null;
               }

               return this.generatedCodeInfoBuilder_;
            }

            private void maybeForceBuilderInitialization() {
               if (PluginProtos.CodeGeneratorResponse.File.alwaysUseFieldBuilders) {
                  this.getGeneratedCodeInfoFieldBuilder();
               }

            }

            public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
               return (Builder)super.addRepeatedField(var1, var2);
            }

            public File build() {
               File var1 = this.buildPartial();
               if (var1.isInitialized()) {
                  return var1;
               } else {
                  throw newUninitializedMessageException(var1);
               }
            }

            public File buildPartial() {
               File var4 = new File(this);
               int var3 = this.bitField0_;
               int var1;
               if ((var3 & 1) != 0) {
                  var1 = 1;
               } else {
                  var1 = 0;
               }

               var4.name_ = this.name_;
               int var2 = var1;
               if ((var3 & 2) != 0) {
                  var2 = var1 | 2;
               }

               var4.insertionPoint_ = this.insertionPoint_;
               var1 = var2;
               if ((var3 & 4) != 0) {
                  var1 = var2 | 4;
               }

               var4.content_ = this.content_;
               var2 = var1;
               if ((var3 & 8) != 0) {
                  SingleFieldBuilderV3 var5 = this.generatedCodeInfoBuilder_;
                  if (var5 == null) {
                     var4.generatedCodeInfo_ = this.generatedCodeInfo_;
                  } else {
                     var4.generatedCodeInfo_ = (DescriptorProtos.GeneratedCodeInfo)var5.build();
                  }

                  var2 = var1 | 8;
               }

               var4.bitField0_ = var2;
               this.onBuilt();
               return var4;
            }

            public Builder clear() {
               super.clear();
               this.name_ = "";
               int var1 = this.bitField0_ & -2;
               this.bitField0_ = var1;
               this.insertionPoint_ = "";
               var1 &= -3;
               this.bitField0_ = var1;
               this.content_ = "";
               this.bitField0_ = var1 & -5;
               SingleFieldBuilderV3 var2 = this.generatedCodeInfoBuilder_;
               if (var2 == null) {
                  this.generatedCodeInfo_ = null;
               } else {
                  var2.clear();
               }

               this.bitField0_ &= -9;
               return this;
            }

            public Builder clearContent() {
               this.bitField0_ &= -5;
               this.content_ = PluginProtos.CodeGeneratorResponse.File.getDefaultInstance().getContent();
               this.onChanged();
               return this;
            }

            public Builder clearField(Descriptors.FieldDescriptor var1) {
               return (Builder)super.clearField(var1);
            }

            public Builder clearGeneratedCodeInfo() {
               SingleFieldBuilderV3 var1 = this.generatedCodeInfoBuilder_;
               if (var1 == null) {
                  this.generatedCodeInfo_ = null;
                  this.onChanged();
               } else {
                  var1.clear();
               }

               this.bitField0_ &= -9;
               return this;
            }

            public Builder clearInsertionPoint() {
               this.bitField0_ &= -3;
               this.insertionPoint_ = PluginProtos.CodeGeneratorResponse.File.getDefaultInstance().getInsertionPoint();
               this.onChanged();
               return this;
            }

            public Builder clearName() {
               this.bitField0_ &= -2;
               this.name_ = PluginProtos.CodeGeneratorResponse.File.getDefaultInstance().getName();
               this.onChanged();
               return this;
            }

            public Builder clearOneof(Descriptors.OneofDescriptor var1) {
               return (Builder)super.clearOneof(var1);
            }

            public Builder clone() {
               return (Builder)super.clone();
            }

            public String getContent() {
               Object var1 = this.content_;
               if (!(var1 instanceof String)) {
                  ByteString var3 = (ByteString)var1;
                  String var2 = var3.toStringUtf8();
                  if (var3.isValidUtf8()) {
                     this.content_ = var2;
                  }

                  return var2;
               } else {
                  return (String)var1;
               }
            }

            public ByteString getContentBytes() {
               Object var1 = this.content_;
               if (var1 instanceof String) {
                  ByteString var2 = ByteString.copyFromUtf8((String)var1);
                  this.content_ = var2;
                  return var2;
               } else {
                  return (ByteString)var1;
               }
            }

            public File getDefaultInstanceForType() {
               return PluginProtos.CodeGeneratorResponse.File.getDefaultInstance();
            }

            public Descriptors.Descriptor getDescriptorForType() {
               return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_descriptor;
            }

            public DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo() {
               SingleFieldBuilderV3 var1 = this.generatedCodeInfoBuilder_;
               if (var1 == null) {
                  DescriptorProtos.GeneratedCodeInfo var2 = this.generatedCodeInfo_;
                  DescriptorProtos.GeneratedCodeInfo var3 = var2;
                  if (var2 == null) {
                     var3 = DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
                  }

                  return var3;
               } else {
                  return (DescriptorProtos.GeneratedCodeInfo)var1.getMessage();
               }
            }

            public DescriptorProtos.GeneratedCodeInfo.Builder getGeneratedCodeInfoBuilder() {
               this.bitField0_ |= 8;
               this.onChanged();
               return (DescriptorProtos.GeneratedCodeInfo.Builder)this.getGeneratedCodeInfoFieldBuilder().getBuilder();
            }

            public DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder() {
               SingleFieldBuilderV3 var1 = this.generatedCodeInfoBuilder_;
               if (var1 != null) {
                  return (DescriptorProtos.GeneratedCodeInfoOrBuilder)var1.getMessageOrBuilder();
               } else {
                  DescriptorProtos.GeneratedCodeInfo var2 = this.generatedCodeInfo_;
                  DescriptorProtos.GeneratedCodeInfo var3 = var2;
                  if (var2 == null) {
                     var3 = DescriptorProtos.GeneratedCodeInfo.getDefaultInstance();
                  }

                  return var3;
               }
            }

            public String getInsertionPoint() {
               Object var1 = this.insertionPoint_;
               if (!(var1 instanceof String)) {
                  ByteString var2 = (ByteString)var1;
                  String var3 = var2.toStringUtf8();
                  if (var2.isValidUtf8()) {
                     this.insertionPoint_ = var3;
                  }

                  return var3;
               } else {
                  return (String)var1;
               }
            }

            public ByteString getInsertionPointBytes() {
               Object var1 = this.insertionPoint_;
               if (var1 instanceof String) {
                  ByteString var2 = ByteString.copyFromUtf8((String)var1);
                  this.insertionPoint_ = var2;
                  return var2;
               } else {
                  return (ByteString)var1;
               }
            }

            public String getName() {
               Object var1 = this.name_;
               if (!(var1 instanceof String)) {
                  ByteString var2 = (ByteString)var1;
                  String var3 = var2.toStringUtf8();
                  if (var2.isValidUtf8()) {
                     this.name_ = var3;
                  }

                  return var3;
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

            public boolean hasContent() {
               boolean var1;
               if ((this.bitField0_ & 4) != 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasGeneratedCodeInfo() {
               boolean var1;
               if ((this.bitField0_ & 8) != 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasInsertionPoint() {
               boolean var1;
               if ((this.bitField0_ & 2) != 0) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               return var1;
            }

            public boolean hasName() {
               int var1 = this.bitField0_;
               boolean var2 = true;
               if ((var1 & 1) == 0) {
                  var2 = false;
               }

               return var2;
            }

            protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
               return PluginProtos.internal_static_google_protobuf_compiler_CodeGeneratorResponse_File_fieldAccessorTable.ensureFieldAccessorsInitialized(File.class, Builder.class);
            }

            public final boolean isInitialized() {
               return true;
            }

            public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
               Object var3 = null;

               File var14;
               label101: {
                  InvalidProtocolBufferException var13;
                  File var15;
                  try {
                     var14 = (File)PluginProtos.CodeGeneratorResponse.File.PARSER.parsePartialFrom(var1, var2);
                     break label101;
                  } catch (InvalidProtocolBufferException var11) {
                     var13 = var11;
                     var15 = (File)var11.getUnfinishedMessage();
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
               if (var1 instanceof File) {
                  return this.mergeFrom((File)var1);
               } else {
                  super.mergeFrom(var1);
                  return this;
               }
            }

            public Builder mergeFrom(File var1) {
               if (var1 == PluginProtos.CodeGeneratorResponse.File.getDefaultInstance()) {
                  return this;
               } else {
                  if (var1.hasName()) {
                     this.bitField0_ |= 1;
                     this.name_ = var1.name_;
                     this.onChanged();
                  }

                  if (var1.hasInsertionPoint()) {
                     this.bitField0_ |= 2;
                     this.insertionPoint_ = var1.insertionPoint_;
                     this.onChanged();
                  }

                  if (var1.hasContent()) {
                     this.bitField0_ |= 4;
                     this.content_ = var1.content_;
                     this.onChanged();
                  }

                  if (var1.hasGeneratedCodeInfo()) {
                     this.mergeGeneratedCodeInfo(var1.getGeneratedCodeInfo());
                  }

                  this.mergeUnknownFields(var1.unknownFields);
                  this.onChanged();
                  return this;
               }
            }

            public Builder mergeGeneratedCodeInfo(DescriptorProtos.GeneratedCodeInfo var1) {
               SingleFieldBuilderV3 var2 = this.generatedCodeInfoBuilder_;
               if (var2 == null) {
                  label17: {
                     if ((this.bitField0_ & 8) != 0) {
                        DescriptorProtos.GeneratedCodeInfo var3 = this.generatedCodeInfo_;
                        if (var3 != null && var3 != DescriptorProtos.GeneratedCodeInfo.getDefaultInstance()) {
                           this.generatedCodeInfo_ = DescriptorProtos.GeneratedCodeInfo.newBuilder(this.generatedCodeInfo_).mergeFrom(var1).buildPartial();
                           break label17;
                        }
                     }

                     this.generatedCodeInfo_ = var1;
                  }

                  this.onChanged();
               } else {
                  var2.mergeFrom(var1);
               }

               this.bitField0_ |= 8;
               return this;
            }

            public final Builder mergeUnknownFields(UnknownFieldSet var1) {
               return (Builder)super.mergeUnknownFields(var1);
            }

            public Builder setContent(String var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 4;
               this.content_ = var1;
               this.onChanged();
               return this;
            }

            public Builder setContentBytes(ByteString var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 4;
               this.content_ = var1;
               this.onChanged();
               return this;
            }

            public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
               return (Builder)super.setField(var1, var2);
            }

            public Builder setGeneratedCodeInfo(DescriptorProtos.GeneratedCodeInfo.Builder var1) {
               SingleFieldBuilderV3 var2 = this.generatedCodeInfoBuilder_;
               if (var2 == null) {
                  this.generatedCodeInfo_ = var1.build();
                  this.onChanged();
               } else {
                  var2.setMessage(var1.build());
               }

               this.bitField0_ |= 8;
               return this;
            }

            public Builder setGeneratedCodeInfo(DescriptorProtos.GeneratedCodeInfo var1) {
               SingleFieldBuilderV3 var2 = this.generatedCodeInfoBuilder_;
               if (var2 == null) {
                  Objects.requireNonNull(var1);
                  this.generatedCodeInfo_ = var1;
                  this.onChanged();
               } else {
                  var2.setMessage(var1);
               }

               this.bitField0_ |= 8;
               return this;
            }

            public Builder setInsertionPoint(String var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 2;
               this.insertionPoint_ = var1;
               this.onChanged();
               return this;
            }

            public Builder setInsertionPointBytes(ByteString var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 2;
               this.insertionPoint_ = var1;
               this.onChanged();
               return this;
            }

            public Builder setName(String var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 1;
               this.name_ = var1;
               this.onChanged();
               return this;
            }

            public Builder setNameBytes(ByteString var1) {
               Objects.requireNonNull(var1);
               this.bitField0_ |= 1;
               this.name_ = var1;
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

      public interface FileOrBuilder extends MessageOrBuilder {
         String getContent();

         ByteString getContentBytes();

         DescriptorProtos.GeneratedCodeInfo getGeneratedCodeInfo();

         DescriptorProtos.GeneratedCodeInfoOrBuilder getGeneratedCodeInfoOrBuilder();

         String getInsertionPoint();

         ByteString getInsertionPointBytes();

         String getName();

         ByteString getNameBytes();

         boolean hasContent();

         boolean hasGeneratedCodeInfo();

         boolean hasInsertionPoint();

         boolean hasName();
      }
   }

   public interface CodeGeneratorResponseOrBuilder extends MessageOrBuilder {
      String getError();

      ByteString getErrorBytes();

      CodeGeneratorResponse.File getFile(int var1);

      int getFileCount();

      List<CodeGeneratorResponse.File> getFileList();

      CodeGeneratorResponse.FileOrBuilder getFileOrBuilder(int var1);

      List<? extends CodeGeneratorResponse.FileOrBuilder> getFileOrBuilderList();

      long getSupportedFeatures();

      boolean hasError();

      boolean hasSupportedFeatures();
   }

   public static final class Version extends GeneratedMessageV3 implements VersionOrBuilder {
      private static final Version DEFAULT_INSTANCE = new Version();
      public static final int MAJOR_FIELD_NUMBER = 1;
      public static final int MINOR_FIELD_NUMBER = 2;
      @Deprecated
      public static final Parser<Version> PARSER = new AbstractParser<Version>() {
         public Version parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new Version(var1, var2);
         }
      };
      public static final int PATCH_FIELD_NUMBER = 3;
      public static final int SUFFIX_FIELD_NUMBER = 4;
      private static final long serialVersionUID = 0L;
      private int bitField0_;
      private int major_;
      private byte memoizedIsInitialized;
      private int minor_;
      private int patch_;
      private volatile Object suffix_;

      private Version() {
         this.memoizedIsInitialized = -1;
         this.suffix_ = "";
      }

      private Version(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      Version(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private Version(GeneratedMessageV3.Builder<?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
      }

      // $FF: synthetic method
      Version(GeneratedMessageV3.Builder var1, Object var2) {
         this(var1);
      }

      public static Version getDefaultInstance() {
         return DEFAULT_INSTANCE;
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
      }

      public static Builder newBuilder() {
         return DEFAULT_INSTANCE.toBuilder();
      }

      public static Builder newBuilder(Version var0) {
         return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
      }

      public static Version parseDelimitedFrom(InputStream var0) throws IOException {
         return (Version)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
      }

      public static Version parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (Version)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
      }

      public static Version parseFrom(ByteString var0) throws InvalidProtocolBufferException {
         return (Version)PARSER.parseFrom(var0);
      }

      public static Version parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (Version)PARSER.parseFrom(var0, var1);
      }

      public static Version parseFrom(CodedInputStream var0) throws IOException {
         return (Version)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static Version parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (Version)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static Version parseFrom(InputStream var0) throws IOException {
         return (Version)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static Version parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (Version)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static Version parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
         return (Version)PARSER.parseFrom(var0);
      }

      public static Version parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (Version)PARSER.parseFrom(var0, var1);
      }

      public static Version parseFrom(byte[] var0) throws InvalidProtocolBufferException {
         return (Version)PARSER.parseFrom(var0);
      }

      public static Version parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (Version)PARSER.parseFrom(var0, var1);
      }

      public static Parser<Version> parser() {
         return PARSER;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof Version)) {
            return super.equals(var1);
         } else {
            Version var2 = (Version)var1;
            if (this.hasMajor() != var2.hasMajor()) {
               return false;
            } else if (this.hasMajor() && this.getMajor() != var2.getMajor()) {
               return false;
            } else if (this.hasMinor() != var2.hasMinor()) {
               return false;
            } else if (this.hasMinor() && this.getMinor() != var2.getMinor()) {
               return false;
            } else if (this.hasPatch() != var2.hasPatch()) {
               return false;
            } else if (this.hasPatch() && this.getPatch() != var2.getPatch()) {
               return false;
            } else if (this.hasSuffix() != var2.hasSuffix()) {
               return false;
            } else if (this.hasSuffix() && !this.getSuffix().equals(var2.getSuffix())) {
               return false;
            } else {
               return this.unknownFields.equals(var2.unknownFields);
            }
         }
      }

      public Version getDefaultInstanceForType() {
         return DEFAULT_INSTANCE;
      }

      public int getMajor() {
         return this.major_;
      }

      public int getMinor() {
         return this.minor_;
      }

      public Parser<Version> getParserForType() {
         return PARSER;
      }

      public int getPatch() {
         return this.patch_;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;
            if ((this.bitField0_ & 1) != 0) {
               var2 = 0 + CodedOutputStream.computeInt32Size(1, this.major_);
            }

            var1 = var2;
            if ((this.bitField0_ & 2) != 0) {
               var1 = var2 + CodedOutputStream.computeInt32Size(2, this.minor_);
            }

            var2 = var1;
            if ((this.bitField0_ & 4) != 0) {
               var2 = var1 + CodedOutputStream.computeInt32Size(3, this.patch_);
            }

            var1 = var2;
            if ((this.bitField0_ & 8) != 0) {
               var1 = var2 + GeneratedMessageV3.computeStringSize(4, this.suffix_);
            }

            var1 += this.unknownFields.getSerializedSize();
            this.memoizedSize = var1;
            return var1;
         }
      }

      public String getSuffix() {
         Object var1 = this.suffix_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            ByteString var2 = (ByteString)var1;
            String var3 = var2.toStringUtf8();
            if (var2.isValidUtf8()) {
               this.suffix_ = var3;
            }

            return var3;
         }
      }

      public ByteString getSuffixBytes() {
         Object var1 = this.suffix_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.suffix_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public final UnknownFieldSet getUnknownFields() {
         return this.unknownFields;
      }

      public boolean hasMajor() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) == 0) {
            var2 = false;
         }

         return var2;
      }

      public boolean hasMinor() {
         boolean var1;
         if ((this.bitField0_ & 2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasPatch() {
         boolean var1;
         if ((this.bitField0_ & 4) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasSuffix() {
         boolean var1;
         if ((this.bitField0_ & 8) != 0) {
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
            int var2 = 779 + getDescriptor().hashCode();
            int var1 = var2;
            if (this.hasMajor()) {
               var1 = (var2 * 37 + 1) * 53 + this.getMajor();
            }

            var2 = var1;
            if (this.hasMinor()) {
               var2 = (var1 * 37 + 2) * 53 + this.getMinor();
            }

            var1 = var2;
            if (this.hasPatch()) {
               var1 = (var2 * 37 + 3) * 53 + this.getPatch();
            }

            var2 = var1;
            if (this.hasSuffix()) {
               var2 = (var1 * 37 + 4) * 53 + this.getSuffix().hashCode();
            }

            var1 = var2 * 29 + this.unknownFields.hashCode();
            this.memoizedHashCode = var1;
            return var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return PluginProtos.internal_static_google_protobuf_compiler_Version_fieldAccessorTable.ensureFieldAccessorsInitialized(Version.class, Builder.class);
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
         return new Version();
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
         if ((this.bitField0_ & 1) != 0) {
            var1.writeInt32(1, this.major_);
         }

         if ((this.bitField0_ & 2) != 0) {
            var1.writeInt32(2, this.minor_);
         }

         if ((this.bitField0_ & 4) != 0) {
            var1.writeInt32(3, this.patch_);
         }

         if ((this.bitField0_ & 8) != 0) {
            GeneratedMessageV3.writeString(var1, 4, this.suffix_);
         }

         this.unknownFields.writeTo(var1);
      }

      public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements VersionOrBuilder {
         private int bitField0_;
         private int major_;
         private int minor_;
         private int patch_;
         private Object suffix_;

         private Builder() {
            this.suffix_ = "";
            this.maybeForceBuilderInitialization();
         }

         private Builder(GeneratedMessageV3.BuilderParent var1) {
            super(var1);
            this.suffix_ = "";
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
            return PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
         }

         private void maybeForceBuilderInitialization() {
            PluginProtos.Version.alwaysUseFieldBuilders;
         }

         public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
            return (Builder)super.addRepeatedField(var1, var2);
         }

         public Version build() {
            Version var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public Version buildPartial() {
            Version var4 = new Version(this);
            int var3 = this.bitField0_;
            int var1;
            if ((var3 & 1) != 0) {
               var4.major_ = this.major_;
               var1 = 1;
            } else {
               var1 = 0;
            }

            int var2 = var1;
            if ((var3 & 2) != 0) {
               var4.minor_ = this.minor_;
               var2 = var1 | 2;
            }

            var1 = var2;
            if ((var3 & 4) != 0) {
               var4.patch_ = this.patch_;
               var1 = var2 | 4;
            }

            var2 = var1;
            if ((var3 & 8) != 0) {
               var2 = var1 | 8;
            }

            var4.suffix_ = this.suffix_;
            var4.bitField0_ = var2;
            this.onBuilt();
            return var4;
         }

         public Builder clear() {
            super.clear();
            this.major_ = 0;
            int var1 = this.bitField0_ & -2;
            this.bitField0_ = var1;
            this.minor_ = 0;
            var1 &= -3;
            this.bitField0_ = var1;
            this.patch_ = 0;
            var1 &= -5;
            this.bitField0_ = var1;
            this.suffix_ = "";
            this.bitField0_ = var1 & -9;
            return this;
         }

         public Builder clearField(Descriptors.FieldDescriptor var1) {
            return (Builder)super.clearField(var1);
         }

         public Builder clearMajor() {
            this.bitField0_ &= -2;
            this.major_ = 0;
            this.onChanged();
            return this;
         }

         public Builder clearMinor() {
            this.bitField0_ &= -3;
            this.minor_ = 0;
            this.onChanged();
            return this;
         }

         public Builder clearOneof(Descriptors.OneofDescriptor var1) {
            return (Builder)super.clearOneof(var1);
         }

         public Builder clearPatch() {
            this.bitField0_ &= -5;
            this.patch_ = 0;
            this.onChanged();
            return this;
         }

         public Builder clearSuffix() {
            this.bitField0_ &= -9;
            this.suffix_ = PluginProtos.Version.getDefaultInstance().getSuffix();
            this.onChanged();
            return this;
         }

         public Builder clone() {
            return (Builder)super.clone();
         }

         public Version getDefaultInstanceForType() {
            return PluginProtos.Version.getDefaultInstance();
         }

         public Descriptors.Descriptor getDescriptorForType() {
            return PluginProtos.internal_static_google_protobuf_compiler_Version_descriptor;
         }

         public int getMajor() {
            return this.major_;
         }

         public int getMinor() {
            return this.minor_;
         }

         public int getPatch() {
            return this.patch_;
         }

         public String getSuffix() {
            Object var1 = this.suffix_;
            if (!(var1 instanceof String)) {
               ByteString var2 = (ByteString)var1;
               String var3 = var2.toStringUtf8();
               if (var2.isValidUtf8()) {
                  this.suffix_ = var3;
               }

               return var3;
            } else {
               return (String)var1;
            }
         }

         public ByteString getSuffixBytes() {
            Object var1 = this.suffix_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.suffix_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public boolean hasMajor() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            return var2;
         }

         public boolean hasMinor() {
            boolean var1;
            if ((this.bitField0_ & 2) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasPatch() {
            boolean var1;
            if ((this.bitField0_ & 4) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasSuffix() {
            boolean var1;
            if ((this.bitField0_ & 8) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return PluginProtos.internal_static_google_protobuf_compiler_Version_fieldAccessorTable.ensureFieldAccessorsInitialized(Version.class, Builder.class);
         }

         public final boolean isInitialized() {
            return true;
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            Version var14;
            label101: {
               InvalidProtocolBufferException var13;
               Version var15;
               try {
                  var14 = (Version)PluginProtos.Version.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (Version)var11.getUnfinishedMessage();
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
            if (var1 instanceof Version) {
               return this.mergeFrom((Version)var1);
            } else {
               super.mergeFrom(var1);
               return this;
            }
         }

         public Builder mergeFrom(Version var1) {
            if (var1 == PluginProtos.Version.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasMajor()) {
                  this.setMajor(var1.getMajor());
               }

               if (var1.hasMinor()) {
                  this.setMinor(var1.getMinor());
               }

               if (var1.hasPatch()) {
                  this.setPatch(var1.getPatch());
               }

               if (var1.hasSuffix()) {
                  this.bitField0_ |= 8;
                  this.suffix_ = var1.suffix_;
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

         public Builder setMajor(int var1) {
            this.bitField0_ |= 1;
            this.major_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setMinor(int var1) {
            this.bitField0_ |= 2;
            this.minor_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setPatch(int var1) {
            this.bitField0_ |= 4;
            this.patch_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
            return (Builder)super.setRepeatedField(var1, var2, var3);
         }

         public Builder setSuffix(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.suffix_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setSuffixBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.suffix_ = var1;
            this.onChanged();
            return this;
         }

         public final Builder setUnknownFields(UnknownFieldSet var1) {
            return (Builder)super.setUnknownFields(var1);
         }
      }
   }

   public interface VersionOrBuilder extends MessageOrBuilder {
      int getMajor();

      int getMinor();

      int getPatch();

      String getSuffix();

      ByteString getSuffixBytes();

      boolean hasMajor();

      boolean hasMinor();

      boolean hasPatch();

      boolean hasSuffix();
   }
}
