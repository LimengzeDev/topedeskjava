package io.netty.handler.codec.compression;

import com.ning.compress.BufferRecycler;
import com.ning.compress.lzf.ChunkEncoder;
import com.ning.compress.lzf.LZFEncoder;
import com.ning.compress.lzf.util.ChunkEncoderFactory;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;

public class LzfEncoder extends MessageToByteEncoder<ByteBuf> {
   private static final int MIN_BLOCK_TO_COMPRESS = 16;
   private final ChunkEncoder encoder;
   private final BufferRecycler recycler;

   public LzfEncoder() {
      this(false, 65535);
   }

   public LzfEncoder(int var1) {
      this(false, var1);
   }

   public LzfEncoder(boolean var1) {
      this(var1, 65535);
   }

   public LzfEncoder(boolean var1, int var2) {
      super(false);
      if (var2 >= 16 && var2 <= 65535) {
         ChunkEncoder var4;
         if (var1) {
            var4 = ChunkEncoderFactory.safeNonAllocatingInstance(var2);
         } else {
            var4 = ChunkEncoderFactory.optimalNonAllocatingInstance(var2);
         }

         this.encoder = var4;
         this.recycler = BufferRecycler.instance();
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("totalLength: ");
         var3.append(var2);
         var3.append(" (expected: ");
         var3.append(16);
         var3.append('-');
         var3.append(65535);
         var3.append(')');
         throw new IllegalArgumentException(var3.toString());
      }
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      int var5 = var2.readableBytes();
      int var6 = var2.readerIndex();
      boolean var7 = var2.hasArray();
      int var4 = 0;
      byte[] var9;
      if (var7) {
         var9 = var2.array();
         var4 = var2.arrayOffset() + var6;
      } else {
         var9 = this.recycler.allocInputBuffer(var5);
         var2.getBytes(var6, (byte[])var9, 0, var5);
      }

      var3.ensureWritable(LZFEncoder.estimateMaxWorkspaceSize(var5));
      byte[] var8 = var3.array();
      var6 = var3.arrayOffset() + var3.writerIndex();
      var4 = LZFEncoder.appendEncoded(this.encoder, var9, var4, var5, var8, var6);
      var3.writerIndex(var3.writerIndex() + (var4 - var6));
      var2.skipBytes(var5);
      if (!var2.hasArray()) {
         this.recycler.releaseInputBuffer(var9);
      }

   }
}
