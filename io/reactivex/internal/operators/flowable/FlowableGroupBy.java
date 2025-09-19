package io.reactivex.internal.operators.flowable;

import io.reactivex.Flowable;
import io.reactivex.FlowableSubscriber;
import io.reactivex.exceptions.Exceptions;
import io.reactivex.flowables.GroupedFlowable;
import io.reactivex.functions.Consumer;
import io.reactivex.functions.Function;
import io.reactivex.internal.functions.ObjectHelper;
import io.reactivex.internal.queue.SpscLinkedArrayQueue;
import io.reactivex.internal.subscriptions.BasicIntQueueSubscription;
import io.reactivex.internal.subscriptions.EmptySubscription;
import io.reactivex.internal.subscriptions.SubscriptionHelper;
import io.reactivex.internal.util.BackpressureHelper;
import io.reactivex.plugins.RxJavaPlugins;
import java.util.Iterator;
import java.util.Map;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import java.util.concurrent.atomic.AtomicReference;
import org.reactivestreams.Publisher;
import org.reactivestreams.Subscriber;
import org.reactivestreams.Subscription;

public final class FlowableGroupBy<T, K, V> extends AbstractFlowableWithUpstream<T, GroupedFlowable<K, V>> {
   final int bufferSize;
   final boolean delayError;
   final Function<? super T, ? extends K> keySelector;
   final Function<? super Consumer<Object>, ? extends Map<K, Object>> mapFactory;
   final Function<? super T, ? extends V> valueSelector;

   public FlowableGroupBy(Flowable<T> var1, Function<? super T, ? extends K> var2, Function<? super T, ? extends V> var3, int var4, boolean var5, Function<? super Consumer<Object>, ? extends Map<K, Object>> var6) {
      super(var1);
      this.keySelector = var2;
      this.valueSelector = var3;
      this.bufferSize = var4;
      this.delayError = var5;
      this.mapFactory = var6;
   }

   protected void subscribeActual(Subscriber<? super GroupedFlowable<K, V>> param1) {
      // $FF: Couldn't be decompiled
   }

   static final class EvictionAction<K, V> implements Consumer<GroupedUnicast<K, V>> {
      final Queue<GroupedUnicast<K, V>> evictedGroups;

      EvictionAction(Queue<GroupedUnicast<K, V>> var1) {
         this.evictedGroups = var1;
      }

      public void accept(GroupedUnicast<K, V> var1) {
         this.evictedGroups.offer(var1);
      }
   }

   public static final class GroupBySubscriber<T, K, V> extends BasicIntQueueSubscription<GroupedFlowable<K, V>> implements FlowableSubscriber<T> {
      static final Object NULL_KEY = new Object();
      private static final long serialVersionUID = -3688291656102519502L;
      final int bufferSize;
      final AtomicBoolean cancelled = new AtomicBoolean();
      final boolean delayError;
      boolean done;
      final Subscriber<? super GroupedFlowable<K, V>> downstream;
      Throwable error;
      final Queue<GroupedUnicast<K, V>> evictedGroups;
      volatile boolean finished;
      final AtomicInteger groupCount = new AtomicInteger(1);
      final Map<Object, GroupedUnicast<K, V>> groups;
      final Function<? super T, ? extends K> keySelector;
      boolean outputFused;
      final SpscLinkedArrayQueue<GroupedFlowable<K, V>> queue;
      final AtomicLong requested = new AtomicLong();
      Subscription upstream;
      final Function<? super T, ? extends V> valueSelector;

      public GroupBySubscriber(Subscriber<? super GroupedFlowable<K, V>> var1, Function<? super T, ? extends K> var2, Function<? super T, ? extends V> var3, int var4, boolean var5, Map<Object, GroupedUnicast<K, V>> var6, Queue<GroupedUnicast<K, V>> var7) {
         this.downstream = var1;
         this.keySelector = var2;
         this.valueSelector = var3;
         this.bufferSize = var4;
         this.delayError = var5;
         this.groups = var6;
         this.evictedGroups = var7;
         this.queue = new SpscLinkedArrayQueue(var4);
      }

      private void completeEvictions() {
         if (this.evictedGroups != null) {
            int var1 = 0;

            while(true) {
               GroupedUnicast var2 = (GroupedUnicast)this.evictedGroups.poll();
               if (var2 == null) {
                  if (var1 != 0) {
                     this.groupCount.addAndGet(-var1);
                  }
                  break;
               }

               var2.onComplete();
               ++var1;
            }
         }

      }

