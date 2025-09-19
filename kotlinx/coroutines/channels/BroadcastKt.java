package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineContextKt;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u009e\u0001\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\t2-\b\u0002\u0010\n\u001a'\u0012\u0015\u0012\u0013\u0018\u00010\f¢\u0006\f\b\r\u0012\b\b\u000e\u0012\u0004\b\b(\u000f\u0012\u0004\u0012\u00020\u0010\u0018\u00010\u000bj\u0004\u0018\u0001`\u00112/\b\u0001\u0010\u0012\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u0015\u0012\u0006\u0012\u0004\u0018\u00010\u00160\u0013¢\u0006\u0002\b\u0017H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a2\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00192\b\b\u0002\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001a"},
   d2 = {"broadcast", "Lkotlinx/coroutines/channels/BroadcastChannel;", "E", "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "start", "Lkotlinx/coroutines/CoroutineStart;", "onCompletion", "Lkotlin/Function1;", "", "Lkotlin/ParameterName;", "name", "cause", "", "Lkotlinx/coroutines/CompletionHandler;", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/CoroutineStart;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/channels/BroadcastChannel;", "Lkotlinx/coroutines/channels/ReceiveChannel;", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class BroadcastKt {
   public static final <E> BroadcastChannel<E> broadcast(CoroutineScope var0, CoroutineContext var1, int var2, CoroutineStart var3, Function1<? super Throwable, Unit> var4, Function2<? super ProducerScope<? super E>, ? super Continuation<? super Unit>, ? extends Object> var5) {
      var1 = CoroutineContextKt.newCoroutineContext(var0, var1);
      BroadcastChannel var6 = BroadcastChannelKt.BroadcastChannel(var2);
      BroadcastCoroutine var7;
      if (var3.isLazy()) {
         var7 = (BroadcastCoroutine)(new LazyBroadcastCoroutine(var1, var6, var5));
      } else {
         var7 = new BroadcastCoroutine(var1, var6, true);
      }

      if (var4 != null) {
         var7.invokeOnCompletion(var4);
      }

      var7.start(var3, var7, var5);
      return (BroadcastChannel)var7;
   }

   public static final <E> BroadcastChannel<E> broadcast(ReceiveChannel<? extends E> var0, int var1, CoroutineStart var2) {
      return broadcast$default(CoroutineScopeKt.plus(CoroutineScopeKt.plus((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getUnconfined()), (CoroutineContext)((CoroutineExceptionHandler)(new CoroutineExceptionHandler(CoroutineExceptionHandler.Key) {
         public void handleException(CoroutineContext var1, Throwable var2) {
         }
      }))), (CoroutineContext)null, var1, var2, (Function1)(new Function1<Throwable, Unit>(var0) {
         final ReceiveChannel<E> $this_broadcast;

         {
            this.$this_broadcast = var1;
         }

         public final void invoke(Throwable var1) {
            ChannelsKt.cancelConsumed(this.$this_broadcast, var1);
         }
      }), (Function2)(new Function2<ProducerScope<? super E>, Continuation<? super Unit>, Object>(var0, (Continuation)null) {
         final ReceiveChannel<E> $this_broadcast;
         private Object L$0;
         Object L$1;
         int label;

         {
            this.$this_broadcast = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_broadcast, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super E> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            ProducerScope var3;
            ChannelIterator var4;
            ChannelIterator var5;
            Object var6;
            <undefinedtype> var8;
            Continuation var9;
            ProducerScope var10;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = (ChannelIterator)this.L$1;
                  var3 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var8 = this;
                  var5 = var4;
               } else {
                  var5 = (ChannelIterator)this.L$1;
                  var10 = (ProducerScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  if (!(Boolean)var1) {
                     return Unit.INSTANCE;
                  }

                  var6 = var5.next();
                  var9 = (Continuation)this;
                  this.L$0 = var10;
                  this.L$1 = var5;
                  this.label = 2;
                  if (var10.send(var6, var9) == var7) {
                     return var7;
                  }

                  var8 = this;
                  var3 = var10;
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var3 = (ProducerScope)this.L$0;
               var4 = this.$this_broadcast.iterator();
               var8 = this;
               var5 = var4;
            }

            while(true) {
               Continuation var13 = (Continuation)var8;
               var8.L$0 = var3;
               var8.L$1 = var5;
               var8.label = 1;
               var6 = var5.hasNext(var13);
               if (var6 == var7) {
                  return var7;
               }

               var10 = var3;
               Object var11 = var6;
               <undefinedtype> var14 = var8;
               var1 = var11;
               <undefinedtype> var12 = var14;
               if (!(Boolean)var1) {
                  return Unit.INSTANCE;
               }

               var6 = var5.next();
               var9 = (Continuation)var12;
               var12.L$0 = var10;
               var12.L$1 = var5;
               var12.label = 2;
               if (var10.send(var6, var9) == var7) {
                  return var7;
               }

               var8 = var12;
               var3 = var10;
            }
         }
      }), 1, (Object)null);
   }

   // $FF: synthetic method
   public static BroadcastChannel broadcast$default(CoroutineScope var0, CoroutineContext var1, int var2, CoroutineStart var3, Function1 var4, Function2 var5, int var6, Object var7) {
      if ((var6 & 1) != 0) {
         var1 = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
      }

      if ((var6 & 2) != 0) {
         var2 = 1;
      }

      if ((var6 & 4) != 0) {
         var3 = CoroutineStart.LAZY;
      }

      if ((var6 & 8) != 0) {
         var4 = null;
      }

      return broadcast(var0, var1, var2, var3, var4, var5);
   }

   // $FF: synthetic method
   public static BroadcastChannel broadcast$default(ReceiveChannel var0, int var1, CoroutineStart var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = 1;
      }

      if ((var3 & 2) != 0) {
         var2 = CoroutineStart.LAZY;
      }

      return broadcast(var0, var1, var2);
   }
}
