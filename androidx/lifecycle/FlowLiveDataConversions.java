package androidx.lifecycle;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(
   bv = {1, 0, 3},
   d1 = {"\u0000\"\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a0\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0007\u001a2\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\nH\u0007¨\u0006\u000b"},
   d2 = {"asFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "Landroidx/lifecycle/LiveData;", "asLiveData", "context", "Lkotlin/coroutines/CoroutineContext;", "timeout", "Ljava/time/Duration;", "timeoutInMs", "", "lifecycle-livedata-ktx_release"},
   k = 2,
   mv = {1, 1, 15}
)
public final class FlowLiveDataConversions {
   public static final <T> Flow<T> asFlow(LiveData<T> var0) {
      Intrinsics.checkParameterIsNotNull(var0, "$this$asFlow");
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
         final LiveData $this_asFlow;
         Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         Object L$4;
         int label;
         private FlowCollector p$;

         {
            this.$this_asFlow = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkParameterIsNotNull(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.$this_asFlow, var2);
            var3.p$ = (FlowCollector)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object param1) {
            // $FF: Couldn't be decompiled
         }
      }));
   }

   public static final <T> LiveData<T> asLiveData(Flow<? extends T> var0) {
      return asLiveData$default(var0, (CoroutineContext)null, 0L, 3, (Object)null);
   }

   public static final <T> LiveData<T> asLiveData(Flow<? extends T> var0, CoroutineContext var1) {
      return asLiveData$default(var0, var1, 0L, 2, (Object)null);
   }

   public static final <T> LiveData<T> asLiveData(Flow<? extends T> var0, CoroutineContext var1, long var2) {
      Intrinsics.checkParameterIsNotNull(var0, "$this$asLiveData");
      Intrinsics.checkParameterIsNotNull(var1, "context");
      return CoroutineLiveDataKt.liveData(var1, var2, (Function2)(new Function2<LiveDataScope<T>, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
         final Flow $this_asLiveData;
         Object L$0;
         Object L$1;
         int label;
         private LiveDataScope p$;

         {
            this.$this_asLiveData = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Intrinsics.checkParameterIsNotNull(var2, "completion");
            Function2 var3 = new <anonymous constructor>(this.$this_asLiveData, var2);
            var3.p$ = (LiveDataScope)var1;
            return var3;
         }

         public final Object invoke(Object var1, Object var2) {
            return ((<undefinedtype>)this.create(var1, (Continuation)var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               Flow var7 = (Flow)this.L$1;
               LiveDataScope var8 = (LiveDataScope)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               LiveDataScope var5 = this.p$;
               Flow var4 = this.$this_asLiveData;
               FlowCollector var6 = (FlowCollector)(new FlowCollector<T>(var5) {
                  final LiveDataScope $this_liveData$inlined;

                  public {
                     this.$this_liveData$inlined = var1;
                  }

                  public Object emit(Object var1, Continuation var2) {
                     Object var8;
                     label23: {
                        if (var2 instanceof <undefinedtype>) {
                           <undefinedtype> var4 = (<undefinedtype>)var2;
                           if ((var4.label & Integer.MIN_VALUE) != 0) {
                              var4.label += Integer.MIN_VALUE;
                              var8 = var4;
                              break label23;
                           }
                        }

                        var8 = new ContinuationImpl(this, var2) {
                           Object L$0;
                           Object L$1;
                           Object L$2;
                           Object L$3;
                           int label;
                           Object result;
                           final <undefinedtype> this$0;

                           public {
                              this.this$0 = var1;
                           }

                           public final Object invokeSuspend(Object var1) {
                              this.result = var1;
                              this.label |= Integer.MIN_VALUE;
                              return this.this$0.emit((Object)null, this);
                           }
                        };
                     }

                     Object var10 = ((<undefinedtype>)var8).result;
                     Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var3 = ((<undefinedtype>)var8).label;
                     if (var3 != 0) {
                        if (var3 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var1 = ((<undefinedtype>)var8).L$3;
                        Continuation var7 = (Continuation)((<undefinedtype>)var8).L$2;
                        var1 = ((<undefinedtype>)var8).L$1;
                        <undefinedtype> var9 = (<undefinedtype>)((<undefinedtype>)var8).L$0;
                        ResultKt.throwOnFailure(var10);
                     } else {
                        ResultKt.throwOnFailure(var10);
                        Continuation var6 = (Continuation)var8;
                        LiveDataScope var11 = this.$this_liveData$inlined;
                        ((<undefinedtype>)var8).L$0 = this;
                        ((<undefinedtype>)var8).L$1 = var1;
                        ((<undefinedtype>)var8).L$2 = var6;
                        ((<undefinedtype>)var8).L$3 = var1;
                        ((<undefinedtype>)var8).label = 1;
                        if (var11.emit(var1, (Continuation)var8) == var5) {
                           return var5;
                        }
                     }

                     return Unit.INSTANCE;
                  }
               });
               this.L$0 = var5;
               this.L$1 = var4;
               this.label = 1;
               if (var4.collect(var6, this) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T> LiveData<T> asLiveData(Flow<? extends T> var0, CoroutineContext var1, Duration var2) {
      Intrinsics.checkParameterIsNotNull(var0, "$this$asLiveData");
      Intrinsics.checkParameterIsNotNull(var1, "context");
      Intrinsics.checkParameterIsNotNull(var2, "timeout");
      return asLiveData(var0, var1, var2.toMillis());
   }

   // $FF: synthetic method
   public static LiveData asLiveData$default(Flow var0, CoroutineContext var1, long var2, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
      }

      if ((var4 & 2) != 0) {
         var2 = 5000L;
      }

      return asLiveData(var0, var1, var2);
   }

   // $FF: synthetic method
   public static LiveData asLiveData$default(Flow var0, CoroutineContext var1, Duration var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
      }

      return asLiveData(var0, var1, var2);
   }
}
