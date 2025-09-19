package com.google.protobuf;

import java.io.IOException;
import java.util.Collections;
import java.util.Iterator;
import java.util.Map;
import java.util.TreeMap;

public final class MapEntry<K, V> extends AbstractMessage {
   private volatile int cachedSerializedSize;
   private final K key;
   private final Metadata<K, V> metadata;
   private final V value;

   private MapEntry(Descriptors.Descriptor var1, WireFormat.FieldType var2, K var3, WireFormat.FieldType var4, V var5) {
      this.cachedSerializedSize = -1;
      this.key = var3;
      this.value = var5;
      this.metadata = new Metadata(var1, this, var2, var4);
   }

   private MapEntry(Metadata<K, V> var1, CodedInputStream var2, ExtensionRegistryLite var3) throws InvalidProtocolBufferException {
      this.cachedSerializedSize = -1;

      try {
         this.metadata = var1;
         Map.Entry var6 = MapEntryLite.parseEntry(var2, var1, var3);
         this.key = var6.getKey();
         this.value = var6.getValue();
      } catch (InvalidProtocolBufferException var4) {
         throw var4.setUnfinishedMessage(this);
      } catch (IOException var5) {
         throw (new InvalidProtocolBufferException(var5)).setUnfinishedMessage(this);
      }
   }

   // $FF: synthetic method
   MapEntry(Metadata var1, CodedInputStream var2, ExtensionRegistryLite var3, Object var4) throws InvalidProtocolBufferException {
      this(var1, var2, var3);
   }

   private MapEntry(Metadata var1, K var2, V var3) {
      this.cachedSerializedSize = -1;
      this.key = var2;
      this.value = var3;
      this.metadata = var1;
   }

   // $FF: synthetic method
   MapEntry(Metadata var1, Object var2, Object var3, Object var4) {
      this(var1, var2, var3);
   }

   private void checkFieldDescriptor(Descriptors.FieldDescriptor var1) {
      if (var1.getContainingType() != this.metadata.descriptor) {
         StringBuilder var2 = new StringBuilder();
         var2.append("Wrong FieldDescriptor \"");
         var2.append(var1.getFullName());
         var2.append("\" used in message \"");
         var2.append(this.metadata.descriptor.getFullName());
         throw new RuntimeException(var2.toString());
      }
   }

   private static <V> boolean isInitialized(Metadata var0, V var1) {
      return var0.valueType.getJavaType() == WireFormat.JavaType.MESSAGE ? ((MessageLite)var1).isInitialized() : true;
   }

   public static <K, V> MapEntry<K, V> newDefaultInstance(Descriptors.Descriptor var0, WireFormat.FieldType var1, K var2, WireFormat.FieldType var3, V var4) {
      return new MapEntry(var0, var1, var2, var3, var4);
   }

   public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
      TreeMap var1 = new TreeMap();
      Iterator var2 = this.metadata.descriptor.getFields().iterator();

      while(var2.hasNext()) {
         Descriptors.FieldDescriptor var3 = (Descriptors.FieldDescriptor)var2.next();
         if (this.hasField(var3)) {
            var1.put(var3, this.getField(var3));
         }
      }

