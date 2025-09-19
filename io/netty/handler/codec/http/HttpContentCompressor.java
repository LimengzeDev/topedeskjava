package io.netty.handler.codec.http;

import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;

public class HttpContentCompressor extends HttpContentEncoder {
   private final int compressionLevel;
   private final int contentSizeThreshold;
   private ChannelHandlerContext ctx;
   private final int memLevel;
   private final int windowBits;

   public HttpContentCompressor() {
      this(6);
   }

   public HttpContentCompressor(int var1) {
      this(var1, 15, 8, 0);
   }

   public HttpContentCompressor(int var1, int var2, int var3) {
      this(var1, var2, var3, 0);
   }

   public HttpContentCompressor(int var1, int var2, int var3, int var4) {
      StringBuilder var5;
      if (var1 >= 0 && var1 <= 9) {
         if (var2 >= 9 && var2 <= 15) {
            if (var3 >= 1 && var3 <= 9) {
               if (var4 >= 0) {
                  this.compressionLevel = var1;
                  this.windowBits = var2;
                  this.memLevel = var3;
                  this.contentSizeThreshold = var4;
               } else {
                  var5 = new StringBuilder();
                  var5.append("contentSizeThreshold: ");
                  var5.append(var4);
                  var5.append(" (expected: non negative number)");
                  throw new IllegalArgumentException(var5.toString());
               }
            } else {
               var5 = new StringBuilder();
               var5.append("memLevel: ");
               var5.append(var3);
               var5.append(" (expected: 1-9)");
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            var5 = new StringBuilder();
            var5.append("windowBits: ");
            var5.append(var2);
            var5.append(" (expected: 9-15)");
            throw new IllegalArgumentException(var5.toString());
         }
      } else {
         var5 = new StringBuilder();
         var5.append("compressionLevel: ");
         var5.append(var1);
         var5.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   protected HttpContentEncoder.Result beginEncode(HttpResponse var1, String var2) throws Exception {
      if (this.contentSizeThreshold > 0 && var1 instanceof HttpContent && ((HttpContent)var1).content().readableBytes() < this.contentSizeThreshold) {
         return null;
      } else if (var1.headers().get((CharSequence)HttpHeaderNames.CONTENT_ENCODING) != null) {
         return null;
      } else {
         ZlibWrapper var5 = this.determineWrapper(var2);
         if (var5 == null) {
            return null;
         } else {
            int var3 = null.$SwitchMap$io$netty$handler$codec$compression$ZlibWrapper[var5.ordinal()];
            String var4;
            if (var3 != 1) {
               if (var3 != 2) {
                  throw new Error();
               }

               var4 = "deflate";
            } else {
               var4 = "gzip";
            }

            return new HttpContentEncoder.Result(var4, new EmbeddedChannel(this.ctx.channel().id(), this.ctx.channel().metadata().hasDisconnect(), this.ctx.channel().config(), new ChannelHandler[]{ZlibCodecFactory.newZlibEncoder(var5, this.compressionLevel, this.windowBits, this.memLevel)}));
         }
      }
   }

   protected ZlibWrapper determineWrapper(String var1) {
      String[] var15 = var1.split(",");
      int var10 = var15.length;
      int var9 = 0;
      float var5 = -1.0F;
      float var4 = -1.0F;
      float var3 = -1.0F;

      while(true) {
         float var6 = 0.0F;
         if (var9 >= var10) {
            if (!(var5 > 0.0F) && !(var4 > 0.0F)) {
               if (var3 > 0.0F) {
                  if (var5 == -1.0F) {
                     return ZlibWrapper.GZIP;
                  }

                  if (var4 == -1.0F) {
                     return ZlibWrapper.ZLIB;
                  }
               }

               return null;
            }

            if (var5 >= var4) {
               return ZlibWrapper.GZIP;
            }

            return ZlibWrapper.ZLIB;
         }

         String var13 = var15[var9];
         int var11 = var13.indexOf(61);
         float var2;
         if (var11 != -1) {
            try {
               var2 = Float.parseFloat(var13.substring(var11 + 1));
            } catch (NumberFormatException var14) {
               var2 = var6;
            }
         } else {
            var2 = 1.0F;
         }

         float var7;
         float var8;
         if (var13.contains("*")) {
            var8 = var5;
            var6 = var4;
            var7 = var2;
         } else if (var13.contains("gzip") && var2 > var5) {
            var8 = var2;
            var6 = var4;
            var7 = var3;
         } else {
            var8 = var5;
            var6 = var4;
            var7 = var3;
            if (var13.contains("deflate")) {
               var8 = var5;
               var6 = var4;
               var7 = var3;
               if (var2 > var4) {
                  var7 = var3;
                  var6 = var2;
                  var8 = var5;
               }
            }
         }

         ++var9;
         var5 = var8;
         var4 = var6;
         var3 = var7;
      }
   }

   public void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.ctx = var1;
   }
}
