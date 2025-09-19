package io.reactivex.processors;

import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.exceptions.MissingBackpressureException;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class BehaviorProcessor<T> extends FlowableProcessor<T> {
   static final BehaviorSubscription[] EMPTY = new BehaviorSubscription[0];
   static final Object[] EMPTY_ARRAY = new Object[0];
   static final BehaviorSubscription[] TERMINATED = new BehaviorSubscription[0];
   long index;
   final ReadWriteLock lock;
   final Lock readLock;
   final AtomicReference<BehaviorSubscription<T>[]> subscribers;
   final AtomicReference<Throwable> terminalEvent;
   final AtomicReference<Object> value;
   final Lock writeLock;

   BehaviorProcessor() {
      this.value = new AtomicReference();
      ReentrantReadWriteLock var1 = new ReentrantReadWriteLock();
      this.lock = var1;
      this.readLock = var1.readLock();
      this.writeLock = var1.writeLock();
      this.subscribers = new AtomicReference(EMPTY);
      this.terminalEvent = new AtomicReference();
   }

   BehaviorProcessor(T var1) {
      this();
      this.value.lazySet(ObjectHelper.requireNonNull(var1, "defaultValue is null"));
   }

   @CheckReturnValue
   public static <T> BehaviorProcessor<T> create() {
      return new BehaviorProcessor();
   }

   @CheckReturnValue
   public static <T> BehaviorProcessor<T> createDefault(T var0) {
      ObjectHelper.requireNonNull(var0, "defaultValue is null");
      return new BehaviorProcessor(var0);
   }

   boolean add(BehaviorSubscription<T> var1) {
      BehaviorSubscription[] var3;
      BehaviorSubscription[] var4;
      do {
         var3 = (BehaviorSubscription[])this.subscribers.get();
         if (var3 == TERMINATED) {
            return false;
         }

         int var2 = var3.length;
         var4 = new BehaviorSubscription[var2 + 1];
         System.arraycopy(var3, 0, var4, 0, var2);
         var4[var2] = var1;
      } while(!this.subscribers.compareAndSet(var3, var4));

      return true;
   }

   public Throwable getThrowable() {
      Object var1 = this.value.get();
      return NotificationLite.isError(var1) ? NotificationLite.getError(var1) : null;
   }

   public T getValue() {
      Object var1 = this.value.get();
      return !NotificationLite.isComplete(var1) && !NotificationLite.isError(var1) ? NotificationLite.getValue(var1) : null;
   }

   @Deprecated
   public Object[] getValues() {
      Object[] var1 = EMPTY_ARRAY;
      Object[] var2 = this.getValues((Object[])var1);
      return var2 == var1 ? new Object[0] : var2;
   }

   @Deprecated
   public T[] getValues(T[] var1) {
      Object var2 = this.value.get();
      if (var2 != null && !NotificationLite.isComplete(var2) && !NotificationLite.isError(var2)) {
         Object var3 = NotificationLite.getValue(var2);
         Object[] var4;
         if (var1.length != 0) {
            var1[0] = var3;
            var4 = var1;
            if (var1.length != 1) {
               var1[1] = null;
               var4 = var1;
            }
         } else {
            var4 = (Object[])Array.newInstance(var1.getClass().getComponentType(), 1);
            var4[0] = var3;
         }

         return var4;
      } else {
         if (var1.length != 0) {
            var1[0] = null;
         }

         return var1;
      }
   }

   public boolean hasComplete() {
      return NotificationLite.isComplete(this.value.get());
   }

   public boolean hasSubscribers() {
      boolean var1;
      if (((BehaviorSubscription[])this.subscribers.get()).length != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasThrowable() {
      return NotificationLite.isError(this.value.get());
   }

   public boolean hasValue() {
      Object var2 = this.value.get();
      boolean var1;
      if (var2 != null && !NotificationLite.isComplete(var2) && !NotificationLite.isError(var2)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean offer(T var1) {
      if (var1 == null) {
         this.onError(new NullPointerException("onNext called with null. Null values are generally not allowed in 2.x operators and sources."));
         return true;
      } else {
         BehaviorSubscription[] var5 = (BehaviorSubscription[])this.subscribers.get();
         int var4 = var5.length;
         byte var3 = 0;

         int var2;
         for(var2 = 0; var2 < var4; ++var2) {
            if (var5[var2].isFull()) {
               return false;
            }
         }

         var1 = NotificationLite.next(var1);
         this.setCurrent(var1);
         var4 = var5.length;

         for(var2 = var3; var2 < var4; ++var2) {
            var5[var2].emitNext(var1, this.index);
         }

         return true;
      }
   }

   public void onComplete() {
      if (this.terminalEvent.compareAndSet((Object)null, ExceptionHelper.TERMINATED)) {
         Object var3 = NotificationLite.complete();
         BehaviorSubscription[] var4 = this.terminate(var3);
         int var2 = var4.length;

         for(int var1 = 0; var1 < var2; ++var1) {
            var4[var1].emitNext(var3, this.index);
         }

      }
   }

   public void onError(Throwable var1) {
      ObjectHelper.requireNonNull(var1, "onError called with null. Null values are generally not allowed in 2.x operators and sources.");
      if (!this.terminalEvent.compareAndSet((Object)null, var1)) {
         RxJavaPlugins.onError(var1);
      } else {
         Object var4 = NotificationLite.error(var1);
         BehaviorSubscription[] var5 = this.terminate(var4);
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var5[var2].emitNext(var4, this.index);
         }

      }
   }

   public void onNext(T var1) {
      ObjectHelper.requireNonNull(var1, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
      if (this.terminalEvent.get() == null) {
         Object var4 = NotificationLite.next(var1);
         this.setCurrent(var4);
         BehaviorSubscription[] var5 = (BehaviorSubscription[])this.subscribers.get();
         int var3 = var5.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var5[var2].emitNext(var4, this.index);
         }

      }
   }

   public void onSubscribe(Subscription var1) {
      if (this.terminalEvent.get() != null) {
         var1.cancel();
      } else {
         var1.request(Long.MAX_VALUE);
      }
   }

   void remove(BehaviorSubscription<T> var1) {
      BehaviorSubscription[] var6;
      BehaviorSubscription[] var7;
      do {
         var7 = (BehaviorSubscription[])this.subscribers.get();
         int var5 = var7.length;
         if (var5 == 0) {
            return;
         }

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

         if (var5 == 1) {
            var6 = EMPTY;
         } else {
            var6 = new BehaviorSubscription[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.subscribers.compareAndSet(var7, var6));

   }

   void setCurrent(Object var1) {
      Lock var2 = this.writeLock;
      var2.lock();
      ++this.index;
      this.value.lazySet(var1);
      var2.unlock();
   }

   protected void subscribeActual(Subscriber<? super T> var1) {
      BehaviorSubscription var2 = new BehaviorSubscription(var1, this);
      var1.onSubscribe(var2);
      if (this.add(var2)) {
         if (var2.cancelled) {
            this.remove(var2);
         } else {
            var2.emitFirst();
         }
      } else {
         Throwable var3 = (Throwable)this.terminalEvent.get();
         if (var3 == ExceptionHelper.TERMINATED) {
            var1.onComplete();
         } else {
            var1.onError(var3);
         }
      }

   }

   int subscriberCount() {
      return ((BehaviorSubscription[])this.subscribers.get()).length;
   }

   BehaviorSubscription<T>[] terminate(Object var1) {
      BehaviorSubscription[] var3 = (BehaviorSubscription[])this.subscribers.get();
      BehaviorSubscription[] var4 = TERMINATED;
      BehaviorSubscription[] var2 = var3;
      if (var3 != var4) {
         var3 = (BehaviorSubscription[])this.subscribers.getAndSet(var4);
         var2 = var3;
         if (var3 != var4) {
            this.setCurrent(var1);
            var2 = var3;
         }
      }

      return var2;
   }

   static final class BehaviorSubscription<T> extends AtomicLong implements Subscription, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {
      private static final long serialVersionUID = 3293175281126227086L;
      volatile boolean cancelled;
      final Subscriber<? super T> downstream;
      boolean emitting;
      boolean fastPath;
      long index;
      boolean next;
      AppendOnlyLinkedArrayList<Object> queue;
      final BehaviorProcessor<T> state;

      BehaviorSubscription(Subscriber<? super T> var1, BehaviorProcessor<T> var2) {
         this.downstream = var1;
         this.state = var2;
      }

      public void cancel() {
         if (!this.cancelled) {
            this.cancelled = true;
            this.state.remove(this);
         }

      }

      void emitFirst() {
         if (!this.cancelled) {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label380: {
               try {
                  if (this.cancelled) {
                     return;
                  }
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break label380;
               }

               try {
                  if (this.next) {
                     return;
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label380;
               }

               Object var35;
               try {
                  BehaviorProcessor var3 = this.state;
                  Lock var2 = var3.readLock;
                  var2.lock();
                  this.index = var3.index;
                  var35 = var3.value.get();
                  var2.unlock();
               } catch (Throwable var31) {
                  var10000 = var31;
                  var10001 = false;
                  break label380;
               }

               boolean var1;
               if (var35 != null) {
                  var1 = true;
               } else {
                  var1 = false;
               }

               try {
                  this.emitting = var1;
                  this.next = true;
               } catch (Throwable var30) {
                  var10000 = var30;
                  var10001 = false;
                  break label380;
               }

               if (var35 != null) {
                  if (this.test(var35)) {
                     return;
                  }

                  this.emitLoop();
               }

               return;
            }

            while(true) {
               Throwable var34 = var10000;

               try {
                  throw var34;
               } catch (Throwable var29) {
                  var10000 = var29;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      void emitLoop() {
         while(!this.cancelled) {
            synchronized(this){}

            Throwable var10000;
            boolean var10001;
            label195: {
               AppendOnlyLinkedArrayList var1;
               try {
                  var1 = this.queue;
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label195;
               }

               if (var1 == null) {
                  label188:
                  try {
                     this.emitting = false;
                     return;
                  } catch (Throwable var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label188;
                  }
               } else {
                  label191: {
                     try {
                        this.queue = null;
                     } catch (Throwable var20) {
                        var10000 = var20;
                        var10001 = false;
                        break label191;
                     }

                     var1.forEachWhile(this);
                     continue;
                  }
               }
            }

            while(true) {
               Throwable var22 = var10000;

               try {
                  throw var22;
               } catch (Throwable var18) {
                  var10000 = var18;
                  var10001 = false;
                  continue;
               }
            }
         }

      }

      void emitNext(Object var1, long var2) {
         if (!this.cancelled) {
            Throwable var10000;
            boolean var10001;
            label604: {
               if (!this.fastPath) {
                  label603: {
                     synchronized(this){}

                     try {
                        if (this.cancelled) {
                           return;
                        }
                     } catch (Throwable var61) {
                        var10000 = var61;
                        var10001 = false;
                        break label604;
                     }

                     try {
                        if (this.index == var2) {
                           return;
                        }
                     } catch (Throwable var59) {
                        var10000 = var59;
                        var10001 = false;
                        break label604;
                     }

                     AppendOnlyLinkedArrayList var5;
                     label601: {
                        try {
                           if (this.emitting) {
                              var5 = this.queue;
                              break label601;
                           }
                        } catch (Throwable var60) {
                           var10000 = var60;
                           var10001 = false;
                           break label604;
                        }

                        try {
                           this.next = true;
                        } catch (Throwable var58) {
                           var10000 = var58;
                           var10001 = false;
                           break label604;
                        }

                        this.fastPath = true;
                        break label603;
                     }

                     AppendOnlyLinkedArrayList var4 = var5;
                     if (var5 == null) {
                        try {
                           var4 = new AppendOnlyLinkedArrayList(4);
                           this.queue = var4;
                        } catch (Throwable var57) {
                           var10000 = var57;
                           var10001 = false;
                           break label604;
                        }
                     }

                     try {
                        var4.add(var1);
                        return;
                     } catch (Throwable var56) {
                        var10000 = var56;
                        var10001 = false;
                        break label604;
                     }
                  }
               }

               this.test(var1);
               return;
            }

            while(true) {
               Throwable var62 = var10000;

               try {
                  throw var62;
               } catch (Throwable var55) {
                  var10000 = var55;
                  var10001 = false;
                  continue;
               }
            }
         }
      }

      public boolean isFull() {
         boolean var1;
         if (this.get() == 0L) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this, var1);
         }

      }

      public boolean test(Object var1) {
         if (this.cancelled) {
            return true;
         } else if (NotificationLite.isComplete(var1)) {
            this.downstream.onComplete();
            return true;
         } else if (NotificationLite.isError(var1)) {
            this.downstream.onError(NotificationLite.getError(var1));
            return true;
         } else {
            long var2 = this.get();
            if (var2 != 0L) {
               this.downstream.onNext(NotificationLite.getValue(var1));
               if (var2 != Long.MAX_VALUE) {
                  this.decrementAndGet();
               }

               return false;
            } else {
               this.cancel();
               this.downstream.onError(new MissingBackpressureException("Could not deliver value due to lack of requests"));
               return true;
            }
         }
      }
   }
}
