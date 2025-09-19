package com.google.common.util.concurrent;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import com.google.common.collect.Sets;
import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.logging.Level;
import java.util.logging.Logger;

abstract class AggregateFutureState {
   private static final AtomicHelper ATOMIC_HELPER;
   private static final Logger log;
   private volatile int remaining;
   private volatile Set<Throwable> seenExceptions = null;

   static {
      Class var2 = AggregateFutureState.class;
      log = Logger.getLogger(var2.getName());
      Object var1 = null;
      boolean var4 = false;

      SynchronizedAtomicHelper var6;
      label32:
      try {
         var4 = true;
         SafeAtomicHelper var0 = new SafeAtomicHelper(AtomicReferenceFieldUpdater.newUpdater(var2, Set.class, "seenExceptions"), AtomicIntegerFieldUpdater.newUpdater(var2, "remaining"));
         var4 = false;
      } finally {
         if (var4) {
            var6 = new SynchronizedAtomicHelper();
            break label32;
         }
      }

      ATOMIC_HELPER = var6;
      if (var1 != null) {
         log.log(Level.SEVERE, "SafeAtomicHelper is broken!", (Throwable)var1);
      }

   }

   AggregateFutureState(int var1) {
      this.remaining = var1;
   }

   // $FF: synthetic method
   static int access$300(AggregateFutureState var0) {
      return var0.remaining;
   }

   // $FF: synthetic method
   static int access$310(AggregateFutureState var0) {
      int var1 = var0.remaining--;
      return var1;
   }

   abstract void addInitialException(Set<Throwable> var1);

   final int decrementRemainingAndGet() {
      return ATOMIC_HELPER.decrementAndGetRemainingCount(this);
   }

   final Set<Throwable> getOrInitSeenExceptions() {
      Set var2 = this.seenExceptions;
      Set var1 = var2;
      if (var2 == null) {
         var1 = Sets.newConcurrentHashSet();
         this.addInitialException(var1);
         ATOMIC_HELPER.compareAndSetSeenExceptions(this, (Set)null, var1);
         var1 = this.seenExceptions;
      }

      return var1;
   }

   private abstract static class AtomicHelper {
      private AtomicHelper() {
      }

      // $FF: synthetic method
      AtomicHelper(Object var1) {
         this();
      }

      abstract void compareAndSetSeenExceptions(AggregateFutureState var1, Set<Throwable> var2, Set<Throwable> var3);

      abstract int decrementAndGetRemainingCount(AggregateFutureState var1);
   }

   private static final class SafeAtomicHelper extends AtomicHelper {
      final AtomicIntegerFieldUpdater<AggregateFutureState> remainingCountUpdater;
      final AtomicReferenceFieldUpdater<AggregateFutureState, Set<Throwable>> seenExceptionsUpdater;

      SafeAtomicHelper(AtomicReferenceFieldUpdater var1, AtomicIntegerFieldUpdater var2) {
         super(null);
         this.seenExceptionsUpdater = var1;
         this.remainingCountUpdater = var2;
      }

      void compareAndSetSeenExceptions(AggregateFutureState var1, Set<Throwable> var2, Set<Throwable> var3) {
         ExternalSyntheticBackportWithForwarding0.m(this.seenExceptionsUpdater, var1, var2, var3);
      }

      int decrementAndGetRemainingCount(AggregateFutureState var1) {
         return this.remainingCountUpdater.decrementAndGet(var1);
      }
   }

   private static final class SynchronizedAtomicHelper extends AtomicHelper {
      private SynchronizedAtomicHelper() {
         super(null);
      }

      // $FF: synthetic method
      SynchronizedAtomicHelper(Object var1) {
         this();
      }

      void compareAndSetSeenExceptions(AggregateFutureState var1, Set<Throwable> var2, Set<Throwable> var3) {
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label122: {
            try {
               if (var1.seenExceptions == var2) {
                  var1.seenExceptions = var3;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label122;
            }

            label119:
            try {
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label119;
            }
         }

         while(true) {
            Throwable var16 = var10000;

            try {
               throw var16;
            } catch (Throwable var13) {
               var10000 = var13;
               var10001 = false;
               continue;
            }
         }
      }

      int decrementAndGetRemainingCount(AggregateFutureState param1) {
         // $FF: Couldn't be decompiled
      }
   }
}
