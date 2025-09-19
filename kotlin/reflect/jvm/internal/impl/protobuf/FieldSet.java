package kotlin.reflect.jvm.internal.impl.protobuf;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

final class FieldSet<FieldDescriptorType extends FieldDescriptorLite<FieldDescriptorType>> {
   private static final FieldSet DEFAULT_INSTANCE = new FieldSet(true);
   private final SmallSortedMap<FieldDescriptorType, Object> fields;
   private boolean hasLazyField = false;
   private boolean isImmutable;

   private FieldSet() {
      this.fields = SmallSortedMap.newFieldMap(16);
   }

   private FieldSet(boolean var1) {
      this.fields = SmallSortedMap.newFieldMap(0);
      this.makeImmutable();
   }

   private Object cloneIfMutable(Object var1) {
      if (var1 instanceof byte[]) {
         byte[] var2 = (byte[])var1;
         byte[] var3 = new byte[var2.length];
         System.arraycopy(var2, 0, var3, 0, var2.length);
         return var3;
      } else {
         return var1;
      }
   }

   private static int computeElementSize(WireFormat.FieldType var0, int var1, Object var2) {
      int var3 = CodedOutputStream.computeTagSize(var1);
      var1 = var3;
      if (var0 == WireFormat.FieldType.GROUP) {
         var1 = var3 * 2;
      }

      return var1 + computeElementSizeNoTag(var0, var2);
   }

