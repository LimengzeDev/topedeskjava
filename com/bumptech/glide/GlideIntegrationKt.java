package com.bumptech.glide;

import com.bumptech.glide.request.RequestListener;
import com.bumptech.glide.request.target.Target;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;

@Metadata(
   d1 = {"\u0000\"\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a?\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u0002\"\u0018\b\u0001\u0010\u0003*\b\u0012\u0004\u0012\u0002H\u00020\u0004*\b\u0012\u0004\u0012\u0002H\u00020\u0005*\b\u0012\u0004\u0012\u0002H\u00020\u00062\u0006\u0010\u0007\u001a\u0002H\u0003H\u0000¢\u0006\u0002\u0010\b\u001a\u0018\u0010\t\u001a\n \u000b*\u0004\u0018\u00010\n0\n*\u0006\u0012\u0002\b\u00030\u0006H\u0000¨\u0006\f"},
   d2 = {"intoDirect", "", "ResourceT", "TargetAndRequestListenerT", "Lcom/bumptech/glide/request/target/Target;", "Lcom/bumptech/glide/request/RequestListener;", "Lcom/bumptech/glide/RequestBuilder;", "targetAndRequestListener", "(Lcom/bumptech/glide/RequestBuilder;Lcom/bumptech/glide/request/target/Target;)V", "requestManager", "Lcom/bumptech/glide/RequestManager;", "kotlin.jvm.PlatformType", "glide_release"},
   k = 2,
   mv = {1, 6, 0},
   xi = 48
)
public final class GlideIntegrationKt {
   // $FF: synthetic method
   public static void $r8$lambda$aEWFAgZwJxMCmZ_CfNpwzw6F1Ac/* $FF was: $r8$lambda$aEWFAgZwJxMCmZ-CfNpwzw6F1Ac*/(Runnable var0) {
      intoDirect$lambda-0(var0);
   }

   public static final <ResourceT, TargetAndRequestListenerT extends Target<ResourceT> & RequestListener<ResourceT>> void intoDirect(RequestBuilder<ResourceT> var0, TargetAndRequestListenerT var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "targetAndRequestListener");
      var0.into(var1, (RequestListener)var1, GlideIntegrationKt$$ExternalSyntheticLambda0.INSTANCE);
   }

   private static final void intoDirect$lambda_0/* $FF was: intoDirect$lambda-0*/(Runnable var0) {
      var0.run();
   }

   public static final RequestManager requestManager(RequestBuilder<?> var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      return var0.getRequestManager();
   }
}
