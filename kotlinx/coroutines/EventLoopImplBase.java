package kotlinx.coroutines;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.internal.LockFreeTaskQueueCore;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.internal.ThreadSafeHeap;
import kotlinx.coroutines.internal.ThreadSafeHeapNode;

@Metadata(
   d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b \u0018\u00002\u0002092\u00020::\u00044567B\u0007¢\u0006\u0004\b\u0001\u0010\u0002J\u000f\u0010\u0004\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0004\u0010\u0002J\u0017\u0010\u0007\u001a\n\u0018\u00010\u0005j\u0004\u0018\u0001`\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\t2\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0004\b\f\u0010\rJ\u001b\u0010\u000f\u001a\u00020\u00032\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001b\u0010\u0012\u001a\u00020\u00112\n\u0010\u000e\u001a\u00060\u0005j\u0002`\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0017\u001a\u00020\u0003H\u0002¢\u0006\u0004\b\u0017\u0010\u0002J\u000f\u0010\u0018\u001a\u00020\u0003H\u0004¢\u0006\u0004\b\u0018\u0010\u0002J\u001d\u0010\u001c\u001a\u00020\u00032\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001c\u0010\u001dJ\u001f\u0010\u001f\u001a\u00020\u001e2\u0006\u0010\u0019\u001a\u00020\u00142\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b\u001f\u0010 J#\u0010#\u001a\u00020\"2\u0006\u0010!\u001a\u00020\u00142\n\u0010\u000b\u001a\u00060\u0005j\u0002`\u0006H\u0004¢\u0006\u0004\b#\u0010$J%\u0010'\u001a\u00020\u00032\u0006\u0010!\u001a\u00020\u00142\f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030%H\u0016¢\u0006\u0004\b'\u0010(J\u0017\u0010)\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\u001aH\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0003H\u0016¢\u0006\u0004\b+\u0010\u0002R$\u0010-\u001a\u00020\u00112\u0006\u0010,\u001a\u00020\u00118B@BX\u0082\u000e¢\u0006\f\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R\u0014\u00101\u001a\u00020\u00118TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b1\u0010.R\u0014\u00103\u001a\u00020\u00148TX\u0094\u0004¢\u0006\u0006\u001a\u0004\b2\u0010\u0016¨\u00068"},
   d2 = {"Lkotlinx/coroutines/EventLoopImplBase;", "<init>", "()V", "", "closeQueue", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dequeue", "()Ljava/lang/Runnable;", "Lkotlin/coroutines/CoroutineContext;", "context", "block", "dispatch", "(Lkotlin/coroutines/CoroutineContext;Ljava/lang/Runnable;)V", "task", "enqueue", "(Ljava/lang/Runnable;)V", "", "enqueueImpl", "(Ljava/lang/Runnable;)Z", "", "processNextEvent", "()J", "rescheduleAllDelayed", "resetAll", "now", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "delayedTask", "schedule", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)V", "", "scheduleImpl", "(JLkotlinx/coroutines/EventLoopImplBase$DelayedTask;)I", "timeMillis", "Lkotlinx/coroutines/DisposableHandle;", "scheduleInvokeOnTimeout", "(JLjava/lang/Runnable;)Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/CancellableContinuation;", "continuation", "scheduleResumeAfterDelay", "(JLkotlinx/coroutines/CancellableContinuation;)V", "shouldUnpark", "(Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;)Z", "shutdown", "value", "isCompleted", "()Z", "setCompleted", "(Z)V", "isEmpty", "getNextTime", "nextTime", "DelayedResumeTask", "DelayedRunnableTask", "DelayedTask", "DelayedTaskQueue", "kotlinx-coroutines-core", "Lkotlinx/coroutines/EventLoopImplPlatform;", "Lkotlinx/coroutines/Delay;"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class EventLoopImplBase extends EventLoopImplPlatform implements Delay {
   private static final AtomicReferenceFieldUpdater _delayed$FU;
   private static final AtomicReferenceFieldUpdater _queue$FU;
   private volatile Object _delayed = null;
   private volatile int _isCompleted = 0;
   private volatile Object _queue = null;

   static {
      Class var0 = EventLoopImplBase.class;
      _queue$FU = AtomicReferenceFieldUpdater.newUpdater(var0, Object.class, "_queue");
      _delayed$FU = AtomicReferenceFieldUpdater.newUpdater(var0, Object.class, "_delayed");
   }

   // $FF: synthetic method
   public static final boolean access$isCompleted(EventLoopImplBase var0) {
      return var0.isCompleted();
   }

   private final void closeQueue() {
      if (DebugKt.getASSERTIONS_ENABLED() && !this.isCompleted()) {
         throw new AssertionError();
      } else {
         label30:
         do {
            LockFreeTaskQueueCore var1;
            Object var2;
            do {
               var2 = this._queue;
               if (var2 == null) {
                  continue label30;
               }

               if (var2 instanceof LockFreeTaskQueueCore) {
                  ((LockFreeTaskQueueCore)var2).close();
                  return;
               }

               if (var2 == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                  return;
               }

               var1 = new LockFreeTaskQueueCore(8, true);
               Objects.requireNonNull(var2, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
               var1.addLast((Runnable)var2);
            } while(!ExternalSyntheticBackportWithForwarding0.m(_queue$FU, this, var2, var1));

            return;
         } while(!ExternalSyntheticBackportWithForwarding0.m(_queue$FU, this, (Object)null, EventLoop_commonKt.access$getCLOSED_EMPTY$p()));

      }
   }

   private final Runnable dequeue() {
      while(true) {
         Object var2 = this._queue;
         if (var2 == null) {
            return null;
         }

         if (var2 instanceof LockFreeTaskQueueCore) {
            Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
            LockFreeTaskQueueCore var3 = (LockFreeTaskQueueCore)var2;
            Object var1 = var3.removeFirstOrNull();
            if (var1 != LockFreeTaskQueueCore.REMOVE_FROZEN) {
               return (Runnable)var1;
            }

            ExternalSyntheticBackportWithForwarding0.m(_queue$FU, this, var2, var3.next());
         } else {
            if (var2 == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
               return null;
            }

            if (ExternalSyntheticBackportWithForwarding0.m(_queue$FU, this, var2, (Object)null)) {
               Objects.requireNonNull(var2, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
               return (Runnable)var2;
            }
         }
      }
   }

   private final boolean enqueueImpl(Runnable var1) {
      while(true) {
         Object var3 = this._queue;
         if (this.isCompleted()) {
            return false;
         }

         if (var3 == null) {
            if (ExternalSyntheticBackportWithForwarding0.m(_queue$FU, this, (Object)null, var1)) {
               return true;
            }
         } else {
            LockFreeTaskQueueCore var4;
            if (var3 instanceof LockFreeTaskQueueCore) {
               Objects.requireNonNull(var3, "null cannot be cast to non-null type kotlinx.coroutines.internal.LockFreeTaskQueueCore<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }>{ kotlinx.coroutines.EventLoop_commonKt.Queue<java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }> }");
               var4 = (LockFreeTaskQueueCore)var3;
               int var2 = var4.addLast(var1);
               if (var2 == 0) {
                  return true;
               }

               if (var2 != 1) {
                  if (var2 == 2) {
                     return false;
                  }
               } else {
                  ExternalSyntheticBackportWithForwarding0.m(_queue$FU, this, var3, var4.next());
               }
            } else {
               if (var3 == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                  return false;
               }

               var4 = new LockFreeTaskQueueCore(8, true);
               Objects.requireNonNull(var3, "null cannot be cast to non-null type java.lang.Runnable{ kotlinx.coroutines.RunnableKt.Runnable }");
               var4.addLast((Runnable)var3);
               var4.addLast(var1);
               if (ExternalSyntheticBackportWithForwarding0.m(_queue$FU, this, var3, var4)) {
                  return true;
               }
            }
         }
      }
   }

   private final boolean isCompleted() {
      return (boolean)this._isCompleted;
   }

   private final void rescheduleAllDelayed() {
      AbstractTimeSource var3 = AbstractTimeSourceKt.getTimeSource();
      Long var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = var3.nanoTime();
      }

      long var1;
      if (var4 == null) {
         var1 = System.nanoTime();
      } else {
         var1 = var4;
      }

      while(true) {
         DelayedTaskQueue var5 = (DelayedTaskQueue)this._delayed;
         DelayedTask var6;
         if (var5 == null) {
            var6 = null;
         } else {
            var6 = (DelayedTask)var5.removeFirstOrNull();
         }

         if (var6 == null) {
            return;
         }

         this.reschedule(var1, var6);
      }
   }

   private final int scheduleImpl(long var1, DelayedTask var3) {
      if (this.isCompleted()) {
         return 1;
      } else {
         DelayedTaskQueue var5 = (DelayedTaskQueue)this._delayed;
         DelayedTaskQueue var4 = var5;
         if (var5 == null) {
            EventLoopImplBase var6 = (EventLoopImplBase)this;
            ExternalSyntheticBackportWithForwarding0.m(_delayed$FU, this, (Object)null, new DelayedTaskQueue(var1));
            Object var7 = this._delayed;
            Intrinsics.checkNotNull(var7);
            var4 = (DelayedTaskQueue)var7;
         }

         return var3.scheduleTask(var1, var4, this);
      }
   }

   private final void setCompleted(boolean var1) {
      this._isCompleted = var1;
   }

   private final boolean shouldUnpark(DelayedTask var1) {
      DelayedTaskQueue var3 = (DelayedTaskQueue)this._delayed;
      DelayedTask var4;
      if (var3 == null) {
         var4 = null;
      } else {
         var4 = (DelayedTask)var3.peek();
      }

      boolean var2;
      if (var4 == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated without replacement as an internal method never intended for public use"
   )
   public Object delay(long var1, Continuation<? super Unit> var3) {
      return Delay.DefaultImpls.delay((Delay)this, var1, var3);
   }

   public final void dispatch(CoroutineContext var1, Runnable var2) {
      this.enqueue(var2);
   }

   public void enqueue(Runnable var1) {
      if (this.enqueueImpl(var1)) {
         this.unpark();
      } else {
         DefaultExecutor.INSTANCE.enqueue(var1);
      }

   }

   protected long getNextTime() {
      if (super.getNextTime() == 0L) {
         return 0L;
      } else {
         Object var5 = this._queue;
         if (var5 != null) {
            if (!(var5 instanceof LockFreeTaskQueueCore)) {
               if (var5 == EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                  return Long.MAX_VALUE;
               }

               return 0L;
            }

            if (!((LockFreeTaskQueueCore)var5).isEmpty()) {
               return 0L;
            }
         }

         DelayedTaskQueue var7 = (DelayedTaskQueue)this._delayed;
         Object var6 = null;
         DelayedTask var8;
         if (var7 == null) {
            var8 = null;
         } else {
            var8 = (DelayedTask)var7.peek();
         }

         if (var8 == null) {
            return Long.MAX_VALUE;
         } else {
            long var3 = var8.nanoTime;
            AbstractTimeSource var9 = AbstractTimeSourceKt.getTimeSource();
            Long var10;
            if (var9 == null) {
               var10 = (Long)var6;
            } else {
               var10 = var9.nanoTime();
            }

            long var1;
            if (var10 == null) {
               var1 = System.nanoTime();
            } else {
               var1 = var10;
            }

            return RangesKt.coerceAtLeast(var3 - var1, 0L);
         }
      }
   }

   public DisposableHandle invokeOnTimeout(long var1, Runnable var3, CoroutineContext var4) {
      return Delay.DefaultImpls.invokeOnTimeout((Delay)this, var1, var3, var4);
   }

   protected boolean isEmpty() {
      boolean var2 = this.isUnconfinedQueueEmpty();
      boolean var1 = false;
      if (!var2) {
         return false;
      } else {
         DelayedTaskQueue var3 = (DelayedTaskQueue)this._delayed;
         if (var3 != null && !var3.isEmpty()) {
            return false;
         } else {
            Object var4 = this._queue;
            if (var4 != null) {
               if (var4 instanceof LockFreeTaskQueueCore) {
                  var1 = ((LockFreeTaskQueueCore)var4).isEmpty();
                  return var1;
               }

               if (var4 != EventLoop_commonKt.access$getCLOSED_EMPTY$p()) {
                  return var1;
               }
            }

            var1 = true;
            return var1;
         }
      }
   }

   public long processNextEvent() {
      if (this.processUnconfinedEvent()) {
         return 0L;
      } else {
         DelayedTaskQueue var5 = (DelayedTaskQueue)this._delayed;
         if (var5 != null && !var5.isEmpty()) {
            AbstractTimeSource var4 = AbstractTimeSourceKt.getTimeSource();
            Long var27;
            if (var4 == null) {
               var27 = null;
            } else {
               var27 = var4.nanoTime();
            }

            long var2;
            if (var27 == null) {
               var2 = System.nanoTime();
            } else {
               var2 = var27;
            }

            ThreadSafeHeapNode var28;
            do {
               ThreadSafeHeap var6 = (ThreadSafeHeap)var5;
               synchronized(var6){}

               Throwable var10000;
               label403: {
                  boolean var10001;
                  try {
                     var28 = var6.firstImpl();
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label403;
                  }

                  if (var28 == null) {
                     var28 = null;
                     continue;
                  }

                  boolean var1;
                  label386: {
                     try {
                        DelayedTask var29 = (DelayedTask)var28;
                        if (var29.timeToExecute(var2)) {
                           var1 = this.enqueueImpl((Runnable)var29);
                           break label386;
                        }
                     } catch (Throwable var25) {
                        var10000 = var25;
                        var10001 = false;
                        break label403;
                     }

                     var1 = false;
                  }

                  if (var1) {
                     label375:
                     try {
                        var28 = var6.removeAtImpl(0);
                     } catch (Throwable var23) {
                        var10000 = var23;
                        var10001 = false;
                        break label375;
                     }
                  } else {
                     label378: {
                        try {
                           var28 = (ThreadSafeHeapNode)null;
                        } catch (Throwable var24) {
                           var10000 = var24;
                           var10001 = false;
                           break label378;
                        }

                        var28 = null;
                     }
                  }
                  continue;
               }

               Throwable var30 = var10000;
               throw var30;
            } while((DelayedTask)var28 != null);
         }

         Runnable var31 = this.dequeue();
         if (var31 != null) {
            var31.run();
            return 0L;
         } else {
            return this.getNextTime();
         }
      }
   }

   protected final void resetAll() {
      this._queue = null;
      this._delayed = null;
   }

   public final void schedule(long var1, DelayedTask var3) {
      int var4 = this.scheduleImpl(var1, var3);
      if (var4 != 0) {
         if (var4 != 1) {
            if (var4 != 2) {
               throw new IllegalStateException("unexpected result".toString());
            }
         } else {
            this.reschedule(var1, var3);
         }
      } else if (this.shouldUnpark(var3)) {
         this.unpark();
      }

   }

   protected final DisposableHandle scheduleInvokeOnTimeout(long var1, Runnable var3) {
      long var4 = EventLoop_commonKt.delayToNanos(var1);
      DisposableHandle var9;
      if (var4 < 4611686018427387903L) {
         AbstractTimeSource var6 = AbstractTimeSourceKt.getTimeSource();
         Long var7;
         if (var6 == null) {
            var7 = null;
         } else {
            var7 = var6.nanoTime();
         }

         if (var7 == null) {
            var1 = System.nanoTime();
         } else {
            var1 = var7;
         }

         DelayedRunnableTask var8 = new DelayedRunnableTask(var4 + var1, var3);
         this.schedule(var1, (DelayedTask)var8);
         var9 = (DisposableHandle)var8;
      } else {
         var9 = (DisposableHandle)NonDisposableHandle.INSTANCE;
      }

      return var9;
   }

   public void scheduleResumeAfterDelay(long var1, CancellableContinuation<? super Unit> var3) {
      long var4 = EventLoop_commonKt.delayToNanos(var1);
      if (var4 < 4611686018427387903L) {
         AbstractTimeSource var6 = AbstractTimeSourceKt.getTimeSource();
         Long var7;
         if (var6 == null) {
            var7 = null;
         } else {
            var7 = var6.nanoTime();
         }

         if (var7 == null) {
            var1 = System.nanoTime();
         } else {
            var1 = var7;
         }

         DelayedResumeTask var8 = new DelayedResumeTask(this, var4 + var1, var3);
         CancellableContinuationKt.disposeOnCancellation(var3, (DisposableHandle)var8);
         this.schedule(var1, (DelayedTask)var8);
      }

   }

   public void shutdown() {
      ThreadLocalEventLoop.INSTANCE.resetEventLoop$kotlinx_coroutines_core();
      this.setCompleted(true);
      this.closeQueue();

      while(this.processNextEvent() <= 0L) {
      }

      this.rescheduleAllDelayed();
   }

   @Metadata(
      d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\u0006H\u0016J\b\u0010\t\u001a\u00020\nH\u0016R\u0014\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000b"},
      d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedResumeTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/EventLoopImplBase;JLkotlinx/coroutines/CancellableContinuation;)V", "run", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class DelayedResumeTask extends DelayedTask {
      private final CancellableContinuation<Unit> cont;
      final EventLoopImplBase this$0;

      public DelayedResumeTask(EventLoopImplBase var1, long var2, CancellableContinuation var4) {
         super(var2);
         this.this$0 = var1;
         this.cont = var4;
      }

      public void run() {
         this.cont.resumeUndispatched((CoroutineDispatcher)this.this$0, Unit.INSTANCE);
      }

      public String toString() {
         return Intrinsics.stringPlus(super.toString(), this.cont);
      }
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006¢\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016R\u0012\u0010\u0004\u001a\u00060\u0005j\u0002`\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedRunnableTask;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "nanoTime", "", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "(JLjava/lang/Runnable;)V", "run", "", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class DelayedRunnableTask extends DelayedTask {
      private final Runnable block;

      public DelayedRunnableTask(long var1, Runnable var3) {
         super(var1);
         this.block = var3;
      }

      public void run() {
         this.block.run();
      }

      public String toString() {
         return Intrinsics.stringPlus(super.toString(), this.block);
      }
   }

   @Metadata(
      d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\b \u0018\u00002\u00060\u0001j\u0002`\u00022\b\u0012\u0004\u0012\u00020\u00000\u00032\u00020\u00042\u00020\u0005B\r\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0011\u0010\u0018\u001a\u00020\u00132\u0006\u0010\u0019\u001a\u00020\u0000H\u0096\u0002J\u0006\u0010\u001a\u001a\u00020\u001bJ\u001e\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u001d\u001a\u00020\u00072\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!J\u000e\u0010\"\u001a\u00020#2\u0006\u0010\u001d\u001a\u00020\u0007J\b\u0010$\u001a\u00020%H\u0016R\u0010\u0010\t\u001a\u0004\u0018\u00010\nX\u0082\u000e¢\u0006\u0002\n\u0000R0\u0010\r\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f2\f\u0010\u000b\u001a\b\u0012\u0002\b\u0003\u0018\u00010\f8V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u0012\u0010\u0006\u001a\u00020\u00078\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006&"},
      d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "", "Lkotlinx/coroutines/DisposableHandle;", "Lkotlinx/coroutines/internal/ThreadSafeHeapNode;", "nanoTime", "", "(J)V", "_heap", "", "value", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "heap", "getHeap", "()Lkotlinx/coroutines/internal/ThreadSafeHeap;", "setHeap", "(Lkotlinx/coroutines/internal/ThreadSafeHeap;)V", "index", "", "getIndex", "()I", "setIndex", "(I)V", "compareTo", "other", "dispose", "", "scheduleTask", "now", "delayed", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "eventLoop", "Lkotlinx/coroutines/EventLoopImplBase;", "timeToExecute", "", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public abstract static class DelayedTask implements Runnable, Comparable<DelayedTask>, DisposableHandle, ThreadSafeHeapNode {
      private Object _heap;
      private int index;
      public long nanoTime;

      public DelayedTask(long var1) {
         this.nanoTime = var1;
         this.index = -1;
      }

      public int compareTo(DelayedTask var1) {
         long var4;
         int var2 = (var4 = this.nanoTime - var1.nanoTime - 0L) == 0L ? 0 : (var4 < 0L ? -1 : 1);
         byte var3;
         if (var2 > 0) {
            var3 = 1;
         } else if (var2 < 0) {
            var3 = -1;
         } else {
            var3 = 0;
         }

         return var3;
      }

      public final void dispose() {
         synchronized(this){}

         Throwable var10000;
         label227: {
            Symbol var1;
            boolean var10001;
            Object var2;
            try {
               var2 = this._heap;
               var1 = EventLoop_commonKt.access$getDISPOSED_TASK$p();
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label227;
            }

            if (var2 == var1) {
               return;
            }

            DelayedTaskQueue var23;
            label217: {
               try {
                  if (var2 instanceof DelayedTaskQueue) {
                     var23 = (DelayedTaskQueue)var2;
                     break label217;
                  }
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label227;
               }

               var23 = null;
            }

            if (var23 != null) {
               try {
                  var23.remove((ThreadSafeHeapNode)this);
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label227;
               }
            }

            label206:
            try {
               this._heap = EventLoop_commonKt.access$getDISPOSED_TASK$p();
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               var10001 = false;
               break label206;
            }
         }

         Throwable var24 = var10000;
         throw var24;
      }

      public ThreadSafeHeap<?> getHeap() {
         Object var1 = this._heap;
         ThreadSafeHeap var2;
         if (var1 instanceof ThreadSafeHeap) {
            var2 = (ThreadSafeHeap)var1;
         } else {
            var2 = null;
         }

         return var2;
      }

      public int getIndex() {
         return this.index;
      }

      public final int scheduleTask(long param1, DelayedTaskQueue param3, EventLoopImplBase param4) {
         // $FF: Couldn't be decompiled
      }

      public void setHeap(ThreadSafeHeap<?> var1) {
         boolean var2;
         if (this._heap != EventLoop_commonKt.access$getDISPOSED_TASK$p()) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            this._heap = var1;
         } else {
            throw new IllegalArgumentException("Failed requirement.".toString());
         }
      }

      public void setIndex(int var1) {
         this.index = var1;
      }

      public final boolean timeToExecute(long var1) {
         boolean var3;
         if (var1 - this.nanoTime >= 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Delayed[nanos=");
         var1.append(this.nanoTime);
         var1.append(']');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005R\u0012\u0010\u0003\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0006"},
      d2 = {"Lkotlinx/coroutines/EventLoopImplBase$DelayedTaskQueue;", "Lkotlinx/coroutines/internal/ThreadSafeHeap;", "Lkotlinx/coroutines/EventLoopImplBase$DelayedTask;", "timeNow", "", "(J)V", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DelayedTaskQueue extends ThreadSafeHeap<DelayedTask> {
      public long timeNow;

      public DelayedTaskQueue(long var1) {
         this.timeNow = var1;
      }
   }
}
