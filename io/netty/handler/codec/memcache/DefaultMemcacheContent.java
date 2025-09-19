package io.netty.handler.codec.memcache;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class DefaultMemcacheContent extends AbstractMemcacheObject implements MemcacheContent {
   private final ByteBuf content;

   public DefaultMemcacheContent(ByteBuf var1) {
      Objects.requireNonNull(var1, "Content cannot be null.");
      this.content = var1;
   }

   public ByteBuf content() {
      return this.content;
   }

   public MemcacheContent copy() {
      return this.replace(this.content.copy());
   }

   protected void deallocate() {
      this.content.release();
   }

   public MemcacheContent duplicate() {
      return this.replace(this.content.duplicate());
   }

   public MemcacheContent replace(ByteBuf var1) {
      return new DefaultMemcacheContent(var1);
   }

   public MemcacheContent retain() {
      super.retain();
      return this;
   }

   public MemcacheContent retain(int var1) {
      super.retain(var1);
      return this;
   }

   public MemcacheContent retainedDuplicate() {
      return this.replace(this.content.retainedDuplicate());
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(data: ");
      var1.append(this.content());
      var1.append(", decoderResult: ");
      var1.append(this.decoderResult());
      var1.append(')');
      return var1.toString();
   }

   public MemcacheContent touch() {
      super.touch();
      return this;
   }

   public MemcacheContent touch(Object var1) {
      this.content.touch(var1);
      return this;
   }
}
