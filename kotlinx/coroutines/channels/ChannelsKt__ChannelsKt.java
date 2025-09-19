package kotlinx.coroutines.channels;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000\u0018\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002H\u0007¢\u0006\u0002\u0010\u0005\u001a,\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00010\u0007\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0004\u001a\u0002H\u0002ø\u0001\u0000¢\u0006\u0002\u0010\b\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\t"},
   d2 = {"sendBlocking", "", "E", "Lkotlinx/coroutines/channels/SendChannel;", "element", "(Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;)V", "trySendBlocking", "Lkotlinx/coroutines/channels/ChannelResult;", "(Lkotlinx/coroutines/channels/SendChannel;Ljava/lang/Object;)Ljava/lang/Object;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/channels/ChannelsKt"
)
final class ChannelsKt__ChannelsKt {
   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'trySendBlocking'. Consider handling the result of 'trySendBlocking' explicitly and rethrow exception if necessary",
      replaceWith = @ReplaceWith(
   expression = "trySendBlocking(element)",
   imports = {}
)
   )
   public static final <E> void sendBlocking(SendChannel<? super E> var0, E var1) {
      if (!ChannelResult.isSuccess-impl(var0.trySend-JP2dKIU(var1))) {
         BuildersKt.runBlocking$default((CoroutineContext)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var0, var1, (Continuation)null) {
            final E $element;
            final SendChannel<E> $this_sendBlocking;
            int label;

            {
               this.$this_sendBlocking = var1;
               this.$element = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$this_sendBlocking, this.$element, var2));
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
                  SendChannel var5 = this.$this_sendBlocking;
                  var1 = this.$element;
                  Continuation var4 = (Continuation)this;
                  this.label = 1;
                  if (var5.send(var1, var4) == var3) {
                     return var3;
                  }
               }

               return Unit.INSTANCE;
            }
         }), 1, (Object)null);
      }
   }

   public static final <E> Object trySendBlocking(SendChannel<? super E> var0, E var1) {
      Object var2 = var0.trySend-JP2dKIU(var1);
      if (!(var2 instanceof ChannelResult.Failed)) {
         Unit var3 = (Unit)var2;
         return ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
      } else {
         return ((ChannelResult)BuildersKt.runBlocking$default((CoroutineContext)null, (Function2)(new Function2<CoroutineScope, Continuation<? super ChannelResult<? extends Unit>>, Object>(var0, var1, (Continuation)null) {
            final E $element;
            final SendChannel<E> $this_trySendBlocking;
            private Object L$0;
            int label;

            {
               this.$this_trySendBlocking = var1;
               this.$element = var2;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Function2 var3 = new <anonymous constructor>(this.$this_trySendBlocking, this.$element, var2);
               var3.L$0 = var1;
               return (Continuation)var3;
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super ChannelResult<Unit>> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               label165: {
                  Throwable var10000;
                  Result.Companion var19;
                  label164: {
                     Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     boolean var10001;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        try {
                           ResultKt.throwOnFailure(var1);
                        } catch (Throwable var17) {
                           var10000 = var17;
                           var10001 = false;
                           break label164;
                        }
                     } else {
                        ResultKt.throwOnFailure(var1);
                        CoroutineScope var18 = (CoroutineScope)this.L$0;
                        SendChannel var5 = this.$this_trySendBlocking;
                        Object var4 = this.$element;

                        try {
                           var19 = Result.Companion;
                           this.label = 1;
                           if (var5.send(var4, this) == var3) {
                              return var3;
                           }
                        } catch (Throwable var16) {
                           var10000 = var16;
                           var10001 = false;
                           break label164;
                        }
                     }

                     label156:
                     try {
                        var1 = Result.constructor-impl(Unit.INSTANCE);
                        break label165;
                     } catch (Throwable var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label156;
                     }
                  }

                  Throwable var20 = var10000;
                  var19 = Result.Companion;
                  var1 = Result.constructor-impl(ResultKt.createFailure(var20));
               }

               if (Result.isSuccess-impl(var1)) {
                  var1 = ChannelResult.Companion.success-JP2dKIU(Unit.INSTANCE);
               } else {
                  var1 = ChannelResult.Companion.closed-JP2dKIU(Result.exceptionOrNull-impl(var1));
               }

               return ChannelResult.box-impl(var1);
            }
         }), 1, (Object)null)).unbox-impl();
      }
   }
}
