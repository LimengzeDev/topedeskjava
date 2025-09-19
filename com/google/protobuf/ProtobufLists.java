package com.google.protobuf;

final class ProtobufLists {
   private ProtobufLists() {
   }

   public static Internal.BooleanList emptyBooleanList() {
      return BooleanArrayList.emptyList();
   }

   public static Internal.DoubleList emptyDoubleList() {
      return DoubleArrayList.emptyList();
   }

   public static Internal.FloatList emptyFloatList() {
      return FloatArrayList.emptyList();
   }

   public static Internal.IntList emptyIntList() {
      return IntArrayList.emptyList();
   }

   public static Internal.LongList emptyLongList() {
      return LongArrayList.emptyList();
   }

   public static <E> Internal.ProtobufList<E> emptyProtobufList() {
      return ProtobufArrayList.emptyList();
   }

   public static <E> Internal.ProtobufList<E> mutableCopy(Internal.ProtobufList<E> var0) {
      int var1 = var0.size();
      if (var1 == 0) {
         var1 = 10;
      } else {
         var1 *= 2;
      }

      return var0.mutableCopyWithCapacity(var1);
   }

   public static Internal.BooleanList newBooleanList() {
      return new BooleanArrayList();
   }

   public static Internal.DoubleList newDoubleList() {
      return new DoubleArrayList();
   }

   public static Internal.FloatList newFloatList() {
      return new FloatArrayList();
   }

   public static Internal.IntList newIntList() {
      return new IntArrayList();
   }

   public static Internal.LongList newLongList() {
      return new LongArrayList();
   }
}
