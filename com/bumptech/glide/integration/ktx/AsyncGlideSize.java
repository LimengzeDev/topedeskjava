package com.bumptech.glide.integration.ktx;

import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CompletableDeferred;
import kotlinx.coroutines.CompletableDeferredKt;
import kotlinx.coroutines.Job;

@Metadata(
   d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u0011\u0010\u0006\u001a\u00020\u0005H\u0086@ø\u0001\u0000¢\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\t2\u0006\u0010\u0003\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004¢\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b\u0019¨\u0006\n"},
   d2 = {"Lcom/bumptech/glide/integration/ktx/AsyncGlideSize;", "Lcom/bumptech/glide/integration/ktx/ResolvableGlideSize;", "()V", "size", "Lkotlinx/coroutines/CompletableDeferred;", "Lcom/bumptech/glide/integration/ktx/Size;", "getSize", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setSize", "", "glide_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class AsyncGlideSize extends ResolvableGlideSize {
   private final CompletableDeferred<Size> size = CompletableDeferredKt.CompletableDeferred$default((Job)null, 1, (Object)null);

   public AsyncGlideSize() {
      super((DefaultConstructorMarker)null);
   }

   public final Object getSize(Continuation<? super Size> var1) {
      return this.size.await(var1);
   }

   public final void setSize(Size var1) {
      Intrinsics.checkNotNullParameter(var1, "size");
      this.size.complete(var1);
   }
}
