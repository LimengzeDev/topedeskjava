package io.netty.handler.codec.http2;

import io.netty.channel.ChannelDuplexHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.util.internal.StringUtil;

public abstract class Http2ChannelDuplexHandler extends ChannelDuplexHandler {
   private volatile Http2FrameCodec frameCodec;

   private static Http2FrameCodec requireHttp2FrameCodec(ChannelHandlerContext var0) {
      var0 = var0.pipeline().context(Http2FrameCodec.class);
      if (var0 != null) {
         return (Http2FrameCodec)var0.handler();
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Http2FrameCodec");
         var1.append(" was not found in the channel pipeline.");
         throw new IllegalArgumentException(var1.toString());
      }
   }

   protected final void forEachActiveStream(Http2FrameStreamVisitor var1) throws Http2Exception {
      this.frameCodec.forEachActiveStream(var1);
   }

   public final void handlerAdded(ChannelHandlerContext var1) throws Exception {
      this.frameCodec = requireHttp2FrameCodec(var1);
      this.handlerAdded0(var1);
   }

   protected void handlerAdded0(ChannelHandlerContext var1) throws Exception {
   }

   public final void handlerRemoved(ChannelHandlerContext var1) throws Exception {
      try {
         this.handlerRemoved0(var1);
      } finally {
         this.frameCodec = null;
      }

   }

   protected void handlerRemoved0(ChannelHandlerContext var1) throws Exception {
   }

   public final Http2FrameStream newStream() {
      Http2FrameCodec var1 = this.frameCodec;
      if (var1 != null) {
         return var1.newStream();
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append(StringUtil.simpleClassName(Http2FrameCodec.class));
         var2.append(" not found. Has the handler been added to a pipeline?");
         throw new IllegalStateException(var2.toString());
      }
   }
}
