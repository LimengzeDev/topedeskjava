package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelFuture;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;

public class CompressorHttp2ConnectionEncoder extends DecoratingHttp2ConnectionEncoder {
   public static final int DEFAULT_COMPRESSION_LEVEL = 6;
   public static final int DEFAULT_MEM_LEVEL = 8;
   public static final int DEFAULT_WINDOW_BITS = 15;
   private final int compressionLevel;
   private final int memLevel;
   private final Http2Connection.PropertyKey propertyKey;
   private final int windowBits;

   public CompressorHttp2ConnectionEncoder(Http2ConnectionEncoder var1) {
      this(var1, 6, 15, 8);
   }

   public CompressorHttp2ConnectionEncoder(Http2ConnectionEncoder var1, int var2, int var3, int var4) {
      super(var1);
      StringBuilder var5;
      if (var2 >= 0 && var2 <= 9) {
         if (var3 >= 9 && var3 <= 15) {
            if (var4 >= 1 && var4 <= 9) {
               this.compressionLevel = var2;
               this.windowBits = var3;
               this.memLevel = var4;
               this.propertyKey = this.connection().newKey();
               this.connection().addListener(new Http2ConnectionAdapter(this) {
                  final CompressorHttp2ConnectionEncoder this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void onStreamRemoved(Http2Stream var1) {
                     EmbeddedChannel var2 = (EmbeddedChannel)var1.getProperty(this.this$0.propertyKey);
                     if (var2 != null) {
                        this.this$0.cleanup(var1, var2);
                     }

                  }
               });
            } else {
               var5 = new StringBuilder();
               var5.append("memLevel: ");
               var5.append(var4);
               var5.append(" (expected: 1-9)");
               throw new IllegalArgumentException(var5.toString());
            }
         } else {
            var5 = new StringBuilder();
            var5.append("windowBits: ");
            var5.append(var3);
            var5.append(" (expected: 9-15)");
            throw new IllegalArgumentException(var5.toString());
         }
      } else {
         var5 = new StringBuilder();
         var5.append("compressionLevel: ");
         var5.append(var2);
         var5.append(" (expected: 0-9)");
         throw new IllegalArgumentException(var5.toString());
      }
   }

   private void bindCompressorToStream(EmbeddedChannel var1, int var2) {
      if (var1 != null) {
         Http2Stream var3 = this.connection().stream(var2);
         if (var3 != null) {
            var3.setProperty(this.propertyKey, var1);
         }
      }

   }

   private EmbeddedChannel newCompressionChannel(ChannelHandlerContext var1, ZlibWrapper var2) {
      return new EmbeddedChannel(var1.channel().id(), var1.channel().metadata().hasDisconnect(), var1.channel().config(), new ChannelHandler[]{ZlibCodecFactory.newZlibEncoder(var2, this.compressionLevel, this.windowBits, this.memLevel)});
   }

   private EmbeddedChannel newCompressor(ChannelHandlerContext var1, Http2Headers var2, boolean var3) throws Http2Exception {
      if (var3) {
         return null;
      } else {
         CharSequence var5 = (CharSequence)var2.get(HttpHeaderNames.CONTENT_ENCODING);
         Object var4 = var5;
         if (var5 == null) {
            var4 = HttpHeaderValues.IDENTITY;
         }

         EmbeddedChannel var7 = this.newContentCompressor(var1, (CharSequence)var4);
         if (var7 != null) {
            CharSequence var6 = this.getTargetContentEncoding((CharSequence)var4);
            if (HttpHeaderValues.IDENTITY.contentEqualsIgnoreCase(var6)) {
               var2.remove(HttpHeaderNames.CONTENT_ENCODING);
            } else {
               var2.set(HttpHeaderNames.CONTENT_ENCODING, var6);
            }

            var2.remove(HttpHeaderNames.CONTENT_LENGTH);
         }

         return var7;
      }
   }

   private static ByteBuf nextReadableBuf(EmbeddedChannel var0) {
      while(true) {
         ByteBuf var1 = (ByteBuf)var0.readOutbound();
         if (var1 == null) {
            return null;
         }

         if (var1.isReadable()) {
            return var1;
         }

         var1.release();
      }
   }

   void cleanup(Http2Stream var1, EmbeddedChannel var2) {
      if (var2.finish()) {
         while(true) {
            ByteBuf var3 = (ByteBuf)var2.readOutbound();
            if (var3 == null) {
               break;
            }

            var3.release();
         }
      }

      var1.removeProperty(this.propertyKey);
   }

   protected CharSequence getTargetContentEncoding(CharSequence var1) throws Http2Exception {
      return var1;
   }

   protected EmbeddedChannel newContentCompressor(ChannelHandlerContext var1, CharSequence var2) throws Http2Exception {
      if (!HttpHeaderValues.GZIP.contentEqualsIgnoreCase(var2) && !HttpHeaderValues.X_GZIP.contentEqualsIgnoreCase(var2)) {
         return !HttpHeaderValues.DEFLATE.contentEqualsIgnoreCase(var2) && !HttpHeaderValues.X_DEFLATE.contentEqualsIgnoreCase(var2) ? null : this.newCompressionChannel(var1, ZlibWrapper.ZLIB);
      } else {
         return this.newCompressionChannel(var1, ZlibWrapper.GZIP);
      }
   }

   public ChannelFuture writeData(ChannelHandlerContext param1, int param2, ByteBuf param3, int param4, boolean param5, ChannelPromise param6) {
      // $FF: Couldn't be decompiled
   }

   public ChannelFuture writeHeaders(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8, ChannelPromise var9) {
      try {
         EmbeddedChannel var10 = this.newCompressor(var1, var3, var8);
         ChannelFuture var13 = super.writeHeaders(var1, var2, var3, var4, var5, var6, var7, var8, var9);
         this.bindCompressorToStream(var10, var2);
         return var13;
      } catch (Throwable var12) {
         var9.tryFailure(var12);
         return var9;
      }
   }

   public ChannelFuture writeHeaders(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5, ChannelPromise var6) {
      try {
         EmbeddedChannel var7 = this.newCompressor(var1, var3, var5);
         ChannelFuture var10 = super.writeHeaders(var1, var2, var3, var4, var5, var6);
         this.bindCompressorToStream(var7, var2);
         return var10;
      } catch (Throwable var9) {
         var6.tryFailure(var9);
         return var6;
      }
   }
}
