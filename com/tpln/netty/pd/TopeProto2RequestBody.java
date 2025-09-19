package com.tpln.netty.pd;

import com.google.protobuf.AbstractParser;
import com.google.protobuf.ByteString;
import com.google.protobuf.CodedInputStream;
import com.google.protobuf.CodedOutputStream;
import com.google.protobuf.Descriptors;
import com.google.protobuf.ExtensionRegistry;
import com.google.protobuf.ExtensionRegistryLite;
import com.google.protobuf.GeneratedMessage;
import com.google.protobuf.InvalidProtocolBufferException;
import com.google.protobuf.Message;
import com.google.protobuf.MessageOrBuilder;
import com.google.protobuf.Parser;
import com.google.protobuf.UnknownFieldSet;
import com.google.protobuf.Descriptors.FileDescriptor;
import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.util.Objects;

public final class TopeProto2RequestBody {
   private static Descriptors.FileDescriptor descriptor;
   private static Descriptors.Descriptor internal_static_RequestBody_descriptor;
   private static GeneratedMessage.FieldAccessorTable internal_static_RequestBody_fieldAccessorTable;

   static {
      Descriptors.FileDescriptor.InternalDescriptorAssigner var0 = new Descriptors.FileDescriptor.InternalDescriptorAssigner() {
         public ExtensionRegistry assignDescriptors(Descriptors.FileDescriptor var1) {
            TopeProto2RequestBody.descriptor = var1;
            TopeProto2RequestBody.internal_static_RequestBody_descriptor = (Descriptors.Descriptor)TopeProto2RequestBody.getDescriptor().getMessageTypes().get(0);
            TopeProto2RequestBody.internal_static_RequestBody_fieldAccessorTable = new GeneratedMessage.FieldAccessorTable(TopeProto2RequestBody.internal_static_RequestBody_descriptor, new String[]{"Url", "Token", "Data"});
            return null;
         }
      };
      FileDescriptor.internalBuildGeneratedFileFrom(new String[]{"\n\u001bTopeProto2RequestBody.proto\"7\n\u000bRequestBody\u0012\u000b\n\u0003url\u0018\u0001 \u0002(\t\u0012\r\n\u0005token\u0018\u0002 \u0002(\t\u0012\f\n\u0004data\u0018\u0003 \u0001(\fB\u001f\n\u001dcom.tope365.netty.core.entity"}, new Descriptors.FileDescriptor[0], var0);
   }

   private TopeProto2RequestBody() {
   }

   public static Descriptors.FileDescriptor getDescriptor() {
      return descriptor;
   }

   public static void registerAllExtensions(ExtensionRegistry var0) {
   }

   public static final class RequestBody extends GeneratedMessage implements RequestBodyOrBuilder {
      public static final int DATA_FIELD_NUMBER = 3;
      public static Parser<RequestBody> PARSER = new AbstractParser<RequestBody>() {
         public RequestBody parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
            return new RequestBody(var1, var2);
         }
      };
      public static final int TOKEN_FIELD_NUMBER = 2;
      public static final int URL_FIELD_NUMBER = 1;
      private static final RequestBody defaultInstance;
      private static final long serialVersionUID = 0L;
      private int bitField0_;
      private ByteString data_;
      private byte memoizedIsInitialized;
      private int memoizedSerializedSize;
      private Object token_;
      private final UnknownFieldSet unknownFields;
      private Object url_;

      static {
         RequestBody var0 = new RequestBody(true);
         defaultInstance = var0;
         var0.initFields();
      }

      private RequestBody(CodedInputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
         // $FF: Couldn't be decompiled
      }

      // $FF: synthetic method
      RequestBody(CodedInputStream var1, ExtensionRegistryLite var2, Object var3) throws InvalidProtocolBufferException {
         this(var1, var2);
      }

      private RequestBody(GeneratedMessage.Builder<?> var1) {
         super(var1);
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = var1.getUnknownFields();
      }

      // $FF: synthetic method
      RequestBody(GeneratedMessage.Builder var1, Object var2) {
         this(var1);
      }

      private RequestBody(boolean var1) {
         this.memoizedIsInitialized = -1;
         this.memoizedSerializedSize = -1;
         this.unknownFields = UnknownFieldSet.getDefaultInstance();
      }

