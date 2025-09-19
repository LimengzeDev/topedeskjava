package com.google.common.util.concurrent;

import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableCollection;
import com.google.common.collect.UnmodifiableIterator;
import java.util.Set;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Future;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;

abstract class AggregateFuture<InputT, OutputT> extends AbstractFuture.TrustedFuture<OutputT> {
   private static final Logger logger = Logger.getLogger(AggregateFuture.class.getName());
   @NullableDecl
   private AggregateFuture<InputT, OutputT>.RunningState runningState;

   private static boolean addCausalChain(Set<Throwable> var0, Throwable var1) {
      while(var1 != null) {
         if (!var0.add(var1)) {
            return false;
         }

         var1 = var1.getCause();
      }

      return true;
   }

   protected final void afterDone() {
      super.afterDone();
      this.releaseResources();
   }

   final void init(AggregateFuture<InputT, OutputT>.RunningState var1) {
      this.runningState = var1;
      var1.init();
   }

   protected String pendingToString() {
      RunningState var1 = this.runningState;
      if (var1 == null) {
         return null;
      } else {
         ImmutableCollection var3 = var1.futures;
         if (var3 != null) {
            StringBuilder var2 = new StringBuilder();
            var2.append("futures=[");
            var2.append(var3);
            var2.append("]");
            return var2.toString();
         } else {
            return null;
         }
      }
   }

   protected final void releaseResources() {
      RunningState var4 = this.runningState;
      if (var4 != null) {
         this.runningState = null;
         ImmutableCollection var5 = var4.futures;
         boolean var3 = this.wasInterrupted();
         if (var3) {
            var4.interruptTask();
         }

         boolean var2 = this.isCancelled();
         boolean var1;
         if (var5 != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var2 & var1) {
            UnmodifiableIterator var6 = var5.iterator();

            while(var6.hasNext()) {
               ((ListenableFuture)var6.next()).cancel(var3);
            }
         }
      }

   }

   abstract class RunningState extends AggregateFutureState implements Runnable {
      private final boolean allMustSucceed;
      private final boolean collectsValues;
      private ImmutableCollection<? extends ListenableFuture<? extends InputT>> futures;
      final AggregateFuture this$0;

      RunningState(AggregateFuture var1, ImmutableCollection var2, boolean var3, boolean var4) {
         super(var2.size());
         this.this$0 = var1;
         this.futures = (ImmutableCollection)Preconditions.checkNotNull(var2);
         this.allMustSucceed = var3;
         this.collectsValues = var4;
      }

      private void decrementCountAndMaybeComplete() {
         int var1 = this.decrementRemainingAndGet();
         boolean var2;
         if (var1 >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2, "Less than 0 remaining futures");
         if (var1 == 0) {
            this.processCompleted();
         }

      }

      private void handleException(Throwable var1) {
         boolean var2;
         boolean var3;
         label24: {
            Preconditions.checkNotNull(var1);
            if (this.allMustSucceed) {
               var2 = this.this$0.setException(var1);
               if (!var2) {
                  var3 = AggregateFuture.addCausalChain(this.getOrInitSeenExceptions(), var1);
                  break label24;
               }

               this.releaseResourcesAfterFailure();
            } else {
               var2 = false;
            }

            var3 = true;
         }

         boolean var4 = var1 instanceof Error;
         if ((var2 ^ true) & this.allMustSucceed & var3 | var4) {
            String var5;
            if (var4) {
               var5 = "Input Future failed with Error";
            } else {
               var5 = "Got more than one input Future failure. Logging failures after the first";
            }

            AggregateFuture.logger.log(Level.SEVERE, var5, var1);
         }

      }

      private void handleOneInputDone(int var1, Future<? extends InputT> var2) {
         boolean var3;
         if (!this.allMustSucceed && this.this$0.isDone() && !this.this$0.isCancelled()) {
            var3 = false;
         } else {
            var3 = true;
         }

         Preconditions.checkState(var3, "Future was done before all dependencies completed");

         ExecutionException var8;
         try {
            try {
               Preconditions.checkState(var2.isDone(), "Tried to set value from future which is not done");
               if (this.allMustSucceed) {
                  if (var2.isCancelled()) {
                     this.this$0.runningState = null;
                     this.this$0.cancel(false);
                  } else {
                     Object var9 = Futures.getDone(var2);
                     if (this.collectsValues) {
                        this.collectOneValue(this.allMustSucceed, var1, var9);
                        return;
                     }
                  }

                  return;
               } else {
                  if (this.collectsValues && !var2.isCancelled()) {
                     this.collectOneValue(this.allMustSucceed, var1, Futures.getDone(var2));
                     return;
                  }

                  return;
               }
            } catch (ExecutionException var6) {
               var8 = var6;
            }
         } catch (Throwable var7) {
            this.handleException(var7);
            return;
         }

         this.handleException(var8.getCause());
      }

      private void init() {
         if (this.futures.isEmpty()) {
            this.handleAllCompleted();
         } else {
            UnmodifiableIterator var2;
            if (this.allMustSucceed) {
               int var1 = 0;

               for(var2 = this.futures.iterator(); var2.hasNext(); ++var1) {
                  ListenableFuture var3 = (ListenableFuture)var2.next();
                  var3.addListener(new Runnable(this, var1, var3) {
                     final RunningState this$1;
                     final int val$index;
                     final ListenableFuture val$listenable;

                     {
                        this.this$1 = var1;
                        this.val$index = var2;
                        this.val$listenable = var3;
                     }

                     public void run() {
                        try {
                           this.this$1.handleOneInputDone(this.val$index, this.val$listenable);
                        } finally {
                           this.this$1.decrementCountAndMaybeComplete();
                        }

                     }
                  }, MoreExecutors.directExecutor());
               }
            } else {
               var2 = this.futures.iterator();

               while(var2.hasNext()) {
                  ((ListenableFuture)var2.next()).addListener(this, MoreExecutors.directExecutor());
               }
            }

         }
      }

      private void processCompleted() {
         if (this.collectsValues & (this.allMustSucceed ^ true)) {
            int var1 = 0;

            for(UnmodifiableIterator var2 = this.futures.iterator(); var2.hasNext(); ++var1) {
               this.handleOneInputDone(var1, (ListenableFuture)var2.next());
            }
         }

         this.handleAllCompleted();
      }

      final void addInitialException(Set<Throwable> var1) {
         if (!this.this$0.isCancelled()) {
            AggregateFuture.addCausalChain(var1, this.this$0.tryInternalFastPathGetFailure());
         }

      }

      abstract void collectOneValue(boolean var1, int var2, @NullableDecl InputT var3);

      abstract void handleAllCompleted();

      void interruptTask() {
      }

      void releaseResourcesAfterFailure() {
         this.futures = null;
      }

      public final void run() {
         this.decrementCountAndMaybeComplete();
      }
   }
}
