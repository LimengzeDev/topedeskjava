package io.netty.handler.codec.redis;

import io.netty.util.AbstractReferenceCounted;
import io.netty.util.ReferenceCountUtil;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public class ArrayRedisMessage extends AbstractReferenceCounted implements RedisMessage {
   public static final ArrayRedisMessage EMPTY_INSTANCE = new ArrayRedisMessage() {
      public boolean release() {
         return false;
      }

      public boolean release(int var1) {
         return false;
      }

      public ArrayRedisMessage retain() {
         return this;
      }

      public ArrayRedisMessage retain(int var1) {
         return this;
      }

      public String toString() {
         return "EmptyArrayRedisMessage";
      }

      public ArrayRedisMessage touch() {
         return this;
      }

      public ArrayRedisMessage touch(Object var1) {
         return this;
      }
   };
   public static final ArrayRedisMessage NULL_INSTANCE = new ArrayRedisMessage() {
      public boolean isNull() {
         return true;
      }

      public boolean release() {
         return false;
      }

      public boolean release(int var1) {
         return false;
      }

      public ArrayRedisMessage retain() {
         return this;
      }

      public ArrayRedisMessage retain(int var1) {
         return this;
      }

      public String toString() {
         return "NullArrayRedisMessage";
      }

      public ArrayRedisMessage touch() {
         return this;
      }

      public ArrayRedisMessage touch(Object var1) {
         return this;
      }
   };
   private final List<RedisMessage> children;

   private ArrayRedisMessage() {
      this.children = Collections.emptyList();
   }

   // $FF: synthetic method
   ArrayRedisMessage(Object var1) {
      this();
   }

   public ArrayRedisMessage(List<RedisMessage> var1) {
      this.children = (List)ObjectUtil.checkNotNull(var1, "children");
   }

   public final List<RedisMessage> children() {
      return this.children;
   }

   protected void deallocate() {
      Iterator var1 = this.children.iterator();

      while(var1.hasNext()) {
         ReferenceCountUtil.release((RedisMessage)var1.next());
      }

   }

   public boolean isNull() {
      return false;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("children=");
      var1.append(this.children.size());
      var1.append(']');
      return var1.toString();
   }

   public ArrayRedisMessage touch(Object var1) {
      Iterator var2 = this.children.iterator();

      while(var2.hasNext()) {
         ReferenceCountUtil.touch((RedisMessage)var2.next());
      }

      return this;
   }
}
