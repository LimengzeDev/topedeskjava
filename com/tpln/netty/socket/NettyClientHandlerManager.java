package com.tpln.netty.socket;

import java.util.ArrayList;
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
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.GlobalScope;

@Metadata(
   d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0005¢\u0006\u0002\u0010\u0002J\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005J\u001e\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00072\u0006\u0010\u0015\u001a\u00020\u00162\u0006\u0010\u0017\u001a\u00020\u0018J\u0006\u0010\u0019\u001a\u00020\u0011J\u000e\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0005R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u000e¢\u0006\u0002\n\u0000R$\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0007@FX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\fR\u001a\u0010\r\u001a\u00020\u0007X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\n\"\u0004\b\u000f\u0010\f¨\u0006\u001b"},
   d2 = {"Lcom/tpln/netty/socket/NettyClientHandlerManager;", "", "()V", "mConnectedCallbackOut", "", "Lcom/tpln/netty/socket/NettyConnectListener;", "value", "", "mIsChannelActive", "getMIsChannelActive", "()Z", "setMIsChannelActive", "(Z)V", "mIsChannelActiveAndAuth", "getMIsChannelActiveAndAuth", "setMIsChannelActiveAndAuth", "addConnectListener", "", "listener", "callBackResult", "isSuccess", "code", "", "msg", "", "clearListener", "removeConnectListener", "netty_release"},
   k = 1,
   mv = {1, 6, 0},
   xi = 48
)
public final class NettyClientHandlerManager {
   private List<NettyConnectListener> mConnectedCallbackOut = (List)(new ArrayList());
   private boolean mIsChannelActive;
   private boolean mIsChannelActiveAndAuth;

   public final void addConnectListener(NettyConnectListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      if (!this.mConnectedCallbackOut.contains(var1)) {
         this.mConnectedCallbackOut.add(var1);
      }

   }

   public final void callBackResult(boolean var1, int var2, String var3) {
      Intrinsics.checkNotNullParameter(var3, "msg");
      Iterator var4 = ((Iterable)this.mConnectedCallbackOut).iterator();

      while(var4.hasNext()) {
         NettyConnectListener var5 = (NettyConnectListener)var4.next();
         BuildersKt.launch$default((CoroutineScope)GlobalScope.INSTANCE, (CoroutineContext)Dispatchers.getMain(), (CoroutineStart)null, (Function2)(new Function2<CoroutineScope, Continuation<? super Unit>, Object>(var5, var1, var2, var3, (Continuation)null) {
            final int $code;
            final boolean $isSuccess;
            final NettyConnectListener $it;
            final String $msg;
            int label;

            {
               this.$it = var1;
               this.$isSuccess = var2;
               this.$code = var3;
               this.$msg = var4;
            }

            public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
               return (Continuation)(new <anonymous constructor>(this.$it, this.$isSuccess, this.$code, this.$msg, var2));
            }

            public final Object invoke(CoroutineScope var1, Continuation<? super Unit> var2) {
               return ((<undefinedtype>)this.create(var1, var2)).invokeSuspend(Unit.INSTANCE);
            }

            public final Object invokeSuspend(Object var1) {
               IntrinsicsKt.getCOROUTINE_SUSPENDED();
               if (this.label == 0) {
                  ResultKt.throwOnFailure(var1);
                  this.$it.onConnect(this.$isSuccess, this.$code, this.$msg);
                  return Unit.INSTANCE;
               } else {
                  throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
               }
            }
         }), 2, (Object)null);
      }

   }

   public final void clearListener() {
      this.mConnectedCallbackOut.clear();
   }

   public final boolean getMIsChannelActive() {
      return this.mIsChannelActive;
   }

   public final boolean getMIsChannelActiveAndAuth() {
      return this.mIsChannelActiveAndAuth;
   }

   public final void removeConnectListener(NettyConnectListener var1) {
      Intrinsics.checkNotNullParameter(var1, "listener");
      Iterator var2 = this.mConnectedCallbackOut.iterator();

      while(var2.hasNext()) {
         if (Intrinsics.areEqual((NettyConnectListener)var2.next(), var1)) {
            var2.remove();
         }
      }

   }

   public final void setMIsChannelActive(boolean var1) {
      this.mIsChannelActive = var1;
      if (!var1) {
         this.mIsChannelActiveAndAuth = false;
      }

   }

   public final void setMIsChannelActiveAndAuth(boolean var1) {
      this.mIsChannelActiveAndAuth = var1;
   }
}
