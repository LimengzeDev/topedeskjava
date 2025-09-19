package kotlinx.coroutines;

import java.util.concurrent.Executor;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Future;
import java.util.concurrent.RejectedExecutionException;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ScheduledFuture;
import java.util.concurrent.TimeUnit;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.internal.ConcurrentKt;

@Metadata(
   d1 = {"\u0000j\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\r\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0002\u0010\u0005J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0002J\b\u0010\u000e\u001a\u00020\tH\u0016J\u001c\u0010\u000f\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\n\u0010\u0010\u001a\u00060\u0011j\u0002`\u0012H\u0016J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002J\b\u0010\u0017\u001a\u00020\u0018H\u0016J$\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\n\u0010\u0010\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u001e\u0010\u001d\u001a\u00020\t2\u0006\u0010\u001b\u001a\u00020\u001c2\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\t0\u001fH\u0016J\b\u0010 \u001a\u00020!H\u0016J.\u0010\"\u001a\b\u0012\u0002\b\u0003\u0018\u00010#*\u00020$2\n\u0010\u0010\u001a\u00060\u0011j\u0002`\u00122\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\u001b\u001a\u00020\u001cH\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0096\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006%"},
   d2 = {"Lkotlinx/coroutines/ExecutorCoroutineDispatcherImpl;", "Lkotlinx/coroutines/ExecutorCoroutineDispatcher;", "Lkotlinx/coroutines/Delay;", "executor", "Ljava/util/concurrent/Executor;", "(Ljava/util/concurrent/Executor;)V", "getExecutor", "()Ljava/util/concurrent/Executor;", "cancelJobOnRejection", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "Ljava/util/concurrent/RejectedExecutionException;", "close", "dispatch", "block", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "equals", "", "other", "", "hashCode", "", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "toString", "", "scheduleBlock", "Ljava/util/concurrent/ScheduledFuture;", "Ljava/util/concurrent/ScheduledExecutorService;", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class ExecutorCoroutineDispatcherImpl extends ExecutorCoroutineDispatcher implements Delay {
   private final Executor executor;

   public ExecutorCoroutineDispatcherImpl(Executor var1) {
      this.executor = var1;
      ConcurrentKt.removeFutureOnCancel(this.getExecutor());
   }

   private final void cancelJobOnRejection(CoroutineContext var1, RejectedExecutionException var2) {
      JobKt.cancel(var1, ExceptionsKt.CancellationException("The task was rejected", (Throwable)var2));
   }

   private final ScheduledFuture<?> scheduleBlock(ScheduledExecutorService var1, Runnable var2, CoroutineContext var3, long var4) {
      ScheduledFuture var7;
      try {
         var7 = var1.schedule(var2, var4, TimeUnit.MILLISECONDS);
      } catch (RejectedExecutionException var6) {
         this.cancelJobOnRejection(var3, var6);
         var7 = null;
         ScheduledFuture var8 = (ScheduledFuture)null;
      }

      return var7;
   }

   public void close() {
      Executor var1 = this.getExecutor();
      ExecutorService var2;
      if (var1 instanceof ExecutorService) {
         var2 = (ExecutorService)var1;
      } else {
         var2 = null;
      }

      if (var2 != null) {
         var2.shutdown();
      }

   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated without replacement as an internal method never intended for public use"
   )
   public Object delay(long var1, Continuation<? super Unit> var3) {
      return Delay.DefaultImpls.delay((Delay)this, var1, var3);
   }

   public void dispatch(CoroutineContext var1, Runnable var2) {
      AbstractTimeSource var3;
      RejectedExecutionException var10000;
      label43: {
         Executor var5;
         boolean var10001;
         try {
            var5 = this.getExecutor();
            var3 = AbstractTimeSourceKt.getTimeSource();
         } catch (RejectedExecutionException var8) {
            var10000 = var8;
            var10001 = false;
            break label43;
         }

         Runnable var9;
         label35: {
            if (var3 != null) {
               Runnable var4;
               try {
                  var4 = var3.wrapTask(var2);
               } catch (RejectedExecutionException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label43;
               }

               var9 = var4;
               if (var4 != null) {
                  break label35;
               }
            }

            var9 = var2;
         }

         try {
            var5.execute(var9);
            return;
         } catch (RejectedExecutionException var6) {
            var10000 = var6;
            var10001 = false;
         }
      }

      RejectedExecutionException var10 = var10000;
      var3 = AbstractTimeSourceKt.getTimeSource();
      if (var3 != null) {
         var3.unTrackTask();
      }

      this.cancelJobOnRejection(var1, var10);
      Dispatchers.getIO().dispatch(var1, var2);
   }

   public boolean equals(Object var1) {
      boolean var2;
      if (var1 instanceof ExecutorCoroutineDispatcherImpl && ((ExecutorCoroutineDispatcherImpl)var1).getExecutor() == this.getExecutor()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public Executor getExecutor() {
      return this.executor;
   }

   public int hashCode() {
      return System.identityHashCode(this.getExecutor());
   }

   public DisposableHandle invokeOnTimeout(long var1, Runnable var3, CoroutineContext var4) {
      Executor var6 = this.getExecutor();
      boolean var5 = var6 instanceof ScheduledExecutorService;
      Object var7 = null;
      ScheduledExecutorService var8;
      if (var5) {
         var8 = (ScheduledExecutorService)var6;
      } else {
         var8 = null;
      }

      ScheduledFuture var9;
      if (var8 == null) {
         var9 = (ScheduledFuture)var7;
      } else {
         var9 = this.scheduleBlock(var8, var3, var4, var1);
      }

      DisposableHandle var10;
      if (var9 != null) {
         var10 = (DisposableHandle)(new DisposableFutureHandle((Future)var9));
      } else {
         var10 = DefaultExecutor.INSTANCE.invokeOnTimeout(var1, var3, var4);
      }

      return var10;
   }

   public void scheduleResumeAfterDelay(long var1, CancellableContinuation<? super Unit> var3) {
      Executor var5 = this.getExecutor();
      boolean var4 = var5 instanceof ScheduledExecutorService;
      Object var6 = null;
      ScheduledExecutorService var7;
      if (var4) {
         var7 = (ScheduledExecutorService)var5;
      } else {
         var7 = null;
      }

      ScheduledFuture var8;
      if (var7 == null) {
         var8 = (ScheduledFuture)var6;
      } else {
         var8 = this.scheduleBlock(var7, (Runnable)(new ResumeUndispatchedRunnable((CoroutineDispatcher)this, var3)), var3.getContext(), var1);
      }

      if (var8 != null) {
         JobKt.cancelFutureOnCancellation(var3, (Future)var8);
      } else {
         DefaultExecutor.INSTANCE.scheduleResumeAfterDelay(var1, var3);
      }
   }

   public String toString() {
      return this.getExecutor().toString();
   }
}
