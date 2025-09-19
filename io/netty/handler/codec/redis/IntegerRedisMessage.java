package io.netty.handler.codec.redis;

import io.netty.util.internal.StringUtil;

public final class IntegerRedisMessage implements RedisMessage {
   private final long value;

   public IntegerRedisMessage(long var1) {
      this.value = var1;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("value=");
      var1.append(this.value);
      var1.append(']');
      return var1.toString();
   }

   public long value() {
      return this.value;
   }
}
