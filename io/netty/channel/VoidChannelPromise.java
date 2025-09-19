package io.netty.channel;

import io.netty.util.concurrent.AbstractFuture;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.Objects;
import java.util.concurrent.TimeUnit;

public final class VoidChannelPromise extends AbstractFuture<Void> implements ChannelPromise {
   private final Channel channel;
   private final ChannelFutureListener fireExceptionListener;

   public VoidChannelPromise(Channel var1, boolean var2) {
      Objects.requireNonNull(var1, "channel");
      this.channel = var1;
      if (var2) {
         this.fireExceptionListener = new ChannelFutureListener(this) {
            final VoidChannelPromise this$0;

            {
               this.this$0 = var1;
            }

            public void operationComplete(ChannelFuture var1) throws Exception {
               Throwable var2 = var1.cause();
               if (var2 != null) {
                  this.this$0.fireException0(var2);
               }

            }
         };
      } else {
         this.fireExceptionListener = null;
      }

   }

   private static void fail() {
      throw new IllegalStateException("void future");
   }

   private void fireException0(Throwable var1) {
      if (this.fireExceptionListener != null && this.channel.isRegistered()) {
         this.channel.pipeline().fireExceptionCaught(var1);
      }

   }

   public VoidChannelPromise addListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      fail();
      return this;
   }

   public VoidChannelPromise addListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      fail();
      return this;
   }

   public VoidChannelPromise await() throws InterruptedException {
      if (!Thread.interrupted()) {
         return this;
      } else {
         throw new InterruptedException();
      }
   }

   public boolean await(long var1) {
      fail();
      return false;
   }

   public boolean await(long var1, TimeUnit var3) {
      fail();
      return false;
   }

   public VoidChannelPromise awaitUninterruptibly() {
      fail();
      return this;
   }

   public boolean awaitUninterruptibly(long var1) {
      fail();
      return false;
   }

   public boolean awaitUninterruptibly(long var1, TimeUnit var3) {
      fail();
      return false;
   }

   public boolean cancel(boolean var1) {
      return false;
   }

   public Throwable cause() {
      return null;
   }

   public Channel channel() {
      return this.channel;
   }

   public Void getNow() {
      return null;
   }

   public boolean isCancellable() {
      return false;
   }

   public boolean isCancelled() {
      return false;
   }

   public boolean isDone() {
      return false;
   }

   public boolean isSuccess() {
      return false;
   }

   public boolean isVoid() {
      return true;
   }

   public VoidChannelPromise removeListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      return this;
   }

   public VoidChannelPromise removeListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      return this;
   }

   public VoidChannelPromise setFailure(Throwable var1) {
      this.fireException0(var1);
      return this;
   }

   public VoidChannelPromise setSuccess() {
      return this;
   }

   public VoidChannelPromise setSuccess(Void var1) {
      return this;
   }

   public boolean setUncancellable() {
      return true;
   }

   public VoidChannelPromise sync() {
      fail();
      return this;
   }

   public VoidChannelPromise syncUninterruptibly() {
      fail();
      return this;
   }

   public boolean tryFailure(Throwable var1) {
      this.fireException0(var1);
      return false;
   }

   public boolean trySuccess() {
      return false;
   }

   public boolean trySuccess(Void var1) {
      return false;
   }

   public ChannelPromise unvoid() {
      DefaultChannelPromise var1 = new DefaultChannelPromise(this.channel);
      ChannelFutureListener var2 = this.fireExceptionListener;
      if (var2 != null) {
         var1.addListener(var2);
      }

      return var1;
   }
}
