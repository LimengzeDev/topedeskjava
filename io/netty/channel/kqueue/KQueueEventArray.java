package io.netty.channel.kqueue;

import io.netty.util.internal.PlatformDependent;

final class KQueueEventArray {
   private static final int KQUEUE_DATA_OFFSET = Native.offsetofKeventData();
   private static final int KQUEUE_EVENT_SIZE = Native.sizeofKEvent();
   private static final int KQUEUE_FFLAGS_OFFSET = Native.offsetofKEventFFlags();
   private static final int KQUEUE_FILTER_OFFSET = Native.offsetofKEventFilter();
   private static final int KQUEUE_FLAGS_OFFSET = Native.offsetofKEventFlags();
   private static final int KQUEUE_IDENT_OFFSET = Native.offsetofKEventIdent();
   private int capacity;
   private long memoryAddress;
   private int size;

   KQueueEventArray(int var1) {
      if (var1 >= 1) {
         this.memoryAddress = PlatformDependent.allocateMemory((long)(KQUEUE_EVENT_SIZE * var1));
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
         this.realloc(true);
      }

   }

   static native void deleteGlobalRefs(long var0, long var2);

   private static native void evSet(long var0, AbstractKQueueChannel var2, int var3, short var4, short var5, int var6);

   private static native AbstractKQueueChannel getChannel(long var0);

   int capacity() {
      return this.capacity;
   }

   AbstractKQueueChannel channel(int var1) {
      return getChannel(this.getKEventOffset(var1));
   }

   void clear() {
      this.size = 0;
   }

   long data(int var1) {
      return PlatformDependent.getLong(this.getKEventOffset(var1) + (long)KQUEUE_DATA_OFFSET);
   }

   void evSet(AbstractKQueueChannel var1, short var2, short var3, int var4) {
      this.checkSize();
      int var5 = this.size++;
      evSet(this.getKEventOffset(var5), var1, var1.socket.intValue(), var2, var3, var4);
   }

   int fd(int var1) {
      return PlatformDependent.getInt(this.getKEventOffset(var1) + (long)KQUEUE_IDENT_OFFSET);
   }

   short fflags(int var1) {
      return PlatformDependent.getShort(this.getKEventOffset(var1) + (long)KQUEUE_FFLAGS_OFFSET);
   }

   short filter(int var1) {
      return PlatformDependent.getShort(this.getKEventOffset(var1) + (long)KQUEUE_FILTER_OFFSET);
   }

   short flags(int var1) {
      return PlatformDependent.getShort(this.getKEventOffset(var1) + (long)KQUEUE_FLAGS_OFFSET);
   }

   void free() {
      PlatformDependent.freeMemory(this.memoryAddress);
      this.capacity = 0;
      this.size = 0;
      this.memoryAddress = (long)0;
   }

   long getKEventOffset(int var1) {
      return this.memoryAddress + (long)(var1 * KQUEUE_EVENT_SIZE);
   }

   long memoryAddress() {
      return this.memoryAddress;
   }

   void realloc(boolean var1) {
      int var2 = this.capacity;
      if (var2 <= 65536) {
         var2 <<= 1;
      } else {
         var2 = var2 + var2 >> 1;
      }

      long var3 = PlatformDependent.reallocateMemory(this.memoryAddress, (long)(KQUEUE_EVENT_SIZE * var2));
      if (var3 != 0L) {
         this.memoryAddress = var3;
         this.capacity = var2;
      } else if (var1) {
         StringBuilder var5 = new StringBuilder();
         var5.append("unable to allocate ");
         var5.append(var2);
         var5.append(" new bytes! Existing capacity is: ");
         var5.append(this.capacity);
         throw new OutOfMemoryError(var5.toString());
      }
   }

   int size() {
      return this.size;
   }
}
