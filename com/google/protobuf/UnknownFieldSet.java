package com.google.protobuf;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.Map;
import java.util.TreeMap;

public final class UnknownFieldSet implements MessageLite {
   private static final Parser PARSER = new Parser();
   private static final UnknownFieldSet defaultInstance = new UnknownFieldSet(Collections.emptyMap(), Collections.emptyMap());
   private final Map<Integer, Field> fields;
   private final Map<Integer, Field> fieldsDescending;

   private UnknownFieldSet() {
      this.fields = null;
      this.fieldsDescending = null;
   }

   UnknownFieldSet(Map<Integer, Field> var1, Map<Integer, Field> var2) {
      this.fields = var1;
      this.fieldsDescending = var2;
   }

   public static UnknownFieldSet getDefaultInstance() {
      return defaultInstance;
   }

   public static Builder newBuilder() {
      return UnknownFieldSet.Builder.create();
   }

   public static Builder newBuilder(UnknownFieldSet var0) {
      return newBuilder().mergeFrom(var0);
   }

   public static UnknownFieldSet parseFrom(ByteString var0) throws InvalidProtocolBufferException {
      return newBuilder().mergeFrom(var0).build();
   }

   public static UnknownFieldSet parseFrom(CodedInputStream var0) throws IOException {
      return newBuilder().mergeFrom(var0).build();
   }

   public static UnknownFieldSet parseFrom(InputStream var0) throws IOException {
      return newBuilder().mergeFrom(var0).build();
   }

   public static UnknownFieldSet parseFrom(byte[] var0) throws InvalidProtocolBufferException {
      return newBuilder().mergeFrom(var0).build();
   }

