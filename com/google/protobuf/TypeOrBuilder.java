package com.google.protobuf;

import java.util.List;

public interface TypeOrBuilder extends MessageOrBuilder {
   Field getFields(int var1);

   int getFieldsCount();

   List<Field> getFieldsList();

   FieldOrBuilder getFieldsOrBuilder(int var1);

   List<? extends FieldOrBuilder> getFieldsOrBuilderList();

   String getName();

   ByteString getNameBytes();

   String getOneofs(int var1);

   ByteString getOneofsBytes(int var1);

   int getOneofsCount();

   List<String> getOneofsList();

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