      public void cancel() {
         if (this.cancelled.compareAndSet(false, true)) {
            this.completeEvictions();
            if (this.groupCount.decrementAndGet() == 0) {
               this.upstream.cancel();
            }
         }

      }

      public void cancel(K var1) {
         if (var1 == null) {
            var1 = NULL_KEY;
         }

         this.groups.remove(var1);
         if (this.groupCount.decrementAndGet() == 0) {
            this.upstream.cancel();
            if (this.getAndIncrement() == 0) {
               this.queue.clear();
            }
         }

      }

      boolean checkTerminated(boolean var1, boolean var2, Subscriber<?> var3, SpscLinkedArrayQueue<?> var4) {
         if (this.cancelled.get()) {
            var4.clear();
            return true;
         } else {
            if (this.delayError) {
               if (var1 && var2) {
                  Throwable var6 = this.error;
                  if (var6 != null) {
                     var3.onError(var6);
                  } else {
                     var3.onComplete();
                  }

                  return true;
               }
            } else if (var1) {
               Throwable var5 = this.error;
               if (var5 != null) {
                  var4.clear();
                  var3.onError(var5);
                  return true;
               }

               if (var2) {
                  var3.onComplete();
                  return true;
               }
            }

            return false;
         }
      }

      public void clear() {
         this.queue.clear();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            if (this.outputFused) {
               this.drainFused();
            } else {
               this.drainNormal();
            }

         }
      }

      void drainFused() {
         SpscLinkedArrayQueue var5 = this.queue;
         Subscriber var4 = this.downstream;
         int var1 = 1;

         int var2;
         do {
            if (this.cancelled.get()) {
               var5.clear();
               return;
            }

            boolean var3 = this.finished;
            if (var3 && !this.delayError) {
               Throwable var6 = this.error;
               if (var6 != null) {
                  var5.clear();
                  var4.onError(var6);
                  return;
               }
            }

            var4.onNext((Object)null);
            if (var3) {
               Throwable var7 = this.error;
               if (var7 != null) {
                  var4.onError(var7);
               } else {
                  var4.onComplete();
               }

               return;
            }

            var2 = this.addAndGet(-var1);
            var1 = var2;
         } while(var2 != 0);

      }

      void drainNormal() {
         SpscLinkedArrayQueue var11 = this.queue;
         Subscriber var9 = this.downstream;
         int var1 = 1;

         int var2;
         do {
            long var7 = this.requested.get();
            long var5 = 0L;

            while(true) {
               long var12;
               var2 = (var12 = var5 - var7) == 0L ? 0 : (var12 < 0L ? -1 : 1);
               if (var2 == 0) {
                  break;
               }

               boolean var4 = this.finished;
               GroupedFlowable var10 = (GroupedFlowable)var11.poll();
               boolean var3;
               if (var10 == null) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (this.checkTerminated(var4, var3, var9, var11)) {
                  return;
               }

               if (var3) {
                  break;
               }

               var9.onNext(var10);
               ++var5;
            }

            if (var2 == 0 && this.checkTerminated(this.finished, var11.isEmpty(), var9, var11)) {
               return;
            }

            if (var5 != 0L) {
               if (var7 != Long.MAX_VALUE) {
                  this.requested.addAndGet(-var5);
               }

               this.upstream.request(var5);
            }

            var2 = this.addAndGet(-var1);
            var1 = var2;
         } while(var2 != 0);

      }

      public boolean isEmpty() {
         return this.queue.isEmpty();
      }

      public void onComplete() {
         if (!this.done) {
            Iterator var1 = this.groups.values().iterator();

            while(var1.hasNext()) {
               ((GroupedUnicast)var1.next()).onComplete();
            }

            this.groups.clear();
            Queue var2 = this.evictedGroups;
            if (var2 != null) {
               var2.clear();
            }

            this.done = true;
            this.finished = true;
            this.drain();
         }

      }

      public void onError(Throwable var1) {
         if (this.done) {
            RxJavaPlugins.onError(var1);
         } else {
            this.done = true;
            Iterator var2 = this.groups.values().iterator();

            while(var2.hasNext()) {
               ((GroupedUnicast)var2.next()).onError(var1);
            }

            this.groups.clear();
            Queue var3 = this.evictedGroups;
            if (var3 != null) {
               var3.clear();
            }

            this.error = var1;
            this.finished = true;
            this.drain();
         }
      }

