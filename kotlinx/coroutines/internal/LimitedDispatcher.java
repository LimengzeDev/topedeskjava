package kotlinx.coroutines.internal;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineExceptionHandlerKt;
import kotlinx.coroutines.DefaultExecutorKt;
import kotlinx.coroutines.Delay;
import kotlinx.coroutines.DisposableHandle;

@Metadata(
   d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0000\u0018\u00002\u00020\u00012\u00060\u0002j\u0002`\u00032\u00020\u0004B\u0015\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0002\u0010\bJ\u0014\u0010\u000f\u001a\u00020\u00102\n\u0010\u0011\u001a\u00060\u0002j\u0002`\u0003H\u0002J\u0019\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0097Aø\u0001\u0000¢\u0006\u0002\u0010\u0016J\u001c\u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\n\u0010\u0011\u001a\u00060\u0002j\u0002`\u0003H\u0016J#\u0010\u001a\u001a\u00020\u00132\n\u0010\u0011\u001a\u00060\u0002j\u0002`\u00032\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00130\u001bH\u0082\bJ\u001c\u0010\u001c\u001a\u00020\u00132\u0006\u0010\u0018\u001a\u00020\u00192\n\u0010\u0011\u001a\u00060\u0002j\u0002`\u0003H\u0017J%\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u00152\n\u0010\u0011\u001a\u00060\u0002j\u0002`\u00032\u0006\u0010\u0018\u001a\u00020\u0019H\u0096\u0001J\u0010\u0010 \u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0017J\b\u0010!\u001a\u00020\u0013H\u0016J\u001f\u0010\"\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020\u00152\f\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00130$H\u0096\u0001J\b\u0010%\u001a\u00020\u0010H\u0002R\u000e\u0010\u0005\u001a\u00020\u0001X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u0018\u0010\t\u001a\f\u0012\b\u0012\u00060\u0002j\u0002`\u00030\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0007X\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\f\u001a\u00060\rj\u0002`\u000eX\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"},
   d2 = {"Lkotlinx/coroutines/internal/LimitedDispatcher;", "Lkotlinx/coroutines/CoroutineDispatcher;", "Ljava/lang/Runnable;", "Lkotlinx/coroutines/Runnable;", "Lkotlinx/coroutines/Delay;", "dispatcher", "parallelism", "", "(Lkotlinx/coroutines/CoroutineDispatcher;I)V", "queue", "Lkotlinx/coroutines/internal/LockFreeTaskQueue;", "runningWorkers", "workerAllocationLock", "", "Lkotlinx/coroutines/internal/SynchronizedObject;", "addAndTryDispatching", "", "block", "delay", "", "time", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "dispatch", "context", "Lkotlin/coroutines/CoroutineContext;", "dispatchInternal", "Lkotlin/Function0;", "dispatchYield", "invokeOnTimeout", "Lkotlinx/coroutines/DisposableHandle;", "timeMillis", "limitedParallelism", "run", "scheduleResumeAfterDelay", "continuation", "Lkotlinx/coroutines/CancellableContinuation;", "tryAllocateWorker", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class LimitedDispatcher extends CoroutineDispatcher implements Runnable, Delay {
   private final Delay $$delegate_0;
   private final CoroutineDispatcher dispatcher;
   private final int parallelism;
   private final LockFreeTaskQueue<Runnable> queue;
   private volatile int runningWorkers;
   private final Object workerAllocationLock;

   public LimitedDispatcher(CoroutineDispatcher var1, int var2) {
      this.dispatcher = var1;
      this.parallelism = var2;
      Delay var4;
      if (var1 instanceof Delay) {
         var4 = (Delay)var1;
      } else {
         var4 = null;
      }

      Delay var3 = var4;
      if (var4 == null) {
         var3 = DefaultExecutorKt.getDefaultDelay();
      }

      this.$$delegate_0 = var3;
      this.queue = new LockFreeTaskQueue(false);
      this.workerAllocationLock = new Object();
   }

   private final boolean addAndTryDispatching(Runnable var1) {
      this.queue.addLast(var1);
      boolean var2;
      if (this.runningWorkers >= this.parallelism) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private final void dispatchInternal(Runnable var1, Function0<Unit> var2) {
      if (!this.addAndTryDispatching(var1)) {
         if (this.tryAllocateWorker()) {
            var2.invoke();
         }
      }
   }

   private final boolean tryAllocateWorker() {
      Object var3 = this.workerAllocationLock;
      synchronized(var3){}

      Throwable var10000;
      label78: {
         int var1;
         boolean var10001;
         int var2;
         try {
            var2 = this.runningWorkers;
            var1 = this.parallelism;
         } catch (Throwable var10) {
            var10000 = var10;
            var10001 = false;
            break label78;
         }

         if (var2 >= var1) {
            return false;
         }

         try {
            ++this.runningWorkers;
         } catch (Throwable var9) {
            var10000 = var9;
            var10001 = false;
            break label78;
         }

         return true;
      }

      Throwable var4 = var10000;
      throw var4;
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated without replacement as an internal method never intended for public use"
   )
   public Object delay(long var1, Continuation<? super Unit> var3) {
      return this.$$delegate_0.delay(var1, var3);
   }

   public void dispatch(CoroutineContext var1, Runnable var2) {
      if (!this.addAndTryDispatching(var2) && this.tryAllocateWorker()) {
         this.dispatcher.dispatch((CoroutineContext)this, (Runnable)this);
      }

   }

   public void dispatchYield(CoroutineContext var1, Runnable var2) {
      if (!this.addAndTryDispatching(var2) && this.tryAllocateWorker()) {
         this.dispatcher.dispatchYield((CoroutineContext)this, (Runnable)this);
      }

   }

   public DisposableHandle invokeOnTimeout(long var1, Runnable var3, CoroutineContext var4) {
      return this.$$delegate_0.invokeOnTimeout(var1, var3, var4);
   }

   public CoroutineDispatcher limitedParallelism(int var1) {
      LimitedDispatcherKt.checkParallelism(var1);
      return var1 >= this.parallelism ? (CoroutineDispatcher)this : super.limitedParallelism(var1);
   }

   public void run() {
      while(true) {
         int var1 = 0;

         while(true) {
            Runnable var3 = (Runnable)this.queue.removeFirstOrNull();
            if (var3 == null) {
               Object var18 = this.workerAllocationLock;
               synchronized(var18){}

               Throwable var10000;
               label185: {
                  boolean var10001;
                  try {
                     --this.runningWorkers;
                     var1 = this.queue.getSize();
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label185;
                  }

                  if (var1 == 0) {
                     return;
                  }

                  label164:
                  try {
                     ++this.runningWorkers;
                     Unit var20 = Unit.INSTANCE;
                     break;
                  } catch (Throwable var14) {
                     var10000 = var14;
                     var10001 = false;
                     break label164;
                  }
               }

               Throwable var19 = var10000;
               throw var19;
            }

            label176:
            try {
               var3.run();
            } catch (Throwable var16) {
               CoroutineExceptionHandlerKt.handleCoroutineException((CoroutineContext)EmptyCoroutineContext.INSTANCE, var16);
               break label176;
            }

            int var2 = var1 + 1;
            var1 = var2;
            if (var2 >= 16) {
               CoroutineDispatcher var17 = this.dispatcher;
               CoroutineContext var4 = (CoroutineContext)this;
               var1 = var2;
               if (var17.isDispatchNeeded(var4)) {
                  this.dispatcher.dispatch(var4, (Runnable)this);
                  return;
               }
            }
         }
      }
   }

   public void scheduleResumeAfterDelay(long var1, CancellableContinuation<? super Unit> var3) {
      this.$$delegate_0.scheduleResumeAfterDelay(var1, var3);
   }
}
