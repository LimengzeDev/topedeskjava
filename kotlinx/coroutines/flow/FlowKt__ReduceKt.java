package kotlinx.coroutines.flow;

import java.util.NoSuchElementException;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.AbortFlowException;
import kotlinx.coroutines.flow.internal.FlowExceptions_commonKt;
import kotlinx.coroutines.flow.internal.NullSurrogateKt;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000,\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u001a!\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001aE\u0010\u0000\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001a#\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001aG\u0010\n\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u00022\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\t\u001ay\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\u0001\"\u0004\b\u0001\u0010\f*\b\u0012\u0004\u0012\u0002H\u00010\u00022\u0006\u0010\r\u001a\u0002H\f2H\b\u0004\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\f¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0012\u0012\u0013\u0012\u0011H\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\f0\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0086Hø\u0001\u0000¢\u0006\u0002\u0010\u0014\u001a!\u0010\u0015\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001a#\u0010\u0016\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001as\u0010\u0017\u001a\u0002H\u0018\"\u0004\b\u0000\u0010\u0018\"\b\b\u0001\u0010\u0001*\u0002H\u0018*\b\u0012\u0004\u0012\u0002H\u00010\u00022F\u0010\u000e\u001aB\b\u0001\u0012\u0013\u0012\u0011H\u0018¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0019\u0012\u0013\u0012\u0011H\u0001¢\u0006\f\b\u0010\u0012\b\b\u0011\u0012\u0004\b\b(\u0013\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u001a\u001a!\u0010\u001b\u001a\u0002H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u001a#\u0010\u001c\u001a\u0004\u0018\u0001H\u0001\"\u0004\b\u0000\u0010\u0001*\b\u0012\u0004\u0012\u0002H\u00010\u0002H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0003\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001d"},
   d2 = {"first", "T", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "predicate", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "firstOrNull", "fold", "R", "initial", "operation", "Lkotlin/Function3;", "Lkotlin/ParameterName;", "name", "acc", "value", "(Lkotlinx/coroutines/flow/Flow;Ljava/lang/Object;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "last", "lastOrNull", "reduce", "S", "accumulator", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "single", "singleOrNull", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__ReduceKt {
   public static final <T> Object first(Flow<? extends T> var0, Continuation<? super T> var1) {
      Object var11;
      label51: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var11 = var3;
               break label51;
            }
         }

         var11 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.first((Flow)null, (Continuation)this);
            }
         };
      }

      Ref.ObjectRef var9;
      label45: {
         Object var12 = ((<undefinedtype>)var11).result;
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var11).label;
         AbortFlowException var13;
         if (var2 != 0) {
            if (var2 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            <undefinedtype> var4 = (<undefinedtype>)((<undefinedtype>)var11).L$1;
            var9 = (Ref.ObjectRef)((<undefinedtype>)var11).L$0;

            try {
               ResultKt.throwOnFailure(var12);
               break label45;
            } catch (AbortFlowException var7) {
               var13 = var7;
               var11 = var4;
            }
         } else {
            label56: {
               ResultKt.throwOnFailure(var12);
               Ref.ObjectRef var14 = new Ref.ObjectRef();
               var14.element = NullSurrogateKt.NULL;
               FlowCollector var15 = new FlowCollector<T>(var14) {
                  final Ref.ObjectRef $result$inlined;

                  public {
                     this.$result$inlined = var1;
                  }

                  public Object emit(T var1, Continuation<? super Unit> var2) {
                     this.$result$inlined.element = var1;
                     throw new AbortFlowException((FlowCollector)this);
                  }
               };

               Object var10;
               try {
                  FlowCollector var6 = (FlowCollector)var15;
                  ((<undefinedtype>)var11).L$0 = var14;
                  ((<undefinedtype>)var11).L$1 = var15;
                  ((<undefinedtype>)var11).label = 1;
                  var10 = var0.collect(var6, (Continuation)var11);
               } catch (AbortFlowException var8) {
                  var9 = var14;
                  var13 = var8;
                  var11 = var15;
                  break label56;
               }

               if (var10 == var5) {
                  return var5;
               }

               var9 = var14;
               break label45;
            }
         }

         FlowExceptions_commonKt.checkOwnership(var13, (FlowCollector)var11);
      }

      if (var9.element != NullSurrogateKt.NULL) {
         return var9.element;
      } else {
         throw new NoSuchElementException("Expected at least one element");
      }
   }

   public static final <T> Object first(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super T> var2) {
      Object var4;
      label51: {
         if (var2 instanceof <undefinedtype>) {
            var4 = (<undefinedtype>)var2;
            if ((((<undefinedtype>)var4).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var4).label += Integer.MIN_VALUE;
               break label51;
            }
         }

         var4 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            Object L$2;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.first((Flow)null, (Function2)null, (Continuation)this);
            }
         };
      }

      Function2 var10;
      Ref.ObjectRef var12;
      label45: {
         Object var13 = ((<undefinedtype>)var4).result;
         Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var3 = ((<undefinedtype>)var4).label;
         AbortFlowException var14;
         if (var3 != 0) {
            if (var3 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            <undefinedtype> var5 = (<undefinedtype>)((<undefinedtype>)var4).L$2;
            var12 = (Ref.ObjectRef)((<undefinedtype>)var4).L$1;
            var10 = (Function2)((<undefinedtype>)var4).L$0;

            try {
               ResultKt.throwOnFailure(var13);
               break label45;
            } catch (AbortFlowException var8) {
               var14 = var8;
               var4 = var5;
            }
         } else {
            label56: {
               ResultKt.throwOnFailure(var13);
               Ref.ObjectRef var15 = new Ref.ObjectRef();
               var15.element = NullSurrogateKt.NULL;
               FlowCollector var16 = new FlowCollector<T>(var1, var15) {
                  final Function2 $predicate$inlined;
                  final Ref.ObjectRef $result$inlined;

                  public {
                     this.$predicate$inlined = var1;
                     this.$result$inlined = var2;
                  }

                  public Object emit(T var1, Continuation<? super Unit> var2) {
                     Object var7;
                     label33: {
                        if (var2 instanceof <undefinedtype>) {
                           <undefinedtype> var5 = (<undefinedtype>)var2;
                           if ((var5.label & Integer.MIN_VALUE) != 0) {
                              var5.label += Integer.MIN_VALUE;
                              var7 = var5;
                              break label33;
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

                     Object var9 = ((<undefinedtype>)var7).result;
                     Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                     int var4 = ((<undefinedtype>)var7).label;
                     boolean var3 = true;
                     <undefinedtype> var8;
                     if (var4 != 0) {
                        if (var4 != 1) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var1 = ((<undefinedtype>)var7).L$1;
                        var8 = (<undefinedtype>)((<undefinedtype>)var7).L$0;
                        ResultKt.throwOnFailure(var9);
                     } else {
                        ResultKt.throwOnFailure(var9);
                        Continuation var10 = (Continuation)var7;
                        Function2 var11 = this.$predicate$inlined;
                        ((<undefinedtype>)var7).L$0 = this;
                        ((<undefinedtype>)var7).L$1 = var1;
                        ((<undefinedtype>)var7).label = 1;
                        InlineMarker.mark(6);
                        var9 = var11.invoke(var1, var7);
                        InlineMarker.mark(7);
                        if (var9 == var6) {
                           return var6;
                        }

                        var8 = this;
                     }

                     if ((Boolean)var9) {
                        var8.$result$inlined.element = var1;
                        var3 = false;
                     }

                     if (var3) {
                        return Unit.INSTANCE;
                     } else {
                        throw new AbortFlowException((FlowCollector)var8);
                     }
                  }
               };

               Object var11;
               try {
                  FlowCollector var7 = (FlowCollector)var16;
                  ((<undefinedtype>)var4).L$0 = var1;
                  ((<undefinedtype>)var4).L$1 = var15;
                  ((<undefinedtype>)var4).L$2 = var16;
                  ((<undefinedtype>)var4).label = 1;
                  var11 = var0.collect(var7, (Continuation)var4);
               } catch (AbortFlowException var9) {
                  var10 = var1;
                  var12 = var15;
                  var14 = var9;
                  var4 = var16;
                  break label56;
               }

               if (var11 == var6) {
                  return var6;
               }

               var10 = var1;
               var12 = var15;
               break label45;
            }
         }

         FlowExceptions_commonKt.checkOwnership(var14, (FlowCollector)var4);
      }

      if (var12.element != NullSurrogateKt.NULL) {
         return var12.element;
      } else {
         throw new NoSuchElementException(Intrinsics.stringPlus("Expected at least one element matching the predicate ", var10));
      }
   }

   public static final <T> Object firstOrNull(Flow<? extends T> var0, Continuation<? super T> var1) {
      Object var3;
      label47: {
         if (var1 instanceof <undefinedtype>) {
            var3 = (<undefinedtype>)var1;
            if ((((<undefinedtype>)var3).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var3).label += Integer.MIN_VALUE;
               break label47;
            }
         }

         var3 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.firstOrNull((Flow)null, (Continuation)this);
            }
         };
      }

      Object var4 = ((<undefinedtype>)var3).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var3).label;
      Ref.ObjectRef var9;
      Object var11;
      AbortFlowException var13;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var11 = (<undefinedtype>)((<undefinedtype>)var3).L$1;
         var9 = (Ref.ObjectRef)((<undefinedtype>)var3).L$0;

         try {
            ResultKt.throwOnFailure(var4);
            return var9.element;
         } catch (AbortFlowException var7) {
            var13 = var7;
         }
      } else {
         label61: {
            ResultKt.throwOnFailure(var4);
            Ref.ObjectRef var12 = new Ref.ObjectRef();
            FlowCollector var14 = new FlowCollector<T>(var12) {
               final Ref.ObjectRef $result$inlined;

               public {
                  this.$result$inlined = var1;
               }

               public Object emit(T var1, Continuation<? super Unit> var2) {
                  this.$result$inlined.element = var1;
                  throw new AbortFlowException((FlowCollector)this);
               }
            };

            Object var10;
            try {
               FlowCollector var6 = (FlowCollector)var14;
               ((<undefinedtype>)var3).L$0 = var12;
               ((<undefinedtype>)var3).L$1 = var14;
               ((<undefinedtype>)var3).label = 1;
               var10 = var0.collect(var6, (Continuation)var3);
            } catch (AbortFlowException var8) {
               var13 = var8;
               var9 = var12;
               var11 = var14;
               break label61;
            }

            if (var10 == var5) {
               return var5;
            }

            var9 = var12;
            return var9.element;
         }
      }

      FlowExceptions_commonKt.checkOwnership(var13, (FlowCollector)var11);
      return var9.element;
   }

   public static final <T> Object firstOrNull(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super T> var2) {
      Object var12;
      label47: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var12 = var4;
               break label47;
            }
         }

         var12 = new ContinuationImpl(var2) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.firstOrNull((Flow)null, (Function2)null, (Continuation)this);
            }
         };
      }

      Object var5 = ((<undefinedtype>)var12).result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var12).label;
      Ref.ObjectRef var9;
      AbortFlowException var11;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         <undefinedtype> var14 = (<undefinedtype>)((<undefinedtype>)var12).L$1;
         var9 = (Ref.ObjectRef)((<undefinedtype>)var12).L$0;

         try {
            ResultKt.throwOnFailure(var5);
            return var9.element;
         } catch (AbortFlowException var7) {
            var11 = var7;
            var12 = var14;
         }
      } else {
         label61: {
            ResultKt.throwOnFailure(var5);
            Ref.ObjectRef var15 = new Ref.ObjectRef();
            FlowCollector var16 = new FlowCollector<T>(var1, var15) {
               final Function2 $predicate$inlined;
               final Ref.ObjectRef $result$inlined;

               public {
                  this.$predicate$inlined = var1;
                  this.$result$inlined = var2;
               }

               public Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label33: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var5 = (<undefinedtype>)var2;
                        if ((var5.label & Integer.MIN_VALUE) != 0) {
                           var5.label += Integer.MIN_VALUE;
                           var7 = var5;
                           break label33;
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

                  Object var9 = ((<undefinedtype>)var7).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var4 = ((<undefinedtype>)var7).label;
                  boolean var3 = true;
                  <undefinedtype> var8;
                  if (var4 != 0) {
                     if (var4 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var1 = ((<undefinedtype>)var7).L$1;
                     var8 = (<undefinedtype>)((<undefinedtype>)var7).L$0;
                     ResultKt.throwOnFailure(var9);
                  } else {
                     ResultKt.throwOnFailure(var9);
                     Continuation var10 = (Continuation)var7;
                     Function2 var11 = this.$predicate$inlined;
                     ((<undefinedtype>)var7).L$0 = this;
                     ((<undefinedtype>)var7).L$1 = var1;
                     ((<undefinedtype>)var7).label = 1;
                     InlineMarker.mark(6);
                     var9 = var11.invoke(var1, var7);
                     InlineMarker.mark(7);
                     if (var9 == var6) {
                        return var6;
                     }

                     var8 = this;
                  }

                  if ((Boolean)var9) {
                     var8.$result$inlined.element = var1;
                     var3 = false;
                  }

                  if (var3) {
                     return Unit.INSTANCE;
                  } else {
                     throw new AbortFlowException((FlowCollector)var8);
                  }
               }
            };

            Object var10;
            try {
               FlowCollector var13 = (FlowCollector)var16;
               ((<undefinedtype>)var12).L$0 = var15;
               ((<undefinedtype>)var12).L$1 = var16;
               ((<undefinedtype>)var12).label = 1;
               var10 = var0.collect(var13, (Continuation)var12);
            } catch (AbortFlowException var8) {
               var11 = var8;
               var9 = var15;
               var12 = var16;
               break label61;
            }

            if (var10 == var6) {
               return var6;
            }

            var9 = var15;
            return var9.element;
         }
      }

      FlowExceptions_commonKt.checkOwnership(var11, (FlowCollector)var12);
      return var9.element;
   }

   public static final <T, R> Object fold(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2, Continuation<? super R> var3) {
      Object var9;
      label25: {
         if (var3 instanceof <undefinedtype>) {
            <undefinedtype> var5 = (<undefinedtype>)var3;
            if ((var5.label & Integer.MIN_VALUE) != 0) {
               var5.label += Integer.MIN_VALUE;
               var9 = var5;
               break label25;
            }
         }

         var9 = new ContinuationImpl(var3) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt__ReduceKt.fold((Flow)null, (Object)null, (Function3)null, (Continuation)this);
            }
         };
      }

      Object var10 = ((<undefinedtype>)var9).result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var4 = ((<undefinedtype>)var9).label;
      Ref.ObjectRef var7;
      if (var4 != 0) {
         if (var4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var7 = (Ref.ObjectRef)((<undefinedtype>)var9).L$0;
         ResultKt.throwOnFailure(var10);
      } else {
         ResultKt.throwOnFailure(var10);
         Ref.ObjectRef var11 = new Ref.ObjectRef();
         var11.element = var1;
         FlowCollector var8 = (FlowCollector)(new FlowCollector(var11, var2) {
            final Ref.ObjectRef<R> $accumulator;
            final Function3<R, T, Continuation<? super R>, Object> $operation;

            public {
               this.$accumulator = var1;
               this.$operation = var2;
            }

            public final Object emit(T var1, Continuation<? super Unit> var2) {
               // $FF: Couldn't be decompiled
            }

            public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
               // $FF: Couldn't be decompiled
            }
         });
         ((<undefinedtype>)var9).L$0 = var11;
         ((<undefinedtype>)var9).label = 1;
         if (var0.collect(var8, (Continuation)var9) == var6) {
            return var6;
         }

         var7 = var11;
      }

      return var7.element;
   }

   private static final <T, R> Object fold$$forInline(Flow<? extends T> var0, R var1, Function3<? super R, ? super T, ? super Continuation<? super R>, ? extends Object> var2, Continuation<? super R> var3) {
      Ref.ObjectRef var4 = new Ref.ObjectRef();
      var4.element = var1;
      FlowCollector var5 = (FlowCollector)(new FlowCollector(var4, var2) {
         final Ref.ObjectRef<R> $accumulator;
         final Function3<R, T, Continuation<? super R>, Object> $operation;

         public {
            this.$accumulator = var1;
            this.$operation = var2;
         }

         public final Object emit(T var1, Continuation<? super Unit> var2) {
            // $FF: Couldn't be decompiled
         }

         public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
            // $FF: Couldn't be decompiled
         }
      });
      InlineMarker.mark(0);
      var0.collect(var5, var3);
      InlineMarker.mark(1);
      return var4.element;
   }

   public static final <T> Object last(Flow<? extends T> var0, Continuation<? super T> var1) {
      Object var7;
      label29: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var7 = var3;
               break label29;
            }
         }

         var7 = new ContinuationImpl(var1) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.last((Flow)null, (Continuation)this);
            }
         };
      }

      Object var8 = ((<undefinedtype>)var7).result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var7).label;
      Ref.ObjectRef var6;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var6 = (Ref.ObjectRef)((<undefinedtype>)var7).L$0;
         ResultKt.throwOnFailure(var8);
      } else {
         ResultKt.throwOnFailure(var8);
         Ref.ObjectRef var9 = new Ref.ObjectRef();
         var9.element = NullSurrogateKt.NULL;
         FlowCollector var5 = (FlowCollector)(new FlowCollector(var9) {
            final Ref.ObjectRef<Object> $result;

            {
               this.$result = var1;
            }

            public final Object emit(T var1, Continuation<? super Unit> var2) {
               this.$result.element = var1;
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

      if (var6.element != NullSurrogateKt.NULL) {
         return var6.element;
      } else {
         throw new NoSuchElementException("Expected at least one element");
      }
   }

   public static final <T> Object lastOrNull(Flow<? extends T> var0, Continuation<? super T> var1) {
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
               return FlowKt.lastOrNull((Flow)null, (Continuation)this);
            }
         };
      }

      Object var8 = ((<undefinedtype>)var7).result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var7).label;
      Ref.ObjectRef var6;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var6 = (Ref.ObjectRef)((<undefinedtype>)var7).L$0;
         ResultKt.throwOnFailure(var8);
      } else {
         ResultKt.throwOnFailure(var8);
         Ref.ObjectRef var9 = new Ref.ObjectRef();
         FlowCollector var5 = (FlowCollector)(new FlowCollector(var9) {
            final Ref.ObjectRef<T> $result;

            {
               this.$result = var1;
            }

            public final Object emit(T var1, Continuation<? super Unit> var2) {
               this.$result.element = var1;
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

      return var6.element;
   }

   public static final <S, T extends S> Object reduce(Flow<? extends T> var0, Function3<? super S, ? super T, ? super Continuation<? super S>, ? extends Object> var1, Continuation<? super S> var2) {
      Object var8;
      label29: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var8 = var4;
               break label29;
            }
         }

         var8 = new ContinuationImpl(var2) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.reduce((Flow)null, (Function3)null, (Continuation)this);
            }
         };
      }

      Object var9 = ((<undefinedtype>)var8).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var8).label;
      Ref.ObjectRef var6;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var6 = (Ref.ObjectRef)((<undefinedtype>)var8).L$0;
         ResultKt.throwOnFailure(var9);
      } else {
         ResultKt.throwOnFailure(var9);
         Ref.ObjectRef var10 = new Ref.ObjectRef();
         var10.element = NullSurrogateKt.NULL;
         FlowCollector var7 = (FlowCollector)(new FlowCollector(var10, var1) {
            final Ref.ObjectRef<Object> $accumulator;
            final Function3<S, T, Continuation<? super S>, Object> $operation;

            {
               this.$accumulator = var1;
               this.$operation = var2;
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

      if (var6.element != NullSurrogateKt.NULL) {
         return var6.element;
      } else {
         throw new NoSuchElementException("Empty flow can't be reduced");
      }
   }

   public static final <T> Object single(Flow<? extends T> var0, Continuation<? super T> var1) {
      Object var7;
      label29: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var7 = var3;
               break label29;
            }
         }

         var7 = new ContinuationImpl(var1) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.single((Flow)null, (Continuation)this);
            }
         };
      }

      Object var8 = ((<undefinedtype>)var7).result;
      Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var2 = ((<undefinedtype>)var7).label;
      Ref.ObjectRef var6;
      if (var2 != 0) {
         if (var2 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var6 = (Ref.ObjectRef)((<undefinedtype>)var7).L$0;
         ResultKt.throwOnFailure(var8);
      } else {
         ResultKt.throwOnFailure(var8);
         Ref.ObjectRef var9 = new Ref.ObjectRef();
         var9.element = NullSurrogateKt.NULL;
         FlowCollector var5 = (FlowCollector)(new FlowCollector(var9) {
            final Ref.ObjectRef<Object> $result;

            {
               this.$result = var1;
            }

            public final Object emit(T var1, Continuation<? super Unit> var2) {
               boolean var3;
               if (this.$result.element == NullSurrogateKt.NULL) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               if (var3) {
                  this.$result.element = var1;
                  return Unit.INSTANCE;
               } else {
                  throw new IllegalArgumentException("Flow has more than one element".toString());
               }
            }
         });
         ((<undefinedtype>)var7).L$0 = var9;
         ((<undefinedtype>)var7).label = 1;
         if (var0.collect(var5, (Continuation)var7) == var4) {
            return var4;
         }

         var6 = var9;
      }

      if (var6.element != NullSurrogateKt.NULL) {
         return var6.element;
      } else {
         throw new NoSuchElementException("Flow is empty");
      }
   }

   public static final <T> Object singleOrNull(Flow<? extends T> var0, Continuation<? super T> var1) {
      Object var11;
      label52: {
         if (var1 instanceof <undefinedtype>) {
            <undefinedtype> var3 = (<undefinedtype>)var1;
            if ((var3.label & Integer.MIN_VALUE) != 0) {
               var3.label += Integer.MIN_VALUE;
               var11 = var3;
               break label52;
            }
         }

         var11 = new ContinuationImpl(var1) {
            Object L$0;
            Object L$1;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.singleOrNull((Flow)null, (Continuation)this);
            }
         };
      }

      Ref.ObjectRef var9;
      Object var10;
      label46: {
         Object var4 = ((<undefinedtype>)var11).result;
         Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
         int var2 = ((<undefinedtype>)var11).label;
         AbortFlowException var12;
         Object var13;
         if (var2 != 0) {
            if (var2 != 1) {
               throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            var13 = (<undefinedtype>)((<undefinedtype>)var11).L$1;
            var9 = (Ref.ObjectRef)((<undefinedtype>)var11).L$0;

            try {
               ResultKt.throwOnFailure(var4);
               break label46;
            } catch (AbortFlowException var7) {
               var12 = var7;
            }
         } else {
            label57: {
               ResultKt.throwOnFailure(var4);
               Ref.ObjectRef var14 = new Ref.ObjectRef();
               var14.element = NullSurrogateKt.NULL;
               FlowCollector var15 = new FlowCollector<T>(var14) {
                  final Ref.ObjectRef $result$inlined;

                  public {
                     this.$result$inlined = var1;
                  }

                  public Object emit(T var1, Continuation<? super Unit> var2) {
                     boolean var3;
                     if (this.$result$inlined.element == NullSurrogateKt.NULL) {
                        this.$result$inlined.element = var1;
                        var3 = true;
                     } else {
                        this.$result$inlined.element = NullSurrogateKt.NULL;
                        var3 = false;
                     }

                     if (var3) {
                        return Unit.INSTANCE;
                     } else {
                        throw new AbortFlowException((FlowCollector)this);
                     }
                  }
               };

               try {
                  FlowCollector var6 = (FlowCollector)var15;
                  ((<undefinedtype>)var11).L$0 = var14;
                  ((<undefinedtype>)var11).L$1 = var15;
                  ((<undefinedtype>)var11).label = 1;
                  var10 = var0.collect(var6, (Continuation)var11);
               } catch (AbortFlowException var8) {
                  var12 = var8;
                  var9 = var14;
                  var13 = var15;
                  break label57;
               }

               if (var10 == var5) {
                  return var5;
               }

               var9 = var14;
               break label46;
            }
         }

         FlowExceptions_commonKt.checkOwnership(var12, (FlowCollector)var13);
      }

      if (var9.element == NullSurrogateKt.NULL) {
         var10 = null;
      } else {
         var10 = var9.element;
      }

      return var10;
   }
}
