package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public abstract class GeneratedMessageV3 extends AbstractMessage implements Serializable {
   protected static boolean alwaysUseFieldBuilders;
   private static final long serialVersionUID = 1L;
   protected UnknownFieldSet unknownFields;

   protected GeneratedMessageV3() {
      this.unknownFields = UnknownFieldSet.getDefaultInstance();
   }

   protected GeneratedMessageV3(Builder<?> var1) {
      this.unknownFields = var1.getUnknownFields();
   }

   protected static boolean canUseUnsafe() {
      boolean var0;
      if (UnsafeUtil.hasUnsafeArrayOperations() && UnsafeUtil.hasUnsafeByteBufferOperations()) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   private static <MessageType extends ExtendableMessage<MessageType>, T> Extension<MessageType, T> checkNotLite(ExtensionLite<MessageType, T> var0) {
      if (!var0.isLite()) {
         return (Extension)var0;
      } else {
         throw new IllegalArgumentException("Expected non-lite extension.");
      }
   }

   protected static int computeStringSize(int var0, Object var1) {
      return var1 instanceof String ? CodedOutputStream.computeStringSize(var0, (String)var1) : CodedOutputStream.computeBytesSize(var0, (ByteString)var1);
   }

   protected static int computeStringSizeNoTag(Object var0) {
      return var0 instanceof String ? CodedOutputStream.computeStringSizeNoTag((String)var0) : CodedOutputStream.computeBytesSizeNoTag((ByteString)var0);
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

   static void enableAlwaysUseFieldBuildersForTesting() {
      setAlwaysUseFieldBuildersForTesting(true);
   }

   private Map<Descriptors.FieldDescriptor, Object> getAllFieldsMutable(boolean var1) {
      TreeMap var7 = new TreeMap();
      List var6 = this.internalGetFieldAccessorTable().descriptor.getFields();

      int var3;
      for(int var2 = 0; var2 < var6.size(); var2 = var3 + 1) {
         Descriptors.FieldDescriptor var5 = (Descriptors.FieldDescriptor)var6.get(var2);
         Descriptors.OneofDescriptor var4 = var5.getContainingOneof();
         Descriptors.FieldDescriptor var8;
         if (var4 != null) {
            var3 = var2 + (var4.getFieldCount() - 1);
            if (!this.hasOneof(var4)) {
               continue;
            }

            var8 = this.getOneofFieldDescriptor(var4);
         } else {
            if (var5.isRepeated()) {
               List var9 = (List)this.getField(var5);
               var3 = var2;
               if (!var9.isEmpty()) {
                  var7.put(var5, var9);
                  var3 = var2;
               }
               continue;
            }

            var3 = var2;
            var8 = var5;
            if (!this.hasField(var5)) {
               var3 = var2;
               continue;
            }
         }

         if (var1 && var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.STRING) {
            var7.put(var8, this.getFieldRaw(var8));
         } else {
            var7.put(var8, this.getField(var8));
         }
      }

      return var7;
   }

   private static java.lang.reflect.Method getMethodOrDie(Class var0, String var1, Class... var2) {
      try {
         java.lang.reflect.Method var6 = var0.getMethod(var1, var2);
         return var6;
      } catch (NoSuchMethodException var4) {
         StringBuilder var5 = new StringBuilder();
         var5.append("Generated message class \"");
         var5.append(var0.getName());
         var5.append("\" missing method \"");
         var5.append(var1);
         var5.append("\".");
         throw new RuntimeException(var5.toString(), var4);
      }
   }

   private static Object invokeOrDie(java.lang.reflect.Method var0, Object var1, Object... var2) {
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

   private static <V> void maybeSerializeBooleanEntryTo(CodedOutputStream var0, Map<Boolean, V> var1, MapEntry<Boolean, V> var2, int var3, boolean var4) throws IOException {
      if (var1.containsKey(var4)) {
         var0.writeMessage(var3, var2.newBuilderForType().setKey(var4).setValue(var1.get(var4)).build());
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

   protected static Internal.BooleanList newBooleanList() {
      return new BooleanArrayList();
   }

   protected static Internal.DoubleList newDoubleList() {
      return new DoubleArrayList();
   }

   protected static Internal.FloatList newFloatList() {
      return new FloatArrayList();
   }

   protected static Internal.IntList newIntList() {
      return new IntArrayList();
   }

   protected static Internal.LongList newLongList() {
      return new LongArrayList();
   }

   protected static <M extends Message> M parseDelimitedWithIOException(Parser<M> var0, InputStream var1) throws IOException {
      try {
         Message var3 = (Message)var0.parseDelimitedFrom(var1);
         return var3;
      } catch (InvalidProtocolBufferException var2) {
         throw var2.unwrapIOException();
      }
   }

   protected static <M extends Message> M parseDelimitedWithIOException(Parser<M> var0, InputStream var1, ExtensionRegistryLite var2) throws IOException {
      try {
         Message var4 = (Message)var0.parseDelimitedFrom(var1, var2);
         return var4;
      } catch (InvalidProtocolBufferException var3) {
         throw var3.unwrapIOException();
      }
   }

   protected static <M extends Message> M parseWithIOException(Parser<M> var0, CodedInputStream var1) throws IOException {
      try {
         Message var3 = (Message)var0.parseFrom(var1);
         return var3;
      } catch (InvalidProtocolBufferException var2) {
         throw var2.unwrapIOException();
      }
   }

   protected static <M extends Message> M parseWithIOException(Parser<M> var0, CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
      try {
         Message var4 = (Message)var0.parseFrom(var1, var2);
         return var4;
      } catch (InvalidProtocolBufferException var3) {
         throw var3.unwrapIOException();
      }
   }

   protected static <M extends Message> M parseWithIOException(Parser<M> var0, InputStream var1) throws IOException {
      try {
         Message var3 = (Message)var0.parseFrom(var1);
         return var3;
      } catch (InvalidProtocolBufferException var2) {
         throw var2.unwrapIOException();
      }
   }

   protected static <M extends Message> M parseWithIOException(Parser<M> var0, InputStream var1, ExtensionRegistryLite var2) throws IOException {
      try {
         Message var4 = (Message)var0.parseFrom(var1, var2);
         return var4;
      } catch (InvalidProtocolBufferException var3) {
         throw var3.unwrapIOException();
      }
   }

   protected static <V> void serializeBooleanMapTo(CodedOutputStream var0, MapField<Boolean, V> var1, MapEntry<Boolean, V> var2, int var3) throws IOException {
      Map var4 = var1.getMap();
      if (!var0.isSerializationDeterministic()) {
         serializeMapTo(var0, var4, var2, var3);
      } else {
         maybeSerializeBooleanEntryTo(var0, var4, var2, var3, false);
         maybeSerializeBooleanEntryTo(var0, var4, var2, var3, true);
      }
   }

   protected static <V> void serializeIntegerMapTo(CodedOutputStream var0, MapField<Integer, V> var1, MapEntry<Integer, V> var2, int var3) throws IOException {
      Map var7 = var1.getMap();
      if (!var0.isSerializationDeterministic()) {
         serializeMapTo(var0, var7, var2, var3);
      } else {
         int var6 = var7.size();
         int[] var8 = new int[var6];
         Iterator var9 = var7.keySet().iterator();
         int var5 = 0;

         int var4;
         for(var4 = 0; var9.hasNext(); ++var4) {
            var8[var4] = (Integer)var9.next();
         }

         Arrays.sort(var8);

         for(var4 = var5; var4 < var6; ++var4) {
            var5 = var8[var4];
            var0.writeMessage(var3, var2.newBuilderForType().setKey(var5).setValue(var7.get(var5)).build());
         }

      }
   }

   protected static <V> void serializeLongMapTo(CodedOutputStream var0, MapField<Long, V> var1, MapEntry<Long, V> var2, int var3) throws IOException {
      Map var11 = var1.getMap();
      if (!var0.isSerializationDeterministic()) {
         serializeMapTo(var0, var11, var2, var3);
      } else {
         int var6 = var11.size();
         long[] var10 = new long[var6];
         Iterator var9 = var11.keySet().iterator();
         byte var5 = 0;

         int var4;
         for(var4 = 0; var9.hasNext(); ++var4) {
            var10[var4] = (Long)var9.next();
         }

         Arrays.sort(var10);

         for(var4 = var5; var4 < var6; ++var4) {
            long var7 = var10[var4];
            var0.writeMessage(var3, var2.newBuilderForType().setKey(var7).setValue(var11.get(var7)).build());
         }

      }
   }

   private static <K, V> void serializeMapTo(CodedOutputStream var0, Map<K, V> var1, MapEntry<K, V> var2, int var3) throws IOException {
      Iterator var5 = var1.entrySet().iterator();

      while(var5.hasNext()) {
         Map.Entry var4 = (Map.Entry)var5.next();
         var0.writeMessage(var3, var2.newBuilderForType().setKey(var4.getKey()).setValue(var4.getValue()).build());
      }

   }

   protected static <V> void serializeStringMapTo(CodedOutputStream var0, MapField<String, V> var1, MapEntry<String, V> var2, int var3) throws IOException {
      Map var8 = var1.getMap();
      if (!var0.isSerializationDeterministic()) {
         serializeMapTo(var0, var8, var2, var3);
      } else {
         String[] var6 = new String[var8.size()];
         var6 = (String[])var8.keySet().toArray(var6);
         Arrays.sort(var6);
         int var5 = var6.length;

         for(int var4 = 0; var4 < var5; ++var4) {
            String var7 = var6[var4];
            var0.writeMessage(var3, var2.newBuilderForType().setKey(var7).setValue(var8.get(var7)).build());
         }

      }
   }

   static void setAlwaysUseFieldBuildersForTesting(boolean var0) {
      alwaysUseFieldBuilders = var0;
   }

   protected static void writeString(CodedOutputStream var0, int var1, Object var2) throws IOException {
      if (var2 instanceof String) {
         var0.writeString(var1, (String)var2);
      } else {
         var0.writeBytes(var1, (ByteString)var2);
      }

   }

   protected static void writeStringNoTag(CodedOutputStream var0, Object var1) throws IOException {
      if (var1 instanceof String) {
         var0.writeStringNoTag((String)var1);
      } else {
         var0.writeBytesNoTag((ByteString)var1);
      }

   }

   public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
      return Collections.unmodifiableMap(this.getAllFieldsMutable(false));
   }

   Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
      return Collections.unmodifiableMap(this.getAllFieldsMutable(true));
   }

   public Descriptors.Descriptor getDescriptorForType() {
      return this.internalGetFieldAccessorTable().descriptor;
   }

   public Object getField(Descriptors.FieldDescriptor var1) {
      return this.internalGetFieldAccessorTable().getField(var1).get(this);
   }

   Object getFieldRaw(Descriptors.FieldDescriptor var1) {
      return this.internalGetFieldAccessorTable().getField(var1).getRaw(this);
   }

   public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
      return this.internalGetFieldAccessorTable().getOneof(var1).get(this);
   }

   public Parser<? extends GeneratedMessageV3> getParserForType() {
      throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
   }

   public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
      return this.internalGetFieldAccessorTable().getField(var1).getRepeated(this, var2);
   }

   public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
      return this.internalGetFieldAccessorTable().getField(var1).getRepeatedCount(this);
   }

   public int getSerializedSize() {
      int var1 = this.memoizedSize;
      if (var1 != -1) {
         return var1;
      } else {
         this.memoizedSize = MessageReflection.getSerializedSize(this, this.getAllFieldsRaw());
         return this.memoizedSize;
      }
   }

   public UnknownFieldSet getUnknownFields() {
      throw new UnsupportedOperationException("This is supposed to be overridden by subclasses.");
   }

   public boolean hasField(Descriptors.FieldDescriptor var1) {
      return this.internalGetFieldAccessorTable().getField(var1).has(this);
   }

   public boolean hasOneof(Descriptors.OneofDescriptor var1) {
      return this.internalGetFieldAccessorTable().getOneof(var1).has(this);
   }

   protected abstract FieldAccessorTable internalGetFieldAccessorTable();

   protected MapField internalGetMapField(int var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("No map fields found in ");
      var2.append(this.getClass().getName());
      throw new RuntimeException(var2.toString());
   }

   public boolean isInitialized() {
      Iterator var1 = this.getDescriptorForType().getFields().iterator();

      while(true) {
         while(true) {
            Descriptors.FieldDescriptor var2;
            do {
               if (!var1.hasNext()) {
                  return true;
               }

               var2 = (Descriptors.FieldDescriptor)var1.next();
               if (var2.isRequired() && !this.hasField(var2)) {
                  return false;
               }
            } while(var2.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE);

            if (var2.isRepeated()) {
               Iterator var3 = ((List)this.getField(var2)).iterator();

               while(var3.hasNext()) {
                  if (!((Message)var3.next()).isInitialized()) {
                     return false;
                  }
               }
            } else if (this.hasField(var2) && !((Message)this.getField(var2)).isInitialized()) {
               return false;
            }
         }
      }
   }

   protected void makeExtensionsImmutable() {
   }

   protected void mergeFromAndMakeImmutableInternal(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
      Schema var3 = Protobuf.getInstance().schemaFor((Object)this);

      try {
         var3.mergeFrom(this, CodedInputStreamReader.forCodedInput(var1), var2);
      } catch (InvalidProtocolBufferException var4) {
         throw var4.setUnfinishedMessage(this);
      } catch (IOException var5) {
         throw (new InvalidProtocolBufferException(var5)).setUnfinishedMessage(this);
      }

      var3.makeImmutable(this);
   }

   protected Message.Builder newBuilderForType(AbstractMessage.BuilderParent var1) {
      return this.newBuilderForType(new BuilderParent(this, var1) {
         final GeneratedMessageV3 this$0;
         final AbstractMessage.BuilderParent val$parent;

         {
            this.this$0 = var1;
            this.val$parent = var2;
         }

         public void markDirty() {
            this.val$parent.markDirty();
         }
      });
   }

   protected abstract Message.Builder newBuilderForType(BuilderParent var1);

   protected Object newInstance(UnusedPrivateParameter var1) {
      throw new UnsupportedOperationException("This method must be overridden by the subclass.");
   }

   protected boolean parseUnknownField(CodedInputStream var1, UnknownFieldSet.Builder var2, ExtensionRegistryLite var3, int var4) throws IOException {
      return var1.shouldDiscardUnknownFields() ? var1.skipField(var4) : var2.mergeFieldFrom(var4, var1);
   }

   protected boolean parseUnknownFieldProto3(CodedInputStream var1, UnknownFieldSet.Builder var2, ExtensionRegistryLite var3, int var4) throws IOException {
      return this.parseUnknownField(var1, var2, var3, var4);
   }

   protected Object writeReplace() throws ObjectStreamException {
      return new GeneratedMessageLite.SerializedForm(this);
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      MessageReflection.writeMessageTo(this, this.getAllFieldsRaw(), var1, false);
   }

   public abstract static class Builder<BuilderType extends Builder<BuilderType>> extends AbstractMessage.Builder<BuilderType> {
      private BuilderParent builderParent;
      private boolean isClean;
      private Builder<BuilderType>.BuilderParentImpl meAsParent;
      private UnknownFieldSet unknownFields;

      protected Builder() {
         this((BuilderParent)null);
      }

      protected Builder(BuilderParent var1) {
         this.unknownFields = UnknownFieldSet.getDefaultInstance();
         this.builderParent = var1;
      }

      private Map<Descriptors.FieldDescriptor, Object> getAllFieldsMutable() {
         TreeMap var6 = new TreeMap();
         List var5 = this.internalGetFieldAccessorTable().descriptor.getFields();

         int var2;
         for(int var1 = 0; var1 < var5.size(); var1 = var2 + 1) {
            Descriptors.FieldDescriptor var4 = (Descriptors.FieldDescriptor)var5.get(var1);
            Descriptors.OneofDescriptor var3 = var4.getContainingOneof();
            Descriptors.FieldDescriptor var7;
            if (var3 != null) {
               var2 = var1 + (var3.getFieldCount() - 1);
               if (!this.hasOneof(var3)) {
                  continue;
               }

               var7 = this.getOneofFieldDescriptor(var3);
            } else {
               if (var4.isRepeated()) {
                  List var8 = (List)this.getField(var4);
                  var2 = var1;
                  if (!var8.isEmpty()) {
                     var6.put(var4, var8);
                     var2 = var1;
                  }
                  continue;
               }

               var2 = var1;
               var7 = var4;
               if (!this.hasField(var4)) {
                  var2 = var1;
                  continue;
               }
            }

            var6.put(var7, this.getField(var7));
         }

         return var6;
      }

      private BuilderType setUnknownFieldsInternal(UnknownFieldSet var1) {
         this.unknownFields = var1;
         this.onChanged();
         return this;
      }

      public BuilderType addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         this.internalGetFieldAccessorTable().getField(var1).addRepeated(this, var2);
         return this;
      }

      public BuilderType clear() {
         this.unknownFields = UnknownFieldSet.getDefaultInstance();
         this.onChanged();
         return this;
      }

      public BuilderType clearField(Descriptors.FieldDescriptor var1) {
         this.internalGetFieldAccessorTable().getField(var1).clear(this);
         return this;
      }

      public BuilderType clearOneof(Descriptors.OneofDescriptor var1) {
         this.internalGetFieldAccessorTable().getOneof(var1).clear(this);
         return this;
      }

      public BuilderType clone() {
         Builder var1 = (Builder)this.getDefaultInstanceForType().newBuilderForType();
         var1.mergeFrom(this.buildPartial());
         return var1;
      }

      void dispose() {
         this.builderParent = null;
      }

      public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
         return Collections.unmodifiableMap(this.getAllFieldsMutable());
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return this.internalGetFieldAccessorTable().descriptor;
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         Object var2 = this.internalGetFieldAccessorTable().getField(var1).get(this);
         return var1.isRepeated() ? Collections.unmodifiableList((List)var2) : var2;
      }

      public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor var1) {
         return this.internalGetFieldAccessorTable().getField(var1).getBuilder(this);
      }

      public Descriptors.FieldDescriptor getOneofFieldDescriptor(Descriptors.OneofDescriptor var1) {
         return this.internalGetFieldAccessorTable().getOneof(var1).get(this);
      }

      protected BuilderParent getParentForChildren() {
         if (this.meAsParent == null) {
            this.meAsParent = new BuilderParentImpl(this);
         }

         return this.meAsParent;
      }

      public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
         return this.internalGetFieldAccessorTable().getField(var1).getRepeated(this, var2);
      }

      public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor var1, int var2) {
         return this.internalGetFieldAccessorTable().getField(var1).getRepeatedBuilder(this, var2);
      }

      public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
         return this.internalGetFieldAccessorTable().getField(var1).getRepeatedCount(this);
      }

      public final UnknownFieldSet getUnknownFields() {
         return this.unknownFields;
      }

      public boolean hasField(Descriptors.FieldDescriptor var1) {
         return this.internalGetFieldAccessorTable().getField(var1).has(this);
      }

      public boolean hasOneof(Descriptors.OneofDescriptor var1) {
         return this.internalGetFieldAccessorTable().getOneof(var1).has(this);
      }

      protected abstract FieldAccessorTable internalGetFieldAccessorTable();

      protected MapField internalGetMapField(int var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("No map fields found in ");
         var2.append(this.getClass().getName());
         throw new RuntimeException(var2.toString());
      }

      protected MapField internalGetMutableMapField(int var1) {
         StringBuilder var2 = new StringBuilder();
         var2.append("No map fields found in ");
         var2.append(this.getClass().getName());
         throw new RuntimeException(var2.toString());
      }

      protected boolean isClean() {
         return this.isClean;
      }

      public boolean isInitialized() {
         Iterator var1 = this.getDescriptorForType().getFields().iterator();

         while(true) {
            while(true) {
               Descriptors.FieldDescriptor var2;
               do {
                  if (!var1.hasNext()) {
                     return true;
                  }

                  var2 = (Descriptors.FieldDescriptor)var1.next();
                  if (var2.isRequired() && !this.hasField(var2)) {
                     return false;
                  }
               } while(var2.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE);

               if (var2.isRepeated()) {
                  Iterator var3 = ((List)this.getField(var2)).iterator();

                  while(var3.hasNext()) {
                     if (!((Message)var3.next()).isInitialized()) {
                        return false;
                     }
                  }
               } else if (this.hasField(var2) && !((Message)this.getField(var2)).isInitialized()) {
                  return false;
               }
            }
         }
      }

      protected void markClean() {
         this.isClean = true;
      }

      public BuilderType mergeUnknownFields(UnknownFieldSet var1) {
         return this.setUnknownFields(UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(var1).build());
      }

      public Message.Builder newBuilderForField(Descriptors.FieldDescriptor var1) {
         return this.internalGetFieldAccessorTable().getField(var1).newBuilder();
      }

      protected void onBuilt() {
         if (this.builderParent != null) {
            this.markClean();
         }

      }

      protected final void onChanged() {
         if (this.isClean) {
            BuilderParent var1 = this.builderParent;
            if (var1 != null) {
               var1.markDirty();
               this.isClean = false;
            }
         }

      }

      public BuilderType setField(Descriptors.FieldDescriptor var1, Object var2) {
         this.internalGetFieldAccessorTable().getField(var1).set(this, var2);
         return this;
      }

      public BuilderType setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         this.internalGetFieldAccessorTable().getField(var1).setRepeated(this, var2, var3);
         return this;
      }

      public BuilderType setUnknownFields(UnknownFieldSet var1) {
         return this.setUnknownFieldsInternal(var1);
      }

      protected BuilderType setUnknownFieldsProto3(UnknownFieldSet var1) {
         return this.setUnknownFieldsInternal(var1);
      }

      private class BuilderParentImpl implements BuilderParent {
         final Builder this$0;

         private BuilderParentImpl(Builder var1) {
            this.this$0 = var1;
         }

         // $FF: synthetic method
         BuilderParentImpl(Builder var1, Object var2) {
            this(var1);
         }

         public void markDirty() {
            this.this$0.onChanged();
         }
      }
   }

   protected interface BuilderParent extends AbstractMessage.BuilderParent {
   }

   public abstract static class ExtendableBuilder<MessageType extends ExtendableMessage, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<BuilderType> implements ExtendableMessageOrBuilder<MessageType> {
      private FieldSet.Builder<Descriptors.FieldDescriptor> extensions;

      protected ExtendableBuilder() {
      }

      protected ExtendableBuilder(BuilderParent var1) {
         super(var1);
      }

      private FieldSet<Descriptors.FieldDescriptor> buildExtensions() {
         FieldSet.Builder var1 = this.extensions;
         FieldSet var2;
         if (var1 == null) {
            var2 = FieldSet.emptySet();
         } else {
            var2 = var1.build();
         }

         return var2;
      }

      private void ensureExtensionsIsMutable() {
         if (this.extensions == null) {
            this.extensions = FieldSet.newBuilder();
         }

      }

      private void verifyContainingType(Descriptors.FieldDescriptor var1) {
         if (var1.getContainingType() != this.getDescriptorForType()) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
         }
      }

      private void verifyExtensionContainingType(Extension<MessageType, ?> var1) {
         if (var1.getDescriptor().getContainingType() != this.getDescriptorForType()) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Extension is for type \"");
            var2.append(var1.getDescriptor().getContainingType().getFullName());
            var2.append("\" which does not match message type \"");
            var2.append(this.getDescriptorForType().getFullName());
            var2.append("\".");
            throw new IllegalArgumentException(var2.toString());
         }
      }

      public final <Type> BuilderType addExtension(Extension<MessageType, List<Type>> var1, Type var2) {
         return this.addExtension((ExtensionLite)var1, var2);
      }

      public final <Type> BuilderType addExtension(ExtensionLite<MessageType, List<Type>> var1, Type var2) {
         Extension var4 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         this.ensureExtensionsIsMutable();
         Descriptors.FieldDescriptor var3 = var4.getDescriptor();
         this.extensions.addRepeatedField(var3, var4.singularToReflectionType(var2));
         this.onChanged();
         return this;
      }

      public <Type> BuilderType addExtension(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1, Type var2) {
         return this.addExtension((ExtensionLite)var1, var2);
      }

      public BuilderType addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            this.ensureExtensionsIsMutable();
            this.extensions.addRepeatedField(var1, var2);
            this.onChanged();
            return this;
         } else {
            return (ExtendableBuilder)super.addRepeatedField(var1, var2);
         }
      }

      public BuilderType clear() {
         this.extensions = null;
         return (ExtendableBuilder)super.clear();
      }

      public final <Type> BuilderType clearExtension(Extension<MessageType, ?> var1) {
         return this.clearExtension((ExtensionLite)var1);
      }

      public final BuilderType clearExtension(ExtensionLite<MessageType, ?> var1) {
         Extension var2 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         this.ensureExtensionsIsMutable();
         this.extensions.clearField(var2.getDescriptor());
         this.onChanged();
         return this;
      }

      public <Type> BuilderType clearExtension(GeneratedMessage.GeneratedExtension<MessageType, ?> var1) {
         return this.clearExtension((ExtensionLite)var1);
      }

      public BuilderType clearField(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            this.ensureExtensionsIsMutable();
            this.extensions.clearField(var1);
            this.onChanged();
            return this;
         } else {
            return (ExtendableBuilder)super.clearField(var1);
         }
      }

      protected boolean extensionsAreInitialized() {
         FieldSet.Builder var2 = this.extensions;
         boolean var1;
         if (var2 == null) {
            var1 = true;
         } else {
            var1 = var2.isInitialized();
         }

         return var1;
      }

      public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
         Map var2 = super.getAllFieldsMutable();
         FieldSet.Builder var1 = this.extensions;
         if (var1 != null) {
            var2.putAll(var1.getAllFields());
         }

         return Collections.unmodifiableMap(var2);
      }

      public final <Type> Type getExtension(Extension<MessageType, Type> var1) {
         return this.getExtension((ExtensionLite)var1);
      }

      public final <Type> Type getExtension(Extension<MessageType, List<Type>> var1, int var2) {
         return this.getExtension((ExtensionLite)var1, var2);
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, Type> var1) {
         Extension var2 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         Descriptors.FieldDescriptor var3 = var2.getDescriptor();
         FieldSet.Builder var4 = this.extensions;
         Object var5;
         if (var4 == null) {
            var5 = null;
         } else {
            var5 = var4.getField(var3);
         }

         if (var5 == null) {
            if (var3.isRepeated()) {
               return Collections.emptyList();
            } else {
               return var3.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? var2.getMessageDefaultInstance() : var2.fromReflectionType(var3.getDefaultValue());
            }
         } else {
            return var2.fromReflectionType(var5);
         }
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2) {
         Extension var5 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var5);
         Descriptors.FieldDescriptor var4 = var5.getDescriptor();
         FieldSet.Builder var3 = this.extensions;
         if (var3 != null) {
            return var5.singularFromReflectionType(var3.getRepeatedField(var4, var2));
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      public final <Type> Type getExtension(GeneratedMessage.GeneratedExtension<MessageType, Type> var1) {
         return this.getExtension((ExtensionLite)var1);
      }

      public final <Type> Type getExtension(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1, int var2) {
         return this.getExtension((ExtensionLite)var1, var2);
      }

      public final <Type> int getExtensionCount(Extension<MessageType, List<Type>> var1) {
         return this.getExtensionCount((ExtensionLite)var1);
      }

      public final <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1) {
         Extension var4 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         Descriptors.FieldDescriptor var3 = var4.getDescriptor();
         FieldSet.Builder var5 = this.extensions;
         int var2;
         if (var5 == null) {
            var2 = 0;
         } else {
            var2 = var5.getRepeatedFieldCount(var3);
         }

         return var2;
      }

      public final <Type> int getExtensionCount(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1) {
         return this.getExtensionCount((ExtensionLite)var1);
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            FieldSet.Builder var2 = this.extensions;
            Object var3;
            if (var2 == null) {
               var3 = null;
            } else {
               var3 = var2.getField(var1);
            }

            if (var3 == null) {
               return var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? DynamicMessage.getDefaultInstance(var1.getMessageType()) : var1.getDefaultValue();
            } else {
               return var3;
            }
         } else {
            return super.getField(var1);
         }
      }

      public Message.Builder getFieldBuilder(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
               this.ensureExtensionsIsMutable();
               Object var2 = this.extensions.getFieldAllowBuilders(var1);
               if (var2 == null) {
                  DynamicMessage.Builder var4 = DynamicMessage.newBuilder(var1.getMessageType());
                  this.extensions.setField(var1, var4);
                  this.onChanged();
                  return var4;
               } else if (var2 instanceof Message.Builder) {
                  return (Message.Builder)var2;
               } else if (var2 instanceof Message) {
                  Message.Builder var3 = ((Message)var2).toBuilder();
                  this.extensions.setField(var1, var3);
                  this.onChanged();
                  return var3;
               } else {
                  throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
               }
            } else {
               throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
            }
         } else {
            return super.getFieldBuilder(var1);
         }
      }

      public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            FieldSet.Builder var3 = this.extensions;
            if (var3 != null) {
               return var3.getRepeatedField(var1, var2);
            } else {
               throw new IndexOutOfBoundsException();
            }
         } else {
            return super.getRepeatedField(var1, var2);
         }
      }

      public Message.Builder getRepeatedFieldBuilder(Descriptors.FieldDescriptor var1, int var2) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            this.ensureExtensionsIsMutable();
            if (var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
               Object var3 = this.extensions.getRepeatedFieldAllowBuilders(var1, var2);
               if (var3 instanceof Message.Builder) {
                  return (Message.Builder)var3;
               } else if (var3 instanceof Message) {
                  Message.Builder var4 = ((Message)var3).toBuilder();
                  this.extensions.setRepeatedField(var1, var2, var4);
                  this.onChanged();
                  return var4;
               } else {
                  throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
               }
            } else {
               throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
            }
         } else {
            return super.getRepeatedFieldBuilder(var1, var2);
         }
      }

      public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            FieldSet.Builder var3 = this.extensions;
            int var2;
            if (var3 == null) {
               var2 = 0;
            } else {
               var2 = var3.getRepeatedFieldCount(var1);
            }

            return var2;
         } else {
            return super.getRepeatedFieldCount(var1);
         }
      }

      public final <Type> boolean hasExtension(Extension<MessageType, Type> var1) {
         return this.hasExtension((ExtensionLite)var1);
      }

      public final <Type> boolean hasExtension(ExtensionLite<MessageType, Type> var1) {
         Extension var3 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var3);
         FieldSet.Builder var4 = this.extensions;
         boolean var2;
         if (var4 == null) {
            var2 = false;
         } else {
            var2 = var4.hasField(var3.getDescriptor());
         }

         return var2;
      }

      public final <Type> boolean hasExtension(GeneratedMessage.GeneratedExtension<MessageType, Type> var1) {
         return this.hasExtension((ExtensionLite)var1);
      }

      public boolean hasField(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            FieldSet.Builder var3 = this.extensions;
            boolean var2;
            if (var3 == null) {
               var2 = false;
            } else {
               var2 = var3.hasField(var1);
            }

            return var2;
         } else {
            return super.hasField(var1);
         }
      }

      void internalSetExtensionSet(FieldSet<Descriptors.FieldDescriptor> var1) {
         this.extensions = FieldSet.Builder.fromFieldSet(var1);
      }

      public boolean isInitialized() {
         boolean var1;
         if (super.isInitialized() && this.extensionsAreInitialized()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      protected final void mergeExtensionFields(ExtendableMessage var1) {
         if (var1.extensions != null) {
            this.ensureExtensionsIsMutable();
            this.extensions.mergeFrom(var1.extensions);
            this.onChanged();
         }

      }

      public Message.Builder newBuilderForField(Descriptors.FieldDescriptor var1) {
         return (Message.Builder)(var1.isExtension() ? DynamicMessage.newBuilder(var1.getMessageType()) : super.newBuilderForField(var1));
      }

      public final <Type> BuilderType setExtension(Extension<MessageType, List<Type>> var1, int var2, Type var3) {
         return this.setExtension((ExtensionLite)var1, var2, var3);
      }

      public final <Type> BuilderType setExtension(Extension<MessageType, Type> var1, Type var2) {
         return this.setExtension((ExtensionLite)var1, var2);
      }

      public final <Type> BuilderType setExtension(ExtensionLite<MessageType, List<Type>> var1, int var2, Type var3) {
         Extension var5 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var5);
         this.ensureExtensionsIsMutable();
         Descriptors.FieldDescriptor var4 = var5.getDescriptor();
         this.extensions.setRepeatedField(var4, var2, var5.singularToReflectionType(var3));
         this.onChanged();
         return this;
      }

      public final <Type> BuilderType setExtension(ExtensionLite<MessageType, Type> var1, Type var2) {
         Extension var3 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var3);
         this.ensureExtensionsIsMutable();
         Descriptors.FieldDescriptor var4 = var3.getDescriptor();
         this.extensions.setField(var4, var3.toReflectionType(var2));
         this.onChanged();
         return this;
      }

      public <Type> BuilderType setExtension(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1, int var2, Type var3) {
         return this.setExtension((ExtensionLite)var1, var2, var3);
      }

      public <Type> BuilderType setExtension(GeneratedMessage.GeneratedExtension<MessageType, Type> var1, Type var2) {
         return this.setExtension((ExtensionLite)var1, var2);
      }

      public BuilderType setField(Descriptors.FieldDescriptor var1, Object var2) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            this.ensureExtensionsIsMutable();
            this.extensions.setField(var1, var2);
            this.onChanged();
            return this;
         } else {
            return (ExtendableBuilder)super.setField(var1, var2);
         }
      }

      public BuilderType setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            this.ensureExtensionsIsMutable();
            this.extensions.setRepeatedField(var1, var2, var3);
            this.onChanged();
            return this;
         } else {
            return (ExtendableBuilder)super.setRepeatedField(var1, var2, var3);
         }
      }
   }

   public abstract static class ExtendableMessage<MessageType extends ExtendableMessage> extends GeneratedMessageV3 implements ExtendableMessageOrBuilder<MessageType> {
      private static final long serialVersionUID = 1L;
      private final FieldSet<Descriptors.FieldDescriptor> extensions;

      protected ExtendableMessage() {
         this.extensions = FieldSet.newFieldSet();
      }

      protected ExtendableMessage(ExtendableBuilder<MessageType, ?> var1) {
         super(var1);
         this.extensions = var1.buildExtensions();
      }

      private void verifyContainingType(Descriptors.FieldDescriptor var1) {
         if (var1.getContainingType() != this.getDescriptorForType()) {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
         }
      }

      private void verifyExtensionContainingType(Extension<MessageType, ?> var1) {
         if (var1.getDescriptor().getContainingType() != this.getDescriptorForType()) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Extension is for type \"");
            var2.append(var1.getDescriptor().getContainingType().getFullName());
            var2.append("\" which does not match message type \"");
            var2.append(this.getDescriptorForType().getFullName());
            var2.append("\".");
            throw new IllegalArgumentException(var2.toString());
         }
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

      public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
         Map var1 = super.getAllFieldsMutable(false);
         var1.putAll(this.getExtensionFields());
         return Collections.unmodifiableMap(var1);
      }

      public Map<Descriptors.FieldDescriptor, Object> getAllFieldsRaw() {
         Map var1 = super.getAllFieldsMutable(false);
         var1.putAll(this.getExtensionFields());
         return Collections.unmodifiableMap(var1);
      }

      public final <Type> Type getExtension(Extension<MessageType, Type> var1) {
         return this.getExtension((ExtensionLite)var1);
      }

      public final <Type> Type getExtension(Extension<MessageType, List<Type>> var1, int var2) {
         return this.getExtension((ExtensionLite)var1, var2);
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, Type> var1) {
         Extension var3 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var3);
         Descriptors.FieldDescriptor var2 = var3.getDescriptor();
         Object var4 = this.extensions.getField(var2);
         if (var4 == null) {
            if (var2.isRepeated()) {
               return Collections.emptyList();
            } else {
               return var2.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? var3.getMessageDefaultInstance() : var3.fromReflectionType(var2.getDefaultValue());
            }
         } else {
            return var3.fromReflectionType(var4);
         }
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2) {
         Extension var4 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         Descriptors.FieldDescriptor var3 = var4.getDescriptor();
         return var4.singularFromReflectionType(this.extensions.getRepeatedField(var3, var2));
      }

      public final <Type> Type getExtension(GeneratedMessage.GeneratedExtension<MessageType, Type> var1) {
         return this.getExtension((ExtensionLite)var1);
      }

      public final <Type> Type getExtension(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1, int var2) {
         return this.getExtension((ExtensionLite)var1, var2);
      }

      public final <Type> int getExtensionCount(Extension<MessageType, List<Type>> var1) {
         return this.getExtensionCount((ExtensionLite)var1);
      }

      public final <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1) {
         Extension var2 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         Descriptors.FieldDescriptor var3 = var2.getDescriptor();
         return this.extensions.getRepeatedFieldCount(var3);
      }

      public final <Type> int getExtensionCount(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1) {
         return this.getExtensionCount((ExtensionLite)var1);
      }

      protected Map<Descriptors.FieldDescriptor, Object> getExtensionFields() {
         return this.extensions.getAllFields();
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            Object var2 = this.extensions.getField(var1);
            if (var2 == null) {
               if (var1.isRepeated()) {
                  return Collections.emptyList();
               } else {
                  return var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? DynamicMessage.getDefaultInstance(var1.getMessageType()) : var1.getDefaultValue();
               }
            } else {
               return var2;
            }
         } else {
            return super.getField(var1);
         }
      }

      public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            return this.extensions.getRepeatedField(var1, var2);
         } else {
            return super.getRepeatedField(var1, var2);
         }
      }

      public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            return this.extensions.getRepeatedFieldCount(var1);
         } else {
            return super.getRepeatedFieldCount(var1);
         }
      }

      public final <Type> boolean hasExtension(Extension<MessageType, Type> var1) {
         return this.hasExtension((ExtensionLite)var1);
      }

      public final <Type> boolean hasExtension(ExtensionLite<MessageType, Type> var1) {
         Extension var2 = GeneratedMessageV3.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         return this.extensions.hasField(var2.getDescriptor());
      }

      public final <Type> boolean hasExtension(GeneratedMessage.GeneratedExtension<MessageType, Type> var1) {
         return this.hasExtension((ExtensionLite)var1);
      }

      public boolean hasField(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            return this.extensions.hasField(var1);
         } else {
            return super.hasField(var1);
         }
      }

      public boolean isInitialized() {
         boolean var1;
         if (super.isInitialized() && this.extensionsAreInitialized()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      protected void makeExtensionsImmutable() {
         this.extensions.makeImmutable();
      }

      protected ExtendableMessage<MessageType>.ExtensionWriter newExtensionWriter() {
         return new ExtensionWriter(this, false);
      }

      protected ExtendableMessage<MessageType>.ExtensionWriter newMessageSetExtensionWriter() {
         return new ExtensionWriter(this, true);
      }

      protected boolean parseUnknownField(CodedInputStream var1, UnknownFieldSet.Builder var2, ExtensionRegistryLite var3, int var4) throws IOException {
         if (var1.shouldDiscardUnknownFields()) {
            var2 = null;
         }

         return MessageReflection.mergeFieldFrom(var1, var2, var3, this.getDescriptorForType(), new MessageReflection.ExtensionAdapter(this.extensions), var4);
      }

      protected boolean parseUnknownFieldProto3(CodedInputStream var1, UnknownFieldSet.Builder var2, ExtensionRegistryLite var3, int var4) throws IOException {
         return this.parseUnknownField(var1, var2, var3, var4);
      }

      protected class ExtensionWriter {
         private final Iterator<Map.Entry<Descriptors.FieldDescriptor, Object>> iter;
         private final boolean messageSetWireFormat;
         private Map.Entry<Descriptors.FieldDescriptor, Object> next;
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
               if (var3 == null || ((Descriptors.FieldDescriptor)var3.getKey()).getNumber() >= var1) {
                  return;
               }

               Descriptors.FieldDescriptor var4 = (Descriptors.FieldDescriptor)this.next.getKey();
               if (this.messageSetWireFormat && var4.getLiteJavaType() == WireFormat.JavaType.MESSAGE && !var4.isRepeated()) {
                  if (this.next instanceof LazyField.LazyEntry) {
                     var2.writeRawMessageSetExtension(var4.getNumber(), ((LazyField.LazyEntry)this.next).getField().toByteString());
                  } else {
                     var2.writeMessageSetExtension(var4.getNumber(), (Message)this.next.getValue());
                  }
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

   public interface ExtendableMessageOrBuilder<MessageType extends ExtendableMessage> extends MessageOrBuilder {
      Message getDefaultInstanceForType();

      <Type> Type getExtension(Extension<MessageType, Type> var1);

      <Type> Type getExtension(Extension<MessageType, List<Type>> var1, int var2);

      <Type> Type getExtension(ExtensionLite<MessageType, Type> var1);

      <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2);

      <Type> Type getExtension(GeneratedMessage.GeneratedExtension<MessageType, Type> var1);

      <Type> Type getExtension(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1, int var2);

      <Type> int getExtensionCount(Extension<MessageType, List<Type>> var1);

      <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1);

      <Type> int getExtensionCount(GeneratedMessage.GeneratedExtension<MessageType, List<Type>> var1);

      <Type> boolean hasExtension(Extension<MessageType, Type> var1);

      <Type> boolean hasExtension(ExtensionLite<MessageType, Type> var1);

      <Type> boolean hasExtension(GeneratedMessage.GeneratedExtension<MessageType, Type> var1);
   }

   interface ExtensionDescriptorRetriever {
      Descriptors.FieldDescriptor getDescriptor();
   }

   public static final class FieldAccessorTable {
      private String[] camelCaseNames;
      private final Descriptors.Descriptor descriptor;
      private final FieldAccessor[] fields;
      private volatile boolean initialized;
      private final OneofAccessor[] oneofs;

      public FieldAccessorTable(Descriptors.Descriptor var1, String[] var2) {
         this.descriptor = var1;
         this.camelCaseNames = var2;
         this.fields = new FieldAccessor[var1.getFields().size()];
         this.oneofs = new OneofAccessor[var1.getOneofs().size()];
         this.initialized = false;
      }

      public FieldAccessorTable(Descriptors.Descriptor var1, String[] var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4) {
         this(var1, var2);
         this.ensureFieldAccessorsInitialized(var3, var4);
      }

      private FieldAccessor getField(Descriptors.FieldDescriptor var1) {
         if (var1.getContainingType() == this.descriptor) {
            if (!var1.isExtension()) {
               return this.fields[var1.getIndex()];
            } else {
               throw new IllegalArgumentException("This type does not have extensions.");
            }
         } else {
            throw new IllegalArgumentException("FieldDescriptor does not match message type.");
         }
      }

      private OneofAccessor getOneof(Descriptors.OneofDescriptor var1) {
         if (var1.getContainingType() == this.descriptor) {
            return this.oneofs[var1.getIndex()];
         } else {
            throw new IllegalArgumentException("OneofDescriptor does not match message type.");
         }
      }

      public FieldAccessorTable ensureFieldAccessorsInitialized(Class<? extends GeneratedMessageV3> var1, Class<? extends Builder> var2) {
         if (this.initialized) {
            return this;
         } else {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label2559: {
               try {
                  if (this.initialized) {
                     return this;
                  }
               } catch (Throwable var280) {
                  var10000 = var280;
                  var10001 = false;
                  break label2559;
               }

               int var5;
               try {
                  var5 = this.fields.length;
               } catch (Throwable var279) {
                  var10000 = var279;
                  var10001 = false;
                  break label2559;
               }

               byte var4 = 0;
               int var3 = 0;

               label2542:
               while(true) {
                  String var7 = null;
                  if (var3 >= var5) {
                     int var6;
                     try {
                        var6 = this.oneofs.length;
                     } catch (Throwable var268) {
                        var10000 = var268;
                        var10001 = false;
                        break;
                     }

                     for(var3 = var4; var3 < var6; ++var3) {
                        try {
                           this.oneofs[var3] = new OneofAccessor(this.descriptor, var3, this.camelCaseNames[var3 + var5], var1, var2);
                        } catch (Throwable var267) {
                           var10000 = var267;
                           var10001 = false;
                           break label2542;
                        }
                     }

                     try {
                        this.initialized = true;
                        this.camelCaseNames = null;
                        return this;
                     } catch (Throwable var266) {
                        var10000 = var266;
                        var10001 = false;
                        break;
                     }
                  }

                  Descriptors.FieldDescriptor var8;
                  try {
                     var8 = (Descriptors.FieldDescriptor)this.descriptor.getFields().get(var3);
                  } catch (Throwable var273) {
                     var10000 = var273;
                     var10001 = false;
                     break;
                  }

                  try {
                     if (var8.getContainingOneof() != null) {
                        var7 = this.camelCaseNames[var8.getContainingOneof().getIndex() + var5];
                     }
                  } catch (Throwable var272) {
                     var10000 = var272;
                     var10001 = false;
                     break;
                  }

                  label2561: {
                     label2562: {
                        label2537: {
                           try {
                              if (!var8.isRepeated()) {
                                 break label2562;
                              }

                              if (var8.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                                 break label2537;
                              }

                              if (var8.isMapField()) {
                                 this.fields[var3] = new MapFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                                 break label2561;
                              }
                           } catch (Throwable var278) {
                              var10000 = var278;
                              var10001 = false;
                              break;
                           }

                           try {
                              this.fields[var3] = new RepeatedMessageFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                              break label2561;
                           } catch (Throwable var271) {
                              var10000 = var271;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                              this.fields[var3] = new RepeatedEnumFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                              break label2561;
                           }
                        } catch (Throwable var277) {
                           var10000 = var277;
                           var10001 = false;
                           break;
                        }

                        try {
                           this.fields[var3] = new RepeatedFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                           break label2561;
                        } catch (Throwable var270) {
                           var10000 = var270;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                           this.fields[var3] = new SingularMessageFieldAccessor(var8, this.camelCaseNames[var3], var1, var2, var7);
                           break label2561;
                        }
                     } catch (Throwable var276) {
                        var10000 = var276;
                        var10001 = false;
                        break;
                     }

                     try {
                        if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                           this.fields[var3] = new SingularEnumFieldAccessor(var8, this.camelCaseNames[var3], var1, var2, var7);
                           break label2561;
                        }
                     } catch (Throwable var275) {
                        var10000 = var275;
                        var10001 = false;
                        break;
                     }

                     try {
                        if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.STRING) {
                           this.fields[var3] = new SingularStringFieldAccessor(var8, this.camelCaseNames[var3], var1, var2, var7);
                           break label2561;
                        }
                     } catch (Throwable var274) {
                        var10000 = var274;
                        var10001 = false;
                        break;
                     }

                     try {
                        this.fields[var3] = new SingularFieldAccessor(var8, this.camelCaseNames[var3], var1, var2, var7);
                     } catch (Throwable var269) {
                        var10000 = var269;
                        var10001 = false;
                        break;
                     }
                  }

                  ++var3;
               }
            }

            while(true) {
               Throwable var281 = var10000;

               try {
                  throw var281;
               } catch (Throwable var265) {
                  var10000 = var265;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      private interface FieldAccessor {
         void addRepeated(Builder var1, Object var2);

         void clear(Builder var1);

         Object get(Builder var1);

         Object get(GeneratedMessageV3 var1);

         Message.Builder getBuilder(Builder var1);

         Object getRaw(Builder var1);

         Object getRaw(GeneratedMessageV3 var1);

         Object getRepeated(Builder var1, int var2);

         Object getRepeated(GeneratedMessageV3 var1, int var2);

         Message.Builder getRepeatedBuilder(Builder var1, int var2);

         int getRepeatedCount(Builder var1);

         int getRepeatedCount(GeneratedMessageV3 var1);

         Object getRepeatedRaw(Builder var1, int var2);

         Object getRepeatedRaw(GeneratedMessageV3 var1, int var2);

         boolean has(Builder var1);

         boolean has(GeneratedMessageV3 var1);

         Message.Builder newBuilder();

         void set(Builder var1, Object var2);

         void setRepeated(Builder var1, int var2, Object var3);
      }

      private static class MapFieldAccessor implements FieldAccessor {
         private final Descriptors.FieldDescriptor field;
         private final Message mapEntryMessageDefaultInstance;

         MapFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4) {
            this.field = var1;
            this.mapEntryMessageDefaultInstance = this.getMapField((GeneratedMessageV3)GeneratedMessageV3.invokeOrDie(GeneratedMessageV3.getMethodOrDie(var3, "getDefaultInstance"), (Object)null)).getMapEntryMessageDefaultInstance();
         }

         private Message coerceType(Message var1) {
            if (var1 == null) {
               return null;
            } else {
               return this.mapEntryMessageDefaultInstance.getClass().isInstance(var1) ? var1 : this.mapEntryMessageDefaultInstance.toBuilder().mergeFrom(var1).build();
            }
         }

         private MapField<?, ?> getMapField(Builder var1) {
            return var1.internalGetMapField(this.field.getNumber());
         }

         private MapField<?, ?> getMapField(GeneratedMessageV3 var1) {
            return var1.internalGetMapField(this.field.getNumber());
         }

         private MapField<?, ?> getMutableMapField(Builder var1) {
            return var1.internalGetMutableMapField(this.field.getNumber());
         }

         public void addRepeated(Builder var1, Object var2) {
            this.getMutableMapField(var1).getMutableList().add(this.coerceType((Message)var2));
         }

         public void clear(Builder var1) {
            this.getMutableMapField(var1).getMutableList().clear();
         }

         public Object get(Builder var1) {
            ArrayList var3 = new ArrayList();

            for(int var2 = 0; var2 < this.getRepeatedCount(var1); ++var2) {
               var3.add(this.getRepeated(var1, var2));
            }

            return Collections.unmodifiableList(var3);
         }

         public Object get(GeneratedMessageV3 var1) {
            ArrayList var3 = new ArrayList();

            for(int var2 = 0; var2 < this.getRepeatedCount(var1); ++var2) {
               var3.add(this.getRepeated(var1, var2));
            }

            return Collections.unmodifiableList(var3);
         }

         public Message.Builder getBuilder(Builder var1) {
            throw new UnsupportedOperationException("Nested builder not supported for map fields.");
         }

         public Object getRaw(Builder var1) {
            return this.get(var1);
         }

         public Object getRaw(GeneratedMessageV3 var1) {
            return this.get(var1);
         }

         public Object getRepeated(Builder var1, int var2) {
            return this.getMapField(var1).getList().get(var2);
         }

         public Object getRepeated(GeneratedMessageV3 var1, int var2) {
            return this.getMapField(var1).getList().get(var2);
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            throw new UnsupportedOperationException("Nested builder not supported for map fields.");
         }

         public int getRepeatedCount(Builder var1) {
            return this.getMapField(var1).getList().size();
         }

         public int getRepeatedCount(GeneratedMessageV3 var1) {
            return this.getMapField(var1).getList().size();
         }

         public Object getRepeatedRaw(Builder var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public Object getRepeatedRaw(GeneratedMessageV3 var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public boolean has(Builder var1) {
            throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
         }

         public boolean has(GeneratedMessageV3 var1) {
            throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
         }

         public Message.Builder newBuilder() {
            return this.mapEntryMessageDefaultInstance.newBuilderForType();
         }

         public void set(Builder var1, Object var2) {
            this.clear(var1);
            Iterator var3 = ((List)var2).iterator();

            while(var3.hasNext()) {
               this.addRepeated(var1, var3.next());
            }

         }

         public void setRepeated(Builder var1, int var2, Object var3) {
            this.getMutableMapField(var1).getMutableList().set(var2, this.coerceType((Message)var3));
         }
      }

      private static class OneofAccessor {
         private final java.lang.reflect.Method caseMethod;
         private final java.lang.reflect.Method caseMethodBuilder;
         private final java.lang.reflect.Method clearMethod;
         private final Descriptors.Descriptor descriptor;
         private final Descriptors.FieldDescriptor fieldDescriptor;

         OneofAccessor(Descriptors.Descriptor var1, int var2, String var3, Class<? extends GeneratedMessageV3> var4, Class<? extends Builder> var5) {
            this.descriptor = var1;
            Descriptors.OneofDescriptor var6 = (Descriptors.OneofDescriptor)var1.getOneofs().get(var2);
            StringBuilder var7;
            if (var6.isSynthetic()) {
               this.caseMethod = null;
               this.caseMethodBuilder = null;
               this.fieldDescriptor = (Descriptors.FieldDescriptor)var6.getFields().get(0);
            } else {
               var7 = new StringBuilder();
               var7.append("get");
               var7.append(var3);
               var7.append("Case");
               this.caseMethod = GeneratedMessageV3.getMethodOrDie(var4, var7.toString());
               var7 = new StringBuilder();
               var7.append("get");
               var7.append(var3);
               var7.append("Case");
               this.caseMethodBuilder = GeneratedMessageV3.getMethodOrDie(var5, var7.toString());
               this.fieldDescriptor = null;
            }

            var7 = new StringBuilder();
            var7.append("clear");
            var7.append(var3);
            this.clearMethod = GeneratedMessageV3.getMethodOrDie(var5, var7.toString());
         }

         public void clear(Builder var1) {
            GeneratedMessageV3.invokeOrDie(this.clearMethod, var1);
         }

         public Descriptors.FieldDescriptor get(Builder var1) {
            Descriptors.FieldDescriptor var4 = this.fieldDescriptor;
            Descriptors.FieldDescriptor var3 = null;
            if (var4 != null) {
               if (var1.hasField(var4)) {
                  var3 = this.fieldDescriptor;
               }

               return var3;
            } else {
               int var2 = ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(this.caseMethodBuilder, var1)).getNumber();
               return var2 > 0 ? this.descriptor.findFieldByNumber(var2) : null;
            }
         }

         public Descriptors.FieldDescriptor get(GeneratedMessageV3 var1) {
            Descriptors.FieldDescriptor var4 = this.fieldDescriptor;
            Descriptors.FieldDescriptor var3 = null;
            if (var4 != null) {
               if (var1.hasField(var4)) {
                  var3 = this.fieldDescriptor;
               }

               return var3;
            } else {
               int var2 = ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(this.caseMethod, var1)).getNumber();
               return var2 > 0 ? this.descriptor.findFieldByNumber(var2) : null;
            }
         }

         public boolean has(Builder var1) {
            Descriptors.FieldDescriptor var2 = this.fieldDescriptor;
            if (var2 != null) {
               return var1.hasField(var2);
            } else {
               return ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(this.caseMethodBuilder, var1)).getNumber() != 0;
            }
         }

         public boolean has(GeneratedMessageV3 var1) {
            Descriptors.FieldDescriptor var2 = this.fieldDescriptor;
            if (var2 != null) {
               return var1.hasField(var2);
            } else {
               return ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(this.caseMethod, var1)).getNumber() != 0;
            }
         }
      }

      private static final class RepeatedEnumFieldAccessor extends RepeatedFieldAccessor {
         private java.lang.reflect.Method addRepeatedValueMethod;
         private Descriptors.EnumDescriptor enumDescriptor;
         private java.lang.reflect.Method getRepeatedValueMethod;
         private java.lang.reflect.Method getRepeatedValueMethodBuilder;
         private final java.lang.reflect.Method getValueDescriptorMethod;
         private java.lang.reflect.Method setRepeatedValueMethod;
         private boolean supportUnknownEnumValue;
         private final java.lang.reflect.Method valueOfMethod;

         RepeatedEnumFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4) {
            super(var1, var2, var3, var4);
            this.enumDescriptor = var1.getEnumType();
            this.valueOfMethod = GeneratedMessageV3.getMethodOrDie(this.type, "valueOf", Descriptors.EnumValueDescriptor.class);
            this.getValueDescriptorMethod = GeneratedMessageV3.getMethodOrDie(this.type, "getValueDescriptor");
            boolean var5 = var1.getFile().supportsUnknownEnumValue();
            this.supportUnknownEnumValue = var5;
            if (var5) {
               StringBuilder var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("Value");
               this.getRepeatedValueMethod = GeneratedMessageV3.getMethodOrDie(var3, var6.toString(), Integer.TYPE);
               var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("Value");
               this.getRepeatedValueMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var6.toString(), Integer.TYPE);
               var6 = new StringBuilder();
               var6.append("set");
               var6.append(var2);
               var6.append("Value");
               this.setRepeatedValueMethod = GeneratedMessageV3.getMethodOrDie(var4, var6.toString(), Integer.TYPE, Integer.TYPE);
               var6 = new StringBuilder();
               var6.append("add");
               var6.append(var2);
               var6.append("Value");
               this.addRepeatedValueMethod = GeneratedMessageV3.getMethodOrDie(var4, var6.toString(), Integer.TYPE);
            }

         }

         public void addRepeated(Builder var1, Object var2) {
            if (this.supportUnknownEnumValue) {
               GeneratedMessageV3.invokeOrDie(this.addRepeatedValueMethod, var1, ((Descriptors.EnumValueDescriptor)var2).getNumber());
            } else {
               super.addRepeated(var1, GeneratedMessageV3.invokeOrDie(this.valueOfMethod, (Object)null, var2));
            }
         }

         public Object get(Builder var1) {
            ArrayList var4 = new ArrayList();
            int var3 = this.getRepeatedCount(var1);

            for(int var2 = 0; var2 < var3; ++var2) {
               var4.add(this.getRepeated(var1, var2));
            }

            return Collections.unmodifiableList(var4);
         }

         public Object get(GeneratedMessageV3 var1) {
            ArrayList var4 = new ArrayList();
            int var3 = this.getRepeatedCount(var1);

            for(int var2 = 0; var2 < var3; ++var2) {
               var4.add(this.getRepeated(var1, var2));
            }

            return Collections.unmodifiableList(var4);
         }

         public Object getRepeated(Builder var1, int var2) {
            if (this.supportUnknownEnumValue) {
               var2 = (Integer)GeneratedMessageV3.invokeOrDie(this.getRepeatedValueMethodBuilder, var1, var2);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(var1, var2));
            }
         }

         public Object getRepeated(GeneratedMessageV3 var1, int var2) {
            if (this.supportUnknownEnumValue) {
               var2 = (Integer)GeneratedMessageV3.invokeOrDie(this.getRepeatedValueMethod, var1, var2);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(var1, var2));
            }
         }

         public void setRepeated(Builder var1, int var2, Object var3) {
            if (this.supportUnknownEnumValue) {
               GeneratedMessageV3.invokeOrDie(this.setRepeatedValueMethod, var1, var2, ((Descriptors.EnumValueDescriptor)var3).getNumber());
            } else {
               super.setRepeated(var1, var2, GeneratedMessageV3.invokeOrDie(this.valueOfMethod, (Object)null, var3));
            }
         }
      }

      private static class RepeatedFieldAccessor implements FieldAccessor {
         protected final MethodInvoker invoker;
         protected final Class type;

         RepeatedFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4) {
            ReflectionInvoker var5 = new ReflectionInvoker(var1, var2, var3, var4);
            this.type = var5.getRepeatedMethod.getReturnType();
            this.invoker = getMethodInvoker(var5);
         }

         static MethodInvoker getMethodInvoker(ReflectionInvoker var0) {
            return var0;
         }

         public void addRepeated(Builder var1, Object var2) {
            this.invoker.addRepeated(var1, var2);
         }

         public void clear(Builder var1) {
            this.invoker.clear(var1);
         }

         public Object get(Builder var1) {
            return this.invoker.get(var1);
         }

         public Object get(GeneratedMessageV3 var1) {
            return this.invoker.get(var1);
         }

         public Message.Builder getBuilder(Builder var1) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
         }

         public Object getRaw(Builder var1) {
            return this.get(var1);
         }

         public Object getRaw(GeneratedMessageV3 var1) {
            return this.get(var1);
         }

         public Object getRepeated(Builder var1, int var2) {
            return this.invoker.getRepeated(var1, var2);
         }

         public Object getRepeated(GeneratedMessageV3 var1, int var2) {
            return this.invoker.getRepeated(var1, var2);
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
         }

         public int getRepeatedCount(Builder var1) {
            return this.invoker.getRepeatedCount(var1);
         }

         public int getRepeatedCount(GeneratedMessageV3 var1) {
            return this.invoker.getRepeatedCount(var1);
         }

         public Object getRepeatedRaw(Builder var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public Object getRepeatedRaw(GeneratedMessageV3 var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public boolean has(Builder var1) {
            throw new UnsupportedOperationException("hasField() called on a repeated field.");
         }

         public boolean has(GeneratedMessageV3 var1) {
            throw new UnsupportedOperationException("hasField() called on a repeated field.");
         }

         public Message.Builder newBuilder() {
            throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
         }

         public void set(Builder var1, Object var2) {
            this.clear(var1);
            Iterator var3 = ((List)var2).iterator();

            while(var3.hasNext()) {
               this.addRepeated(var1, var3.next());
            }

         }

         public void setRepeated(Builder var1, int var2, Object var3) {
            this.invoker.setRepeated(var1, var2, var3);
         }

         interface MethodInvoker {
            void addRepeated(Builder<?> var1, Object var2);

            void clear(Builder<?> var1);

            Object get(Builder<?> var1);

            Object get(GeneratedMessageV3 var1);

            Object getRepeated(Builder<?> var1, int var2);

            Object getRepeated(GeneratedMessageV3 var1, int var2);

            int getRepeatedCount(Builder<?> var1);

            int getRepeatedCount(GeneratedMessageV3 var1);

            void setRepeated(Builder<?> var1, int var2, Object var3);
         }

         private static final class ReflectionInvoker implements MethodInvoker {
            protected final java.lang.reflect.Method addRepeatedMethod;
            protected final java.lang.reflect.Method clearMethod;
            protected final java.lang.reflect.Method getCountMethod;
            protected final java.lang.reflect.Method getCountMethodBuilder;
            protected final java.lang.reflect.Method getMethod;
            protected final java.lang.reflect.Method getMethodBuilder;
            protected final java.lang.reflect.Method getRepeatedMethod;
            protected final java.lang.reflect.Method getRepeatedMethodBuilder;
            protected final java.lang.reflect.Method setRepeatedMethod;

            ReflectionInvoker(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4) {
               StringBuilder var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("List");
               this.getMethod = GeneratedMessageV3.getMethodOrDie(var3, var6.toString());
               var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("List");
               this.getMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var6.toString());
               var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               java.lang.reflect.Method var7 = GeneratedMessageV3.getMethodOrDie(var3, var6.toString(), Integer.TYPE);
               this.getRepeatedMethod = var7;
               StringBuilder var5 = new StringBuilder();
               var5.append("get");
               var5.append(var2);
               this.getRepeatedMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var5.toString(), Integer.TYPE);
               Class var8 = var7.getReturnType();
               var5 = new StringBuilder();
               var5.append("set");
               var5.append(var2);
               this.setRepeatedMethod = GeneratedMessageV3.getMethodOrDie(var4, var5.toString(), Integer.TYPE, var8);
               var5 = new StringBuilder();
               var5.append("add");
               var5.append(var2);
               this.addRepeatedMethod = GeneratedMessageV3.getMethodOrDie(var4, var5.toString(), var8);
               var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("Count");
               this.getCountMethod = GeneratedMessageV3.getMethodOrDie(var3, var6.toString());
               var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("Count");
               this.getCountMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var6.toString());
               var6 = new StringBuilder();
               var6.append("clear");
               var6.append(var2);
               this.clearMethod = GeneratedMessageV3.getMethodOrDie(var4, var6.toString());
            }

            public void addRepeated(Builder<?> var1, Object var2) {
               GeneratedMessageV3.invokeOrDie(this.addRepeatedMethod, var1, var2);
            }

            public void clear(Builder<?> var1) {
               GeneratedMessageV3.invokeOrDie(this.clearMethod, var1);
            }

            public Object get(Builder<?> var1) {
               return GeneratedMessageV3.invokeOrDie(this.getMethodBuilder, var1);
            }

            public Object get(GeneratedMessageV3 var1) {
               return GeneratedMessageV3.invokeOrDie(this.getMethod, var1);
            }

            public Object getRepeated(Builder<?> var1, int var2) {
               return GeneratedMessageV3.invokeOrDie(this.getRepeatedMethodBuilder, var1, var2);
            }

            public Object getRepeated(GeneratedMessageV3 var1, int var2) {
               return GeneratedMessageV3.invokeOrDie(this.getRepeatedMethod, var1, var2);
            }

            public int getRepeatedCount(Builder<?> var1) {
               return (Integer)GeneratedMessageV3.invokeOrDie(this.getCountMethodBuilder, var1);
            }

            public int getRepeatedCount(GeneratedMessageV3 var1) {
               return (Integer)GeneratedMessageV3.invokeOrDie(this.getCountMethod, var1);
            }

            public void setRepeated(Builder<?> var1, int var2, Object var3) {
               GeneratedMessageV3.invokeOrDie(this.setRepeatedMethod, var1, var2, var3);
            }
         }
      }

      private static final class RepeatedMessageFieldAccessor extends RepeatedFieldAccessor {
         private final java.lang.reflect.Method getBuilderMethodBuilder;
         private final java.lang.reflect.Method newBuilderMethod;

         RepeatedMessageFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4) {
            super(var1, var2, var3, var4);
            this.newBuilderMethod = GeneratedMessageV3.getMethodOrDie(this.type, "newBuilder");
            StringBuilder var5 = new StringBuilder();
            var5.append("get");
            var5.append(var2);
            var5.append("Builder");
            this.getBuilderMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var5.toString(), Integer.TYPE);
         }

         private Object coerceType(Object var1) {
            return this.type.isInstance(var1) ? var1 : ((Message.Builder)GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, (Object)null)).mergeFrom((Message)var1).build();
         }

         public void addRepeated(Builder var1, Object var2) {
            super.addRepeated(var1, this.coerceType(var2));
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            return (Message.Builder)GeneratedMessageV3.invokeOrDie(this.getBuilderMethodBuilder, var1, var2);
         }

         public Message.Builder newBuilder() {
            return (Message.Builder)GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, (Object)null);
         }

         public void setRepeated(Builder var1, int var2, Object var3) {
            super.setRepeated(var1, var2, this.coerceType(var3));
         }
      }

      private static final class SingularEnumFieldAccessor extends SingularFieldAccessor {
         private Descriptors.EnumDescriptor enumDescriptor;
         private java.lang.reflect.Method getValueDescriptorMethod;
         private java.lang.reflect.Method getValueMethod;
         private java.lang.reflect.Method getValueMethodBuilder;
         private java.lang.reflect.Method setValueMethod;
         private boolean supportUnknownEnumValue;
         private java.lang.reflect.Method valueOfMethod;

         SingularEnumFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4, String var5) {
            super(var1, var2, var3, var4, var5);
            this.enumDescriptor = var1.getEnumType();
            this.valueOfMethod = GeneratedMessageV3.getMethodOrDie(this.type, "valueOf", Descriptors.EnumValueDescriptor.class);
            this.getValueDescriptorMethod = GeneratedMessageV3.getMethodOrDie(this.type, "getValueDescriptor");
            boolean var6 = var1.getFile().supportsUnknownEnumValue();
            this.supportUnknownEnumValue = var6;
            if (var6) {
               StringBuilder var7 = new StringBuilder();
               var7.append("get");
               var7.append(var2);
               var7.append("Value");
               this.getValueMethod = GeneratedMessageV3.getMethodOrDie(var3, var7.toString());
               var7 = new StringBuilder();
               var7.append("get");
               var7.append(var2);
               var7.append("Value");
               this.getValueMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var7.toString());
               var7 = new StringBuilder();
               var7.append("set");
               var7.append(var2);
               var7.append("Value");
               this.setValueMethod = GeneratedMessageV3.getMethodOrDie(var4, var7.toString(), Integer.TYPE);
            }

         }

         public Object get(Builder var1) {
            if (this.supportUnknownEnumValue) {
               int var2 = (Integer)GeneratedMessageV3.invokeOrDie(this.getValueMethodBuilder, var1);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.get(var1));
            }
         }

         public Object get(GeneratedMessageV3 var1) {
            if (this.supportUnknownEnumValue) {
               int var2 = (Integer)GeneratedMessageV3.invokeOrDie(this.getValueMethod, var1);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessageV3.invokeOrDie(this.getValueDescriptorMethod, super.get(var1));
            }
         }

         public void set(Builder var1, Object var2) {
            if (this.supportUnknownEnumValue) {
               GeneratedMessageV3.invokeOrDie(this.setValueMethod, var1, ((Descriptors.EnumValueDescriptor)var2).getNumber());
            } else {
               super.set(var1, GeneratedMessageV3.invokeOrDie(this.valueOfMethod, (Object)null, var2));
            }
         }
      }

      private static class SingularFieldAccessor implements FieldAccessor {
         protected final Descriptors.FieldDescriptor field;
         protected final boolean hasHasMethod;
         protected final MethodInvoker invoker;
         protected final boolean isOneofField;
         protected final Class<?> type;

         SingularFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4, String var5) {
            boolean var6;
            if (var1.getContainingOneof() != null && !var1.getContainingOneof().isSynthetic()) {
               var6 = true;
            } else {
               var6 = false;
            }

            this.isOneofField = var6;
            boolean var7;
            if (var1.getFile().getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2 || var1.hasOptionalKeyword() || !var6 && var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
               var7 = true;
            } else {
               var7 = false;
            }

            this.hasHasMethod = var7;
            ReflectionInvoker var8 = new ReflectionInvoker(var1, var2, var3, var4, var5, var6, var7);
            this.field = var1;
            this.type = var8.getMethod.getReturnType();
            this.invoker = getMethodInvoker(var8);
         }

         static MethodInvoker getMethodInvoker(ReflectionInvoker var0) {
            return var0;
         }

         public void addRepeated(Builder var1, Object var2) {
            throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
         }

         public void clear(Builder var1) {
            this.invoker.clear(var1);
         }

         public Object get(Builder var1) {
            return this.invoker.get(var1);
         }

         public Object get(GeneratedMessageV3 var1) {
            return this.invoker.get(var1);
         }

         public Message.Builder getBuilder(Builder var1) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
         }

         public Object getRaw(Builder var1) {
            return this.get(var1);
         }

         public Object getRaw(GeneratedMessageV3 var1) {
            return this.get(var1);
         }

         public Object getRepeated(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
         }

         public Object getRepeated(GeneratedMessageV3 var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
         }

         public int getRepeatedCount(Builder var1) {
            throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
         }

         public int getRepeatedCount(GeneratedMessageV3 var1) {
            throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
         }

         public Object getRepeatedRaw(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
         }

         public Object getRepeatedRaw(GeneratedMessageV3 var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
         }

         public boolean has(Builder var1) {
            if (!this.hasHasMethod) {
               boolean var3 = this.isOneofField;
               boolean var2 = true;
               if (var3) {
                  if (this.invoker.getOneofFieldNumber(var1) != this.field.getNumber()) {
                     var2 = false;
                  }

                  return var2;
               } else {
                  return this.get(var1).equals(this.field.getDefaultValue()) ^ true;
               }
            } else {
               return this.invoker.has(var1);
            }
         }

         public boolean has(GeneratedMessageV3 var1) {
            if (!this.hasHasMethod) {
               boolean var3 = this.isOneofField;
               boolean var2 = true;
               if (var3) {
                  if (this.invoker.getOneofFieldNumber(var1) != this.field.getNumber()) {
                     var2 = false;
                  }

                  return var2;
               } else {
                  return this.get(var1).equals(this.field.getDefaultValue()) ^ true;
               }
            } else {
               return this.invoker.has(var1);
            }
         }

         public Message.Builder newBuilder() {
            throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
         }

         public void set(Builder var1, Object var2) {
            this.invoker.set(var1, var2);
         }

         public void setRepeated(Builder var1, int var2, Object var3) {
            throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
         }

         private interface MethodInvoker {
            void clear(Builder<?> var1);

            Object get(Builder<?> var1);

            Object get(GeneratedMessageV3 var1);

            int getOneofFieldNumber(Builder<?> var1);

            int getOneofFieldNumber(GeneratedMessageV3 var1);

            boolean has(Builder<?> var1);

            boolean has(GeneratedMessageV3 var1);

            void set(Builder<?> var1, Object var2);
         }

         private static final class ReflectionInvoker implements MethodInvoker {
            protected final java.lang.reflect.Method caseMethod;
            protected final java.lang.reflect.Method caseMethodBuilder;
            protected final java.lang.reflect.Method clearMethod;
            protected final java.lang.reflect.Method getMethod;
            protected final java.lang.reflect.Method getMethodBuilder;
            protected final java.lang.reflect.Method hasMethod;
            protected final java.lang.reflect.Method hasMethodBuilder;
            protected final java.lang.reflect.Method setMethod;

            ReflectionInvoker(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4, String var5, boolean var6, boolean var7) {
               StringBuilder var9 = new StringBuilder();
               var9.append("get");
               var9.append(var2);
               java.lang.reflect.Method var8 = GeneratedMessageV3.getMethodOrDie(var3, var9.toString());
               this.getMethod = var8;
               var9 = new StringBuilder();
               var9.append("get");
               var9.append(var2);
               this.getMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var9.toString());
               Class var10 = var8.getReturnType();
               StringBuilder var12 = new StringBuilder();
               var12.append("set");
               var12.append(var2);
               this.setMethod = GeneratedMessageV3.getMethodOrDie(var4, var12.toString(), var10);
               var8 = null;
               java.lang.reflect.Method var11;
               if (var7) {
                  var9 = new StringBuilder();
                  var9.append("has");
                  var9.append(var2);
                  var11 = GeneratedMessageV3.getMethodOrDie(var3, var9.toString());
               } else {
                  var11 = null;
               }

               this.hasMethod = var11;
               if (var7) {
                  var9 = new StringBuilder();
                  var9.append("has");
                  var9.append(var2);
                  var11 = GeneratedMessageV3.getMethodOrDie(var4, var9.toString());
               } else {
                  var11 = null;
               }

               this.hasMethodBuilder = var11;
               var9 = new StringBuilder();
               var9.append("clear");
               var9.append(var2);
               this.clearMethod = GeneratedMessageV3.getMethodOrDie(var4, var9.toString());
               if (var6) {
                  var9 = new StringBuilder();
                  var9.append("get");
                  var9.append(var5);
                  var9.append("Case");
                  var11 = GeneratedMessageV3.getMethodOrDie(var3, var9.toString());
               } else {
                  var11 = null;
               }

               this.caseMethod = var11;
               var11 = var8;
               if (var6) {
                  var9 = new StringBuilder();
                  var9.append("get");
                  var9.append(var5);
                  var9.append("Case");
                  var11 = GeneratedMessageV3.getMethodOrDie(var4, var9.toString());
               }

               this.caseMethodBuilder = var11;
            }

            public void clear(Builder<?> var1) {
               GeneratedMessageV3.invokeOrDie(this.clearMethod, var1);
            }

            public Object get(Builder<?> var1) {
               return GeneratedMessageV3.invokeOrDie(this.getMethodBuilder, var1);
            }

            public Object get(GeneratedMessageV3 var1) {
               return GeneratedMessageV3.invokeOrDie(this.getMethod, var1);
            }

            public int getOneofFieldNumber(Builder<?> var1) {
               return ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(this.caseMethodBuilder, var1)).getNumber();
            }

            public int getOneofFieldNumber(GeneratedMessageV3 var1) {
               return ((Internal.EnumLite)GeneratedMessageV3.invokeOrDie(this.caseMethod, var1)).getNumber();
            }

            public boolean has(Builder<?> var1) {
               return (Boolean)GeneratedMessageV3.invokeOrDie(this.hasMethodBuilder, var1);
            }

            public boolean has(GeneratedMessageV3 var1) {
               return (Boolean)GeneratedMessageV3.invokeOrDie(this.hasMethod, var1);
            }

            public void set(Builder<?> var1, Object var2) {
               GeneratedMessageV3.invokeOrDie(this.setMethod, var1, var2);
            }
         }
      }

      private static final class SingularMessageFieldAccessor extends SingularFieldAccessor {
         private final java.lang.reflect.Method getBuilderMethodBuilder;
         private final java.lang.reflect.Method newBuilderMethod;

         SingularMessageFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4, String var5) {
            super(var1, var2, var3, var4, var5);
            this.newBuilderMethod = GeneratedMessageV3.getMethodOrDie(this.type, "newBuilder");
            StringBuilder var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Builder");
            this.getBuilderMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var6.toString());
         }

         private Object coerceType(Object var1) {
            return this.type.isInstance(var1) ? var1 : ((Message.Builder)GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, (Object)null)).mergeFrom((Message)var1).buildPartial();
         }

         public Message.Builder getBuilder(Builder var1) {
            return (Message.Builder)GeneratedMessageV3.invokeOrDie(this.getBuilderMethodBuilder, var1);
         }

         public Message.Builder newBuilder() {
            return (Message.Builder)GeneratedMessageV3.invokeOrDie(this.newBuilderMethod, (Object)null);
         }

         public void set(Builder var1, Object var2) {
            super.set(var1, this.coerceType(var2));
         }
      }

      private static final class SingularStringFieldAccessor extends SingularFieldAccessor {
         private final java.lang.reflect.Method getBytesMethod;
         private final java.lang.reflect.Method getBytesMethodBuilder;
         private final java.lang.reflect.Method setBytesMethodBuilder;

         SingularStringFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessageV3> var3, Class<? extends Builder> var4, String var5) {
            super(var1, var2, var3, var4, var5);
            StringBuilder var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Bytes");
            this.getBytesMethod = GeneratedMessageV3.getMethodOrDie(var3, var6.toString());
            var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Bytes");
            this.getBytesMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var6.toString());
            var6 = new StringBuilder();
            var6.append("set");
            var6.append(var2);
            var6.append("Bytes");
            this.setBytesMethodBuilder = GeneratedMessageV3.getMethodOrDie(var4, var6.toString(), ByteString.class);
         }

         public Object getRaw(Builder var1) {
            return GeneratedMessageV3.invokeOrDie(this.getBytesMethodBuilder, var1);
         }

         public Object getRaw(GeneratedMessageV3 var1) {
            return GeneratedMessageV3.invokeOrDie(this.getBytesMethod, var1);
         }

         public void set(Builder var1, Object var2) {
            if (var2 instanceof ByteString) {
               GeneratedMessageV3.invokeOrDie(this.setBytesMethodBuilder, var1, var2);
            } else {
               super.set(var1, var2);
            }

         }
      }
   }

   protected static final class UnusedPrivateParameter {
      static final UnusedPrivateParameter INSTANCE = new UnusedPrivateParameter();

      private UnusedPrivateParameter() {
      }
   }
}
