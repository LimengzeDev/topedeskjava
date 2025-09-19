package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.Scheduler;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicReference;

public final class ReplaySubject<T> extends Subject<T> {
   static final ReplayDisposable[] EMPTY = new ReplayDisposable[0];
   private static final Object[] EMPTY_ARRAY = new Object[0];
   static final ReplayDisposable[] TERMINATED = new ReplayDisposable[0];
   final ReplayBuffer<T> buffer;
   boolean done;
   final AtomicReference<ReplayDisposable<T>[]> observers;

   ReplaySubject(ReplayBuffer<T> var1) {
      this.buffer = var1;
      this.observers = new AtomicReference(EMPTY);
   }

   @CheckReturnValue
   public static <T> ReplaySubject<T> create() {
      return new ReplaySubject(new UnboundedReplayBuffer(16));
   }

   @CheckReturnValue
   public static <T> ReplaySubject<T> create(int var0) {
      return new ReplaySubject(new UnboundedReplayBuffer(var0));
   }

   static <T> ReplaySubject<T> createUnbounded() {
      return new ReplaySubject(new SizeBoundReplayBuffer(Integer.MAX_VALUE));
   }

   @CheckReturnValue
   public static <T> ReplaySubject<T> createWithSize(int var0) {
      return new ReplaySubject(new SizeBoundReplayBuffer(var0));
   }

   @CheckReturnValue
   public static <T> ReplaySubject<T> createWithTime(long var0, TimeUnit var2, Scheduler var3) {
      return new ReplaySubject(new SizeAndTimeBoundReplayBuffer(Integer.MAX_VALUE, var0, var2, var3));
   }

   @CheckReturnValue
   public static <T> ReplaySubject<T> createWithTimeAndSize(long var0, TimeUnit var2, Scheduler var3, int var4) {
      return new ReplaySubject(new SizeAndTimeBoundReplayBuffer(var4, var0, var2, var3));
   }

