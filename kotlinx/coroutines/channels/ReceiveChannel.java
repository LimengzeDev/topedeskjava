package kotlinx.coroutines.channels;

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
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;
import kotlinx.coroutines.selects.SelectClause1;
import kotlinx.coroutines.selects.SelectInstance;

@Metadata(
   d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\bf\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u00012\u00020\u0002J\b\u0010\u0014\u001a\u00020\u0015H\u0017J\u0014\u0010\u0014\u001a\u00020\u00042\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0017H'J\u001a\u0010\u0014\u001a\u00020\u00152\u0010\b\u0002\u0010\u0016\u001a\n\u0018\u00010\u0018j\u0004\u0018\u0001`\u0019H&J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00000\u001bH¦\u0002J\u000f\u0010\u001c\u001a\u0004\u0018\u00018\u0000H\u0017¢\u0006\u0002\u0010\u001dJ\u0011\u0010\u001e\u001a\u00028\u0000H¦@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\"\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH¦@ø\u0001\u0000ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b!\u0010\u001fJ\u0013\u0010\"\u001a\u0004\u0018\u00018\u0000H\u0097@ø\u0001\u0000¢\u0006\u0002\u0010\u001fJ\u001e\u0010#\u001a\b\u0012\u0004\u0012\u00028\u00000\u000fH&ø\u0001\u0000ø\u0001\u0001ø\u0001\u0002¢\u0006\u0004\b$\u0010\u001dR\u001a\u0010\u0003\u001a\u00020\u00048&X§\u0004¢\u0006\f\u0012\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0003\u0010\u0007R\u001a\u0010\b\u001a\u00020\u00048&X§\u0004¢\u0006\f\u0012\u0004\b\t\u0010\u0006\u001a\u0004\b\b\u0010\u0007R\u0018\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u000bX¦\u0004¢\u0006\u0006\u001a\u0004\b\f\u0010\rR!\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000bX¦\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\rR\"\u0010\u0011\u001a\n\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u000b8VX\u0097\u0004¢\u0006\f\u0012\u0004\b\u0012\u0010\u0006\u001a\u0004\b\u0013\u0010\r\u0082\u0002\u000f\n\u0002\b\u0019\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006%"},
   d2 = {"Lkotlinx/coroutines/channels/ReceiveChannel;", "E", "", "isClosedForReceive", "", "isClosedForReceive$annotations", "()V", "()Z", "isEmpty", "isEmpty$annotations", "onReceive", "Lkotlinx/coroutines/selects/SelectClause1;", "getOnReceive", "()Lkotlinx/coroutines/selects/SelectClause1;", "onReceiveCatching", "Lkotlinx/coroutines/channels/ChannelResult;", "getOnReceiveCatching", "onReceiveOrNull", "getOnReceiveOrNull$annotations", "getOnReceiveOrNull", "cancel", "", "cause", "", "Ljava/util/concurrent/CancellationException;", "Lkotlinx/coroutines/CancellationException;", "iterator", "Lkotlinx/coroutines/channels/ChannelIterator;", "poll", "()Ljava/lang/Object;", "receive", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "receiveCatching", "receiveCatching-JP2dKIU", "receiveOrNull", "tryReceive", "tryReceive-PtdJZtk", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public interface ReceiveChannel<E> {
   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
   )
   void cancel();

   void cancel(CancellationException var1);

   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
   )
   boolean cancel(Throwable var1);

   SelectClause1<E> getOnReceive();

   SelectClause1<ChannelResult<E>> getOnReceiveCatching();

   SelectClause1<E> getOnReceiveOrNull();

   boolean isClosedForReceive();

   boolean isEmpty();

   ChannelIterator<E> iterator();

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation",
      replaceWith = @ReplaceWith(
   expression = "tryReceive().getOrNull()",
   imports = {}
)
   )
   E poll();

   Object receive(Continuation<? super E> var1);

   Object receiveCatching_JP2dKIU/* $FF was: receiveCatching-JP2dKIU*/(Continuation<? super ChannelResult<? extends E>> var1);

   @Deprecated(
      level = DeprecationLevel.ERROR,
      message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation",
      replaceWith = @ReplaceWith(
   expression = "receiveCatching().getOrNull()",
   imports = {}
)
   )
   Object receiveOrNull(Continuation<? super E> var1);

   Object tryReceive_PtdJZtk/* $FF was: tryReceive-PtdJZtk*/();

   @Metadata(
      k = 3,
      mv = {1, 6, 0},
      xi = 48
   )
   public static final class DefaultImpls {
      // $FF: synthetic method
      @Deprecated(
         level = DeprecationLevel.HIDDEN,
         message = "Since 1.2.0, binary compatibility with versions <= 1.1.x"
      )
      public static void cancel(ReceiveChannel var0) {
         var0.cancel((CancellationException)null);
      }

      // $FF: synthetic method
      public static void cancel$default(ReceiveChannel var0, CancellationException var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = null;
            }

            var0.cancel(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
         }
      }

      // $FF: synthetic method
      public static boolean cancel$default(ReceiveChannel var0, Throwable var1, int var2, Object var3) {
         if (var3 == null) {
            if ((var2 & 1) != 0) {
               var1 = null;
            }

            return var0.cancel(var1);
         } else {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: cancel");
         }
      }

      public static <E> SelectClause1<E> getOnReceiveOrNull(ReceiveChannel<? extends E> var0) {
         return (SelectClause1)(new SelectClause1<E>(var0) {
            final ReceiveChannel<E> this$0;

            {
               this.this$0 = var1;
            }

            public <R> void registerSelectClause1(SelectInstance<? super R> var1, Function2<? super E, ? super Continuation<? super R>, ? extends Object> var2) {
               this.this$0.getOnReceiveCatching().registerSelectClause1(var1, (Function2)(new Function2<ChannelResult<? extends E>, Continuation<? super R>, Object>(var2, (Continuation)null) {
                  final Function2<E, Continuation<? super R>, Object> $block;
                  Object L$0;
                  int label;

                  {
                     this.$block = var1;
                  }

                  public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                     Function2 var3 = new <anonymous constructor>(this.$block, var2);
                     var3.L$0 = var1;
                     return (Continuation)var3;
                  }

                  public final Object invoke_WpGqRn0/* $FF was: invoke-WpGqRn0*/(Object var1, Continuation<? super R> var2) {
                     return ((<undefinedtype>)this.create(ChannelResult.box-impl(var1), var2)).invokeSuspend(Unit.INSTANCE);
                  }

                  public final Object invokeSuspend(Object var1) {
                     Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var2 = this.label;
                     if (var2 != 0) {
                        if (var2 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var1);
                     } else {
                        ResultKt.throwOnFailure(var1);
                        Object var3 = ((ChannelResult)this.L$0).unbox-impl();
                        Throwable var5 = ChannelResult.exceptionOrNull-impl(var3);
                        if (var5 != null) {
                           throw var5;
                        }

                        Function2 var6 = this.$block;
                        var3 = ChannelResult.getOrNull-impl(var3);
                        this.label = 1;
                        var3 = var6.invoke(var3, this);
                        var1 = var3;
                        if (var3 == var4) {
                           return var4;
                        }
                     }

                     return var1;
                  }
               }));
            }
         });
      }

      // $FF: synthetic method
      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "Deprecated in favor of onReceiveCatching extension",
         replaceWith = @ReplaceWith(
   expression = "onReceiveCatching",
   imports = {}
)
      )
      public static void getOnReceiveOrNull$annotations() {
      }

      // $FF: synthetic method
      public static void isClosedForReceive$annotations() {
      }

      // $FF: synthetic method
      public static void isEmpty$annotations() {
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "Deprecated in the favour of 'tryReceive'. Please note that the provided replacement does not rethrow channel's close cause as 'poll' did, for the precise replacement please refer to the 'poll' documentation",
         replaceWith = @ReplaceWith(
   expression = "tryReceive().getOrNull()",
   imports = {}
)
      )
      public static <E> E poll(ReceiveChannel<? extends E> var0) {
         Object var1 = var0.tryReceive-PtdJZtk();
         if (ChannelResult.isSuccess-impl(var1)) {
            return ChannelResult.getOrThrow-impl(var1);
         } else {
            Throwable var2 = ChannelResult.exceptionOrNull-impl(var1);
            if (var2 == null) {
               return null;
            } else {
               throw StackTraceRecoveryKt.recoverStackTrace(var2);
            }
         }
      }

      @Deprecated(
         level = DeprecationLevel.ERROR,
         message = "Deprecated in favor of 'receiveCatching'. Please note that the provided replacement does not rethrow channel's close cause as 'receiveOrNull' did, for the detailed replacement please refer to the 'receiveOrNull' documentation",
         replaceWith = @ReplaceWith(
   expression = "receiveCatching().getOrNull()",
   imports = {}
)
      )
      public static <E> Object receiveOrNull(ReceiveChannel<? extends E> var0, Continuation<? super E> var1) {
         Object var6;
         label23: {
            if (var1 instanceof <undefinedtype>) {
               <undefinedtype> var3 = (<undefinedtype>)var1;
               if ((var3.label & Integer.MIN_VALUE) != 0) {
                  var3.label += Integer.MIN_VALUE;
                  var6 = var3;
                  break label23;
               }
            }

            var6 = new ContinuationImpl(var1) {
               int label;
               Object result;

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return ReceiveChannel.DefaultImpls.receiveOrNull((ReceiveChannel)null, (Continuation)this);
               }
            };
         }

         Object var4 = ((<undefinedtype>)var6).result;
         Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var6).label;
         Object var5;
         if (var2 != 0) {
            if (var2 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            ResultKt.throwOnFailure(var4);
            var5 = ((ChannelResult)var4).unbox-impl();
         } else {
            ResultKt.throwOnFailure(var4);
            ((<undefinedtype>)var6).label = 1;
            var6 = var0.receiveCatching-JP2dKIU((Continuation)var6);
            var5 = var6;
            if (var6 == var7) {
               return var7;
            }
         }

         return ChannelResult.getOrNull-impl(var5);
      }
   }
}
