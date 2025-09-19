package com.google.common.util.concurrent;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import com.google.common.base.Preconditions;
import com.google.common.base.Throwables;
import com.google.common.util.concurrent.internal.InternalFutureFailureAccess;
import java.lang.reflect.Field;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Locale;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.Future;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import java.util.concurrent.locks.LockSupport;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.checkerframework.checker.nullness.compatqual.NullableDecl;
import sun.misc.Unsafe;

public abstract class AbstractFuture<V> extends InternalFutureFailureAccess implements ListenableFuture<V> {
   private static final AtomicHelper ATOMIC_HELPER;
   private static final boolean GENERATE_CANCELLATION_CAUSES;
   private static final Object NULL;
   private static final long SPIN_THRESHOLD_NANOS = 1000L;
   private static final Logger log;
   @NullableDecl
   private volatile Listener listeners;
   @NullableDecl
   private volatile Object value;
   @NullableDecl
   private volatile Waiter waiters;

   static {
      // $FF: Couldn't be decompiled
   }

   protected AbstractFuture() {
   }

   private void addDoneString(StringBuilder var1) {
      try {
         Object var2 = getUninterruptibly(this);
         var1.append("SUCCESS, result=[");
         var1.append(this.userObjectToString(var2));
         var1.append("]");
      } catch (ExecutionException var3) {
         var1.append("FAILURE, cause=[");
         var1.append(var3.getCause());
         var1.append("]");
      } catch (CancellationException var4) {
         var1.append("CANCELLED");
      } catch (RuntimeException var5) {
         var1.append("UNKNOWN, cause=[");
         var1.append(var5.getClass());
         var1.append(" thrown from get()]");
      }

   }

   private static CancellationException cancellationExceptionWithCause(@NullableDecl String var0, @NullableDecl Throwable var1) {
      CancellationException var2 = new CancellationException(var0);
      var2.initCause(var1);
      return var2;
   }

   private Listener clearListeners(Listener var1) {
      Listener var3;
      do {
         var3 = this.listeners;
      } while(!ATOMIC_HELPER.casListeners(this, var3, AbstractFuture.Listener.TOMBSTONE));

      Listener var2 = var1;

      for(var1 = var3; var1 != null; var1 = var3) {
         var3 = var1.next;
         var1.next = var2;
         var2 = var1;
      }

      return var2;
   }

   private static void complete(AbstractFuture<?> var0) {
      Runnable var2 = null;
      AbstractFuture var1 = var0;
      Listener var4 = var2;

      label23:
      while(true) {
         var1.releaseWaiters();
         var1.afterDone();

         for(Listener var5 = var1.clearListeners(var4); var5 != null; var5 = var4) {
            var4 = var5.next;
            var2 = var5.task;
            if (var2 instanceof SetFuture) {
               SetFuture var3 = (SetFuture)var2;
               var1 = var3.owner;
               if (var1.value == var3) {
                  Object var6 = getFutureValue(var3.future);
                  if (ATOMIC_HELPER.casValue(var1, var3, var6)) {
                     continue label23;
                  }
               }
            } else {
               executeListener(var2, var5.executor);
            }
         }

         return;
      }
   }

   private static void executeListener(Runnable var0, Executor var1) {
      try {
         var1.execute(var0);
      } catch (RuntimeException var6) {
         Logger var2 = log;
         Level var3 = Level.SEVERE;
         StringBuilder var4 = new StringBuilder();
         var4.append("RuntimeException while executing runnable ");
         var4.append(var0);
         var4.append(" with executor ");
         var4.append(var1);
         var2.log(var3, var4.toString(), var6);
      }

   }

   private V getDoneValue(Object var1) throws ExecutionException {
      if (!(var1 instanceof Cancellation)) {
         if (!(var1 instanceof Failure)) {
            Object var2 = var1;
            if (var1 == NULL) {
               var2 = null;
            }

            return var2;
         } else {
            throw new ExecutionException(((Failure)var1).exception);
         }
      } else {
         throw cancellationExceptionWithCause("Task was cancelled.", ((Cancellation)var1).cause);
      }
   }

