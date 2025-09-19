package io.netty.handler.codec.redis;

public class BulkStringHeaderRedisMessage implements RedisMessage {
   private final int bulkStringLength;

   public BulkStringHeaderRedisMessage(int var1) {
      if (var1 > 0) {
         this.bulkStringLength = var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("bulkStringLength: ");
         var2.append(var1);
         var2.append(" (expected: > 0)");
         throw new RedisCodecException(var2.toString());
      }
   }

   public final int bulkStringLength() {
      return this.bulkStringLength;
   }

   public boolean isNull() {
      boolean var1;
      if (this.bulkStringLength == -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
