package io.netty.handler.codec.http2;

import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelPromise;
import io.netty.handler.codec.http.HttpHeaders;

public class HttpToHttp2ConnectionHandler extends Http2ConnectionHandler {
   private int currentStreamId;
   private final boolean validateHeaders;

   protected HttpToHttp2ConnectionHandler(Http2ConnectionDecoder var1, Http2ConnectionEncoder var2, Http2Settings var3, boolean var4) {
      super(var1, var2, var3);
      this.validateHeaders = var4;
   }

   private int getStreamId(HttpHeaders var1) throws Exception {
      return var1.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_ID.text(), this.connection().local().incrementAndGetNextStreamId());
   }

   private static void writeHeaders(ChannelHandlerContext var0, Http2ConnectionEncoder var1, int var2, HttpHeaders var3, Http2Headers var4, boolean var5, Http2CodecUtil.SimpleChannelPromiseAggregator var6) {
      var1.writeHeaders(var0, var2, var4, var3.getInt(HttpConversionUtil.ExtensionHeaderNames.STREAM_DEPENDENCY_ID.text(), 0), var3.getShort(HttpConversionUtil.ExtensionHeaderNames.STREAM_WEIGHT.text(), (short)16), false, 0, var5, var6.newPromise());
   }

   public void write(ChannelHandlerContext param1, Object param2, ChannelPromise param3) {
      // $FF: Couldn't be decompiled
   }
}