   private static Object getFutureValue(ListenableFuture<?> param0) {
      // $FF: Couldn't be decompiled
   }

   private static <V> V getUninterruptibly(Future<V> var0) throws ExecutionException {
      boolean var1 = false;

      Object var2;
      while(true) {
         boolean var5 = false;

         try {
            var5 = true;
            var2 = var0.get();
            var5 = false;
            break;
         } catch (InterruptedException var6) {
            var5 = false;
         } finally {
            if (var5) {
               if (var1) {
                  Thread.currentThread().interrupt();
               }

            }
         }

         var1 = true;
      }

      if (var1) {
         Thread.currentThread().interrupt();
      }

      return var2;
   }

   private void releaseWaiters() {
      Waiter var1;
      do {
         var1 = this.waiters;
      } while(!ATOMIC_HELPER.casWaiters(this, var1, AbstractFuture.Waiter.TOMBSTONE));

      while(var1 != null) {
         var1.unpark();
         var1 = var1.next;
      }

   }

   private void removeWaiter(Waiter var1) {
      var1.thread = null;

      label30:
      while(true) {
         var1 = this.waiters;
         if (var1 == AbstractFuture.Waiter.TOMBSTONE) {
            return;
         }

         Waiter var3;
         for(Waiter var2 = null; var1 != null; var2 = var3) {
            Waiter var4 = var1.next;
            if (var1.thread != null) {
               var3 = var1;
            } else if (var2 != null) {
               var2.next = var4;
               var3 = var2;
               if (var2.thread == null) {
                  continue label30;
               }
            } else {
               var3 = var2;
               if (!ATOMIC_HELPER.casWaiters(this, var1, var4)) {
                  continue label30;
               }
            }

            var1 = var4;
         }

         return;
      }
   }

   private String userObjectToString(Object var1) {
      return var1 == this ? "this future" : String.valueOf(var1);
   }

   public void addListener(Runnable var1, Executor var2) {
      Preconditions.checkNotNull(var1, "Runnable was null.");
      Preconditions.checkNotNull(var2, "Executor was null.");
      if (!this.isDone()) {
         Listener var3 = this.listeners;
         if (var3 != AbstractFuture.Listener.TOMBSTONE) {
            Listener var5 = new Listener(var1, var2);

            Listener var4;
            do {
               var5.next = var3;
               if (ATOMIC_HELPER.casListeners(this, var3, var5)) {
                  return;
               }

               var4 = this.listeners;
               var3 = var4;
            } while(var4 != AbstractFuture.Listener.TOMBSTONE);
         }
      }

      executeListener(var1, var2);
   }

   protected void afterDone() {
   }

