package io.netty.channel.kqueue;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.channel.AddressedEnvelope;
import io.netty.channel.Channel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.DefaultAddressedEnvelope;
import io.netty.channel.socket.DatagramChannel;
import io.netty.channel.socket.DatagramPacket;
import io.netty.channel.unix.DatagramSocketAddress;
import io.netty.channel.unix.IovArray;
import io.netty.channel.unix.UnixChannelUtil;
import io.netty.util.internal.StringUtil;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.NetworkInterface;
import java.net.SocketAddress;
import java.net.SocketException;
import java.nio.ByteBuffer;
import java.util.Objects;

public final class KQueueDatagramChannel extends AbstractKQueueChannel implements DatagramChannel {
   static final boolean $assertionsDisabled = false;
   private static final String EXPECTED_TYPES;
   private static final ChannelMetadata METADATA = new ChannelMetadata(true);
   private final KQueueDatagramChannelConfig config;
   private volatile boolean connected;

   static {
      StringBuilder var0 = new StringBuilder();
      var0.append(" (expected: ");
      var0.append(StringUtil.simpleClassName(DatagramPacket.class));
      var0.append(", ");
      var0.append(StringUtil.simpleClassName(AddressedEnvelope.class));
      var0.append('<');
      var0.append(StringUtil.simpleClassName(ByteBuf.class));
      var0.append(", ");
      var0.append(StringUtil.simpleClassName(InetSocketAddress.class));
      var0.append(">, ");
      var0.append(StringUtil.simpleClassName(ByteBuf.class));
      var0.append(')');
      EXPECTED_TYPES = var0.toString();
   }

   public KQueueDatagramChannel() {
      super((Channel)null, BsdSocket.newSocketDgram(), false);
      this.config = new KQueueDatagramChannelConfig(this);
   }

   public KQueueDatagramChannel(int var1) {
      this(new BsdSocket(var1), true);
   }

   KQueueDatagramChannel(BsdSocket var1, boolean var2) {
      super((Channel)null, var1, var2);
      this.config = new KQueueDatagramChannelConfig(this);
   }

   private boolean doWriteMessage(Object var1) throws Exception {
      ByteBuf var6;
      InetSocketAddress var9;
      if (var1 instanceof AddressedEnvelope) {
         AddressedEnvelope var8 = (AddressedEnvelope)var1;
         var6 = (ByteBuf)var8.content();
         var9 = (InetSocketAddress)var8.recipient();
      } else {
         var6 = (ByteBuf)var1;
         var9 = null;
      }

      int var2 = var6.readableBytes();
      boolean var3 = true;
      if (var2 == 0) {
         return true;
      } else {
         long var4;
         label37: {
            if (var6.hasMemoryAddress()) {
               var4 = var6.memoryAddress();
               if (var9 == null) {
                  var2 = this.socket.writeAddress(var4, var6.readerIndex(), var6.writerIndex());
               } else {
                  var2 = this.socket.sendToAddress(var4, var6.readerIndex(), var6.writerIndex(), var9.getAddress(), var9.getPort());
               }
            } else if (var6.nioBufferCount() > 1) {
               IovArray var7 = ((KQueueEventLoop)this.eventLoop()).cleanArray();
               var7.add(var6);
               var2 = var7.count();
               if (var9 == null) {
                  var4 = this.socket.writevAddresses(var7.memoryAddress(0), var2);
                  break label37;
               }

               var2 = this.socket.sendToAddresses(var7.memoryAddress(0), var2, var9.getAddress(), var9.getPort());
            } else {
               ByteBuffer var10 = var6.internalNioBuffer(var6.readerIndex(), var6.readableBytes());
               if (var9 == null) {
                  var2 = this.socket.write(var10, var10.position(), var10.limit());
               } else {
                  var2 = this.socket.sendTo(var10, var10.position(), var10.limit(), var9.getAddress(), var9.getPort());
               }
            }

            var4 = (long)var2;
         }

         if (var4 <= 0L) {
            var3 = false;
         }

         return var3;
      }
   }

   public ChannelFuture block(InetAddress var1, InetAddress var2) {
      return this.block(var1, var2, this.newPromise());
   }

   public ChannelFuture block(InetAddress var1, InetAddress var2, ChannelPromise var3) {
      try {
         ChannelFuture var6 = this.block(var1, NetworkInterface.getByInetAddress(this.localAddress().getAddress()), var2, var3);
         return var6;
      } catch (Throwable var5) {
         var3.setFailure(var5);
         return var3;
      }
   }

