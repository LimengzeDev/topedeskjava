package com.tope.db.comm;

import android.content.Context;
import android.util.Log;
import androidx.work.CoroutineWorker;
import androidx.work.ListenableWorker;
import androidx.work.WorkerParameters;
import androidx.work.ListenableWorker.Result;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0002\u0010\u0006J\u0011\u0010\u0007\u001a\u00020\bH\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\t\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"},
   d2 = {"Lcom/tope/db/comm/SeedDatabaseWorker;", "Landroidx/work/CoroutineWorker;", "context", "Landroid/content/Context;", "workerParams", "Landroidx/work/WorkerParameters;", "(Landroid/content/Context;Landroidx/work/WorkerParameters;)V", "doWork", "Landroidx/work/ListenableWorker$Result;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "database_release"},
   k = 1,
   mv = {1, 4, 0}
)
public final class SeedDatabaseWorker extends CoroutineWorker {
   public static final Companion Companion = new Companion((DefaultConstructorMarker)null);
   private static final String TAG;

   static {
      Intrinsics.checkNotNullExpressionValue("SeedDatabaseWorker", "SeedDatabaseWorker::class.java.simpleName");
      TAG = "SeedDatabaseWorker";
   }

   public SeedDatabaseWorker(Context var1, WorkerParameters var2) {
      Intrinsics.checkNotNullParameter(var1, "context");
      Intrinsics.checkNotNullParameter(var2, "workerParams");
      super(var1, var2);
   }

   public Object doWork(Continuation<? super ListenableWorker.Result> var1) {
      Object var5;
      label23: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var5 = var3;
               break label23;
            }
         }

         var5 = new ContinuationImpl(this, var1) {
            Object L$0;
            int label;
            Object result;
            final SeedDatabaseWorker this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.doWork(this);
            }
         };
      }

      Object var7 = ((<undefinedtype>)var5).result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var5).label;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         SeedDatabaseWorker var6 = (SeedDatabaseWorker)((<undefinedtype>)var5).L$0;
         ResultKt.throwOnFailure(var7);
         var5 = var7;
      } else {
         ResultKt.throwOnFailure(var7);
         Function2 var8 = (Function2)(new Function2<CoroutineScope, Continuation<? super ListenableWorker.Result>, Object>((Continuation)null) {
            int label;
            private CoroutineScope p$;

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Intrinsics.checkNotNullParameter(var2, "completion");
               Function2 var3 = new <anonymous constructor>(var2);
               var3.p$ = (CoroutineScope)var1;
               return var3;
            }

            public final Object invoke(Object var1, Object var2) {
               return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);

                  ListenableWorker.Result var3;
                  try {
                     var3 = Result.success();
                  } catch (Exception var2) {
                     Log.e(SeedDatabaseWorker.TAG, "Error seeding database", (Throwable)var2);
                     var3 = Result.failure();
                  }

                  return var3;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         });
         ((<undefinedtype>)var5).L$0 = this;
         ((<undefinedtype>)var5).label = 1;
         var7 = CoroutineScopeKt.coroutineScope(var8, (Continuation)var5);
         var5 = var7;
         if (var7 == var4) {
            return var4;
         }
      }

      Intrinsics.checkNotNullExpressionValue(var5, "coroutineScope {\n       …failure()\n        }\n    }");
      return var5;
   }

   @Metadata(
      bv = {1, 0, 3},
      d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0005"},
      d2 = {"Lcom/tope/db/comm/SeedDatabaseWorker$Companion;", "", "()V", "TAG", "", "database_release"},
      k = 1,
      mv = {1, 4, 0}
   )
   public static final class Companion {
      private Companion() {
      }

      // $FF: synthetic method
      public Companion(DefaultConstructorMarker var1) {
         this();
      }
   }
}
