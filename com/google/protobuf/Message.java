package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;

public interface Message extends MessageLite, MessageOrBuilder {
   boolean equals(Object var1);

   Parser<? extends Message> getParserForType();

   int hashCode();

   Builder newBuilderForType();

   Builder toBuilder();

   String toString();

   public interface Builder extends MessageLite.Builder, MessageOrBuilder {
      Builder addRepeatedField(Descriptors.FieldDescriptor var1, Object var2);

      Message build();

      Message buildPartial();

      Builder clear();

      Builder clearField(Descriptors.FieldDescriptor var1);

      Builder clearOneof(Descriptors.OneofDescriptor var1);

      Builder clone();

      Descriptors.Descriptor getDescriptorForType();

      Builder getFieldBuilder(Descriptors.FieldDescriptor var1);

      Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor var1, int var2);

      boolean mergeDelimitedFrom(InputStream var1) throws IOException;

      boolean mergeDelimitedFrom(InputStream var1, ExtensionRegistryLite var2) throws IOException;

      Builder mergeFrom(ByteString var1) throws InvalidProtocolBufferException;

      Builder mergeFrom(ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException;

      Builder mergeFrom(CodedInputStream var1) throws IOException;

      Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException;

      Builder mergeFrom(Message var1);

      Builder mergeFrom(InputStream var1) throws IOException;

      Builder mergeFrom(InputStream var1, ExtensionRegistryLite var2) throws IOException;

      Builder mergeFrom(byte[] var1) throws InvalidProtocolBufferException;

      Builder mergeFrom(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException;

      Builder mergeFrom(byte[] var1, int var2, int var3, ExtensionRegistryLite var4) throws InvalidProtocolBufferException;

      Builder mergeFrom(byte[] var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException;

      Builder mergeUnknownFields(UnknownFieldSet var1);

      Builder newBuilderForField(Descriptors.FieldDescriptor var1);

      Builder setField(Descriptors.FieldDescriptor var1, Object var2);

      Builder setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3);

      Builder setUnknownFields(UnknownFieldSet var1);
   }
}
