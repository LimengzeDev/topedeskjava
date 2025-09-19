package io.netty.util;

import io.netty.util.concurrent.FastThreadLocal;
import io.netty.util.internal.MathUtil;
import io.netty.util.internal.ObjectCleaner;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import java.util.Map;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicInteger;

public abstract class Recycler<T> {
   private static final int DEFAULT_INITIAL_MAX_CAPACITY_PER_THREAD = 4096;
   private static final int DEFAULT_MAX_CAPACITY_PER_THREAD;
   private static final FastThreadLocal<Map<Stack<?>, WeakOrderQueue>> DELAYED_RECYCLED;
   private static final AtomicInteger ID_GENERATOR;
   private static final int INITIAL_CAPACITY;
   private static final int LINK_CAPACITY;
   private static final int MAX_DELAYED_QUEUES_PER_THREAD;
   private static final int MAX_SHARED_CAPACITY_FACTOR;
   private static final Handle NOOP_HANDLE;
   private static final int OWN_THREAD_ID;
   private static final int RATIO;
   private static final InternalLogger logger;
   private final int maxCapacityPerThread;
   private final int maxDelayedQueuesPerThread;
   private final int maxSharedCapacityFactor;
   private final int ratioMask;
   private final FastThreadLocal<Stack<T>> threadLocal;

   static {
      InternalLogger var4 = InternalLoggerFactory.getInstance(Recycler.class);
      logger = var4;
      NOOP_HANDLE = new Handle() {
         public void recycle(Object var1) {
         }
      };
      AtomicInteger var5 = new AtomicInteger(Integer.MIN_VALUE);
      ID_GENERATOR = var5;
      OWN_THREAD_ID = var5.getAndIncrement();
      int var1 = 4096;
      int var0 = SystemPropertyUtil.getInt("io.netty.recycler.maxCapacityPerThread", SystemPropertyUtil.getInt("io.netty.recycler.maxCapacity", 4096));
      if (var0 < 0) {
         var0 = var1;
      }

      DEFAULT_MAX_CAPACITY_PER_THREAD = var0;
      var1 = Math.max(2, SystemPropertyUtil.getInt("io.netty.recycler.maxSharedCapacityFactor", 2));
      MAX_SHARED_CAPACITY_FACTOR = var1;
      MAX_DELAYED_QUEUES_PER_THREAD = Math.max(0, SystemPropertyUtil.getInt("io.netty.recycler.maxDelayedQueuesPerThread", NettyRuntime.availableProcessors() * 2));
      int var3 = MathUtil.safeFindNextPositivePowerOfTwo(Math.max(SystemPropertyUtil.getInt("io.netty.recycler.linkCapacity", 16), 16));
      LINK_CAPACITY = var3;
      int var2 = MathUtil.safeFindNextPositivePowerOfTwo(SystemPropertyUtil.getInt("io.netty.recycler.ratio", 8));
      RATIO = var2;
      if (var4.isDebugEnabled()) {
         if (var0 == 0) {
            var4.debug("-Dio.netty.recycler.maxCapacityPerThread: disabled");
            var4.debug("-Dio.netty.recycler.maxSharedCapacityFactor: disabled");
            var4.debug("-Dio.netty.recycler.linkCapacity: disabled");
            var4.debug("-Dio.netty.recycler.ratio: disabled");
         } else {
            var4.debug("-Dio.netty.recycler.maxCapacityPerThread: {}", (Object)var0);
            var4.debug("-Dio.netty.recycler.maxSharedCapacityFactor: {}", (Object)var1);
            var4.debug("-Dio.netty.recycler.linkCapacity: {}", (Object)var3);
            var4.debug("-Dio.netty.recycler.ratio: {}", (Object)var2);
         }
      }

      INITIAL_CAPACITY = Math.min(var0, 256);
      DELAYED_RECYCLED = new FastThreadLocal<Map<Stack<?>, WeakOrderQueue>>() {
         protected Map<Stack<?>, WeakOrderQueue> initialValue() {
            return new WeakHashMap();
         }
      };
   }

   protected Recycler() {
      this(DEFAULT_MAX_CAPACITY_PER_THREAD);
   }

   protected Recycler(int var1) {
      this(var1, MAX_SHARED_CAPACITY_FACTOR);
   }

   protected Recycler(int var1, int var2) {
      this(var1, var2, RATIO, MAX_DELAYED_QUEUES_PER_THREAD);
   }

