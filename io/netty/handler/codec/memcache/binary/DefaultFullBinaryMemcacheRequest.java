package io.netty.handler.codec.memcache.binary;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import java.util.Objects;

public class DefaultFullBinaryMemcacheRequest extends DefaultBinaryMemcacheRequest implements FullBinaryMemcacheRequest {
   private final ByteBuf content;

   public DefaultFullBinaryMemcacheRequest(ByteBuf var1, ByteBuf var2) {
      this(var1, var2, Unpooled.buffer(0));
   }

   public DefaultFullBinaryMemcacheRequest(ByteBuf var1, ByteBuf var2, ByteBuf var3) {
      super(var1, var2);
      Objects.requireNonNull(var3, "Supplied content is null.");
      this.content = var3;
      this.setTotalBodyLength(this.keyLength() + this.extrasLength() + var3.readableBytes());
   }

   public ByteBuf content() {
      return this.content;
   }

   public FullBinaryMemcacheRequest copy() {
      ByteBuf var2 = this.key();
      ByteBuf var1 = var2;
      if (var2 != null) {
         var1 = var2.copy();
      }

      ByteBuf var3 = this.extras();
      var2 = var3;
      if (var3 != null) {
         var2 = var3.copy();
      }

      return new DefaultFullBinaryMemcacheRequest(var1, var2, this.content().copy());
   }

   protected void deallocate() {
      super.deallocate();
      this.content.release();
   }

   public FullBinaryMemcacheRequest duplicate() {
      ByteBuf var2 = this.key();
      ByteBuf var1 = var2;
      if (var2 != null) {
         var1 = var2.duplicate();
      }

      ByteBuf var3 = this.extras();
      var2 = var3;
      if (var3 != null) {
         var2 = var3.duplicate();
      }

      return new DefaultFullBinaryMemcacheRequest(var1, var2, this.content().duplicate());
   }

   public FullBinaryMemcacheRequest replace(ByteBuf var1) {
      ByteBuf var3 = this.key();
      ByteBuf var2 = var3;
      if (var3 != null) {
         var2 = var3.retainedDuplicate();
      }

      ByteBuf var4 = this.extras();
      var3 = var4;
      if (var4 != null) {
         var3 = var4.retainedDuplicate();
      }

      return new DefaultFullBinaryMemcacheRequest(var2, var3, var1);
   }

   public FullBinaryMemcacheRequest retain() {
      super.retain();
      return this;
   }

   public FullBinaryMemcacheRequest retain(int var1) {
      super.retain(var1);
      return this;
   }

   public FullBinaryMemcacheRequest retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public FullBinaryMemcacheRequest touch() {
      super.touch();
      return this;
   }

   public FullBinaryMemcacheRequest touch(Object var1) {
      super.touch(var1);
      this.content.touch(var1);
      return this;
   }
}