   public ChannelFuture block(InetAddress var1, NetworkInterface var2, InetAddress var3) {
      return this.block(var1, var2, var3, this.newPromise());
   }

   public ChannelFuture block(InetAddress var1, NetworkInterface var2, InetAddress var3, ChannelPromise var4) {
      Objects.requireNonNull(var1, "multicastAddress");
      Objects.requireNonNull(var3, "sourceToBlock");
      Objects.requireNonNull(var2, "networkInterface");
      var4.setFailure(new UnsupportedOperationException("Multicast not supported"));
      return var4;
   }

   public KQueueDatagramChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      super.doBind(var1);
      this.active = true;
   }

   protected void doClose() throws Exception {
      super.doClose();
      this.connected = false;
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (super.doConnect(var1, var2)) {
         this.connected = true;
         return true;
      } else {
         return false;
      }
   }

   protected void doDisconnect() throws Exception {
      this.socket.disconnect();
      this.active = false;
      this.connected = false;
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      while(true) {
         IOException var10000;
         label46:
         while(true) {
            Object var5 = var1.current();
            boolean var4 = false;
            if (var5 == null) {
               this.writeFilter(false);
            } else {
               int var2;
               boolean var10001;
               try {
                  var2 = this.config().getWriteSpinCount();
               } catch (IOException var8) {
                  var10000 = var8;
                  var10001 = false;
                  break;
               }

               boolean var3;
               label41: {
                  while(true) {
                     var3 = var4;
                     if (var2 <= 0) {
                        break label41;
                     }

                     try {
                        if (this.doWriteMessage(var5)) {
                           break;
                        }
                     } catch (IOException var9) {
                        var10000 = var9;
                        var10001 = false;
                        break label46;
                     }

                     --var2;
                  }

                  var3 = true;
               }

               if (var3) {
                  try {
                     var1.remove();
                     continue;
                  } catch (IOException var6) {
                     var10000 = var6;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  this.writeFilter(true);
               } catch (IOException var7) {
                  var10000 = var7;
                  var10001 = false;
                  break;
               }
            }

            return;
         }

         IOException var10 = var10000;
         var1.remove(var10);
      }
   }

   protected Object filterOutboundMessage(Object var1) {
      ByteBuf var6;
      if (var1 instanceof DatagramPacket) {
         DatagramPacket var7 = (DatagramPacket)var1;
         var6 = (ByteBuf)var7.content();
         if (UnixChannelUtil.isBufferCopyNeededForWrite(var6)) {
            var1 = new DatagramPacket(this.newDirectBuffer(var7, var6), (InetSocketAddress)var7.recipient());
         }

         return var1;
      } else if (var1 instanceof ByteBuf) {
         var6 = (ByteBuf)var1;
         ByteBuf var4 = var6;
         if (UnixChannelUtil.isBufferCopyNeededForWrite(var6)) {
            var4 = this.newDirectBuffer(var6);
         }

         return var4;
      } else {
         if (var1 instanceof AddressedEnvelope) {
            AddressedEnvelope var2 = (AddressedEnvelope)var1;
            if (var2.content() instanceof ByteBuf && (var2.recipient() == null || var2.recipient() instanceof InetSocketAddress)) {
               ByteBuf var3 = (ByteBuf)var2.content();
               var1 = var2;
               if (UnixChannelUtil.isBufferCopyNeededForWrite(var3)) {
                  var1 = new DefaultAddressedEnvelope(this.newDirectBuffer(var2, var3), (InetSocketAddress)var2.recipient());
               }

               return var1;
            }
         }

         StringBuilder var5 = new StringBuilder();
         var5.append("unsupported message type: ");
         var5.append(StringUtil.simpleClassName(var1));
         var5.append(EXPECTED_TYPES);
         throw new UnsupportedOperationException(var5.toString());
      }
   }

   public boolean isActive() {
      boolean var1;
      if (!this.socket.isOpen() || (!this.config.getActiveOnOpen() || !this.isRegistered()) && !this.active) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public boolean isConnected() {
      return this.connected;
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

   public ChannelFuture joinGroup(InetAddress var1, NetworkInterface var2, InetAddress var3, ChannelPromise var4) {
      Objects.requireNonNull(var1, "multicastAddress");
      Objects.requireNonNull(var2, "networkInterface");
      var4.setFailure(new UnsupportedOperationException("Multicast not supported"));
      return var4;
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
      Objects.requireNonNull(var1, "multicastAddress");
      Objects.requireNonNull(var2, "networkInterface");
      var4.setFailure(new UnsupportedOperationException("Multicast not supported"));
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

   public ChannelMetadata metadata() {
      return METADATA;
   }

   protected AbstractKQueueChannel.AbstractKQueueUnsafe newUnsafe() {
      return new KQueueDatagramChannelUnsafe(this);
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   final class KQueueDatagramChannelUnsafe extends AbstractKQueueChannel.AbstractKQueueUnsafe {
      static final boolean $assertionsDisabled = false;
      final KQueueDatagramChannel this$0;

      KQueueDatagramChannelUnsafe(KQueueDatagramChannel var1) {
         super();
         this.this$0 = var1;
      }

      void readReady(KQueueRecvByteAllocatorHandle var1) {
         KQueueDatagramChannelConfig var6 = this.this$0.config();
         if (this.this$0.shouldBreakReadReady(var6)) {
            this.clearReadFilter0();
         } else {
            ChannelPipeline var7 = this.this$0.pipeline();
            ByteBufAllocator var8 = var6.getAllocator();
            var1.reset(var6);
            this.readReadyBefore();

            while(true) {
               Throwable var5 = null;

               Throwable var10000;
               label921: {
                  Throwable var102;
                  boolean var10001;
                  label912: {
                     ByteBuf var4;
                     label911: {
                        label910: {
                           label922: {
                              try {
                                 var4 = var1.allocate(var8);
                              } catch (Throwable var99) {
                                 var10000 = var99;
                                 var10001 = false;
                                 break label922;
                              }

                              DatagramSocketAddress var101;
                              label905: {
                                 try {
                                    var1.attemptedBytesRead(var4.writableBytes());
                                    if (var4.hasMemoryAddress()) {
                                       var101 = this.this$0.socket.recvFromAddress(var4.memoryAddress(), var4.writerIndex(), var4.capacity());
                                       break label905;
                                    }
                                 } catch (Throwable var98) {
                                    var10000 = var98;
                                    var10001 = false;
                                    break label910;
                                 }

                                 try {
                                    ByteBuffer var3 = var4.internalNioBuffer(var4.writerIndex(), var4.writableBytes());
                                    var101 = this.this$0.socket.recvFrom(var3, var3.position(), var3.limit());
                                 } catch (Throwable var97) {
                                    var10000 = var97;
                                    var10001 = false;
                                    break label910;
                                 }
                              }

                              if (var101 == null) {
                                 try {
                                    var1.lastBytesRead(-1);
                                    var4.release();
                                 } catch (Throwable var94) {
                                    var10000 = var94;
                                    var10001 = false;
                                    break label910;
                                 }

                                 var102 = var5;
                                 break label912;
                              }

                              try {
                                 var1.incMessagesRead(1);
                                 var1.lastBytesRead(var101.receivedAmount());
                                 var4.writerIndex(var4.writerIndex() + var1.lastBytesRead());
                                 this.readPending = false;
                                 DatagramPacket var9 = new DatagramPacket(var4, (InetSocketAddress)this.localAddress(), var101);
                                 var7.fireChannelRead(var9);
                              } catch (Throwable var96) {
                                 var10000 = var96;
                                 var10001 = false;
                                 break label910;
                              }

                              boolean var2;
                              try {
                                 var2 = var1.continueReading();
                              } catch (Throwable var95) {
                                 var10000 = var95;
                                 var10001 = false;
                                 break label922;
                              }

                              if (var2) {
                                 continue;
                              }

                              var102 = var5;
                              break label912;
                           }

                           var102 = var10000;
                           var4 = null;
                           break label911;
                        }

                        var102 = var10000;
                     }

                     var5 = var102;
                     var102 = var102;
                     if (var4 != null) {
                        try {
                           var4.release();
                        } catch (Throwable var93) {
                           var10000 = var93;
                           var10001 = false;
                           break label921;
                        }

                        var102 = var5;
                     }
                  }

                  try {
                     var1.readComplete();
                     var7.fireChannelReadComplete();
                  } catch (Throwable var92) {
                     var10000 = var92;
                     var10001 = false;
                     break label921;
                  }

                  if (var102 == null) {
                     break;
                  }

                  label877:
                  try {
                     var7.fireExceptionCaught(var102);
                     break;
                  } catch (Throwable var91) {
                     var10000 = var91;
                     var10001 = false;
                     break label877;
                  }
               }

               Throwable var100 = var10000;
               this.readReadyFinally(var6);
               throw var100;
            }

            this.readReadyFinally(var6);
         }
      }
   }
}
