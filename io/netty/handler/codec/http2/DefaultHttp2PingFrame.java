package io.netty.handler.codec.http2;

import io.netty.util.internal.StringUtil;

public class DefaultHttp2PingFrame implements Http2PingFrame {
   private final boolean ack;
   private final long content;

   public DefaultHttp2PingFrame(long var1) {
      this(var1, false);
   }

   DefaultHttp2PingFrame(long var1, boolean var3) {
      this.content = var1;
      this.ack = var3;
   }

   public boolean ack() {
      return this.ack;
   }

   public long content() {
      return this.content;
   }

   public boolean equals(Object var1) {
      boolean var2 = var1 instanceof Http2PingFrame;
      boolean var3 = false;
      if (!var2) {
         return false;
      } else {
         Http2PingFrame var4 = (Http2PingFrame)var1;
         var2 = var3;
         if (this.ack == var4.ack()) {
            var2 = var3;
            if (this.content == var4.content()) {
               var2 = true;
            }
         }

         return var2;
      }
   }

   public int hashCode() {
      return super.hashCode() * 31 + this.ack;
   }

   public String name() {
      return "PING";
   }

   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append(StringUtil.simpleClassName((Object)this));
      var1.append("(content=");
      var1.append(this.content);
      var1.append(", ack=");
      var1.append(this.ack);
      var1.append(')');
      return var1.toString();
   }
}
