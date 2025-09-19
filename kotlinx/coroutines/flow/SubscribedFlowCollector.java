package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.flow.internal.SafeCollector;

@Metadata(
   d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002BE\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012-\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\nJ\u0019\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00028\u0000H\u0096Aø\u0001\u0000¢\u0006\u0002\u0010\u000eJ\u0011\u0010\u000f\u001a\u00020\u0007H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0010R:\u0010\u0004\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005¢\u0006\u0002\b\tX\u0082\u0004ø\u0001\u0000¢\u0006\u0004\n\u0002\u0010\u000bR\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0011"},
   d2 = {"Lkotlinx/coroutines/flow/SubscribedFlowCollector;", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "action", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/jvm/functions/Function2;)V", "Lkotlin/jvm/functions/Function2;", "emit", "value", "(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onSubscription", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class SubscribedFlowCollector<T> implements FlowCollector<T> {
   private final Function2<FlowCollector<? super T>, Continuation<? super Unit>, Object> action;
   private final FlowCollector<T> collector;

   public SubscribedFlowCollector(FlowCollector<? super T> var1, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var2) {
      this.collector = var1;
      this.action = var2;
   }

   public Object emit(T var1, Continuation<? super Unit> var2) {
      return this.collector.emit(var1, var2);
   }

   public final Object onSubscription(Continuation<? super Unit> var1) {
      Object var50;
      label591: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var50 = var3;
               break label591;
            }
         }

         var50 = new ContinuationImpl(this, var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;
            final SubscribedFlowCollector<T> this$0;

            {
               this.this$0 = var1;
            }

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return this.this$0.onSubscription((Continuation)this);
            }
         };
      }

      Throwable var10000;
      SafeCollector var52;
      label603: {
         Object var7 = ((<undefinedtype>)var50).result;
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var50).label;
         SafeCollector var4;
         boolean var10001;
         SubscribedFlowCollector var53;
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               ResultKt.throwOnFailure(var7);
               return Unit.INSTANCE;
            }

            var4 = (SafeCollector)((<undefinedtype>)var50).L$1;
            SubscribedFlowCollector var5 = (SubscribedFlowCollector)((<undefinedtype>)var50).L$0;
            var52 = var4;

            try {
               ResultKt.throwOnFailure(var7);
            } catch (Throwable var49) {
               var10000 = var49;
               var10001 = false;
               break label603;
            }

            var53 = var5;
         } else {
            ResultKt.throwOnFailure(var7);
            var4 = new SafeCollector(this.collector, ((Continuation)var50).getContext());
            var52 = var4;

            Function2 var54;
            try {
               var54 = this.action;
            } catch (Throwable var48) {
               var10000 = var48;
               var10001 = false;
               break label603;
            }

            var52 = var4;

            try {
               ((<undefinedtype>)var50).L$0 = this;
            } catch (Throwable var47) {
               var10000 = var47;
               var10001 = false;
               break label603;
            }

            var52 = var4;

            try {
               ((<undefinedtype>)var50).L$1 = var4;
            } catch (Throwable var46) {
               var10000 = var46;
               var10001 = false;
               break label603;
            }

            var52 = var4;

            try {
               ((<undefinedtype>)var50).label = 1;
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label603;
            }

            var52 = var4;

            Object var55;
            try {
               var55 = var54.invoke(var4, var50);
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label603;
            }

            if (var55 == var6) {
               return var6;
            }

            var53 = this;
         }

         var4.releaseIntercepted();
         FlowCollector var56 = var53.collector;
         if (!(var56 instanceof SubscribedFlowCollector)) {
            return Unit.INSTANCE;
         }

         var53 = (SubscribedFlowCollector)var56;
         ((<undefinedtype>)var50).L$0 = null;
         ((<undefinedtype>)var50).L$1 = null;
         ((<undefinedtype>)var50).label = 2;
         if (var53.onSubscription((Continuation)var50) == var6) {
            return var6;
         }

         return Unit.INSTANCE;
      }

      Throwable var51 = var10000;
      var52.releaseIntercepted();
      throw var51;
   }
}
