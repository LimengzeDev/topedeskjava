package androidx.room;

import java.util.concurrent.CancellationException;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.ContinuationInterceptor;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CancellableContinuation;
import kotlinx.coroutines.CancellableContinuationImpl;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.ThreadContextElement;
import kotlinx.coroutines.ThreadContextElementKt;
import kotlinx.coroutines.Job.DefaultImpls;

@Metadata(
   d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a\u001d\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u0004H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0005\u001a\u0015\u0010\u0006\u001a\u00020\u0007*\u00020\bH\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001a9\u0010\n\u001a\u0002H\u000b\"\u0004\b\u0000\u0010\u000b*\u00020\b2\u001c\u0010\f\u001a\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\rH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"},
   d2 = {"acquireTransactionThread", "Lkotlin/coroutines/ContinuationInterceptor;", "Ljava/util/concurrent/Executor;", "controlJob", "Lkotlinx/coroutines/Job;", "(Ljava/util/concurrent/Executor;Lkotlinx/coroutines/Job;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createTransactionContext", "Lkotlin/coroutines/CoroutineContext;", "Landroidx/room/RoomDatabase;", "(Landroidx/room/RoomDatabase;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "withTransaction", "R", "block", "Lkotlin/Function1;", "Lkotlin/coroutines/Continuation;", "", "(Landroidx/room/RoomDatabase;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "room-ktx_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class RoomDatabaseKt {
   // $FF: synthetic method
   public static final Object access$acquireTransactionThread(Executor var0, Job var1, Continuation var2) {
      return acquireTransactionThread(var0, var1, var2);
   }

   private static final Object acquireTransactionThread(Executor var0, Job var1, Continuation<? super ContinuationInterceptor> var2) {
      CancellableContinuationImpl var3 = new CancellableContinuationImpl(IntrinsicsKt.intercepted(var2), 1);
      var3.initCancellability();
      CancellableContinuation var4 = (CancellableContinuation)var3;
      var4.invokeOnCancellation((Function1)(new Function1<Throwable, Unit>(var1) {
         final Job $controlJob;

         {
            this.$controlJob = var1;
         }

         public final void invoke(Throwable var1) {
            DefaultImpls.cancel$default(this.$controlJob, (CancellationException)null, 1, (Object)null);
         }
      }));

      try {
         Runnable var5 = new Runnable(var4, var1) {
            final CancellableContinuation<ContinuationInterceptor> $continuation;
            final Job $controlJob;

            {
               this.$continuation = var1;
               this.$controlJob = var2;
            }

            public final void run() {
               BuildersKt.runBlocking$default((CoroutineContext)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$continuation, this.$controlJob, (Continuation)null) {
                  final CancellableContinuation<ContinuationInterceptor> $continuation;
                  final Job $controlJob;
                  private Object L$0;
                  int label;

                  {
                     this.$continuation = var1;
                     this.$controlJob = var2;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     Function2 var3 = new <anonymous constructor>(this.$continuation, this.$controlJob, var2);
                     var3.L$0 = var1;
                     return (Continuation)var3;
                  }

                  public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                     return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        CoroutineScope var4 = (CoroutineScope)this.L$0;
                        Continuation var6 = (Continuation)this.$continuation;
                        Result.Companion var5 = Result.Companion;
                        CoroutineContext.Element var7 = var4.getCoroutineContext().get((CoroutineContext.Key)ContinuationInterceptor.Key);
                        Intrinsics.checkNotNull(var7);
                        var6.resumeWith(Result.constructor-impl(var7));
                        Job var8 = this.$controlJob;
                        var6 = (Continuation)this;
                        this.label = 1;
                        if (var8.join(var6) == var3) {
                           return var3;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               }), 1, (Object)null);
            }
         };
         var0.execute((Runnable)var5);
      } catch (RejectedExecutionException var6) {
         var4.cancel((Throwable)(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", (Throwable)var6)));
      }

      Object var7 = var3.getResult();
      if (var7 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var2);
      }

      return var7;
   }

   private static final Object createTransactionContext(RoomDatabase var0, Continuation<? super CoroutineContext> var1) {
      Object var8;
      label30: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var8 = var3;
               break label30;
            }
         }

         var8 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return RoomDatabaseKt.createTransactionContext((RoomDatabase)null, (Continuation)this);
            }
         };
      }

      Object var11 = ((<undefinedtype>)var8).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var8).label;
      CompletableJob var7;
      RoomDatabase var10;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var7 = (CompletableJob)((<undefinedtype>)var8).L$1;
         var10 = (RoomDatabase)((<undefinedtype>)var8).L$0;
         ResultKt.throwOnFailure(var11);
      } else {
         ResultKt.throwOnFailure(var11);
         CompletableJob var13 = JobKt.Job$default((Job)null, 1, (Object)null);
         Job var4 = (Job)((Continuation)var8).getContext().get((CoroutineContext.Key)Job.Key);
         if (var4 != null) {
            var4.invokeOnCompletion((Function1)(new Function1<Throwable, Unit>(var13) {
               final CompletableJob $controlJob;

               {
                  this.$controlJob = var1;
               }

               public final void invoke(Throwable var1) {
                  DefaultImpls.cancel$default((Job)this.$controlJob, (CancellationException)null, 1, (Object)null);
               }
            }));
         }

         Executor var14 = var0.getTransactionExecutor();
         Intrinsics.checkNotNullExpressionValue(var14, "transactionExecutor");
         Job var6 = (Job)var13;
         ((<undefinedtype>)var8).L$0 = var0;
         ((<undefinedtype>)var8).L$1 = var13;
         ((<undefinedtype>)var8).label = 1;
         Object var15 = acquireTransactionThread(var14, var6, (Continuation)var8);
         if (var15 == var5) {
            return var5;
         }

         var10 = var0;
         var7 = var13;
         var11 = var15;
      }

      ContinuationInterceptor var16 = (ContinuationInterceptor)var11;
      TransactionElement var17 = new TransactionElement((Job)var7, var16);
      ThreadLocal var12 = var10.getSuspendingTransactionId();
      Intrinsics.checkNotNullExpressionValue(var12, "suspendingTransactionId");
      ThreadContextElement var9 = ThreadContextElementKt.asContextElement(var12, Boxing.boxInt(System.identityHashCode(var7)));
      return var16.plus((CoroutineContext)var17).plus((CoroutineContext)var9);
   }

   public static final <R> Object withTransaction(RoomDatabase var0, Function1<? super Continuation<? super R>, ? extends Object> var1, Continuation<? super R> var2) {
      Object var5;
      label39: {
         if (var2 instanceof <undefinedtype>) {
            var5 = (<undefinedtype>)var2;
            if ((((<undefinedtype>)var5).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var5).label += Integer.MIN_VALUE;
               break label39;
            }
         }

         var5 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return RoomDatabaseKt.withTransaction((RoomDatabase)null, (Function1)null, (Continuation)this);
            }
         };
      }

      Object var12 = ((<undefinedtype>)var5).result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var5).label;
      RoomDatabase var6;
      Function1 var7;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.throwOnFailure(var12);
            return var12;
         }

         var7 = (Function1)((<undefinedtype>)var5).L$1;
         var6 = (RoomDatabase)((<undefinedtype>)var5).L$0;
         ResultKt.throwOnFailure(var12);
      } else {
         ResultKt.throwOnFailure(var12);
         TransactionElement var13 = (TransactionElement)((Continuation)var5).getContext().get((CoroutineContext.Key)TransactionElement.Key);
         ContinuationInterceptor var4;
         if (var13 == null) {
            var4 = null;
         } else {
            var4 = var13.getTransactionDispatcher$room_ktx_release();
         }

         var6 = var0;
         var7 = var1;
         var12 = var4;
         if (var4 == null) {
            ((<undefinedtype>)var5).L$0 = var0;
            ((<undefinedtype>)var5).L$1 = var1;
            ((<undefinedtype>)var5).label = 1;
            Object var14 = createTransactionContext(var0, (Continuation)var5);
            var6 = var0;
            var7 = var1;
            var12 = var14;
            if (var14 == var8) {
               return var8;
            }
         }
      }

      CoroutineContext var9 = (CoroutineContext)var12;
      Function2 var11 = (Function2)(new Function2<CoroutineScope, Continuation<? super R>, Object>(var6, var7, (Continuation)null) {
         final Function1<Continuation<? super R>, Object> $block;
         final RoomDatabase $this_withTransaction;
         private Object L$0;
         int label;

         {
            this.$this_withTransaction = var1;
            this.$block = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_withTransaction, this.$block, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super R> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object param1) {
            // $FF: Couldn't be decompiled
         }
      });
      ((<undefinedtype>)var5).L$0 = null;
      ((<undefinedtype>)var5).L$1 = null;
      ((<undefinedtype>)var5).label = 2;
      Object var10 = BuildersKt.withContext(var9, var11, (Continuation)var5);
      var12 = var10;
      if (var10 == var8) {
         return var8;
      } else {
         return var12;
      }
   }
}
