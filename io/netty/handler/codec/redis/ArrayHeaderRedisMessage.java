package io.netty.handler.codec.redis;

import io.netty.util.internal.StringUtil;

public class ArrayHeaderRedisMessage implements RedisMessage {
   private final long length;

   public ArrayHeaderRedisMessage(long var1) {
      if (var1 >= -1L) {
         this.length = var1;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("length: ");
         var3.append(var1);
         var3.append(" (expected: >= ");
         var3.append(-1);
         var3.append(")");
         throw new RedisCodecException(var3.toString());
      }
   }

   public boolean isNull() {
      boolean var1;
      if (this.length == -1L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final long length() {
      return this.length;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("length=");
      var1.append(this.length);
      var1.append(']');
      return var1.toString();
   }
}
