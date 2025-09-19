package com.google.common.util.concurrent;

import com.google.common.base.Function;
import com.google.common.base.MoreObjects;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicInteger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

public final class Futures extends GwtFuturesCatchingSpecialization {
   private Futures() {
   }

   public static <V> void addCallback(ListenableFuture<V> var0, FutureCallback<? super V> var1, Executor var2) {
      Preconditions.checkNotNull(var1);
      var0.addListener(new CallbackListener(var0, var1), var2);
   }

   public static <V> ListenableFuture<List<V>> allAsList(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new CollectionFuture.ListFuture(ImmutableList.copyOf(var0), true);
   }

   @SafeVarargs
   public static <V> ListenableFuture<List<V>> allAsList(ListenableFuture<? extends V>... var0) {
      return new CollectionFuture.ListFuture(ImmutableList.copyOf((Object[])var0), true);
   }

   public static <V, X extends Throwable> ListenableFuture<V> catching(ListenableFuture<? extends V> var0, Class<X> var1, Function<? super X, ? extends V> var2, Executor var3) {
      return AbstractCatchingFuture.create(var0, var1, var2, var3);
   }

   public static <V, X extends Throwable> ListenableFuture<V> catchingAsync(ListenableFuture<? extends V> var0, Class<X> var1, AsyncFunction<? super X, ? extends V> var2, Executor var3) {
      return AbstractCatchingFuture.create(var0, var1, var2, var3);
   }

   public static <V, X extends Exception> V getChecked(Future<V> var0, Class<X> var1) throws X {
      return FuturesGetChecked.getChecked(var0, var1);
   }

   public static <V, X extends Exception> V getChecked(Future<V> var0, Class<X> var1, long var2, TimeUnit var4) throws X {
      return FuturesGetChecked.getChecked(var0, var1, var2, var4);
   }

   public static <V> V getDone(Future<V> var0) throws ExecutionException {
      Preconditions.checkState(var0.isDone(), "Future was expected to be done: %s", var0);
      return Uninterruptibles.getUninterruptibly(var0);
   }

   public static <V> V getUnchecked(Future<V> var0) {
      Preconditions.checkNotNull(var0);

      try {
         Object var2 = Uninterruptibles.getUninterruptibly(var0);
         return var2;
      } catch (ExecutionException var1) {
         wrapAndThrowUnchecked(var1.getCause());
         throw new AssertionError();
      }
   }

   public static <V> ListenableFuture<V> immediateCancelledFuture() {
      return new ImmediateFuture.ImmediateCancelledFuture();
   }

   public static <V> ListenableFuture<V> immediateFailedFuture(Throwable var0) {
      Preconditions.checkNotNull(var0);
      return new ImmediateFuture.ImmediateFailedFuture(var0);
   }

   public static <V> ListenableFuture<V> immediateFuture(@NullableDecl V var0) {
      return var0 == null ? ImmediateFuture.ImmediateSuccessfulFuture.NULL : new ImmediateFuture.ImmediateSuccessfulFuture(var0);
   }

   public static <T> ImmutableList<ListenableFuture<T>> inCompletionOrder(Iterable<? extends ListenableFuture<? extends T>> var0) {
      Object var5;
      if (var0 instanceof Collection) {
         var5 = (Collection)var0;
      } else {
         var5 = ImmutableList.copyOf(var0);
      }

      ListenableFuture[] var6 = (ListenableFuture[])((Collection)var5).toArray(new ListenableFuture[((Collection)var5).size()]);
      InCompletionOrderState var3 = new InCompletionOrderState(var6);
      ImmutableList.Builder var4 = ImmutableList.builder();
      byte var2 = 0;

      int var1;
      for(var1 = 0; var1 < var6.length; ++var1) {
         var4.add((Object)(new InCompletionOrderFuture(var3)));
      }

      ImmutableList var7 = var4.build();

      for(var1 = var2; var1 < var6.length; ++var1) {
         var6[var1].addListener(new Runnable(var3, var7, var1) {
            final ImmutableList val$delegates;
            final int val$localI;
            final InCompletionOrderState val$state;

            {
               this.val$state = var1;
               this.val$delegates = var2;
               this.val$localI = var3;
            }

            public void run() {
               this.val$state.recordInputCompletion(this.val$delegates, this.val$localI);
            }
         }, MoreExecutors.directExecutor());
      }

      return var7;
   }

   public static <I, O> Future<O> lazyTransform(Future<I> var0, Function<? super I, ? extends O> var1) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      return new Future<O>(var0, var1) {
         final Function val$function;
         final Future val$input;

         {
            this.val$input = var1;
            this.val$function = var2;
         }

         private O applyTransformation(I var1) throws ExecutionException {
            try {
               var1 = this.val$function.apply(var1);
               return var1;
            } catch (Throwable var3) {
               throw new ExecutionException(var3);
            }
         }

         public boolean cancel(boolean var1) {
            return this.val$input.cancel(var1);
         }

         public O get() throws InterruptedException, ExecutionException {
            return this.applyTransformation(this.val$input.get());
         }

         public O get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
            return this.applyTransformation(this.val$input.get(var1, var3));
         }

