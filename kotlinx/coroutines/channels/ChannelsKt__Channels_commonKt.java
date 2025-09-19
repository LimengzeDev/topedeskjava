package kotlinx.coroutines.channels;

import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.ReplaceWith;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlinx.coroutines.ExceptionsKt;
import kotlinx.coroutines.selects.SelectClause1;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000>\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\u001a\u001a\u0010\u0002\u001a\u00020\u0003*\u0006\u0012\u0002\b\u00030\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0006H\u0001\u001aC\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u0002H\t0\n2\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u0004\u0012\u0004\u0012\u0002H\b0\f¢\u0006\u0002\b\rH\u0087\b¢\u0006\u0002\u0010\u000e\u001aP\u0010\u0007\u001a\u0002H\b\"\u0004\b\u0000\u0010\t\"\u0004\b\u0001\u0010\b*\b\u0012\u0004\u0012\u0002H\t0\u00042\u001d\u0010\u000b\u001a\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\t0\u0004\u0012\u0004\u0012\u0002H\b0\f¢\u0006\u0002\b\rH\u0086\b\u0082\u0002\n\n\b\b\u0001\u0012\u0002\u0010\u0001 \u0001¢\u0006\u0002\u0010\u000f\u001a5\u0010\u0010\u001a\u00020\u0003\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u0002H\t0\n2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u00030\fH\u0087Hø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001a5\u0010\u0010\u001a\u00020\u0003\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u0002H\t0\u00042\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u0002H\t\u0012\u0004\u0012\u00020\u00030\fH\u0086Hø\u0001\u0000¢\u0006\u0002\u0010\u0013\u001a$\u0010\u0014\u001a\n\u0012\u0006\u0012\u0004\u0018\u0001H\t0\u0015\"\b\b\u0000\u0010\t*\u00020\u0016*\b\u0012\u0004\u0012\u0002H\t0\u0004H\u0007\u001a'\u0010\u0017\u001a\u0004\u0018\u0001H\t\"\b\b\u0000\u0010\t*\u00020\u0016*\b\u0012\u0004\u0012\u0002H\t0\u0004H\u0087@ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a'\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\t0\u001a\"\u0004\b\u0000\u0010\t*\b\u0012\u0004\u0012\u0002H\t0\u0004H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0018\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0080T¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"},
   d2 = {"DEFAULT_CLOSE_MESSAGE", "", "cancelConsumed", "", "Lkotlinx/coroutines/channels/ReceiveChannel;", "cause", "", "consume", "R", "E", "Lkotlinx/coroutines/channels/BroadcastChannel;", "block", "Lkotlin/Function1;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "consumeEach", "action", "(Lkotlinx/coroutines/channels/BroadcastChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/jvm/functions/Function1;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onReceiveOrNull", "Lkotlinx/coroutines/selects/SelectClause1;", "", "receiveOrNull", "(Lkotlinx/coroutines/channels/ReceiveChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "toList", "", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/channels/ChannelsKt"
)
final class ChannelsKt__Channels_commonKt {
   public static final void cancelConsumed(ReceiveChannel<?> var0, Throwable var1) {
      CancellationException var2 = null;
      CancellationException var3 = null;
      if (var1 != null) {
         if (var1 instanceof CancellationException) {
            var3 = (CancellationException)var1;
         }

         var2 = var3;
         if (var3 == null) {
            var2 = ExceptionsKt.CancellationException("Channel was consumed, consumer had failed", var1);
         }
      }

      var0.cancel(var2);
   }

   public static final <E, R> R consume(BroadcastChannel<E> var0, Function1<? super ReceiveChannel<? extends E>, ? extends R> var1) {
      ReceiveChannel var4 = var0.openSubscription();

      Object var5;
      try {
         var5 = var1.invoke(var4);
      } finally {
         InlineMarker.finallyStart(1);
         ReceiveChannel.DefaultImpls.cancel$default(var4, (CancellationException)null, 1, (Object)null);
         InlineMarker.finallyEnd(1);
      }

      return var5;
   }

   public static final <E, R> R consume(ReceiveChannel<? extends E> var0, Function1<? super ReceiveChannel<? extends E>, ? extends R> var1) {
      Object var10;
      try {
         var10 = var1.invoke(var0);
      } catch (Throwable var8) {
         Throwable var9 = var8;

         try {
            throw var9;
         } finally {
            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(var0, var8);
            InlineMarker.finallyEnd(1);
         }
      }

      InlineMarker.finallyStart(1);
      ChannelsKt.cancelConsumed(var0, (Throwable)null);
      InlineMarker.finallyEnd(1);
      return var10;
   }

   public static final <E> Object consumeEach(BroadcastChannel<E> param0, Function1<? super E, Unit> param1, Continuation<? super Unit> param2) {
      // $FF: Couldn't be decompiled
   }

   public static final <E> Object consumeEach(ReceiveChannel<? extends E> var0, Function1<? super E, Unit> var1, Continuation<? super Unit> var2) {
      Object var166;
      label1570: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var166 = var4;
               break label1570;
            }
         }

         var166 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return ChannelsKt__Channels_commonKt.consumeEach((ReceiveChannel)null, (Function1)null, (Continuation)this);
            }
         };
      }

      label1565: {
         Throwable var10000;
         label1573: {
            boolean var10001;
            ReceiveChannel var165;
            label1563: {
               Object var169 = ((<undefinedtype>)var166).result;
               Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var166).label;
               Object var5;
               ChannelIterator var6;
               Function1 var167;
               Function1 var170;
               if (var3 != 0) {
                  if (var3 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var6 = (ChannelIterator)((<undefinedtype>)var166).L$2;
                  var165 = (ReceiveChannel)((<undefinedtype>)var166).L$1;
                  Function1 var7 = (Function1)((<undefinedtype>)var166).L$0;
                  var0 = var165;

                  try {
                     ResultKt.throwOnFailure(var169);
                  } catch (Throwable var161) {
                     var10000 = var161;
                     var10001 = false;
                     break label1573;
                  }

                  var5 = var166;
                  var167 = var7;
                  var0 = var165;

                  try {
                     if (!(Boolean)var169) {
                        break label1563;
                     }
                  } catch (Throwable var162) {
                     var10000 = var162;
                     var10001 = false;
                     break label1573;
                  }

                  var0 = var165;

                  try {
                     var167.invoke(var6.next());
                  } catch (Throwable var160) {
                     var10000 = var160;
                     var10001 = false;
                     break label1573;
                  }

                  var170 = var7;
               } else {
                  ResultKt.throwOnFailure(var169);

                  try {
                     var6 = var0.iterator();
                  } finally {
                     break label1565;
                  }

               }

               while(true) {
                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).L$0 = var170;
                  } catch (Throwable var159) {
                     var10000 = var159;
                     var10001 = false;
                     break label1573;
                  }

                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).L$1 = var165;
                  } catch (Throwable var158) {
                     var10000 = var158;
                     var10001 = false;
                     break label1573;
                  }

                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).L$2 = var6;
                  } catch (Throwable var157) {
                     var10000 = var157;
                     var10001 = false;
                     break label1573;
                  }

                  var0 = var165;

                  try {
                     ((<undefinedtype>)var5).label = 1;
                  } catch (Throwable var156) {
                     var10000 = var156;
                     var10001 = false;
                     break label1573;
                  }

                  var0 = var165;

                  Object var171;
                  try {
                     var171 = var6.hasNext((Continuation)var5);
                  } catch (Throwable var155) {
                     var10000 = var155;
                     var10001 = false;
                     break label1573;
                  }

                  if (var171 == var8) {
                     return var8;
                  }

                  var167 = var170;
                  var169 = var171;
                  var0 = var165;

                  try {
                     if (!(Boolean)var169) {
                        break;
                     }
                  } catch (Throwable var163) {
                     var10000 = var163;
                     var10001 = false;
                     break label1573;
                  }

                  var0 = var165;

                  try {
                     var167.invoke(var6.next());
                  } catch (Throwable var164) {
                     var10000 = var164;
                     var10001 = false;
                     break label1573;
                  }

                  var170 = var167;
               }
            }

            var0 = var165;

            try {
               Unit var168 = Unit.INSTANCE;
            } catch (Throwable var153) {
               var10000 = var153;
               var10001 = false;
               break label1573;
            }

            InlineMarker.finallyStart(1);
            ChannelsKt.cancelConsumed(var165, (Throwable)null);
            InlineMarker.finallyEnd(1);
            return Unit.INSTANCE;
         }

         var1 = var10000;
      }

      try {
         throw var1;
      } finally {
         InlineMarker.finallyStart(1);
         ChannelsKt.cancelConsumed(var0, (Throwable)var1);
         InlineMarker.finallyEnd(1);
      }
   }

   private static final <E> Object consumeEach$$forInline(BroadcastChannel<E> var0, Function1<? super E, Unit> var1, Continuation<? super Unit> var2) {
      ReceiveChannel var16 = var0.openSubscription();

      label133: {
         Throwable var10000;
         label132: {
            boolean var10001;
            ChannelIterator var19;
            try {
               var19 = var16.iterator();
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label132;
            }

            while(true) {
               try {
                  InlineMarker.mark(3);
                  InlineMarker.mark(0);
                  Object var3 = var19.hasNext((Continuation)null);
                  InlineMarker.mark(1);
                  if ((Boolean)var3) {
                     var1.invoke(var19.next());
                     continue;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  var10001 = false;
                  break;
               }

               try {
                  Unit var18 = Unit.INSTANCE;
                  break label133;
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break;
               }
            }
         }

         Throwable var17 = var10000;
         InlineMarker.finallyStart(1);
         ReceiveChannel.DefaultImpls.cancel$default(var16, (CancellationException)null, 1, (Object)null);
         InlineMarker.finallyEnd(1);
         throw var17;
      }

      InlineMarker.finallyStart(1);
      ReceiveChannel.DefaultImpls.cancel$default(var16, (CancellationException)null, 1, (Object)null);
      InlineMarker.finallyEnd(1);
      return Unit.INSTANCE;
   }

   private static final <E> Object consumeEach$$forInline(ReceiveChannel<? extends E> param0, Function1<? super E, Unit> param1, Continuation<? super Unit> param2) {
      // $FF: Couldn't be decompiled
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'onReceiveCatching'"
   )
   public static final <E> SelectClause1<E> onReceiveOrNull(ReceiveChannel<? extends E> var0) {
      return var0.getOnReceiveOrNull();
   }

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'receiveCatching'",
      replaceWith = @ReplaceWith(
   expression = "receiveCatching().getOrNull()",
   imports = {}
)
   )
   public static final <E> Object receiveOrNull(ReceiveChannel<? extends E> var0, Continuation<? super E> var1) {
      return var0.receiveOrNull(var1);
   }

   public static final <E> Object toList(ReceiveChannel<? extends E> param0, Continuation<? super List<? extends E>> param1) {
      // $FF: Couldn't be decompiled
   }
}
