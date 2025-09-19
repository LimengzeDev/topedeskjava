package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.ChannelPromiseNotifier;
import io.netty.handler.codec.EncoderException;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.concurrent.EventExecutor;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.ThrowableUtil;
import java.nio.ByteBuffer;
import java.util.Objects;
import java.util.concurrent.TimeUnit;
import java.util.zip.Checksum;
import net.jpountz.lz4.LZ4Compressor;
import net.jpountz.lz4.LZ4Exception;
import net.jpountz.lz4.LZ4Factory;
import net.jpountz.xxhash.XXHashFactory;

public class Lz4FrameEncoder extends MessageToByteEncoder<ByteBuf> {
   static final int DEFAULT_MAX_ENCODE_SIZE = Integer.MAX_VALUE;
   private static final EncoderException ENCODE_FINSHED_EXCEPTION = (EncoderException)ThrowableUtil.unknownStackTrace(new EncoderException(new IllegalStateException("encode finished and not enough space to write remaining data")), Lz4FrameEncoder.class, "encode");
   private final int blockSize;
   private ByteBuf buffer;
   private final ByteBufChecksum checksum;
   private final int compressionLevel;
   private final LZ4Compressor compressor;
   private volatile ChannelHandlerContext ctx;
   private volatile boolean finished;
   private final int maxEncodeSize;

   public Lz4FrameEncoder() {
      this(false);
   }

   public Lz4FrameEncoder(LZ4Factory var1, boolean var2, int var3, Checksum var4) {
      this(var1, var2, var3, var4, Integer.MAX_VALUE);
   }

   public Lz4FrameEncoder(LZ4Factory var1, boolean var2, int var3, Checksum var4, int var5) {
      Objects.requireNonNull(var1, "factory");
      Objects.requireNonNull(var4, "checksum");
      LZ4Compressor var6;
      if (var2) {
         var6 = var1.highCompressor();
      } else {
         var6 = var1.fastCompressor();
      }

      this.compressor = var6;
      this.checksum = ByteBufChecksum.wrapChecksum(var4);
      this.compressionLevel = compressionLevel(var3);
      this.blockSize = var3;
      this.maxEncodeSize = ObjectUtil.checkPositive(var5, "maxEncodeSize");
      this.finished = false;
   }

   public Lz4FrameEncoder(boolean var1) {
      this(LZ4Factory.fastestInstance(), var1, 65536, XXHashFactory.fastestInstance().newStreamingHash32(-1756908916).asChecksum());
   }

   private ByteBuf allocateBuffer(ChannelHandlerContext var1, ByteBuf var2, boolean var3, boolean var4) {
      int var6 = var2.readableBytes() + this.buffer.readableBytes();
      if (var6 < 0) {
         throw new EncoderException("too much data to allocate a buffer for compression");
      } else {
         int var5;
         int var7;
         for(var5 = 0; var6 > 0; var5 += this.compressor.maxCompressedLength(var7) + 21) {
            var7 = Math.min(this.blockSize, var6);
            var6 -= var7;
         }

         if (var5 <= this.maxEncodeSize && var5 >= 0) {
            if (var4 && var5 < this.blockSize) {
               return Unpooled.EMPTY_BUFFER;
            } else {
               return var3 ? var1.alloc().ioBuffer(var5, var5) : var1.alloc().heapBuffer(var5, var5);
            }
         } else {
            throw new EncoderException(String.format("requested encode buffer size (%d bytes) exceeds the maximum allowable size (%d bytes)", var5, this.maxEncodeSize));
         }
      }
   }

   private static int compressionLevel(int var0) {
      if (var0 >= 64 && var0 <= 33554432) {
         return Math.max(0, 32 - Integer.numberOfLeadingZeros(var0 - 1) - 10);
      } else {
         throw new IllegalArgumentException(String.format("blockSize: %d (expected: %d-%d)", var0, 64, 33554432));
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
         ByteBuf var4 = var1.alloc().heapBuffer(this.compressor.maxCompressedLength(this.buffer.readableBytes()) + 21);
         this.flushBufferedData(var4);
         int var3 = var4.writerIndex();
         var4.setLong(var3, 5501767354678207339L);
         var4.setByte(var3 + 8, (byte)(this.compressionLevel | 16));
         var4.setInt(var3 + 9, 0);
         var4.setInt(var3 + 13, 0);
         var4.setInt(var3 + 17, 0);
         var4.writerIndex(var3 + 21);
         return var1.writeAndFlush(var4, var2);
      }
   }

