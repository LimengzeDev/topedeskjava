package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.DefaultByteBufHolder;
import io.netty.buffer.Unpooled;
import io.netty.util.internal.StringUtil;

public final class DefaultHttp2UnknownFrame extends DefaultByteBufHolder implements Http2UnknownFrame {
   private final Http2Flags flags;
   private final byte frameType;
   private Http2FrameStream stream;

   public DefaultHttp2UnknownFrame(byte var1, Http2Flags var2) {
      this(var1, var2, Unpooled.EMPTY_BUFFER);
   }

   public DefaultHttp2UnknownFrame(byte var1, Http2Flags var2, ByteBuf var3) {
      super(var3);
      this.frameType = var1;
      this.flags = var2;
   }

   public DefaultHttp2UnknownFrame copy() {
      return this.replace(this.content().copy());
   }

   public DefaultHttp2UnknownFrame duplicate() {
      return this.replace(this.content().duplicate());
   }

   public boolean equals(Object var1) {
      boolean var3 = var1 instanceof DefaultHttp2UnknownFrame;
      boolean var2 = false;
      if (!var3) {
         return false;
      } else {
         DefaultHttp2UnknownFrame var4 = (DefaultHttp2UnknownFrame)var1;
         if (super.equals(var4) && this.flags().equals(var4.flags()) && this.frameType() == var4.frameType() && this.stream() == null && var4.stream() == null || this.stream().equals(var4.stream())) {
            var2 = true;
         }

         return var2;
      }
   }

   public Http2Flags flags() {
      return this.flags;
   }

   public byte frameType() {
      return this.frameType;
   }

   public int hashCode() {
      int var2 = (super.hashCode() * 31 + this.frameType()) * 31 + this.flags().hashCode();
      int var1 = var2;
      if (this.stream() != null) {
         var1 = var2 * 31 + this.stream().hashCode();
      }

      return var1;
   }

   public String name() {
      return "UNKNOWN";
   }

   public DefaultHttp2UnknownFrame replace(ByteBuf var1) {
      return (new DefaultHttp2UnknownFrame(this.frameType, this.flags, var1)).stream(this.stream());
   }

   public DefaultHttp2UnknownFrame retain() {
      super.retain();
      return this;
   }

   public DefaultHttp2UnknownFrame retain(int var1) {
      super.retain(var1);
      return this;
   }

   public DefaultHttp2UnknownFrame retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public DefaultHttp2UnknownFrame stream(Http2FrameStream var1) {
      this.stream = var1;
      return this;
   }

   public Http2FrameStream stream() {
      return this.stream;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(frameType=");
      var1.append(this.frameType());
      var1.append(", stream=");
      var1.append(this.stream());
      var1.append(", flags=");
      var1.append(this.flags());
      var1.append(", content=");
      var1.append(this.contentToString());
      var1.append(')');
      return var1.toString();
   }

   public DefaultHttp2UnknownFrame touch() {
      super.touch();
      return this;
   }

   public DefaultHttp2UnknownFrame touch(Object var1) {
      super.touch(var1);
      return this;
   }
}