   protected Recycler(int var1, int var2, int var3, int var4) {
      this.threadLocal = new FastThreadLocal<Stack<T>>(this) {
         final Recycler this$0;

         {
            this.this$0 = var1;
         }

         protected Stack<T> initialValue() {
            return new Stack(this.this$0, Thread.currentThread(), this.this$0.maxCapacityPerThread, this.this$0.maxSharedCapacityFactor, this.this$0.ratioMask, this.this$0.maxDelayedQueuesPerThread);
         }

         protected void onRemoval(Stack<T> var1) {
            if (var1.threadRef.get() == Thread.currentThread() && Recycler.DELAYED_RECYCLED.isSet()) {
               ((Map)Recycler.DELAYED_RECYCLED.get()).remove(var1);
            }

         }
      };
      this.ratioMask = MathUtil.safeFindNextPositivePowerOfTwo(var3) - 1;
      if (var1 <= 0) {
         this.maxCapacityPerThread = 0;
         this.maxSharedCapacityFactor = 1;
         this.maxDelayedQueuesPerThread = 0;
      } else {
         this.maxCapacityPerThread = var1;
         this.maxSharedCapacityFactor = Math.max(1, var2);
         this.maxDelayedQueuesPerThread = Math.max(0, var4);
      }

   }

   public final T get() {
      if (this.maxCapacityPerThread == 0) {
         return this.newObject(NOOP_HANDLE);
      } else {
         Stack var3 = (Stack)this.threadLocal.get();
         DefaultHandle var2 = var3.pop();
         DefaultHandle var1 = var2;
         if (var2 == null) {
            var1 = var3.newHandle();
            var1.value = this.newObject(var1);
         }

         return var1.value;
      }
   }

   protected abstract T newObject(Handle<T> var1);

   @Deprecated
   public final boolean recycle(T var1, Handle<T> var2) {
      if (var2 == NOOP_HANDLE) {
         return false;
      } else {
         DefaultHandle var3 = (DefaultHandle)var2;
         if (var3.stack.parent != this) {
            return false;
         } else {
            var3.recycle(var1);
            return true;
         }
      }
   }

   final int threadLocalCapacity() {
      return ((Stack)this.threadLocal.get()).elements.length;
   }

   final int threadLocalSize() {
      return ((Stack)this.threadLocal.get()).size;
   }

   static final class DefaultHandle<T> implements Handle<T> {
      boolean hasBeenRecycled;
      private int lastRecycledId;
      private int recycleId;
      private Stack<?> stack;
      private Object value;

      DefaultHandle(Stack<?> var1) {
         this.stack = var1;
      }

      public void recycle(Object var1) {
         if (var1 == this.value) {
            this.stack.push(this);
         } else {
            throw new IllegalArgumentException("object does not belong to handle");
         }
      }
   }

   public interface Handle<T> {
      void recycle(T var1);
   }

   static final class Stack<T> {
      final AtomicInteger availableSharedCapacity;
      private WeakOrderQueue cursor;
      private DefaultHandle<?>[] elements;
      private int handleRecycleCount = -1;
      private volatile WeakOrderQueue head;
      private final int maxCapacity;
      final int maxDelayedQueues;
      final Recycler<T> parent;
      private WeakOrderQueue prev;
      private final int ratioMask;
      private int size;
      final WeakReference<Thread> threadRef;

      Stack(Recycler<T> var1, Thread var2, int var3, int var4, int var5, int var6) {
         this.parent = var1;
         this.threadRef = new WeakReference(var2);
         this.maxCapacity = var3;
         this.availableSharedCapacity = new AtomicInteger(Math.max(var3 / var4, Recycler.LINK_CAPACITY));
         this.elements = new DefaultHandle[Math.min(Recycler.INITIAL_CAPACITY, var3)];
         this.ratioMask = var5;
         this.maxDelayedQueues = var6;
      }

      private void pushLater(DefaultHandle<?> var1, Thread var2) {
         Map var4 = (Map)Recycler.DELAYED_RECYCLED.get();
         WeakOrderQueue var3 = (WeakOrderQueue)var4.get(this);
         WeakOrderQueue var5;
         if (var3 == null) {
            if (var4.size() >= this.maxDelayedQueues) {
               var4.put(this, Recycler.WeakOrderQueue.DUMMY);
               return;
            }

            var5 = Recycler.WeakOrderQueue.allocate(this, var2);
            if (var5 == null) {
               return;
            }

            var4.put(this, var5);
         } else {
            var5 = var3;
            if (var3 == Recycler.WeakOrderQueue.DUMMY) {
               return;
            }
         }

         var5.add(var1);
      }

