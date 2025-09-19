package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.util.zip.Adler32;
import java.util.zip.Checksum;

public class FastLzFrameEncoder extends MessageToByteEncoder<ByteBuf> {
   private final Checksum checksum;
   private final int level;

   public FastLzFrameEncoder() {
      this(0, (Checksum)null);
   }

   public FastLzFrameEncoder(int var1) {
      this(var1, (Checksum)null);
   }

   public FastLzFrameEncoder(int var1, Checksum var2) {
      super(false);
      if (var1 != 0 && var1 != 1 && var1 != 2) {
         throw new IllegalArgumentException(String.format("level: %d (expected: %d or %d or %d)", var1, 0, 1, 2));
      } else {
         this.level = var1;
         this.checksum = var2;
      }
   }

   public FastLzFrameEncoder(boolean var1) {
      Adler32 var2;
      if (var1) {
         var2 = new Adler32();
      } else {
         var2 = null;
      }

      this(0, var2);
   }

   protected void encode(ChannelHandlerContext var1, ByteBuf var2, ByteBuf var3) throws Exception {
      Checksum var10 = this.checksum;

      while(var2.isReadable()) {
         int var5 = var2.readerIndex();
         int var8 = Math.min(var2.readableBytes(), 65535);
         int var9 = var3.writerIndex();
         var3.setMedium(var9, 4607066);
         int var6 = var9 + 4;
         int var4;
         if (var10 != null) {
            var4 = 4;
         } else {
            var4 = 0;
         }

         byte var13;
         label48: {
            var4 += var6;
            int var7;
            byte[] var11;
            byte[] var12;
            if (var8 < 32) {
               var3.ensureWritable(var4 + 2 + var8);
               var11 = var3.array();
               var7 = var3.arrayOffset() + var4 + 2;
               if (var10 != null) {
                  if (var2.hasArray()) {
                     var12 = var2.array();
                     var5 += var2.arrayOffset();
                  } else {
                     var12 = new byte[var8];
                     var2.getBytes(var5, var12);
                     var5 = 0;
                  }

                  var10.reset();
                  var10.update(var12, var5, var8);
                  var3.setInt(var6, (int)var10.getValue());
                  System.arraycopy(var12, var5, var11, var7, var8);
               } else {
                  var2.getBytes(var5, var11, var7, var8);
               }
            } else {
               if (var2.hasArray()) {
                  var12 = var2.array();
                  var7 = var2.arrayOffset();
                  var5 += var7;
               } else {
                  var12 = new byte[var8];
                  var2.getBytes(var5, var12);
                  var5 = 0;
               }

               if (var10 != null) {
                  var10.reset();
                  var10.update(var12, var5, var8);
                  var3.setInt(var6, (int)var10.getValue());
               }

               var3.ensureWritable(var4 + 4 + FastLz.calculateOutputBufferLength(var8));
               var11 = var3.array();
               var7 = var3.arrayOffset() + var4 + 4;
               var6 = FastLz.compress(var12, var5, var8, var11, var7, this.level);
               if (var6 < var8) {
                  byte var14 = 1;
                  var3.setShort(var4, var6);
                  var7 = var4 + 2;
                  var13 = var14;
                  var5 = var6;
                  var6 = var7;
                  break label48;
               }

               System.arraycopy(var12, var5, var11, var7 - 2, var8);
            }

            var6 = var4;
            var5 = var8;
            var13 = 0;
         }

         var3.setShort(var6, var8);
         byte var15;
         if (var10 != null) {
            var15 = 16;
         } else {
            var15 = 0;
         }

         var3.setByte(var9 + 3, var13 | var15);
         var3.writerIndex(var6 + 2 + var5);
         var2.skipBytes(var8);
      }

   }
}
