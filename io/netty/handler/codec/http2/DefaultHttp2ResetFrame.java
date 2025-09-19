package io.netty.handler.codec.http2;

import io.netty.util.internal.ObjectUtil;
import io.netty.util.internal.StringUtil;

public final class DefaultHttp2ResetFrame extends AbstractHttp2StreamFrame implements Http2ResetFrame {
   private final long errorCode;

   public DefaultHttp2ResetFrame(long var1) {
      this.errorCode = var1;
   }

   public DefaultHttp2ResetFrame(Http2Error var1) {
      this.errorCode = ((Http2Error)ObjectUtil.checkNotNull(var1, "error")).code();
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof DefaultHttp2ResetFrame;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         DefaultHttp2ResetFrame var4 = (DefaultHttp2ResetFrame)var1;
         var2 = var3;
         if (super.equals(var1)) {
            var2 = var3;
            if (this.errorCode == var4.errorCode) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public long errorCode() {
      return this.errorCode;
   }

   public int hashCode() {
      int var1 = super.hashCode();
      long var2 = this.errorCode;
      return var1 * 31 + (int)(var2 ^ var2 >>> 32);
   }

   public String name() {
      return "RST_STREAM";
   }

   public DefaultHttp2ResetFrame stream(Http2FrameStream var1) {
      super.stream(var1);
      return this;
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(stream=");
      var1.append(this.stream());
      var1.append(", errorCode=");
      var1.append(this.errorCode);
      var1.append(')');
      return var1.toString();
   }
}