         public boolean isCancelled() {
            return this.val$input.isCancelled();
         }

         public boolean isDone() {
            return this.val$input.isDone();
         }
      };
   }

   public static <V> ListenableFuture<V> nonCancellationPropagating(ListenableFuture<V> var0) {
      if (var0.isDone()) {
         return var0;
      } else {
         NonCancellationPropagatingFuture var1 = new NonCancellationPropagatingFuture(var0);
         var0.addListener(var1, MoreExecutors.directExecutor());
         return var1;
      }
   }

   public static <O> ListenableFuture<O> scheduleAsync(AsyncCallable<O> var0, long var1, TimeUnit var3, ScheduledExecutorService var4) {
      TrustedListenableFutureTask var5 = TrustedListenableFutureTask.create(var0);
      var5.addListener(new Runnable(var4.schedule(var5, var1, var3)) {
         final Future val$scheduled;

         {
            this.val$scheduled = var1;
         }

         public void run() {
            this.val$scheduled.cancel(false);
         }
      }, MoreExecutors.directExecutor());
      return var5;
   }

   public static <O> ListenableFuture<O> submitAsync(AsyncCallable<O> var0, Executor var1) {
      TrustedListenableFutureTask var2 = TrustedListenableFutureTask.create(var0);
      var1.execute(var2);
      return var2;
   }

   public static <V> ListenableFuture<List<V>> successfulAsList(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new CollectionFuture.ListFuture(ImmutableList.copyOf(var0), false);
   }

   @SafeVarargs
   public static <V> ListenableFuture<List<V>> successfulAsList(ListenableFuture<? extends V>... var0) {
      return new CollectionFuture.ListFuture(ImmutableList.copyOf((Object[])var0), false);
   }

   public static <I, O> ListenableFuture<O> transform(ListenableFuture<I> var0, Function<? super I, ? extends O> var1, Executor var2) {
      return AbstractTransformFuture.create(var0, var1, var2);
   }

   public static <I, O> ListenableFuture<O> transformAsync(ListenableFuture<I> var0, AsyncFunction<? super I, ? extends O> var1, Executor var2) {
      return AbstractTransformFuture.create(var0, var1, var2);
   }

   public static <V> FutureCombiner<V> whenAllComplete(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new FutureCombiner(false, ImmutableList.copyOf(var0));
   }

   @SafeVarargs
   public static <V> FutureCombiner<V> whenAllComplete(ListenableFuture<? extends V>... var0) {
      return new FutureCombiner(false, ImmutableList.copyOf((Object[])var0));
   }

   public static <V> FutureCombiner<V> whenAllSucceed(Iterable<? extends ListenableFuture<? extends V>> var0) {
      return new FutureCombiner(true, ImmutableList.copyOf(var0));
   }

   @SafeVarargs
   public static <V> FutureCombiner<V> whenAllSucceed(ListenableFuture<? extends V>... var0) {
      return new FutureCombiner(true, ImmutableList.copyOf((Object[])var0));
   }

   public static <V> ListenableFuture<V> withTimeout(ListenableFuture<V> var0, long var1, TimeUnit var3, ScheduledExecutorService var4) {
      return var0.isDone() ? var0 : TimeoutFuture.create(var0, var1, var3, var4);
   }

   private static void wrapAndThrowUnchecked(Throwable var0) {
      if (var0 instanceof Error) {
         throw new ExecutionError((Error)var0);
      } else {
         throw new UncheckedExecutionException(var0);
      }
   }

   private static final class CallbackListener<V> implements Runnable {
      final FutureCallback<? super V> callback;
      final Future<V> future;

      CallbackListener(Future<V> var1, FutureCallback<? super V> var2) {
         this.future = var1;
         this.callback = var2;
      }

      public void run() {
         Object var1;
         label16: {
            try {
               var1 = Futures.getDone(this.future);
               break label16;
            } catch (ExecutionException var2) {
               this.callback.onFailure(var2.getCause());
               return;
            } catch (RuntimeException var3) {
               var1 = var3;
            } catch (Error var4) {
               var1 = var4;
            }

            this.callback.onFailure((Throwable)var1);
            return;
         }

         this.callback.onSuccess(var1);
      }

      public String toString() {
         return MoreObjects.toStringHelper(this).addValue(this.callback).toString();
      }
   }

   public static final class FutureCombiner<V> {
      private final boolean allMustSucceed;
      private final ImmutableList<ListenableFuture<? extends V>> futures;

      private FutureCombiner(boolean var1, ImmutableList<ListenableFuture<? extends V>> var2) {
         this.allMustSucceed = var1;
         this.futures = var2;
      }

      // $FF: synthetic method
      FutureCombiner(boolean var1, ImmutableList var2, Object var3) {
         this(var1, var2);
      }

      public <C> ListenableFuture<C> call(Callable<C> var1, Executor var2) {
         return new CombinedFuture(this.futures, this.allMustSucceed, var2, var1);
      }

      public <C> ListenableFuture<C> callAsync(AsyncCallable<C> var1, Executor var2) {
         return new CombinedFuture(this.futures, this.allMustSucceed, var2, var1);
      }

      public ListenableFuture<?> run(Runnable var1, Executor var2) {
         return this.call(new Callable<Void>(this, var1) {
            final FutureCombiner this$0;
            final Runnable val$combiner;

            {
               this.this$0 = var1;
               this.val$combiner = var2;
            }

            public Void call() throws Exception {
               this.val$combiner.run();
               return null;
            }
         }, var2);
      }
   }

   private static final class InCompletionOrderFuture<T> extends AbstractFuture<T> {
      private InCompletionOrderState<T> state;

      private InCompletionOrderFuture(InCompletionOrderState<T> var1) {
         this.state = var1;
      }

      // $FF: synthetic method
      InCompletionOrderFuture(InCompletionOrderState var1, Object var2) {
         this(var1);
      }

      protected void afterDone() {
         this.state = null;
      }

      public boolean cancel(boolean var1) {
         InCompletionOrderState var2 = this.state;
         if (super.cancel(var1)) {
            var2.recordOutputCancellation(var1);
            return true;
         } else {
            return false;
         }
      }

      protected String pendingToString() {
         InCompletionOrderState var2 = this.state;
         if (var2 != null) {
            StringBuilder var1 = new StringBuilder();
            var1.append("inputCount=[");
            var1.append(var2.inputFutures.length);
            var1.append("], remaining=[");
            var1.append(var2.incompleteOutputCount.get());
            var1.append("]");
            return var1.toString();
         } else {
            return null;
         }
      }
   }

   private static final class InCompletionOrderState<T> {
      private volatile int delegateIndex;
      private final AtomicInteger incompleteOutputCount;
      private final ListenableFuture<? extends T>[] inputFutures;
      private boolean shouldInterrupt;
      private boolean wasCancelled;

      private InCompletionOrderState(ListenableFuture<? extends T>[] var1) {
         this.wasCancelled = false;
         this.shouldInterrupt = true;
         this.delegateIndex = 0;
         this.inputFutures = var1;
         this.incompleteOutputCount = new AtomicInteger(var1.length);
      }

      // $FF: synthetic method
      InCompletionOrderState(ListenableFuture[] var1, Object var2) {
         this(var1);
      }

      private void recordCompletion() {
         if (this.incompleteOutputCount.decrementAndGet() == 0 && this.wasCancelled) {
            ListenableFuture[] var3 = this.inputFutures;
            int var2 = var3.length;

            for(int var1 = 0; var1 < var2; ++var1) {
               ListenableFuture var4 = var3[var1];
               if (var4 != null) {
                  var4.cancel(this.shouldInterrupt);
               }
            }
         }

      }

      private void recordInputCompletion(ImmutableList<AbstractFuture<T>> var1, int var2) {
         ListenableFuture[] var3 = this.inputFutures;
         ListenableFuture var4 = var3[var2];
         var3[var2] = null;

         for(var2 = this.delegateIndex; var2 < var1.size(); ++var2) {
            if (((AbstractFuture)var1.get(var2)).setFuture(var4)) {
               this.recordCompletion();
               this.delegateIndex = var2 + 1;
               return;
            }
         }

         this.delegateIndex = var1.size();
      }

      private void recordOutputCancellation(boolean var1) {
         this.wasCancelled = true;
         if (!var1) {
            this.shouldInterrupt = false;
         }

         this.recordCompletion();
      }
   }

   private static final class NonCancellationPropagatingFuture<V> extends AbstractFuture.TrustedFuture<V> implements Runnable {
      private ListenableFuture<V> delegate;

      NonCancellationPropagatingFuture(ListenableFuture<V> var1) {
         this.delegate = var1;
      }

      protected void afterDone() {
         this.delegate = null;
      }

      protected String pendingToString() {
         ListenableFuture var2 = this.delegate;
         if (var2 != null) {
            StringBuilder var1 = new StringBuilder();
            var1.append("delegate=[");
            var1.append(var2);
            var1.append("]");
            return var1.toString();
         } else {
            return null;
         }
      }

      public void run() {
         ListenableFuture var1 = this.delegate;
         if (var1 != null) {
            this.setFuture(var1);
         }

      }
   }
}
