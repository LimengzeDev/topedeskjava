package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.embedded.EmbeddedChannel;
import io.netty.handler.codec.compression.ZlibCodecFactory;
import io.netty.handler.codec.compression.ZlibWrapper;
import io.netty.handler.codec.http.HttpHeaderNames;
import io.netty.handler.codec.http.HttpHeaderValues;
import io.netty.util.internal.ObjectUtil;

public class DelegatingDecompressorFrameListener extends Http2FrameListenerDecorator {
   private final Http2Connection connection;
   private boolean flowControllerInitialized;
   private final Http2Connection.PropertyKey propertyKey;
   private final boolean strict;

   public DelegatingDecompressorFrameListener(Http2Connection var1, Http2FrameListener var2) {
      this(var1, var2, true);
   }

   public DelegatingDecompressorFrameListener(Http2Connection var1, Http2FrameListener var2, boolean var3) {
      super(var2);
      this.connection = var1;
      this.strict = var3;
      this.propertyKey = var1.newKey();
      var1.addListener(new Http2ConnectionAdapter(this) {
         final DelegatingDecompressorFrameListener this$0;

         {
            this.this$0 = var1;
         }

         public void onStreamRemoved(Http2Stream var1) {
            Http2Decompressor var2 = this.this$0.decompressor(var1);
            if (var2 != null) {
               DelegatingDecompressorFrameListener.cleanup(var2);
            }

         }
      });
   }

   private static void cleanup(Http2Decompressor var0) {
      var0.decompressor().finishAndReleaseAll();
   }

   private void initDecompressor(ChannelHandlerContext var1, int var2, Http2Headers var3, boolean var4) throws Http2Exception {
      Http2Stream var8 = this.connection.stream(var2);
      if (var8 != null) {
         Http2Decompressor var7 = this.decompressor(var8);
         Http2Decompressor var6 = var7;
         if (var7 == null) {
            var6 = var7;
            if (!var4) {
               CharSequence var11 = (CharSequence)var3.get(HttpHeaderNames.CONTENT_ENCODING);
               Object var5 = var11;
               if (var11 == null) {
                  var5 = HttpHeaderValues.IDENTITY;
               }

               EmbeddedChannel var9 = this.newContentDecompressor(var1, (CharSequence)var5);
               var6 = var7;
               if (var9 != null) {
                  var6 = new Http2Decompressor(var9);
                  var8.setProperty(this.propertyKey, var6);
                  CharSequence var10 = this.getTargetContentEncoding((CharSequence)var5);
                  if (HttpHeaderValues.IDENTITY.contentEqualsIgnoreCase(var10)) {
                     var3.remove(HttpHeaderNames.CONTENT_ENCODING);
                  } else {
                     var3.set(HttpHeaderNames.CONTENT_ENCODING, var10);
                  }
               }
            }
         }

         if (var6 != null) {
            var3.remove(HttpHeaderNames.CONTENT_LENGTH);
            if (!this.flowControllerInitialized) {
               this.flowControllerInitialized = true;
               this.connection.local().flowController(new ConsumedBytesConverter(this, (Http2LocalFlowController)this.connection.local().flowController()));
            }
         }

      }
   }

   private static ByteBuf nextReadableBuf(EmbeddedChannel var0) {
      while(true) {
         ByteBuf var1 = (ByteBuf)var0.readInbound();
         if (var1 == null) {
            return null;
         }

         if (var1.isReadable()) {
            return var1;
         }

         var1.release();
      }
   }

   Http2Decompressor decompressor(Http2Stream var1) {
      Http2Decompressor var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = (Http2Decompressor)var1.getProperty(this.propertyKey);
      }

