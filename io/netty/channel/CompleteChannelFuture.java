package io.netty.channel;

import io.netty.util.concurrent.CompleteFuture;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.Objects;

abstract class CompleteChannelFuture extends CompleteFuture<Void> implements ChannelFuture {
   private final Channel channel;

   protected CompleteChannelFuture(Channel var1, EventExecutor var2) {
      super(var2);
      Objects.requireNonNull(var1, "channel");
      this.channel = var1;
   }

   public ChannelFuture addListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      super.addListener(var1);
      return this;
   }

   public ChannelFuture addListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      super.addListeners(var1);
      return this;
   }

   public ChannelFuture await() throws InterruptedException {
      return this;
   }

   public ChannelFuture awaitUninterruptibly() {
      return this;
   }

   public Channel channel() {
      return this.channel;
   }

   protected EventExecutor executor() {
      EventExecutor var2 = super.executor();
      Object var1 = var2;
      if (var2 == null) {
         var1 = this.channel().eventLoop();
      }

      return (EventExecutor)var1;
   }

   public Void getNow() {
      return null;
   }

   public boolean isVoid() {
      return false;
   }

   public ChannelFuture removeListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      super.removeListener(var1);
      return this;
   }

   public ChannelFuture removeListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      super.removeListeners(var1);
      return this;
   }

   public ChannelFuture sync() throws InterruptedException {
      return this;
   }

   public ChannelFuture syncUninterruptibly() {
      return this;
   }
}
