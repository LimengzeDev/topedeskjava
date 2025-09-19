package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.ByteProcessor;
import java.util.List;

public class LineBasedFrameDecoder extends ByteToMessageDecoder {
   private int discardedBytes;
   private boolean discarding;
   private final boolean failFast;
   private final int maxLength;
   private int offset;
   private final boolean stripDelimiter;

   public LineBasedFrameDecoder(int var1) {
      this(var1, true, false);
   }

   public LineBasedFrameDecoder(int var1, boolean var2, boolean var3) {
      this.maxLength = var1;
      this.failFast = var3;
      this.stripDelimiter = var2;
   }

   private void fail(ChannelHandlerContext var1, int var2) {
      this.fail(var1, String.valueOf(var2));
   }

   private void fail(ChannelHandlerContext var1, String var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("frame length (");
      var3.append(var2);
      var3.append(") exceeds the allowed maximum (");
      var3.append(this.maxLength);
      var3.append(')');
      var1.fireExceptionCaught(new TooLongFrameException(var3.toString()));
   }

   private int findEndOfLine(ByteBuf var1) {
      int var2 = var1.readableBytes();
      int var4 = var1.readerIndex();
      int var3 = this.offset;
      var3 = var1.forEachByte(var4 + var3, var2 - var3, ByteProcessor.FIND_LF);
      if (var3 >= 0) {
         this.offset = 0;
         var2 = var3;
         if (var3 > 0) {
            var2 = var3;
            if (var1.getByte(var3 - 1) == 13) {
               var2 = var3 - 1;
            }
         }
      } else {
         this.offset = var2;
         var2 = var3;
      }

      return var2;
   }

   protected Object decode(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      int var4 = this.findEndOfLine(var2);
      boolean var7 = this.discarding;
      int var3 = 2;
      int var5;
      if (!var7) {
         if (var4 >= 0) {
            var5 = var4 - var2.readerIndex();
            if (var2.getByte(var4) != 13) {
               var3 = 1;
            }

            if (var5 > this.maxLength) {
               var2.readerIndex(var4 + var3);
               this.fail(var1, var5);
               return null;
            } else {
               ByteBuf var8;
               if (this.stripDelimiter) {
                  var8 = var2.readRetainedSlice(var5);
                  var2.skipBytes(var3);
               } else {
                  var8 = var2.readRetainedSlice(var5 + var3);
               }

               return var8;
            }
         } else {
            var3 = var2.readableBytes();
            if (var3 > this.maxLength) {
               this.discardedBytes = var3;
               var2.readerIndex(var2.writerIndex());
               this.discarding = true;
               this.offset = 0;
               if (this.failFast) {
                  StringBuilder var9 = new StringBuilder();
                  var9.append("over ");
                  var9.append(this.discardedBytes);
                  this.fail(var1, var9.toString());
               }
            }

            return null;
         }
      } else {
         if (var4 >= 0) {
            int var6 = this.discardedBytes;
            var5 = var2.readerIndex();
            if (var2.getByte(var4) != 13) {
               var3 = 1;
            }

            var2.readerIndex(var4 + var3);
            this.discardedBytes = 0;
            this.discarding = false;
            if (!this.failFast) {
               this.fail(var1, var6 + var4 - var5);
            }
         } else {
            this.discardedBytes += var2.readableBytes();
            var2.readerIndex(var2.writerIndex());
         }

         return null;
      }
   }

   protected final void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Object var4 = this.decode(var1, var2);
      if (var4 != null) {
         var3.add(var4);
      }

   }
}
