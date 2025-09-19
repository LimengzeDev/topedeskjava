package io.netty.channel.local;

import io.netty.channel.AbstractServerChannel;
import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelPipeline;
import io.netty.channel.DefaultChannelConfig;
import io.netty.channel.EventLoop;
import io.netty.channel.PreferHeapByteBufAllocator;
import io.netty.channel.SingleThreadEventLoop;
import io.netty.util.concurrent.SingleThreadEventExecutor;
import java.net.SocketAddress;
import java.util.ArrayDeque;
import java.util.Queue;

public class LocalServerChannel extends AbstractServerChannel {
   private volatile boolean acceptInProgress;
   private final ChannelConfig config;
   private final Queue<Object> inboundBuffer;
   private volatile LocalAddress localAddress;
   private final Runnable shutdownHook;
   private volatile int state;

   public LocalServerChannel() {
      DefaultChannelConfig var1 = new DefaultChannelConfig(this);
      this.config = var1;
      this.inboundBuffer = new ArrayDeque();
      this.shutdownHook = new Runnable(this) {
         final LocalServerChannel this$0;

         {
            this.this$0 = var1;
         }

         public void run() {
            this.this$0.unsafe().close(this.this$0.unsafe().voidPromise());
         }
      };
      this.config().setAllocator(new PreferHeapByteBufAllocator(var1.getAllocator()));
   }

   private void serve0(LocalChannel var1) {
      this.inboundBuffer.add(var1);
      if (this.acceptInProgress) {
         this.acceptInProgress = false;
         ChannelPipeline var3 = this.pipeline();

         while(true) {
            Object var2 = this.inboundBuffer.poll();
            if (var2 == null) {
               var3.fireChannelReadComplete();
               break;
            }

            var3.fireChannelRead(var2);
         }
      }

   }

   public ChannelConfig config() {
      return this.config;
   }

   protected void doBeginRead() throws Exception {
      if (!this.acceptInProgress) {
         Queue var3 = this.inboundBuffer;
         if (var3.isEmpty()) {
            this.acceptInProgress = true;
         } else {
            ChannelPipeline var1 = this.pipeline();

            while(true) {
               Object var2 = var3.poll();
               if (var2 == null) {
                  var1.fireChannelReadComplete();
                  return;
               }

               var1.fireChannelRead(var2);
            }
         }
      }
   }

   protected void doBind(SocketAddress var1) throws Exception {
      this.localAddress = LocalChannelRegistry.register(this, this.localAddress, var1);
      this.state = 1;
   }

   protected void doClose() throws Exception {
      if (this.state <= 1) {
         if (this.localAddress != null) {
            LocalChannelRegistry.unregister(this.localAddress);
            this.localAddress = null;
         }

         this.state = 2;
      }

   }

   protected void doDeregister() throws Exception {
      ((SingleThreadEventExecutor)this.eventLoop()).removeShutdownHook(this.shutdownHook);
   }

   protected void doRegister() throws Exception {
      ((SingleThreadEventExecutor)this.eventLoop()).addShutdownHook(this.shutdownHook);
   }

   public boolean isActive() {
      int var1 = this.state;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   protected boolean isCompatible(EventLoop var1) {
      return var1 instanceof SingleThreadEventLoop;
   }

   public boolean isOpen() {
      boolean var1;
      if (this.state < 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public LocalAddress localAddress() {
      return (LocalAddress)super.localAddress();
   }

   protected SocketAddress localAddress0() {
      return this.localAddress;
   }

   protected LocalChannel newLocalChannel(LocalChannel var1) {
      return new LocalChannel(this, var1);
   }

   public LocalAddress remoteAddress() {
      return (LocalAddress)super.remoteAddress();
   }

   LocalChannel serve(LocalChannel var1) {
      var1 = this.newLocalChannel(var1);
      if (this.eventLoop().inEventLoop()) {
         this.serve0(var1);
      } else {
         this.eventLoop().execute(new Runnable(this, var1) {
            final LocalServerChannel this$0;
            final LocalChannel val$child;

            {
               this.this$0 = var1;
               this.val$child = var2;
            }

            public void run() {
               this.this$0.serve0(this.val$child);
            }
         });
      }

      return var1;
   }
}