      public void onNext(T var1) {
         if (!this.done) {
            SpscLinkedArrayQueue var7 = this.queue;

            Object var5;
            try {
               var5 = this.keySelector.apply(var1);
            } catch (Throwable var13) {
               Exceptions.throwIfFatal(var13);
               this.upstream.cancel();
               this.onError(var13);
               return;
            }

            boolean var2 = false;
            Object var4;
            if (var5 != null) {
               var4 = var5;
            } else {
               var4 = NULL_KEY;
            }

            GroupedUnicast var6 = (GroupedUnicast)this.groups.get(var4);
            GroupedUnicast var3 = var6;
            if (var6 == null) {
               if (this.cancelled.get()) {
                  return;
               }

               var3 = FlowableGroupBy.GroupedUnicast.createWith(var5, this.bufferSize, this, this.delayError);
               this.groups.put(var4, var3);
               this.groupCount.getAndIncrement();
               var2 = true;
            }

            try {
               var1 = ObjectHelper.requireNonNull(this.valueSelector.apply(var1), "The valueSelector returned null");
            } catch (Throwable var12) {
               Exceptions.throwIfFatal(var12);
               this.upstream.cancel();
               this.onError(var12);
               return;
            }

            var3.onNext(var1);
            this.completeEvictions();
            if (var2) {
               var7.offer(var3);
               this.drain();
            }

         }
      }

      public void onSubscribe(Subscription var1) {
         if (SubscriptionHelper.validate(this.upstream, var1)) {
            this.upstream = var1;
            this.downstream.onSubscribe(this);
            var1.request((long)this.bufferSize);
         }

      }

      public GroupedFlowable<K, V> poll() {
         return (GroupedFlowable)this.queue.poll();
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }

