package io.netty.channel.sctp.oio;

import com.sun.nio.sctp.Association;
import com.sun.nio.sctp.MessageInfo;
import com.sun.nio.sctp.NotificationHandler;
import io.netty.buffer.ByteBuf;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.oio.AbstractOioMessageChannel;
import io.netty.channel.sctp.DefaultSctpChannelConfig;
import io.netty.channel.sctp.SctpChannel;
import io.netty.channel.sctp.SctpChannelConfig;
import io.netty.channel.sctp.SctpMessage;
import io.netty.channel.sctp.SctpNotificationHandler;
import io.netty.channel.sctp.SctpServerChannel;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.SocketAddress;
import java.nio.ByteBuffer;
import java.nio.channels.SelectionKey;
import java.nio.channels.Selector;
import java.util.Iterator;
import java.util.List;
import java.util.Set;

public class OioSctpChannel extends AbstractOioMessageChannel implements SctpChannel {
   private static final String EXPECTED_TYPE;
   private static final ChannelMetadata METADATA = new ChannelMetadata(false);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(OioSctpChannel.class);
   private final com.sun.nio.sctp.SctpChannel ch;
   private final SctpChannelConfig config;
   private final Selector connectSelector;
   private final NotificationHandler<?> notificationHandler;
   private final Selector readSelector;
   private final Selector writeSelector;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(" (expected: ");
      var0.append(StringUtil.simpleClassName(SctpMessage.class));
      var0.append(')');
      EXPECTED_TYPE = var0.toString();
   }

   public OioSctpChannel() {
      this(openChannel());
   }

   public OioSctpChannel(com.sun.nio.sctp.SctpChannel var1) {
      this((Channel)null, var1);
   }

   public OioSctpChannel(Channel var1, com.sun.nio.sctp.SctpChannel var2) {
      super(var1);
      this.ch = var2;

      try {
         var2.configureBlocking(false);
         Selector var14 = Selector.open();
         this.readSelector = var14;
         Selector var11 = Selector.open();
         this.writeSelector = var11;
         Selector var4 = Selector.open();
         this.connectSelector = var4;
         var2.register(var14, 1);
         var2.register(var11, 4);
         var2.register(var4, 8);
         OioSctpChannelConfig var12 = new OioSctpChannelConfig(this, this, var2);
         this.config = var12;
         SctpNotificationHandler var13 = new SctpNotificationHandler(this);
         this.notificationHandler = var13;
      } catch (Exception var9) {
         ChannelException var3 = new ChannelException("failed to initialize a sctp channel", var9);
         throw var3;
      } finally {
         try {
            var2.close();
         } catch (IOException var8) {
            logger.warn("Failed to close a sctp channel.", (Throwable)var8);
         }

      }
   }

   private static void closeSelector(String var0, Selector var1) {
      try {
         var1.close();
      } catch (IOException var4) {
         InternalLogger var2 = logger;
         StringBuilder var5 = new StringBuilder();
         var5.append("Failed to close a ");
         var5.append(var0);
         var5.append(" selector.");
         var2.warn(var5.toString(), (Throwable)var4);
      }

   }

   private static com.sun.nio.sctp.SctpChannel openChannel() {
      try {
         com.sun.nio.sctp.SctpChannel var0 = com.sun.nio.sctp.SctpChannel.open();
         return var0;
      } catch (IOException var1) {
         throw new ChannelException("Failed to open a sctp channel.", var1);
      }
   }

   public Set<InetSocketAddress> allLocalAddresses() {
      // $FF: Couldn't be decompiled
   }

   public Set<InetSocketAddress> allRemoteAddresses() {
      // $FF: Couldn't be decompiled
   }

   public Association association() {
      try {
         Association var1 = this.ch.association();
         return var1;
      } catch (IOException var2) {
         return null;
      }
   }

   public ChannelFuture bindAddress(InetAddress var1) {
      return this.bindAddress(var1, this.newPromise());
   }

   public ChannelFuture bindAddress(InetAddress var1, ChannelPromise var2) {
      if (this.eventLoop().inEventLoop()) {
         try {
            this.ch.bindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final OioSctpChannel this$0;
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

   public SctpChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.ch.bind(var1);
   }

   protected void doClose() throws Exception {
      closeSelector("read", this.readSelector);
      closeSelector("write", this.writeSelector);
      closeSelector("connect", this.connectSelector);
      this.ch.close();
   }

   protected void doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 != null) {
         this.ch.bind(var2);
      }

      boolean var5;
      label401: {
         Throwable var10000;
         label406: {
            boolean var10001;
            try {
               this.ch.connect(var1);
            } catch (Throwable var35) {
               var10000 = var35;
               var10001 = false;
               break label406;
            }

            boolean var4 = false;

            label396:
            while(true) {
               Set var36;
               Iterator var38;
               while(true) {
                  if (var4) {
                     try {
                        var5 = this.ch.finishConnect();
                        break label401;
                     } catch (Throwable var31) {
                        var10000 = var31;
                        var10001 = false;
                        break label396;
                     }
                  }

                  try {
                     if (this.connectSelector.select(1000L) >= 0) {
                        var36 = this.connectSelector.selectedKeys();
                        var38 = var36.iterator();
                        break;
                     }
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break label396;
                  }
               }

               boolean var3;
               label393: {
                  while(true) {
                     var3 = var4;

                     try {
                        if (!var38.hasNext()) {
                           break label393;
                        }

                        if (((SelectionKey)var38.next()).isConnectable()) {
                           var36.clear();
                           break;
                        }
                     } catch (Throwable var34) {
                        var10000 = var34;
                        var10001 = false;
                        break label396;
                     }
                  }

                  var3 = true;
               }

               try {
                  var36.clear();
               } catch (Throwable var32) {
                  var10000 = var32;
                  var10001 = false;
                  break;
               }

               var4 = var3;
            }
         }

         Throwable var37 = var10000;
         this.doClose();
         throw var37;
      }

      if (!var5) {
         this.doClose();
      }

   }

   protected void doDisconnect() throws Exception {
      this.doClose();
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      boolean var4 = this.readSelector.isOpen();
      byte var3 = 0;
      if (!var4) {
         return 0;
      } else {
         boolean var2;
         if (this.readSelector.select(1000L) > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            return 0;
         } else {
            this.readSelector.selectedKeys().clear();
            RecvByteBufAllocator.Handle var6 = this.unsafe().recvBufAllocHandle();
            ByteBuf var5 = var6.allocate(this.config().getAllocator());

            byte var22;
            label217: {
               Throwable var10000;
               label208: {
                  MessageInfo var7;
                  ByteBuffer var8;
                  boolean var10001;
                  try {
                     var8 = var5.nioBuffer(var5.writerIndex(), var5.writableBytes());
                     var7 = this.ch.receive(var8, (Object)null, this.notificationHandler);
                  } catch (Throwable var20) {
                     var10000 = var20;
                     var10001 = false;
                     break label208;
                  }

                  if (var7 == null) {
                     var5.release();
                     return 0;
                  }

                  label191:
                  try {
                     var8.flip();
                     var6.lastBytesRead(var8.remaining());
                     SctpMessage var23 = new SctpMessage(var7, var5.writerIndex(var5.writerIndex() + var6.lastBytesRead()));
                     var1.add(var23);
                     break label217;
                  } catch (Throwable var19) {
                     var10000 = var19;
                     var10001 = false;
                     break label191;
                  }
               }

               Throwable var21 = var10000;

               try {
                  PlatformDependent.throwException(var21);
               } finally {
                  var5.release();
               }

               var22 = var3;
               return var22;
            }

            var22 = 1;
            return var22;
         }
      }
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      if (this.writeSelector.isOpen()) {
         int var3 = var1.size();
         if (this.writeSelector.select(1000L) > 0) {
            Set var5 = this.writeSelector.selectedKeys();
            if (var5.isEmpty()) {
               return;
            }

            Iterator var6 = var5.iterator();
            int var2 = 0;

            do {
               if (var2 == var3) {
                  return;
               }

               var6.next();
               var6.remove();
               SctpMessage var7 = (SctpMessage)var1.current();
               if (var7 == null) {
                  return;
               }

               ByteBuf var8 = var7.content();
               int var4 = var8.readableBytes();
               ByteBuffer var9;
               if (var8.nioBufferCount() != -1) {
                  var9 = var8.nioBuffer();
               } else {
                  var9 = ByteBuffer.allocate(var4);
                  var8.getBytes(var8.readerIndex(), var9);
                  var9.flip();
               }

               MessageInfo var10 = MessageInfo.createOutgoing(this.association(), (SocketAddress)null, var7.streamIdentifier());
               var10.payloadProtocolID(var7.protocolIdentifier());
               var10.streamNumber(var7.streamIdentifier());
               var10.unordered(var7.isUnordered());
               this.ch.send(var9, var10);
               ++var2;
               var1.remove();
            } while(var6.hasNext());
         }

      }
   }

   protected Object filterOutboundMessage(Object var1) throws Exception {
      if (var1 instanceof SctpMessage) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("unsupported message type: ");
         var2.append(StringUtil.simpleClassName(var1));
         var2.append(EXPECTED_TYPE);
         throw new UnsupportedOperationException(var2.toString());
      }
   }

   public boolean isActive() {
      boolean var1;
      if (this.isOpen() && this.association() != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isOpen() {
      return this.ch.isOpen();
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      try {
         Iterator var1 = this.ch.getAllLocalAddresses().iterator();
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

   public SctpServerChannel parent() {
      return (SctpServerChannel)super.parent();
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      try {
         Iterator var1 = this.ch.getRemoteAddresses().iterator();
         if (var1.hasNext()) {
            SocketAddress var3 = (SocketAddress)var1.next();
            return var3;
         }
      } catch (IOException var2) {
      }

      return null;
   }

   public ChannelFuture unbindAddress(InetAddress var1) {
      return this.unbindAddress(var1, this.newPromise());
   }

   public ChannelFuture unbindAddress(InetAddress var1, ChannelPromise var2) {
      if (this.eventLoop().inEventLoop()) {
         try {
            this.ch.unbindAddress(var1);
            var2.setSuccess();
         } catch (Throwable var4) {
            var2.setFailure(var4);
            return var2;
         }
      } else {
         this.eventLoop().execute(new Runnable(this, var1, var2) {
            final OioSctpChannel this$0;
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

   private final class OioSctpChannelConfig extends DefaultSctpChannelConfig {
      final OioSctpChannel this$0;

      private OioSctpChannelConfig(OioSctpChannel var1, OioSctpChannel var2, com.sun.nio.sctp.SctpChannel var3) {
         super(var2, var3);
         this.this$0 = var1;
      }

      // $FF: synthetic method
      OioSctpChannelConfig(OioSctpChannel var1, OioSctpChannel var2, com.sun.nio.sctp.SctpChannel var3, Object var4) {
         this(var1, var2, var3);
      }

      protected void autoReadCleared() {
         this.this$0.clearReadPending();
      }
   }
}
