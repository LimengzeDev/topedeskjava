package io.netty.channel.socket.nio;

import io.netty.buffer.ByteBuf;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelException;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOption;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultAddressedEnvelope;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.nio.AbstractNioMessageChannel;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.DatagramChannelConfig;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.socket.InternetProtocolFamily;
import io.netty.util.internal.PlatformDependent;
import io.netty.util.internal.SocketUtils;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.nio.channels.MembershipKey;
import java.nio.channels.spi.SelectorProvider;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;

public final class NioDatagramChannel extends AbstractNioMessageChannel implements DatagramChannel {
   private static final SelectorProvider DEFAULT_SELECTOR_PROVIDER = SelectorProvider.provider();
   private static final String EXPECTED_TYPES;
   private static final ChannelMetadata METADATA = new ChannelMetadata(true);
   private final DatagramChannelConfig config;
   private Map<InetAddress, List<MembershipKey>> memberships;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(" (expected: ");
      var0.append(StringUtil.simpleClassName(DatagramPacket.class));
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

   public NioDatagramChannel() {
      this(newSocket(DEFAULT_SELECTOR_PROVIDER));
   }

   public NioDatagramChannel(InternetProtocolFamily var1) {
      this(newSocket(DEFAULT_SELECTOR_PROVIDER, var1));
   }

   public NioDatagramChannel(java.nio.channels.DatagramChannel var1) {
      super((Channel)null, var1, 1);
      this.config = new NioDatagramChannelConfig(this, var1);
   }

   public NioDatagramChannel(SelectorProvider var1) {
      this(newSocket(var1));
   }

   public NioDatagramChannel(SelectorProvider var1, InternetProtocolFamily var2) {
      this(newSocket(var1, var2));
   }

   private static void checkJavaVersion() {
      if (PlatformDependent.javaVersion() < 7) {
         throw new UnsupportedOperationException("Only supported on java 7+.");
      }
   }

   private void doBind0(SocketAddress var1) throws Exception {
      if (PlatformDependent.javaVersion() >= 7) {
         SocketUtils.bind(this.javaChannel(), var1);
      } else {
         this.javaChannel().socket().bind(var1);
      }

   }

   private static boolean isSingleDirectBuffer(ByteBuf var0) {
      boolean var2 = var0.isDirect();
      boolean var1 = true;
      if (!var2 || var0.nioBufferCount() != 1) {
         var1 = false;
      }

      return var1;
   }

   private static java.nio.channels.DatagramChannel newSocket(SelectorProvider var0) {
      try {
         java.nio.channels.DatagramChannel var2 = var0.openDatagramChannel();
         return var2;
      } catch (IOException var1) {
         throw new ChannelException("Failed to open a socket.", var1);
      }
   }

   private static java.nio.channels.DatagramChannel newSocket(SelectorProvider var0, InternetProtocolFamily var1) {
      if (var1 == null) {
         return newSocket(var0);
      } else {
         checkJavaVersion();

         try {
            java.nio.channels.DatagramChannel var3 = var0.openDatagramChannel(ProtocolFamilyConverter.convert(var1));
            return var3;
         } catch (IOException var2) {
            throw new ChannelException("Failed to open a socket.", var2);
         }
      }
   }

   public ChannelFuture block(InetAddress var1, InetAddress var2) {
      return this.block(var1, var2, this.newPromise());
   }

   public ChannelFuture block(InetAddress var1, InetAddress var2, ChannelPromise var3) {
      try {
         ChannelFuture var5 = this.block(var1, NetworkInterface.getByInetAddress(this.localAddress().getAddress()), var2, var3);
         return var5;
      } catch (SocketException var4) {
         var3.setFailure(var4);
         return var3;
      }
   }

   public ChannelFuture block(InetAddress var1, NetworkInterface var2, InetAddress var3) {
      return this.block(var1, var2, var3, this.newPromise());
   }

   public ChannelFuture block(InetAddress param1, NetworkInterface param2, InetAddress param3, ChannelPromise param4) {
      // $FF: Couldn't be decompiled
   }

   void clearReadPending0() {
      this.clearReadPending();
   }

   protected boolean closeOnReadError(Throwable var1) {
      return var1 instanceof SocketException ? false : super.closeOnReadError(var1);
   }

   public DatagramChannelConfig config() {
      return this.config;
   }

   protected boolean continueOnWriteError() {
      return true;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.doBind0(var1);
   }

   protected void doClose() throws Exception {
      this.javaChannel().close();
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (var2 != null) {
         this.doBind0(var2);
      }

      try {
         this.javaChannel().connect(var1);
         return true;
      } finally {
         this.doClose();
      }
   }

   protected void doDisconnect() throws Exception {
      this.javaChannel().disconnect();
   }

   protected void doFinishConnect() throws Exception {
      throw new Error();
   }

