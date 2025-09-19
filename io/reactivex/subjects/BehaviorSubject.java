package io.reactivex.subjects;

import io.reactivex.Observer;
import io.reactivex.annotations.CheckReturnValue;
import io.reactivex.disposables.Disposable;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.util.AppendOnlyLinkedArrayList;
import io.reactivex.internal.util.ExceptionHelper;
import io.reactivex.internal.util.NotificationLite;
import io.reactivex.plugins.RxJavaPlugins;
import java.lang.reflect.Array;
import java.util.concurrent.atomic.AtomicReference;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReadWriteLock;
import java.util.concurrent.locks.ReentrantReadWriteLock;

public final class BehaviorSubject<T> extends Subject<T> {
   static final BehaviorDisposable[] EMPTY = new BehaviorDisposable[0];
   private static final Object[] EMPTY_ARRAY = new Object[0];
   static final BehaviorDisposable[] TERMINATED = new BehaviorDisposable[0];
   long index;
   final ReadWriteLock lock;
   final Lock readLock;
   final AtomicReference<BehaviorDisposable<T>[]> subscribers;
   final AtomicReference<Throwable> terminalEvent;
   final AtomicReference<Object> value;
   final Lock writeLock;

   BehaviorSubject() {
      ReentrantReadWriteLock var1 = new ReentrantReadWriteLock();
      this.lock = var1;
      this.readLock = var1.readLock();
      this.writeLock = var1.writeLock();
      this.subscribers = new AtomicReference(EMPTY);
      this.value = new AtomicReference();
      this.terminalEvent = new AtomicReference();
   }

   BehaviorSubject(T var1) {
      this();
      this.value.lazySet(ObjectHelper.requireNonNull(var1, "defaultValue is null"));
   }

   @CheckReturnValue
   public static <T> BehaviorSubject<T> create() {
      return new BehaviorSubject();
   }

   @CheckReturnValue
   public static <T> BehaviorSubject<T> createDefault(T var0) {
      return new BehaviorSubject(var0);
   }

   boolean add(BehaviorDisposable<T> var1) {
      BehaviorDisposable[] var3;
      BehaviorDisposable[] var4;
      do {
         var4 = (BehaviorDisposable[])this.subscribers.get();
         if (var4 == TERMINATED) {
            return false;
         }

         int var2 = var4.length;
         var3 = new BehaviorDisposable[var2 + 1];
         System.arraycopy(var4, 0, var3, 0, var2);
         var3[var2] = var1;
      } while(!this.subscribers.compareAndSet(var4, var3));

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

   public boolean hasObservers() {
      boolean var1;
      if (((BehaviorDisposable[])this.subscribers.get()).length != 0) {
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

   public void onComplete() {
      if (this.terminalEvent.compareAndSet((Object)null, ExceptionHelper.TERMINATED)) {
         Object var3 = NotificationLite.complete();
         BehaviorDisposable[] var4 = this.terminate(var3);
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
         Object var5 = NotificationLite.error(var1);
         BehaviorDisposable[] var4 = this.terminate(var5);
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].emitNext(var5, this.index);
         }

      }
   }

   public void onNext(T var1) {
      ObjectHelper.requireNonNull(var1, "onNext called with null. Null values are generally not allowed in 2.x operators and sources.");
      if (this.terminalEvent.get() == null) {
         var1 = NotificationLite.next(var1);
         this.setCurrent(var1);
         BehaviorDisposable[] var4 = (BehaviorDisposable[])this.subscribers.get();
         int var3 = var4.length;

         for(int var2 = 0; var2 < var3; ++var2) {
            var4[var2].emitNext(var1, this.index);
         }

      }
   }

   public void onSubscribe(Disposable var1) {
      if (this.terminalEvent.get() != null) {
         var1.dispose();
      }

   }

   void remove(BehaviorDisposable<T> var1) {
      BehaviorDisposable[] var6;
      BehaviorDisposable[] var7;
      do {
         var7 = (BehaviorDisposable[])this.subscribers.get();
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
            var6 = new BehaviorDisposable[var5 - 1];
            System.arraycopy(var7, 0, var6, 0, var3);
            System.arraycopy(var7, var3 + 1, var6, var3, var5 - var3 - 1);
         }
      } while(!this.subscribers.compareAndSet(var7, var6));

   }

   void setCurrent(Object var1) {
      this.writeLock.lock();
      ++this.index;
      this.value.lazySet(var1);
      this.writeLock.unlock();
   }

   protected void subscribeActual(Observer<? super T> var1) {
      BehaviorDisposable var2 = new BehaviorDisposable(var1, this);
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
      return ((BehaviorDisposable[])this.subscribers.get()).length;
   }

   BehaviorDisposable<T>[] terminate(Object var1) {
      AtomicReference var3 = this.subscribers;
      BehaviorDisposable[] var2 = TERMINATED;
      BehaviorDisposable[] var4 = (BehaviorDisposable[])var3.getAndSet(var2);
      if (var4 != var2) {
         this.setCurrent(var1);
      }

      return var4;
   }

   static final class BehaviorDisposable<T> implements Disposable, AppendOnlyLinkedArrayList.NonThrowingPredicate<Object> {
      volatile boolean cancelled;
      final Observer<? super T> downstream;
      boolean emitting;
      boolean fastPath;
      long index;
      boolean next;
      AppendOnlyLinkedArrayList<Object> queue;
      final BehaviorSubject<T> state;

      BehaviorDisposable(Observer<? super T> var1, BehaviorSubject<T> var2) {
         this.downstream = var1;
         this.state = var2;
      }

      public void dispose() {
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
                  BehaviorSubject var3 = this.state;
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

      public boolean isDisposed() {
         return this.cancelled;
      }

      public boolean test(Object var1) {
         boolean var2;
         if (!this.cancelled && !NotificationLite.accept(var1, this.downstream)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }
   }
}
