package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.channel.CombinedChannelDuplexHandler;
import io.netty.handler.codec.PrematureChannelClosureException;
import io.netty.handler.codec.memcache.LastMemcacheContent;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

public final class BinaryMemcacheClientCodec extends CombinedChannelDuplexHandler<BinaryMemcacheResponseDecoder, BinaryMemcacheRequestEncoder> {
   private final boolean failOnMissingResponse;
   private final AtomicLong requestResponseCounter;

   public BinaryMemcacheClientCodec() {
      this(8192);
   }

   public BinaryMemcacheClientCodec(int var1) {
      this(var1, false);
   }

   public BinaryMemcacheClientCodec(int var1, boolean var2) {
      this.requestResponseCounter = new AtomicLong();
      this.failOnMissingResponse = var2;
      this.init(new Decoder(this, var1), new Encoder(this));
   }

   private final class Decoder extends BinaryMemcacheResponseDecoder {
      final BinaryMemcacheClientCodec this$0;

      Decoder(BinaryMemcacheClientCodec var1, int var2) {
         super(var2);
         this.this$0 = var1;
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
         int var4 = var3.size();
         super.decode(var1, var2, var3);
         if (this.this$0.failOnMissingResponse) {
            for(int var5 = var3.size(); var4 < var5; ++var4) {
               if (var3.get(var4) instanceof LastMemcacheContent) {
                  this.this$0.requestResponseCounter.decrementAndGet();
               }
            }
         }

      }
   }

   private final class Encoder extends BinaryMemcacheRequestEncoder {
      final BinaryMemcacheClientCodec this$0;

      private Encoder(BinaryMemcacheClientCodec var1) {
         this.this$0 = var1;
      }

      // $FF: synthetic method
      Encoder(BinaryMemcacheClientCodec var1, Object var2) {
         this(var1);
      }

      protected void encode(ChannelHandlerContext var1, Object var2, List<Object> var3) throws Exception {
         super.encode(var1, var2, var3);
         if (this.this$0.failOnMissingResponse && var2 instanceof LastMemcacheContent) {
            this.this$0.requestResponseCounter.incrementAndGet();
         }

      }
   }
}
