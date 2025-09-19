package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;

public class DefaultFullHttpResponse extends DefaultHttpResponse implements FullHttpResponse {
   private final ByteBuf content;
   private int hash;
   private final HttpHeaders trailingHeaders;

   public DefaultFullHttpResponse(HttpVersion var1, HttpResponseStatus var2) {
      this(var1, var2, Unpooled.buffer(0));
   }

   public DefaultFullHttpResponse(HttpVersion var1, HttpResponseStatus var2, ByteBuf var3) {
      this(var1, var2, var3, true);
   }

   public DefaultFullHttpResponse(HttpVersion var1, HttpResponseStatus var2, ByteBuf var3, HttpHeaders var4, HttpHeaders var5) {
      super(var1, var2, var4);
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var3, "content");
      this.trailingHeaders = (HttpHeaders)ObjectUtil.checkNotNull(var5, "trailingHeaders");
   }

   public DefaultFullHttpResponse(HttpVersion var1, HttpResponseStatus var2, ByteBuf var3, boolean var4) {
      this(var1, var2, var3, var4, false);
   }

   public DefaultFullHttpResponse(HttpVersion var1, HttpResponseStatus var2, ByteBuf var3, boolean var4, boolean var5) {
      super(var1, var2, var4, var5);
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var3, "content");
      Object var6;
      if (var5) {
         var6 = new CombinedHttpHeaders(var4);
      } else {
         var6 = new DefaultHttpHeaders(var4);
      }

      this.trailingHeaders = (HttpHeaders)var6;
   }

   public DefaultFullHttpResponse(HttpVersion var1, HttpResponseStatus var2, boolean var3) {
      this(var1, var2, Unpooled.buffer(0), var3, false);
   }

   public DefaultFullHttpResponse(HttpVersion var1, HttpResponseStatus var2, boolean var3, boolean var4) {
      this(var1, var2, Unpooled.buffer(0), var3, var4);
   }

   public ByteBuf content() {
      return this.content;
   }

   public FullHttpResponse copy() {
      return this.replace(this.content().copy());
   }

   public FullHttpResponse duplicate() {
      return this.replace(this.content().duplicate());
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultFullHttpResponse;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultFullHttpResponse var4 = (DefaultFullHttpResponse)var1;
         var2 = var3;
         if (super.equals(var4)) {
            var2 = var3;
            if (this.content().equals(var4.content())) {
               var2 = var3;
               if (this.trailingHeaders().equals(var4.trailingHeaders())) {
                  var2 = true;
               }
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      int var2 = this.hash;
      int var1 = var2;
      if (var2 == 0) {
         label19: {
            if (this.content().refCnt() != 0) {
               label17: {
                  try {
                     var1 = this.content().hashCode();
                  } catch (IllegalReferenceCountException var4) {
                     break label17;
                  }

                  var1 += 31;
                  break label19;
               }
            }

            var1 = 31;
         }

         var1 = (var1 * 31 + this.trailingHeaders().hashCode()) * 31 + super.hashCode();
         this.hash = var1;
      }

      return var1;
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

   public FullHttpResponse replace(ByteBuf var1) {
      DefaultFullHttpResponse var2 = new DefaultFullHttpResponse(this.protocolVersion(), this.status(), var1, this.headers().copy(), this.trailingHeaders().copy());
      var2.setDecoderResult(this.decoderResult());
      return var2;
   }

   public FullHttpResponse retain() {
      this.content.retain();
      return this;
   }

   public FullHttpResponse retain(int var1) {
      this.content.retain(var1);
      return this;
   }

   public FullHttpResponse retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public FullHttpResponse setProtocolVersion(HttpVersion var1) {
      super.setProtocolVersion(var1);
      return this;
   }

   public FullHttpResponse setStatus(HttpResponseStatus var1) {
      super.setStatus(var1);
      return this;
   }

   public String toString() {
      return HttpMessageUtil.appendFullResponse(new StringBuilder(256), this).toString();
   }

   public FullHttpResponse touch() {
      this.content.touch();
      return this;
   }

   public FullHttpResponse touch(Object var1) {
      this.content.touch(var1);
      return this;
   }

   public HttpHeaders trailingHeaders() {
      return this.trailingHeaders;
   }
}
