package kotlinx.coroutines;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\u0000\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u000e:\u0002\u000b\fB\u001d\u0012\u0014\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007H\u0086@ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tR\"\u0010\u0004\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u00028\u00000\u00030\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\r"},
   d2 = {"Lkotlinx/coroutines/AwaitAll;", "T", "", "Lkotlinx/coroutines/Deferred;", "deferreds", "<init>", "([Lkotlinx/coroutines/Deferred;)V", "", "await", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "[Lkotlinx/coroutines/Deferred;", "AwaitAllNode", "DisposeHandlersOnCancel", "kotlinx-coroutines-core", ""},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class AwaitAll<T> {
   static final AtomicIntegerFieldUpdater notCompletedCount$FU = AtomicIntegerFieldUpdater.newUpdater(AwaitAll.class, "notCompletedCount");
   private final Deferred<T>[] deferreds;
   volatile int notCompletedCount;

   public AwaitAll(Deferred<? extends T>[] var1) {
      this.deferreds = var1;
      this.notCompletedCount = var1.length;
   }

   public final Object await(Continuation<? super List<? extends T>> var1) {
      CancellableContinuationImpl var5 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var1), 1);
      var5.initCancellability();
      CancellableContinuation var7 = (CancellableContinuation)var5;
      int var4 = access$getDeferreds$p(this).length;
      AwaitAllNode[] var6 = new AwaitAllNode[var4];
      byte var3 = 0;

      int var2;
      for(var2 = 0; var2 < var4; ++var2) {
         Deferred var9 = access$getDeferreds$p(this)[var2];
         var9.start();
         AwaitAllNode var8 = new AwaitAllNode(this, var7);
         var8.setHandle(var9.invokeOnCompletion((Function1)((CompletionHandlerBase)var8)));
         Unit var12 = Unit.INSTANCE;
         var6[var2] = var8;
      }

      DisposeHandlersOnCancel var11 = new DisposeHandlersOnCancel(this, var6);
      var2 = var3;

      while(var2 < var4) {
         AwaitAllNode var13 = var6[var2];
         ++var2;
         var13.setDisposer(var11);
      }

      if (var7.isCompleted()) {
         var11.disposeAll();
      } else {
         var7.invokeOnCancellation((Function1)((CancelHandlerBase)var11));
      }

      Object var10 = var5.getResult();
      if (var10 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var1);
      }

      return var10;
   }

   @Metadata(
      d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\b\u0082\u0004\u0018\u00002\u00020\u001cB\u001b\u0012\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\t\u001a\u00020\b2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR \u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00020\u00018\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u000bR<\u0010\u0013\u001a\u000e\u0018\u00010\fR\b\u0012\u0004\u0012\u00028\u00000\r2\u0012\u0010\u000e\u001a\u000e\u0018\u00010\fR\b\u0012\u0004\u0012\u00028\u00000\r8F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u000f\u0010\u0010\"\u0004\b\u0011\u0010\u0012R\"\u0010\u0015\u001a\u00020\u00148\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001b"},
      d2 = {"Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lkotlinx/coroutines/CancellableContinuation;", "", "continuation", "<init>", "(Lkotlinx/coroutines/AwaitAll;Lkotlinx/coroutines/CancellableContinuation;)V", "", "cause", "", "invoke", "(Ljava/lang/Throwable;)V", "Lkotlinx/coroutines/CancellableContinuation;", "Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lkotlinx/coroutines/AwaitAll;", "value", "getDisposer", "()Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "setDisposer", "(Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;)V", "disposer", "Lkotlinx/coroutines/DisposableHandle;", "handle", "Lkotlinx/coroutines/DisposableHandle;", "getHandle", "()Lkotlinx/coroutines/DisposableHandle;", "setHandle", "(Lkotlinx/coroutines/DisposableHandle;)V", "kotlinx-coroutines-core", "Lkotlinx/coroutines/JobNode;"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class AwaitAllNode extends JobNode {
      private volatile Object _disposer;
      private final CancellableContinuation<List<? extends T>> continuation;
      public DisposableHandle handle;
      final AwaitAll<T> this$0;

      public AwaitAllNode(AwaitAll var1, CancellableContinuation var2) {
         this.this$0 = var1;
         this.continuation = var2;
         this._disposer = null;
      }

      public final AwaitAll<T>.DisposeHandlersOnCancel getDisposer() {
         return (DisposeHandlersOnCancel)this._disposer;
      }

      public final DisposableHandle getHandle() {
         DisposableHandle var1 = this.handle;
         if (var1 != null) {
            return var1;
         } else {
            Intrinsics.throwUninitializedPropertyAccessException("handle");
            return null;
         }
      }

      public void invoke(Throwable var1) {
         if (var1 != null) {
            Object var7 = this.continuation.tryResumeWithException(var1);
            if (var7 != null) {
               this.continuation.completeResume(var7);
               DisposeHandlersOnCancel var8 = this.getDisposer();
               if (var8 != null) {
                  var8.disposeAll();
               }
            }
         } else {
            AwaitAll var9 = this.this$0;
            if (AwaitAll.notCompletedCount$FU.decrementAndGet(var9) == 0) {
               Continuation var10 = (Continuation)this.continuation;
               Result.Companion var4 = Result.Companion;
               Deferred[] var5 = this.this$0.deferreds;
               Collection var6 = (Collection)(new ArrayList(var5.length));
               int var2 = 0;
               int var3 = var5.length;

               while(var2 < var3) {
                  Deferred var11 = var5[var2];
                  ++var2;
                  var6.add(var11.getCompleted());
               }

               var10.resumeWith(Result.constructor-impl((List)var6));
            }
         }

      }

      public final void setDisposer(AwaitAll<T>.DisposeHandlersOnCancel var1) {
         this._disposer = var1;
      }

      public final void setHandle(DisposableHandle var1) {
         this.handle = var1;
      }
   }

   @Metadata(
      d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\u0004\u0018\u00002\u00020\u0001B\u001d\u0012\u0016\u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003¢\u0006\u0002\u0010\u0006J\u0006\u0010\b\u001a\u00020\tJ\u0013\u0010\n\u001a\u00020\t2\b\u0010\u000b\u001a\u0004\u0018\u00010\fH\u0096\u0002J\b\u0010\r\u001a\u00020\u000eH\u0016R \u0010\u0002\u001a\u0012\u0012\u000e\u0012\f0\u0004R\b\u0012\u0004\u0012\u00028\u00000\u00050\u0003X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\u0007¨\u0006\u000f"},
      d2 = {"Lkotlinx/coroutines/AwaitAll$DisposeHandlersOnCancel;", "Lkotlinx/coroutines/CancelHandler;", "nodes", "", "Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "Lkotlinx/coroutines/AwaitAll;", "(Lkotlinx/coroutines/AwaitAll;[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;)V", "[Lkotlinx/coroutines/AwaitAll$AwaitAllNode;", "disposeAll", "", "invoke", "cause", "", "toString", "", "kotlinx-coroutines-core"},
      k = 1,
      mv = {1, 6, 0},
      xi = 48
   )
   private final class DisposeHandlersOnCancel extends CancelHandler {
      private final AwaitAll<T>.AwaitAllNode[] nodes;
      final AwaitAll<T> this$0;

      public DisposeHandlersOnCancel(AwaitAll var1, AwaitAllNode[] var2) {
         this.this$0 = var1;
         this.nodes = var2;
      }

      public final void disposeAll() {
         AwaitAllNode[] var4 = this.nodes;
         int var2 = var4.length;
         int var1 = 0;

         while(var1 < var2) {
            AwaitAllNode var3 = var4[var1];
            ++var1;
            var3.getHandle().dispose();
         }

      }

      public void invoke(Throwable var1) {
         this.disposeAll();
      }

      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("DisposeHandlersOnCancel[");
         var1.append(this.nodes);
         var1.append(']');
         return var1.toString();
      }
   }
}
