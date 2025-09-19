package io.netty.handler.codec.http2;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultHttp2DataFrame extends AbstractHttp2StreamFrame implements Http2DataFrame {
   private final ByteBuf content;
   private final boolean endStream;
   private final int initialFlowControlledBytes;
   private final int padding;

   public DefaultHttp2DataFrame(ByteBuf var1) {
      this(var1, false);
   }

   public DefaultHttp2DataFrame(ByteBuf var1, boolean var2) {
      this(var1, var2, 0);
   }

   public DefaultHttp2DataFrame(ByteBuf var1, boolean var2, int var3) {
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var1, "content");
      this.endStream = var2;
      Http2CodecUtil.verifyPadding(var3);
      this.padding = var3;
      if ((long)this.content().readableBytes() + (long)var3 <= 2147483647L) {
         this.initialFlowControlledBytes = this.content().readableBytes() + var3;
      } else {
         throw new IllegalArgumentException("content + padding must be <= Integer.MAX_VALUE");
      }
   }

   public DefaultHttp2DataFrame(boolean var1) {
      this(Unpooled.EMPTY_BUFFER, var1);
   }

   public ByteBuf content() {
      if (this.content.refCnt() > 0) {
         return this.content;
      } else {
         throw new IllegalReferenceCountException(this.content.refCnt());
      }
   }

   public DefaultHttp2DataFrame copy() {
      return this.replace(this.content().copy());
   }

   public DefaultHttp2DataFrame duplicate() {
      return this.replace(this.content().duplicate());
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultHttp2DataFrame;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultHttp2DataFrame var4 = (DefaultHttp2DataFrame)var1;
         var2 = var3;
         if (super.equals(var4)) {
            var2 = var3;
            if (this.content.equals(var4.content())) {
               var2 = var3;
               if (this.endStream == var4.endStream) {
                  var2 = var3;
                  if (this.padding == var4.padding) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return ((super.hashCode() * 31 + this.content.hashCode()) * 31 + (this.endStream ^ 1)) * 31 + this.padding;
   }

   public int initialFlowControlledBytes() {
      return this.initialFlowControlledBytes;
   }

   public boolean isEndStream() {
      return this.endStream;
   }

   public String name() {
      return "DATA";
   }

   public int padding() {
      return this.padding;
   }

   public int refCnt() {
      return this.content.refCnt();
   }

   public boolean release() {
      return this.content.release();
   }

   public boolean release(int var1) {
      return this.content.release(var1);
   }

   public DefaultHttp2DataFrame replace(ByteBuf var1) {
      return new DefaultHttp2DataFrame(var1, this.endStream, this.padding);
   }

   public DefaultHttp2DataFrame retain() {
      this.content.retain();
      return this;
   }

   public DefaultHttp2DataFrame retain(int var1) {
      this.content.retain(var1);
      return this;
   }

   public DefaultHttp2DataFrame retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public DefaultHttp2DataFrame stream(Http2FrameStream var1) {
      super.stream(var1);
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(stream=");
      var1.append(this.stream());
      var1.append(", content=");
      var1.append(this.content);
      var1.append(", endStream=");
      var1.append(this.endStream);
      var1.append(", padding=");
      var1.append(this.padding);
      var1.append(')');
      return var1.toString();
   }

   public DefaultHttp2DataFrame touch() {
      this.content.touch();
      return this;
   }

   public DefaultHttp2DataFrame touch(Object var1) {
      this.content.touch(var1);
      return this;
   }
}