      public static RequestBody getDefaultInstance() {
         return defaultInstance;
      }

      public static final Descriptors.Descriptor getDescriptor() {
         return TopeProto2RequestBody.internal_static_RequestBody_descriptor;
      }

      private void initFields() {
         this.url_ = "";
         this.token_ = "";
         this.data_ = ByteString.EMPTY;
      }

      public static Builder newBuilder() {
         return TopeProto2RequestBody.RequestBody.Builder.create();
      }

      public static Builder newBuilder(RequestBody var0) {
         return newBuilder().mergeFrom(var0);
      }

      public static RequestBody parseDelimitedFrom(InputStream var0) throws IOException {
         return (RequestBody)PARSER.parseDelimitedFrom(var0);
      }

      public static RequestBody parseDelimitedFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (RequestBody)PARSER.parseDelimitedFrom(var0, var1);
      }

      public static RequestBody parseFrom(ByteString var0) throws InvalidProtocolBufferException {
         return (RequestBody)PARSER.parseFrom(var0);
      }

      public static RequestBody parseFrom(ByteString var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (RequestBody)PARSER.parseFrom(var0, var1);
      }

      public static RequestBody parseFrom(CodedInputStream var0) throws IOException {
         return (RequestBody)PARSER.parseFrom(var0);
      }

      public static RequestBody parseFrom(CodedInputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (RequestBody)PARSER.parseFrom(var0, var1);
      }

      public static RequestBody parseFrom(InputStream var0) throws IOException {
         return (RequestBody)PARSER.parseFrom(var0);
      }

      public static RequestBody parseFrom(InputStream var0, ExtensionRegistryLite var1) throws IOException {
         return (RequestBody)PARSER.parseFrom(var0, var1);
      }

      public static RequestBody parseFrom(byte[] var0) throws InvalidProtocolBufferException {
         return (RequestBody)PARSER.parseFrom(var0);
      }

      public static RequestBody parseFrom(byte[] var0, ExtensionRegistryLite var1) throws InvalidProtocolBufferException {
         return (RequestBody)PARSER.parseFrom(var0, var1);
      }

      public ByteString getData() {
         return this.data_;
      }

      public RequestBody getDefaultInstanceForType() {
         return defaultInstance;
      }

      public Parser<RequestBody> getParserForType() {
         return PARSER;
      }

      public int getSerializedSize() {
         int var1 = this.memoizedSerializedSize;
         if (var1 != -1) {
            return var1;
         } else {
            int var2 = 0;
            if ((this.bitField0_ & 1) == 1) {
               var2 = 0 + CodedOutputStream.computeBytesSize(1, this.getUrlBytes());
            }

            var1 = var2;
            if ((this.bitField0_ & 2) == 2) {
               var1 = var2 + CodedOutputStream.computeBytesSize(2, this.getTokenBytes());
            }

            var2 = var1;
            if ((this.bitField0_ & 4) == 4) {
               var2 = var1 + CodedOutputStream.computeBytesSize(3, this.data_);
            }

            var1 = var2 + this.getUnknownFields().getSerializedSize();
            this.memoizedSerializedSize = var1;
            return var1;
         }
      }

      public String getToken() {
         Object var1 = this.token_;
         if (var1 instanceof String) {
            return (String)var1;
         } else {
            ByteString var2 = (ByteString)var1;
            String var3 = var2.toStringUtf8();
            if (var2.isValidUtf8()) {
               this.token_ = var3;
            }

            return var3;
         }
      }

      public ByteString getTokenBytes() {
         Object var1 = this.token_;
         if (var1 instanceof String) {
            ByteString var2 = ByteString.copyFromUtf8((String)var1);
            this.token_ = var2;
            return var2;
         } else {
            return (ByteString)var1;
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
            ByteString var3 = (ByteString)var1;
            String var2 = var3.toStringUtf8();
            if (var3.isValidUtf8()) {
               this.url_ = var2;
            }

            return var2;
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

      public boolean hasData() {
         boolean var1;
         if ((this.bitField0_ & 4) == 4) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasToken() {
         boolean var1;
         if ((this.bitField0_ & 2) == 2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public boolean hasUrl() {
         int var1 = this.bitField0_;
         boolean var2 = true;
         if ((var1 & 1) != 1) {
            var2 = false;
         }

         return var2;
      }

      protected GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable() {
         return TopeProto2RequestBody.internal_static_RequestBody_fieldAccessorTable.ensureFieldAccessorsInitialized(RequestBody.class, Builder.class);
      }

      public final boolean isInitialized() {
         byte var1 = this.memoizedIsInitialized;
         boolean var2 = true;
         if (var1 != -1) {
            if (var1 != 1) {
               var2 = false;
            }

            return var2;
         } else if (!this.hasUrl()) {
            this.memoizedIsInitialized = 0;
            return false;
         } else if (!this.hasToken()) {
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

      protected Builder newBuilderForType(GeneratedMessage.BuilderParent var1) {
         return new Builder(var1);
      }

      public Builder toBuilder() {
         return newBuilder(this);
      }

      protected Object writeReplace() throws ObjectStreamException {
         return super.writeReplace();
      }

      public void writeTo(CodedOutputStream var1) throws IOException {
         this.getSerializedSize();
         if ((this.bitField0_ & 1) == 1) {
            var1.writeBytes(1, this.getUrlBytes());
         }

         if ((this.bitField0_ & 2) == 2) {
            var1.writeBytes(2, this.getTokenBytes());
         }

         if ((this.bitField0_ & 4) == 4) {
            var1.writeBytes(3, this.data_);
         }

         this.getUnknownFields().writeTo(var1);
      }

      public static final class Builder extends GeneratedMessage.Builder<Builder> implements RequestBodyOrBuilder {
         private int bitField0_;
         private ByteString data_;
         private Object token_;
         private Object url_;

         private Builder() {
            this.url_ = "";
            this.token_ = "";
            this.data_ = ByteString.EMPTY;
            this.maybeForceBuilderInitialization();
         }

         private Builder(GeneratedMessage.BuilderParent var1) {
            super(var1);
            this.url_ = "";
            this.token_ = "";
            this.data_ = ByteString.EMPTY;
            this.maybeForceBuilderInitialization();
         }

         // $FF: synthetic method
         Builder(GeneratedMessage.BuilderParent var1, Object var2) {
            this(var1);
         }

         private static Builder create() {
            return new Builder();
         }

         public static final Descriptors.Descriptor getDescriptor() {
            return TopeProto2RequestBody.internal_static_RequestBody_descriptor;
         }

         private void maybeForceBuilderInitialization() {
            TopeProto2RequestBody.RequestBody.alwaysUseFieldBuilders;
         }

         public RequestBody build() {
            RequestBody var1 = this.buildPartial();
            if (var1.isInitialized()) {
               return var1;
            } else {
               throw newUninitializedMessageException(var1);
            }
         }

         public RequestBody buildPartial() {
            RequestBody var4 = new RequestBody(this);
            int var3 = this.bitField0_;
            int var2 = 1;
            if ((var3 & 1) != 1) {
               var2 = 0;
            }

            var4.url_ = this.url_;
            int var1 = var2;
            if ((var3 & 2) == 2) {
               var1 = var2 | 2;
            }

            var4.token_ = this.token_;
            var2 = var1;
            if ((var3 & 4) == 4) {
               var2 = var1 | 4;
            }

            var4.data_ = this.data_;
            var4.bitField0_ = var2;
            this.onBuilt();
            return var4;
         }

         public Builder clear() {
            super.clear();
            this.url_ = "";
            int var1 = this.bitField0_ & -2;
            this.bitField0_ = var1;
            this.token_ = "";
            this.bitField0_ = var1 & -3;
            this.data_ = ByteString.EMPTY;
            this.bitField0_ &= -5;
            return this;
         }

         public Builder clearData() {
            this.bitField0_ &= -5;
            this.data_ = TopeProto2RequestBody.RequestBody.getDefaultInstance().getData();
            this.onChanged();
            return this;
         }

         public Builder clearToken() {
            this.bitField0_ &= -3;
            this.token_ = TopeProto2RequestBody.RequestBody.getDefaultInstance().getToken();
            this.onChanged();
            return this;
         }

         public Builder clearUrl() {
            this.bitField0_ &= -2;
            this.url_ = TopeProto2RequestBody.RequestBody.getDefaultInstance().getUrl();
            this.onChanged();
            return this;
         }

         public Builder clone() {
            return create().mergeFrom(this.buildPartial());
         }

         public ByteString getData() {
            return this.data_;
         }

         public RequestBody getDefaultInstanceForType() {
            return TopeProto2RequestBody.RequestBody.getDefaultInstance();
         }

         public Descriptors.Descriptor getDescriptorForType() {
            return TopeProto2RequestBody.internal_static_RequestBody_descriptor;
         }

         public String getToken() {
            Object var1 = this.token_;
            if (!(var1 instanceof String)) {
               String var2 = ((ByteString)var1).toStringUtf8();
               this.token_ = var2;
               return var2;
            } else {
               return (String)var1;
            }
         }

         public ByteString getTokenBytes() {
            Object var1 = this.token_;
            if (var1 instanceof String) {
               ByteString var2 = ByteString.copyFromUtf8((String)var1);
               this.token_ = var2;
               return var2;
            } else {
               return (ByteString)var1;
            }
         }

         public String getUrl() {
            Object var1 = this.url_;
            if (!(var1 instanceof String)) {
               String var2 = ((ByteString)var1).toStringUtf8();
               this.url_ = var2;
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

         public boolean hasData() {
            boolean var1;
            if ((this.bitField0_ & 4) == 4) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasToken() {
            boolean var1;
            if ((this.bitField0_ & 2) == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public boolean hasUrl() {
            int var1 = this.bitField0_;
            boolean var2 = true;
            if ((var1 & 1) != 1) {
               var2 = false;
            }

            return var2;
         }

         protected GeneratedMessage.FieldAccessorTable internalGetFieldAccessorTable() {
            return TopeProto2RequestBody.internal_static_RequestBody_fieldAccessorTable.ensureFieldAccessorsInitialized(RequestBody.class, Builder.class);
         }

         public final boolean isInitialized() {
            if (!this.hasUrl()) {
               return false;
            } else {
               return this.hasToken();
            }
         }

         public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
            Object var3 = null;

            RequestBody var14;
            label101: {
               InvalidProtocolBufferException var13;
               RequestBody var15;
               try {
                  var14 = (RequestBody)TopeProto2RequestBody.RequestBody.PARSER.parsePartialFrom(var1, var2);
                  break label101;
               } catch (InvalidProtocolBufferException var11) {
                  var13 = var11;
                  var15 = (RequestBody)var11.getUnfinishedMessage();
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

         public Builder mergeFrom(Message var1) {
            if (var1 instanceof RequestBody) {
               return this.mergeFrom((RequestBody)var1);
            } else {
               super.mergeFrom(var1);
               return this;
            }
         }

         public Builder mergeFrom(RequestBody var1) {
            if (var1 == TopeProto2RequestBody.RequestBody.getDefaultInstance()) {
               return this;
            } else {
               if (var1.hasUrl()) {
                  this.bitField0_ |= 1;
                  this.url_ = var1.url_;
                  this.onChanged();
               }

               if (var1.hasToken()) {
                  this.bitField0_ |= 2;
                  this.token_ = var1.token_;
                  this.onChanged();
               }

               if (var1.hasData()) {
                  this.setData(var1.getData());
               }

               this.mergeUnknownFields(var1.getUnknownFields());
               return this;
            }
         }

         public Builder setData(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 4;
            this.data_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setToken(String var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 2;
            this.token_ = var1;
            this.onChanged();
            return this;
         }

         public Builder setTokenBytes(ByteString var1) {
            Objects.requireNonNull(var1);
            this.bitField0_ |= 2;
            this.token_ = var1;
            this.onChanged();
            return this;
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

   public interface RequestBodyOrBuilder extends MessageOrBuilder {
      ByteString getData();

      String getToken();

      ByteString getTokenBytes();

      String getUrl();

      ByteString getUrlBytes();

      boolean hasData();

      boolean hasToken();

      boolean hasUrl();
   }
}
