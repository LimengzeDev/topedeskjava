package com.google.protobuf;

import java.util.List;

public interface ApiOrBuilder extends MessageOrBuilder {
   Method getMethods(int var1);

   int getMethodsCount();

   List<Method> getMethodsList();

   MethodOrBuilder getMethodsOrBuilder(int var1);

   List<? extends MethodOrBuilder> getMethodsOrBuilderList();

   Mixin getMixins(int var1);

   int getMixinsCount();

   List<Mixin> getMixinsList();

   MixinOrBuilder getMixinsOrBuilder(int var1);

   List<? extends MixinOrBuilder> getMixinsOrBuilderList();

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

   String getVersion();

   ByteString getVersionBytes();

   boolean hasSourceContext();
}
