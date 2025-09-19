package io.netty.channel.unix;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import java.nio.ByteBuffer;

public final class IovArray implements ChannelOutboundBuffer.MessageProcessor {
   static final boolean $assertionsDisabled = false;
   private static final int ADDRESS_SIZE;
   private static final int CAPACITY;
   private static final int IOV_SIZE;
   private int count;
   private long maxBytes;
   private final long memoryAddress;
   private long size;

   static {
      int var0 = PlatformDependent.addressSize();
      ADDRESS_SIZE = var0;
      var0 *= 2;
      IOV_SIZE = var0;
      CAPACITY = Limits.IOV_MAX * var0;
   }

   public IovArray() {
      this.maxBytes = Limits.SSIZE_MAX;
      this.memoryAddress = PlatformDependent.allocateMemory((long)CAPACITY);
   }

   private boolean add(long var1, int var3, int var4) {
      long var6 = this.memoryAddress(this.count);
      int var5 = ADDRESS_SIZE;
      long var14 = (long)var5 + var6;
      long var8 = this.maxBytes;
      long var12 = (long)var4;
      long var10 = this.size;
      if (var8 - var12 < var10 && this.count > 0) {
         return false;
      } else {
         this.size = var10 + var12;
         ++this.count;
         if (var5 == 8) {
            PlatformDependent.putLong(var6, var1 + (long)var3);
            PlatformDependent.putLong(var14, var12);
         } else {
            PlatformDependent.putInt(var6, (int)var1 + var3);
            PlatformDependent.putInt(var14, var4);
         }

         return true;
      }
   }

   public boolean add(ByteBuf var1) {
      int var3 = this.count;
      int var2 = Limits.IOV_MAX;
      boolean var5 = false;
      if (var3 == var2) {
         return false;
      } else if (var1.hasMemoryAddress() && var1.nioBufferCount() == 1) {
         var2 = var1.readableBytes();
         if (var2 == 0 || this.add(var1.memoryAddress(), var1.readerIndex(), var2)) {
            var5 = true;
         }

         return var5;
      } else {
         ByteBuffer[] var7 = var1.nioBuffers();
         var3 = var7.length;

         for(var2 = 0; var2 < var3; ++var2) {
            ByteBuffer var6 = var7[var2];
            int var4 = var6.remaining();
            if (var4 != 0 && (!this.add(PlatformDependent.directBufferAddress(var6), var6.position(), var4) || this.count == Limits.IOV_MAX)) {
               return false;
            }
         }

         return true;
      }
   }

   public void clear() {
      this.count = 0;
      this.size = 0L;
   }

   public int count() {
      return this.count;
   }

   public long maxBytes() {
      return this.maxBytes;
   }

   public void maxBytes(long var1) {
      this.maxBytes = Math.min(Limits.SSIZE_MAX, ObjectUtil.checkPositive(var1, "maxBytes"));
   }

   public long memoryAddress(int var1) {
      return this.memoryAddress + (long)(IOV_SIZE * var1);
   }

   public boolean processMessage(Object var1) throws Exception {
      boolean var2;
      if (var1 instanceof ByteBuf && this.add((ByteBuf)var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public void release() {
      PlatformDependent.freeMemory(this.memoryAddress);
   }

   public long size() {
      return this.size;
   }
}
