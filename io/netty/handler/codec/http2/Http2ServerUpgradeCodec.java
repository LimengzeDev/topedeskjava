package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.ByteBufUtil;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.base64.Base64;
import io.netty.handler.codec.base64.Base64Dialect;
import io.netty.handler.codec.http.FullHttpRequest;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpServerUpgradeHandler;
import io.netty.util.CharsetUtil;
import io.netty.util.internal.logging.InternalLogger;
import io.netty.util.internal.logging.InternalLoggerFactory;
import java.nio.CharBuffer;
import java.util.Collection;
import java.util.Collections;
import java.util.List;

public class Http2ServerUpgradeCodec implements HttpServerUpgradeHandler.UpgradeCodec {
   private static final ChannelHandler[] EMPTY_HANDLERS;
   private static final List<CharSequence> REQUIRED_UPGRADE_HEADERS;
   private static final InternalLogger logger = InternalLoggerFactory.getInstance(Http2ServerUpgradeCodec.class);
   private final Http2ConnectionHandler connectionHandler;
   private final Http2FrameReader frameReader;
   private final String handlerName;
   private final ChannelHandler[] handlers;
   private Http2Settings settings;

   static {
      REQUIRED_UPGRADE_HEADERS = Collections.singletonList(Http2CodecUtil.HTTP_UPGRADE_SETTINGS_HEADER);
      EMPTY_HANDLERS = new ChannelHandler[0];
   }

   public Http2ServerUpgradeCodec(Http2ConnectionHandler var1) {
      this((String)null, var1, EMPTY_HANDLERS);
   }

   public Http2ServerUpgradeCodec(Http2FrameCodec var1, ChannelHandler... var2) {
      this((String)null, var1, var2);
   }

   public Http2ServerUpgradeCodec(Http2MultiplexCodec var1) {
      this((String)null, var1, EMPTY_HANDLERS);
   }

   public Http2ServerUpgradeCodec(String var1, Http2ConnectionHandler var2) {
      this(var1, var2, EMPTY_HANDLERS);
   }

   private Http2ServerUpgradeCodec(String var1, Http2ConnectionHandler var2, ChannelHandler... var3) {
      this.handlerName = var1;
      this.connectionHandler = var2;
      this.handlers = var3;
      this.frameReader = new DefaultHttp2FrameReader();
   }

   public Http2ServerUpgradeCodec(String var1, Http2MultiplexCodec var2) {
      this(var1, var2, EMPTY_HANDLERS);
   }

   private static ByteBuf createSettingsFrame(ChannelHandlerContext var0, ByteBuf var1) {
      ByteBuf var2 = var0.alloc().buffer(var1.readableBytes() + 9);
      Http2CodecUtil.writeFrameHeader(var2, var1.readableBytes(), (byte)4, new Http2Flags(), 0);
      var2.writeBytes(var1);
      var1.release();
      return var2;
   }

   private Http2Settings decodeSettings(ChannelHandlerContext var1, ByteBuf var2) throws Http2Exception {
      Http2Settings var3;
      try {
         var3 = new Http2Settings();
         Http2FrameReader var4 = this.frameReader;
         Http2FrameAdapter var5 = new Http2FrameAdapter(this, var3) {
            final Http2ServerUpgradeCodec this$0;
            final Http2Settings val$decodedSettings;

            {
               this.this$0 = var1;
               this.val$decodedSettings = var2;
            }

            public void onSettingsRead(ChannelHandlerContext var1, Http2Settings var2) {
               this.val$decodedSettings.copyFrom(var2);
            }
         };
         var4.readFrame(var1, var2, var5);
      } finally {
         var2.release();
      }

      return var3;
   }

   private Http2Settings decodeSettingsHeader(ChannelHandlerContext var1, CharSequence var2) throws Http2Exception {
      ByteBuf var6 = ByteBufUtil.encodeString(var1.alloc(), CharBuffer.wrap(var2), CharsetUtil.UTF_8);

      Http2Settings var5;
      try {
         var5 = this.decodeSettings(var1, createSettingsFrame(var1, Base64.decode(var6, Base64Dialect.URL_SAFE)));
      } finally {
         var6.release();
      }

      return var5;
   }

   public boolean prepareUpgradeResponse(ChannelHandlerContext var1, FullHttpRequest var2, HttpHeaders var3) {
      try {
         List var7 = var2.headers().getAll(Http2CodecUtil.HTTP_UPGRADE_SETTINGS_HEADER);
         if (!var7.isEmpty() && var7.size() <= 1) {
            this.settings = this.decodeSettingsHeader(var1, (CharSequence)var7.get(0));
            return true;
         } else {
            StringBuilder var6 = new StringBuilder();
            var6.append("There must be 1 and only 1 ");
            var6.append(Http2CodecUtil.HTTP_UPGRADE_SETTINGS_HEADER);
            var6.append(" header.");
            IllegalArgumentException var8 = new IllegalArgumentException(var6.toString());
            throw var8;
         }
      } catch (Throwable var5) {
         logger.info("Error during upgrade to HTTP/2", var5);
         return false;
      }
   }

   public Collection<CharSequence> requiredUpgradeHeaders() {
      return REQUIRED_UPGRADE_HEADERS;
   }

   public void upgradeTo(ChannelHandlerContext var1, FullHttpRequest var2) {
      try {
         var1.pipeline().addAfter(var1.name(), this.handlerName, this.connectionHandler);
         this.connectionHandler.onHttpServerUpgrade(this.settings);
      } catch (Http2Exception var4) {
         var1.fireExceptionCaught(var4);
         var1.close();
         return;
      }

      if (this.handlers != null) {
         String var5 = var1.pipeline().context((ChannelHandler)this.connectionHandler).name();

         for(int var3 = this.handlers.length - 1; var3 >= 0; --var3) {
            var1.pipeline().addAfter(var5, (String)null, this.handlers[var3]);
         }
      }

   }
}
