package io.netty.channel.socket.oio;

import io.netty.buffer.ByteBuf;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.oio.AbstractOioMessageChannel;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.DatagramChannelConfig;
import io.netty.util.internal.EmptyArrays;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.StringUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.io.IOException;
import java.net.DatagramPacket;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.MulticastSocket;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.nio.channels.NotYetConnectedException;
import java.util.List;
import java.util.Locale;

public class OioDatagramChannel extends AbstractOioMessageChannel implements DatagramChannel {
   private static final String EXPECTED_TYPES;
   private static final ChannelMetadata METADATA = new ChannelMetadata(true);
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(OioDatagramChannel.class);
   private final OioDatagramChannelConfig config;
   private final MulticastSocket socket;
   private final DatagramPacket tmpPacket;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(" (expected: ");
      var0.append(StringUtil.simpleClassName(io.netty.channel.socket.DatagramPacket.class));
      var0.append(", ");
      var0.append(StringUtil.simpleClassName(AddressedEnvelope.class));
      var0.append('<');
      var0.append(StringUtil.simpleClassName(ByteBuf.class));
      var0.append(", ");
      var0.append(StringUtil.simpleClassName(SocketAddress.class));
      var0.append(">, ");
      var0.append(StringUtil.simpleClassName(ByteBuf.class));
      var0.append(')');
      EXPECTED_TYPES = var0.toString();
   }

   public OioDatagramChannel() {
      this(newSocket());
   }

   public OioDatagramChannel(MulticastSocket var1) {
      super((Channel)null);
      this.tmpPacket = new DatagramPacket(EmptyArrays.EMPTY_BYTES, 0);
      boolean var6 = false;

      try {
         var6 = true;
         var1.setSoTimeout(1000);
         var1.setBroadcast(false);
         var6 = false;
      } catch (SocketException var7) {
         ChannelException var2 = new ChannelException("Failed to configure the datagram socket timeout.", var7);
         throw var2;
      } finally {
         if (var6) {
            var1.close();
         }
      }

      this.socket = var1;
      this.config = new DefaultOioDatagramChannelConfig(this, var1);
   }

   private void ensureBound() {
      if (!this.isActive()) {
         StringBuilder var1 = new StringBuilder();
         var1.append(DatagramChannel.class.getName());
         var1.append(" must be bound to join a group.");
         throw new IllegalStateException(var1.toString());
      }
   }

   private static MulticastSocket newSocket() {
      try {
         MulticastSocket var0 = new MulticastSocket((SocketAddress)null);
         return var0;
      } catch (Exception var1) {
         throw new ChannelException("failed to create a new socket", var1);
      }
   }

   public ChannelFuture block(InetAddress var1, InetAddress var2) {
      return this.newFailedFuture(new UnsupportedOperationException());
   }

   public ChannelFuture block(InetAddress var1, InetAddress var2, ChannelPromise var3) {
      var3.setFailure(new UnsupportedOperationException());
      return var3;
   }

   public ChannelFuture block(InetAddress var1, NetworkInterface var2, InetAddress var3) {
      return this.newFailedFuture(new UnsupportedOperationException());
   }

   public ChannelFuture block(InetAddress var1, NetworkInterface var2, InetAddress var3, ChannelPromise var4) {
      var4.setFailure(new UnsupportedOperationException());
      return var4;
   }

   public DatagramChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.socket.bind(var1);
   }

   protected void doClose() throws Exception {
      this.socket.close();
   }

   protected void doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 != null) {
         this.socket.bind(var2);
      }

      try {
         this.socket.connect(var1);
      } finally {
         label53:
         try {
            this.socket.close();
         } catch (Throwable var7) {
            logger.warn("Failed to close a socket.", var7);
            break label53;
         }

      }
   }

   protected void doDisconnect() throws Exception {
      this.socket.disconnect();
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      DatagramChannelConfig var3 = this.config();
      RecvByteBufAllocator.Handle var4 = this.unsafe().recvBufAllocHandle();
      ByteBuf var39 = var3.getAllocator().heapBuffer(var4.guess());

      Throwable var37;
      Throwable var10000;
      label218: {
         label222: {
            SocketException var38;
            boolean var10001;
            try {
               try {
                  this.tmpPacket.setAddress((InetAddress)null);
                  this.tmpPacket.setData(var39.array(), var39.arrayOffset(), var39.capacity());
                  this.socket.receive(this.tmpPacket);
                  InetSocketAddress var5 = (InetSocketAddress)this.tmpPacket.getSocketAddress();
                  var4.lastBytesRead(this.tmpPacket.getLength());
                  io.netty.channel.socket.DatagramPacket var6 = new io.netty.channel.socket.DatagramPacket(var39.writerIndex(var4.lastBytesRead()), this.localAddress(), var5);
                  var1.add(var6);
                  return 1;
               } catch (SocketTimeoutException var34) {
                  break label222;
               } catch (SocketException var35) {
                  var38 = var35;
               }
            } catch (Throwable var36) {
               var37 = var36;

               try {
                  PlatformDependent.throwException(var37);
               } catch (Throwable var33) {
                  var10000 = var33;
                  var10001 = false;
                  break label218;
               }

               var39.release();
               return -1;
            }

            boolean var2;
            try {
               var2 = var38.getMessage().toLowerCase(Locale.US).contains("socket closed");
            } catch (Throwable var32) {
               var10000 = var32;
               var10001 = false;
               break label218;
            }

            if (var2) {
               var39.release();
               return -1;
            }

            try {
               throw var38;
            } catch (Throwable var31) {
               var10000 = var31;
               var10001 = false;
               break label218;
            }
         }

         var39.release();
         return 0;
      }

      var37 = var10000;
      var39.release();
      throw var37;
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      while(true) {
         Object var3 = var1.current();
         if (var3 == null) {
            return;
         }

         SocketAddress var4;
         ByteBuf var12;
         if (var3 instanceof AddressedEnvelope) {
            AddressedEnvelope var11 = (AddressedEnvelope)var3;
            var4 = var11.recipient();
            var12 = (ByteBuf)var11.content();
         } else {
            var12 = (ByteBuf)var3;
            var4 = null;
         }

         Exception var10000;
         label73: {
            int var2 = var12.readableBytes();
            boolean var10001;
            if (var4 != null) {
               try {
                  this.tmpPacket.setSocketAddress(var4);
               } catch (Exception var9) {
                  var10000 = var9;
                  var10001 = false;
                  break label73;
               }
            } else {
               label72: {
                  try {
                     if (this.isConnected()) {
                        this.tmpPacket.setAddress((InetAddress)null);
                        break label72;
                     }
                  } catch (Exception var10) {
                     var10000 = var10;
                     var10001 = false;
                     break label73;
                  }

                  try {
                     NotYetConnectedException var13 = new NotYetConnectedException();
                     throw var13;
                  } catch (Exception var8) {
                     var10000 = var8;
                     var10001 = false;
                     break label73;
                  }
               }
            }

            label74: {
               try {
                  if (var12.hasArray()) {
                     this.tmpPacket.setData(var12.array(), var12.arrayOffset() + var12.readerIndex(), var2);
                     break label74;
                  }
               } catch (Exception var7) {
                  var10000 = var7;
                  var10001 = false;
                  break label73;
               }

               try {
                  byte[] var15 = new byte[var2];
                  var12.getBytes(var12.readerIndex(), var15);
                  this.tmpPacket.setData(var15);
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
                  break label73;
               }
            }

            try {
               this.socket.send(this.tmpPacket);
               var1.remove();
               continue;
            } catch (Exception var5) {
               var10000 = var5;
               var10001 = false;
            }
         }

         Exception var14 = var10000;
         var1.remove(var14);
      }
   }

   protected Object filterOutboundMessage(Object var1) {
      if (!(var1 instanceof io.netty.channel.socket.DatagramPacket) && !(var1 instanceof ByteBuf)) {
         if (var1 instanceof AddressedEnvelope && ((AddressedEnvelope)var1).content() instanceof ByteBuf) {
            return var1;
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("unsupported message type: ");
            var2.append(StringUtil.simpleClassName(var1));
            var2.append(EXPECTED_TYPES);
            throw new UnsupportedOperationException(var2.toString());
         }
      } else {
         return var1;
      }
   }

   public boolean isActive() {
      boolean var1;
      if (!this.isOpen() || (!(Boolean)this.config.getOption(ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION) || !this.isRegistered()) && !this.socket.isBound()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isConnected() {
      return this.socket.isConnected();
   }

   public boolean isOpen() {
      return this.socket.isClosed() ^ true;
   }

   public ChannelFuture joinGroup(InetAddress var1) {
      return this.joinGroup(var1, this.newPromise());
   }

   public ChannelFuture joinGroup(InetAddress var1, ChannelPromise var2) {
      this.ensureBound();

      try {
         this.socket.joinGroup(var1);
         var2.setSuccess();
      } catch (IOException var3) {
         var2.setFailure(var3);
      }

      return var2;
   }

   public ChannelFuture joinGroup(InetAddress var1, NetworkInterface var2, InetAddress var3) {
      return this.newFailedFuture(new UnsupportedOperationException());
   }

   public ChannelFuture joinGroup(InetAddress var1, NetworkInterface var2, InetAddress var3, ChannelPromise var4) {
      var4.setFailure(new UnsupportedOperationException());
      return var4;
   }

   public ChannelFuture joinGroup(InetSocketAddress var1, NetworkInterface var2) {
      return this.joinGroup(var1, var2, this.newPromise());
   }

   public ChannelFuture joinGroup(InetSocketAddress var1, NetworkInterface var2, ChannelPromise var3) {
      this.ensureBound();

      try {
         this.socket.joinGroup(var1, var2);
         var3.setSuccess();
      } catch (IOException var4) {
         var3.setFailure(var4);
      }

      return var3;
   }

   public ChannelFuture leaveGroup(InetAddress var1) {
      return this.leaveGroup(var1, this.newPromise());
   }

   public ChannelFuture leaveGroup(InetAddress var1, ChannelPromise var2) {
      try {
         this.socket.leaveGroup(var1);
         var2.setSuccess();
      } catch (IOException var3) {
         var2.setFailure(var3);
      }

      return var2;
   }

   public ChannelFuture leaveGroup(InetAddress var1, NetworkInterface var2, InetAddress var3) {
      return this.newFailedFuture(new UnsupportedOperationException());
   }

   public ChannelFuture leaveGroup(InetAddress var1, NetworkInterface var2, InetAddress var3, ChannelPromise var4) {
      var4.setFailure(new UnsupportedOperationException());
      return var4;
   }

   public ChannelFuture leaveGroup(InetSocketAddress var1, NetworkInterface var2) {
      return this.leaveGroup(var1, var2, this.newPromise());
   }

   public ChannelFuture leaveGroup(InetSocketAddress var1, NetworkInterface var2, ChannelPromise var3) {
      try {
         this.socket.leaveGroup(var1, var2);
         var3.setSuccess();
      } catch (IOException var4) {
         var3.setFailure(var4);
      }

      return var3;
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return this.socket.getLocalSocketAddress();
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      return this.socket.getRemoteSocketAddress();
   }
}
