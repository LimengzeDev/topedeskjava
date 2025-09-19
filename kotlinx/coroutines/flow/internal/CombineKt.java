package kotlinx.coroutines.flow.internal;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.ArraysKt;
import kotlin.collections.IndexedValue;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableJob;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.channels.ChannelKt;
import kotlinx.coroutines.channels.ChannelResult;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.channels.SendChannel;
import kotlinx.coroutines.channels.SendChannel.DefaultImpls;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.internal.ThreadContextKt;

@Metadata(
   d1 = {"\u0000>\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\u001an\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0003\"\u0004\b\u0001\u0010\u0004\"\u0004\b\u0002\u0010\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00030\u00012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u0002H\u00040\u00012(\u0010\u0007\u001a$\b\u0001\u0012\u0004\u0012\u0002H\u0003\u0012\u0004\u0012\u0002H\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\bH\u0000ø\u0001\u0000¢\u0006\u0002\u0010\u000b\u001a\u0090\u0001\u0010\f\u001a\u00020\r\"\u0004\b\u0000\u0010\u0002\"\u0004\b\u0001\u0010\u000e*\b\u0012\u0004\u0012\u0002H\u00020\u000f2\u0014\u0010\u0010\u001a\u0010\u0012\f\b\u0001\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u00010\u00112\u0016\u0010\u0012\u001a\u0012\u0012\u000e\u0012\f\u0012\u0006\u0012\u0004\u0018\u0001H\u000e\u0018\u00010\u00110\u001329\u0010\u0007\u001a5\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u000e0\u0011\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\t\u0012\u0006\u0012\u0004\u0018\u00010\n0\b¢\u0006\u0002\b\u0014H\u0081@ø\u0001\u0000¢\u0006\u0002\u0010\u0015*\u001c\b\u0002\u0010\u0016\"\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u00172\n\u0012\u0006\u0012\u0004\u0018\u00010\n0\u0017\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\u0018"},
   d2 = {"zipImpl", "Lkotlinx/coroutines/flow/Flow;", "R", "T1", "T2", "flow", "flow2", "transform", "Lkotlin/Function3;", "Lkotlin/coroutines/Continuation;", "", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function3;)Lkotlinx/coroutines/flow/Flow;", "combineInternal", "", "T", "Lkotlinx/coroutines/flow/FlowCollector;", "flows", "", "arrayFactory", "Lkotlin/Function0;", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/FlowCollector;[Lkotlinx/coroutines/flow/Flow;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function3;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Update", "Lkotlin/collections/IndexedValue;", "kotlinx-coroutines-core"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class CombineKt {
   public static final <R, T> Object combineInternal(FlowCollector<? super R> var0, Flow<? extends T>[] var1, Function0<T[]> var2, Function3<? super FlowCollector<? super R>, ? super T[], ? super Continuation<? super Unit>, ? extends Object> var3, Continuation<? super Unit> var4) {
      Object var5 = FlowCoroutineKt.flowScope((Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var2, var3, var0, (Continuation)null) {
         final Function0<T[]> $arrayFactory;
         final Flow<T>[] $flows;
         final FlowCollector<R> $this_combineInternal;
         final Function3<FlowCollector<? super R>, T[], Continuation<? super Unit>, Object> $transform;
         int I$0;
         int I$1;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            this.$flows = var1;
            this.$arrayFactory = var2;
            this.$transform = var3;
            this.$this_combineInternal = var4;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            int var3 = 0;
            int var4 = 2;
            int var5;
            int var6;
            Object[] var8;
            byte[] var9;
            Continuation var10;
            Channel var14;
            <undefinedtype> var15;
            byte var17;
            <undefinedtype> var18;
            Object[] var19;
            Channel var20;
            Object var23;
            IndexedValue var25;
            Object var27;
            if (var2 != 0) {
               if (var2 != 1) {
                  Channel var7;
                  if (var2 != 2) {
                     if (var2 != 3) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }

                     var3 = this.I$1;
                     var2 = this.I$0;
                     var9 = (byte[])this.L$2;
                     var7 = (Channel)this.L$1;
                     var8 = (Object[])this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var14 = var7;
                     var18 = this;
                     var4 = 2;
                  } else {
                     var3 = this.I$1;
                     var2 = this.I$0;
                     var9 = (byte[])this.L$2;
                     var7 = (Channel)this.L$1;
                     var8 = (Object[])this.L$0;
                     ResultKt.throwOnFailure(var1);
                     var14 = var7;
                     var18 = this;
                  }

                  var5 = (byte)(var3 + 1);
                  var10 = (Continuation)var18;
                  var18.L$0 = var8;
                  var18.L$1 = var14;
                  var18.L$2 = var9;
                  var18.I$0 = var2;
                  var18.I$1 = var5;
                  var18.label = 1;
                  var23 = var14.receiveCatching-JP2dKIU(var10);
                  if (var23 == var12) {
                     return var12;
                  }

                  var19 = var8;
                  var20 = var14;
                  var3 = var2;
                  var15 = var18;
                  var2 = var5;
                  var25 = (IndexedValue)ChannelResult.getOrNull-impl(var23);
                  var5 = var3;
                  if (var25 == null) {
                     return Unit.INSTANCE;
                  }

                  var6 = var25.getIndex();
                  var27 = var8[var6];
                  var8[var6] = var25.getValue();
                  var3 = var3;
                  if (var27 == NullSurrogateKt.UNINITIALIZED) {
                     var3 = var5 - 1;
                  }
               } else {
                  var2 = this.I$1;
                  var3 = this.I$0;
                  var9 = (byte[])this.L$2;
                  var20 = (Channel)this.L$1;
                  var19 = (Object[])this.L$0;
                  ResultKt.throwOnFailure(var1);
                  var23 = ((ChannelResult)var1).unbox-impl();
                  var15 = this;
                  var25 = (IndexedValue)ChannelResult.getOrNull-impl(var23);
                  var5 = var3;
                  if (var25 == null) {
                     return Unit.INSTANCE;
                  }

                  var6 = var25.getIndex();
                  var27 = var19[var6];
                  var19[var6] = var25.getValue();
                  var3 = var3;
                  if (var27 == NullSurrogateKt.UNINITIALIZED) {
                     var3 = var5 - 1;
                  }
               }
            } else {
               ResultKt.throwOnFailure(var1);
               CoroutineScope var21 = (CoroutineScope)this.L$0;
               var5 = this.$flows.length;
               if (var5 == 0) {
                  return Unit.INSTANCE;
               }

               var8 = new Object[var5];
               ArraysKt.fill$default(var8, NullSurrogateKt.UNINITIALIZED, 0, 0, 6, (Object)null);
               Channel var22 = ChannelKt.Channel$default(var5, (BufferOverflow)null, (Function1)null, 6, (Object)null);
               AtomicInteger var16 = new AtomicInteger(var5);

               for(var2 = 0; var2 < var5; ++var2) {
                  BuildersKt.launch$default(var21, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this.$flows, var2, var16, var22, (Continuation)null) {
                     final Flow<T>[] $flows;
                     final int $i;
                     final AtomicInteger $nonClosed;
                     final Channel<IndexedValue<Object>> $resultChannel;
                     int label;

                     {
                        this.$flows = var1;
                        this.$i = var2;
                        this.$nonClosed = var3;
                        this.$resultChannel = var4;
                     }

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        return (Continuation)(new <anonymous constructor>(this.$flows, this.$i, this.$nonClosed, this.$resultChannel, var2));
                     }

                     public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        label195: {
                           Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                           int var2 = this.label;
                           Throwable var10000;
                           boolean var10001;
                           if (var2 != 0) {
                              if (var2 != 1) {
                                 throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                              }

                              label180:
                              try {
                                 ResultKt.throwOnFailure(var1);
                                 break label195;
                              } catch (Throwable var15) {
                                 var10000 = var15;
                                 var10001 = false;
                                 break label180;
                              }
                           } else {
                              label196: {
                                 ResultKt.throwOnFailure(var1);

                                 Flow[] var18;
                                 try {
                                    var18 = this.$flows;
                                    var2 = this.$i;
                                 } catch (Throwable var17) {
                                    var10000 = var17;
                                    var10001 = false;
                                    break label196;
                                 }

                                 Flow var19 = var18[var2];

                                 try {
                                    FlowCollector var4 = new FlowCollector(this.$resultChannel, var2) {
                                       final int $i;
                                       final Channel<IndexedValue<Object>> $resultChannel;

                                       {
                                          this.$resultChannel = var1;
                                          this.$i = var2;
                                       }

                                       public final Object emit(T var1, Continuation<? super Unit> var2) {
                                          // $FF: Couldn't be decompiled
                                       }
                                    };
                                    FlowCollector var5 = (FlowCollector)var4;
                                    Continuation var21 = (Continuation)this;
                                    this.label = 1;
                                    var1 = var19.collect(var5, var21);
                                 } catch (Throwable var16) {
                                    var10000 = var16;
                                    var10001 = false;
                                    break label196;
                                 }

                                 if (var1 == var3) {
                                    return var3;
                                 }
                                 break label195;
                              }
                           }

                           Throwable var20 = var10000;
                           if (this.$nonClosed.decrementAndGet() == 0) {
                              DefaultImpls.close$default((SendChannel)this.$resultChannel, (Throwable)null, 1, (Object)null);
                           }

                           throw var20;
                        }

                        if (this.$nonClosed.decrementAndGet() == 0) {
                           DefaultImpls.close$default((SendChannel)this.$resultChannel, (Throwable)null, 1, (Object)null);
                        }

                        return Unit.INSTANCE;
                     }
                  }), 3, (Object)null);
               }

               byte[] var26 = new byte[var5];
               var9 = var26;
               var17 = (byte)(var3 + 1);
               var10 = (Continuation)this;
               this.L$0 = var8;
               this.L$1 = var22;
               this.L$2 = var26;
               this.I$0 = var5;
               this.I$1 = var17;
               this.label = 1;
               var23 = var22.receiveCatching-JP2dKIU(var10);
               if (var23 == var12) {
                  return var12;
               }

               var19 = var8;
               var20 = var22;
               var15 = this;
               var2 = var17;
               var25 = (IndexedValue)ChannelResult.getOrNull-impl(var23);
               if (var25 == null) {
                  return Unit.INSTANCE;
               }

               var6 = var25.getIndex();
               var27 = var8[var6];
               var8[var6] = var25.getValue();
               var3 = var5;
               if (var27 == NullSurrogateKt.UNINITIALIZED) {
                  var3 = var5 - 1;
               }
            }

            while(true) {
               while(true) {
                  Function3 var13;
                  Function3 var28;
                  Object[] var30;
                  FlowCollector var31;
                  FlowCollector var32;
                  if (var9[var6] == var2) {
                     if (var3 == 0) {
                        var30 = (Object[])var15.$arrayFactory.invoke();
                        if (var30 == null) {
                           var28 = var15.$transform;
                           var32 = var15.$this_combineInternal;
                           var15.L$0 = var19;
                           var15.L$1 = var20;
                           var15.L$2 = var9;
                           var15.I$0 = var3;
                           var15.I$1 = var2;
                           var15.label = var4;
                           if (var28.invoke(var32, var19, var15) == var12) {
                              return var12;
                           }

                           var5 = var3;
                           var8 = var19;
                           var3 = var2;
                           var14 = var20;
                           var18 = var15;
                           var2 = var5;
                        } else {
                           ArraysKt.copyInto$default(var19, var30, 0, 0, 0, 14, (Object)null);
                           var13 = var15.$transform;
                           var31 = var15.$this_combineInternal;
                           var15.L$0 = var19;
                           var15.L$1 = var20;
                           var15.L$2 = var9;
                           var15.I$0 = var3;
                           var15.I$1 = var2;
                           var15.label = 3;
                           if (var13.invoke(var31, var30, var15) == var12) {
                              return var12;
                           }

                           var4 = var3;
                           var18 = var15;
                           var3 = var2;
                           var14 = var20;
                           var2 = var4;
                           var8 = var19;
                           var4 = 2;
                        }
                     } else {
                        var4 = var3;
                        var18 = var15;
                        var3 = var2;
                        var14 = var20;
                        var2 = var4;
                        var8 = var19;
                        var4 = 2;
                     }
                     break;
                  }

                  var9[var6] = (byte)var2;
                  var25 = (IndexedValue)ChannelResult.getOrNull-impl(var20.tryReceive-PtdJZtk());
                  var5 = var3;
                  if (var25 == null) {
                     if (var3 == 0) {
                        var30 = (Object[])var15.$arrayFactory.invoke();
                        if (var30 == null) {
                           var28 = var15.$transform;
                           var32 = var15.$this_combineInternal;
                           var15.L$0 = var19;
                           var15.L$1 = var20;
                           var15.L$2 = var9;
                           var15.I$0 = var3;
                           var15.I$1 = var2;
                           var15.label = var4;
                           if (var28.invoke(var32, var19, var15) == var12) {
                              return var12;
                           }

                           var5 = var3;
                           var8 = var19;
                           var3 = var2;
                           var14 = var20;
                           var18 = var15;
                           var2 = var5;
                        } else {
                           ArraysKt.copyInto$default(var19, var30, 0, 0, 0, 14, (Object)null);
                           var13 = var15.$transform;
                           var31 = var15.$this_combineInternal;
                           var15.L$0 = var19;
                           var15.L$1 = var20;
                           var15.L$2 = var9;
                           var15.I$0 = var3;
                           var15.I$1 = var2;
                           var15.label = 3;
                           if (var13.invoke(var31, var30, var15) == var12) {
                              return var12;
                           }

                           var4 = var3;
                           var18 = var15;
                           var3 = var2;
                           var14 = var20;
                           var2 = var4;
                           var8 = var19;
                           var4 = 2;
                        }
                     } else {
                        var4 = var3;
                        var18 = var15;
                        var3 = var2;
                        var14 = var20;
                        var2 = var4;
                        var8 = var19;
                        var4 = 2;
                     }
                     break;
                  }

                  var6 = var25.getIndex();
                  var27 = var19[var6];
                  var19[var6] = var25.getValue();
                  var3 = var3;
                  if (var27 == NullSurrogateKt.UNINITIALIZED) {
                     var3 = var5 - 1;
                  }
               }

               var17 = (byte)(var3 + 1);
               var10 = (Continuation)var18;
               var18.L$0 = var8;
               var18.L$1 = var14;
               var18.L$2 = var9;
               var18.I$0 = var2;
               var18.I$1 = var17;
               var18.label = 1;
               var23 = var14.receiveCatching-JP2dKIU(var10);
               if (var23 == var12) {
                  return var12;
               }

               var19 = var8;
               var20 = var14;
               var3 = var2;
               var15 = var18;
               var2 = var17;
               var25 = (IndexedValue)ChannelResult.getOrNull-impl(var23);
               var5 = var3;
               if (var25 == null) {
                  return Unit.INSTANCE;
               }

               var6 = var25.getIndex();
               var27 = var8[var6];
               var8[var6] = var25.getValue();
               var3 = var3;
               if (var27 == NullSurrogateKt.UNINITIALIZED) {
                  var3 = var5 - 1;
               }
            }
         }
      }), var4);
      return var5 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var5 : Unit.INSTANCE;
   }

   public static final <T1, T2, R> Flow<R> zipImpl(Flow<? extends T1> var0, Flow<? extends T2> var1, Function3<? super T1, ? super T2, ? super Continuation<? super R>, ? extends Object> var2) {
      return (Flow)(new Flow<R>(var1, var0, var2) {
         final Flow $flow$inlined;
         final Flow $flow2$inlined;
         final Function3 $transform$inlined;

         public {
            this.$flow2$inlined = var1;
            this.$flow$inlined = var2;
            this.$transform$inlined = var3;
         }

         public Object collect(FlowCollector<? super R> var1, Continuation<? super Unit> var2) {
            Object var3 = CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, this.$flow2$inlined, this.$flow$inlined, this.$transform$inlined, (Continuation)null) {
               final Flow<T1> $flow;
               final Flow<T2> $flow2;
               final FlowCollector<R> $this_unsafeFlow;
               final Function3<T1, T2, Continuation<? super R>, Object> $transform;
               private Object L$0;
               int label;

               {
                  this.$this_unsafeFlow = var1;
                  this.$flow2 = var2;
                  this.$flow = var3;
                  this.$transform = var4;
               }

               public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                  Function2 var3 = new <anonymous constructor>(this.$this_unsafeFlow, this.$flow2, this.$flow, this.$transform, var2);
                  var3.L$0 = var1;
                  return (Continuation)var3;
               }

               public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
                  return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
               }

               public final Object invokeSuspend(Object var1) {
                  Throwable var30;
                  ReceiveChannel var31;
                  label223: {
                     ReceiveChannel var29;
                     label222: {
                        ReceiveChannel var4;
                        label221: {
                           Throwable var10000;
                           label226: {
                              Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                              int var2 = this.label;
                              AbortFlowException var5;
                              boolean var10001;
                              if (var2 != 0) {
                                 if (var2 != 1) {
                                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                                 }

                                 var4 = (ReceiveChannel)this.L$0;
                                 var31 = var4;

                                 try {
                                    try {
                                       ResultKt.throwOnFailure(var1);
                                       break label221;
                                    } catch (AbortFlowException var27) {
                                       var5 = var27;
                                    }
                                 } catch (Throwable var28) {
                                    var10000 = var28;
                                    var10001 = false;
                                    break label226;
                                 }

                                 var29 = var4;
                              } else {
                                 label228: {
                                    ResultKt.throwOnFailure(var1);
                                    CoroutineScope var6 = (CoroutineScope)this.L$0;
                                    var29 = ProduceKt.produce$default(var6, (CoroutineContext)null, 0, (Function2)(new Function2<ProducerScope<? super Object>, Continuation<? super Unit>, Object>(this.$flow2, (Continuation)null) {
                                       final Flow<T2> $flow2;
                                       private Object L$0;
                                       int label;

                                       {
                                          this.$flow2 = var1;
                                       }

                                       public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                          Function2 var3 = new <anonymous constructor>(this.$flow2, var2);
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
                                             Flow var6 = this.$flow2;
                                             FlowCollector var7 = (FlowCollector)(new FlowCollector(var4) {
                                                final ProducerScope<Object> $$this$produce;

                                                {
                                                   this.$$this$produce = var1;
                                                }

                                                public final Object emit(T2 var1, Continuation<? super Unit> var2) {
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
                                    }), 3, (Object)null);
                                    CompletableJob var32 = JobKt.Job$default((Job)null, 1, (Object)null);
                                    ((SendChannel)var29).invokeOnClose((Function1)(new Function1<Throwable, Unit>(var32, this.$this_unsafeFlow) {
                                       final CompletableJob $collectJob;
                                       final FlowCollector<R> $this_unsafeFlow;

                                       {
                                          this.$collectJob = var1;
                                          this.$this_unsafeFlow = var2;
                                       }

                                       public final void invoke(Throwable var1) {
                                          if (this.$collectJob.isActive()) {
                                             this.$collectJob.cancel((CancellationException)(new AbortFlowException(this.$this_unsafeFlow)));
                                          }

                                       }
                                    }));

                                    Object var34;
                                    try {
                                       try {
                                          CoroutineContext var7 = var6.getCoroutineContext();
                                          Object var35 = ThreadContextKt.threadContextElements(var7);
                                          CoroutineContext var36 = var6.getCoroutineContext().plus((CoroutineContext)var32);
                                          Unit var33 = Unit.INSTANCE;
                                          Function2 var8 = new Function2<Unit, Continuation<? super Unit>, Object>(this.$flow, var7, var35, var29, this.$this_unsafeFlow, this.$transform, (Continuation)null) {
                                             final Object $cnt;
                                             final Flow<T1> $flow;
                                             final CoroutineContext $scopeContext;
                                             final ReceiveChannel<Object> $second;
                                             final FlowCollector<R> $this_unsafeFlow;
                                             final Function3<T1, T2, Continuation<? super R>, Object> $transform;
                                             int label;

                                             {
                                                this.$flow = var1;
                                                this.$scopeContext = var2;
                                                this.$cnt = var3;
                                                this.$second = var4;
                                                this.$this_unsafeFlow = var5;
                                                this.$transform = var6;
                                             }

                                             public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                                                return (Continuation)(new <anonymous constructor>(this.$flow, this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform, var2));
                                             }

                                             public final Object invoke(Unit var1, Continuation<? super Unit> var2) {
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
                                                   Flow var6 = this.$flow;
                                                   FlowCollector var5 = (FlowCollector)(new FlowCollector(this.$scopeContext, this.$cnt, this.$second, this.$this_unsafeFlow, this.$transform) {
                                                      final Object $cnt;
                                                      final CoroutineContext $scopeContext;
                                                      final ReceiveChannel<Object> $second;
                                                      final FlowCollector<R> $this_unsafeFlow;
                                                      final Function3<T1, T2, Continuation<? super R>, Object> $transform;

                                                      {
                                                         this.$scopeContext = var1;
                                                         this.$cnt = var2;
                                                         this.$second = var3;
                                                         this.$this_unsafeFlow = var4;
                                                         this.$transform = var5;
                                                      }

                                                      public final Object emit(T1 var1, Continuation<? super Unit> var2) {
                                                         // $FF: Couldn't be decompiled
                                                      }
                                                   });
                                                   Continuation var4 = (Continuation)this;
                                                   this.label = 1;
                                                   if (var6.collect(var5, var4) == var3) {
                                                      return var3;
                                                   }
                                                }

                                                return Unit.INSTANCE;
                                             }
                                          };
                                          Function2 var37 = (Function2)var8;
                                          Continuation var38 = (Continuation)this;
                                          this.L$0 = var29;
                                          this.label = 1;
                                          var34 = ChannelFlowKt.withContextUndispatched$default(var36, var33, (Object)null, var37, var38, 4, (Object)null);
                                       } catch (AbortFlowException var25) {
                                          var5 = var25;
                                          break label228;
                                       }
                                    } catch (Throwable var26) {
                                       var31 = var29;
                                       var30 = var26;
                                       break label223;
                                    }

                                    if (var34 == var3) {
                                       return var3;
                                    }
                                    break label222;
                                 }
                              }

                              var31 = var29;

                              label205:
                              try {
                                 FlowExceptions_commonKt.checkOwnership(var5, this.$this_unsafeFlow);
                                 break label222;
                              } catch (Throwable var24) {
                                 var10000 = var24;
                                 var10001 = false;
                                 break label205;
                              }
                           }

                           var30 = var10000;
                           break label223;
                        }

                        var29 = var4;
                     }

                     kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.cancel$default(var29, (CancellationException)null, 1, (Object)null);
                     return Unit.INSTANCE;
                  }

                  kotlinx.coroutines.channels.ReceiveChannel.DefaultImpls.cancel$default(var31, (CancellationException)null, 1, (Object)null);
                  throw var30;
               }
            }), var2);
            return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
         }
      });
   }
}
