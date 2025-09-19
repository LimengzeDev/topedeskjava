package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Ref;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000$\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0002\u001a!\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0004\u001aE\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0005\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0006H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\n\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000b"},
   d2 = {"count", "", "T", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__CountKt {
   public static final <T> Object count(Flow<? extends T> var0, Continuation<? super Integer> var1) {
      Object var7;
      label25: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var7 = var3;
               break label25;
            }
         }

         var7 = new ContinuationImpl(var1) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.count((Flow)null, (Continuation)this);
            }
         };
      }

      Object var8 = ((<undefinedtype>)var7).result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var7).label;
      Ref.IntRef var6;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var6 = (Ref.IntRef)((<undefinedtype>)var7).L$0;
         ResultKt.throwOnFailure(var8);
      } else {
         ResultKt.throwOnFailure(var8);
         Ref.IntRef var9 = new Ref.IntRef();
         FlowCollector var5 = (FlowCollector)(new FlowCollector(var9) {
            final Ref.IntRef $i;

            {
               this.$i = var1;
            }

            public final Object emit(T var1, Continuation<? super Unit> var2) {
               Ref.IntRef var4 = this.$i;
               ++var4.element;
               int var3 = this.$i.element;
               return Unit.INSTANCE;
            }
         });
         ((<undefinedtype>)var7).L$0 = var9;
         ((<undefinedtype>)var7).label = 1;
         if (var0.collect(var5, (Continuation)var7) == var4) {
            return var4;
         }

         var6 = var9;
      }

      return Boxing.boxInt(var6.element);
   }

   public static final <T> Object count(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super Integer> var2) {
      Object var8;
      label25: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var8 = var4;
               break label25;
            }
         }

         var8 = new ContinuationImpl(var2) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.count((Flow)null, (Function2)null, (Continuation)this);
            }
         };
      }

      Object var9 = ((<undefinedtype>)var8).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var8).label;
      Ref.IntRef var6;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var6 = (Ref.IntRef)((<undefinedtype>)var8).L$0;
         ResultKt.throwOnFailure(var9);
      } else {
         ResultKt.throwOnFailure(var9);
         Ref.IntRef var10 = new Ref.IntRef();
         FlowCollector var7 = (FlowCollector)(new FlowCollector(var1, var10) {
            final Ref.IntRef $i;
            final Function2<T, Continuation<? super Boolean>, Object> $predicate;

            {
               this.$predicate = var1;
               this.$i = var2;
            }

            public final Object emit(T var1, Continuation<? super Unit> var2) {
               // $FF: Couldn't be decompiled
            }
         });
         ((<undefinedtype>)var8).L$0 = var10;
         ((<undefinedtype>)var8).label = 1;
         if (var0.collect(var7, (Continuation)var8) == var5) {
            return var5;
         }

         var6 = var10;
      }

      return Boxing.boxInt(var6.element);
   }
}
