package com.tpln.core.utils.timing;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;

@Metadata(
   d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0000\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0002\u0010\u0004J\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u001aJ\u0006\u0010\u001b\u001a\u00020\u001aJ\b\u0010\u001c\u001a\u00020\u001aH\u0002R\u0014\u0010\u0005\u001a\u00020\u00068VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u00020\nX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u000e¢\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u001d"},
   d2 = {"Lcom/tpln/core/utils/timing/TimingHelper;", "Lkotlinx/coroutines/CoroutineScope;", "observer", "Lcom/tpln/core/utils/timing/TimingObserver;", "(Lcom/tpln/core/utils/timing/TimingObserver;)V", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "getCoroutineContext", "()Lkotlin/coroutines/CoroutineContext;", "intervalTime", "", "getIntervalTime", "()J", "setIntervalTime", "(J)V", "job", "Lkotlinx/coroutines/Job;", "mHandler", "Landroid/os/Handler;", "getObserver", "()Lcom/tpln/core/utils/timing/TimingObserver;", "timing", "Ljava/util/concurrent/atomic/AtomicBoolean;", "isDoing", "", "pause", "", "start", "startTime", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TimingHelper implements CoroutineScope {
   private long intervalTime;
   private Job job;
   private Handler mHandler;
   private final TimingObserver observer;
   private AtomicBoolean timing;

   public TimingHelper(TimingObserver var1) {
      Intrinsics.checkNotNullParameter(var1, "observer");
      super();
      this.observer = var1;
      this.intervalTime = 10000L;
      this.timing = new AtomicBoolean();
      this.mHandler = (Handler)(new Handler(this, Looper.getMainLooper()) {
         final TimingHelper this$0;

         {
            this.this$0 = var1;
         }

         public void handleMessage(Message var1) {
            Intrinsics.checkNotNullParameter(var1, "msg");
            super.handleMessage(var1);
            BuildersKt.launch$default((CoroutineScope)this.this$0, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.this$0, (Continuation)null) {
               private Object L$0;
               int label;
               final TimingHelper this$0;

               {
                  this.this$0 = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  Function2 var3 = new <anonymous constructor>(this.this$0, var2);
                  var3.L$0 = var1;
                  return (Continuation)var3;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     CoroutineScope var2 = (CoroutineScope)this.L$0;
                     this.this$0.getObserver().dispatch(var2);
                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }), 3, (Object)null);
         }
      });
   }

   private final void startTime() {
      this.job = BuildersKt.launch$default((CoroutineScope)this, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         long J$0;
         long J$1;
         int label;
         final TimingHelper this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.this$0, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            long var3;
            long var5;
            long var7;
            Continuation var13;
            <undefinedtype> var14;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var5 = this.J$1;
               var3 = this.J$0;
               ResultKt.throwOnFailure(var1);
               var14 = this;
            } else {
               ResultKt.throwOnFailure(var1);
               var5 = 1000L;
               var3 = 1L;
               var7 = var5;
               if (!this.this$0.timing.get()) {
                  return Unit.INSTANCE;
               }

               var13 = (Continuation)this;
               this.J$0 = var3;
               this.J$1 = var5;
               this.label = 1;
               var5 = var5;
               var14 = this;
               if (DelayKt.delay(var7, var13) == var12) {
                  return var12;
               }
            }

            do {
               long var9 = var3 + 1000L;
               var7 = var5;
               var3 = var9;
               <undefinedtype> var11 = var14;
               if (var14.this$0.getIntervalTime() < var9) {
                  var3 = System.currentTimeMillis();
                  var14.this$0.mHandler.sendEmptyMessage(1);
                  var5 = (long)1000 - (System.currentTimeMillis() - var3);
                  var3 = 1L;
                  var11 = var14;
                  var7 = var5;
               }

               if (!var11.this$0.timing.get()) {
                  return Unit.INSTANCE;
               }

               var13 = (Continuation)var11;
               var11.J$0 = var3;
               var11.J$1 = var7;
               var11.label = 1;
               var5 = var7;
               var14 = var11;
            } while(DelayKt.delay(var7, var13) != var12);

            return var12;
         }
      }), 2, (Object)null);
   }

   public CoroutineContext getCoroutineContext() {
      return Dispatchers.getIO().plus((CoroutineContext)JobKt.Job$default((Job)null, 1, (Object)null));
   }

   public final long getIntervalTime() {
      return this.intervalTime;
   }

   public final TimingObserver getObserver() {
      return this.observer;
   }

   public final boolean isDoing() {
      return this.timing.get();
   }

   public final void pause() {
      Job var1 = this.job;
      if (var1 != null) {
         Job.DefaultImpls.cancel$default(var1, (CancellationException)null, 1, (Object)null);
      }

      this.timing.set(false);
   }

   public final void setIntervalTime(long var1) {
      this.intervalTime = var1;
   }

   public final void start() {
      this.timing.set(true);
      this.startTime();
   }
}