   boolean add(ReplayDisposable<T> var1) {
      ReplayDisposable[] var3;
      ReplayDisposable[] var4;
      do {
         var3 = (ReplayDisposable[])this.observers.get();
         if (var3 == TERMINATED) {
            return false;
         }

         int var2 = var3.length;
         var4 = new ReplayDisposable[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.observers.compareAndSet(var3, var4));

      return true;
   }

   public void cleanupBuffer() {
      this.buffer.trimHead();
   }

   public Throwable getThrowable() {
      Object var1 = this.buffer.get();
      return NotificationLite.isError(var1) ? NotificationLite.getError(var1) : null;
   }

   public T getValue() {
      return this.buffer.getValue();
   }

   public Object[] getValues() {
      Object[] var2 = EMPTY_ARRAY;
      Object[] var1 = this.getValues((Object[])var2);
      return var1 == var2 ? new Object[0] : var1;
   }

   public T[] getValues(T[] var1) {
      return this.buffer.getValues(var1);
   }

   public boolean hasComplete() {
      return NotificationLite.isComplete(this.buffer.get());
   }

   public boolean hasObservers() {
      boolean var1;
      if (((ReplayDisposable[])this.observers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasThrowable() {
      return NotificationLite.isError(this.buffer.get());
   }

   public boolean hasValue() {
      boolean var1;
      if (this.buffer.size() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   int observerCount() {
      return ((ReplayDisposable[])this.observers.get()).length;
   }

   public void onComplete() {
      if (!this.done) {
         this.done = true;
         Object var4 = NotificationLite.complete();
         ReplayBuffer var3 = this.buffer;
         var3.addFinal(var4);
         ReplayDisposable[] var5 = this.terminate(var4);
         int var2 = var5.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var3.replay(var5[var1]);
         }

      }
   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      if (this.done) {
         RxJavaPlugins.onError(var1);
      } else {
         this.done = true;
         Object var4 = NotificationLite.error(var1);
         ReplayBuffer var5 = this.buffer;
         var5.addFinal(var4);
         ReplayDisposable[] var6 = this.terminate(var4);
         int var3 = var6.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var5.replay(var6[var2]);
         }

      }
   }

   public void onNext(T var1) {
      ObjectHelper.requireNonNull(var1, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
      if (!this.done) {
         ReplayBuffer var4 = this.buffer;
         var4.add(var1);
         ReplayDisposable[] var5 = (ReplayDisposable[])this.observers.get();
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4.replay(var5[var2]);
         }

      }
   }

   public void onSubscribe(Disposable var1) {
      if (this.done) {
         var1.dispose();
      }

   }

   void remove(ReplayDisposable<T> var1) {
      while(true) {
         ReplayDisposable[] var7 = (ReplayDisposable[])this.observers.get();
         if (var7 != TERMINATED && var7 != EMPTY) {
            int var5 = var7.length;
            byte var4 = -1;
            int var2 = 0;

            int var3;
            while(true) {
               var3 = var4;
               if (var2 >= var5) {
                  break;
               }

               if (var7[var2] == var1) {
                  var3 = var2;
                  break;
               }

               ++var2;
            }

            if (var3 < 0) {
               return;
            }

            ReplayDisposable[] var6;
            if (var5 == 1) {
               var6 = EMPTY;
            } else {
               var6 = new ReplayDisposable[var5 - 1];
               System.arraycopy(var7, 0, var6, 0, var3);
               System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
            }

            if (!this.observers.compareAndSet(var7, var6)) {
               continue;
            }
         }

         return;
      }
   }

   int size() {
      return this.buffer.size();
   }

   protected void subscribeActual(Observer<? super T> var1) {
      ReplayDisposable var2 = new ReplayDisposable(var1, this);
      var1.onSubscribe(var2);
      if (!var2.cancelled) {
         if (this.add(var2) && var2.cancelled) {
            this.remove(var2);
            return;
         }

         this.buffer.replay(var2);
      }

   }

   ReplayDisposable<T>[] terminate(Object var1) {
      return this.buffer.compareAndSet((Object)null, var1) ? (ReplayDisposable[])this.observers.getAndSet(TERMINATED) : TERMINATED;
   }

   static final class Node<T> extends AtomicReference<Node<T>> {
      private static final long serialVersionUID = 6404226426336033100L;
      final T value;

      Node(T var1) {
         this.value = var1;
      }
   }

   interface ReplayBuffer<T> {
      void add(T var1);

      void addFinal(Object var1);

      boolean compareAndSet(Object var1, Object var2);

      Object get();

      T getValue();

      T[] getValues(T[] var1);

      void replay(ReplayDisposable<T> var1);

      int size();

      void trimHead();
   }

   static final class ReplayDisposable<T> extends AtomicInteger implements Disposable {
      private static final long serialVersionUID = 466549804534799122L;
      volatile boolean cancelled;
      final Observer<? super T> downstream;
      Object index;
      final ReplaySubject<T> state;

      ReplayDisposable(Observer<? super T> var1, ReplaySubject<T> var2) {
         this.downstream = var1;
         this.state = var2;
      }

      public void dispose() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.state.remove(this);
         }

      }

      public boolean isDisposed() {
         return this.cancelled;
      }
   }

   static final class SizeAndTimeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
      private static final long serialVersionUID = -8056260896137901749L;
      volatile boolean done;
      volatile TimedNode<Object> head;
      final long maxAge;
      final int maxSize;
      final Scheduler scheduler;
      int size;
      TimedNode<Object> tail;
      final TimeUnit unit;

      SizeAndTimeBoundReplayBuffer(int var1, long var2, TimeUnit var4, Scheduler var5) {
         this.maxSize = ObjectHelper.verifyPositive(var1, "maxSize");
         this.maxAge = ObjectHelper.verifyPositive(var2, "maxAge");
         this.unit = (TimeUnit)ObjectHelper.requireNonNull(var4, "unit is null");
         this.scheduler = (Scheduler)ObjectHelper.requireNonNull(var5, "scheduler is null");
         TimedNode var6 = new TimedNode((Object)null, 0L);
         this.tail = var6;
         this.head = var6;
      }

      public void add(T var1) {
         TimedNode var2 = new TimedNode(var1, this.scheduler.now(this.unit));
         TimedNode var3 = this.tail;
         this.tail = var2;
         ++this.size;
         var3.set(var2);
         this.trim();
      }

      public void addFinal(Object var1) {
         TimedNode var2 = new TimedNode(var1, Long.MAX_VALUE);
         TimedNode var3 = this.tail;
         this.tail = var2;
         ++this.size;
         var3.lazySet(var2);
         this.trimFinal();
         this.done = true;
      }

      TimedNode<Object> getHead() {
         TimedNode var6 = this.head;
         long var3 = this.scheduler.now(this.unit);
         long var1 = this.maxAge;

         TimedNode var7;
         for(TimedNode var5 = (TimedNode)var6.get(); var5 != null && var5.time <= var3 - var1; var5 = var7) {
            var7 = (TimedNode)var5.get();
            var6 = var5;
         }

         return var6;
      }

      public T getValue() {
         TimedNode var5 = this.head;
         TimedNode var6 = null;

         while(true) {
            TimedNode var7 = (TimedNode)var5.get();
            if (var7 == null) {
               long var3 = this.scheduler.now(this.unit);
               long var1 = this.maxAge;
               if (var5.time < var3 - var1) {
                  return null;
               } else {
                  Object var8 = var5.value;
                  if (var8 == null) {
                     return null;
                  } else {
                     return !NotificationLite.isComplete(var8) && !NotificationLite.isError(var8) ? var8 : var6.value;
                  }
               }
            }

            var6 = var5;
            var5 = var7;
         }
      }

      public T[] getValues(T[] var1) {
         TimedNode var7 = this.getHead();
         int var4 = this.size(var7);
         byte var3 = 0;
         Object[] var6;
         if (var4 == 0) {
            var6 = var1;
            if (var1.length != 0) {
               var1[0] = null;
               var6 = var1;
            }
         } else {
            TimedNode var8 = var7;
            int var2 = var3;
            Object[] var5 = var1;
            if (var1.length < var4) {
               var5 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var4);
               var2 = var3;
               var8 = var7;
            }

            while(var2 != var4) {
               var8 = (TimedNode)var8.get();
               var5[var2] = var8.value;
               ++var2;
            }

            var6 = var5;
            if (var5.length > var4) {
               var5[var4] = null;
               var6 = var5;
            }
         }

         return var6;
      }

      public void replay(ReplayDisposable<T> var1) {
         if (var1.getAndIncrement() == 0) {
            Observer var6 = var1.downstream;
            TimedNode var5 = (TimedNode)var1.index;
            TimedNode var4 = var5;
            if (var5 == null) {
               var4 = this.getHead();
            }

            int var2 = 1;

            while(!var1.cancelled) {
               while(!var1.cancelled) {
                  var5 = (TimedNode)var4.get();
                  if (var5 == null) {
                     if (var4.get() == null) {
                        var1.index = var4;
                        int var3 = var1.addAndGet(-var2);
                        var2 = var3;
                        if (var3 == 0) {
                           return;
                        }
                     }
                  } else {
                     Object var7 = var5.value;
                     if (this.done && var5.get() == null) {
                        if (NotificationLite.isComplete(var7)) {
                           var6.onComplete();
                        } else {
                           var6.onError(NotificationLite.getError(var7));
                        }

                        var1.index = null;
                        var1.cancelled = true;
                        return;
                     }

                     var6.onNext(var7);
                     var4 = var5;
                  }
               }

               var1.index = null;
               return;
            }

            var1.index = null;
         }
      }

      public int size() {
         return this.size(this.getHead());
      }

      int size(TimedNode<Object> var1) {
         int var2 = 0;

         int var3;
         while(true) {
            var3 = var2;
            if (var2 == Integer.MAX_VALUE) {
               break;
            }

            TimedNode var4 = (TimedNode)var1.get();
            if (var4 == null) {
               Object var5 = var1.value;
               if (!NotificationLite.isComplete(var5)) {
                  var3 = var2;
                  if (!NotificationLite.isError(var5)) {
                     break;
                  }
               }

               var3 = var2 - 1;
               break;
            }

            ++var2;
            var1 = var4;
         }

         return var3;
      }

      void trim() {
         int var1 = this.size;
         if (var1 > this.maxSize) {
            this.size = var1 - 1;
            this.head = (TimedNode)this.head.get();
         }

         long var4 = this.scheduler.now(this.unit);
         long var2 = this.maxAge;
         TimedNode var6 = this.head;

         while(true) {
            if (this.size <= 1) {
               this.head = var6;
               break;
            }

            TimedNode var7 = (TimedNode)var6.get();
            if (var7 == null) {
               this.head = var6;
               break;
            }

            if (var7.time > var4 - var2) {
               this.head = var6;
               break;
            }

            --this.size;
            var6 = var7;
         }

      }

      void trimFinal() {
         long var1 = this.scheduler.now(this.unit);
         long var3 = this.maxAge;
         TimedNode var5 = this.head;

         while(true) {
            TimedNode var6 = (TimedNode)var5.get();
            if (var6.get() == null) {
               if (var5.value != null) {
                  var6 = new TimedNode((Object)null, 0L);
                  var6.lazySet(var5.get());
                  this.head = var6;
               } else {
                  this.head = var5;
               }
               break;
            }

            if (var6.time > var1 - var3) {
               if (var5.value != null) {
                  var6 = new TimedNode((Object)null, 0L);
                  var6.lazySet(var5.get());
                  this.head = var6;
               } else {
                  this.head = var5;
               }
               break;
            }

            var5 = var6;
         }

      }

      public void trimHead() {
         TimedNode var2 = this.head;
         if (var2.value != null) {
            TimedNode var1 = new TimedNode((Object)null, 0L);
            var1.lazySet(var2.get());
            this.head = var1;
         }

      }
   }

