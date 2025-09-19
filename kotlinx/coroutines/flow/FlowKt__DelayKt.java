package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Ref;
import kotlin.time.Duration;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.DelayKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.flow.internal.ChildCancelledException;
import kotlinx.coroutines.flow.internal.FlowCoroutineKt;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;
import kotlinx.coroutines.selects.SelectBuilder;
import kotlinx.coroutines.selects.SelectBuilderImpl;
import kotlinx.coroutines.selects.SelectClause1;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000,\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a2\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0007\u001a:\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00070\u0004H\u0007ø\u0001\u0000¢\u0006\u0002\b\b\u001a&\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u0005H\u0007\u001a3\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0007H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\t\u0010\n\u001a7\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0012\u0010\f\u001a\u000e\u0012\u0004\u0012\u0002H\u0002\u0012\u0004\u0012\u00020\u00050\u0004H\u0002¢\u0006\u0002\b\r\u001a$\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0005H\u0000\u001a&\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0015\u001a\u00020\u0005H\u0007\u001a3\u0010\u0014\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0016\u001a\u00020\u0007H\u0007ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0017\u0010\n\u0082\u0002\u000b\n\u0002\b\u0019\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"},
   d2 = {"debounce", "Lkotlinx/coroutines/flow/Flow;", "T", "timeoutMillis", "Lkotlin/Function1;", "", "timeout", "Lkotlin/time/Duration;", "debounceDuration", "debounce-HG0u8IE", "(Lkotlinx/coroutines/flow/Flow;J)Lkotlinx/coroutines/flow/Flow;", "debounceInternal", "timeoutMillisSelector", "debounceInternal$FlowKt__DelayKt", "fixedPeriodTicker", "Lkotlinx/coroutines/channels/ReceiveChannel;", "", "Lkotlinx/coroutines/CoroutineScope;", "delayMillis", "initialDelayMillis", "sample", "periodMillis", "period", "sample-HG0u8IE", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__DelayKt {
   public static final <T> Flow<T> debounce(Flow<? extends T> var0, long var1) {
      long var5;
      int var4 = (var5 = var1 - 0L) == 0L ? 0 : (var5 < 0L ? -1 : 1);
      boolean var3;
      if (var4 >= 0) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return var4 == 0 ? var0 : debounceInternal$FlowKt__DelayKt(var0, (Function1)(new Function1<T, Long>(var1) {
            final long $timeoutMillis;

            {
               this.$timeoutMillis = var1;
            }

            public final Long invoke(T var1) {
               return this.$timeoutMillis;
            }
         }));
      } else {
         throw new IllegalArgumentException("Debounce timeout should not be negative".toString());
      }
   }

   public static final <T> Flow<T> debounce(Flow<? extends T> var0, Function1<? super T, Long> var1) {
      return debounceInternal$FlowKt__DelayKt(var0, var1);
   }

   public static final <T> Flow<T> debounce_HG0u8IE/* $FF was: debounce-HG0u8IE*/(Flow<? extends T> var0, long var1) {
      return FlowKt.debounce(var0, DelayKt.toDelayMillis-LRDsOJo(var1));
   }

   public static final <T> Flow<T> debounceDuration(Flow<? extends T> var0, Function1<? super T, Duration> var1) {
      return debounceInternal$FlowKt__DelayKt(var0, (Function1)(new Function1<T, Long>(var1) {
         final Function1<T, Duration> $timeout;

         {
            this.$timeout = var1;
         }

         public final Long invoke(T var1) {
            return DelayKt.toDelayMillis-LRDsOJo(((Duration)this.$timeout.invoke(var1)).unbox-impl());
         }
      }));
   }

   private static final <T> Flow<T> debounceInternal$FlowKt__DelayKt(Flow<? extends T> var0, Function1<? super T, Long> var1) {
      return FlowCoroutineKt.scopedFlow((Function3)(new Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object>(var1, var0, (Continuation)null) {
         final Flow<T> $this_debounceInternal;
         final Function1<T, Long> $timeoutMillisSelector;
         private Object L$0;
         Object L$1;
         Object L$2;
         Object L$3;
         int label;

         {
            this.$timeoutMillisSelector = var1;
            this.$this_debounceInternal = var2;
         }

         public final Object invoke(CoroutineScope var1, FlowCollector<? super T> var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.$timeoutMillisSelector, this.$this_debounceInternal, var3);
            var4.L$0 = var1;
            var4.L$1 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object param1) {
            // $FF: Couldn't be decompiled
         }
      }));
   }

   public static final ReceiveChannel<Unit> fixedPeriodTicker(CoroutineScope var0, long var1, long var3) {
      boolean var6 = true;
      boolean var5;
      if (var1 >= 0L) {
         var5 = true;
      } else {
         var5 = false;
      }

      StringBuilder var7;
      if (var5) {
         if (var3 >= 0L) {
            var5 = var6;
         } else {
            var5 = false;
         }

         if (var5) {
            return ProduceKt.produce$default(var0, (CoroutineContext)null, 0, (Function2)(new Function2<ProducerScope<? super Unit>, Continuation<? super Unit>, Object>(var3, var1, (Continuation)null) {
               final long $delayMillis;
               final long $initialDelayMillis;
               private Object L$0;
               int label;

               {
                  this.$initialDelayMillis = var1;
                  this.$delayMillis = var3;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  Function2 var3 = new <anonymous constructor>(this.$initialDelayMillis, this.$delayMillis, var2);
                  var3.L$0 = var1;
                  return (Continuation)var3;
               }

               public final Object invoke(ProducerScope<? super Unit> var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  long var3;
                  ProducerScope var10;
                  <undefinedtype> var11;
                  Continuation var12;
                  if (var2 != 0) {
                     ProducerScope var5;
                     if (var2 != 1) {
                        if (var2 != 2) {
                           if (var2 != 3) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var5 = (ProducerScope)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           var10 = var5;
                           var11 = this;
                        } else {
                           ProducerScope var6 = (ProducerScope)this.L$0;
                           ResultKt.throwOnFailure(var1);
                           var11 = this;
                           var10 = var6;
                           var3 = this.$delayMillis;
                           var12 = (Continuation)this;
                           this.L$0 = var10;
                           this.label = 3;
                           if (DelayKt.delay(var3, var12) == var7) {
                              return var7;
                           }
                        }
                     } else {
                        var5 = (ProducerScope)this.L$0;
                        ResultKt.throwOnFailure(var1);
                        var10 = var5;
                        var11 = this;
                     }
                  } else {
                     ResultKt.throwOnFailure(var1);
                     var10 = (ProducerScope)this.L$0;
                     var3 = this.$initialDelayMillis;
                     Continuation var13 = (Continuation)this;
                     this.L$0 = var10;
                     this.label = 1;
                     if (DelayKt.delay(var3, var13) == var7) {
                        return var7;
                     }

                     var11 = this;
                  }

                  do {
                     SendChannel var14 = var10.getChannel();
                     Unit var8 = Unit.INSTANCE;
                     Continuation var9 = (Continuation)var11;
                     var11.L$0 = var10;
                     var11.label = 2;
                     if (var14.send(var8, var9) == var7) {
                        return var7;
                     }

                     var3 = var11.$delayMillis;
                     var12 = (Continuation)var11;
                     var11.L$0 = var10;
                     var11.label = 3;
                  } while(DelayKt.delay(var3, var12) != var7);

                  return var7;
               }
            }), 1, (Object)null);
         } else {
            var7 = new StringBuilder();
            var7.append("Expected non-negative initial delay, but has ");
            var7.append(var3);
            var7.append(" ms");
            throw new IllegalArgumentException(var7.toString().toString());
         }
      } else {
         var7 = new StringBuilder();
         var7.append("Expected non-negative delay, but has ");
         var7.append(var1);
         var7.append(" ms");
         throw new IllegalArgumentException(var7.toString().toString());
      }
   }

   // $FF: synthetic method
   public static ReceiveChannel fixedPeriodTicker$default(CoroutineScope var0, long var1, long var3, int var5, Object var6) {
      if ((var5 & 2) != 0) {
         var3 = var1;
      }

      return FlowKt.fixedPeriodTicker(var0, var1, var3);
   }

   public static final <T> Flow<T> sample(Flow<? extends T> var0, long var1) {
      boolean var3;
      if (var1 > 0L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         return FlowCoroutineKt.scopedFlow((Function3)(new Function3<CoroutineScope, FlowCollector<? super T>, Continuation<? super Unit>, Object>(var1, var0, (Continuation)null) {
            final long $periodMillis;
            final Flow<T> $this_sample;
            private Object L$0;
            Object L$1;
            Object L$2;
            Object L$3;
            int label;

            {
               this.$periodMillis = var1;
               this.$this_sample = var3;
            }

            public final Object invoke(CoroutineScope var1, FlowCollector<? super T> var2, Continuation<? super Unit> var3) {
               Function3 var4 = new <anonymous constructor>(this.$periodMillis, this.$this_sample, var3);
               var4.L$0 = var1;
               var4.L$1 = var2;
               return var4.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               ReceiveChannel var3;
               Ref.ObjectRef var4;
               ReceiveChannel var5;
               FlowCollector var14;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var5 = (ReceiveChannel)this.L$3;
                  var4 = (Ref.ObjectRef)this.L$2;
                  var3 = (ReceiveChannel)this.L$1;
                  FlowCollector var6 = (FlowCollector)this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var14 = var6;
               } else {
                  ResultKt.throwOnFailure(var1);
                  CoroutineScope var15 = (CoroutineScope)this.L$0;
                  var14 = (FlowCollector)this.L$1;
                  var3 = ProduceKt.produce$default(var15, (CoroutineContext)null, -1, (Function2)(new Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object>(this.$this_sample, (Continuation)null) {
                     final Flow<T> $this_sample;
                     private Object L$0;
                     int label;

                     {
                        this.$this_sample = var1;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        Function2 var3 = new <anonymous constructor>(this.$this_sample, var2);
                        var3.L$0 = var1;
                        return (Continuation)var3;
                     }

                     public final Object invoke(ProducerScope<Object> var1, Continuation<? super Unit> var2) {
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
                           ProducerScope var4 = (ProducerScope)this.L$0;
                           Flow var6 = this.$this_sample;
                           FlowCollector var7 = (FlowCollector)(new FlowCollector(var4) {
                              final ProducerScope<Object> $$this$produce;

                              {
                                 this.$$this$produce = var1;
                              }

                              public final Object emit(T var1, Continuation<? super Unit> var2) {
                                 // $FF: Couldn't be decompiled
                              }
                           });
                           Continuation var5 = (Continuation)this;
                           this.label = 1;
                           if (var6.collect(var7, var5) == var3) {
                              return var3;
                           }
                        }

                        return Unit.INSTANCE;
                     }
                  }), 1, (Object)null);
                  var4 = new Ref.ObjectRef();
                  var5 = FlowKt.fixedPeriodTicker$default(var15, this.$periodMillis, 0L, 2, (Object)null);
               }

               while(var4.element != NullSurrogateKt.DONE) {
                  this.L$0 = var14;
                  this.L$1 = var3;
                  this.L$2 = var4;
                  this.L$3 = var5;
                  this.label = 1;
                  Continuation var16 = (Continuation)this;
                  SelectBuilderImpl var8 = new SelectBuilderImpl(var16);

                  label66:
                  try {
                     SelectBuilder var9 = (SelectBuilder)var8;
                     SelectClause1 var11 = var3.getOnReceiveCatching();
                     Function2 var10 = new Function2<ChannelResult<? extends Object>, Continuation<? super Unit>, Object>(var4, var5, (Continuation)null) {
                        final Ref.ObjectRef<Object> $lastValue;
                        final ReceiveChannel<Unit> $ticker;
                        Object L$0;
                        int label;

                        {
                           this.$lastValue = var1;
                           this.$ticker = var2;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           Function2 var3 = new <anonymous constructor>(this.$lastValue, this.$ticker, var2);
                           var3.L$0 = var1;
                           return (Continuation)var3;
                        }

                        public final Object invoke_WpGqRn0/* $FF was: invoke-WpGqRn0*/(Object var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(ChannelResult.box-impl(var1), var2)).invokeSuspend(Unit.INSTANCE);
                        }

                        public final Object invokeSuspend(Object var1) {
                           IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           if (this.label == 0) {
                              ResultKt.throwOnFailure(var1);
                              var1 = ((ChannelResult)this.L$0).unbox-impl();
                              Ref.ObjectRef var3 = this.$lastValue;
                              boolean var2 = var1 instanceof ChannelResult.Failed;
                              if (!var2) {
                                 var3.element = var1;
                              }

                              ReceiveChannel var4 = this.$ticker;
                              var3 = this.$lastValue;
                              if (var2) {
                                 Throwable var5 = ChannelResult.exceptionOrNull-impl(var1);
                                 if (var5 != null) {
                                    throw var5;
                                 }

                                 var4.cancel((CancellationException)(new ChildCancelledException()));
                                 var3.element = NullSurrogateKt.DONE;
                              }

                              return Unit.INSTANCE;
                           } else {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }
                        }
                     };
                     var9.invoke(var11, (Function2)var10);
                     SelectClause1 var18 = var5.getOnReceive();
                     Function2 var19 = new Function2<Unit, Continuation<? super Unit>, Object>(var4, var14, (Continuation)null) {
                        final FlowCollector<T> $downstream;
                        final Ref.ObjectRef<Object> $lastValue;
                        int label;

                        {
                           this.$lastValue = var1;
                           this.$downstream = var2;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           return (Continuation)(new <anonymous constructor>(this.$lastValue, this.$downstream, var2));
                        }

                        public final Object invoke(Unit var1, Continuation<? super Unit> var2) {
                           return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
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
                              Object var3 = this.$lastValue.element;
                              if (var3 == null) {
                                 return Unit.INSTANCE;
                              }

                              this.$lastValue.element = null;
                              FlowCollector var5 = this.$downstream;
                              var1 = var3;
                              if (var3 == NullSurrogateKt.NULL) {
                                 var1 = null;
                              }

                              Continuation var6 = (Continuation)this;
                              this.label = 1;
                              if (var5.emit(var1, var6) == var4) {
                                 return var4;
                              }
                           }

                           return Unit.INSTANCE;
                        }
                     };
                     var9.invoke(var18, (Function2)var19);
                  } catch (Throwable var13) {
                     var8.handleBuilderException(var13);
                     break label66;
                  }

                  Object var17 = var8.getResult();
                  if (var17 == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                     DebugProbesKt.probeCoroutineSuspended(var16);
                  }

                  if (var17 == var7) {
                     return var7;
                  }
               }

               return Unit.INSTANCE;
            }
         }));
      } else {
         throw new IllegalArgumentException("Sample period should be positive".toString());
      }
   }

   public static final <T> Flow<T> sample_HG0u8IE/* $FF was: sample-HG0u8IE*/(Flow<? extends T> var0, long var1) {
      return FlowKt.sample(var0, DelayKt.toDelayMillis-LRDsOJo(var1));
   }
}