      return var2;
   }

   protected CharSequence getTargetContentEncoding(CharSequence var1) throws Http2Exception {
      return HttpHeaderValues.IDENTITY;
   }

   protected EmbeddedChannel newContentDecompressor(ChannelHandlerContext var1, CharSequence var2) throws Http2Exception {
      if (!HttpHeaderValues.GZIP.contentEqualsIgnoreCase(var2) && !HttpHeaderValues.X_GZIP.contentEqualsIgnoreCase(var2)) {
         if (!HttpHeaderValues.DEFLATE.contentEqualsIgnoreCase(var2) && !HttpHeaderValues.X_DEFLATE.contentEqualsIgnoreCase(var2)) {
            return null;
         } else {
            ZlibWrapper var3;
            if (this.strict) {
               var3 = ZlibWrapper.ZLIB;
            } else {
               var3 = ZlibWrapper.ZLIB_OR_NONE;
            }

            return new EmbeddedChannel(var1.channel().id(), var1.channel().metadata().hasDisconnect(), var1.channel().config(), new ChannelHandler[]{ZlibCodecFactory.newZlibDecoder(var3)});
         }
      } else {
         return new EmbeddedChannel(var1.channel().id(), var1.channel().metadata().hasDisconnect(), var1.channel().config(), new ChannelHandler[]{ZlibCodecFactory.newZlibDecoder(ZlibWrapper.GZIP)});
      }
   }

   public int onDataRead(ChannelHandlerContext param1, int param2, ByteBuf param3, int param4, boolean param5) throws Http2Exception {
      // $FF: Couldn't be decompiled
   }

   public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, short var5, boolean var6, int var7, boolean var8) throws Http2Exception {
      this.initDecompressor(var1, var2, var3, var8);
      this.listener.onHeadersRead(var1, var2, var3, var4, var5, var6, var7, var8);
   }

   public void onHeadersRead(ChannelHandlerContext var1, int var2, Http2Headers var3, int var4, boolean var5) throws Http2Exception {
      this.initDecompressor(var1, var2, var3, var5);
      this.listener.onHeadersRead(var1, var2, var3, var4, var5);
   }

   private final class ConsumedBytesConverter implements Http2LocalFlowController {
      private final Http2LocalFlowController flowController;
      final DelegatingDecompressorFrameListener this$0;

      ConsumedBytesConverter(DelegatingDecompressorFrameListener var1, Http2LocalFlowController var2) {
         this.this$0 = var1;
         this.flowController = (Http2LocalFlowController)ObjectUtil.checkNotNull(var2, "flowController");
      }

      public void channelHandlerContext(ChannelHandlerContext var1) throws Http2Exception {
         this.flowController.channelHandlerContext(var1);
      }

      public boolean consumeBytes(Http2Stream var1, int var2) throws Http2Exception {
         Http2Decompressor var5 = this.this$0.decompressor(var1);
         int var3 = var2;
         if (var5 != null) {
            var3 = var5.consumeBytes(var1.id(), var2);
         }

         Http2Exception var10;
         try {
            try {
               boolean var4 = this.flowController.consumeBytes(var1, var3);
               return var4;
            } catch (Http2Exception var8) {
               var10 = var8;
            }
         } catch (Throwable var9) {
            throw Http2Exception.streamError(var1.id(), Http2Error.INTERNAL_ERROR, var9, "Error while returning bytes to flow control window");
         }

         throw var10;
      }

      public Http2LocalFlowController frameWriter(Http2FrameWriter var1) {
         return this.flowController.frameWriter(var1);
      }

      public void incrementWindowSize(Http2Stream var1, int var2) throws Http2Exception {
         this.flowController.incrementWindowSize(var1, var2);
      }

      public int initialWindowSize() {
         return this.flowController.initialWindowSize();
      }

      public int initialWindowSize(Http2Stream var1) {
         return this.flowController.initialWindowSize(var1);
      }

      public void initialWindowSize(int var1) throws Http2Exception {
         this.flowController.initialWindowSize(var1);
      }

      public void receiveFlowControlledFrame(Http2Stream var1, ByteBuf var2, int var3, boolean var4) throws Http2Exception {
         this.flowController.receiveFlowControlledFrame(var1, var2, var3, var4);
      }

      public int unconsumedBytes(Http2Stream var1) {
         return this.flowController.unconsumedBytes(var1);
      }

      public int windowSize(Http2Stream var1) {
         return this.flowController.windowSize(var1);
      }
   }

   private static final class Http2Decompressor {
      static final boolean $assertionsDisabled = false;
      private int compressed;
      private int decompressed;
      private final EmbeddedChannel decompressor;

      Http2Decompressor(EmbeddedChannel var1) {
         this.decompressor = var1;
      }

      int consumeBytes(int var1, int var2) throws Http2Exception {
         if (var2 >= 0) {
            int var5 = this.decompressed;
            if (var5 - var2 >= 0) {
               double var3 = (double)var2 / (double)var5;
               var5 = this.compressed;
               var5 = Math.min(var5, (int)Math.ceil((double)var5 * var3));
               int var6 = this.compressed;
               if (var6 - var5 >= 0) {
                  this.decompressed -= var2;
                  this.compressed = var6 - var5;
                  return var5;
               } else {
                  throw Http2Exception.streamError(var1, Http2Error.INTERNAL_ERROR, "overflow when converting decompressed bytes to compressed bytes for stream %d.decompressedBytes: %d decompressed: %d compressed: %d consumedCompressed: %d", var1, var2, this.decompressed, this.compressed, var5);
               }
            } else {
               throw Http2Exception.streamError(var1, Http2Error.INTERNAL_ERROR, "Attempting to return too many bytes for stream %d. decompressed: %d decompressedBytes: %d", var1, this.decompressed, var2);
            }
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("decompressedBytes must not be negative: ");
            var7.append(var2);
            throw new IllegalArgumentException(var7.toString());
         }
      }

      EmbeddedChannel decompressor() {
         return this.decompressor;
      }

      void incrementCompressedBytes(int var1) {
         this.compressed += var1;
      }

      void incrementDecompressedBytes(int var1) {
         this.decompressed += var1;
      }
   }
}
