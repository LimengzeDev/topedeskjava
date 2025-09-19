package kotlinx.coroutines.flow;

import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.flow.internal.SafeCollector;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000>\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u0010\u0010\u0000\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u0002H\u0000\u001as\u0010\u0003\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00022D\u0010\u0005\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006¢\u0006\u0002\b\r2\b\u0010\n\u001a\u0004\u0018\u00010\u0007H\u0082@ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000f\u001aj\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0011\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00112D\u0010\u0005\u001a@\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0002\u0012\u0015\u0012\u0013\u0018\u00010\u0007¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006¢\u0006\u0002\b\rø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001aS\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0011\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00112-\u0010\u0005\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014¢\u0006\u0002\b\rø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001aS\u0010\u0016\u001a\b\u0012\u0004\u0012\u0002H\u00040\u0011\"\u0004\b\u0000\u0010\u0004*\b\u0012\u0004\u0012\u0002H\u00040\u00112-\u0010\u0005\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00040\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0014¢\u0006\u0002\b\rø\u0001\u0000¢\u0006\u0002\u0010\u0015\u001as\u0010\u0017\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0011\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00040\u00112D\b\u0005\u0010\u0017\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u0002\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006¢\u0006\u0002\b\rH\u0086\bø\u0001\u0000¢\u0006\u0002\u0010\u0012\u001as\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00180\u0011\"\u0004\b\u0000\u0010\u0004\"\u0004\b\u0001\u0010\u0018*\b\u0012\u0004\u0012\u0002H\u00040\u00112D\b\u0005\u0010\u0017\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00180\u0002\u0012\u0013\u0012\u0011H\u0004¢\u0006\f\b\b\u0012\b\b\t\u0012\u0004\b\b(\u0019\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00010\u000b\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0006¢\u0006\u0002\b\rH\u0081\bø\u0001\u0000¢\u0006\u0002\u0010\u0012\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u001b"},
   d2 = {"ensureActive", "", "Lkotlinx/coroutines/flow/FlowCollector;", "invokeSafely", "T", "action", "Lkotlin/Function3;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "invokeSafely$FlowKt__EmittersKt", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/jvm/functions/Function3;Ljava/lang/Throwable;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onCompletion", "Lkotlinx/coroutines/flow/Flow;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "onEmpty", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "onStart", "transform", "R", "value", "unsafeTransform", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__EmittersKt {
   public static final void ensureActive(FlowCollector<?> var0) {
      if (var0 instanceof ThrowingCollector) {
         throw ((ThrowingCollector)var0).e;
      }
   }

   private static final <T> Object invokeSafely$FlowKt__EmittersKt(FlowCollector<? super T> var0, Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> var1, Throwable var2, Continuation<? super Unit> var3) {
      Object var5;
      label321: {
         if (var3 instanceof <undefinedtype>) {
            var5 = (<undefinedtype>)var3;
            if ((((<undefinedtype>)var5).label & Integer.MIN_VALUE) != 0) {
               ((<undefinedtype>)var5).label += Integer.MIN_VALUE;
               break label321;
            }
         }

         var5 = new ContinuationImpl(var3) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt__EmittersKt.invokeSafely$FlowKt__EmittersKt((FlowCollector)null, (Function3)null, (Throwable)null, (Continuation)this);
            }
         };
      }

      Object var6 = ((<undefinedtype>)var5).result;
      Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var4 = ((<undefinedtype>)var5).label;
      Throwable var10000;
      boolean var10001;
      Throwable var30;
      if (var4 != 0) {
         if (var4 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         var30 = (Throwable)((<undefinedtype>)var5).L$0;

         label299:
         try {
            ResultKt.throwOnFailure(var6);
            return Unit.INSTANCE;
         } catch (Throwable var24) {
            var10000 = var24;
            var10001 = false;
            break label299;
         }
      } else {
         label333: {
            ResultKt.throwOnFailure(var6);
            var30 = var2;

            try {
               ((<undefinedtype>)var5).L$0 = var2;
            } catch (Throwable var27) {
               var10000 = var27;
               var10001 = false;
               break label333;
            }

            var30 = var2;

            try {
               ((<undefinedtype>)var5).label = 1;
            } catch (Throwable var26) {
               var10000 = var26;
               var10001 = false;
               break label333;
            }

            var30 = var2;

            Object var29;
            try {
               var29 = var1.invoke(var0, var2, var5);
            } catch (Throwable var25) {
               var10000 = var25;
               var10001 = false;
               break label333;
            }

            if (var29 == var7) {
               return var7;
            }

            return Unit.INSTANCE;
         }
      }

      Throwable var28 = var10000;
      if (var30 != null && var30 != var28) {
         ExceptionsKt.addSuppressed(var28, var30);
      }

      throw var28;
   }

   public static final <T> Flow<T> onCompletion(Flow<? extends T> var0, Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function3 $action$inlined;
         final Flow $this_onCompletion$inlined;

         public {
            this.$this_onCompletion$inlined = var1;
            this.$action$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> param1, Continuation<? super Unit> param2) {
            // $FF: Couldn't be decompiled
         }
      });
   }

   public static final <T> Flow<T> onEmpty(Flow<? extends T> var0, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function2 $action$inlined;
         final Flow $this_onEmpty$inlined;

         public {
            this.$this_onEmpty$inlined = var1;
            this.$action$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var99;
            label1008: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var99 = var4;
                     break label1008;
                  }
               }

               var99 = new ContinuationImpl(this, var2) {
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

            Throwable var10000;
            SafeCollector var98;
            label1015: {
               SafeCollector var104;
               label1011: {
                  Object var7 = ((<undefinedtype>)var99).result;
                  Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var3 = ((<undefinedtype>)var99).label;
                  Ref.BooleanRef var5;
                  boolean var10001;
                  <undefinedtype> var101;
                  if (var3 != 0) {
                     if (var3 != 1) {
                        if (var3 != 2) {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        var104 = (SafeCollector)((<undefinedtype>)var99).L$0;
                        var98 = var104;

                        try {
                           ResultKt.throwOnFailure(var7);
                           break label1011;
                        } catch (Throwable var97) {
                           var10000 = var97;
                           var10001 = false;
                           break label1015;
                        }
                     }

                     var5 = (Ref.BooleanRef)((<undefinedtype>)var99).L$2;
                     var1 = (FlowCollector)((<undefinedtype>)var99).L$1;
                     var101 = (<undefinedtype>)((<undefinedtype>)var99).L$0;
                     ResultKt.throwOnFailure(var7);
                  } else {
                     ResultKt.throwOnFailure(var7);
                     Continuation var102 = (Continuation)var99;
                     var5 = new Ref.BooleanRef();
                     var5.element = true;
                     Flow var106 = this.$this_onEmpty$inlined;
                     FlowCollector var103 = (FlowCollector)(new FlowCollector(var5, var1) {
                        final Ref.BooleanRef $isEmpty;
                        final FlowCollector<T> $this_unsafeFlow;

                        {
                           this.$isEmpty = var1;
                           this.$this_unsafeFlow = var2;
                        }

                        public final Object emit(T var1, Continuation<? super Unit> var2) {
                           // $FF: Couldn't be decompiled
                        }
                     });
                     ((<undefinedtype>)var99).L$0 = this;
                     ((<undefinedtype>)var99).L$1 = var1;
                     ((<undefinedtype>)var99).L$2 = var5;
                     ((<undefinedtype>)var99).label = 1;
                     if (var106.collect(var103, (Continuation)var99) == var6) {
                        return var6;
                     }

                     var101 = this;
                  }

                  if (!var5.element) {
                     return Unit.INSTANCE;
                  }

                  var104 = new SafeCollector(var1, ((Continuation)var99).getContext());
                  var98 = var104;

                  Function2 var105;
                  try {
                     var105 = var101.$action$inlined;
                  } catch (Throwable var96) {
                     var10000 = var96;
                     var10001 = false;
                     break label1015;
                  }

                  var98 = var104;

                  try {
                     ((<undefinedtype>)var99).L$0 = var104;
                  } catch (Throwable var95) {
                     var10000 = var95;
                     var10001 = false;
                     break label1015;
                  }

                  var98 = var104;

                  try {
                     ((<undefinedtype>)var99).L$1 = null;
                  } catch (Throwable var94) {
                     var10000 = var94;
                     var10001 = false;
                     break label1015;
                  }

                  var98 = var104;

                  try {
                     ((<undefinedtype>)var99).L$2 = null;
                  } catch (Throwable var93) {
                     var10000 = var93;
                     var10001 = false;
                     break label1015;
                  }

                  var98 = var104;

                  try {
                     ((<undefinedtype>)var99).label = 2;
                  } catch (Throwable var92) {
                     var10000 = var92;
                     var10001 = false;
                     break label1015;
                  }

                  var98 = var104;

                  try {
                     InlineMarker.mark(6);
                  } catch (Throwable var91) {
                     var10000 = var91;
                     var10001 = false;
                     break label1015;
                  }

                  var98 = var104;

                  try {
                     var99 = var105.invoke(var104, var99);
                  } catch (Throwable var90) {
                     var10000 = var90;
                     var10001 = false;
                     break label1015;
                  }

                  var98 = var104;

                  try {
                     InlineMarker.mark(7);
                  } catch (Throwable var89) {
                     var10000 = var89;
                     var10001 = false;
                     break label1015;
                  }

                  if (var99 == var6) {
                     return var6;
                  }
               }

               var104.releaseIntercepted();
               return Unit.INSTANCE;
            }

            Throwable var100 = var10000;
            var98.releaseIntercepted();
            throw var100;
         }
      });
   }

   public static final <T> Flow<T> onStart(Flow<? extends T> var0, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var1, var0) {
         final Function2 $action$inlined;
         final Flow $this_onStart$inlined;

         public {
            this.$action$inlined = var1;
            this.$this_onStart$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var16;
            label161: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var16 = var4;
                     break label161;
                  }
               }

               var16 = new ContinuationImpl(this, var2) {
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

            Object var6 = ((<undefinedtype>)var16).result;
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var16).label;
            <undefinedtype> var5;
            FlowCollector var17;
            SafeCollector var22;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var6);
                  return Unit.INSTANCE;
               }

               SafeCollector var14 = (SafeCollector)((<undefinedtype>)var16).L$2;
               var17 = (FlowCollector)((<undefinedtype>)var16).L$1;
               var5 = (<undefinedtype>)((<undefinedtype>)var16).L$0;

               try {
                  ResultKt.throwOnFailure(var6);
               } catch (Throwable var13) {
                  var14.releaseIntercepted();
                  throw var13;
               }

               var22 = var14;
            } else {
               ResultKt.throwOnFailure(var6);
               Continuation var18 = (Continuation)var16;
               SafeCollector var19 = new SafeCollector(var1, ((Continuation)var16).getContext());

               Object var21;
               try {
                  Function2 var20 = this.$action$inlined;
                  ((<undefinedtype>)var16).L$0 = this;
                  ((<undefinedtype>)var16).L$1 = var1;
                  ((<undefinedtype>)var16).L$2 = var19;
                  ((<undefinedtype>)var16).label = 1;
                  InlineMarker.mark(6);
                  var21 = var20.invoke(var19, var16);
                  InlineMarker.mark(7);
               } finally {
                  ;
               }

               if (var21 == var7) {
                  return var7;
               }

               var5 = this;
               var22 = var19;
               var17 = var1;
            }

            var22.releaseIntercepted();
            Flow var15 = var5.$this_onStart$inlined;
            ((<undefinedtype>)var16).L$0 = null;
            ((<undefinedtype>)var16).L$1 = null;
            ((<undefinedtype>)var16).L$2 = null;
            ((<undefinedtype>)var16).label = 2;
            if (var15.collect(var17, (Continuation)var16) == var7) {
               return var7;
            } else {
               return Unit.INSTANCE;
            }
         }
      });
   }

   public static final <T, R> Flow<R> transform(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return FlowKt.flow((Function2)(new Function2<FlowCollector<? super R>, Continuation<? super Unit>, Object>(var0, var1, (Continuation)null) {
         final Flow<T> $this_transform;
         final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;
         private Object L$0;
         int label;

         public {
            this.$this_transform = var1;
            this.$transform = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$this_transform, this.$transform, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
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
               FlowCollector var4 = (FlowCollector)this.L$0;
               Flow var6 = this.$this_transform;
               FlowCollector var5 = (FlowCollector)(new FlowCollector(this.$transform, var4) {
                  final FlowCollector<R> $$this$flow;
                  final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

                  public {
                     this.$transform = var1;
                     this.$$this$flow = var2;
                  }

                  public final Object emit(T var1, Continuation<? super Unit> var2) {
                     // $FF: Couldn't be decompiled
                  }

                  public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                     // $FF: Couldn't be decompiled
                  }
               });
               Continuation var7 = (Continuation)this;
               this.label = 1;
               if (var6.collect(var5, var7) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }

         public final Object invokeSuspend$$forInline(Object var1) {
            FlowCollector var2 = (FlowCollector)this.L$0;
            Flow var4 = this.$this_transform;
            FlowCollector var3 = (FlowCollector)(new FlowCollector(this.$transform, var2) {
               final FlowCollector<R> $$this$flow;
               final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

               public {
                  this.$transform = var1;
                  this.$$this$flow = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }

               public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }
            });
            Continuation var5 = (Continuation)this;
            InlineMarker.mark(0);
            var4.collect(var3, var5);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      }));
   }

   public static final <T, R> Flow<R> unsafeTransform(Flow<? extends T> var0, Function3<? super FlowCollector<? super R>, ? super T, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (Flow)(new Flow<R>(var0, var1) {
         final Flow $this_unsafeTransform$inlined;
         final Function3 $transform$inlined;

         public {
            this.$this_unsafeTransform$inlined = var1;
            this.$transform$inlined = var2;
         }

         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            Object var3 = this.$this_unsafeTransform$inlined.collect((FlowCollector)(new FlowCollector(this.$transform$inlined, var1) {
               final FlowCollector<R> $this_unsafeFlow;
               final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

               public {
                  this.$transform = var1;
                  this.$this_unsafeFlow = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }

               public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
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
            var1 = (FlowCollector)(new FlowCollector(this.$transform$inlined, var1) {
               final FlowCollector<R> $this_unsafeFlow;
               final Function3<FlowCollector<? super R>, T, Continuation<? super Unit>, Object> $transform;

               public {
                  this.$transform = var1;
                  this.$this_unsafeFlow = var2;
               }

               public final Object emit(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }

               public final Object emit$$forInline(T var1, Continuation<? super Unit> var2) {
                  // $FF: Couldn't be decompiled
               }
            });
            InlineMarker.mark(0);
            var3.collect(var1, var2);
            InlineMarker.mark(1);
            return Unit.INSTANCE;
         }
      });
   }
}
