package com.bumptech.glide.integration.ktx;

import com.bumptech.glide.GlideIntegrationKt;
import com.bumptech.glide.RequestBuilder;
import com.bumptech.glide.RequestManager;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.util.Util;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.channels.ProduceKt;
import kotlinx.coroutines.channels.ProducerScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowKt;

@Metadata(
   d1 = {"\u00002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u001a(\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u0005H\u0007\u001a0\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0007\u001a0\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0003\u001a0\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\u0006\u001a\u00020\tH\u0003\u001a0\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\n\u001a\u00020\u000bH\u0007\u001a8\u0010\u0000\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000bH\u0007\u001a0\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u0002H\u00030\u00020\u0001\"\b\b\u0000\u0010\u0003*\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00030\u00052\u0006\u0010\u0006\u001a\u00020\bH\u0007\u001a\f\u0010\u000f\u001a\u00020\u0010*\u00020\u000bH\u0007¨\u0006\u0011"},
   d2 = {"flow", "Lkotlinx/coroutines/flow/Flow;", "Lcom/bumptech/glide/integration/ktx/GlideFlowInstant;", "ResourceT", "", "Lcom/bumptech/glide/RequestBuilder;", "size", "Lcom/bumptech/glide/integration/ktx/AsyncGlideSize;", "Lcom/bumptech/glide/integration/ktx/ResolvableGlideSize;", "Lcom/bumptech/glide/integration/ktx/Size;", "dimension", "", "width", "height", "flowResolvable", "isValidGlideDimension", "", "glide_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class FlowsKt {
   public static final <ResourceT> Flow<GlideFlowInstant<ResourceT>> flow(RequestBuilder<ResourceT> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0.isValidOverride()) {
         return flow(var0, Integer.MIN_VALUE);
      } else {
         throw new IllegalArgumentException("At least your primary request is missing override dimensions. If you want to use Target.SIZE_ORIGINAL, do so explicitly".toString());
      }
   }

   public static final <ResourceT> Flow<GlideFlowInstant<ResourceT>> flow(RequestBuilder<ResourceT> var0, int var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return flow(var0, var1, var1);
   }

   public static final <ResourceT> Flow<GlideFlowInstant<ResourceT>> flow(RequestBuilder<ResourceT> var0, int var1, int var2) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (Util.isValidDimensions(var1, var2)) {
         return flow(var0, new Size(var1, var2));
      } else {
         throw new IllegalArgumentException("Failed requirement.".toString());
      }
   }

   public static final <ResourceT> Flow<GlideFlowInstant<ResourceT>> flow(RequestBuilder<ResourceT> var0, AsyncGlideSize var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "size");
      return flowResolvable(var0, (ResolvableGlideSize)var1);
   }

   private static final <ResourceT> Flow<GlideFlowInstant<ResourceT>> flow(RequestBuilder<ResourceT> var0, ResolvableGlideSize var1) {
      return FlowKt.callbackFlow((Function2)(new Function2<ProducerScope<? super GlideFlowInstant<ResourceT>>, Continuation<? super Unit>, Object>(var1, var0, GlideIntegrationKt.requestManager(var0), (Continuation)null) {
         final RequestBuilder<ResourceT> $requestBuilder;
         final RequestManager $requestManager;
         final ResolvableGlideSize $size;
         private Object L$0;
         int label;

         {
            this.$size = var1;
            this.$requestBuilder = var2;
            this.$requestManager = var3;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            Function2 var3 = new <anonymous constructor>(this.$size, this.$requestBuilder, this.$requestManager, var2);
            var3.L$0 = var1;
            return (Continuation)var3;
         }

         public final Object invoke(ProducerScope<? super GlideFlowInstant<ResourceT>> var1, Continuation<? super Unit> var2) {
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
               ProducerScope var6 = (ProducerScope)this.L$0;
               FlowTarget var4 = new FlowTarget(var6, this.$size);
               GlideIntegrationKt.intoDirect(this.$requestBuilder, (Target)var4);
               Function0 var7 = (Function0)(new Function0<Unit>(this.$requestManager, var4) {
                  final RequestManager $requestManager;
                  final FlowTarget<ResourceT> $target;

                  {
                     this.$requestManager = var1;
                     this.$target = var2;
                  }

                  public final void invoke() {
                     this.$requestManager.clear((Target)this.$target);
                  }
               });
               Continuation var5 = (Continuation)this;
               this.label = 1;
               if (ProduceKt.awaitClose(var6, var7, var5) == var3) {
                  return var3;
               }
            }

            return Unit.INSTANCE;
         }
      }));
   }

   private static final <ResourceT> Flow<GlideFlowInstant<ResourceT>> flow(RequestBuilder<ResourceT> var0, Size var1) {
      return flowResolvable(var0, (ResolvableGlideSize)(new ImmediateGlideSize(var1)));
   }

   public static final <ResourceT> Flow<GlideFlowInstant<ResourceT>> flowResolvable(RequestBuilder<ResourceT> var0, ResolvableGlideSize var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "size");
      return flow(var0, var1);
   }

   public static final boolean isValidGlideDimension(int var0) {
      return Util.isValidDimension(var0);
   }
}
