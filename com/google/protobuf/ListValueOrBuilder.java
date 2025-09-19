package com.google.protobuf;

import java.util.List;

public interface ListValueOrBuilder extends MessageOrBuilder {
   Value getValues(int var1);

   int getValuesCount();

   List<Value> getValuesList();

   ValueOrBuilder getValuesOrBuilder(int var1);

   List<? extends ValueOrBuilder> getValuesOrBuilderList();
}
