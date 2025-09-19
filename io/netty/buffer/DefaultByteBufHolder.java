package io.netty.buffer;

import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class DefaultByteBufHolder implements ByteBufHolder {
   private final ByteBuf data;

   public DefaultByteBufHolder(ByteBuf var1) {
      Objects.requireNonNull(var1, "data");
      this.data = var1;
   }

   public ByteBuf content() {
      if (this.data.refCnt() > 0) {
         return this.data;
      } else {
         throw new IllegalReferenceCountException(this.data.refCnt());
      }
   }

   protected final String contentToString() {
      return this.data.toString();
   }

   public ByteBufHolder copy() {
      return this.replace(this.data.copy());
   }

   public ByteBufHolder duplicate() {
      return this.replace(this.data.duplicate());
   }

   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else {
         return var1 instanceof ByteBufHolder ? this.data.equals(((ByteBufHolder)var1).content()) : false;
      }
   }

   public int hashCode() {
      return this.data.hashCode();
   }

   public int refCnt() {
      return this.data.refCnt();
   }

   public boolean release() {
      return this.data.release();
   }

   public boolean release(int var1) {
      return this.data.release(var1);
   }

   public ByteBufHolder replace(ByteBuf var1) {
      return new DefaultByteBufHolder(var1);
   }

   public ByteBufHolder retain() {
      this.data.retain();
      return this;
   }

   public ByteBufHolder retain(int var1) {
      this.data.retain(var1);
      return this;
   }

   public ByteBufHolder retainedDuplicate() {
      return this.replace(this.data.retainedDuplicate());
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append('(');
      var1.append(this.contentToString());
      var1.append(')');
      return var1.toString();
   }

   public ByteBufHolder touch() {
      this.data.touch();
      return this;
   }

   public ByteBufHolder touch(Object var1) {
      this.data.touch(var1);
      return this;
   }
}
