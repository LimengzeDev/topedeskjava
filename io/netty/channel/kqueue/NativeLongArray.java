package io.netty.channel.kqueue;

import io.netty.channel.unix.Limits;
import io.netty.util.internal.PlatformDependent;

final class NativeLongArray {
   private int capacity;
   private long memoryAddress;
   private int size;

   NativeLongArray(int var1) {
      if (var1 >= 1) {
         this.memoryAddress = PlatformDependent.allocateMemory((long)(Limits.SIZEOF_JLONG * var1));
         this.capacity = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("capacity must be >= 1 but was ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private void checkSize() {
      if (this.size == this.capacity) {
         this.realloc();
      }

   }

   private long memoryOffset(int var1) {
      return this.memoryAddress + (long)(var1 * Limits.SIZEOF_JLONG);
   }

   private void realloc() {
      int var1 = this.capacity;
      if (var1 <= 65536) {
         var1 <<= 1;
      } else {
         var1 = var1 + var1 >> 1;
      }

      long var2 = PlatformDependent.reallocateMemory(this.memoryAddress, (long)(Limits.SIZEOF_JLONG * var1));
      if (var2 != 0L) {
         this.memoryAddress = var2;
         this.capacity = var1;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("unable to allocate ");
         var4.append(var1);
         var4.append(" new bytes! Existing capacity is: ");
         var4.append(this.capacity);
         throw new OutOfMemoryError(var4.toString());
      }
   }

   void add(long var1) {
      this.checkSize();
      int var3 = this.size++;
      PlatformDependent.putLong(this.memoryOffset(var3), var1);
   }

   void clear() {
      this.size = 0;
   }

   void free() {
      PlatformDependent.freeMemory(this.memoryAddress);
      this.memoryAddress = 0L;
   }

   boolean isEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   long memoryAddress() {
      return this.memoryAddress;
   }

   long memoryAddressEnd() {
      return this.memoryOffset(this.size);
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("memoryAddress: ");
      var1.append(this.memoryAddress);
      var1.append(" capacity: ");
      var1.append(this.capacity);
      var1.append(" size: ");
      var1.append(this.size);
      return var1.toString();
   }
}
