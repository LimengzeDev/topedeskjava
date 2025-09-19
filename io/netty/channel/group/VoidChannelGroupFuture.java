package io.netty.channel.group;

import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.util.concurrent.Future;
import io.netty.util.concurrent.GenericFutureListener;
import java.util.Collections;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

final class VoidChannelGroupFuture implements ChannelGroupFuture {
   private static final Iterator<ChannelFuture> EMPTY = Collections.emptyList().iterator();
   private final ChannelGroup group;

   VoidChannelGroupFuture(ChannelGroup var1) {
      this.group = var1;
   }

   private static RuntimeException reject() {
      return new IllegalStateException("void future");
   }

   public ChannelGroupFuture addListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      throw reject();
   }

   public ChannelGroupFuture addListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      throw reject();
   }

   public ChannelGroupFuture await() {
      throw reject();
   }

   public boolean await(long var1) {
      throw reject();
   }

   public boolean await(long var1, TimeUnit var3) {
      throw reject();
   }

   public ChannelGroupFuture awaitUninterruptibly() {
      throw reject();
   }

   public boolean awaitUninterruptibly(long var1) {
      throw reject();
   }

   public boolean awaitUninterruptibly(long var1, TimeUnit var3) {
      throw reject();
   }

   public boolean cancel(boolean var1) {
      return false;
   }

   public ChannelGroupException cause() {
      return null;
   }

   public ChannelFuture find(Channel var1) {
      return null;
   }

   public Void get() {
      throw reject();
   }

   public Void get(long var1, TimeUnit var3) {
      throw reject();
   }

   public Void getNow() {
      return null;
   }

   public ChannelGroup group() {
      return this.group;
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

   public boolean isPartialFailure() {
      return false;
   }

   public boolean isPartialSuccess() {
      return false;
   }

   public boolean isSuccess() {
      return false;
   }

   public Iterator<ChannelFuture> iterator() {
      return EMPTY;
   }

   public ChannelGroupFuture removeListener(GenericFutureListener<? extends Future<? super Void>> var1) {
      throw reject();
   }

   public ChannelGroupFuture removeListeners(GenericFutureListener<? extends Future<? super Void>>... var1) {
      throw reject();
   }

   public ChannelGroupFuture sync() {
      throw reject();
   }

   public ChannelGroupFuture syncUninterruptibly() {
      throw reject();
   }
}
