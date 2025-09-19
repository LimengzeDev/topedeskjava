package io.netty.channel.nio;

import io.netty.channel.Channel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelOutboundBuffer;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.RecvByteBufAllocator;
import io.netty.channel.ServerChannel;
import java.io.IOException;
import java.net.PortUnreachableException;
import java.nio.channels.SelectableChannel;
import java.nio.channels.SelectionKey;
import java.util.ArrayList;
import java.util.List;

public abstract class AbstractNioMessageChannel extends AbstractNioChannel {
   boolean inputShutdown;

   protected AbstractNioMessageChannel(Channel var1, SelectableChannel var2, int var3) {
      super(var1, var2, var3);
   }

   protected boolean closeOnReadError(Throwable var1) {
      if (!this.isActive()) {
         return true;
      } else if (var1 instanceof PortUnreachableException) {
         return false;
      } else {
         return var1 instanceof IOException ? this instanceof ServerChannel ^ true : true;
      }
   }

   protected boolean continueOnWriteError() {
      return false;
   }

   protected void doBeginRead() throws Exception {
      if (!this.inputShutdown) {
         super.doBeginRead();
      }
   }

   protected abstract int doReadMessages(List<Object> var1) throws Exception;

   protected void doWrite(ChannelOutboundBuffer var1) throws Exception {
      SelectionKey var6 = this.selectionKey();
      int var5 = var6.interestOps();

      label60:
      while(true) {
         Object var7 = var1.current();
         if (var7 == null) {
            if ((var5 & 4) != 0) {
               var6.interestOps(var5 & -5);
            }
            break;
         }

         boolean var4 = false;

         Exception var10000;
         label55: {
            int var2;
            boolean var10001;
            try {
               var2 = this.config().getWriteSpinCount() - 1;
            } catch (Exception var10) {
               var10000 = var10;
               var10001 = false;
               break label55;
            }

            while(true) {
               label52: {
                  boolean var3 = var4;
                  if (var2 >= 0) {
                     try {
                        if (!this.doWriteMessage(var7, var1)) {
                           break label52;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break;
                     }

                     var3 = true;
                  }

                  if (var3) {
                     try {
                        var1.remove();
                        continue label60;
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break;
                     }
                  } else {
                     if ((var5 & 4) != 0) {
                        return;
                     }

                     try {
                        var6.interestOps(var5 | 4);
                        return;
                     } catch (Exception var9) {
                        var10000 = var9;
                        var10001 = false;
                        break;
                     }
                  }
               }

               --var2;
            }
         }

         Exception var12 = var10000;
         if (!this.continueOnWriteError()) {
            throw var12;
         }

         var1.remove(var12);
      }

   }

   protected abstract boolean doWriteMessage(Object var1, ChannelOutboundBuffer var2) throws Exception;

   protected AbstractNioChannel.AbstractNioUnsafe newUnsafe() {
      return new NioMessageUnsafe(this);
   }

   private final class NioMessageUnsafe extends AbstractNioChannel.AbstractNioUnsafe {
      static final boolean $assertionsDisabled = false;
      private final List<Object> readBuf;
      final AbstractNioMessageChannel this$0;

      private NioMessageUnsafe(AbstractNioMessageChannel var1) {
         super();
         this.this$0 = var1;
         this.readBuf = new ArrayList();
      }

      // $FF: synthetic method
      NioMessageUnsafe(AbstractNioMessageChannel var1, Object var2) {
         this(var1);
      }

      public void read() {
         ChannelConfig var6 = this.this$0.config();
         ChannelPipeline var7 = this.this$0.pipeline();
         RecvByteBufAllocator.Handle var8 = this.this$0.unsafe().recvBufAllocHandle();
         var8.reset(var6);
         Object var5 = null;
         Throwable var4 = null;

         int var1;
         boolean var3;
         Throwable var10000;
         boolean var10001;
         label778: {
            do {
               label783: {
                  try {
                     var1 = this.this$0.doReadMessages(this.readBuf);
                  } catch (Throwable var64) {
                     var10000 = var64;
                     var10001 = false;
                     break label783;
                  }

                  if (var1 == 0) {
                     break;
                  }

                  if (var1 < 0) {
                     var3 = true;
                     var4 = (Throwable)var5;
                     break label778;
                  }

                  label770:
                  try {
                     var8.incMessagesRead(var1);
                     var3 = var8.continueReading();
                     continue;
                  } catch (Throwable var63) {
                     var10000 = var63;
                     var10001 = false;
                     break label770;
                  }
               }

               var4 = var10000;
               break;
            } while(var3);

            var3 = false;
         }

         label784: {
            label785: {
               int var2;
               try {
                  var2 = this.readBuf.size();
               } catch (Throwable var62) {
                  var10000 = var62;
                  var10001 = false;
                  break label785;
               }

               for(var1 = 0; var1 < var2; ++var1) {
                  try {
                     this.this$0.readPending = false;
                     var7.fireChannelRead(this.readBuf.get(var1));
                  } catch (Throwable var61) {
                     var10000 = var61;
                     var10001 = false;
                     break label785;
                  }
               }

               try {
                  this.readBuf.clear();
                  var8.readComplete();
                  var7.fireChannelReadComplete();
               } catch (Throwable var60) {
                  var10000 = var60;
                  var10001 = false;
                  break label785;
               }

               if (var4 != null) {
                  try {
                     var3 = this.this$0.closeOnReadError(var4);
                     var7.fireExceptionCaught(var4);
                  } catch (Throwable var59) {
                     var10000 = var59;
                     var10001 = false;
                     break label785;
                  }
               }

               if (!var3) {
                  break label784;
               }

               label738:
               try {
                  this.this$0.inputShutdown = true;
                  if (this.this$0.isOpen()) {
                     this.close(this.voidPromise());
                  }
                  break label784;
               } catch (Throwable var58) {
                  var10000 = var58;
                  var10001 = false;
                  break label738;
               }
            }

            var4 = var10000;
            if (!this.this$0.readPending && !var6.isAutoRead()) {
               this.removeReadOp();
            }

            throw var4;
         }

         if (!this.this$0.readPending && !var6.isAutoRead()) {
            this.removeReadOp();
         }

      }
   }
}
