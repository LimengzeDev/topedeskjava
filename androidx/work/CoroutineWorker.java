package androidx.work;

import android.content.Context;
import androidx.work.impl.utils.futures.SettableFuture;
import androidx.work.impl.utils.taskexecutor.TaskExecutor;
import com.google.common.util.concurrent.ListenableFuture;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineDispatcher;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.Job.DefaultImpls;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b&\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0016\u001a\u00020\u000fH¦@ø\u0001\u0000¢\u0006\u0002\u0010\u0017J\u0006\u0010\u0018\u001a\u00020\u0019J\u0019\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ\u0019\u0010\u001e\u001a\u00020\u00192\u0006\u0010\u001f\u001a\u00020 H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010!J\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000f0#R\u001c\u0010\u0007\u001a\u00020\b8\u0016X\u0097\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eX\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0012\u001a\u00020\u0013X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"},
   d2 = {"Landroidx/work/CoroutineWorker;", "Landroidx/work/ListenableWorker;", "appContext", "Landroid/content/Context;", "params", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "coroutineContext", "Lkotlinx/coroutines/CoroutineDispatcher;", "coroutineContext$annotations", "()V", "getCoroutineContext", "()Lkotlinx/coroutines/CoroutineDispatcher;", "future", "Landroidx/work/impl/utils/futures/SettableFuture;", "Landroidx/work/ListenableWorker$Result;", "getFuture$work_runtime_ktx_release", "()Landroidx/work/impl/utils/futures/SettableFuture;", "job", "Lkotlinx/coroutines/CompletableJob;", "getJob$work_runtime_ktx_release", "()Lkotlinx/coroutines/CompletableJob;", "doWork", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onStopped", "", "setForeground", "foregroundInfo", "Landroidx/work/ForegroundInfo;", "(Landroidx/work/ForegroundInfo;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setProgress", "data", "Landroidx/work/Data;", "(Landroidx/work/Data;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startWork", "Lcom/google/common/util/concurrent/ListenableFuture;", "work-runtime-ktx_release"},
   k = 1,
   mv = {1, 1, 16}
)
public abstract class CoroutineWorker extends ListenableWorker {
   private final CoroutineDispatcher coroutineContext;
   private final SettableFuture<ListenableWorker.Result> future;
   private final CompletableJob job;

   public CoroutineWorker(Context var1, WorkerParameters var2) {
      Intrinsics.checkParameterIsNotNull(var1, "appContext");
      Intrinsics.checkParameterIsNotNull(var2, "params");
      super(var1, var2);
      this.job = JobKt.Job$default((Job)null, 1, (Object)null);
      SettableFuture var3 = SettableFuture.create();
      Intrinsics.checkExpressionValueIsNotNull(var3, "SettableFuture.create()");
      this.future = var3;
      Runnable var4 = (Runnable)(new Runnable(this) {
         final CoroutineWorker this$0;

         {
            this.this$0 = var1;
         }

         public final void run() {
            if (this.this$0.getFuture$work_runtime_ktx_release().isCancelled()) {
               DefaultImpls.cancel$default(this.this$0.getJob$work_runtime_ktx_release(), (CancellationException)null, 1, (Object)null);
            }

         }
      });
      TaskExecutor var5 = this.getTaskExecutor();
      Intrinsics.checkExpressionValueIsNotNull(var5, "taskExecutor");
      var3.addListener(var4, (Executor)var5.getBackgroundExecutor());
      this.coroutineContext = Dispatchers.getDefault();
   }

   // $FF: synthetic method
   @Deprecated(
      message = "use withContext(...) inside doWork() instead."
   )
   public static void coroutineContext$annotations() {
   }

   public abstract Object doWork(Continuation<? super ListenableWorker.Result> var1);

   public CoroutineDispatcher getCoroutineContext() {
      return this.coroutineContext;
   }

   public final SettableFuture<ListenableWorker.Result> getFuture$work_runtime_ktx_release() {
      return this.future;
   }

   public final CompletableJob getJob$work_runtime_ktx_release() {
      return this.job;
   }

   public final void onStopped() {
      super.onStopped();
      this.future.cancel(false);
   }

   public final Object setForeground(ForegroundInfo var1, Continuation<? super Unit> var2) {
      // $FF: Couldn't be decompiled
   }

   public final Object setProgress(Data var1, Continuation<? super Unit> var2) {
      // $FF: Couldn't be decompiled
   }

   public final ListenableFuture<ListenableWorker.Result> startWork() {
      BuildersKt.launch$default(CoroutineScopeKt.CoroutineScope(this.getCoroutineContext().plus((CoroutineContext)this.job)), (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         private CoroutineScope p$;
         final CoroutineWorker this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkParameterIsNotNull(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.this$0, var2);
            var3.p$ = (CoroutineScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Throwable var10000;
            label160: {
               Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               CoroutineScope var3;
               boolean var10001;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var3 = (CoroutineScope)this.L$0;

                  try {
                     ResultKt.throwOnFailure(var1);
                  } catch (Throwable var16) {
                     var10000 = var16;
                     var10001 = false;
                     break label160;
                  }
               } else {
                  ResultKt.throwOnFailure(var1);
                  var3 = this.p$;

                  Object var20;
                  try {
                     CoroutineWorker var17 = this.this$0;
                     this.L$0 = var3;
                     this.label = 1;
                     var20 = var17.doWork(this);
                  } catch (Throwable var15) {
                     var10000 = var15;
                     var10001 = false;
                     break label160;
                  }

                  var1 = var20;
                  if (var20 == var4) {
                     return var4;
                  }
               }

               label151:
               try {
                  ListenableWorker.Result var19 = (ListenableWorker.Result)var1;
                  this.this$0.getFuture$work_runtime_ktx_release().set(var19);
                  return Unit.INSTANCE;
               } catch (Throwable var14) {
                  var10000 = var14;
                  var10001 = false;
                  break label151;
               }
            }

            Throwable var18 = var10000;
            this.this$0.getFuture$work_runtime_ktx_release().setException(var18);
            return Unit.INSTANCE;
         }
      }), 3, (Object)null);
      return (ListenableFuture)this.future;
   }
}