      return Collections.unmodifiableMap(var1);
   }

   public MapEntry<K, V> getDefaultInstanceForType() {
      Metadata var1 = this.metadata;
      return new MapEntry(var1, var1.defaultKey, this.metadata.defaultValue);
   }

   public Descriptors.Descriptor getDescriptorForType() {
      return this.metadata.descriptor;
   }

   public Object getField(Descriptors.FieldDescriptor var1) {
      this.checkFieldDescriptor(var1);
      Object var2;
      if (var1.getNumber() == 1) {
         var2 = this.getKey();
      } else {
         var2 = this.getValue();
      }

      Object var3 = var2;
      if (var1.getType() == Descriptors.FieldDescriptor.Type.ENUM) {
         var3 = var1.getEnumType().findValueByNumberCreatingIfUnknown((Integer)var2);
      }

      return var3;
   }

   public K getKey() {
      return this.key;
   }

   final Metadata<K, V> getMetadata() {
      return this.metadata;
   }

   public Parser<MapEntry<K, V>> getParserForType() {
      return this.metadata.parser;
   }

   public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
      throw new RuntimeException("There is no repeated field in a map entry message.");
   }

   public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
      throw new RuntimeException("There is no repeated field in a map entry message.");
   }

   public int getSerializedSize() {
      if (this.cachedSerializedSize != -1) {
         return this.cachedSerializedSize;
      } else {
         int var1 = MapEntryLite.computeSerializedSize(this.metadata, this.key, this.value);
         this.cachedSerializedSize = var1;
         return var1;
      }
   }

   public UnknownFieldSet getUnknownFields() {
      return UnknownFieldSet.getDefaultInstance();
   }

   public V getValue() {
      return this.value;
   }

   public boolean hasField(Descriptors.FieldDescriptor var1) {
      this.checkFieldDescriptor(var1);
      return true;
   }

   public boolean isInitialized() {
      return isInitialized(this.metadata, this.value);
   }

   public Builder<K, V> newBuilderForType() {
      return new Builder(this.metadata);
   }

   public Builder<K, V> toBuilder() {
      return new Builder(this.metadata, this.key, this.value, true, true);
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      MapEntryLite.writeTo(var1, this.metadata, this.key, this.value);
   }

   public static class Builder<K, V> extends AbstractMessage.Builder<Builder<K, V>> {
      private boolean hasKey;
      private boolean hasValue;
      private K key;
      private final Metadata<K, V> metadata;
      private V value;

      private Builder(Metadata<K, V> var1) {
         this(var1, var1.defaultKey, var1.defaultValue, false, false);
      }

      // $FF: synthetic method
      Builder(Metadata var1, Object var2) {
         this(var1);
      }

      private Builder(Metadata<K, V> var1, K var2, V var3, boolean var4, boolean var5) {
         this.metadata = var1;
         this.key = var2;
         this.value = var3;
         this.hasKey = var4;
         this.hasValue = var5;
      }

      // $FF: synthetic method
      Builder(Metadata var1, Object var2, Object var3, boolean var4, boolean var5, Object var6) {
         this(var1, var2, var3, var4, var5);
      }

      private void checkFieldDescriptor(Descriptors.FieldDescriptor var1) {
         if (var1.getContainingType() != this.metadata.descriptor) {
            StringBuilder var2 = new StringBuilder();
            var2.append("Wrong FieldDescriptor \"");
            var2.append(var1.getFullName());
            var2.append("\" used in message \"");
            var2.append(this.metadata.descriptor.getFullName());
            throw new RuntimeException(var2.toString());
         }
      }

      public Builder<K, V> addRepeatedField(Descriptors.FieldDescriptor var1, Object var2) {
         throw new RuntimeException("There is no repeated field in a map entry message.");
      }

      public MapEntry<K, V> build() {
         MapEntry var1 = this.buildPartial();
         if (var1.isInitialized()) {
            return var1;
         } else {
            throw newUninitializedMessageException(var1);
         }
      }

      public MapEntry<K, V> buildPartial() {
         return new MapEntry(this.metadata, this.key, this.value);
      }

      public Builder<K, V> clearField(Descriptors.FieldDescriptor var1) {
         this.checkFieldDescriptor(var1);
         if (var1.getNumber() == 1) {
            this.clearKey();
         } else {
            this.clearValue();
         }

         return this;
      }

      public Builder<K, V> clearKey() {
         this.key = this.metadata.defaultKey;
         this.hasKey = false;
         return this;
      }

      public Builder<K, V> clearValue() {
         this.value = this.metadata.defaultValue;
         this.hasValue = false;
         return this;
      }

      public Builder<K, V> clone() {
         return new Builder(this.metadata, this.key, this.value, this.hasKey, this.hasValue);
      }

      public Map<Descriptors.FieldDescriptor, Object> getAllFields() {
         TreeMap var3 = new TreeMap();
         Iterator var1 = this.metadata.descriptor.getFields().iterator();

         while(var1.hasNext()) {
            Descriptors.FieldDescriptor var2 = (Descriptors.FieldDescriptor)var1.next();
            if (this.hasField(var2)) {
               var3.put(var2, this.getField(var2));
            }
         }

         return Collections.unmodifiableMap(var3);
      }

      public MapEntry<K, V> getDefaultInstanceForType() {
         Metadata var1 = this.metadata;
         return new MapEntry(var1, var1.defaultKey, this.metadata.defaultValue);
      }

      public Descriptors.Descriptor getDescriptorForType() {
         return this.metadata.descriptor;
      }

      public Object getField(Descriptors.FieldDescriptor var1) {
         this.checkFieldDescriptor(var1);
         Object var2;
         if (var1.getNumber() == 1) {
            var2 = this.getKey();
         } else {
            var2 = this.getValue();
         }

         Object var3 = var2;
         if (var1.getType() == Descriptors.FieldDescriptor.Type.ENUM) {
            var3 = var1.getEnumType().findValueByNumberCreatingIfUnknown((Integer)var2);
         }

         return var3;
      }

      public K getKey() {
         return this.key;
      }

      public Object getRepeatedField(Descriptors.FieldDescriptor var1, int var2) {
         throw new RuntimeException("There is no repeated field in a map entry message.");
      }

      public int getRepeatedFieldCount(Descriptors.FieldDescriptor var1) {
         throw new RuntimeException("There is no repeated field in a map entry message.");
      }

      public UnknownFieldSet getUnknownFields() {
         return UnknownFieldSet.getDefaultInstance();
      }

      public V getValue() {
         return this.value;
      }

      public boolean hasField(Descriptors.FieldDescriptor var1) {
         this.checkFieldDescriptor(var1);
         boolean var2;
         if (var1.getNumber() == 1) {
            var2 = this.hasKey;
         } else {
            var2 = this.hasValue;
         }

         return var2;
      }

      public boolean isInitialized() {
         return MapEntry.isInitialized(this.metadata, this.value);
      }

      public Message.Builder newBuilderForField(Descriptors.FieldDescriptor var1) {
         this.checkFieldDescriptor(var1);
         if (var1.getNumber() == 2 && var1.getJavaType() == Descriptors.FieldDescriptor.JavaType.MESSAGE) {
            return ((Message)this.value).newBuilderForType();
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("\"");
            var2.append(var1.getFullName());
            var2.append("\" is not a message value field.");
            throw new RuntimeException(var2.toString());
         }
      }

      public Builder<K, V> setField(Descriptors.FieldDescriptor var1, Object var2) {
         this.checkFieldDescriptor(var1);
         if (var1.getNumber() == 1) {
            this.setKey(var2);
         } else {
            Object var3;
            if (var1.getType() == Descriptors.FieldDescriptor.Type.ENUM) {
               var3 = ((Descriptors.EnumValueDescriptor)var2).getNumber();
            } else {
               var3 = var2;
               if (var1.getType() == Descriptors.FieldDescriptor.Type.MESSAGE) {
                  var3 = var2;
                  if (var2 != null) {
                     var3 = var2;
                     if (!this.metadata.defaultValue.getClass().isInstance(var2)) {
                        var3 = ((Message)this.metadata.defaultValue).toBuilder().mergeFrom((Message)var2).build();
                     }
                  }
               }
            }

            this.setValue(var3);
         }

         return this;
      }

      public Builder<K, V> setKey(K var1) {
         this.key = var1;
         this.hasKey = true;
         return this;
      }

      public Builder<K, V> setRepeatedField(Descriptors.FieldDescriptor var1, int var2, Object var3) {
         throw new RuntimeException("There is no repeated field in a map entry message.");
      }

      public Builder<K, V> setUnknownFields(UnknownFieldSet var1) {
         return this;
      }

      public Builder<K, V> setValue(V var1) {
         this.value = var1;
         this.hasValue = true;
         return this;
      }
   }

   private static final class Metadata<K, V> extends MapEntryLite.Metadata<K, V> {
      public final Descriptors.Descriptor descriptor;
      public final Parser<MapEntry<K, V>> parser;

      public Metadata(Descriptors.Descriptor var1, MapEntry<K, V> var2, WireFormat.FieldType var3, WireFormat.FieldType var4) {
         super(var3, var2.key, var4, var2.value);
         this.descriptor = var1;
         this.parser = new AbstractParser<MapEntry<K, V>>(this) {
            final Metadata this$0;

            {
               this.this$0 = var1;
            }

            public MapEntry<K, V> parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
               return new MapEntry(this.this$0, var1, var2);
            }
         };
      }
   }
}
