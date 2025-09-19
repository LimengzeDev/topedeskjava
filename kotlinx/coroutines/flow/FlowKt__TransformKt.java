package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000<\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u001aM\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\b\u0004\u0010\u0003\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\u001f\u0010\t\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0006\b\u0000\u0010\n\u0018\u0001*\u0006\u0012\u0002\b\u00030\u0001H\u0086\b\u001aM\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012$\b\u0004\u0010\u0003\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001a\"\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\b\b\u0000\u0010\u0002*\u00020\u0007*\n\u0012\u0006\u0012\u0004\u0018\u0001H\u00020\u0001\u001ab\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u000123\b\u0004\u0010\u000e\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001ah\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\b\b\u0001\u0010\n*\u00020\u0007*\b\u0012\u0004\u0012\u0002H\u00020\u000125\b\u0004\u0010\u000e\u001a/\b\u0001\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u0001H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004H\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\b\u001aH\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\"\u0010\u0014\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00150\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0004ø\u0001\u0000¢\u0006\u0002\u0010\b\u001a|\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0017\u001a\u0002H\n2H\b\u0001\u0010\u0018\u001aB\b\u0001\u0012\u0013\u0012\u0011H\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u001al\u0010\u001c\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012F\u0010\u0018\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019ø\u0001\u0000¢\u0006\u0002\u0010\u001d\u001a|\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\n0\u0001\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\n*\b\u0012\u0004\u0012\u0002H\u00020\u00012\u0006\u0010\u0017\u001a\u0002H\n2H\b\u0001\u0010\u0018\u001aB\b\u0001\u0012\u0013\u0012\u0011H\n¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u001a\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\n0\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0019ø\u0001\u0000¢\u0006\u0002\u0010\u001b\u001a\"\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020 0\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0001\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006!"},
   d2 = {"filter", "Lkotlinx/coroutines/flow/Flow;", "T", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "filterIsInstance", "R", "filterNot", "filterNotNull", "map", "transform", "Lkotlin/ParameterName;", "name", "value", "mapNotNull", "onEach", "action", "", "runningFold", "initial", "operation", "Lkotlin/Function3;", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "runningReduce", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "scan", "withIndex", "Lkotlin/collections/IndexedValue;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__TransformKt {
   public static final <T> Flow<T> filter(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function2 $predicate$inlined;
         final Flow $this_unsafeTransform$inlined;

         public {
            this.$this_unsafeTransform$inlined = var1;
            this.$predicate$inlined = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = this.$this_unsafeTransform$inlined.collect((FlowCollector)(new FlowCollector(var1, this.$predicate$inlined) {
               final Function2 $predicate$inlined;
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$predicate$inlined = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label34: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label34;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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

                  Object var5 = ((<undefinedtype>)var7).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  FlowCollector var8;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                        return Unit.INSTANCE;
                     }

                     var8 = (FlowCollector)((<undefinedtype>)var7).L$1;
                     var1 = ((<undefinedtype>)var7).L$0;
                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     var8 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     Function2 var10 = this.$predicate$inlined;
                     ((<undefinedtype>)var7).L$0 = var1;
                     ((<undefinedtype>)var7).L$1 = var8;
                     ((<undefinedtype>)var7).label = 1;
                     var5 = var10.invoke(var1, var7);
                     if (var5 == var6) {
                        return var6;
                     }
                  }

                  if ((Boolean)var5) {
                     ((<undefinedtype>)var7).L$0 = null;
                     ((<undefinedtype>)var7).L$1 = null;
                     ((<undefinedtype>)var7).label = 2;
                     if (var8.emit(var1, (Continuation)var7) == var6) {
                        return var6;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
                     Object L$0;
                     Object L$1;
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  if ((Boolean)this.$predicate$inlined.invoke(var1, var2)) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow var3 = this.$this_unsafeTransform$inlined;
            var1 = (FlowCollector)(new FlowCollector(var1, this.$predicate$inlined) {
               final Function2 $predicate$inlined;
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$predicate$inlined = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label34: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label34;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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

                  Object var5 = ((<undefinedtype>)var7).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  FlowCollector var8;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                        return Unit.INSTANCE;
                     }

                     var8 = (FlowCollector)((<undefinedtype>)var7).L$1;
                     var1 = ((<undefinedtype>)var7).L$0;
                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     var8 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     Function2 var10 = this.$predicate$inlined;
                     ((<undefinedtype>)var7).L$0 = var1;
                     ((<undefinedtype>)var7).L$1 = var8;
                     ((<undefinedtype>)var7).label = 1;
                     var5 = var10.invoke(var1, var7);
                     if (var5 == var6) {
                        return var6;
                     }
                  }

                  if ((Boolean)var5) {
                     ((<undefinedtype>)var7).L$0 = null;
                     ((<undefinedtype>)var7).L$1 = null;
                     ((<undefinedtype>)var7).label = 2;
                     if (var8.emit(var1, (Continuation)var7) == var6) {
                        return var6;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
                     Object L$0;
                     Object L$1;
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  if ((Boolean)this.$predicate$inlined.invoke(var1, var2)) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            var3.collect(var1, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   // $FF: synthetic method
   public static final <R> Flow<R> filterIsInstance(Flow<?> var0) {
      Intrinsics.needClassReification();
      return (Flow)(new Flow<Object>(var0) {
         final Flow $this_unsafeTransform$inlined;

         public {
            this.$this_unsafeTransform$inlined = var1;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Flow var3 = this.$this_unsafeTransform$inlined;
            Intrinsics.needClassReification();
            Object var4 = var3.collect((FlowCollector)(new FlowCollector(var1) {
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
               }

               public final Object emit(Object var1, Continuation var2) {
                  Object var7;
                  label25: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label25;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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

                  Object var5 = ((<undefinedtype>)var7).result;
                  Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     FlowCollector var6 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     Intrinsics.reifiedOperationMarker(3, "R");
                     if (var1 instanceof Object) {
                        ((<undefinedtype>)var7).label = 1;
                        if (var6.emit(var1, (Continuation)var7) == var8) {
                           return var8;
                        }
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
                     Object L$0;
                     Object L$1;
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  Continuation var4 = (Continuation)var2;
                  Intrinsics.reifiedOperationMarker(3, "R");
                  if (var1 instanceof Object) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            }), var2);
            return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow var3 = this.$this_unsafeTransform$inlined;
            Intrinsics.needClassReification();
            var1 = (FlowCollector)(new FlowCollector(var1) {
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
               }

               public final Object emit(Object var1, Continuation var2) {
                  Object var7;
                  label25: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label25;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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

                  Object var5 = ((<undefinedtype>)var7).result;
                  Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     FlowCollector var6 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     Intrinsics.reifiedOperationMarker(3, "R");
                     if (var1 instanceof Object) {
                        ((<undefinedtype>)var7).label = 1;
                        if (var6.emit(var1, (Continuation)var7) == var8) {
                           return var8;
                        }
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
                     Object L$0;
                     Object L$1;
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  Continuation var4 = (Continuation)var2;
                  Intrinsics.reifiedOperationMarker(3, "R");
                  if (var1 instanceof Object) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            var3.collect(var1, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   public static final <T> Flow<T> filterNot(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function2 $predicate$inlined;
         final Flow $this_unsafeTransform$inlined;

         public {
            this.$this_unsafeTransform$inlined = var1;
            this.$predicate$inlined = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = this.$this_unsafeTransform$inlined.collect((FlowCollector)(new FlowCollector(var1, this.$predicate$inlined) {
               final Function2 $predicate$inlined;
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$predicate$inlined = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label34: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label34;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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

                  Object var5 = ((<undefinedtype>)var7).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  FlowCollector var8;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                        return Unit.INSTANCE;
                     }

                     var8 = (FlowCollector)((<undefinedtype>)var7).L$1;
                     var1 = ((<undefinedtype>)var7).L$0;
                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     var8 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     Function2 var10 = this.$predicate$inlined;
                     ((<undefinedtype>)var7).L$0 = var1;
                     ((<undefinedtype>)var7).L$1 = var8;
                     ((<undefinedtype>)var7).label = 1;
                     var5 = var10.invoke(var1, var7);
                     if (var5 == var6) {
                        return var6;
                     }
                  }

                  if (!(Boolean)var5) {
                     ((<undefinedtype>)var7).L$0 = null;
                     ((<undefinedtype>)var7).L$1 = null;
                     ((<undefinedtype>)var7).label = 2;
                     if (var8.emit(var1, (Continuation)var7) == var6) {
                        return var6;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
                     Object L$0;
                     Object L$1;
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  if (!(Boolean)this.$predicate$inlined.invoke(var1, var2)) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow var3 = this.$this_unsafeTransform$inlined;
            var1 = (FlowCollector)(new FlowCollector(var1, this.$predicate$inlined) {
               final Function2 $predicate$inlined;
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$predicate$inlined = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label34: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label34;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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

                  Object var5 = ((<undefinedtype>)var7).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  FlowCollector var8;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var5);
                        return Unit.INSTANCE;
                     }

                     var8 = (FlowCollector)((<undefinedtype>)var7).L$1;
                     var1 = ((<undefinedtype>)var7).L$0;
                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     var8 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     Function2 var10 = this.$predicate$inlined;
                     ((<undefinedtype>)var7).L$0 = var1;
                     ((<undefinedtype>)var7).L$1 = var8;
                     ((<undefinedtype>)var7).label = 1;
                     var5 = var10.invoke(var1, var7);
                     if (var5 == var6) {
                        return var6;
                     }
                  }

                  if (!(Boolean)var5) {
                     ((<undefinedtype>)var7).L$0 = null;
                     ((<undefinedtype>)var7).L$1 = null;
                     ((<undefinedtype>)var7).label = 2;
                     if (var8.emit(var1, (Continuation)var7) == var6) {
                        return var6;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
                     Object L$0;
                     Object L$1;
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  if (!(Boolean)this.$predicate$inlined.invoke(var1, var2)) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            var3.collect(var1, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   public static final <T> Flow<T> filterNotNull(Flow<? extends T> var0) {
      return (Flow)(new Flow<T>(var0) {
         final Flow $this_unsafeTransform$inlined;

         public {
            this.$this_unsafeTransform$inlined = var1;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = this.$this_unsafeTransform$inlined.collect((FlowCollector)(new FlowCollector(var1) {
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label25: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label25;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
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

                  Object var5 = ((<undefinedtype>)var7).result;
                  Object var8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var5);
                  } else {
                     ResultKt.throwOnFailure(var5);
                     FlowCollector var6 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     if (var1 != null) {
                        ((<undefinedtype>)var7).label = 1;
                        if (var6.emit(var1, (Continuation)var7) == var8) {
                           return var8;
                        }
                     }
                  }

                  return Unit.INSTANCE;
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T, R> Flow<R> map(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var1) {
      return (Flow)(new Flow<R>(var0, var1) {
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

               public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                     Continuation var10 = (Continuation)var8;
                     Function2 var11 = this.$transform$inlined;
                     ((<undefinedtype>)var8).L$0 = var5;
                     ((<undefinedtype>)var8).label = 1;
                     var9 = var11.invoke(var1, var8);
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

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  var1 = this.$transform$inlined.invoke(var1, var2);
                  InlineMarker.mark(0);
                  var3.emit(var1, var2);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow var3 = this.$this_unsafeTransform$inlined;
            var1 = (FlowCollector)(new FlowCollector(var1, this.$transform$inlined$1) {
               final FlowCollector $this_unsafeFlow;
               final Function2 $transform$inlined;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$transform$inlined = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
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
                     Continuation var10 = (Continuation)var8;
                     Function2 var11 = this.$transform$inlined;
                     ((<undefinedtype>)var8).L$0 = var5;
                     ((<undefinedtype>)var8).label = 1;
                     var9 = var11.invoke(var1, var8);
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

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  var1 = this.$transform$inlined.invoke(var1, var2);
                  InlineMarker.mark(0);
                  var3.emit(var1, var2);
                  InlineMarker.mark(1);
                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            var3.collect(var1, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   public static final <T, R> Flow<R> mapNotNull(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super R>, ? extends Object> var1) {
      return (Flow)(new Flow<R>(var0, var1) {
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

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var8;
                  label37: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var8 = var4;
                           break label37;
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
                     Continuation var10 = (Continuation)var8;
                     Function2 var11 = this.$transform$inlined;
                     ((<undefinedtype>)var8).L$0 = var5;
                     ((<undefinedtype>)var8).label = 1;
                     var9 = var11.invoke(var1, var8);
                     if (var9 == var6) {
                        return var6;
                     }

                     var7 = var5;
                  }

                  if (var9 != null) {
                     ((<undefinedtype>)var8).L$0 = null;
                     ((<undefinedtype>)var8).label = 2;
                     if (var7.emit(var9, (Continuation)var8) == var6) {
                        return var6;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  var1 = this.$transform$inlined.invoke(var1, var2);
                  if (var1 != null) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }

         public Object collect$$forInline(FlowCollector var1, Continuation var2) {
            InlineMarker.mark(4);
            ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
               int label;
               Object result;
               final <undefinedtype> this$0;

               public {
                  this.this$0 = var1;
               }

               public final Object invokeSuspend(Object var1) {
                  this.result = var1;
                  this.label |= Integer.MIN_VALUE;
                  return this.this$0.collect((FlowCollector)null, (Continuation)this);
               }
            };
            InlineMarker.mark(5);
            Flow var3 = this.$this_unsafeTransform$inlined;
            var1 = (FlowCollector)(new FlowCollector(var1, this.$transform$inlined$1) {
               final FlowCollector $this_unsafeFlow;
               final Function2 $transform$inlined;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$transform$inlined = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var8;
                  label37: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var8 = var4;
                           break label37;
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
                     Continuation var10 = (Continuation)var8;
                     Function2 var11 = this.$transform$inlined;
                     ((<undefinedtype>)var8).L$0 = var5;
                     ((<undefinedtype>)var8).label = 1;
                     var9 = var11.invoke(var1, var8);
                     if (var9 == var6) {
                        return var6;
                     }

                     var7 = var5;
                  }

                  if (var9 != null) {
                     ((<undefinedtype>)var8).L$0 = null;
                     ((<undefinedtype>)var8).label = 2;
                     if (var7.emit(var9, (Continuation)var8) == var6) {
                        return var6;
                     }
                  }

                  return Unit.INSTANCE;
               }

               public final Object emit$$forInline(Object var1, Continuation var2) {
                  InlineMarker.mark(4);
                  ContinuationImpl var10001 = new ContinuationImpl(this, var2) {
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
                  InlineMarker.mark(5);
                  FlowCollector var3 = this.$this_unsafeFlow;
                  var1 = this.$transform$inlined.invoke(var1, var2);
                  if (var1 != null) {
                     InlineMarker.mark(0);
                     var3.emit(var1, var2);
                     InlineMarker.mark(1);
                  }

                  return Unit.INSTANCE;
               }
            });
            InlineMarker.mark(0);
            var3.collect(var1, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }

   public static final <T> Flow<T> onEach(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function2 $action$inlined;
         final Flow $this_unsafeTransform$inlined;

         public {
            this.$this_unsafeTransform$inlined = var1;
            this.$action$inlined = var2;
         }

         public Object collect(FlowCollector var1, Continuation var2) {
            Object var3 = this.$this_unsafeTransform$inlined.collect((FlowCollector)(new FlowCollector(var1, this.$action$inlined) {
               final Function2 $action$inlined;
               final FlowCollector $this_unsafeFlow;

               public {
                  this.$this_unsafeFlow = var1;
                  this.$action$inlined = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label32: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label32;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
                        Object L$0;
                        Object L$1;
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

                  Object var6 = ((<undefinedtype>)var7).result;
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  FlowCollector var8;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        ResultKt.throwOnFailure(var6);
                        return Unit.INSTANCE;
                     }

                     var8 = (FlowCollector)((<undefinedtype>)var7).L$1;
                     var1 = ((<undefinedtype>)var7).L$0;
                     ResultKt.throwOnFailure(var6);
                  } else {
                     ResultKt.throwOnFailure(var6);
                     var8 = this.$this_unsafeFlow;
                     Continuation var9 = (Continuation)var7;
                     Function2 var10 = this.$action$inlined;
                     ((<undefinedtype>)var7).L$0 = var1;
                     ((<undefinedtype>)var7).L$1 = var8;
                     ((<undefinedtype>)var7).label = 1;
                     InlineMarker.mark(6);
                     var6 = var10.invoke(var1, var7);
                     InlineMarker.mark(7);
                     if (var6 == var5) {
                        return var5;
                     }
                  }

                  ((<undefinedtype>)var7).L$0 = null;
                  ((<undefinedtype>)var7).L$1 = null;
                  ((<undefinedtype>)var7).label = 2;
                  if (var8.emit(var1, (Continuation)var7) == var5) {
                     return var5;
                  } else {
                     return Unit.INSTANCE;
                  }
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T, R> Flow<R> runningFold(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2) {
      return (Flow)(new Flow<R>(var1, var0, var2) {
         final Object $initial$inlined;
         final Function3 $operation$inlined;
         final Flow $this_runningFold$inlined;

         public {
            this.$initial$inlined = var1;
            this.$this_runningFold$inlined = var2;
            this.$operation$inlined = var3;
         }

         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            Object var9;
            label34: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var9 = var4;
                     break label34;
                  }
               }

               var9 = new ContinuationImpl(this, var2) {
                  Object L$0;
                  Object L$1;
                  Object L$2;
                  int label;
                  Object result;
                  final <undefinedtype> this$0;

                  public {
                     this.this$0 = var1;
                  }

                  public final Object invokeSuspend(Object var1) {
                     this.result = var1;
                     this.label |= Integer.MIN_VALUE;
                     return this.this$0.collect((FlowCollector)null, (Continuation)this);
                  }
               };
            }

            Object var6 = ((<undefinedtype>)var9).result;
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var9).label;
            FlowCollector var5;
            <undefinedtype> var8;
            Ref.ObjectRef var10;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var6);
                  return Unit.INSTANCE;
               }

               var10 = (Ref.ObjectRef)((<undefinedtype>)var9).L$2;
               var5 = (FlowCollector)((<undefinedtype>)var9).L$1;
               var8 = (<undefinedtype>)((<undefinedtype>)var9).L$0;
               ResultKt.throwOnFailure(var6);
            } else {
               ResultKt.throwOnFailure(var6);
               Continuation var11 = (Continuation)var9;
               var10 = new Ref.ObjectRef();
               var10.element = this.$initial$inlined;
               Object var12 = var10.element;
               ((<undefinedtype>)var9).L$0 = this;
               ((<undefinedtype>)var9).L$1 = var1;
               ((<undefinedtype>)var9).L$2 = var10;
               ((<undefinedtype>)var9).label = 1;
               if (var1.emit(var12, (Continuation)var9) == var7) {
                  return var7;
               }

               FlowCollector var13 = var1;
               var8 = this;
               var5 = var13;
            }

            Flow var14 = var8.$this_runningFold$inlined;
            var1 = (FlowCollector)(new FlowCollector(var10, var8.$operation$inlined, var5) {
               final Ref.ObjectRef<R> $accumulator;
               final Function3<R, T, Continuation<? super R>, Object> $operation;
               final FlowCollector<R> $this_unsafeFlow;

               {
                  this.$accumulator = var1;
                  this.$operation = var2;
                  this.$this_unsafeFlow = var3;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }
            });
            ((<undefinedtype>)var9).L$0 = null;
            ((<undefinedtype>)var9).L$1 = null;
            ((<undefinedtype>)var9).L$2 = null;
            ((<undefinedtype>)var9).label = 2;
            if (var14.collect(var1, (Continuation)var9) == var7) {
               return var7;
            } else {
               return Unit.INSTANCE;
            }
         }
      });
   }

   public static final <T> Flow<T> runningReduce(Flow<? extends T> var0, Function3<? super T, ? super T, ? super Continuation<? super T>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function3 $operation$inlined;
         final Flow $this_runningReduce$inlined;

         public {
            this.$this_runningReduce$inlined = var1;
            this.$operation$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Ref.ObjectRef var3 = new Ref.ObjectRef();
            var3.element = NullSurrogateKt.NULL;
            Object var4 = this.$this_runningReduce$inlined.collect((FlowCollector)(new FlowCollector(var3, this.$operation$inlined, var1) {
               final Ref.ObjectRef<Object> $accumulator;
               final Function3<T, T, Continuation<? super T>, Object> $operation;
               final FlowCollector<T> $this_unsafeFlow;

               {
                  this.$accumulator = var1;
                  this.$operation = var2;
                  this.$this_unsafeFlow = var3;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }
            }), var2);
            return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
         }
      });
   }

   public static final <T, R> Flow<R> scan(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2) {
      return FlowKt.runningFold(var0, var1, var2);
   }

   public static final <T> Flow<IndexedValue<T>> withIndex(Flow<? extends T> var0) {
      return (Flow)(new Flow<IndexedValue<? extends T>>(var0) {
         final Flow $this_withIndex$inlined;

         public {
            this.$this_withIndex$inlined = var1;
         }

         public Object collect(FlowCollector<? super IndexedValue<? extends T>> var1, Continuation<? super Unit> var2) {
            Ref.IntRef var3 = new Ref.IntRef();
            Object var4 = this.$this_withIndex$inlined.collect((FlowCollector)(new FlowCollector(var1, var3) {
               final Ref.IntRef $index;
               final FlowCollector<IndexedValue<? extends T>> $this_unsafeFlow;

               {
                  this.$this_unsafeFlow = var1;
                  this.$index = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }
            }), var2);
            return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
         }
      });
   }
}
