package io.netty.channel.epoll;

import io.netty.util.internal.PlatformDependent;

final class EpollEventArray {
   private static final int EPOLL_DATA_OFFSET = Native.offsetofEpollData();
   private static final int EPOLL_EVENT_SIZE = Native.sizeofEpollEvent();
   private int length;
   private long memoryAddress;

   EpollEventArray(int var1) {
      if (var1 >= 1) {
         this.length = var1;
         this.memoryAddress = allocate(var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("length must be >= 1 but was ");
         var2.append(var1);
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static long allocate(int var0) {
      return PlatformDependent.allocateMemory((long)(var0 * EPOLL_EVENT_SIZE));
   }

   int events(int var1) {
      return PlatformDependent.getInt(this.memoryAddress + (long)(var1 * EPOLL_EVENT_SIZE));
   }

   int fd(int var1) {
      return PlatformDependent.getInt(this.memoryAddress + (long)(var1 * EPOLL_EVENT_SIZE) + (long)EPOLL_DATA_OFFSET);
   }

   void free() {
      PlatformDependent.freeMemory(this.memoryAddress);
   }

   void increase() {
      this.length <<= 1;
      this.free();
      this.memoryAddress = allocate(this.length);
   }

   int length() {
      return this.length;
   }

   long memoryAddress() {
      return this.memoryAddress;
   }
}
