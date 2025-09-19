package io.netty.util.concurrent;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import io.netty.util.internal.InternalThreadLocalMap;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.SystemPropertyUtil;
import io.netty.util.internal.ThrowableUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.concurrent.CancellationException;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;

public class DefaultPromise<V> extends AbstractFuture<V> implements Promise<V> {
   private static final CauseHolder CANCELLATION_CAUSE_HOLDER;
   private static final int MAX_LISTENER_STACK_DEPTH;
   private static final AtomicReferenceFieldUpdater<DefaultPromise, Object> RESULT_UPDATER;
   private static final Object SUCCESS;
   private static final Object UNCANCELLABLE;
   private static final InternalLogger logger;
   private static final InternalLogger rejectedExecutionLogger;
   private final EventExecutor executor;
   private Object listeners;
   private boolean notifyingListeners;
   private volatile Object result;
   private short waiters;

   static {
      Class var0 = DefaultPromise.class;
      logger = InternalLoggerFactory.getInstance(var0);
      StringBuilder var1 = new StringBuilder();
      var1.append(var0.getName());
      var1.append(".rejectedExecution");
      rejectedExecutionLogger = InternalLoggerFactory.getInstance(var1.toString());
      MAX_LISTENER_STACK_DEPTH = Math.min(8, SystemPropertyUtil.getInt("io.netty.defaultPromise.maxListenerStackDepth", 8));
      RESULT_UPDATER = AtomicReferenceFieldUpdater.newUpdater(var0, Object.class, "result");
      SUCCESS = new Object();
      UNCANCELLABLE = new Object();
      CANCELLATION_CAUSE_HOLDER = new CauseHolder(ThrowableUtil.unknownStackTrace(new CancellationException(), var0, "cancel(...)"));
   }

   protected DefaultPromise() {
      this.executor = null;
   }

   public DefaultPromise(EventExecutor var1) {
      this.executor = (EventExecutor)ObjectUtil.checkNotNull(var1, "executor");
   }

   private void addListener0(GenericFutureListener<? extends Future<? super V>> var1) {
      Object var2 = this.listeners;
      if (var2 == null) {
         this.listeners = var1;
      } else if (var2 instanceof DefaultFutureListeners) {
         ((DefaultFutureListeners)var2).add(var1);
      } else {
         this.listeners = new DefaultFutureListeners((GenericFutureListener)var2, var1);
      }

   }

   private boolean await0(long param1, boolean param3) throws InterruptedException {
      // $FF: Couldn't be decompiled
   }

   private void checkNotifyWaiters() {
      synchronized(this){}

      try {
         if (this.waiters > 0) {
            this.notifyAll();
         }
      } finally {
         ;
      }

   }

   private void decWaiters() {
      --this.waiters;
   }

