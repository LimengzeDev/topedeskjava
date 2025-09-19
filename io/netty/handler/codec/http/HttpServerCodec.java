package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.CombinedChannelDuplexHandler;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;

public final class HttpServerCodec extends CombinedChannelDuplexHandler<HttpRequestDecoder, HttpResponseEncoder> implements HttpServerUpgradeHandler.SourceCodec {
   private final Queue<HttpMethod> queue;

   public HttpServerCodec() {
      this(4096, 8192, 8192);
   }

   public HttpServerCodec(int var1, int var2, int var3) {
      this.queue = new ArrayDeque();
      this.init(new HttpServerRequestDecoder(this, var1, var2, var3), new HttpServerResponseEncoder(this));
   }

   public HttpServerCodec(int var1, int var2, int var3, boolean var4) {
      this.queue = new ArrayDeque();
      this.init(new HttpServerRequestDecoder(this, var1, var2, var3, var4), new HttpServerResponseEncoder(this));
   }

   public HttpServerCodec(int var1, int var2, int var3, boolean var4, int var5) {
      this.queue = new ArrayDeque();
      this.init(new HttpServerRequestDecoder(this, var1, var2, var3, var4, var5), new HttpServerResponseEncoder(this));
   }

   public void upgradeFrom(ChannelHandlerContext var1) {
      var1.pipeline().remove((ChannelHandler)this);
   }

   private final class HttpServerRequestDecoder extends HttpRequestDecoder {
      final HttpServerCodec this$0;

      public HttpServerRequestDecoder(HttpServerCodec var1, int var2, int var3, int var4) {
         super(var2, var3, var4);
         this.this$0 = var1;
      }

      public HttpServerRequestDecoder(HttpServerCodec var1, int var2, int var3, int var4, boolean var5) {
         super(var2, var3, var4, var5);
         this.this$0 = var1;
      }

      public HttpServerRequestDecoder(HttpServerCodec var1, int var2, int var3, int var4, boolean var5, int var6) {
         super(var2, var3, var4, var5, var6);
         this.this$0 = var1;
      }

      protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
         int var4 = var3.size();
         super.decode(var1, var2, var3);

         for(int var5 = var3.size(); var4 < var5; ++var4) {
            Object var6 = var3.get(var4);
            if (var6 instanceof HttpRequest) {
               this.this$0.queue.add(((HttpRequest)var6).method());
            }
         }

      }
   }

   private final class HttpServerResponseEncoder extends HttpResponseEncoder {
      private HttpMethod method;
      final HttpServerCodec this$0;

      private HttpServerResponseEncoder(HttpServerCodec var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      HttpServerResponseEncoder(HttpServerCodec var1, Object var2) {
         this(var1);
      }

      protected boolean isContentAlwaysEmpty(HttpResponse var1) {
         this.method = (HttpMethod)this.this$0.queue.poll();
         boolean var2;
         if (!HttpMethod.HEAD.equals(this.method) && !super.isContentAlwaysEmpty(var1)) {
            var2 = false;
         } else {
            var2 = true;
         }

         return var2;
      }

      protected void sanitizeHeadersBeforeEncode(HttpResponse var1, boolean var2) {
         if (!var2 && this.method == HttpMethod.CONNECT && var1.status().codeClass() == HttpStatusClass.SUCCESS) {
            var1.headers().remove((CharSequence)HttpHeaderNames.TRANSFER_ENCODING);
         } else {
            super.sanitizeHeadersBeforeEncode(var1, var2);
         }
      }
   }
}
