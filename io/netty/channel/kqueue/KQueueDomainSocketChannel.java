package io.netty.channel.kqueue;

import io.netty.channel.Channel;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.unix.DomainSocketAddress;
import io.netty.channel.unix.DomainSocketChannel;
import io.netty.channel.unix.FileDescriptor;
import io.netty.channel.unix.PeerCredentials;
import java.io.IOException;
import java.net.SocketAddress;

public final class KQueueDomainSocketChannel extends AbstractKQueueStreamChannel implements DomainSocketChannel {
   private final KQueueDomainSocketChannelConfig config;
   private volatile DomainSocketAddress local;
   private volatile DomainSocketAddress remote;

   public KQueueDomainSocketChannel() {
      super((Channel)null, BsdSocket.newSocketDomain(), false);
      this.config = new KQueueDomainSocketChannelConfig(this);
   }

   public KQueueDomainSocketChannel(int var1) {
      this((Channel)null, new BsdSocket(var1));
   }

   KQueueDomainSocketChannel(Channel var1, BsdSocket var2) {
      super(var1, var2, true);
      this.config = new KQueueDomainSocketChannelConfig(this);
   }

   public KQueueDomainSocketChannelConfig config() {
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

   protected AbstractKQueueChannel.AbstractKQueueUnsafe newUnsafe() {
      return new KQueueDomainUnsafe(this);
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

   private final class KQueueDomainUnsafe extends AbstractKQueueStreamChannel.KQueueStreamUnsafe {
      final KQueueDomainSocketChannel this$0;

      private KQueueDomainUnsafe(KQueueDomainSocketChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      KQueueDomainUnsafe(KQueueDomainSocketChannel var1, Object var2) {
         this(var1);
      }

      private void readReadyFd() {
         if (this.this$0.socket.isInputShutdown()) {
            super.clearReadFilter0();
         } else {
            KQueueDomainSocketChannelConfig var2 = this.this$0.config();
            KQueueRecvByteAllocatorHandle var4 = this.recvBufAllocHandle();
            ChannelPipeline var3 = this.this$0.pipeline();
            var4.reset(var2);
            this.readReadyBefore();

            Throwable var10000;
            while(true) {
               int var1;
               boolean var10001;
               try {
                  var1 = this.this$0.socket.recvFd();
               } catch (Throwable var47) {
                  var10000 = var47;
                  var10001 = false;
                  break;
               }

               if (var1 != -1) {
                  if (var1 != 0) {
                     try {
                        var4.lastBytesRead(1);
                        var4.incMessagesRead(1);
                        this.readPending = false;
                        FileDescriptor var5 = new FileDescriptor(var1);
                        var3.fireChannelRead(var5);
                        if (var4.continueReading()) {
                           continue;
                        }
                     } catch (Throwable var45) {
                        var10000 = var45;
                        var10001 = false;
                        break;
                     }
                  } else {
                     try {
                        var4.lastBytesRead(0);
                     } catch (Throwable var46) {
                        var10000 = var46;
                        var10001 = false;
                        break;
                     }
                  }

                  try {
                     var4.readComplete();
                     var3.fireChannelReadComplete();
                     return;
                  } catch (Throwable var44) {
                     var10000 = var44;
                     var10001 = false;
                     break;
                  }
               } else {
                  try {
                     var4.lastBytesRead(-1);
                     this.close(this.voidPromise());
                  } catch (Throwable var43) {
                     var10000 = var43;
                     var10001 = false;
                     break;
                  }

                  this.readReadyFinally(var2);
                  return;
               }
            }

            Throwable var48 = var10000;

            try {
               var4.readComplete();
               var3.fireChannelReadComplete();
               var3.fireExceptionCaught(var48);
            } finally {
               this.readReadyFinally(var2);
            }

         }
      }

      void readReady(KQueueRecvByteAllocatorHandle var1) {
         int var2 = null.$SwitchMap$io$netty$channel$unix$DomainSocketReadMode[this.this$0.config().getReadMode().ordinal()];
         if (var2 != 1) {
            if (var2 != 2) {
               throw new Error();
            }

            this.readReadyFd();
         } else {
            super.readReady(var1);
         }

      }
   }
}
