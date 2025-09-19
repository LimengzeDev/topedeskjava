package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.ObjectStreamException;
import java.io.Serializable;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;

public abstract class GeneratedMessage extends AbstractMessage implements Serializable {
   protected static boolean alwaysUseFieldBuilders;
   private static final long serialVersionUID = 1L;
   protected UnknownFieldSet unknownFields;

   protected GeneratedMessage() {
      this.unknownFields = UnknownFieldSet.getDefaultInstance();
   }

   protected GeneratedMessage(Builder<?> var1) {
      this.unknownFields = var1.getUnknownFields();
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

   static void enableAlwaysUseFieldBuildersForTesting() {
      alwaysUseFieldBuilders = true;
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

   public static <ContainingType extends Message, Type> GeneratedExtension<ContainingType, Type> newFileScopedGeneratedExtension(Class var0, Message var1) {
      return new GeneratedExtension((ExtensionDescriptorRetriever)null, var0, var1, Extension.ExtensionType.IMMUTABLE);
   }

   public static <ContainingType extends Message, Type> GeneratedExtension<ContainingType, Type> newFileScopedGeneratedExtension(Class var0, Message var1, String var2, String var3) {
      return new GeneratedExtension(new CachedDescriptorRetriever(var0, var2, var3) {
         final String val$descriptorOuterClass;
         final String val$extensionName;
         final Class val$singularType;

         {
            this.val$singularType = var1;
            this.val$descriptorOuterClass = var2;
            this.val$extensionName = var3;
         }

         protected Descriptors.FieldDescriptor loadDescriptor() {
            try {
               Descriptors.FieldDescriptor var1 = ((Descriptors.FileDescriptor)this.val$singularType.getClassLoader().loadClass(this.val$descriptorOuterClass).getField("descriptor").get((Object)null)).findExtensionByName(this.val$extensionName);
               return var1;
            } catch (Exception var3) {
               StringBuilder var2 = new StringBuilder();
               var2.append("Cannot load descriptors: ");
               var2.append(this.val$descriptorOuterClass);
               var2.append(" is not a valid descriptor class name");
               throw new RuntimeException(var2.toString(), var3);
            }
         }
      }, var0, var1, Extension.ExtensionType.MUTABLE);
   }

   public static <ContainingType extends Message, Type> GeneratedExtension<ContainingType, Type> newMessageScopedGeneratedExtension(Message var0, int var1, Class var2, Message var3) {
      return new GeneratedExtension(new CachedDescriptorRetriever(var0, var1) {
         final int val$descriptorIndex;
         final Message val$scope;

         {
            this.val$scope = var1;
            this.val$descriptorIndex = var2;
         }

         public Descriptors.FieldDescriptor loadDescriptor() {
            return (Descriptors.FieldDescriptor)this.val$scope.getDescriptorForType().getExtensions().get(this.val$descriptorIndex);
         }
      }, var2, var3, Extension.ExtensionType.IMMUTABLE);
   }

   public static <ContainingType extends Message, Type> GeneratedExtension<ContainingType, Type> newMessageScopedGeneratedExtension(Message var0, String var1, Class var2, Message var3) {
      return new GeneratedExtension(new CachedDescriptorRetriever(var0, var1) {
         final String val$name;
         final Message val$scope;

         {
            this.val$scope = var1;
            this.val$name = var2;
         }

         protected Descriptors.FieldDescriptor loadDescriptor() {
            return this.val$scope.getDescriptorForType().findFieldByName(this.val$name);
         }
      }, var2, var3, Extension.ExtensionType.MUTABLE);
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

   public Parser<? extends GeneratedMessage> getParserForType() {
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

   protected Message.Builder newBuilderForType(AbstractMessage.BuilderParent var1) {
      return this.newBuilderForType(new BuilderParent(this, var1) {
         final GeneratedMessage this$0;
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

   protected boolean parseUnknownField(CodedInputStream var1, UnknownFieldSet.Builder var2, ExtensionRegistryLite var3, int var4) throws IOException {
      return var2.mergeFieldFrom(var4, var1);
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
         this.unknownFields = UnknownFieldSet.newBuilder(this.unknownFields).mergeFrom(var1).build();
         this.onChanged();
         return this;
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

      protected boolean parseUnknownField(CodedInputStream var1, UnknownFieldSet.Builder var2, ExtensionRegistryLite var3, int var4) throws IOException {
         return var2.mergeFieldFrom(var4, var1);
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
         this.unknownFields = var1;
         this.onChanged();
         return this;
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

   private abstract static class CachedDescriptorRetriever implements ExtensionDescriptorRetriever {
      private volatile Descriptors.FieldDescriptor descriptor;

      private CachedDescriptorRetriever() {
      }

      // $FF: synthetic method
      CachedDescriptorRetriever(Object var1) {
         this();
      }

      public Descriptors.FieldDescriptor getDescriptor() {
         if (this.descriptor == null) {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label144: {
               try {
                  if (this.descriptor == null) {
                     this.descriptor = this.loadDescriptor();
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label144;
               }

               label141:
               try {
                  return this.descriptor;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label141;
               }
            }

            while(true) {
               Throwable var1 = var10000;

               try {
                  throw var1;
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  continue;
               }
            }
         } else {
            return this.descriptor;
         }
      }

      protected abstract Descriptors.FieldDescriptor loadDescriptor();
   }

   public abstract static class ExtendableBuilder<MessageType extends ExtendableMessage, BuilderType extends ExtendableBuilder<MessageType, BuilderType>> extends Builder<BuilderType> implements ExtendableMessageOrBuilder<MessageType> {
      private FieldSet<Descriptors.FieldDescriptor> extensions = FieldSet.emptySet();

      protected ExtendableBuilder() {
      }

      protected ExtendableBuilder(BuilderParent var1) {
         super(var1);
      }

      private FieldSet<Descriptors.FieldDescriptor> buildExtensions() {
         this.extensions.makeImmutable();
         return this.extensions;
      }

      private void ensureExtensionsIsMutable() {
         if (this.extensions.isImmutable()) {
            this.extensions = this.extensions.clone();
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
         Extension var4 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         this.ensureExtensionsIsMutable();
         Descriptors.FieldDescriptor var3 = var4.getDescriptor();
         this.extensions.addRepeatedField(var3, var4.singularToReflectionType(var2));
         this.onChanged();
         return this;
      }

      public <Type> BuilderType addExtension(GeneratedExtension<MessageType, List<Type>> var1, Type var2) {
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
         this.extensions = FieldSet.emptySet();
         return (ExtendableBuilder)super.clear();
      }

      public final <Type> BuilderType clearExtension(Extension<MessageType, ?> var1) {
         return this.clearExtension((ExtensionLite)var1);
      }

      public final <Type> BuilderType clearExtension(ExtensionLite<MessageType, ?> var1) {
         Extension var2 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         this.ensureExtensionsIsMutable();
         this.extensions.clearField(var2.getDescriptor());
         this.onChanged();
         return this;
      }

      public <Type> BuilderType clearExtension(GeneratedExtension<MessageType, ?> var1) {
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

      public BuilderType clone() {
         return (ExtendableBuilder)super.clone();
      }

      protected boolean extensionsAreInitialized() {
         return this.extensions.isInitialized();
      }

      public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
         Map var1 = super.getAllFieldsMutable();
         var1.putAll(this.extensions.getAllFields());
         return Collections.unmodifiableMap(var1);
      }

      public final <Type> Type getExtension(Extension<MessageType, Type> var1) {
         return this.getExtension((ExtensionLite)var1);
      }

      public final <Type> Type getExtension(Extension<MessageType, List<Type>> var1, int var2) {
         return this.getExtension((ExtensionLite)var1, var2);
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, Type> var1) {
         Extension var4 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         Descriptors.FieldDescriptor var3 = var4.getDescriptor();
         Object var2 = this.extensions.getField(var3);
         if (var2 == null) {
            if (var3.isRepeated()) {
               return Collections.emptyList();
            } else {
               return var3.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? var4.getMessageDefaultInstance() : var4.fromReflectionType(var3.getDefaultValue());
            }
         } else {
            return var4.fromReflectionType(var2);
         }
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2) {
         Extension var4 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         Descriptors.FieldDescriptor var3 = var4.getDescriptor();
         return var4.singularFromReflectionType(this.extensions.getRepeatedField(var3, var2));
      }

      public final <Type> Type getExtension(GeneratedExtension<MessageType, Type> var1) {
         return this.getExtension((ExtensionLite)var1);
      }

      public final <Type> Type getExtension(GeneratedExtension<MessageType, List<Type>> var1, int var2) {
         return this.getExtension((ExtensionLite)var1, var2);
      }

      public final <Type> int getExtensionCount(Extension<MessageType, List<Type>> var1) {
         return this.getExtensionCount((ExtensionLite)var1);
      }

      public final <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1) {
         Extension var2 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         Descriptors.FieldDescriptor var3 = var2.getDescriptor();
         return this.extensions.getRepeatedFieldCount(var3);
      }

      public final <Type> int getExtensionCount(GeneratedExtension<MessageType, List<Type>> var1) {
         return this.getExtensionCount((ExtensionLite)var1);
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         if (var1.isExtension()) {
            this.verifyContainingType(var1);
            Object var2 = this.extensions.getField(var1);
            if (var2 == null) {
               return var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? DynamicMessage.getDefaultInstance(var1.getMessageType()) : var1.getDefaultValue();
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
         Extension var2 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         return this.extensions.hasField(var2.getDescriptor());
      }

      public final <Type> boolean hasExtension(GeneratedExtension<MessageType, Type> var1) {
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

      void internalSetExtensionSet(FieldSet<Descriptors.FieldDescriptor> var1) {
         this.extensions = var1;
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
         this.ensureExtensionsIsMutable();
         this.extensions.mergeFrom(var1.extensions);
         this.onChanged();
      }

      protected boolean parseUnknownField(CodedInputStream var1, UnknownFieldSet.Builder var2, ExtensionRegistryLite var3, int var4) throws IOException {
         return MessageReflection.mergeFieldFrom(var1, var2, var3, this.getDescriptorForType(), new MessageReflection.BuilderAdapter(this), var4);
      }

      public final <Type> BuilderType setExtension(Extension<MessageType, List<Type>> var1, int var2, Type var3) {
         return this.setExtension((ExtensionLite)var1, var2, var3);
      }

      public final <Type> BuilderType setExtension(Extension<MessageType, Type> var1, Type var2) {
         return this.setExtension((ExtensionLite)var1, var2);
      }

      public final <Type> BuilderType setExtension(ExtensionLite<MessageType, List<Type>> var1, int var2, Type var3) {
         Extension var4 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         this.ensureExtensionsIsMutable();
         Descriptors.FieldDescriptor var5 = var4.getDescriptor();
         this.extensions.setRepeatedField(var5, var2, var4.singularToReflectionType(var3));
         this.onChanged();
         return this;
      }

      public final <Type> BuilderType setExtension(ExtensionLite<MessageType, Type> var1, Type var2) {
         Extension var4 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var4);
         this.ensureExtensionsIsMutable();
         Descriptors.FieldDescriptor var3 = var4.getDescriptor();
         this.extensions.setField(var3, var4.toReflectionType(var2));
         this.onChanged();
         return this;
      }

      public <Type> BuilderType setExtension(GeneratedExtension<MessageType, List<Type>> var1, int var2, Type var3) {
         return this.setExtension((ExtensionLite)var1, var2, var3);
      }

      public <Type> BuilderType setExtension(GeneratedExtension<MessageType, Type> var1, Type var2) {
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

   public abstract static class ExtendableMessage<MessageType extends ExtendableMessage> extends GeneratedMessage implements ExtendableMessageOrBuilder<MessageType> {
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
         Extension var2 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         Descriptors.FieldDescriptor var4 = var2.getDescriptor();
         Object var3 = this.extensions.getField(var4);
         if (var3 == null) {
            if (var4.isRepeated()) {
               return Collections.emptyList();
            } else {
               return var4.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? var2.getMessageDefaultInstance() : var2.fromReflectionType(var4.getDefaultValue());
            }
         } else {
            return var2.fromReflectionType(var3);
         }
      }

      public final <Type> Type getExtension(ExtensionLite<MessageType, List<Type>> var1, int var2) {
         Extension var3 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var3);
         Descriptors.FieldDescriptor var4 = var3.getDescriptor();
         return var3.singularFromReflectionType(this.extensions.getRepeatedField(var4, var2));
      }

      public final <Type> Type getExtension(GeneratedExtension<MessageType, Type> var1) {
         return this.getExtension((ExtensionLite)var1);
      }

      public final <Type> Type getExtension(GeneratedExtension<MessageType, List<Type>> var1, int var2) {
         return this.getExtension((ExtensionLite)var1, var2);
      }

      public final <Type> int getExtensionCount(Extension<MessageType, List<Type>> var1) {
         return this.getExtensionCount((ExtensionLite)var1);
      }

      public final <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1) {
         Extension var2 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         Descriptors.FieldDescriptor var3 = var2.getDescriptor();
         return this.extensions.getRepeatedFieldCount(var3);
      }

      public final <Type> int getExtensionCount(GeneratedExtension<MessageType, List<Type>> var1) {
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
         Extension var2 = GeneratedMessage.checkNotLite(var1);
         this.verifyExtensionContainingType(var2);
         return this.extensions.hasField(var2.getDescriptor());
      }

      public final <Type> boolean hasExtension(GeneratedExtension<MessageType, Type> var1) {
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
         return MessageReflection.mergeFieldFrom(var1, var2, var3, this.getDescriptorForType(), new MessageReflection.ExtensionAdapter(this.extensions), var4);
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

      <Type> Type getExtension(GeneratedExtension<MessageType, Type> var1);

      <Type> Type getExtension(GeneratedExtension<MessageType, List<Type>> var1, int var2);

      <Type> int getExtensionCount(Extension<MessageType, List<Type>> var1);

      <Type> int getExtensionCount(ExtensionLite<MessageType, List<Type>> var1);

      <Type> int getExtensionCount(GeneratedExtension<MessageType, List<Type>> var1);

      <Type> boolean hasExtension(Extension<MessageType, Type> var1);

      <Type> boolean hasExtension(ExtensionLite<MessageType, Type> var1);

      <Type> boolean hasExtension(GeneratedExtension<MessageType, Type> var1);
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

      public FieldAccessorTable(Descriptors.Descriptor var1, String[] var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4) {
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

      private boolean isMapFieldEnabled(Descriptors.FieldDescriptor var1) {
         return true;
      }

      private static boolean supportFieldPresence(Descriptors.FileDescriptor var0) {
         boolean var1;
         if (var0.getSyntax() == Descriptors.FileDescriptor.Syntax.PROTO2) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public FieldAccessorTable ensureFieldAccessorsInitialized(Class<? extends GeneratedMessage> var1, Class<? extends Builder> var2) {
         if (this.initialized) {
            return this;
         } else {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label2588: {
               try {
                  if (this.initialized) {
                     return this;
                  }
               } catch (Throwable var280) {
                  var10000 = var280;
                  var10001 = false;
                  break label2588;
               }

               int var5;
               try {
                  var5 = this.fields.length;
               } catch (Throwable var279) {
                  var10000 = var279;
                  var10001 = false;
                  break label2588;
               }

               byte var4 = 0;
               int var3 = 0;

               label2571:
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
                           this.oneofs[var3] = new OneofAccessor(this.descriptor, this.camelCaseNames[var3 + var5], var1, var2);
                        } catch (Throwable var267) {
                           var10000 = var267;
                           var10001 = false;
                           break label2571;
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

                  label2590: {
                     label2591: {
                        label2566: {
                           try {
                              if (!var8.isRepeated()) {
                                 break label2591;
                              }

                              if (var8.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                                 break label2566;
                              }

                              if (var8.isMapField() && this.isMapFieldEnabled(var8)) {
                                 this.fields[var3] = new MapFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                                 break label2590;
                              }
                           } catch (Throwable var278) {
                              var10000 = var278;
                              var10001 = false;
                              break;
                           }

                           try {
                              this.fields[var3] = new RepeatedMessageFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                              break label2590;
                           } catch (Throwable var271) {
                              var10000 = var271;
                              var10001 = false;
                              break;
                           }
                        }

                        try {
                           if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                              this.fields[var3] = new RepeatedEnumFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                              break label2590;
                           }
                        } catch (Throwable var277) {
                           var10000 = var277;
                           var10001 = false;
                           break;
                        }

                        try {
                           this.fields[var3] = new RepeatedFieldAccessor(var8, this.camelCaseNames[var3], var1, var2);
                           break label2590;
                        } catch (Throwable var270) {
                           var10000 = var270;
                           var10001 = false;
                           break;
                        }
                     }

                     try {
                        if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
                           this.fields[var3] = new SingularMessageFieldAccessor(var8, this.camelCaseNames[var3], var1, var2, var7);
                           break label2590;
                        }
                     } catch (Throwable var276) {
                        var10000 = var276;
                        var10001 = false;
                        break;
                     }

                     try {
                        if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.ENUM) {
                           this.fields[var3] = new SingularEnumFieldAccessor(var8, this.camelCaseNames[var3], var1, var2, var7);
                           break label2590;
                        }
                     } catch (Throwable var275) {
                        var10000 = var275;
                        var10001 = false;
                        break;
                     }

                     try {
                        if (var8.getJavaType() == Descriptors.FieldDescriptor.JavaType.STRING) {
                           this.fields[var3] = new SingularStringFieldAccessor(var8, this.camelCaseNames[var3], var1, var2, var7);
                           break label2590;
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

         Object get(GeneratedMessage var1);

         Message.Builder getBuilder(Builder var1);

         Object getRaw(Builder var1);

         Object getRaw(GeneratedMessage var1);

         Object getRepeated(Builder var1, int var2);

         Object getRepeated(GeneratedMessage var1, int var2);

         Message.Builder getRepeatedBuilder(Builder var1, int var2);

         int getRepeatedCount(Builder var1);

         int getRepeatedCount(GeneratedMessage var1);

         Object getRepeatedRaw(Builder var1, int var2);

         Object getRepeatedRaw(GeneratedMessage var1, int var2);

         boolean has(Builder var1);

         boolean has(GeneratedMessage var1);

         Message.Builder newBuilder();

         void set(Builder var1, Object var2);

         void setRepeated(Builder var1, int var2, Object var3);
      }

      private static class MapFieldAccessor implements FieldAccessor {
         private final Descriptors.FieldDescriptor field;
         private final Message mapEntryMessageDefaultInstance;

         MapFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4) {
            this.field = var1;
            this.mapEntryMessageDefaultInstance = this.getMapField((GeneratedMessage)GeneratedMessage.invokeOrDie(GeneratedMessage.getMethodOrDie(var3, "getDefaultInstance"), (Object)null)).getMapEntryMessageDefaultInstance();
         }

         private MapField<?, ?> getMapField(Builder var1) {
            return var1.internalGetMapField(this.field.getNumber());
         }

         private MapField<?, ?> getMapField(GeneratedMessage var1) {
            return var1.internalGetMapField(this.field.getNumber());
         }

         private MapField<?, ?> getMutableMapField(Builder var1) {
            return var1.internalGetMutableMapField(this.field.getNumber());
         }

         public void addRepeated(Builder var1, Object var2) {
            this.getMutableMapField(var1).getMutableList().add((Message)var2);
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

         public Object get(GeneratedMessage var1) {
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

         public Object getRaw(GeneratedMessage var1) {
            return this.get(var1);
         }

         public Object getRepeated(Builder var1, int var2) {
            return this.getMapField(var1).getList().get(var2);
         }

         public Object getRepeated(GeneratedMessage var1, int var2) {
            return this.getMapField(var1).getList().get(var2);
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            throw new UnsupportedOperationException("Nested builder not supported for map fields.");
         }

         public int getRepeatedCount(Builder var1) {
            return this.getMapField(var1).getList().size();
         }

         public int getRepeatedCount(GeneratedMessage var1) {
            return this.getMapField(var1).getList().size();
         }

         public Object getRepeatedRaw(Builder var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public Object getRepeatedRaw(GeneratedMessage var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public boolean has(Builder var1) {
            throw new UnsupportedOperationException("hasField() is not supported for repeated fields.");
         }

         public boolean has(GeneratedMessage var1) {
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
            this.getMutableMapField(var1).getMutableList().set(var2, (Message)var3);
         }
      }

      private static class OneofAccessor {
         private final java.lang.reflect.Method caseMethod;
         private final java.lang.reflect.Method caseMethodBuilder;
         private final java.lang.reflect.Method clearMethod;
         private final Descriptors.Descriptor descriptor;

         OneofAccessor(Descriptors.Descriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4) {
            this.descriptor = var1;
            StringBuilder var5 = new StringBuilder();
            var5.append("get");
            var5.append(var2);
            var5.append("Case");
            this.caseMethod = GeneratedMessage.getMethodOrDie(var3, var5.toString());
            var5 = new StringBuilder();
            var5.append("get");
            var5.append(var2);
            var5.append("Case");
            this.caseMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var5.toString());
            var5 = new StringBuilder();
            var5.append("clear");
            var5.append(var2);
            this.clearMethod = GeneratedMessage.getMethodOrDie(var4, var5.toString());
         }

         public void clear(Builder var1) {
            GeneratedMessage.invokeOrDie(this.clearMethod, var1);
         }

         public Descriptors.FieldDescriptor get(Builder var1) {
            int var2 = ((Internal.EnumLite)GeneratedMessage.invokeOrDie(this.caseMethodBuilder, var1)).getNumber();
            return var2 > 0 ? this.descriptor.findFieldByNumber(var2) : null;
         }

         public Descriptors.FieldDescriptor get(GeneratedMessage var1) {
            int var2 = ((Internal.EnumLite)GeneratedMessage.invokeOrDie(this.caseMethod, var1)).getNumber();
            return var2 > 0 ? this.descriptor.findFieldByNumber(var2) : null;
         }

         public boolean has(Builder var1) {
            return ((Internal.EnumLite)GeneratedMessage.invokeOrDie(this.caseMethodBuilder, var1)).getNumber() != 0;
         }

         public boolean has(GeneratedMessage var1) {
            return ((Internal.EnumLite)GeneratedMessage.invokeOrDie(this.caseMethod, var1)).getNumber() != 0;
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

         RepeatedEnumFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4) {
            super(var1, var2, var3, var4);
            this.enumDescriptor = var1.getEnumType();
            this.valueOfMethod = GeneratedMessage.getMethodOrDie(this.type, "valueOf", Descriptors.EnumValueDescriptor.class);
            this.getValueDescriptorMethod = GeneratedMessage.getMethodOrDie(this.type, "getValueDescriptor");
            boolean var5 = var1.getFile().supportsUnknownEnumValue();
            this.supportUnknownEnumValue = var5;
            if (var5) {
               StringBuilder var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("Value");
               this.getRepeatedValueMethod = GeneratedMessage.getMethodOrDie(var3, var6.toString(), Integer.TYPE);
               var6 = new StringBuilder();
               var6.append("get");
               var6.append(var2);
               var6.append("Value");
               this.getRepeatedValueMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var6.toString(), Integer.TYPE);
               var6 = new StringBuilder();
               var6.append("set");
               var6.append(var2);
               var6.append("Value");
               this.setRepeatedValueMethod = GeneratedMessage.getMethodOrDie(var4, var6.toString(), Integer.TYPE, Integer.TYPE);
               var6 = new StringBuilder();
               var6.append("add");
               var6.append(var2);
               var6.append("Value");
               this.addRepeatedValueMethod = GeneratedMessage.getMethodOrDie(var4, var6.toString(), Integer.TYPE);
            }

         }

         public void addRepeated(Builder var1, Object var2) {
            if (this.supportUnknownEnumValue) {
               GeneratedMessage.invokeOrDie(this.addRepeatedValueMethod, var1, ((Descriptors.EnumValueDescriptor)var2).getNumber());
            } else {
               super.addRepeated(var1, GeneratedMessage.invokeOrDie(this.valueOfMethod, (Object)null, var2));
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

         public Object get(GeneratedMessage var1) {
            ArrayList var4 = new ArrayList();
            int var3 = this.getRepeatedCount(var1);

            for(int var2 = 0; var2 < var3; ++var2) {
               var4.add(this.getRepeated(var1, var2));
            }

            return Collections.unmodifiableList(var4);
         }

         public Object getRepeated(Builder var1, int var2) {
            if (this.supportUnknownEnumValue) {
               var2 = (Integer)GeneratedMessage.invokeOrDie(this.getRepeatedValueMethodBuilder, var1, var2);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(var1, var2));
            }
         }

         public Object getRepeated(GeneratedMessage var1, int var2) {
            if (this.supportUnknownEnumValue) {
               var2 = (Integer)GeneratedMessage.invokeOrDie(this.getRepeatedValueMethod, var1, var2);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.getRepeated(var1, var2));
            }
         }

         public void setRepeated(Builder var1, int var2, Object var3) {
            if (this.supportUnknownEnumValue) {
               GeneratedMessage.invokeOrDie(this.setRepeatedValueMethod, var1, var2, ((Descriptors.EnumValueDescriptor)var3).getNumber());
            } else {
               super.setRepeated(var1, var2, GeneratedMessage.invokeOrDie(this.valueOfMethod, (Object)null, var3));
            }
         }
      }

      private static class RepeatedFieldAccessor implements FieldAccessor {
         protected final java.lang.reflect.Method addRepeatedMethod;
         protected final java.lang.reflect.Method clearMethod;
         protected final java.lang.reflect.Method getCountMethod;
         protected final java.lang.reflect.Method getCountMethodBuilder;
         protected final java.lang.reflect.Method getMethod;
         protected final java.lang.reflect.Method getMethodBuilder;
         protected final java.lang.reflect.Method getRepeatedMethod;
         protected final java.lang.reflect.Method getRepeatedMethodBuilder;
         protected final java.lang.reflect.Method setRepeatedMethod;
         protected final Class type;

         RepeatedFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4) {
            StringBuilder var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("List");
            this.getMethod = GeneratedMessage.getMethodOrDie(var3, var6.toString());
            var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("List");
            this.getMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var6.toString());
            var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            java.lang.reflect.Method var5 = GeneratedMessage.getMethodOrDie(var3, var6.toString(), Integer.TYPE);
            this.getRepeatedMethod = var5;
            var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            this.getRepeatedMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var6.toString(), Integer.TYPE);
            Class var7 = var5.getReturnType();
            this.type = var7;
            StringBuilder var8 = new StringBuilder();
            var8.append("set");
            var8.append(var2);
            this.setRepeatedMethod = GeneratedMessage.getMethodOrDie(var4, var8.toString(), Integer.TYPE, var7);
            var8 = new StringBuilder();
            var8.append("add");
            var8.append(var2);
            this.addRepeatedMethod = GeneratedMessage.getMethodOrDie(var4, var8.toString(), var7);
            var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Count");
            this.getCountMethod = GeneratedMessage.getMethodOrDie(var3, var6.toString());
            var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Count");
            this.getCountMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var6.toString());
            var6 = new StringBuilder();
            var6.append("clear");
            var6.append(var2);
            this.clearMethod = GeneratedMessage.getMethodOrDie(var4, var6.toString());
         }

         public void addRepeated(Builder var1, Object var2) {
            GeneratedMessage.invokeOrDie(this.addRepeatedMethod, var1, var2);
         }

         public void clear(Builder var1) {
            GeneratedMessage.invokeOrDie(this.clearMethod, var1);
         }

         public Object get(Builder var1) {
            return GeneratedMessage.invokeOrDie(this.getMethodBuilder, var1);
         }

         public Object get(GeneratedMessage var1) {
            return GeneratedMessage.invokeOrDie(this.getMethod, var1);
         }

         public Message.Builder getBuilder(Builder var1) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
         }

         public Object getRaw(Builder var1) {
            return this.get(var1);
         }

         public Object getRaw(GeneratedMessage var1) {
            return this.get(var1);
         }

         public Object getRepeated(Builder var1, int var2) {
            return GeneratedMessage.invokeOrDie(this.getRepeatedMethodBuilder, var1, var2);
         }

         public Object getRepeated(GeneratedMessage var1, int var2) {
            return GeneratedMessage.invokeOrDie(this.getRepeatedMethod, var1, var2);
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
         }

         public int getRepeatedCount(Builder var1) {
            return (Integer)GeneratedMessage.invokeOrDie(this.getCountMethodBuilder, var1);
         }

         public int getRepeatedCount(GeneratedMessage var1) {
            return (Integer)GeneratedMessage.invokeOrDie(this.getCountMethod, var1);
         }

         public Object getRepeatedRaw(Builder var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public Object getRepeatedRaw(GeneratedMessage var1, int var2) {
            return this.getRepeated(var1, var2);
         }

         public boolean has(Builder var1) {
            throw new UnsupportedOperationException("hasField() called on a repeated field.");
         }

         public boolean has(GeneratedMessage var1) {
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
            GeneratedMessage.invokeOrDie(this.setRepeatedMethod, var1, var2, var3);
         }
      }

      private static final class RepeatedMessageFieldAccessor extends RepeatedFieldAccessor {
         private final java.lang.reflect.Method getBuilderMethodBuilder;
         private final java.lang.reflect.Method newBuilderMethod;

         RepeatedMessageFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4) {
            super(var1, var2, var3, var4);
            this.newBuilderMethod = GeneratedMessage.getMethodOrDie(this.type, "newBuilder");
            StringBuilder var5 = new StringBuilder();
            var5.append("get");
            var5.append(var2);
            var5.append("Builder");
            this.getBuilderMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var5.toString(), Integer.TYPE);
         }

         private Object coerceType(Object var1) {
            return this.type.isInstance(var1) ? var1 : ((Message.Builder)GeneratedMessage.invokeOrDie(this.newBuilderMethod, (Object)null)).mergeFrom((Message)var1).build();
         }

         public void addRepeated(Builder var1, Object var2) {
            super.addRepeated(var1, this.coerceType(var2));
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            return (Message.Builder)GeneratedMessage.invokeOrDie(this.getBuilderMethodBuilder, var1, var2);
         }

         public Message.Builder newBuilder() {
            return (Message.Builder)GeneratedMessage.invokeOrDie(this.newBuilderMethod, (Object)null);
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

         SingularEnumFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4, String var5) {
            super(var1, var2, var3, var4, var5);
            this.enumDescriptor = var1.getEnumType();
            this.valueOfMethod = GeneratedMessage.getMethodOrDie(this.type, "valueOf", Descriptors.EnumValueDescriptor.class);
            this.getValueDescriptorMethod = GeneratedMessage.getMethodOrDie(this.type, "getValueDescriptor");
            boolean var6 = var1.getFile().supportsUnknownEnumValue();
            this.supportUnknownEnumValue = var6;
            if (var6) {
               StringBuilder var7 = new StringBuilder();
               var7.append("get");
               var7.append(var2);
               var7.append("Value");
               this.getValueMethod = GeneratedMessage.getMethodOrDie(var3, var7.toString());
               var7 = new StringBuilder();
               var7.append("get");
               var7.append(var2);
               var7.append("Value");
               this.getValueMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var7.toString());
               var7 = new StringBuilder();
               var7.append("set");
               var7.append(var2);
               var7.append("Value");
               this.setValueMethod = GeneratedMessage.getMethodOrDie(var4, var7.toString(), Integer.TYPE);
            }

         }

         public Object get(Builder var1) {
            if (this.supportUnknownEnumValue) {
               int var2 = (Integer)GeneratedMessage.invokeOrDie(this.getValueMethodBuilder, var1);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.get(var1));
            }
         }

         public Object get(GeneratedMessage var1) {
            if (this.supportUnknownEnumValue) {
               int var2 = (Integer)GeneratedMessage.invokeOrDie(this.getValueMethod, var1);
               return this.enumDescriptor.findValueByNumberCreatingIfUnknown(var2);
            } else {
               return GeneratedMessage.invokeOrDie(this.getValueDescriptorMethod, super.get(var1));
            }
         }

         public void set(Builder var1, Object var2) {
            if (this.supportUnknownEnumValue) {
               GeneratedMessage.invokeOrDie(this.setValueMethod, var1, ((Descriptors.EnumValueDescriptor)var2).getNumber());
            } else {
               super.set(var1, GeneratedMessage.invokeOrDie(this.valueOfMethod, (Object)null, var2));
            }
         }
      }

      private static class SingularFieldAccessor implements FieldAccessor {
         protected final java.lang.reflect.Method caseMethod;
         protected final java.lang.reflect.Method caseMethodBuilder;
         protected final java.lang.reflect.Method clearMethod;
         protected final Descriptors.FieldDescriptor field;
         protected final java.lang.reflect.Method getMethod;
         protected final java.lang.reflect.Method getMethodBuilder;
         protected final boolean hasHasMethod;
         protected final java.lang.reflect.Method hasMethod;
         protected final java.lang.reflect.Method hasMethodBuilder;
         protected final boolean isOneofField;
         protected final java.lang.reflect.Method setMethod;
         protected final Class<?> type;

         SingularFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4, String var5) {
            this.field = var1;
            boolean var6;
            if (var1.getContainingOneof() != null) {
               var6 = true;
            } else {
               var6 = false;
            }

            this.isOneofField = var6;
            boolean var7;
            if (GeneratedMessage.FieldAccessorTable.supportFieldPresence(var1.getFile()) || !var6 && var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
               var7 = true;
            } else {
               var7 = false;
            }

            this.hasHasMethod = var7;
            StringBuilder var9 = new StringBuilder();
            var9.append("get");
            var9.append(var2);
            java.lang.reflect.Method var10 = GeneratedMessage.getMethodOrDie(var3, var9.toString());
            this.getMethod = var10;
            StringBuilder var8 = new StringBuilder();
            var8.append("get");
            var8.append(var2);
            this.getMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var8.toString());
            Class var11 = var10.getReturnType();
            this.type = var11;
            var8 = new StringBuilder();
            var8.append("set");
            var8.append(var2);
            this.setMethod = GeneratedMessage.getMethodOrDie(var4, var8.toString(), var11);
            var8 = null;
            if (var7) {
               var9 = new StringBuilder();
               var9.append("has");
               var9.append(var2);
               var10 = GeneratedMessage.getMethodOrDie(var3, var9.toString());
            } else {
               var10 = null;
            }

            this.hasMethod = var10;
            if (var7) {
               var9 = new StringBuilder();
               var9.append("has");
               var9.append(var2);
               var10 = GeneratedMessage.getMethodOrDie(var4, var9.toString());
            } else {
               var10 = null;
            }

            this.hasMethodBuilder = var10;
            var9 = new StringBuilder();
            var9.append("clear");
            var9.append(var2);
            this.clearMethod = GeneratedMessage.getMethodOrDie(var4, var9.toString());
            if (var6) {
               var9 = new StringBuilder();
               var9.append("get");
               var9.append(var5);
               var9.append("Case");
               var10 = GeneratedMessage.getMethodOrDie(var3, var9.toString());
            } else {
               var10 = null;
            }

            this.caseMethod = var10;
            var10 = var8;
            if (var6) {
               var9 = new StringBuilder();
               var9.append("get");
               var9.append(var5);
               var9.append("Case");
               var10 = GeneratedMessage.getMethodOrDie(var4, var9.toString());
            }

            this.caseMethodBuilder = var10;
         }

         private int getOneofFieldNumber(Builder var1) {
            return ((Internal.EnumLite)GeneratedMessage.invokeOrDie(this.caseMethodBuilder, var1)).getNumber();
         }

         private int getOneofFieldNumber(GeneratedMessage var1) {
            return ((Internal.EnumLite)GeneratedMessage.invokeOrDie(this.caseMethod, var1)).getNumber();
         }

         public void addRepeated(Builder var1, Object var2) {
            throw new UnsupportedOperationException("addRepeatedField() called on a singular field.");
         }

         public void clear(Builder var1) {
            GeneratedMessage.invokeOrDie(this.clearMethod, var1);
         }

         public Object get(Builder var1) {
            return GeneratedMessage.invokeOrDie(this.getMethodBuilder, var1);
         }

         public Object get(GeneratedMessage var1) {
            return GeneratedMessage.invokeOrDie(this.getMethod, var1);
         }

         public Message.Builder getBuilder(Builder var1) {
            throw new UnsupportedOperationException("getFieldBuilder() called on a non-Message type.");
         }

         public Object getRaw(Builder var1) {
            return this.get(var1);
         }

         public Object getRaw(GeneratedMessage var1) {
            return this.get(var1);
         }

         public Object getRepeated(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
         }

         public Object getRepeated(GeneratedMessage var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedField() called on a singular field.");
         }

         public Message.Builder getRepeatedBuilder(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldBuilder() called on a non-Message type.");
         }

         public int getRepeatedCount(Builder var1) {
            throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
         }

         public int getRepeatedCount(GeneratedMessage var1) {
            throw new UnsupportedOperationException("getRepeatedFieldSize() called on a singular field.");
         }

         public Object getRepeatedRaw(Builder var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
         }

         public Object getRepeatedRaw(GeneratedMessage var1, int var2) {
            throw new UnsupportedOperationException("getRepeatedFieldRaw() called on a singular field.");
         }

         public boolean has(Builder var1) {
            boolean var3 = this.hasHasMethod;
            boolean var2 = false;
            if (!var3) {
               if (this.isOneofField) {
                  if (this.getOneofFieldNumber(var1) == this.field.getNumber()) {
                     var2 = true;
                  }

                  return var2;
               } else {
                  return this.get(var1).equals(this.field.getDefaultValue()) ^ true;
               }
            } else {
               return (Boolean)GeneratedMessage.invokeOrDie(this.hasMethodBuilder, var1);
            }
         }

         public boolean has(GeneratedMessage var1) {
            boolean var3 = this.hasHasMethod;
            boolean var2 = false;
            if (!var3) {
               if (this.isOneofField) {
                  if (this.getOneofFieldNumber(var1) == this.field.getNumber()) {
                     var2 = true;
                  }

                  return var2;
               } else {
                  return this.get(var1).equals(this.field.getDefaultValue()) ^ true;
               }
            } else {
               return (Boolean)GeneratedMessage.invokeOrDie(this.hasMethod, var1);
            }
         }

         public Message.Builder newBuilder() {
            throw new UnsupportedOperationException("newBuilderForField() called on a non-Message type.");
         }

         public void set(Builder var1, Object var2) {
            GeneratedMessage.invokeOrDie(this.setMethod, var1, var2);
         }

         public void setRepeated(Builder var1, int var2, Object var3) {
            throw new UnsupportedOperationException("setRepeatedField() called on a singular field.");
         }
      }

      private static final class SingularMessageFieldAccessor extends SingularFieldAccessor {
         private final java.lang.reflect.Method getBuilderMethodBuilder;
         private final java.lang.reflect.Method newBuilderMethod;

         SingularMessageFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4, String var5) {
            super(var1, var2, var3, var4, var5);
            this.newBuilderMethod = GeneratedMessage.getMethodOrDie(this.type, "newBuilder");
            StringBuilder var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Builder");
            this.getBuilderMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var6.toString());
         }

         private Object coerceType(Object var1) {
            return this.type.isInstance(var1) ? var1 : ((Message.Builder)GeneratedMessage.invokeOrDie(this.newBuilderMethod, (Object)null)).mergeFrom((Message)var1).buildPartial();
         }

         public Message.Builder getBuilder(Builder var1) {
            return (Message.Builder)GeneratedMessage.invokeOrDie(this.getBuilderMethodBuilder, var1);
         }

         public Message.Builder newBuilder() {
            return (Message.Builder)GeneratedMessage.invokeOrDie(this.newBuilderMethod, (Object)null);
         }

         public void set(Builder var1, Object var2) {
            super.set(var1, this.coerceType(var2));
         }
      }

      private static final class SingularStringFieldAccessor extends SingularFieldAccessor {
         private final java.lang.reflect.Method getBytesMethod;
         private final java.lang.reflect.Method getBytesMethodBuilder;
         private final java.lang.reflect.Method setBytesMethodBuilder;

         SingularStringFieldAccessor(Descriptors.FieldDescriptor var1, String var2, Class<? extends GeneratedMessage> var3, Class<? extends Builder> var4, String var5) {
            super(var1, var2, var3, var4, var5);
            StringBuilder var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Bytes");
            this.getBytesMethod = GeneratedMessage.getMethodOrDie(var3, var6.toString());
            var6 = new StringBuilder();
            var6.append("get");
            var6.append(var2);
            var6.append("Bytes");
            this.getBytesMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var6.toString());
            var6 = new StringBuilder();
            var6.append("set");
            var6.append(var2);
            var6.append("Bytes");
            this.setBytesMethodBuilder = GeneratedMessage.getMethodOrDie(var4, var6.toString(), ByteString.class);
         }

         public Object getRaw(Builder var1) {
            return GeneratedMessage.invokeOrDie(this.getBytesMethodBuilder, var1);
         }

         public Object getRaw(GeneratedMessage var1) {
            return GeneratedMessage.invokeOrDie(this.getBytesMethod, var1);
         }

         public void set(Builder var1, Object var2) {
            if (var2 instanceof ByteString) {
               GeneratedMessage.invokeOrDie(this.setBytesMethodBuilder, var1, var2);
            } else {
               super.set(var1, var2);
            }

         }
      }
   }

   public static class GeneratedExtension<ContainingType extends Message, Type> extends Extension<ContainingType, Type> {
      private ExtensionDescriptorRetriever descriptorRetriever;
      private final java.lang.reflect.Method enumGetValueDescriptor;
      private final java.lang.reflect.Method enumValueOf;
      private final Extension.ExtensionType extensionType;
      private final Message messageDefaultInstance;
      private final Class singularType;

      GeneratedExtension(ExtensionDescriptorRetriever var1, Class var2, Message var3, Extension.ExtensionType var4) {
         if (Message.class.isAssignableFrom(var2) && !var2.isInstance(var3)) {
            StringBuilder var5 = new StringBuilder();
            var5.append("Bad messageDefaultInstance for ");
            var5.append(var2.getName());
            throw new IllegalArgumentException(var5.toString());
         } else {
            this.descriptorRetriever = var1;
            this.singularType = var2;
            this.messageDefaultInstance = var3;
            if (ProtocolMessageEnum.class.isAssignableFrom(var2)) {
               this.enumValueOf = GeneratedMessage.getMethodOrDie(var2, "valueOf", Descriptors.EnumValueDescriptor.class);
               this.enumGetValueDescriptor = GeneratedMessage.getMethodOrDie(var2, "getValueDescriptor");
            } else {
               this.enumValueOf = null;
               this.enumGetValueDescriptor = null;
            }

            this.extensionType = var4;
         }
      }

      protected Object fromReflectionType(Object var1) {
         Descriptors.FieldDescriptor var2 = this.getDescriptor();
         if (!var2.isRepeated()) {
            return this.singularFromReflectionType(var1);
         } else if (var2.getJavaType() != Descriptors.FieldDescriptor.JavaType.MESSAGE && var2.getJavaType() != Descriptors.FieldDescriptor.JavaType.ENUM) {
            return var1;
         } else {
            ArrayList var4 = new ArrayList();
            Iterator var3 = ((List)var1).iterator();

            while(var3.hasNext()) {
               var4.add(this.singularFromReflectionType(var3.next()));
            }

            return var4;
         }
      }

      public Type getDefaultValue() {
         if (this.isRepeated()) {
            return Collections.emptyList();
         } else {
            return this.getDescriptor().getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE ? this.messageDefaultInstance : this.singularFromReflectionType(this.getDescriptor().getDefaultValue());
         }
      }

      public Descriptors.FieldDescriptor getDescriptor() {
         ExtensionDescriptorRetriever var1 = this.descriptorRetriever;
         if (var1 != null) {
            return var1.getDescriptor();
         } else {
            throw new IllegalStateException("getDescriptor() called before internalInit()");
         }
      }

      protected Extension.ExtensionType getExtensionType() {
         return this.extensionType;
      }

      public WireFormat.FieldType getLiteType() {
         return this.getDescriptor().getLiteType();
      }

      public Message getMessageDefaultInstance() {
         return this.messageDefaultInstance;
      }

      public int getNumber() {
         return this.getDescriptor().getNumber();
      }

      public void internalInit(Descriptors.FieldDescriptor var1) {
         if (this.descriptorRetriever == null) {
            this.descriptorRetriever = new ExtensionDescriptorRetriever(this, var1) {
               final GeneratedExtension this$0;
               final Descriptors.FieldDescriptor val$descriptor;

               {
                  this.this$0 = var1;
                  this.val$descriptor = var2;
               }

               public Descriptors.FieldDescriptor getDescriptor() {
                  return this.val$descriptor;
               }
            };
         } else {
            throw new IllegalStateException("Already initialized.");
         }
      }

      public boolean isRepeated() {
         return this.getDescriptor().isRepeated();
      }

      protected Object singularFromReflectionType(Object var1) {
         Descriptors.FieldDescriptor var3 = this.getDescriptor();
         int var2 = null.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[var3.getJavaType().ordinal()];
         if (var2 != 1) {
            return var2 != 2 ? var1 : GeneratedMessage.invokeOrDie(this.enumValueOf, (Object)null, (Descriptors.EnumValueDescriptor)var1);
         } else {
            return this.singularType.isInstance(var1) ? var1 : this.messageDefaultInstance.newBuilderForType().mergeFrom((Message)var1).build();
         }
      }

      protected Object singularToReflectionType(Object var1) {
         Descriptors.FieldDescriptor var2 = this.getDescriptor();
         return null.$SwitchMap$com$google$protobuf$Descriptors$FieldDescriptor$JavaType[var2.getJavaType().ordinal()] != 2 ? var1 : GeneratedMessage.invokeOrDie(this.enumGetValueDescriptor, var1);
      }

      protected Object toReflectionType(Object var1) {
         Descriptors.FieldDescriptor var2 = this.getDescriptor();
         if (!var2.isRepeated()) {
            return this.singularToReflectionType(var1);
         } else if (var2.getJavaType() != Descriptors.FieldDescriptor.JavaType.ENUM) {
            return var1;
         } else {
            ArrayList var4 = new ArrayList();
            Iterator var3 = ((List)var1).iterator();

            while(var3.hasNext()) {
               var4.add(this.singularToReflectionType(var3.next()));
            }

            return var4;
         }
      }
   }
}
