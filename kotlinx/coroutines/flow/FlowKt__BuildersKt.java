package kotlinx.coroutines.flow;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.IntIterator;
import kotlin.collections.LongIterator;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.ranges.IntRange;
import kotlin.ranges.LongRange;
import kotlin.sequences.Sequence;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProducerScope;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000f\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\u0010\u0015\n\u0002\u0010\t\n\u0002\u0010\u0016\n\u0002\u0010\u001c\n\u0002\u0010(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001aK\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\n\u001aK\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0005\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\n\u001a\u0012\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002\u001aK\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022/\b\u0001\u0010\u0003\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0004¢\u0006\u0002\b\tø\u0001\u0000¢\u0006\u0002\u0010\n\u001a\u001f\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0010\u001a\u0002H\u0002¢\u0006\u0002\u0010\u0011\u001a+\u0010\u000f\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0012\u0010\u0012\u001a\n\u0012\u0006\b\u0001\u0012\u0002H\u00020\u0013\"\u0002H\u0002¢\u0006\u0002\u0010\u0014\u001a\u001e\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0016H\u0007\u001a!\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0013¢\u0006\u0002\u0010\u0014\u001a\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001*\u00020\u0018\u001a\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00190\u0001*\u00020\u001a\u001a\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u001b\u001a\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u001c\u001a\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0001*\u00020\u001d\u001a\u0010\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00190\u0001*\u00020\u001e\u001a\u001c\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u001f\u001a6\u0010\u0015\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\u0018\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u0006\u0012\u0006\u0012\u0004\u0018\u00010\b0 H\u0007ø\u0001\u0000¢\u0006\u0002\u0010!\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\""},
   d2 = {"callbackFlow", "Lkotlinx/coroutines/flow/Flow;", "T", "block", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/Flow;", "channelFlow", "emptyFlow", "flow", "Lkotlinx/coroutines/flow/FlowCollector;", "flowOf", "value", "(Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "elements", "", "([Ljava/lang/Object;)Lkotlinx/coroutines/flow/Flow;", "asFlow", "Lkotlin/Function0;", "", "", "", "", "", "", "Lkotlin/ranges/IntRange;", "Lkotlin/ranges/LongRange;", "Lkotlin/sequences/Sequence;", "Lkotlin/Function1;", "(Lkotlin/jvm/functions/Function1;)Lkotlinx/coroutines/flow/Flow;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__BuildersKt {
   public static final <T> Flow<T> asFlow(Iterable<? extends T> var0) {
      return (Flow)(new Flow<T>(var0) {
         final Iterable $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var7;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var7 = var4;
                     break label28;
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
                     return this.this$0.collect((FlowCollector)null, (Continuation)this);
                  }
               };
            }

            Object var6 = ((<undefinedtype>)var7).result;
            Object var5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var7).label;
            Iterator var8;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var8 = (Iterator)((<undefinedtype>)var7).L$1;
               var1 = (FlowCollector)((<undefinedtype>)var7).L$0;
               ResultKt.throwOnFailure(var6);
            } else {
               ResultKt.throwOnFailure(var6);
               Continuation var9 = (Continuation)var7;
               var8 = this.$this_asFlow$inlined.iterator();
            }

            do {
               if (!var8.hasNext()) {
                  return Unit.INSTANCE;
               }

               var6 = var8.next();
               ((<undefinedtype>)var7).L$0 = var1;
               ((<undefinedtype>)var7).L$1 = var8;
               ((<undefinedtype>)var7).label = 1;
            } while(var1.emit(var6, (Continuation)var7) != var5);

            return var5;
         }
      });
   }

   public static final <T> Flow<T> asFlow(Iterator<? extends T> var0) {
      return (Flow)(new Flow<T>(var0) {
         final Iterator $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var8;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var8 = var4;
                     break label28;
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
            Iterator var7;
            FlowCollector var9;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var7 = (Iterator)((<undefinedtype>)var8).L$1;
               var9 = (FlowCollector)((<undefinedtype>)var8).L$0;
               ResultKt.throwOnFailure(var5);
            } else {
               ResultKt.throwOnFailure(var5);
               Continuation var10 = (Continuation)var8;
               Iterator var11 = this.$this_asFlow$inlined;
               var9 = var1;
               var7 = var11;
            }

            do {
               if (!var7.hasNext()) {
                  return Unit.INSTANCE;
               }

               var5 = var7.next();
               ((<undefinedtype>)var8).L$0 = var9;
               ((<undefinedtype>)var8).L$1 = var7;
               ((<undefinedtype>)var8).label = 1;
            } while(var9.emit(var5, (Continuation)var8) != var6);

            return var6;
         }
      });
   }

   public static final <T> Flow<T> asFlow(Function0<? extends T> var0) {
      return (Flow)(new Flow<T>(var0) {
         final Function0 $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var3 = var1.emit(this.$this_asFlow$inlined.invoke(), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T> Flow<T> asFlow(Function1<? super Continuation<? super T>, ? extends Object> var0) {
      return (Flow)(new Flow<T>(var0) {
         final Function1 $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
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

            Object var8 = ((<undefinedtype>)var7).result;
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var7).label;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var8);
                  return Unit.INSTANCE;
               }

               var1 = (FlowCollector)((<undefinedtype>)var7).L$0;
               ResultKt.throwOnFailure(var8);
            } else {
               ResultKt.throwOnFailure(var8);
               Continuation var9 = (Continuation)var7;
               Function1 var10 = this.$this_asFlow$inlined;
               ((<undefinedtype>)var7).L$0 = var1;
               ((<undefinedtype>)var7).label = 1;
               InlineMarker.mark(6);
               Object var5 = var10.invoke(var7);
               InlineMarker.mark(7);
               var8 = var5;
               if (var5 == var6) {
                  return var6;
               }
            }

            ((<undefinedtype>)var7).L$0 = null;
            ((<undefinedtype>)var7).label = 2;
            if (var1.emit(var8, (Continuation)var7) == var6) {
               return var6;
            } else {
               return Unit.INSTANCE;
            }
         }
      });
   }

   public static final Flow<Integer> asFlow(IntRange var0) {
      return (Flow)(new Flow<Integer>(var0) {
         final IntRange $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super Integer> var1, Continuation<? super Unit> var2) {
            Object var8;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var8 = var4;
                     break label28;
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
            Iterator var7;
            FlowCollector var9;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var7 = (Iterator)((<undefinedtype>)var8).L$1;
               var9 = (FlowCollector)((<undefinedtype>)var8).L$0;
               ResultKt.throwOnFailure(var5);
            } else {
               ResultKt.throwOnFailure(var5);
               Continuation var10 = (Continuation)var8;
               Iterator var11 = ((Iterable)this.$this_asFlow$inlined).iterator();
               var9 = var1;
               var7 = var11;
            }

            Integer var12;
            do {
               if (!var7.hasNext()) {
                  return Unit.INSTANCE;
               }

               var12 = Boxing.boxInt(((IntIterator)var7).nextInt());
               ((<undefinedtype>)var8).L$0 = var9;
               ((<undefinedtype>)var8).L$1 = var7;
               ((<undefinedtype>)var8).label = 1;
            } while(var9.emit(var12, (Continuation)var8) != var6);

            return var6;
         }
      });
   }

   public static final Flow<Long> asFlow(LongRange var0) {
      return (Flow)(new Flow<Long>(var0) {
         final LongRange $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super Long> var1, Continuation<? super Unit> var2) {
            Object var8;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var8 = var4;
                     break label28;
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
            Iterator var7;
            FlowCollector var9;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var7 = (Iterator)((<undefinedtype>)var8).L$1;
               var9 = (FlowCollector)((<undefinedtype>)var8).L$0;
               ResultKt.throwOnFailure(var5);
            } else {
               ResultKt.throwOnFailure(var5);
               Continuation var10 = (Continuation)var8;
               Iterator var11 = ((Iterable)this.$this_asFlow$inlined).iterator();
               var9 = var1;
               var7 = var11;
            }

            Long var12;
            do {
               if (!var7.hasNext()) {
                  return Unit.INSTANCE;
               }

               var12 = Boxing.boxLong(((LongIterator)var7).nextLong());
               ((<undefinedtype>)var8).L$0 = var9;
               ((<undefinedtype>)var8).L$1 = var7;
               ((<undefinedtype>)var8).label = 1;
            } while(var9.emit(var12, (Continuation)var8) != var6);

            return var6;
         }
      });
   }

   public static final <T> Flow<T> asFlow(Sequence<? extends T> var0) {
      return (Flow)(new Flow<T>(var0) {
         final Sequence $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var8;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var4 = (<undefinedtype>)var2;
                  if ((var4.label & Integer.MIN_VALUE) != 0) {
                     var4.label += Integer.MIN_VALUE;
                     var8 = var4;
                     break label28;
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
            Iterator var7;
            FlowCollector var9;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var7 = (Iterator)((<undefinedtype>)var8).L$1;
               var9 = (FlowCollector)((<undefinedtype>)var8).L$0;
               ResultKt.throwOnFailure(var5);
            } else {
               ResultKt.throwOnFailure(var5);
               Continuation var10 = (Continuation)var8;
               Iterator var11 = this.$this_asFlow$inlined.iterator();
               var9 = var1;
               var7 = var11;
            }

            do {
               if (!var7.hasNext()) {
                  return Unit.INSTANCE;
               }

               var5 = var7.next();
               ((<undefinedtype>)var8).L$0 = var9;
               ((<undefinedtype>)var8).L$1 = var7;
               ((<undefinedtype>)var8).label = 1;
            } while(var9.emit(var5, (Continuation)var8) != var6);

            return var6;
         }
      });
   }

   public static final Flow<Integer> asFlow(int[] var0) {
      return (Flow)(new Flow<Integer>(var0) {
         final int[] $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super Integer> var1, Continuation<? super Unit> var2) {
            Object var9;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var6 = (<undefinedtype>)var2;
                  if ((var6.label & Integer.MIN_VALUE) != 0) {
                     var6.label += Integer.MIN_VALUE;
                     var9 = var6;
                     break label28;
                  }
               }

               var9 = new ContinuationImpl(this, var2) {
                  int I$0;
                  int I$1;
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

            Object var8 = ((<undefinedtype>)var9).result;
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var9).label;
            int var4;
            int[] var10;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = ((<undefinedtype>)var9).I$1;
               var3 = ((<undefinedtype>)var9).I$0;
               var10 = (int[])((<undefinedtype>)var9).L$1;
               var1 = (FlowCollector)((<undefinedtype>)var9).L$0;
               ResultKt.throwOnFailure(var8);
            } else {
               ResultKt.throwOnFailure(var8);
               Continuation var11 = (Continuation)var9;
               var10 = this.$this_asFlow$inlined;
               var3 = 0;
               var4 = var10.length;
            }

            Integer var12;
            do {
               if (var3 >= var4) {
                  return Unit.INSTANCE;
               }

               int var5 = var10[var3];
               ++var3;
               var12 = Boxing.boxInt(var5);
               ((<undefinedtype>)var9).L$0 = var1;
               ((<undefinedtype>)var9).L$1 = var10;
               ((<undefinedtype>)var9).I$0 = var3;
               ((<undefinedtype>)var9).I$1 = var4;
               ((<undefinedtype>)var9).label = 1;
            } while(var1.emit(var12, (Continuation)var9) != var7);

            return var7;
         }
      });
   }

   public static final Flow<Long> asFlow(long[] var0) {
      return (Flow)(new Flow<Long>(var0) {
         final long[] $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super Long> var1, Continuation<? super Unit> var2) {
            Object var11;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var7 = (<undefinedtype>)var2;
                  if ((var7.label & Integer.MIN_VALUE) != 0) {
                     var7.label += Integer.MIN_VALUE;
                     var11 = var7;
                     break label28;
                  }
               }

               var11 = new ContinuationImpl(this, var2) {
                  int I$0;
                  int I$1;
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

            Object var8 = ((<undefinedtype>)var11).result;
            Object var9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var11).label;
            int var4;
            long[] var10;
            FlowCollector var12;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = ((<undefinedtype>)var11).I$1;
               var3 = ((<undefinedtype>)var11).I$0;
               var10 = (long[])((<undefinedtype>)var11).L$1;
               var12 = (FlowCollector)((<undefinedtype>)var11).L$0;
               ResultKt.throwOnFailure(var8);
            } else {
               ResultKt.throwOnFailure(var8);
               Continuation var13 = (Continuation)var11;
               long[] var14 = this.$this_asFlow$inlined;
               var3 = 0;
               var4 = var14.length;
               var12 = var1;
               var10 = var14;
            }

            Long var15;
            do {
               if (var3 >= var4) {
                  return Unit.INSTANCE;
               }

               long var5 = var10[var3];
               ++var3;
               var15 = Boxing.boxLong(var5);
               ((<undefinedtype>)var11).L$0 = var12;
               ((<undefinedtype>)var11).L$1 = var10;
               ((<undefinedtype>)var11).I$0 = var3;
               ((<undefinedtype>)var11).I$1 = var4;
               ((<undefinedtype>)var11).label = 1;
            } while(var12.emit(var15, (Continuation)var11) != var9);

            return var9;
         }
      });
   }

   public static final <T> Flow<T> asFlow(T[] var0) {
      return (Flow)(new Flow<T>(var0) {
         final Object[] $this_asFlow$inlined;

         public {
            this.$this_asFlow$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var9;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var5 = (<undefinedtype>)var2;
                  if ((var5.label & Integer.MIN_VALUE) != 0) {
                     var5.label += Integer.MIN_VALUE;
                     var9 = var5;
                     break label28;
                  }
               }

               var9 = new ContinuationImpl(this, var2) {
                  int I$0;
                  int I$1;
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

            Object var6 = ((<undefinedtype>)var9).result;
            Object var7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var9).label;
            int var4;
            Object[] var8;
            FlowCollector var10;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = ((<undefinedtype>)var9).I$1;
               var3 = ((<undefinedtype>)var9).I$0;
               var8 = (Object[])((<undefinedtype>)var9).L$1;
               var10 = (FlowCollector)((<undefinedtype>)var9).L$0;
               ResultKt.throwOnFailure(var6);
            } else {
               ResultKt.throwOnFailure(var6);
               Continuation var11 = (Continuation)var9;
               Object[] var12 = this.$this_asFlow$inlined;
               var3 = 0;
               var4 = var12.length;
               var10 = var1;
               var8 = var12;
            }

            do {
               if (var3 >= var4) {
                  return Unit.INSTANCE;
               }

               var6 = var8[var3];
               ++var3;
               ((<undefinedtype>)var9).L$0 = var10;
               ((<undefinedtype>)var9).L$1 = var8;
               ((<undefinedtype>)var9).I$0 = var3;
               ((<undefinedtype>)var9).I$1 = var4;
               ((<undefinedtype>)var9).label = 1;
            } while(var10.emit(var6, (Continuation)var9) != var7);

            return var7;
         }
      });
   }

   public static final <T> Flow<T> callbackFlow(Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> var0) {
      return (Flow)(new CallbackFlowBuilder(var0, (CoroutineContext)null, 0, (BufferOverflow)null, 14, (DefaultConstructorMarker)null));
   }

   public static final <T> Flow<T> channelFlow(Function2<? super ProducerScope<? super T>, ? super Continuation<? super Unit>, ? extends Object> var0) {
      return (Flow)(new ChannelFlowBuilder(var0, (CoroutineContext)null, 0, (BufferOverflow)null, 14, (DefaultConstructorMarker)null));
   }

   public static final <T> Flow<T> emptyFlow() {
      return (Flow)EmptyFlow.INSTANCE;
   }

   public static final <T> Flow<T> flow(Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var0) {
      return (Flow)(new SafeFlow(var0));
   }

   public static final <T> Flow<T> flowOf(T var0) {
      return (Flow)(new Flow<T>(var0) {
         final Object $value$inlined;

         public {
            this.$value$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var3 = var1.emit(this.$value$inlined, var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }

   public static final <T> Flow<T> flowOf(T... var0) {
      return (Flow)(new Flow<T>(var0) {
         final Object[] $elements$inlined;

         public {
            this.$elements$inlined = var1;
         }

         public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
            Object var8;
            label28: {
               if (var2 instanceof <undefinedtype>) {
                  <undefinedtype> var5 = (<undefinedtype>)var2;
                  if ((var5.label & Integer.MIN_VALUE) != 0) {
                     var5.label += Integer.MIN_VALUE;
                     var8 = var5;
                     break label28;
                  }
               }

               var8 = new ContinuationImpl(this, var2) {
                  int I$0;
                  int I$1;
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

            Object var7 = ((<undefinedtype>)var8).result;
            Object var6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var3 = ((<undefinedtype>)var8).label;
            int var4;
            <undefinedtype> var9;
            if (var3 != 0) {
               if (var3 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               var4 = ((<undefinedtype>)var8).I$1;
               var3 = ((<undefinedtype>)var8).I$0;
               var1 = (FlowCollector)((<undefinedtype>)var8).L$1;
               var9 = (<undefinedtype>)((<undefinedtype>)var8).L$0;
               ResultKt.throwOnFailure(var7);
            } else {
               ResultKt.throwOnFailure(var7);
               Continuation var10 = (Continuation)var8;
               var4 = this.$elements$inlined.length;
               var9 = this;
               var3 = 0;
            }

            do {
               if (var3 >= var4) {
                  return Unit.INSTANCE;
               }

               var7 = var9.$elements$inlined[var3];
               ++var3;
               ((<undefinedtype>)var8).L$0 = var9;
               ((<undefinedtype>)var8).L$1 = var1;
               ((<undefinedtype>)var8).I$0 = var3;
               ((<undefinedtype>)var8).I$1 = var4;
               ((<undefinedtype>)var8).label = 1;
            } while(var1.emit(var7, (Continuation)var8) != var6);

            return var6;
         }
      });
   }
}