   public boolean cancel(boolean var1) {
      Object var6 = this.value;
      boolean var4 = true;
      boolean var2;
      if (var6 == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      boolean var3;
      if (var2 | var6 instanceof SetFuture) {
         Cancellation var5;
         if (GENERATE_CANCELLATION_CAUSES) {
            var5 = new Cancellation(var1, new CancellationException("Future.cancel() was called."));
         } else if (var1) {
            var5 = AbstractFuture.Cancellation.CAUSELESS_INTERRUPTED;
         } else {
            var5 = AbstractFuture.Cancellation.CAUSELESS_CANCELLED;
         }

         var3 = false;
         AbstractFuture var7 = this;

         while(true) {
            while(!ATOMIC_HELPER.casValue(var7, var6, var5)) {
               Object var8 = var7.value;
               var6 = var8;
               if (!(var8 instanceof SetFuture)) {
                  return var3;
               }
            }

            if (var1) {
               var7.interruptTask();
            }

            complete(var7);
            var3 = var4;
            if (!(var6 instanceof SetFuture)) {
               break;
            }

            ListenableFuture var9 = ((SetFuture)var6).future;
            if (!(var9 instanceof Trusted)) {
               var9.cancel(var1);
               var3 = var4;
               break;
            }

            var7 = (AbstractFuture)var9;
            var6 = var7.value;
            if (var6 == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            var3 = var4;
            if (!(var2 | var6 instanceof SetFuture)) {
               break;
            }

            var3 = true;
         }
      } else {
         var3 = false;
      }

      return var3;
   }

   public V get() throws InterruptedException, ExecutionException {
      if (!Thread.interrupted()) {
         Object var2 = this.value;
         boolean var1;
         if (var2 != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1 & (var2 instanceof SetFuture ^ true)) {
            return this.getDoneValue(var2);
         } else {
            Waiter var5 = this.waiters;
            if (var5 != AbstractFuture.Waiter.TOMBSTONE) {
               Waiter var4 = new Waiter();

               Waiter var3;
               do {
                  var4.setNext(var5);
                  if (ATOMIC_HELPER.casWaiters(this, var5, var4)) {
                     do {
                        LockSupport.park(this);
                        if (Thread.interrupted()) {
                           this.removeWaiter(var4);
                           throw new InterruptedException();
                        }

                        var2 = this.value;
                        if (var2 != null) {
                           var1 = true;
                        } else {
                           var1 = false;
                        }
                     } while(!(var1 & (var2 instanceof SetFuture ^ true)));

                     return this.getDoneValue(var2);
                  }

                  var3 = this.waiters;
                  var5 = var3;
               } while(var3 != AbstractFuture.Waiter.TOMBSTONE);
            }

            return this.getDoneValue(this.value);
         }
      } else {
         throw new InterruptedException();
      }
   }

   public V get(long var1, TimeUnit var3) throws InterruptedException, TimeoutException, ExecutionException {
      long var10 = var3.toNanos(var1);
      if (!Thread.interrupted()) {
         Object var12 = this.value;
         boolean var4;
         if (var12 != null) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var4 & (var12 instanceof SetFuture ^ true)) {
            return this.getDoneValue(var12);
         } else {
            long var8;
            if (var10 > 0L) {
               var8 = System.nanoTime() + var10;
            } else {
               var8 = 0L;
            }

            long var6 = var10;
            if (var10 >= 1000L) {
               label116: {
                  Waiter var18 = this.waiters;
                  if (var18 != AbstractFuture.Waiter.TOMBSTONE) {
                     Waiter var14 = new Waiter();

                     Waiter var13;
                     do {
                        var14.setNext(var18);
                        if (ATOMIC_HELPER.casWaiters(this, var18, var14)) {
                           do {
                              LockSupport.parkNanos(this, var10);
                              if (Thread.interrupted()) {
                                 this.removeWaiter(var14);
                                 throw new InterruptedException();
                              }

                              var12 = this.value;
                              if (var12 != null) {
                                 var4 = true;
                              } else {
                                 var4 = false;
                              }

                              if (var4 & (var12 instanceof SetFuture ^ true)) {
                                 return this.getDoneValue(var12);
                              }

                              var6 = var8 - System.nanoTime();
                              var10 = var6;
                           } while(var6 >= 1000L);

                           this.removeWaiter(var14);
                           break label116;
                        }

                        var13 = this.waiters;
                        var18 = var13;
                     } while(var13 != AbstractFuture.Waiter.TOMBSTONE);
                  }

                  return this.getDoneValue(this.value);
               }
            }

            while(var6 > 0L) {
               var12 = this.value;
               if (var12 != null) {
                  var4 = true;
               } else {
                  var4 = false;
               }

               if (var4 & (var12 instanceof SetFuture ^ true)) {
                  return this.getDoneValue(var12);
               }

               if (Thread.interrupted()) {
                  throw new InterruptedException();
               }

               var6 = var8 - System.nanoTime();
            }

            String var22 = this.toString();
            String var15 = var3.toString().toLowerCase(Locale.ROOT);
            StringBuilder var20 = new StringBuilder();
            var20.append("Waited ");
            var20.append(var1);
            var20.append(" ");
            var20.append(var3.toString().toLowerCase(Locale.ROOT));
            String var19 = var20.toString();
            String var21 = var19;
            StringBuilder var17;
            if (var6 + 1000L < 0L) {
               var20 = new StringBuilder();
               var20.append(var19);
               var20.append(" (plus ");
               var21 = var20.toString();
               var6 = -var6;
               var1 = var3.convert(var6, TimeUnit.NANOSECONDS);
               var6 -= var3.toNanos(var1);
               long var23;
               int var5 = (var23 = var1 - 0L) == 0L ? 0 : (var23 < 0L ? -1 : 1);
               if (var5 != 0 && var6 <= 1000L) {
                  var4 = false;
               } else {
                  var4 = true;
               }

               String var16 = var21;
               if (var5 > 0) {
                  var17 = new StringBuilder();
                  var17.append(var21);
                  var17.append(var1);
                  var17.append(" ");
                  var17.append(var15);
                  var21 = var17.toString();
                  var16 = var21;
                  if (var4) {
                     var17 = new StringBuilder();
                     var17.append(var21);
                     var17.append(",");
                     var16 = var17.toString();
                  }

                  var20 = new StringBuilder();
                  var20.append(var16);
                  var20.append(" ");
                  var16 = var20.toString();
               }

               var21 = var16;
               if (var4) {
                  var20 = new StringBuilder();
                  var20.append(var16);
                  var20.append(var6);
                  var20.append(" nanoseconds ");
                  var21 = var20.toString();
               }

               var17 = new StringBuilder();
               var17.append(var21);
               var17.append("delay)");
               var21 = var17.toString();
            }

            if (this.isDone()) {
               var17 = new StringBuilder();
               var17.append(var21);
               var17.append(" but future completed as timeout expired");
               throw new TimeoutException(var17.toString());
            } else {
               var17 = new StringBuilder();
               var17.append(var21);
               var17.append(" for ");
               var17.append(var22);
               throw new TimeoutException(var17.toString());
            }
         }
      } else {
         throw new InterruptedException();
      }
   }

   protected void interruptTask() {
   }

   public boolean isCancelled() {
      return this.value instanceof Cancellation;
   }

   public boolean isDone() {
      Object var2 = this.value;
      boolean var1;
      if (var2 != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return (var2 instanceof SetFuture ^ true) & var1;
   }

   final void maybePropagateCancellationTo(@NullableDecl Future<?> var1) {
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2 & this.isCancelled()) {
         var1.cancel(this.wasInterrupted());
      }

   }

   @NullableDecl
   protected String pendingToString() {
      Object var1 = this.value;
      if (var1 instanceof SetFuture) {
         StringBuilder var2 = new StringBuilder();
         var2.append("setFuture=[");
         var2.append(this.userObjectToString(((SetFuture)var1).future));
         var2.append("]");
         return var2.toString();
      } else if (this instanceof ScheduledFuture) {
         StringBuilder var3 = new StringBuilder();
         var3.append("remaining delay=[");
         var3.append(((ScheduledFuture)this).getDelay(TimeUnit.MILLISECONDS));
         var3.append(" ms]");
         return var3.toString();
      } else {
         return null;
      }
   }

   protected boolean set(@NullableDecl V var1) {
      Object var2 = var1;
      if (var1 == null) {
         var2 = NULL;
      }

      if (ATOMIC_HELPER.casValue(this, (Object)null, var2)) {
         complete(this);
         return true;
      } else {
         return false;
      }
   }

   protected boolean setException(Throwable var1) {
      Failure var2 = new Failure((Throwable)Preconditions.checkNotNull(var1));
      if (ATOMIC_HELPER.casValue(this, (Object)null, var2)) {
         complete(this);
         return true;
      } else {
         return false;
      }
   }

   protected boolean setFuture(ListenableFuture<? extends V> var1) {
      Preconditions.checkNotNull(var1);
      Object var3 = this.value;
      Object var2 = var3;
      if (var3 == null) {
         if (var1.isDone()) {
            Object var11 = getFutureValue(var1);
            if (ATOMIC_HELPER.casValue(this, (Object)null, var11)) {
               complete(this);
               return true;
            }

            return false;
         }

         SetFuture var12 = new SetFuture(this, var1);
         if (ATOMIC_HELPER.casValue(this, (Object)null, var12)) {
            try {
               var1.addListener(var12, DirectExecutor.INSTANCE);
            } catch (Throwable var9) {
               Throwable var13 = var9;

               Failure var10;
               try {
                  var10 = new Failure(var13);
               } finally {
                  ;
               }

               ATOMIC_HELPER.casValue(this, var12, var10);
               return true;
            }

            return true;
         }

         var2 = this.value;
      }

      if (var2 instanceof Cancellation) {
         var1.cancel(((Cancellation)var2).wasInterrupted);
      }

      return false;
   }

   public String toString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(super.toString());
      var2.append("[status=");
      if (this.isCancelled()) {
         var2.append("CANCELLED");
      } else if (this.isDone()) {
         this.addDoneString(var2);
      } else {
         String var5;
         try {
            var5 = this.pendingToString();
         } catch (RuntimeException var4) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Exception thrown from implementation: ");
            var1.append(var4.getClass());
            var5 = var1.toString();
         }

         if (var5 != null && !var5.isEmpty()) {
            var2.append("PENDING, info=[");
            var2.append(var5);
            var2.append("]");
         } else if (this.isDone()) {
            this.addDoneString(var2);
         } else {
            var2.append("PENDING");
         }
      }

