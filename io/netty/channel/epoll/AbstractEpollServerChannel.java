package io.netty.channel.epoll;

import io.netty.channel.Channel;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.ServerChannel;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

public abstract class AbstractEpollServerChannel extends AbstractEpollChannel implements ServerChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);

   protected AbstractEpollServerChannel(int var1) {
      this(new LinuxSocket(var1), false);
   }

   AbstractEpollServerChannel(LinuxSocket var1) {
      this(var1, isSoErrorZero(var1));
   }

   AbstractEpollServerChannel(LinuxSocket var1, boolean var2) {
      super((Channel)null, var1, Native.EPOLLIN, var2);
   }

   protected boolean doConnect(SocketAddress var1, SocketAddress var2) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected Object filterOutboundMessage(Object var1) throws Exception {
      throw new UnsupportedOperationException();
   }

   protected boolean isCompatible(EventLoop var1) {
      return var1 instanceof EpollEventLoop;
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   abstract Channel newChildChannel(int var1, byte[] var2, int var3, int var4) throws Exception;

   protected AbstractEpollChannel.AbstractEpollUnsafe newUnsafe() {
      return new EpollServerSocketUnsafe(this);
   }

   protected InetSocketAddress remoteAddress0() {
      return null;
   }

   final class EpollServerSocketUnsafe extends AbstractEpollChannel.AbstractEpollUnsafe {
      static final boolean $assertionsDisabled = false;
      private final byte[] acceptedAddress;
      final AbstractEpollServerChannel this$0;

      EpollServerSocketUnsafe(AbstractEpollServerChannel var1) {
         super();
         this.this$0 = var1;
         this.acceptedAddress = new byte[26];
      }

      public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         var3.setFailure(new UnsupportedOperationException());
      }

      void epollInReady() {
         EpollChannelConfig var4 = this.this$0.config();
         if (this.this$0.shouldBreakEpollInReady(var4)) {
            this.clearEpollIn0();
         } else {
            EpollRecvByteAllocatorHandle var5 = this.recvBufAllocHandle();
            var5.edgeTriggered(this.this$0.isFlagSet(Native.EPOLLET));
            ChannelPipeline var6 = this.this$0.pipeline();
            var5.reset(var4);
            var5.attemptedBytesRead(1);
            this.epollInBefore();
            Throwable var3 = null;

            boolean var2;
            Throwable var10000;
            boolean var10001;
            do {
               label235: {
                  try {
                     var5.lastBytesRead(this.this$0.socket.accept(this.acceptedAddress));
                     if (var5.lastBytesRead() == -1) {
                        break;
                     }
                  } catch (Throwable var28) {
                     var10000 = var28;
                     var10001 = false;
                     break label235;
                  }

                  label232:
                  try {
                     var5.incMessagesRead(1);
                     this.readPending = false;
                     AbstractEpollServerChannel var8 = this.this$0;
                     int var1 = var5.lastBytesRead();
                     byte[] var7 = this.acceptedAddress;
                     var6.fireChannelRead(var8.newChildChannel(var1, var7, 1, var7[0]));
                     var2 = var5.continueReading();
                     continue;
                  } catch (Throwable var27) {
                     var10000 = var27;
                     var10001 = false;
                     break label232;
                  }
               }

               var3 = var10000;
               break;
            } while(var2);

            label225: {
               label242: {
                  try {
                     var5.readComplete();
                     var6.fireChannelReadComplete();
                  } catch (Throwable var26) {
                     var10000 = var26;
                     var10001 = false;
                     break label242;
                  }

                  if (var3 == null) {
                     break label225;
                  }

                  label220:
                  try {
                     var6.fireExceptionCaught(var3);
                     break label225;
                  } catch (Throwable var25) {
                     var10000 = var25;
                     var10001 = false;
                     break label220;
                  }
               }

               var3 = var10000;
               this.epollInFinally(var4);
               throw var3;
            }

            this.epollInFinally(var4);
         }
      }
   }
}