   protected int doReadMessages(List<Object> var1) throws Exception {
      java.nio.channels.DatagramChannel var5 = this.javaChannel();
      DatagramChannelConfig var3 = this.config();
      RecvByteBufAllocator.Handle var4 = this.unsafe().recvBufAllocHandle();
      ByteBuf var20 = var4.allocate(var3.getAllocator());
      var4.attemptedBytesRead(var20.writableBytes());

      Throwable var10000;
      label121: {
         int var2;
         ByteBuffer var6;
         boolean var10001;
         InetSocketAddress var21;
         try {
            var6 = var20.internalNioBuffer(var20.writerIndex(), var20.writableBytes());
            var2 = var6.position();
            var21 = (InetSocketAddress)var5.receive(var6);
         } catch (Throwable var18) {
            var10000 = var18;
            var10001 = false;
            break label121;
         }

         if (var21 == null) {
            var20.release();
            return 0;
         }

         label112:
         try {
            var4.lastBytesRead(var6.position() - var2);
            DatagramPacket var22 = new DatagramPacket(var20.writerIndex(var20.writerIndex() + var4.lastBytesRead()), this.localAddress(), var21);
            var1.add(var22);
            return 1;
         } catch (Throwable var17) {
            var10000 = var17;
            var10001 = false;
            break label112;
         }
      }

      Throwable var19 = var10000;

      try {
         PlatformDependent.throwException(var19);
      } finally {
         var20.release();
      }

      return -1;
   }

   protected boolean doWriteMessage(Object var1, ChannelOutboundBuffer var2) throws Exception {
      SocketAddress var5;
      ByteBuf var7;
      if (var1 instanceof AddressedEnvelope) {
         AddressedEnvelope var6 = (AddressedEnvelope)var1;
         var5 = var6.recipient();
         var7 = (ByteBuf)var6.content();
      } else {
         var7 = (ByteBuf)var1;
         var5 = null;
      }

      int var3 = var7.readableBytes();
      boolean var4 = true;
      if (var3 == 0) {
         return true;
      } else {
         ByteBuffer var8;
         if (var7.nioBufferCount() == 1) {
            var8 = var7.internalNioBuffer(var7.readerIndex(), var3);
         } else {
            var8 = var7.nioBuffer(var7.readerIndex(), var3);
         }

         if (var5 != null) {
            var3 = this.javaChannel().send(var8, var5);
         } else {
            var3 = this.javaChannel().write(var8);
         }

         if (var3 <= 0) {
            var4 = false;
         }

         return var4;
      }
   }

   protected Object filterOutboundMessage(Object var1) {
      ByteBuf var3;
      if (var1 instanceof DatagramPacket) {
         DatagramPacket var5 = (DatagramPacket)var1;
         var3 = (ByteBuf)var5.content();
         return isSingleDirectBuffer(var3) ? var5 : new DatagramPacket(this.newDirectBuffer(var5, var3), (InetSocketAddress)var5.recipient());
      } else if (var1 instanceof ByteBuf) {
         var3 = (ByteBuf)var1;
         return isSingleDirectBuffer(var3) ? var3 : this.newDirectBuffer(var3);
      } else {
         if (var1 instanceof AddressedEnvelope) {
            AddressedEnvelope var2 = (AddressedEnvelope)var1;
            if (var2.content() instanceof ByteBuf) {
               var3 = (ByteBuf)var2.content();
               if (isSingleDirectBuffer(var3)) {
                  return var2;
               }

               return new DefaultAddressedEnvelope(this.newDirectBuffer(var2, var3), var2.recipient());
            }
         }

         StringBuilder var4 = new StringBuilder();
         var4.append("unsupported message type: ");
         var4.append(StringUtil.simpleClassName(var1));
         var4.append(EXPECTED_TYPES);
         throw new UnsupportedOperationException(var4.toString());
      }
   }

