package io.netty.handler.codec;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import java.util.List;
import java.util.Objects;

public class DelimiterBasedFrameDecoder extends ByteToMessageDecoder {
   private final ByteBuf[] delimiters;
   private boolean discardingTooLongFrame;
   private final boolean failFast;
   private final LineBasedFrameDecoder lineBasedDecoder;
   private final int maxFrameLength;
   private final boolean stripDelimiter;
   private int tooLongFrameLength;

   public DelimiterBasedFrameDecoder(int var1, ByteBuf var2) {
      this(var1, true, var2);
   }

   public DelimiterBasedFrameDecoder(int var1, boolean var2, ByteBuf var3) {
      this(var1, var2, true, var3);
   }

   public DelimiterBasedFrameDecoder(int var1, boolean var2, boolean var3, ByteBuf var4) {
      this(var1, var2, var3, var4.slice(var4.readerIndex(), var4.readableBytes()));
   }

   public DelimiterBasedFrameDecoder(int var1, boolean var2, boolean var3, ByteBuf... var4) {
      validateMaxFrameLength(var1);
      Objects.requireNonNull(var4, "delimiters");
      if (var4.length == 0) {
         throw new IllegalArgumentException("empty delimiters");
      } else {
         if (isLineBased(var4) && !this.isSubclass()) {
            this.lineBasedDecoder = new LineBasedFrameDecoder(var1, var2, var3);
            this.delimiters = null;
         } else {
            this.delimiters = new ByteBuf[var4.length];

            for(int var5 = 0; var5 < var4.length; ++var5) {
               ByteBuf var6 = var4[var5];
               validateDelimiter(var6);
               this.delimiters[var5] = var6.slice(var6.readerIndex(), var6.readableBytes());
            }

            this.lineBasedDecoder = null;
         }

         this.maxFrameLength = var1;
         this.stripDelimiter = var2;
         this.failFast = var3;
      }
   }

   public DelimiterBasedFrameDecoder(int var1, boolean var2, ByteBuf... var3) {
      this(var1, var2, true, var3);
   }

   public DelimiterBasedFrameDecoder(int var1, ByteBuf... var2) {
      this(var1, true, var2);
   }

   private void fail(long var1) {
      StringBuilder var3;
      if (var1 > 0L) {
         var3 = new StringBuilder();
         var3.append("frame length exceeds ");
         var3.append(this.maxFrameLength);
         var3.append(": ");
         var3.append(var1);
         var3.append(" - discarded");
         throw new TooLongFrameException(var3.toString());
      } else {
         var3 = new StringBuilder();
         var3.append("frame length exceeds ");
         var3.append(this.maxFrameLength);
         var3.append(" - discarding");
         throw new TooLongFrameException(var3.toString());
      }
   }

   private static int indexOf(ByteBuf var0, ByteBuf var1) {
      for(int var2 = var0.readerIndex(); var2 < var0.writerIndex(); ++var2) {
         int var3 = 0;

         for(int var4 = var2; var3 < var1.capacity() && var0.getByte(var4) == var1.getByte(var3); ++var3) {
            ++var4;
            if (var4 == var0.writerIndex() && var3 != var1.capacity() - 1) {
               return -1;
            }
         }

         if (var3 == var1.capacity()) {
            return var2 - var0.readerIndex();
         }
      }

      return -1;
   }

   private static boolean isLineBased(ByteBuf[] var0) {
      int var1 = var0.length;
      boolean var3 = false;
      if (var1 != 2) {
         return false;
      } else {
         ByteBuf var6 = var0[0];
         ByteBuf var7 = var0[1];
         ByteBuf var5 = var6;
         ByteBuf var4 = var7;
         if (var6.capacity() < var7.capacity()) {
            var5 = var0[1];
            var4 = var0[0];
         }

         boolean var2 = var3;
         if (var5.capacity() == 2) {
            var2 = var3;
            if (var4.capacity() == 1) {
               var2 = var3;
               if (var5.getByte(0) == 13) {
                  var2 = var3;
                  if (var5.getByte(1) == 10) {
                     var2 = var3;
                     if (var4.getByte(0) == 10) {
                        var2 = true;
                     }
                  }
               }
            }
         }

         return var2;
      }
   }

   private boolean isSubclass() {
      boolean var1;
      if (this.getClass() != DelimiterBasedFrameDecoder.class) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void validateDelimiter(ByteBuf var0) {
      Objects.requireNonNull(var0, "delimiter");
      if (!var0.isReadable()) {
         throw new IllegalArgumentException("empty delimiter");
      }
   }

   private static void validateMaxFrameLength(int var0) {
      if (var0 <= 0) {
         StringBuilder var1 = new StringBuilder();
         var1.append("maxFrameLength must be a positive integer: ");
         var1.append(var0);
         throw new IllegalArgumentException(var1.toString());
      }
   }

   protected Object decode(ChannelHandlerContext var1, ByteBuf var2) throws Exception {
      LineBasedFrameDecoder var8 = this.lineBasedDecoder;
      if (var8 != null) {
         return var8.decode(var1, var2);
      } else {
         int var3 = Integer.MAX_VALUE;
         ByteBuf[] var10 = this.delimiters;
         int var7 = var10.length;
         ByteBuf var12 = null;

         int var4;
         int var5;
         ByteBuf var11;
         for(var4 = 0; var4 < var7; var3 = var5) {
            ByteBuf var9 = var10[var4];
            int var6 = indexOf(var2, var9);
            var11 = var12;
            var5 = var3;
            if (var6 >= 0) {
               var11 = var12;
               var5 = var3;
               if (var6 < var3) {
                  var11 = var9;
                  var5 = var6;
               }
            }

            ++var4;
            var12 = var11;
         }

         if (var12 != null) {
            var4 = var12.capacity();
            if (this.discardingTooLongFrame) {
               this.discardingTooLongFrame = false;
               var2.skipBytes(var3 + var4);
               var3 = this.tooLongFrameLength;
               this.tooLongFrameLength = 0;
               if (!this.failFast) {
                  this.fail((long)var3);
               }

               return null;
            } else if (var3 > this.maxFrameLength) {
               var2.skipBytes(var4 + var3);
               this.fail((long)var3);
               return null;
            } else {
               if (this.stripDelimiter) {
                  var11 = var2.readRetainedSlice(var3);
                  var2.skipBytes(var4);
               } else {
                  var11 = var2.readRetainedSlice(var3 + var4);
               }

               return var11;
            }
         } else {
            if (!this.discardingTooLongFrame) {
               if (var2.readableBytes() > this.maxFrameLength) {
                  this.tooLongFrameLength = var2.readableBytes();
                  var2.skipBytes(var2.readableBytes());
                  this.discardingTooLongFrame = true;
                  if (this.failFast) {
                     this.fail((long)this.tooLongFrameLength);
                  }
               }
            } else {
               this.tooLongFrameLength += var2.readableBytes();
               var2.skipBytes(var2.readableBytes());
            }

            return null;
         }
      }
   }

   protected final void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
      Object var4 = this.decode(var1, var2);
      if (var4 != null) {
         var3.add(var4);
      }

   }
}
