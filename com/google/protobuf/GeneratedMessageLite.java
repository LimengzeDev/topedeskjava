package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public abstract class GeneratedMessageLite<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite<MessageType, BuilderType> {
   private static Map<Object, GeneratedMessageLite<?, ?>> defaultInstanceMap = new ConcurrentHashMap();
   protected int memoizedSerializedSize = -1;
   protected UnknownFieldSetLite unknownFields = UnknownFieldSetLite.getDefaultInstance();

   private static <MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>, T> GeneratedExtension<MessageType, T> checkIsLite(ExtensionLite<MessageType, T> var0) {
      if (var0.isLite()) {
         return (GeneratedExtension)var0;
      } else {
         throw new IllegalArgumentException("Expected a lite extension.");
      }
   }

   private static <T extends GeneratedMessageLite<T, ?>> T checkMessageInitialized(T var0) throws InvalidProtocolBufferException {
      if (var0 != null && !var0.isInitialized()) {
         throw var0.newUninitializedMessageException().asInvalidProtocolBufferException().setUnfinishedMessage(var0);
      } else {
         return var0;
      }
   }

   protected static Internal.BooleanList emptyBooleanList() {
      return BooleanArrayList.emptyList();
   }

   protected static Internal.DoubleList emptyDoubleList() {
      return DoubleArrayList.emptyList();
   }

   protected static Internal.FloatList emptyFloatList() {
      return FloatArrayList.emptyList();
   }

   protected static Internal.IntList emptyIntList() {
      return IntArrayList.emptyList();
   }

   protected static Internal.LongList emptyLongList() {
      return LongArrayList.emptyList();
   }

   protected static <E> Internal.ProtobufList<E> emptyProtobufList() {
      return ProtobufArrayList.emptyList();
   }

   private final void ensureUnknownFieldsInitialized() {
      if (this.unknownFields == UnknownFieldSetLite.getDefaultInstance()) {
         this.unknownFields = UnknownFieldSetLite.newInstance();
      }

   }

   static <T extends GeneratedMessageLite<?, ?>> T getDefaultInstance(Class<T> var0) {
      GeneratedMessageLite var2 = (GeneratedMessageLite)defaultInstanceMap.get(var0);
      GeneratedMessageLite var1 = var2;
      if (var2 == null) {
         try {
            Class.forName(var0.getName(), true, var0.getClassLoader());
         } catch (ClassNotFoundException var3) {
            throw new IllegalStateException("Class initialization cannot fail.", var3);
         }

         var1 = (GeneratedMessageLite)defaultInstanceMap.get(var0);
      }

      var2 = var1;
      if (var1 == null) {
         var2 = ((GeneratedMessageLite)UnsafeUtil.allocateInstance(var0)).getDefaultInstanceForType();
         if (var2 == null) {
            throw new IllegalStateException();
         }

         defaultInstanceMap.put(var0, var2);
      }

      return var2;
   }

   static java.lang.reflect.Method getMethodOrDie(Class var0, String var1, Class... var2) {
      try {
         java.lang.reflect.Method var5 = var0.getMethod(var1, var2);
         return var5;
      } catch (NoSuchMethodException var4) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Generated message class \"");
         var3.append(var0.getName());
         var3.append("\" missing method \"");
         var3.append(var1);
         var3.append("\".");
         throw new RuntimeException(var3.toString(), var4);
      }
   }

   static Object invokeOrDie(java.lang.reflect.Method var0, Object var1, Object... var2) {
      try {
         Object var6 = var0.invoke(var1, var2);
         return var6;
      } catch (IllegalAccessException var3) {
         throw new RuntimeException("Couldn't use Java reflection to implement protocol message reflection.", var3);
      } catch (InvocationTargetException var4) {
         Throwable var5 = var4.getCause();
         if (!(var5 instanceof RuntimeException)) {
            if (var5 instanceof Error) {
               throw (Error)var5;
            } else {
               throw new RuntimeException("Unexpected exception thrown by generated accessor method.", var5);
            }
         } else {
            throw (RuntimeException)var5;
         }
      }
   }

   protected static final <T extends GeneratedMessageLite<T, ?>> boolean isInitialized(T var0, boolean var1) {
      byte var2 = (Byte)var0.dynamicMethod(GeneratedMessageLite.MethodToInvoke.GET_MEMOIZED_IS_INITIALIZED);
      if (var2 == 1) {
         return true;
      } else if (var2 == 0) {
         return false;
      } else {
         boolean var3 = Protobuf.getInstance().schemaFor((Object)var0).isInitialized(var0);
         if (var1) {
            MethodToInvoke var5 = GeneratedMessageLite.MethodToInvoke.SET_MEMOIZED_IS_INITIALIZED;
            GeneratedMessageLite var4;
            if (var3) {
               var4 = var0;
            } else {
               var4 = null;
            }

            var0.dynamicMethod(var5, var4);
         }

         return var3;
      }
   }

   protected static Internal.BooleanList mutableCopy(Internal.BooleanList var0) {
      int var1 = var0.size();
      if (var1 == 0) {
         var1 = 10;
      } else {
         var1 *= 2;
      }

      return var0.mutableCopyWithCapacity(var1);
   }

   protected static Internal.DoubleList mutableCopy(Internal.DoubleList var0) {
      int var1 = var0.size();
      if (var1 == 0) {
         var1 = 10;
      } else {
         var1 *= 2;
      }

      return var0.mutableCopyWithCapacity(var1);
   }

   protected static Internal.FloatList mutableCopy(Internal.FloatList var0) {
      int var1 = var0.size();
      if (var1 == 0) {
         var1 = 10;
      } else {
         var1 *= 2;
      }

      return var0.mutableCopyWithCapacity(var1);
   }

   protected static Internal.IntList mutableCopy(Internal.IntList var0) {
      int var1 = var0.size();
      if (var1 == 0) {
         var1 = 10;
      } else {
         var1 *= 2;
      }

      return var0.mutableCopyWithCapacity(var1);
   }

   protected static Internal.LongList mutableCopy(Internal.LongList var0) {
      int var1 = var0.size();
      if (var1 == 0) {
         var1 = 10;
      } else {
         var1 *= 2;
      }

      return var0.mutableCopyWithCapacity(var1);
   }

   protected static <E> Internal.ProtobufList<E> mutableCopy(Internal.ProtobufList<E> var0) {
      int var1 = var0.size();
      if (var1 == 0) {
         var1 = 10;
      } else {
         var1 *= 2;
      }

      return var0.mutableCopyWithCapacity(var1);
   }

   protected static Object newMessageInfo(MessageLite var0, String var1, Object[] var2) {
      return new RawMessageInfo(var0, var1, var2);
   }

   public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> newRepeatedGeneratedExtension(ContainingType var0, MessageLite var1, Internal.EnumLiteMap<?> var2, int var3, WireFormat.FieldType var4, boolean var5, Class var6) {
      return new GeneratedExtension(var0, Collections.emptyList(), var1, new ExtensionDescriptor(var2, var3, var4, true, var5), var6);
   }

   public static <ContainingType extends MessageLite, Type> GeneratedExtension<ContainingType, Type> newSingularGeneratedExtension(ContainingType var0, Type var1, MessageLite var2, Internal.EnumLiteMap<?> var3, int var4, WireFormat.FieldType var5, Class var6) {
      return new GeneratedExtension(var0, var1, var2, new ExtensionDescriptor(var3, var4, var5, false, false), var6);
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T var0, InputStream var1) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialDelimitedFrom(var0, var1, ExtensionRegistryLite.getEmptyRegistry()));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseDelimitedFrom(T var0, InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialDelimitedFrom(var0, var1, var2));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, ByteString var1) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parseFrom(var0, var1, ExtensionRegistryLite.getEmptyRegistry()));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialFrom(var0, var1, var2));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, CodedInputStream var1) throws InvalidProtocolBufferException {
      return parseFrom(var0, var1, ExtensionRegistryLite.getEmptyRegistry());
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialFrom(var0, var1, var2));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, InputStream var1) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialFrom(var0, CodedInputStream.newInstance(var1), ExtensionRegistryLite.getEmptyRegistry()));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, InputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialFrom(var0, CodedInputStream.newInstance(var1), var2));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, ByteBuffer var1) throws InvalidProtocolBufferException {
      return parseFrom(var0, var1, ExtensionRegistryLite.getEmptyRegistry());
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, ByteBuffer var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parseFrom(var0, CodedInputStream.newInstance(var1), var2));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, byte[] var1) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialFrom(var0, var1, 0, var1.length, ExtensionRegistryLite.getEmptyRegistry()));
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parseFrom(T var0, byte[] var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialFrom(var0, var1, 0, var1.length, var2));
   }

   private static <T extends GeneratedMessageLite<T, ?>> T parsePartialDelimitedFrom(T param0, InputStream param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   private static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T param0, ByteString param1, ExtensionRegistryLite param2) throws InvalidProtocolBufferException {
      // $FF: Couldn't be decompiled
   }

   protected static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T var0, CodedInputStream var1) throws InvalidProtocolBufferException {
      return parsePartialFrom(var0, var1, ExtensionRegistryLite.getEmptyRegistry());
   }

   static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T var0, CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      GeneratedMessageLite var3 = (GeneratedMessageLite)var0.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);

      try {
         Schema var7 = Protobuf.getInstance().schemaFor((Object)var3);
         var7.mergeFrom(var3, CodedInputStreamReader.forCodedInput(var1), var2);
         var7.makeImmutable(var3);
         return var3;
      } catch (InvalidProtocolBufferException var4) {
         InvalidProtocolBufferException var8 = var4;
         if (var4.getThrownFromInputStream()) {
            var8 = new InvalidProtocolBufferException(var4);
         }

         throw var8.setUnfinishedMessage(var3);
      } catch (IOException var5) {
         if (var5.getCause() instanceof InvalidProtocolBufferException) {
            throw (InvalidProtocolBufferException)var5.getCause();
         } else {
            throw (new InvalidProtocolBufferException(var5)).setUnfinishedMessage(var3);
         }
      } catch (RuntimeException var6) {
         if (var6.getCause() instanceof InvalidProtocolBufferException) {
            throw (InvalidProtocolBufferException)var6.getCause();
         } else {
            throw var6;
         }
      }
   }

   static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T var0, byte[] var1, int var2, int var3, ExtensionRegistryLite var4) throws InvalidProtocolBufferException {
      GeneratedMessageLite var5 = (GeneratedMessageLite)var0.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);

      try {
         Schema var10 = Protobuf.getInstance().schemaFor((Object)var5);
         ArrayDecoders.Registers var6 = new ArrayDecoders.Registers(var4);
         var10.mergeFrom(var5, var1, var2, var2 + var3, var6);
         var10.makeImmutable(var5);
         if (var5.memoizedHashCode == 0) {
            return var5;
         } else {
            RuntimeException var11 = new RuntimeException();
            throw var11;
         }
      } catch (InvalidProtocolBufferException var7) {
         InvalidProtocolBufferException var12 = var7;
         if (var7.getThrownFromInputStream()) {
            var12 = new InvalidProtocolBufferException(var7);
         }

         throw var12.setUnfinishedMessage(var5);
      } catch (IOException var8) {
         if (var8.getCause() instanceof InvalidProtocolBufferException) {
            throw (InvalidProtocolBufferException)var8.getCause();
         } else {
            throw (new InvalidProtocolBufferException(var8)).setUnfinishedMessage(var5);
         }
      } catch (IndexOutOfBoundsException var9) {
         throw InvalidProtocolBufferException.truncatedMessage().setUnfinishedMessage(var5);
      }
   }

   private static <T extends GeneratedMessageLite<T, ?>> T parsePartialFrom(T var0, byte[] var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      return checkMessageInitialized(parsePartialFrom(var0, var1, 0, var1.length, var2));
   }

   protected static <T extends GeneratedMessageLite<?, ?>> void registerDefaultInstance(Class<T> var0, T var1) {
      defaultInstanceMap.put(var0, var1);
   }

   Object buildMessageInfo() throws Exception {
      return this.dynamicMethod(GeneratedMessageLite.MethodToInvoke.BUILD_MESSAGE_INFO);
   }

   protected final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> BuilderType createBuilder() {
      return (Builder)this.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
   }

   protected final <MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> BuilderType createBuilder(MessageType var1) {
      return this.createBuilder().mergeFrom(var1);
   }

   protected Object dynamicMethod(MethodToInvoke var1) {
      return this.dynamicMethod(var1, (Object)null, (Object)null);
   }

   protected Object dynamicMethod(MethodToInvoke var1, Object var2) {
      return this.dynamicMethod(var1, var2, (Object)null);
   }

   protected abstract Object dynamicMethod(MethodToInvoke var1, Object var2, Object var3);

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 == null) {
         return false;
      } else {
         return this.getClass() != var1.getClass() ? false : Protobuf.getInstance().schemaFor((Object)this).equals(this, (GeneratedMessageLite)var1);
      }
   }

   public final MessageType getDefaultInstanceForType() {
      return (GeneratedMessageLite)this.dynamicMethod(GeneratedMessageLite.MethodToInvoke.GET_DEFAULT_INSTANCE);
   }

   int getMemoizedSerializedSize() {
      return this.memoizedSerializedSize;
   }

   public final Parser<MessageType> getParserForType() {
      return (Parser)this.dynamicMethod(GeneratedMessageLite.MethodToInvoke.GET_PARSER);
   }

   public int getSerializedSize() {
      if (this.memoizedSerializedSize == -1) {
         this.memoizedSerializedSize = Protobuf.getInstance().schemaFor((Object)this).getSerializedSize(this);
      }

      return this.memoizedSerializedSize;
   }

   public int hashCode() {
      if (this.memoizedHashCode != 0) {
         return this.memoizedHashCode;
      } else {
         this.memoizedHashCode = Protobuf.getInstance().schemaFor((Object)this).hashCode(this);
         return this.memoizedHashCode;
      }
   }

   public final boolean isInitialized() {
      Boolean var1 = Boolean.TRUE;
      return isInitialized(this, true);
   }

   protected void makeImmutable() {
      Protobuf.getInstance().schemaFor((Object)this).makeImmutable(this);
   }

   protected void mergeLengthDelimitedField(int var1, ByteString var2) {
      this.ensureUnknownFieldsInitialized();
      this.unknownFields.mergeLengthDelimitedField(var1, var2);
   }

   protected final void mergeUnknownFields(UnknownFieldSetLite var1) {
      this.unknownFields = UnknownFieldSetLite.mutableCopyOf(this.unknownFields, var1);
   }

   protected void mergeVarintField(int var1, int var2) {
      this.ensureUnknownFieldsInitialized();
      this.unknownFields.mergeVarintField(var1, var2);
   }

   public final BuilderType newBuilderForType() {
      return (Builder)this.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
   }

   protected boolean parseUnknownField(int var1, CodedInputStream var2) throws IOException {
      if (WireFormat.getTagWireType(var1) == 4) {
         return false;
      } else {
         this.ensureUnknownFieldsInitialized();
         return this.unknownFields.mergeFieldFrom(var1, var2);
      }
   }

   void setMemoizedSerializedSize(int var1) {
      this.memoizedSerializedSize = var1;
   }

   public final BuilderType toBuilder() {
      Builder var1 = (Builder)this.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_BUILDER);
      var1.mergeFrom(this);
      return var1;
   }

   public String toString() {
      return MessageLiteToString.toString(this, super.toString());
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      Protobuf.getInstance().schemaFor((Object)this).writeTo(this, CodedOutputStreamWriter.forCodedOutput(var1));
   }

   public abstract static class Builder<MessageType extends GeneratedMessageLite<MessageType, BuilderType>, BuilderType extends Builder<MessageType, BuilderType>> extends AbstractMessageLite.Builder<MessageType, BuilderType> {
      private final MessageType defaultInstance;
      protected MessageType instance;
      protected boolean isBuilt;

      protected Builder(MessageType var1) {
         this.defaultInstance = var1;
         this.instance = (GeneratedMessageLite)var1.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
         this.isBuilt = false;
      }

      private void mergeFromInstance(MessageType var1, MessageType var2) {
         Protobuf.getInstance().schemaFor((Object)var1).mergeFrom(var1, var2);
      }

      public final MessageType build() {
         GeneratedMessageLite var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public MessageType buildPartial() {
         if (this.isBuilt) {
            return this.instance;
         } else {
            this.instance.makeImmutable();
            this.isBuilt = true;
            return this.instance;
         }
      }

      public final BuilderType clear() {
         this.instance = (GeneratedMessageLite)this.instance.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
         return this;
      }

      public BuilderType clone() {
         Builder var1 = this.getDefaultInstanceForType().newBuilderForType();
         var1.mergeFrom(this.buildPartial());
         return var1;
      }

      protected final void copyOnWrite() {
         if (this.isBuilt) {
            this.copyOnWriteInternal();
            this.isBuilt = false;
         }

      }

      protected void copyOnWriteInternal() {
         GeneratedMessageLite var1 = (GeneratedMessageLite)this.instance.dynamicMethod(GeneratedMessageLite.MethodToInvoke.NEW_MUTABLE_INSTANCE);
         this.mergeFromInstance(var1, this.instance);
         this.instance = var1;
      }

      public MessageType getDefaultInstanceForType() {
         return this.defaultInstance;
      }

      protected BuilderType internalMergeFrom(MessageType var1) {
         return this.mergeFrom(var1);
      }

      public final boolean isInitialized() {
         return GeneratedMessageLite.isInitialized(this.instance, false);
      }

      public BuilderType mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         this.copyOnWrite();

         try {
            Protobuf.getInstance().schemaFor((Object)this.instance).mergeFrom(this.instance, CodedInputStreamReader.forCodedInput(var1), var2);
            return this;
         } catch (RuntimeException var3) {
            if (var3.getCause() instanceof IOException) {
               throw (IOException)var3.getCause();
            } else {
               throw var3;
            }
         }
      }

      public BuilderType mergeFrom(MessageType var1) {
         this.copyOnWrite();
         this.mergeFromInstance(this.instance, var1);
         return this;
      }

      public BuilderType mergeFrom(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException {
         return this.mergeFrom(var1, var2, var3, ExtensionRegistryLite.getEmptyRegistry());
      }

      public BuilderType mergeFrom(byte[] var1, int var2, int var3, ExtensionRegistryLite var4) throws InvalidProtocolBufferException {
         this.copyOnWrite();

         try {
            Schema var5 = Protobuf.getInstance().schemaFor((Object)this.instance);
            GeneratedMessageLite var7 = this.instance;
            ArrayDecoders.Registers var6 = new ArrayDecoders.Registers(var4);
            var5.mergeFrom(var7, var1, var2, var2 + var3, var6);
            return this;
         } catch (InvalidProtocolBufferException var8) {
            throw var8;
         } catch (IndexOutOfBoundsException var9) {
            throw InvalidProtocolBufferException.truncatedMessage();
         } catch (IOException var10) {
            throw new RuntimeException("Reading from byte array should not throw IOException.", var10);
         }
      }
   }

   protected static class DefaultInstanceBasedParser<T extends GeneratedMessageLite<T, ?>> extends AbstractParser<T> {
      private final T defaultInstance;

      public DefaultInstanceBasedParser(T var1) {
         this.defaultInstance = var1;
      }

      public T parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return GeneratedMessageLite.parsePartialFrom(this.defaultInstance, var1, var2);
      }

      public T parsePartialFrom(byte[] var1, int var2, int var3, ExtensionRegistryLite var4) throws InvalidProtocolBufferException {
         return GeneratedMessageLite.parsePartialFrom(this.defaultInstance, var1, var2, var3, var4);
      }
   }

   public abstract static class ExtendableBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
      protected ExtendableBuilder(MessageType var1) {
         super(var1);
      }

      private FieldSet<ExtensionDescriptor> ensureExtensionsAreMutable() {
         FieldSet var2 = ((ExtendableMessage)this.instance).extensions;
         FieldSet var1 = var2;
         if (var2.isImmutable()) {
            var1 = var2.clone();
            ((ExtendableMessage)this.instance).extensions = var1;
         }

         return var1;
      }

      private void verifyExtensionContainingType(GeneratedExtension<MessageType, ?> var1) {
         if (var1.getContainingTypeDefaultInstance() != this.getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
         }
      }

      public final <Type> BuilderType addExtension(ExtensionLite<MessageType, List<Type>> var1, Type var2) {
         GeneratedExtension var3 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var3);
         this.copyOnWrite();
         this.ensureExtensionsAreMutable().addRepeatedField(var3.descriptor, var3.singularToFieldSetType(var2));
         return this;
      }

      public final MessageType buildPartial() {
         if (this.isBuilt) {
            return (ExtendableMessage)this.instance;
         } else {
            ((ExtendableMessage)this.instance).extensions.makeImmutable();
            return (ExtendableMessage)super.buildPartial();
         }
      }

      public final BuilderType clearExtension(ExtensionLite<MessageType, ?> var1) {
         GeneratedExtension var2 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var2);
         this.copyOnWrite();
         this.ensureExtensionsAreMutable().clearField(var2.descriptor);
         return this;
      }

      protected void copyOnWriteInternal() {
         super.copyOnWriteInternal();
         ((ExtendableMessage)this.instance).extensions = ((ExtendableMessage)this.instance).extensions.clone();
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, Type> var1) {
         return ((ExtendableMessage)this.instance).getExtension(var1);
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2) {
         return ((ExtendableMessage)this.instance).getExtension(var1, var2);
      }

      public final <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1) {
         return ((ExtendableMessage)this.instance).getExtensionCount(var1);
      }

      public final <Type> boolean hasExtension(ExtensionLite<MessageType, Type> var1) {
         return ((ExtendableMessage)this.instance).hasExtension(var1);
      }

      void internalSetExtensionSet(FieldSet<ExtensionDescriptor> var1) {
         this.copyOnWrite();
         ((ExtendableMessage)this.instance).extensions = var1;
      }

      public final <Type> BuilderType setExtension(ExtensionLite<MessageType, List<Type>> var1, int var2, Type var3) {
         GeneratedExtension var4 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var4);
         this.copyOnWrite();
         this.ensureExtensionsAreMutable().setRepeatedField(var4.descriptor, var2, var4.singularToFieldSetType(var3));
         return this;
      }

      public final <Type> BuilderType setExtension(ExtensionLite<MessageType, Type> var1, Type var2) {
         GeneratedExtension var3 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var3);
         this.copyOnWrite();
         this.ensureExtensionsAreMutable().setField(var3.descriptor, var3.toFieldSetType(var2));
         return this;
      }
   }

   public abstract static class ExtendableMessage<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends GeneratedMessageLite<MessageType, BuilderType> implements ExtendableMessageOrBuilder<MessageType, BuilderType> {
      protected FieldSet<ExtensionDescriptor> extensions = FieldSet.emptySet();

      private void eagerlyMergeMessageSetExtension(CodedInputStream var1, GeneratedExtension<?, ?> var2, ExtensionRegistryLite var3, int var4) throws IOException {
         this.parseExtension(var1, var3, var2, WireFormat.makeTag(var4, 2), var4);
      }

      private void mergeMessageSetExtensionFromBytes(ByteString var1, ExtensionRegistryLite var2, GeneratedExtension<?, ?> var3) throws IOException {
         MessageLite var4 = (MessageLite)this.extensions.getField(var3.descriptor);
         MessageLite.Builder var7;
         if (var4 != null) {
            var7 = var4.toBuilder();
         } else {
            var7 = null;
         }

         MessageLite.Builder var5 = var7;
         if (var7 == null) {
            var5 = var3.getMessageDefaultInstance().newBuilderForType();
         }

         var5.mergeFrom(var1, var2);
         MessageLite var6 = var5.build();
         this.ensureExtensionsAreMutable().setField(var3.descriptor, var3.singularToFieldSetType(var6));
      }

      private <MessageType extends MessageLite> void mergeMessageSetExtensionFromCodedStream(MessageType var1, CodedInputStream var2, ExtensionRegistryLite var3) throws IOException {
         int var4 = 0;
         ByteString var6 = null;
         GeneratedExtension var7 = null;

         while(true) {
            int var5 = var2.readTag();
            if (var5 == 0) {
               break;
            }

            if (var5 == WireFormat.MESSAGE_SET_TYPE_ID_TAG) {
               var5 = var2.readUInt32();
               var4 = var5;
               if (var5 != 0) {
                  var7 = var3.findLiteExtensionByNumber(var1, var5);
                  var4 = var5;
               }
            } else if (var5 == WireFormat.MESSAGE_SET_MESSAGE_TAG) {
               if (var4 != 0 && var7 != null) {
                  this.eagerlyMergeMessageSetExtension(var2, var7, var3, var4);
                  var6 = null;
               } else {
                  var6 = var2.readBytes();
               }
            } else if (!var2.skipField(var5)) {
               break;
            }
         }

         var2.checkLastTagWas(WireFormat.MESSAGE_SET_ITEM_END_TAG);
         if (var6 != null && var4 != 0) {
            if (var7 != null) {
               this.mergeMessageSetExtensionFromBytes(var6, var3, var7);
            } else if (var6 != null) {
               this.mergeLengthDelimitedField(var4, var6);
            }
         }

      }

      private boolean parseExtension(CodedInputStream var1, ExtensionRegistryLite var2, GeneratedExtension<?, ?> var3, int var4, int var5) throws IOException {
         boolean var7;
         boolean var14;
         label80: {
            label79: {
               int var6 = WireFormat.getTagWireType(var4);
               if (var3 != null) {
                  if (var6 == FieldSet.getWireFormatForFieldType(var3.descriptor.getLiteType(), false)) {
                     var14 = false;
                     break label79;
                  }

                  if (var3.descriptor.isRepeated && var3.descriptor.type.isPackable() && var6 == FieldSet.getWireFormatForFieldType(var3.descriptor.getLiteType(), true)) {
                     var14 = false;
                     var7 = true;
                     break label80;
                  }
               }

               var14 = true;
            }

            var7 = false;
         }

         if (var14) {
            return this.parseUnknownField(var4, var1);
         } else {
            this.ensureExtensionsAreMutable();
            if (var7) {
               var5 = var1.pushLimit(var1.readRawVarint32());
               if (var3.descriptor.getLiteType() == WireFormat.FieldType.ENUM) {
                  while(var1.getBytesUntilLimit() > 0) {
                     var4 = var1.readEnum();
                     Internal.EnumLite var13 = var3.descriptor.getEnumType().findValueByNumber(var4);
                     if (var13 == null) {
                        return true;
                     }

                     this.extensions.addRepeatedField(var3.descriptor, var3.singularToFieldSetType(var13));
                  }
               } else {
                  while(var1.getBytesUntilLimit() > 0) {
                     Object var12 = FieldSet.readPrimitiveField(var1, var3.descriptor.getLiteType(), false);
                     this.extensions.addRepeatedField(var3.descriptor, var12);
                  }
               }

               var1.popLimit(var5);
            } else {
               var4 = null.$SwitchMap$com$google$protobuf$WireFormat$JavaType[var3.descriptor.getLiteJavaType().ordinal()];
               Object var11;
               if (var4 != 1) {
                  if (var4 != 2) {
                     var11 = FieldSet.readPrimitiveField(var1, var3.descriptor.getLiteType(), false);
                  } else {
                     var4 = var1.readEnum();
                     var11 = var3.descriptor.getEnumType().findValueByNumber(var4);
                     if (var11 == null) {
                        this.mergeVarintField(var5, var4);
                        return true;
                     }
                  }
               } else {
                  MessageLite.Builder var9 = null;
                  MessageLite.Builder var8 = var9;
                  if (!var3.descriptor.isRepeated()) {
                     MessageLite var10 = (MessageLite)this.extensions.getField(var3.descriptor);
                     var8 = var9;
                     if (var10 != null) {
                        var8 = var10.toBuilder();
                     }
                  }

                  var9 = var8;
                  if (var8 == null) {
                     var9 = var3.getMessageDefaultInstance().newBuilderForType();
                  }

                  if (var3.descriptor.getLiteType() == WireFormat.FieldType.GROUP) {
                     var1.readGroup(var3.getNumber(), var9, var2);
                  } else {
                     var1.readMessage(var9, var2);
                  }

                  var11 = var9.build();
               }

               if (var3.descriptor.isRepeated()) {
                  this.extensions.addRepeatedField(var3.descriptor, var3.singularToFieldSetType(var11));
               } else {
                  this.extensions.setField(var3.descriptor, var3.singularToFieldSetType(var11));
               }
            }

            return true;
         }
      }

      private void verifyExtensionContainingType(GeneratedExtension<MessageType, ?> var1) {
         if (var1.getContainingTypeDefaultInstance() != this.getDefaultInstanceForType()) {
            throw new IllegalArgumentException("This extension is for a different message type.  Please make sure that you are not suppressing any generics type warnings.");
         }
      }

      FieldSet<ExtensionDescriptor> ensureExtensionsAreMutable() {
         if (this.extensions.isImmutable()) {
            this.extensions = this.extensions.clone();
         }

         return this.extensions;
      }

      protected boolean extensionsAreInitialized() {
         return this.extensions.isInitialized();
      }

      protected int extensionsSerializedSize() {
         return this.extensions.getSerializedSize();
      }

      protected int extensionsSerializedSizeAsMessageSet() {
         return this.extensions.getMessageSetSerializedSize();
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, Type> var1) {
         GeneratedExtension var3 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var3);
         Object var2 = this.extensions.getField(var3.descriptor);
         return var2 == null ? var3.defaultValue : var3.fromFieldSetType(var2);
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2) {
         GeneratedExtension var3 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var3);
         return var3.singularFromFieldSetType(this.extensions.getRepeatedField(var3.descriptor, var2));
      }

      public final <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1) {
         GeneratedExtension var2 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var2);
         return this.extensions.getRepeatedFieldCount(var2.descriptor);
      }

      public final <Type> boolean hasExtension(ExtensionLite<MessageType, Type> var1) {
         GeneratedExtension var2 = GeneratedMessageLite.checkIsLite(var1);
         this.verifyExtensionContainingType(var2);
         return this.extensions.hasField(var2.descriptor);
      }

      protected final void mergeExtensionFields(MessageType var1) {
         if (this.extensions.isImmutable()) {
            this.extensions = this.extensions.clone();
         }

         this.extensions.mergeFrom(var1.extensions);
      }

      protected ExtendableMessage<MessageType, BuilderType>.ExtensionWriter newExtensionWriter() {
         return new ExtensionWriter(this, false);
      }

      protected ExtendableMessage<MessageType, BuilderType>.ExtensionWriter newMessageSetExtensionWriter() {
         return new ExtensionWriter(this, true);
      }

      protected <MessageType extends MessageLite> boolean parseUnknownField(MessageType var1, CodedInputStream var2, ExtensionRegistryLite var3, int var4) throws IOException {
         int var5 = WireFormat.getTagFieldNumber(var4);
         return this.parseExtension(var2, var3, var3.findLiteExtensionByNumber(var1, var5), var4, var5);
      }

      protected <MessageType extends MessageLite> boolean parseUnknownFieldAsMessageSet(MessageType var1, CodedInputStream var2, ExtensionRegistryLite var3, int var4) throws IOException {
         if (var4 == WireFormat.MESSAGE_SET_ITEM_TAG) {
            this.mergeMessageSetExtensionFromCodedStream(var1, var2, var3);
            return true;
         } else {
            return WireFormat.getTagWireType(var4) == 2 ? this.parseUnknownField(var1, var2, var3, var4) : var2.skipField(var4);
         }
      }

      protected class ExtensionWriter {
         private final Iterator<Map.Entry<ExtensionDescriptor, Object>> iter;
         private final boolean messageSetWireFormat;
         private Map.Entry<ExtensionDescriptor, Object> next;
         final ExtendableMessage this$0;

         private ExtensionWriter(ExtendableMessage var1, boolean var2) {
            this.this$0 = var1;
            Iterator var3 = var1.extensions.iterator();
            this.iter = var3;
            if (var3.hasNext()) {
               this.next = (Map.Entry)var3.next();
            }

            this.messageSetWireFormat = var2;
         }

         // $FF: synthetic method
         ExtensionWriter(ExtendableMessage var1, boolean var2, Object var3) {
            this(var1, var2);
         }

         public void writeUntil(int var1, CodedOutputStream var2) throws IOException {
            while(true) {
               Map.Entry var3 = this.next;
               if (var3 == null || ((ExtensionDescriptor)var3.getKey()).getNumber() >= var1) {
                  return;
               }

               ExtensionDescriptor var4 = (ExtensionDescriptor)this.next.getKey();
               if (this.messageSetWireFormat && var4.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !var4.isRepeated()) {
                  var2.writeMessageSetExtension(var4.getNumber(), (MessageLite)this.next.getValue());
               } else {
                  FieldSet.writeField(var4, this.next.getValue(), var2);
               }

               if (this.iter.hasNext()) {
                  this.next = (Map.Entry)this.iter.next();
               } else {
                  this.next = null;
               }
            }
         }
      }
   }

   public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage<MessageType, BuilderType>, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends MessageLiteOrBuilder {
      <Type> Type getExtension(ExtensionLite<MessageType, Type> var1);

      <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2);

      <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1);

      <Type> boolean hasExtension(ExtensionLite<MessageType, Type> var1);
   }

   static final class ExtensionDescriptor implements FieldSet.FieldDescriptorLite<ExtensionDescriptor> {
      final Internal.EnumLiteMap<?> enumTypeMap;
      final boolean isPacked;
      final boolean isRepeated;
      final int number;
      final WireFormat.FieldType type;

      ExtensionDescriptor(Internal.EnumLiteMap<?> var1, int var2, WireFormat.FieldType var3, boolean var4, boolean var5) {
         this.enumTypeMap = var1;
         this.number = var2;
         this.type = var3;
         this.isRepeated = var4;
         this.isPacked = var5;
      }

      public int compareTo(ExtensionDescriptor var1) {
         return this.number - var1.number;
      }

      public Internal.EnumLiteMap<?> getEnumType() {
         return this.enumTypeMap;
      }

      public WireFormat.JavaType getLiteJavaType() {
         return this.type.getJavaType();
      }

      public WireFormat.FieldType getLiteType() {
         return this.type;
      }

      public int getNumber() {
         return this.number;
      }

      public MessageLite.Builder internalMergeFrom(MessageLite.Builder var1, MessageLite var2) {
         return ((Builder)var1).mergeFrom((GeneratedMessageLite)var2);
      }

      public boolean isPacked() {
         return this.isPacked;
      }

      public boolean isRepeated() {
         return this.isRepeated;
      }
   }

   public static class GeneratedExtension<ContainingType extends MessageLite, Type> extends ExtensionLite<ContainingType, Type> {
      final ContainingType containingTypeDefaultInstance;
      final Type defaultValue;
      final ExtensionDescriptor descriptor;
      final MessageLite messageDefaultInstance;

      GeneratedExtension(ContainingType var1, Type var2, MessageLite var3, ExtensionDescriptor var4, Class var5) {
         if (var1 != null) {
            if (var4.getLiteType() == WireFormat.FieldType.MESSAGE && var3 == null) {
               throw new IllegalArgumentException("Null messageDefaultInstance");
            } else {
               this.containingTypeDefaultInstance = var1;
               this.defaultValue = var2;
               this.messageDefaultInstance = var3;
               this.descriptor = var4;
            }
         } else {
            throw new IllegalArgumentException("Null containingTypeDefaultInstance");
         }
      }

      Object fromFieldSetType(Object var1) {
         if (!this.descriptor.isRepeated()) {
            return this.singularFromFieldSetType(var1);
         } else if (this.descriptor.getLiteJavaType() != WireFormat.JavaType.ENUM) {
            return var1;
         } else {
            ArrayList var2 = new ArrayList();
            Iterator var3 = ((List)var1).iterator();

            while(var3.hasNext()) {
               var2.add(this.singularFromFieldSetType(var3.next()));
            }

            return var2;
         }
      }

      public ContainingType getContainingTypeDefaultInstance() {
         return this.containingTypeDefaultInstance;
      }

      public Type getDefaultValue() {
         return this.defaultValue;
      }

      public WireFormat.FieldType getLiteType() {
         return this.descriptor.getLiteType();
      }

      public MessageLite getMessageDefaultInstance() {
         return this.messageDefaultInstance;
      }

      public int getNumber() {
         return this.descriptor.getNumber();
      }

      public boolean isRepeated() {
         return this.descriptor.isRepeated;
      }

      Object singularFromFieldSetType(Object var1) {
         Object var2 = var1;
         if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) {
            var2 = this.descriptor.enumTypeMap.findValueByNumber((Integer)var1);
         }

         return var2;
      }

      Object singularToFieldSetType(Object var1) {
         Object var2 = var1;
         if (this.descriptor.getLiteJavaType() == WireFormat.JavaType.ENUM) {
            var2 = ((Internal.EnumLite)var1).getNumber();
         }

         return var2;
      }

      Object toFieldSetType(Object var1) {
         if (!this.descriptor.isRepeated()) {
            return this.singularToFieldSetType(var1);
         } else if (this.descriptor.getLiteJavaType() != WireFormat.JavaType.ENUM) {
            return var1;
         } else {
            ArrayList var2 = new ArrayList();
            Iterator var3 = ((List)var1).iterator();

            while(var3.hasNext()) {
               var2.add(this.singularToFieldSetType(var3.next()));
            }

            return var2;
         }
      }
   }

   public static enum MethodToInvoke {
      private static final MethodToInvoke[] $VALUES;
      BUILD_MESSAGE_INFO,
      GET_DEFAULT_INSTANCE,
      GET_MEMOIZED_IS_INITIALIZED,
      GET_PARSER,
      NEW_BUILDER,
      NEW_MUTABLE_INSTANCE,
      SET_MEMOIZED_IS_INITIALIZED;

      static {
         MethodToInvoke var6 = new MethodToInvoke("GET_MEMOIZED_IS_INITIALIZED", 0);
         GET_MEMOIZED_IS_INITIALIZED = var6;
         MethodToInvoke var2 = new MethodToInvoke("SET_MEMOIZED_IS_INITIALIZED", 1);
         SET_MEMOIZED_IS_INITIALIZED = var2;
         MethodToInvoke var0 = new MethodToInvoke("BUILD_MESSAGE_INFO", 2);
         BUILD_MESSAGE_INFO = var0;
         MethodToInvoke var1 = new MethodToInvoke("NEW_MUTABLE_INSTANCE", 3);
         NEW_MUTABLE_INSTANCE = var1;
         MethodToInvoke var3 = new MethodToInvoke("NEW_BUILDER", 4);
         NEW_BUILDER = var3;
         MethodToInvoke var5 = new MethodToInvoke("GET_DEFAULT_INSTANCE", 5);
         GET_DEFAULT_INSTANCE = var5;
         MethodToInvoke var4 = new MethodToInvoke("GET_PARSER", 6);
         GET_PARSER = var4;
         $VALUES = new MethodToInvoke[]{var6, var2, var0, var1, var3, var5, var4};
      }
   }

   protected static final class SerializedForm implements Serializable {
      private static final long serialVersionUID = 0L;
      private final byte[] asBytes;
      private final Class<?> messageClass;
      private final String messageClassName;

      SerializedForm(MessageLite var1) {
         Class var2 = var1.getClass();
         this.messageClass = var2;
         this.messageClassName = var2.getName();
         this.asBytes = var1.toByteArray();
      }

      public static SerializedForm of(MessageLite var0) {
         return new SerializedForm(var0);
      }

      @Deprecated
      private Object readResolveFallback() throws ObjectStreamException {
         StringBuilder var2;
         try {
            java.lang.reflect.Field var8 = this.resolveMessageClass().getDeclaredField("defaultInstance");
            var8.setAccessible(true);
            MessageLite var9 = ((MessageLite)var8.get((Object)null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            return var9;
         } catch (ClassNotFoundException var3) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Unable to find proto buffer class: ");
            var1.append(this.messageClassName);
            throw new RuntimeException(var1.toString(), var3);
         } catch (NoSuchFieldException var4) {
            var2 = new StringBuilder();
            var2.append("Unable to find defaultInstance in ");
            var2.append(this.messageClassName);
            throw new RuntimeException(var2.toString(), var4);
         } catch (SecurityException var5) {
            var2 = new StringBuilder();
            var2.append("Unable to call defaultInstance in ");
            var2.append(this.messageClassName);
            throw new RuntimeException(var2.toString(), var5);
         } catch (IllegalAccessException var6) {
            throw new RuntimeException("Unable to call parsePartialFrom", var6);
         } catch (InvalidProtocolBufferException var7) {
            throw new RuntimeException("Unable to understand proto buffer", var7);
         }
      }

      private Class<?> resolveMessageClass() throws ClassNotFoundException {
         Class var1 = this.messageClass;
         if (var1 == null) {
            var1 = Class.forName(this.messageClassName);
         }

         return var1;
      }

      protected Object readResolve() throws ObjectStreamException {
         StringBuilder var1;
         try {
            java.lang.reflect.Field var8 = this.resolveMessageClass().getDeclaredField("DEFAULT_INSTANCE");
            var8.setAccessible(true);
            MessageLite var9 = ((MessageLite)var8.get((Object)null)).newBuilderForType().mergeFrom(this.asBytes).buildPartial();
            return var9;
         } catch (ClassNotFoundException var3) {
            var1 = new StringBuilder();
            var1.append("Unable to find proto buffer class: ");
            var1.append(this.messageClassName);
            throw new RuntimeException(var1.toString(), var3);
         } catch (NoSuchFieldException var4) {
            return this.readResolveFallback();
         } catch (SecurityException var5) {
            var1 = new StringBuilder();
            var1.append("Unable to call DEFAULT_INSTANCE in ");
            var1.append(this.messageClassName);
            throw new RuntimeException(var1.toString(), var5);
         } catch (IllegalAccessException var6) {
            throw new RuntimeException("Unable to call parsePartialFrom", var6);
         } catch (InvalidProtocolBufferException var7) {
            throw new RuntimeException("Unable to understand proto buffer", var7);
         }
      }
   }
}
