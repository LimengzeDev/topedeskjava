package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelPromiseNotifier;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.concurrent.EventExecutor;
import java.util.concurrent.TimeUnit;

public class Bzip2Encoder extends MessageToByteEncoder<ByteBuf> {
   private Bzip2BlockCompressor blockCompressor;
   private volatile ChannelHandlerContext ctx;
   private State currentState;
   private volatile boolean finished;
   private final int streamBlockSize;
   private int streamCRC;
   private final Bzip2BitWriter writer;

   public Bzip2Encoder() {
      this(9);
   }

   public Bzip2Encoder(int var1) {
      this.currentState = Bzip2Encoder.State.INIT;
      this.writer = new Bzip2BitWriter();
      if (var1 >= 1 && var1 <= 9) {
         this.streamBlockSize = var1 * 100000;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("blockSizeMultiplier: ");
         var2.append(var1);
         var2.append(" (expected: 1-9)");
         throw new IllegalArgumentException(var2.toString());
      }
   }

   private void closeBlock(ByteBuf var1) {
      Bzip2BlockCompressor var4 = this.blockCompressor;
      if (!var4.isEmpty()) {
         var4.close(var1);
         int var3 = var4.crc();
         int var2 = this.streamCRC;
         this.streamCRC = var3 ^ (var2 >>> 31 | var2 << 1);
      }

   }

   private ChannelHandlerContext ctx() {
      ChannelHandlerContext var1 = this.ctx;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("not added to a pipeline");
      }
   }

   private ChannelFuture finishEncode(ChannelHandlerContext var1, ChannelPromise var2) {
      if (this.finished) {
         var2.setSuccess();
         return var2;
      } else {
         this.finished = true;
         ByteBuf var5 = var1.alloc().buffer();
         this.closeBlock(var5);
         int var3 = this.streamCRC;
         Bzip2BitWriter var4 = this.writer;

         try {
            var4.writeBits(var5, 24, 1536581L);
            var4.writeBits(var5, 24, 3690640L);
            var4.writeInt(var5, var3);
            var4.flush(var5);
         } finally {
            this.blockCompressor = null;
         }

         return var1.writeAndFlush(var5, var2);
      }
   }

   public ChannelFuture close() {
      return this.close(this.ctx().newPromise());
   }

   public ChannelFuture close(ChannelPromise var1) {
      ChannelHandlerContext var2 = this.ctx();
      EventExecutor var3 = var2.executor();
      if (var3.inEventLoop()) {
         return this.finishEncode(var2, var1);
      } else {
         var3.execute(new Runnable(this, var1) {
            final Bzip2Encoder this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void run() {
               Bzip2Encoder var1 = this.this$0;
               var1.finishEncode(var1.ctx(), this.val$promise).addListener(new ChannelPromiseNotifier(new ChannelPromise[]{this.val$promise}));
            }
         });
         return var1;
      }
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      ChannelFuture var3 = this.finishEncode(var1, var1.newPromise());
      var3.addListener(new ChannelFutureListener(this, var1, var2) {
         final Bzip2Encoder this$0;
         final ChannelHandlerContext val$ctx;
         final ChannelPromise val$promise;

         {
            this.this$0 = var1;
            this.val$ctx = var2;
            this.val$promise = var3;
         }

         public void operationComplete(ChannelFuture var1) throws Exception {
            this.val$ctx.close(this.val$promise);
         }
      });
      if (!var3.isDone()) {
         var1.executor().schedule(new Runnable(this, var1, var2) {
            final Bzip2Encoder this$0;
            final ChannelHandlerContext val$ctx;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$ctx = var2;
               this.val$promise = var3;
            }

            public void run() {
               this.val$ctx.close(this.val$promise);
            }
         }, 10L, TimeUnit.SECONDS);
      }

   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      if (this.finished) {
         var3.writeBytes(var2);
      } else {
         do {
            while(true) {
               label42: {
                  int var4;
                  label35: {
                     var4 = null.$SwitchMap$io$netty$handler$codec$compression$Bzip2Encoder$State[this.currentState.ordinal()];
                     if (var4 != 1) {
                        if (var4 != 2) {
                           if (var4 != 3) {
                              if (var4 != 4) {
                                 throw new IllegalStateException();
                              }
                              break label42;
                           }
                           break label35;
                        }
                     } else {
                        var3.ensureWritable(4);
                        var3.writeMedium(4348520);
                        var3.writeByte(this.streamBlockSize / 100000 + 48);
                        this.currentState = Bzip2Encoder.State.INIT_BLOCK;
                     }

                     this.blockCompressor = new Bzip2BlockCompressor(this.writer, this.streamBlockSize);
                     this.currentState = Bzip2Encoder.State.WRITE_DATA;
                  }

                  if (!var2.isReadable()) {
                     return;
                  }

                  Bzip2BlockCompressor var5 = this.blockCompressor;
                  var4 = Math.min(var2.readableBytes(), var5.availableSize());
                  var2.skipBytes(var5.write(var2, var2.readerIndex(), var4));
                  if (!var5.isFull()) {
                     break;
                  }

                  this.currentState = Bzip2Encoder.State.CLOSE_BLOCK;
               }

               this.closeBlock(var3);
               this.currentState = Bzip2Encoder.State.INIT_BLOCK;
            }
         } while(var2.isReadable());

      }
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
   }

   public boolean isClosed() {
      return this.finished;
   }

   private static enum State {
      private static final State[] $VALUES;
      CLOSE_BLOCK,
      INIT,
      INIT_BLOCK,
      WRITE_DATA;

      static {
         State var1 = new State("INIT", 0);
         INIT = var1;
         State var2 = new State("INIT_BLOCK", 1);
         INIT_BLOCK = var2;
         State var0 = new State("WRITE_DATA", 2);
         WRITE_DATA = var0;
         State var3 = new State("CLOSE_BLOCK", 3);
         CLOSE_BLOCK = var3;
         $VALUES = new State[]{var1, var2, var0, var3};
      }
   }
}
