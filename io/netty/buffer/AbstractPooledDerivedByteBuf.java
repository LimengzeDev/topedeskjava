package io.netty.buffer;

import io.netty.util.Recycler;
import io.netty.util.ReferenceCounted;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

abstract class AbstractPooledDerivedByteBuf extends AbstractReferenceCountedByteBuf {
   static final boolean $assertionsDisabled = false;
   private ByteBuf parent;
   private final Recycler.Handle<AbstractPooledDerivedByteBuf> recyclerHandle;
   private AbstractByteBuf rootParent;

   AbstractPooledDerivedByteBuf(Recycler.Handle<? extends AbstractPooledDerivedByteBuf> var1) {
      super(0);
      this.recyclerHandle = var1;
   }

   public final ByteBufAllocator alloc() {
      return this.unwrap().alloc();
   }

   public byte[] array() {
      return this.unwrap().array();
   }

   protected final void deallocate() {
      ByteBuf var1 = this.parent;
      this.recyclerHandle.recycle(this);
      var1.release();
   }

   final ByteBuf duplicate0() {
      return new PooledNonRetainedDuplicateByteBuf(this, this.unwrap());
   }

   public boolean hasArray() {
      return this.unwrap().hasArray();
   }

   public boolean hasMemoryAddress() {
      return this.unwrap().hasMemoryAddress();
   }

   final <U extends AbstractPooledDerivedByteBuf> U init(AbstractByteBuf var1, ByteBuf var2, int var3, int var4, int var5) {
      var2.retain();
      this.parent = var2;
      this.rootParent = var1;

      try {
         this.maxCapacity(var5);
         this.setIndex0(var3, var4);
         this.setRefCnt(1);
         return this;
      } finally {
         if (var2 != null) {
            this.rootParent = null;
            this.parent = null;
            var2.release();
         }

      }
   }

   public final ByteBuffer internalNioBuffer(int var1, int var2) {
      return this.nioBuffer(var1, var2);
   }

   public final boolean isDirect() {
      return this.unwrap().isDirect();
   }

   public boolean isReadOnly() {
      return this.unwrap().isReadOnly();
   }

   public final int nioBufferCount() {
      return this.unwrap().nioBufferCount();
   }

   @Deprecated
   public final ByteOrder order() {
      return this.unwrap().order();
   }

   final void parent(ByteBuf var1) {
      this.parent = var1;
   }

   public final ByteBuf retainedSlice() {
      int var1 = this.readerIndex();
      return this.retainedSlice(var1, this.writerIndex() - var1);
   }

   public ByteBuf slice(int var1, int var2) {
      return new PooledNonRetainedSlicedByteBuf(this, this.unwrap(), var1, var2);
   }

   public final AbstractByteBuf unwrap() {
      return this.rootParent;
   }

   private static final class PooledNonRetainedDuplicateByteBuf extends UnpooledDuplicatedByteBuf {
      private final ReferenceCounted referenceCountDelegate;

      PooledNonRetainedDuplicateByteBuf(ReferenceCounted var1, AbstractByteBuf var2) {
         super(var2);
         this.referenceCountDelegate = var1;
      }

      public ByteBuf duplicate() {
         return new PooledNonRetainedDuplicateByteBuf(this.referenceCountDelegate, this);
      }

      int refCnt0() {
         return this.referenceCountDelegate.refCnt();
      }

      boolean release0() {
         return this.referenceCountDelegate.release();
      }

      boolean release0(int var1) {
         return this.referenceCountDelegate.release(var1);
      }

      ByteBuf retain0() {
         this.referenceCountDelegate.retain();
         return this;
      }

      ByteBuf retain0(int var1) {
         this.referenceCountDelegate.retain(var1);
         return this;
      }

      public ByteBuf retainedDuplicate() {
         return PooledDuplicatedByteBuf.newInstance(this.unwrap(), this, this.readerIndex(), this.writerIndex());
      }

      public ByteBuf retainedSlice() {
         return this.retainedSlice(this.readerIndex(), this.capacity());
      }

      public ByteBuf retainedSlice(int var1, int var2) {
         return PooledSlicedByteBuf.newInstance(this.unwrap(), this, var1, var2);
      }

      public ByteBuf slice(int var1, int var2) {
         this.checkIndex0(var1, var2);
         return new PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, this.unwrap(), var1, var2);
      }

      ByteBuf touch0() {
         this.referenceCountDelegate.touch();
         return this;
      }

      ByteBuf touch0(Object var1) {
         this.referenceCountDelegate.touch(var1);
         return this;
      }
   }

   private static final class PooledNonRetainedSlicedByteBuf extends UnpooledSlicedByteBuf {
      private final ReferenceCounted referenceCountDelegate;

      PooledNonRetainedSlicedByteBuf(ReferenceCounted var1, AbstractByteBuf var2, int var3, int var4) {
         super(var2, var3, var4);
         this.referenceCountDelegate = var1;
      }

      public ByteBuf duplicate() {
         return (new PooledNonRetainedDuplicateByteBuf(this.referenceCountDelegate, this.unwrap())).setIndex(this.idx(this.readerIndex()), this.idx(this.writerIndex()));
      }

      int refCnt0() {
         return this.referenceCountDelegate.refCnt();
      }

      boolean release0() {
         return this.referenceCountDelegate.release();
      }

      boolean release0(int var1) {
         return this.referenceCountDelegate.release(var1);
      }

      ByteBuf retain0() {
         this.referenceCountDelegate.retain();
         return this;
      }

      ByteBuf retain0(int var1) {
         this.referenceCountDelegate.retain(var1);
         return this;
      }

      public ByteBuf retainedDuplicate() {
         return PooledDuplicatedByteBuf.newInstance(this.unwrap(), this, this.idx(this.readerIndex()), this.idx(this.writerIndex()));
      }

      public ByteBuf retainedSlice() {
         return this.retainedSlice(0, this.capacity());
      }

      public ByteBuf retainedSlice(int var1, int var2) {
         return PooledSlicedByteBuf.newInstance(this.unwrap(), this, this.idx(var1), var2);
      }

      public ByteBuf slice(int var1, int var2) {
         this.checkIndex0(var1, var2);
         return new PooledNonRetainedSlicedByteBuf(this.referenceCountDelegate, this.unwrap(), this.idx(var1), var2);
      }

      ByteBuf touch0() {
         this.referenceCountDelegate.touch();
         return this;
      }

      ByteBuf touch0(Object var1) {
         this.referenceCountDelegate.touch(var1);
         return this;
      }
   }
}