      public int requestFusion(int var1) {
         if ((var1 & 2) != 0) {
            this.outputFused = true;
            return 2;
         } else {
            return 0;
         }
      }
   }

   static final class GroupedUnicast<K, T> extends GroupedFlowable<K, T> {
      final State<T, K> state;

      protected GroupedUnicast(K var1, State<T, K> var2) {
         super(var1);
         this.state = var2;
      }

      public static <T, K> GroupedUnicast<K, T> createWith(K var0, int var1, GroupBySubscriber<?, K, T> var2, boolean var3) {
         return new GroupedUnicast(var0, new State(var1, var2, var0, var3));
      }

      public void onComplete() {
         this.state.onComplete();
      }

      public void onError(Throwable var1) {
         this.state.onError(var1);
      }

      public void onNext(T var1) {
         this.state.onNext(var1);
      }

      protected void subscribeActual(Subscriber<? super T> var1) {
         this.state.subscribe(var1);
      }
   }

   static final class State<T, K> extends BasicIntQueueSubscription<T> implements Publisher<T> {
      private static final long serialVersionUID = -3852313036005250360L;
      final AtomicReference<Subscriber<? super T>> actual = new AtomicReference();
      final AtomicBoolean cancelled = new AtomicBoolean();
      final boolean delayError;
      volatile boolean done;
      Throwable error;
      final K key;
      final AtomicBoolean once = new AtomicBoolean();
      boolean outputFused;
      final GroupBySubscriber<?, K, T> parent;
      int produced;
      final SpscLinkedArrayQueue<T> queue;
      final AtomicLong requested = new AtomicLong();

      State(int var1, GroupBySubscriber<?, K, T> var2, K var3, boolean var4) {
         this.queue = new SpscLinkedArrayQueue(var1);
         this.parent = var2;
         this.key = var3;
         this.delayError = var4;
      }

      public void cancel() {
         if (this.cancelled.compareAndSet(false, true)) {
            this.parent.cancel(this.key);
         }

      }

      boolean checkTerminated(boolean var1, boolean var2, Subscriber<? super T> var3, boolean var4) {
         if (this.cancelled.get()) {
            this.queue.clear();
            return true;
         } else {
            if (var1) {
               Throwable var5;
               if (var4) {
                  if (var2) {
                     var5 = this.error;
                     if (var5 != null) {
                        var3.onError(var5);
                     } else {
                        var3.onComplete();
                     }

                     return true;
                  }
               } else {
                  var5 = this.error;
                  if (var5 != null) {
                     this.queue.clear();
                     var3.onError(var5);
                     return true;
                  }

                  if (var2) {
                     var3.onComplete();
                     return true;
                  }
               }
            }

            return false;
         }
      }

      public void clear() {
         this.queue.clear();
      }

      void drain() {
         if (this.getAndIncrement() == 0) {
            if (this.outputFused) {
               this.drainFused();
            } else {
               this.drainNormal();
            }

         }
      }

      void drainFused() {
         SpscLinkedArrayQueue var5 = this.queue;
         Subscriber var4 = (Subscriber)this.actual.get();
         int var1 = 1;

         while(true) {
            if (var4 != null) {
               if (this.cancelled.get()) {
                  var5.clear();
                  return;
               }

               boolean var3 = this.done;
               if (var3 && !this.delayError) {
                  Throwable var6 = this.error;
                  if (var6 != null) {
                     var5.clear();
                     var4.onError(var6);
                     return;
                  }
               }

               var4.onNext((Object)null);
               if (var3) {
                  Throwable var7 = this.error;
                  if (var7 != null) {
                     var4.onError(var7);
                  } else {
                     var4.onComplete();
                  }

                  return;
               }
            }

            int var2 = this.addAndGet(-var1);
            if (var2 == 0) {
               return;
            }

            var1 = var2;
            if (var4 == null) {
               var4 = (Subscriber)this.actual.get();
               var1 = var2;
            }
         }
      }

      void drainNormal() {
         SpscLinkedArrayQueue var11 = this.queue;
         boolean var4 = this.delayError;
         Subscriber var10 = (Subscriber)this.actual.get();
         int var1 = 1;

         while(true) {
            int var2;
            if (var10 != null) {
               long var8 = this.requested.get();
               long var6 = 0L;

               while(true) {
                  long var13;
                  var2 = (var13 = var6 - var8) == 0L ? 0 : (var13 < 0L ? -1 : 1);
                  if (var2 == 0) {
                     break;
                  }

                  boolean var5 = this.done;
                  Object var12 = var11.poll();
                  boolean var3;
                  if (var12 == null) {
                     var3 = true;
                  } else {
                     var3 = false;
                  }

                  if (this.checkTerminated(var5, var3, var10, var4)) {
                     return;
                  }

                  if (var3) {
                     break;
                  }

                  var10.onNext(var12);
                  ++var6;
               }

               if (var2 == 0 && this.checkTerminated(this.done, var11.isEmpty(), var10, var4)) {
                  return;
               }

               if (var6 != 0L) {
                  if (var8 != Long.MAX_VALUE) {
                     this.requested.addAndGet(-var6);
                  }

                  this.parent.upstream.request(var6);
               }
            }

            var2 = this.addAndGet(-var1);
            if (var2 == 0) {
               return;
            }

            var1 = var2;
            if (var10 == null) {
               var10 = (Subscriber)this.actual.get();
               var1 = var2;
            }
         }
      }

      public boolean isEmpty() {
         return this.queue.isEmpty();
      }

      public void onComplete() {
         this.done = true;
         this.drain();
      }

      public void onError(Throwable var1) {
         this.error = var1;
         this.done = true;
         this.drain();
      }

      public void onNext(T var1) {
         this.queue.offer(var1);
         this.drain();
      }

      public T poll() {
         Object var2 = this.queue.poll();
         if (var2 != null) {
            ++this.produced;
            return var2;
         } else {
            int var1 = this.produced;
            if (var1 != 0) {
               this.produced = 0;
               this.parent.upstream.request((long)var1);
            }

            return null;
         }
      }

      public void request(long var1) {
         if (SubscriptionHelper.validate(var1)) {
            BackpressureHelper.add(this.requested, var1);
            this.drain();
         }

      }

      public int requestFusion(int var1) {
         if ((var1 & 2) != 0) {
            this.outputFused = true;
            return 2;
         } else {
            return 0;
         }
      }

      public void subscribe(Subscriber<? super T> var1) {
         if (this.once.compareAndSet(false, true)) {
            var1.onSubscribe(this);
            this.actual.lazySet(var1);
            this.drain();
         } else {
            EmptySubscription.error(new IllegalStateException("Only one Subscriber allowed!"), var1);
         }

      }
   }
}