   private void incWaiters() {
      short var1 = this.waiters;
      if (var1 != 32767) {
         this.waiters = (short)(var1 + 1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("too many waiters: ");
         var2.append(this);
         throw new IllegalStateException(var2.toString());
      }
   }

   private static boolean isCancelled0(Object var0) {
      boolean var1;
      if (var0 instanceof CauseHolder && ((CauseHolder)var0).cause instanceof CancellationException) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isDone0(Object var0) {
      boolean var1;
      if (var0 != null && var0 != UNCANCELLABLE) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected static void notifyListener(EventExecutor var0, Future<?> var1, GenericFutureListener<?> var2) {
      ObjectUtil.checkNotNull(var0, "eventExecutor");
      ObjectUtil.checkNotNull(var1, "future");
      ObjectUtil.checkNotNull(var2, "listener");
      notifyListenerWithStackOverFlowProtection(var0, var1, var2);
   }

   private static void notifyListener0(Future var0, GenericFutureListener var1) {
      try {
         var1.operationComplete(var0);
      } catch (Throwable var5) {
         InternalLogger var6 = logger;
         StringBuilder var3 = new StringBuilder();
         var3.append("An exception was thrown by ");
         var3.append(var1.getClass().getName());
         var3.append(".operationComplete()");
         var6.warn(var3.toString(), var5);
         return;
      }

   }

   private static void notifyListenerWithStackOverFlowProtection(EventExecutor var0, Future<?> var1, GenericFutureListener<?> var2) {
      if (var0.inEventLoop()) {
         InternalThreadLocalMap var4 = InternalThreadLocalMap.get();
         int var3 = var4.futureListenerStackDepth();
         if (var3 < MAX_LISTENER_STACK_DEPTH) {
            var4.setFutureListenerStackDepth(var3 + 1);

            try {
               notifyListener0(var1, var2);
            } finally {
               var4.setFutureListenerStackDepth(var3);
            }

            return;
         }
      }

      safeExecute(var0, new Runnable(var1, var2) {
         final Future val$future;
         final GenericFutureListener val$listener;

         {
            this.val$future = var1;
            this.val$listener = var2;
         }

         public void run() {
            DefaultPromise.notifyListener0(this.val$future, this.val$listener);
         }
      });
   }

   private void notifyListeners() {
      EventExecutor var3 = this.executor();
      if (var3.inEventLoop()) {
         InternalThreadLocalMap var2 = InternalThreadLocalMap.get();
         int var1 = var2.futureListenerStackDepth();
         if (var1 < MAX_LISTENER_STACK_DEPTH) {
            var2.setFutureListenerStackDepth(var1 + 1);

            try {
               this.notifyListenersNow();
            } finally {
               var2.setFutureListenerStackDepth(var1);
            }

            return;
         }
      }

      safeExecute(var3, new Runnable(this) {
         final DefaultPromise this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.notifyListenersNow();
         }
      });
   }

   private void notifyListeners0(DefaultFutureListeners var1) {
      GenericFutureListener[] var4 = var1.listeners();
      int var3 = var1.size();

      for(int var2 = 0; var2 < var3; ++var2) {
         notifyListener0(this, var4[var2]);
      }

   }

   private void notifyListenersNow() {
      synchronized(this){}

      Throwable var74;
      Throwable var10000;
      boolean var10001;
      label675: {
         label674: {
            Object var1;
            try {
               if (this.notifyingListeners) {
                  break label674;
               }

               var1 = this.listeners;
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label675;
            }

            if (var1 != null) {
               try {
                  this.notifyingListeners = true;
                  this.listeners = null;
               } catch (Throwable var71) {
                  var10000 = var71;
                  var10001 = false;
                  break label675;
               }

               while(true) {
                  if (var1 instanceof DefaultFutureListeners) {
                     this.notifyListeners0((DefaultFutureListeners)var1);
                  } else {
                     notifyListener0(this, (GenericFutureListener)var1);
                  }

                  synchronized(this){}

                  label657: {
                     try {
                        var1 = this.listeners;
                     } catch (Throwable var70) {
                        var10000 = var70;
                        var10001 = false;
                        break label657;
                     }

                     if (var1 == null) {
                        label651:
                        try {
                           this.notifyingListeners = false;
                           return;
                        } catch (Throwable var68) {
                           var10000 = var68;
                           var10001 = false;
                           break label651;
                        }
                     } else {
                        label653:
                        try {
                           this.listeners = null;
                           continue;
                        } catch (Throwable var69) {
                           var10000 = var69;
                           var10001 = false;
                           break label653;
                        }
                     }
                  }

                  while(true) {
                     var74 = var10000;

                     try {
                        throw var74;
                     } catch (Throwable var66) {
                        var10000 = var66;
                        var10001 = false;
                        continue;
                     }
                  }
               }
            }
         }

         label667:
         try {
            return;
         } catch (Throwable var72) {
            var10000 = var72;
            var10001 = false;
            break label667;
         }
      }

      while(true) {
         var74 = var10000;

         try {
            throw var74;
         } catch (Throwable var67) {
            var10000 = var67;
            var10001 = false;
            continue;
         }
      }
   }

   private static void notifyProgressiveListener0(ProgressiveFuture var0, GenericProgressiveFutureListener var1, long var2, long var4) {
      try {
         var1.operationProgressed(var0, var2, var4);
      } catch (Throwable var9) {
         InternalLogger var6 = logger;
         StringBuilder var7 = new StringBuilder();
         var7.append("An exception was thrown by ");
         var7.append(var1.getClass().getName());
         var7.append(".operationProgressed()");
         var6.warn(var7.toString(), var9);
         return;
      }

   }

   private static void notifyProgressiveListeners0(ProgressiveFuture<?> var0, GenericProgressiveFutureListener<?>[] var1, long var2, long var4) {
      int var7 = var1.length;

      for(int var6 = 0; var6 < var7; ++var6) {
         GenericProgressiveFutureListener var8 = var1[var6];
         if (var8 == null) {
            break;
         }

         notifyProgressiveListener0(var0, var8, var2, var4);
      }

   }

   private Object progressiveListeners() {
      synchronized(this){}

      Throwable var10000;
      label803: {
         Object var6;
         boolean var10001;
         try {
            var6 = this.listeners;
         } catch (Throwable var64) {
            var10000 = var64;
            var10001 = false;
            break label803;
         }

         if (var6 == null) {
            return null;
         }

         DefaultFutureListeners var65;
         int var4;
         boolean var5;
         label804: {
            try {
               if (var6 instanceof DefaultFutureListeners) {
                  var65 = (DefaultFutureListeners)var6;
                  var4 = var65.progressiveSize();
                  break label804;
               }
            } catch (Throwable var63) {
               var10000 = var63;
               var10001 = false;
               break label803;
            }

            try {
               var5 = var6 instanceof GenericProgressiveFutureListener;
            } catch (Throwable var62) {
               var10000 = var62;
               var10001 = false;
               break label803;
            }

            if (var5) {
               return var6;
            }

            return null;
         }

         if (var4 == 0) {
            return null;
         }

         int var1 = 0;
         int var2 = 0;
         GenericFutureListener[] var66;
         GenericFutureListener var7;
         if (var4 != 1) {
            label805: {
               GenericProgressiveFutureListener[] var8;
               try {
                  var66 = var65.listeners();
                  var8 = new GenericProgressiveFutureListener[var4];
               } catch (Throwable var59) {
                  var10000 = var59;
                  var10001 = false;
                  break label805;
               }

               var1 = 0;

               while(true) {
                  if (var2 >= var4) {
                     return var8;
                  }

                  var7 = var66[var1];
                  int var3 = var2;

                  label761: {
                     try {
                        if (!(var7 instanceof GenericProgressiveFutureListener)) {
                           break label761;
                        }

                        var8[var2] = (GenericProgressiveFutureListener)var7;
                     } catch (Throwable var58) {
                        var10000 = var58;
                        var10001 = false;
                        break;
                     }

                     var3 = var2 + 1;
                  }

                  ++var1;
                  var2 = var3;
               }
            }
         } else {
            label782: {
               try {
                  var66 = var65.listeners();
                  var2 = var66.length;
               } catch (Throwable var61) {
                  var10000 = var61;
                  var10001 = false;
                  break label782;
               }

               while(true) {
                  if (var1 >= var2) {
                     return null;
                  }

                  var7 = var66[var1];

                  try {
                     var5 = var7 instanceof GenericProgressiveFutureListener;
                  } catch (Throwable var60) {
                     var10000 = var60;
                     var10001 = false;
                     break;
                  }

                  if (var5) {
                     return var7;
                  }

                  ++var1;
               }
            }
         }
      }

      Throwable var67 = var10000;
      throw var67;
   }

   private void removeListener0(GenericFutureListener<? extends Future<? super V>> var1) {
      Object var2 = this.listeners;
      if (var2 instanceof DefaultFutureListeners) {
         ((DefaultFutureListeners)var2).remove(var1);
      } else if (var2 == var1) {
         this.listeners = null;
      }

   }

   private void rethrowIfFailed() {
      Throwable var1 = this.cause();
      if (var1 != null) {
         PlatformDependent.throwException(var1);
      }
   }

   private static void safeExecute(EventExecutor var0, Runnable var1) {
      try {
         var0.execute(var1);
      } catch (Throwable var3) {
         rejectedExecutionLogger.error("Failed to submit a listener notification task. Event loop shut down?", var3);
         return;
      }

   }

   private boolean setFailure0(Throwable var1) {
      return this.setValue0(new CauseHolder((Throwable)ObjectUtil.checkNotNull(var1, "cause")));
   }

   private boolean setSuccess0(V var1) {
      Object var2 = var1;
      if (var1 == null) {
         var2 = SUCCESS;
      }

      return this.setValue0(var2);
   }

   private boolean setValue0(Object var1) {
      AtomicReferenceFieldUpdater var2 = RESULT_UPDATER;
      if (!ExternalSyntheticBackportWithForwarding0.m(var2, this, (Object)null, var1) && !ExternalSyntheticBackportWithForwarding0.m(var2, this, UNCANCELLABLE, var1)) {
         return false;
      } else {
         this.checkNotifyWaiters();
         return true;
      }
   }

   public Promise<V> addListener(GenericFutureListener<? extends Future<? super V>> param1) {
      // $FF: Couldn't be decompiled
   }

   public Promise<V> addListeners(GenericFutureListener<? extends Future<? super V>>... var1) {
      ObjectUtil.checkNotNull(var1, "listeners");
      synchronized(this){}

      label264: {
         Throwable var10000;
         boolean var10001;
         label265: {
            int var3;
            try {
               var3 = var1.length;
            } catch (Throwable var24) {
               var10000 = var24;
               var10001 = false;
               break label265;
            }

            for(int var2 = 0; var2 < var3; ++var2) {
               GenericFutureListener var4 = var1[var2];
               if (var4 == null) {
                  break;
               }

               try {
                  this.addListener0(var4);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label265;
               }
            }

            label245:
            try {
               break label264;
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label245;
            }
         }

         while(true) {
            Throwable var25 = var10000;

            try {
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               continue;
            }
         }
      }

      if (this.isDone()) {
         this.notifyListeners();
      }

      return this;
   }

   public Promise<V> await() throws InterruptedException {
      if (this.isDone()) {
         return this;
      } else if (!Thread.interrupted()) {
         this.checkDeadLock();
         synchronized(this){}

         Throwable var10000;
         boolean var10001;
         while(true) {
            label388: {
               try {
                  if (!this.isDone()) {
                     this.incWaiters();
                     break label388;
                  }
               } catch (Throwable var40) {
                  var10000 = var40;
                  var10001 = false;
                  break;
               }

               try {
                  return this;
               } catch (Throwable var39) {
                  var10000 = var39;
                  var10001 = false;
                  break;
               }
            }

            try {
               this.wait();
            } finally {
               try {
                  this.decWaiters();
               } catch (Throwable var37) {
                  var10000 = var37;
                  var10001 = false;
                  break;
               }
            }
         }

         while(true) {
            Throwable var1 = var10000;

            try {
               throw var1;
            } catch (Throwable var36) {
               var10000 = var36;
               var10001 = false;
               continue;
            }
         }
      } else {
         throw new InterruptedException(this.toString());
      }
   }

   public boolean await(long var1) throws InterruptedException {
      return this.await0(TimeUnit.MILLISECONDS.toNanos(var1), true);
   }

   public boolean await(long var1, TimeUnit var3) throws InterruptedException {
      return this.await0(var3.toNanos(var1), true);
   }

   public Promise<V> awaitUninterruptibly() {
      if (this.isDone()) {
         return this;
      } else {
         this.checkDeadLock();
         boolean var1 = false;
         synchronized(this){}

         label475: {
            Throwable var10000;
            boolean var10001;
            while(true) {
               label466: {
                  try {
                     if (!this.isDone()) {
                        this.incWaiters();
                        break label466;
                     }
                  } catch (Throwable var52) {
                     var10000 = var52;
                     var10001 = false;
                     break;
                  }

                  try {
                     break label475;
                  } catch (Throwable var51) {
                     var10000 = var51;
                     var10001 = false;
                     break;
                  }
               }

               boolean var38 = false;

               label455: {
                  try {
                     var38 = true;
                     this.wait();
                     var38 = false;
                     break label455;
                  } catch (InterruptedException var49) {
                     var38 = false;
                  } finally {
                     if (var38) {
                        try {
                           this.decWaiters();
                        } catch (Throwable var47) {
                           var10000 = var47;
                           var10001 = false;
                           break;
                        }
                     }
                  }

                  var1 = true;
               }

               try {
                  this.decWaiters();
               } catch (Throwable var48) {
                  var10000 = var48;
                  var10001 = false;
                  break;
               }
            }

            while(true) {
               Throwable var2 = var10000;

               try {
                  throw var2;
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  continue;
               }
            }
         }

         if (var1) {
            Thread.currentThread().interrupt();
         }

         return this;
      }
   }

   public boolean awaitUninterruptibly(long var1) {
      try {
         boolean var3 = this.await0(TimeUnit.MILLISECONDS.toNanos(var1), false);
         return var3;
      } catch (InterruptedException var5) {
         throw new InternalError();
      }
   }

   public boolean awaitUninterruptibly(long var1, TimeUnit var3) {
      try {
         boolean var4 = this.await0(var3.toNanos(var1), false);
         return var4;
      } catch (InterruptedException var5) {
         throw new InternalError();
      }
   }

   public boolean cancel(boolean var1) {
      if (ExternalSyntheticBackportWithForwarding0.m(RESULT_UPDATER, this, (Object)null, CANCELLATION_CAUSE_HOLDER)) {
         this.checkNotifyWaiters();
         this.notifyListeners();
         return true;
      } else {
         return false;
      }
   }

   public Throwable cause() {
      Object var1 = this.result;
      Throwable var2;
      if (var1 instanceof CauseHolder) {
         var2 = ((CauseHolder)var1).cause;
      } else {
         var2 = null;
      }

      return var2;
   }

   protected void checkDeadLock() {
      EventExecutor var1 = this.executor();
      if (var1 != null && var1.inEventLoop()) {
         throw new BlockingOperationException(this.toString());
      }
   }

   protected EventExecutor executor() {
      return this.executor;
   }

   public V getNow() {
      Object var1 = this.result;
      return !(var1 instanceof CauseHolder) && var1 != SUCCESS ? var1 : null;
   }

   public boolean isCancellable() {
      boolean var1;
      if (this.result == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isCancelled() {
      return isCancelled0(this.result);
   }

   public boolean isDone() {
      return isDone0(this.result);
   }

   public boolean isSuccess() {
      Object var2 = this.result;
      boolean var1;
      if (var2 != null && var2 != UNCANCELLABLE && !(var2 instanceof CauseHolder)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   void notifyProgressiveListeners(long var1, long var3) {
      Object var7 = this.progressiveListeners();
      if (var7 != null) {
         ProgressiveFuture var6 = (ProgressiveFuture)this;
         EventExecutor var5 = this.executor();
         if (var5.inEventLoop()) {
            if (var7 instanceof GenericProgressiveFutureListener[]) {
               notifyProgressiveListeners0(var6, (GenericProgressiveFutureListener[])var7, var1, var3);
            } else {
               notifyProgressiveListener0(var6, (GenericProgressiveFutureListener)var7, var1, var3);
            }
         } else if (var7 instanceof GenericProgressiveFutureListener[]) {
            safeExecute(var5, new Runnable(this, var6, (GenericProgressiveFutureListener[])var7, var1, var3) {
               final DefaultPromise this$0;
               final GenericProgressiveFutureListener[] val$array;
               final long val$progress;
               final ProgressiveFuture val$self;
               final long val$total;

               {
                  this.this$0 = var1;
                  this.val$self = var2;
                  this.val$array = var3;
                  this.val$progress = var4;
                  this.val$total = var6;
               }

               public void run() {
                  DefaultPromise.notifyProgressiveListeners0(this.val$self, this.val$array, this.val$progress, this.val$total);
               }
            });
         } else {
            safeExecute(var5, new Runnable(this, var6, (GenericProgressiveFutureListener)var7, var1, var3) {
               final DefaultPromise this$0;
               final GenericProgressiveFutureListener val$l;
               final long val$progress;
               final ProgressiveFuture val$self;
               final long val$total;

               {
                  this.this$0 = var1;
                  this.val$self = var2;
                  this.val$l = var3;
                  this.val$progress = var4;
                  this.val$total = var6;
               }

               public void run() {
                  DefaultPromise.notifyProgressiveListener0(this.val$self, this.val$l, this.val$progress, this.val$total);
               }
            });
         }

      }
   }

   public Promise<V> removeListener(GenericFutureListener<? extends Future<? super V>> param1) {
      // $FF: Couldn't be decompiled
   }

   public Promise<V> removeListeners(GenericFutureListener<? extends Future<? super V>>... var1) {
      ObjectUtil.checkNotNull(var1, "listeners");
      synchronized(this){}

      Throwable var10000;
      boolean var10001;
      label231: {
         int var3;
         try {
            var3 = var1.length;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label231;
         }

         for(int var2 = 0; var2 < var3; ++var2) {
            GenericFutureListener var4 = var1[var2];
            if (var4 == null) {
               break;
            }

            try {
               this.removeListener0(var4);
            } catch (Throwable var23) {
               var10000 = var23;
               var10001 = false;
               break label231;
            }
         }

         label213:
         try {
            return this;
         } catch (Throwable var22) {
            var10000 = var22;
            var10001 = false;
            break label213;
         }
      }

      while(true) {
         Throwable var25 = var10000;

         try {
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            var10001 = false;
            continue;
         }
      }
   }

   public Promise<V> setFailure(Throwable var1) {
      if (this.setFailure0(var1)) {
         this.notifyListeners();
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("complete already: ");
         var2.append(this);
         throw new IllegalStateException(var2.toString(), var1);
      }
   }

   public Promise<V> setSuccess(V var1) {
      if (this.setSuccess0(var1)) {
         this.notifyListeners();
         return this;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("complete already: ");
         var2.append(this);
         throw new IllegalStateException(var2.toString());
      }
   }

   public boolean setUncancellable() {
      boolean var1 = ExternalSyntheticBackportWithForwarding0.m(RESULT_UPDATER, this, (Object)null, UNCANCELLABLE);
      boolean var2 = true;
      if (var1) {
         return true;
      } else {
         Object var3 = this.result;
         var1 = var2;
         if (isDone0(var3)) {
            if (!isCancelled0(var3)) {
               var1 = var2;
            } else {
               var1 = false;
            }
         }

         return var1;
      }
   }

   public Promise<V> sync() throws InterruptedException {
      this.await();
      this.rethrowIfFailed();
      return this;
   }

   public Promise<V> syncUninterruptibly() {
      this.awaitUninterruptibly();
      this.rethrowIfFailed();
      return this;
   }

   public String toString() {
      return this.toStringBuilder().toString();
   }

   protected StringBuilder toStringBuilder() {
      StringBuilder var2 = new StringBuilder(64);
      var2.append(StringUtil.simpleClassName((Object)this));
      var2.append('@');
      var2.append(Integer.toHexString(this.hashCode()));
      Object var1 = this.result;
      if (var1 == SUCCESS) {
         var2.append("(success)");
      } else if (var1 == UNCANCELLABLE) {
         var2.append("(uncancellable)");
      } else if (var1 instanceof CauseHolder) {
         var2.append("(failure: ");
         var2.append(((CauseHolder)var1).cause);
         var2.append(')');
      } else if (var1 != null) {
         var2.append("(success: ");
         var2.append(var1);
         var2.append(')');
      } else {
         var2.append("(incomplete)");
      }

      return var2;
   }

   public boolean tryFailure(Throwable var1) {
      if (this.setFailure0(var1)) {
         this.notifyListeners();
         return true;
      } else {
         return false;
      }
   }

   public boolean trySuccess(V var1) {
      if (this.setSuccess0(var1)) {
         this.notifyListeners();
         return true;
      } else {
         return false;
      }
   }

   private static final class CauseHolder {
      final Throwable cause;

      CauseHolder(Throwable var1) {
         this.cause = var1;
      }
   }
}
