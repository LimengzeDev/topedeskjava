package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelPromiseNotifier;
import io.netty.util.concurrent.EventExecutor;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.zip.CRC32;
import java.util.zip.Deflater;

public class JdkZlibEncoder extends ZlibEncoder {
   private static final byte[] gzipHeader = new byte[]{31, -117, 8, 0, 0, 0, 0, 0, 0, 0};
   private final CRC32 crc;
   private volatile ChannelHandlerContext ctx;
   private final Deflater deflater;
   private volatile boolean finished;
   private final ZlibWrapper wrapper;
   private boolean writeHeader;

   public JdkZlibEncoder() {
      this(6);
   }

   public JdkZlibEncoder(int var1) {
      this(ZlibWrapper.ZLIB, var1);
   }

   public JdkZlibEncoder(int var1, byte[] var2) {
      this.crc = new CRC32();
      this.writeHeader = true;
      if (var1 >= 0 && var1 <= 9) {
         Objects.requireNonNull(var2, "dictionary");
         this.wrapper = ZlibWrapper.ZLIB;
         Deflater var3 = new Deflater(var1);
         this.deflater = var3;
         var3.setDictionary(var2);
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("compressionLevel: ");
         var4.append(var1);
         var4.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public JdkZlibEncoder(ZlibWrapper var1) {
      this(var1, 6);
   }

   public JdkZlibEncoder(ZlibWrapper var1, int var2) {
      this.crc = new CRC32();
      boolean var3 = true;
      this.writeHeader = true;
      StringBuilder var4;
      if (var2 >= 0 && var2 <= 9) {
         Objects.requireNonNull(var1, "wrapper");
         if (var1 != ZlibWrapper.ZLIB_OR_NONE) {
            this.wrapper = var1;
            if (var1 == ZlibWrapper.ZLIB) {
               var3 = false;
            }

            this.deflater = new Deflater(var2, var3);
         } else {
            var4 = new StringBuilder();
            var4.append("wrapper '");
            var4.append(ZlibWrapper.ZLIB_OR_NONE);
            var4.append("' is not allowed for compression.");
            throw new IllegalArgumentException(var4.toString());
         }
      } else {
         var4 = new StringBuilder();
         var4.append("compressionLevel: ");
         var4.append(var2);
         var4.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var4.toString());
      }
   }

   public JdkZlibEncoder(byte[] var1) {
      this(6, var1);
   }

   private ChannelHandlerContext ctx() {
      ChannelHandlerContext var1 = this.ctx;
      if (var1 != null) {
         return var1;
      } else {
         throw new IllegalStateException("not added to a pipeline");
      }
   }

   private void deflate(ByteBuf var1) {
      int var2;
      do {
         int var3 = var1.writerIndex();
         var2 = this.deflater.deflate(var1.array(), var1.arrayOffset() + var3, var1.writableBytes(), 2);
         var1.writerIndex(var3 + var2);
      } while(var2 > 0);

   }

   private ChannelFuture finishEncode(ChannelHandlerContext var1, ChannelPromise var2) {
      if (this.finished) {
         var2.setSuccess();
         return var2;
      } else {
         this.finished = true;
         ByteBuf var5 = var1.alloc().heapBuffer();
         if (this.writeHeader && this.wrapper == ZlibWrapper.GZIP) {
            this.writeHeader = false;
            var5.writeBytes(gzipHeader);
         }

         this.deflater.finish();

         while(!this.deflater.finished()) {
            this.deflate(var5);
            if (!var5.isWritable()) {
               var1.write(var5);
               var5 = var1.alloc().heapBuffer();
            }
         }

         if (this.wrapper == ZlibWrapper.GZIP) {
            int var4 = (int)this.crc.getValue();
            int var3 = this.deflater.getTotalIn();
            var5.writeByte(var4);
            var5.writeByte(var4 >>> 8);
            var5.writeByte(var4 >>> 16);
            var5.writeByte(var4 >>> 24);
            var5.writeByte(var3);
            var5.writeByte(var3 >>> 8);
            var5.writeByte(var3 >>> 16);
            var5.writeByte(var3 >>> 24);
         }

         this.deflater.end();
         return var1.writeAndFlush(var5, var2);
      }
   }

   protected final ByteBuf allocateBuffer(ChannelHandlerContext var1, ByteBuf var2, boolean var3) throws Exception {
      int var5 = (int)Math.ceil((double)var2.readableBytes() * 1.001) + 12;
      int var4 = var5;
      if (this.writeHeader) {
         var4 = null.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[this.wrapper.ordinal()];
         if (var4 != 1) {
            if (var4 != 2) {
               var4 = var5;
            } else {
               var4 = var5 + 2;
            }
         } else {
            var4 = var5 + gzipHeader.length;
         }
      }

      return var1.alloc().heapBuffer(var4);
   }

   public ChannelFuture close() {
      return this.close(this.ctx().newPromise());
   }

   public ChannelFuture close(ChannelPromise var1) {
      ChannelHandlerContext var3 = this.ctx();
      EventExecutor var2 = var3.executor();
      if (var2.inEventLoop()) {
         return this.finishEncode(var3, var1);
      } else {
         ChannelPromise var4 = var3.newPromise();
         var2.execute(new Runnable(this, var4, var1) {
            final JdkZlibEncoder this$0;
            final ChannelPromise val$p;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$p = var2;
               this.val$promise = var3;
            }

            public void run() {
               JdkZlibEncoder var1 = this.this$0;
               var1.finishEncode(var1.ctx(), this.val$p).addListener(new ChannelPromiseNotifier(new ChannelPromise[]{this.val$promise}));
            }
         });
         return var4;
      }
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      ChannelFuture var3 = this.finishEncode(var1, var1.newPromise());
      var3.addListener(new ChannelFutureListener(this, var1, var2) {
         final JdkZlibEncoder this$0;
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
            final JdkZlibEncoder this$0;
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
         int var5 = var2.readableBytes();
         if (var5 != 0) {
            int var4;
            byte[] var6;
            if (var2.hasArray()) {
               var6 = var2.array();
               var4 = var2.arrayOffset() + var2.readerIndex();
               var2.skipBytes(var5);
            } else {
               var6 = new byte[var5];
               var2.readBytes(var6);
               var4 = 0;
            }

            if (this.writeHeader) {
               this.writeHeader = false;
               if (this.wrapper == ZlibWrapper.GZIP) {
                  var3.writeBytes(gzipHeader);
               }
            }

            if (this.wrapper == ZlibWrapper.GZIP) {
               this.crc.update(var6, var4, var5);
            }

            this.deflater.setInput(var6, var4, var5);

            while(!this.deflater.needsInput()) {
               this.deflate(var3);
            }

         }
      }
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
   }

   public boolean isClosed() {
      return this.finished;
   }
}
