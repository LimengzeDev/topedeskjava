package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandler;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.CombinedChannelDuplexHandler;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.util.ReferenceCountUtil;
import java.util.ArrayDeque;
import java.util.List;
import java.util.Queue;
import java.util.concurrent.atomic.AtomicLong;

public final class HttpClientCodec extends CombinedChannelDuplexHandler<HttpResponseDecoder, HttpRequestEncoder> implements HttpClientUpgradeHandler.SourceCodec {
   private boolean done;
   private final boolean failOnMissingResponse;
   private final boolean parseHttpAfterConnectRequest;
   private final Queue<HttpMethod> queue;
   private final AtomicLong requestResponseCounter;

   public HttpClientCodec() {
      this(4096, 8192, 8192, false);
   }

   public HttpClientCodec(int var1, int var2, int var3) {
      this(var1, var2, var3, false);
   }

   public HttpClientCodec(int var1, int var2, int var3, boolean var4) {
      this(var1, var2, var3, var4, true);
   }

   public HttpClientCodec(int var1, int var2, int var3, boolean var4, boolean var5) {
      this(var1, var2, var3, var4, var5, false);
   }

   public HttpClientCodec(int var1, int var2, int var3, boolean var4, boolean var5, int var6) {
      this(var1, var2, var3, var4, var5, var6, false);
   }

   public HttpClientCodec(int var1, int var2, int var3, boolean var4, boolean var5, int var6, boolean var7) {
      this.queue = new ArrayDeque();
      this.requestResponseCounter = new AtomicLong();
      this.init(new Decoder(this, var1, var2, var3, var5, var6), new Encoder(this));
      this.parseHttpAfterConnectRequest = var7;
      this.failOnMissingResponse = var4;
   }

   public HttpClientCodec(int var1, int var2, int var3, boolean var4, boolean var5, boolean var6) {
      this.queue = new ArrayDeque();
      this.requestResponseCounter = new AtomicLong();
      this.init(new Decoder(this, var1, var2, var3, var5), new Encoder(this));
      this.failOnMissingResponse = var4;
      this.parseHttpAfterConnectRequest = var6;
   }

   public boolean isSingleDecode() {
      return ((HttpResponseDecoder)this.inboundHandler()).isSingleDecode();
   }

   public void prepareUpgradeFrom(ChannelHandlerContext var1) {
      ((Encoder)this.outboundHandler()).upgraded = true;
   }

   public void setSingleDecode(boolean var1) {
      ((HttpResponseDecoder)this.inboundHandler()).setSingleDecode(var1);
   }

   public void upgradeFrom(ChannelHandlerContext var1) {
      var1.pipeline().remove((ChannelHandler)this);
   }

   private final class Decoder extends HttpResponseDecoder {
      final HttpClientCodec this$0;

      Decoder(HttpClientCodec var1, int var2, int var3, int var4, boolean var5) {
         super(var2, var3, var4, var5);
         this.this$0 = var1;
      }

      Decoder(HttpClientCodec var1, int var2, int var3, int var4, boolean var5, int var6) {
         super(var2, var3, var4, var5, var6);
         this.this$0 = var1;
      }

      private void decrement(Object var1) {
         if (var1 != null) {
            if (var1 instanceof LastHttpContent) {
               this.this$0.requestResponseCounter.decrementAndGet();
            }

         }
      }

      public void channelInactive(ChannelHandlerContext var1) throws Exception {
         super.channelInactive(var1);
         if (this.this$0.failOnMissingResponse) {
            long var2 = this.this$0.requestResponseCounter.get();
            if (var2 > 0L) {
               StringBuilder var4 = new StringBuilder();
               var4.append("channel gone inactive with ");
               var4.append(var2);
               var4.append(" missing response(s)");
               var1.fireExceptionCaught(new PrematureChannelClosureException(var4.toString()));
            }
         }

      }

      protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) throws Exception {
         int var4;
         if (this.this$0.done) {
            var4 = this.actualReadableBytes();
            if (var4 == 0) {
               return;
            }

            var3.add(var2.readBytes(var4));
         } else {
            var4 = var3.size();
            super.decode(var1, var2, var3);
            if (this.this$0.failOnMissingResponse) {
               for(int var5 = var3.size(); var4 < var5; ++var4) {
                  this.decrement(var3.get(var4));
               }
            }
         }

      }

      protected boolean isContentAlwaysEmpty(HttpMessage var1) {
         int var3 = ((HttpResponse)var1).status().code();
         if (var3 != 100 && var3 != 101) {
            HttpMethod var4 = (HttpMethod)this.this$0.queue.poll();
            char var2 = var4.name().charAt(0);
            if (var2 != 'C') {
               if (var2 == 'H' && HttpMethod.HEAD.equals(var4)) {
                  return true;
               }
            } else if (var3 == 200 && HttpMethod.CONNECT.equals(var4)) {
               if (!this.this$0.parseHttpAfterConnectRequest) {
                  this.this$0.done = true;
                  this.this$0.queue.clear();
               }

               return true;
            }

            return super.isContentAlwaysEmpty(var1);
         } else {
            return super.isContentAlwaysEmpty(var1);
         }
      }
   }

   private final class Encoder extends HttpRequestEncoder {
      final HttpClientCodec this$0;
      boolean upgraded;

      private Encoder(HttpClientCodec var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      Encoder(HttpClientCodec var1, Object var2) {
         this(var1);
      }

      protected void encode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
         if (this.upgraded) {
            var3.add(ReferenceCountUtil.retain(var2));
         } else {
            if (var2 instanceof HttpRequest && !this.this$0.done) {
               this.this$0.queue.offer(((HttpRequest)var2).method());
            }

            super.encode(var1, var2, var3);
            if (this.this$0.failOnMissingResponse && !this.this$0.done && var2 instanceof LastHttpContent) {
               this.this$0.requestResponseCounter.incrementAndGet();
            }

         }
      }
   }
}
