package io.netty.handler.codec.http;

import io.netty.buffer.ByteBuf;
import io.netty.buffer.Unpooled;
import io.netty.util.IllegalReferenceCountException;
import io.netty.util.internal.ObjectUtil;

public class DefaultFullHttpRequest extends DefaultHttpRequest implements FullHttpRequest {
   private final ByteBuf content;
   private int hash;
   private final HttpHeaders trailingHeader;

   public DefaultFullHttpRequest(HttpVersion var1, HttpMethod var2, String var3) {
      this(var1, var2, var3, Unpooled.buffer(0));
   }

   public DefaultFullHttpRequest(HttpVersion var1, HttpMethod var2, String var3, ByteBuf var4) {
      this(var1, var2, var3, var4, true);
   }

   public DefaultFullHttpRequest(HttpVersion var1, HttpMethod var2, String var3, ByteBuf var4, HttpHeaders var5, HttpHeaders var6) {
      super(var1, var2, var3, var5);
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var4, "content");
      this.trailingHeader = (HttpHeaders)ObjectUtil.checkNotNull(var6, "trailingHeader");
   }

   public DefaultFullHttpRequest(HttpVersion var1, HttpMethod var2, String var3, ByteBuf var4, boolean var5) {
      super(var1, var2, var3, var5);
      this.content = (ByteBuf)ObjectUtil.checkNotNull(var4, "content");
      this.trailingHeader = new DefaultHttpHeaders(var5);
   }

   public DefaultFullHttpRequest(HttpVersion var1, HttpMethod var2, String var3, boolean var4) {
      this(var1, var2, var3, Unpooled.buffer(0), var4);
   }

   public ByteBuf content() {
      return this.content;
   }

   public FullHttpRequest copy() {
      return this.replace(this.content().copy());
   }

   public FullHttpRequest duplicate() {
      return this.replace(this.content().duplicate());
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultFullHttpRequest;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultFullHttpRequest var4 = (DefaultFullHttpRequest)var1;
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

   public FullHttpRequest replace(ByteBuf var1) {
      DefaultFullHttpRequest var2 = new DefaultFullHttpRequest(this.protocolVersion(), this.method(), this.uri(), var1, this.headers().copy(), this.trailingHeaders().copy());
      var2.setDecoderResult(this.decoderResult());
      return var2;
   }

   public FullHttpRequest retain() {
      this.content.retain();
      return this;
   }

   public FullHttpRequest retain(int var1) {
      this.content.retain(var1);
      return this;
   }

   public FullHttpRequest retainedDuplicate() {
      return this.replace(this.content().retainedDuplicate());
   }

   public FullHttpRequest setMethod(HttpMethod var1) {
      super.setMethod(var1);
      return this;
   }

   public FullHttpRequest setProtocolVersion(HttpVersion var1) {
      super.setProtocolVersion(var1);
      return this;
   }

   public FullHttpRequest setUri(String var1) {
      super.setUri(var1);
      return this;
   }

   public String toString() {
      return HttpMessageUtil.appendFullRequest(new StringBuilder(256), this).toString();
   }

   public FullHttpRequest touch() {
      this.content.touch();
      return this;
   }

   public FullHttpRequest touch(Object var1) {
      this.content.touch(var1);
      return this;
   }

   public HttpHeaders trailingHeaders() {
      return this.trailingHeader;
   }
}
