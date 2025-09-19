package io.netty.channel.epoll;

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

public final class EpollDatagramChannel extends AbstractEpollChannel implements DatagramChannel {
   static final boolean $assertionsDisabled = false;
   private static final String EXPECTED_TYPES;
   private static final ChannelMetadata METADATA = new ChannelMetadata(true);
   private final EpollDatagramChannelConfig config;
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

   public EpollDatagramChannel() {
      super(LinuxSocket.newSocketDgram(), Native.EPOLLIN);
      this.config = new EpollDatagramChannelConfig(this);
   }

   public EpollDatagramChannel(int var1) {
      this(new LinuxSocket(var1));
   }

   EpollDatagramChannel(LinuxSocket var1) {
      super((Channel)null, var1, Native.EPOLLIN, true);
      this.config = new EpollDatagramChannelConfig(this);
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
      boolean var5 = true;
      if (var2 == 0) {
         return true;
      } else {
         long var3;
         label37: {
            if (var6.hasMemoryAddress()) {
               var3 = var6.memoryAddress();
               if (var9 == null) {
                  var2 = this.socket.writeAddress(var3, var6.readerIndex(), var6.writerIndex());
               } else {
                  var2 = this.socket.sendToAddress(var3, var6.readerIndex(), var6.writerIndex(), var9.getAddress(), var9.getPort());
               }
            } else if (var6.nioBufferCount() > 1) {
               IovArray var7 = ((EpollEventLoop)this.eventLoop()).cleanArray();
               var7.add(var6);
               var2 = var7.count();
               if (var9 == null) {
                  var3 = this.socket.writevAddresses(var7.memoryAddress(0), var2);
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

            var3 = (long)var2;
         }

         if (var3 <= 0L) {
            var5 = false;
         }

         return var5;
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

   public EpollDatagramChannelConfig config() {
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
         label108:
         while(true) {
            Object var8 = var1.current();
            if (var8 == null) {
               this.clearFlag(Native.EPOLLOUT);
            } else {
               boolean var6;
               boolean var10001;
               try {
                  var6 = Native.IS_SUPPORTING_SENDMMSG;
               } catch (IOException var16) {
                  var10000 = var16;
                  var10001 = false;
                  break;
               }

               boolean var4 = false;
               int var3;
               if (var6) {
                  label117: {
                     int var2;
                     NativeDatagramPacketArray var7;
                     try {
                        if (var1.size() <= 1) {
                           break label117;
                        }

                        var7 = NativeDatagramPacketArray.getInstance(var1);
                        var2 = var7.count();
                     } catch (IOException var18) {
                        var10000 = var18;
                        var10001 = false;
                        break;
                     }

                     if (var2 >= 1) {
                        NativeDatagramPacketArray.NativeDatagramPacket[] var21;
                        try {
                           var21 = var7.packets();
                        } catch (IOException var12) {
                           var10000 = var12;
                           var10001 = false;
                           break;
                        }

                        var3 = 0;

                        while(true) {
                           if (var2 <= 0) {
                              continue label108;
                           }

                           int var5;
                           try {
                              var5 = Native.sendmmsg(this.socket.intValue(), var21, var3, var2);
                           } catch (IOException var11) {
                              var10000 = var11;
                              var10001 = false;
                              break label108;
                           }

                           if (var5 == 0) {
                              try {
                                 this.setFlag(Native.EPOLLOUT);
                                 return;
                              } catch (IOException var9) {
                                 var10000 = var9;
                                 var10001 = false;
                                 break label108;
                              }
                           }

                           for(int var20 = 0; var20 < var5; ++var20) {
                              try {
                                 var1.remove();
                              } catch (IOException var10) {
                                 var10000 = var10;
                                 var10001 = false;
                                 break label108;
                              }
                           }

                           var2 -= var5;
                           var3 += var5;
                        }
                     }
                  }
               }

               try {
                  var3 = this.config().getWriteSpinCount();
               } catch (IOException var15) {
                  var10000 = var15;
                  var10001 = false;
                  break;
               }

               boolean var19;
               label94: {
                  while(true) {
                     var19 = var4;
                     if (var3 <= 0) {
                        break label94;
                     }

                     try {
                        if (this.doWriteMessage(var8)) {
                           break;
                        }
                     } catch (IOException var17) {
                        var10000 = var17;
                        var10001 = false;
                        break label108;
                     }

                     --var3;
                  }

                  var19 = true;
               }

               if (var19) {
                  try {
                     var1.remove();
                     continue;
                  } catch (IOException var13) {
                     var10000 = var13;
                     var10001 = false;
                     break;
                  }
               }

               try {
                  this.setFlag(Native.EPOLLOUT);
               } catch (IOException var14) {
                  var10000 = var14;
                  var10001 = false;
                  break;
               }
            }

            return;
         }

         IOException var22 = var10000;
         var1.remove(var22);
      }
   }

   protected Object filterOutboundMessage(Object var1) {
      ByteBuf var3;
      if (var1 instanceof DatagramPacket) {
         DatagramPacket var7 = (DatagramPacket)var1;
         var3 = (ByteBuf)var7.content();
         if (UnixChannelUtil.isBufferCopyNeededForWrite(var3)) {
            var1 = new DatagramPacket(this.newDirectBuffer(var7, var3), (InetSocketAddress)var7.recipient());
         }

         return var1;
      } else if (var1 instanceof ByteBuf) {
         ByteBuf var6 = (ByteBuf)var1;
         ByteBuf var4 = var6;
         if (UnixChannelUtil.isBufferCopyNeededForWrite(var6)) {
            var4 = this.newDirectBuffer(var6);
         }

         return var4;
      } else {
         if (var1 instanceof AddressedEnvelope) {
            AddressedEnvelope var2 = (AddressedEnvelope)var1;
            if (var2.content() instanceof ByteBuf && (var2.recipient() == null || var2.recipient() instanceof InetSocketAddress)) {
               var3 = (ByteBuf)var2.content();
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

   protected AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
      return new EpollDatagramChannelUnsafe(this);
   }

   public InetSocketAddress remoteAddress() {
      return (InetSocketAddress)super.remoteAddress();
   }

   final class EpollDatagramChannelUnsafe extends AbstractEpollChannel.AbstractEpollUnsafe {
      static final boolean $assertionsDisabled = false;
      final EpollDatagramChannel this$0;

      EpollDatagramChannelUnsafe(EpollDatagramChannel var1) {
         super();
         this.this$0 = var1;
      }

      void epollInReady() {
         EpollDatagramChannelConfig var5 = this.this$0.config();
         if (this.this$0.shouldBreakEpollInReady(var5)) {
            this.clearEpollIn0();
         } else {
            EpollRecvByteAllocatorHandle var7 = this.recvBufAllocHandle();
            var7.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
            ChannelPipeline var6 = this.this$0.pipeline();
            ByteBufAllocator var8 = var5.getAllocator();
            var7.reset(var5);
            this.epollInBefore();

            while(true) {
               Throwable var4 = null;

               Throwable var101;
               Throwable var10000;
               label921: {
                  boolean var10001;
                  label912: {
                     ByteBuf var3;
                     label911: {
                        label910: {
                           label922: {
                              try {
                                 var3 = var7.allocate(var8);
                              } catch (Throwable var99) {
                                 var10000 = var99;
                                 var10001 = false;
                                 break label922;
                              }

                              DatagramSocketAddress var100;
                              label905: {
                                 try {
                                    var7.attemptedBytesRead(var3.writableBytes());
                                    if (var3.hasMemoryAddress()) {
                                       var100 = this.this$0.socket.recvFromAddress(var3.memoryAddress(), var3.writerIndex(), var3.capacity());
                                       break label905;
                                    }
                                 } catch (Throwable var98) {
                                    var10000 = var98;
                                    var10001 = false;
                                    break label910;
                                 }

                                 try {
                                    ByteBuffer var2 = var3.internalNioBuffer(var3.writerIndex(), var3.writableBytes());
                                    var100 = this.this$0.socket.recvFrom(var2, var2.position(), var2.limit());
                                 } catch (Throwable var97) {
                                    var10000 = var97;
                                    var10001 = false;
                                    break label910;
                                 }
                              }

                              if (var100 == null) {
                                 try {
                                    var7.lastBytesRead(-1);
                                    var3.release();
                                 } catch (Throwable var94) {
                                    var10000 = var94;
                                    var10001 = false;
                                    break label910;
                                 }

                                 var101 = var4;
                                 break label912;
                              }

                              try {
                                 var7.incMessagesRead(1);
                                 var7.lastBytesRead(var100.receivedAmount());
                                 var3.writerIndex(var3.writerIndex() + var7.lastBytesRead());
                                 this.readPending = false;
                                 DatagramPacket var9 = new DatagramPacket(var3, (InetSocketAddress)this.localAddress(), var100);
                                 var6.fireChannelRead(var9);
                              } catch (Throwable var96) {
                                 var10000 = var96;
                                 var10001 = false;
                                 break label910;
                              }

                              boolean var1;
                              try {
                                 var1 = var7.continueReading();
                              } catch (Throwable var95) {
                                 var10000 = var95;
                                 var10001 = false;
                                 break label922;
                              }

                              if (var1) {
                                 continue;
                              }

                              var101 = var4;
                              break label912;
                           }

                           var101 = var10000;
                           var3 = null;
                           break label911;
                        }

                        var101 = var10000;
                     }

                     var4 = var101;
                     var101 = var101;
                     if (var3 != null) {
                        try {
                           var3.release();
                        } catch (Throwable var93) {
                           var10000 = var93;
                           var10001 = false;
                           break label921;
                        }

                        var101 = var4;
                     }
                  }

                  try {
                     var7.readComplete();
                     var6.fireChannelReadComplete();
                  } catch (Throwable var92) {
                     var10000 = var92;
                     var10001 = false;
                     break label921;
                  }

                  if (var101 == null) {
                     break;
                  }

                  label877:
                  try {
                     var6.fireExceptionCaught(var101);
                     break;
                  } catch (Throwable var91) {
                     var10000 = var91;
                     var10001 = false;
                     break label877;
                  }
               }

               var101 = var10000;
               this.epollInFinally(var5);
               throw var101;
            }

            this.epollInFinally(var5);
         }
      }
   }
}
