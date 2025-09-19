package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.AtomicThrowable;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Callable;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableBufferBoundary<T, U extends Collection<? super T>, Open, Close> extends AbstractFlowableWithUpstream<T, U> {
   final Function<? super Open, ? extends Publisher<? extends Close>> bufferClose;
   final Publisher<? extends Open> bufferOpen;
   final Callable<U> bufferSupplier;

   public FlowableBufferBoundary(Flowable<T> var1, Publisher<? extends Open> var2, Function<? super Open, ? extends Publisher<? extends Close>> var3, Callable<U> var4) {
      super(var1);
      this.bufferOpen = var2;
      this.bufferClose = var3;
      this.bufferSupplier = var4;
   }

   protected void subscribeActual(Subscriber<? super U> var1) {
      BufferBoundarySubscriber var2 = new BufferBoundarySubscriber(var1, this.bufferOpen, this.bufferClose, this.bufferSupplier);
      var1.onSubscribe(var2);
      this.source.subscribe((FlowableSubscriber)var2);
   }

   static final class BufferBoundarySubscriber<T, C extends Collection<? super T>, Open, Close> extends AtomicInteger implements FlowableSubscriber<T>, Subscription {
      private static final long serialVersionUID = -8466418554264089604L;
      final Function<? super Open, ? extends Publisher<? extends Close>> bufferClose;
      final Publisher<? extends Open> bufferOpen;
      final Callable<C> bufferSupplier;
      Map<Long, C> buffers;
      volatile boolean cancelled;
      volatile boolean done;
      final Subscriber<? super C> downstream;
      long emitted;
      final AtomicThrowable errors;
      long index;
      final SpscLinkedArrayQueue<C> queue;
      final AtomicLong requested;
      final CompositeDisposable subscribers;
      final AtomicReference<Subscription> upstream;

      BufferBoundarySubscriber(Subscriber<? super C> var1, Publisher<? extends Open> var2, Function<? super Open, ? extends Publisher<? extends Close>> var3, Callable<C> var4) {
         this.downstream = var1;
         this.bufferSupplier = var4;
         this.bufferOpen = var2;
         this.bufferClose = var3;
         this.queue = new SpscLinkedArrayQueue(Flowable.bufferSize());
         this.subscribers = new CompositeDisposable();
         this.requested = new AtomicLong();
         this.upstream = new AtomicReference();
         this.buffers = new LinkedHashMap();
         this.errors = new AtomicThrowable();
      }

      void boundaryError(Disposable var1, Throwable var2) {
         SubscriptionHelper.cancel(this.upstream);
         this.subscribers.delete(var1);
         this.onError(var2);
      }

      public void cancel() {
         // $FF: Couldn't be decompiled
      }

      void close(BufferCloseSubscriber<T, C> var1, long var2) {
         this.subscribers.delete(var1);
         boolean var4;
         if (this.subscribers.size() == 0) {
            SubscriptionHelper.cancel(this.upstream);
            var4 = true;
         } else {
            var4 = false;
         }

         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label221: {
            Map var25;
            try {
               var25 = this.buffers;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label221;
            }

            if (var25 == null) {
               label214:
               try {
                  return;
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label214;
               }
            } else {
               label226: {
                  try {
                     this.queue.offer(var25.remove(var2));
                  } catch (Throwable var23) {
                     var10000 = var23;
                     var10001 = false;
                     break label226;
                  }

                  if (var4) {
                     this.done = true;
                  }

                  this.drain();
                  return;
               }
            }
         }

         while(true) {
            Throwable var26 = var10000;

            try {
               throw var26;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            long var4 = this.emitted;
            Subscriber var9 = this.downstream;
            SpscLinkedArrayQueue var11 = this.queue;
            int var1 = 1;

            int var12;
            do {
               long var6 = this.requested.get();

               int var3;
               while(true) {
                  long var13;
                  var3 = (var13 = var4 - var6) == 0L ? 0 : (var13 < 0L ? -1 : 1);
                  if (var3 == 0) {
                     break;
                  }

                  if (this.cancelled) {
                     var11.clear();
                     return;
                  }

                  boolean var8 = this.done;
                  if (var8 && this.errors.get() != null) {
                     var11.clear();
                     var9.onError(this.errors.terminate());
                     return;
                  }

                  Collection var10 = (Collection)var11.poll();
                  boolean var2;
                  if (var10 == null) {
                     var2 = true;
                  } else {
                     var2 = false;
                  }

                  if (var8 && var2) {
                     var9.onComplete();
                     return;
                  }

                  if (var2) {
                     break;
                  }

                  var9.onNext(var10);
                  ++var4;
               }

               if (var3 == 0) {
                  if (this.cancelled) {
                     var11.clear();
                     return;
                  }

                  if (this.done) {
                     if (this.errors.get() != null) {
                        var11.clear();
                        var9.onError(this.errors.terminate());
                        return;
                     }

                     if (var11.isEmpty()) {
                        var9.onComplete();
                        return;
                     }
                  }
               }

               this.emitted = var4;
               var12 = this.addAndGet(-var1);
               var1 = var12;
            } while(var12 != 0);

         }
      }

      public void onComplete() {
         this.subscribers.dispose();
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label361: {
            Map var1;
            try {
               var1 = this.buffers;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label361;
            }

            if (var1 == null) {
               label344:
               try {
                  return;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label344;
               }
            } else {
               label365: {
                  Iterator var45;
                  try {
                     var45 = var1.values().iterator();
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label365;
                  }

                  while(true) {
                     try {
                        if (!var45.hasNext()) {
                           break;
                        }

                        Collection var2 = (Collection)var45.next();
                        this.queue.offer(var2);
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label365;
                     }
                  }

                  try {
                     this.buffers = null;
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label365;
                  }

                  this.done = true;
                  this.drain();
                  return;
               }
            }
         }

         while(true) {
            Throwable var46 = var10000;

            try {
               throw var46;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      }

      public void onError(Throwable param1) {
         // $FF: Couldn't be decompiled
      }

      public void onNext(T var1) {
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label348: {
            Map var2;
            try {
               var2 = this.buffers;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label348;
            }

            if (var2 == null) {
               label332:
               try {
                  return;
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break label332;
               }
            } else {
               label352: {
                  Iterator var46;
                  try {
                     var46 = var2.values().iterator();
                  } catch (Throwable var42) {
                     var10000 = var42;
                     var10001 = false;
                     break label352;
                  }

                  while(true) {
                     try {
                        if (!var46.hasNext()) {
                           break;
                        }

                        ((Collection)var46.next()).add(var1);
                     } catch (Throwable var43) {
                        var10000 = var43;
                        var10001 = false;
                        break label352;
                     }
                  }

                  label334:
                  try {
                     return;
                  } catch (Throwable var41) {
                     var10000 = var41;
                     var10001 = false;
                     break label334;
                  }
               }
            }
         }

         while(true) {
            Throwable var45 = var10000;

            try {
               throw var45;
            } catch (Throwable var39) {
               var10000 = var39;
               var10001 = false;
               continue;
            }
         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.setOnce(this.upstream, var1)) {
            BufferOpenSubscriber var2 = new BufferOpenSubscriber(this);
            this.subscribers.add(var2);
            this.bufferOpen.subscribe(var2);
            var1.request(Long.MAX_VALUE);
         }

      }

      void open(Open var1) {
         Collection var4;
         Publisher var36;
         try {
            var4 = (Collection)ObjectHelper.requireNonNull(this.bufferSupplier.call(), "The bufferSupplier returned a null Collection");
            var36 = (Publisher)ObjectHelper.requireNonNull(this.bufferClose.apply(var1), "The bufferClose returned a null Publisher");
         } catch (Throwable var31) {
            Exceptions.throwIfFatal(var31);
            SubscriptionHelper.cancel(this.upstream);
            this.onError(var31);
            return;
         }

         long var2 = (long)(this.index++);
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         label231: {
            Map var5;
            try {
               var5 = this.buffers;
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label231;
            }

            if (var5 == null) {
               label224:
               try {
                  return;
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label224;
               }
            } else {
               label227: {
                  try {
                     var5.put(var2, var4);
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label227;
                  }

                  BufferCloseSubscriber var38 = new BufferCloseSubscriber(this, var2);
                  this.subscribers.add(var38);
                  var36.subscribe(var38);
                  return;
               }
            }
         }

         while(true) {
            Throwable var37 = var10000;

            try {
               throw var37;
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               continue;
            }
         }
      }

      void openComplete(BufferOpenSubscriber<Open> var1) {
         this.subscribers.delete(var1);
         if (this.subscribers.size() == 0) {
            SubscriptionHelper.cancel(this.upstream);
            this.done = true;
            this.drain();
         }

      }

      public void request(long var1) {
         BackpressureHelper.add(this.requested, var1);
         this.drain();
      }

      static final class BufferOpenSubscriber<Open> extends AtomicReference<Subscription> implements FlowableSubscriber<Open>, Disposable {
         private static final long serialVersionUID = -8498650778633225126L;
         final BufferBoundarySubscriber<?, ?, Open, ?> parent;

         BufferOpenSubscriber(BufferBoundarySubscriber<?, ?, Open, ?> var1) {
            this.parent = var1;
         }

         public void dispose() {
            SubscriptionHelper.cancel(this);
         }

         public boolean isDisposed() {
            boolean var1;
            if (this.get() == SubscriptionHelper.CANCELLED) {
               var1 = true;
            } else {
               var1 = false;
            }

            return var1;
         }

         public void onComplete() {
            this.lazySet(SubscriptionHelper.CANCELLED);
            this.parent.openComplete(this);
         }

         public void onError(Throwable var1) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            this.parent.boundaryError(this, var1);
         }

         public void onNext(Open var1) {
            this.parent.open(var1);
         }

         public void onSubscribe(Subscription var1) {
            SubscriptionHelper.setOnce(this, var1, Long.MAX_VALUE);
         }
      }
   }

   static final class BufferCloseSubscriber<T, C extends Collection<? super T>> extends AtomicReference<Subscription> implements FlowableSubscriber<Object>, Disposable {
      private static final long serialVersionUID = -8498650778633225126L;
      final long index;
      final BufferBoundarySubscriber<T, C, ?, ?> parent;

      BufferCloseSubscriber(BufferBoundarySubscriber<T, C, ?, ?> var1, long var2) {
         this.parent = var1;
         this.index = var2;
      }

      public void dispose() {
         SubscriptionHelper.cancel(this);
      }

      public boolean isDisposed() {
         boolean var1;
         if (this.get() == SubscriptionHelper.CANCELLED) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public void onComplete() {
         if (this.get() != SubscriptionHelper.CANCELLED) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            this.parent.close(this, this.index);
         }

      }

      public void onError(Throwable var1) {
         if (this.get() != SubscriptionHelper.CANCELLED) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            this.parent.boundaryError(this, var1);
         } else {
            RxJavaPlugins.onError(var1);
         }

      }

      public void onNext(Object var1) {
         Subscription var2 = (Subscription)this.get();
         if (var2 != SubscriptionHelper.CANCELLED) {
            this.lazySet(SubscriptionHelper.CANCELLED);
            var2.cancel();
            this.parent.close(this, this.index);
         }

      }

      public void onSubscribe(Subscription var1) {
         SubscriptionHelper.setOnce(this, var1, Long.MAX_VALUE);
      }
   }
}
