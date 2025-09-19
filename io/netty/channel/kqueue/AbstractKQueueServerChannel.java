package io.netty.channel.kqueue;

import io.netty.channel.Channel;
import io.netty.channel.ChannelMetadata;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.EventLoop;
import io.netty.channel.ServerChannel;
import java.net.InetSocketAddress;
import java.net.SocketAddress;

public abstract class AbstractKQueueServerChannel extends AbstractKQueueChannel implements ServerChannel {
   private static final ChannelMetadata METADATA = new ChannelMetadata(false, 16);

   AbstractKQueueServerChannel(BsdSocket var1) {
      this(var1, isSoErrorZero(var1));
   }

   AbstractKQueueServerChannel(BsdSocket var1, boolean var2) {
      super((Channel)null, var1, var2);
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
      return var1 instanceof KQueueEventLoop;
   }

   public ChannelMetadata metadata() {
      return METADATA;
   }

   abstract Channel newChildChannel(int var1, byte[] var2, int var3, int var4) throws Exception;

   protected AbstractKQueueChannel.AbstractKQueueUnsafe newUnsafe() {
      return new KQueueServerSocketUnsafe(this);
   }

   protected InetSocketAddress remoteAddress0() {
      return null;
   }

   final class KQueueServerSocketUnsafe extends AbstractKQueueChannel.AbstractKQueueUnsafe {
      static final boolean $assertionsDisabled = false;
      private final byte[] acceptedAddress;
      final AbstractKQueueServerChannel this$0;

      KQueueServerSocketUnsafe(AbstractKQueueServerChannel var1) {
         super();
         this.this$0 = var1;
         this.acceptedAddress = new byte[26];
      }

      void readReady(KQueueRecvByteAllocatorHandle var1) {
         KQueueChannelConfig var5 = this.this$0.config();
         if (this.this$0.shouldBreakReadReady(var5)) {
            this.clearReadFilter0();
         } else {
            ChannelPipeline var6 = this.this$0.pipeline();
            var1.reset(var5);
            var1.attemptedBytesRead(1);
            this.readReadyBefore();
            Throwable var4 = null;

            Throwable var10000;
            boolean var10001;
            label310: {
               while(true) {
                  int var2;
                  try {
                     var2 = this.this$0.socket.accept(this.acceptedAddress);
                  } catch (Throwable var38) {
                     var10000 = var38;
                     var10001 = false;
                     break;
                  }

                  if (var2 == -1) {
                     try {
                        var1.lastBytesRead(-1);
                        break label310;
                     } catch (Throwable var36) {
                        var10000 = var36;
                        var10001 = false;
                        break;
                     }
                  } else {
                     boolean var3;
                     try {
                        var1.lastBytesRead(1);
                        var1.incMessagesRead(1);
                        this.readPending = false;
                        AbstractKQueueServerChannel var8 = this.this$0;
                        byte[] var7 = this.acceptedAddress;
                        var6.fireChannelRead(var8.newChildChannel(var2, var7, 1, var7[0]));
                        var3 = var1.continueReading();
                     } catch (Throwable var37) {
                        var10000 = var37;
                        var10001 = false;
                        break;
                     }

                     if (!var3) {
                        break label310;
                     }
                  }
               }

               var4 = var10000;
            }

            label296: {
               label314: {
                  try {
                     var1.readComplete();
                     var6.fireChannelReadComplete();
                  } catch (Throwable var35) {
                     var10000 = var35;
                     var10001 = false;
                     break label314;
                  }

                  if (var4 == null) {
                     break label296;
                  }

                  label291:
                  try {
                     var6.fireExceptionCaught(var4);
                     break label296;
                  } catch (Throwable var34) {
                     var10000 = var34;
                     var10001 = false;
                     break label291;
                  }
               }

               Throwable var39 = var10000;
               this.readReadyFinally(var5);
               throw var39;
            }

            this.readReadyFinally(var5);
         }
      }
   }
}
