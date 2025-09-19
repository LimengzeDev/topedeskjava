package io.netty.handler.codec.redis;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public abstract class AbstractStringRedisMessage implements RedisMessage {
   private final String content;

   AbstractStringRedisMessage(String var1) {
      this.content = (String)ObjectUtil.checkNotNull(var1, "content");
   }

   public final String content() {
      return this.content;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("content=");
      var1.append(this.content);
      var1.append(']');
      return var1.toString();
   }
}