   public boolean isActive() {
      java.nio.channels.DatagramChannel var2 = this.javaChannel();
      boolean var1;
      if (!var2.isOpen() || (!(Boolean)this.config.getOption(ChannelOption.DATAGRAM_CHANNEL_ACTIVE_ON_REGISTRATION) || !this.isRegistered()) && !var2.socket().isBound()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isConnected() {
      return this.javaChannel().isConnected();
   }

   protected java.nio.channels.DatagramChannel javaChannel() {
      return (java.nio.channels.DatagramChannel)super.javaChannel();
   }

   public ChannelFuture joinGroup(InetAddress var1) {
      return this.joinGroup(var1, this.newPromise());
   }

   public ChannelFuture joinGroup(InetAddress var1, ChannelPromise var2) {
      try {
         ChannelFuture var4 = this.joinGroup(var1, NetworkInterface.getByInetAddress(this.localAddress().getAddress()), (InetAddress)null, var2);
         return var4;
      } catch (SocketException var3) {
         var2.setFailure(var3);
         return var2;
      }
   }

   public ChannelFuture joinGroup(InetAddress var1, NetworkInterface var2, InetAddress var3) {
      return this.joinGroup(var1, var2, var3, this.newPromise());
   }

   public ChannelFuture joinGroup(InetAddress param1, NetworkInterface param2, InetAddress param3, ChannelPromise param4) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture joinGroup(InetSocketAddress var1, NetworkInterface var2) {
      return this.joinGroup(var1, var2, this.newPromise());
   }

   public ChannelFuture joinGroup(InetSocketAddress var1, NetworkInterface var2, ChannelPromise var3) {
      return this.joinGroup(var1.getAddress(), var2, (InetAddress)null, var3);
   }

   public ChannelFuture leaveGroup(InetAddress var1) {
      return this.leaveGroup(var1, this.newPromise());
   }

   public ChannelFuture leaveGroup(InetAddress var1, ChannelPromise var2) {
      try {
         ChannelFuture var4 = this.leaveGroup(var1, NetworkInterface.getByInetAddress(this.localAddress().getAddress()), (InetAddress)null, var2);
         return var4;
      } catch (SocketException var3) {
         var2.setFailure(var3);
         return var2;
      }
   }

   public ChannelFuture leaveGroup(InetAddress var1, NetworkInterface var2, InetAddress var3) {
      return this.leaveGroup(var1, var2, var3, this.newPromise());
   }

   public ChannelFuture leaveGroup(InetAddress var1, NetworkInterface var2, InetAddress var3, ChannelPromise var4) {
      checkJavaVersion();
      Objects.requireNonNull(var1, "multicastAddress");
      Objects.requireNonNull(var2, "networkInterface");
      synchronized(this){}

      label964: {
         Throwable var10000;
         boolean var10001;
         label965: {
            Map var5;
            try {
               var5 = this.memberships;
            } catch (Throwable var117) {
               var10000 = var117;
               var10001 = false;
               break label965;
            }

            if (var5 != null) {
               List var7;
               try {
                  var7 = (List)var5.get(var1);
               } catch (Throwable var113) {
                  var10000 = var113;
                  var10001 = false;
                  break label965;
               }

               if (var7 != null) {
                  Iterator var6;
                  try {
                     var6 = var7.iterator();
                  } catch (Throwable var112) {
                     var10000 = var112;
                     var10001 = false;
                     break label965;
                  }

                  label950:
                  while(true) {
                     MembershipKey var119;
                     while(true) {
                        try {
                           do {
                              if (!var6.hasNext()) {
                                 break label950;
                              }

                              var119 = (MembershipKey)var6.next();
                           } while(!var2.equals(var119.networkInterface()));
                        } catch (Throwable var114) {
                           var10000 = var114;
                           var10001 = false;
                           break label965;
                        }

                        if (var3 == null) {
                           try {
                              if (var119.sourceAddress() == null) {
                                 break;
                              }
                           } catch (Throwable var116) {
                              var10000 = var116;
                              var10001 = false;
                              break label965;
                           }
                        }

                        if (var3 != null) {
                           try {
                              if (var3.equals(var119.sourceAddress())) {
                                 break;
                              }
                           } catch (Throwable var115) {
                              var10000 = var115;
                              var10001 = false;
                              break label965;
                           }
                        }
                     }

                     try {
                        var119.drop();
                        var6.remove();
                     } catch (Throwable var111) {
                        var10000 = var111;
                        var10001 = false;
                        break label965;
                     }
                  }

                  try {
                     if (var7.isEmpty()) {
                        this.memberships.remove(var1);
                     }
                  } catch (Throwable var110) {
                     var10000 = var110;
                     var10001 = false;
                     break label965;
                  }
               }
            }

            label924:
            try {
               break label964;
            } catch (Throwable var109) {
               var10000 = var109;
               var10001 = false;
               break label924;
            }
         }

         while(true) {
            Throwable var118 = var10000;

            try {
               throw var118;
            } catch (Throwable var108) {
               var10000 = var108;
               var10001 = false;
               continue;
            }
         }
      }

      var4.setSuccess();
      return var4;
   }

   public ChannelFuture leaveGroup(InetSocketAddress var1, NetworkInterface var2) {
      return this.leaveGroup(var1, var2, this.newPromise());
   }

   public ChannelFuture leaveGroup(InetSocketAddress var1, NetworkInterface var2, ChannelPromise var3) {
      return this.leaveGroup(var1.getAddress(), var2, (InetAddress)null, var3);
   }

   public InetSocketAddress localAddress() {
      return (InetSocketAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return this.javaChannel().socket().getLocalSocketAddress();
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   protected SocketAddress remoteAddress0() {
      return this.javaChannel().socket().getRemoteSocketAddress();
   }

   @Deprecated
   protected void setReadPending(boolean var1) {
      super.setReadPending(var1);
   }
}
