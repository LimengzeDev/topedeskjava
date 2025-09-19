package kotlinx.coroutines.flow;

import kotlin.Deprecated;
import kotlin.DeprecationLevel;
import kotlin.Metadata;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.channels.BufferOverflow;
import kotlinx.coroutines.flow.internal.ChannelFlowOperatorImpl;
import kotlinx.coroutines.flow.internal.FusibleFlow;

// $FF: synthetic class
@Metadata(
   d1 = {"\u0000&\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0015\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\u0002¢\u0006\u0002\b\u0004\u001a(\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\tH\u0007\u001a0\u0010\u0005\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u00062\b\b\u0002\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000b\u001a\u001c\u0010\f\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u0006\u001a\u001c\u0010\r\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u0006\u001a$\u0010\u000e\u001a\b\u0012\u0004\u0012\u0002H\u00070\u0006\"\u0004\b\u0000\u0010\u0007*\b\u0012\u0004\u0012\u0002H\u00070\u00062\u0006\u0010\u0002\u001a\u00020\u0003¨\u0006\u000f"},
   d2 = {"checkFlowContext", "", "context", "Lkotlin/coroutines/CoroutineContext;", "checkFlowContext$FlowKt__ContextKt", "buffer", "Lkotlinx/coroutines/flow/Flow;", "T", "capacity", "", "onBufferOverflow", "Lkotlinx/coroutines/channels/BufferOverflow;", "cancellable", "conflate", "flowOn", "kotlinx-coroutines-core"},
   k = 5,
   mv = {1, 6, 0},
   xi = 48,
   xs = "kotlinx/coroutines/flow/FlowKt"
)
final class FlowKt__ContextKt {
   // $FF: synthetic method
   @Deprecated(
      level = DeprecationLevel.HIDDEN,
      message = "Since 1.4.0, binary compatibility with earlier versions"
   )
   public static final Flow buffer(Flow var0, int var1) {
      return FlowKt.buffer$default(var0, var1, (BufferOverflow)null, 2, (Object)null);
   }

   public static final <T> Flow<T> buffer(Flow<? extends T> var0, int var1, BufferOverflow var2) {
      boolean var4 = true;
      boolean var3;
      if (var1 < 0 && var1 != -2 && var1 != -1) {
         var3 = false;
      } else {
         var3 = true;
      }

      if (var3) {
         var3 = var4;
         if (var1 == -1) {
            if (var2 == BufferOverflow.SUSPEND) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }

         if (var3) {
            if (var1 == -1) {
               var2 = BufferOverflow.DROP_OLDEST;
               var1 = 0;
            }

            if (var0 instanceof FusibleFlow) {
               var0 = FusibleFlow.DefaultImpls.fuse$default((FusibleFlow)var0, (CoroutineContext)null, var1, var2, 1, (Object)null);
            } else {
               var0 = (Flow)(new ChannelFlowOperatorImpl(var0, (CoroutineContext)null, var1, var2, 2, (DefaultConstructorMarker)null));
            }

            return var0;
         } else {
            throw new IllegalArgumentException("CONFLATED capacity cannot be used with non-default onBufferOverflow".toString());
         }
      } else {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Buffer size should be non-negative, BUFFERED, or CONFLATED, but was ", var1).toString());
      }
   }

   // $FF: synthetic method
   public static Flow buffer$default(Flow var0, int var1, int var2, Object var3) {
      if ((var2 & 1) != 0) {
         var1 = -2;
      }

      return FlowKt.buffer(var0, var1);
   }

   // $FF: synthetic method
   public static Flow buffer$default(Flow var0, int var1, BufferOverflow var2, int var3, Object var4) {
      if ((var3 & 1) != 0) {
         var1 = -2;
      }

      if ((var3 & 2) != 0) {
         var2 = BufferOverflow.SUSPEND;
      }

      return FlowKt.buffer(var0, var1, var2);
   }

   public static final <T> Flow<T> cancellable(Flow<? extends T> var0) {
      if (!(var0 instanceof CancellableFlow)) {
         var0 = (Flow)(new CancellableFlowImpl(var0));
      }

      return var0;
   }

   private static final void checkFlowContext$FlowKt__ContextKt(CoroutineContext var0) {
      boolean var1;
      if (var0.get((CoroutineContext.Key)Job.Key) == null) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (!var1) {
         throw new IllegalArgumentException(Intrinsics.stringPlus("Flow context cannot contain job in it. Had ", var0).toString());
      }
   }

   public static final <T> Flow<T> conflate(Flow<? extends T> var0) {
      return FlowKt.buffer$default(var0, -1, (BufferOverflow)null, 2, (Object)null);
   }

   public static final <T> Flow<T> flowOn(Flow<? extends T> var0, CoroutineContext var1) {
      checkFlowContext$FlowKt__ContextKt(var1);
      if (!Intrinsics.areEqual((Object)var1, (Object)EmptyCoroutineContext.INSTANCE)) {
         if (var0 instanceof FusibleFlow) {
            var0 = FusibleFlow.DefaultImpls.fuse$default((FusibleFlow)var0, var1, 0, (BufferOverflow)null, 6, (Object)null);
         } else {
            var0 = (Flow)(new ChannelFlowOperatorImpl(var0, var1, 0, (BufferOverflow)null, 12, (DefaultConstructorMarker)null));
         }
      }

      return var0;
   }
}