   static final class SizeBoundReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
      private static final long serialVersionUID = 1107649250281456395L;
      volatile boolean done;
      volatile Node<Object> head;
      final int maxSize;
      int size;
      Node<Object> tail;

      SizeBoundReplayBuffer(int var1) {
         this.maxSize = ObjectHelper.verifyPositive(var1, "maxSize");
         Node var2 = new Node((Object)null);
         this.tail = var2;
         this.head = var2;
      }

      public void add(T var1) {
         Node var3 = new Node(var1);
         Node var2 = this.tail;
         this.tail = var3;
         ++this.size;
         var2.set(var3);
         this.trim();
      }

      public void addFinal(Object var1) {
         Node var2 = new Node(var1);
         Node var3 = this.tail;
         this.tail = var2;
         ++this.size;
         var3.lazySet(var2);
         this.trimHead();
         this.done = true;
      }

      public T getValue() {
         Node var1 = this.head;
         Node var2 = null;

         while(true) {
            Node var3 = (Node)var1.get();
            if (var3 == null) {
               Object var4 = var1.value;
               if (var4 == null) {
                  return null;
               } else {
                  return !NotificationLite.isComplete(var4) && !NotificationLite.isError(var4) ? var4 : var2.value;
               }
            }

            var2 = var1;
            var1 = var3;
         }
      }

