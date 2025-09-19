package kotlinx.coroutines.android;

import android.os.Handler;
import android.os.Looper;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.DisposableHandle;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.NonDisposableHandle;

@Metadata(
   d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001b\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006¢\u0006\u0002\u0010\u0007B!\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\u001c\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0002J\u001c\u0010\u0016\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u0015H\u0016J\u0013\u0010\u0017\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0019H\u0096\u0002J\b\u0010\u001a\u001a\u00020\u001bH\u0016J$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\n\u0010\u0013\u001a\u00060\u0014j\u0002`\u00152\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u0010\u0010 \u001a\u00020\t2\u0006\u0010\u0011\u001a\u00020\u0012H\u0016J\u001e\u0010!\u001a\u00020\u00102\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00100#H\u0016J\b\u0010$\u001a\u00020\u0006H\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\u0000X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\u00020\u0000X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0005\u001a\u0004\u0018\u00010\u0006X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006%"},
   d2 = {"Lkotlinx/coroutines/android/HandlerContext;", "Lkotlinx/coroutines/android/HandlerDispatcher;", "Lkotlinx/coroutines/Delay;", "handler", "Landroid/os/Handler;", "name", "", "(Landroid/os/Handler;Ljava/lang/String;)V", "invokeImmediately", "", "(Landroid/os/Handler;Ljava/lang/String;Z)V", "_immediate", "immediate", "getImmediate", "()Lkotlinx/coroutines/android/HandlerContext;", "cancelOnRejection", "", "context", "Lkotlin/coroutines/CoroutineContext;", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "dispatch", "equals", "other", "", "hashCode", "", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "", "isDispatchNeeded", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "toString", "kotlinx-coroutines-android"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class HandlerContext extends HandlerDispatcher implements Delay {
   private volatile HandlerContext _immediate;
   private final Handler handler;
   private final HandlerContext immediate;
   private final boolean invokeImmediately;
   private final String name;

   // $FF: synthetic method
   public static void $r8$lambda$_TOZof2GYGCn1P43qXNY1O5Gvm8/* $FF was: $r8$lambda$-TOZof2GYGCn1P43qXNY1O5Gvm8*/(HandlerContext var0, Runnable var1) {
      invokeOnTimeout$lambda-3(var0, var1);
   }

   public HandlerContext(Handler var1, String var2) {
      this(var1, var2, false);
   }

   // $FF: synthetic method
   public HandlerContext(Handler var1, String var2, int var3, DefaultConstructorMarker var4) {
      if ((var3 & 2) != 0) {
         var2 = null;
      }

      this(var1, var2);
   }

   private HandlerContext(Handler var1, String var2, boolean var3) {
      HandlerContext var4 = null;
      super((DefaultConstructorMarker)null);
      this.handler = var1;
      this.name = var2;
      this.invokeImmediately = var3;
      if (var3) {
         var4 = this;
      }

      this._immediate = var4;
      HandlerContext var5 = this._immediate;
      var4 = var5;
      if (var5 == null) {
         var4 = new HandlerContext(var1, var2, true);
         this._immediate = var4;
      }

      this.immediate = var4;
   }

   private final void cancelOnRejection(CoroutineContext var1, Runnable var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("The task was rejected, the handler underlying the dispatcher '");
      var3.append(this);
      var3.append("' was closed");
      JobKt.cancel(var1, new CancellationException(var3.toString()));
      Dispatchers.getIO().dispatch(var1, var2);
   }

   private static final void invokeOnTimeout$lambda_3/* $FF was: invokeOnTimeout$lambda-3*/(HandlerContext var0, Runnable var1) {
      var0.handler.removeCallbacks(var1);
   }

   public void dispatch(CoroutineContext var1, Runnable var2) {
      if (!this.handler.post(var2)) {
         this.cancelOnRejection(var1, var2);
      }

   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof HandlerContext && ((HandlerContext)var1).handler == this.handler) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public HandlerContext getImmediate() {
      return this.immediate;
   }

   public int hashCode() {
      return System.identityHashCode(this.handler);
   }

   public DisposableHandle invokeOnTimeout(long var1, Runnable var3, CoroutineContext var4) {
      if (this.handler.postDelayed(var3, RangesKt.coerceAtMost(var1, 4611686018427387903L))) {
         return new HandlerContext$$ExternalSyntheticLambda0(this, var3);
      } else {
         this.cancelOnRejection(var4, var3);
         return (DisposableHandle)NonDisposableHandle.INSTANCE;
      }
   }

   public boolean isDispatchNeeded(CoroutineContext var1) {
      boolean var2;
      if (this.invokeImmediately && Intrinsics.areEqual(Looper.myLooper(), this.handler.getLooper())) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public void scheduleResumeAfterDelay(long var1, CancellableContinuation<? super Unit> var3) {
      Runnable var4 = (Runnable)(new Runnable(var3, this) {
         final CancellableContinuation $continuation$inlined;
         final HandlerContext this$0;

         public {
            this.$continuation$inlined = var1;
            this.this$0 = var2;
         }

         public final void run() {
            this.$continuation$inlined.resumeUndispatched((CoroutineDispatcher)this.this$0, Unit.INSTANCE);
         }
      });
      if (this.handler.postDelayed(var4, RangesKt.coerceAtMost(var1, 4611686018427387903L))) {
         var3.invokeOnCancellation((Function1)(new Function1<Throwable, Unit>(this, var4) {
            final Runnable $block;
            final HandlerContext this$0;

            {
               this.this$0 = var1;
               this.$block = var2;
            }

            public final void invoke(Throwable var1) {
               this.this$0.handler.removeCallbacks(this.$block);
            }
         }));
      } else {
         this.cancelOnRejection(var3.getContext(), var4);
      }

   }

   public String toString() {
      String var1 = this.toStringInternalImpl();
      String var2 = var1;
      if (var1 == null) {
         HandlerContext var3 = (HandlerContext)this;
         var2 = this.name;
         var1 = var2;
         if (var2 == null) {
            var1 = this.handler.toString();
         }

         var2 = var1;
         if (this.invokeImmediately) {
            var2 = Intrinsics.stringPlus(var1, ".immediate");
         }
      }

      return var2;
   }
}