      private void pushNow(DefaultHandle<?> var1) {
         if ((var1.recycleId | var1.lastRecycledId) == 0) {
            var1.recycleId = var1.lastRecycledId = Recycler.OWN_THREAD_ID;
            int var2 = this.size;
            if (var2 < this.maxCapacity && !this.dropHandle(var1)) {
               DefaultHandle[] var3 = this.elements;
               if (var2 == var3.length) {
                  this.elements = (DefaultHandle[])Arrays.copyOf(var3, Math.min(var2 << 1, this.maxCapacity));
               }

               this.elements[var2] = var1;
               this.size = var2 + 1;
            }

         } else {
            throw new IllegalStateException("recycled already");
         }
      }

      boolean dropHandle(DefaultHandle<?> var1) {
         if (!var1.hasBeenRecycled) {
            int var2 = this.handleRecycleCount + 1;
            this.handleRecycleCount = var2;
            if ((var2 & this.ratioMask) != 0) {
               return true;
            }

            var1.hasBeenRecycled = true;
         }

         return false;
      }

      int increaseCapacity(int var1) {
         int var2 = this.elements.length;
         int var4 = this.maxCapacity;

         int var3;
         do {
            var3 = var2 << 1;
            if (var3 >= var1) {
               break;
            }

            var2 = var3;
         } while(var3 < var4);

         var1 = Math.min(var3, var4);
         DefaultHandle[] var5 = this.elements;
         if (var1 != var5.length) {
            this.elements = (DefaultHandle[])Arrays.copyOf(var5, var1);
         }

         return var1;
      }

      DefaultHandle<T> newHandle() {
         return new DefaultHandle(this);
      }

      DefaultHandle<T> pop() {
         int var2 = this.size;
         int var1 = var2;
         if (var2 == 0) {
            if (!this.scavenge()) {
               return null;
            }

            var1 = this.size;
         }

         --var1;
         DefaultHandle[] var3 = this.elements;
         DefaultHandle var4 = var3[var1];
         var3[var1] = null;
         if (var4.lastRecycledId == var4.recycleId) {
            var4.recycleId = 0;
            var4.lastRecycledId = 0;
            this.size = var1;
            return var4;
         } else {
            throw new IllegalStateException("recycled multiple times");
         }
      }

      void push(DefaultHandle<?> var1) {
         Thread var2 = Thread.currentThread();
         if (this.threadRef.get() == var2) {
            this.pushNow(var1);
         } else {
            this.pushLater(var1, var2);
         }

      }

      boolean scavenge() {
         if (this.scavengeSome()) {
            return true;
         } else {
            this.prev = null;
            this.cursor = this.head;
            return false;
         }
      }

      boolean scavengeSome() {
         WeakOrderQueue var4 = this.cursor;
         boolean var1 = false;
         WeakOrderQueue var5;
         if (var4 == null) {
            var4 = this.head;
            if (var4 == null) {
               return false;
            }

            var5 = null;
         } else {
            var5 = this.prev;
         }

         while(true) {
            boolean var3 = var4.transfer(this);
            boolean var2 = true;
            if (var3) {
               var1 = var2;
               break;
            }

            WeakOrderQueue var7 = var4.next;
            WeakOrderQueue var6;
            if (var4.owner.get() == null) {
               var2 = var1;
               if (var4.hasFinalData()) {
                  while(true) {
                     var2 = var1;
                     if (!var4.transfer(this)) {
                        break;
                     }

                     var1 = true;
                  }
               }

               var1 = var2;
               var6 = var5;
               if (var5 != null) {
                  var5.setNext(var7);
                  var1 = var2;
                  var6 = var5;
               }
            } else {
               var6 = var4;
            }

            if (var7 == null || var1) {
               var4 = var7;
               var5 = var6;
               break;
            }

            var4 = var7;
            var5 = var6;
         }

         this.prev = var5;
         this.cursor = var4;
         return var1;
      }

      void setHead(WeakOrderQueue var1) {
         synchronized(this){}

         try {
            var1.setNext(this.head);
            this.head = var1;
         } finally {
            ;
         }

      }
   }

   private static final class WeakOrderQueue {
      static final boolean $assertionsDisabled = false;
      static final WeakOrderQueue DUMMY = new WeakOrderQueue();
      private final Head head;
      private final int id;
      private WeakOrderQueue next;
      private final WeakReference<Thread> owner;
      private Link tail;

      private WeakOrderQueue() {
         this.id = Recycler.ID_GENERATOR.getAndIncrement();
         this.owner = null;
         this.head = new Head((AtomicInteger)null);
      }

