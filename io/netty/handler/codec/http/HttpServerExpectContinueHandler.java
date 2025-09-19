package io.netty.handler.codec.http;

import io.netty.buffer.Unpooled;
import io.netty.channel.ChannelFutureListener;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.ChannelInboundHandlerAdapter;
import io.netty.util.AsciiString;
import io.netty.util.ReferenceCountUtil;

public class HttpServerExpectContinueHandler extends ChannelInboundHandlerAdapter {
   private static final FullHttpResponse ACCEPT;
   private static final FullHttpResponse EXPECTATION_FAILED;

   static {
      DefaultFullHttpResponse var1 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.EXPECTATION_FAILED, Unpooled.EMPTY_BUFFER);
      EXPECTATION_FAILED = var1;
      DefaultFullHttpResponse var0 = new DefaultFullHttpResponse(HttpVersion.HTTP_1_1, HttpResponseStatus.CONTINUE, Unpooled.EMPTY_BUFFER);
      ACCEPT = var0;
      HttpHeaders var2 = var1.headers();
      AsciiString var4 = HttpHeaderNames.CONTENT_LENGTH;
      Integer var3 = 0;
      var2.set((CharSequence)var4, (Object)var3);
      var0.headers().set((CharSequence)HttpHeaderNames.CONTENT_LENGTH, (Object)var3);
   }

   protected HttpResponse acceptMessage(HttpRequest var1) {
      return ACCEPT.retainedDuplicate();
   }

   public void channelRead(ChannelHandlerContext var1, Object var2) throws Exception {
      if (var2 instanceof HttpRequest) {
         HttpRequest var3 = (HttpRequest)var2;
         if (HttpUtil.is100ContinueExpected(var3)) {
            HttpResponse var4 = this.acceptMessage(var3);
            if (var4 == null) {
               HttpResponse var5 = this.rejectResponse(var3);
               ReferenceCountUtil.release(var2);
               var1.writeAndFlush(var5).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
               return;
            }

            var1.writeAndFlush(var4).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
            var3.headers().remove((CharSequence)HttpHeaderNames.EXPECT);
         }
      }

      super.channelRead(var1, var2);
   }

   protected HttpResponse rejectResponse(HttpRequest var1) {
      return EXPECTATION_FAILED.retainedDuplicate();
   }
}
