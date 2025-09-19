package kotlinx.coroutines.flow;

import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0016J\b\u0010\t\u001a\u00020\nH\u0016¨\u0006\u000b"},
   d2 = {"Lkotlinx/coroutines/flow/StartedLazily;", "Lkotlinx/coroutines/flow/SharingStarted;", "()V", "command", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/SharingCommand;", "subscriptionCount", "Lkotlinx/coroutines/flow/StateFlow;", "", "toString", "", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class StartedLazily implements SharingStarted {
   public StartedLazily() {
   }

   public Flow<SharingCommand> command(StateFlow<Integer> var1) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super SharingCommand>, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final StateFlow<Integer> $subscriptionCount;
         private Object L$0;
         int label;

         {
            this.$subscriptionCount = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$subscriptionCount, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super SharingCommand> var1, Continuation<? super Unit> var2) {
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
               FlowCollector var4 = (FlowCollector)this.L$0;
               Ref.BooleanRef var5 = new Ref.BooleanRef();
               StateFlow var7 = this.$subscriptionCount;
               var4 = (FlowCollector)(new FlowCollector(var5, var4) {
                  final FlowCollector<SharingCommand> $$this$flow;
                  final Ref.BooleanRef $started;

                  {
                     this.$started = var1;
                     this.$$this$flow = var2;
                  }

                  public final Object emit(int var1, Continuation<? super Unit> var2) {
                     // $FF: Couldn't be decompiled
                  }
               });
               Continuation var6 = (Continuation)this;
               this.label = 1;
               if (var7.collect(var4, var6) == var3) {
                  return var3;
               }
            }

            throw new KotlinNothingValueException();
         }
      }));
   }

   public String toString() {
      return "SharingStarted.Lazily";
   }
}
