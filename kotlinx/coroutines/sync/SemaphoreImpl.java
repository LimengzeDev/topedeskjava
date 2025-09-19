package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicLongFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancelHandlerBase;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListKt;
import kotlinx.coroutines.internal.ConcurrentLinkedListNode;
import kotlinx.coroutines.internal.Segment;
import kotlinx.coroutines.internal.SegmentOrClosed;
import kotlinx.coroutines.internal.Symbol;

@Metadata(
   d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\b\u0004\n\u0002\u0018\u0002\b\u0002\u0018\u00002\u00020\u001eB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0013\u0010\u0007\u001a\u00020\u0006H\u0096@ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\bJ\u0013\u0010\t\u001a\u00020\u0006H\u0082@ø\u0001\u0000¢\u0006\u0004\b\t\u0010\bJ\u001d\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\fH\u0002¢\u0006\u0004\b\u0013\u0010\u0012J\u0019\u0010\u0014\u001a\u00020\f*\b\u0012\u0004\u0012\u00020\u00060\nH\u0002¢\u0006\u0004\b\u0014\u0010\u000eR\u0014\u0010\u0017\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R \u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00060\u00188\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u0002\u001a\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\u001c\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"},
   d2 = {"Lkotlinx/coroutines/sync/SemaphoreImpl;", "", "permits", "acquiredPermits", "<init>", "(II)V", "", "acquire", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "acquireSlowPath", "Lkotlinx/coroutines/CancellableContinuation;", "cont", "", "addAcquireToQueue", "(Lkotlinx/coroutines/CancellableContinuation;)Z", "release", "()V", "tryAcquire", "()Z", "tryResumeNextFromQueue", "tryResumeAcquire", "getAvailablePermits", "()I", "availablePermits", "Lkotlin/Function1;", "", "onCancellationRelease", "Lkotlin/jvm/functions/Function1;", "I", "kotlinx-coroutines-core", "Lkotlinx/coroutines/sync/Semaphore;"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class SemaphoreImpl implements Semaphore {
   static final AtomicIntegerFieldUpdater _availablePermits$FU;
   private static final AtomicLongFieldUpdater deqIdx$FU;
   private static final AtomicLongFieldUpdater enqIdx$FU;
   private static final AtomicReferenceFieldUpdater head$FU;
   private static final AtomicReferenceFieldUpdater tail$FU;
   volatile int _availablePermits;
   private volatile long deqIdx;
   private volatile long enqIdx;
   private volatile Object head;
   private final Function1<Throwable, Unit> onCancellationRelease;
   private final int permits;
   private volatile Object tail;

   static {
      Class var0 = SemaphoreImpl.class;
      head$FU = AtomicReferenceFieldUpdater.newUpdater(var0, Object.class, "head");
      deqIdx$FU = AtomicLongFieldUpdater.newUpdater(var0, "deqIdx");
      tail$FU = AtomicReferenceFieldUpdater.newUpdater(var0, Object.class, "tail");
      enqIdx$FU = AtomicLongFieldUpdater.newUpdater(var0, "enqIdx");
      _availablePermits$FU = AtomicIntegerFieldUpdater.newUpdater(var0, "_availablePermits");
   }

   public SemaphoreImpl(int var1, int var2) {
      this.permits = var1;
      this.deqIdx = 0L;
      this.enqIdx = 0L;
      boolean var4 = true;
      boolean var3;
      if (var1 > 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (!var3) {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Semaphore should have at least 1 permit, but had ", var1).toString());
      } else {
         if (var2 >= 0 && var2 <= var1) {
            var3 = var4;
         } else {
            var3 = false;
         }

         if (var3) {
            SemaphoreSegment var5 = new SemaphoreSegment(0L, (SemaphoreSegment)null, 2);
            this.head = var5;
            this.tail = var5;
            this._availablePermits = var1 - var2;
            this.onCancellationRelease = (Function1)(new Function1<Throwable, Unit>(this) {
               final SemaphoreImpl this$0;

               {
                  this.this$0 = var1;
               }

               public final void invoke(Throwable var1) {
                  this.this$0.release();
               }
            });
         } else {
            throw new IllegalArgumentException(Intrinsics.stringPlus("The number of acquired permits should be in 0..", var1).toString());
         }
      }
   }

   // $FF: synthetic method
   public static final Object access$acquireSlowPath(SemaphoreImpl var0, Continuation var1) {
      return var0.acquireSlowPath(var1);
   }

   // $FF: synthetic method
   public static final boolean access$addAcquireToQueue(SemaphoreImpl var0, CancellableContinuation var1) {
      return var0.addAcquireToQueue(var1);
   }

   // $FF: synthetic method
   public static final Function1 access$getOnCancellationRelease$p(SemaphoreImpl var0) {
      return var0.onCancellationRelease;
   }

   private final Object acquireSlowPath(Continuation<? super Unit> var1) {
      CancellableContinuationImpl var2 = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var1));
      CancellableContinuation var3 = (CancellableContinuation)var2;

      while(!access$addAcquireToQueue(this, var3)) {
         if (_availablePermits$FU.getAndDecrement(this) > 0) {
            var3.resume(Unit.INSTANCE, access$getOnCancellationRelease$p(this));
            break;
         }
      }

      Object var4 = var2.getResult();
      if (var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
   }

   private final boolean addAcquireToQueue(CancellableContinuation<? super Unit> var1) {
      SemaphoreSegment var12 = (SemaphoreSegment)this.tail;
      long var6 = enqIdx$FU.getAndIncrement(this);
      long var4 = var6 / (long)SemaphoreKt.access$getSEGMENT_SIZE$p();

      boolean var2;
      boolean var3;
      Object var9;
      do {
         Segment var10 = (Segment)var12;

         Segment var11;
         label69:
         while(true) {
            Segment var14;
            while(true) {
               if (var10.getId() >= var4 && !var10.getRemoved()) {
                  var9 = SegmentOrClosed.constructor-impl(var10);
                  break label69;
               }

               var9 = ConcurrentLinkedListNode.access$getNextOrClosed((ConcurrentLinkedListNode)var10);
               if (var9 == ConcurrentLinkedListKt.access$getCLOSED$p()) {
                  var9 = SegmentOrClosed.constructor-impl(ConcurrentLinkedListKt.access$getCLOSED$p());
                  break label69;
               }

               var14 = (Segment)((ConcurrentLinkedListNode)var9);
               if (var14 != null) {
                  break;
               }

               var11 = (Segment)SemaphoreKt.access$createSegment(var10.getId() + 1L, (SemaphoreSegment)var10);
               if (var10.trySetNext((ConcurrentLinkedListNode)var11)) {
                  var14 = var11;
                  if (var10.getRemoved()) {
                     var10.remove();
                     var14 = var11;
                  }
                  break;
               }
            }

            var10 = var14;
         }

         boolean var8 = SegmentOrClosed.isClosed-impl(var9);
         var3 = true;
         if (var8) {
            break;
         }

         var11 = SegmentOrClosed.getSegment-impl(var9);

         while(true) {
            var10 = (Segment)this.tail;
            if (var10.getId() < var11.getId()) {
               if (!var11.tryIncPointers$kotlinx_coroutines_core()) {
                  var2 = false;
                  break;
               }

               if (!ExternalSyntheticBackportWithForwarding0.m(tail$FU, this, var10, var11)) {
                  if (var11.decPointers$kotlinx_coroutines_core()) {
                     var11.remove();
                  }
                  continue;
               }

               if (var10.decPointers$kotlinx_coroutines_core()) {
                  var10.remove();
               }
            }

            var2 = true;
            break;
         }
      } while(!var2);

      SemaphoreSegment var15 = (SemaphoreSegment)SegmentOrClosed.getSegment-impl(var9);
      int var13 = (int)(var6 % (long)SemaphoreKt.access$getSEGMENT_SIZE$p());
      if (var15.acquirers.compareAndSet(var13, (Object)null, var1)) {
         var1.invokeOnCancellation((Function1)((CancelHandlerBase)(new CancelSemaphoreAcquisitionHandler(var15, var13))));
         return true;
      } else {
         Symbol var16 = SemaphoreKt.access$getPERMIT$p();
         Symbol var17 = SemaphoreKt.access$getTAKEN$p();
         if (var15.acquirers.compareAndSet(var13, var16, var17)) {
            var1.resume(Unit.INSTANCE, this.onCancellationRelease);
            return true;
         } else {
            if (DebugKt.getASSERTIONS_ENABLED()) {
               if (var15.acquirers.get(var13) == SemaphoreKt.access$getBROKEN$p()) {
                  var2 = var3;
               } else {
                  var2 = false;
               }

               if (!var2) {
                  throw new AssertionError();
               }
            }

            return false;
         }
      }
   }

   private final boolean tryResumeAcquire(CancellableContinuation<? super Unit> var1) {
      Object var2 = var1.tryResume(Unit.INSTANCE, (Object)null, this.onCancellationRelease);
      if (var2 == null) {
         return false;
      } else {
         var1.completeResume(var2);
         return true;
      }
   }

   private final boolean tryResumeNextFromQueue() {
      SemaphoreSegment var13 = (SemaphoreSegment)this.head;
      long var8 = deqIdx$FU.getAndIncrement(this);
      long var6 = var8 / (long)SemaphoreKt.access$getSEGMENT_SIZE$p();

      boolean var1;
      byte var2;
      Object var10;
      do {
         Segment var11 = (Segment)var13;

         Segment var12;
         label70:
         while(true) {
            Segment var15;
            while(true) {
               if (var11.getId() >= var6 && !var11.getRemoved()) {
                  var10 = SegmentOrClosed.constructor-impl(var11);
                  break label70;
               }

               var10 = ConcurrentLinkedListNode.access$getNextOrClosed((ConcurrentLinkedListNode)var11);
               if (var10 == ConcurrentLinkedListKt.access$getCLOSED$p()) {
                  var10 = SegmentOrClosed.constructor-impl(ConcurrentLinkedListKt.access$getCLOSED$p());
                  break label70;
               }

               var15 = (Segment)((ConcurrentLinkedListNode)var10);
               if (var15 != null) {
                  break;
               }

               var12 = (Segment)SemaphoreKt.access$createSegment(var11.getId() + 1L, (SemaphoreSegment)var11);
               if (var11.trySetNext((ConcurrentLinkedListNode)var12)) {
                  var15 = var12;
                  if (var11.getRemoved()) {
                     var11.remove();
                     var15 = var12;
                  }
                  break;
               }
            }

            var11 = var15;
         }

         boolean var5 = SegmentOrClosed.isClosed-impl(var10);
         var2 = 0;
         if (var5) {
            break;
         }

         var12 = SegmentOrClosed.getSegment-impl(var10);

         while(true) {
            var11 = (Segment)this.head;
            if (var11.getId() < var12.getId()) {
               if (!var12.tryIncPointers$kotlinx_coroutines_core()) {
                  var1 = false;
                  break;
               }

               if (!ExternalSyntheticBackportWithForwarding0.m(head$FU, this, var11, var12)) {
                  if (var12.decPointers$kotlinx_coroutines_core()) {
                     var12.remove();
                  }
                  continue;
               }

               if (var11.decPointers$kotlinx_coroutines_core()) {
                  var11.remove();
               }
            }

            var1 = true;
            break;
         }
      } while(!var1);

      SemaphoreSegment var18 = (SemaphoreSegment)SegmentOrClosed.getSegment-impl(var10);
      var18.cleanPrev();
      if (var18.getId() > var6) {
         return false;
      } else {
         int var4 = (int)(var8 % (long)SemaphoreKt.access$getSEGMENT_SIZE$p());
         Symbol var16 = SemaphoreKt.access$getPERMIT$p();
         Object var17 = var18.acquirers.getAndSet(var4, var16);
         if (var17 == null) {
            int var3 = SemaphoreKt.access$getMAX_SPIN_CYCLES$p();
            int var14 = var2;

            do {
               if (var14 >= var3) {
                  var16 = SemaphoreKt.access$getPERMIT$p();
                  Symbol var19 = SemaphoreKt.access$getBROKEN$p();
                  return var18.acquirers.compareAndSet(var4, var16, var19) ^ true;
               }

               ++var14;
            } while(var18.acquirers.get(var4) != SemaphoreKt.access$getTAKEN$p());

            return true;
         } else {
            return var17 == SemaphoreKt.access$getCANCELLED$p() ? false : this.tryResumeAcquire((CancellableContinuation)var17);
         }
      }
   }

   public Object acquire(Continuation<? super Unit> var1) {
      if (_availablePermits$FU.getAndDecrement(this) > 0) {
         return Unit.INSTANCE;
      } else {
         Object var2 = this.acquireSlowPath(var1);
         return var2 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var2 : Unit.INSTANCE;
      }
   }

   public int getAvailablePermits() {
      return Math.max(this._availablePermits, 0);
   }

   public void release() {
      while(true) {
         int var2 = this._availablePermits;
         int var3 = this.permits;
         boolean var1;
         if (var2 < var3) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            if (!_availablePermits$FU.compareAndSet(this, var2, var2 + 1)) {
               continue;
            }

            if (var2 >= 0) {
               return;
            }

            if (!this.tryResumeNextFromQueue()) {
               continue;
            }

            return;
         }

         throw new IllegalStateException(Intrinsics.stringPlus("The number of released permits cannot be greater than ", var3).toString());
      }
   }

   public boolean tryAcquire() {
      int var1;
      do {
         var1 = this._availablePermits;
         if (var1 <= 0) {
            return false;
         }
      } while(!_availablePermits$FU.compareAndSet(this, var1, var1 - 1));

      return true;
   }
}
