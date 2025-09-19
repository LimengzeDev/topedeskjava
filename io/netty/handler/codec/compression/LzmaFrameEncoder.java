package io.netty.handler.codec.compression;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import lzma.sdk.lzma.Encoder;

public class LzmaFrameEncoder extends MessageToByteEncoder<ByteBuf> {
   private static final int DEFAULT_LC = 3;
   private static final int DEFAULT_LP = 0;
   private static final int DEFAULT_MATCH_FINDER = 1;
   private static final int DEFAULT_PB = 2;
   private static final int MAX_FAST_BYTES = 273;
   private static final int MEDIUM_DICTIONARY_SIZE = 65536;
   private static final int MEDIUM_FAST_BYTES = 32;
   private static final int MIN_FAST_BYTES = 5;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(LzmaFrameEncoder.class);
   private static boolean warningLogged;
   private final Encoder encoder;
   private final int littleEndianDictionarySize;
   private final byte properties;

   public LzmaFrameEncoder() {
      this(65536);
   }

   public LzmaFrameEncoder(int var1) {
      this(3, 0, 2, var1);
   }

   public LzmaFrameEncoder(int var1, int var2, int var3) {
      this(var1, var2, var3, 65536);
   }

   public LzmaFrameEncoder(int var1, int var2, int var3, int var4) {
      this(var1, var2, var3, var4, false, 32);
   }

   public LzmaFrameEncoder(int var1, int var2, int var3, int var4, boolean var5, int var6) {
      StringBuilder var7;
      if (var1 >= 0 && var1 <= 8) {
         if (var2 >= 0 && var2 <= 4) {
            if (var3 >= 0 && var3 <= 4) {
               if (var1 + var2 > 4 && !warningLogged) {
                  logger.warn("The latest versions of LZMA libraries (for example, XZ Utils) has an additional requirement: lc + lp <= 4. Data which don't follow this requirement cannot be decompressed with this libraries.");
                  warningLogged = true;
               }

               if (var4 >= 0) {
                  if (var6 >= 5 && var6 <= 273) {
                     Encoder var8 = new Encoder();
                     this.encoder = var8;
                     var8.setDictionarySize(var4);
                     var8.setEndMarkerMode(var5);
                     var8.setMatchFinder(1);
                     var8.setNumFastBytes(var6);
                     var8.setLcLpPb(var1, var2, var3);
                     this.properties = (byte)((var3 * 5 + var2) * 9 + var1);
                     this.littleEndianDictionarySize = Integer.reverseBytes(var4);
                  } else {
                     throw new IllegalArgumentException(String.format("numFastBytes: %d (expected: %d-%d)", var6, 5, 273));
                  }
               } else {
                  var7 = new StringBuilder();
                  var7.append("dictionarySize: ");
                  var7.append(var4);
                  var7.append(" (expected: 0+)");
                  throw new IllegalArgumentException(var7.toString());
               }
            } else {
               var7 = new StringBuilder();
               var7.append("pb: ");
               var7.append(var3);
               var7.append(" (expected: 0-4)");
               throw new IllegalArgumentException(var7.toString());
            }
         } else {
            var7 = new StringBuilder();
            var7.append("lp: ");
            var7.append(var2);
            var7.append(" (expected: 0-4)");
            throw new IllegalArgumentException(var7.toString());
         }
      } else {
         var7 = new StringBuilder();
         var7.append("lc: ");
         var7.append(var1);
         var7.append(" (expected: 0-8)");
         throw new IllegalArgumentException(var7.toString());
      }
   }

   private static int maxOutputBufferLength(int var0) {
      double var1;
      if (var0 < 200) {
         var1 = 1.5;
      } else if (var0 < 500) {
         var1 = 1.2;
      } else if (var0 < 1000) {
         var1 = 1.1;
      } else if (var0 < 10000) {
         var1 = 1.05;
      } else {
         var1 = 1.02;
      }

      return (int)((double)var0 * var1) + 13;
   }

   protected ByteBuf allocateBuffer(ChannelHandlerContext var1, ByteBuf var2, boolean var3) throws Exception {
      int var4 = maxOutputBufferLength(var2.readableBytes());
      return var1.alloc().ioBuffer(var4);
   }

   protected void encode(ChannelHandlerContext param1, ByteBuf param2, ByteBuf param3) throws Exception {
      // $FF: Couldn't be decompiled
   }
}
