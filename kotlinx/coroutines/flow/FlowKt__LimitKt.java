package kotlinx.coroutines.flow;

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

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000F\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aV\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u000323\b\u0004\u0010\u0004\u001a-\b\u0001\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005H\u0080Hø\u0001\u0000¢\u0006\u0002\u0010\f\u001a$\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f\u001aH\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a+\u0010\u0012\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00132\u0006\u0010\b\u001a\u0002H\u0002H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u0014\u0010\u0015\u001a$\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u000e\u001a\u00020\u000f\u001aH\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0003\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00032\"\u0010\u0004\u001a\u001e\b\u0001\u0012\u0004\u0012\u0002H\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u0005ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001ap\u0010\u0018\u001a\b\u0012\u0004\u0012\u0002H\u00190\u0003\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u0019*\b\u0012\u0004\u0012\u0002H\u00020\u00032D\b\u0001\u0010\u001a\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00190\u0013\u0012\u0013\u0012\u0011H\u0002¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\t\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u001b¢\u0006\u0002\b\u001cø\u0001\u0000¢\u0006\u0002\u0010\u001d\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001e"},
   d2 = {"collectWhile", "", "T", "Lkotlinx/coroutines/flow/Flow;", "predicate", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "value", "Lkotlin/coroutines/Continuation;", "", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "drop", "count", "", "dropWhile", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "emitAbort", "Lkotlinx/coroutines/flow/FlowCollector;", "emitAbort$FlowKt__LimitKt", "(Lkotlinx/coroutines/flow/FlowCollector;Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "take", "takeWhile", "transformWhile", "R", "transform", "Lkotlin/Function3;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__LimitKt {
   public static final <T> Object collectWhile(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super Unit> var2) {
      Object var11;
      label45: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var11 = var4;
               break label45;
            }
         }

         var11 = new ContinuationImpl(var2) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt__LimitKt.collectWhile((Flow)null, (Function2)null, (Continuation)this);
            }
         };
      }

      Object var5 = ((<undefinedtype>)var11).result;
      Object var13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var11).label;
      Object var8;
      AbortFlowException var9;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var8 = (<undefinedtype>)((<undefinedtype>)var11).L$0;

         try {
            ResultKt.throwOnFailure(var5);
            return Unit.INSTANCE;
         } catch (AbortFlowException var6) {
            var9 = var6;
         }
      } else {
         label59: {
            ResultKt.throwOnFailure(var5);
            FlowCollector var10 = new FlowCollector<T>(var1) {
               final Function2<T, Continuation<? super Boolean>, Object> $predicate;

               public {
                  this.$predicate = var1;
               }

               public Object emit(T var1, Continuation<? super Unit> var2) {
                  Object var7;
                  label29: {
                     if (var2 instanceof <undefinedtype>) {
                        <undefinedtype> var4 = (<undefinedtype>)var2;
                        if ((var4.label & Integer.MIN_VALUE) != 0) {
                           var4.label += Integer.MIN_VALUE;
                           var7 = var4;
                           break label29;
                        }
                     }

                     var7 = new ContinuationImpl(this, var2) {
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

                  Object var8 = ((<undefinedtype>)var7).result;
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var7).label;
                  <undefinedtype> var6;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var6 = (<undefinedtype>)((<undefinedtype>)var7).L$0;
                     ResultKt.throwOnFailure(var8);
                     var7 = var8;
                  } else {
                     ResultKt.throwOnFailure(var8);
                     Function2 var9 = this.$predicate;
                     ((<undefinedtype>)var7).L$0 = this;
                     ((<undefinedtype>)var7).label = 1;
                     var7 = var9.invoke(var1, var7);
                     if (var7 == var5) {
                        return var5;
                     }

                     var6 = this;
                  }

                  if ((Boolean)var7) {
                     return Unit.INSTANCE;
                  } else {
                     throw new AbortFlowException((FlowCollector)var6);
                  }
               }

               public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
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
                  if ((Boolean)this.$predicate.invoke(var1, var2)) {
                     return Unit.INSTANCE;
                  } else {
                     throw new AbortFlowException((FlowCollector)this);
                  }
               }
            };

            try {
               FlowCollector var14 = (FlowCollector)var10;
               ((<undefinedtype>)var11).L$0 = var10;
               ((<undefinedtype>)var11).label = 1;
               var8 = var0.collect(var14, (Continuation)var11);
            } catch (AbortFlowException var7) {
               FlowCollector var12 = var10;
               var9 = var7;
               var8 = var12;
               break label59;
            }

            if (var8 == var13) {
               return var13;
            }

            return Unit.INSTANCE;
         }
      }

      FlowExceptions_commonKt.checkOwnership(var9, (FlowCollector)var8);
      return Unit.INSTANCE;
   }

   private static final <T> Object collectWhile$$forInline(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1, Continuation<? super Unit> var2) {
      FlowCollector var5 = new FlowCollector<T>(var1) {
         final Function2<T, Continuation<? super Boolean>, Object> $predicate;

         public {
            this.$predicate = var1;
         }

         public Object emit(T var1, Continuation<? super Unit> var2) {
            Object var7;
            label29: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var7 = var4;
                     break label29;
                  }
               }

               var7 = new ContinuationImpl(this, var2) {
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

            Object var8 = ((<undefinedtype>)var7).result;
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var7).label;
            <undefinedtype> var6;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var6 = (<undefinedtype>)((<undefinedtype>)var7).L$0;
               ResultKt.throwOnFailure(var8);
               var7 = var8;
            } else {
               ResultKt.throwOnFailure(var8);
               Function2 var9 = this.$predicate;
               ((<undefinedtype>)var7).L$0 = this;
               ((<undefinedtype>)var7).label = 1;
               var7 = var9.invoke(var1, var7);
               if (var7 == var5) {
                  return var5;
               }

               var6 = this;
            }

            if ((Boolean)var7) {
               return Unit.INSTANCE;
            } else {
               throw new AbortFlowException((FlowCollector)var6);
            }
         }

         public Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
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
            if ((Boolean)this.$predicate.invoke(var1, var2)) {
               return Unit.INSTANCE;
            } else {
               throw new AbortFlowException((FlowCollector)this);
            }
         }
      };

      try {
         FlowCollector var3 = (FlowCollector)var5;
         InlineMarker.mark(0);
         var0.collect(var3, var2);
         InlineMarker.mark(1);
      } catch (AbortFlowException var4) {
         FlowExceptions_commonKt.checkOwnership(var4, (FlowCollector)var5);
      }

      return Unit.INSTANCE;
   }

   public static final <T> Flow<T> drop(Flow<? extends T> var0, int var1) {
      boolean var2;
      if (var1 >= 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return (Flow)(new Flow<T>(var0, var1) {
            final int $count$inlined;
            final Flow $this_drop$inlined;

            public {
               this.$this_drop$inlined = var1;
               this.$count$inlined = var2;
            }

            public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
               Ref.IntRef var3 = new Ref.IntRef();
               Object var4 = this.$this_drop$inlined.collect((FlowCollector)(new FlowCollector(var3, this.$count$inlined, var1) {
                  final int $count;
                  final Ref.IntRef $skipped;
                  final FlowCollector<T> $this_unsafeFlow;

                  {
                     this.$skipped = var1;
                     this.$count = var2;
                     this.$this_unsafeFlow = var3;
                  }

                  public final Object emit(T var1, Continuation<? super Unit> var2) {
                     // $FF: Couldn't be decompiled
                  }
               }), var2);
               return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
            }
         });
      } else {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Drop count should be non-negative, but had ", var1).toString());
      }
   }

   public static final <T> Flow<T> dropWhile(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function2 $predicate$inlined;
         final Flow $this_dropWhile$inlined;

         public {
            this.$this_dropWhile$inlined = var1;
            this.$predicate$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Ref.BooleanRef var3 = new Ref.BooleanRef();
            Object var4 = this.$this_dropWhile$inlined.collect((FlowCollector)(new FlowCollector(var3, var1, this.$predicate$inlined) {
               final Ref.BooleanRef $matched;
               final Function2<T, Continuation<? super Boolean>, Object> $predicate;
               final FlowCollector<T> $this_unsafeFlow;

               {
                  this.$matched = var1;
                  this.$this_unsafeFlow = var2;
                  this.$predicate = var3;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }
            }), var2);
            return var4 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var4 : Unit.INSTANCE;
         }
      });
   }

   private static final <T> Object emitAbort$FlowKt__LimitKt(FlowCollector<? super T> var0, T var1, Continuation<? super Unit> var2) {
      Object var7;
      label23: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var7 = var4;
               break label23;
            }
         }

         var7 = new ContinuationImpl(var2) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt__LimitKt.emitAbort$FlowKt__LimitKt((FlowCollector)null, (Object)null, (Continuation)this);
            }
         };
      }

      Object var5 = ((<undefinedtype>)var7).result;
      Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var7).label;
      FlowCollector var8;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var8 = (FlowCollector)((<undefinedtype>)var7).L$0;
         ResultKt.throwOnFailure(var5);
      } else {
         ResultKt.throwOnFailure(var5);
         ((<undefinedtype>)var7).L$0 = var0;
         ((<undefinedtype>)var7).label = 1;
         var8 = var0;
         if (var0.emit(var1, (Continuation)var7) == var6) {
            return var6;
         }
      }

      throw new AbortFlowException(var8);
   }

   public static final <T> Flow<T> take(Flow<? extends T> var0, int var1) {
      boolean var2;
      if (var1 > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         return (Flow)(new Flow<T>(var0, var1) {
            final int $count$inlined;
            final Flow $this_take$inlined;

            public {
               this.$this_take$inlined = var1;
               this.$count$inlined = var2;
            }

            public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
               Object var4;
               label93: {
                  if (var2 instanceof <undefinedtype>) {
                     var4 = (<undefinedtype>)var2;
                     if ((((<undefinedtype>)var4).label & Integer.MIN_VALUE) != 0) {
                        ((<undefinedtype>)var4).label += Integer.MIN_VALUE;
                        break label93;
                     }
                  }

                  var4 = new ContinuationImpl(this, var2) {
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
                        return this.this$0.collect((FlowCollector)null, (Continuation)this);
                     }
                  };
               }

               Object var6 = ((<undefinedtype>)var4).result;
               Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var3 = ((<undefinedtype>)var4).label;
               AbortFlowException var10000;
               boolean var10001;
               FlowCollector var19;
               if (var3 != 0) {
                  if (var3 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var19 = (FlowCollector)((<undefinedtype>)var4).L$0;

                  try {
                     ResultKt.throwOnFailure(var6);
                     return Unit.INSTANCE;
                  } catch (AbortFlowException var9) {
                     var10000 = var9;
                     var10001 = false;
                  }
               } else {
                  label107: {
                     ResultKt.throwOnFailure(var6);
                     var2 = (Continuation)var4;
                     Ref.IntRef var8 = new Ref.IntRef();
                     var19 = var1;

                     Flow var20;
                     try {
                        var20 = this.$this_take$inlined;
                     } catch (AbortFlowException var16) {
                        var10000 = var16;
                        var10001 = false;
                        break label107;
                     }

                     var19 = var1;

                     FlowCollector var7;
                     try {
                        var7 = new FlowCollector() {
                           final Ref.IntRef $consumed;
                           final int $count;
                           final FlowCollector<T> $this_unsafeFlow;

                           {
                              this.$consumed = var1;
                              this.$count = var2;
                              this.$this_unsafeFlow = var3;
                           }

                           public final Object emit(T var1, Continuation<? super Unit> var2) {
                              // $FF: Couldn't be decompiled
                           }
                        };
                     } catch (AbortFlowException var15) {
                        var10000 = var15;
                        var10001 = false;
                        break label107;
                     }

                     var19 = var1;

                     try {
                        var7.<init>(var8, this.$count$inlined, var1);
                     } catch (AbortFlowException var14) {
                        var10000 = var14;
                        var10001 = false;
                        break label107;
                     }

                     var19 = var1;

                     try {
                        var7 = (FlowCollector)var7;
                     } catch (AbortFlowException var13) {
                        var10000 = var13;
                        var10001 = false;
                        break label107;
                     }

                     var19 = var1;

                     try {
                        ((<undefinedtype>)var4).L$0 = var1;
                     } catch (AbortFlowException var12) {
                        var10000 = var12;
                        var10001 = false;
                        break label107;
                     }

                     var19 = var1;

                     try {
                        ((<undefinedtype>)var4).label = 1;
                     } catch (AbortFlowException var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label107;
                     }

                     var19 = var1;

                     Object var18;
                     try {
                        var18 = var20.collect(var7, (Continuation)var4);
                     } catch (AbortFlowException var10) {
                        var10000 = var10;
                        var10001 = false;
                        break label107;
                     }

                     if (var18 == var5) {
                        return var5;
                     }

                     return Unit.INSTANCE;
                  }
               }

               AbortFlowException var17 = var10000;
               FlowExceptions_commonKt.checkOwnership(var17, var19);
               return Unit.INSTANCE;
            }
         });
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Requested element count ");
         var3.append(var1);
         var3.append(" should be positive");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   public static final <T> Flow<T> takeWhile(Flow<? extends T> var0, Function2<? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function2 $predicate$inlined;
         final Flow $this_takeWhile$inlined;

         public {
            this.$this_takeWhile$inlined = var1;
            this.$predicate$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var10;
            label45: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var10 = var4;
                     break label45;
                  }
               }

               var10 = new ContinuationImpl(this, var2) {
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
                     return this.this$0.collect((FlowCollector)null, (Continuation)this);
                  }
               };
            }

            Object var5 = ((<undefinedtype>)var10).result;
            Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var10).label;
            Object var9;
            AbortFlowException var11;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var9 = (<undefinedtype>)((<undefinedtype>)var10).L$0;

               try {
                  ResultKt.throwOnFailure(var5);
                  return Unit.INSTANCE;
               } catch (AbortFlowException var7) {
                  var11 = var7;
               }
            } else {
               label59: {
                  ResultKt.throwOnFailure(var5);
                  Continuation var13 = (Continuation)var10;
                  Flow var14 = this.$this_takeWhile$inlined;
                  var9 = new FlowCollector<T>(this.$predicate$inlined, var1) {
                     final Function2 $predicate$inlined;
                     final FlowCollector $this_unsafeFlow$inlined;

                     public {
                        this.$predicate$inlined = var1;
                        this.$this_unsafeFlow$inlined = var2;
                     }

                     public Object emit(T var1, Continuation<? super Unit> var2) {
                        Object var9;
                        label41: {
                           if (var2 instanceof <undefinedtype>) {
                              <undefinedtype> var5 = (<undefinedtype>)var2;
                              if ((var5.label & Integer.MIN_VALUE) != 0) {
                                 var5.label += Integer.MIN_VALUE;
                                 var9 = var5;
                                 break label41;
                              }
                           }

                           var9 = new ContinuationImpl(this, var2) {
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

                        boolean var3;
                        <undefinedtype> var8;
                        label36: {
                           Object var6 = ((<undefinedtype>)var9).result;
                           Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           int var4 = ((<undefinedtype>)var9).label;
                           var3 = true;
                           Object var10;
                           if (var4 != 0) {
                              if (var4 != 1) {
                                 if (var4 != 2) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var8 = (<undefinedtype>)((<undefinedtype>)var9).L$0;
                                 ResultKt.throwOnFailure(var6);
                                 break label36;
                              }

                              var10 = ((<undefinedtype>)var9).L$1;
                              var8 = (<undefinedtype>)((<undefinedtype>)var9).L$0;
                              ResultKt.throwOnFailure(var6);
                           } else {
                              ResultKt.throwOnFailure(var6);
                              Continuation var11 = (Continuation)var9;
                              Function2 var12 = this.$predicate$inlined;
                              ((<undefinedtype>)var9).L$0 = this;
                              ((<undefinedtype>)var9).L$1 = var1;
                              ((<undefinedtype>)var9).label = 1;
                              InlineMarker.mark(6);
                              var6 = var12.invoke(var1, var9);
                              InlineMarker.mark(7);
                              if (var6 == var7) {
                                 return var7;
                              }

                              var10 = var1;
                              var8 = this;
                           }

                           if ((Boolean)var6) {
                              FlowCollector var13 = var8.$this_unsafeFlow$inlined;
                              ((<undefinedtype>)var9).L$0 = var8;
                              ((<undefinedtype>)var9).L$1 = null;
                              ((<undefinedtype>)var9).label = 2;
                              if (var13.emit(var10, (Continuation)var9) == var7) {
                                 return var7;
                              }
                           } else {
                              var3 = false;
                           }
                        }

                        if (var3) {
                           return Unit.INSTANCE;
                        } else {
                           throw new AbortFlowException((FlowCollector)var8);
                        }
                     }
                  };

                  try {
                     FlowCollector var6 = (FlowCollector)var9;
                     ((<undefinedtype>)var10).L$0 = var9;
                     ((<undefinedtype>)var10).label = 1;
                     var10 = var14.collect(var6, (Continuation)var10);
                  } catch (AbortFlowException var8) {
                     var11 = var8;
                     break label59;
                  }

                  if (var10 == var12) {
                     return var12;
                  }

                  return Unit.INSTANCE;
               }
            }

            FlowExceptions_commonKt.checkOwnership(var11, (FlowCollector)var9);
            return Unit.INSTANCE;
         }
      });
   }

   public static final <T, R> Flow<R> transformWhile(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(var0, var1, (Continuation)null) {
         final Flow<T> $this_transformWhile;
         final Function3<FlowCollector<? super R>, T, Continuation<? super Boolean>, Object> $transform;
         private Object L$0;
         int label;

         {
            this.$this_transformWhile = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_transformWhile, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            AbortFlowException var10;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               <undefinedtype> var4 = (<undefinedtype>)this.L$0;

               try {
                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               } catch (AbortFlowException var7) {
                  var10 = var7;
                  var1 = var4;
               }
            } else {
               label48: {
                  ResultKt.throwOnFailure(var1);
                  FlowCollector var9 = (FlowCollector)this.L$0;
                  Flow var11 = this.$this_transformWhile;
                  var1 = new FlowCollector<T>(this.$transform, var9) {
                     final FlowCollector $$this$flow$inlined;
                     final Function3 $transform$inlined;

                     public {
                        this.$transform$inlined = var1;
                        this.$$this$flow$inlined = var2;
                     }

                     public Object emit(T var1, Continuation<? super Unit> var2) {
                        Object var7;
                        label29: {
                           if (var2 instanceof <undefinedtype>) {
                              <undefinedtype> var4 = (<undefinedtype>)var2;
                              if ((var4.label & Integer.MIN_VALUE) != 0) {
                                 var4.label += Integer.MIN_VALUE;
                                 var7 = var4;
                                 break label29;
                              }
                           }

                           var7 = new ContinuationImpl(this, var2) {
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

                        Object var9 = ((<undefinedtype>)var7).result;
                        Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        int var3 = ((<undefinedtype>)var7).label;
                        <undefinedtype> var8;
                        if (var3 != 0) {
                           if (var3 != 1) {
                              throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                           }

                           var8 = (<undefinedtype>)((<undefinedtype>)var7).L$0;
                           ResultKt.throwOnFailure(var9);
                           var1 = var9;
                        } else {
                           ResultKt.throwOnFailure(var9);
                           Continuation var10 = (Continuation)var7;
                           Function3 var11 = this.$transform$inlined;
                           FlowCollector var6 = this.$$this$flow$inlined;
                           ((<undefinedtype>)var7).L$0 = this;
                           ((<undefinedtype>)var7).label = 1;
                           InlineMarker.mark(6);
                           var1 = var11.invoke(var6, var1, var7);
                           InlineMarker.mark(7);
                           if (var1 == var5) {
                              return var5;
                           }

                           var8 = this;
                        }

                        if ((Boolean)var1) {
                           return Unit.INSTANCE;
                        } else {
                           throw new AbortFlowException((FlowCollector)var8);
                        }
                     }
                  };

                  Object var12;
                  try {
                     FlowCollector var5 = (FlowCollector)var1;
                     Continuation var6 = (Continuation)this;
                     this.L$0 = var1;
                     this.label = 1;
                     var12 = var11.collect(var5, var6);
                  } catch (AbortFlowException var8) {
                     var10 = var8;
                     break label48;
                  }

                  if (var12 == var3) {
                     return var3;
                  }

                  return Unit.INSTANCE;
               }
            }

            FlowExceptions_commonKt.checkOwnership(var10, (FlowCollector)var1);
            return Unit.INSTANCE;
         }
      }));
   }
}
