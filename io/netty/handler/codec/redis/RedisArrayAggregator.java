package io.netty.handler.codec.redis;

import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.CodecException;
import io.netty.handler.codec.MessageToMessageDecoder;
import io.netty.util.ReferenceCountUtil;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Deque;
import java.util.List;

public final class RedisArrayAggregator extends MessageToMessageDecoder<RedisMessage> {
   private final Deque<AggregateState> depths = new ArrayDeque(4);

   private RedisMessage decodeRedisArrayHeader(ArrayHeaderRedisMessage var1) {
      if (var1.isNull()) {
         return ArrayRedisMessage.NULL_INSTANCE;
      } else if (var1.length() == 0L) {
         return ArrayRedisMessage.EMPTY_INSTANCE;
      } else if (var1.length() > 0L) {
         if (var1.length() <= 2147483647L) {
            this.depths.push(new AggregateState((int)var1.length()));
            return null;
         } else {
            throw new CodecException("this codec doesn't support longer length than 2147483647");
         }
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("bad length: ");
         var2.append(var1.length());
         throw new CodecException(var2.toString());
      }
   }

   protected void decode(ChannelHandlerContext var1, RedisMessage var2, List<Object> var3) throws Exception {
      if (var2 instanceof ArrayHeaderRedisMessage) {
         RedisMessage var4 = this.decodeRedisArrayHeader((ArrayHeaderRedisMessage)var2);
         var2 = var4;
         if (var4 == null) {
            return;
         }
      } else {
         ReferenceCountUtil.retain(var2);
      }

      while(!this.depths.isEmpty()) {
         AggregateState var5 = (AggregateState)this.depths.peek();
         var5.children.add(var2);
         if (var5.children.size() != var5.length) {
            return;
         }

         var2 = new ArrayRedisMessage(var5.children);
         this.depths.pop();
      }

      var3.add(var2);
   }

   private static final class AggregateState {
      private final List<RedisMessage> children;
      private final int length;

      AggregateState(int var1) {
         this.length = var1;
         this.children = new ArrayList(var1);
      }
   }
}
