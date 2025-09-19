package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultHttp2HeadersFrame extends AbstractHttp2StreamFrame implements Http2HeadersFrame {
   private final boolean endStream;
   private final Http2Headers headers;
   private final int padding;

   public DefaultHttp2HeadersFrame(Http2Headers var1) {
      this(var1, false);
   }

   public DefaultHttp2HeadersFrame(Http2Headers var1, boolean var2) {
      this(var1, var2, 0);
   }

   public DefaultHttp2HeadersFrame(Http2Headers var1, boolean var2, int var3) {
      this.headers = (Http2Headers)ObjectUtil.checkNotNull(var1, "headers");
      this.endStream = var2;
      Http2CodecUtil.verifyPadding(var3);
      this.padding = var3;
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultHttp2HeadersFrame;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultHttp2HeadersFrame var4 = (DefaultHttp2HeadersFrame)var1;
         var2 = var3;
         if (super.equals(var4)) {
            var2 = var3;
            if (this.headers.equals(var4.headers)) {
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
      return ((super.hashCode() * 31 + this.headers.hashCode()) * 31 + (this.endStream ^ 1)) * 31 + this.padding;
   }

   public Http2Headers headers() {
      return this.headers;
   }

   public boolean isEndStream() {
      return this.endStream;
   }

   public String name() {
      return "HEADERS";
   }

   public int padding() {
      return this.padding;
   }

   public DefaultHttp2HeadersFrame stream(Http2FrameStream var1) {
      super.stream(var1);
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(stream=");
      var1.append(this.stream());
      var1.append(", headers=");
      var1.append(this.headers);
      var1.append(", endStream=");
      var1.append(this.endStream);
      var1.append(", padding=");
      var1.append(this.padding);
      var1.append(')');
      return var1.toString();
   }
}
