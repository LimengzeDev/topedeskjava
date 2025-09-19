package io.netty.handler.stream;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelProgressivePromise;
import io.netty.channel.ChannelPromise;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.channels.ClosedChannelException;
import java.util.ArrayDeque;
import java.util.Queue;

public class ChunkedWriteHandler extends ChannelDuplexHandler {
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(ChunkedWriteHandler.class);
   private volatile ChannelHandlerContext ctx;
   private PendingWrite currentWrite;
   private final Queue<PendingWrite> queue = new ArrayDeque();

   public ChunkedWriteHandler() {
   }

   @Deprecated
   public ChunkedWriteHandler(int var1) {
      if (var1 <= 0) {
         StringBuilder var2 = new StringBuilder();
         var2.append("maxPendingWrites: ");
         var2.append(var1);
         var2.append(" (expected: > 0)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private static void closeInput(ChunkedInput<?> var0) {
      label28:
      try {
         var0.close();
      } catch (Throwable var2) {
         if (logger.isWarnEnabled()) {
            logger.warn("Failed to close a chunked input.", var2);
         }
         break label28;
      }

   }

   private void discard(Throwable var1) {
      while(true) {
         PendingWrite var4 = this.currentWrite;
         if (var4 == null) {
            var4 = (PendingWrite)this.queue.poll();
         } else {
            this.currentWrite = null;
         }

         if (var4 == null) {
            return;
         }

         Object var2 = var4.msg;
         if (var2 instanceof ChunkedInput) {
            ChunkedInput var5 = (ChunkedInput)var2;
            Object var3 = var1;

            Exception var10000;
            label79: {
               boolean var10001;
               label80: {
                  label81: {
                     try {
                        if (var5.isEndOfInput()) {
                           break label81;
                        }
                     } catch (Exception var11) {
                        var10000 = var11;
                        var10001 = false;
                        break label79;
                     }

                     var2 = var1;
                     if (var1 == null) {
                        var3 = var1;

                        try {
                           var2 = new ClosedChannelException;
                        } catch (Exception var10) {
                           var10000 = var10;
                           var10001 = false;
                           break label79;
                        }

                        var3 = var1;

                        try {
                           var2.<init>();
                        } catch (Exception var9) {
                           var10000 = var9;
                           var10001 = false;
                           break label79;
                        }
                     }

                     var3 = var2;

                     try {
                        var4.fail((Throwable)var2);
                     } catch (Exception var8) {
                        var10000 = var8;
                        var10001 = false;
                        break label79;
                     }

                     var1 = var2;
                     break label80;
                  }

                  var3 = var1;

                  try {
                     var4.success(var5.length());
                  } catch (Exception var7) {
                     var10000 = var7;
                     var10001 = false;
                     break label79;
                  }
               }

               var3 = var1;

               try {
                  closeInput(var5);
                  continue;
               } catch (Exception var6) {
                  var10000 = var6;
                  var10001 = false;
               }
            }

            Exception var12 = var10000;
            var4.fail(var12);
            InternalLogger var13 = logger;
            StringBuilder var14 = new StringBuilder();
            var14.append("ChunkedInput");
            var14.append(".isEndOfInput() failed");
            var13.warn(var14.toString(), (Throwable)var12);
            closeInput(var5);
            var1 = var3;
         } else {
            var2 = var1;
            if (var1 == null) {
               var2 = new ClosedChannelException();
            }

            var4.fail((Throwable)var2);
            var1 = var2;
         }
      }
   }

   private void doFlush(ChannelHandlerContext param1) {
      // $FF: Couldn't be decompiled
   }

   private void resumeTransfer0(ChannelHandlerContext var1) {
      try {
         this.doFlush(var1);
      } catch (Exception var2) {
         if (logger.isWarnEnabled()) {
            logger.warn("Unexpected exception while sending chunks.", (Throwable)var2);
         }
      }

   }

   public void channelInactive(ChannelHandlerContext var1) throws Exception {
      this.doFlush(var1);
      var1.fireChannelInactive();
   }

   public void channelWritabilityChanged(ChannelHandlerContext var1) throws Exception {
      if (var1.channel().isWritable()) {
         this.doFlush(var1);
      }

      var1.fireChannelWritabilityChanged();
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      this.doFlush(var1);
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
   }

   public void resumeTransfer() {
      ChannelHandlerContext var1 = this.ctx;
      if (var1 != null) {
         if (var1.executor().inEventLoop()) {
            this.resumeTransfer0(var1);
         } else {
            var1.executor().execute(new Runnable(this, var1) {
               final ChunkedWriteHandler this$0;
               final ChannelHandlerContext val$ctx;

               {
                  this.this$0 = var1;
                  this.val$ctx = var2;
               }

               public void run() {
                  this.this$0.resumeTransfer0(this.val$ctx);
               }
            });
         }

      }
   }

   public void write(ChannelHandlerContext var1, Object var2, ChannelPromise var3) throws Exception {
      this.queue.add(new PendingWrite(var2, var3));
   }

   private static final class PendingWrite {
      final Object msg;
      final ChannelPromise promise;

      PendingWrite(Object var1, ChannelPromise var2) {
         this.msg = var1;
         this.promise = var2;
      }

      void fail(Throwable var1) {
         ReferenceCountUtil.release(this.msg);
         this.promise.tryFailure(var1);
      }

      void progress(long var1, long var3) {
         ChannelPromise var5 = this.promise;
         if (var5 instanceof ChannelProgressivePromise) {
            ((ChannelProgressivePromise)var5).tryProgress(var1, var3);
         }

      }

      void success(long var1) {
         if (!this.promise.isDone()) {
            this.progress(var1, var1);
            this.promise.trySuccess();
         }
      }
   }
}
