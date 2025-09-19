package io.netty.util.internal;

import java.util.AbstractQueue;
import java.util.Arrays;
import java.util.Comparator;
import java.util.Iterator;
import java.util.NoSuchElementException;

public final class DefaultPriorityQueue<T extends PriorityQueueNode> extends AbstractQueue<T> implements PriorityQueue<T> {
   private static final PriorityQueueNode[] EMPTY_ARRAY = new PriorityQueueNode[0];
   private final Comparator<T> comparator;
   private T[] queue;
   private int size;

   public DefaultPriorityQueue(Comparator<T> var1, int var2) {
      this.comparator = (Comparator)ObjectUtil.checkNotNull(var1, "comparator");
      PriorityQueueNode[] var3;
      if (var2 != 0) {
         var3 = new PriorityQueueNode[var2];
      } else {
         var3 = EMPTY_ARRAY;
      }

      this.queue = (PriorityQueueNode[])var3;
   }

   private void bubbleDown(int var1, T var2) {
      int var6 = this.size;

      int var3;
      for(var3 = var1; var3 < var6 >>> 1; var3 = var1) {
         int var4 = (var3 << 1) + 1;
         PriorityQueueNode[] var9 = this.queue;
         PriorityQueueNode var8 = var9[var4];
         int var5 = var4 + 1;
         var1 = var4;
         PriorityQueueNode var7 = var8;
         if (var5 < this.size) {
            var1 = var4;
            var7 = var8;
            if (this.comparator.compare(var8, var9[var5]) > 0) {
               var7 = this.queue[var5];
               var1 = var5;
            }
         }

         if (this.comparator.compare(var2, var7) <= 0) {
            break;
         }

         this.queue[var3] = var7;
         var7.priorityQueueIndex(this, var3);
      }

      this.queue[var3] = var2;
      var2.priorityQueueIndex(this, var3);
   }

   private void bubbleUp(int var1, T var2) {
      while(true) {
         if (var1 > 0) {
            int var3 = var1 - 1 >>> 1;
            PriorityQueueNode var4 = this.queue[var3];
            if (this.comparator.compare(var2, var4) < 0) {
               this.queue[var1] = var4;
               var4.priorityQueueIndex(this, var1);
               var1 = var3;
               continue;
            }
         }

         this.queue[var1] = var2;
         var2.priorityQueueIndex(this, var1);
         return;
      }
   }

   private boolean contains(PriorityQueueNode var1, int var2) {
      boolean var3;
      if (var2 >= 0 && var2 < this.size && var1.equals(this.queue[var2])) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public void clear() {
      for(int var1 = 0; var1 < this.size; ++var1) {
         PriorityQueueNode var2 = this.queue[var1];
         if (var2 != null) {
            var2.priorityQueueIndex(this, -1);
            this.queue[var1] = null;
         }
      }

      this.size = 0;
   }

   public void clearIgnoringIndexes() {
      this.size = 0;
   }

   public boolean contains(Object var1) {
      if (!(var1 instanceof PriorityQueueNode)) {
         return false;
      } else {
         PriorityQueueNode var2 = (PriorityQueueNode)var1;
         return this.contains(var2, var2.priorityQueueIndex(this));
      }
   }

   public boolean containsTyped(T var1) {
      return this.contains(var1, var1.priorityQueueIndex(this));
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Iterator<T> iterator() {
      return new PriorityQueueIterator(this);
   }

   public boolean offer(T var1) {
      if (var1.priorityQueueIndex(this) == -1) {
         int var2 = this.size;
         PriorityQueueNode[] var5 = this.queue;
         if (var2 >= var5.length) {
            int var3 = var5.length;
            if (var5.length < 64) {
               var2 = var5.length + 2;
            } else {
               var2 = var5.length >>> 1;
            }

            this.queue = (PriorityQueueNode[])Arrays.copyOf(var5, var3 + var2);
         }

         var2 = this.size++;
         this.bubbleUp(var2, var1);
         return true;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("e.priorityQueueIndex(): ");
         var4.append(var1.priorityQueueIndex(this));
         var4.append(" (expected: ");
         var4.append(-1);
         var4.append(") + e: ");
         var4.append(var1);
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public T peek() {
      PriorityQueueNode var1;
      if (this.size == 0) {
         var1 = null;
      } else {
         var1 = this.queue[0];
      }

      return var1;
   }

   public T poll() {
      if (this.size == 0) {
         return null;
      } else {
         PriorityQueueNode var3 = this.queue[0];
         var3.priorityQueueIndex(this, -1);
         PriorityQueueNode[] var2 = this.queue;
         int var1 = this.size - 1;
         this.size = var1;
         PriorityQueueNode var4 = var2[var1];
         var2[var1] = null;
         if (var1 != 0) {
            this.bubbleDown(0, var4);
         }

         return var3;
      }
   }

   public void priorityChanged(T var1) {
      int var2 = var1.priorityQueueIndex(this);
      if (this.contains(var1, var2)) {
         if (var2 == 0) {
            this.bubbleDown(var2, var1);
         } else {
            PriorityQueueNode var3 = this.queue[var2 - 1 >>> 1];
            if (this.comparator.compare(var1, var3) < 0) {
               this.bubbleUp(var2, var1);
            } else {
               this.bubbleDown(var2, var1);
            }
         }

      }
   }

   public boolean remove(Object var1) {
      PriorityQueueNode var3;
      try {
         var3 = (PriorityQueueNode)var1;
      } catch (ClassCastException var2) {
         return false;
      }

      return this.removeTyped(var3);
   }

   public boolean removeTyped(T var1) {
      int var2 = var1.priorityQueueIndex(this);
      if (!this.contains(var1, var2)) {
         return false;
      } else {
         var1.priorityQueueIndex(this, -1);
         int var3 = this.size - 1;
         this.size = var3;
         if (var3 != 0 && var3 != var2) {
            PriorityQueueNode[] var4 = this.queue;
            PriorityQueueNode var5 = var4[var3];
            var4[var2] = var5;
            var4[var3] = null;
            if (this.comparator.compare(var1, var5) < 0) {
               this.bubbleDown(var2, var5);
            } else {
               this.bubbleUp(var2, var5);
            }

            return true;
         } else {
            this.queue[var2] = null;
            return true;
         }
      }
   }

   public int size() {
      return this.size;
   }

   public Object[] toArray() {
      return Arrays.copyOf(this.queue, this.size);
   }

   public <X> X[] toArray(X[] var1) {
      int var3 = var1.length;
      int var2 = this.size;
      if (var3 < var2) {
         return (Object[])Arrays.copyOf(this.queue, var2, var1.getClass());
      } else {
         System.arraycopy(this.queue, 0, var1, 0, var2);
         var3 = var1.length;
         var2 = this.size;
         if (var3 > var2) {
            var1[var2] = null;
         }

         return var1;
      }
   }

   private final class PriorityQueueIterator implements Iterator<T> {
      private int index;
      final DefaultPriorityQueue this$0;

      private PriorityQueueIterator(DefaultPriorityQueue var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      PriorityQueueIterator(DefaultPriorityQueue var1, Object var2) {
         this(var1);
      }

      public boolean hasNext() {
         boolean var1;
         if (this.index < this.this$0.size) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public T next() {
         if (this.index < this.this$0.size) {
            PriorityQueueNode[] var2 = this.this$0.queue;
            int var1 = this.index++;
            return var2[var1];
         } else {
            throw new NoSuchElementException();
         }
      }

      public void remove() {
         throw new UnsupportedOperationException("remove");
      }
   }
}