      public T[] getValues(T[] var1) {
         Node var7 = this.head;
         int var4 = this.size();
         byte var3 = 0;
         Object[] var6;
         if (var4 == 0) {
            var6 = var1;
            if (var1.length != 0) {
               var1[0] = null;
               var6 = var1;
            }
         } else {
            Node var8 = var7;
            int var2 = var3;
            Object[] var5 = var1;
            if (var1.length < var4) {
               var5 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var4);
               var2 = var3;
               var8 = var7;
            }

            while(var2 != var4) {
               var8 = (Node)var8.get();
               var5[var2] = var8.value;
               ++var2;
            }

            var6 = var5;
            if (var5.length > var4) {
               var5[var4] = null;
               var6 = var5;
            }
         }

         return var6;
      }

      public void replay(ReplayDisposable<T> var1) {
         if (var1.getAndIncrement() == 0) {
            Observer var6 = var1.downstream;
            Node var5 = (Node)var1.index;
            Node var4 = var5;
            if (var5 == null) {
               var4 = this.head;
            }

            int var2 = 1;

            while(!var1.cancelled) {
               var5 = (Node)var4.get();
               if (var5 == null) {
                  if (var4.get() == null) {
                     var1.index = var4;
                     int var3 = var1.addAndGet(-var2);
                     var2 = var3;
                     if (var3 == 0) {
                        return;
                     }
                  }
               } else {
                  Object var7 = var5.value;
                  if (this.done && var5.get() == null) {
                     if (NotificationLite.isComplete(var7)) {
                        var6.onComplete();
                     } else {
                        var6.onError(NotificationLite.getError(var7));
                     }

                     var1.index = null;
                     var1.cancelled = true;
                     return;
                  }

                  var6.onNext(var7);
                  var4 = var5;
               }
            }

            var1.index = null;
         }
      }

      public int size() {
         Node var3 = this.head;
         int var1 = 0;

         int var2;
         while(true) {
            var2 = var1;
            if (var1 == Integer.MAX_VALUE) {
               break;
            }

            Node var4 = (Node)var3.get();
            if (var4 == null) {
               Object var5 = var3.value;
               if (!NotificationLite.isComplete(var5)) {
                  var2 = var1;
                  if (!NotificationLite.isError(var5)) {
                     break;
                  }
               }

               var2 = var1 - 1;
               break;
            }

            ++var1;
            var3 = var4;
         }

         return var2;
      }

      void trim() {
         int var1 = this.size;
         if (var1 > this.maxSize) {
            this.size = var1 - 1;
            this.head = (Node)this.head.get();
         }

      }

      public void trimHead() {
         Node var1 = this.head;
         if (var1.value != null) {
            Node var2 = new Node((Object)null);
            var2.lazySet(var1.get());
            this.head = var2;
         }

      }
   }

   static final class TimedNode<T> extends AtomicReference<TimedNode<T>> {
      private static final long serialVersionUID = 6404226426336033100L;
      final long time;
      final T value;

      TimedNode(T var1, long var2) {
         this.value = var1;
         this.time = var2;
      }
   }

   static final class UnboundedReplayBuffer<T> extends AtomicReference<Object> implements ReplayBuffer<T> {
      private static final long serialVersionUID = -733876083048047795L;
      final List<Object> buffer;
      volatile boolean done;
      volatile int size;

      UnboundedReplayBuffer(int var1) {
         this.buffer = new ArrayList(ObjectHelper.verifyPositive(var1, "capacityHint"));
      }

      public void add(T var1) {
         this.buffer.add(var1);
         ++this.size;
      }

      public void addFinal(Object var1) {
         this.buffer.add(var1);
         this.trimHead();
         ++this.size;
         this.done = true;
      }

      public T getValue() {
         int var1 = this.size;
         if (var1 != 0) {
            List var3 = this.buffer;
            Object var2 = var3.get(var1 - 1);
            if (!NotificationLite.isComplete(var2) && !NotificationLite.isError(var2)) {
               return var2;
            } else {
               return var1 == 1 ? null : var3.get(var1 - 2);
            }
         } else {
            return null;
         }
      }

      public T[] getValues(T[] var1) {
         int var3 = this.size;
         byte var4 = 0;
         if (var3 == 0) {
            if (var1.length != 0) {
               var1[0] = null;
            }

            return var1;
         } else {
            int var2;
            List var6;
            label39: {
               var6 = this.buffer;
               Object var5 = var6.get(var3 - 1);
               if (!NotificationLite.isComplete(var5)) {
                  var2 = var3;
                  if (!NotificationLite.isError(var5)) {
                     break label39;
                  }
               }

               --var3;
               var2 = var3;
               if (var3 == 0) {
                  if (var1.length != 0) {
                     var1[0] = null;
                  }

                  return var1;
               }
            }

            var3 = var4;
            Object[] var7 = var1;
            if (var1.length < var2) {
               var7 = (Object[])Array.newInstance(var1.getClass().getComponentType(), var2);
               var3 = var4;
            }

            while(var3 < var2) {
               var7[var3] = var6.get(var3);
               ++var3;
            }

            if (var7.length > var2) {
               var7[var2] = null;
            }

            return var7;
         }
      }

      public void replay(ReplayDisposable<T> var1) {
         if (var1.getAndIncrement() == 0) {
            List var7 = this.buffer;
            Observer var8 = var1.downstream;
            Integer var9 = (Integer)var1.index;
            int var2 = 0;
            if (var9 != null) {
               var2 = var9;
            } else {
               var1.index = 0;
            }

            int var3 = 1;
            int var4 = var2;
            var2 = var3;

            while(!var1.cancelled) {
               for(int var5 = this.size; var5 != var4; var5 = var3) {
                  if (var1.cancelled) {
                     var1.index = null;
                     return;
                  }

                  Object var10 = var7.get(var4);
                  var3 = var5;
                  if (this.done) {
                     int var6 = var4 + 1;
                     var3 = var5;
                     if (var6 == var5) {
                        var5 = this.size;
                        var3 = var5;
                        if (var6 == var5) {
                           if (NotificationLite.isComplete(var10)) {
                              var8.onComplete();
                           } else {
                              var8.onError(NotificationLite.getError(var10));
                           }

                           var1.index = null;
                           var1.cancelled = true;
                           return;
                        }
                     }
                  }

                  var8.onNext(var10);
                  ++var4;
               }

               if (var4 == this.size) {
                  var1.index = var4;
                  var3 = var1.addAndGet(-var2);
                  var2 = var3;
                  if (var3 == 0) {
                     return;
                  }
               }
            }

            var1.index = null;
         }
      }

      public int size() {
         int var1 = this.size;
         if (var1 != 0) {
            List var3 = this.buffer;
            int var2 = var1 - 1;
            Object var4 = var3.get(var2);
            return !NotificationLite.isComplete(var4) && !NotificationLite.isError(var4) ? var1 : var2;
         } else {
            return 0;
         }
      }

      public void trimHead() {
      }
   }
}
