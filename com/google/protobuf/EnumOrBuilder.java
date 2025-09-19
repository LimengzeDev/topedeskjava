package com.google.protobuf;

import java.util.List;

public interface EnumOrBuilder extends MessageOrBuilder {
   EnumValue getEnumvalue(int var1);

   int getEnumvalueCount();

   List<EnumValue> getEnumvalueList();

   EnumValueOrBuilder getEnumvalueOrBuilder(int var1);

   List<? extends EnumValueOrBuilder> getEnumvalueOrBuilderList();

   String getName();

   ByteString getNameBytes();

   Option getOptions(int var1);

   int getOptionsCount();

   List<Option> getOptionsList();

   OptionOrBuilder getOptionsOrBuilder(int var1);

   List<? extends OptionOrBuilder> getOptionsOrBuilderList();

   SourceContext getSourceContext();

   SourceContextOrBuilder getSourceContextOrBuilder();

   Syntax getSyntax();

   int getSyntaxValue();

   boolean hasSourceContext();
}
