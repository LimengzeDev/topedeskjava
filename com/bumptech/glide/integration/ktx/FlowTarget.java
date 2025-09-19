package com.bumptech.glide.integration.ktx;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.engine.GlideException;
import com.bumptech.glide.request.Request;
import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.SizeReadyCallback;
import com.bumptech.glide.request.target.Target;
import com.bumptech.glide.request.transition.Transition;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.channels.ProducerScope;

@Metadata(
   d1 = {"\u0000r\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0003\u0018\u0000*\b\b\u0000\u0010\u0001*\u00020\u00022\b\u0012\u0004\u0012\u0002H\u00010\u00032\b\u0012\u0004\u0012\u0002H\u00010\u0004B!\u0012\u0012\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0002\u0010\nJ\n\u0010\u0014\u001a\u0004\u0018\u00010\fH\u0016J\u0010\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\b\u0010\u0018\u001a\u00020\u0016H\u0016J\u0012\u0010\u0019\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J\u0012\u0010\u001c\u001a\u00020\u00162\b\u0010\u001d\u001a\u0004\u0018\u00010\u001bH\u0016J2\u0010\u001c\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010#\u001a\u00020\u001eH\u0016J\u0012\u0010$\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0016J'\u0010%\u001a\u00020\u00162\u0006\u0010&\u001a\u00028\u00002\u0010\u0010'\u001a\f\u0012\u0006\b\u0000\u0012\u00028\u0000\u0018\u00010(H\u0016¢\u0006\u0002\u0010)J;\u0010%\u001a\u00020\u001e2\u0006\u0010&\u001a\u00028\u00002\u0006\u0010!\u001a\u00020\u00022\f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00000\u00032\u0006\u0010*\u001a\u00020+2\u0006\u0010#\u001a\u00020\u001eH\u0016¢\u0006\u0002\u0010,J\b\u0010-\u001a\u00020\u0016H\u0016J\b\u0010.\u001a\u00020\u0016H\u0016J\u0010\u0010/\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0013H\u0016J\u0012\u00100\u001a\u00020\u00162\b\u00101\u001a\u0004\u0018\u00010\fH\u0016R\u0010\u0010\u000b\u001a\u0004\u0018\u00010\fX\u0082\u000e¢\u0006\u0002\n\u0000R\u0016\u0010\r\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u000eX\u0082\u000e¢\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0010X\u0082\u000e¢\u0006\u0002\n\u0000R\u001a\u0010\u0005\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000R\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00128\u0002X\u0083\u0004¢\u0006\u0002\n\u0000¨\u00062"},
   d2 = {"Lcom/bumptech/glide/integration/ktx/FlowTarget;", "ResourceT", "", "Lcom/bumptech/glide/request/target/Target;", "Lcom/bumptech/glide/request/RequestListener;", "scope", "Lkotlinx/coroutines/channels/ProducerScope;", "Lcom/bumptech/glide/integration/ktx/GlideFlowInstant;", "size", "Lcom/bumptech/glide/integration/ktx/ResolvableGlideSize;", "(Lkotlinx/coroutines/channels/ProducerScope;Lcom/bumptech/glide/integration/ktx/ResolvableGlideSize;)V", "currentRequest", "Lcom/bumptech/glide/request/Request;", "lastResource", "Lcom/bumptech/glide/integration/ktx/Resource;", "resolvedSize", "Lcom/bumptech/glide/integration/ktx/Size;", "sizeReadyCallbacks", "", "Lcom/bumptech/glide/request/target/SizeReadyCallback;", "getRequest", "getSize", "", "cb", "onDestroy", "onLoadCleared", "placeholder", "Landroid/graphics/drawable/Drawable;", "onLoadFailed", "errorDrawable", "", "e", "Lcom/bumptech/glide/load/engine/GlideException;", "model", "target", "isFirstResource", "onLoadStarted", "onResourceReady", "resource", "transition", "Lcom/bumptech/glide/request/transition/Transition;", "(Ljava/lang/Object;Lcom/bumptech/glide/request/transition/Transition;)V", "dataSource", "Lcom/bumptech/glide/load/DataSource;", "(Ljava/lang/Object;Ljava/lang/Object;Lcom/bumptech/glide/request/target/Target;Lcom/bumptech/glide/load/DataSource;Z)Z", "onStart", "onStop", "removeCallback", "setRequest", "request", "glide_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
final class FlowTarget<ResourceT> implements Target<ResourceT>, RequestListener<ResourceT> {
   private volatile Request currentRequest;
   private volatile Resource<ResourceT> lastResource;
   private volatile Size resolvedSize;
   private final ProducerScope<GlideFlowInstant<ResourceT>> scope;
   private final ResolvableGlideSize size;
   private final List<SizeReadyCallback> sizeReadyCallbacks;

   public FlowTarget(ProducerScope<? super GlideFlowInstant<ResourceT>> var1, ResolvableGlideSize var2) {
      Intrinsics.checkNotNullParameter(var1, "scope");
      Intrinsics.checkNotNullParameter(var2, "size");
      super();
      this.scope = var1;
      this.size = var2;
      this.sizeReadyCallbacks = (List)(new ArrayList());
      if (var2 instanceof ImmediateGlideSize) {
         this.resolvedSize = ((ImmediateGlideSize)var2).getSize();
      } else if (var2 instanceof AsyncGlideSize) {
         BuildersKt.launch$default((CoroutineScope)var1, (CoroutineContext)null, (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, (Continuation)null) {
            private Object L$0;
            int label;
            final FlowTarget<ResourceT> this$0;

            {
               this.this$0 = var1;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               Function2 var3 = new <anonymous constructor>(this.this$0, var2);
               var3.L$0 = var1;
               return (Continuation)var3;
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               Object var4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
               int var2 = this.label;
               CoroutineScope var3;
               if (var2 != 0) {
                  if (var2 != 1) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var3 = (CoroutineScope)this.L$0;
                  ResultKt.throwOnFailure(var1);
               } else {
                  ResultKt.throwOnFailure(var1);
                  var3 = (CoroutineScope)this.L$0;
                  AsyncGlideSize var9 = (AsyncGlideSize)this.this$0.size;
                  Continuation var5 = (Continuation)this;
                  this.L$0 = var3;
                  this.label = 1;
                  var1 = var9.getSize(var5);
                  if (var1 == var4) {
                     return var4;
                  }
               }

               Size var10 = (Size)var1;
               Ref.ObjectRef var12 = new Ref.ObjectRef();
               FlowTarget var6 = this.this$0;
               synchronized(var3){}

               try {
                  var6.resolvedSize = var10;
                  ArrayList var13 = new ArrayList((Collection)var6.sizeReadyCallbacks);
                  var12.element = var13;
                  var6.sizeReadyCallbacks.clear();
                  Unit var14 = Unit.INSTANCE;
               } finally {
                  ;
               }

               Iterator var11 = ((Iterable)var12.element).iterator();

               while(var11.hasNext()) {
                  ((SizeReadyCallback)var11.next()).onSizeReady(var10.getWidth(), var10.getHeight());
               }

               return Unit.INSTANCE;
            }
         }), 3, (Object)null);
      }

   }

   public Request getRequest() {
      return this.currentRequest;
   }

   public void getSize(SizeReadyCallback var1) {
      Intrinsics.checkNotNullParameter(var1, "cb");
      Size var2 = this.resolvedSize;
      if (var2 != null) {
         var1.onSizeReady(var2.getWidth(), var2.getHeight());
      } else {
         synchronized(this){}

         Throwable var10000;
         label130: {
            boolean var10001;
            try {
               var2 = this.resolvedSize;
            } catch (Throwable var14) {
               var10000 = var14;
               var10001 = false;
               break label130;
            }

            if (var2 != null) {
               try {
                  var1.onSizeReady(var2.getWidth(), var2.getHeight());
                  Unit var15 = Unit.INSTANCE;
               } catch (Throwable var12) {
                  var10000 = var12;
                  var10001 = false;
                  break label130;
               }
            } else {
               try {
                  this.sizeReadyCallbacks.add(var1);
               } catch (Throwable var13) {
                  var10000 = var13;
                  var10001 = false;
                  break label130;
               }
            }

            return;
         }

         Throwable var16 = var10000;
         throw var16;
      }
   }

   public void onDestroy() {
   }

   public void onLoadCleared(Drawable var1) {
      this.lastResource = null;
      this.scope.trySend-JP2dKIU(new Placeholder(Status.CLEARED, var1));
   }

   public void onLoadFailed(Drawable var1) {
      this.scope.trySend-JP2dKIU(new Placeholder(Status.FAILED, var1));
   }

   public boolean onLoadFailed(GlideException var1, Object var2, Target<ResourceT> var3, boolean var4) {
      Intrinsics.checkNotNullParameter(var3, "target");
      Resource var7 = this.lastResource;
      Request var6 = this.currentRequest;
      if (var7 != null) {
         boolean var5;
         if (var6 != null && !var6.isComplete()) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5 && !var6.isRunning()) {
            this.scope.getChannel().trySend-JP2dKIU(var7.asFailure());
         }
      }

      return false;
   }

   public void onLoadStarted(Drawable var1) {
      this.lastResource = null;
      this.scope.trySend-JP2dKIU(new Placeholder(Status.RUNNING, var1));
   }

   public void onResourceReady(ResourceT var1, Transition<? super ResourceT> var2) {
      Intrinsics.checkNotNullParameter(var1, "resource");
      throw new UnsupportedOperationException();
   }

   public boolean onResourceReady(ResourceT var1, Object var2, Target<ResourceT> var3, DataSource var4, boolean var5) {
      Intrinsics.checkNotNullParameter(var1, "resource");
      Intrinsics.checkNotNullParameter(var2, "model");
      Intrinsics.checkNotNullParameter(var3, "target");
      Intrinsics.checkNotNullParameter(var4, "dataSource");
      Request var9 = this.currentRequest;
      boolean var7 = false;
      boolean var6 = var7;
      if (var9 != null) {
         var6 = var7;
         if (var9.isComplete()) {
            var6 = true;
         }
      }

      Status var10;
      if (var6) {
         var10 = Status.SUCCEEDED;
      } else {
         var10 = Status.RUNNING;
      }

      Resource var8 = new Resource(var10, var1, var5, var4);
      this.lastResource = var8;
      this.scope.trySend-JP2dKIU(var8);
      return true;
   }

   public void onStart() {
   }

   public void onStop() {
   }

   public void removeCallback(SizeReadyCallback var1) {
      Intrinsics.checkNotNullParameter(var1, "cb");
      synchronized(this){}

      try {
         this.sizeReadyCallbacks.remove(var1);
      } finally {
         ;
      }

   }

   public void setRequest(Request var1) {
      this.currentRequest = var1;
   }
}
