package io.netty.buffer;

import io.netty.util.Recycler;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

abstract class PooledByteBuf<T> extends AbstractReferenceCountedByteBuf {
   static final boolean $assertionsDisabled = false;
   private ByteBufAllocator allocator;
   PoolThreadCache cache;
   protected PoolChunk<T> chunk;
   protected long handle;
   protected int length;
   int maxLength;
   protected T memory;
   protected int offset;
   private final Recycler.Handle<PooledByteBuf<T>> recyclerHandle;
   private ByteBuffer tmpNioBuf;

   protected PooledByteBuf(Recycler.Handle<? extends PooledByteBuf<T>> var1, int var2) {
      super(var2);
      this.recyclerHandle = var1;
   }

   private void init0(PoolChunk<T> var1, long var2, int var4, int var5, int var6, PoolThreadCache var7) {
      this.chunk = var1;
      this.memory = var1.memory;
      this.allocator = var1.arena.parent;
      this.cache = var7;
      this.handle = var2;
      this.offset = var4;
      this.length = var5;
      this.maxLength = var6;
      this.tmpNioBuf = null;
   }

   private void recycle() {
      this.recyclerHandle.recycle(this);
   }

   public final ByteBufAllocator alloc() {
      return this.allocator;
   }

   public final int capacity() {
      return this.length;
   }

   public final ByteBuf capacity(int var1) {
      this.checkNewCapacity(var1);
      if (this.chunk.unpooled) {
         if (var1 == this.length) {
            return this;
         }
      } else {
         int var2 = this.length;
         if (var1 > var2) {
            if (var1 <= this.maxLength) {
               this.length = var1;
               return this;
            }
         } else {
            if (var1 >= var2) {
               return this;
            }

            var2 = this.maxLength;
            if (var1 > var2 >>> 1) {
               if (var2 > 512) {
                  this.length = var1;
                  this.setIndex(Math.min(this.readerIndex(), var1), Math.min(this.writerIndex(), var1));
                  return this;
               }

               if (var1 > var2 - 16) {
                  this.length = var1;
                  this.setIndex(Math.min(this.readerIndex(), var1), Math.min(this.writerIndex(), var1));
                  return this;
               }
            }
         }
      }

      this.chunk.arena.reallocate(this, var1, true);
      return this;
   }

   protected final void deallocate() {
      long var1 = this.handle;
      if (var1 >= 0L) {
         this.handle = -1L;
         this.memory = null;
         this.tmpNioBuf = null;
         this.chunk.arena.free(this.chunk, var1, this.maxLength, this.cache);
         this.chunk = null;
         this.recycle();
      }

   }

   protected final int idx(int var1) {
      return this.offset + var1;
   }

   void init(PoolChunk<T> var1, long var2, int var4, int var5, int var6, PoolThreadCache var7) {
      this.init0(var1, var2, var4, var5, var6, var7);
   }

   void initUnpooled(PoolChunk<T> var1, int var2) {
      this.init0(var1, 0L, var1.offset, var2, var2, (PoolThreadCache)null);
   }

   protected final ByteBuffer internalNioBuffer() {
      ByteBuffer var2 = this.tmpNioBuf;
      ByteBuffer var1 = var2;
      if (var2 == null) {
         var1 = this.newInternalNioBuffer(this.memory);
         this.tmpNioBuf = var1;
      }

      return var1;
   }

   protected abstract ByteBuffer newInternalNioBuffer(T var1);

   public final ByteOrder order() {
      return ByteOrder.BIG_ENDIAN;
   }

   public final ByteBuf retainedDuplicate() {
      return PooledDuplicatedByteBuf.newInstance(this, this, this.readerIndex(), this.writerIndex());
   }

   public final ByteBuf retainedSlice() {
      int var1 = this.readerIndex();
      return this.retainedSlice(var1, this.writerIndex() - var1);
   }

   public final ByteBuf retainedSlice(int var1, int var2) {
      return PooledSlicedByteBuf.newInstance(this, this, var1, var2);
   }

   final void reuse(int var1) {
      this.maxCapacity(var1);
      this.setRefCnt(1);
      this.setIndex0(0, 0);
      this.discardMarks();
   }

   public final ByteBuf unwrap() {
      return null;
   }
}
