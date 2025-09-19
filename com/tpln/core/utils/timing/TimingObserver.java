package com.tpln.core.utils.timing;

import com.tpln.core.utils.L;
import java.util.Iterator;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;

@Metadata(
   d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\t\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\t0\fJ\u000e\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\u000fJ\b\u0010\u0010\u001a\u00020\u0011H\u0002J\u000e\u0010\u0012\u001a\u00020\u00132\u0006\u0010\n\u001a\u00020\u0005J\u0010\u0010\u0014\u001a\u00020\t2\b\u0010\n\u001a\u0004\u0018\u00010\u0005J\u0010\u0010\u0015\u001a\u00020\t2\b\b\u0002\u0010\u0016\u001a\u00020\u0017R\u001c\u0010\u0003\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0018"},
   d2 = {"Lcom/tpln/core/utils/timing/TimingObserver;", "", "()V", "listener", "Ljava/util/concurrent/ConcurrentHashMap;", "", "timingHelper", "Lcom/tpln/core/utils/timing/TimingHelper;", "addObserver", "", "name", "observer", "Lkotlin/Function0;", "dispatch", "scope", "Lkotlinx/coroutines/CoroutineScope;", "getSize", "", "isRunning", "", "removeObserver", "spaceTime", "time", "", "core_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class TimingObserver {
   private ConcurrentHashMap<String, Object> listener = new ConcurrentHashMap();
   private final TimingHelper timingHelper = new TimingHelper(this);

   private final int getSize() {
      return this.listener.size();
   }

   // $FF: synthetic method
   public static void spaceTime$default(TimingObserver var0, long var1, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 1000L;
      }

      var0.spaceTime(var1);
   }

   public final void addObserver(String var1, Function0<Unit> var2) {
      Intrinsics.checkNotNullParameter(var1, "name");
      Intrinsics.checkNotNullParameter(var2, "observer");
      if (!this.timingHelper.isDoing()) {
         this.timingHelper.start();
      }

      if (this.listener.containsKey(var1)) {
         L.e("TimingObserver addObserver repeat");
      } else {
         ((Map)this.listener).put(var1, var2);
      }

   }

   public final void dispatch(CoroutineScope var1) {
      Intrinsics.checkNotNullParameter(var1, "scope");
      Iterator var3 = ((Map)this.listener).entrySet().iterator();

      while(var3.hasNext()) {
         Map.Entry var2 = (Map.Entry)var3.next();
         if (var2.getValue() != null && TypeIntrinsics.isFunctionOfArity(var2.getValue(), 0)) {
            BuildersKt.launch$default(var1, (CoroutineContext)Dispatchers.getIO(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, (Continuation)null) {
               final Map.Entry<String, Object> $it;
               int label;

               {
                  this.$it = var1;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  return (Continuation)(new <anonymous constructor>(this.$it, var2));
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  if (this.label == 0) {
                     ResultKt.throwOnFailure(var1);
                     var1 = this.$it.getValue();
                     Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.Function0<*>");
                     ((Function0)TypeIntrinsics.beforeCheckcastToFunctionOfArity(var1, 0)).invoke();
                     return Unit.INSTANCE;
                  } else {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }
               }
            }), 2, (Object)null);
         }
      }

   }

   public final boolean isRunning(String var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      boolean var2;
      if (this.timingHelper.isDoing() && this.listener.containsKey(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public final void removeObserver(String var1) {
      if (((Map)this.listener).containsKey(var1)) {
         TypeIntrinsics.asMutableMap((Map)this.listener).remove(var1);
      }

      if (this.getSize() == 0) {
         this.timingHelper.pause();
      }

   }

   public final void spaceTime(long var1) {
      this.timingHelper.setIntervalTime(var1);
   }
}
