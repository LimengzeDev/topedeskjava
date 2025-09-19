package io.netty.channel.sctp.nio;

import com.sun.nio.sctp.SctpChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.nio.AbstractNioMessageChannel;
import io.netty.channel.sctp.DefaultSctpServerChannelConfig;
import io.netty.channel.sctp.SctpServerChannel;
import io.netty.channel.sctp.SctpServerChannelConfig;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class NioSctpServerChannel extends AbstractNioMessageChannel implements SctpServerChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);
   private final SctpServerChannelConfig config = new NioSctpServerChannelConfig(this, this, this.javaChannel());

   public NioSctpServerChannel() {
      super((Channel)null, newSocket(), 16);
   }

   private static com.sun.nio.sctp.SctpServerChannel newSocket() {
      try {
         com.sun.nio.sctp.SctpServerChannel var0 = com.sun.nio.sctp.SctpServerChannel.open();
         return var0;
      } catch (IOException var1) {
         throw new ChannelException("Failed to open a server socket.", var1);
      }
   }

   public Set<InetSocketAddress> allLocalAddresses() {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture bindAddress(InetAddress var1) {
      return this.bindAddress(var1, this.newPromise());
   }

   public ChannelFuture bindAddress(InetAddress var1, ChannelPromise var2) {
      if (this.eventLoop().inEventLoop()) {
         try {
            this.javaChannel().bindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final NioSctpServerChannel this$0;
            final InetAddress val$localAddress;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$localAddress = var2;
               this.val$promise = var3;
            }

            public void run() {
               this.this$0.bindAddress(this.val$localAddress, this.val$promise);
            }
         });
      }

      return var2;
   }

   public SctpServerChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.javaChannel().bind(var1, this.config.getBacklog());
   }

   protected void doClose() throws Exception {
      this.javaChannel().close();
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected void doDisconnect() throws Exception {
      throw new UnsupportedOperationException();
   }

   protected void doFinishConnect() throws Exception {
      throw new UnsupportedOperationException();
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      SctpChannel var2 = this.javaChannel().accept();
      if (var2 == null) {
         return 0;
      } else {
         var1.add(new NioSctpChannel(this, var2));
         return 1;
      }
   }

   protected boolean doWriteMessage(Object var1, ChannelOutboundBuffer var2) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected Object filterOutboundMessage(Object var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   public boolean isActive() {
      boolean var1;
      if (this.isOpen() && !this.allLocalAddresses().isEmpty()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   protected com.sun.nio.sctp.SctpServerChannel javaChannel() {
      return (com.sun.nio.sctp.SctpServerChannel)super.javaChannel();
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      try {
         Iterator var1 = this.javaChannel().getAllLocalAddresses().iterator();
         if (var1.hasNext()) {
            SocketAddress var3 = (SocketAddress)var1.next();
            return var3;
         }
      } catch (IOException var2) {
      }

      return null;
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   public InetSocketAddress remoteAddress() {
      return null;
   }

   protected SocketAddress remoteAddress0() {
      return null;
   }

   public ChannelFuture unbindAddress(InetAddress var1) {
      return this.unbindAddress(var1, this.newPromise());
   }

   public ChannelFuture unbindAddress(InetAddress var1, ChannelPromise var2) {
      if (this.eventLoop().inEventLoop()) {
         try {
            this.javaChannel().unbindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final NioSctpServerChannel this$0;
            final InetAddress val$localAddress;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$localAddress = var2;
               this.val$promise = var3;
            }

            public void run() {
               this.this$0.unbindAddress(this.val$localAddress, this.val$promise);
            }
         });
      }

      return var2;
   }

   private final class NioSctpServerChannelConfig extends DefaultSctpServerChannelConfig {
      final NioSctpServerChannel this$0;

      private NioSctpServerChannelConfig(NioSctpServerChannel var1, NioSctpServerChannel var2, com.sun.nio.sctp.SctpServerChannel var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      NioSctpServerChannelConfig(NioSctpServerChannel var1, NioSctpServerChannel var2, com.sun.nio.sctp.SctpServerChannel var3, Object var4) {
         this(var1, var2, var3);
      }

      protected void autoReadCleared() {
         this.this$0.clearReadPending();
      }
   }
}
