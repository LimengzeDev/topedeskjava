package io.netty.handler.traffic;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.util.concurrent.EventExecutor;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.concurrent.TimeUnit;

public class ChannelTrafficShapingHandler extends AbstractTrafficShapingHandler {
   private final ArrayDeque<ToSend> messagesQueue = new ArrayDeque();
   private long queueSize;

   public ChannelTrafficShapingHandler(long var1) {
      super(var1);
   }

   public ChannelTrafficShapingHandler(long var1, long var3) {
      super(var1, var3);
   }

   public ChannelTrafficShapingHandler(long var1, long var3, long var5) {
      super(var1, var3, var5);
   }

   public ChannelTrafficShapingHandler(long var1, long var3, long var5, long var7) {
      super(var1, var3, var5, var7);
   }

   private void sendAllValid(ChannelHandlerContext var1, long var2) {
      synchronized(this){}

      label419: {
         Throwable var10000;
         boolean var10001;
         label420: {
            ToSend var6;
            try {
               var6 = (ToSend)this.messagesQueue.pollFirst();
            } catch (Throwable var47) {
               var10000 = var47;
               var10001 = false;
               break label420;
            }

            while(var6 != null) {
               try {
                  if (var6.relativeTimeAction <= var2) {
                     long var4 = this.calculateSize(var6.toSend);
                     this.trafficCounter.bytesRealWriteFlowControl(var4);
                     this.queueSize -= var4;
                     var1.write(var6.toSend, var6.promise);
                     var6 = (ToSend)this.messagesQueue.pollFirst();
                     continue;
                  }
               } catch (Throwable var48) {
                  var10000 = var48;
                  var10001 = false;
                  break label420;
               }

               try {
                  this.messagesQueue.addFirst(var6);
                  break;
               } catch (Throwable var46) {
                  var10000 = var46;
                  var10001 = false;
                  break label420;
               }
            }

            try {
               if (this.messagesQueue.isEmpty()) {
                  this.releaseWriteSuspended(var1);
               }
            } catch (Throwable var45) {
               var10000 = var45;
               var10001 = false;
               break label420;
            }

            label395:
            try {
               break label419;
            } catch (Throwable var44) {
               var10000 = var44;
               var10001 = false;
               break label395;
            }
         }

         while(true) {
            Throwable var49 = var10000;

            try {
               throw var49;
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               continue;
            }
         }
      }

      var1.flush();
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      EventExecutor var2 = var1.executor();
      StringBuilder var3 = new StringBuilder();
      var3.append("ChannelTC");
      var3.append(var1.channel().hashCode());
      TrafficCounter var4 = new TrafficCounter(this, var2, var3.toString(), this.checkInterval);
      this.setTrafficCounter(var4);
      var4.start();
      super.handlerAdded(var1);
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      this.trafficCounter.stop();
      synchronized(this){}

      label460: {
         Throwable var10000;
         boolean var10001;
         label455: {
            label461: {
               Iterator var4;
               ToSend var5;
               label453: {
                  try {
                     if (!var1.channel().isActive()) {
                        break label453;
                     }

                     var4 = this.messagesQueue.iterator();
                  } catch (Throwable var47) {
                     var10000 = var47;
                     var10001 = false;
                     break label455;
                  }

                  while(true) {
                     try {
                        if (!var4.hasNext()) {
                           break label461;
                        }

                        var5 = (ToSend)var4.next();
                        long var2 = this.calculateSize(var5.toSend);
                        this.trafficCounter.bytesRealWriteFlowControl(var2);
                        this.queueSize -= var2;
                        var1.write(var5.toSend, var5.promise);
                     } catch (Throwable var45) {
                        var10000 = var45;
                        var10001 = false;
                        break label455;
                     }
                  }
               }

               try {
                  var4 = this.messagesQueue.iterator();
               } catch (Throwable var44) {
                  var10000 = var44;
                  var10001 = false;
                  break label455;
               }

               label447:
               while(true) {
                  try {
                     do {
                        if (!var4.hasNext()) {
                           break label447;
                        }

                        var5 = (ToSend)var4.next();
                     } while(!(var5.toSend instanceof ByteBuf));

                     ((ByteBuf)var5.toSend).release();
                  } catch (Throwable var46) {
                     var10000 = var46;
                     var10001 = false;
                     break label455;
                  }
               }
            }

            label430:
            try {
               this.messagesQueue.clear();
               break label460;
            } catch (Throwable var43) {
               var10000 = var43;
               var10001 = false;
               break label430;
            }
         }

         while(true) {
            Throwable var48 = var10000;

            try {
               throw var48;
            } catch (Throwable var42) {
               var10000 = var42;
               var10001 = false;
               continue;
            }
         }
      }

      this.releaseWriteSuspended(var1);
      this.releaseReadSuspended(var1);
      super.handlerRemoved(var1);
   }

   public long queueSize() {
      return this.queueSize;
   }

   void submitWrite(ChannelHandlerContext var1, Object var2, long var3, long var5, long var7, ChannelPromise var9) {
      ToSend var10;
      label125: {
         Throwable var10000;
         boolean var10001;
         label122: {
            synchronized(this){}
            if (var5 == 0L) {
               try {
                  if (this.messagesQueue.isEmpty()) {
                     this.trafficCounter.bytesRealWriteFlowControl(var3);
                     var1.write(var2, var9);
                     return;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  var10001 = false;
                  break label122;
               }
            }

            label118:
            try {
               var10 = new ToSend(var5 + var7, var2, var9);
               this.messagesQueue.addLast(var10);
               var3 += this.queueSize;
               this.queueSize = var3;
               this.checkWriteSuspend(var1, var5, var3);
               break label125;
            } catch (Throwable var21) {
               var10000 = var21;
               var10001 = false;
               break label118;
            }
         }

         while(true) {
            Throwable var23 = var10000;

            try {
               throw var23;
            } catch (Throwable var20) {
               var10000 = var20;
               var10001 = false;
               continue;
            }
         }
      }

      var3 = var10.relativeTimeAction;
      var1.executor().schedule(new Runnable(this, var1, var3) {
         final ChannelTrafficShapingHandler this$0;
         final ChannelHandlerContext val$ctx;
         final long val$futureNow;

         {
            this.this$0 = var1;
            this.val$ctx = var2;
            this.val$futureNow = var3;
         }

         public void run() {
            this.this$0.sendAllValid(this.val$ctx, this.val$futureNow);
         }
      }, var5, TimeUnit.MILLISECONDS);
   }

   private static final class ToSend {
      final ChannelPromise promise;
      final long relativeTimeAction;
      final Object toSend;

      private ToSend(long var1, Object var3, ChannelPromise var4) {
         this.relativeTimeAction = var1;
         this.toSend = var3;
         this.promise = var4;
      }

      // $FF: synthetic method
      ToSend(long var1, Object var3, ChannelPromise var4, Object var5) {
         this(var1, var3, var4);
      }
   }
}
