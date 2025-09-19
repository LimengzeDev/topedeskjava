package com.tpln.netty.pd;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessageV3;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.Descriptors.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class TopeProto2ResponseBody {
   private static Descriptors.FileDescriptor descriptor = FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001cTopeProto2ResponseBody.proto\"H\n\fResponseBody\u0012\u000b\n\u0003url\u0018\u0001 \u0002(\t\u0012\f\n\u0004data\u0018\u0002 \u0001(\f\u0012\f\n\u0004code\u0018\u0003 \u0001(\t\u0012\u000f\n\u0007message\u0018\u0004 \u0001(\tB\u001f\n\u001dcom.tope365.netty.core.entity"}, new Descriptors.FileDescriptor[0]);
   private static final Descriptors.Descriptor internal_static_ResponseBody_descriptor;
   private static final GeneratedMessageV3.FieldAccessorTable internal_static_ResponseBody_fieldAccessorTable;

   static {
      Descriptors.Descriptor var0 = (Descriptors.Descriptor)getDescriptor().getMessageTypes().get(0);
      internal_static_ResponseBody_descriptor = var0;
      internal_static_ResponseBody_fieldAccessorTable = new GeneratedMessageV3.FieldAccessorTable(var0, new String[]{"Url", "Data", "Code", "Message"});
   }

   private TopeProto2ResponseBody() {
   }

   public static Descriptors.FileDescriptor getDescriptor() {
      return descriptor;
   }

   public static void registerAllExtensions(ExtensionRegistry var0) {
      registerAllExtensions((ExtensionRegistryLite)var0);
   }

   public static void registerAllExtensions(ExtensionRegistryLite var0) {
   }

   public static final class ResponseBody extends GeneratedMessageV3 implements ResponseBodyOrBuilder {
      public static final int CODE_FIELD_NUMBER = 3;
      public static final int DATA_FIELD_NUMBER = 2;
      private static final ResponseBody DEFAULT_INSTANCE = new ResponseBody();
      public static final int MESSAGE_FIELD_NUMBER = 4;
      @Deprecated
      public static final Parser<ResponseBody> PARSER = new AbstractParser<ResponseBody>() {
         public ResponseBody parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new ResponseBody(var1, var2);
         }
      };
      public static final int URL_FIELD_NUMBER = 1;
      private static final long serialVersionUID = 0L;
      private int bitField0_;
      private volatile Object code_;
      private ByteString data_;
      private byte memoizedIsInitialized;
      private volatile Object message_;
      private volatile Object url_;

      private ResponseBody() {
         this.memoizedIsInitialized = -1;
         this.url_ = "";
         this.data_ = ByteString.EMPTY;
         this.code_ = "";
         this.message_ = "";
      }

      private ResponseBody(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      ResponseBody(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private ResponseBody(GeneratedMessageV3.Builder<?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
      }

      // $FF: synthetic method
      ResponseBody(GeneratedMessageV3.Builder var1, Object var2) {
         this(var1);
      }

      public static ResponseBody getDefaultInstance() {
         return DEFAULT_INSTANCE;
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return TopeProto2ResponseBody.internal_static_ResponseBody_descriptor;
      }

      public static Builder newBuilder() {
         return DEFAULT_INSTANCE.toBuilder();
      }

      public static Builder newBuilder(ResponseBody var0) {
         return DEFAULT_INSTANCE.toBuilder().mergeFrom(var0);
      }

      public static ResponseBody parseDelimitedFrom(InputStream var0) throws IOException {
         return (ResponseBody)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0);
      }

      public static ResponseBody parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (ResponseBody)GeneratedMessageV3.parseDelimitedWithIOException(PARSER, var0, var1);
      }

      public static ResponseBody parseFrom(ByteString var0) throws InvalidProtocolBufferException {
         return (ResponseBody)PARSER.parseFrom(var0);
      }

      public static ResponseBody parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (ResponseBody)PARSER.parseFrom(var0, var1);
      }

      public static ResponseBody parseFrom(CodedInputStream var0) throws IOException {
         return (ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static ResponseBody parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static ResponseBody parseFrom(InputStream var0) throws IOException {
         return (ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0);
      }

      public static ResponseBody parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (ResponseBody)GeneratedMessageV3.parseWithIOException(PARSER, var0, var1);
      }

      public static ResponseBody parseFrom(ByteBuffer var0) throws InvalidProtocolBufferException {
         return (ResponseBody)PARSER.parseFrom(var0);
      }

      public static ResponseBody parseFrom(ByteBuffer var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (ResponseBody)PARSER.parseFrom(var0, var1);
      }

      public static ResponseBody parseFrom(byte[] var0) throws InvalidProtocolBufferException {
         return (ResponseBody)PARSER.parseFrom(var0);
      }

      public static ResponseBody parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (ResponseBody)PARSER.parseFrom(var0, var1);
      }

      public static Parser<ResponseBody> parser() {
         return PARSER;
      }

      public boolean equals(Object var1) {
         if (var1 == this) {
            return true;
         } else if (!(var1 instanceof ResponseBody)) {
            return super.equals(var1);
         } else {
            ResponseBody var2 = (ResponseBody)var1;
            if (this.hasUrl() != var2.hasUrl()) {
               return false;
            } else if (this.hasUrl() && !this.getUrl().equals(var2.getUrl())) {
               return false;
            } else if (this.hasData() != var2.hasData()) {
               return false;
            } else if (this.hasData() && !this.getData().equals(var2.getData())) {
               return false;
            } else if (this.hasCode() != var2.hasCode()) {
               return false;
            } else if (this.hasCode() && !this.getCode().equals(var2.getCode())) {
               return false;
            } else if (this.hasMessage() != var2.hasMessage()) {
               return false;
            } else if (this.hasMessage() && !this.getMessage().equals(var2.getMessage())) {
               return false;
            } else {
               return this.unknownFields.equals(var2.unknownFields);
            }
         }
      }

      public String getCode() {
         Object var1 = this.code_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            ByteString var2 = (ByteString)var1;
            String var3 = var2.toStringUtf8();
            if (var2.isValidUtf8()) {
               this.code_ = var3;
            }

            return var3;
         }
      }

      public ByteString getCodeBytes() {
         Object var1 = this.code_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.code_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public ByteString getData() {
         return this.data_;
      }

      public ResponseBody getDefaultInstanceForType() {
         return DEFAULT_INSTANCE;
      }

      public String getMessage() {
         Object var1 = this.message_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            ByteString var3 = (ByteString)var1;
            String var2 = var3.toStringUtf8();
            if (var3.isValidUtf8()) {
               this.message_ = var2;
            }

            return var2;
         }
      }

      public ByteString getMessageBytes() {
         Object var1 = this.message_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.message_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public Parser<ResponseBody> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSize;
         if (var1 != -1) {
            return var1;
         } else {
            var1 = 0;
            if ((this.bitField0_ & 1) != 0) {
               var1 = 0 + GeneratedMessageV3.computeStringSize(1, this.url_);
            }

            int var2 = var1;
            if ((this.bitField0_ & 2) != 0) {
               var2 = var1 + CodedOutputStream.computeBytesSize(2, this.data_);
            }

            var1 = var2;
            if ((this.bitField0_ & 4) != 0) {
               var1 = var2 + GeneratedMessageV3.computeStringSize(3, this.code_);
            }

            var2 = var1;
            if ((this.bitField0_ & 8) != 0) {
               var2 = var1 + GeneratedMessageV3.computeStringSize(4, this.message_);
            }

            var1 = var2 + this.unknownFields.getSerializedSize();
            this.memoizedSize = var1;
            return var1;
         }
      }

      public final UnknownFieldSet getUnknownFields() {
         return this.unknownFields;
      }

      public String getUrl() {
         Object var1 = this.url_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            ByteString var2 = (ByteString)var1;
            String var3 = var2.toStringUtf8();
            if (var2.isValidUtf8()) {
               this.url_ = var3;
            }

            return var3;
         }
      }

      public ByteString getUrlBytes() {
         Object var1 = this.url_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.url_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
         }
      }

      public boolean hasCode() {
         boolean var1;
         if ((this.bitField0_ & 4) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasData() {
         boolean var1;
         if ((this.bitField0_ & 2) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasMessage() {
         boolean var1;
         if ((this.bitField0_ & 8) != 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasUrl() {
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
            if (this.hasUrl()) {
               var1 = (var2 * 37 + 1) * 53 + this.getUrl().hashCode();
            }

            var2 = var1;
            if (this.hasData()) {
               var2 = (var1 * 37 + 2) * 53 + this.getData().hashCode();
            }

            var1 = var2;
            if (this.hasCode()) {
               var1 = (var2 * 37 + 3) * 53 + this.getCode().hashCode();
            }

            var2 = var1;
            if (this.hasMessage()) {
               var2 = (var1 * 37 + 4) * 53 + this.getMessage().hashCode();
            }

            var1 = var2 * 29 + this.unknownFields.hashCode();
            this.memoizedHashCode = var1;
            return var1;
         }
      }

      protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
         return TopeProto2ResponseBody.internal_static_ResponseBody_fieldAccessorTable.ensureFieldAccessorsInitialized(ResponseBody.class, Builder.class);
      }

      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         if (var1 == 1) {
            return true;
         } else if (var1 == 0) {
            return false;
         } else if (!this.hasUrl()) {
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

      protected Builder newBuilderForType(GeneratedMessageV3.BuilderParent var1) {
         return new Builder(var1);
      }

      protected Object newInstance(GeneratedMessageV3.UnusedPrivateParameter var1) {
         return new ResponseBody();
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
            GeneratedMessageV3.writeString(var1, 1, this.url_);
         }

         if ((this.bitField0_ & 2) != 0) {
            var1.writeBytes(2, this.data_);
         }

         if ((this.bitField0_ & 4) != 0) {
            GeneratedMessageV3.writeString(var1, 3, this.code_);
         }

         if ((this.bitField0_ & 8) != 0) {
            GeneratedMessageV3.writeString(var1, 4, this.message_);
         }

         this.unknownFields.writeTo(var1);
      }

      public static final class Builder extends GeneratedMessageV3.Builder<Builder> implements ResponseBodyOrBuilder {
         private int bitField0_;
         private Object code_;
         private ByteString data_;
         private Object message_;
         private Object url_;

         private Builder() {
            this.url_ = "";
            this.data_ = ByteString.EMPTY;
            this.code_ = "";
            this.message_ = "";
            this.maybeForceBuilderInitialization();
         }

         private Builder(GeneratedMessageV3.BuilderParent var1) {
            super(var1);
            this.url_ = "";
            this.data_ = ByteString.EMPTY;
            this.code_ = "";
            this.message_ = "";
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
            return TopeProto2ResponseBody.internal_static_ResponseBody_descriptor;
         }

         private void maybeForceBuilderInitialization() {
            TopeProto2ResponseBody.ResponseBody.alwaysUseFieldBuilders;
         }

         public Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
            return (Builder)super.addRepeatedField(var1, var2);
         }

         public ResponseBody build() {
            ResponseBody var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public ResponseBody buildPartial() {
            ResponseBody var4 = new ResponseBody(this);
            int var3 = this.bitField0_;
            int var2;
            if ((var3 & 1) != 0) {
               var2 = 1;
            } else {
               var2 = 0;
            }

            var4.url_ = this.url_;
            int var1 = var2;
            if ((var3 & 2) != 0) {
               var1 = var2 | 2;
            }

            var4.data_ = this.data_;
            var2 = var1;
            if ((var3 & 4) != 0) {
               var2 = var1 | 4;
            }

            var4.code_ = this.code_;
            var1 = var2;
            if ((var3 & 8) != 0) {
               var1 = var2 | 8;
            }

            var4.message_ = this.message_;
            var4.bitField0_ = var1;
            this.onBuilt();
            return var4;
         }

         public Builder clear() {
            super.clear();
            this.url_ = "";
            this.bitField0_ &= -2;
            this.data_ = ByteString.EMPTY;
            int var1 = this.bitField0_ & -3;
            this.bitField0_ = var1;
            this.code_ = "";
            var1 &= -5;
            this.bitField0_ = var1;
            this.message_ = "";
            this.bitField0_ = var1 & -9;
            return this;
         }

         public Builder clearCode() {
            this.bitField0_ &= -5;
            this.code_ = TopeProto2ResponseBody.ResponseBody.getDefaultInstance().getCode();
            this.onChanged();
            return this;
         }

         public Builder clearData() {
            this.bitField0_ &= -3;
            this.data_ = TopeProto2ResponseBody.ResponseBody.getDefaultInstance().getData();
            this.onChanged();
            return this;
         }

         public Builder clearField(Descriptors.FieldDescriptor var1) {
            return (Builder)super.clearField(var1);
         }

         public Builder clearMessage() {
            this.bitField0_ &= -9;
            this.message_ = TopeProto2ResponseBody.ResponseBody.getDefaultInstance().getMessage();
            this.onChanged();
            return this;
         }

         public Builder clearOneof(Descriptors.OneofDescriptor var1) {
            return (Builder)super.clearOneof(var1);
         }

         public Builder clearUrl() {
            this.bitField0_ &= -2;
            this.url_ = TopeProto2ResponseBody.ResponseBody.getDefaultInstance().getUrl();
            this.onChanged();
            return this;
         }

         public Builder clone() {
            return (Builder)super.clone();
         }

         public String getCode() {
            Object var1 = this.code_;
            if (!(var1 instanceof String)) {
               ByteString var3 = (ByteString)var1;
               String var2 = var3.toStringUtf8();
               if (var3.isValidUtf8()) {
                  this.code_ = var2;
               }

               return var2;
            } else {
               return (String)var1;
            }
         }

         public ByteString getCodeBytes() {
            Object var1 = this.code_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.code_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public ByteString getData() {
            return this.data_;
         }

         public ResponseBody getDefaultInstanceForType() {
            return TopeProto2ResponseBody.ResponseBody.getDefaultInstance();
         }

         public Descriptors.Descriptor getDescriptorForType() {
            return TopeProto2ResponseBody.internal_static_ResponseBody_descriptor;
         }

         public String getMessage() {
            Object var1 = this.message_;
            if (!(var1 instanceof String)) {
               ByteString var3 = (ByteString)var1;
               String var2 = var3.toStringUtf8();
               if (var3.isValidUtf8()) {
                  this.message_ = var2;
               }

               return var2;
            } else {
               return (String)var1;
            }
         }

         public ByteString getMessageBytes() {
            Object var1 = this.message_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.message_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public String getUrl() {
            Object var1 = this.url_;
            if (!(var1 instanceof String)) {
               ByteString var3 = (ByteString)var1;
               String var2 = var3.toStringUtf8();
               if (var3.isValidUtf8()) {
                  this.url_ = var2;
               }

               return var2;
            } else {
               return (String)var1;
            }
         }

         public ByteString getUrlBytes() {
            Object var1 = this.url_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.url_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public boolean hasCode() {
            boolean var1;
            if ((this.bitField0_ & 4) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasData() {
            boolean var1;
            if ((this.bitField0_ & 2) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasMessage() {
            boolean var1;
            if ((this.bitField0_ & 8) != 0) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasUrl() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) == 0) {
               var2 = false;
            }

            return var2;
         }

         protected GeneratedMessageV3.FieldAccessorTable internalGetFieldAccessorTable() {
            return TopeProto2ResponseBody.internal_static_ResponseBody_fieldAccessorTable.ensureFieldAccessorsInitialized(ResponseBody.class, Builder.class);
         }

         public final boolean isInitialized() {
            return this.hasUrl();
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            ResponseBody var13;
            label99: {
               InvalidProtocolBufferException var14;
               try {
                  try {
                     var13 = (ResponseBody)TopeProto2ResponseBody.ResponseBody.PARSER.parsePartialFrom(var1, var2);
                     break label99;
                  } catch (InvalidProtocolBufferException var11) {
                     var14 = var11;
                     var13 = (ResponseBody)var11.getUnfinishedMessage();
                  }
               } catch (Throwable var12) {
                  if (var3 != null) {
                     this.mergeFrom((ResponseBody)var3);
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

         public Builder mergeFrom(Message var1) {
            if (var1 instanceof ResponseBody) {
               return this.mergeFrom((ResponseBody)var1);
            } else {
               super.mergeFrom(var1);
               return this;
            }
         }

         public Builder mergeFrom(ResponseBody var1) {
            if (var1 == TopeProto2ResponseBody.ResponseBody.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasUrl()) {
                  this.bitField0_ |= 1;
                  this.url_ = var1.url_;
                  this.onChanged();
               }

               if (var1.hasData()) {
                  this.setData(var1.getData());
               }

               if (var1.hasCode()) {
                  this.bitField0_ |= 4;
                  this.code_ = var1.code_;
                  this.onChanged();
               }

               if (var1.hasMessage()) {
                  this.bitField0_ |= 8;
                  this.message_ = var1.message_;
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

         public Builder setCode(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.code_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setCodeBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.code_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setData(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 2;
            this.data_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setField(Descriptors.FieldDescriptor var1, Object var2) {
            return (Builder)super.setField(var1, var2);
         }

         public Builder setMessage(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.message_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setMessageBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 8;
            this.message_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
            return (Builder)super.setRepeatedField(var1, var2, var3);
         }

         public final Builder setUnknownFields(UnknownFieldSet var1) {
            return (Builder)super.setUnknownFields(var1);
         }

         public Builder setUrl(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.url_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setUrlBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 1;
            this.url_ = var1;
            this.onChanged();
            return this;
         }
      }
   }

   public interface ResponseBodyOrBuilder extends MessageOrBuilder {
      String getCode();

      ByteString getCodeBytes();

      ByteString getData();

      String getMessage();

      ByteString getMessageBytes();

      String getUrl();

      ByteString getUrlBytes();

      boolean hasCode();

      boolean hasData();

      boolean hasMessage();

      boolean hasUrl();
   }
}