   public Map<Integer, Field> asMap() {
      return this.fields;
   }

   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else {
         if (!(var1 instanceof UnknownFieldSet) || !this.fields.equals(((UnknownFieldSet)var1).fields)) {
            var2 = false;
         }

         return var2;
      }
   }

   public UnknownFieldSet getDefaultInstanceForType() {
      return defaultInstance;
   }

   public Field getField(int var1) {
      Field var3 = (Field)this.fields.get(var1);
      Field var2 = var3;
      if (var3 == null) {
         var2 = UnknownFieldSet.Field.getDefaultInstance();
      }

      return var2;
   }

   public final Parser getParserForType() {
      return PARSER;
   }

   public int getSerializedSize() {
      Iterator var3 = this.fields.entrySet().iterator();

      int var1;
      Map.Entry var2;
      for(var1 = 0; var3.hasNext(); var1 += ((Field)var2.getValue()).getSerializedSize((Integer)var2.getKey())) {
         var2 = (Map.Entry)var3.next();
      }

      return var1;
   }

   public int getSerializedSizeAsMessageSet() {
      Iterator var3 = this.fields.entrySet().iterator();

      int var1;
      Map.Entry var2;
      for(var1 = 0; var3.hasNext(); var1 += ((Field)var2.getValue()).getSerializedSizeAsMessageSetExtension((Integer)var2.getKey())) {
         var2 = (Map.Entry)var3.next();
      }

      return var1;
   }

   public boolean hasField(int var1) {
      return this.fields.containsKey(var1);
   }

   public int hashCode() {
      return this.fields.hashCode();
   }

   public boolean isInitialized() {
      return true;
   }

   public Builder newBuilderForType() {
      return newBuilder();
   }

   public Builder toBuilder() {
      return newBuilder().mergeFrom(this);
   }

   public byte[] toByteArray() {
      try {
         byte[] var1 = new byte[this.getSerializedSize()];
         CodedOutputStream var2 = CodedOutputStream.newInstance(var1);
         this.writeTo(var2);
         var2.checkNoSpaceLeft();
         return var1;
      } catch (IOException var3) {
         throw new RuntimeException("Serializing to a byte array threw an IOException (should never happen).", var3);
      }
   }

   public ByteString toByteString() {
      try {
         ByteString.CodedBuilder var1 = ByteString.newCodedBuilder(this.getSerializedSize());
         this.writeTo(var1.getCodedOutput());
         ByteString var3 = var1.build();
         return var3;
      } catch (IOException var2) {
         throw new RuntimeException("Serializing to a ByteString threw an IOException (should never happen).", var2);
      }
   }

   public String toString() {
      return TextFormat.printer().printToString(this);
   }

   public void writeAsMessageSetTo(CodedOutputStream var1) throws IOException {
      Iterator var3 = this.fields.entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var2 = (Map.Entry)var3.next();
         ((Field)var2.getValue()).writeAsMessageSetExtensionTo((Integer)var2.getKey(), var1);
      }

   }

   void writeAsMessageSetTo(Writer var1) throws IOException {
      if (var1.fieldOrder() == Writer.FieldOrder.DESCENDING) {
         Iterator var2 = this.fieldsDescending.entrySet().iterator();

         while(var2.hasNext()) {
            Map.Entry var3 = (Map.Entry)var2.next();
            ((Field)var3.getValue()).writeAsMessageSetExtensionTo((Integer)var3.getKey(), var1);
         }
      } else {
         Iterator var5 = this.fields.entrySet().iterator();

         while(var5.hasNext()) {
            Map.Entry var4 = (Map.Entry)var5.next();
            ((Field)var4.getValue()).writeAsMessageSetExtensionTo((Integer)var4.getKey(), var1);
         }
      }

   }

   public void writeDelimitedTo(OutputStream var1) throws IOException {
      CodedOutputStream var2 = CodedOutputStream.newInstance(var1);
      var2.writeRawVarint32(this.getSerializedSize());
      this.writeTo(var2);
      var2.flush();
   }

   public void writeTo(CodedOutputStream var1) throws IOException {
      Iterator var2 = this.fields.entrySet().iterator();

      while(var2.hasNext()) {
         Map.Entry var3 = (Map.Entry)var2.next();
         ((Field)var3.getValue()).writeTo((Integer)var3.getKey(), var1);
      }

   }

   void writeTo(Writer var1) throws IOException {
      if (var1.fieldOrder() == Writer.FieldOrder.DESCENDING) {
         Iterator var3 = this.fieldsDescending.entrySet().iterator();

         while(var3.hasNext()) {
            Map.Entry var2 = (Map.Entry)var3.next();
            ((Field)var2.getValue()).writeTo((Integer)var2.getKey(), var1);
         }
      } else {
         Iterator var4 = this.fields.entrySet().iterator();

         while(var4.hasNext()) {
            Map.Entry var5 = (Map.Entry)var4.next();
            ((Field)var5.getValue()).writeTo((Integer)var5.getKey(), var1);
         }
      }

   }

   public void writeTo(OutputStream var1) throws IOException {
      CodedOutputStream var2 = CodedOutputStream.newInstance(var1);
      this.writeTo(var2);
      var2.flush();
   }

   public static final class Builder implements MessageLite.Builder {
      private Map<Integer, Field> fields;
      private Field.Builder lastField;
      private int lastFieldNumber;

      private Builder() {
      }

      private static Builder create() {
         Builder var0 = new Builder();
         var0.reinitialize();
         return var0;
      }

      private Field.Builder getFieldBuilder(int var1) {
         Field.Builder var3 = this.lastField;
         if (var3 != null) {
            int var2 = this.lastFieldNumber;
            if (var1 == var2) {
               return var3;
            }

            this.addField(var2, var3.build());
         }

         if (var1 == 0) {
            return null;
         } else {
            Field var4 = (Field)this.fields.get(var1);
            this.lastFieldNumber = var1;
            var3 = UnknownFieldSet.Field.newBuilder();
            this.lastField = var3;
            if (var4 != null) {
               var3.mergeFrom(var4);
            }

            return this.lastField;
         }
      }

      private void reinitialize() {
         this.fields = Collections.emptyMap();
         this.lastFieldNumber = 0;
         this.lastField = null;
      }

      public Builder addField(int var1, Field var2) {
         if (var1 != 0) {
            if (this.lastField != null && this.lastFieldNumber == var1) {
               this.lastField = null;
               this.lastFieldNumber = 0;
            }

            if (this.fields.isEmpty()) {
               this.fields = new TreeMap();
            }

            this.fields.put(var1, var2);
            return this;
         } else {
            throw new IllegalArgumentException("Zero is not a valid field number.");
         }
      }

      public Map<Integer, Field> asMap() {
         this.getFieldBuilder(0);
         return Collections.unmodifiableMap(this.fields);
      }

      public UnknownFieldSet build() {
         this.getFieldBuilder(0);
         UnknownFieldSet var1;
         if (this.fields.isEmpty()) {
            var1 = UnknownFieldSet.getDefaultInstance();
         } else {
            Map var2 = Collections.unmodifiableMap(((TreeMap)this.fields).descendingMap());
            var1 = new UnknownFieldSet(Collections.unmodifiableMap(this.fields), var2);
         }

         this.fields = null;
         return var1;
      }

      public UnknownFieldSet buildPartial() {
         return this.build();
      }

      public Builder clear() {
         this.reinitialize();
         return this;
      }

      public Builder clearField(int var1) {
         if (var1 != 0) {
            if (this.lastField != null && this.lastFieldNumber == var1) {
               this.lastField = null;
               this.lastFieldNumber = 0;
            }

            if (this.fields.containsKey(var1)) {
               this.fields.remove(var1);
            }

            return this;
         } else {
            throw new IllegalArgumentException("Zero is not a valid field number.");
         }
      }

      public Builder clone() {
         this.getFieldBuilder(0);
         Map var1 = Collections.unmodifiableMap(((TreeMap)this.fields).descendingMap());
         return UnknownFieldSet.newBuilder().mergeFrom(new UnknownFieldSet(this.fields, var1));
      }

      public UnknownFieldSet getDefaultInstanceForType() {
         return UnknownFieldSet.getDefaultInstance();
      }

      public boolean hasField(int var1) {
         if (var1 == 0) {
            throw new IllegalArgumentException("Zero is not a valid field number.");
         } else {
            boolean var2;
            if (var1 != this.lastFieldNumber && !this.fields.containsKey(var1)) {
               var2 = false;
            } else {
               var2 = true;
            }

            return var2;
         }
      }

      public boolean isInitialized() {
         return true;
      }

      public boolean mergeDelimitedFrom(InputStream var1) throws IOException {
         int var2 = var1.read();
         if (var2 == -1) {
            return false;
         } else {
            this.mergeFrom((InputStream)(new AbstractMessageLite.LimitedInputStream(var1, CodedInputStream.readRawVarint32(var2, var1))));
            return true;
         }
      }

      public boolean mergeDelimitedFrom(InputStream var1, ExtensionRegistryLite var2) throws IOException {
         return this.mergeDelimitedFrom(var1);
      }

      public Builder mergeField(int var1, Field var2) {
         if (var1 != 0) {
            if (this.hasField(var1)) {
               this.getFieldBuilder(var1).mergeFrom(var2);
            } else {
               this.addField(var1, var2);
            }

            return this;
         } else {
            throw new IllegalArgumentException("Zero is not a valid field number.");
         }
      }

      public boolean mergeFieldFrom(int var1, CodedInputStream var2) throws IOException {
         int var3 = WireFormat.getTagFieldNumber(var1);
         var1 = WireFormat.getTagWireType(var1);
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 2) {
                  if (var1 != 3) {
                     if (var1 != 4) {
                        if (var1 == 5) {
                           this.getFieldBuilder(var3).addFixed32(var2.readFixed32());
                           return true;
                        } else {
                           throw InvalidProtocolBufferException.invalidWireType();
                        }
                     } else {
                        return false;
                     }
                  } else {
                     Builder var4 = UnknownFieldSet.newBuilder();
                     var2.readGroup(var3, (MessageLite.Builder)var4, ExtensionRegistry.getEmptyRegistry());
                     this.getFieldBuilder(var3).addGroup(var4.build());
                     return true;
                  }
               } else {
                  this.getFieldBuilder(var3).addLengthDelimited(var2.readBytes());
                  return true;
               }
            } else {
               this.getFieldBuilder(var3).addFixed64(var2.readFixed64());
               return true;
            }
         } else {
            this.getFieldBuilder(var3).addVarint(var2.readInt64());
            return true;
         }
      }

      public Builder mergeFrom(ByteString var1) throws InvalidProtocolBufferException {
         try {
            CodedInputStream var4 = var1.newCodedInput();
            this.mergeFrom(var4);
            var4.checkLastTagWas(0);
            return this;
         } catch (InvalidProtocolBufferException var2) {
            throw var2;
         } catch (IOException var3) {
            throw new RuntimeException("Reading from a ByteString threw an IOException (should never happen).", var3);
         }
      }

      public Builder mergeFrom(ByteString var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return this.mergeFrom(var1);
      }

      public Builder mergeFrom(CodedInputStream var1) throws IOException {
         int var2;
         do {
            var2 = var1.readTag();
         } while(var2 != 0 && this.mergeFieldFrom(var2, var1));

         return this;
      }

      public Builder mergeFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws IOException {
         return this.mergeFrom(var1);
      }

      public Builder mergeFrom(MessageLite var1) {
         if (var1 instanceof UnknownFieldSet) {
            return this.mergeFrom((UnknownFieldSet)var1);
         } else {
            throw new IllegalArgumentException("mergeFrom(MessageLite) can only merge messages of the same type.");
         }
      }

      public Builder mergeFrom(UnknownFieldSet var1) {
         if (var1 != UnknownFieldSet.getDefaultInstance()) {
            Iterator var3 = var1.fields.entrySet().iterator();

            while(var3.hasNext()) {
               Map.Entry var2 = (Map.Entry)var3.next();
               this.mergeField((Integer)var2.getKey(), (Field)var2.getValue());
            }
         }

         return this;
      }

      public Builder mergeFrom(InputStream var1) throws IOException {
         CodedInputStream var2 = CodedInputStream.newInstance(var1);
         this.mergeFrom(var2);
         var2.checkLastTagWas(0);
         return this;
      }

      public Builder mergeFrom(InputStream var1, ExtensionRegistryLite var2) throws IOException {
         return this.mergeFrom(var1);
      }

      public Builder mergeFrom(byte[] var1) throws InvalidProtocolBufferException {
         try {
            CodedInputStream var4 = CodedInputStream.newInstance(var1);
            this.mergeFrom(var4);
            var4.checkLastTagWas(0);
            return this;
         } catch (InvalidProtocolBufferException var2) {
            throw var2;
         } catch (IOException var3) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", var3);
         }
      }

      public Builder mergeFrom(byte[] var1, int var2, int var3) throws InvalidProtocolBufferException {
         try {
            CodedInputStream var6 = CodedInputStream.newInstance(var1, var2, var3);
            this.mergeFrom(var6);
            var6.checkLastTagWas(0);
            return this;
         } catch (InvalidProtocolBufferException var4) {
            throw var4;
         } catch (IOException var5) {
            throw new RuntimeException("Reading from a byte array threw an IOException (should never happen).", var5);
         }
      }

      public Builder mergeFrom(byte[] var1, int var2, int var3, ExtensionRegistryLite var4) throws InvalidProtocolBufferException {
         return this.mergeFrom(var1, var2, var3);
      }

      public Builder mergeFrom(byte[] var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         return this.mergeFrom(var1);
      }

      public Builder mergeLengthDelimitedField(int var1, ByteString var2) {
         if (var1 != 0) {
            this.getFieldBuilder(var1).addLengthDelimited(var2);
            return this;
         } else {
            throw new IllegalArgumentException("Zero is not a valid field number.");
         }
      }

      public Builder mergeVarintField(int var1, int var2) {
         if (var1 != 0) {
            this.getFieldBuilder(var1).addVarint((long)var2);
            return this;
         } else {
            throw new IllegalArgumentException("Zero is not a valid field number.");
         }
      }
   }

   public static final class Field {
      private static final Field fieldDefaultInstance = newBuilder().build();
      private List<Integer> fixed32;
      private List<Long> fixed64;
      private List<UnknownFieldSet> group;
      private List<ByteString> lengthDelimited;
      private List<Long> varint;

      private Field() {
      }

      // $FF: synthetic method
      Field(Object var1) {
         this();
      }

      public static Field getDefaultInstance() {
         return fieldDefaultInstance;
      }

      private Object[] getIdentityArray() {
         return new Object[]{this.varint, this.fixed32, this.fixed64, this.lengthDelimited, this.group};
      }

      public static Builder newBuilder() {
         return UnknownFieldSet.Field.Builder.create();
      }

      public static Builder newBuilder(Field var0) {
         return newBuilder().mergeFrom(var0);
      }

      private void writeAsMessageSetExtensionTo(int var1, Writer var2) throws IOException {
         if (var2.fieldOrder() == Writer.FieldOrder.DESCENDING) {
            List var3 = this.lengthDelimited;
            ListIterator var4 = var3.listIterator(var3.size());

            while(var4.hasPrevious()) {
               var2.writeMessageSetItem(var1, var4.previous());
            }
         } else {
            Iterator var5 = this.lengthDelimited.iterator();

            while(var5.hasNext()) {
               var2.writeMessageSetItem(var1, (ByteString)var5.next());
            }
         }

      }

      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else {
            return !(var1 instanceof Field) ? false : Arrays.equals(this.getIdentityArray(), ((Field)var1).getIdentityArray());
         }
      }

      public List<Integer> getFixed32List() {
         return this.fixed32;
      }

      public List<Long> getFixed64List() {
         return this.fixed64;
      }

      public List<UnknownFieldSet> getGroupList() {
         return this.group;
      }

      public List<ByteString> getLengthDelimitedList() {
         return this.lengthDelimited;
      }

      public int getSerializedSize(int var1) {
         Iterator var3 = this.varint.iterator();

         int var2;
         for(var2 = 0; var3.hasNext(); var2 += CodedOutputStream.computeUInt64Size(var1, (Long)var3.next())) {
         }

         for(var3 = this.fixed32.iterator(); var3.hasNext(); var2 += CodedOutputStream.computeFixed32Size(var1, (Integer)var3.next())) {
         }

         for(var3 = this.fixed64.iterator(); var3.hasNext(); var2 += CodedOutputStream.computeFixed64Size(var1, (Long)var3.next())) {
         }

         for(var3 = this.lengthDelimited.iterator(); var3.hasNext(); var2 += CodedOutputStream.computeBytesSize(var1, (ByteString)var3.next())) {
         }

         for(var3 = this.group.iterator(); var3.hasNext(); var2 += CodedOutputStream.computeGroupSize(var1, (UnknownFieldSet)var3.next())) {
         }

         return var2;
      }

      public int getSerializedSizeAsMessageSetExtension(int var1) {
         Iterator var3 = this.lengthDelimited.iterator();

         int var2;
         for(var2 = 0; var3.hasNext(); var2 += CodedOutputStream.computeRawMessageSetExtensionSize(var1, (ByteString)var3.next())) {
         }

         return var2;
      }

      public List<Long> getVarintList() {
         return this.varint;
      }

      public int hashCode() {
         return Arrays.hashCode(this.getIdentityArray());
      }

      public ByteString toByteString(int var1) {
         try {
            ByteString.CodedBuilder var2 = ByteString.newCodedBuilder(this.getSerializedSize(var1));
            this.writeTo(var1, var2.getCodedOutput());
            ByteString var4 = var2.build();
            return var4;
         } catch (IOException var3) {
            throw new RuntimeException("Serializing to a ByteString should never fail with an IOException", var3);
         }
      }

      public void writeAsMessageSetExtensionTo(int var1, CodedOutputStream var2) throws IOException {
         Iterator var3 = this.lengthDelimited.iterator();

         while(var3.hasNext()) {
            var2.writeRawMessageSetExtension(var1, (ByteString)var3.next());
         }

      }

      public void writeTo(int var1, CodedOutputStream var2) throws IOException {
         Iterator var3 = this.varint.iterator();

         while(var3.hasNext()) {
            var2.writeUInt64(var1, (Long)var3.next());
         }

         var3 = this.fixed32.iterator();

         while(var3.hasNext()) {
            var2.writeFixed32(var1, (Integer)var3.next());
         }

         var3 = this.fixed64.iterator();

         while(var3.hasNext()) {
            var2.writeFixed64(var1, (Long)var3.next());
         }

         var3 = this.lengthDelimited.iterator();

         while(var3.hasNext()) {
            var2.writeBytes(var1, (ByteString)var3.next());
         }

         var3 = this.group.iterator();

         while(var3.hasNext()) {
            var2.writeGroup(var1, (UnknownFieldSet)var3.next());
         }

      }

      void writeTo(int var1, Writer var2) throws IOException {
         List var4 = this.varint;
         int var3 = 0;
         var2.writeInt64List(var1, var4, false);
         var2.writeFixed32List(var1, this.fixed32, false);
         var2.writeFixed64List(var1, this.fixed64, false);
         var2.writeBytesList(var1, this.lengthDelimited);
         if (var2.fieldOrder() == Writer.FieldOrder.ASCENDING) {
            while(var3 < this.group.size()) {
               var2.writeStartGroup(var1);
               ((UnknownFieldSet)this.group.get(var3)).writeTo(var2);
               var2.writeEndGroup(var1);
               ++var3;
            }
         } else {
            for(var3 = this.group.size() - 1; var3 >= 0; --var3) {
               var2.writeEndGroup(var1);
               ((UnknownFieldSet)this.group.get(var3)).writeTo(var2);
               var2.writeStartGroup(var1);
            }
         }

      }

      public static final class Builder {
         private Field result;

         private Builder() {
         }

         private static Builder create() {
            Builder var0 = new Builder();
            var0.result = new Field();
            return var0;
         }

         public Builder addFixed32(int var1) {
            if (this.result.fixed32 == null) {
               this.result.fixed32 = new ArrayList();
            }

            this.result.fixed32.add(var1);
            return this;
         }

         public Builder addFixed64(long var1) {
            if (this.result.fixed64 == null) {
               this.result.fixed64 = new ArrayList();
            }

            this.result.fixed64.add(var1);
            return this;
         }

         public Builder addGroup(UnknownFieldSet var1) {
            if (this.result.group == null) {
               this.result.group = new ArrayList();
            }

            this.result.group.add(var1);
            return this;
         }

         public Builder addLengthDelimited(ByteString var1) {
            if (this.result.lengthDelimited == null) {
               this.result.lengthDelimited = new ArrayList();
            }

            this.result.lengthDelimited.add(var1);
            return this;
         }

         public Builder addVarint(long var1) {
            if (this.result.varint == null) {
               this.result.varint = new ArrayList();
            }

            this.result.varint.add(var1);
            return this;
         }

         public Field build() {
            Field var1;
            if (this.result.varint == null) {
               this.result.varint = Collections.emptyList();
            } else {
               var1 = this.result;
               var1.varint = Collections.unmodifiableList(var1.varint);
            }

            if (this.result.fixed32 == null) {
               this.result.fixed32 = Collections.emptyList();
            } else {
               var1 = this.result;
               var1.fixed32 = Collections.unmodifiableList(var1.fixed32);
            }

            if (this.result.fixed64 == null) {
               this.result.fixed64 = Collections.emptyList();
            } else {
               var1 = this.result;
               var1.fixed64 = Collections.unmodifiableList(var1.fixed64);
            }

            if (this.result.lengthDelimited == null) {
               this.result.lengthDelimited = Collections.emptyList();
            } else {
               var1 = this.result;
               var1.lengthDelimited = Collections.unmodifiableList(var1.lengthDelimited);
            }

            if (this.result.group == null) {
               this.result.group = Collections.emptyList();
            } else {
               var1 = this.result;
               var1.group = Collections.unmodifiableList(var1.group);
            }

            var1 = this.result;
            this.result = null;
            return var1;
         }

         public Builder clear() {
            this.result = new Field();
            return this;
         }

         public Builder mergeFrom(Field var1) {
            if (!var1.varint.isEmpty()) {
               if (this.result.varint == null) {
                  this.result.varint = new ArrayList();
               }

               this.result.varint.addAll(var1.varint);
            }

            if (!var1.fixed32.isEmpty()) {
               if (this.result.fixed32 == null) {
                  this.result.fixed32 = new ArrayList();
               }

               this.result.fixed32.addAll(var1.fixed32);
            }

            if (!var1.fixed64.isEmpty()) {
               if (this.result.fixed64 == null) {
                  this.result.fixed64 = new ArrayList();
               }

               this.result.fixed64.addAll(var1.fixed64);
            }

            if (!var1.lengthDelimited.isEmpty()) {
               if (this.result.lengthDelimited == null) {
                  this.result.lengthDelimited = new ArrayList();
               }

               this.result.lengthDelimited.addAll(var1.lengthDelimited);
            }

            if (!var1.group.isEmpty()) {
               if (this.result.group == null) {
                  this.result.group = new ArrayList();
               }

               this.result.group.addAll(var1.group);
            }

            return this;
         }
      }
   }

   public static final class Parser extends AbstractParser<UnknownFieldSet> {
      public UnknownFieldSet parsePartialFrom(CodedInputStream var1, ExtensionRegistryLite var2) throws InvalidProtocolBufferException {
         Builder var5 = UnknownFieldSet.newBuilder();

         try {
            var5.mergeFrom(var1);
         } catch (InvalidProtocolBufferException var3) {
            throw var3.setUnfinishedMessage(var5.buildPartial());
         } catch (IOException var4) {
            throw (new InvalidProtocolBufferException(var4)).setUnfinishedMessage(var5.buildPartial());
         }

         return var5.buildPartial();
      }
   }
}
