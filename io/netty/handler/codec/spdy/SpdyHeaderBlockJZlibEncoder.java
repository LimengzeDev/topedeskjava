package io.netty.handler.codec.spdy;

import com.jcraft.jzlib.Deflater;
import com.jcraft.jzlib.JZlib;
import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufAllocator;
import io.netty.buffer.Unpooled;
import io.netty.handler.codec.compression.CompressionException;

class SpdyHeaderBlockJZlibEncoder extends SpdyHeaderBlockRawEncoder {
   private boolean finished;
   private final Deflater z;

   SpdyHeaderBlockJZlibEncoder(SpdyVersion var1, int var2, int var3, int var4) {
      super(var1);
      Deflater var5 = new Deflater();
      this.z = var5;
      StringBuilder var6;
      if (var2 >= 0 && var2 <= 9) {
         if (var3 >= 9 && var3 <= 15) {
            if (var4 >= 1 && var4 <= 9) {
               var2 = var5.deflateInit(var2, var3, var4, JZlib.W_ZLIB);
               if (var2 == 0) {
                  var2 = var5.deflateSetDictionary(SpdyCodecUtil.SPDY_DICT, SpdyCodecUtil.SPDY_DICT.length);
                  if (var2 != 0) {
                     var6 = new StringBuilder();
                     var6.append("failed to set the SPDY dictionary: ");
                     var6.append(var2);
                     throw new CompressionException(var6.toString());
                  }
               } else {
                  var6 = new StringBuilder();
                  var6.append("failed to initialize an SPDY header block deflater: ");
                  var6.append(var2);
                  throw new CompressionException(var6.toString());
               }
            } else {
               var6 = new StringBuilder();
               var6.append("memLevel: ");
               var6.append(var4);
               var6.append(" (expected: 1-9)");
               throw new IllegalArgumentException(var6.toString());
            }
         } else {
            var6 = new StringBuilder();
            var6.append("windowBits: ");
            var6.append(var3);
            var6.append(" (expected: 9-15)");
            throw new IllegalArgumentException(var6.toString());
         }
      } else {
         var6 = new StringBuilder();
         var6.append("compressionLevel: ");
         var6.append(var2);
         var6.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var6.toString());
      }
   }

   private ByteBuf encode(ByteBufAllocator var1) {
      int var2;
      int var3;
      int var4;
      ByteBuf var5;
      try {
         var2 = this.z.next_in_index;
         var3 = this.z.next_out_index;
         var4 = (int)Math.ceil((double)this.z.next_in.length * 1.001) + 12;
         var5 = var1.heapBuffer(var4);
      } finally {
         ;
      }

      Throwable var10000;
      label523: {
         boolean var10001;
         try {
            this.z.next_out = var5.array();
            this.z.next_out_index = var5.arrayOffset() + var5.writerIndex();
            this.z.avail_out = var4;
         } catch (Throwable var75) {
            var10000 = var75;
            var10001 = false;
            break label523;
         }

         try {
            var4 = this.z.deflate(2);
         } finally {
            try {
               var5.skipBytes(this.z.next_in_index - var2);
            } catch (Throwable var70) {
               var10000 = var70;
               var10001 = false;
               break label523;
            }
         }

         if (var4 == 0) {
            label524: {
               try {
                  var2 = this.z.next_out_index - var3;
               } catch (Throwable var72) {
                  var10000 = var72;
                  var10001 = false;
                  break label524;
               }

               if (var2 > 0) {
                  try {
                     var5.writerIndex(var5.writerIndex() + var2);
                  } catch (Throwable var71) {
                     var10000 = var71;
                     var10001 = false;
                     break label524;
                  }
               }

               this.z.next_in = null;
               this.z.next_out = null;
               return var5;
            }
         } else {
            label512:
            try {
               StringBuilder var77 = new StringBuilder();
               var77.append("compression failure: ");
               var77.append(var4);
               CompressionException var6 = new CompressionException(var77.toString());
               throw var6;
            } catch (Throwable var73) {
               var10000 = var73;
               var10001 = false;
               break label512;
            }
         }
      }

      Throwable var76 = var10000;
      this.z.next_in = null;
      this.z.next_out = null;
      if (var5 != null) {
         var5.release();
      }

      throw var76;
   }

   private void setInput(ByteBuf var1) {
      int var3 = var1.readableBytes();
      int var2;
      byte[] var4;
      byte[] var5;
      if (var1.hasArray()) {
         var4 = var1.array();
         var2 = var1.arrayOffset() + var1.readerIndex();
         var5 = var4;
      } else {
         var4 = new byte[var3];
         var1.getBytes(var1.readerIndex(), var4);
         var2 = 0;
         var5 = var4;
      }

      this.z.next_in = var5;
      this.z.next_in_index = var2;
      this.z.avail_in = var3;
   }

   public ByteBuf encode(ByteBufAllocator var1, SpdyHeadersFrame var2) throws Exception {
      if (var2 == null) {
         throw new IllegalArgumentException("frame");
      } else if (this.finished) {
         return Unpooled.EMPTY_BUFFER;
      } else {
         ByteBuf var6 = super.encode(var1, var2);

         ByteBuf var5;
         try {
            if (var6.isReadable()) {
               this.setInput(var6);
               var5 = this.encode(var1);
               return var5;
            }

            var5 = Unpooled.EMPTY_BUFFER;
         } finally {
            var6.release();
         }

         return var5;
      }
   }

   public void end() {
      if (!this.finished) {
         this.finished = true;
         this.z.deflateEnd();
         this.z.next_in = null;
         this.z.next_out = null;
      }
   }
}
