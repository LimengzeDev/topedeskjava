package kotlinx.coroutines.flow.internal;

import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.DebugKt;
import kotlinx.coroutines.DebugStringsKt;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.channels.ReceiveChannel;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(
   d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b'\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u0002B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b¢\u0006\u0002\u0010\tJ\n\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0014J\u001f\u0010\u0017\u001a\u00020\u000e2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u0019H\u0096@ø\u0001\u0000¢\u0006\u0002\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u000e2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\fH¤@ø\u0001\u0000¢\u0006\u0002\u0010\u001dJ&\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH$J\u0010\u0010\u001f\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010 H\u0016J&\u0010!\u001a\b\u0012\u0004\u0012\u00028\u00000 2\u0006\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0016\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000#2\u0006\u0010\u001c\u001a\u00020$H\u0016J\b\u0010%\u001a\u00020\u0016H\u0016R\u0010\u0010\u0005\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R9\u0010\n\u001a$\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\f\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u000b8@X\u0080\u0004ø\u0001\u0000¢\u0006\u0006\u001a\u0004\b\u0010\u0010\u0011R\u0010\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0010\u0010\u0007\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\u0002\n\u0000R\u0014\u0010\u0012\u001a\u00020\u00068@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006&"},
   d2 = {"Lkotlinx/coroutines/flow/internal/ChannelFlow;", "T", "Lkotlinx/coroutines/flow/internal/FusibleFlow;", "context", "Lkotlin/coroutines/CoroutineContext;", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "(Lkotlin/coroutines/CoroutineContext;ILkotlinx/coroutines/channels/BufferOverflow;)V", "collectToFun", "Lkotlin/Function2;", "Lkotlinx/coroutines/channels/ProducerScope;", "Lkotlin/coroutines/Continuation;", "", "", "getCollectToFun$kotlinx_coroutines_core", "()Lkotlin/jvm/functions/Function2;", "produceCapacity", "getProduceCapacity$kotlinx_coroutines_core", "()I", "additionalToStringProps", "", "collect", "collector", "Lkotlinx/coroutines/flow/FlowCollector;", "(Lkotlinx/coroutines/flow/FlowCollector;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "collectTo", "scope", "(Lkotlinx/coroutines/channels/ProducerScope;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "create", "dropChannelOperators", "Lkotlinx/coroutines/flow/Flow;", "fuse", "produceImpl", "Lkotlinx/coroutines/channels/ReceiveChannel;", "Lkotlinx/coroutines/CoroutineScope;", "toString", "kotlinx-coroutines-core"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public abstract class ChannelFlow<T> implements FusibleFlow<T> {
   public final int capacity;
   public final CoroutineContext context;
   public final BufferOverflow onBufferOverflow;

   public ChannelFlow(CoroutineContext var1, int var2, BufferOverflow var3) {
      this.context = var1;
      this.capacity = var2;
      this.onBufferOverflow = var3;
      if (DebugKt.getASSERTIONS_ENABLED()) {
         boolean var4;
         if (var2 != -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new AssertionError();
         }
      }

   }

   // $FF: synthetic method
   static Object collect$suspendImpl(ChannelFlow var0, FlowCollector var1, Continuation var2) {
      Object var3 = CoroutineScopeKt.coroutineScope((Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var1, var0, (Continuation)null) {
         final FlowCollector<T> $collector;
         private Object L$0;
         int label;
         final ChannelFlow<T> this$0;

         {
            this.$collector = var1;
            this.this$0 = var2;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$collector, this.this$0, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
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
               CoroutineScope var4 = (CoroutineScope)this.L$0;
               FlowCollector var6 = this.$collector;
               ReceiveChannel var5 = this.this$0.produceImpl(var4);
               Continuation var7 = (Continuation)this;
               this.label = 1;
               if (FlowKt.emitAll(var6, var5, var7) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }), var2);
      return var3 == IntrinsicsKt.getCOROUTINE_SUSPENDED() ? var3 : Unit.INSTANCE;
   }

   protected String additionalToStringProps() {
      return null;
   }

   public Object collect(FlowCollector<? super T> var1, Continuation<? super Unit> var2) {
      return collect$suspendImpl(this, var1, var2);
   }

   protected abstract Object collectTo(ProducerScope<? super T> var1, Continuation<? super Unit> var2);

   protected abstract ChannelFlow<T> create(CoroutineContext var1, int var2, BufferOverflow var3);

   public Flow<T> dropChannelOperators() {
      return null;
   }

   public Flow<T> fuse(CoroutineContext var1, int var2, BufferOverflow var3) {
      boolean var6 = DebugKt.getASSERTIONS_ENABLED();
      boolean var5 = true;
      boolean var4;
      if (var6) {
         if (var2 != -1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (!var4) {
            throw new AssertionError();
         }
      }

      var1 = var1.plus(this.context);
      if (var3 == BufferOverflow.SUSPEND) {
         int var7 = this.capacity;
         if (var7 != -3) {
            if (var2 == -3) {
               var2 = var7;
            } else if (var7 != -2) {
               if (var2 == -2) {
                  var2 = var7;
               } else {
                  if (DebugKt.getASSERTIONS_ENABLED()) {
                     if (this.capacity >= 0) {
                        var4 = true;
                     } else {
                        var4 = false;
                     }

                     if (!var4) {
                        throw new AssertionError();
                     }
                  }

                  if (DebugKt.getASSERTIONS_ENABLED()) {
                     if (var2 >= 0) {
                        var4 = var5;
                     } else {
                        var4 = false;
                     }

                     if (!var4) {
                        throw new AssertionError();
                     }
                  }

                  var2 += this.capacity;
                  if (var2 < 0) {
                     var2 = Integer.MAX_VALUE;
                  }
               }
            }
         }

         var3 = this.onBufferOverflow;
      }

      return Intrinsics.areEqual((Object)var1, (Object)this.context) && var2 == this.capacity && var3 == this.onBufferOverflow ? (Flow)this : (Flow)this.create(var1, var2, var3);
   }

   public final Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object> getCollectToFun$kotlinx_coroutines_core() {
      return (Function2)(new Function2<ProducerScope<? super T>, Continuation<? super Unit>, Object>(this, (Continuation)null) {
         Object L$0;
         int label;
         final ChannelFlow<T> this$0;

         {
            this.this$0 = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.this$0, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super T> var1, Continuation<? super Unit> var2) {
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
               ProducerScope var5 = (ProducerScope)this.L$0;
               ChannelFlow var4 = this.this$0;
               Continuation var6 = (Continuation)this;
               this.label = 1;
               if (var4.collectTo(var5, var6) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      });
   }

   public final int getProduceCapacity$kotlinx_coroutines_core() {
      int var2 = this.capacity;
      int var1 = var2;
      if (var2 == -3) {
         var1 = -2;
      }

      return var1;
   }

   public ReceiveChannel<T> produceImpl(CoroutineScope var1) {
      return ProduceKt.produce$default(var1, this.context, this.getProduceCapacity$kotlinx_coroutines_core(), this.onBufferOverflow, CoroutineStart.ATOMIC, (Function1)null, this.getCollectToFun$kotlinx_coroutines_core(), 16, (Object)null);
   }

   public String toString() {
      ArrayList var2 = new ArrayList(4);
      String var3 = this.additionalToStringProps();
      if (var3 != null) {
         var2.add(var3);
      }

      if (this.context != EmptyCoroutineContext.INSTANCE) {
         var2.add(Intrinsics.stringPlus("context=", this.context));
      }

      int var1 = this.capacity;
      if (var1 != -3) {
         var2.add(Intrinsics.stringPlus("capacity=", var1));
      }

      if (this.onBufferOverflow != BufferOverflow.SUSPEND) {
         var2.add(Intrinsics.stringPlus("onBufferOverflow=", this.onBufferOverflow));
      }

      StringBuilder var4 = new StringBuilder();
      var4.append(DebugStringsKt.getClassSimpleName(this));
      var4.append('[');
      var4.append(CollectionsKt.joinToString$default((Iterable)var2, (CharSequence)", ", (CharSequence)null, (CharSequence)null, 0, (CharSequence)null, (Function1)null, 62, (Object)null));
      var4.append(']');
      return var4.toString();
   }
}
