package kotlinx.coroutines.flow;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.channels.BroadcastChannel;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ChannelsKt;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.internal.ChannelFlowKt;

// $FF: synthetic class
@Metadata(
   d1 = {"\u00000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001e\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003H\u0007\u001a\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0005\u001a/\u0010\u0006\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\n\u001a9\u0010\u000b\u001a\u00020\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\b2\f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00052\u0006\u0010\f\u001a\u00020\rH\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001a&\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0011\u001a\u00020\u0012H\u0007\u001a\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0014"},
   d2 = {"asFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "Lkotlinx/coroutines/channels/BroadcastChannel;", "consumeAsFlow", "Lkotlinx/coroutines/channels/ReceiveChannel;", "emitAll", "", "Lkotlinx/coroutines/flow/FlowCollector;", "channel", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "emitAllImpl", "consume", "", "emitAllImpl$FlowKt__ChannelsKt", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlinx/coroutines/channels/ReceiveChannel;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "produceIn", "scope", "Lkotlinx/coroutines/CoroutineScope;", "receiveAsFlow", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__ChannelsKt {
   @Deprecated(
      level = DeprecationLevel.WARNING,
      message = "'BroadcastChannel' is obsolete and all corresponding operators are deprecated in the favour of StateFlow and SharedFlow"
   )
   public static final <T> Flow<T> asFlow(BroadcastChannel<T> var0) {
      return (Flow)(new Flow<T>(var0) {
         final BroadcastChannel $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var3 = FlowKt.emitAll(var1, this.$this_asFlow$inlined.openSubscription(), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T> Flow<T> consumeAsFlow(ReceiveChannel<? extends T> var0) {
      return (Flow)(new ChannelAsFlow(var0, true, (CoroutineContext)null, 0, (BufferOverflow)null, 28, (DefaultConstructorMarker)null));
   }

   public static final <T> Object emitAll(FlowCollector<? super T> var0, ReceiveChannel<? extends T> var1, Continuation<? super Unit> var2) {
      Object var3 = emitAllImpl$FlowKt__ChannelsKt(var0, var1, true, var2);
      return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
   }

   private static final <T> Object emitAllImpl$FlowKt__ChannelsKt(FlowCollector<? super T> var0, ReceiveChannel<? extends T> var1, boolean var2, Continuation<? super Unit> var3) {
      Object var252;
      label2669: {
         if (var3 instanceof <undefinedtype>) {
            <undefinedtype> var6 = (<undefinedtype>)var3;
            if ((var6.label & Integer.MIN_VALUE) != 0) {
               var6.label += Integer.MIN_VALUE;
               var252 = var6;
               break label2669;
            }
         }

         var252 = new ContinuationImpl(var3) {
            Object L$0;
            Object L$1;
            boolean Z$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt__ChannelsKt.emitAllImpl$FlowKt__ChannelsKt((FlowCollector)null, (ReceiveChannel)null, false, (Continuation)this);
            }
         };
      }

      Throwable var10000;
      ReceiveChannel var250;
      Throwable var254;
      label2672: {
         Object var8 = ((<undefinedtype>)var252).result;
         Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var4 = ((<undefinedtype>)var252).label;
         Object var256;
         boolean var5;
         Object var7;
         boolean var10001;
         Object var251;
         FlowCollector var253;
         FlowCollector var255;
         if (var4 != 0) {
            if (var4 != 1) {
               if (var4 != 2) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var5 = ((<undefinedtype>)var252).Z$0;
               var1 = (ReceiveChannel)((<undefinedtype>)var252).L$1;
               var255 = (FlowCollector)((<undefinedtype>)var252).L$0;
               var2 = var5;
               var250 = var1;

               try {
                  ResultKt.throwOnFailure(var8);
               } catch (Throwable var244) {
                  var10000 = var244;
                  var10001 = false;
                  break label2672;
               }

               var251 = var252;
               var2 = var5;

               try {
                  ((<undefinedtype>)var251).L$0 = var255;
                  ((<undefinedtype>)var251).L$1 = var1;
                  ((<undefinedtype>)var251).Z$0 = var2;
                  ((<undefinedtype>)var251).label = 1;
                  var7 = var1.receiveCatching-JP2dKIU((Continuation)var251);
               } finally {
                  ;
               }

               if (var7 == var9) {
                  return var9;
               }

               var253 = var255;
               var5 = var5;
               var256 = var251;
            } else {
               var5 = ((<undefinedtype>)var252).Z$0;
               var1 = (ReceiveChannel)((<undefinedtype>)var252).L$1;
               FlowCollector var257 = (FlowCollector)((<undefinedtype>)var252).L$0;
               var2 = var5;
               var250 = var1;

               try {
                  ResultKt.throwOnFailure(var8);
               } catch (Throwable var246) {
                  var10000 = var246;
                  var10001 = false;
                  break label2672;
               }

               var2 = var5;
               var250 = var1;

               try {
                  var8 = ((ChannelResult)var8).unbox-impl();
               } catch (Throwable var245) {
                  var10000 = var245;
                  var10001 = false;
                  break label2672;
               }

               var256 = var252;
               var253 = var257;
               var7 = var8;
            }
         } else {
            ResultKt.throwOnFailure(var8);
            FlowKt.ensureActive(var0);
            var255 = var0;
            var251 = var252;

            try {
               ((<undefinedtype>)var251).L$0 = var255;
               ((<undefinedtype>)var251).L$1 = var1;
               ((<undefinedtype>)var251).Z$0 = var2;
               ((<undefinedtype>)var251).label = 1;
               var7 = var1.receiveCatching-JP2dKIU((Continuation)var251);
            } catch (Throwable var248) {
               ;
            }

            if (var7 == var9) {
               return var9;
            }

            var253 = var255;
            var5 = var2;
            var256 = var251;
         }

         while(true) {
            var2 = var5;
            var250 = var1;

            try {
               if (ChannelResult.isClosed-impl(var7)) {
                  break;
               }
            } catch (Throwable var247) {
               var10000 = var247;
               var10001 = false;
               break label2672;
            }

            var2 = var5;
            var250 = var1;

            try {
               var7 = ChannelResult.getOrThrow-impl(var7);
            } catch (Throwable var243) {
               var10000 = var243;
               var10001 = false;
               break label2672;
            }

            var2 = var5;
            var250 = var1;

            try {
               ((<undefinedtype>)var256).L$0 = var253;
            } catch (Throwable var242) {
               var10000 = var242;
               var10001 = false;
               break label2672;
            }

            var2 = var5;
            var250 = var1;

            try {
               ((<undefinedtype>)var256).L$1 = var1;
            } catch (Throwable var241) {
               var10000 = var241;
               var10001 = false;
               break label2672;
            }

            var2 = var5;
            var250 = var1;

            try {
               ((<undefinedtype>)var256).Z$0 = var5;
            } catch (Throwable var240) {
               var10000 = var240;
               var10001 = false;
               break label2672;
            }

            var2 = var5;
            var250 = var1;

            try {
               ((<undefinedtype>)var256).label = 2;
            } catch (Throwable var239) {
               var10000 = var239;
               var10001 = false;
               break label2672;
            }

            var2 = var5;
            var250 = var1;

            try {
               var7 = var253.emit(var7, (Continuation)var256);
            } catch (Throwable var238) {
               var10000 = var238;
               var10001 = false;
               break label2672;
            }

            var251 = var256;
            var255 = var253;
            if (var7 == var9) {
               return var9;
            }

            var2 = var5;

            try {
               ((<undefinedtype>)var251).L$0 = var255;
               ((<undefinedtype>)var251).L$1 = var1;
               ((<undefinedtype>)var251).Z$0 = var2;
               ((<undefinedtype>)var251).label = 1;
               var7 = var1.receiveCatching-JP2dKIU((Continuation)var251);
            } catch (Throwable var249) {
               ;
            }

            if (var7 == var9) {
               return var9;
            }

            var253 = var253;
            var5 = var5;
            var256 = var251;
         }

         var2 = var5;
         var250 = var1;

         try {
            var254 = ChannelResult.exceptionOrNull-impl(var7);
         } catch (Throwable var237) {
            var10000 = var237;
            var10001 = false;
            break label2672;
         }

         if (var254 == null) {
            if (var5) {
               ChannelsKt.cancelConsumed(var1, (Throwable)null);
            }

            return Unit.INSTANCE;
         }

         var2 = var5;
         var250 = var1;

         label2582:
         try {
            throw var254;
         } catch (Throwable var236) {
            var10000 = var236;
            var10001 = false;
            break label2582;
         }
      }

      var254 = var10000;

      try {
         throw var254;
      } finally {
         if (var2) {
            ChannelsKt.cancelConsumed(var250, var254);
         }

      }
   }

   public static final <T> ReceiveChannel<T> produceIn(Flow<? extends T> var0, CoroutineScope var1) {
      return ChannelFlowKt.asChannelFlow(var0).produceImpl(var1);
   }

   public static final <T> Flow<T> receiveAsFlow(ReceiveChannel<? extends T> var0) {
      return (Flow)(new ChannelAsFlow(var0, false, (CoroutineContext)null, 0, (BufferOverflow)null, 28, (DefaultConstructorMarker)null));
   }
}
