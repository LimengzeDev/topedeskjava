package io.netty.channel.sctp.oio;

import com.sun.nio.sctp.SctpChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.oio.AbstractOioMessageChannel;
import io.netty.channel.sctp.DefaultSctpServerChannelConfig;
import io.netty.channel.sctp.SctpServerChannel;
import io.netty.channel.sctp.SctpServerChannelConfig;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;

public class OioSctpServerChannel extends AbstractOioMessageChannel implements SctpServerChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 1);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(OioSctpServerChannel.class);
   private final SctpServerChannelConfig config;
   private final com.sun.nio.sctp.SctpServerChannel sch;
   private final Selector selector;

   public OioSctpServerChannel() {
      this(newServerSocket());
   }

   public OioSctpServerChannel(com.sun.nio.sctp.SctpServerChannel var1) {
      super((Channel)null);
      Objects.requireNonNull(var1, "sctp server channel");
      this.sch = var1;

      try {
         var1.configureBlocking(false);
         Selector var2 = Selector.open();
         this.selector = var2;
         var1.register(var2, 16);
         OioSctpServerChannelConfig var10 = new OioSctpServerChannelConfig(this, this, var1);
         this.config = var10;
      } catch (Exception var8) {
         ChannelException var3 = new ChannelException("failed to initialize a sctp server channel", var8);
         throw var3;
      } finally {
         try {
            var1.close();
         } catch (IOException var7) {
            logger.warn("Failed to close a sctp server channel.", (Throwable)var7);
         }

      }
   }

   private static com.sun.nio.sctp.SctpServerChannel newServerSocket() {
      try {
         com.sun.nio.sctp.SctpServerChannel var0 = com.sun.nio.sctp.SctpServerChannel.open();
         return var0;
      } catch (IOException var1) {
         throw new ChannelException("failed to create a sctp server channel", var1);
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
            this.sch.bindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final OioSctpServerChannel this$0;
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
      this.sch.bind(var1, this.config.getBacklog());
   }

   protected void doClose() throws Exception {
      try {
         this.selector.close();
      } catch (IOException var2) {
         logger.warn("Failed to close a selector.", (Throwable)var2);
      }

      this.sch.close();
   }

   protected void doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected void doDisconnect() throws Exception {
      throw new UnsupportedOperationException();
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      if (!this.isActive()) {
         return -1;
      } else {
         SctpChannel var8 = null;
         SctpChannel var9 = null;
         byte var5 = 0;
         int var3 = 0;
         int var4 = 0;
         SctpChannel var7 = var8;
         int var2 = var5;

         Throwable var10000;
         label1221: {
            boolean var10001;
            try {
               if (this.selector.select(1000L) <= 0) {
                  return var3;
               }
            } catch (Throwable var143) {
               var10000 = var143;
               var10001 = false;
               break label1221;
            }

            var7 = var8;
            var2 = var5;

            Iterator var10;
            try {
               var10 = this.selector.selectedKeys().iterator();
            } catch (Throwable var142) {
               var10000 = var142;
               var10001 = false;
               break label1221;
            }

            var3 = var4;

            while(true) {
               var7 = var9;
               var2 = var3;

               SelectionKey var11;
               try {
                  var11 = (SelectionKey)var10.next();
               } catch (Throwable var140) {
                  var10000 = var140;
                  var10001 = false;
                  break;
               }

               var7 = var9;
               var2 = var3;

               try {
                  var10.remove();
               } catch (Throwable var139) {
                  var10000 = var139;
                  var10001 = false;
                  break;
               }

               var8 = var9;
               var4 = var3;
               var7 = var9;
               var2 = var3;

               label1223: {
                  try {
                     if (!var11.isAcceptable()) {
                        break label1223;
                     }
                  } catch (Throwable var141) {
                     var10000 = var141;
                     var10001 = false;
                     break;
                  }

                  var7 = var9;
                  var2 = var3;

                  try {
                     var9 = this.sch.accept();
                  } catch (Throwable var138) {
                     var10000 = var138;
                     var10001 = false;
                     break;
                  }

                  var8 = var9;
                  var4 = var3;
                  if (var9 != null) {
                     var7 = var9;
                     var2 = var3;

                     OioSctpChannel var145;
                     try {
                        var145 = new OioSctpChannel;
                     } catch (Throwable var137) {
                        var10000 = var137;
                        var10001 = false;
                        break;
                     }

                     var7 = var9;
                     var2 = var3;

                     try {
                        var145.<init>(this, var9);
                     } catch (Throwable var136) {
                        var10000 = var136;
                        var10001 = false;
                        break;
                     }

                     var7 = var9;
                     var2 = var3;

                     try {
                        var1.add(var145);
                     } catch (Throwable var135) {
                        var10000 = var135;
                        var10001 = false;
                        break;
                     }

                     var4 = var3 + 1;
                     var8 = var9;
                  }
               }

               var7 = var8;
               var2 = var4;

               boolean var6;
               try {
                  var6 = var10.hasNext();
               } catch (Throwable var134) {
                  var10000 = var134;
                  var10001 = false;
                  break;
               }

               var9 = var8;
               var3 = var4;
               if (!var6) {
                  return var4;
               }
            }
         }

         Throwable var144 = var10000;
         logger.warn("Failed to create a new channel from an accepted sctp channel.", var144);
         var3 = var2;
         if (var7 != null) {
            try {
               var7.close();
            } catch (Throwable var133) {
               logger.warn("Failed to close a sctp channel.", var133);
               var3 = var2;
               return var3;
            }

            var3 = var2;
         }

         return var3;
      }
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected Object filterOutboundMessage(Object var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   public boolean isActive() {
      boolean var1;
      if (this.isOpen() && this.localAddress0() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOpen() {
      return this.sch.isOpen();
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      try {
         Iterator var1 = this.sch.getAllLocalAddresses().iterator();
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
            this.sch.unbindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final OioSctpServerChannel this$0;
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

   private final class OioSctpServerChannelConfig extends DefaultSctpServerChannelConfig {
      final OioSctpServerChannel this$0;

      private OioSctpServerChannelConfig(OioSctpServerChannel var1, OioSctpServerChannel var2, com.sun.nio.sctp.SctpServerChannel var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      OioSctpServerChannelConfig(OioSctpServerChannel var1, OioSctpServerChannel var2, com.sun.nio.sctp.SctpServerChannel var3, Object var4) {
         this(var1, var2, var3);
      }

      protected void autoReadCleared() {
         this.this$0.clearReadPending();
      }
   }
}
