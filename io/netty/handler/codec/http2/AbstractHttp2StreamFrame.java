package io.netty.handler.codec.http2;

public abstract class AbstractHttp2StreamFrame implements Http2StreamFrame {
   private Http2FrameStream stream;

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Http2StreamFrame;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Http2StreamFrame var5 = (Http2StreamFrame)var1;
         if (this.stream != var5.stream()) {
            Http2FrameStream var4 = this.stream;
            var2 = var3;
            if (var4 == null) {
               return var2;
            }

            var2 = var3;
            if (!var4.equals(var5.stream())) {
               return var2;
            }
         }

         var2 = true;
         return var2;
      }
   }

   public int hashCode() {
      Http2FrameStream var1 = this.stream;
      return var1 == null ? super.hashCode() : var1.hashCode();
   }

   public AbstractHttp2StreamFrame stream(Http2FrameStream var1) {
      this.stream = var1;
      return this;
   }

   public Http2FrameStream stream() {
      return this.stream;
   }
}
