package io.netty.handler.codec;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectUtil;
import java.util.AbstractList;
import java.util.RandomAccess;

final class CodecOutputList extends AbstractList<Object> implements RandomAccess {
   private static final FastThreadLocal<CodecOutputLists> CODEC_OUTPUT_LISTS_POOL = new FastThreadLocal<CodecOutputLists>() {
      protected CodecOutputLists initialValue() throws Exception {
         return new CodecOutputLists(16);
      }
   };
   private static final CodecOutputListRecycler NOOP_RECYCLER = new CodecOutputListRecycler() {
      public void recycle(CodecOutputList var1) {
      }
   };
   private Object[] array;
   private boolean insertSinceRecycled;
   private final CodecOutputListRecycler recycler;
   private int size;

   private CodecOutputList(CodecOutputListRecycler var1, int var2) {
      this.recycler = var1;
      this.array = new Object[var2];
   }

   // $FF: synthetic method
   CodecOutputList(CodecOutputListRecycler var1, int var2, Object var3) {
      this(var1, var2);
   }

   private void checkIndex(int var1) {
      if (var1 >= this.size) {
         throw new IndexOutOfBoundsException();
      }
   }

   private void expandArray() {
      Object[] var2 = this.array;
      int var1 = var2.length << 1;
      if (var1 >= 0) {
         Object[] var3 = new Object[var1];
         System.arraycopy(var2, 0, var3, 0, var2.length);
         this.array = var3;
      } else {
         throw new OutOfMemoryError();
      }
   }

   private void insert(int var1, Object var2) {
      this.array[var1] = var2;
      this.insertSinceRecycled = true;
   }

   static CodecOutputList newInstance() {
      return ((CodecOutputLists)CODEC_OUTPUT_LISTS_POOL.get()).getOrCreate();
   }

   public void add(int var1, Object var2) {
      ObjectUtil.checkNotNull(var2, "element");
      this.checkIndex(var1);
      if (this.size == this.array.length) {
         this.expandArray();
      }

      int var3 = this.size;
      if (var1 != var3 - 1) {
         Object[] var4 = this.array;
         System.arraycopy(var4, var1, var4, var1 + 1, var3 - var1);
      }

      this.insert(var1, var2);
      ++this.size;
   }

   public boolean add(Object var1) {
      ObjectUtil.checkNotNull(var1, "element");

      try {
         this.insert(this.size, var1);
      } catch (IndexOutOfBoundsException var3) {
         this.expandArray();
         this.insert(this.size, var1);
      }

      ++this.size;
      return true;
   }

   public void clear() {
      this.size = 0;
   }

   public Object get(int var1) {
      this.checkIndex(var1);
      return this.array[var1];
   }

   Object getUnsafe(int var1) {
      return this.array[var1];
   }

   boolean insertSinceRecycled() {
      return this.insertSinceRecycled;
   }

   void recycle() {
      for(int var1 = 0; var1 < this.size; ++var1) {
         this.array[var1] = null;
      }

      this.size = 0;
      this.insertSinceRecycled = false;
      this.recycler.recycle(this);
   }

   public Object remove(int var1) {
      this.checkIndex(var1);
      Object[] var4 = this.array;
      Object var3 = var4[var1];
      int var2 = this.size - var1 - 1;
      if (var2 > 0) {
         System.arraycopy(var4, var1 + 1, var4, var1, var2);
      }

      var4 = this.array;
      var1 = this.size - 1;
      this.size = var1;
      var4[var1] = null;
      return var3;
   }

   public Object set(int var1, Object var2) {
      ObjectUtil.checkNotNull(var2, "element");
      this.checkIndex(var1);
      Object var3 = this.array[var1];
      this.insert(var1, var2);
      return var3;
   }

   public int size() {
      return this.size;
   }

   private interface CodecOutputListRecycler {
      void recycle(CodecOutputList var1);
   }

   private static final class CodecOutputLists implements CodecOutputListRecycler {
      static final boolean $assertionsDisabled = false;
      private int count;
      private int currentIdx;
      private final CodecOutputList[] elements;
      private final int mask;

      CodecOutputLists(int var1) {
         this.elements = new CodecOutputList[MathUtil.safeFindNextPositivePowerOfTwo(var1)];
         var1 = 0;

         while(true) {
            CodecOutputList[] var2 = this.elements;
            if (var1 >= var2.length) {
               this.count = var2.length;
               this.currentIdx = var2.length;
               this.mask = var2.length - 1;
               return;
            }

            var2[var1] = new CodecOutputList(this, 16);
            ++var1;
         }
      }

      public CodecOutputList getOrCreate() {
         int var1 = this.count;
         if (var1 == 0) {
            return new CodecOutputList(CodecOutputList.NOOP_RECYCLER, 4);
         } else {
            this.count = var1 - 1;
            var1 = this.currentIdx - 1 & this.mask;
            CodecOutputList var2 = this.elements[var1];
            this.currentIdx = var1;
            return var2;
         }
      }

      public void recycle(CodecOutputList var1) {
         int var2 = this.currentIdx;
         this.elements[var2] = var1;
         this.currentIdx = this.mask & var2 + 1;
         ++this.count;
      }
   }
}
