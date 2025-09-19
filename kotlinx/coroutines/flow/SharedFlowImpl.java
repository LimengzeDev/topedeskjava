package kotlinx.coroutines.flow;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import java.util.Objects;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CancellableContinuationKt;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlow;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowKt;
import kotlinx.coroutines.flow.internal.AbstractSharedFlowSlot;
import kotlinx.coroutines.flow.internal.FusibleFlow;
import kotlinx.coroutines.internal.Symbol;

@Metadata(
   d1 = {"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u000f\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0001\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00020\u00030\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00042\b\u0012\u0004\u0012\u0002H\u00010\u00052\b\u0012\u0004\u0012\u0002H\u00010\u0006:\u0001hB\u001d\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0002\u0010\fJ\u0019\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u0003H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010.J\u0010\u0010/\u001a\u00020,2\u0006\u00100\u001a\u000201H\u0002J\b\u00102\u001a\u00020,H\u0002J\u001f\u00103\u001a\u0002042\f\u00105\u001a\b\u0012\u0004\u0012\u00028\u000006H\u0096@ø\u0001\u0000¢\u0006\u0002\u00107J\u0010\u00108\u001a\u00020,2\u0006\u00109\u001a\u00020\u0012H\u0002J\b\u0010:\u001a\u00020\u0003H\u0014J\u001d\u0010;\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000e2\u0006\u0010<\u001a\u00020\bH\u0014¢\u0006\u0002\u0010=J\b\u0010>\u001a\u00020,H\u0002J\u0019\u0010?\u001a\u00020,2\u0006\u0010@\u001a\u00028\u0000H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010AJ\u0019\u0010B\u001a\u00020,2\u0006\u0010@\u001a\u00028\u0000H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010AJ\u0012\u0010C\u001a\u00020,2\b\u0010D\u001a\u0004\u0018\u00010\u000fH\u0002J1\u0010E\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020,\u0018\u00010F0\u000e2\u0014\u0010G\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020,\u0018\u00010F0\u000eH\u0002¢\u0006\u0002\u0010HJ&\u0010I\u001a\b\u0012\u0004\u0012\u00028\u00000J2\u0006\u0010K\u001a\u00020L2\u0006\u0010M\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0012\u0010N\u001a\u0004\u0018\u00010\u000f2\u0006\u0010O\u001a\u00020\u0012H\u0002J7\u0010P\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000e2\u0010\u0010Q\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000e2\u0006\u0010R\u001a\u00020\b2\u0006\u0010S\u001a\u00020\bH\u0002¢\u0006\u0002\u0010TJ\b\u0010U\u001a\u00020,H\u0016J\u0015\u0010V\u001a\u00020W2\u0006\u0010@\u001a\u00028\u0000H\u0016¢\u0006\u0002\u0010XJ\u0015\u0010Y\u001a\u00020W2\u0006\u0010@\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010XJ\u0015\u0010Z\u001a\u00020W2\u0006\u0010@\u001a\u00028\u0000H\u0002¢\u0006\u0002\u0010XJ\u0010\u0010[\u001a\u00020\u00122\u0006\u0010-\u001a\u00020\u0003H\u0002J\u0012\u0010\\\u001a\u0004\u0018\u00010\u000f2\u0006\u0010-\u001a\u00020\u0003H\u0002J(\u0010]\u001a\u00020,2\u0006\u0010^\u001a\u00020\u00122\u0006\u0010_\u001a\u00020\u00122\u0006\u0010`\u001a\u00020\u00122\u0006\u0010a\u001a\u00020\u0012H\u0002J%\u0010b\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020,\u0018\u00010F0\u000e2\u0006\u0010c\u001a\u00020\u0012H\u0000¢\u0006\u0004\bd\u0010eJ\r\u0010f\u001a\u00020\u0012H\u0000¢\u0006\u0002\bgR\u001a\u0010\r\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\u000f\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u0010R\u000e\u0010\t\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0011\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010\u0016\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0014R\u001a\u0010\u0018\u001a\u00028\u00008DX\u0084\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u000e\u0010\u001d\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u001e\u001a\u00020\u00128BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010\u0014R\u000e\u0010 \u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000\"8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$R\u000e\u0010%\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0014\u0010&\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(R\u0014\u0010)\u001a\u00020\b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b*\u0010(\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006i"},
   d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl;", "T", "Lkotlinx/coroutines/flow/internal/AbstractSharedFlow;", "Lkotlinx/coroutines/flow/SharedFlowSlot;", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "Lkotlinx/coroutines/flow/CancellableFlow;", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "replay", "", "bufferCapacity", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "(IILkotlinx/coroutines/channels/BufferOverflow;)V", "buffer", "", "", "[Ljava/lang/Object;", "bufferEndIndex", "", "getBufferEndIndex", "()J", "bufferSize", "head", "getHead", "lastReplayedLocked", "getLastReplayedLocked$annotations", "()V", "getLastReplayedLocked", "()Ljava/lang/Object;", "minCollectorIndex", "queueEndIndex", "getQueueEndIndex", "queueSize", "replayCache", "", "getReplayCache", "()Ljava/util/List;", "replayIndex", "replaySize", "getReplaySize", "()I", "totalSize", "getTotalSize", "awaitValue", "", "slot", "(Lkotlinx/coroutines/flow/SharedFlowSlot;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "cancelEmitter", "emitter", "Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "cleanupTailLocked", "collect", "", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "correctCollectorIndexesOnDropOldest", "newHead", "createSlot", "createSlotArray", "size", "(I)[Lkotlinx/coroutines/flow/SharedFlowSlot;", "dropOldestLocked", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitSuspend", "enqueueLocked", "item", "findSlotsToResumeLocked", "Lkotlin/coroutines/Continuation;", "resumesIn", "([Lkotlin/coroutines/Continuation;)[Lkotlin/coroutines/Continuation;", "fuse", "Lkotlinx/coroutines/flow/Flow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "getPeekedValueLockedAt", "index", "growBuffer", "curBuffer", "curSize", "newSize", "([Ljava/lang/Object;II)[Ljava/lang/Object;", "resetReplayCache", "tryEmit", "", "(Ljava/lang/Object;)Z", "tryEmitLocked", "tryEmitNoCollectorsLocked", "tryPeekLocked", "tryTakeValue", "updateBufferLocked", "newReplayIndex", "newMinCollectorIndex", "newBufferEndIndex", "newQueueEndIndex", "updateCollectorIndexLocked", "oldIndex", "updateCollectorIndexLocked$kotlinx_coroutines_core", "(J)[Lkotlin/coroutines/Continuation;", "updateNewCollectorIndexLocked", "updateNewCollectorIndexLocked$kotlinx_coroutines_core", "Emitter", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public class SharedFlowImpl<T> extends AbstractSharedFlow<SharedFlowSlot> implements MutableSharedFlow<T>, CancellableFlow<T>, FusibleFlow<T> {
   private Object[] buffer;
   private final int bufferCapacity;
   private int bufferSize;
   private long minCollectorIndex;
   private final BufferOverflow onBufferOverflow;
   private int queueSize;
   private final int replay;
   private long replayIndex;

   public SharedFlowImpl(int var1, int var2, BufferOverflow var3) {
      this.replay = var1;
      this.bufferCapacity = var2;
      this.onBufferOverflow = var3;
   }

   // $FF: synthetic method
   public static final Object access$awaitValue(SharedFlowImpl var0, SharedFlowSlot var1, Continuation var2) {
      return var0.awaitValue(var1, var2);
   }

   // $FF: synthetic method
   public static final Object access$emitSuspend(SharedFlowImpl var0, Object var1, Continuation var2) {
      return var0.emitSuspend(var1, var2);
   }

   // $FF: synthetic method
   public static final void access$enqueueLocked(SharedFlowImpl var0, Object var1) {
      var0.enqueueLocked(var1);
   }

   // $FF: synthetic method
   public static final Continuation[] access$findSlotsToResumeLocked(SharedFlowImpl var0, Continuation[] var1) {
      return var0.findSlotsToResumeLocked(var1);
   }

   // $FF: synthetic method
   public static final int access$getBufferCapacity$p(SharedFlowImpl var0) {
      return var0.bufferCapacity;
   }

   // $FF: synthetic method
   public static final long access$getHead(SharedFlowImpl var0) {
      return var0.getHead();
   }

   // $FF: synthetic method
   public static final int access$getQueueSize$p(SharedFlowImpl var0) {
      return var0.queueSize;
   }

   // $FF: synthetic method
   public static final int access$getTotalSize(SharedFlowImpl var0) {
      return var0.getTotalSize();
   }

   // $FF: synthetic method
   public static final void access$setQueueSize$p(SharedFlowImpl var0, int var1) {
      var0.queueSize = var1;
   }

   // $FF: synthetic method
   public static final boolean access$tryEmitLocked(SharedFlowImpl var0, Object var1) {
      return var0.tryEmitLocked(var1);
   }

   // $FF: synthetic method
   public static final long access$tryPeekLocked(SharedFlowImpl var0, SharedFlowSlot var1) {
      return var0.tryPeekLocked(var1);
   }

   private final Object awaitValue(SharedFlowSlot var1, Continuation<? super Unit> var2) {
      CancellableContinuationImpl var3 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var2), 1);
      var3.initCancellability();
      CancellableContinuation var4 = (CancellableContinuation)var3;
      synchronized(this){}

      label161: {
         Throwable var10000;
         label165: {
            boolean var10001;
            label158: {
               try {
                  if (access$tryPeekLocked(this, var1) < 0L) {
                     var1.cont = (Continuation)var4;
                     var1.cont = (Continuation)var4;
                     break label158;
                  }
               } catch (Throwable var16) {
                  var10000 = var16;
                  var10001 = false;
                  break label165;
               }

               try {
                  Continuation var17 = (Continuation)var4;
                  Result.Companion var21 = Result.Companion;
                  var17.resumeWith(Result.constructor-impl(Unit.INSTANCE));
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break label165;
               }
            }

            label149:
            try {
               Unit var19 = Unit.INSTANCE;
               break label161;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label149;
            }
         }

         Throwable var18 = var10000;
         throw var18;
      }

      Object var20 = var3.getResult();
      if (var20 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return var20 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var20 : Unit.INSTANCE;
   }

   private final void cancelEmitter(Emitter var1) {
      synchronized(this){}

      Throwable var10000;
      label140: {
         long var2;
         long var4;
         boolean var10001;
         try {
            var2 = var1.index;
            var4 = this.getHead();
         } catch (Throwable var19) {
            var10000 = var19;
            var10001 = false;
            break label140;
         }

         if (var2 < var4) {
            return;
         }

         Object var6;
         Object[] var7;
         try {
            var7 = this.buffer;
            Intrinsics.checkNotNull(var7);
            var6 = SharedFlowKt.access$getBufferAt(var7, var1.index);
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label140;
         }

         if (var6 != var1) {
            return;
         }

         try {
            SharedFlowKt.access$setBufferAt(var7, var1.index, SharedFlowKt.NO_VALUE);
            this.cleanupTailLocked();
            Unit var21 = Unit.INSTANCE;
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label140;
         }

         return;
      }

      Throwable var20 = var10000;
      throw var20;
   }

   private final void cleanupTailLocked() {
      if (this.bufferCapacity != 0 || this.queueSize > 1) {
         Object[] var1 = this.buffer;
         Intrinsics.checkNotNull(var1);

         while(this.queueSize > 0 && SharedFlowKt.access$getBufferAt(var1, this.getHead() + (long)this.getTotalSize() - 1L) == SharedFlowKt.NO_VALUE) {
            --this.queueSize;
            SharedFlowKt.access$setBufferAt(var1, this.getHead() + (long)this.getTotalSize(), (Object)null);
         }

      }
   }

   // $FF: synthetic method
   static Object collect$suspendImpl(SharedFlowImpl var0, FlowCollector var1, Continuation var2) {
      Object var6;
      label3613: {
         if (var2 instanceof <undefinedtype>) {
            var6 = (<undefinedtype>)var2;
            if ((((<undefinedtype>)var6).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var6).label += Integer.MIN_VALUE;
               break label3613;
            }
         }

         var6 = new ContinuationImpl(var0, (Continuation)var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;
            Object result;
            final SharedFlowImpl<T> this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return SharedFlowImpl.collect$suspendImpl(this.this$0, (FlowCollector)null, (Continuation)this);
            }
         };
      }

      SharedFlowSlot var391;
      SharedFlowImpl var392;
      label3608: {
         SharedFlowSlot var4;
         SharedFlowImpl var397;
         Throwable var10000;
         label3607: {
            FlowCollector var8;
            Object var9;
            boolean var10001;
            SharedFlowSlot var401;
            Job var402;
            label3616: {
               Object var7 = ((<undefinedtype>)var6).result;
               var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var6).label;
               FlowCollector var5;
               SharedFlowSlot var394;
               if (var3 != 0) {
                  if (var3 != 1) {
                     FlowCollector var398;
                     if (var3 != 2) {
                        if (var3 != 3) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var2 = (Job)((<undefinedtype>)var6).L$3;
                        var391 = (SharedFlowSlot)((<undefinedtype>)var6).L$2;
                        var398 = (FlowCollector)((<undefinedtype>)var6).L$1;
                        var392 = (SharedFlowImpl)((<undefinedtype>)var6).L$0;
                     } else {
                        var2 = (Job)((<undefinedtype>)var6).L$3;
                        var391 = (SharedFlowSlot)((<undefinedtype>)var6).L$2;
                        var398 = (FlowCollector)((<undefinedtype>)var6).L$1;
                        var392 = (SharedFlowImpl)((<undefinedtype>)var6).L$0;
                     }

                     try {
                        ResultKt.throwOnFailure(var7);
                     } finally {
                        break label3608;
                     }

                     break label3616;
                  }

                  var4 = (SharedFlowSlot)((<undefinedtype>)var6).L$2;
                  var5 = (FlowCollector)((<undefinedtype>)var6).L$1;
                  var0 = (SharedFlowImpl)((<undefinedtype>)var6).L$0;
                  boolean var352 = false;

                  try {
                     var352 = true;
                     ResultKt.throwOnFailure(var7);
                     var352 = false;
                  } finally {
                     if (var352) {
                        var392 = var0;
                        var391 = var4;
                        break label3608;
                     }
                  }

               } else {
                  ResultKt.throwOnFailure(var7);
                  SharedFlowSlot var396 = (SharedFlowSlot)var0.allocateSlot();

                  label3599: {
                     Object var400;
                     try {
                        if (!(var1 instanceof SubscribedFlowCollector)) {
                           break label3599;
                        }

                        SubscribedFlowCollector var399 = (SubscribedFlowCollector)var1;
                        ((<undefinedtype>)var6).L$0 = var0;
                        ((<undefinedtype>)var6).L$1 = var1;
                        ((<undefinedtype>)var6).L$2 = var396;
                        ((<undefinedtype>)var6).label = 1;
                        var400 = var399.onSubscription((Continuation)var6);
                     } catch (Throwable var390) {
                        var392 = var0;
                        var391 = var396;
                        var2 = var390;
                        break label3608;
                     }

                     if (var400 == var9) {
                        return var9;
                     }
                  }

                  var5 = var1;
                  var394 = var396;
               }

               var397 = var0;
               var4 = var394;

               try {
                  var402 = (Job)((Continuation)var6).getContext().get((CoroutineContext.Key)Job.Key);
               } catch (Throwable var389) {
                  var10000 = var389;
                  var10001 = false;
                  break label3607;
               }

               var8 = var5;
               var401 = var394;
               var392 = var0;
            }

            while(true) {
               var397 = var392;
               var4 = var401;

               Object var393;
               try {
                  var393 = var392.tryTakeValue(var401);
               } catch (Throwable var385) {
                  var10000 = var385;
                  var10001 = false;
                  break;
               }

               var397 = var392;
               var4 = var401;

               label3621: {
                  try {
                     if (var393 != SharedFlowKt.NO_VALUE) {
                        break label3621;
                     }
                  } catch (Throwable var386) {
                     var10000 = var386;
                     var10001 = false;
                     break;
                  }

                  var397 = var392;
                  var4 = var401;

                  try {
                     ((<undefinedtype>)var6).L$0 = var392;
                  } catch (Throwable var384) {
                     var10000 = var384;
                     var10001 = false;
                     break;
                  }

                  var397 = var392;
                  var4 = var401;

                  try {
                     ((<undefinedtype>)var6).L$1 = var8;
                  } catch (Throwable var383) {
                     var10000 = var383;
                     var10001 = false;
                     break;
                  }

                  var397 = var392;
                  var4 = var401;

                  try {
                     ((<undefinedtype>)var6).L$2 = var401;
                  } catch (Throwable var382) {
                     var10000 = var382;
                     var10001 = false;
                     break;
                  }

                  var397 = var392;
                  var4 = var401;

                  try {
                     ((<undefinedtype>)var6).L$3 = var402;
                  } catch (Throwable var381) {
                     var10000 = var381;
                     var10001 = false;
                     break;
                  }

                  var397 = var392;
                  var4 = var401;

                  try {
                     ((<undefinedtype>)var6).label = 2;
                  } catch (Throwable var380) {
                     var10000 = var380;
                     var10001 = false;
                     break;
                  }

                  var397 = var392;
                  var4 = var401;

                  try {
                     var393 = var392.awaitValue(var401, (Continuation)var6);
                  } catch (Throwable var379) {
                     var10000 = var379;
                     var10001 = false;
                     break;
                  }

                  if (var393 == var9) {
                     return var9;
                  }
                  continue;
               }

               if (var402 != null) {
                  var397 = var392;
                  var4 = var401;

                  try {
                     JobKt.ensureActive(var402);
                  } catch (Throwable var378) {
                     var10000 = var378;
                     var10001 = false;
                     break;
                  }
               }

               var397 = var392;
               var4 = var401;

               try {
                  ((<undefinedtype>)var6).L$0 = var392;
               } catch (Throwable var377) {
                  var10000 = var377;
                  var10001 = false;
                  break;
               }

               var397 = var392;
               var4 = var401;

               try {
                  ((<undefinedtype>)var6).L$1 = var8;
               } catch (Throwable var376) {
                  var10000 = var376;
                  var10001 = false;
                  break;
               }

               var397 = var392;
               var4 = var401;

               try {
                  ((<undefinedtype>)var6).L$2 = var401;
               } catch (Throwable var375) {
                  var10000 = var375;
                  var10001 = false;
                  break;
               }

               var397 = var392;
               var4 = var401;

               try {
                  ((<undefinedtype>)var6).L$3 = var402;
               } catch (Throwable var374) {
                  var10000 = var374;
                  var10001 = false;
                  break;
               }

               var397 = var392;
               var4 = var401;

               try {
                  ((<undefinedtype>)var6).label = 3;
               } catch (Throwable var373) {
                  var10000 = var373;
                  var10001 = false;
                  break;
               }

               var397 = var392;
               var4 = var401;

               try {
                  if (var8.emit(var393, (Continuation)var6) == var9) {
                     return var9;
                  }
               } catch (Throwable var372) {
                  var10000 = var372;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var395 = var10000;
         var392 = var397;
         var2 = var395;
         var391 = var4;
      }

      var392.freeSlot((AbstractSharedFlowSlot)var391);
      throw var2;
   }

   private final void correctCollectorIndexesOnDropOldest(long var1) {
      AbstractSharedFlow var6 = (AbstractSharedFlow)this;
      if (AbstractSharedFlow.access$getNCollectors(var6) != 0) {
         AbstractSharedFlowSlot[] var8 = AbstractSharedFlow.access$getSlots(var6);
         if (var8 != null) {
            int var3 = 0;
            int var5 = var8.length;

            while(var3 < var5) {
               AbstractSharedFlowSlot var7 = var8[var3];
               int var4 = var3 + 1;
               var3 = var4;
               if (var7 != null) {
                  SharedFlowSlot var9 = (SharedFlowSlot)var7;
                  var3 = var4;
                  if (var9.index >= 0L) {
                     var3 = var4;
                     if (var9.index < var1) {
                        var9.index = var1;
                        var3 = var4;
                     }
                  }
               }
            }
         }
      }

      this.minCollectorIndex = var1;
   }

   private final void dropOldestLocked() {
      Object[] var4 = this.buffer;
      Intrinsics.checkNotNull(var4);
      SharedFlowKt.access$setBufferAt(var4, this.getHead(), (Object)null);
      --this.bufferSize;
      long var2 = this.getHead() + 1L;
      if (this.replayIndex < var2) {
         this.replayIndex = var2;
      }

      if (this.minCollectorIndex < var2) {
         this.correctCollectorIndexesOnDropOldest(var2);
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var1;
         if (this.getHead() == var2) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            throw new AssertionError();
         }
      }

   }

   // $FF: synthetic method
   static Object emit$suspendImpl(SharedFlowImpl var0, Object var1, Continuation var2) {
      if (var0.tryEmit(var1)) {
         return Unit.INSTANCE;
      } else {
         Object var3 = var0.emitSuspend(var1, var2);
         return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
      }
   }

   private final Object emitSuspend(T var1, Continuation<? super Unit> var2) {
      CancellableContinuationImpl var9 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var2), 1);
      var9.initCancellability();
      CancellableContinuation var10 = (CancellableContinuation)var9;
      Continuation[] var8 = AbstractSharedFlowKt.EMPTY_RESUMES;
      synchronized(this){}

      Emitter var7;
      Continuation[] var23;
      Result.Companion var26;
      label237: {
         label236: {
            Throwable var10000;
            label241: {
               boolean var10001;
               try {
                  if (access$tryEmitLocked(this, var1)) {
                     Continuation var25 = (Continuation)var10;
                     var26 = Result.Companion;
                     var25.resumeWith(Result.constructor-impl(Unit.INSTANCE));
                     var23 = access$findSlotsToResumeLocked(this, var8);
                     break label236;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label241;
               }

               try {
                  long var5 = access$getHead(this);
                  var7 = new Emitter(this, (long)access$getTotalSize(this) + var5, var1, (Continuation)var10);
                  access$enqueueLocked(this, var7);
                  access$setQueueSize$p(this, access$getQueueSize$p(this) + 1);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label241;
               }

               var23 = var8;

               label224:
               try {
                  if (access$getBufferCapacity$p(this) == 0) {
                     var23 = access$findSlotsToResumeLocked(this, var8);
                  }
                  break label237;
               } catch (Throwable var20) {
                  var10000 = var20;
                  var10001 = false;
                  break label224;
               }
            }

            Throwable var24 = var10000;
            throw var24;
         }

         var7 = null;
      }

      if (var7 != null) {
         CancellableContinuationKt.disposeOnCancellation(var10, (DisposableHandle)var7);
      }

      int var3 = 0;
      int var4 = var23.length;

      while(var3 < var4) {
         Continuation var27 = var23[var3];
         ++var3;
         if (var27 != null) {
            var26 = Result.Companion;
            var27.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      var1 = var9.getResult();
      if (var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      if (var1 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         return var1;
      } else {
         return Unit.INSTANCE;
      }
   }

   private final void enqueueLocked(Object var1) {
      int var2 = this.getTotalSize();
      Object[] var4 = this.buffer;
      Object[] var3;
      if (var4 == null) {
         var3 = this.growBuffer((Object[])null, 0, 2);
      } else {
         var3 = var4;
         if (var2 >= var4.length) {
            var3 = this.growBuffer(var4, var2, var4.length * 2);
         }
      }

      SharedFlowKt.access$setBufferAt(var3, this.getHead() + (long)var2, var1);
   }

   private final Continuation<Unit>[] findSlotsToResumeLocked(Continuation<Unit>[] var1) {
      int var3 = ((Object[])var1).length;
      AbstractSharedFlow var6 = (AbstractSharedFlow)this;
      Object var10;
      if (AbstractSharedFlow.access$getNCollectors(var6) == 0) {
         var10 = var1;
      } else {
         AbstractSharedFlowSlot[] var7 = AbstractSharedFlow.access$getSlots(var6);
         if (var7 == null) {
            var10 = var1;
         } else {
            int var2 = 0;
            int var5 = var7.length;

            while(true) {
               var10 = var1;
               if (var2 >= var5) {
                  break;
               }

               AbstractSharedFlowSlot var11 = var7[var2];
               int var4 = var2 + 1;
               var2 = var4;
               if (var11 != null) {
                  SharedFlowSlot var8 = (SharedFlowSlot)var11;
                  Continuation var12 = var8.cont;
                  if (var12 == null) {
                     var2 = var4;
                  } else if (this.tryPeekLocked(var8) < 0L) {
                     var2 = var4;
                  } else {
                     Object[] var9 = (Object[])var1;
                     if (var3 >= var9.length) {
                        var1 = Arrays.copyOf(var9, Math.max(2, var9.length * 2));
                        Intrinsics.checkNotNullExpressionValue(var1, "copyOf(this, newSize)");
                     }

                     ((Continuation[])var1)[var3] = var12;
                     var8.cont = null;
                     ++var3;
                     var2 = var4;
                  }
               }
            }
         }
      }

      return (Continuation[])var10;
   }

   private final long getBufferEndIndex() {
      return this.getHead() + (long)this.bufferSize;
   }

   private final long getHead() {
      return Math.min(this.minCollectorIndex, this.replayIndex);
   }

   // $FF: synthetic method
   protected static void getLastReplayedLocked$annotations() {
   }

   private final Object getPeekedValueLockedAt(long var1) {
      Object[] var3 = this.buffer;
      Intrinsics.checkNotNull(var3);
      Object var4 = SharedFlowKt.access$getBufferAt(var3, var1);
      Object var5 = var4;
      if (var4 instanceof Emitter) {
         var5 = ((Emitter)var4).value;
      }

      return var5;
   }

   private final long getQueueEndIndex() {
      return this.getHead() + (long)this.bufferSize + (long)this.queueSize;
   }

   private final int getReplaySize() {
      return (int)(this.getHead() + (long)this.bufferSize - this.replayIndex);
   }

   private final int getTotalSize() {
      return this.bufferSize + this.queueSize;
   }

   private final Object[] growBuffer(Object[] var1, int var2, int var3) {
      byte var5 = 0;
      boolean var4;
      if (var3 > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (!var4) {
         throw new IllegalStateException("Buffer size overflow".toString());
      } else {
         Object[] var10 = new Object[var3];
         this.buffer = var10;
         if (var1 == null) {
            return var10;
         } else {
            long var8 = this.getHead();

            for(var3 = var5; var3 < var2; ++var3) {
               long var6 = (long)var3 + var8;
               SharedFlowKt.access$setBufferAt(var10, var6, SharedFlowKt.access$getBufferAt(var1, var6));
            }

            return var10;
         }
      }
   }

   private final boolean tryEmitLocked(T var1) {
      if (this.getNCollectors() == 0) {
         return this.tryEmitNoCollectorsLocked(var1);
      } else {
         int var2;
         if (this.bufferSize >= this.bufferCapacity && this.minCollectorIndex <= this.replayIndex) {
            BufferOverflow var3 = this.onBufferOverflow;
            var2 = SharedFlowImpl.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
            if (var2 == 1) {
               return false;
            }

            if (var2 == 2) {
               return true;
            }
         }

         this.enqueueLocked(var1);
         var2 = this.bufferSize + 1;
         this.bufferSize = var2;
         if (var2 > this.bufferCapacity) {
            this.dropOldestLocked();
         }

         if (this.getReplaySize() > this.replay) {
            this.updateBufferLocked(this.replayIndex + 1L, this.minCollectorIndex, this.getBufferEndIndex(), this.getQueueEndIndex());
         }

         return true;
      }
   }

   private final boolean tryEmitNoCollectorsLocked(T var1) {
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var2;
         if (this.getNCollectors() == 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      if (this.replay == 0) {
         return true;
      } else {
         this.enqueueLocked(var1);
         int var3 = this.bufferSize + 1;
         this.bufferSize = var3;
         if (var3 > this.replay) {
            this.dropOldestLocked();
         }

         this.minCollectorIndex = this.getHead() + (long)this.bufferSize;
         return true;
      }
   }

   private final long tryPeekLocked(SharedFlowSlot var1) {
      long var2 = var1.index;
      if (var2 < this.getBufferEndIndex()) {
         return var2;
      } else if (this.bufferCapacity > 0) {
         return -1L;
      } else if (var2 > this.getHead()) {
         return -1L;
      } else {
         return this.queueSize == 0 ? -1L : var2;
      }
   }

   private final Object tryTakeValue(SharedFlowSlot var1) {
      Continuation[] var8 = AbstractSharedFlowKt.EMPTY_RESUMES;
      synchronized(this){}

      Continuation[] var23;
      Object var25;
      label150: {
         Throwable var10000;
         label149: {
            long var4;
            boolean var10001;
            try {
               var4 = this.tryPeekLocked(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               var10001 = false;
               break label149;
            }

            if (var4 < 0L) {
               label143: {
                  Symbol var9;
                  try {
                     var9 = SharedFlowKt.NO_VALUE;
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label143;
                  }

                  var23 = var8;
                  var25 = var9;
               }
            } else {
               label145:
               try {
                  long var6 = var1.index;
                  var25 = this.getPeekedValueLockedAt(var4);
                  var1.index = var4 + 1L;
                  var23 = this.updateCollectorIndexLocked$kotlinx_coroutines_core(var6);
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label145;
               }
            }
            break label150;
         }

         Throwable var24 = var10000;
         throw var24;
      }

      int var2 = 0;
      int var3 = var23.length;

      while(var2 < var3) {
         Continuation var10 = var23[var2];
         ++var2;
         if (var10 != null) {
            Result.Companion var26 = Result.Companion;
            var10.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      return var25;
   }

   private final void updateBufferLocked(long var1, long var3, long var5, long var7) {
      long var13 = Math.min(var3, var1);
      boolean var15 = DebugKt.getASSERTIONS_ENABLED();
      boolean var10 = true;
      boolean var9;
      if (var15) {
         if (var13 >= this.getHead()) {
            var9 = true;
         } else {
            var9 = false;
         }

         if (!var9) {
            throw new AssertionError();
         }
      }

      for(long var11 = this.getHead(); var11 < var13; ++var11) {
         Object[] var16 = this.buffer;
         Intrinsics.checkNotNull(var16);
         SharedFlowKt.access$setBufferAt(var16, var11, (Object)null);
      }

      this.replayIndex = var1;
      this.minCollectorIndex = var3;
      this.bufferSize = (int)(var5 - var13);
      this.queueSize = (int)(var7 - var5);
      if (DebugKt.getASSERTIONS_ENABLED()) {
         if (this.bufferSize >= 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         if (!var9) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         if (this.queueSize >= 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         if (!var9) {
            throw new AssertionError();
         }
      }

      if (DebugKt.getASSERTIONS_ENABLED()) {
         if (this.replayIndex <= this.getHead() + (long)this.bufferSize) {
            var9 = var10;
         } else {
            var9 = false;
         }

         if (!var9) {
            throw new AssertionError();
         }
      }

   }

   public Object collect(FlowCollector<? super T> var1, Continuation<?> var2) {
      return collect$suspendImpl(this, var1, var2);
   }

   protected SharedFlowSlot createSlot() {
      return new SharedFlowSlot();
   }

   protected SharedFlowSlot[] createSlotArray(int var1) {
      return new SharedFlowSlot[var1];
   }

   public Object emit(T var1, Continuation<? super Unit> var2) {
      return emit$suspendImpl(this, var1, var2);
   }

   public Flow<T> fuse(CoroutineContext var1, int var2, BufferOverflow var3) {
      return SharedFlowKt.fuseSharedFlow((SharedFlow)this, var1, var2, var3);
   }

   protected final T getLastReplayedLocked() {
      Object[] var1 = this.buffer;
      Intrinsics.checkNotNull(var1);
      return SharedFlowKt.access$getBufferAt(var1, this.replayIndex + (long)this.getReplaySize() - 1L);
   }

   public List<T> getReplayCache() {
      synchronized(this){}

      Throwable var10000;
      label206: {
         int var2;
         boolean var10001;
         try {
            var2 = this.getReplaySize();
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label206;
         }

         if (var2 == 0) {
            label192: {
               List var3;
               try {
                  var3 = CollectionsKt.emptyList();
               } catch (Throwable var21) {
                  var10000 = var21;
                  var10001 = false;
                  break label192;
               }

               return var3;
            }
         } else {
            label210: {
               ArrayList var4;
               Object[] var25;
               try {
                  var4 = new ArrayList(var2);
                  var25 = this.buffer;
                  Intrinsics.checkNotNull(var25);
               } catch (Throwable var23) {
                  var10000 = var23;
                  var10001 = false;
                  break label210;
               }

               int var1 = 0;

               while(true) {
                  if (var1 >= var2) {
                     return (List)var4;
                  }

                  try {
                     ((Collection)var4).add(SharedFlowKt.access$getBufferAt(var25, this.replayIndex + (long)var1));
                  } catch (Throwable var22) {
                     var10000 = var22;
                     var10001 = false;
                     break;
                  }

                  ++var1;
               }
            }
         }
      }

      Throwable var26 = var10000;
      throw var26;
   }

   public void resetReplayCache() {
      synchronized(this){}

      try {
         this.updateBufferLocked(this.getBufferEndIndex(), this.minCollectorIndex, this.getBufferEndIndex(), this.getQueueEndIndex());
         Unit var1 = Unit.INSTANCE;
      } finally {
         ;
      }

   }

   public boolean tryEmit(T var1) {
      Continuation[] var5 = AbstractSharedFlowKt.EMPTY_RESUMES;
      synchronized(this){}

      int var2;
      boolean var4;
      Continuation[] var14;
      label108: {
         Throwable var10000;
         label112: {
            boolean var10001;
            try {
               var4 = this.tryEmitLocked(var1);
            } catch (Throwable var12) {
               var10000 = var12;
               var10001 = false;
               break label112;
            }

            var2 = 0;
            if (!var4) {
               var4 = false;
               var14 = var5;
               break label108;
            }

            try {
               var14 = this.findSlotsToResumeLocked(var5);
            } catch (Throwable var11) {
               var10000 = var11;
               var10001 = false;
               break label112;
            }

            var4 = true;
            break label108;
         }

         Throwable var13 = var10000;
         throw var13;
      }

      int var3 = var14.length;

      while(var2 < var3) {
         Continuation var15 = var14[var2];
         ++var2;
         if (var15 != null) {
            Result.Companion var6 = Result.Companion;
            var15.resumeWith(Result.constructor-impl(Unit.INSTANCE));
         }
      }

      return var4;
   }

   public final Continuation<Unit>[] updateCollectorIndexLocked$kotlinx_coroutines_core(long var1) {
      boolean var3;
      if (DebugKt.getASSERTIONS_ENABLED()) {
         if (var1 >= this.minCollectorIndex) {
            var3 = true;
         } else {
            var3 = false;
         }

         if (!var3) {
            throw new AssertionError();
         }
      }

      if (var1 > this.minCollectorIndex) {
         return AbstractSharedFlowKt.EMPTY_RESUMES;
      } else {
         long var12 = this.getHead();
         long var6 = (long)this.bufferSize + var12;
         var1 = var6;
         if (this.bufferCapacity == 0) {
            var1 = var6;
            if (this.queueSize > 0) {
               var1 = var6 + 1L;
            }
         }

         AbstractSharedFlow var16 = (AbstractSharedFlow)this;
         int var4;
         int var5;
         int var19;
         if (AbstractSharedFlow.access$getNCollectors(var16) != 0) {
            AbstractSharedFlowSlot[] var20 = AbstractSharedFlow.access$getSlots(var16);
            if (var20 != null) {
               var5 = var20.length;
               var19 = 0;
               var6 = var1;

               while(true) {
                  var1 = var6;
                  if (var19 >= var5) {
                     break;
                  }

                  AbstractSharedFlowSlot var17 = var20[var19];
                  var4 = var19 + 1;
                  var19 = var4;
                  if (var17 != null) {
                     SharedFlowSlot var22 = (SharedFlowSlot)var17;
                     var19 = var4;
                     if (var22.index >= 0L) {
                        var19 = var4;
                        if (var22.index < var6) {
                           var6 = var22.index;
                           var19 = var4;
                        }
                     }
                  }
               }
            }
         }

         if (DebugKt.getASSERTIONS_ENABLED()) {
            if (var1 >= this.minCollectorIndex) {
               var3 = true;
            } else {
               var3 = false;
            }

            if (!var3) {
               throw new AssertionError();
            }
         }

         if (var1 <= this.minCollectorIndex) {
            return AbstractSharedFlowKt.EMPTY_RESUMES;
         } else {
            var6 = this.getBufferEndIndex();
            if (this.getNCollectors() > 0) {
               var19 = (int)(var6 - var1);
               var19 = Math.min(this.queueSize, this.bufferCapacity - var19);
            } else {
               var19 = this.queueSize;
            }

            Continuation[] var21 = AbstractSharedFlowKt.EMPTY_RESUMES;
            long var14 = (long)this.queueSize + var6;
            long var8;
            long var10;
            Object[] var23;
            if (var19 > 0) {
               var21 = new Continuation[var19];
               var23 = this.buffer;
               Intrinsics.checkNotNull(var23);
               var8 = var6;

               for(var4 = 0; var6 < var14; var6 = var10) {
                  var10 = var6 + 1L;
                  Object var18 = SharedFlowKt.access$getBufferAt(var23, var6);
                  if (var18 != SharedFlowKt.NO_VALUE) {
                     Objects.requireNonNull(var18, "null cannot be cast to non-null type kotlinx.coroutines.flow.SharedFlowImpl.Emitter");
                     Emitter var24 = (Emitter)var18;
                     var5 = var4 + 1;
                     var21[var4] = var24.cont;
                     SharedFlowKt.access$setBufferAt(var23, var6, SharedFlowKt.NO_VALUE);
                     SharedFlowKt.access$setBufferAt(var23, var8, var24.value);
                     ++var8;
                     if (var5 >= var19) {
                        break;
                     }

                     var4 = var5;
                  }
               }

               var6 = var1;
               var1 = var8;
               var8 = var6;
            } else {
               var8 = var1;
               var1 = var6;
            }

            var19 = (int)(var1 - var12);
            if (this.getNCollectors() == 0) {
               var6 = var1;
            } else {
               var6 = var8;
            }

            var12 = Math.max(this.replayIndex, var1 - (long)Math.min(this.replay, var19));
            var10 = var12;
            var8 = var1;
            if (this.bufferCapacity == 0) {
               var10 = var12;
               var8 = var1;
               if (var12 < var14) {
                  var23 = this.buffer;
                  Intrinsics.checkNotNull(var23);
                  var10 = var12;
                  var8 = var1;
                  if (Intrinsics.areEqual((Object)SharedFlowKt.access$getBufferAt(var23, var12), (Object)SharedFlowKt.NO_VALUE)) {
                     var8 = var1 + 1L;
                     var10 = var12 + 1L;
                  }
               }
            }

            this.updateBufferLocked(var10, var6, var8, var14);
            this.cleanupTailLocked();
            if (var21.length == 0) {
               var3 = true;
            } else {
               var3 = false;
            }

            Continuation[] var25 = var21;
            if (true ^ var3) {
               var25 = this.findSlotsToResumeLocked(var21);
            }

            return var25;
         }
      }
   }

   public final long updateNewCollectorIndexLocked$kotlinx_coroutines_core() {
      long var1 = this.replayIndex;
      if (var1 < this.minCollectorIndex) {
         this.minCollectorIndex = var1;
      }

      return var1;
   }

   @Metadata(
      d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0002\u0018\u00002\u00020\u0001B1\u0012\n\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t¢\u0006\u0002\u0010\u000bJ\b\u0010\f\u001a\u00020\nH\u0016R\u0016\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0002\u001a\u0006\u0012\u0002\b\u00030\u00038\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0012\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\u0006\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0002\n\u0000¨\u0006\r"},
      d2 = {"Lkotlinx/coroutines/flow/SharedFlowImpl$Emitter;", "Lkotlinx/coroutines/DisposableHandle;", "flow", "Lkotlinx/coroutines/flow/SharedFlowImpl;", "index", "", "value", "", "cont", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/SharedFlowImpl;JLjava/lang/Object;Lkotlin/coroutines/Continuation;)V", "dispose", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private static final class Emitter implements DisposableHandle {
      public final Continuation<Unit> cont;
      public final SharedFlowImpl<?> flow;
      public long index;
      public final Object value;

      public Emitter(SharedFlowImpl<?> var1, long var2, Object var4, Continuation<? super Unit> var5) {
         this.flow = var1;
         this.index = var2;
         this.value = var4;
         this.cont = var5;
      }

      public void dispose() {
         this.flow.cancelEmitter(this);
      }
   }

   // $FF: synthetic class
   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public final class WhenMappings {
      public static final int[] $EnumSwitchMapping$0;

      static {
         int[] var0 = new int[BufferOverflow.values().length];
         var0[BufferOverflow.SUSPEND.ordinal()] = 1;
         var0[BufferOverflow.DROP_LATEST.ordinal()] = 2;
         var0[BufferOverflow.DROP_OLDEST.ordinal()] = 3;
         $EnumSwitchMapping$0 = var0;
      }
   }
}