      var2.append("]");
      return var2.toString();
   }

   @NullableDecl
   protected final Throwable tryInternalFastPathGetFailure() {
      if (this instanceof Trusted) {
         Object var1 = this.value;
         if (var1 instanceof Failure) {
            return ((Failure)var1).exception;
         }
      }

      return null;
   }

   protected final boolean wasInterrupted() {
      Object var2 = this.value;
      boolean var1;
      if (var2 instanceof Cancellation && ((Cancellation)var2).wasInterrupted) {
         var1 = true;
      } else {
         var1 = false;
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

      abstract boolean casListeners(AbstractFuture<?> var1, Listener var2, Listener var3);

      abstract boolean casValue(AbstractFuture<?> var1, Object var2, Object var3);

      abstract boolean casWaiters(AbstractFuture<?> var1, Waiter var2, Waiter var3);

      abstract void putNext(Waiter var1, Waiter var2);

      abstract void putThread(Waiter var1, Thread var2);
   }

   private static final class Cancellation {
      static final Cancellation CAUSELESS_CANCELLED;
      static final Cancellation CAUSELESS_INTERRUPTED;
      @NullableDecl
      final Throwable cause;
      final boolean wasInterrupted;

      static {
         if (AbstractFuture.GENERATE_CANCELLATION_CAUSES) {
            CAUSELESS_CANCELLED = null;
            CAUSELESS_INTERRUPTED = null;
         } else {
            CAUSELESS_CANCELLED = new Cancellation(false, (Throwable)null);
            CAUSELESS_INTERRUPTED = new Cancellation(true, (Throwable)null);
         }

      }

      Cancellation(boolean var1, @NullableDecl Throwable var2) {
         this.wasInterrupted = var1;
         this.cause = var2;
      }
   }

   private static final class Failure {
      static final Failure FALLBACK_INSTANCE = new Failure(new Throwable("Failure occurred while trying to finish a future.") {
         public Throwable fillInStackTrace() {
            synchronized(this){}
            return this;
         }
      });
      final Throwable exception;

      Failure(Throwable var1) {
         this.exception = (Throwable)Preconditions.checkNotNull(var1);
      }
   }

   private static final class Listener {
      static final Listener TOMBSTONE = new Listener((Runnable)null, (Executor)null);
      final Executor executor;
      @NullableDecl
      Listener next;
      final Runnable task;

      Listener(Runnable var1, Executor var2) {
         this.task = var1;
         this.executor = var2;
      }
   }

   private static final class SafeAtomicHelper extends AtomicHelper {
      final AtomicReferenceFieldUpdater<AbstractFuture, Listener> listenersUpdater;
      final AtomicReferenceFieldUpdater<AbstractFuture, Object> valueUpdater;
      final AtomicReferenceFieldUpdater<Waiter, Waiter> waiterNextUpdater;
      final AtomicReferenceFieldUpdater<Waiter, Thread> waiterThreadUpdater;
      final AtomicReferenceFieldUpdater<AbstractFuture, Waiter> waitersUpdater;

      SafeAtomicHelper(AtomicReferenceFieldUpdater<Waiter, Thread> var1, AtomicReferenceFieldUpdater<Waiter, Waiter> var2, AtomicReferenceFieldUpdater<AbstractFuture, Waiter> var3, AtomicReferenceFieldUpdater<AbstractFuture, Listener> var4, AtomicReferenceFieldUpdater<AbstractFuture, Object> var5) {
         super(null);
         this.waiterThreadUpdater = var1;
         this.waiterNextUpdater = var2;
         this.waitersUpdater = var3;
         this.listenersUpdater = var4;
         this.valueUpdater = var5;
      }

      boolean casListeners(AbstractFuture<?> var1, Listener var2, Listener var3) {
         return ExternalSyntheticBackportWithForwarding0.m(this.listenersUpdater, var1, var2, var3);
      }

      boolean casValue(AbstractFuture<?> var1, Object var2, Object var3) {
         return ExternalSyntheticBackportWithForwarding0.m(this.valueUpdater, var1, var2, var3);
      }

      boolean casWaiters(AbstractFuture<?> var1, Waiter var2, Waiter var3) {
         return ExternalSyntheticBackportWithForwarding0.m(this.waitersUpdater, var1, var2, var3);
      }

      void putNext(Waiter var1, Waiter var2) {
         this.waiterNextUpdater.lazySet(var1, var2);
      }

      void putThread(Waiter var1, Thread var2) {
         this.waiterThreadUpdater.lazySet(var1, var2);
      }
   }

   private static final class SetFuture<V> implements Runnable {
      final ListenableFuture<? extends V> future;
      final AbstractFuture<V> owner;

      SetFuture(AbstractFuture<V> var1, ListenableFuture<? extends V> var2) {
         this.owner = var1;
         this.future = var2;
      }

      public void run() {
         if (this.owner.value == this) {
            Object var1 = AbstractFuture.getFutureValue(this.future);
            if (AbstractFuture.ATOMIC_HELPER.casValue(this.owner, this, var1)) {
               AbstractFuture.complete(this.owner);
            }

         }
      }
   }

   private static final class SynchronizedHelper extends AtomicHelper {
      private SynchronizedHelper() {
         super(null);
      }

      // $FF: synthetic method
      SynchronizedHelper(Object var1) {
         this();
      }

      boolean casListeners(AbstractFuture<?> var1, Listener var2, Listener var3) {
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label123: {
            try {
               if (var1.listeners == var2) {
                  var1.listeners = var3;
                  return true;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label123;
            }

            label117:
            try {
               return false;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label117;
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

      boolean casValue(AbstractFuture<?> var1, Object var2, Object var3) {
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label123: {
            try {
               if (var1.value == var2) {
                  var1.value = var3;
                  return true;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label123;
            }

            label117:
            try {
               return false;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label117;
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

      boolean casWaiters(AbstractFuture<?> var1, Waiter var2, Waiter var3) {
         synchronized(var1){}

         Throwable var10000;
         boolean var10001;
         label123: {
            try {
               if (var1.waiters == var2) {
                  var1.waiters = var3;
                  return true;
               }
            } catch (Throwable var15) {
               var10000 = var15;
               var10001 = false;
               break label123;
            }

            label117:
            try {
               return false;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label117;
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

      void putNext(Waiter var1, Waiter var2) {
         var1.next = var2;
      }

      void putThread(Waiter var1, Thread var2) {
         var1.thread = var2;
      }
   }

   interface Trusted<V> extends ListenableFuture<V> {
   }

   abstract static class TrustedFuture<V> extends AbstractFuture<V> implements Trusted<V> {
      public final void addListener(Runnable var1, Executor var2) {
         super.addListener(var1, var2);
      }

      public final boolean cancel(boolean var1) {
         return super.cancel(var1);
      }

      public final V get() throws InterruptedException, ExecutionException {
         return super.get();
      }

      public final V get(long var1, TimeUnit var3) throws InterruptedException, ExecutionException, TimeoutException {
         return super.get(var1, var3);
      }

      public final boolean isCancelled() {
         return super.isCancelled();
      }

      public final boolean isDone() {
         return super.isDone();
      }
   }

   private static final class UnsafeAtomicHelper extends AtomicHelper {
      static final long LISTENERS_OFFSET;
      static final Unsafe UNSAFE;
      static final long VALUE_OFFSET;
      static final long WAITERS_OFFSET;
      static final long WAITER_NEXT_OFFSET;
      static final long WAITER_THREAD_OFFSET;

      static {
         Unsafe var5;
         try {
            var5 = Unsafe.getUnsafe();
         } catch (SecurityException var4) {
            try {
               PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
                  public Unsafe run() throws Exception {
                     Class var4 = Unsafe.class;
                     Field[] var3 = var4.getDeclaredFields();
                     int var2 = var3.length;

                     for(int var1 = 0; var1 < var2; ++var1) {
                        Field var5 = var3[var1];
                        var5.setAccessible(true);
                        Object var6 = var5.get((Object)null);
                        if (var4.isInstance(var6)) {
                           return (Unsafe)var4.cast(var6);
                        }
                     }

                     throw new NoSuchFieldError("the Unsafe");
                  }
               };
               var5 = (Unsafe)AccessController.doPrivileged(var0);
            } catch (PrivilegedActionException var3) {
               throw new RuntimeException("Could not initialize intrinsics", var3.getCause());
            }
         }

         Class var1 = AbstractFuture.class;

         try {
            WAITERS_OFFSET = var5.objectFieldOffset(var1.getDeclaredField("waiters"));
            LISTENERS_OFFSET = var5.objectFieldOffset(var1.getDeclaredField("listeners"));
            VALUE_OFFSET = var5.objectFieldOffset(var1.getDeclaredField("value"));
            WAITER_THREAD_OFFSET = var5.objectFieldOffset(Waiter.class.getDeclaredField("thread"));
            WAITER_NEXT_OFFSET = var5.objectFieldOffset(Waiter.class.getDeclaredField("next"));
            UNSAFE = var5;
         } catch (Exception var2) {
            Throwables.throwIfUnchecked(var2);
            throw new RuntimeException(var2);
         }
      }

      private UnsafeAtomicHelper() {
         super(null);
      }

      // $FF: synthetic method
      UnsafeAtomicHelper(Object var1) {
         this();
      }

      boolean casListeners(AbstractFuture<?> var1, Listener var2, Listener var3) {
         return AbstractFuture$UnsafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(UNSAFE, var1, LISTENERS_OFFSET, var2, var3);
      }

      boolean casValue(AbstractFuture<?> var1, Object var2, Object var3) {
         return AbstractFuture$UnsafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(UNSAFE, var1, VALUE_OFFSET, var2, var3);
      }

      boolean casWaiters(AbstractFuture<?> var1, Waiter var2, Waiter var3) {
         return AbstractFuture$UnsafeAtomicHelper$$ExternalSyntheticBackportWithForwarding0.m(UNSAFE, var1, WAITERS_OFFSET, var2, var3);
      }

      void putNext(Waiter var1, Waiter var2) {
         UNSAFE.putObject(var1, WAITER_NEXT_OFFSET, var2);
      }

      void putThread(Waiter var1, Thread var2) {
         UNSAFE.putObject(var1, WAITER_THREAD_OFFSET, var2);
      }
   }

   private static final class Waiter {
      static final Waiter TOMBSTONE = new Waiter(false);
      @NullableDecl
      volatile Waiter next;
      @NullableDecl
      volatile Thread thread;

      Waiter() {
         AbstractFuture.ATOMIC_HELPER.putThread(this, Thread.currentThread());
      }

      Waiter(boolean var1) {
      }

      void setNext(Waiter var1) {
         AbstractFuture.ATOMIC_HELPER.putNext(this, var1);
      }

      void unpark() {
         Thread var1 = this.thread;
         if (var1 != null) {
            this.thread = null;
            LockSupport.unpark(var1);
         }

      }
   }
}
