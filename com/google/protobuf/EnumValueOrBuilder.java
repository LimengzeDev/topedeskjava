package com.google.protobuf;

import java.util.List;

public interface EnumValueOrBuilder extends MessageOrBuilder {
   String getName();

   ByteString getNameBytes();

   int getNumber();

   Option getOptions(int var1);

   int getOptionsCount();

   List<Option> getOptionsList();

   OptionOrBuilder getOptionsOrBuilder(int var1);

   List<? extends OptionOrBuilder> getOptionsOrBuilderList();
}