   private static int computeElementSizeNoTag(WireFormat.FieldType var0, Object var1) {
      switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var0.ordinal()]) {
         case 1:
            return CodedOutputStream.computeDoubleSizeNoTag((Double)var1);
         case 2:
            return CodedOutputStream.computeFloatSizeNoTag((Float)var1);
         case 3:
            return CodedOutputStream.computeInt64SizeNoTag((Long)var1);
         case 4:
            return CodedOutputStream.computeUInt64SizeNoTag((Long)var1);
         case 5:
            return CodedOutputStream.computeInt32SizeNoTag((Integer)var1);
         case 6:
            return CodedOutputStream.computeFixed64SizeNoTag((Long)var1);
         case 7:
            return CodedOutputStream.computeFixed32SizeNoTag((Integer)var1);
         case 8:
            return CodedOutputStream.computeBoolSizeNoTag((Boolean)var1);
         case 9:
            return CodedOutputStream.computeStringSizeNoTag((String)var1);
         case 10:
            if (var1 instanceof ByteString) {
               return CodedOutputStream.computeBytesSizeNoTag((ByteString)var1);
            }

            return CodedOutputStream.computeByteArraySizeNoTag((byte[])var1);
         case 11:
            return CodedOutputStream.computeUInt32SizeNoTag((Integer)var1);
         case 12:
            return CodedOutputStream.computeSFixed32SizeNoTag((Integer)var1);
         case 13:
            return CodedOutputStream.computeSFixed64SizeNoTag((Long)var1);
         case 14:
            return CodedOutputStream.computeSInt32SizeNoTag((Integer)var1);
         case 15:
            return CodedOutputStream.computeSInt64SizeNoTag((Long)var1);
         case 16:
            return CodedOutputStream.computeGroupSizeNoTag((MessageLite)var1);
         case 17:
            if (var1 instanceof LazyField) {
               return CodedOutputStream.computeLazyFieldSizeNoTag((LazyField)var1);
            }

            return CodedOutputStream.computeMessageSizeNoTag((MessageLite)var1);
         case 18:
            if (var1 instanceof Internal.EnumLite) {
               return CodedOutputStream.computeEnumSizeNoTag(((Internal.EnumLite)var1).getNumber());
            }

            return CodedOutputStream.computeEnumSizeNoTag((Integer)var1);
         default:
            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
      }
   }

   public static int computeFieldSize(FieldDescriptorLite<?> var0, Object var1) {
      WireFormat.FieldType var6 = var0.getLiteType();
      int var4 = var0.getNumber();
      if (!var0.isRepeated()) {
         return computeElementSize(var6, var4, var1);
      } else {
         boolean var5 = var0.isPacked();
         byte var3 = 0;
         int var2 = 0;
         Iterator var7;
         if (var5) {
            for(var7 = ((List)var1).iterator(); var7.hasNext(); var2 += computeElementSizeNoTag(var6, var7.next())) {
            }

            return CodedOutputStream.computeTagSize(var4) + var2 + CodedOutputStream.computeRawVarint32Size(var2);
         } else {
            var7 = ((List)var1).iterator();

            for(var2 = var3; var7.hasNext(); var2 += computeElementSize(var6, var4, var7.next())) {
            }

            return var2;
         }
      }
   }

   public static <T extends FieldDescriptorLite<T>> FieldSet<T> emptySet() {
      return DEFAULT_INSTANCE;
   }

   static int getWireFormatForFieldType(WireFormat.FieldType var0, boolean var1) {
      return var1 ? 2 : var0.getWireType();
   }

   private boolean isInitialized(Map.Entry<FieldDescriptorType, Object> var1) {
      FieldDescriptorLite var2 = (FieldDescriptorLite)var1.getKey();
      if (var2.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
         if (var2.isRepeated()) {
            Iterator var3 = ((List)var1.getValue()).iterator();

            while(var3.hasNext()) {
               if (!((MessageLite)var3.next()).isInitialized()) {
                  return false;
               }
            }
         } else {
            Object var4 = var1.getValue();
            if (!(var4 instanceof MessageLite)) {
               if (var4 instanceof LazyField) {
                  return true;
               }

               throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
            }

            if (!((MessageLite)var4).isInitialized()) {
               return false;
            }
         }
      }

      return true;
   }

   private void mergeFromField(Map.Entry<FieldDescriptorType, Object> var1) {
      FieldDescriptorLite var4 = (FieldDescriptorLite)var1.getKey();
      Object var2 = var1.getValue();
      Object var5 = var2;
      if (var2 instanceof LazyField) {
         var5 = ((LazyField)var2).getValue();
      }

      if (var4.isRepeated()) {
         Object var3 = this.getField(var4);
         var2 = var3;
         if (var3 == null) {
            var2 = new ArrayList();
         }

         Iterator var6 = ((List)var5).iterator();

         while(var6.hasNext()) {
            var5 = var6.next();
            ((List)var2).add(this.cloneIfMutable(var5));
         }

         this.fields.put((Comparable)var4, var2);
      } else if (var4.getLiteJavaType() == WireFormat.JavaType.MESSAGE) {
         var2 = this.getField(var4);
         if (var2 == null) {
            this.fields.put((Comparable)var4, this.cloneIfMutable(var5));
         } else {
            MessageLite var7 = var4.internalMergeFrom(((MessageLite)var2).toBuilder(), (MessageLite)var5).build();
            this.fields.put((Comparable)var4, var7);
         }
      } else {
         this.fields.put((Comparable)var4, this.cloneIfMutable(var5));
      }

   }

   public static <T extends FieldDescriptorLite<T>> FieldSet<T> newFieldSet() {
      return new FieldSet();
   }

   public static Object readPrimitiveField(CodedInputStream var0, WireFormat.FieldType var1, boolean var2) throws IOException {
      switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var1.ordinal()]) {
         case 1:
            return var0.readDouble();
         case 2:
            return var0.readFloat();
         case 3:
            return var0.readInt64();
         case 4:
            return var0.readUInt64();
         case 5:
            return var0.readInt32();
         case 6:
            return var0.readFixed64();
         case 7:
            return var0.readFixed32();
         case 8:
            return var0.readBool();
         case 9:
            if (var2) {
               return var0.readStringRequireUtf8();
            }

            return var0.readString();
         case 10:
            return var0.readBytes();
         case 11:
            return var0.readUInt32();
         case 12:
            return var0.readSFixed32();
         case 13:
            return var0.readSFixed64();
         case 14:
            return var0.readSInt32();
         case 15:
            return var0.readSInt64();
         case 16:
            throw new IllegalArgumentException("readPrimitiveField() cannot handle nested groups.");
         case 17:
            throw new IllegalArgumentException("readPrimitiveField() cannot handle embedded messages.");
         case 18:
            throw new IllegalArgumentException("readPrimitiveField() cannot handle enums.");
         default:
            throw new RuntimeException("There is no way to get here, but the compiler thinks otherwise.");
      }
   }

   private static void verifyType(WireFormat.FieldType var0, Object var1) {
      boolean var3;
      label41: {
         Objects.requireNonNull(var1);
         int var2 = null.$SwitchMap$com$google$protobuf$WireFormat$JavaType[var0.getJavaType().ordinal()];
         boolean var4 = true;
         var3 = false;
         switch (var2) {
            case 1:
               var3 = var1 instanceof Integer;
               break label41;
            case 2:
               var3 = var1 instanceof Long;
               break label41;
            case 3:
               var3 = var1 instanceof Float;
               break label41;
            case 4:
               var3 = var1 instanceof Double;
               break label41;
            case 5:
               var3 = var1 instanceof Boolean;
               break label41;
            case 6:
               var3 = var1 instanceof String;
               break label41;
            case 7:
               var3 = var4;
               if (var1 instanceof ByteString) {
                  break label41;
               }

               if (var1 instanceof byte[]) {
                  var3 = var4;
                  break label41;
               }
               break;
            case 8:
               var3 = var4;
               if (var1 instanceof Integer) {
                  break label41;
               }

               if (var1 instanceof Internal.EnumLite) {
                  var3 = var4;
                  break label41;
               }
               break;
            case 9:
               var3 = var4;
               if (!(var1 instanceof MessageLite)) {
                  if (var1 instanceof LazyField) {
                     var3 = var4;
                     break label41;
                  }
                  break;
               }
            default:
               break label41;
         }

         var3 = false;
      }

      if (!var3) {
         throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
      }
   }

   private static void writeElement(CodedOutputStream var0, WireFormat.FieldType var1, int var2, Object var3) throws IOException {
      if (var1 == WireFormat.FieldType.GROUP) {
         var0.writeGroup(var2, (MessageLite)var3);
      } else {
         var0.writeTag(var2, getWireFormatForFieldType(var1, false));
         writeElementNoTag(var0, var1, var3);
      }

   }

   private static void writeElementNoTag(CodedOutputStream var0, WireFormat.FieldType var1, Object var2) throws IOException {
      switch (null.$SwitchMap$com$google$protobuf$WireFormat$FieldType[var1.ordinal()]) {
         case 1:
            var0.writeDoubleNoTag((Double)var2);
            break;
         case 2:
            var0.writeFloatNoTag((Float)var2);
            break;
         case 3:
            var0.writeInt64NoTag((Long)var2);
            break;
         case 4:
            var0.writeUInt64NoTag((Long)var2);
            break;
         case 5:
            var0.writeInt32NoTag((Integer)var2);
            break;
         case 6:
            var0.writeFixed64NoTag((Long)var2);
            break;
         case 7:
            var0.writeFixed32NoTag((Integer)var2);
            break;
         case 8:
            var0.writeBoolNoTag((Boolean)var2);
            break;
         case 9:
            var0.writeStringNoTag((String)var2);
            break;
         case 10:
            if (var2 instanceof ByteString) {
               var0.writeBytesNoTag((ByteString)var2);
            } else {
               var0.writeByteArrayNoTag((byte[])var2);
            }
            break;
         case 11:
            var0.writeUInt32NoTag((Integer)var2);
            break;
         case 12:
            var0.writeSFixed32NoTag((Integer)var2);
            break;
         case 13:
            var0.writeSFixed64NoTag((Long)var2);
            break;
         case 14:
            var0.writeSInt32NoTag((Integer)var2);
            break;
         case 15:
            var0.writeSInt64NoTag((Long)var2);
            break;
         case 16:
            var0.writeGroupNoTag((MessageLite)var2);
            break;
         case 17:
            var0.writeMessageNoTag((MessageLite)var2);
            break;
         case 18:
            if (var2 instanceof Internal.EnumLite) {
               var0.writeEnumNoTag(((Internal.EnumLite)var2).getNumber());
            } else {
               var0.writeEnumNoTag((Integer)var2);
            }
      }

   }

   public static void writeField(FieldDescriptorLite<?> var0, Object var1, CodedOutputStream var2) throws IOException {
      WireFormat.FieldType var4 = var0.getLiteType();
      int var3 = var0.getNumber();
      if (var0.isRepeated()) {
         List var6 = (List)var1;
         Iterator var5;
         if (var0.isPacked()) {
            var2.writeTag(var3, 2);
            var3 = 0;

            for(var5 = var6.iterator(); var5.hasNext(); var3 += computeElementSizeNoTag(var4, var5.next())) {
            }

            var2.writeRawVarint32(var3);
            var5 = var6.iterator();

            while(var5.hasNext()) {
               writeElementNoTag(var2, var4, var5.next());
            }
         } else {
            var5 = var6.iterator();

            while(var5.hasNext()) {
               writeElement(var2, var4, var3, var5.next());
            }
         }
      } else if (var1 instanceof LazyField) {
         writeElement(var2, var4, var3, ((LazyField)var1).getValue());
      } else {
         writeElement(var2, var4, var3, var1);
      }

   }

   public void addRepeatedField(FieldDescriptorType var1, Object var2) {
      if (var1.isRepeated()) {
         verifyType(var1.getLiteType(), var2);
         Object var3 = this.getField(var1);
         Object var4;
         if (var3 == null) {
            ArrayList var5 = new ArrayList();
            this.fields.put((Comparable)var1, var5);
            var4 = var5;
         } else {
            var4 = (List)var3;
         }

         ((List)var4).add(var2);
      } else {
         throw new IllegalArgumentException("addRepeatedField() can only be called on repeated fields.");
      }
   }

   public FieldSet<FieldDescriptorType> clone() {
      FieldSet var2 = newFieldSet();

      for(int var1 = 0; var1 < this.fields.getNumArrayEntries(); ++var1) {
         Map.Entry var3 = this.fields.getArrayEntryAt(var1);
         var2.setField((FieldDescriptorLite)var3.getKey(), var3.getValue());
      }

      Iterator var5 = this.fields.getOverflowEntries().iterator();

      while(var5.hasNext()) {
         Map.Entry var4 = (Map.Entry)var5.next();
         var2.setField((FieldDescriptorLite)var4.getKey(), var4.getValue());
      }

      var2.hasLazyField = this.hasLazyField;
      return var2;
   }

   public Object getField(FieldDescriptorType var1) {
      Object var2 = this.fields.get(var1);
      Object var3 = var2;
      if (var2 instanceof LazyField) {
         var3 = ((LazyField)var2).getValue();
      }

      return var3;
   }

   public Object getRepeatedField(FieldDescriptorType var1, int var2) {
      if (var1.isRepeated()) {
         Object var3 = this.getField(var1);
         if (var3 != null) {
            return ((List)var3).get(var2);
         } else {
            throw new IndexOutOfBoundsException();
         }
      } else {
         throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
      }
   }

   public int getRepeatedFieldCount(FieldDescriptorType var1) {
      if (var1.isRepeated()) {
         Object var2 = this.getField(var1);
         return var2 == null ? 0 : ((List)var2).size();
      } else {
         throw new IllegalArgumentException("getRepeatedField() can only be called on repeated fields.");
      }
   }

   public int getSerializedSize() {
      int var2 = 0;

      int var1;
      for(var1 = 0; var2 < this.fields.getNumArrayEntries(); ++var2) {
         Map.Entry var3 = this.fields.getArrayEntryAt(var2);
         var1 += computeFieldSize((FieldDescriptorLite)var3.getKey(), var3.getValue());
      }

      Map.Entry var4;
      for(Iterator var5 = this.fields.getOverflowEntries().iterator(); var5.hasNext(); var1 += computeFieldSize((FieldDescriptorLite)var4.getKey(), var4.getValue())) {
         var4 = (Map.Entry)var5.next();
      }

      return var1;
   }

   public boolean hasField(FieldDescriptorType var1) {
      if (!var1.isRepeated()) {
         boolean var2;
         if (this.fields.get(var1) != null) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      } else {
         throw new IllegalArgumentException("hasField() can only be called on non-repeated fields.");
      }
   }

   public boolean isInitialized() {
      for(int var1 = 0; var1 < this.fields.getNumArrayEntries(); ++var1) {
         if (!this.isInitialized(this.fields.getArrayEntryAt(var1))) {
            return false;
         }
      }

      Iterator var2 = this.fields.getOverflowEntries().iterator();

      do {
         if (!var2.hasNext()) {
            return true;
         }
      } while(this.isInitialized((Map.Entry)var2.next()));

      return false;
   }

   public Iterator<Map.Entry<FieldDescriptorType, Object>> iterator() {
      return (Iterator)(this.hasLazyField ? new LazyField.LazyIterator(this.fields.entrySet().iterator()) : this.fields.entrySet().iterator());
   }

   public void makeImmutable() {
      if (!this.isImmutable) {
         this.fields.makeImmutable();
         this.isImmutable = true;
      }
   }

   public void mergeFrom(FieldSet<FieldDescriptorType> var1) {
      for(int var2 = 0; var2 < var1.fields.getNumArrayEntries(); ++var2) {
         this.mergeFromField(var1.fields.getArrayEntryAt(var2));
      }

      Iterator var3 = var1.fields.getOverflowEntries().iterator();

      while(var3.hasNext()) {
         this.mergeFromField((Map.Entry)var3.next());
      }

   }

   public void setField(FieldDescriptorType var1, Object var2) {
      if (var1.isRepeated()) {
         if (!(var2 instanceof List)) {
            throw new IllegalArgumentException("Wrong object type used with protocol message reflection.");
         }

         ArrayList var3 = new ArrayList();
         var3.addAll((List)var2);
         Iterator var4 = var3.iterator();

         while(var4.hasNext()) {
            var2 = var4.next();
            verifyType(var1.getLiteType(), var2);
         }

         var2 = var3;
      } else {
         verifyType(var1.getLiteType(), var2);
      }

      if (var2 instanceof LazyField) {
         this.hasLazyField = true;
      }

      this.fields.put((Comparable)var1, var2);
   }

   public interface FieldDescriptorLite<T extends FieldDescriptorLite<T>> extends Comparable<T> {
      WireFormat.JavaType getLiteJavaType();

      WireFormat.FieldType getLiteType();

      int getNumber();

      MessageLite.Builder internalMergeFrom(MessageLite.Builder var1, MessageLite var2);

      boolean isPacked();

      boolean isRepeated();
   }
}