      private WeakOrderQueue(Stack<?> var1, Thread var2) {
         this.id = Recycler.ID_GENERATOR.getAndIncrement();
         this.tail = new Link();
         Head var3 = new Head(var1.availableSharedCapacity);
         this.head = var3;
         var3.link = this.tail;
         this.owner = new WeakReference(var2);
      }

      static WeakOrderQueue allocate(Stack<?> var0, Thread var1) {
         WeakOrderQueue var2;
         if (Recycler.WeakOrderQueue.Head.reserveSpace(var0.availableSharedCapacity, Recycler.LINK_CAPACITY)) {
            var2 = newQueue(var0, var1);
         } else {
            var2 = null;
         }

         return var2;
      }

      static WeakOrderQueue newQueue(Stack<?> var0, Thread var1) {
         WeakOrderQueue var2 = new WeakOrderQueue(var0, var1);
         var0.setHead(var2);
         ObjectCleaner.register(var2, var2.head);
         return var2;
      }

      private void setNext(WeakOrderQueue var1) {
         this.next = var1;
      }

      void add(DefaultHandle<?> var1) {
         var1.lastRecycledId = this.id;
         Link var5 = this.tail;
         int var3 = var5.get();
         Link var4 = var5;
         int var2 = var3;
         if (var3 == Recycler.LINK_CAPACITY) {
            if (!this.head.reserveSpace(Recycler.LINK_CAPACITY)) {
               return;
            }

            var4 = new Link();
            var5.next = var4;
            this.tail = var4;
            var2 = var4.get();
         }

         var4.elements[var2] = var1;
         var1.stack = null;
         var4.lazySet(var2 + 1);
      }

      boolean hasFinalData() {
         boolean var1;
         if (this.tail.readIndex != this.tail.get()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      boolean transfer(Stack<?> var1) {
         Link var8 = this.head.link;
         if (var8 == null) {
            return false;
         } else {
            Link var7 = var8;
            if (var8.readIndex == Recycler.LINK_CAPACITY) {
               if (var8.next == null) {
                  return false;
               }

               Head var9 = this.head;
               var7 = var8.next;
               var9.link = var7;
            }

            int var3 = var7.readIndex;
            int var5 = var7.get();
            int var2 = var5 - var3;
            if (var2 == 0) {
               return false;
            } else {
               int var4 = var1.size;
               int var6 = var2 + var4;
               var2 = var5;
               if (var6 > var1.elements.length) {
                  var2 = Math.min(var1.increaseCapacity(var6) + var3 - var4, var5);
               }

               if (var3 != var2) {
                  DefaultHandle[] var11 = var7.elements;

                  for(DefaultHandle[] var10 = var1.elements; var3 < var2; ++var3) {
                     DefaultHandle var12 = var11[var3];
                     if (var12.recycleId == 0) {
                        var12.recycleId = var12.lastRecycledId;
                     } else if (var12.recycleId != var12.lastRecycledId) {
                        throw new IllegalStateException("recycled already");
                     }

                     var11[var3] = null;
                     if (!var1.dropHandle(var12)) {
                        var12.stack = var1;
                        var10[var4] = var12;
                        ++var4;
                     }
                  }

                  if (var2 == Recycler.LINK_CAPACITY && var7.next != null) {
                     this.head.reclaimSpace(Recycler.LINK_CAPACITY);
                     this.head.link = var7.next;
                  }

                  var7.readIndex = var2;
                  if (var1.size == var4) {
                     return false;
                  } else {
                     var1.size = var4;
                     return true;
                  }
               } else {
                  return false;
               }
            }
         }
      }

      static final class Head implements Runnable {
         static final boolean $assertionsDisabled = false;
         private final AtomicInteger availableSharedCapacity;
         Link link;

         Head(AtomicInteger var1) {
            this.availableSharedCapacity = var1;
         }

         static boolean reserveSpace(AtomicInteger var0, int var1) {
            int var2;
            do {
               var2 = var0.get();
               if (var2 < var1) {
                  return false;
               }
            } while(!var0.compareAndSet(var2, var2 - var1));

            return true;
         }

         void reclaimSpace(int var1) {
            this.availableSharedCapacity.addAndGet(var1);
         }

         boolean reserveSpace(int var1) {
            return reserveSpace(this.availableSharedCapacity, var1);
         }

         public void run() {
            for(Link var1 = this.link; var1 != null; var1 = this.link.next) {
               this.reclaimSpace(Recycler.LINK_CAPACITY);
            }

         }
      }

      static final class Link extends AtomicInteger {
         private final DefaultHandle<?>[] elements;
         Link next;
         private int readIndex;

         Link() {
            this.elements = new DefaultHandle[Recycler.LINK_CAPACITY];
         }
      }
   }
}
