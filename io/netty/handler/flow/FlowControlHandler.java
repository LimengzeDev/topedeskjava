package io.netty.handler.flow;

import io.netty.channel.ChannelConfig;
import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.Recycler;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.util.ArrayDeque;

public class FlowControlHandler extends ChannelDuplexHandler {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(FlowControlHandler.class);
   private ChannelConfig config;
   private RecyclableArrayDeque queue;
   private final boolean releaseMessages;
   private boolean shouldConsume;

   public FlowControlHandler() {
      this(true);
   }

   public FlowControlHandler(boolean var1) {
      this.releaseMessages = var1;
   }

   private int dequeue(ChannelHandlerContext var1, int var2) {
      RecyclableArrayDeque var4 = this.queue;
      int var3 = 0;
      if (var4 == null) {
         return 0;
      } else {
         while(var3 < var2 || this.config.isAutoRead()) {
            Object var5 = this.queue.poll();
            if (var5 == null) {
               break;
            }

            ++var3;
            var1.fireChannelRead(var5);
         }

         if (this.queue.isEmpty() && var3 > 0) {
            var1.fireChannelReadComplete();
         }

         return var3;
      }
   }

   private void destroy() {
      RecyclableArrayDeque var1 = this.queue;
      if (var1 != null) {
         if (!var1.isEmpty()) {
            logger.trace("Non-empty queue: {}", (Object)this.queue);
            if (this.releaseMessages) {
               while(true) {
                  Object var2 = this.queue.poll();
                  if (var2 == null) {
                     break;
                  }

                  ReferenceCountUtil.safeRelease(var2);
               }
            }
         }

         this.queue.recycle();
         this.queue = null;
      }

   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.destroy();
      var1.fireChannelInactive();
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (this.queue == null) {
         this.queue = FlowControlHandler.RecyclableArrayDeque.newInstance();
      }

      this.queue.offer(var2);
      byte var3 = this.shouldConsume;
      this.shouldConsume = false;
      this.dequeue(var1, var3);
   }

   public void channelReadComplete(ChannelHandlerContext var1) throws Exception {
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.config = var1.channel().config();
   }

   boolean isQueueEmpty() {
      return this.queue.isEmpty();
   }

   public void read(ChannelHandlerContext var1) throws Exception {
      if (this.dequeue(var1, 1) == 0) {
         this.shouldConsume = true;
         var1.read();
      }

   }

   private static final class RecyclableArrayDeque extends ArrayDeque<Object> {
      private static final int DEFAULT_NUM_ELEMENTS = 2;
      private static final Recycler<RecyclableArrayDeque> RECYCLER = new Recycler<RecyclableArrayDeque>() {
         protected RecyclableArrayDeque newObject(Recycler.Handle<RecyclableArrayDeque> var1) {
            return new RecyclableArrayDeque(2, var1);
         }
      };
      private static final long serialVersionUID = 0L;
      private final Recycler.Handle<RecyclableArrayDeque> handle;

      private RecyclableArrayDeque(int var1, Recycler.Handle<RecyclableArrayDeque> var2) {
         super(var1);
         this.handle = var2;
      }

      // $FF: synthetic method
      RecyclableArrayDeque(int var1, Recycler.Handle var2, Object var3) {
         this(var1, var2);
      }

      public static RecyclableArrayDeque newInstance() {
         return (RecyclableArrayDeque)RECYCLER.get();
      }

      public void recycle() {
         this.clear();
         this.handle.recycle(this);
      }
   }
}
