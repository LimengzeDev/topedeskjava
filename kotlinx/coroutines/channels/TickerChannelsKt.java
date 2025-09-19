package kotlinx.coroutines.channels;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.AbstractTimeSource;
import kotlinx.coroutines.AbstractTimeSourceKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.EventLoop_commonKt;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u0000*\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a/\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a/\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00032\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00010\u0006H\u0082@ø\u0001\u0000¢\u0006\u0002\u0010\u0007\u001a4\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00010\n2\u0006\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u0007\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u000f"},
   d2 = {"fixedDelayTicker", "", "delayMillis", "", "initialDelayMillis", "channel", "Lkotlinx/coroutines/channels/SendChannel;", "(JJLkotlinx/coroutines/channels/SendChannel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fixedPeriodTicker", "ticker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "context", "Lkotlin/coroutines/CoroutineContext;", "mode", "Lkotlinx/coroutines/channels/TickerMode;", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class TickerChannelsKt {
   private static final Object fixedDelayTicker(long var0, long var2, SendChannel<? super Unit> var4, Continuation<? super Unit> var5) {
      Object var9;
      label33: {
         if (var5 instanceof <undefinedtype>) {
            <undefinedtype> var7 = (<undefinedtype>)var5;
            if ((var7.label & Integer.MIN_VALUE) != 0) {
               var7.label += Integer.MIN_VALUE;
               var9 = var7;
               break label33;
            }
         }

         var9 = new ContinuationImpl(var5) {
            long J$0;
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return TickerChannelsKt.fixedDelayTicker(0L, 0L, (SendChannel)null, (Continuation)this);
            }
         };
      }

      Object var11 = ((<undefinedtype>)var9).result;
      Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var6 = ((<undefinedtype>)var9).label;
      if (var6 != 0) {
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var2 = ((<undefinedtype>)var9).J$0;
               var4 = (SendChannel)((<undefinedtype>)var9).L$0;
               ResultKt.throwOnFailure(var11);
               var11 = var9;
               var0 = var2;
            } else {
               var0 = ((<undefinedtype>)var9).J$0;
               var4 = (SendChannel)((<undefinedtype>)var9).L$0;
               ResultKt.throwOnFailure(var11);
               ((<undefinedtype>)var9).L$0 = var4;
               ((<undefinedtype>)var9).J$0 = var0;
               ((<undefinedtype>)var9).label = 3;
               var11 = var9;
               if (DelayKt.delay(var0, (Continuation)var9) == var8) {
                  return var8;
               }

               var0 = var0;
            }
         } else {
            var0 = ((<undefinedtype>)var9).J$0;
            var4 = (SendChannel)((<undefinedtype>)var9).L$0;
            ResultKt.throwOnFailure(var11);
            var11 = var9;
         }
      } else {
         ResultKt.throwOnFailure(var11);
         ((<undefinedtype>)var9).L$0 = var4;
         ((<undefinedtype>)var9).J$0 = var0;
         ((<undefinedtype>)var9).label = 1;
         var11 = var9;
         if (DelayKt.delay(var2, (Continuation)var9) == var8) {
            return var8;
         }
      }

      while(true) {
         Unit var10 = Unit.INSTANCE;
         ((<undefinedtype>)var11).L$0 = var4;
         ((<undefinedtype>)var11).J$0 = var0;
         ((<undefinedtype>)var11).label = 2;
         if (var4.send(var10, (Continuation)var11) == var8) {
            return var8;
         }

         var9 = var11;
         ((<undefinedtype>)var11).L$0 = var4;
         ((<undefinedtype>)var11).J$0 = var0;
         ((<undefinedtype>)var11).label = 3;
         var11 = var11;
         if (DelayKt.delay(var0, (Continuation)var9) == var8) {
            return var8;
         }

         var0 = var0;
      }
   }

   private static final Object fixedPeriodTicker(long var0, long var2, SendChannel<? super Unit> var4, Continuation<? super Unit> var5) {
      Object var13;
      label62: {
         if (var5 instanceof <undefinedtype>) {
            <undefinedtype> var11 = (<undefinedtype>)var5;
            if ((var11.label & Integer.MIN_VALUE) != 0) {
               var11.label += Integer.MIN_VALUE;
               var13 = var11;
               break label62;
            }
         }

         var13 = new ContinuationImpl(var5) {
            long J$0;
            long J$1;
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return TickerChannelsKt.fixedPeriodTicker(0L, 0L, (SendChannel)null, (Continuation)this);
            }
         };
      }

      Object var14 = ((<undefinedtype>)var13).result;
      Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var6 = ((<undefinedtype>)var13).label;
      long var7;
      long var9;
      AbstractTimeSource var15;
      Long var16;
      if (var6 != 0) {
         if (var6 != 1) {
            if (var6 != 2) {
               if (var6 != 3) {
                  if (var6 != 4) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var2 = ((<undefinedtype>)var13).J$1;
                  var0 = ((<undefinedtype>)var13).J$0;
                  var4 = (SendChannel)((<undefinedtype>)var13).L$0;
                  ResultKt.throwOnFailure(var14);
                  var14 = var13;
               } else {
                  var2 = ((<undefinedtype>)var13).J$1;
                  var0 = ((<undefinedtype>)var13).J$0;
                  var4 = (SendChannel)((<undefinedtype>)var13).L$0;
                  ResultKt.throwOnFailure(var14);
                  var14 = var13;
               }

               var13 = var14;
            } else {
               var2 = ((<undefinedtype>)var13).J$1;
               var0 = ((<undefinedtype>)var13).J$0;
               var4 = (SendChannel)((<undefinedtype>)var13).L$0;
               ResultKt.throwOnFailure(var14);
               var15 = AbstractTimeSourceKt.getTimeSource();
               if (var15 == null) {
                  var16 = null;
               } else {
                  var16 = Boxing.boxLong(var15.nanoTime());
               }

               if (var16 == null) {
                  var7 = System.nanoTime();
               } else {
                  var7 = var16;
               }

               var9 = RangesKt.coerceAtLeast(var0 - var7, 0L);
               if (var9 == 0L) {
                  if (var2 != 0L) {
                     var9 = var2 - (var7 - var0) % var2;
                     var0 = var7 + var9;
                     var7 = EventLoop_commonKt.delayNanosToMillis(var9);
                     ((<undefinedtype>)var13).L$0 = var4;
                     ((<undefinedtype>)var13).J$0 = var0;
                     ((<undefinedtype>)var13).J$1 = var2;
                     ((<undefinedtype>)var13).label = 3;
                     if (DelayKt.delay(var7, (Continuation)var13) == var12) {
                        return var12;
                     }

                     var13 = var13;
                  } else {
                     var7 = EventLoop_commonKt.delayNanosToMillis(var9);
                     ((<undefinedtype>)var13).L$0 = var4;
                     ((<undefinedtype>)var13).J$0 = var0;
                     ((<undefinedtype>)var13).J$1 = var2;
                     ((<undefinedtype>)var13).label = 4;
                     if (DelayKt.delay(var7, (Continuation)var13) == var12) {
                        return var12;
                     }

                     var13 = var13;
                  }
               } else {
                  var7 = EventLoop_commonKt.delayNanosToMillis(var9);
                  ((<undefinedtype>)var13).L$0 = var4;
                  ((<undefinedtype>)var13).J$0 = var0;
                  ((<undefinedtype>)var13).J$1 = var2;
                  ((<undefinedtype>)var13).label = 4;
                  if (DelayKt.delay(var7, (Continuation)var13) == var12) {
                     return var12;
                  }

                  var13 = var13;
               }
            }
         } else {
            var0 = ((<undefinedtype>)var13).J$1;
            var7 = ((<undefinedtype>)var13).J$0;
            var4 = (SendChannel)((<undefinedtype>)var13).L$0;
            ResultKt.throwOnFailure(var14);
            var2 = EventLoop_commonKt.delayToNanos(var7);
         }
      } else {
         ResultKt.throwOnFailure(var14);
         var15 = AbstractTimeSourceKt.getTimeSource();
         if (var15 == null) {
            var16 = null;
         } else {
            var16 = Boxing.boxLong(var15.nanoTime());
         }

         if (var16 == null) {
            var7 = System.nanoTime();
         } else {
            var7 = var16;
         }

         var7 += EventLoop_commonKt.delayToNanos(var2);
         ((<undefinedtype>)var13).L$0 = var4;
         ((<undefinedtype>)var13).J$0 = var0;
         ((<undefinedtype>)var13).J$1 = var7;
         ((<undefinedtype>)var13).label = 1;
         if (DelayKt.delay(var2, (Continuation)var13) == var12) {
            return var12;
         }

         var2 = var7;
         var7 = var0;
         var0 = var2;
         var2 = EventLoop_commonKt.delayToNanos(var7);
      }

      while(true) {
         var0 += var2;
         Unit var17 = Unit.INSTANCE;
         ((<undefinedtype>)var13).L$0 = var4;
         ((<undefinedtype>)var13).J$0 = var0;
         ((<undefinedtype>)var13).J$1 = var2;
         ((<undefinedtype>)var13).label = 2;
         if (var4.send(var17, (Continuation)var13) == var12) {
            return var12;
         }

         var15 = AbstractTimeSourceKt.getTimeSource();
         if (var15 == null) {
            var16 = null;
         } else {
            var16 = Boxing.boxLong(var15.nanoTime());
         }

         if (var16 == null) {
            var7 = System.nanoTime();
         } else {
            var7 = var16;
         }

         var9 = RangesKt.coerceAtLeast(var0 - var7, 0L);
         if (var9 == 0L) {
            if (var2 != 0L) {
               var9 = var2 - (var7 - var0) % var2;
               var0 = var7 + var9;
               var7 = EventLoop_commonKt.delayNanosToMillis(var9);
               ((<undefinedtype>)var13).L$0 = var4;
               ((<undefinedtype>)var13).J$0 = var0;
               ((<undefinedtype>)var13).J$1 = var2;
               ((<undefinedtype>)var13).label = 3;
               if (DelayKt.delay(var7, (Continuation)var13) == var12) {
                  return var12;
               }

               var13 = var13;
            } else {
               var7 = EventLoop_commonKt.delayNanosToMillis(var9);
               ((<undefinedtype>)var13).L$0 = var4;
               ((<undefinedtype>)var13).J$0 = var0;
               ((<undefinedtype>)var13).J$1 = var2;
               ((<undefinedtype>)var13).label = 4;
               if (DelayKt.delay(var7, (Continuation)var13) == var12) {
                  return var12;
               }

               var13 = var13;
            }
         } else {
            var7 = EventLoop_commonKt.delayNanosToMillis(var9);
            ((<undefinedtype>)var13).L$0 = var4;
            ((<undefinedtype>)var13).J$0 = var0;
            ((<undefinedtype>)var13).J$1 = var2;
            ((<undefinedtype>)var13).label = 4;
            if (DelayKt.delay(var7, (Continuation)var13) == var12) {
               return var12;
            }

            var13 = var13;
         }
      }
   }

   public static final ReceiveChannel<Unit> ticker(long var0, long var2, CoroutineContext var4, TickerMode var5) {
      boolean var7 = true;
      boolean var6;
      if (var0 >= 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      StringBuilder var8;
      if (var6) {
         if (var2 >= 0L) {
            var6 = var7;
         } else {
            var6 = false;
         }

         if (var6) {
            return ProduceKt.produce((CoroutineScope)GlobalScope.INSTANCE, Dispatchers.getUnconfined().plus(var4), 0, (Function2)(new Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object>(var5, var0, var2, (Continuation)null) {
               final long $delayMillis;
               final long $initialDelayMillis;
               final TickerMode $mode;
               private Object L$0;
               int label;

               {
                  this.$mode = var1;
                  this.$delayMillis = var2;
                  this.$initialDelayMillis = var4;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  Function2 var3 = new <anonymous constructor>(this.$mode, this.$delayMillis, this.$initialDelayMillis, var2);
                  var3.L$0 = var1;
                  return (Continuation)var3;
               }

               public final Object invoke(ProducerScope<? super Unit> var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  if (var2 != 0) {
                     if (var2 != 1 && var2 != 2) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     ProducerScope var8 = (ProducerScope)this.L$0;
                     TickerMode var9 = this.$mode;
                     var2 = null.WhenMappings.$EnumSwitchMapping$0[var9.ordinal()];
                     long var3;
                     long var5;
                     Continuation var10;
                     SendChannel var11;
                     if (var2 != 1) {
                        if (var2 == 2) {
                           var5 = this.$delayMillis;
                           var3 = this.$initialDelayMillis;
                           var11 = var8.getChannel();
                           var10 = (Continuation)this;
                           this.label = 2;
                           if (TickerChannelsKt.fixedDelayTicker(var5, var3, var11, var10) == var7) {
                              return var7;
                           }
                        }
                     } else {
                        var3 = this.$delayMillis;
                        var5 = this.$initialDelayMillis;
                        var11 = var8.getChannel();
                        var10 = (Continuation)this;
                        this.label = 1;
                        if (TickerChannelsKt.fixedPeriodTicker(var3, var5, var11, var10) == var7) {
                           return var7;
                        }
                     }
                  }

                  return Unit.INSTANCE;
               }

               // $FF: synthetic class
               @Metadata(
                  k = 3,
                  mv = {1, 6, 0},
                  xi = 48
               )
               public final class WhenMappings {
                  public static final int[] $EnumSwitchMapping$0;

                  static {
                     int[] var0 = new int[TickerMode.values().length];
                     var0[TickerMode.FIXED_PERIOD.ordinal()] = 1;
                     var0[TickerMode.FIXED_DELAY.ordinal()] = 2;
                     $EnumSwitchMapping$0 = var0;
                  }
               }
            }));
         } else {
            var8 = new StringBuilder();
            var8.append("Expected non-negative initial delay, but has ");
            var8.append(var2);
            var8.append(" ms");
            throw new IllegalArgumentException(var8.toString().toString());
         }
      } else {
         var8 = new StringBuilder();
         var8.append("Expected non-negative delay, but has ");
         var8.append(var0);
         var8.append(" ms");
         throw new IllegalArgumentException(var8.toString().toString());
      }
   }

   // $FF: synthetic method
   public static ReceiveChannel ticker$default(long var0, long var2, CoroutineContext var4, TickerMode var5, int var6, Object var7) {
      if ((var6 & 2) != 0) {
         var2 = var0;
      }

      if ((var6 & 4) != 0) {
         var4 = (CoroutineContext)EmptyCoroutineContext.INSTANCE;
      }

      if ((var6 & 8) != 0) {
         var5 = TickerMode.FIXED_PERIOD;
      }

      return ticker(var0, var2, var4, var5);
   }
}
