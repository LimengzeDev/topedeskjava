package io.netty.channel.oio;

import io.netty.channel.AbstractChannel;
import io.netty.channel.Channel;
import io.netty.channel.ChannelPromise;
import io.netty.channel.EventLoop;
import io.netty.channel.ThreadPerChannelEventLoop;
import java.net.SocketAddress;

public abstract class AbstractOioChannel extends AbstractChannel {
   protected static final int SO_TIMEOUT = 1000;
   private final Runnable clearReadPendingRunnable = new Runnable(this) {
      final AbstractOioChannel this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         this.this$0.readPending = false;
      }
   };
   boolean readPending;
   private final Runnable readTask = new Runnable(this) {
      final AbstractOioChannel this$0;

      {
         this.this$0 = var1;
      }

      public void run() {
         this.this$0.doRead();
      }
   };

   protected AbstractOioChannel(Channel var1) {
      super(var1);
   }

   protected final void clearReadPending() {
      if (this.isRegistered()) {
         EventLoop var1 = this.eventLoop();
         if (var1.inEventLoop()) {
            this.readPending = false;
         } else {
            var1.execute(this.clearReadPendingRunnable);
         }
      } else {
         this.readPending = false;
      }

   }

   protected void doBeginRead() throws Exception {
      if (!this.readPending) {
         this.readPending = true;
         this.eventLoop().execute(this.readTask);
      }
   }

   protected abstract void doConnect(SocketAddress var1, SocketAddress var2) throws Exception;

   protected abstract void doRead();

   protected boolean isCompatible(EventLoop var1) {
      return var1 instanceof ThreadPerChannelEventLoop;
   }

   @Deprecated
   protected boolean isReadPending() {
      return this.readPending;
   }

   protected AbstractChannel.AbstractUnsafe newUnsafe() {
      return new DefaultOioUnsafe(this);
   }

   @Deprecated
   protected void setReadPending(boolean var1) {
      if (this.isRegistered()) {
         EventLoop var2 = this.eventLoop();
         if (var2.inEventLoop()) {
            this.readPending = var1;
         } else {
            var2.execute(new Runnable(this, var1) {
               final AbstractOioChannel this$0;
               final boolean val$readPending;

               {
                  this.this$0 = var1;
                  this.val$readPending = var2;
               }

               public void run() {
                  this.this$0.readPending = this.val$readPending;
               }
            });
         }
      } else {
         this.readPending = var1;
      }

   }

   private final class DefaultOioUnsafe extends AbstractChannel.AbstractUnsafe {
      final AbstractOioChannel this$0;

      private DefaultOioUnsafe(AbstractOioChannel var1) {
         super();
         this.this$0 = var1;
      }

      // $FF: synthetic method
      DefaultOioUnsafe(AbstractOioChannel var1, Object var2) {
         this(var1);
      }

      public void connect(SocketAddress var1, SocketAddress var2, ChannelPromise var3) {
         if (var3.setUncancellable() && this.ensureOpen(var3)) {
            Throwable var10000;
            label89: {
               boolean var10001;
               boolean var4;
               boolean var5;
               try {
                  var4 = this.this$0.isActive();
                  this.this$0.doConnect(var1, var2);
                  var5 = this.this$0.isActive();
                  this.safeSetSuccess(var3);
               } catch (Throwable var11) {
                  var10000 = var11;
                  var10001 = false;
                  break label89;
               }

               if (var4 || !var5) {
                  return;
               }

               label80:
               try {
                  this.this$0.pipeline().fireChannelActive();
                  return;
               } catch (Throwable var10) {
                  var10000 = var10;
                  var10001 = false;
                  break label80;
               }
            }

            Throwable var12 = var10000;
            this.safeSetFailure(var3, this.annotateConnectException(var12, var1));
            this.closeIfClosed();
         }

      }
   }
}
