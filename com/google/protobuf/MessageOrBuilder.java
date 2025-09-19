package com.google.protobuf;

import java.util.List;
import java.util.Map;

public interface MessageOrBuilder extends MessageLiteOrBuilder {
   List<String> findInitializationErrors();

   Map<Descriptors.FieldDescriptor, Object> getAllFields();

   Message getDefaultInstanceForType();

   Descriptors.Descriptor getDescriptorForType();

   Object getField(Descriptors.FieldDescriptor var1);

   String getInitializationErrorString();

   Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1);

   Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2);

   int getRepeatedFieldCount(Descriptors.FieldDescriptor var1);

   UnknownFieldSet getUnknownFields();

   boolean hasField(Descriptors.FieldDescriptor var1);

   boolean hasOneof(Descriptors.OneofDescriptor var1);
}
