package androidx.collection;

public final class CircularArray<E> {
   private int mCapacityBitmask;
   private E[] mElements;
   private int mHead;
   private int mTail;

   public CircularArray() {
      this(8);
   }

   public CircularArray(int var1) {
      if (var1 >= 1) {
         if (var1 <= 1073741824) {
            int var2 = var1;
            if (Integer.bitCount(var1) != 1) {
               var2 = Integer.highestOneBit(var1 - 1) << 1;
            }

            this.mCapacityBitmask = var2 - 1;
            this.mElements = (Object[])(new Object[var2]);
         } else {
            throw new IllegalArgumentException("capacity must be <= 2^30");
         }
      } else {
         throw new IllegalArgumentException("capacity must be >= 1");
      }
   }

   private void doubleCapacity() {
      Object[] var6 = this.mElements;
      int var1 = var6.length;
      int var3 = this.mHead;
      int var4 = var1 - var3;
      int var2 = var1 << 1;
      if (var2 >= 0) {
         Object[] var5 = new Object[var2];
         System.arraycopy(var6, var3, var5, 0, var4);
         System.arraycopy(this.mElements, 0, var5, var4, this.mHead);
         this.mElements = (Object[])var5;
         this.mHead = 0;
         this.mTail = var1;
         this.mCapacityBitmask = var2 - 1;
      } else {
         throw new RuntimeException("Max array capacity exceeded");
      }
   }

   public void addFirst(E var1) {
      int var2 = this.mHead - 1 & this.mCapacityBitmask;
      this.mHead = var2;
      this.mElements[var2] = var1;
      if (var2 == this.mTail) {
         this.doubleCapacity();
      }

   }

   public void addLast(E var1) {
      Object[] var3 = this.mElements;
      int var2 = this.mTail;
      var3[var2] = var1;
      var2 = this.mCapacityBitmask & var2 + 1;
      this.mTail = var2;
      if (var2 == this.mHead) {
         this.doubleCapacity();
      }

   }

   public void clear() {
      this.removeFromStart(this.size());
   }

   public E get(int var1) {
      if (var1 >= 0 && var1 < this.size()) {
         Object[] var3 = this.mElements;
         int var2 = this.mHead;
         return var3[this.mCapacityBitmask & var2 + var1];
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public E getFirst() {
      int var1 = this.mHead;
      if (var1 != this.mTail) {
         return this.mElements[var1];
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public E getLast() {
      int var2 = this.mHead;
      int var1 = this.mTail;
      if (var2 != var1) {
         return this.mElements[var1 - 1 & this.mCapacityBitmask];
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.mHead == this.mTail) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public E popFirst() {
      int var1 = this.mHead;
      if (var1 != this.mTail) {
         Object[] var3 = this.mElements;
         Object var2 = var3[var1];
         var3[var1] = null;
         this.mHead = var1 + 1 & this.mCapacityBitmask;
         return var2;
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public E popLast() {
      int var2 = this.mHead;
      int var1 = this.mTail;
      if (var2 != var1) {
         var1 = this.mCapacityBitmask & var1 - 1;
         Object[] var4 = this.mElements;
         Object var3 = var4[var1];
         var4[var1] = null;
         this.mTail = var1;
         return var3;
      } else {
         throw new ArrayIndexOutOfBoundsException();
      }
   }

   public void removeFromEnd(int var1) {
      if (var1 > 0) {
         if (var1 > this.size()) {
            throw new ArrayIndexOutOfBoundsException();
         } else {
            int var2 = 0;
            int var3 = this.mTail;
            if (var1 < var3) {
               var2 = var3 - var1;
            }

            var3 = var2;

            while(true) {
               int var4 = this.mTail;
               if (var3 >= var4) {
                  var2 = var4 - var2;
                  var1 -= var2;
                  this.mTail = var4 - var2;
                  if (var1 > 0) {
                     var2 = this.mElements.length;
                     this.mTail = var2;
                     var2 -= var1;

                     for(var1 = var2; var1 < this.mTail; ++var1) {
                        this.mElements[var1] = null;
                     }

                     this.mTail = var2;
                  }

                  return;
               }

               this.mElements[var3] = null;
               ++var3;
            }
         }
      }
   }

   public void removeFromStart(int var1) {
      if (var1 > 0) {
         if (var1 > this.size()) {
            throw new ArrayIndexOutOfBoundsException();
         } else {
            int var5 = this.mElements.length;
            int var4 = this.mHead;
            int var2 = var5;
            int var3 = var4;
            if (var1 < var5 - var4) {
               var2 = var4 + var1;
               var3 = var4;
            }

            while(var3 < var2) {
               this.mElements[var3] = null;
               ++var3;
            }

            var3 = this.mHead;
            var4 = var2 - var3;
            var2 = var1 - var4;
            this.mHead = this.mCapacityBitmask & var3 + var4;
            if (var2 > 0) {
               for(var1 = 0; var1 < var2; ++var1) {
                  this.mElements[var1] = null;
               }

               this.mHead = var2;
            }

         }
      }
   }

   public int size() {
      return this.mTail - this.mHead & this.mCapacityBitmask;
   }
}
