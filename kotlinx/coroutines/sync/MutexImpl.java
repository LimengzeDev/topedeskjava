package kotlinx.coroutines.sync;

import androidx.concurrent.futures.AbstractResolvableFuture.SafeAtomicHelper..ExternalSyntheticBackportWithForwarding0;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationImplKt;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.internal.AtomicDesc;
import kotlinx.coroutines.internal.AtomicKt;
import kotlinx.coroutines.internal.AtomicOp;
import kotlinx.coroutines.internal.LockFreeLinkedListHead;
import kotlinx.coroutines.internal.LockFreeLinkedListNode;
import kotlinx.coroutines.internal.OpDescriptor;
import kotlinx.coroutines.internal.Symbol;
import kotlinx.coroutines.intrinsics.CancellableKt;
import kotlinx.coroutines.intrinsics.UndispatchedKt;
import kotlinx.coroutines.selects.SelectClause2;
import kotlinx.coroutines.selects.SelectInstance;
import kotlinx.coroutines.selects.SelectKt;

@Metadata(
   d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u00112\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110 :\u0006$%&'()B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\u0007\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\n\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0096@ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000bJ\u001d\u0010\f\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0082@ø\u0001\u0000¢\u0006\u0004\b\f\u0010\u000bJT\u0010\u0014\u001a\u00020\t\"\u0004\b\u0000\u0010\r2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00000\u000e2\b\u0010\u0006\u001a\u0004\u0018\u00010\u00052\"\u0010\u0013\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0010H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0019\u0010\u0019\u001a\u00020\u00012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u0019\u0010\bJ\u0019\u0010\u001a\u001a\u00020\t2\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016¢\u0006\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00018VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010\u001f\u001a\u00020\u00018@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u001e\u0010\u001dR\"\u0010#\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0005\u0012\u0004\u0012\u00020\u00110 8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006*"},
   d2 = {"Lkotlinx/coroutines/sync/MutexImpl;", "", "locked", "<init>", "(Z)V", "", "owner", "holdsLock", "(Ljava/lang/Object;)Z", "", "lock", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "lockSuspend", "R", "Lkotlinx/coroutines/selects/SelectInstance;", "select", "Lkotlin/Function2;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlin/coroutines/Continuation;", "block", "registerSelectClause2", "(Lkotlinx/coroutines/selects/SelectInstance;Ljava/lang/Object;Lkotlin/jvm/functions/Function2;)V", "", "toString", "()Ljava/lang/String;", "tryLock", "unlock", "(Ljava/lang/Object;)V", "isLocked", "()Z", "isLockedEmptyQueueState$kotlinx_coroutines_core", "isLockedEmptyQueueState", "Lkotlinx/coroutines/selects/SelectClause2;", "getOnLock", "()Lkotlinx/coroutines/selects/SelectClause2;", "onLock", "LockCont", "LockSelect", "LockWaiter", "LockedQueue", "TryLockDesc", "UnlockOp", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class MutexImpl implements Mutex, SelectClause2<Object, Mutex> {
   static final AtomicReferenceFieldUpdater _state$FU = AtomicReferenceFieldUpdater.newUpdater(MutexImpl.class, Object.class, "_state");
   volatile Object _state;

   public MutexImpl(boolean var1) {
      Empty var2;
      if (var1) {
         var2 = MutexKt.access$getEMPTY_LOCKED$p();
      } else {
         var2 = MutexKt.access$getEMPTY_UNLOCKED$p();
      }

      this._state = var2;
   }

   // $FF: synthetic method
   public static final Object access$lockSuspend(MutexImpl var0, Object var1, Continuation var2) {
      return var0.lockSuspend(var1, var2);
   }

   private final Object lockSuspend(Object var1, Continuation<? super Unit> var2) {
      CancellableContinuationImpl var7 = CancellableContinuationKt.getOrCreateCancellableContinuation(IntrinsicsKt.intercepted(var2));
      CancellableContinuation var6 = (CancellableContinuation)var7;
      LockCont var4 = new LockCont(this, var1, var6);

      while(true) {
         Object var8 = this._state;
         if (var8 instanceof Empty) {
            Empty var10 = (Empty)var8;
            if (var10.locked != MutexKt.access$getUNLOCKED$p()) {
               ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var8, new LockedQueue(var10.locked));
            } else {
               if (var1 == null) {
                  var10 = MutexKt.access$getEMPTY_LOCKED$p();
               } else {
                  var10 = new Empty(var1);
               }

               if (ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var8, var10)) {
                  var6.resume(Unit.INSTANCE, (Function1)(new Function1<Throwable, Unit>(this, var1) {
                     final Object $owner;
                     final MutexImpl this$0;

                     {
                        this.this$0 = var1;
                        this.$owner = var2;
                     }

                     public final void invoke(Throwable var1) {
                        this.this$0.unlock(this.$owner);
                     }
                  }));
                  break;
               }
            }
         } else if (var8 instanceof LockedQueue) {
            LockedQueue var9 = (LockedQueue)var8;
            boolean var3;
            if (var9.owner != var1) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               throw new IllegalStateException(Intrinsics.stringPlus("Already locked by ", var1).toString());
            }

            LockFreeLinkedListNode var5 = (LockFreeLinkedListNode)var4;
            var9.addLast(var5);
            if (this._state == var8 || !var4.take()) {
               CancellableContinuationKt.removeOnCancellation(var6, var5);
               break;
            }

            var4 = new LockCont(this, var1, var6);
         } else {
            if (!(var8 instanceof OpDescriptor)) {
               throw new IllegalStateException(Intrinsics.stringPlus("Illegal state ", var8).toString());
            }

            ((OpDescriptor)var8).perform(this);
         }
      }

      var1 = var7.getResult();
      if (var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var1 : Unit.INSTANCE;
   }

   public SelectClause2<Object, Mutex> getOnLock() {
      return (SelectClause2)this;
   }

   public boolean holdsLock(Object var1) {
      Object var4 = this._state;
      boolean var3 = var4 instanceof Empty;
      boolean var2 = true;
      if (var3) {
         if (((Empty)var4).locked == var1) {
            return var2;
         }
      } else if (var4 instanceof LockedQueue && ((LockedQueue)var4).owner == var1) {
         return var2;
      }

      var2 = false;
      return var2;
   }

   public boolean isLocked() {
      while(true) {
         Object var3 = this._state;
         boolean var2 = var3 instanceof Empty;
         boolean var1 = true;
         if (var2) {
            if (((Empty)var3).locked == MutexKt.access$getUNLOCKED$p()) {
               var1 = false;
            }

            return var1;
         }

         if (var3 instanceof LockedQueue) {
            return true;
         }

         if (!(var3 instanceof OpDescriptor)) {
            throw new IllegalStateException(Intrinsics.stringPlus("Illegal state ", var3).toString());
         }

         ((OpDescriptor)var3).perform(this);
      }
   }

   public final boolean isLockedEmptyQueueState$kotlinx_coroutines_core() {
      Object var2 = this._state;
      boolean var1;
      if (var2 instanceof LockedQueue && ((LockedQueue)var2).isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public Object lock(Object var1, Continuation<? super Unit> var2) {
      if (this.tryLock(var1)) {
         return Unit.INSTANCE;
      } else {
         var1 = this.lockSuspend(var1, var2);
         return var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var1 : Unit.INSTANCE;
      }
   }

   public <R> void registerSelectClause2(SelectInstance<? super R> var1, Object var2, Function2<? super Mutex, ? super Continuation<? super R>, ? extends Object> var3) {
      while(!var1.isSelected()) {
         Object var5 = this._state;
         if (var5 instanceof Empty) {
            Empty var8 = (Empty)var5;
            if (var8.locked != MutexKt.access$getUNLOCKED$p()) {
               ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var5, new LockedQueue(var8.locked));
            } else {
               var5 = var1.performAtomicTrySelect((AtomicDesc)(new TryLockDesc(this, var2)));
               if (var5 == null) {
                  UndispatchedKt.startCoroutineUnintercepted(var3, this, var1.getCompletion());
                  return;
               }

               if (var5 == SelectKt.getALREADY_SELECTED()) {
                  return;
               }

               if (var5 != MutexKt.access$getLOCK_FAIL$p() && var5 != AtomicKt.RETRY_ATOMIC) {
                  throw new IllegalStateException(Intrinsics.stringPlus("performAtomicTrySelect(TryLockDesc) returned ", var5).toString());
               }
            }
         } else if (var5 instanceof LockedQueue) {
            LockedQueue var6 = (LockedQueue)var5;
            boolean var4;
            if (var6.owner != var2) {
               var4 = true;
            } else {
               var4 = false;
            }

            if (var4) {
               LockSelect var7 = new LockSelect(this, var2, var1, var3);
               var6.addLast((LockFreeLinkedListNode)var7);
               if (this._state != var5 && var7.take()) {
                  continue;
               }

               var1.disposeOnSelect((DisposableHandle)var7);
               return;
            }

            throw new IllegalStateException(Intrinsics.stringPlus("Already locked by ", var2).toString());
         } else {
            if (!(var5 instanceof OpDescriptor)) {
               throw new IllegalStateException(Intrinsics.stringPlus("Illegal state ", var5).toString());
            }

            ((OpDescriptor)var5).perform(this);
         }
      }

   }

   public String toString() {
      while(true) {
         Object var1 = this._state;
         StringBuilder var2;
         if (var1 instanceof Empty) {
            var2 = new StringBuilder();
            var2.append("Mutex[");
            var2.append(((Empty)var1).locked);
            var2.append(']');
            return var2.toString();
         }

         if (!(var1 instanceof OpDescriptor)) {
            if (var1 instanceof LockedQueue) {
               var2 = new StringBuilder();
               var2.append("Mutex[");
               var2.append(((LockedQueue)var1).owner);
               var2.append(']');
               return var2.toString();
            }

            throw new IllegalStateException(Intrinsics.stringPlus("Illegal state ", var1).toString());
         }

         ((OpDescriptor)var1).perform(this);
      }
   }

   public boolean tryLock(Object var1) {
      while(true) {
         Object var5 = this._state;
         boolean var3 = var5 instanceof Empty;
         boolean var2 = true;
         if (var3) {
            if (((Empty)var5).locked != MutexKt.access$getUNLOCKED$p()) {
               return false;
            }

            Empty var4;
            if (var1 == null) {
               var4 = MutexKt.access$getEMPTY_LOCKED$p();
            } else {
               var4 = new Empty(var1);
            }

            if (ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var5, var4)) {
               return true;
            }
         } else {
            if (var5 instanceof LockedQueue) {
               if (((LockedQueue)var5).owner == var1) {
                  var2 = false;
               }

               if (var2) {
                  return false;
               }

               throw new IllegalStateException(Intrinsics.stringPlus("Already locked by ", var1).toString());
            }

            if (!(var5 instanceof OpDescriptor)) {
               throw new IllegalStateException(Intrinsics.stringPlus("Illegal state ", var5).toString());
            }

            ((OpDescriptor)var5).perform(this);
         }
      }
   }

   public void unlock(Object var1) {
      while(true) {
         Object var6 = this._state;
         boolean var5 = var6 instanceof Empty;
         boolean var2 = true;
         boolean var4 = true;
         boolean var3 = true;
         StringBuilder var9;
         if (var5) {
            if (var1 == null) {
               if (((Empty)var6).locked != MutexKt.access$getUNLOCKED$p()) {
                  var2 = var3;
               } else {
                  var2 = false;
               }

               if (!var2) {
                  throw new IllegalStateException("Mutex is not locked".toString());
               }
            } else {
               Empty var11 = (Empty)var6;
               if (var11.locked != var1) {
                  var2 = false;
               }

               if (!var2) {
                  var9 = new StringBuilder();
                  var9.append("Mutex is locked by ");
                  var9.append(var11.locked);
                  var9.append(" but expected ");
                  var9.append(var1);
                  throw new IllegalStateException(var9.toString().toString());
               }
            }

            if (ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var6, MutexKt.access$getEMPTY_UNLOCKED$p())) {
               return;
            }
         } else if (var6 instanceof OpDescriptor) {
            ((OpDescriptor)var6).perform(this);
         } else {
            if (var6 instanceof LockedQueue) {
               LockedQueue var7;
               if (var1 != null) {
                  var7 = (LockedQueue)var6;
                  if (var7.owner == var1) {
                     var2 = var4;
                  } else {
                     var2 = false;
                  }

                  if (!var2) {
                     var9 = new StringBuilder();
                     var9.append("Mutex is locked by ");
                     var9.append(var7.owner);
                     var9.append(" but expected ");
                     var9.append(var1);
                     throw new IllegalStateException(var9.toString().toString());
                  }
               }

               var7 = (LockedQueue)var6;
               LockFreeLinkedListNode var8 = var7.removeFirstOrNull();
               if (var8 == null) {
                  UnlockOp var10 = new UnlockOp(var7);
                  if (!ExternalSyntheticBackportWithForwarding0.m(_state$FU, this, var6, var10) || var10.perform(this) != null) {
                     continue;
                  }

                  return;
               }

               LockWaiter var12 = (LockWaiter)var8;
               if (!var12.tryResumeLockWaiter()) {
                  continue;
               }

               var6 = var12.owner;
               var1 = var6;
               if (var6 == null) {
                  var1 = MutexKt.access$getLOCKED$p();
               }

               var7.owner = var1;
               var12.completeResumeLockWaiter();
               return;
            }

            throw new IllegalStateException(Intrinsics.stringPlus("Illegal state ", var6).toString());
         }
      }
   }

   @Metadata(
      d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u001d\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006¢\u0006\u0002\u0010\bJ\b\u0010\t\u001a\u00020\u0007H\u0016J\b\u0010\n\u001a\u00020\u000bH\u0016J\b\u0010\f\u001a\u00020\rH\u0016R\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
      d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockCont;", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "cont", "Lkotlinx/coroutines/CancellableContinuation;", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;Lkotlinx/coroutines/CancellableContinuation;)V", "completeResumeLockWaiter", "toString", "", "tryResumeLockWaiter", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class LockCont extends LockWaiter {
      private final CancellableContinuation<Unit> cont;
      final MutexImpl this$0;

      public LockCont(MutexImpl var1, Object var2, CancellableContinuation var3) {
         super(var1, var2);
         this.this$0 = var1;
         this.cont = var3;
      }

      public void completeResumeLockWaiter() {
         this.cont.completeResume(CancellableContinuationImplKt.RESUME_TOKEN);
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("LockCont[");
         var1.append(this.owner);
         var1.append(", ");
         var1.append(this.cont);
         var1.append("] for ");
         var1.append(this.this$0);
         return var1.toString();
      }

      public boolean tryResumeLockWaiter() {
         boolean var2 = this.take();
         boolean var1 = false;
         if (!var2) {
            return false;
         } else {
            if (this.cont.tryResume(Unit.INSTANCE, (Object)null, (Function1)(new Function1<Throwable, Unit>(this.this$0, this) {
               final MutexImpl this$0;
               final LockCont this$1;

               {
                  this.this$0 = var1;
                  this.this$1 = var2;
               }

               public final void invoke(Throwable var1) {
                  this.this$0.unlock(this.this$1.owner);
               }
            })) != null) {
               var1 = true;
            }

            return var1;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\b\u0082\u0004\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00060\u0002R\u00020\u0003BD\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\"\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\tø\u0001\u0000¢\u0006\u0002\u0010\fJ\b\u0010\u000e\u001a\u00020\u000fH\u0016J\b\u0010\u0010\u001a\u00020\u0011H\u0016J\b\u0010\u0012\u001a\u00020\u0013H\u0016R1\u0010\b\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\n\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b\u0012\u0006\u0012\u0004\u0018\u00010\u00050\t8\u0006X\u0087\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\rR\u0016\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"},
      d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockSelect;", "R", "Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "select", "Lkotlinx/coroutines/selects/SelectInstance;", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/sync/Mutex;", "Lkotlin/coroutines/Continuation;", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;Lkotlinx/coroutines/selects/SelectInstance;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "completeResumeLockWaiter", "", "toString", "", "tryResumeLockWaiter", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class LockSelect<R> extends LockWaiter {
      public final Function2<Mutex, Continuation<? super R>, Object> block;
      public final SelectInstance<R> select;
      final MutexImpl this$0;

      public LockSelect(MutexImpl var1, Object var2, SelectInstance var3, Function2 var4) {
         super(var1, var2);
         this.this$0 = var1;
         this.select = var3;
         this.block = var4;
      }

      public void completeResumeLockWaiter() {
         CancellableKt.startCoroutineCancellable(this.block, this.this$0, this.select.getCompletion(), (Function1)(new Function1<Throwable, Unit>(this.this$0, this) {
            final MutexImpl this$0;
            final LockSelect<R> this$1;

            {
               this.this$0 = var1;
               this.this$1 = var2;
            }

            public final void invoke(Throwable var1) {
               this.this$0.unlock(this.this$1.owner);
            }
         }));
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("LockSelect[");
         var1.append(this.owner);
         var1.append(", ");
         var1.append(this.select);
         var1.append("] for ");
         var1.append(this.this$0);
         return var1.toString();
      }

      public boolean tryResumeLockWaiter() {
         boolean var1;
         if (this.take() && this.select.trySelect()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   @Metadata(
      d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\b¢\u0004\u0018\u00002\u00020\u000f2\u00020\u0010B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0001¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0006\u001a\u00020\u0005H&¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\u0007J\r\u0010\n\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH&¢\u0006\u0004\b\f\u0010\u000bR\u0016\u0010\u0002\u001a\u0004\u0018\u00010\u00018\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0002\u0010\r¨\u0006\u000e"},
      d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockWaiter;", "", "owner", "<init>", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "", "completeResumeLockWaiter", "()V", "dispose", "", "take", "()Z", "tryResumeLockWaiter", "Ljava/lang/Object;", "kotlinx-coroutines-core", "Lkotlinx/coroutines/internal/LockFreeLinkedListNode;", "Lkotlinx/coroutines/DisposableHandle;"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private abstract class LockWaiter extends LockFreeLinkedListNode implements DisposableHandle {
      private static final AtomicIntegerFieldUpdater isTaken$FU = AtomicIntegerFieldUpdater.newUpdater(LockWaiter.class, "isTaken");
      private volatile int isTaken;
      public final Object owner;
      final MutexImpl this$0;

      public LockWaiter(MutexImpl var1, Object var2) {
         this.this$0 = var1;
         this.owner = var2;
         this.isTaken = 0;
      }

      public abstract void completeResumeLockWaiter();

      public final void dispose() {
         this.remove();
      }

      public final boolean take() {
         return isTaken$FU.compareAndSet(this, 0, 1);
      }

      public abstract boolean tryResumeLockWaiter();
   }

   @Metadata(
      d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016R\u0012\u0010\u0002\u001a\u00020\u00038\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000¨\u0006\u0007"},
      d2 = {"Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "Lkotlinx/coroutines/internal/LockFreeLinkedListHead;", "owner", "", "(Ljava/lang/Object;)V", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class LockedQueue extends LockFreeLinkedListHead {
      public Object owner;

      public LockedQueue(Object var1) {
         this.owner = var1;
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("LockedQueue[");
         var1.append(this.owner);
         var1.append(']');
         return var1.toString();
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u00002\u00020\u0001:\u0001\rB\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0002\u0010\u0006J\u001e\u0010\u0007\u001a\u00020\b2\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0005H\u0016J\u0016\u0010\f\u001a\u0004\u0018\u00010\u00052\n\u0010\t\u001a\u0006\u0012\u0002\b\u00030\nH\u0016R\u0010\u0010\u0002\u001a\u00020\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u0004\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"},
      d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;", "Lkotlinx/coroutines/internal/AtomicDesc;", "mutex", "Lkotlinx/coroutines/sync/MutexImpl;", "owner", "", "(Lkotlinx/coroutines/sync/MutexImpl;Ljava/lang/Object;)V", "complete", "", "op", "Lkotlinx/coroutines/internal/AtomicOp;", "failure", "prepare", "PrepareOp", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class TryLockDesc extends AtomicDesc {
      public final MutexImpl mutex;
      public final Object owner;

      public TryLockDesc(MutexImpl var1, Object var2) {
         this.mutex = var1;
         this.owner = var2;
      }

      public void complete(AtomicOp<?> var1, Object var2) {
         Empty var4;
         if (var2 != null) {
            var4 = MutexKt.access$getEMPTY_UNLOCKED$p();
         } else {
            var2 = this.owner;
            if (var2 == null) {
               var4 = MutexKt.access$getEMPTY_LOCKED$p();
            } else {
               var4 = new Empty(var2);
            }
         }

         MutexImpl var3 = this.mutex;
         ExternalSyntheticBackportWithForwarding0.m(MutexImpl._state$FU, var3, var1, var4);
      }

      public Object prepare(AtomicOp<?> var1) {
         PrepareOp var2 = new PrepareOp(this, var1);
         MutexImpl var3 = this.mutex;
         return !ExternalSyntheticBackportWithForwarding0.m(MutexImpl._state$FU, var3, MutexKt.access$getEMPTY_UNLOCKED$p(), var2) ? MutexKt.access$getLOCK_FAIL$p() : var2.perform(this.mutex);
      }

      @Metadata(
         d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0082\u0004\u0018\u00002\u00020\u0001B\u0011\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003¢\u0006\u0002\u0010\u0004J\u0014\u0010\u0007\u001a\u0004\u0018\u00010\b2\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016R\u0018\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006¨\u0006\n"},
         d2 = {"Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc$PrepareOp;", "Lkotlinx/coroutines/internal/OpDescriptor;", "atomicOp", "Lkotlinx/coroutines/internal/AtomicOp;", "(Lkotlinx/coroutines/sync/MutexImpl$TryLockDesc;Lkotlinx/coroutines/internal/AtomicOp;)V", "getAtomicOp", "()Lkotlinx/coroutines/internal/AtomicOp;", "perform", "", "affected", "kotlinx-coroutines-core"},
         k = 1,
         mv = {1, 6, 0},
         xi = 48
      )
      private final class PrepareOp extends OpDescriptor {
         private final AtomicOp<?> atomicOp;
         final TryLockDesc this$0;

         public PrepareOp(TryLockDesc var1, AtomicOp var2) {
            this.this$0 = var1;
            this.atomicOp = var2;
         }

         public AtomicOp<?> getAtomicOp() {
            return this.atomicOp;
         }

         public Object perform(Object var1) {
            Object var2;
            if (this.getAtomicOp().isDecided()) {
               var2 = MutexKt.access$getEMPTY_UNLOCKED$p();
            } else {
               var2 = this.getAtomicOp();
            }

            Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlinx.coroutines.sync.MutexImpl");
            MutexImpl var3 = (MutexImpl)var1;
            ExternalSyntheticBackportWithForwarding0.m(MutexImpl._state$FU, var3, this, var2);
            return null;
         }
      }
   }

   @Metadata(
      d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u00022\b\u0010\t\u001a\u0004\u0018\u00010\nH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0006\u0010\b\u001a\u00020\u0002H\u0016R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\f"},
      d2 = {"Lkotlinx/coroutines/sync/MutexImpl$UnlockOp;", "Lkotlinx/coroutines/internal/AtomicOp;", "Lkotlinx/coroutines/sync/MutexImpl;", "queue", "Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;", "(Lkotlinx/coroutines/sync/MutexImpl$LockedQueue;)V", "complete", "", "affected", "failure", "", "prepare", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class UnlockOp extends AtomicOp<MutexImpl> {
      public final LockedQueue queue;

      public UnlockOp(LockedQueue var1) {
         this.queue = var1;
      }

      public void complete(MutexImpl var1, Object var2) {
         if (var2 == null) {
            var2 = MutexKt.access$getEMPTY_UNLOCKED$p();
         } else {
            var2 = this.queue;
         }

         ExternalSyntheticBackportWithForwarding0.m(MutexImpl._state$FU, var1, this, var2);
      }

      public Object prepare(MutexImpl var1) {
         Symbol var2;
         if (this.queue.isEmpty()) {
            var2 = null;
         } else {
            var2 = MutexKt.access$getUNLOCK_FAIL$p();
         }

         return var2;
      }
   }
}
