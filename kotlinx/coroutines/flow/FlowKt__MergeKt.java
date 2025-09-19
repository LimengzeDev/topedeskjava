package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlowMerge;
import kotlinx.coroutines.flow.internal.ChannelFlowTransformLatest;
import kotlinx.coroutines.flow.internal.ChannelLimitedFlowMerge;
import kotlinx.coroutines.internal.SystemPropsKt;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000T\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0010\u001c\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a7\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b2\u001e\u0010\f\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\r\"\b\u0012\u0004\u0012\u0002H\u000b0\n¢\u0006\u0002\u0010\u000e\u001ae\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n27\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001ah\u0010\u0019\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n29\b\u0005\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0087\bø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001ao\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n2\b\b\u0002\u0010\u001b\u001a\u00020\u000127\u0010\u0011\u001a3\b\u0001\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\n0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u001c\u001a$\u0010\u001d\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\nH\u0007\u001a.\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0\n2\b\b\u0002\u0010\u001b\u001a\u00020\u0001H\u0007\u001aa\u0010\u001f\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n23\b\u0001\u0010\u0011\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\u0012H\u0007ø\u0001\u0000¢\u0006\u0002\u0010\u0018\u001a\"\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\u000b0\n\"\u0004\b\u0000\u0010\u000b*\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000b0\n0 \u001ar\u0010!\u001a\b\u0012\u0004\u0012\u0002H\u00100\n\"\u0004\b\u0000\u0010\u000b\"\u0004\b\u0001\u0010\u0010*\b\u0012\u0004\u0012\u0002H\u000b0\n2D\b\u0001\u0010\u0011\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00100#\u0012\u0013\u0012\u0011H\u000b¢\u0006\f\b\u0013\u0012\b\b\u0014\u0012\u0004\b\b(\u0015\u0012\n\u0012\b\u0012\u0004\u0012\u00020$0\u0016\u0012\u0006\u0012\u0004\u0018\u00010\u00170\"¢\u0006\u0002\b%H\u0007ø\u0001\u0000¢\u0006\u0002\u0010&\"\u001c\u0010\u0000\u001a\u00020\u00018\u0006X\u0087\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0002\u0010\u0003\u001a\u0004\b\u0004\u0010\u0005\"\u0016\u0010\u0006\u001a\u00020\u00078\u0006X\u0087T¢\u0006\b\n\u0000\u0012\u0004\b\b\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006'"},
   d2 = {"DEFAULT_CONCURRENCY", "", "getDEFAULT_CONCURRENCY$annotations", "()V", "getDEFAULT_CONCURRENCY", "()I", "DEFAULT_CONCURRENCY_PROPERTY_NAME", "", "getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations", "merge", "Lkotlinx/coroutines/flow/Flow;", "T", "flows", "", "([Lkotlinx/coroutines/flow/Flow;)Lkotlinx/coroutines/flow/Flow;", "flatMapConcat", "R", "transform", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "flatMapLatest", "flatMapMerge", "concurrency", "(Lkotlinx/coroutines/flow/Flow;ILkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "flattenConcat", "flattenMerge", "mapLatest", "", "transformLatest", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__MergeKt {
   private static final int DEFAULT_CONCURRENCY = SystemPropsKt.systemProp("kotlinx.coroutines.flow.defaultConcurrency", 16, 1, Integer.MAX_VALUE);

   public static final <T, R> Flow<R> flatMapConcat(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var1) {
      return FlowKt.flattenConcat((Flow)(new Flow<Flow<? extends R>>(var0, var1) {
         final Flow $this_unsafeTransform$inlined;
         final Function2 $transform$inlined$1;

         public {
            this.$this_unsafeTransform$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = this.$this_unsafeTransform$inlined.collect((FlowCollector)(new FlowCollector(var1, this.$transform$inlined$1) {
               final FlowCollector $this_unsafeFlow;
               final Function2 $transform$inlined;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$transform$inlined = var2;
               }

               public final Object emit(Object var1, Continuation var2) {
                  Object var8;
                  label34: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var8 = var4;
                           break label34;
                        }
                     }

                     var8 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        int label;
                        Object result;
                        final <undefinedtype> this$0;

                        public {
                           this.this$0 = var1;
                        }

                        public final Object invokeSuspend(Object var1) {
                           this.result = var1;
                           this.label |= Integer.MIN_VALUE;
                           return this.this$0.emit((Object)null, (Continuation)this);
                        }
                     };
                  }

                  Object var9 = ((<undefinedtype>)var8).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var8).label;
                  FlowCollector var7;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var9);
                        return Unit.INSTANCE;
                     }

                     var7 = (FlowCollector)((<undefinedtype>)var8).L$0;
                     ResultKt.throwOnFailure(var9);
                  } else {
                     ResultKt.throwOnFailure(var9);
                     FlowCollector var5 = this.$this_unsafeFlow;
                     Function2 var10 = this.$transform$inlined;
                     ((<undefinedtype>)var8).L$0 = var5;
                     ((<undefinedtype>)var8).label = 1;
                     var9 = var10.invoke(var1, var8);
                     if (var9 == var6) {
                        return var6;
                     }

                     var7 = var5;
                  }

                  ((<undefinedtype>)var8).L$0 = null;
                  ((<undefinedtype>)var8).label = 2;
                  if (var7.emit(var9, (Continuation)var8) == var6) {
                     return var6;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      }));
   }

   public static final <T, R> Flow<R> flatMapLatest(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var1) {
      return FlowKt.transformLatest(var0, (Function3)(new Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final Function2<T, Continuation<? super Flow<? extends R>>, Object> $transform;
         private Object L$0;
         Object L$1;
         int label;

         public {
            this.$transform = var1;
         }

         public final Object invoke(FlowCollector<? super R> var1, T var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.$transform, var3);
            var4.L$0 = var1;
            var4.L$1 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            FlowCollector var3;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               var3 = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var3 = (FlowCollector)this.L$0;
               Object var4 = this.L$1;
               Function2 var6 = this.$transform;
               this.L$0 = var3;
               this.label = 1;
               var4 = var6.invoke(var4, this);
               var1 = var4;
               if (var4 == var5) {
                  return var5;
               }
            }

            Flow var8 = (Flow)var1;
            Continuation var7 = (Continuation)this;
            this.L$0 = null;
            this.label = 2;
            if (FlowKt.emitAll(var3, var8, var7) == var5) {
               return var5;
            } else {
               return Unit.INSTANCE;
            }
         }

         public final Object invokeSuspend$$forInline(Object var1) {
            FlowCollector var4 = (FlowCollector)this.L$0;
            Object var2 = this.L$1;
            Flow var3 = (Flow)this.$transform.invoke(var2, this);
            Continuation var5 = (Continuation)this;
            InlineMarker.mark(0);
            FlowKt.emitAll(var4, var3, var5);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T, R> Flow<R> flatMapMerge(Flow<? extends T> var0, int var1, Function2<? super T, ? super Continuation<? super Flow<? extends R>>, ? extends Object> var2) {
      return FlowKt.flattenMerge((Flow)(new Flow<Flow<? extends R>>(var0, var2) {
         final Flow $this_unsafeTransform$inlined;
         final Function2 $transform$inlined$1;

         public {
            this.$this_unsafeTransform$inlined = var1;
            this.$transform$inlined$1 = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = this.$this_unsafeTransform$inlined.collect((FlowCollector)(new FlowCollector(var1, this.$transform$inlined$1) {
               final FlowCollector $this_unsafeFlow;
               final Function2 $transform$inlined;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$transform$inlined = var2;
               }

               public final Object emit(Object var1, Continuation var2) {
                  Object var8;
                  label34: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var8 = var4;
                           break label34;
                        }
                     }

                     var8 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        int label;
                        Object result;
                        final <undefinedtype> this$0;

                        public {
                           this.this$0 = var1;
                        }

                        public final Object invokeSuspend(Object var1) {
                           this.result = var1;
                           this.label |= Integer.MIN_VALUE;
                           return this.this$0.emit((Object)null, (Continuation)this);
                        }
                     };
                  }

                  Object var9 = ((<undefinedtype>)var8).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var8).label;
                  FlowCollector var7;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var9);
                        return Unit.INSTANCE;
                     }

                     var7 = (FlowCollector)((<undefinedtype>)var8).L$0;
                     ResultKt.throwOnFailure(var9);
                  } else {
                     ResultKt.throwOnFailure(var9);
                     FlowCollector var5 = this.$this_unsafeFlow;
                     Function2 var10 = this.$transform$inlined;
                     ((<undefinedtype>)var8).L$0 = var5;
                     ((<undefinedtype>)var8).label = 1;
                     var9 = var10.invoke(var1, var8);
                     if (var9 == var6) {
                        return var6;
                     }

                     var7 = var5;
                  }

                  ((<undefinedtype>)var8).L$0 = null;
                  ((<undefinedtype>)var8).label = 2;
                  if (var7.emit(var9, (Continuation)var8) == var6) {
                     return var6;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      }), var1);
   }

   // $FF: synthetic method
   public static Flow flatMapMerge$default(Flow var0, int var1, Function2 var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = DEFAULT_CONCURRENCY;
      }

      return FlowKt.flatMapMerge(var0, var1, var2);
   }

   public static final <T> Flow<T> flattenConcat(Flow<? extends Flow<? extends T>> var0) {
      return (Flow)(new Flow<T>(var0) {
         final Flow $this_flattenConcat$inlined;

         public {
            this.$this_flattenConcat$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var3 = this.$this_flattenConcat$inlined.collect((FlowCollector)(new FlowCollector(var1) {
               final FlowCollector<T> $this_unsafeFlow;

               {
                  this.$this_unsafeFlow = var1;
               }

               public final Object emit(Flow<? extends T> var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T> Flow<T> flattenMerge(Flow<? extends Flow<? extends T>> var0, int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         if (var1 == 1) {
            var0 = FlowKt.flattenConcat(var0);
         } else {
            var0 = (Flow)(new ChannelFlowMerge(var0, var1, (CoroutineContext)null, 0, (BufferOverflow)null, 28, (DefaultConstructorMarker)null));
         }

         return var0;
      } else {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Expected positive concurrency level, but had ", var1).toString());
      }
   }

   // $FF: synthetic method
   public static Flow flattenMerge$default(Flow var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = DEFAULT_CONCURRENCY;
      }

      return FlowKt.flattenMerge(var0, var1);
   }

   public static final int getDEFAULT_CONCURRENCY() {
      return DEFAULT_CONCURRENCY;
   }

   // $FF: synthetic method
   public static void getDEFAULT_CONCURRENCY$annotations() {
   }

   // $FF: synthetic method
   public static void getDEFAULT_CONCURRENCY_PROPERTY_NAME$annotations() {
   }

   public static final <T, R> Flow<R> mapLatest(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var1) {
      return FlowKt.transformLatest(var0, (Function3)(new Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object>(var1, (Continuation)null) {
         final Function2<T, Continuation<? super R>, Object> $transform;
         private Object L$0;
         Object L$1;
         int label;

         {
            this.$transform = var1;
         }

         public final Object invoke(FlowCollector<? super R> var1, T var2, Continuation<? super Unit> var3) {
            Function3 var4 = new <anonymous constructor>(this.$transform, var3);
            var4.L$0 = var1;
            var4.L$1 = var2;
            return var4.invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            FlowCollector var3;
            if (var2 != 0) {
               if (var2 != 1) {
                  if (var2 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               var3 = (FlowCollector)this.L$0;
               ResultKt.throwOnFailure(var1);
            } else {
               ResultKt.throwOnFailure(var1);
               var3 = (FlowCollector)this.L$0;
               var1 = this.L$1;
               Function2 var4 = this.$transform;
               this.L$0 = var3;
               this.label = 1;
               Object var6 = var4.invoke(var1, this);
               var1 = var6;
               if (var6 == var5) {
                  return var5;
               }
            }

            Continuation var7 = (Continuation)this;
            this.L$0 = null;
            this.label = 2;
            if (var3.emit(var1, var7) == var5) {
               return var5;
            } else {
               return Unit.INSTANCE;
            }
         }
      }));
   }

   public static final <T> Flow<T> merge(Iterable<? extends Flow<? extends T>> var0) {
      return (Flow)(new ChannelLimitedFlowMerge(var0, (CoroutineContext)null, 0, (BufferOverflow)null, 14, (DefaultConstructorMarker)null));
   }

   public static final <T> Flow<T> merge(Flow<? extends T>... var0) {
      return FlowKt.merge(ArraysKt.asIterable(var0));
   }

   public static final <T, R> Flow<R> transformLatest(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (Flow)(new ChannelFlowTransformLatest(var1, var0, (CoroutineContext)null, 0, (BufferOverflow)null, 28, (DefaultConstructorMarker)null));
   }
}
