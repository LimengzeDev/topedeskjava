package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.handler.codec.http.FullHttpMessage;
import io.netty.handler.codec.http.HttpHeaders;
import io.netty.handler.codec.http.HttpMessage;
import io.netty.handler.codec.http.HttpScheme;

public class InboundHttpToHttp2Adapter extends ChannelInboundHandlerAdapter {
   private final Http2Connection connection;
   private final Http2FrameListener listener;

   public InboundHttpToHttp2Adapter(Http2Connection var1, Http2FrameListener var2) {
      this.connection = var1;
      this.listener = var2;
   }

   private static int getStreamId(Http2Connection var0, HttpHeaders var1) {
      return var1.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_ID.text(), var0.remote().incrementAndGetNextStreamId());
   }

   static void handle(ChannelHandlerContext var0, Http2Connection var1, Http2FrameListener var2, FullHttpMessage var3) throws Http2Exception {
      label618: {
         Throwable var10000;
         label622: {
            int var4;
            Http2Stream var9;
            boolean var10001;
            try {
               var4 = getStreamId(var1, var3.headers());
               var9 = var1.stream(var4);
            } catch (Throwable var81) {
               var10000 = var81;
               var10001 = false;
               break label622;
            }

            Http2Stream var8 = var9;
            if (var9 == null) {
               try {
                  var8 = var1.remote().createStream(var4, false);
               } catch (Throwable var80) {
                  var10000 = var80;
                  var10001 = false;
                  break label622;
               }
            }

            boolean var5;
            boolean var7;
            Http2Headers var83;
            try {
               var3.headers().set((CharSequence)HttpConversionUtil.ExtensionHeaderNames.SCHEME.text(), (Object)HttpScheme.HTTP.name());
               var83 = HttpConversionUtil.toHttp2Headers((HttpMessage)var3, true);
               var7 = var3.content().isReadable();
               var5 = var3.trailingHeaders().isEmpty() ^ true;
            } catch (Throwable var79) {
               var10000 = var79;
               var10001 = false;
               break label622;
            }

            boolean var6;
            if (!var7 && !var5) {
               var6 = true;
            } else {
               var6 = false;
            }

            try {
               var2.onHeadersRead(var0, var4, var83, 0, var6);
            } catch (Throwable var78) {
               var10000 = var78;
               var10001 = false;
               break label622;
            }

            if (var7) {
               ByteBuf var84;
               try {
                  var84 = var3.content();
               } catch (Throwable var77) {
                  var10000 = var77;
                  var10001 = false;
                  break label622;
               }

               if (!var5) {
                  var6 = true;
               } else {
                  var6 = false;
               }

               try {
                  var2.onDataRead(var0, var4, var84, 0, var6);
               } catch (Throwable var76) {
                  var10000 = var76;
                  var10001 = false;
                  break label622;
               }
            }

            if (var5) {
               try {
                  var2.onHeadersRead(var0, var4, HttpConversionUtil.toHttp2Headers(var3.trailingHeaders(), true), 0, true);
               } catch (Throwable var75) {
                  var10000 = var75;
                  var10001 = false;
                  break label622;
               }
            }

            label592:
            try {
               var8.closeRemoteSide();
               break label618;
            } catch (Throwable var74) {
               var10000 = var74;
               var10001 = false;
               break label592;
            }
         }

         Throwable var82 = var10000;
         var3.release();
         throw var82;
      }

      var3.release();
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof FullHttpMessage) {
         handle(var1, this.connection, this.listener, (FullHttpMessage)var2);
      } else {
         super.channelRead(var1, var2);
      }

   }
}
