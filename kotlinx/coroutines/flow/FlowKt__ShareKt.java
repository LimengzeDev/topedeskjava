package kotlinx.coroutines.flow;

import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.ranges.RangesKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.JobKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.Channel;
import kotlinx.coroutines.flow.internal.ChannelFlow;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000j\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a\u001c\u0010\u0000\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0003\u001a\u001c\u0010\u0004\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u0006\u001a+\u0010\u0007\u001a\b\u0012\u0004\u0012\u0002H\u00020\b\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0002¢\u0006\u0002\b\f\u001aM\u0010\r\u001a\u00020\u000e\"\u0004\b\u0000\u0010\u0002*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u0002H\u00020\u00032\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u0002H\u0002H\u0002¢\u0006\u0004\b\u0017\u0010\u0018\u001aA\u0010\u0019\u001a\u00020\u001a\"\u0004\b\u0000\u0010\u0002*\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u0002H\u00020\t2\u0012\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020\u00050\u001cH\u0002¢\u0006\u0002\b\u001d\u001aS\u0010\u001e\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\u00012-\u0010\u001f\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00020!\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001a0\"\u0012\u0006\u0012\u0004\u0018\u00010#0 ¢\u0006\u0002\b$ø\u0001\u0000¢\u0006\u0002\u0010%\u001a6\u0010&\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0001\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a/\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010'\u001a\u00020\u000fH\u0086@ø\u0001\u0000¢\u0006\u0002\u0010)\u001a9\u0010(\u001a\b\u0012\u0004\u0012\u0002H\u00020\u0005\"\u0004\b\u0000\u0010\u0002*\b\u0012\u0004\u0012\u0002H\u00020\t2\u0006\u0010'\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u0002H\u0002¢\u0006\u0002\u0010*\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006+"},
   d2 = {"asSharedFlow", "Lkotlinx/coroutines/flow/SharedFlow;", "T", "Lkotlinx/coroutines/flow/MutableSharedFlow;", "asStateFlow", "Lkotlinx/coroutines/flow/StateFlow;", "Lkotlinx/coroutines/flow/MutableStateFlow;", "configureSharing", "Lkotlinx/coroutines/flow/SharingConfig;", "Lkotlinx/coroutines/flow/Flow;", "replay", "", "configureSharing$FlowKt__ShareKt", "launchSharing", "Lkotlinx/coroutines/Job;", "Lkotlinx/coroutines/CoroutineScope;", "context", "Lkotlin/coroutines/CoroutineContext;", "upstream", "shared", "started", "Lkotlinx/coroutines/flow/SharingStarted;", "initialValue", "launchSharing$FlowKt__ShareKt", "(Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/CoroutineContext;Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/MutableSharedFlow;Lkotlinx/coroutines/flow/SharingStarted;Ljava/lang/Object;)Lkotlinx/coroutines/Job;", "launchSharingDeferred", "", "result", "Lkotlinx/coroutines/CompletableDeferred;", "launchSharingDeferred$FlowKt__ShareKt", "onSubscription", "action", "Lkotlin/Function2;", "Lkotlinx/coroutines/flow/FlowCollector;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "(Lkotlinx/coroutines/flow/SharedFlow;Lkotlin/jvm/functions/Function2;)Lkotlinx/coroutines/flow/SharedFlow;", "shareIn", "scope", "stateIn", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/CoroutineScope;Lkotlinx/coroutines/flow/SharingStarted;Ljava/lang/Object;)Lkotlinx/coroutines/flow/StateFlow;", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__ShareKt {
   public static final <T> SharedFlow<T> asSharedFlow(MutableSharedFlow<T> var0) {
      return (SharedFlow)(new ReadonlySharedFlow((SharedFlow)var0, (Job)null));
   }

   public static final <T> StateFlow<T> asStateFlow(MutableStateFlow<T> var0) {
      return (StateFlow)(new ReadonlyStateFlow((StateFlow)var0, (Job)null));
   }

   private static final <T> SharingConfig<T> configureSharing$FlowKt__ShareKt(Flow<? extends T> var0, int var1) {
      boolean var5 = DebugKt.getASSERTIONS_ENABLED();
      byte var3 = 1;
      if (var5) {
         boolean var2;
         if (var1 >= 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            throw new AssertionError();
         }
      }

      int var8 = RangesKt.coerceAtLeast(var1, Channel.Factory.getCHANNEL_DEFAULT_CAPACITY$kotlinx_coroutines_core()) - var1;
      if (var0 instanceof ChannelFlow) {
         ChannelFlow var7 = (ChannelFlow)var0;
         Flow var6 = var7.dropChannelOperators();
         if (var6 != null) {
            int var4 = var7.capacity;
            if (var4 != -3 && var4 != -2 && var4 != 0) {
               var1 = var7.capacity;
            } else {
               if (var7.onBufferOverflow == BufferOverflow.SUSPEND) {
                  if (var7.capacity != 0) {
                     var1 = var8;
                     return new SharingConfig(var6, var1, var7.onBufferOverflow, var7.context);
                  }
               } else if (var1 == 0) {
                  var1 = var3;
                  return new SharingConfig(var6, var1, var7.onBufferOverflow, var7.context);
               }

               var1 = 0;
            }

            return new SharingConfig(var6, var1, var7.onBufferOverflow, var7.context);
         }
      }

      return new SharingConfig(var0, var8, BufferOverflow.SUSPEND, (CoroutineContext)EmptyCoroutineContext.INSTANCE);
   }

   private static final <T> Job launchSharing$FlowKt__ShareKt(CoroutineScope var0, CoroutineContext var1, Flow<? extends T> var2, MutableSharedFlow<T> var3, SharingStarted var4, T var5) {
      CoroutineStart var6;
      if (Intrinsics.areEqual((Object)var4, (Object)SharingStarted.Companion.getEagerly())) {
         var6 = CoroutineStart.DEFAULT;
      } else {
         var6 = CoroutineStart.UNDISPATCHED;
      }

      return BuildersKt.launch(var0, var1, var6, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var4, var2, var3, var5, (Continuation)null) {
         final T $initialValue;
         final MutableSharedFlow<T> $shared;
         final SharingStarted $started;
         final Flow<T> $upstream;
         int label;

         {
            this.$started = var1;
            this.$upstream = var2;
            this.$shared = var3;
            this.$initialValue = var4;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            return (Continuation)(new <anonymous constructor>(this.$started, this.$upstream, this.$shared, this.$initialValue, var2));
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            label56: {
               Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               Continuation var7;
               FlowCollector var8;
               Flow var10;
               if (var2 != 0) {
                  if (var2 == 1) {
                     break label56;
                  }

                  if (var2 != 2) {
                     if (var2 != 3 && var2 != 4) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                     }
                     break label56;
                  }

                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  if (this.$started == SharingStarted.Companion.getEagerly()) {
                     var10 = this.$upstream;
                     var8 = (FlowCollector)this.$shared;
                     var7 = (Continuation)this;
                     this.label = 1;
                     if (var10.collect(var8, var7) == var3) {
                        return var3;
                     }

                     return Unit.INSTANCE;
                  }

                  Function2 var5;
                  if (this.$started != SharingStarted.Companion.getLazily()) {
                     Flow var9 = FlowKt.distinctUntilChanged(this.$started.command(this.$shared.getSubscriptionCount()));
                     var5 = (Function2)(new Function2<SharingCommand, Continuation<? super Unit>, Object>(this.$upstream, this.$shared, this.$initialValue, (Continuation)null) {
                        final T $initialValue;
                        final MutableSharedFlow<T> $shared;
                        final Flow<T> $upstream;
                        Object L$0;
                        int label;

                        {
                           this.$upstream = var1;
                           this.$shared = var2;
                           this.$initialValue = var3;
                        }

                        public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                           Function2 var3 = new <anonymous constructor>(this.$upstream, this.$shared, this.$initialValue, var2);
                           var3.L$0 = var1;
                           return (Continuation)var3;
                        }

                        public final Object invoke(SharingCommand var1, Continuation<? super Unit> var2) {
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
                              SharingCommand var6 = (SharingCommand)this.L$0;
                              var2 = null.WhenMappings.$EnumSwitchMapping$0[var6.ordinal()];
                              if (var2 != 1) {
                                 if (var2 == 3) {
                                    if (this.$initialValue == SharedFlowKt.NO_VALUE) {
                                       this.$shared.resetReplayCache();
                                    } else {
                                       this.$shared.tryEmit(this.$initialValue);
                                    }
                                 }
                              } else {
                                 Flow var4 = this.$upstream;
                                 FlowCollector var5 = (FlowCollector)this.$shared;
                                 Continuation var7 = (Continuation)this;
                                 this.label = 1;
                                 if (var4.collect(var5, var7) == var3) {
                                    return var3;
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
                              int[] var0 = new int[SharingCommand.values().length];
                              var0[SharingCommand.START.ordinal()] = 1;
                              var0[SharingCommand.STOP.ordinal()] = 2;
                              var0[SharingCommand.STOP_AND_RESET_REPLAY_CACHE.ordinal()] = 3;
                              $EnumSwitchMapping$0 = var0;
                           }
                        }
                     });
                     var7 = (Continuation)this;
                     this.label = 4;
                     if (FlowKt.collectLatest(var9, var5, var7) == var3) {
                        return var3;
                     }

                     return Unit.INSTANCE;
                  }

                  Flow var6 = (Flow)this.$shared.getSubscriptionCount();
                  var5 = (Function2)(new Function2<Integer, Continuation<? super Boolean>, Object>((Continuation)null) {
                     int I$0;
                     int label;

                     public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
                        Function2 var3 = new <anonymous constructor>(var2);
                        var3.I$0 = ((Number)var1).intValue();
                        return (Continuation)var3;
                     }

                     public final Object invoke(int var1, Continuation<? super Boolean> var2) {
                        return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
                     }

                     public final Object invokeSuspend(Object var1) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        if (this.label == 0) {
                           ResultKt.throwOnFailure(var1);
                           boolean var2;
                           if (this.I$0 > 0) {
                              var2 = true;
                           } else {
                              var2 = false;
                           }

                           return Boxing.boxBoolean(var2);
                        } else {
                           throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
                     }
                  });
                  Continuation var4 = (Continuation)this;
                  this.label = 2;
                  if (FlowKt.first(var6, var5, var4) == var3) {
                     return var3;
                  }
               }

               var10 = this.$upstream;
               var8 = (FlowCollector)this.$shared;
               var7 = (Continuation)this;
               this.label = 3;
               if (var10.collect(var8, var7) == var3) {
                  return var3;
               }

               return Unit.INSTANCE;
            }

            ResultKt.throwOnFailure(var1);
            return Unit.INSTANCE;
         }
      }));
   }

   private static final <T> void launchSharingDeferred$FlowKt__ShareKt(CoroutineScope var0, CoroutineContext var1, Flow<? extends T> var2, CompletableDeferred<StateFlow<T>> var3) {
      BuildersKt.launch$default(var0, var1, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var2, var3, (Continuation)null) {
         final CompletableDeferred<StateFlow<T>> $result;
         final Flow<T> $upstream;
         private Object L$0;
         int label;

         {
            this.$upstream = var1;
            this.$result = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$upstream, this.$result, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
            return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            Object var3 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            int var2 = this.label;
            Throwable var10000;
            boolean var10001;
            if (var2 != 0) {
               if (var2 != 1) {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }

               label88:
               try {
                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label88;
               }
            } else {
               label107: {
                  ResultKt.throwOnFailure(var1);
                  CoroutineScope var4 = (CoroutineScope)this.L$0;

                  try {
                     Ref.ObjectRef var6 = new Ref.ObjectRef();
                     Flow var14 = this.$upstream;
                     FlowCollector var5 = new FlowCollector(var6, var4, this.$result) {
                        final CoroutineScope $$this$launch;
                        final CompletableDeferred<StateFlow<T>> $result;
                        final Ref.ObjectRef<MutableStateFlow<T>> $state;

                        {
                           this.$state = var1;
                           this.$$this$launch = var2;
                           this.$result = var3;
                        }

                        public final Object emit(T var1, Continuation<? super Unit> var2) {
                           MutableStateFlow var6 = (MutableStateFlow)this.$state.element;
                           Unit var7;
                           if (var6 == null) {
                              var7 = null;
                           } else {
                              var6.setValue(var1);
                              var7 = Unit.INSTANCE;
                           }

                           if (var7 == null) {
                              CoroutineScope var4 = this.$$this$launch;
                              Ref.ObjectRef var3 = this.$state;
                              CompletableDeferred var8 = this.$result;
                              MutableStateFlow var5 = StateFlowKt.MutableStateFlow(var1);
                              var8.complete(new ReadonlyStateFlow((StateFlow)var5, JobKt.getJob(var4.getCoroutineContext())));
                              var3.element = var5;
                           }

                           return Unit.INSTANCE;
                        }
                     };
                     var5 = (FlowCollector)var5;
                     Continuation var15 = (Continuation)this;
                     this.label = 1;
                     var1 = var14.collect(var5, var15);
                  } catch (Throwable var12) {
                     var10000 = var12;
                     var10001 = false;
                     break label107;
                  }

                  if (var1 == var3) {
                     return var3;
                  }

                  return Unit.INSTANCE;
               }
            }

            Throwable var13 = var10000;
            this.$result.completeExceptionally(var13);
            throw var13;
         }
      }), 2, (Object)null);
   }

   public static final <T> SharedFlow<T> onSubscription(SharedFlow<? extends T> var0, Function2<? super FlowCollector<? super T>, ? super Continuation<? super Unit>, ? extends Object> var1) {
      return (SharedFlow)(new SubscribedSharedFlow(var0, var1));
   }

   public static final <T> SharedFlow<T> shareIn(Flow<? extends T> var0, CoroutineScope var1, SharingStarted var2, int var3) {
      SharingConfig var4 = configureSharing$FlowKt__ShareKt(var0, var3);
      MutableSharedFlow var5 = SharedFlowKt.MutableSharedFlow(var3, var4.extraBufferCapacity, var4.onBufferOverflow);
      Job var6 = launchSharing$FlowKt__ShareKt(var1, var4.context, var4.upstream, var5, var2, (Object)SharedFlowKt.NO_VALUE);
      return (SharedFlow)(new ReadonlySharedFlow((SharedFlow)var5, var6));
   }

   // $FF: synthetic method
   public static SharedFlow shareIn$default(Flow var0, CoroutineScope var1, SharingStarted var2, int var3, int var4, Object var5) {
      if ((var4 & 4) != 0) {
         var3 = 0;
      }

      return FlowKt.shareIn(var0, var1, var2, var3);
   }

   public static final <T> Object stateIn(Flow<? extends T> var0, CoroutineScope var1, Continuation<? super StateFlow<? extends T>> var2) {
      SharingConfig var3 = configureSharing$FlowKt__ShareKt(var0, 1);
      CompletableDeferred var4 = CompletableDeferredKt.CompletableDeferred$default((Job)null, 1, (Object)null);
      launchSharingDeferred$FlowKt__ShareKt(var1, var3.context, var3.upstream, var4);
      return var4.await(var2);
   }

   public static final <T> StateFlow<T> stateIn(Flow<? extends T> var0, CoroutineScope var1, SharingStarted var2, T var3) {
      SharingConfig var4 = configureSharing$FlowKt__ShareKt(var0, 1);
      MutableStateFlow var5 = StateFlowKt.MutableStateFlow(var3);
      Job var6 = launchSharing$FlowKt__ShareKt(var1, var4.context, var4.upstream, (MutableSharedFlow)var5, var2, var3);
      return (StateFlow)(new ReadonlyStateFlow((StateFlow)var5, var6));
   }
}
