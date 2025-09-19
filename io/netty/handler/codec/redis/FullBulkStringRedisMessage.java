package io.netty.handler.codec.redis;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.StringUtil;

public class FullBulkStringRedisMessage extends DefaultByteBufHolder implements LastBulkStringRedisContent {
   public static final FullBulkStringRedisMessage EMPTY_INSTANCE = new FullBulkStringRedisMessage() {
      public ByteBuf content() {
         return Unpooled.EMPTY_BUFFER;
      }

      public FullBulkStringRedisMessage copy() {
         return this;
      }

      public FullBulkStringRedisMessage duplicate() {
         return this;
      }

      public int refCnt() {
         return 1;
      }

      public boolean release() {
         return false;
      }

      public boolean release(int var1) {
         return false;
      }

      public FullBulkStringRedisMessage retain() {
         return this;
      }

      public FullBulkStringRedisMessage retain(int var1) {
         return this;
      }

      public FullBulkStringRedisMessage retainedDuplicate() {
         return this;
      }

      public FullBulkStringRedisMessage touch() {
         return this;
      }

      public FullBulkStringRedisMessage touch(Object var1) {
         return this;
      }
   };
   public static final FullBulkStringRedisMessage NULL_INSTANCE = new FullBulkStringRedisMessage() {
      public ByteBuf content() {
         return Unpooled.EMPTY_BUFFER;
      }

      public FullBulkStringRedisMessage copy() {
         return this;
      }

      public FullBulkStringRedisMessage duplicate() {
         return this;
      }

      public boolean isNull() {
         return true;
      }

      public int refCnt() {
         return 1;
      }

      public boolean release() {
         return false;
      }

      public boolean release(int var1) {
         return false;
      }

      public FullBulkStringRedisMessage retain() {
         return this;
      }

      public FullBulkStringRedisMessage retain(int var1) {
         return this;
      }

      public FullBulkStringRedisMessage retainedDuplicate() {
         return this;
      }

      public FullBulkStringRedisMessage touch() {
         return this;
      }

      public FullBulkStringRedisMessage touch(Object var1) {
         return this;
      }
   };

   private FullBulkStringRedisMessage() {
      this(Unpooled.EMPTY_BUFFER);
   }

   public FullBulkStringRedisMessage(ByteBuf var1) {
      super(var1);
   }

   // $FF: synthetic method
   FullBulkStringRedisMessage(Object var1) {
      this();
   }

   public FullBulkStringRedisMessage copy() {
      return (FullBulkStringRedisMessage)super.copy();
   }

   public FullBulkStringRedisMessage duplicate() {
      return (FullBulkStringRedisMessage)super.duplicate();
   }

   public boolean isNull() {
      return false;
   }

   public FullBulkStringRedisMessage replace(ByteBuf var1) {
      return new FullBulkStringRedisMessage(var1);
   }

   public FullBulkStringRedisMessage retain() {
      super.retain();
      return this;
   }

   public FullBulkStringRedisMessage retain(int var1) {
      super.retain(var1);
      return this;
   }

   public FullBulkStringRedisMessage retainedDuplicate() {
      return (FullBulkStringRedisMessage)super.retainedDuplicate();
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder(StringUtil.simpleClassName((Object)this));
      var1.append('[');
      var1.append("content=");
      var1.append(this.content());
      var1.append(']');
      return var1.toString();
   }

   public FullBulkStringRedisMessage touch() {
      super.touch();
      return this;
   }

   public FullBulkStringRedisMessage touch(Object var1) {
      super.touch(var1);
      return this;
   }
}
