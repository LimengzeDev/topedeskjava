package kotlinx.coroutines.flow;

import java.util.concurrent.CancellationException;
import kotlin.ExceptionsKt;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.internal.StackTraceRecoveryKt;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000V\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001ah\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012B\u0010\u0003\u001a>\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0004¢\u0006\u0002\b\rø\u0001\u0000¢\u0006\u0002\u0010\u000e\u001a1\u0010\u000f\u001a\u0004\u0018\u00010\u0006\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005H\u0080@ø\u0001\u0000¢\u0006\u0002\u0010\u0011\u001a\u0019\u0010\u0012\u001a\u00020\u0013*\u00020\u00062\u0006\u0010\u0014\u001a\u00020\u0015H\u0002¢\u0006\u0002\b\u0016\u001a\u001b\u0010\u0017\u001a\u00020\u0013*\u00020\u00062\b\u0010\u0018\u001a\u0004\u0018\u00010\u0006H\u0002¢\u0006\u0002\b\u0019\u001ac\u0010\u001a\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012\b\b\u0002\u0010\u001b\u001a\u00020\u001c23\b\u0002\u0010\u001d\u001a-\b\u0001\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u001eø\u0001\u0000¢\u0006\u0002\u0010\u001f\u001a}\u0010 \u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012W\u0010\u001d\u001aS\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\u0013\u0012\u00110\u0006¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u001c¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\"\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00130\n\u0012\u0006\u0012\u0004\u0018\u00010\f0!¢\u0006\u0002\b\rø\u0001\u0000¢\u0006\u0002\u0010#\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006$"},
   d2 = {"catch", "Lkotlinx/coroutines/flow/Flow;", "T", "action", "Lkotlin/Function3;", "Lkotlinx/coroutines/flow/FlowCollector;", "", "Lkotlin/ParameterName;", "name", "cause", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "catchImpl", "collector", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isCancellationCause", "", "coroutineContext", "Lkotlin/coroutines/CoroutineContext;", "isCancellationCause$FlowKt__ErrorsKt", "isSameExceptionAs", "other", "isSameExceptionAs$FlowKt__ErrorsKt", "retry", "retries", "", "predicate", "Lkotlin/Function2;", "(Lkotlinx/coroutines/flow/Flow;JLkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "retryWhen", "Lkotlin/Function4;", "attempt", "(Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function4;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__ErrorsKt {
   public static final <T> Flow<T> catch(Flow<? extends T> var0, Function3<? super FlowCollector<? super T>, ? super Throwable, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function3 $action$inlined;
         final Flow $this_catch$inlined;

         public {
            this.$this_catch$inlined = var1;
            this.$action$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var8;
            label36: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var8 = var4;
                     break label36;
                  }
               }

               var8 = new ContinuationImpl(this, var2) {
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
                     return this.this$0.collect((FlowCollector)null, (Continuation)this);
                  }
               };
            }

            Object var5 = ((<undefinedtype>)var8).result;
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var8).label;
            <undefinedtype> var9;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var5);
                  return Unit.INSTANCE;
               }

               var1 = (FlowCollector)((<undefinedtype>)var8).L$1;
               var9 = (<undefinedtype>)((<undefinedtype>)var8).L$0;
               ResultKt.throwOnFailure(var5);
            } else {
               ResultKt.throwOnFailure(var5);
               Continuation var10 = (Continuation)var8;
               Flow var11 = this.$this_catch$inlined;
               ((<undefinedtype>)var8).L$0 = this;
               ((<undefinedtype>)var8).L$1 = var1;
               ((<undefinedtype>)var8).label = 1;
               var5 = FlowKt.catchImpl(var11, var1, (Continuation)var8);
               if (var5 == var6) {
                  return var6;
               }

               var9 = this;
            }

            Throwable var12 = (Throwable)var5;
            if (var12 != null) {
               Function3 var13 = var9.$action$inlined;
               ((<undefinedtype>)var8).L$0 = null;
               ((<undefinedtype>)var8).L$1 = null;
               ((<undefinedtype>)var8).label = 2;
               InlineMarker.mark(6);
               Object var7 = var13.invoke(var1, var12, var8);
               InlineMarker.mark(7);
               if (var7 == var6) {
                  return var6;
               }
            }

            return Unit.INSTANCE;
         }
      });
   }

   public static final <T> Object catchImpl(Flow<? extends T> var0, FlowCollector<? super T> var1, Continuation<? super Throwable> var2) {
      Object var16;
      label167: {
         if (var2 instanceof <undefinedtype>) {
            <undefinedtype> var4 = (<undefinedtype>)var2;
            if ((var4.label & Integer.MIN_VALUE) != 0) {
               var4.label += Integer.MIN_VALUE;
               var16 = var4;
               break label167;
            }
         }

         var16 = new ContinuationImpl(var2) {
            Object L$0;
            int label;
            Object result;

            public final Object invokeSuspend(Object var1) {
               this.result = var1;
               this.label |= Integer.MIN_VALUE;
               return FlowKt.catchImpl((Flow)null, (FlowCollector)null, (Continuation)this);
            }
         };
      }

      Object var17 = ((<undefinedtype>)var16).result;
      Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
      int var3 = ((<undefinedtype>)var16).label;
      if (var3 != 0) {
         if (var3 != 1) {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
         }

         Ref.ObjectRef var14 = (Ref.ObjectRef)((<undefinedtype>)var16).L$0;

         try {
            ResultKt.throwOnFailure(var17);
         } catch (Throwable var12) {
            Throwable var15 = (Throwable)var14.element;
            if (!isSameExceptionAs$FlowKt__ErrorsKt(var12, var15) && !isCancellationCause$FlowKt__ErrorsKt(var12, ((Continuation)var16).getContext())) {
               if (var15 == null) {
                  return var12;
               }

               if (var12 instanceof CancellationException) {
                  ExceptionsKt.addSuppressed(var15, var12);
                  throw var15;
               }

               ExceptionsKt.addSuppressed(var12, var15);
               throw var12;
            }

            throw var12;
         }
      } else {
         ResultKt.throwOnFailure(var17);
         Ref.ObjectRef var18 = new Ref.ObjectRef();

         Object var13;
         try {
            FlowCollector var6 = new FlowCollector(var1, var18) {
               final FlowCollector<T> $collector;
               final Ref.ObjectRef<Throwable> $fromDownstream;

               {
                  this.$collector = var1;
                  this.$fromDownstream = var2;
               }

               public final Object emit(T param1, Continuation<? super Unit> param2) {
                  // $FF: Couldn't be decompiled
               }
            };
            var1 = (FlowCollector)var6;
            ((<undefinedtype>)var16).L$0 = var18;
            ((<undefinedtype>)var16).label = 1;
            var13 = var0.collect(var1, (Continuation)var16);
         } finally {
            ;
         }

         if (var13 == var5) {
            return var5;
         }
      }

      return null;
   }

   private static final boolean isCancellationCause$FlowKt__ErrorsKt(Throwable var0, CoroutineContext var1) {
      Job var2 = (Job)var1.get((CoroutineContext.Key)Job.Key);
      return var2 != null && var2.isCancelled() ? isSameExceptionAs$FlowKt__ErrorsKt(var0, (Throwable)var2.getCancellationException()) : false;
   }

   private static final boolean isSameExceptionAs$FlowKt__ErrorsKt(Throwable var0, Throwable var1) {
      boolean var2;
      if (var1 != null) {
         if (DebugKt.getRECOVER_STACK_TRACES()) {
            var1 = StackTraceRecoveryKt.unwrapImpl(var1);
         }

         if (DebugKt.getRECOVER_STACK_TRACES()) {
            var0 = StackTraceRecoveryKt.unwrapImpl(var0);
         }

         if (Intrinsics.areEqual((Object)var1, (Object)var0)) {
            var2 = true;
            return var2;
         }
      }

      var2 = false;
      return var2;
   }

   public static final <T> Flow<T> retry(Flow<? extends T> var0, long var1, Function2<? super Throwable, ? super Continuation<? super Boolean>, ? extends Object> var3) {
      boolean var4;
      if (var1 > 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         return FlowKt.retryWhen(var0, (Function4)(new Function4<FlowCollector<? super T>, Throwable, Long, Continuation<? super Boolean>, Object>(var1, var3, (Continuation)null) {
            final Function2<Throwable, Continuation<? super Boolean>, Object> $predicate;
            final long $retries;
            long J$0;
            Object L$0;
            int label;

            {
               this.$retries = var1;
               this.$predicate = var3;
            }

            public final Object invoke(FlowCollector<? super T> var1, Throwable var2, long var3, Continuation<? super Boolean> var5) {
               Function4 var6 = new <anonymous constructor>(this.$retries, this.$predicate, var5);
               var6.L$0 = var2;
               var6.J$0 = var3;
               return var6.invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               boolean var3;
               label24: {
                  Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                  int var2 = this.label;
                  var3 = true;
                  if (var2 != 0) {
                     if (var2 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     ResultKt.throwOnFailure(var1);
                  } else {
                     ResultKt.throwOnFailure(var1);
                     Throwable var4 = (Throwable)this.L$0;
                     if (this.J$0 >= this.$retries) {
                        break label24;
                     }

                     Function2 var6 = this.$predicate;
                     this.label = 1;
                     Object var7 = var6.invoke(var4, this);
                     var1 = var7;
                     if (var7 == var5) {
                        return var5;
                     }
                  }

                  if ((Boolean)var1) {
                     return Boxing.boxBoolean(var3);
                  }
               }

               var3 = false;
               return Boxing.boxBoolean(var3);
            }
         }));
      } else {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Expected positive amount of retries, but had ", var1).toString());
      }
   }

   // $FF: synthetic method
   public static Flow retry$default(Flow var0, long var1, Function2 var3, int var4, Object var5) {
      if ((var4 & 1) != 0) {
         var1 = Long.MAX_VALUE;
      }

      if ((var4 & 2) != 0) {
         var3 = (Function2)(new Function2<Throwable, Continuation<? super Boolean>, Object>((Continuation)null) {
            int label;

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(var2));
            }

            public final Object invoke(Throwable var1, Continuation<? super Boolean> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  return Boxing.boxBoolean(true);
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         });
      }

      return FlowKt.retry(var0, var1, var3);
   }

   public static final <T> Flow<T> retryWhen(Flow<? extends T> var0, Function4<? super FlowCollector<? super T>, ? super Throwable, ? super Long, ? super Continuation<? super Boolean>, ? extends Object> var1) {
      return (Flow)(new Flow<T>(var0, var1) {
         final Function4 $predicate$inlined;
         final Flow $this_retryWhen$inlined;

         public {
            this.$this_retryWhen$inlined = var1;
            this.$predicate$inlined = var2;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var11;
            label37: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var6 = (<undefinedtype>)var2;
                  if ((var6.label & Integer.MIN_VALUE) != 0) {
                     var6.label += Integer.MIN_VALUE;
                     var11 = var6;
                     break label37;
                  }
               }

               var11 = new ContinuationImpl(this, var2) {
                  int I$0;
                  long J$0;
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

            Object var7 = ((<undefinedtype>)var11).result;
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var11).label;
            long var4;
            Throwable var8;
            Function4 var10;
            boolean var12;
            <undefinedtype> var13;
            Long var15;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var4 = ((<undefinedtype>)var11).J$0;
                  var8 = (Throwable)((<undefinedtype>)var11).L$2;
                  var1 = (FlowCollector)((<undefinedtype>)var11).L$1;
                  var13 = (<undefinedtype>)((<undefinedtype>)var11).L$0;
                  ResultKt.throwOnFailure(var7);
                  if (!(Boolean)var7) {
                     throw var8;
                  }

                  ++var4;
                  var12 = true;
                  if (!var12) {
                     return Unit.INSTANCE;
                  }
               } else {
                  var3 = ((<undefinedtype>)var11).I$0;
                  var4 = ((<undefinedtype>)var11).J$0;
                  var1 = (FlowCollector)((<undefinedtype>)var11).L$1;
                  var13 = (<undefinedtype>)((<undefinedtype>)var11).L$0;
                  ResultKt.throwOnFailure(var7);
                  var8 = (Throwable)var7;
                  if (var8 != null) {
                     var10 = var13.$predicate$inlined;
                     var15 = Boxing.boxLong(var4);
                     ((<undefinedtype>)var11).L$0 = var13;
                     ((<undefinedtype>)var11).L$1 = var1;
                     ((<undefinedtype>)var11).L$2 = var8;
                     ((<undefinedtype>)var11).J$0 = var4;
                     ((<undefinedtype>)var11).label = 2;
                     InlineMarker.mark(6);
                     var7 = var10.invoke(var1, var8, var15, var11);
                     InlineMarker.mark(7);
                     if (var7 == var9) {
                        return var9;
                     }

                     if (!(Boolean)var7) {
                        throw var8;
                     }

                     ++var4;
                     var12 = true;
                     if (!var12) {
                        return Unit.INSTANCE;
                     }
                  } else if (var3 == 0) {
                     return Unit.INSTANCE;
                  }
               }
            } else {
               ResultKt.throwOnFailure(var7);
               Continuation var14 = (Continuation)var11;
               var4 = 0L;
               var13 = this;
            }

            while(true) {
               Flow var16 = var13.$this_retryWhen$inlined;
               ((<undefinedtype>)var11).L$0 = var13;
               ((<undefinedtype>)var11).L$1 = var1;
               ((<undefinedtype>)var11).L$2 = null;
               ((<undefinedtype>)var11).J$0 = var4;
               ((<undefinedtype>)var11).I$0 = 0;
               ((<undefinedtype>)var11).label = 1;
               var7 = FlowKt.catchImpl(var16, var1, (Continuation)var11);
               if (var7 == var9) {
                  return var9;
               }

               var12 = false;
               var8 = (Throwable)var7;
               if (var8 != null) {
                  var10 = var13.$predicate$inlined;
                  var15 = Boxing.boxLong(var4);
                  ((<undefinedtype>)var11).L$0 = var13;
                  ((<undefinedtype>)var11).L$1 = var1;
                  ((<undefinedtype>)var11).L$2 = var8;
                  ((<undefinedtype>)var11).J$0 = var4;
                  ((<undefinedtype>)var11).label = 2;
                  InlineMarker.mark(6);
                  var7 = var10.invoke(var1, var8, var15, var11);
                  InlineMarker.mark(7);
                  if (var7 == var9) {
                     return var9;
                  }

                  if (!(Boolean)var7) {
                     throw var8;
                  }

                  ++var4;
                  var12 = true;
                  if (!var12) {
                     return Unit.INSTANCE;
                  }
               } else if (!var12) {
                  return Unit.INSTANCE;
               }
            }
         }
      });
   }
}