   private void flushBufferedData(ByteBuf var1) {
      int var4 = this.buffer.readableBytes();
      if (var4 != 0) {
         this.checksum.reset();
         ByteBufChecksum var8 = this.checksum;
         ByteBuf var9 = this.buffer;
         var8.update(var9, var9.readerIndex(), var4);
         int var6 = (int)this.checksum.getValue();
         var1.ensureWritable(this.compressor.maxCompressedLength(var4) + 21);
         int var5 = var1.writerIndex();
         int var7 = var5 + 21;

         int var2;
         int var3;
         try {
            ByteBuffer var13 = var1.internalNioBuffer(var7, var1.writableBytes() - 21);
            var2 = var13.position();
            LZ4Compressor var14 = this.compressor;
            ByteBuf var10 = this.buffer;
            var14.compress(var10.internalNioBuffer(var10.readerIndex(), var4), var13);
            var3 = var13.position();
         } catch (LZ4Exception var11) {
            throw new CompressionException(var11);
         }

         var2 = var3 - var2;
         byte var12;
         if (var2 >= var4) {
            var12 = 16;
            var1.setBytes(var7, (ByteBuf)this.buffer, 0, var4);
            var2 = var4;
         } else {
            var12 = 32;
         }

         var1.setLong(var5, 5501767354678207339L);
         var1.setByte(var5 + 8, (byte)(var12 | this.compressionLevel));
         var1.setIntLE(var5 + 9, var2);
         var1.setIntLE(var5 + 13, var4);
         var1.setIntLE(var5 + 17, var6);
         var1.writerIndex(var7 + var2);
         this.buffer.clear();
      }
   }

   protected ByteBuf allocateBuffer(ChannelHandlerContext var1, ByteBuf var2, boolean var3) {
      return this.allocateBuffer(var1, var2, var3, true);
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
            final Lz4FrameEncoder this$0;
            final ChannelPromise val$promise;

            {
               this.this$0 = var1;
               this.val$promise = var2;
            }

            public void run() {
               Lz4FrameEncoder var1 = this.this$0;
               var1.finishEncode(var1.ctx(), this.val$promise).addListener(new ChannelPromiseNotifier(new ChannelPromise[]{this.val$promise}));
            }
         });
         return var1;
      }
   }

   public void close(ChannelHandlerContext var1, ChannelPromise var2) throws Exception {
      ChannelFuture var3 = this.finishEncode(var1, var1.newPromise());
      var3.addListener(new ChannelFutureListener(this, var1, var2) {
         final Lz4FrameEncoder this$0;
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
            final Lz4FrameEncoder this$0;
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
         if (var3.isWritable(var2.readableBytes())) {
            var3.writeBytes(var2);
         } else {
            throw ENCODE_FINSHED_EXCEPTION;
         }
      } else {
         ByteBuf var5 = this.buffer;

         while(true) {
            int var4 = var2.readableBytes();
            if (var4 <= 0) {
               return;
            }

            var2.readBytes(var5, Math.min(var4, var5.writableBytes()));
            if (!var5.isWritable()) {
               this.flushBufferedData(var3);
            }
         }
      }
   }

   public void flush(ChannelHandlerContext var1) throws Exception {
      ByteBuf var2 = this.buffer;
      if (var2 != null && var2.isReadable()) {
         var2 = this.allocateBuffer(var1, Unpooled.EMPTY_BUFFER, this.isPreferDirect(), false);
         this.flushBufferedData(var2);
         var1.write(var2);
      }

      var1.flush();
   }

   final ByteBuf getBackingBuffer() {
      return this.buffer;
   }

   public void handlerAdded(ChannelHandlerContext var1) {
      this.ctx = var1;
      ByteBuf var2 = Unpooled.wrappedBuffer(new byte[this.blockSize]);
      this.buffer = var2;
      var2.clear();
   }

   public void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      super.handlerRemoved(var1);
      ByteBuf var2 = this.buffer;
      if (var2 != null) {
         var2.release();
         this.buffer = null;
      }

   }

   public boolean isClosed() {
      return this.finished;
   }
}
