package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.util.internal.StringUtil;
import java.util.Objects;

public class DefaultHttpContent extends DefaultHttpObject implements HttpContent {
   private final ByteBuf content;

   public DefaultHttpContent(ByteBuf var1) {
      Objects.requireNonNull(var1, "content");
      this.content = var1;
   }

   public ByteBuf content() {
      return this.content;
   }

   public HttpContent copy() {
      return this.replace(this.content.copy());
   }

   public HttpContent duplicate() {
      return this.replace(this.content.duplicate());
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

   public HttpContent replace(ByteBuf var1) {
      return new DefaultHttpContent(var1);
   }

   public HttpContent retain() {
      this.content.retain();
      return this;
   }

   public HttpContent retain(int var1) {
      this.content.retain(var1);
      return this;
   }

   public HttpContent retainedDuplicate() {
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

   public HttpContent touch() {
      this.content.touch();
      return this;
   }

   public HttpContent touch(Object var1) {
      this.content.touch(var1);
      return this;
   }
}
