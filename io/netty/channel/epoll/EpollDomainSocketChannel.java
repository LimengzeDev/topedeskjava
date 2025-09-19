package io.netty.channel.epoll;

import io.netty.channel.Channel;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.channel.unix.DomainSocketChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.PeerCredentials;
import java.io.IOException;
import java.net.SocketAddress;

public final class EpollDomainSocketChannel extends AbstractEpollStreamChannel implements DomainSocketChannel {
   private final EpollDomainSocketChannelConfig config = new EpollDomainSocketChannelConfig(this);
   private volatile DomainSocketAddress local;
   private volatile DomainSocketAddress remote;

   public EpollDomainSocketChannel() {
      super(LinuxSocket.newSocketDomain(), false);
   }

   public EpollDomainSocketChannel(int var1) {
      super(var1);
   }

   public EpollDomainSocketChannel(int var1, boolean var2) {
      super(new LinuxSocket(var1), var2);
   }

   public EpollDomainSocketChannel(Channel var1, LinuxSocket var2) {
      super(var1, var2);
   }

   EpollDomainSocketChannel(Channel var1, FileDescriptor var2) {
      super(var1, new LinuxSocket(var2.intValue()));
   }

   public EpollDomainSocketChannelConfig config() {
      return this.config;
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.socket.bind(var1);
      this.local = (DomainSocketAddress)var1;
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      if (super.doConnect(var1, var2)) {
         this.local = (DomainSocketAddress)var2;
         this.remote = (DomainSocketAddress)var1;
         return true;
      } else {
         return false;
      }
   }

   protected int doWriteSingle(ChannelOutboundBuffer var1) throws Exception {
      Object var2 = var1.current();
      if (var2 instanceof FileDescriptor && this.socket.sendFd(((FileDescriptor)var2).intValue()) > 0) {
         var1.remove();
         return 1;
      } else {
         return super.doWriteSingle(var1);
      }
   }

   protected Object filterOutboundMessage(Object var1) {
      return var1 instanceof FileDescriptor ? var1 : super.filterOutboundMessage(var1);
   }

   public DomainSocketAddress localAddress() {
      return (DomainSocketAddress)super.localAddress();
   }

   protected DomainSocketAddress localAddress0() {
      return this.local;
   }

   protected AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
      return new EpollDomainUnsafe(this);
   }

   public PeerCredentials peerCredentials() throws IOException {
      return this.socket.getPeerCredentials();
   }

   public DomainSocketAddress remoteAddress() {
      return (DomainSocketAddress)super.remoteAddress();
   }

   protected DomainSocketAddress remoteAddress0() {
      return this.remote;
   }

   private final class EpollDomainUnsafe extends AbstractEpollStreamChannel.EpollStreamUnsafe {
      final EpollDomainSocketChannel this$0;

      private EpollDomainUnsafe(EpollDomainSocketChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      EpollDomainUnsafe(EpollDomainSocketChannel var1, Object var2) {
         this(var1);
      }

      private void epollInReadFd() {
         if (this.this$0.socket.isInputShutdown()) {
            this.clearEpollIn0();
         } else {
            EpollDomainSocketChannelConfig var2 = this.this$0.config();
            EpollRecvByteAllocatorHandle var3 = this.recvBufAllocHandle();
            var3.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
            ChannelPipeline var4 = this.this$0.pipeline();
            var3.reset(var2);
            this.epollInBefore();

            Throwable var10000;
            while(true) {
               int var1;
               boolean var10001;
               try {
                  var3.lastBytesRead(this.this$0.socket.recvFd());
                  var1 = var3.lastBytesRead();
               } catch (Throwable var35) {
                  var10000 = var35;
                  var10001 = false;
                  break;
               }

               if (var1 != -1) {
                  if (var1 != 0) {
                     try {
                        var3.incMessagesRead(1);
                        this.readPending = false;
                        FileDescriptor var5 = new FileDescriptor(var3.lastBytesRead());
                        var4.fireChannelRead(var5);
                        if (var3.continueReading()) {
                           continue;
                        }
                     } catch (Throwable var34) {
                        var10000 = var34;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var3.readComplete();
                     var4.fireChannelReadComplete();
                     return;
                  } catch (Throwable var33) {
                     var10000 = var33;
                     var10001 = false;
                     break;
                  }
               } else {
                  try {
                     this.close(this.voidPromise());
                  } catch (Throwable var32) {
                     var10000 = var32;
                     var10001 = false;
                     break;
                  }

                  this.epollInFinally(var2);
                  return;
               }
            }

            Throwable var36 = var10000;

            try {
               var3.readComplete();
               var4.fireChannelReadComplete();
               var4.fireExceptionCaught(var36);
            } finally {
               this.epollInFinally(var2);
            }

         }
      }

      void epollInReady() {
         int var1 = null.$SwitchMap$io$netty$channel$unix$DomainSocketReadMode[this.this$0.config().getReadMode().ordinal()];
         if (var1 != 1) {
            if (var1 != 2) {
               throw new Error();
            }

            this.epollInReadFd();
         } else {
            super.epollInReady();
         }

      }
   }
}
